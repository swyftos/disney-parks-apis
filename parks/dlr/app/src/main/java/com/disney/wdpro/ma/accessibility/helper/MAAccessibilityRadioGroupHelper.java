package com.disney.wdpro.ma.accessibility.helper;

import com.disney.wdpro.ma.accessibility.model.MAAccessibilityData;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/accessibility/helper/MAAccessibilityRadioGroupHelper;", "", "getAccessibilityMessage", "", "data", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibilityData;", "getOnAnnounceAccessibilityMessage", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface MAAccessibilityRadioGroupHelper {
    @NotNull
    String getAccessibilityMessage(@NotNull MAAccessibilityData data);

    @NotNull
    String getOnAnnounceAccessibilityMessage(@NotNull MAAccessibilityData data);
}
