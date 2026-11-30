package com.disney.wdpro.ma.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.a;
import androidx.core.view.r0;
import com.google.ar.core.ImageMetadata;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0002H\u0007\u001a\u0014\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"setRoleDescription", "", "Landroid/view/View;", "roleDescription", "", "requestFocusOnLayout", "getAccessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "announceForAccessibilityIfScreenReaderOn", "message", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nViewAccessibilityExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAccessibilityExtensions.kt\ncom/disney/wdpro/ma/accessibility/ViewAccessibilityExtensionsKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,63:1\n67#2,4:64\n37#2,2:68\n55#2:70\n72#2:71\n*S KotlinDebug\n*F\n+ 1 ViewAccessibilityExtensions.kt\ncom/disney/wdpro/ma/accessibility/ViewAccessibilityExtensionsKt\n*L\n39#1:64,4\n39#1:68,2\n39#1:70\n39#1:71\n*E\n"})
public final class ViewAccessibilityExtensionsKt {
    @Deprecated(message = "Use extension wrapped with the interface MAViewAccessibilityExtensions instead", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions", imports = {}))
    public static final void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            view.announceForAccessibility(str);
        }
    }

    @Deprecated(message = "Use extension wrapped with the interface MAViewAccessibilityExtensions instead", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions", imports = {}))
    @NotNull
    public static final AccessibilityManager getAccessibilityManager(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object systemService = view.getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return (AccessibilityManager) systemService;
    }

    @Deprecated(message = "Use extension wrapped with the interface MAViewAccessibilityExtensions instead", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions", imports = {}))
    public static final void requestFocusOnLayout(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt$requestFocusOnLayout$$inlined$doOnLayout$1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view2, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                        view2.removeOnLayoutChangeListener(this);
                        view2.requestFocus();
                    }
                });
            } else {
                view.requestFocus();
            }
        }
    }

    @Deprecated(message = "Use extension wrapped with the interface MAViewAccessibilityExtensions instead", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions", imports = {}))
    public static final void setRoleDescription(@NotNull View view, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(str, "roleDescription");
        r0.n0(view, new a() { // from class: com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt.setRoleDescription.1
            public void onInitializeAccessibilityNodeInfo(View v, j info) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(v, info);
                info.S0(str);
            }
        });
    }
}
