package com.disney.wdpro.ma.orion.ui.common.transformers;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionSegmentToMAPricingSegmentsSectionDataMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "guestMapper", "Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;)V", "map", "input", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSegmentToMAPricingSegmentsSectionDataMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSegmentToMAPricingSegmentsSectionDataMapper.kt\ncom/disney/wdpro/ma/orion/ui/common/transformers/OrionSegmentToMAPricingSegmentsSectionDataMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,19:1\n1563#2:20\n1634#2,3:21\n*S KotlinDebug\n*F\n+ 1 OrionSegmentToMAPricingSegmentsSectionDataMapper.kt\ncom/disney/wdpro/ma/orion/ui/common/transformers/OrionSegmentToMAPricingSegmentsSectionDataMapper\n*L\n16#1:20\n16#1:21,3\n*E\n"})
public final class OrionSegmentToMAPricingSegmentsSectionDataMapper implements ModelMapper<OrionSegment, MAPricingSegmentsSectionData> {
    public static final int $stable = 0;

    @NotNull
    private final OrionDomainGuestModelToUiGuestModelMapper guestMapper;

    @Inject
    public OrionSegmentToMAPricingSegmentsSectionDataMapper(@NotNull OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper) {
        Intrinsics.checkNotNullParameter(orionDomainGuestModelToUiGuestModelMapper, "guestMapper");
        this.guestMapper = orionDomainGuestModelToUiGuestModelMapper;
    }

    @NotNull
    public MAPricingSegmentsSectionData map(@NotNull OrionSegment input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String key = input.getKey();
        List guests = input.getGuests();
        OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper = this.guestMapper;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, 10));
        Iterator it = guests.iterator();
        while (it.hasNext()) {
            arrayList.add(orionDomainGuestModelToUiGuestModelMapper.map((OrionGuestModel) it.next()));
        }
        return new MAPricingSegmentsSectionData(key, arrayList);
    }
}
