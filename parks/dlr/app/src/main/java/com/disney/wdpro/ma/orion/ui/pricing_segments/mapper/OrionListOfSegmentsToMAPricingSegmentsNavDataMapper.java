package com.disney.wdpro.ma.orion.ui.pricing_segments.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/mapper/OrionListOfSegmentsToMAPricingSegmentsNavDataMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "orionGuestModelMapper", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;)V", "getOrionGuestModelMapper", "()Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "map", "input", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionListOfSegmentsToMAPricingSegmentsNavDataMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionListOfSegmentsToMAPricingSegmentsNavDataMapper.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/mapper/OrionListOfSegmentsToMAPricingSegmentsNavDataMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1563#2:25\n1634#2,2:26\n1563#2:28\n1634#2,3:29\n1636#2:32\n*S KotlinDebug\n*F\n+ 1 OrionListOfSegmentsToMAPricingSegmentsNavDataMapper.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/mapper/OrionListOfSegmentsToMAPricingSegmentsNavDataMapper\n*L\n14#1:25\n14#1:26,2\n17#1:28\n17#1:29,3\n14#1:32\n*E\n"})
public final class OrionListOfSegmentsToMAPricingSegmentsNavDataMapper implements ModelMapper<List<? extends OrionSegment>, List<? extends MAPricingSegmentsSectionData>> {
    public static final int $stable = 0;

    @NotNull
    private final OrionDomainGuestModelToUiGuestModelMapper orionGuestModelMapper;

    @Inject
    public OrionListOfSegmentsToMAPricingSegmentsNavDataMapper(@NotNull OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper) {
        Intrinsics.checkNotNullParameter(orionDomainGuestModelToUiGuestModelMapper, "orionGuestModelMapper");
        this.orionGuestModelMapper = orionDomainGuestModelToUiGuestModelMapper;
    }

    @NotNull
    public final OrionDomainGuestModelToUiGuestModelMapper getOrionGuestModelMapper() {
        return this.orionGuestModelMapper;
    }

    @NotNull
    public List<MAPricingSegmentsSectionData> map(@NotNull List<OrionSegment> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        List<OrionSegment> list = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OrionSegment orionSegment : list) {
            String key = orionSegment.getKey();
            List guests = orionSegment.getGuests();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, 10));
            Iterator it = guests.iterator();
            while (it.hasNext()) {
                arrayList2.add(this.orionGuestModelMapper.map((OrionGuestModel) it.next()));
            }
            arrayList.add(new MAPricingSegmentsSectionData(key, arrayList2));
        }
        return arrayList;
    }
}
