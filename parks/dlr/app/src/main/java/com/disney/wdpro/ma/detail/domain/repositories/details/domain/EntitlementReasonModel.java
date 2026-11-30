package com.disney.wdpro.ma.detail.domain.repositories.details.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementReasonModel;", "", "<init>", "(Ljava/lang/String;I)V", "ACCESSIBILITY", "ADVANCED_ACCESSIBILITY", "LOCATION_RETURN_TIME", "RIDER_SWITCH", "RESORT_HOTEL_BENEFIT", "NOT_FOUND", "isAccessibility", "", "isDisabilityAccessService", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public enum EntitlementReasonModel {
    ACCESSIBILITY,
    ADVANCED_ACCESSIBILITY,
    LOCATION_RETURN_TIME,
    RIDER_SWITCH,
    RESORT_HOTEL_BENEFIT,
    NOT_FOUND;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<EntitlementReasonModel> getEntries() {
        return $ENTRIES;
    }

    public final boolean isAccessibility() {
        return this == ACCESSIBILITY || this == ADVANCED_ACCESSIBILITY;
    }

    public final boolean isDisabilityAccessService() {
        return this == ACCESSIBILITY;
    }
}
