package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\tHÆ\u0003Ju\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\tHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001f¨\u00065"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/Invitation;", "", "invitationType", "", DeepLinkFamilyAndFriends.GUEST_ID_TYPE, DeepLinkFamilyAndFriends.GUEST_ID_VALUE, "accessClassification", "groupClassification", "shareClassification", "", "managedGuest", "Lcom/disney/wdpro/friendsservices/model/InvitedManagedGuest;", "verificationFactors", "Lcom/disney/wdpro/friendsservices/model/VerificationFactor;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/friendsservices/model/InvitedManagedGuest;Ljava/util/List;)V", "getInvitationType", "()Ljava/lang/String;", "setInvitationType", "(Ljava/lang/String;)V", "getGuestIdType", "setGuestIdType", "getGuestIdValue", "setGuestIdValue", "getAccessClassification", "setAccessClassification", "getGroupClassification", "setGroupClassification", "getShareClassification", "()Ljava/util/List;", "setShareClassification", "(Ljava/util/List;)V", "getManagedGuest", "()Lcom/disney/wdpro/friendsservices/model/InvitedManagedGuest;", "setManagedGuest", "(Lcom/disney/wdpro/friendsservices/model/InvitedManagedGuest;)V", "getVerificationFactors", "setVerificationFactors", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Invitation {

    @SerializedName("access-classification")
    @Nullable
    private String accessClassification;

    @SerializedName("group-classification")
    @Nullable
    private String groupClassification;

    @SerializedName(Constants.GUEST_ID_TYPE_PARAM)
    @Nullable
    private String guestIdType;

    @SerializedName(Constants.GUEST_ID_VALUE_PARAM)
    @Nullable
    private String guestIdValue;

    @SerializedName("invitation-type")
    @Nullable
    private String invitationType;

    @SerializedName(Constants.MANAGED_GUEST)
    @Nullable
    private InvitedManagedGuest managedGuest;

    @SerializedName("share-classification")
    @Nullable
    private List<String> shareClassification;

    @Nullable
    private List<VerificationFactor> verificationFactors;

    public Invitation() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Invitation copy$default(Invitation invitation, String str, String str2, String str3, String str4, String str5, List list, InvitedManagedGuest invitedManagedGuest, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = invitation.invitationType;
        }
        if ((i & 2) != 0) {
            str2 = invitation.guestIdType;
        }
        if ((i & 4) != 0) {
            str3 = invitation.guestIdValue;
        }
        if ((i & 8) != 0) {
            str4 = invitation.accessClassification;
        }
        if ((i & 16) != 0) {
            str5 = invitation.groupClassification;
        }
        if ((i & 32) != 0) {
            list = invitation.shareClassification;
        }
        if ((i & 64) != 0) {
            invitedManagedGuest = invitation.managedGuest;
        }
        if ((i & 128) != 0) {
            list2 = invitation.verificationFactors;
        }
        InvitedManagedGuest invitedManagedGuest2 = invitedManagedGuest;
        List list3 = list2;
        String str6 = str5;
        List list4 = list;
        return invitation.copy(str, str2, str3, str4, str6, list4, invitedManagedGuest2, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInvitationType() {
        return this.invitationType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestIdType() {
        return this.guestIdType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGuestIdValue() {
        return this.guestIdValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessClassification() {
        return this.accessClassification;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGroupClassification() {
        return this.groupClassification;
    }

    @Nullable
    public final List<String> component6() {
        return this.shareClassification;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final InvitedManagedGuest getManagedGuest() {
        return this.managedGuest;
    }

    @Nullable
    public final List<VerificationFactor> component8() {
        return this.verificationFactors;
    }

    @NotNull
    public final Invitation copy(@Nullable String invitationType, @Nullable String guestIdType, @Nullable String guestIdValue, @Nullable String accessClassification, @Nullable String groupClassification, @Nullable List<String> shareClassification, @Nullable InvitedManagedGuest managedGuest, @Nullable List<VerificationFactor> verificationFactors) {
        return new Invitation(invitationType, guestIdType, guestIdValue, accessClassification, groupClassification, shareClassification, managedGuest, verificationFactors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Invitation)) {
            return false;
        }
        Invitation invitation = (Invitation) other;
        return Intrinsics.areEqual(this.invitationType, invitation.invitationType) && Intrinsics.areEqual(this.guestIdType, invitation.guestIdType) && Intrinsics.areEqual(this.guestIdValue, invitation.guestIdValue) && Intrinsics.areEqual(this.accessClassification, invitation.accessClassification) && Intrinsics.areEqual(this.groupClassification, invitation.groupClassification) && Intrinsics.areEqual(this.shareClassification, invitation.shareClassification) && Intrinsics.areEqual(this.managedGuest, invitation.managedGuest) && Intrinsics.areEqual(this.verificationFactors, invitation.verificationFactors);
    }

    @Nullable
    public final String getAccessClassification() {
        return this.accessClassification;
    }

    @Nullable
    public final String getGroupClassification() {
        return this.groupClassification;
    }

    @Nullable
    public final String getGuestIdType() {
        return this.guestIdType;
    }

    @Nullable
    public final String getGuestIdValue() {
        return this.guestIdValue;
    }

    @Nullable
    public final String getInvitationType() {
        return this.invitationType;
    }

    @Nullable
    public final InvitedManagedGuest getManagedGuest() {
        return this.managedGuest;
    }

    @Nullable
    public final List<String> getShareClassification() {
        return this.shareClassification;
    }

    @Nullable
    public final List<VerificationFactor> getVerificationFactors() {
        return this.verificationFactors;
    }

    public int hashCode() {
        String str = this.invitationType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.guestIdType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.guestIdValue;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessClassification;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.groupClassification;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.shareClassification;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        InvitedManagedGuest invitedManagedGuest = this.managedGuest;
        int iHashCode7 = (iHashCode6 + (invitedManagedGuest == null ? 0 : invitedManagedGuest.hashCode())) * 31;
        List<VerificationFactor> list2 = this.verificationFactors;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setAccessClassification(@Nullable String str) {
        this.accessClassification = str;
    }

    public final void setGroupClassification(@Nullable String str) {
        this.groupClassification = str;
    }

    public final void setGuestIdType(@Nullable String str) {
        this.guestIdType = str;
    }

    public final void setGuestIdValue(@Nullable String str) {
        this.guestIdValue = str;
    }

    public final void setInvitationType(@Nullable String str) {
        this.invitationType = str;
    }

    public final void setManagedGuest(@Nullable InvitedManagedGuest invitedManagedGuest) {
        this.managedGuest = invitedManagedGuest;
    }

    public final void setShareClassification(@Nullable List<String> list) {
        this.shareClassification = list;
    }

    public final void setVerificationFactors(@Nullable List<VerificationFactor> list) {
        this.verificationFactors = list;
    }

    @NotNull
    public String toString() {
        return "Invitation(invitationType=" + this.invitationType + ", guestIdType=" + this.guestIdType + ", guestIdValue=" + this.guestIdValue + ", accessClassification=" + this.accessClassification + ", groupClassification=" + this.groupClassification + ", shareClassification=" + this.shareClassification + ", managedGuest=" + this.managedGuest + ", verificationFactors=" + this.verificationFactors + ")";
    }

    public Invitation(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable List<String> list, @Nullable InvitedManagedGuest invitedManagedGuest, @Nullable List<VerificationFactor> list2) {
        this.invitationType = str;
        this.guestIdType = str2;
        this.guestIdValue = str3;
        this.accessClassification = str4;
        this.groupClassification = str5;
        this.shareClassification = list;
        this.managedGuest = invitedManagedGuest;
        this.verificationFactors = list2;
    }

    public /* synthetic */ Invitation(String str, String str2, String str3, String str4, String str5, List list, InvitedManagedGuest invitedManagedGuest, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : invitedManagedGuest, (i & 128) != 0 ? null : list2);
    }
}
