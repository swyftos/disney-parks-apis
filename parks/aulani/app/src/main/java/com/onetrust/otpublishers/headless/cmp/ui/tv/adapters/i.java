package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class i extends RecyclerView.Adapter<a> {
    public final JSONArray a;
    public final String b;
    public final Context c;
    public final int d;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tv_vd_purpose_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
        }

        public final TextView a() {
            return this.a;
        }
    }

    public i(JSONArray jSONArray, String str, Context context, int i) {
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = jSONArray;
        this.b = str;
        this.c = context;
        this.d = i;
    }

    public final void a(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        aVar.setIsRecyclable(false);
        try {
            aVar.a().setText(this.a.getJSONObject(aVar.getAdapterPosition()).getString("name"));
            aVar.a().setTextColor(Color.parseColor(this.b));
            com.onetrust.otpublishers.headless.UI.Helper.i.a(aVar.a(), this.b);
            b(aVar);
        } catch (Exception e) {
            OTLogger.c("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public final void b(a aVar) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.c)) {
            View view = ((RecyclerView.ViewHolder) aVar).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            int i = this.d;
            if (i == -1) {
                i = R.id.tv_btn_vl_confirm;
            }
            com.onetrust.otpublishers.headless.UI.Helper.k.b(view, i);
            View view2 = ((RecyclerView.ViewHolder) aVar).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            com.onetrust.otpublishers.headless.UI.Helper.k.a(view2, R.id.vl_focus_redirector);
            if (aVar.getAdapterPosition() == this.a.length() - 1) {
                View view3 = ((RecyclerView.ViewHolder) aVar).itemView;
                view3.setNextFocusDownId(view3.getId());
                View view4 = ((RecyclerView.ViewHolder) aVar).itemView;
                view4.setNextFocusForwardId(view4.getId());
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
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_details_purpose_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
