package jp.tokyodisneyresort.portalapp.domain.realm.primitives;

import io.realm.AbstractC1490c0;
import io.realm.O4;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: RealmString.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "Lio/realm/c0;", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Zm", "setValue", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RealmString extends AbstractC1490c0 implements O4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String value;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public RealmString() {
        String str = null;
        this(str, 1, str);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public String Zm() {
        return getValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RealmString) && t.a(Zm(), ((RealmString) other).Zm());
    }

    public void gh(String str) {
        this.value = str;
    }

    public int hashCode() {
        return Zm().hashCode();
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public String getValue() {
        return this.value;
    }

    public String toString() {
        return "RealmString(value=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RealmString(String str) {
        t.f(str, "value");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        gh(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RealmString(String str, int i, k kVar) {
        this((i & 1) != 0 ? "" : str);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }
}
