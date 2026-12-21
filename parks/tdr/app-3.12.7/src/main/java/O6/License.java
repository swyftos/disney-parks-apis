package O6;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: O6.b, reason: from toString */
/* JADX INFO: compiled from: License.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJB\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u0018R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001e\u0010\r\"\u0004\b!\u0010\u0018¨\u0006\""}, d2 = {"LO6/b;", "", "", "definedName", "licenseName", "licenseWebsite", "licenseShortDescription", "licenseDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LO6/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "setDefinedName", "(Ljava/lang/String;)V", "b", "e", "i", "g", "k", "d", "f", "j", "h", "aboutlibraries-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class License {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String definedName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private String licenseName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private String licenseWebsite;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private String licenseShortDescription;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private String licenseDescription;

    public License(String definedName, String licenseName, String licenseWebsite, String licenseShortDescription, String licenseDescription) {
        C4448t.f(definedName, "definedName");
        C4448t.f(licenseName, "licenseName");
        C4448t.f(licenseWebsite, "licenseWebsite");
        C4448t.f(licenseShortDescription, "licenseShortDescription");
        C4448t.f(licenseDescription, "licenseDescription");
        this.definedName = definedName;
        this.licenseName = licenseName;
        this.licenseWebsite = licenseWebsite;
        this.licenseShortDescription = licenseShortDescription;
        this.licenseDescription = licenseDescription;
    }

    public static /* synthetic */ License b(License license, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = license.definedName;
        }
        if ((i10 & 2) != 0) {
            str2 = license.licenseName;
        }
        if ((i10 & 4) != 0) {
            str3 = license.licenseWebsite;
        }
        if ((i10 & 8) != 0) {
            str4 = license.licenseShortDescription;
        }
        if ((i10 & 16) != 0) {
            str5 = license.licenseDescription;
        }
        String str6 = str5;
        String str7 = str3;
        return license.a(str, str2, str7, str4, str6);
    }

    public final License a(String definedName, String licenseName, String licenseWebsite, String licenseShortDescription, String licenseDescription) {
        C4448t.f(definedName, "definedName");
        C4448t.f(licenseName, "licenseName");
        C4448t.f(licenseWebsite, "licenseWebsite");
        C4448t.f(licenseShortDescription, "licenseShortDescription");
        C4448t.f(licenseDescription, "licenseDescription");
        return new License(definedName, licenseName, licenseWebsite, licenseShortDescription, licenseDescription);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDefinedName() {
        return this.definedName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLicenseDescription() {
        return this.licenseDescription;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLicenseName() {
        return this.licenseName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof License)) {
            return false;
        }
        License license = (License) other;
        return C4448t.a(this.definedName, license.definedName) && C4448t.a(this.licenseName, license.licenseName) && C4448t.a(this.licenseWebsite, license.licenseWebsite) && C4448t.a(this.licenseShortDescription, license.licenseShortDescription) && C4448t.a(this.licenseDescription, license.licenseDescription);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLicenseShortDescription() {
        return this.licenseShortDescription;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getLicenseWebsite() {
        return this.licenseWebsite;
    }

    public final void h(String str) {
        C4448t.f(str, "<set-?>");
        this.licenseDescription = str;
    }

    public int hashCode() {
        return (((((((this.definedName.hashCode() * 31) + this.licenseName.hashCode()) * 31) + this.licenseWebsite.hashCode()) * 31) + this.licenseShortDescription.hashCode()) * 31) + this.licenseDescription.hashCode();
    }

    public final void i(String str) {
        C4448t.f(str, "<set-?>");
        this.licenseName = str;
    }

    public final void j(String str) {
        C4448t.f(str, "<set-?>");
        this.licenseShortDescription = str;
    }

    public final void k(String str) {
        C4448t.f(str, "<set-?>");
        this.licenseWebsite = str;
    }

    public String toString() {
        return "License(definedName=" + this.definedName + ", licenseName=" + this.licenseName + ", licenseWebsite=" + this.licenseWebsite + ", licenseShortDescription=" + this.licenseShortDescription + ", licenseDescription=" + this.licenseDescription + ')';
    }
}
