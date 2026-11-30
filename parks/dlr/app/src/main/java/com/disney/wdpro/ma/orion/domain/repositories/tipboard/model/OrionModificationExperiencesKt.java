package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002¨\u0006\u0005"}, d2 = {"toOrionExperience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;", "isAvailable", "", "orion-domain_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionModificationExperiencesKt {
    public static final boolean isAvailable(@NotNull OrionModificationExperience orionModificationExperience) {
        Intrinsics.checkNotNullParameter(orionModificationExperience, "<this>");
        OrionFlex flexProduct = orionModificationExperience.getFlexProduct();
        if (flexProduct != null) {
            return Intrinsics.areEqual(flexProduct.getAvailable(), Boolean.TRUE);
        }
        return false;
    }

    @NotNull
    public static final OrionExperience toOrionExperience(@NotNull OrionModificationExperience orionModificationExperience) {
        Intrinsics.checkNotNullParameter(orionModificationExperience, "<this>");
        return new OrionExperience(orionModificationExperience.getId(), orionModificationExperience.getType(), orionModificationExperience.getName(), orionModificationExperience.getHeight(), orionModificationExperience.getImageUrl(), orionModificationExperience.getShowtimes(), orionModificationExperience.getStandbyWait(), null, null, orionModificationExperience.getFlexProduct(), null);
    }
}
