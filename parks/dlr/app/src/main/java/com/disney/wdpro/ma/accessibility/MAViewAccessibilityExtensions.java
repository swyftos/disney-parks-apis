package com.disney.wdpro.ma.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.a;
import androidx.core.view.r0;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001c\u0010\u0007\u001a\u00020\u0003*\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\tH\u0016J\f\u0010\n\u001a\u00020\u0003*\u00020\u0004H\u0016J\f\u0010\u000b\u001a\u00020\f*\u00020\u0004H\u0016J\u0014\u0010\r\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0014\u0010\u000f\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "", "setRoleDescription", "", "Landroid/view/View;", "roleDescription", "", "setAccessibilityClassName", "viewClass", "Ljava/lang/Class;", "requestFocusOnLayout", "getAccessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "announceForAccessibilityIfScreenReaderOn", "message", "setMAAccessibilityHeading", "accessibilityHeading", "", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAViewAccessibilityExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAViewAccessibilityExtensions.kt\ncom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,82:1\n67#2,4:83\n37#2,2:87\n55#2:89\n72#2:90\n*S KotlinDebug\n*F\n+ 1 MAViewAccessibilityExtensions.kt\ncom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions\n*L\n51#1:83,4\n51#1:87,2\n51#1:89\n51#1:90\n*E\n"})
public interface MAViewAccessibilityExtensions {

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void announceForAccessibilityIfScreenReaderOn(@NotNull MAViewAccessibilityExtensions mAViewAccessibilityExtensions, @NotNull View view, @NotNull String str) {
            Intrinsics.checkNotNullParameter(view, "$receiver");
            Intrinsics.checkNotNullParameter(str, "message");
            MAViewAccessibilityExtensions.super.announceForAccessibilityIfScreenReaderOn(view, str);
        }

        @Deprecated
        @NotNull
        public static AccessibilityManager getAccessibilityManager(@NotNull MAViewAccessibilityExtensions mAViewAccessibilityExtensions, @NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "$receiver");
            return MAViewAccessibilityExtensions.super.getAccessibilityManager(view);
        }

        @Deprecated
        public static void requestFocusOnLayout(@NotNull MAViewAccessibilityExtensions mAViewAccessibilityExtensions, @NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "$receiver");
            MAViewAccessibilityExtensions.super.requestFocusOnLayout(view);
        }

        @Deprecated
        public static void setAccessibilityClassName(@NotNull MAViewAccessibilityExtensions mAViewAccessibilityExtensions, @NotNull View view, @NotNull Class<? extends View> cls) {
            Intrinsics.checkNotNullParameter(view, "$receiver");
            Intrinsics.checkNotNullParameter(cls, "viewClass");
            MAViewAccessibilityExtensions.super.setAccessibilityClassName(view, cls);
        }

        @Deprecated
        public static void setMAAccessibilityHeading(@NotNull MAViewAccessibilityExtensions mAViewAccessibilityExtensions, @NotNull View view, boolean z) {
            Intrinsics.checkNotNullParameter(view, "$receiver");
            MAViewAccessibilityExtensions.super.setMAAccessibilityHeading(view, z);
        }

        @Deprecated
        public static void setRoleDescription(@NotNull MAViewAccessibilityExtensions mAViewAccessibilityExtensions, @NotNull View view, @NotNull String str) {
            Intrinsics.checkNotNullParameter(view, "$receiver");
            Intrinsics.checkNotNullParameter(str, "roleDescription");
            MAViewAccessibilityExtensions.super.setRoleDescription(view, str);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions$setMAAccessibilityHeading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions$setMAAccessibilityHeading$1", "Landroidx/core/view/a;", "Landroid/view/View;", "host", "Ly4/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ly4/j;)V", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class C00001 extends a {
        final /* synthetic */ boolean $accessibilityHeading;

        C00001(boolean z) {
            this.$accessibilityHeading = z;
        }

        public void onInitializeAccessibilityNodeInfo(View host, j info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.E0(this.$accessibilityHeading);
        }
    }

    default void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            view.announceForAccessibility(str);
        }
    }

    @NotNull
    default AccessibilityManager getAccessibilityManager(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object systemService = view.getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return (AccessibilityManager) systemService;
    }

    default void requestFocusOnLayout(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions$requestFocusOnLayout$$inlined$doOnLayout$1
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

    default void setAccessibilityClassName(@NotNull View view, @NotNull final Class<? extends View> cls) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(cls, "viewClass");
        r0.n0(view, new a() { // from class: com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions.setAccessibilityClassName.1
            public void onInitializeAccessibilityNodeInfo(View v, j info) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(v, info);
                info.q0(cls.getName());
            }
        });
    }

    default void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setAccessibilityHeading(z);
    }

    default void setRoleDescription(@NotNull View view, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(str, "roleDescription");
        r0.n0(view, new a() { // from class: com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions.setRoleDescription.1
            public void onInitializeAccessibilityNodeInfo(View v, j info) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(v, info);
                info.q0(MAAccessibilityConstants.BUTTON_ROLE);
                info.S0(str);
            }
        });
    }
}
