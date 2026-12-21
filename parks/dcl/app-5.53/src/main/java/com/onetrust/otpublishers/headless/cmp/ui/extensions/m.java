package com.onetrust.otpublishers.headless.cmp.ui.extensions;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\ncom/onetrust/otpublishers/headless/cmp/ui/extensions/TextViewKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n1#2:276\n*E\n"})
public final class m {

    public static final class a extends AccessibilityDelegateCompat {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, this.a));
        }
    }

    public static void a(TextView textView, C c, String str, OTConfiguration oTConfiguration, boolean z, int i) {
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
        Intrinsics.checkNotNullParameter(c, "titleProperty");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        a(textView, iVar, oTConfiguration);
        d(textView, iVar.b);
        if (z) {
            textView.setText(c.e);
        }
        String str3 = c.c;
        if (str3 != null && str3.length() != 0) {
            str2 = str3;
        }
        if (str2 != null) {
            str = str2;
        }
        textView.setTextColor(Color.parseColor(str));
        c(textView, c.b);
    }

    public static final void b(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        ViewCompat.setAccessibilityDelegate(textView, new a(str));
    }

    public static final void d(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str));
    }

    public static final void c(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(textView.getContext())) {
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

    public static final void a(TextView textView, s sVar) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (sVar != null) {
            if (sVar.a) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
                return;
            }
            return;
        }
        textView.setPaintFlags(textView.getPaintFlags() | 8);
    }

    public static final void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar, s sVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar, OTConfiguration oTConfiguration) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(lVar, "linkProperty");
        Intrinsics.checkNotNullParameter(aVar, "bannerData");
        C c = lVar.a;
        Intrinsics.checkNotNullExpressionValue(c, "getLinkTextProperty(...)");
        String str = aVar.l;
        if (str == null) {
            str = "";
        }
        Intrinsics.checkNotNullParameter(c, "textProperty");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_LINK_COLOR);
        String str2 = c.c;
        String str3 = null;
        if (str2 == null || str2.length() == 0) {
            str2 = null;
        }
        if (str2 == null) {
            String str4 = sVar != null ? sVar.b : null;
            if (str4 != null && str4.length() != 0) {
                str3 = str4;
            }
            if (str3 != null) {
                str = str3;
            }
        } else {
            str = str2;
        }
        a(textView, c, str, false, oTConfiguration);
        a(textView, sVar);
    }

    public static final void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar, OTConfiguration oTConfiguration) {
        Typeface typefaceCreate;
        Typeface otTypeFaceMap;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(iVar, "titleFontProperty");
        String str = iVar.d;
        if (str != null && str.length() != 0 && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
        String str2 = iVar.a;
        if (str2 != null && str2.length() != 0) {
            typefaceCreate = Typeface.create(iVar.a, iA);
        } else {
            typefaceCreate = Typeface.create(textView.getTypeface(), iA);
        }
        textView.setTypeface(typefaceCreate);
    }

    public static final void a(TextView textView, C c, String str, boolean z, OTConfiguration oTConfiguration) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(c, "titleProperty");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        a(textView, iVar, oTConfiguration);
        d(textView, iVar.b);
        c(textView, c.b);
        if (str != null && str.length() != 0) {
            textView.setTextColor(Color.parseColor(str));
        }
        ViewCompat.setAccessibilityHeading(textView, z);
    }

    public static final void a(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null && str.length() != 0) {
            if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str).matches()) {
                textView.setText(str);
                return;
            }
            OTLogger.a("UIUtils", 3, "Rendering html content");
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(k.a(context, str));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        OTLogger.a("UIUtils", 3, "renderHtmlText called with 'null' text content.");
    }

    public static final void a(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(textView.getContext())) {
            textView.setTextAlignment(5);
        }
    }
}
