package p062e8;

import Pa.e;
import Ua.p;
import Ua.s;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: e8.t, reason: from toString */
/* JADX INFO: compiled from: PostalCode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0013\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0007¨\u0006\u001c"}, d2 = {"Le8/t;", "", "", "postalCode", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "()Z", "isContainsHyphen", "f", "isValid", "c", "postalNumber", "d", "townAreaNumber", "b", "postalCodeWithHyphen", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostalCode {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String postalCode;

    public PostalCode(String postalCode) {
        C4448t.f(postalCode, "postalCode");
        this.postalCode = postalCode;
    }

    private final boolean e() {
        return s.T(this.postalCode, "-", false, 2, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    public final String b() {
        if (!f()) {
            return null;
        }
        return c() + "-" + d();
    }

    public final String c() {
        if (f() && e()) {
            return s.a1(this.postalCode, "-", null, 2, null);
        }
        if (f()) {
            return s.O0(this.postalCode, new e(0, 2));
        }
        return null;
    }

    public final String d() {
        if (f() && e()) {
            return s.S0(this.postalCode, "-", null, 2, null);
        }
        if (f()) {
            return s.O0(this.postalCode, new e(3, 6));
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PostalCode) && C4448t.a(this.postalCode, ((PostalCode) other).postalCode);
    }

    public final boolean f() {
        if (this.postalCode.length() < 7) {
            return false;
        }
        if (new p("^[0-9]{7}$").i(this.postalCode)) {
            return true;
        }
        return new p("^[0-9]{3}-[0-9]{4}$").i(this.postalCode);
    }

    public int hashCode() {
        return this.postalCode.hashCode();
    }

    public String toString() {
        return "PostalCode(postalCode=" + this.postalCode + ")";
    }
}
