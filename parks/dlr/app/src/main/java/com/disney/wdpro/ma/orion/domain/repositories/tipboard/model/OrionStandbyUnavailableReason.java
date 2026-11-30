package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionConflictConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyUnavailableReason;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STANDBY_ENABLED", "TEMPORARILY_DOWN", "NO_MORE_SHOWS", "INVALID_FACILITY_TYPE", "NO_OPERATING_STATUS", OrionConflictConstantsKt.UNKNOWN, "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OrionStandbyUnavailableReason {
    NOT_STANDBY_ENABLED,
    TEMPORARILY_DOWN,
    NO_MORE_SHOWS,
    INVALID_FACILITY_TYPE,
    NO_OPERATING_STATUS,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<OrionStandbyUnavailableReason> getEntries() {
        return $ENTRIES;
    }
}
