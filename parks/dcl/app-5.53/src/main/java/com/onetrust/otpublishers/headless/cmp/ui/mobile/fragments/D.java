package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.tabs.TabLayout;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class D extends Lambda implements Function1<com.onetrust.otpublishers.headless.cmp.ui.datamodels.o, Unit> {
    public final /* synthetic */ v a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(v vVar) {
        super(1);
        this.a = vVar;
    }

    public final Object invoke(Object obj) {
        Unit unit;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.o) obj;
        v vVar = this.a;
        Intrinsics.checkNotNull(oVar);
        v.a aVar = v.n;
        vVar.a(oVar);
        v vVar2 = this.a;
        com.onetrust.otpublishers.headless.databinding.i iVar = vVar2.a().b;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = vVar2.e;
        RelativeLayout relativeLayout = iVar.f;
        Context contextRequireContext = vVar2.requireContext();
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(relativeLayout, contextRequireContext);
        OTConfiguration oTConfiguration = vVar2.d;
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
        String strA = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar2.b.getValue()).a();
        iVar.l.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, strA));
        iVar.f.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, strA));
        iVar.m.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, oVar.e));
        iVar.g.setLayoutManager(new LinearLayoutManager(vVar2.requireContext()));
        com.onetrust.otpublishers.headless.databinding.i iVar2 = vVar2.a().b;
        if (oVar.y) {
            com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar2.b.getValue();
            boolean zA = cVar.b.a((ContextWrapper) cVar.getApplication());
            boolean z = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar2.b.getValue()).a.c.a.b().getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
            TabLayout tabLayout = iVar2.i;
            Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
            tabLayout.setVisibility((zA || z) ? 0 : 8);
        }
        this.a.b(oVar);
        this.a.c(oVar);
        v.a(this.a, oVar);
        v vVar3 = this.a;
        TextView textView = vVar3.a().b.b;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.v vVar4 = oVar.u;
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, vVar4.a.c));
        Intrinsics.checkNotNull(textView);
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.d(textView, vVar4.a.a.b);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar3 = vVar4.a.a;
        Intrinsics.checkNotNullExpressionValue(iVar3, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView, iVar3, vVar3.d);
        textView.setText(vVar4.a.e);
        textView.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar3.b.getValue()).a()));
        ViewCompat.setAccessibilityHeading(textView, true);
        v vVar5 = this.a;
        TextView textView2 = vVar5.a().b.j;
        textView2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar5.b.getValue()).a()));
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c = oVar.v;
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView2, c, oVar.l, vVar5.d, false, 8);
        v.b(this.a, oVar);
        return Unit.INSTANCE;
    }
}
