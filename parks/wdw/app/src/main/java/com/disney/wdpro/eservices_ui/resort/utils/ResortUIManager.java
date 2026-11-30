package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.eservices_ui.resort.dto.DTRDetails;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.service.model.resort.ResortItem;
import gp.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0004H¦@¢\u0006\u0004\b\u0010\u0010\u0011J0\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H'¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00042\u0006\u0010\u001e\u001a\u00020\bH¦@¢\u0006\u0004\b \u0010!¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/manager/ResortUIManager;", "", "Lgp/x;", "finderItem", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "fetchReservationForFacility", "(Lgp/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "reservationNumber", "", "readStaticData", "fetchReservationDetails", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "fetchAllReservations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldFetchOlciEligibility", "", "facilityId", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "fetchDTRDetails", "(Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reservationModel", "", "updateOlciEligibilityItinerary", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "invalidateCache", "()V", "avatarId", "Lcom/disney/wdpro/facility/model/Avatar;", "getAvatarById", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortUIManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object fetchReservationDetails$default(ResortUIManager resortUIManager, String str, boolean z, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchReservationDetails");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return resortUIManager.fetchReservationDetails(str, z, continuation);
    }

    @Nullable
    Object fetchAllReservations(@NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends List<? extends ResortItem>>> continuation);

    @Nullable
    Object fetchDTRDetails(@Nullable String str, boolean z, int i, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends DTRDetails>> continuation);

    @Nullable
    Object fetchReservationDetails(@Nullable String str, boolean z, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>> continuation);

    @Nullable
    Object fetchReservationForFacility(@Nullable x xVar, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends ResortReservationModel>> continuation);

    @Nullable
    Object getAvatarById(@NotNull String str, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends Avatar>> continuation);

    @CacheEvict(regions = {"MyPlans"})
    void invalidateCache();

    void updateOlciEligibilityItinerary(@Nullable ResortReservationModel reservationModel);
}
