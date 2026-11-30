package com.disney.wdpro.mmdp.common.ext;

import android.view.View;
import android.widget.TextView;
import androidx.core.view.q0;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import u4.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u001c\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000\u001a\u0014\u0010\n\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0000¨\u0006\r"}, d2 = {"setTextWithContentDescription", "", "Landroid/widget/TextView;", "mmdpAccessibilityText", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "setTextWithContentDescriptionAsHeading", "setTextWithButtonContentDescription", "text", "", "accessibilityCallOut", "setRoleDescription", "Landroid/view/View;", "roleDescription", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityExtensionsKt {
    public static final void setRoleDescription(View view, final String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(str, "roleDescription");
        q0.l0(view, new androidx.core.view.a() { // from class: com.disney.wdpro.mmdp.common.ext.AccessibilityExtensionsKt.setRoleDescription.1
            public void onInitializeAccessibilityNodeInfo(View v, j info) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(v, info);
                info.Q0(str);
            }
        });
    }

    public static final void setTextWithButtonContentDescription(TextView textView, MmdpAccessibilityText mmdpAccessibilityText) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "mmdpAccessibilityText");
        String string = textView.getResources().getString(R.string.role_description_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!StringsKt.contains(mmdpAccessibilityText.getAccessibilityText(), string, true)) {
            setRoleDescription(textView, string);
        }
        ViewExtensionsKt.setTextWithContentDescription(textView, mmdpAccessibilityText.getText(), mmdpAccessibilityText.getAccessibilityText());
    }

    public static final void setTextWithContentDescription(TextView textView, MmdpAccessibilityText mmdpAccessibilityText) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "mmdpAccessibilityText");
        ViewExtensionsKt.setTextWithContentDescription(textView, mmdpAccessibilityText.getText(), mmdpAccessibilityText.getAccessibilityText());
    }

    public static final void setTextWithContentDescriptionAsHeading(TextView textView, MmdpAccessibilityText mmdpAccessibilityText) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "mmdpAccessibilityText");
        ViewExtensionsKt.setTextWithContentDescription(textView, mmdpAccessibilityText.getText(), mmdpAccessibilityText.getAccessibilityText());
        q0.m0(textView, true);
    }

    public static final void setTextWithButtonContentDescription(TextView textView, String str, String str2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "accessibilityCallOut");
        setTextWithButtonContentDescription(textView, new MmdpAccessibilityText(str, str2));
    }
}
