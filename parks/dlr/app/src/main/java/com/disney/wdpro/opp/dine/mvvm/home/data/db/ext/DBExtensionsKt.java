package com.disney.wdpro.opp.dine.mvvm.home.data.db.ext;

import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiHighlight;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiIcon;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiLabel;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiMedia;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBAvailabilityHighlight;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBAvailabilityIcon;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBAvailabilityLabel;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBAvailabilityMedia;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBToggleArrivalWindowsType;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0003\u001a\u00020\u0006*\u00020\u0007\u001a\n\u0010\u0003\u001a\u00020\b*\u00020\t\u001a\n\u0010\u0003\u001a\u00020\n*\u00020\u000b¨\u0006\f"}, d2 = {"toDBToggleArrivalWindowsType", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindowsType;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fromDBModel", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiMedia;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityMedia;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiLabel;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityLabel;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiIcon;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityIcon;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiHighlight;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityHighlight;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DBExtensionsKt {
    @NotNull
    public static final AvailabilityApiMedia fromDBModel(@NotNull DBAvailabilityMedia dBAvailabilityMedia) {
        Intrinsics.checkNotNullParameter(dBAvailabilityMedia, "<this>");
        return new AvailabilityApiMedia(fromDBModel(dBAvailabilityMedia.getLabel()), fromDBModel(dBAvailabilityMedia.getHighlight()));
    }

    @NotNull
    public static final DBToggleArrivalWindowsType toDBToggleArrivalWindowsType(boolean z) {
        return z ? DBToggleArrivalWindowsType.ASAP : DBToggleArrivalWindowsType.SFL;
    }

    @NotNull
    public static final AvailabilityApiLabel fromDBModel(@NotNull DBAvailabilityLabel dBAvailabilityLabel) {
        Intrinsics.checkNotNullParameter(dBAvailabilityLabel, "<this>");
        return new AvailabilityApiLabel(fromDBModel(dBAvailabilityLabel.getIcon()), dBAvailabilityLabel.getText(), dBAvailabilityLabel.getTextColor(), dBAvailabilityLabel.getBackgroundColor());
    }

    @NotNull
    public static final AvailabilityApiIcon fromDBModel(@NotNull DBAvailabilityIcon dBAvailabilityIcon) {
        Intrinsics.checkNotNullParameter(dBAvailabilityIcon, "<this>");
        return new AvailabilityApiIcon(dBAvailabilityIcon.getType(), dBAvailabilityIcon.getValue(), dBAvailabilityIcon.getColor());
    }

    @NotNull
    public static final AvailabilityApiHighlight fromDBModel(@NotNull DBAvailabilityHighlight dBAvailabilityHighlight) {
        Intrinsics.checkNotNullParameter(dBAvailabilityHighlight, "<this>");
        return new AvailabilityApiHighlight(fromDBModel(dBAvailabilityHighlight.getIcon()));
    }
}
