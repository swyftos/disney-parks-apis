package com.onetrust.otpublishers.headless.cmp.ui;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.UI.Helper.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public static void a(String str, boolean z, View view) {
        Intrinsics.checkNotNullParameter(str, "logTag");
        Intrinsics.checkNotNullParameter(view, "view");
        OTLogger.a(str, "useRTL: " + z);
        if (z) {
            view.setLayoutDirection(1);
        }
    }

    public static void a(TextView textView, OTConfiguration oTConfiguration, u uVar) {
        Typeface otTypeFaceMap;
        String str;
        Intrinsics.checkNotNullParameter(textView, "viewOtLogo");
        if (uVar != null) {
            if (!uVar.j) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            C c = uVar.A;
            Intrinsics.checkNotNullExpressionValue(c, "getSummaryTitleDescriptionTextProperty(...)");
            textView.setTextColor(b.a(-7829368, c.c));
            String str2 = c.a.b;
            if (str2 != null && str2.length() != 0 && (str = c.a.b) != null) {
                textView.setTextSize(Float.parseFloat(str));
            }
            i iVar = c.a;
            String str3 = iVar.d;
            if (!d.d(str3) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) != null) {
                textView.setTypeface(otTypeFaceMap);
            } else {
                int iA = i.a(textView, iVar.c);
                if (!d.d(iVar.a)) {
                    textView.setTypeface(Typeface.create(iVar.a, iA));
                } else {
                    l.a(textView, iA);
                }
            }
            if (I.b(textView.getContext())) {
                textView.setTextAlignment(6);
                return;
            } else {
                textView.setTextAlignment(4);
                return;
            }
        }
        textView.setVisibility(8);
    }
}
