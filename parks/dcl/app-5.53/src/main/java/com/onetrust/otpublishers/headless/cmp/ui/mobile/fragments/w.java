package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.google.android.material.tabs.TabLayout;
import com.onetrust.otpublishers.headless.R$drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class w implements TabLayout.OnTabSelectedListener {
    public final /* synthetic */ v a;
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.ui.datamodels.o b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ViewGroup d;

    public w(v vVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar, int i, ViewGroup viewGroup) {
        this.a = vVar;
        this.b = oVar;
        this.c = i;
        this.d = viewGroup;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Context context = this.a.getContext();
        if (context != null) {
            int i = this.c;
            ViewGroup viewGroup = this.d;
            Drawable drawable = ContextCompat.getDrawable(context, R$drawable.ot_tab_button_bg);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setTint(i);
            }
            viewGroup.getChildAt(tab.getPosition()).setBackground(drawableMutate);
        }
        Object tag = tab.getTag();
        if (Intrinsics.areEqual(tag, 0)) {
            this.a.e(this.b);
        } else if (Intrinsics.areEqual(tag, 1)) {
            this.a.b();
        } else if (Intrinsics.areEqual(tag, 2)) {
            this.a.d(this.b);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Context context = this.a.getContext();
        if (context != null) {
            ViewGroup viewGroup = this.d;
            Drawable drawable = ContextCompat.getDrawable(context, R$drawable.ot_tab_button_bg);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setTint(0);
            }
            viewGroup.getChildAt(tab.getPosition()).setBackground(drawableMutate);
        }
    }
}
