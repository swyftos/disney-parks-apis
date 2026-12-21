package com.go.disney.disneycruise.onboard.embarking;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.embarking.PrePopulationErrorReasons;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeToOnboardEmbarking.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;", "", "atHomeToOnboardDataSource", "Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;", "voyageShipData", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", AtHomeToOnboardSettings.PREFS_NAME, "Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardSettings;", "<init>", "(Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;Lcom/go/disney/disneycruise/cache/VoyageShipData;Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardSettings;)V", "shouldShowPrePopulatedLoginAtFirst", "", "setPrePopulatedLoginAtFirstShowed", "", "getData", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "getPrePopulationErrorReason", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeToOnboardEmbarking {
    private final AtHomeToOnboardDataSource atHomeToOnboardDataSource;
    private final AtHomeToOnboardSettings atHomeToOnboardSettings;
    private final VoyageShipData voyageShipData;

    @Inject
    public AtHomeToOnboardEmbarking(AtHomeToOnboardDataSource atHomeToOnboardDataSource, VoyageShipData voyageShipData, AtHomeToOnboardSettings atHomeToOnboardSettings) {
        Intrinsics.checkNotNullParameter(atHomeToOnboardDataSource, "atHomeToOnboardDataSource");
        Intrinsics.checkNotNullParameter(voyageShipData, "voyageShipData");
        Intrinsics.checkNotNullParameter(atHomeToOnboardSettings, AtHomeToOnboardSettings.PREFS_NAME);
        this.atHomeToOnboardDataSource = atHomeToOnboardDataSource;
        this.voyageShipData = voyageShipData;
        this.atHomeToOnboardSettings = atHomeToOnboardSettings;
    }

    public final boolean shouldShowPrePopulatedLoginAtFirst() {
        AtHomeToOnboardLoginData atHomeToOnboardLoginData = this.atHomeToOnboardDataSource.getAtHomeToOnboardLoginData();
        return (atHomeToOnboardLoginData == null || !Intrinsics.areEqual(atHomeToOnboardLoginData.getVoyageNumber(), this.voyageShipData.getVoyageNumber()) || this.atHomeToOnboardSettings.isAlreadyShowedOnce()) ? false : true;
    }

    public final void setPrePopulatedLoginAtFirstShowed() {
        this.atHomeToOnboardSettings.setFirstTimeShowed();
    }

    public final AtHomeToOnboardLoginData getData() {
        AtHomeToOnboardLoginData atHomeToOnboardLoginData = this.atHomeToOnboardDataSource.getAtHomeToOnboardLoginData();
        if (atHomeToOnboardLoginData != null) {
            if (Intrinsics.areEqual(atHomeToOnboardLoginData.getVoyageNumber(), this.voyageShipData.getVoyageNumber())) {
                return atHomeToOnboardLoginData;
            }
            this.atHomeToOnboardDataSource.savePrePopulationErrorReason(PrePopulationErrorReasons.DATE_NOT_MATCH);
        }
        return null;
    }

    public final String getPrePopulationErrorReason() {
        return this.atHomeToOnboardDataSource.getPrePopulationErrorReason();
    }
}
