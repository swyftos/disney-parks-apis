package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.Experience;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001Jp\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u0011JF\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0003j\b\u0012\u0004\u0012\u00020\u0013`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0014J\f\u0010\u0015\u001a\u00020\r*\u00020\u0016H\u0016J\f\u0010\u0017\u001a\u00020\r*\u00020\u0016H\u0016¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepository;", "", "getExperiences", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "date", "Ljava/time/LocalDate;", "parkId", "", EADetailsManagerImpl.GUEST_IDS, "", "useServiceCache", "", "eligibilityGuestIds", "lightningToggle", "additionalEligibilityGuestIds", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/util/List;ZLjava/util/List;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDiningExperiences", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLightning", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Experience;", "isILL", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionTipBoardExperiencesAvailabilityRepository {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isILL(@NotNull OrionTipBoardExperiencesAvailabilityRepository orionTipBoardExperiencesAvailabilityRepository, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(experience, "$receiver");
            return OrionTipBoardExperiencesAvailabilityRepository.super.isILL(experience);
        }

        @Deprecated
        public static boolean isLightning(@NotNull OrionTipBoardExperiencesAvailabilityRepository orionTipBoardExperiencesAvailabilityRepository, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(experience, "$receiver");
            return OrionTipBoardExperiencesAvailabilityRepository.super.isLightning(experience);
        }
    }

    static /* synthetic */ Object getDiningExperiences$default(OrionTipBoardExperiencesAvailabilityRepository orionTipBoardExperiencesAvailabilityRepository, LocalDate localDate, String str, List list, boolean z, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDiningExperiences");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        return orionTipBoardExperiencesAvailabilityRepository.getDiningExperiences(localDate, str, list, z, continuation);
    }

    static /* synthetic */ Object getExperiences$default(OrionTipBoardExperiencesAvailabilityRepository orionTipBoardExperiencesAvailabilityRepository, LocalDate localDate, String str, List list, boolean z, List list2, boolean z2, List list3, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getExperiences");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        return orionTipBoardExperiencesAvailabilityRepository.getExperiences(localDate, str, list, z, list2, z2, list3, continuation);
    }

    @Nullable
    Object getDiningExperiences(@NotNull LocalDate localDate, @NotNull String str, @NotNull List<String> list, boolean z, @NotNull Continuation<? super Result<OrionDiningExperiences>> continuation);

    @Nullable
    Object getExperiences(@NotNull LocalDate localDate, @NotNull String str, @NotNull List<String> list, boolean z, @Nullable List<String> list2, boolean z2, @Nullable List<String> list3, @NotNull Continuation<? super Result<OrionExperiences>> continuation);

    default boolean isILL(@NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(experience, "<this>");
        return experience.getIndividual() != null;
    }

    default boolean isLightning(@NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(experience, "<this>");
        return experience.getFlex() != null;
    }
}
