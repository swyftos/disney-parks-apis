package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONArray;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class a0 extends RecyclerView.h<a> {
    public final Context a;
    public final JSONArray b;
    public final String c;

    public static class a extends RecyclerView.g0 {
        public final TextView a;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(tg0.d.X6);
        }
    }

    public a0(Context context, String str, JSONArray jSONArray) {
        this.b = jSONArray;
        this.c = str;
        this.a = context;
    }

    public final void I(RecyclerView.g0 g0Var) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            g0Var.itemView.setNextFocusRightId(tg0.d.U5);
            g0Var.itemView.setNextFocusLeftId(tg0.d.X7);
            if (g0Var.getAdapterPosition() == this.b.length() - 1) {
                View view = g0Var.itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = g0Var.itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
        }
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        a aVar = (a) g0Var;
        aVar.setIsRecyclable(false);
        try {
            aVar.a.setText(this.b.getJSONObject(aVar.getAdapterPosition()).getString("name"));
            aVar.a.setTextColor(Color.parseColor(this.c));
            com.onetrust.otpublishers.headless.UI.Helper.j.d(aVar.a, this.c);
            I(aVar);
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(tg0.e.L, viewGroup, false));
    }
}
