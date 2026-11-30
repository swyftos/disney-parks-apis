package com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.support.extensions.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0004¨\u0006\u0005"}, d2 = {"needsDefaultColor", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;", "isValidColor", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AvailabilityApiMediaKt {
    public static final boolean isValidColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return a.j(str) != null;
    }

    public static final boolean needsDefaultColor(@NotNull AvailabilityApiMedia availabilityApiMedia) {
        String textColor;
        String backgroundColor;
        AvailabilityApiIcon icon;
        String color;
        Intrinsics.checkNotNullParameter(availabilityApiMedia, "<this>");
        AvailabilityApiLabel label = availabilityApiMedia.getLabel();
        if (label != null && (textColor = label.getTextColor()) != null && isValidColor(textColor) && (backgroundColor = availabilityApiMedia.getLabel().getBackgroundColor()) != null && isValidColor(backgroundColor)) {
            AvailabilityApiIcon icon2 = availabilityApiMedia.getLabel().getIcon();
            String type = null;
            String type2 = icon2 != null ? icon2.getType() : null;
            AvailabilityApiIconType availabilityApiIconType = AvailabilityApiIconType.PEPTASIA;
            if (!Intrinsics.areEqual(type2, availabilityApiIconType.getType()) || ((color = availabilityApiMedia.getLabel().getIcon().getColor()) != null && isValidColor(color))) {
                AvailabilityApiHighlight highlight = availabilityApiMedia.getHighlight();
                if (highlight != null && (icon = highlight.getIcon()) != null) {
                    type = icon.getType();
                }
                if (!Intrinsics.areEqual(type, availabilityApiIconType.getType())) {
                    return false;
                }
                String color2 = availabilityApiMedia.getHighlight().getIcon().getColor();
                if (color2 != null && isValidColor(color2)) {
                    return false;
                }
            }
        }
        return true;
    }
}
