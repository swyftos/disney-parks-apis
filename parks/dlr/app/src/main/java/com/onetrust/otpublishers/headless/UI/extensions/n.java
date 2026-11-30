package com.onetrust.otpublishers.headless.UI.extensions;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.r0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.UI.UIProperty.q;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\ncom/onetrust/otpublishers/headless/UI/extensions/TextViewKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"})
public final class n {

    public static final class a extends androidx.core.view.a {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull y4.j jVar) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(jVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.b(new y4.j.a(16, this.a));
        }
    }

    public static final void a(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (com.onetrust.otpublishers.headless.Internal.Helper.j.e(textView.getContext())) {
            textView.setTextAlignment(5);
        }
    }

    public static void b(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str, OTConfiguration oTConfiguration, boolean z, int i) {
        String str2 = null;
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            oTConfiguration = null;
        }
        if ((i & 8) != 0) {
            z = true;
        }
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "titleProperty");
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        d(textView, nVar, oTConfiguration);
        j(textView, nVar.b);
        if (z) {
            textView.setText(cVar.e);
        }
        String str3 = cVar.c;
        if (str3 != null && str3.length() != 0) {
            str2 = str3;
        }
        if (str2 != null) {
            str = str2;
        }
        textView.setTextColor(Color.parseColor(str));
        i(textView, cVar.b);
    }

    public static final void c(@NotNull TextView textView, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, @Nullable String str, boolean z, @Nullable OTConfiguration oTConfiguration) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "titleProperty");
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        d(textView, nVar, oTConfiguration);
        j(textView, nVar.b);
        i(textView, cVar.b);
        if (str != null && str.length() != 0) {
            textView.setTextColor(Color.parseColor(str));
        }
        r0.o0(textView, z);
    }

    public static final void d(@NotNull TextView textView, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.n nVar, @Nullable OTConfiguration oTConfiguration) {
        Typeface otTypeFaceMap;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(nVar, "titleFontProperty");
        String str = nVar.d;
        if (str != null && str.length() != 0 && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
        String str2 = nVar.a;
        textView.setTypeface((str2 == null || str2.length() == 0) ? Typeface.create(textView.getTypeface(), iA) : Typeface.create(nVar.a, iA));
    }

    public static final void e(@NotNull TextView textView, @NotNull q qVar, @Nullable x xVar, @NotNull com.onetrust.otpublishers.headless.UI.DataModels.a aVar, @Nullable OTConfiguration oTConfiguration) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(qVar, "linkProperty");
        Intrinsics.checkNotNullParameter(aVar, "bannerData");
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = qVar.a;
        Intrinsics.checkNotNullExpressionValue(cVar, "getLinkTextProperty(...)");
        String str = aVar.l;
        if (str == null) {
            str = "";
        }
        Intrinsics.checkNotNullParameter(cVar, "textProperty");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_LINK_COLOR);
        String str2 = cVar.c;
        String str3 = null;
        if (str2 == null || str2.length() == 0) {
            str2 = null;
        }
        if (str2 == null) {
            String str4 = xVar != null ? xVar.b : null;
            if (str4 != null && str4.length() != 0) {
                str3 = str4;
            }
            if (str3 != null) {
                str = str3;
            }
        } else {
            str = str2;
        }
        c(textView, cVar, str, false, oTConfiguration);
        f(textView, xVar);
    }

    public static final void f(@NotNull TextView textView, @Nullable x xVar) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (xVar == null) {
            textView.setPaintFlags(textView.getPaintFlags() | 8);
        } else if (xVar.a) {
            textView.setPaintFlags(textView.getPaintFlags() | 8);
        }
    }

    public static final void g(@NotNull TextView textView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null || str.length() == 0) {
            OTLogger.a("UIUtils", 3, "renderHtmlText called with 'null' text content.");
            return;
        }
        if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str).matches()) {
            textView.setText(str);
            return;
        }
        OTLogger.a("UIUtils", 3, "Rendering html content");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(l.a(context, str));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static final void h(@NotNull TextView textView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        r0.n0(textView, new a(str));
    }

    public static final void i(@NotNull TextView textView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (com.onetrust.otpublishers.headless.Internal.Helper.j.e(textView.getContext())) {
            textView.setTextAlignment(5);
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        int layoutDirection = textView.getContext().getResources().getConfiguration().getLayoutDirection();
        int i = Integer.parseInt(str);
        Intrinsics.checkNotNullParameter(textView, "<this>");
        int i2 = 8388613;
        int i3 = 8388611;
        if (layoutDirection != 1) {
            i3 = 8388613;
            i2 = 8388611;
        }
        if (i == 2) {
            textView.setGravity(3);
            return;
        }
        if (i == 3) {
            textView.setGravity(5);
            return;
        }
        if (i == 4) {
            textView.setGravity(1);
        } else if (i == 5) {
            textView.setGravity(i2);
        } else {
            if (i != 6) {
                return;
            }
            textView.setGravity(i3);
        }
    }

    public static final void j(@NotNull TextView textView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str));
    }
}
