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

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class c extends Lambda implements Function1<com.onetrust.otpublishers.headless.UI.DataModels.m, Unit> {
    public final /* synthetic */ v2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(v2 v2Var) {
        super(1);
        this.a = v2Var;
    }

    public final Object invoke(Object obj) {
        Unit unit;
        com.onetrust.otpublishers.headless.UI.DataModels.m mVar = (com.onetrust.otpublishers.headless.UI.DataModels.m) obj;
        v2 v2Var = this.a;
        Intrinsics.checkNotNull(mVar);
        v2.a aVar = v2.p;
        v2Var.q2(mVar);
        v2 v2Var2 = this.a;
        com.onetrust.otpublishers.headless.databinding.i iVar = v2Var2.p2().b;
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
        String strE = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var2.b.getValue()).E();
        iVar.l.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, strE));
        iVar.f.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, strE));
        iVar.m.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, mVar.e));
        iVar.g.setLayoutManager(new LinearLayoutManager(v2Var2.requireContext()));
        com.onetrust.otpublishers.headless.databinding.i iVar2 = v2Var2.p2().b;
        if (com.onetrust.otpublishers.headless.Internal.Helper.k0.h(((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var2.b.getValue()).a.B())) {
            boolean zC = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var2.b.getValue()).a.C();
            boolean zH = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var2.b.getValue()).a.c.h();
            TabLayout tabLayout = iVar2.i;
            Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
            tabLayout.setVisibility((zC || zH) ? 0 : 8);
        }
        this.a.F2(mVar);
        this.a.L2(mVar);
        v2.u2(this.a, mVar);
        v2 v2Var3 = this.a;
        TextView textView = v2Var3.p2().b.b;
        com.onetrust.otpublishers.headless.UI.UIProperty.a0 a0Var = mVar.u;
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, a0Var.a.c));
        Intrinsics.checkNotNull(textView);
        com.onetrust.otpublishers.headless.UI.extensions.n.j(textView, a0Var.a.a.b);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = a0Var.a.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.n.d(textView, nVar, v2Var3.d);
        textView.setText(a0Var.a.e);
        textView.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var3.b.getValue()).E()));
        androidx.core.view.q0.m0(textView, true);
        v2 v2Var4 = this.a;
        TextView textView2 = v2Var4.p2().b.j;
        textView2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var4.b.getValue()).E()));
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = mVar.v;
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.UI.extensions.n.b(textView2, cVar, mVar.l, v2Var4.d, false, 8);
        v2.H2(this.a, mVar);
        return Unit.INSTANCE;
    }
}
