package L7;

import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.V, reason: from toString */
/* JADX INFO: compiled from: PhotoCustomerProfile.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\u0016¨\u0006 "}, d2 = {"LL7/V;", "", "", "userName", "Ljava/util/Date;", "dateOfBirth", "photoGenderEnumValue", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUserName", "setUserName", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "getDateOfBirth", "()Ljava/util/Date;", "setDateOfBirth", "(Ljava/util/Date;)V", "c", "getPhotoGenderEnumValue", "setPhotoGenderEnumValue", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoCustomerProfile {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("userName")
    private String userName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("dateOfBirth")
    private Date dateOfBirth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("gender")
    private String photoGenderEnumValue;

    public PhotoCustomerProfile() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoCustomerProfile)) {
            return false;
        }
        PhotoCustomerProfile photoCustomerProfile = (PhotoCustomerProfile) other;
        return C4448t.a(this.userName, photoCustomerProfile.userName) && C4448t.a(this.dateOfBirth, photoCustomerProfile.dateOfBirth) && C4448t.a(this.photoGenderEnumValue, photoCustomerProfile.photoGenderEnumValue);
    }

    public int hashCode() {
        return (((this.userName.hashCode() * 31) + this.dateOfBirth.hashCode()) * 31) + this.photoGenderEnumValue.hashCode();
    }

    public String toString() {
        return "PhotoCustomerProfile(userName=" + this.userName + ", dateOfBirth=" + this.dateOfBirth + ", photoGenderEnumValue=" + this.photoGenderEnumValue + ")";
    }

    public PhotoCustomerProfile(String userName, Date dateOfBirth, String photoGenderEnumValue) {
        C4448t.f(userName, "userName");
        C4448t.f(dateOfBirth, "dateOfBirth");
        C4448t.f(photoGenderEnumValue, "photoGenderEnumValue");
        this.userName = userName;
        this.dateOfBirth = dateOfBirth;
        this.photoGenderEnumValue = photoGenderEnumValue;
    }

    public /* synthetic */ PhotoCustomerProfile(String str, Date date, String str2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? new Date() : date, (i10 & 4) != 0 ? "UNKNOWN" : str2);
    }
}
