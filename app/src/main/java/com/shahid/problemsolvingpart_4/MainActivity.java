package com.shahid.problemsolvingpart_4;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
Button button;
EditText computer,math,biology,chemisty,physics;
TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        button= findViewById(R.id.button);
        computer= findViewById(R.id.computer);
        math= findViewById(R.id.math);
        biology= findViewById(R.id.biology);
        chemisty= findViewById(R.id.chemisty);
        physics= findViewById(R.id.physics);
        textView= findViewById(R.id.textView);
   button.setOnClickListener(v -> {
       String stComputer = computer.getText().toString();
       String stmath = math.getText().toString();
       String stbiology = biology.getText().toString();
       String stchemisty = chemisty.getText().toString();
       String stphysics = physics.getText().toString();


       if (stComputer.length() == 0 || stmath.length() == 0 || stbiology.length() == 0 || stchemisty.length() == 0 || stphysics.length() == 0) {
           Toast.makeText(this, "Please Enter Marks", Toast.LENGTH_SHORT).show();
           return;
       }
       int IntComputer = Integer.parseInt(stComputer);
       int Intmath = Integer.parseInt(stmath);
       int Intbiology = Integer.parseInt(stbiology);
       int Intchemisty = Integer.parseInt(stchemisty);
       int Intphysics = Integer.parseInt(stphysics);
       int avarage = (IntComputer + Intmath + Intbiology+ Intchemisty + Intphysics)/5;
       if (avarage >=90){
           textView.setText("Percentage  "+ avarage +" %" + "\n Grade A+");
       } else if (avarage >= 80 && avarage < 90) {
           textView.setText("Percentage  "+ avarage +" %" + "\n Grade B");
       }
       else if (avarage >= 70 && avarage < 80) {
           textView.setText("Percentage  "+ avarage +" %" + "\n Grade C");
       }
       else if (avarage >= 60 && avarage < 70) {
           textView.setText("Percentage  "+ avarage +" %" + "\n Grade D");
       }
       else if (avarage >= 40 && avarage < 60) {
           textView.setText("Percentage  "+ avarage +" %" + "\n Grade E");
       }
       else {
           textView.setText("Percentage  "+ avarage +" %" + "\n Grade F");
       }

   });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}