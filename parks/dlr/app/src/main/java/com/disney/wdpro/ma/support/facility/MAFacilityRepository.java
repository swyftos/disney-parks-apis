package com.disney.wdpro.ma.support.facility;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J&\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0003j\b\u0012\u0004\u0012\u00020\t`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\nJ&\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\nJ8\u0010\f\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r0\u0003j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r`\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\rH¦@¢\u0006\u0002\u0010\u000fJ&\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\n¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "", "findWithId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "id", "", "getMAThemeParkFromFacilityId", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAThemePark;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findWithIdSuspend", "findWithIdListSuspend", "", "ids", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findWithIdAndNoEntityType", "ma-facility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAFacilityRepository {
    @Deprecated(message = "Use the suspend function instead.")
    @NotNull
    Result<MAFacility> findWithId(@NotNull String id);

    @Nullable
    Object findWithIdAndNoEntityType(@NotNull String str, @NotNull Continuation<? super Result<? extends MAFacility>> continuation);

    @Nullable
    Object findWithIdListSuspend(@NotNull List<String> list, @NotNull Continuation<? super Result<? extends List<? extends MAFacility>>> continuation);

    @Nullable
    Object findWithIdSuspend(@NotNull String str, @NotNull Continuation<? super Result<? extends MAFacility>> continuation);

    @Nullable
    Object getMAThemeParkFromFacilityId(@NotNull String str, @NotNull Continuation<? super Result<MAFacility.MAThemePark>> continuation);
}
