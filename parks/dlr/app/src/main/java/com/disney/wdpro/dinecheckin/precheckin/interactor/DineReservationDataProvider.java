package com.disney.wdpro.dinecheckin.precheckin.interactor;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\nH¦@¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "Lro/x;", "getFinderItem", "(Ljava/lang/String;)Lro/x;", "Lcom/disney/wdpro/service/model/Profile;", "retrieveProfileInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "retrieveProfileAffiliations", "itineraryId", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "retrieveReservationDiningItem", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "retrieveNextReservationForFacility", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DineReservationDataProvider {
    @Nullable
    x getFinderItem(@NotNull String facilityId);

    @Async
    @NotNull
    Future<DiningItem> retrieveNextReservationForFacility(@NotNull String facilityId);

    @Nullable
    Object retrieveProfileAffiliations(@NotNull Continuation<? super List<String>> continuation);

    @Nullable
    Object retrieveProfileInfo(@NotNull Continuation<? super Profile> continuation);

    @Async
    @NotNull
    Future<DiningItem> retrieveReservationDiningItem(@NotNull String itineraryId);
}
