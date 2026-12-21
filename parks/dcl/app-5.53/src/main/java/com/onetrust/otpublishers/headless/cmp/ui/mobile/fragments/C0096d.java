package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.widget.RelativeLayout;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import com.onetrust.otpublishers.headless.R$dimen;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class C0096d extends Lambda implements Function1<com.onetrust.otpublishers.headless.cmp.ui.datamodels.a, Unit> {
    public final /* synthetic */ C0094b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0096d(C0094b c0094b) {
        super(1);
        this.a = c0094b;
    }

    public final Object invoke(Object obj) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) obj;
        C0094b c0094b = this.a;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar = aVar.t;
        C0094b.a aVar2 = C0094b.l;
        c0094b.b(rVar);
        C0094b c0094b2 = this.a;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar2 = aVar.t;
        com.onetrust.otpublishers.headless.databinding.a aVar3 = c0094b2.a().b;
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, rVar2.b)) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(3, aVar3.y.getId());
            layoutParams.addRule(2, aVar3.n.getId());
            aVar3.u.setLayoutParams(layoutParams);
            int dimensionPixelSize = c0094b2.getResources().getConfiguration().orientation == 2 ? c0094b2.getResources().getDimensionPixelSize(R$dimen.ot_button_layout_padding) : c0094b2.getResources().getDimensionPixelSize(R$dimen.ot_margin_very_small);
            int dimensionPixelSize2 = c0094b2.getResources().getDimensionPixelSize(R$dimen.ot_margin_text);
            aVar3.n.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, dimensionPixelSize);
        }
        C0094b.a(this.a, aVar.t);
        C0094b c0094b3 = this.a;
        Intrinsics.checkNotNull(aVar);
        C0094b.a(c0094b3, aVar, aVar.t, aVar.u);
        C0094b.b(this.a, aVar, aVar.t, aVar.u);
        return Unit.INSTANCE;
    }
}
