package com.disney.wdpro.ma.das.domain.repositories.availability.mapper;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.services.models.response.ExperienceAvailabilityResponseV2;
import com.disney.wdpro.ma.das.services.models.response.ExperienceAvailabilityV2;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/FdsAvailabilityResponseMapper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "invoke", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;", "response", "Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityResponseV2;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFdsAvailabilityResponseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FdsAvailabilityResponseMapper.kt\ncom/disney/wdpro/ma/das/domain/repositories/availability/mapper/FdsAvailabilityResponseMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,29:1\n1563#2:30\n1634#2,2:31\n1636#2:34\n1#3:33\n*S KotlinDebug\n*F\n+ 1 FdsAvailabilityResponseMapper.kt\ncom/disney/wdpro/ma/das/domain/repositories/availability/mapper/FdsAvailabilityResponseMapper\n*L\n12#1:30\n12#1:31,2\n12#1:34\n*E\n"})
public final class FdsAvailabilityResponseMapper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExperienceAvailabilityV2.Type.values().length];
            try {
                iArr[ExperienceAvailabilityV2.Type.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExperienceAvailabilityV2.Type.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public FdsAvailabilityResponseMapper() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final List<DasExperienceAvailabilityResponse> invoke(@NotNull ExperienceAvailabilityResponseV2 response) throws NoWhenBranchMatchedException {
        String str;
        LocalDateTime localDateTime;
        LocalDateTime localDateTime2;
        Intrinsics.checkNotNullParameter(response, "response");
        List experiences = response.getExperiences();
        if (experiences == null) {
            return CollectionsKt.emptyList();
        }
        List<ExperienceAvailabilityV2> list = experiences;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ExperienceAvailabilityV2 experienceAvailabilityV2 : list) {
            String id = experienceAvailabilityV2.getId();
            String str2 = (id == null || id.length() <= 0) ? null : id;
            if (str2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ExperienceAvailabilityV2.Type type = experienceAvailabilityV2.getType();
            int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i == -1) {
                throw new IllegalStateException("Fds for unsupported facility type");
            }
            if (i == 1) {
                str = "Attraction";
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "Entertainment";
            }
            String str3 = str;
            LocalDateTime nextAvailableStartDateTime = experienceAvailabilityV2.getNextAvailableStartDateTime();
            if (nextAvailableStartDateTime == null || (localDateTime = LocalDateTime.parse(nextAvailableStartDateTime.toString())) == null) {
                throw new IllegalStateException("Return time should not be null");
            }
            LocalDateTime nextAvailableEndDateTime = experienceAvailabilityV2.getNextAvailableEndDateTime();
            if (nextAvailableEndDateTime == null || (localDateTime2 = LocalDateTime.parse(nextAvailableEndDateTime.toString())) == null) {
                throw new IllegalStateException("Return time should not be null");
            }
            Boolean available = experienceAvailabilityV2.getAvailable();
            arrayList.add(new DasExperienceAvailabilityResponse(str2, str3, available != null ? available.booleanValue() : false, localDateTime, localDateTime2, experienceAvailabilityV2.getShowTime(), false));
        }
        return arrayList;
    }
}
