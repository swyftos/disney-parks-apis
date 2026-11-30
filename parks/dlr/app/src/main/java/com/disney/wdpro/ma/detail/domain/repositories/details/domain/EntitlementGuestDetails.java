package com.disney.wdpro.ma.detail.domain.repositories.details.domain;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b)\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010*\u001a\u00020\nHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010#J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\u0092\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u000fHÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010 R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010 ¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "", "guestId", "", "firstName", "lastName", "mepSerialNumber", "active", "", "avatarImage", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "entitlementId", "canModify", "canCancel", "usesRemaining", "", "isOwner", "isRegistered", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Ljava/lang/String;ZZLjava/lang/Integer;ZZ)V", "getGuestId", "()Ljava/lang/String;", "getFirstName", "getLastName", "getMepSerialNumber", "getActive", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAvatarImage", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getEntitlementId", "getCanModify", "()Z", "getCanCancel", "getUsesRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Ljava/lang/String;ZZLjava/lang/Integer;ZZ)Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "equals", MADetailCMSLabelInfo.OTHER, "hashCode", "toString", "Companion", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class EntitlementGuestDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Boolean active;

    @NotNull
    private final MAImageAssetType avatarImage;
    private final boolean canCancel;
    private final boolean canModify;

    @Nullable
    private final String entitlementId;

    @Nullable
    private final String firstName;

    @NotNull
    private final String guestId;
    private final boolean isOwner;
    private final boolean isRegistered;

    @Nullable
    private final String lastName;

    @Nullable
    private final String mepSerialNumber;

    @Nullable
    private final Integer usesRemaining;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007J\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails$Companion;", "", "<init>", "()V", "getWdwComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "Lkotlin/Comparator;", "getDlrComparator", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int getDlrComparator$lambda$0(EntitlementGuestDetails entitlementGuestDetails, EntitlementGuestDetails entitlementGuestDetails2) {
            String string;
            String string2;
            String strSubstring;
            String firstName = entitlementGuestDetails.getFirstName();
            String strSubstring2 = "";
            if (firstName == null || (string = StringsKt.trim(firstName).toString()) == null) {
                string = "";
            }
            String firstName2 = entitlementGuestDetails2.getFirstName();
            if (firstName2 == null || (string2 = StringsKt.trim(firstName2).toString()) == null) {
                string2 = "";
            }
            if (entitlementGuestDetails == entitlementGuestDetails2) {
                return 0;
            }
            if (string.length() != 0 || string2.length() != 0) {
                if (string.length() > 0 && string2.length() == 0) {
                    return -1;
                }
                if (string.length() != 0 || string2.length() <= 0) {
                    return string.compareTo(string2);
                }
                return 1;
            }
            if (entitlementGuestDetails.getGuestId().length() >= 4) {
                strSubstring = entitlementGuestDetails.getGuestId().substring(entitlementGuestDetails.getGuestId().length() - 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = "";
            }
            if (entitlementGuestDetails2.getGuestId().length() >= 4) {
                strSubstring2 = entitlementGuestDetails2.getGuestId().substring(entitlementGuestDetails2.getGuestId().length() - 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            }
            return strSubstring.compareTo(strSubstring2);
        }

        @NotNull
        public final Comparator<EntitlementGuestDetails> getDlrComparator() {
            return new Comparator() { // from class: com.disney.wdpro.ma.detail.domain.repositories.details.domain.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return EntitlementGuestDetails.Companion.getDlrComparator$lambda$0((EntitlementGuestDetails) obj, (EntitlementGuestDetails) obj2);
                }
            };
        }

        @NotNull
        public final Comparator<EntitlementGuestDetails> getWdwComparator() {
            final Comparator comparator = new Comparator() { // from class: com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails$Companion$getWdwComparator$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((EntitlementGuestDetails) t2).getActive(), ((EntitlementGuestDetails) t).getActive());
                }
            };
            final Comparator comparator2 = new Comparator() { // from class: com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails$Companion$getWdwComparator$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((EntitlementGuestDetails) t).getMepSerialNumber(), ((EntitlementGuestDetails) t2).getMepSerialNumber());
                }
            };
            final Comparator comparator3 = new Comparator() { // from class: com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails$Companion$getWdwComparator$$inlined$thenBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator2.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((EntitlementGuestDetails) t).getFirstName(), ((EntitlementGuestDetails) t2).getFirstName());
                }
            };
            return new Comparator() { // from class: com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails$Companion$getWdwComparator$$inlined$thenBy$3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator3.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((EntitlementGuestDetails) t).getLastName(), ((EntitlementGuestDetails) t2).getLastName());
                }
            };
        }

        private Companion() {
        }
    }

    public EntitlementGuestDetails(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @NotNull MAImageAssetType mAImageAssetType, @Nullable String str5, boolean z, boolean z2, @Nullable Integer num, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(mAImageAssetType, "avatarImage");
        this.guestId = str;
        this.firstName = str2;
        this.lastName = str3;
        this.mepSerialNumber = str4;
        this.active = bool;
        this.avatarImage = mAImageAssetType;
        this.entitlementId = str5;
        this.canModify = z;
        this.canCancel = z2;
        this.usesRemaining = num;
        this.isOwner = z3;
        this.isRegistered = z4;
    }

    public static /* synthetic */ EntitlementGuestDetails copy$default(EntitlementGuestDetails entitlementGuestDetails, String str, String str2, String str3, String str4, Boolean bool, MAImageAssetType mAImageAssetType, String str5, boolean z, boolean z2, Integer num, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entitlementGuestDetails.guestId;
        }
        if ((i & 2) != 0) {
            str2 = entitlementGuestDetails.firstName;
        }
        if ((i & 4) != 0) {
            str3 = entitlementGuestDetails.lastName;
        }
        if ((i & 8) != 0) {
            str4 = entitlementGuestDetails.mepSerialNumber;
        }
        if ((i & 16) != 0) {
            bool = entitlementGuestDetails.active;
        }
        if ((i & 32) != 0) {
            mAImageAssetType = entitlementGuestDetails.avatarImage;
        }
        if ((i & 64) != 0) {
            str5 = entitlementGuestDetails.entitlementId;
        }
        if ((i & 128) != 0) {
            z = entitlementGuestDetails.canModify;
        }
        if ((i & 256) != 0) {
            z2 = entitlementGuestDetails.canCancel;
        }
        if ((i & 512) != 0) {
            num = entitlementGuestDetails.usesRemaining;
        }
        if ((i & 1024) != 0) {
            z3 = entitlementGuestDetails.isOwner;
        }
        if ((i & 2048) != 0) {
            z4 = entitlementGuestDetails.isRegistered;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z2;
        Integer num2 = num;
        String str6 = str5;
        boolean z8 = z;
        Boolean bool2 = bool;
        MAImageAssetType mAImageAssetType2 = mAImageAssetType;
        return entitlementGuestDetails.copy(str, str2, str3, str4, bool2, mAImageAssetType2, str6, z8, z7, num2, z5, z6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getUsesRemaining() {
        return this.usesRemaining;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsOwner() {
        return this.isOwner;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsRegistered() {
        return this.isRegistered;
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
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getCanModify() {
        return this.canModify;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getCanCancel() {
        return this.canCancel;
    }

    @NotNull
    public final EntitlementGuestDetails copy(@NotNull String guestId, @Nullable String firstName, @Nullable String lastName, @Nullable String mepSerialNumber, @Nullable Boolean active, @NotNull MAImageAssetType avatarImage, @Nullable String entitlementId, boolean canModify, boolean canCancel, @Nullable Integer usesRemaining, boolean isOwner, boolean isRegistered) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(avatarImage, "avatarImage");
        return new EntitlementGuestDetails(guestId, firstName, lastName, mepSerialNumber, active, avatarImage, entitlementId, canModify, canCancel, usesRemaining, isOwner, isRegistered);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntitlementGuestDetails)) {
            return false;
        }
        EntitlementGuestDetails entitlementGuestDetails = (EntitlementGuestDetails) other;
        return Intrinsics.areEqual(this.guestId, entitlementGuestDetails.guestId) && Intrinsics.areEqual(this.firstName, entitlementGuestDetails.firstName) && Intrinsics.areEqual(this.lastName, entitlementGuestDetails.lastName) && Intrinsics.areEqual(this.mepSerialNumber, entitlementGuestDetails.mepSerialNumber) && Intrinsics.areEqual(this.active, entitlementGuestDetails.active) && Intrinsics.areEqual(this.avatarImage, entitlementGuestDetails.avatarImage) && Intrinsics.areEqual(this.entitlementId, entitlementGuestDetails.entitlementId) && this.canModify == entitlementGuestDetails.canModify && this.canCancel == entitlementGuestDetails.canCancel && Intrinsics.areEqual(this.usesRemaining, entitlementGuestDetails.usesRemaining) && this.isOwner == entitlementGuestDetails.isOwner && this.isRegistered == entitlementGuestDetails.isRegistered;
    }

    @Nullable
    public final Boolean getActive() {
        return this.active;
    }

    @NotNull
    public final MAImageAssetType getAvatarImage() {
        return this.avatarImage;
    }

    public final boolean getCanCancel() {
        return this.canCancel;
    }

    public final boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    public final String getEntitlementId() {
        return this.entitlementId;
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

    @Nullable
    public final String getMepSerialNumber() {
        return this.mepSerialNumber;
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
        String str4 = this.entitlementId;
        int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.canModify)) * 31) + Boolean.hashCode(this.canCancel)) * 31;
        Integer num = this.usesRemaining;
        return ((((iHashCode6 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.isOwner)) * 31) + Boolean.hashCode(this.isRegistered);
    }

    public final boolean isOwner() {
        return this.isOwner;
    }

    public final boolean isRegistered() {
        return this.isRegistered;
    }

    @NotNull
    public String toString() {
        return "EntitlementGuestDetails(guestId=" + this.guestId + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", mepSerialNumber=" + this.mepSerialNumber + ", active=" + this.active + ", avatarImage=" + this.avatarImage + ", entitlementId=" + this.entitlementId + ", canModify=" + this.canModify + ", canCancel=" + this.canCancel + ", usesRemaining=" + this.usesRemaining + ", isOwner=" + this.isOwner + ", isRegistered=" + this.isRegistered + ")";
    }

    public /* synthetic */ EntitlementGuestDetails(String str, String str2, String str3, String str4, Boolean bool, MAImageAssetType mAImageAssetType, String str5, boolean z, boolean z2, Integer num, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, bool, mAImageAssetType, str5, z, z2, num, (i & 1024) != 0 ? false : z3, (i & 2048) != 0 ? false : z4);
    }
}
