package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class i extends RecyclerView.Adapter<a> {
    public JSONArray a;
    public final String b;
    public final Context c;
    public final int d;
    public final boolean e;
    public final int f;
    public final boolean g;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.tv_vd_purpose_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
        }

        public final TextView a() {
            return this.a;
        }
    }

    public i(JSONArray jSONArray, String str, Context context, int i, boolean z, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = jSONArray;
        this.b = str;
        this.c = context;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = z2;
    }

    public final void a(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        try {
            String string = this.a.getJSONObject(aVar.getAdapterPosition()).getString("name");
            aVar.a().setText(string);
            ((RecyclerView.ViewHolder) aVar).itemView.setContentDescription(string);
            aVar.a().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, this.b));
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(aVar.a(), this.b);
            b(aVar);
        } catch (Exception e) {
            OTLogger.c("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public final void b(a aVar) {
        int i;
        if (com.onetrust.otpublishers.headless.accessibility.a.d(this.c)) {
            if (this.e) {
                View view = ((RecyclerView.ViewHolder) aVar).itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view, ((RecyclerView.ViewHolder) aVar).itemView.getId());
            } else {
                View view2 = ((RecyclerView.ViewHolder) aVar).itemView;
                Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                int i2 = this.d;
                if (i2 == -1) {
                    i2 = R$id.tv_btn_vl_confirm;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, i2);
            }
            View view3 = ((RecyclerView.ViewHolder) aVar).itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(view3, R$id.vl_focus_redirector);
            if (aVar.getAdapterPosition() == 0 && (i = this.f) != -1) {
                ((RecyclerView.ViewHolder) aVar).itemView.setNextFocusUpId(i);
            }
            if (aVar.getAdapterPosition() == this.a.length() - 1) {
                if (this.e) {
                    int iC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
                    View view4 = ((RecyclerView.ViewHolder) aVar).itemView;
                    if (iC == -1) {
                        iC = R$id.tv_btn_confirm;
                    }
                    view4.setNextFocusDownId(iC);
                } else if (this.g) {
                    View view5 = ((RecyclerView.ViewHolder) aVar).itemView;
                    view5.setNextFocusDownId(view5.getId());
                }
                View view6 = ((RecyclerView.ViewHolder) aVar).itemView;
                view6.setNextFocusForwardId(view6.getId());
            }
        }
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_details_purpose_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
