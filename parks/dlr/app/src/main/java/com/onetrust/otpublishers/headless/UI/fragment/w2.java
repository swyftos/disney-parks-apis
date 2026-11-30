package com.onetrust.otpublishers.headless.UI.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.google.android.material.tabs.TabLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class w2 implements TabLayout.d {
    public final /* synthetic */ v2 a;
    public final /* synthetic */ com.onetrust.otpublishers.headless.UI.DataModels.m b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ViewGroup d;

    public w2(v2 v2Var, com.onetrust.otpublishers.headless.UI.DataModels.m mVar, int i, ViewGroup viewGroup) {
        this.a = v2Var;
        this.b = mVar;
        this.c = i;
        this.d = viewGroup;
    }

    public final void onTabReselected(@NotNull TabLayout.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "tab");
    }

    public final void onTabSelected(@NotNull TabLayout.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "tab");
        Context context = this.a.getContext();
        if (context != null) {
            int i = this.c;
            ViewGroup viewGroup = this.d;
            Drawable drawable = androidx.core.content.a.getDrawable(context, tg0.c.e);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setTint(i);
            }
            viewGroup.getChildAt(fVar.g()).setBackground(drawableMutate);
        }
        Object objI = fVar.i();
        if (Intrinsics.areEqual(objI, 0)) {
            this.a.v0(this.b);
        } else if (Intrinsics.areEqual(objI, 1)) {
            this.a.j0();
        } else if (Intrinsics.areEqual(objI, 2)) {
            this.a.t0(this.b);
        }
    }

    public final void onTabUnselected(@NotNull TabLayout.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "tab");
        Context context = this.a.getContext();
        if (context != null) {
            ViewGroup viewGroup = this.d;
            Drawable drawable = androidx.core.content.a.getDrawable(context, tg0.c.e);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setTint(0);
            }
            viewGroup.getChildAt(fVar.g()).setBackground(drawableMutate);
        }
    }
}
