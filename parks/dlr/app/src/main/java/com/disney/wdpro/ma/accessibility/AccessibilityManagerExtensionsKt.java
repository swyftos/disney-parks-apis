package com.disney.wdpro.ma.accessibility;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.google.ar.core.ImageMetadata;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a\"\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\u0002¨\u0006\f"}, d2 = {"announceMessage", "", "Landroid/view/accessibility/AccessibilityManager;", "message", "", "eventType", "", "announceMessages", "messages", "", "isScreenReaderOn", "", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessibilityManagerExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityManagerExtensions.kt\ncom/disney/wdpro/ma/accessibility/AccessibilityManagerExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1869#2,2:46\n*S KotlinDebug\n*F\n+ 1 AccessibilityManagerExtensions.kt\ncom/disney/wdpro/ma/accessibility/AccessibilityManagerExtensionsKt\n*L\n30#1:46,2\n*E\n"})
public final class AccessibilityManagerExtensionsKt {
    public static final void announceMessage(@NotNull AccessibilityManager accessibilityManager, @NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
            accessibilityEventObtain.getText().add(str);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public static /* synthetic */ void announceMessage$default(AccessibilityManager accessibilityManager, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 16384;
        }
        announceMessage(accessibilityManager, str, i);
    }

    public static final void announceMessages(@NotNull AccessibilityManager accessibilityManager, @NotNull List<String> list, int i) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "<this>");
        Intrinsics.checkNotNullParameter(list, "messages");
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                accessibilityEventObtain.getText().add((String) it.next());
            }
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public static /* synthetic */ void announceMessages$default(AccessibilityManager accessibilityManager, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 16384;
        }
        announceMessages(accessibilityManager, list, i);
    }

    public static final boolean isScreenReaderOn(@NotNull AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "<this>");
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        Intrinsics.checkNotNullExpressionValue(enabledAccessibilityServiceList, "getEnabledAccessibilityServiceList(...)");
        return !enabledAccessibilityServiceList.isEmpty();
    }
}
