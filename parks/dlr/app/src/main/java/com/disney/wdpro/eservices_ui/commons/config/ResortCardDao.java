package com.disney.wdpro.eservices_ui.commons.config;

import com.disney.wdpro.eservices_ui.commons.dto.ResortCardEntity;
import com.disney.wdpro.eservices_ui.commons.dto.ResortCardWithContentDetailAndCtaLabels;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\nH§@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\nH'J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0005H'¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/config/ResortCardDao;", "", "<init>", "()V", "insertResortCard", "", "resortCardEntity", "Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;", "(Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertResortCards", "", "resortCards", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteResortCards", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResortCardByFacility", "Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardWithContentDetailAndCtaLabels;", "facilityId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResortCards", "deleteResortCard", "insertResortCardForTesting", "getResortCardByFacilityATest", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ResortCardDao {
    public abstract int deleteResortCard(@NotNull ResortCardEntity resortCardEntity);

    @Nullable
    public abstract Object deleteResortCards(@NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object getResortCardByFacility(long j, @NotNull Continuation<? super ResortCardWithContentDetailAndCtaLabels> continuation);

    @Nullable
    public abstract ResortCardWithContentDetailAndCtaLabels getResortCardByFacilityATest(long facilityId);

    @NotNull
    public abstract List<ResortCardEntity> getResortCards();

    @Nullable
    public abstract Object insertResortCard(@NotNull ResortCardEntity resortCardEntity, @NotNull Continuation<? super Long> continuation) throws Exception;

    public abstract long insertResortCardForTesting(@NotNull ResortCardEntity resortCardEntity);

    @Nullable
    public abstract Object insertResortCards(@NotNull List<ResortCardEntity> list, @NotNull Continuation<? super List<Long>> continuation) throws Exception;
}
