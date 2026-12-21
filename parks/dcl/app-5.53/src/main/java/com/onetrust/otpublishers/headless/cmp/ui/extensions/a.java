package com.onetrust.otpublishers.headless.cmp.ui.extensions;

import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.Button;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\ncom/onetrust/otpublishers/headless/cmp/ui/extensions/ButtonKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
public final class a {
    public static final void a(Button button, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar, OTConfiguration oTConfiguration) {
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

    public static final void a(Button button, C0150c c0150c, String str, String str2, String str3, OTConfiguration oTConfiguration) {
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(c0150c, "buttonProperty");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c0150c.a;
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
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(button.getContext(), button, c0150c, str, str3);
    }
}
