package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.R;
import org.json.JSONArray;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class k extends RecyclerView.Adapter<a> {
    public final Context a;
    public final JSONArray b;
    public final String c;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_vd_purpose_item);
        }
    }

    public k(Context context, String str, JSONArray jSONArray) {
        this.b = jSONArray;
        this.c = str;
        this.a = context;
    }

    public final void a(RecyclerView.ViewHolder viewHolder) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            viewHolder.itemView.setNextFocusRightId(R.id.tv_btn_vl_confirm);
            viewHolder.itemView.setNextFocusLeftId(R.id.vl_focus_redirector);
            if (viewHolder.getAdapterPosition() == this.b.length() - 1) {
                View view = viewHolder.itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = viewHolder.itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
        }
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        aVar.setIsRecyclable(false);
        try {
            aVar.a.setText(this.b.getJSONObject(aVar.getAdapterPosition()).getString("name"));
            aVar.a.setTextColor(Color.parseColor(this.c));
            com.onetrust.otpublishers.headless.UI.Helper.i.a(aVar.a, this.c);
            a(aVar);
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_details_purpose_item, viewGroup, false));
    }
}
