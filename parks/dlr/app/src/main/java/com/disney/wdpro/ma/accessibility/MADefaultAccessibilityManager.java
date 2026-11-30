package com.disney.wdpro.ma.accessibility;

import android.view.accessibility.AccessibilityManager;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/MADefaultAccessibilityManager;", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "<init>", "(Landroid/view/accessibility/AccessibilityManager;)V", "isScreenReaderOn", "", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class MADefaultAccessibilityManager implements MAAccessibilityManager {

    @NotNull
    private final AccessibilityManager accessibilityManager;

    public MADefaultAccessibilityManager(@NotNull AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "accessibilityManager");
        this.accessibilityManager = accessibilityManager;
    }

    @Override // com.disney.wdpro.ma.accessibility.MAAccessibilityManager
    public boolean isScreenReaderOn() {
        return AccessibilityManagerExtensionsKt.isScreenReaderOn(this.accessibilityManager);
    }
}
