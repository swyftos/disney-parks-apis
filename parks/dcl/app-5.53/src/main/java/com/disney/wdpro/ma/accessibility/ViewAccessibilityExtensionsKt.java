package com.disney.wdpro.ma.accessibility;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ViewAccessibilityExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "", "roleDescription", "", "setRoleDescription", "(Landroid/view/View;Ljava/lang/String;)V", "ma-accessibility_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewAccessibilityExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAccessibilityExtensions.kt\ncom/disney/wdpro/ma/accessibility/ViewAccessibilityExtensionsKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,63:1\n65#2,4:64\n37#2:68\n53#2:69\n72#2:70\n*S KotlinDebug\n*F\n+ 1 ViewAccessibilityExtensions.kt\ncom/disney/wdpro/ma/accessibility/ViewAccessibilityExtensionsKt\n*L\n39#1:64,4\n39#1:68\n39#1:69\n39#1:70\n*E\n"})
public final class ViewAccessibilityExtensionsKt {
    @Deprecated(message = "Use extension wrapped with the interface MAViewAccessibilityExtensions instead", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions", imports = {}))
    public static final void setRoleDescription(View view, final String roleDescription) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(roleDescription, "roleDescription");
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt.setRoleDescription.1
            public void onInitializeAccessibilityNodeInfo(View v, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(v, info);
                info.setRoleDescription(roleDescription);
            }
        });
    }
}
