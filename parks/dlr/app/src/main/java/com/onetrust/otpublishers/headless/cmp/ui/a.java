package com.onetrust.otpublishers.headless.cmp.ui;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.onetrust.otpublishers.headless.Internal.Helper.j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.UI.Helper.k;
import com.onetrust.otpublishers.headless.UI.UIProperty.c;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class a {
    public static void a(@NotNull TextView textView, @Nullable OTConfiguration oTConfiguration, @Nullable z zVar) {
        Typeface otTypeFaceMap;
        String str;
        Intrinsics.checkNotNullParameter(textView, "viewOtLogo");
        if (zVar == null) {
            textView.setVisibility(8);
            return;
        }
        if (!zVar.j) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        c cVar = zVar.A;
        Intrinsics.checkNotNullExpressionValue(cVar, "getSummaryTitleDescriptionTextProperty(...)");
        textView.setTextColor(b.b(-7829368, cVar.c));
        String str2 = cVar.a.b;
        if (str2 != null && str2.length() != 0 && (str = cVar.a.b) != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
        n nVar = cVar.a;
        String str3 = nVar.d;
        if (d.v(str3) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) == null) {
            int iA = n.a(textView, nVar.c);
            if (d.v(nVar.a)) {
                k.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(nVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (j.e(textView.getContext())) {
            textView.setTextAlignment(6);
        } else {
            textView.setTextAlignment(4);
        }
    }

    public static void b(@NotNull String str, boolean z, @NotNull View view) {
        Intrinsics.checkNotNullParameter(str, "logTag");
        Intrinsics.checkNotNullParameter(view, "view");
        OTLogger.c(str, "useRTL: " + z);
        if (z) {
            view.setLayoutDirection(1);
        }
    }
}
