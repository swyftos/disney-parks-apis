package com.onetrust.otpublishers.headless.UI.fragment;

import android.widget.RelativeLayout;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import com.onetrust.otpublishers.headless.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0207c extends Lambda implements Function1<com.onetrust.otpublishers.headless.UI.DataModels.a, Unit> {
    public final /* synthetic */ C0206b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0207c(C0206b c0206b) {
        super(1);
        this.a = c0206b;
    }

    public final Object invoke(Object obj) {
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar = (com.onetrust.otpublishers.headless.UI.DataModels.a) obj;
        C0206b c0206b = this.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar = aVar.t;
        C0206b.a aVar2 = C0206b.l;
        c0206b.b(rVar);
        C0206b c0206b2 = this.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar2 = aVar.t;
        com.onetrust.otpublishers.headless.databinding.a aVar3 = c0206b2.a().b;
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, rVar2.b)) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(3, aVar3.y.getId());
            layoutParams.addRule(2, aVar3.n.getId());
            aVar3.u.setLayoutParams(layoutParams);
            int dimensionPixelSize = c0206b2.getResources().getConfiguration().orientation == 2 ? c0206b2.getResources().getDimensionPixelSize(R.dimen.ot_button_layout_padding) : c0206b2.getResources().getDimensionPixelSize(R.dimen.ot_margin_very_small);
            int dimensionPixelSize2 = c0206b2.getResources().getDimensionPixelSize(R.dimen.ot_margin_text);
            aVar3.n.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, dimensionPixelSize);
        }
        C0206b.a(this.a, aVar.t);
        C0206b c0206b3 = this.a;
        Intrinsics.checkNotNull(aVar);
        C0206b.a(c0206b3, aVar, aVar.t, aVar.u);
        C0206b.b(this.a, aVar, aVar.t, aVar.u);
        return Unit.INSTANCE;
    }
}
