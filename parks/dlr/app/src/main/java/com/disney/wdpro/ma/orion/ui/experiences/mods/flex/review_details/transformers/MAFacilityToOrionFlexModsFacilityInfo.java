package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.transformers;

import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/transformers/MAFacilityToOrionFlexModsFacilityInfo;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "<init>", "()V", "map", "input", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAFacilityToOrionFlexModsFacilityInfo implements ModelMapper<MAFacility, OrionFlexModsFacilityInfo> {
    public static final int $stable = 0;

    @Inject
    public MAFacilityToOrionFlexModsFacilityInfo() {
    }

    @Nullable
    public OrionFlexModsFacilityInfo map(@NotNull MAFacility input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input instanceof MAFacility.MAAttraction) {
            MAFacility.MAAttraction mAAttraction = (MAFacility.MAAttraction) input;
            return new OrionFlexModsFacilityInfo(mAAttraction.getParkName(), mAAttraction.getName(), mAAttraction.getHeight(), mAAttraction.getImageUrl());
        }
        if (!(input instanceof MAFacility.MAEntertainment)) {
            return null;
        }
        MAFacility.MAEntertainment mAEntertainment = (MAFacility.MAEntertainment) input;
        return new OrionFlexModsFacilityInfo(mAEntertainment.getParkName(), mAEntertainment.getName(), "", mAEntertainment.getImageUrl());
    }
}
