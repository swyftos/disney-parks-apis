package com.disney.wdpro.ma.accessibility;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/MAAccessibilityConstants;", "", "<init>", "()V", "BUTTON_ROLE", "", "GUEST", "SELECTED", "UNSELECTED", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class MAAccessibilityConstants {

    @NotNull
    public static final String BUTTON_ROLE = "button";

    @NotNull
    public static final String GUEST = "guest";

    @NotNull
    public static final MAAccessibilityConstants INSTANCE = new MAAccessibilityConstants();

    @NotNull
    public static final String SELECTED = "selected";

    @NotNull
    public static final String UNSELECTED = "unselected";

    private MAAccessibilityConstants() {
    }
}
