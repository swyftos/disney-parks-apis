package com.disney.wdpro.ma.orion.domain.repositories.booking.individual;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0004+,-.B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation;", "Landroid/os/Parcelable;", "id", "", "entitlements", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$Entitlement;", "bookingDetails", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails;", "singleExperienceDetails", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionSingleExperienceDetails;", "multiExperienceList", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionMultiExperienceDetails;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionSingleExperienceDetails;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getEntitlements", "()Ljava/util/List;", "getBookingDetails", "()Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails;", "getSingleExperienceDetails", "()Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionSingleExperienceDetails;", "getMultiExperienceList", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Entitlement", "OrionBookingDetails", "OrionSingleExperienceDetails", "OrionMultiExperienceDetails", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionIndividualBookingInformation implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionIndividualBookingInformation> CREATOR = new Creator();

    @NotNull
    private final OrionBookingDetails bookingDetails;

    @NotNull
    private final List<Entitlement> entitlements;

    @NotNull
    private final String id;

    @Nullable
    private final List<OrionMultiExperienceDetails> multiExperienceList;

    @Nullable
    private final OrionSingleExperienceDetails singleExperienceDetails;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionIndividualBookingInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionIndividualBookingInformation createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList2.add(Entitlement.CREATOR.createFromParcel(parcel));
            }
            OrionBookingDetails orionBookingDetailsCreateFromParcel = OrionBookingDetails.CREATOR.createFromParcel(parcel);
            OrionSingleExperienceDetails orionSingleExperienceDetailsCreateFromParcel = parcel.readInt() == 0 ? null : OrionSingleExperienceDetails.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(OrionMultiExperienceDetails.CREATOR.createFromParcel(parcel));
                }
            }
            return new OrionIndividualBookingInformation(string, arrayList2, orionBookingDetailsCreateFromParcel, orionSingleExperienceDetailsCreateFromParcel, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionIndividualBookingInformation[] newArray(int i) {
            return new OrionIndividualBookingInformation[i];
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00017BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001eJp\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010+J\u0006\u0010,\u001a\u00020\u000eJ\u0013\u0010-\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\u000eHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001e¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$Entitlement;", "Landroid/os/Parcelable;", "id", "", "guestId", "status", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$Entitlement$Status;", "redeemable", "", "modifiable", "validFrom", "Ljava/time/LocalDate;", "validTo", "allowedUses", "", "remainingUses", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$Entitlement$Status;ZZLjava/time/LocalDate;Ljava/time/LocalDate;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getGuestId", "getStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$Entitlement$Status;", "getRedeemable", "()Z", "getModifiable", "getValidFrom", "()Ljava/time/LocalDate;", "getValidTo", "getAllowedUses", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRemainingUses", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$Entitlement$Status;ZZLjava/time/LocalDate;Ljava/time/LocalDate;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$Entitlement;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Status", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Entitlement implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Entitlement> CREATOR = new Creator();

        @Nullable
        private final Integer allowedUses;

        @NotNull
        private final String guestId;

        @NotNull
        private final String id;
        private final boolean modifiable;
        private final boolean redeemable;

        @Nullable
        private final Integer remainingUses;

        @NotNull
        private final Status status;

        @Nullable
        private final LocalDate validFrom;

        @Nullable
        private final LocalDate validTo;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Entitlement> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Entitlement createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                Status statusValueOf = Status.valueOf(parcel.readString());
                boolean z = false;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                return new Entitlement(string, string2, statusValueOf, z, parcel.readInt() != 0, (LocalDate) parcel.readSerializable(), (LocalDate) parcel.readSerializable(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Entitlement[] newArray(int i) {
                return new Entitlement[i];
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$Entitlement$Status;", "", "<init>", "(Ljava/lang/String;I)V", "BOOKED", "CANCELLED", "EXPIRED", "REDEEMED", "IN_QUEUE", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum Status {
            BOOKED,
            CANCELLED,
            EXPIRED,
            REDEEMED,
            IN_QUEUE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<Status> getEntries() {
                return $ENTRIES;
            }
        }

        public Entitlement(@NotNull String str, @NotNull String str2, @NotNull Status status, boolean z, boolean z2, @Nullable LocalDate localDate, @Nullable LocalDate localDate2, @Nullable Integer num, @Nullable Integer num2) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "guestId");
            Intrinsics.checkNotNullParameter(status, "status");
            this.id = str;
            this.guestId = str2;
            this.status = status;
            this.redeemable = z;
            this.modifiable = z2;
            this.validFrom = localDate;
            this.validTo = localDate2;
            this.allowedUses = num;
            this.remainingUses = num2;
        }

        public static /* synthetic */ Entitlement copy$default(Entitlement entitlement, String str, String str2, Status status, boolean z, boolean z2, LocalDate localDate, LocalDate localDate2, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entitlement.id;
            }
            if ((i & 2) != 0) {
                str2 = entitlement.guestId;
            }
            if ((i & 4) != 0) {
                status = entitlement.status;
            }
            if ((i & 8) != 0) {
                z = entitlement.redeemable;
            }
            if ((i & 16) != 0) {
                z2 = entitlement.modifiable;
            }
            if ((i & 32) != 0) {
                localDate = entitlement.validFrom;
            }
            if ((i & 64) != 0) {
                localDate2 = entitlement.validTo;
            }
            if ((i & 128) != 0) {
                num = entitlement.allowedUses;
            }
            if ((i & 256) != 0) {
                num2 = entitlement.remainingUses;
            }
            Integer num3 = num;
            Integer num4 = num2;
            LocalDate localDate3 = localDate;
            LocalDate localDate4 = localDate2;
            boolean z3 = z2;
            Status status2 = status;
            return entitlement.copy(str, str2, status2, z, z3, localDate3, localDate4, num3, num4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGuestId() {
            return this.guestId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getRedeemable() {
            return this.redeemable;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getModifiable() {
            return this.modifiable;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LocalDate getValidFrom() {
            return this.validFrom;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LocalDate getValidTo() {
            return this.validTo;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getAllowedUses() {
            return this.allowedUses;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Integer getRemainingUses() {
            return this.remainingUses;
        }

        @NotNull
        public final Entitlement copy(@NotNull String id, @NotNull String guestId, @NotNull Status status, boolean redeemable, boolean modifiable, @Nullable LocalDate validFrom, @Nullable LocalDate validTo, @Nullable Integer allowedUses, @Nullable Integer remainingUses) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(guestId, "guestId");
            Intrinsics.checkNotNullParameter(status, "status");
            return new Entitlement(id, guestId, status, redeemable, modifiable, validFrom, validTo, allowedUses, remainingUses);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entitlement)) {
                return false;
            }
            Entitlement entitlement = (Entitlement) other;
            return Intrinsics.areEqual(this.id, entitlement.id) && Intrinsics.areEqual(this.guestId, entitlement.guestId) && this.status == entitlement.status && this.redeemable == entitlement.redeemable && this.modifiable == entitlement.modifiable && Intrinsics.areEqual(this.validFrom, entitlement.validFrom) && Intrinsics.areEqual(this.validTo, entitlement.validTo) && Intrinsics.areEqual(this.allowedUses, entitlement.allowedUses) && Intrinsics.areEqual(this.remainingUses, entitlement.remainingUses);
        }

        @Nullable
        public final Integer getAllowedUses() {
            return this.allowedUses;
        }

        @NotNull
        public final String getGuestId() {
            return this.guestId;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final boolean getModifiable() {
            return this.modifiable;
        }

        public final boolean getRedeemable() {
            return this.redeemable;
        }

        @Nullable
        public final Integer getRemainingUses() {
            return this.remainingUses;
        }

        @NotNull
        public final Status getStatus() {
            return this.status;
        }

        @Nullable
        public final LocalDate getValidFrom() {
            return this.validFrom;
        }

        @Nullable
        public final LocalDate getValidTo() {
            return this.validTo;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.id.hashCode() * 31) + this.guestId.hashCode()) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.redeemable)) * 31) + Boolean.hashCode(this.modifiable)) * 31;
            LocalDate localDate = this.validFrom;
            int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
            LocalDate localDate2 = this.validTo;
            int iHashCode3 = (iHashCode2 + (localDate2 == null ? 0 : localDate2.hashCode())) * 31;
            Integer num = this.allowedUses;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.remainingUses;
            return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Entitlement(id=" + this.id + ", guestId=" + this.guestId + ", status=" + this.status + ", redeemable=" + this.redeemable + ", modifiable=" + this.modifiable + ", validFrom=" + this.validFrom + ", validTo=" + this.validTo + ", allowedUses=" + this.allowedUses + ", remainingUses=" + this.remainingUses + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.id);
            dest.writeString(this.guestId);
            dest.writeString(this.status.name());
            dest.writeInt(this.redeemable ? 1 : 0);
            dest.writeInt(this.modifiable ? 1 : 0);
            dest.writeSerializable(this.validFrom);
            dest.writeSerializable(this.validTo);
            Integer num = this.allowedUses;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            Integer num2 = this.remainingUses;
            if (num2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num2.intValue());
            }
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002!\"B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails;", "Landroid/os/Parcelable;", "product", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails$OrionIndividualBookingProduct;", "reason", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails$OrionBookingAssignmentReason;", "originalExperienceId", "", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails$OrionIndividualBookingProduct;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails$OrionBookingAssignmentReason;Ljava/lang/String;)V", "getProduct", "()Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails$OrionIndividualBookingProduct;", "getReason", "()Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails$OrionBookingAssignmentReason;", "getOriginalExperienceId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "OrionIndividualBookingProduct", "OrionBookingAssignmentReason", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionBookingDetails implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<OrionBookingDetails> CREATOR = new Creator();

        @Nullable
        private final String originalExperienceId;

        @NotNull
        private final OrionIndividualBookingProduct product;

        @NotNull
        private final OrionBookingAssignmentReason reason;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionBookingDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionBookingDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionBookingDetails(OrionIndividualBookingProduct.valueOf(parcel.readString()), OrionBookingAssignmentReason.valueOf(parcel.readString()), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionBookingDetails[] newArray(int i) {
                return new OrionBookingDetails[i];
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails$OrionBookingAssignmentReason;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO_RECOVERY", "RECOVERY", "DISABILITY_ACCESS", "ADVANCED_DISABLILITY_ACCESS", "RIDER_SWAP", "LOCATION_RETURN", "OTHER", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum OrionBookingAssignmentReason {
            AUTO_RECOVERY,
            RECOVERY,
            DISABILITY_ACCESS,
            ADVANCED_DISABLILITY_ACCESS,
            RIDER_SWAP,
            LOCATION_RETURN,
            OTHER;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<OrionBookingAssignmentReason> getEntries() {
                return $ENTRIES;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionBookingDetails$OrionIndividualBookingProduct;", "", "<init>", "(Ljava/lang/String;I)V", EADetailsManagerImpl.INDIVIDUAL_POLICY_TYPE, EADetailsManagerImpl.FLEX_POLICY_TYPE, "DISABILITY_ACCESS_SERVICE", "NON_STANDARD", "GENIE_PLUS", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum OrionIndividualBookingProduct {
            INDIVIDUAL,
            FLEX,
            DISABILITY_ACCESS_SERVICE,
            NON_STANDARD,
            GENIE_PLUS;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<OrionIndividualBookingProduct> getEntries() {
                return $ENTRIES;
            }
        }

        public OrionBookingDetails(@NotNull OrionIndividualBookingProduct orionIndividualBookingProduct, @NotNull OrionBookingAssignmentReason orionBookingAssignmentReason, @Nullable String str) {
            Intrinsics.checkNotNullParameter(orionIndividualBookingProduct, "product");
            Intrinsics.checkNotNullParameter(orionBookingAssignmentReason, "reason");
            this.product = orionIndividualBookingProduct;
            this.reason = orionBookingAssignmentReason;
            this.originalExperienceId = str;
        }

        public static /* synthetic */ OrionBookingDetails copy$default(OrionBookingDetails orionBookingDetails, OrionIndividualBookingProduct orionIndividualBookingProduct, OrionBookingAssignmentReason orionBookingAssignmentReason, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                orionIndividualBookingProduct = orionBookingDetails.product;
            }
            if ((i & 2) != 0) {
                orionBookingAssignmentReason = orionBookingDetails.reason;
            }
            if ((i & 4) != 0) {
                str = orionBookingDetails.originalExperienceId;
            }
            return orionBookingDetails.copy(orionIndividualBookingProduct, orionBookingAssignmentReason, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionIndividualBookingProduct getProduct() {
            return this.product;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionBookingAssignmentReason getReason() {
            return this.reason;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOriginalExperienceId() {
            return this.originalExperienceId;
        }

        @NotNull
        public final OrionBookingDetails copy(@NotNull OrionIndividualBookingProduct product, @NotNull OrionBookingAssignmentReason reason, @Nullable String originalExperienceId) {
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new OrionBookingDetails(product, reason, originalExperienceId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionBookingDetails)) {
                return false;
            }
            OrionBookingDetails orionBookingDetails = (OrionBookingDetails) other;
            return this.product == orionBookingDetails.product && this.reason == orionBookingDetails.reason && Intrinsics.areEqual(this.originalExperienceId, orionBookingDetails.originalExperienceId);
        }

        @Nullable
        public final String getOriginalExperienceId() {
            return this.originalExperienceId;
        }

        @NotNull
        public final OrionIndividualBookingProduct getProduct() {
            return this.product;
        }

        @NotNull
        public final OrionBookingAssignmentReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            int iHashCode = ((this.product.hashCode() * 31) + this.reason.hashCode()) * 31;
            String str = this.originalExperienceId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrionBookingDetails(product=" + this.product + ", reason=" + this.reason + ", originalExperienceId=" + this.originalExperienceId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.product.name());
            dest.writeString(this.reason.name());
            dest.writeString(this.originalExperienceId);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionMultiExperienceDetails;", "Landroid/os/Parcelable;", "parkId", "", "includedExperienceIds", "", "excludedExperienceIds", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getParkId", "()Ljava/lang/String;", "getIncludedExperienceIds", "()Ljava/util/List;", "getExcludedExperienceIds", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionMultiExperienceDetails implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<OrionMultiExperienceDetails> CREATOR = new Creator();

        @NotNull
        private final List<String> excludedExperienceIds;

        @NotNull
        private final List<String> includedExperienceIds;

        @NotNull
        private final String parkId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionMultiExperienceDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionMultiExperienceDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionMultiExperienceDetails(parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionMultiExperienceDetails[] newArray(int i) {
                return new OrionMultiExperienceDetails[i];
            }
        }

        public OrionMultiExperienceDetails(@NotNull String str, @NotNull List<String> list, @NotNull List<String> list2) {
            Intrinsics.checkNotNullParameter(str, "parkId");
            Intrinsics.checkNotNullParameter(list, "includedExperienceIds");
            Intrinsics.checkNotNullParameter(list2, "excludedExperienceIds");
            this.parkId = str;
            this.includedExperienceIds = list;
            this.excludedExperienceIds = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionMultiExperienceDetails copy$default(OrionMultiExperienceDetails orionMultiExperienceDetails, String str, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionMultiExperienceDetails.parkId;
            }
            if ((i & 2) != 0) {
                list = orionMultiExperienceDetails.includedExperienceIds;
            }
            if ((i & 4) != 0) {
                list2 = orionMultiExperienceDetails.excludedExperienceIds;
            }
            return orionMultiExperienceDetails.copy(str, list, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final List<String> component2() {
            return this.includedExperienceIds;
        }

        @NotNull
        public final List<String> component3() {
            return this.excludedExperienceIds;
        }

        @NotNull
        public final OrionMultiExperienceDetails copy(@NotNull String parkId, @NotNull List<String> includedExperienceIds, @NotNull List<String> excludedExperienceIds) {
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(includedExperienceIds, "includedExperienceIds");
            Intrinsics.checkNotNullParameter(excludedExperienceIds, "excludedExperienceIds");
            return new OrionMultiExperienceDetails(parkId, includedExperienceIds, excludedExperienceIds);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionMultiExperienceDetails)) {
                return false;
            }
            OrionMultiExperienceDetails orionMultiExperienceDetails = (OrionMultiExperienceDetails) other;
            return Intrinsics.areEqual(this.parkId, orionMultiExperienceDetails.parkId) && Intrinsics.areEqual(this.includedExperienceIds, orionMultiExperienceDetails.includedExperienceIds) && Intrinsics.areEqual(this.excludedExperienceIds, orionMultiExperienceDetails.excludedExperienceIds);
        }

        @NotNull
        public final List<String> getExcludedExperienceIds() {
            return this.excludedExperienceIds;
        }

        @NotNull
        public final List<String> getIncludedExperienceIds() {
            return this.includedExperienceIds;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        public int hashCode() {
            return (((this.parkId.hashCode() * 31) + this.includedExperienceIds.hashCode()) * 31) + this.excludedExperienceIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionMultiExperienceDetails(parkId=" + this.parkId + ", includedExperienceIds=" + this.includedExperienceIds + ", excludedExperienceIds=" + this.excludedExperienceIds + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.parkId);
            dest.writeStringList(this.includedExperienceIds);
            dest.writeStringList(this.excludedExperienceIds);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation$OrionSingleExperienceDetails;", "Landroid/os/Parcelable;", "experienceId", "", "parkId", "locationId", "startDate", "Ljava/time/LocalDateTime;", "endDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getExperienceId", "()Ljava/lang/String;", "getParkId", "getLocationId", "getStartDate", "()Ljava/time/LocalDateTime;", "getEndDate", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSingleExperienceDetails implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<OrionSingleExperienceDetails> CREATOR = new Creator();

        @NotNull
        private final LocalDateTime endDate;

        @NotNull
        private final String experienceId;

        @NotNull
        private final String locationId;

        @NotNull
        private final String parkId;

        @NotNull
        private final LocalDateTime startDate;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionSingleExperienceDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionSingleExperienceDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrionSingleExperienceDetails(parcel.readString(), parcel.readString(), parcel.readString(), (LocalDateTime) parcel.readSerializable(), (LocalDateTime) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionSingleExperienceDetails[] newArray(int i) {
                return new OrionSingleExperienceDetails[i];
            }
        }

        public OrionSingleExperienceDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
            Intrinsics.checkNotNullParameter(str, "experienceId");
            Intrinsics.checkNotNullParameter(str2, "parkId");
            Intrinsics.checkNotNullParameter(str3, "locationId");
            Intrinsics.checkNotNullParameter(localDateTime, "startDate");
            Intrinsics.checkNotNullParameter(localDateTime2, "endDate");
            this.experienceId = str;
            this.parkId = str2;
            this.locationId = str3;
            this.startDate = localDateTime;
            this.endDate = localDateTime2;
        }

        public static /* synthetic */ OrionSingleExperienceDetails copy$default(OrionSingleExperienceDetails orionSingleExperienceDetails, String str, String str2, String str3, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionSingleExperienceDetails.experienceId;
            }
            if ((i & 2) != 0) {
                str2 = orionSingleExperienceDetails.parkId;
            }
            if ((i & 4) != 0) {
                str3 = orionSingleExperienceDetails.locationId;
            }
            if ((i & 8) != 0) {
                localDateTime = orionSingleExperienceDetails.startDate;
            }
            if ((i & 16) != 0) {
                localDateTime2 = orionSingleExperienceDetails.endDate;
            }
            LocalDateTime localDateTime3 = localDateTime2;
            String str4 = str3;
            return orionSingleExperienceDetails.copy(str, str2, str4, localDateTime, localDateTime3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExperienceId() {
            return this.experienceId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLocationId() {
            return this.locationId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalDateTime getStartDate() {
            return this.startDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LocalDateTime getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final OrionSingleExperienceDetails copy(@NotNull String experienceId, @NotNull String parkId, @NotNull String locationId, @NotNull LocalDateTime startDate, @NotNull LocalDateTime endDate) {
            Intrinsics.checkNotNullParameter(experienceId, "experienceId");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(locationId, "locationId");
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            return new OrionSingleExperienceDetails(experienceId, parkId, locationId, startDate, endDate);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionSingleExperienceDetails)) {
                return false;
            }
            OrionSingleExperienceDetails orionSingleExperienceDetails = (OrionSingleExperienceDetails) other;
            return Intrinsics.areEqual(this.experienceId, orionSingleExperienceDetails.experienceId) && Intrinsics.areEqual(this.parkId, orionSingleExperienceDetails.parkId) && Intrinsics.areEqual(this.locationId, orionSingleExperienceDetails.locationId) && Intrinsics.areEqual(this.startDate, orionSingleExperienceDetails.startDate) && Intrinsics.areEqual(this.endDate, orionSingleExperienceDetails.endDate);
        }

        @NotNull
        public final LocalDateTime getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final String getExperienceId() {
            return this.experienceId;
        }

        @NotNull
        public final String getLocationId() {
            return this.locationId;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final LocalDateTime getStartDate() {
            return this.startDate;
        }

        public int hashCode() {
            return (((((((this.experienceId.hashCode() * 31) + this.parkId.hashCode()) * 31) + this.locationId.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionSingleExperienceDetails(experienceId=" + this.experienceId + ", parkId=" + this.parkId + ", locationId=" + this.locationId + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.experienceId);
            dest.writeString(this.parkId);
            dest.writeString(this.locationId);
            dest.writeSerializable(this.startDate);
            dest.writeSerializable(this.endDate);
        }
    }

    public OrionIndividualBookingInformation(@NotNull String str, @NotNull List<Entitlement> list, @NotNull OrionBookingDetails orionBookingDetails, @Nullable OrionSingleExperienceDetails orionSingleExperienceDetails, @Nullable List<OrionMultiExperienceDetails> list2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "entitlements");
        Intrinsics.checkNotNullParameter(orionBookingDetails, "bookingDetails");
        this.id = str;
        this.entitlements = list;
        this.bookingDetails = orionBookingDetails;
        this.singleExperienceDetails = orionSingleExperienceDetails;
        this.multiExperienceList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionIndividualBookingInformation copy$default(OrionIndividualBookingInformation orionIndividualBookingInformation, String str, List list, OrionBookingDetails orionBookingDetails, OrionSingleExperienceDetails orionSingleExperienceDetails, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionIndividualBookingInformation.id;
        }
        if ((i & 2) != 0) {
            list = orionIndividualBookingInformation.entitlements;
        }
        if ((i & 4) != 0) {
            orionBookingDetails = orionIndividualBookingInformation.bookingDetails;
        }
        if ((i & 8) != 0) {
            orionSingleExperienceDetails = orionIndividualBookingInformation.singleExperienceDetails;
        }
        if ((i & 16) != 0) {
            list2 = orionIndividualBookingInformation.multiExperienceList;
        }
        List list3 = list2;
        OrionBookingDetails orionBookingDetails2 = orionBookingDetails;
        return orionIndividualBookingInformation.copy(str, list, orionBookingDetails2, orionSingleExperienceDetails, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<Entitlement> component2() {
        return this.entitlements;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionBookingDetails getBookingDetails() {
        return this.bookingDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionSingleExperienceDetails getSingleExperienceDetails() {
        return this.singleExperienceDetails;
    }

    @Nullable
    public final List<OrionMultiExperienceDetails> component5() {
        return this.multiExperienceList;
    }

    @NotNull
    public final OrionIndividualBookingInformation copy(@NotNull String id, @NotNull List<Entitlement> entitlements, @NotNull OrionBookingDetails bookingDetails, @Nullable OrionSingleExperienceDetails singleExperienceDetails, @Nullable List<OrionMultiExperienceDetails> multiExperienceList) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(entitlements, "entitlements");
        Intrinsics.checkNotNullParameter(bookingDetails, "bookingDetails");
        return new OrionIndividualBookingInformation(id, entitlements, bookingDetails, singleExperienceDetails, multiExperienceList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionIndividualBookingInformation)) {
            return false;
        }
        OrionIndividualBookingInformation orionIndividualBookingInformation = (OrionIndividualBookingInformation) other;
        return Intrinsics.areEqual(this.id, orionIndividualBookingInformation.id) && Intrinsics.areEqual(this.entitlements, orionIndividualBookingInformation.entitlements) && Intrinsics.areEqual(this.bookingDetails, orionIndividualBookingInformation.bookingDetails) && Intrinsics.areEqual(this.singleExperienceDetails, orionIndividualBookingInformation.singleExperienceDetails) && Intrinsics.areEqual(this.multiExperienceList, orionIndividualBookingInformation.multiExperienceList);
    }

    @NotNull
    public final OrionBookingDetails getBookingDetails() {
        return this.bookingDetails;
    }

    @NotNull
    public final List<Entitlement> getEntitlements() {
        return this.entitlements;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<OrionMultiExperienceDetails> getMultiExperienceList() {
        return this.multiExperienceList;
    }

    @Nullable
    public final OrionSingleExperienceDetails getSingleExperienceDetails() {
        return this.singleExperienceDetails;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.entitlements.hashCode()) * 31) + this.bookingDetails.hashCode()) * 31;
        OrionSingleExperienceDetails orionSingleExperienceDetails = this.singleExperienceDetails;
        int iHashCode2 = (iHashCode + (orionSingleExperienceDetails == null ? 0 : orionSingleExperienceDetails.hashCode())) * 31;
        List<OrionMultiExperienceDetails> list = this.multiExperienceList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionIndividualBookingInformation(id=" + this.id + ", entitlements=" + this.entitlements + ", bookingDetails=" + this.bookingDetails + ", singleExperienceDetails=" + this.singleExperienceDetails + ", multiExperienceList=" + this.multiExperienceList + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        List<Entitlement> list = this.entitlements;
        dest.writeInt(list.size());
        Iterator<Entitlement> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        this.bookingDetails.writeToParcel(dest, flags);
        OrionSingleExperienceDetails orionSingleExperienceDetails = this.singleExperienceDetails;
        if (orionSingleExperienceDetails == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionSingleExperienceDetails.writeToParcel(dest, flags);
        }
        List<OrionMultiExperienceDetails> list2 = this.multiExperienceList;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<OrionMultiExperienceDetails> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
    }
}
