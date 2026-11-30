package com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionPark;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.AbbreviatedGuest;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ParkDetails;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ParksResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.PlanningParty;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/ParkAvailabilityResponseToOrionParksMapper;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/GuestToOrionParkEligibilityGuestMapper;", "guestMapper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/GuestToOrionParkEligibilityGuestMapper;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParksResponse;", "response", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionPark;", "invoke", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParksResponse;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/GuestToOrionParkEligibilityGuestMapper;", "getGuestMapper", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/GuestToOrionParkEligibilityGuestMapper;", "Lcom/disney/wdpro/commons/x;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkAvailabilityResponseToOrionParksMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkAvailabilityResponseToOrionParksMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/ParkAvailabilityResponseToOrionParksMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1617#2,9:45\n1869#2:54\n1563#2:56\n1634#2,3:57\n1870#2:61\n1626#2:62\n1#3:55\n1#3:60\n*S KotlinDebug\n*F\n+ 1 ParkAvailabilityResponseToOrionParksMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/ParkAvailabilityResponseToOrionParksMapper\n*L\n16#1:45,9\n16#1:54\n36#1:56\n36#1:57,3\n16#1:61\n16#1:62\n16#1:60\n*E\n"})
public final class ParkAvailabilityResponseToOrionParksMapper {

    @NotNull
    private final GuestToOrionParkEligibilityGuestMapper guestMapper;

    @NotNull
    private final x time;

    @Inject
    public ParkAvailabilityResponseToOrionParksMapper(@NotNull GuestToOrionParkEligibilityGuestMapper guestToOrionParkEligibilityGuestMapper, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(guestToOrionParkEligibilityGuestMapper, "guestMapper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.guestMapper = guestToOrionParkEligibilityGuestMapper;
        this.time = xVar;
    }

    @NotNull
    public final GuestToOrionParkEligibilityGuestMapper getGuestMapper() {
        return this.guestMapper;
    }

    @NotNull
    public final List<OrionPark> invoke(@NotNull ParksResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        List<ParkDetails> parks = response.getParks();
        if (parks == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (ParkDetails parkDetails : parks) {
            String id = parkDetails.getId();
            OrionPark orionPark = null;
            ArrayList arrayList2 = null;
            if (id != null) {
                Boolean selected = parkDetails.getSelected();
                boolean zBooleanValue = selected != null ? selected.booleanValue() : false;
                List guestIds = parkDetails.getGuestIds();
                if (guestIds == null) {
                    PlanningParty onboarding = parkDetails.getOnboarding();
                    guestIds = onboarding != null ? onboarding.getGuestIds() : null;
                }
                boolean z = parkDetails.getOnboarding() != null;
                PlanningParty onboarding2 = parkDetails.getOnboarding();
                LocalDateTime startDateTime = onboarding2 != null ? onboarding2.getStartDateTime() : null;
                boolean zAreEqual = startDateTime != null ? Intrinsics.areEqual(TimeExtensionsKt.toLocalDate(this.time), startDateTime.toLocalDate()) : false;
                List additionalEligibilityGuestIds = parkDetails.getAdditionalEligibilityGuestIds();
                OrionPark.OrionOnboardedParty orionOnboardedParty = guestIds != null ? new OrionPark.OrionOnboardedParty(guestIds) : null;
                List eligibilityGuests = parkDetails.getEligibilityGuests();
                if (eligibilityGuests != null) {
                    List list = eligibilityGuests;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(this.guestMapper.map((AbbreviatedGuest) it.next()));
                    }
                }
                orionPark = new OrionPark(id, zBooleanValue, z, true, zAreEqual, orionOnboardedParty, arrayList2, additionalEligibilityGuestIds);
            }
            if (orionPark != null) {
                arrayList.add(orionPark);
            }
        }
        return arrayList;
    }
}
