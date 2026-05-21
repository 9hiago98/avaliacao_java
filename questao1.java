void main () {

    int defeituosa = -1;
    float lote = 1;
    int total_pecas = 0;
    int num_lote = 2;
    
    while(defeituosa <0) {
        defeituosa = Integer.parseInt(IO.readln("Digite a quantidade de peças defeituosas no lote 1, este valor deve ser maior ou igual a 0: "));  
    }
    total_pecas += defeituosa;
    while(defeituosa >= 0) {
        defeituosa = Integer.parseInt(IO.readln("Digite a quantidade de peças defeituosas no lote " + num_lote + " ou um valor negativo para encerrar: "));
        num_lote++;

        if(defeituosa >= 0){
            lote++;
            total_pecas += defeituosa;
        }
    }
    
    float media = total_pecas / lote;

    if(media <= 2) {
        IO.println("Máquina Regulada (Excelente)");
    } else if (media <= 5.0) {
        IO.println("Alerta: Necessita de Manutenção Preventiva");
    } else {
        IO.println("Paragem Crítica: Máquina Danificada");
    }
}