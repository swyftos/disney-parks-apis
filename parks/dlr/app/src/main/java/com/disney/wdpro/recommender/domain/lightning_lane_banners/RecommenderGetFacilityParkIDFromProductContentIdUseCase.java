package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderGetFacilityParkIDFromProductContentIdUseCase;", "", "<init>", "()V", "invoke", "", "productContentId", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderGetFacilityParkIDFromProductContentIdUseCase {
    public static final int $stable = 0;

    @NotNull
    private static final String ANIMAL_KINGDOM_ID = "80007823";

    @NotNull
    private static final String EPCOT_ID = "80007838";

    @NotNull
    private static final String HOLLYWOOD_STUDIOS_ID = "80007998";

    @NotNull
    private static final String MAGIC_KINGDOM_ID = "80007944";

    @Inject
    public RecommenderGetFacilityParkIDFromProductContentIdUseCase() {
    }

    @Nullable
    public final String invoke(@Nullable String productContentId) {
        if (productContentId == null) {
            return null;
        }
        switch (productContentId) {
            case "HOLLYWOOD_STUDIOS":
                return HOLLYWOOD_STUDIOS_ID;
            case "ANIMAL_KINGDOM":
                return ANIMAL_KINGDOM_ID;
            case "MAGIC_KINGDOM":
                return MAGIC_KINGDOM_ID;
            case "EPCOT":
                return EPCOT_ID;
            default:
                return null;
        }
    }
}
