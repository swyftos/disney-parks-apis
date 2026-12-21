package com.onetrust.otpublishers.headless.cmp.ui;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.onetrust.otpublishers.headless.Internal.Helper.k;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
            if (!uVar.i) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            C c = uVar.y;
            Intrinsics.checkNotNullExpressionValue(c, "getSummaryTitleDescriptionTextProperty(...)");
            textView.setTextColor(b.a(-7829368, c.c));
            String str2 = c.a.b;
            if (str2 != null && str2.length() != 0 && (str = c.a.b) != null) {
                textView.setTextSize(Float.parseFloat(str));
            }
            i iVar = c.a;
            String str3 = iVar.d;
            if (!d.a(str3) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) != null) {
                textView.setTypeface(otTypeFaceMap);
            } else {
                int iA = i.a(textView, iVar.c);
                if (!d.a(iVar.a)) {
                    textView.setTypeface(Typeface.create(iVar.a, iA));
                } else {
                    textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
                }
            }
            if (k.a(textView.getContext())) {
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
