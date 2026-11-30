package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0005R\u0014\u0010\r\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/IEAExperience;", "", "facilityId", "", "getFacilityId", "()Ljava/lang/String;", "conflicts", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "getConflicts", "()[Lcom/disney/wdpro/recommender/services/model/Conflict;", "productId", "getProductId", "nextAvailableReturnTime", "Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "getNextAvailableReturnTime", "()Lcom/disney/wdpro/recommender/services/model/DateTimeRange;", "pricePerPerson", "", "getPricePerPerson", "()Ljava/lang/Float;", "hideEABookingTime", "", "getHideEABookingTime", "()Ljava/lang/Boolean;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface IEAExperience {
    @Nullable
    Conflict[] getConflicts();

    @NotNull
    String getFacilityId();

    @Nullable
    Boolean getHideEABookingTime();

    @Nullable
    DateTimeRange getNextAvailableReturnTime();

    @Nullable
    Float getPricePerPerson();

    @Nullable
    String getProductId();
}
