package com.disney.wdpro.ma.orion.domain.repositories.genieplus.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailableDates;
import com.disney.wdpro.ma.orion.services.ea.models.response.EligibleDate;
import com.disney.wdpro.ma.orion.services.ea.models.response.EligibleDatesResponse;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002J\u000e\u0010\b\u001a\u00020\t*\u0004\u0018\u00010\nH\u0002¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailableDatesMapper;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates;", "response", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDatesResponse;", "toOrionGeniePlusDayPriorMode", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusDayPriorMode;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDatesResponse$Mode;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusAvailableDatesMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusAvailableDatesMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailableDatesMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1617#2,9:36\n1869#2:45\n1870#2:47\n1626#2:48\n1#3:46\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusAvailableDatesMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailableDatesMapper\n*L\n16#1:36,9\n16#1:45\n16#1:47\n16#1:48\n16#1:46\n*E\n"})
public final class OrionGeniePlusAvailableDatesMapper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EligibleDatesResponse.Mode.values().length];
            try {
                iArr[EligibleDatesResponse.Mode.DATE_PRIOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionGeniePlusAvailableDatesMapper() {
    }

    private final OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode toOrionGeniePlusDayPriorMode(EligibleDatesResponse.Mode mode) {
        return (mode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) == 1 ? OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode.DAY_PRIOR : OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode.TODAY_ONLY;
    }

    @NotNull
    public final OrionGeniePlusAvailableDates invoke(@NotNull EligibleDatesResponse response) {
        List listEmptyList;
        OrionGeniePlusAvailableDates.OrionGeniePlusAvailableDate orionGeniePlusAvailableDate;
        LocalDate localDate;
        Intrinsics.checkNotNullParameter(response, "response");
        List<EligibleDate> eligibleDates = response.getEligibleDates();
        if (eligibleDates != null) {
            listEmptyList = new ArrayList();
            for (EligibleDate eligibleDate : eligibleDates) {
                LocalDateTime dateTime = eligibleDate.getDateTime();
                if (dateTime == null || (localDate = dateTime.toLocalDate()) == null) {
                    orionGeniePlusAvailableDate = null;
                } else {
                    Boolean available = eligibleDate.getAvailable();
                    boolean zBooleanValue = available != null ? available.booleanValue() : false;
                    Boolean selected = eligibleDate.getSelected();
                    orionGeniePlusAvailableDate = new OrionGeniePlusAvailableDates.OrionGeniePlusAvailableDate(localDate, zBooleanValue, selected != null ? selected.booleanValue() : false);
                }
                if (orionGeniePlusAvailableDate != null) {
                    listEmptyList.add(orionGeniePlusAvailableDate);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new OrionGeniePlusAvailableDates(listEmptyList, toOrionGeniePlusDayPriorMode(response.getMode()));
    }
}
