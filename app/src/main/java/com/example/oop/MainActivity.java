package com.example.oop;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        User myUser = new StudentUser(
                "tawan seankham",
                "tawan.s68@psru.ac.th",
                "6815247006"
        );
        User staffUser = new StaffUser("wanarat", "wanarat@email.com", "Computer avd");

        Log.d("NoteApp", "ข้อมูลผู้ใช้งาน");
        myUser.showInfo();
        staffUser.showInfo();
        TextNote textNote = new TextNote("บันทึกการเรียน", "วันนี้เรียนเรื่องหลักการ OOP ใน Android Studio");
        CheckListNote todoList = new CheckListNote("สิ่งที่ต้องทำ");
        todoList.addItem("ออกแบบ Class ตามหลัก OOP");
        todoList.addItem("เขียนโค้ด Java และ Getter/Setter");
        todoList.addItem("ทดสอบการรันแอป");
        myUser.addNote(textNote);
        myUser.addNote(todoList);
        myUser.displayAllNotes();
    }
}
