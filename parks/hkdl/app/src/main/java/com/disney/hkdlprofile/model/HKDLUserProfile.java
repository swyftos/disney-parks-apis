package com.disney.hkdlprofile.model;

import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003Jo\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0011¨\u00065"}, d2 = {"Lcom/disney/hkdlprofile/model/HKDLUserProfile;", "", "firstname", "", "lastname", "swid", "myDisneyFansId", "membershipIds", "", "membershipCardList", "Lcom/disney/hkdlprofile/data/model/MagicAccessCard;", SensitiveDataObfuscator.SharedKeys.EMAIL, "primaryCardTier", "avatar", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFirstname", "()Ljava/lang/String;", "setFirstname", "(Ljava/lang/String;)V", "getLastname", "setLastname", "getSwid", "setSwid", "getMyDisneyFansId", "setMyDisneyFansId", "getMembershipIds", "()Ljava/util/List;", "setMembershipIds", "(Ljava/util/List;)V", "getMembershipCardList", "setMembershipCardList", "getEmail", "setEmail", "getPrimaryCardTier", "setPrimaryCardTier", "getAvatar", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HKDLUserProfile {
    private final String avatar;
    private String email;
    private String firstname;
    private String lastname;
    private List<com.disney.hkdlprofile.data.model.MagicAccessCard> membershipCardList;
    private List<String> membershipIds;
    private String myDisneyFansId;
    private String primaryCardTier;
    private String swid;

    public HKDLUserProfile() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HKDLUserProfile copy$default(HKDLUserProfile hKDLUserProfile, String str, String str2, String str3, String str4, List list, List list2, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hKDLUserProfile.firstname;
        }
        if ((i & 2) != 0) {
            str2 = hKDLUserProfile.lastname;
        }
        if ((i & 4) != 0) {
            str3 = hKDLUserProfile.swid;
        }
        if ((i & 8) != 0) {
            str4 = hKDLUserProfile.myDisneyFansId;
        }
        if ((i & 16) != 0) {
            list = hKDLUserProfile.membershipIds;
        }
        if ((i & 32) != 0) {
            list2 = hKDLUserProfile.membershipCardList;
        }
        if ((i & 64) != 0) {
            str5 = hKDLUserProfile.email;
        }
        if ((i & Barcode.ITF) != 0) {
            str6 = hKDLUserProfile.primaryCardTier;
        }
        if ((i & 256) != 0) {
            str7 = hKDLUserProfile.avatar;
        }
        String str8 = str6;
        String str9 = str7;
        List list3 = list2;
        String str10 = str5;
        List list4 = list;
        String str11 = str3;
        return hKDLUserProfile.copy(str, str2, str11, str4, list4, list3, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFirstname() {
        return this.firstname;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastname() {
        return this.lastname;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMyDisneyFansId() {
        return this.myDisneyFansId;
    }

    public final List<String> component5() {
        return this.membershipIds;
    }

    public final List<com.disney.hkdlprofile.data.model.MagicAccessCard> component6() {
        return this.membershipCardList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPrimaryCardTier() {
        return this.primaryCardTier;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    public final HKDLUserProfile copy(String firstname, String lastname, String swid, String myDisneyFansId, List<String> membershipIds, List<com.disney.hkdlprofile.data.model.MagicAccessCard> membershipCardList, String email, String primaryCardTier, String avatar) {
        Intrinsics.checkNotNullParameter(firstname, "firstname");
        Intrinsics.checkNotNullParameter(lastname, "lastname");
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(myDisneyFansId, "myDisneyFansId");
        Intrinsics.checkNotNullParameter(membershipIds, "membershipIds");
        Intrinsics.checkNotNullParameter(membershipCardList, "membershipCardList");
        Intrinsics.checkNotNullParameter(email, SensitiveDataObfuscator.SharedKeys.EMAIL);
        Intrinsics.checkNotNullParameter(primaryCardTier, "primaryCardTier");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        return new HKDLUserProfile(firstname, lastname, swid, myDisneyFansId, membershipIds, membershipCardList, email, primaryCardTier, avatar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HKDLUserProfile)) {
            return false;
        }
        HKDLUserProfile hKDLUserProfile = (HKDLUserProfile) other;
        return Intrinsics.areEqual(this.firstname, hKDLUserProfile.firstname) && Intrinsics.areEqual(this.lastname, hKDLUserProfile.lastname) && Intrinsics.areEqual(this.swid, hKDLUserProfile.swid) && Intrinsics.areEqual(this.myDisneyFansId, hKDLUserProfile.myDisneyFansId) && Intrinsics.areEqual(this.membershipIds, hKDLUserProfile.membershipIds) && Intrinsics.areEqual(this.membershipCardList, hKDLUserProfile.membershipCardList) && Intrinsics.areEqual(this.email, hKDLUserProfile.email) && Intrinsics.areEqual(this.primaryCardTier, hKDLUserProfile.primaryCardTier) && Intrinsics.areEqual(this.avatar, hKDLUserProfile.avatar);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFirstname() {
        return this.firstname;
    }

    public final String getLastname() {
        return this.lastname;
    }

    public final List<com.disney.hkdlprofile.data.model.MagicAccessCard> getMembershipCardList() {
        return this.membershipCardList;
    }

    public final List<String> getMembershipIds() {
        return this.membershipIds;
    }

    public final String getMyDisneyFansId() {
        return this.myDisneyFansId;
    }

    public final String getPrimaryCardTier() {
        return this.primaryCardTier;
    }

    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        return (((((((((((((((this.firstname.hashCode() * 31) + this.lastname.hashCode()) * 31) + this.swid.hashCode()) * 31) + this.myDisneyFansId.hashCode()) * 31) + this.membershipIds.hashCode()) * 31) + this.membershipCardList.hashCode()) * 31) + this.email.hashCode()) * 31) + this.primaryCardTier.hashCode()) * 31) + this.avatar.hashCode();
    }

    public final void setEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.email = str;
    }

    public final void setFirstname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstname = str;
    }

    public final void setLastname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastname = str;
    }

    public final void setMembershipCardList(List<com.disney.hkdlprofile.data.model.MagicAccessCard> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.membershipCardList = list;
    }

    public final void setMembershipIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.membershipIds = list;
    }

    public final void setMyDisneyFansId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myDisneyFansId = str;
    }

    public final void setPrimaryCardTier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.primaryCardTier = str;
    }

    public final void setSwid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swid = str;
    }

    public String toString() {
        return "HKDLUserProfile(firstname=" + this.firstname + ", lastname=" + this.lastname + ", swid=" + this.swid + ", myDisneyFansId=" + this.myDisneyFansId + ", membershipIds=" + this.membershipIds + ", membershipCardList=" + this.membershipCardList + ", email=" + this.email + ", primaryCardTier=" + this.primaryCardTier + ", avatar=" + this.avatar + ")";
    }

    public HKDLUserProfile(String str, String str2, String str3, String str4, List<String> list, List<com.disney.hkdlprofile.data.model.MagicAccessCard> list2, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str, "firstname");
        Intrinsics.checkNotNullParameter(str2, "lastname");
        Intrinsics.checkNotNullParameter(str3, "swid");
        Intrinsics.checkNotNullParameter(str4, "myDisneyFansId");
        Intrinsics.checkNotNullParameter(list, "membershipIds");
        Intrinsics.checkNotNullParameter(list2, "membershipCardList");
        Intrinsics.checkNotNullParameter(str5, SensitiveDataObfuscator.SharedKeys.EMAIL);
        Intrinsics.checkNotNullParameter(str6, "primaryCardTier");
        Intrinsics.checkNotNullParameter(str7, "avatar");
        this.firstname = str;
        this.lastname = str2;
        this.swid = str3;
        this.myDisneyFansId = str4;
        this.membershipIds = list;
        this.membershipCardList = list2;
        this.email = str5;
        this.primaryCardTier = str6;
        this.avatar = str7;
    }

    public /* synthetic */ HKDLUserProfile(String str, String str2, String str3, String str4, List list, List list2, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? CollectionsKt.emptyList() : list2, (i & 64) != 0 ? "" : str5, (i & Barcode.ITF) != 0 ? "" : str6, (i & 256) != 0 ? "" : str7);
    }
}
