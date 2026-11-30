package com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.mapper;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/mapper/SourceMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "<init>", "()V", "map", "input", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SourceMapper implements Mapper<SourceDTO, Source> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SourceDTO.values().length];
            try {
                iArr[SourceDTO.DLR_PARK_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SourceDTO.WDW_PARK_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SourceDTO.HKDL_PARK_APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SourceDTO.ROVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SourceDTO.PLAY_APP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SourceDTO.LRR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SourceDTO.CAST_APP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SourceDTO.OPSHEET.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper
    public Source map(SourceDTO input) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(input, "input");
        switch (WhenMappings.$EnumSwitchMapping$0[input.ordinal()]) {
            case 1:
                return Source.DLR_PARK_APP;
            case 2:
                return Source.WDW_PARK_APP;
            case 3:
                return Source.HKDL_PARK_APP;
            case 4:
                return Source.ROVER;
            case 5:
                return Source.PLAY_APP;
            case 6:
                return Source.LRR;
            case 7:
                return Source.CAST_APP;
            case 8:
                return Source.OPSHEET;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
