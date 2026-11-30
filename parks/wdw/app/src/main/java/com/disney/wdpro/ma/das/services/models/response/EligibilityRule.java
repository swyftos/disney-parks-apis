package com.disney.wdpro.ma.das.services.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/EligibilityRule;", _UrlKt.FRAGMENT_ENCODE_SET, "type", "Lcom/disney/wdpro/ma/das/services/models/response/EligibilityRule$Type;", "guestIds", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/services/models/response/EligibilityRule$Type;Ljava/util/List;)V", "getType", "()Lcom/disney/wdpro/ma/das/services/models/response/EligibilityRule$Type;", "getGuestIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "Type", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EligibilityRule {

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/EligibilityRule$Type;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;I)V", "VALID_ADMISSION_NEEDED", "INVALID_PARK_ADMISSION", "NOT_IN_ANY_PARK", "NOT_IN_PARK", "EXPERIENCE_LIMIT_REACHED", "PRODUCT_TYPE_LIMIT_REACHED", "PRIMARY_GUEST_NOT_ELIGIBLE", "TOO_EARLY", "TOO_EARLY_FOR_PARK_HOPPING", "RESORT_RESERVATION_NEEDED", "PARK_RESERVATION_NEEDED", "GENIE_PLUS_NEEDED", "ALREADY_PURCHASED", "ELIGIBLE", "TOO_EARLY_FOR_FIRST_PARK", "PURCHASE_SEGMENT_SUSPENDED", "INELIGIBLE_TO_MODIFY", "PRODUCT_ALREADY_IN_ORDER", "UNKNOWN", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        VALID_ADMISSION_NEEDED,
        INVALID_PARK_ADMISSION,
        NOT_IN_ANY_PARK,
        NOT_IN_PARK,
        EXPERIENCE_LIMIT_REACHED,
        PRODUCT_TYPE_LIMIT_REACHED,
        PRIMARY_GUEST_NOT_ELIGIBLE,
        TOO_EARLY,
        TOO_EARLY_FOR_PARK_HOPPING,
        RESORT_RESERVATION_NEEDED,
        PARK_RESERVATION_NEEDED,
        GENIE_PLUS_NEEDED,
        ALREADY_PURCHASED,
        ELIGIBLE,
        TOO_EARLY_FOR_FIRST_PARK,
        PURCHASE_SEGMENT_SUSPENDED,
        INELIGIBLE_TO_MODIFY,
        PRODUCT_ALREADY_IN_ORDER,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public EligibilityRule(@Nullable Type type, @Nullable List<String> list) {
        this.type = type;
        this.guestIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EligibilityRule copy$default(EligibilityRule eligibilityRule, Type type, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            type = eligibilityRule.type;
        }
        if ((i & 2) != 0) {
            list = eligibilityRule.guestIds;
        }
        return eligibilityRule.copy(type, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final List<String> component2() {
        return this.guestIds;
    }

    @NotNull
    public final EligibilityRule copy(@Nullable Type type, @Nullable List<String> guestIds) {
        return new EligibilityRule(type, guestIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EligibilityRule)) {
            return false;
        }
        EligibilityRule eligibilityRule = (EligibilityRule) other;
        return this.type == eligibilityRule.type && Intrinsics.areEqual(this.guestIds, eligibilityRule.guestIds);
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        Type type = this.type;
        int iHashCode = (type == null ? 0 : type.hashCode()) * 31;
        List<String> list = this.guestIds;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EligibilityRule(type=" + this.type + ", guestIds=" + this.guestIds + ")";
    }
}
