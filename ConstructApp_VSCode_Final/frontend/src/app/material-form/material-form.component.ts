
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { SupplierService } from '../services/supplier.service';
import { MaterialService } from '../services/material.service';
import { ActivatedRoute, Router } from '@angular/router';
@Component({ selector: 'app-material-form', templateUrl: './material-form.component.html', styleUrls: ['./material-form.component.css'] })
export class MaterialFormComponent implements OnInit {
  form!: FormGroup; suppliers: any[] = []; id?: number;
  constructor(private fb: FormBuilder, private ss: SupplierService, private ms: MaterialService, private route: ActivatedRoute, private router: Router) {}
  ngOnInit(){
    this.form = this.fb.group({
      name: ['', [Validators.required, Validators.maxLength(150)]],
      description: ['', Validators.maxLength(500)],
      price: [null, [Validators.required, Validators.min(0.01)]],
      quantity: [0, [Validators.required, Validators.min(0)]],
      supplierId: [null, Validators.required]
    });
    this.ss.getAll().subscribe(s => this.suppliers = s);
    this.id = Number(this.route.snapshot.paramMap.get('id'));
    if(this.id){ this.ms.get(this.id).subscribe(mat => { this.form.patchValue({ name: mat.name, description: mat.description, price: mat.price, quantity: mat.quantity, supplierId: mat.supplier?.id }); }); }
  }
  submit(){ if(this.form.invalid) return; if(this.id){ this.ms.update(this.id, this.form.value).subscribe(()=> this.router.navigate(['/materials'])); } else { this.ms.create(this.form.value).subscribe(()=> this.router.navigate(['/materials'])); } }
}
