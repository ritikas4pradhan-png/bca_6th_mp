package com.example.myapplication.practice.dialogs;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.R;

public class MyDialogActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_dialog);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button customButton=findViewById(R.id.btn_custom);
        customButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            Dialog myDialog=new Dialog(MyDialogActivity.this);
            myDialog.setContentView(R.layout.activity_customdialogbox);
            //start referencing views
                Button btnLike=myDialog.findViewById(R.id.btnLike);
                Button btnDislike=myDialog.findViewById(R.id.btnDislike);
                btnLike.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Toast.makeText(MyDialogActivity.this, "Lets go",
                                Toast.LENGTH_SHORT).show();
                        myDialog.dismiss();
                    }
                });
                btnDislike.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Toast.makeText(MyDialogActivity.this, "No i can't go",
                                Toast.LENGTH_SHORT).show();
                        myDialog.dismiss();
                    }
                });
            myDialog.show();
            }
        });
       Button btnShowDialog = findViewById(R.id.btn_show_dialog);
       btnShowDialog.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               //todo:write dialog box code here
              AlertDialog.Builder dialog=new AlertDialog.Builder(MyDialogActivity.this);
              dialog.setTitle("Dialog's title");
              dialog.setCancelable(false);
              dialog.setMessage("Today's dialog class");
              dialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                  @Override
                  public void onClick(DialogInterface dialog, int which) {
                      //todo:
                      Toast.makeText(MyDialogActivity.this,
                              "Class vayo",Toast.LENGTH_SHORT).show();
                      dialog.cancel();
                  }
              });
              dialog.setNegativeButton("No", new DialogInterface.OnClickListener() {
                  @Override
                  public void onClick(DialogInterface dialog, int which) {
                      dialog.cancel();
                  }
              });
              dialog.setNeutralButton("Maybe", new DialogInterface.OnClickListener() {
                  @Override
                  public void onClick(DialogInterface dialog, int which) {
                      dialog.cancel();
                  }
              });
              dialog.show();
           }
       });
    }
}