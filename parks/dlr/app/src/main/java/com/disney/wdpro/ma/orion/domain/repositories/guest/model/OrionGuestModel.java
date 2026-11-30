package com.disney.wdpro.ma.orion.domain.repositories.guest.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002./BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020#HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "Landroid/os/Parcelable;", "isAccountHolder", "", "guestId", "", "guestAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "isCastIssuedPass", "admissionType", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;", "eligibilityState", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState;", "<init>", "(ZLjava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState;)V", "()Z", "getGuestId", "()Ljava/lang/String;", "getGuestAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedText", "getAdmissionType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;", "getEligibilityState", "()Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AdmissionType", "GuestEligibilityState", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGuestModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionGuestModel> CREATOR = new Creator();

    @Nullable
    private final AdmissionType admissionType;

    @NotNull
    private final String displayedText;

    @NotNull
    private final GuestEligibilityState eligibilityState;

    @NotNull
    private final MAAssetType guestAssetType;

    @NotNull
    private final String guestId;
    private final boolean isAccountHolder;
    private final boolean isCastIssuedPass;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;", "", "<init>", "(Ljava/lang/String;I)V", "TICKET", "PASS", "SPECIAL_EVENT", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AdmissionType {
        TICKET,
        PASS,
        SPECIAL_EVENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AdmissionType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionGuestModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGuestModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z2 = true;
                z = true;
            } else {
                z = true;
            }
            return new OrionGuestModel(z2, parcel.readString(), parcel.readParcelable(OrionGuestModel.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0 ? z : false, parcel.readInt() == 0 ? null : AdmissionType.valueOf(parcel.readString()), (GuestEligibilityState) parcel.readParcelable(OrionGuestModel.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGuestModel[] newArray(int i) {
            return new OrionGuestModel[i];
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState;", "Landroid/os/Parcelable;", "<init>", "()V", "Eligible", "NotEligible", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$Eligible;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$NotEligible;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class GuestEligibilityState implements Parcelable {

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$Eligible;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Eligible extends GuestEligibilityState {

            @NotNull
            public static final Eligible INSTANCE = new Eligible();

            @NotNull
            public static final Parcelable.Creator<Eligible> CREATOR = new Creator();

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Eligible> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Eligible createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Eligible.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Eligible[] newArray(int i) {
                    return new Eligible[i];
                }
            }

            private Eligible() {
                super(null);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        public /* synthetic */ GuestEligibilityState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$NotEligible;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState;", "reason", "", "additionalReasonInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getAdditionalReasonInfo", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NotEligible extends GuestEligibilityState {

            @NotNull
            public static final Parcelable.Creator<NotEligible> CREATOR = new Creator();

            @Nullable
            private final String additionalReasonInfo;

            @NotNull
            private final String reason;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<NotEligible> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NotEligible createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new NotEligible(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NotEligible[] newArray(int i) {
                    return new NotEligible[i];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NotEligible(@NotNull String str, @Nullable String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "reason");
                this.reason = str;
                this.additionalReasonInfo = str2;
            }

            public static /* synthetic */ NotEligible copy$default(NotEligible notEligible, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = notEligible.reason;
                }
                if ((i & 2) != 0) {
                    str2 = notEligible.additionalReasonInfo;
                }
                return notEligible.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAdditionalReasonInfo() {
                return this.additionalReasonInfo;
            }

            @NotNull
            public final NotEligible copy(@NotNull String reason, @Nullable String additionalReasonInfo) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new NotEligible(reason, additionalReasonInfo);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NotEligible)) {
                    return false;
                }
                NotEligible notEligible = (NotEligible) other;
                return Intrinsics.areEqual(this.reason, notEligible.reason) && Intrinsics.areEqual(this.additionalReasonInfo, notEligible.additionalReasonInfo);
            }

            @Nullable
            public final String getAdditionalReasonInfo() {
                return this.additionalReasonInfo;
            }

            @NotNull
            public final String getReason() {
                return this.reason;
            }

            public int hashCode() {
                int iHashCode = this.reason.hashCode() * 31;
                String str = this.additionalReasonInfo;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "NotEligible(reason=" + this.reason + ", additionalReasonInfo=" + this.additionalReasonInfo + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.reason);
                dest.writeString(this.additionalReasonInfo);
            }

            public /* synthetic */ NotEligible(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2);
            }
        }

        private GuestEligibilityState() {
        }
    }

    public OrionGuestModel(boolean z, @NotNull String str, @NotNull MAAssetType mAAssetType, @NotNull String str2, boolean z2, @Nullable AdmissionType admissionType, @NotNull GuestEligibilityState guestEligibilityState) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(mAAssetType, "guestAssetType");
        Intrinsics.checkNotNullParameter(str2, "displayedText");
        Intrinsics.checkNotNullParameter(guestEligibilityState, "eligibilityState");
        this.isAccountHolder = z;
        this.guestId = str;
        this.guestAssetType = mAAssetType;
        this.displayedText = str2;
        this.isCastIssuedPass = z2;
        this.admissionType = admissionType;
        this.eligibilityState = guestEligibilityState;
    }

    public static /* synthetic */ OrionGuestModel copy$default(OrionGuestModel orionGuestModel, boolean z, String str, MAAssetType mAAssetType, String str2, boolean z2, AdmissionType admissionType, GuestEligibilityState guestEligibilityState, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionGuestModel.isAccountHolder;
        }
        if ((i & 2) != 0) {
            str = orionGuestModel.guestId;
        }
        if ((i & 4) != 0) {
            mAAssetType = orionGuestModel.guestAssetType;
        }
        if ((i & 8) != 0) {
            str2 = orionGuestModel.displayedText;
        }
        if ((i & 16) != 0) {
            z2 = orionGuestModel.isCastIssuedPass;
        }
        if ((i & 32) != 0) {
            admissionType = orionGuestModel.admissionType;
        }
        if ((i & 64) != 0) {
            guestEligibilityState = orionGuestModel.eligibilityState;
        }
        AdmissionType admissionType2 = admissionType;
        GuestEligibilityState guestEligibilityState2 = guestEligibilityState;
        boolean z3 = z2;
        MAAssetType mAAssetType2 = mAAssetType;
        return orionGuestModel.copy(z, str, mAAssetType2, str2, z3, admissionType2, guestEligibilityState2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAccountHolder() {
        return this.isAccountHolder;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAssetType getGuestAssetType() {
        return this.guestAssetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayedText() {
        return this.displayedText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsCastIssuedPass() {
        return this.isCastIssuedPass;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GuestEligibilityState getEligibilityState() {
        return this.eligibilityState;
    }

    @NotNull
    public final OrionGuestModel copy(boolean isAccountHolder, @NotNull String guestId, @NotNull MAAssetType guestAssetType, @NotNull String displayedText, boolean isCastIssuedPass, @Nullable AdmissionType admissionType, @NotNull GuestEligibilityState eligibilityState) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestAssetType, "guestAssetType");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        Intrinsics.checkNotNullParameter(eligibilityState, "eligibilityState");
        return new OrionGuestModel(isAccountHolder, guestId, guestAssetType, displayedText, isCastIssuedPass, admissionType, eligibilityState);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGuestModel)) {
            return false;
        }
        OrionGuestModel orionGuestModel = (OrionGuestModel) other;
        return this.isAccountHolder == orionGuestModel.isAccountHolder && Intrinsics.areEqual(this.guestId, orionGuestModel.guestId) && Intrinsics.areEqual(this.guestAssetType, orionGuestModel.guestAssetType) && Intrinsics.areEqual(this.displayedText, orionGuestModel.displayedText) && this.isCastIssuedPass == orionGuestModel.isCastIssuedPass && this.admissionType == orionGuestModel.admissionType && Intrinsics.areEqual(this.eligibilityState, orionGuestModel.eligibilityState);
    }

    @Nullable
    public final AdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @NotNull
    public final String getDisplayedText() {
        return this.displayedText;
    }

    @NotNull
    public final GuestEligibilityState getEligibilityState() {
        return this.eligibilityState;
    }

    @NotNull
    public final MAAssetType getGuestAssetType() {
        return this.guestAssetType;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.isAccountHolder) * 31) + this.guestId.hashCode()) * 31) + this.guestAssetType.hashCode()) * 31) + this.displayedText.hashCode()) * 31) + Boolean.hashCode(this.isCastIssuedPass)) * 31;
        AdmissionType admissionType = this.admissionType;
        return ((iHashCode + (admissionType == null ? 0 : admissionType.hashCode())) * 31) + this.eligibilityState.hashCode();
    }

    public final boolean isAccountHolder() {
        return this.isAccountHolder;
    }

    public final boolean isCastIssuedPass() {
        return this.isCastIssuedPass;
    }

    @NotNull
    public String toString() {
        return "OrionGuestModel(isAccountHolder=" + this.isAccountHolder + ", guestId=" + this.guestId + ", guestAssetType=" + this.guestAssetType + ", displayedText=" + this.displayedText + ", isCastIssuedPass=" + this.isCastIssuedPass + ", admissionType=" + this.admissionType + ", eligibilityState=" + this.eligibilityState + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isAccountHolder ? 1 : 0);
        dest.writeString(this.guestId);
        dest.writeParcelable(this.guestAssetType, flags);
        dest.writeString(this.displayedText);
        dest.writeInt(this.isCastIssuedPass ? 1 : 0);
        AdmissionType admissionType = this.admissionType;
        if (admissionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(admissionType.name());
        }
        dest.writeParcelable(this.eligibilityState, flags);
    }
}
