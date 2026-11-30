package com.disney.wdpro.ma.das.domain.repositories.availability.mapper;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponseV3;
import java.time.LocalDateTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/SingleExperienceAvailabilityResponseForGuestsMapper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;", "response", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleExperienceAvailabilityResponseForGuestsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleExperienceAvailabilityResponseForGuestsMapper.kt\ncom/disney/wdpro/ma/das/domain/repositories/availability/mapper/SingleExperienceAvailabilityResponseForGuestsMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
public final class SingleExperienceAvailabilityResponseForGuestsMapper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SingleExperienceAvailabilityResponseV3.Type.values().length];
            try {
                iArr[SingleExperienceAvailabilityResponseV3.Type.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SingleExperienceAvailabilityResponseV3.Type.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public SingleExperienceAvailabilityResponseForGuestsMapper() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final DasExperienceAvailabilityResponse invoke(@NotNull SingleExperienceAvailabilityResponseV3 response) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(response, "response");
        String id = response.getId();
        String str2 = (id == null || id.length() <= 0) ? null : id;
        if (str2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        SingleExperienceAvailabilityResponseV3.Type type = response.getType();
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
        LocalDateTime startDateTime = response.getStartDateTime();
        if (startDateTime == null) {
            throw new IllegalStateException("Start time should not be NULL");
        }
        LocalDateTime endDateTime = response.getEndDateTime();
        if (endDateTime != null) {
            return new DasExperienceAvailabilityResponse(str2, str3, true, startDateTime, endDateTime, response.getShowTimeSchedule(), response.getExperienceEndsBeforeParkClose());
        }
        throw new IllegalStateException("End time should not be NULL");
    }
}
