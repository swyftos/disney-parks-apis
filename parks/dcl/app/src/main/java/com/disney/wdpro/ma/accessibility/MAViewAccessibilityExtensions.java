package com.disney.wdpro.ma.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MAViewAccessibilityExtensions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "", "Landroid/view/View;", "Landroid/view/accessibility/AccessibilityManager;", "getAccessibilityManager", "(Landroid/view/View;)Landroid/view/accessibility/AccessibilityManager;", "ma-accessibility_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MAViewAccessibilityExtensions {
    AccessibilityManager getAccessibilityManager(View view);

    /* JADX INFO: compiled from: MAViewAccessibilityExtensions.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMAViewAccessibilityExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAViewAccessibilityExtensions.kt\ncom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions$DefaultImpls\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,82:1\n65#2,4:83\n37#2:87\n53#2:88\n72#2:89\n*S KotlinDebug\n*F\n+ 1 MAViewAccessibilityExtensions.kt\ncom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions$DefaultImpls\n*L\n51#1:83,4\n51#1:87\n51#1:88\n51#1:89\n*E\n"})
    public static final class DefaultImpls {
        public static void setRoleDescription(MAViewAccessibilityExtensions mAViewAccessibilityExtensions, View receiver, final String roleDescription) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(roleDescription, "roleDescription");
            ViewCompat.setAccessibilityDelegate(receiver, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions$setRoleDescription$1
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public void onInitializeAccessibilityNodeInfo(View v, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(v, info);
                    info.setClassName("button");
                    info.setRoleDescription(roleDescription);
                }
            });
        }

        public static void setAccessibilityClassName(MAViewAccessibilityExtensions mAViewAccessibilityExtensions, View receiver, final Class<? extends View> viewClass) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(viewClass, "viewClass");
            ViewCompat.setAccessibilityDelegate(receiver, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions$setAccessibilityClassName$1
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public void onInitializeAccessibilityNodeInfo(View v, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(v, info);
                    info.setClassName(viewClass.getName());
                }
            });
        }

        public static void requestFocusOnLayout(MAViewAccessibilityExtensions mAViewAccessibilityExtensions, View receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (AccessibilityManagerExtensionsKt.isScreenReaderOn(mAViewAccessibilityExtensions.getAccessibilityManager(receiver))) {
                if (!receiver.isLaidOut() || receiver.isLayoutRequested()) {
                    receiver.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions$DefaultImpls$requestFocusOnLayout$$inlined$doOnLayout$1
                        @Override // android.view.View.OnLayoutChangeListener
                        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                            view.removeOnLayoutChangeListener(this);
                            view.requestFocus();
                        }
                    });
                } else {
                    receiver.requestFocus();
                }
            }
        }

        public static AccessibilityManager getAccessibilityManager(MAViewAccessibilityExtensions mAViewAccessibilityExtensions, View receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Object systemService = receiver.getContext().getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            return (AccessibilityManager) systemService;
        }

        public static void announceForAccessibilityIfScreenReaderOn(MAViewAccessibilityExtensions mAViewAccessibilityExtensions, View receiver, String message) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(message, "message");
            if (AccessibilityManagerExtensionsKt.isScreenReaderOn(mAViewAccessibilityExtensions.getAccessibilityManager(receiver))) {
                receiver.announceForAccessibility(message);
            }
        }
    }
}
