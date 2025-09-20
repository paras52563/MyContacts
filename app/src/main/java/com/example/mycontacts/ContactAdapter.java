package com.example.mycontacts;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.telephony.SmsManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class ContactAdapter extends BaseAdapter {

    private Context context;
    private List<Contact> contactList;

    public ContactAdapter(Context context, List<Contact> contactList) {
        this.context = context;
        this.contactList = contactList;
    }

    @Override
    public int getCount() {
        return contactList.size();
    }

    @Override
    public Object getItem(int i) {
        return contactList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view1= LayoutInflater.from(context).inflate(R.layout.item_contact, viewGroup, false);

        TextView txtName = view1.findViewById(R.id.txtName);
        TextView txtPhone = view1.findViewById(R.id.txtPhone);
        ImageView btnCall = view1.findViewById(R.id.btnCall);
        ImageView btnSms = view1.findViewById(R.id.btnSms);

        Contact contact = contactList.get(i);
        txtName.setText(contact.getName());
        txtPhone.setText(contact.getPhone());

        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:" + contact.getPhone()));
            context.startActivity(intent);
        });

        btnSms.setOnClickListener(v -> {
            try {
                SmsManager smsManager = SmsManager.getDefault();
                smsManager.sendTextMessage(contact.getPhone(), null, "Hello from Contacts App!", null, null);
                Toast.makeText(context, "SMS Sent", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(context, "SMS Failed", Toast.LENGTH_SHORT).show();
            }
        });

        return view1;
    }

    public void updateList(List<Contact> filteredList) {
        contactList = filteredList;
        notifyDataSetChanged();
    }
}

