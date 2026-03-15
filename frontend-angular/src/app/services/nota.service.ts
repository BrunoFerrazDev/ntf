
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class NotaService {

  api = 'http://localhost:8080/nfce';

  constructor(private http: HttpClient) {}

  emitir(nota:any){
    return this.http.post(this.api, nota);
  }

  listar(){
    return this.http.get(this.api);
  }
}
