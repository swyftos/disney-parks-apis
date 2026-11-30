package com.onetrust.otpublishers.headless.UI.extensions;

import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.Button;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public static final void a(Button button, com.onetrust.otpublishers.headless.UI.UIProperty.i iVar, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(iVar, "titleFontProperty");
        String str = iVar.d;
        if (str != null && str.length() != 0 && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = iVar.c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        String str2 = iVar.a;
        button.setTypeface((str2 == null || str2.length() == 0) ? Typeface.create(button.getTypeface(), style) : Typeface.create(iVar.a, style));
    }

    public static final void a(Button button, C0202c c0202c, String str, String str2, String str3, OTConfiguration oTConfiguration) {
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(c0202c, "buttonProperty");
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c0202c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        a(button, iVar, oTConfiguration);
        String str4 = iVar.b;
        if (str4 != null && (floatOrNull = StringsKt.toFloatOrNull(str4)) != null) {
            button.setTextSize(floatOrNull.floatValue());
        }
        Intrinsics.checkNotNullParameter(button, "<this>");
        if (str2 != null && str2.length() != 0) {
            button.setTextColor(Color.parseColor(str2));
        }
        com.onetrust.otpublishers.headless.UI.Helper.n.a(button.getContext(), button, c0202c, str, str3);
    }
}
