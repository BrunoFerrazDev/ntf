
import { Component } from '@angular/core';
import { NotaService } from '../../services/nota.service';

@Component({
 selector: 'app-emitir-nota',
 templateUrl: './emitir-nota.component.html'
})
export class EmitirNotaComponent {

 nota:any = {};

 constructor(private service:NotaService){}

 emitir(){
  this.service.emitir(this.nota).subscribe(()=>{
   alert('Nota emitida!');
  });
 }
}
