package com.disney.wdpro.ma.support.itinerary.cache;

import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.itinerary.R;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b2\b\u0086\b\u0018\u0000 D2\u00020\u0001:\u0002CDB\u0093\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u00103\u001a\u00020\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\bHÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010(J\t\u00109\u001a\u00020\bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¸\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010>J\u0013\u0010?\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020\u0010HÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0019¨\u0006E"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "", "guestId", "", "firstName", "lastName", "mepSerialNumber", "active", "", "avatarImage", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "planId", "bookingId", "canModify", "canCancel", "usesRemaining", "", "isOwner", "guestTicketType", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "orderId", "itemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;ZLcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;Ljava/lang/String;Ljava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "getFirstName", "getLastName", "getMepSerialNumber", "getActive", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAvatarImage", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getPlanId", "getBookingId", "getCanModify", "()Z", "getCanCancel", "getUsesRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGuestTicketType", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "getOrderId", "getItemId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;ZLcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "equals", "other", "hashCode", "toString", "MAEntitlementGuestTicketType", "Companion", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAEntitlementGuestDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Boolean active;

    @NotNull
    private final MAImageAssetType avatarImage;

    @Nullable
    private final String bookingId;
    private final boolean canCancel;
    private final boolean canModify;

    @Nullable
    private final String firstName;

    @NotNull
    private final String guestId;

    @Nullable
    private final MAEntitlementGuestTicketType guestTicketType;
    private final boolean isOwner;

    @Nullable
    private final String itemId;

    @Nullable
    private final String lastName;

    @Nullable
    private final String mepSerialNumber;

    @Nullable
    private final String orderId;

    @Nullable
    private final String planId;

    @Nullable
    private final Integer usesRemaining;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007J\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$Companion;", "", "<init>", "()V", "getWdwComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "Lkotlin/Comparator;", "getDlrComparator", "getGuestTicketType", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "guestType", "", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Comparator<MAEntitlementGuestDetails> getDlrComparator() {
            final Comparator comparator = new Comparator() { // from class: com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails$Companion$getDlrComparator$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((MAEntitlementGuestDetails) t2).getFirstName(), ((MAEntitlementGuestDetails) t).getFirstName());
                }
            };
            return new Comparator() { // from class: com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails$Companion$getDlrComparator$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((MAEntitlementGuestDetails) t).getLastName(), ((MAEntitlementGuestDetails) t2).getLastName());
                }
            };
        }

        @NotNull
        public final MAEntitlementGuestTicketType getGuestTicketType(@Nullable String guestType) {
            MAEntitlementGuestTicketType.Ticket ticket = MAEntitlementGuestTicketType.Ticket.INSTANCE;
            if (Intrinsics.areEqual(guestType, ticket.getId())) {
                return ticket;
            }
            MAEntitlementGuestTicketType.Pass pass = MAEntitlementGuestTicketType.Pass.INSTANCE;
            if (Intrinsics.areEqual(guestType, pass.getId())) {
                return pass;
            }
            MAEntitlementGuestTicketType.Special special = MAEntitlementGuestTicketType.Special.INSTANCE;
            return Intrinsics.areEqual(guestType, special.getId()) ? special : new MAEntitlementGuestTicketType.Unknown(guestType);
        }

        @NotNull
        public final Comparator<MAEntitlementGuestDetails> getWdwComparator() {
            final Comparator comparator = new Comparator() { // from class: com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails$Companion$getWdwComparator$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((MAEntitlementGuestDetails) t2).getActive(), ((MAEntitlementGuestDetails) t).getActive());
                }
            };
            final Comparator comparator2 = new Comparator() { // from class: com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails$Companion$getWdwComparator$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((MAEntitlementGuestDetails) t).getMepSerialNumber(), ((MAEntitlementGuestDetails) t2).getMepSerialNumber());
                }
            };
            final Comparator comparator3 = new Comparator() { // from class: com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails$Companion$getWdwComparator$$inlined$thenBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator2.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((MAEntitlementGuestDetails) t).getFirstName(), ((MAEntitlementGuestDetails) t2).getFirstName());
                }
            };
            return new Comparator() { // from class: com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails$Companion$getWdwComparator$$inlined$thenBy$3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator3.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((MAEntitlementGuestDetails) t).getLastName(), ((MAEntitlementGuestDetails) t2).getLastName());
                }
            };
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0004\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "", "id", "", "icon", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;)V", "getId", "()Ljava/lang/String;", "getIcon", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "Ticket", "Pass", "Special", "Unknown", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType$Pass;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType$Special;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType$Ticket;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType$Unknown;", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MAEntitlementGuestTicketType {

        @NotNull
        private final MAImageAssetType icon;

        @NotNull
        private final String id;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType$Pass;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "<init>", "()V", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Pass extends MAEntitlementGuestTicketType {

            @NotNull
            public static final Pass INSTANCE = new Pass();

            private Pass() {
                super("annual-pass", new MAImageAssetType.MAPeptasiaIcon("\ue0e6", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_slate_900)), null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType$Special;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "<init>", "()V", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Special extends MAEntitlementGuestTicketType {

            @NotNull
            public static final Special INSTANCE = new Special();

            private Special() {
                super("special", new MAImageAssetType.MAPeptasiaIcon("\ue144", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_slate_900)), null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType$Ticket;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "<init>", "()V", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Ticket extends MAEntitlementGuestTicketType {

            @NotNull
            public static final Ticket INSTANCE = new Ticket();

            private Ticket() {
                super("ticket", new MAImageAssetType.MAPeptasiaIcon("\ue0c2", 42.0f, new MAColorType.MAResourceColor(R.color.hyperion_slate_900)), null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0015\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType$Unknown;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "unknownId", "", "<init>", "(Ljava/lang/String;)V", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Unknown extends MAEntitlementGuestTicketType {

            @Nullable
            private final String unknownId;

            public Unknown(@Nullable String str) {
                super(str == null ? "NULL" : str, new MAImageAssetType.MAResourceImage(R.drawable.ma_avatar_placeholder, null, 2, null), null);
                this.unknownId = str;
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            private final String getUnknownId() {
                return this.unknownId;
            }

            public static /* synthetic */ Unknown copy$default(Unknown unknown, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = unknown.unknownId;
                }
                return unknown.copy(str);
            }

            @NotNull
            public final Unknown copy(@Nullable String unknownId) {
                return new Unknown(unknownId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Unknown) && Intrinsics.areEqual(this.unknownId, ((Unknown) other).unknownId);
            }

            public int hashCode() {
                String str = this.unknownId;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "Unknown(unknownId=" + this.unknownId + ")";
            }
        }

        public /* synthetic */ MAEntitlementGuestTicketType(String str, MAImageAssetType mAImageAssetType, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, mAImageAssetType);
        }

        @NotNull
        public final MAImageAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        private MAEntitlementGuestTicketType(String str, MAImageAssetType mAImageAssetType) {
            this.id = str;
            this.icon = mAImageAssetType;
        }
    }

    public MAEntitlementGuestDetails(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @NotNull MAImageAssetType mAImageAssetType, @Nullable String str5, @Nullable String str6, boolean z, boolean z2, @Nullable Integer num, boolean z3, @Nullable MAEntitlementGuestTicketType mAEntitlementGuestTicketType, @Nullable String str7, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(mAImageAssetType, "avatarImage");
        this.guestId = str;
        this.firstName = str2;
        this.lastName = str3;
        this.mepSerialNumber = str4;
        this.active = bool;
        this.avatarImage = mAImageAssetType;
        this.planId = str5;
        this.bookingId = str6;
        this.canModify = z;
        this.canCancel = z2;
        this.usesRemaining = num;
        this.isOwner = z3;
        this.guestTicketType = mAEntitlementGuestTicketType;
        this.orderId = str7;
        this.itemId = str8;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getCanCancel() {
        return this.canCancel;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getUsesRemaining() {
        return this.usesRemaining;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsOwner() {
        return this.isOwner;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final MAEntitlementGuestTicketType getGuestTicketType() {
        return this.guestTicketType;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getActive() {
        return this.active;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MAImageAssetType getAvatarImage() {
        return this.avatarImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getCanModify() {
        return this.canModify;
    }

    @NotNull
    public final MAEntitlementGuestDetails copy(@NotNull String guestId, @Nullable String firstName, @Nullable String lastName, @Nullable String mepSerialNumber, @Nullable Boolean active, @NotNull MAImageAssetType avatarImage, @Nullable String planId, @Nullable String bookingId, boolean canModify, boolean canCancel, @Nullable Integer usesRemaining, boolean isOwner, @Nullable MAEntitlementGuestTicketType guestTicketType, @Nullable String orderId, @Nullable String itemId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(avatarImage, "avatarImage");
        return new MAEntitlementGuestDetails(guestId, firstName, lastName, mepSerialNumber, active, avatarImage, planId, bookingId, canModify, canCancel, usesRemaining, isOwner, guestTicketType, orderId, itemId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAEntitlementGuestDetails)) {
            return false;
        }
        MAEntitlementGuestDetails mAEntitlementGuestDetails = (MAEntitlementGuestDetails) other;
        return Intrinsics.areEqual(this.guestId, mAEntitlementGuestDetails.guestId) && Intrinsics.areEqual(this.firstName, mAEntitlementGuestDetails.firstName) && Intrinsics.areEqual(this.lastName, mAEntitlementGuestDetails.lastName) && Intrinsics.areEqual(this.mepSerialNumber, mAEntitlementGuestDetails.mepSerialNumber) && Intrinsics.areEqual(this.active, mAEntitlementGuestDetails.active) && Intrinsics.areEqual(this.avatarImage, mAEntitlementGuestDetails.avatarImage) && Intrinsics.areEqual(this.planId, mAEntitlementGuestDetails.planId) && Intrinsics.areEqual(this.bookingId, mAEntitlementGuestDetails.bookingId) && this.canModify == mAEntitlementGuestDetails.canModify && this.canCancel == mAEntitlementGuestDetails.canCancel && Intrinsics.areEqual(this.usesRemaining, mAEntitlementGuestDetails.usesRemaining) && this.isOwner == mAEntitlementGuestDetails.isOwner && Intrinsics.areEqual(this.guestTicketType, mAEntitlementGuestDetails.guestTicketType) && Intrinsics.areEqual(this.orderId, mAEntitlementGuestDetails.orderId) && Intrinsics.areEqual(this.itemId, mAEntitlementGuestDetails.itemId);
    }

    @Nullable
    public final Boolean getActive() {
        return this.active;
    }

    @NotNull
    public final MAImageAssetType getAvatarImage() {
        return this.avatarImage;
    }

    @Nullable
    public final String getBookingId() {
        return this.bookingId;
    }

    public final boolean getCanCancel() {
        return this.canCancel;
    }

    public final boolean getCanModify() {
        return this.canModify;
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
    public final MAEntitlementGuestTicketType getGuestTicketType() {
        return this.guestTicketType;
    }

    @Nullable
    public final String getItemId() {
        return this.itemId;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getPlanId() {
        return this.planId;
    }

    @Nullable
    public final Integer getUsesRemaining() {
        return this.usesRemaining;
    }

    public int hashCode() {
        int iHashCode = this.guestId.hashCode() * 31;
        String str = this.firstName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mepSerialNumber;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.active;
        int iHashCode5 = (((iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31) + this.avatarImage.hashCode()) * 31;
        String str4 = this.planId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bookingId;
        int iHashCode7 = (((((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.canModify)) * 31) + Boolean.hashCode(this.canCancel)) * 31;
        Integer num = this.usesRemaining;
        int iHashCode8 = (((iHashCode7 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.isOwner)) * 31;
        MAEntitlementGuestTicketType mAEntitlementGuestTicketType = this.guestTicketType;
        int iHashCode9 = (iHashCode8 + (mAEntitlementGuestTicketType == null ? 0 : mAEntitlementGuestTicketType.hashCode())) * 31;
        String str6 = this.orderId;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.itemId;
        return iHashCode10 + (str7 != null ? str7.hashCode() : 0);
    }

    public final boolean isOwner() {
        return this.isOwner;
    }

    @NotNull
    public String toString() {
        return "MAEntitlementGuestDetails(guestId=" + this.guestId + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", mepSerialNumber=" + this.mepSerialNumber + ", active=" + this.active + ", avatarImage=" + this.avatarImage + ", planId=" + this.planId + ", bookingId=" + this.bookingId + ", canModify=" + this.canModify + ", canCancel=" + this.canCancel + ", usesRemaining=" + this.usesRemaining + ", isOwner=" + this.isOwner + ", guestTicketType=" + this.guestTicketType + ", orderId=" + this.orderId + ", itemId=" + this.itemId + ")";
    }
}
