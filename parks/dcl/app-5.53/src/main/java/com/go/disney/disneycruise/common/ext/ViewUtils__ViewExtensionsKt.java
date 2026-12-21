package com.go.disney.disneycruise.common.ext;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0012\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004\u001a\u0012\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"setContentDescriptionInNodeInfo", "", "Landroid/view/View;", "contentDescription", "", "sendPostDelayAccessibilityForFocus", "timeInMillis", "", "setAccessibilityDelegate", "role", "resourceString", "dcl-commons_release"}, k = 5, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL, xs = "com/go/disney/disneycruise/common/ext/ViewUtils")
final /* synthetic */ class ViewUtils__ViewExtensionsKt {
    public static final void setContentDescriptionInNodeInfo(View view, final String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: com.go.disney.disneycruise.common.ext.ViewUtils__ViewExtensionsKt.setContentDescriptionInNodeInfo.1
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                host.setContentDescription(str);
                super.onInitializeAccessibilityNodeInfo(host, info);
            }
        });
    }

    public static final void sendPostDelayAccessibilityForFocus(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AccessibilityUtil.getInstance(view.getContext()).sendPostDelayForFocus(view, i);
    }

    public static final void setAccessibilityDelegate(View view, final String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(str, "role");
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: com.go.disney.disneycruise.common.ext.ViewUtils__ViewExtensionsKt.setAccessibilityDelegate.1
            public void onInitializeAccessibilityNodeInfo(View v, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(v, info);
                info.setRoleDescription(str);
            }
        });
    }

    public static final void setAccessibilityDelegate(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        String string = view.getContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ViewUtils.setAccessibilityDelegate(view, string);
    }
}
