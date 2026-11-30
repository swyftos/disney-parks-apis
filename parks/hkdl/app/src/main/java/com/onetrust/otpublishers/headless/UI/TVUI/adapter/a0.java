package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONArray;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class a0 extends RecyclerView.h<a> {
    public final Context a;
    public final JSONArray b;
    public final String c;

    public static class a extends RecyclerView.f0 {
        public final TextView a;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(nh0.d.X6);
        }
    }

    public a0(Context context, String str, JSONArray jSONArray) {
        this.b = jSONArray;
        this.c = str;
        this.a = context;
    }

    public final void I(RecyclerView.f0 f0Var) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            f0Var.itemView.setNextFocusRightId(nh0.d.U5);
            f0Var.itemView.setNextFocusLeftId(nh0.d.X7);
            if (f0Var.getAdapterPosition() == this.b.length() - 1) {
                View view = f0Var.itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = f0Var.itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
        }
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        a aVar = (a) f0Var;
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

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.L, viewGroup, false));
    }
}
