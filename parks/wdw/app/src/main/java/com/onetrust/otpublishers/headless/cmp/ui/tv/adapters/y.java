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
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends RecyclerView.h<a> {

    @NotNull
    public final JSONArray a;

    @NotNull
    public final String b;

    @NotNull
    public final Context c;

    public static final class a extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.tv_vd_purpose_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
        }

        @NotNull
        public final TextView c() {
            return this.a;
        }
    }

    public y(@NotNull Context context, @NotNull String str, @NotNull JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = jSONArray;
        this.b = str;
        this.c = context;
    }

    public final void b0(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        aVar.setIsRecyclable(false);
        try {
            aVar.c().setText(this.a.getJSONObject(aVar.getAdapterPosition()).getString("name"));
            aVar.c().setTextColor(Color.parseColor(this.b));
            com.onetrust.otpublishers.headless.UI.Helper.j.d(aVar.c(), this.b);
            c0(aVar);
        } catch (Exception e) {
            OTLogger.g("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public final void c0(a aVar) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.c)) {
            ((RecyclerView.g0) aVar).itemView.setNextFocusRightId(mi0.d.tv_btn_vl_confirm);
            ((RecyclerView.g0) aVar).itemView.setNextFocusLeftId(mi0.d.vl_focus_redirector);
            if (aVar.getAdapterPosition() == this.a.length() - 1) {
                View view = ((RecyclerView.g0) aVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.g0) aVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
        }
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        b0((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_details_purpose_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
