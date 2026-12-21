package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class l extends RecyclerView.Adapter<a> {
    public final Context a;
    public final JSONArray b;
    public final String c;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final RelativeLayout b;
        public final View c;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.iab_illustration_purpose_item);
            this.b = (RelativeLayout) view.findViewById(R$id.iab_illustration_item_header);
            this.c = view.findViewById(R$id.iab_illustration_purpose_item_divider);
        }
    }

    public l(Context context, JSONArray jSONArray, String str) {
        this.a = context;
        this.b = jSONArray;
        this.c = str;
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        aVar.setIsRecyclable(false);
        if (i == 0) {
            try {
                aVar.c.setVisibility(8);
            } catch (Exception e) {
                com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
                return;
            }
        }
        aVar.b.setVisibility(0);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(this.a, aVar.a, this.b.getString(i), com.onetrust.otpublishers.headless.Internal.Helper.k.a(this.a));
        aVar.a.setTextColor(Color.parseColor(this.c));
        aVar.c.setBackgroundColor(Color.parseColor(this.c));
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            aVar.b.setFocusable(true);
            aVar.b.setFocusableInTouchMode(true);
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_iab_illustration_details_purpose_tv_item, viewGroup, false));
    }
}
