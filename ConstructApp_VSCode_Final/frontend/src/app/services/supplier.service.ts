
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
@Injectable({providedIn: 'root'})
export class SupplierService {
  private base = 'http://localhost:8080/api/suppliers';
  constructor(private http: HttpClient) {}
  getAll(): Observable<any[]>{ return this.http.get<any[]>(this.base); }
}
