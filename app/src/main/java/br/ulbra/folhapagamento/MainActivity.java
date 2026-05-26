package br.ulbra.folhapagamento;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btCal;
        EditText edSalario, edFilho, edNome;
        TextView txRes;
        RadioGroup rgSex;

        edNome = findViewById(R.id.edtNome);
        txRes = findViewById(R.id.txtRes);
        btCal = findViewById(R.id.btCal);
        edSalario = findViewById(R.id.edtSalario);
        edFilho = findViewById(R.id.edtFilho);
        rgSex = findViewById(R.id.rgSexo);


        btCal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                double salLiq, desINSS = 0, desIR = 0, salFam = 0;
                double salario = Double.parseDouble(edSalario.getText().toString());
                int filho = Integer.parseInt(edFilho.getText().toString());
                String nome = edNome.getText().toString().trim();

                AlertDialog.Builder dialogo = new AlertDialog.Builder(MainActivity.this);
                dialogo.setTitle("Aviso");
                dialogo.setMessage("Selecione um sexo");

                if(rgSex.getCheckedRadioButtonId() == -1){
                    dialogo.show();
                    return;
                }
                if(salario == 0){
                    dialogo.setMessage("Coloque um valor Válido!");
                    dialogo.show();
                    return;
                }
                if(nome.isEmpty()){
                    dialogo.setMessage("Coloque um nome Válido!");
                    dialogo.show();
                    return;
                }


                if (salario <= 1212.00){
                    desINSS =  salario * 0.075;
                    salFam = filho*56.47;

                } else if (salario <= 2427.35) {
                    desINSS =  salario * 0.09;
                } else if(salario <= 3641.03){
                    desINSS =  salario * 0.12;
                } else{
                    desINSS =  salario * 0.014;
                }


                if (salario < 1903.99) {
                    desIR = 0;
                } else if (salario <= 2862.65) {
                    desIR = (salario * 0.075);
                } else if (salario <= 3751.05) {
                    desIR = (salario * 0.15);
                } else if (salario <= 4664.68) {
                    desIR = (salario * 0.225) ;
                } else {
                    desIR = (salario * 0.275);
                }

                salLiq = salario - (desINSS+ desIR)+salFam;
                DecimalFormat df = new DecimalFormat("0.00");


                if(rgSex.getCheckedRadioButtonId()==R.id.rbMasc){
                    txRes.setText("Sr. " +nome+" sua folha de pagamento é:"
                            +"\nSálario Bruto: R$"+salario
                            +"\nDesconto INSS: R$ "+df.format(desINSS)+
                            "\nDesconto IR: R$ "+df.format(desIR)+
                            "\n Fámilia: R$ "+df.format(salFam)+
                            "\nSalário Liquído: R$ "+df.format(salLiq));
                } else {

                    txRes.setText("Sra. " +nome+" sua folha de pagamento é:"
                            +"\nSálario Bruto: R$"+salario
                            +"\nDesconto INSS: R$ "+df.format(desINSS)+
                            "\nDesconto IR: R$ "+df.format(desIR)+
                            "\n Fámilia: R$ "+df.format(salFam)+
                            "\nSalário Liquído: R$ "+df.format(salLiq));
                }

            }
        });

    }
}
