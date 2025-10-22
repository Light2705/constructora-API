
import { Component, OnInit } from '@angular/core';
import { MaterialService } from '../services/material.service';
import { MatDialog } from '@angular/material/dialog';
import { ConfirmDialogComponent } from '../confirm-dialog/confirm-dialog.component';
import { Router } from '@angular/router';
@Component({ selector: 'app-material-list', templateUrl: './material-list.component.html', styleUrls: ['./material-list.component.css'] })
export class MaterialListComponent implements OnInit {
  materials: any[] = []; displayedColumns = ['name','price','quantity','supplier','actions'];
  constructor(private ms: MaterialService, private dialog: MatDialog, private router: Router){}
  ngOnInit(){ this.load(); }
  load(){ this.ms.getAll().subscribe(data => this.materials = data); }
  edit(m: any){ this.router.navigate(['/materials/edit', m.id]); }
  create(){ this.router.navigate(['/materials/new']); }
  delete(m: any){ const ref = this.dialog.open(ConfirmDialogComponent, { data: { title: 'Eliminar', message: 'Eliminar ' + m.name + '?' } }); ref.afterClosed().subscribe(res => { if(res) this.ms.delete(m.id).subscribe(()=>this.load()); }); }
}
