package com.disney.wdpro.ma.das.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule;", "Landroid/os/Parcelable;", "type", "Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", "guestIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;Ljava/util/List;)V", "getType", "()Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", "getGuestIds", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "toString", "writeToParcel", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dest", "Landroid/os/Parcel;", "flags", LSEventsConstantsKt.TYPE, "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasEligibilityRule implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DasEligibilityRule> CREATOR = new Creator();

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final Type type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasEligibilityRule> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasEligibilityRule createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DasEligibilityRule(Type.valueOf(parcel.readString()), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasEligibilityRule[] newArray(int i) {
            return new DasEligibilityRule[i];
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;I)V", "INVALID_PARK_ADMISSION", "NOT_IN_PARK", "LIMIT_REACHED", "WAIT", "PRIMARY_GUEST_NOT_ELIGIBLE", "RESORT_RESERVATION_NEEDED", "ELIGIBLE", "cmsKeys", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getCmsKeys", "()Ljava/util/List;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        INVALID_PARK_ADMISSION,
        NOT_IN_PARK,
        LIMIT_REACHED,
        WAIT,
        PRIMARY_GUEST_NOT_ELIGIBLE,
        RESORT_RESERVATION_NEEDED,
        ELIGIBLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Type.values().length];
                try {
                    iArr[Type.LIMIT_REACHED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Type.WAIT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final List<String> getCmsKeys() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i != 1) {
                return i != 2 ? CollectionsKt.listOf(name()) : CollectionsKt.listOf(new String[]{"TOO_EARLY", name()});
            }
            return CollectionsKt.listOf(new String[]{"PRODUCT_TYPE_LIMIT_REACHED", "EXPERIENCE_LIMIT_REACHED", name()});
        }
    }

    public DasEligibilityRule(@NotNull Type type, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        this.type = type;
        this.guestIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasEligibilityRule copy$default(DasEligibilityRule dasEligibilityRule, Type type, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            type = dasEligibilityRule.type;
        }
        if ((i & 2) != 0) {
            list = dasEligibilityRule.guestIds;
        }
        return dasEligibilityRule.copy(type, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @NotNull
    public final List<String> component2() {
        return this.guestIds;
    }

    @NotNull
    public final DasEligibilityRule copy(@NotNull Type type, @NotNull List<String> guestIds) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        return new DasEligibilityRule(type, guestIds);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasEligibilityRule)) {
            return false;
        }
        DasEligibilityRule dasEligibilityRule = (DasEligibilityRule) other;
        return this.type == dasEligibilityRule.type && Intrinsics.areEqual(this.guestIds, dasEligibilityRule.guestIds);
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.guestIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasEligibilityRule(type=" + this.type + ", guestIds=" + this.guestIds + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeStringList(this.guestIds);
    }
}
