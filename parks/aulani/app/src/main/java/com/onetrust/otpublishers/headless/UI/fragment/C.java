package com.onetrust.otpublishers.headless.UI.fragment;

import android.content.Context;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.tabs.TabLayout;
import com.onetrust.otpublishers.headless.Internal.Helper.C0167q;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C extends Lambda implements Function1<com.onetrust.otpublishers.headless.UI.DataModels.m, Unit> {
    public final /* synthetic */ u a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(u uVar) {
        super(1);
        this.a = uVar;
    }

    public final Object invoke(Object obj) {
        Unit unit;
        com.onetrust.otpublishers.headless.UI.DataModels.m mVar = (com.onetrust.otpublishers.headless.UI.DataModels.m) obj;
        u uVar = this.a;
        Intrinsics.checkNotNull(mVar);
        u.a aVar = u.p;
        uVar.a(mVar);
        u uVar2 = this.a;
        com.onetrust.otpublishers.headless.databinding.i iVar = uVar2.a().b;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = uVar2.e;
        RelativeLayout relativeLayout = iVar.f;
        Context contextRequireContext = uVar2.requireContext();
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(relativeLayout, contextRequireContext);
        OTConfiguration oTConfiguration = uVar2.d;
        int i = 0;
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
        String strA = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar2.b.getValue()).a();
        iVar.l.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, strA));
        iVar.f.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, strA));
        iVar.m.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, mVar.e));
        iVar.g.setLayoutManager(new LinearLayoutManager(uVar2.requireContext()));
        com.onetrust.otpublishers.headless.databinding.i iVar2 = uVar2.a().b;
        if (C0167q.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar2.b.getValue()).a.l())) {
            boolean zM = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar2.b.getValue()).a.m();
            boolean zB = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar2.b.getValue()).a.c.b();
            TabLayout tabLayout = iVar2.i;
            Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
            if (!zM && !zB) {
                i = 8;
            }
            tabLayout.setVisibility(i);
        }
        this.a.b(mVar);
        this.a.c(mVar);
        u.a(this.a, mVar);
        u uVar3 = this.a;
        TextView textView = uVar3.a().b.b;
        com.onetrust.otpublishers.headless.UI.UIProperty.v vVar = mVar.u;
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, vVar.a.c));
        Intrinsics.checkNotNull(textView);
        com.onetrust.otpublishers.headless.UI.extensions.m.d(textView, vVar.a.a.b);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar3 = vVar.a.a;
        Intrinsics.checkNotNullExpressionValue(iVar3, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView, iVar3, uVar3.d);
        textView.setText(vVar.a.e);
        textView.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar3.b.getValue()).a()));
        ViewCompat.setAccessibilityHeading(textView, true);
        u uVar4 = this.a;
        TextView textView2 = uVar4.a().b.j;
        textView2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar4.b.getValue()).a()));
        com.onetrust.otpublishers.headless.UI.UIProperty.C c = mVar.v;
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView2, c, mVar.l, uVar4.d, false, 8);
        u.b(this.a, mVar);
        return Unit.INSTANCE;
    }
}
