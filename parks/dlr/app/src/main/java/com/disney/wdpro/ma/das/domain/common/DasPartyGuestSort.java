package com.disney.wdpro.ma.das.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetailGuest;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\fJ*\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001a2\u0006\u0010\u0018\u001a\u00020\u0012H\u0002R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/common/DasPartyGuestSort;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "comparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ma/das/domain/common/DasPartyGuestSort$SortKey;", "Lkotlin/Comparator;", "getComparator", "()Ljava/util/Comparator;", "sortEntitlementDetailGuests", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetailGuest;", "guests", "keyForEntitlementDetailGuest", "guest", "keyForItineraryGuest", "guestId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "firstName", "lastName", "isRegisteredDasGuest", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isNamedDisplayText", "displayedText", "parseDisplayedName", "Lkotlin/Pair;", "SortKey", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasPartyGuestSort.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasPartyGuestSort.kt\ncom/disney/wdpro/ma/das/domain/common/DasPartyGuestSort\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public final class DasPartyGuestSort {

    @NotNull
    public static final DasPartyGuestSort INSTANCE = new DasPartyGuestSort();

    @NotNull
    private static final Comparator<SortKey> comparator;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/common/DasPartyGuestSort$SortKey;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "registeredDasGuest", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "namedGuest", "firstName", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "lastName", "guestId", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRegisteredDasGuest", "()Z", "getNamedGuest", "getFirstName", "()Ljava/lang/String;", "getLastName", "getGuestId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SortKey {

        @Nullable
        private final String firstName;

        @NotNull
        private final String guestId;

        @Nullable
        private final String lastName;
        private final boolean namedGuest;
        private final boolean registeredDasGuest;

        public SortKey(boolean z, boolean z2, @Nullable String str, @Nullable String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str3, "guestId");
            this.registeredDasGuest = z;
            this.namedGuest = z2;
            this.firstName = str;
            this.lastName = str2;
            this.guestId = str3;
        }

        public static /* synthetic */ SortKey copy$default(SortKey sortKey, boolean z, boolean z2, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = sortKey.registeredDasGuest;
            }
            if ((i & 2) != 0) {
                z2 = sortKey.namedGuest;
            }
            if ((i & 4) != 0) {
                str = sortKey.firstName;
            }
            if ((i & 8) != 0) {
                str2 = sortKey.lastName;
            }
            if ((i & 16) != 0) {
                str3 = sortKey.guestId;
            }
            String str4 = str3;
            String str5 = str;
            return sortKey.copy(z, z2, str5, str2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getRegisteredDasGuest() {
            return this.registeredDasGuest;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getNamedGuest() {
            return this.namedGuest;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getGuestId() {
            return this.guestId;
        }

        @NotNull
        public final SortKey copy(boolean registeredDasGuest, boolean namedGuest, @Nullable String firstName, @Nullable String lastName, @NotNull String guestId) {
            Intrinsics.checkNotNullParameter(guestId, "guestId");
            return new SortKey(registeredDasGuest, namedGuest, firstName, lastName, guestId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SortKey)) {
                return false;
            }
            SortKey sortKey = (SortKey) other;
            return this.registeredDasGuest == sortKey.registeredDasGuest && this.namedGuest == sortKey.namedGuest && Intrinsics.areEqual(this.firstName, sortKey.firstName) && Intrinsics.areEqual(this.lastName, sortKey.lastName) && Intrinsics.areEqual(this.guestId, sortKey.guestId);
        }

        @Nullable
        public final String getFirstName() {
            return this.firstName;
        }

        @NotNull
        public final String getGuestId() {
            return this.guestId;
        }

        @Nullable
        public final String getLastName() {
            return this.lastName;
        }

        public final boolean getNamedGuest() {
            return this.namedGuest;
        }

        public final boolean getRegisteredDasGuest() {
            return this.registeredDasGuest;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.registeredDasGuest) * 31) + Boolean.hashCode(this.namedGuest)) * 31;
            String str = this.firstName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.lastName;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.guestId.hashCode();
        }

        @NotNull
        public String toString() {
            return "SortKey(registeredDasGuest=" + this.registeredDasGuest + ", namedGuest=" + this.namedGuest + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", guestId=" + this.guestId + ")";
        }
    }

    static {
        final Comparator comparator2 = new Comparator() { // from class: com.disney.wdpro.ma.das.domain.common.DasPartyGuestSort$special$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Boolean.valueOf(((DasPartyGuestSort.SortKey) t2).getRegisteredDasGuest()), Boolean.valueOf(((DasPartyGuestSort.SortKey) t).getRegisteredDasGuest()));
            }
        };
        final Comparator comparator3 = new Comparator() { // from class: com.disney.wdpro.ma.das.domain.common.DasPartyGuestSort$special$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator2.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Boolean.valueOf(((DasPartyGuestSort.SortKey) t2).getNamedGuest()), Boolean.valueOf(((DasPartyGuestSort.SortKey) t).getNamedGuest()));
            }
        };
        final Comparator comparator4 = new Comparator() { // from class: com.disney.wdpro.ma.das.domain.common.DasPartyGuestSort$special$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String lowerCase;
                int iCompare = comparator3.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                String firstName = ((DasPartyGuestSort.SortKey) t).getFirstName();
                String lowerCase2 = null;
                if (firstName != null) {
                    lowerCase = firstName.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                String str = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                if (lowerCase == null) {
                    lowerCase = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                }
                String firstName2 = ((DasPartyGuestSort.SortKey) t2).getFirstName();
                if (firstName2 != null) {
                    lowerCase2 = firstName2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                }
                if (lowerCase2 != null) {
                    str = lowerCase2;
                }
                return ComparisonsKt.compareValues(lowerCase, str);
            }
        };
        final Comparator comparator5 = new Comparator() { // from class: com.disney.wdpro.ma.das.domain.common.DasPartyGuestSort$special$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String lowerCase;
                int iCompare = comparator4.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                String lastName = ((DasPartyGuestSort.SortKey) t).getLastName();
                String lowerCase2 = null;
                if (lastName != null) {
                    lowerCase = lastName.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                String str = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                if (lowerCase == null) {
                    lowerCase = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
                }
                String lastName2 = ((DasPartyGuestSort.SortKey) t2).getLastName();
                if (lastName2 != null) {
                    lowerCase2 = lastName2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                }
                if (lowerCase2 != null) {
                    str = lowerCase2;
                }
                return ComparisonsKt.compareValues(lowerCase, str);
            }
        };
        comparator = new Comparator() { // from class: com.disney.wdpro.ma.das.domain.common.DasPartyGuestSort$special$$inlined$thenBy$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator5.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((DasPartyGuestSort.SortKey) t).getGuestId(), ((DasPartyGuestSort.SortKey) t2).getGuestId());
            }
        };
    }

    private DasPartyGuestSort() {
    }

    private final boolean isNamedDisplayText(String displayedText, String guestId) {
        String string = StringsKt.trim(displayedText).toString();
        if (string.length() == 0) {
            return false;
        }
        String strTakeLast = StringsKt.takeLast(guestId, 4);
        return (Intrinsics.areEqual(string, strTakeLast) || StringsKt.endsWith$default(string, strTakeLast, false, 2, (Object) null)) ? false : true;
    }

    private final Pair<String, String> parseDisplayedName(String displayedText) {
        String string = StringsKt.trim(displayedText).toString();
        int iIndexOf$default = StringsKt.indexOf$default(string, ' ', 0, false, 6, (Object) null);
        if (iIndexOf$default <= 0) {
            return TuplesKt.to(string, ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
        }
        String strSubstring = string.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = string.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return TuplesKt.to(strSubstring, StringsKt.trim(strSubstring2).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortEntitlementDetailGuests$lambda$0(DasEntitlementDetailGuest dasEntitlementDetailGuest, DasEntitlementDetailGuest dasEntitlementDetailGuest2) {
        Comparator<SortKey> comparator2 = comparator;
        DasPartyGuestSort dasPartyGuestSort = INSTANCE;
        Intrinsics.checkNotNull(dasEntitlementDetailGuest);
        SortKey sortKeyKeyForEntitlementDetailGuest = dasPartyGuestSort.keyForEntitlementDetailGuest(dasEntitlementDetailGuest);
        Intrinsics.checkNotNull(dasEntitlementDetailGuest2);
        return comparator2.compare(sortKeyKeyForEntitlementDetailGuest, dasPartyGuestSort.keyForEntitlementDetailGuest(dasEntitlementDetailGuest2));
    }

    @NotNull
    public final Comparator<SortKey> getComparator() {
        return comparator;
    }

    @NotNull
    public final SortKey keyForEntitlementDetailGuest(@NotNull DasEntitlementDetailGuest guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        boolean zIsNamedDisplayText = isNamedDisplayText(guest.getDisplayedText(), guest.getGuestId());
        Pair<String, String> displayedName = zIsNamedDisplayText ? parseDisplayedName(guest.getDisplayedText()) : TuplesKt.to((Object) null, StringsKt.takeLast(guest.getGuestId(), 4));
        return new SortKey(Intrinsics.areEqual(guest.isGWD(), Boolean.TRUE) || (guest.isGWD() == null && guest.isPrimary()), zIsNamedDisplayText, (String) displayedName.component1(), (String) displayedName.component2(), guest.getGuestId());
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0045  */
    @NotNull
    public final SortKey keyForItineraryGuest(@NotNull String guestId, @Nullable String firstName, @Nullable String lastName, boolean isRegisteredDasGuest) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        boolean z = !(firstName == null || StringsKt.isBlank(firstName));
        String str = (firstName == null || StringsKt.isBlank(firstName)) ? null : firstName;
        if (firstName != null && !StringsKt.isBlank(firstName)) {
            if (lastName == null || StringsKt.isBlank(lastName)) {
                lastName = null;
            }
            if (lastName == null) {
                lastName = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
            }
        } else if (lastName == null) {
            lastName = StringsKt.takeLast(guestId, 4);
        } else {
            if (StringsKt.isBlank(lastName)) {
                lastName = null;
            }
            if (lastName == null) {
                lastName = StringsKt.takeLast(guestId, 4);
            }
        }
        return new SortKey(isRegisteredDasGuest, z, str, lastName, guestId);
    }

    @NotNull
    public final List<DasEntitlementDetailGuest> sortEntitlementDetailGuests(@NotNull List<DasEntitlementDetailGuest> guests) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        return CollectionsKt.sortedWith(guests, new Comparator() { // from class: com.disney.wdpro.ma.das.domain.common.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DasPartyGuestSort.sortEntitlementDetailGuests$lambda$0((DasEntitlementDetailGuest) obj, (DasEntitlementDetailGuest) obj2);
            }
        });
    }
}
