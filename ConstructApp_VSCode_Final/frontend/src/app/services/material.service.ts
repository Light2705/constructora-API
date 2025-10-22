
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
@Injectable({providedIn: 'root'})
export class MaterialService {
  private base = 'http://localhost:8080/api/materials';
  constructor(private http: HttpClient) {}
  getAll(): Observable<any[]>{ return this.http.get<any[]>(this.base); }
  get(id: number){ return this.http.get<any>(`${this.base}/${id}`); }
  create(m: any){ return this.http.post<any>(this.base, m); }
  update(id: number, m: any){ return this.http.put<any>(`${this.base}/${id}`, m); }
  delete(id: number){ return this.http.delete<void>(`${this.base}/${id}`); }
}
