package com.disney.wdpro.ma.orion.domain.repositories.plans;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionConflictConstantsKt;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanType;", "", "<init>", "(Ljava/lang/String;I)V", "DINE", "ACTIVITY", "NON_BOOKABLE", "GUEST_NOTE", EADetailsManagerImpl.INDIVIDUAL_POLICY_TYPE, EADetailsManagerImpl.FLEX_POLICY_TYPE, "VQ", "MOBILE_ORDER", "OTHER", OrionConflictConstantsKt.UNKNOWN, "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OrionPlanType {
    DINE,
    ACTIVITY,
    NON_BOOKABLE,
    GUEST_NOTE,
    INDIVIDUAL,
    FLEX,
    VQ,
    MOBILE_ORDER,
    OTHER,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<OrionPlanType> getEntries() {
        return $ENTRIES;
    }
}
