package com.onetrust.otpublishers.headless.UI.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.google.android.material.tabs.TabLayout;
import com.onetrust.otpublishers.headless.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class v implements TabLayout.OnTabSelectedListener {
    public final /* synthetic */ u a;
    public final /* synthetic */ com.onetrust.otpublishers.headless.UI.DataModels.m b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ViewGroup d;

    public v(u uVar, com.onetrust.otpublishers.headless.UI.DataModels.m mVar, int i, ViewGroup viewGroup) {
        this.a = uVar;
        this.b = mVar;
        this.c = i;
        this.d = viewGroup;
    }

    public final void onTabReselected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    public final void onTabSelected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Context context = this.a.getContext();
        if (context != null) {
            int i = this.c;
            ViewGroup viewGroup = this.d;
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.ot_tab_button_bg);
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

    public final void onTabUnselected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Context context = this.a.getContext();
        if (context != null) {
            ViewGroup viewGroup = this.d;
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.ot_tab_button_bg);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setTint(0);
            }
            viewGroup.getChildAt(tab.getPosition()).setBackground(drawableMutate);
        }
    }
}
