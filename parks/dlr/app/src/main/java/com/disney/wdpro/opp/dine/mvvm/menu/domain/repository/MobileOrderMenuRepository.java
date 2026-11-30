package com.disney.wdpro.opp.dine.mvvm.menu.domain.repository;

import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityWrapper;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0013\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getFacilityMenuWrapper", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityWrapper;", "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startTime", "endTime", "getFacilityMenuWrapper-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDinePlanEligibility", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlan;", "date", "Ljava/util/Date;", "getDinePlanEligibility-gIAlu-s", "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFacilityById", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "getFacilityById-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderMenuRepository {
    /* JADX INFO: renamed from: getFacilityMenuWrapper-BWLJW6A$default, reason: not valid java name */
    static /* synthetic */ Object m216getFacilityMenuWrapperBWLJW6A$default(MobileOrderMenuRepository mobileOrderMenuRepository, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFacilityMenuWrapper-BWLJW6A");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return mobileOrderMenuRepository.mo219getFacilityMenuWrapperBWLJW6A(str, str2, str3, continuation);
    }

    @Nullable
    /* JADX INFO: renamed from: getDinePlanEligibility-gIAlu-s, reason: not valid java name */
    Object mo217getDinePlanEligibilitygIAlus(@NotNull Date date, @NotNull Continuation<? super Result<? extends DinePlan>> continuation);

    @Nullable
    /* JADX INFO: renamed from: getFacilityById-gIAlu-s, reason: not valid java name */
    Object mo218getFacilityByIdgIAlus(@NotNull String str, @NotNull Continuation<? super Result<Facility>> continuation);

    @Nullable
    /* JADX INFO: renamed from: getFacilityMenuWrapper-BWLJW6A, reason: not valid java name */
    Object mo219getFacilityMenuWrapperBWLJW6A(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super Result<FacilityWrapper>> continuation);
}
