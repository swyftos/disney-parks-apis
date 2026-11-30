package com.disney.hkdlprofile.profile.apimodels;

import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J_\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015¨\u0006*"}, d2 = {"Lcom/disney/hkdlprofile/profile/apimodels/ProfileDashboardResponse;", "", "memberships", "", "Lcom/disney/hkdlprofile/profile/apimodels/Membership;", "characterImageMappings", "Lcom/disney/hkdlprofile/profile/apimodels/CharacterImageMappings;", "characterValue", "", "lastName", "firstName", "swid", "myDisneyFansId", SensitiveDataObfuscator.SharedKeys.EMAIL, "<init>", "(Ljava/util/List;Lcom/disney/hkdlprofile/profile/apimodels/CharacterImageMappings;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMemberships", "()Ljava/util/List;", "getCharacterImageMappings", "()Lcom/disney/hkdlprofile/profile/apimodels/CharacterImageMappings;", "getCharacterValue", "()Ljava/lang/String;", "getLastName", "getFirstName", "getSwid", "getMyDisneyFansId", "getEmail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProfileDashboardResponse {
    private final CharacterImageMappings characterImageMappings;
    private final String characterValue;
    private final String email;
    private final String firstName;
    private final String lastName;
    private final List<Membership> memberships;
    private final String myDisneyFansId;
    private final String swid;

    public ProfileDashboardResponse(List<Membership> list, CharacterImageMappings characterImageMappings, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(list, "memberships");
        Intrinsics.checkNotNullParameter(characterImageMappings, "characterImageMappings");
        Intrinsics.checkNotNullParameter(str, "characterValue");
        Intrinsics.checkNotNullParameter(str2, "lastName");
        Intrinsics.checkNotNullParameter(str3, "firstName");
        Intrinsics.checkNotNullParameter(str4, "swid");
        Intrinsics.checkNotNullParameter(str5, "myDisneyFansId");
        Intrinsics.checkNotNullParameter(str6, SensitiveDataObfuscator.SharedKeys.EMAIL);
        this.memberships = list;
        this.characterImageMappings = characterImageMappings;
        this.characterValue = str;
        this.lastName = str2;
        this.firstName = str3;
        this.swid = str4;
        this.myDisneyFansId = str5;
        this.email = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileDashboardResponse copy$default(ProfileDashboardResponse profileDashboardResponse, List list, CharacterImageMappings characterImageMappings, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            list = profileDashboardResponse.memberships;
        }
        if ((i & 2) != 0) {
            characterImageMappings = profileDashboardResponse.characterImageMappings;
        }
        if ((i & 4) != 0) {
            str = profileDashboardResponse.characterValue;
        }
        if ((i & 8) != 0) {
            str2 = profileDashboardResponse.lastName;
        }
        if ((i & 16) != 0) {
            str3 = profileDashboardResponse.firstName;
        }
        if ((i & 32) != 0) {
            str4 = profileDashboardResponse.swid;
        }
        if ((i & 64) != 0) {
            str5 = profileDashboardResponse.myDisneyFansId;
        }
        if ((i & Barcode.ITF) != 0) {
            str6 = profileDashboardResponse.email;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        return profileDashboardResponse.copy(list, characterImageMappings, str, str2, str9, str10, str7, str8);
    }

    public final List<Membership> component1() {
        return this.memberships;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharacterImageMappings getCharacterImageMappings() {
        return this.characterImageMappings;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCharacterValue() {
        return this.characterValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMyDisneyFansId() {
        return this.myDisneyFansId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    public final ProfileDashboardResponse copy(List<Membership> memberships, CharacterImageMappings characterImageMappings, String characterValue, String lastName, String firstName, String swid, String myDisneyFansId, String email) {
        Intrinsics.checkNotNullParameter(memberships, "memberships");
        Intrinsics.checkNotNullParameter(characterImageMappings, "characterImageMappings");
        Intrinsics.checkNotNullParameter(characterValue, "characterValue");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(myDisneyFansId, "myDisneyFansId");
        Intrinsics.checkNotNullParameter(email, SensitiveDataObfuscator.SharedKeys.EMAIL);
        return new ProfileDashboardResponse(memberships, characterImageMappings, characterValue, lastName, firstName, swid, myDisneyFansId, email);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileDashboardResponse)) {
            return false;
        }
        ProfileDashboardResponse profileDashboardResponse = (ProfileDashboardResponse) other;
        return Intrinsics.areEqual(this.memberships, profileDashboardResponse.memberships) && Intrinsics.areEqual(this.characterImageMappings, profileDashboardResponse.characterImageMappings) && Intrinsics.areEqual(this.characterValue, profileDashboardResponse.characterValue) && Intrinsics.areEqual(this.lastName, profileDashboardResponse.lastName) && Intrinsics.areEqual(this.firstName, profileDashboardResponse.firstName) && Intrinsics.areEqual(this.swid, profileDashboardResponse.swid) && Intrinsics.areEqual(this.myDisneyFansId, profileDashboardResponse.myDisneyFansId) && Intrinsics.areEqual(this.email, profileDashboardResponse.email);
    }

    public final CharacterImageMappings getCharacterImageMappings() {
        return this.characterImageMappings;
    }

    public final String getCharacterValue() {
        return this.characterValue;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final List<Membership> getMemberships() {
        return this.memberships;
    }

    public final String getMyDisneyFansId() {
        return this.myDisneyFansId;
    }

    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        return (((((((((((((this.memberships.hashCode() * 31) + this.characterImageMappings.hashCode()) * 31) + this.characterValue.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.swid.hashCode()) * 31) + this.myDisneyFansId.hashCode()) * 31) + this.email.hashCode();
    }

    public String toString() {
        return "ProfileDashboardResponse(memberships=" + this.memberships + ", characterImageMappings=" + this.characterImageMappings + ", characterValue=" + this.characterValue + ", lastName=" + this.lastName + ", firstName=" + this.firstName + ", swid=" + this.swid + ", myDisneyFansId=" + this.myDisneyFansId + ", email=" + this.email + ")";
    }
}
