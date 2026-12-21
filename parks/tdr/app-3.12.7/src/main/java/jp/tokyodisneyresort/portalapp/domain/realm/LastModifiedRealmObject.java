package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC3465c0;
import io.realm.J4;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: LastModifiedRealmObject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u0016¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/LastModifiedRealmObject;", "Lio/realm/c0;", "", "url", "lastModified", "language", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "i9", "Jn", "(Ljava/lang/String;)V", "b", "Gn", "In", "c", "Fn", "Hn", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class LastModifiedRealmObject extends AbstractC3465c0 implements J4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String lastModified;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String language;

    /* JADX WARN: Multi-variable type inference failed */
    public LastModifiedRealmObject() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void B3(String str) {
        this.language = str;
    }

    public String Fn() {
        return getLanguage();
    }

    public String Gn() {
        return getLastModified();
    }

    public void Hn(String str) {
        C4448t.f(str, "<set-?>");
        B3(str);
    }

    /* JADX INFO: renamed from: I3, reason: from getter */
    public String getLanguage() {
        return this.language;
    }

    public void In(String str) {
        C4448t.f(str, "<set-?>");
        dg(str);
    }

    public void Jn(String str) {
        C4448t.f(str, "<set-?>");
        u(str);
    }

    public void dg(String str) {
        this.lastModified = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastModifiedRealmObject)) {
            return false;
        }
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) other;
        return C4448t.a(i9(), lastModifiedRealmObject.i9()) && C4448t.a(Gn(), lastModifiedRealmObject.Gn()) && C4448t.a(Fn(), lastModifiedRealmObject.Fn());
    }

    public int hashCode() {
        return (((i9().hashCode() * 31) + Gn().hashCode()) * 31) + Fn().hashCode();
    }

    public String i9() {
        return getUrl();
    }

    /* JADX INFO: renamed from: pb, reason: from getter */
    public String getLastModified() {
        return this.lastModified;
    }

    public String toString() {
        return "LastModifiedRealmObject(url=" + i9() + ", lastModified=" + Gn() + ", language=" + Fn() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ LastModifiedRealmObject(String str, String str2, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LastModifiedRealmObject(String url, String lastModified, String language) {
        C4448t.f(url, "url");
        C4448t.f(lastModified, "lastModified");
        C4448t.f(language, "language");
        if (this instanceof o) {
            ((o) this).jj();
        }
        u(url);
        dg(lastModified);
        B3(language);
    }
}
