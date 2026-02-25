package com.example.myroom_a193543.entities;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.text.DecimalFormat;

import com.example.myroom_a193543.R;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    DecimalFormat df = new DecimalFormat("0.00");
    Button btnSave,btnUpdate;
    EditText etName,etPrice;
    TextView tvFoodID;
    ListView lvFood;
    ArrayAdapter<String> FoodListAdapter;
    ArrayList<String> FoodsArray;
    ArrayList<Integer> FoodID;

    public static MyFoodDB myFoodDB;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnSave=findViewById(R.id.btn_save);
        btnUpdate=findViewById(R.id.btn_update);
        etName=findViewById(R.id.et_name);
        etPrice=findViewById(R.id.et_price);
        tvFoodID=findViewById(R.id.tv_food_id);
        lvFood=findViewById(R.id.lv_main);

        FoodListAdapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1);
        FoodsArray = new ArrayList<String>();
        FoodID = new ArrayList<Integer>();

        myFoodDB = Room.databaseBuilder(MainActivity.this,MyFoodDB.class,"FoodDB").build();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(editTextIsEmpty())
                    return;
                saveFood();
            }
        });
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(editTextIsEmpty())
                    return;
                updateFood();
            }
        });

        lvFood.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                tvFoodID.setText(FoodID.get(position).toString());
            }
        });
        lvFood.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(MainActivity.this);
                alertDialogBuilder.setTitle("Remove Food");
                alertDialogBuilder.setMessage("Are you sure you want to remove the Food: " + FoodID.get(position));
                alertDialogBuilder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        toast(getApplicationContext(), "Action Canceled");
                    }
                });
                alertDialogBuilder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Food food = new Food(Integer.parseInt(FoodID.get(position).toString()));
                        deleteFood(food);
                    }
                });
                alertDialogBuilder.show();
                return true;
            }
        });
    }

    public void saveFood(){

        new Thread(new Runnable() {
            @Override
            public void run() {

                Food Food = new Food(etName.getText().toString(),Float.parseFloat(etPrice.getText().toString()));
                myFoodDB.FoodDao().insertFood(Food);
                toast(getApplicationContext(),"Food Added");
                getAllFood();
            }
        }).start();

    }
    public void updateFood() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                Food food = new Food(Integer.parseInt(tvFoodID.getText().toString()), etName.getText().toString(), Float.parseFloat(etPrice.getText().toString()));

                myFoodDB.FoodDao().updateFood(food);
                toast(getApplicationContext(),"Food Updated");
                getAllFood();
            }
        }).start();

    }
    public void deleteFood(final Food fd){
        new Thread(new Runnable() {
            @Override
            public void run() {
                myFoodDB.FoodDao().deleteFood(fd);
                toast(getApplicationContext(),"Food Removed");
                getAllFood();
            }
        }).start();
    }
    public void getAllFood(){
        FoodID.clear();
        FoodsArray.clear();
        new Thread(new Runnable() {
            @Override
            public void run() {
                List<Food> foods = myFoodDB.FoodDao().getAllFood();
                String FoodInfor;
                for (Food food : foods) {
                    FoodInfor = "ID" + food.getFoodID() + "\nName: " + food.getFoodName() +"\n"+ "Price: RM" + df.format(food.getFoodPrice());
                    FoodsArray.add(FoodInfor);
                    FoodID.add(food.getFoodID());
                }
                showDataInListView();
            }

        }).start();
    }
    public void showDataInListView(){
        MainActivity.this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                FoodListAdapter.clear();
                FoodListAdapter.addAll(FoodsArray);
                lvFood.setAdapter(FoodListAdapter);
            }
        });
    }

    private boolean editTextIsEmpty() {
        if(TextUtils.isEmpty(etName.getText().toString())){
            etName.setError("Cannot be Empty");
        }
        if(TextUtils.isEmpty(etPrice.getText().toString())){
            etPrice.setError("Cannot be Empty");
        }
        if(TextUtils.isEmpty(etName.getText().toString())||TextUtils.isEmpty(etPrice.getText().toString())){
            return true;
        }else
            return false;
    }

    public void toast (final Context context, final String text){
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new Runnable() {

            @Override
            public void run() {
                Toast.makeText(context, text, Toast.LENGTH_SHORT).show();
            }
        });
    }
    @Override
    protected void onResume(){
        super.onResume();

        getAllFood();

    }
}