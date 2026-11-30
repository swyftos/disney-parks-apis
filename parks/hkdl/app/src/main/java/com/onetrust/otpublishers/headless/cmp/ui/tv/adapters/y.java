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
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class y extends RecyclerView.h<a> {
    public final JSONArray a;
    public final String b;
    public final Context c;

    public static final class a extends RecyclerView.f0 {
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(nh0.d.X6);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
        }

        public final TextView f() {
            return this.a;
        }
    }

    public y(Context context, String str, JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = jSONArray;
        this.b = str;
        this.c = context;
    }

    public final void I(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        aVar.setIsRecyclable(false);
        try {
            aVar.f().setText(this.a.getJSONObject(aVar.getAdapterPosition()).getString("name"));
            aVar.f().setTextColor(Color.parseColor(this.b));
            com.onetrust.otpublishers.headless.UI.Helper.j.d(aVar.f(), this.b);
            J(aVar);
        } catch (Exception e) {
            OTLogger.g("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public final void J(a aVar) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.c)) {
            ((RecyclerView.f0) aVar).itemView.setNextFocusRightId(nh0.d.U5);
            ((RecyclerView.f0) aVar).itemView.setNextFocusLeftId(nh0.d.X7);
            if (aVar.getAdapterPosition() == this.a.length() - 1) {
                View view = ((RecyclerView.f0) aVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.f0) aVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
        }
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        I((a) f0Var);
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.L, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
