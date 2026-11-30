package com.onetrust.otpublishers.headless.UI.fragment;

import android.content.Context;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.tabs.TabLayout;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class c extends Lambda implements Function1<com.onetrust.otpublishers.headless.UI.DataModels.m, Unit> {
    public final /* synthetic */ v2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(v2 v2Var) {
        super(1);
        this.l = v2Var;
    }

    public final Object invoke(Object obj) {
        Unit unit;
        com.onetrust.otpublishers.headless.UI.DataModels.m mVar = (com.onetrust.otpublishers.headless.UI.DataModels.m) obj;
        v2 v2Var = this.l;
        Intrinsics.checkNotNull(mVar);
        v2.a aVar = v2.p;
        v2Var.S(mVar);
        v2 v2Var2 = this.l;
        com.onetrust.otpublishers.headless.databinding.i iVar = v2Var2.R().b;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = v2Var2.e;
        RelativeLayout relativeLayout = iVar.f;
        Context contextRequireContext = v2Var2.requireContext();
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.o(relativeLayout, contextRequireContext);
        OTConfiguration oTConfiguration = v2Var2.d;
        if (oTConfiguration != null) {
            boolean zIsShowConfirmMyChoice = oTConfiguration.isShowConfirmMyChoice();
            Button button = iVar.k;
            Intrinsics.checkNotNullExpressionValue(button, "vendorsConfirmChoicesBtn");
            button.setVisibility(zIsShowConfirmMyChoice ? 0 : 8);
            RelativeLayout relativeLayout2 = iVar.f;
            Intrinsics.checkNotNullExpressionValue(relativeLayout2, "footerLayout");
            relativeLayout2.setVisibility(!zIsShowConfirmMyChoice ? 4 : 0);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            Button button2 = iVar.k;
            Intrinsics.checkNotNullExpressionValue(button2, "vendorsConfirmChoicesBtn");
            button2.setVisibility(8);
            RelativeLayout relativeLayout3 = iVar.f;
            Intrinsics.checkNotNullExpressionValue(relativeLayout3, "footerLayout");
            relativeLayout3.setVisibility(4);
        }
        String strR = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var2.b.getValue()).r();
        iVar.l.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, strR));
        iVar.f.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, strR));
        iVar.m.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, mVar.e));
        iVar.g.setLayoutManager(new LinearLayoutManager(v2Var2.requireContext()));
        com.onetrust.otpublishers.headless.databinding.i iVar2 = v2Var2.R().b;
        if (com.onetrust.otpublishers.headless.Internal.Helper.k0.h(((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var2.b.getValue()).b.B())) {
            boolean zC = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var2.b.getValue()).b.C();
            boolean zH = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var2.b.getValue()).b.c.h();
            TabLayout tabLayout = iVar2.i;
            Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
            tabLayout.setVisibility((zC || zH) ? 0 : 8);
        }
        this.l.k0(mVar);
        this.l.q0(mVar);
        v2.X(this.l, mVar);
        v2 v2Var3 = this.l;
        TextView textView = v2Var3.R().b.b;
        com.onetrust.otpublishers.headless.UI.UIProperty.a0 a0Var = mVar.u;
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, a0Var.a.c));
        Intrinsics.checkNotNull(textView);
        com.onetrust.otpublishers.headless.UI.extensions.n.j(textView, a0Var.a.a.b);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = a0Var.a.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.n.d(textView, nVar, v2Var3.d);
        textView.setText(a0Var.a.e);
        textView.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var3.b.getValue()).r()));
        androidx.core.view.r0.o0(textView, true);
        v2 v2Var4 = this.l;
        TextView textView2 = v2Var4.R().b.j;
        textView2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var4.b.getValue()).r()));
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = mVar.v;
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.UI.extensions.n.b(textView2, cVar, mVar.l, v2Var4.d, false, 8);
        v2.m0(this.l, mVar);
        return Unit.INSTANCE;
    }
}
