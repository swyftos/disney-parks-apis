package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVQUnavailableReason;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_VQ_ENABLED", "DISTRIBUTION_ENDED", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OrionVQUnavailableReason {
    NOT_VQ_ENABLED,
    DISTRIBUTION_ENDED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<OrionVQUnavailableReason> getEntries() {
        return $ENTRIES;
    }
}
