package com.onetrust.otpublishers.headless.UI.fragment;

import android.widget.RelativeLayout;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends Lambda implements Function1<com.onetrust.otpublishers.headless.UI.DataModels.a, Unit> {
    public final /* synthetic */ i0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(i0 i0Var) {
        super(1);
        this.l = i0Var;
    }

    public final Object invoke(Object obj) {
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar = (com.onetrust.otpublishers.headless.UI.DataModels.a) obj;
        i0 i0Var = this.l;
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = aVar.t;
        i0.a aVar2 = i0.l;
        i0Var.w0(wVar);
        i0 i0Var2 = this.l;
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar2 = aVar.t;
        com.onetrust.otpublishers.headless.databinding.a aVar3 = i0Var2.h0().b;
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, wVar2.b)) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(3, aVar3.y.getId());
            layoutParams.addRule(2, aVar3.n.getId());
            aVar3.u.setLayoutParams(layoutParams);
            int dimensionPixelSize = i0Var2.getResources().getConfiguration().orientation == 2 ? i0Var2.getResources().getDimensionPixelSize(mi0.b.ot_button_layout_padding) : i0Var2.getResources().getDimensionPixelSize(mi0.b.ot_margin_very_small);
            int dimensionPixelSize2 = i0Var2.getResources().getDimensionPixelSize(mi0.b.ot_margin_text);
            aVar3.n.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, dimensionPixelSize);
        }
        i0.q0(this.l, aVar.t);
        i0 i0Var3 = this.l;
        Intrinsics.checkNotNull(aVar);
        i0.p0(i0Var3, aVar, aVar.t, aVar.u);
        i0.y0(this.l, aVar, aVar.t, aVar.u);
        return Unit.INSTANCE;
    }
}
