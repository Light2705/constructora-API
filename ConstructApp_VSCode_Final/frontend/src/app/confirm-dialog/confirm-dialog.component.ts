
import { Component, Inject } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
@Component({ selector: 'app-confirm-dialog', template: `
  <h2 mat-dialog-title>{{data.title}}</h2>
  <mat-dialog-content>{{data.message}}</mat-dialog-content>
  <mat-dialog-actions><button mat-button (click)="close(false)">No</button><button mat-button color="warn" (click)="close(true)">Sí</button></mat-dialog-actions>
` })
export class ConfirmDialogComponent { constructor(@Inject(MAT_DIALOG_DATA) public data: any, private ref: MatDialogRef<ConfirmDialogComponent>) {} close(res: boolean){ this.ref.close(res); } }
