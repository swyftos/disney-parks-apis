package com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.ext;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiHighlight;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiIcon;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiLabel;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiMedia;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBAvailabilityHighlight;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBAvailabilityIcon;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBAvailabilityLabel;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBAvailabilityMedia;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u0000\u001a\u00020\u0007*\u00020\b¨\u0006\t"}, d2 = {"toDBModel", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityMedia;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityLabel;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiLabel;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityIcon;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiIcon;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityHighlight;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiHighlight;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ApiExtensionsKt {
    @NotNull
    public static final DBAvailabilityMedia toDBModel(@NotNull AvailabilityApiMedia availabilityApiMedia) {
        DBAvailabilityLabel dBAvailabilityLabel;
        DBAvailabilityHighlight dBAvailabilityHighlight;
        Intrinsics.checkNotNullParameter(availabilityApiMedia, "<this>");
        AvailabilityApiLabel label = availabilityApiMedia.getLabel();
        if (label == null || (dBAvailabilityLabel = toDBModel(label)) == null) {
            dBAvailabilityLabel = new DBAvailabilityLabel(null, null, null, null, 15, null);
        }
        AvailabilityApiHighlight highlight = availabilityApiMedia.getHighlight();
        if (highlight == null || (dBAvailabilityHighlight = toDBModel(highlight)) == null) {
            dBAvailabilityHighlight = new DBAvailabilityHighlight(null, 1, null);
        }
        return new DBAvailabilityMedia(dBAvailabilityLabel, dBAvailabilityHighlight);
    }

    @NotNull
    public static final DBAvailabilityLabel toDBModel(@NotNull AvailabilityApiLabel availabilityApiLabel) {
        DBAvailabilityIcon dBAvailabilityIcon;
        Intrinsics.checkNotNullParameter(availabilityApiLabel, "<this>");
        AvailabilityApiIcon icon = availabilityApiLabel.getIcon();
        if (icon == null || (dBAvailabilityIcon = toDBModel(icon)) == null) {
            dBAvailabilityIcon = new DBAvailabilityIcon(null, null, null, 7, null);
        }
        String text = availabilityApiLabel.getText();
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (text == null) {
            text = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String textColor = availabilityApiLabel.getTextColor();
        if (textColor == null) {
            textColor = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String backgroundColor = availabilityApiLabel.getBackgroundColor();
        if (backgroundColor != null) {
            str = backgroundColor;
        }
        return new DBAvailabilityLabel(dBAvailabilityIcon, text, textColor, str);
    }

    @NotNull
    public static final DBAvailabilityIcon toDBModel(@NotNull AvailabilityApiIcon availabilityApiIcon) {
        Intrinsics.checkNotNullParameter(availabilityApiIcon, "<this>");
        String type = availabilityApiIcon.getType();
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (type == null) {
            type = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String value = availabilityApiIcon.getValue();
        if (value == null) {
            value = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String color = availabilityApiIcon.getColor();
        if (color != null) {
            str = color;
        }
        return new DBAvailabilityIcon(type, value, str);
    }

    @NotNull
    public static final DBAvailabilityHighlight toDBModel(@NotNull AvailabilityApiHighlight availabilityApiHighlight) {
        DBAvailabilityIcon dBAvailabilityIcon;
        Intrinsics.checkNotNullParameter(availabilityApiHighlight, "<this>");
        AvailabilityApiIcon icon = availabilityApiHighlight.getIcon();
        if (icon == null || (dBAvailabilityIcon = toDBModel(icon)) == null) {
            dBAvailabilityIcon = new DBAvailabilityIcon(null, null, null, 7, null);
        }
        return new DBAvailabilityHighlight(dBAvailabilityIcon);
    }
}
