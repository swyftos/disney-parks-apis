package com.onetrust.otpublishers.headless.UI.TVUI.adapter;

import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends RecyclerView.h<a> {
    public final Context a;
    public final JSONArray b;
    public final String c;

    public static class a extends RecyclerView.g0 {
        public final TextView a;
        public final RelativeLayout b;
        public final View c;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.iab_illustration_purpose_item);
            this.b = (RelativeLayout) view.findViewById(mi0.d.iab_illustration_item_header);
            this.c = view.findViewById(mi0.d.iab_illustration_purpose_item_divider);
        }
    }

    public d(Context context, String str, JSONArray jSONArray) {
        this.a = context;
        this.b = jSONArray;
        this.c = str;
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        a aVar = (a) g0Var;
        aVar.setIsRecyclable(false);
        if (i == 0) {
            try {
                aVar.c.setVisibility(8);
            } catch (Exception e) {
                com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
                return;
            }
        }
        aVar.b.setVisibility(0);
        com.onetrust.otpublishers.headless.UI.Helper.m.z(this.a, aVar.a, this.b.getString(i));
        aVar.a.setTextColor(Color.parseColor(this.c));
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService2 = context.getSystemService("uimode");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
            if (((UiModeManager) systemService2).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                aVar.b.setFocusable(true);
                aVar.b.setFocusableInTouchMode(true);
            }
        }
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_iab_illustration_details_purpose_tv_item, viewGroup, false));
    }
}
