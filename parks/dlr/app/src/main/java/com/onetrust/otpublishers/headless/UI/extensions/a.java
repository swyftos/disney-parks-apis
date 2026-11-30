package com.onetrust.otpublishers.headless.UI.extensions;

import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.Button;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\ncom/onetrust/otpublishers/headless/UI/extensions/ButtonKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
public final class a {
    public static final void a(@NotNull Button button, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable OTConfiguration oTConfiguration) {
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(hVar, "buttonProperty");
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = hVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        b(button, nVar, oTConfiguration);
        String str4 = nVar.b;
        if (str4 != null && (floatOrNull = StringsKt.toFloatOrNull(str4)) != null) {
            button.setTextSize(floatOrNull.floatValue());
        }
        Intrinsics.checkNotNullParameter(button, "<this>");
        if (str2 != null && str2.length() != 0) {
            button.setTextColor(Color.parseColor(str2));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.k(button.getContext(), button, hVar, str, str3);
    }

    public static final void b(@NotNull Button button, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.n nVar, @Nullable OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(nVar, "titleFontProperty");
        String str = nVar.d;
        if (str != null && str.length() != 0 && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = nVar.c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        String str2 = nVar.a;
        button.setTypeface((str2 == null || str2.length() == 0) ? Typeface.create(button.getTypeface(), style) : Typeface.create(nVar.a, style));
    }
}
