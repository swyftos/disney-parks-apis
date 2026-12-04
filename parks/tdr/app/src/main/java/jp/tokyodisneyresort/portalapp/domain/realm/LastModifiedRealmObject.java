package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC1490c0;
import io.realm.D4;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: LastModifiedRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u0016¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/LastModifiedRealmObject;", "Lio/realm/c0;", "", "url", "lastModified", "language", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e9", "dn", "(Ljava/lang/String;)V", "b", "an", "cn", "c", "Zm", "bn", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class LastModifiedRealmObject extends AbstractC1490c0 implements D4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String lastModified;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String language;

    /* JADX WARN: Multi-variable type inference failed */
    public LastModifiedRealmObject() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void B3(String str) {
        this.language = str;
    }

    /* JADX INFO: renamed from: I3, reason: from getter */
    public String getLanguage() {
        return this.language;
    }

    public void Mf(String str) {
        this.lastModified = str;
    }

    public String Zm() {
        return getLanguage();
    }

    public String an() {
        return getLastModified();
    }

    public void bn(String str) {
        t.f(str, "<set-?>");
        B3(str);
    }

    public void cn(String str) {
        t.f(str, "<set-?>");
        Mf(str);
    }

    public void dn(String str) {
        t.f(str, "<set-?>");
        u(str);
    }

    public String e9() {
        return getUrl();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastModifiedRealmObject)) {
            return false;
        }
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) other;
        return t.a(e9(), lastModifiedRealmObject.e9()) && t.a(an(), lastModifiedRealmObject.an()) && t.a(Zm(), lastModifiedRealmObject.Zm());
    }

    /* JADX INFO: renamed from: fb, reason: from getter */
    public String getLastModified() {
        return this.lastModified;
    }

    public int hashCode() {
        return (((e9().hashCode() * 31) + an().hashCode()) * 31) + Zm().hashCode();
    }

    public String toString() {
        return "LastModifiedRealmObject(url=" + e9() + ", lastModified=" + an() + ", language=" + Zm() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ LastModifiedRealmObject(String str, String str2, String str3, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LastModifiedRealmObject(String str, String str2, String str3) {
        t.f(str, "url");
        t.f(str2, "lastModified");
        t.f(str3, "language");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        u(str);
        Mf(str2);
        B3(str3);
    }
}
