package L7;

import com.disney.id.android.Profile;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.Avatar;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.L0, reason: from toString */
/* JADX INFO: compiled from: UserProfile.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001BÛ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010%\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010%\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u0010(R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010%\u001a\u0004\b/\u0010\u001d\"\u0004\b5\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010%\u001a\u0004\b7\u0010\u001d\"\u0004\b8\u0010(R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00109\u001a\u0004\b,\u0010:\"\u0004\b;\u0010<R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010%\u001a\u0004\b6\u0010\u001d\"\u0004\b>\u0010(R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010%\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010(R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010A\u001a\u0004\bF\u0010C\"\u0004\bG\u0010ER$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010%\u001a\u0004\bI\u0010\u001d\"\u0004\bJ\u0010(R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\b$\u0010M\"\u0004\bN\u0010OR(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010L\u001a\u0004\b=\u0010M\"\u0004\bQ\u0010OR$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\b)\u0010T\"\u0004\bU\u0010VR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010%\u001a\u0004\bX\u0010\u001d\"\u0004\bY\u0010(R(\u0010_\u001a\u0004\u0018\u00010Z2\b\u0010[\u001a\u0004\u0018\u00010Z8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u0010\\\"\u0004\b]\u0010^¨\u0006`"}, d2 = {"LL7/L0;", "", "", "swid", "username", "firstName", "lastName", "pronunciationName", "email", "parentEmail", "Ljava/util/Date;", "dateOfBirth", "genderValue", "ageBandValue", "", "emailVerified", "parentEmailVerified", "profileStatusValue", "Lio/realm/W;", "LL7/c;", Profile.ADDRESSES, "LL7/P;", Profile.PHONES, "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "avatar", "languagePreference", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lio/realm/W;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "k", "setSwid", "(Ljava/lang/String;)V", "b", "l", "setUsername", "c", "e", "setFirstName", "d", "h", "setLastName", "j", "setPronunciationName", "f", "setEmail", "g", "getParentEmail", "setParentEmail", "Ljava/util/Date;", "()Ljava/util/Date;", "setDateOfBirth", "(Ljava/util/Date;)V", "i", "setGenderValue", "getAgeBandValue", "setAgeBandValue", "Ljava/lang/Boolean;", "getEmailVerified", "()Ljava/lang/Boolean;", "setEmailVerified", "(Ljava/lang/Boolean;)V", "getParentEmailVerified", "setParentEmailVerified", "m", "getProfileStatusValue", "setProfileStatusValue", "n", "Lio/realm/W;", "()Lio/realm/W;", "setAddresses", "(Lio/realm/W;)V", "o", "setPhones", "p", "Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "()Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;", "setAvatar", "(Ljp/tokyodisneyresort/portalapp/domain/data/Avatar;)V", "q", "getLanguagePreference", "setLanguagePreference", "LL7/r;", "value", "()LL7/r;", "setGender", "(LL7/r;)V", "gender", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserProfile {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("swid")
    private String swid;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("username")
    private String username;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("firstName")
    private String firstName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("lastName")
    private String lastName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("pronunciationName")
    private String pronunciationName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("email")
    private String email;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("parentEmail")
    private String parentEmail;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("dateOfBirth")
    private Date dateOfBirth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("gender")
    private String genderValue;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("ageBand")
    private String ageBandValue;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("emailVerified")
    private Boolean emailVerified;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("parentEmailVerified")
    private Boolean parentEmailVerified;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("status")
    private String profileStatusValue;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c(Profile.ADDRESSES)
    private io.realm.W<Address> addresses;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c(Profile.PHONES)
    private io.realm.W<Phone> phones;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("avatar")
    private Avatar avatar;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("languagePreference")
    private String languagePreference;

    public UserProfile() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public final io.realm.W<Address> a() {
        return this.addresses;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Avatar getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Date getDateOfBirth() {
        return this.dateOfBirth;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserProfile)) {
            return false;
        }
        UserProfile userProfile = (UserProfile) other;
        return C4448t.a(this.swid, userProfile.swid) && C4448t.a(this.username, userProfile.username) && C4448t.a(this.firstName, userProfile.firstName) && C4448t.a(this.lastName, userProfile.lastName) && C4448t.a(this.pronunciationName, userProfile.pronunciationName) && C4448t.a(this.email, userProfile.email) && C4448t.a(this.parentEmail, userProfile.parentEmail) && C4448t.a(this.dateOfBirth, userProfile.dateOfBirth) && C4448t.a(this.genderValue, userProfile.genderValue) && C4448t.a(this.ageBandValue, userProfile.ageBandValue) && C4448t.a(this.emailVerified, userProfile.emailVerified) && C4448t.a(this.parentEmailVerified, userProfile.parentEmailVerified) && C4448t.a(this.profileStatusValue, userProfile.profileStatusValue) && C4448t.a(this.addresses, userProfile.addresses) && C4448t.a(this.phones, userProfile.phones) && C4448t.a(this.avatar, userProfile.avatar) && C4448t.a(this.languagePreference, userProfile.languagePreference);
    }

    public final r f() {
        for (r rVar : r.values()) {
            if (C4448t.a(rVar.getValue(), this.genderValue)) {
                return rVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getGenderValue() {
        return this.genderValue;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    public int hashCode() {
        String str = this.swid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.username;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.firstName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pronunciationName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.email;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.parentEmail;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Date date = this.dateOfBirth;
        int iHashCode8 = (iHashCode7 + (date == null ? 0 : date.hashCode())) * 31;
        String str8 = this.genderValue;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.ageBandValue;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.emailVerified;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.parentEmailVerified;
        int iHashCode12 = (iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str10 = this.profileStatusValue;
        int iHashCode13 = (((((iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.addresses.hashCode()) * 31) + this.phones.hashCode()) * 31;
        Avatar avatar = this.avatar;
        int iHashCode14 = (iHashCode13 + (avatar == null ? 0 : avatar.hashCode())) * 31;
        String str11 = this.languagePreference;
        return iHashCode14 + (str11 != null ? str11.hashCode() : 0);
    }

    public final io.realm.W<Phone> i() {
        return this.phones;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPronunciationName() {
        return this.pronunciationName;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public String toString() {
        return "UserProfile(swid=" + this.swid + ", username=" + this.username + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", pronunciationName=" + this.pronunciationName + ", email=" + this.email + ", parentEmail=" + this.parentEmail + ", dateOfBirth=" + this.dateOfBirth + ", genderValue=" + this.genderValue + ", ageBandValue=" + this.ageBandValue + ", emailVerified=" + this.emailVerified + ", parentEmailVerified=" + this.parentEmailVerified + ", profileStatusValue=" + this.profileStatusValue + ", addresses=" + this.addresses + ", phones=" + this.phones + ", avatar=" + this.avatar + ", languagePreference=" + this.languagePreference + ")";
    }

    public UserProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, Date date, String str8, String str9, Boolean bool, Boolean bool2, String str10, io.realm.W<Address> addresses, io.realm.W<Phone> phones, Avatar avatar, String str11) {
        C4448t.f(addresses, "addresses");
        C4448t.f(phones, "phones");
        this.swid = str;
        this.username = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.pronunciationName = str5;
        this.email = str6;
        this.parentEmail = str7;
        this.dateOfBirth = date;
        this.genderValue = str8;
        this.ageBandValue = str9;
        this.emailVerified = bool;
        this.parentEmailVerified = bool2;
        this.profileStatusValue = str10;
        this.addresses = addresses;
        this.phones = phones;
        this.avatar = avatar;
        this.languagePreference = str11;
    }

    public /* synthetic */ UserProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, Date date, String str8, String str9, Boolean bool, Boolean bool2, String str10, io.realm.W w10, io.realm.W w11, Avatar avatar, String str11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : date, (i10 & 256) != 0 ? null : str8, (i10 & 512) != 0 ? null : str9, (i10 & 1024) != 0 ? null : bool, (i10 & 2048) != 0 ? null : bool2, (i10 & 4096) != 0 ? null : str10, (i10 & 8192) != 0 ? new io.realm.W() : w10, (i10 & 16384) != 0 ? new io.realm.W() : w11, (i10 & 32768) != 0 ? null : avatar, (i10 & 65536) != 0 ? null : str11);
    }
}
