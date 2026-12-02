package jp.tokyodisneyresort.portalapp.domain.realm.primitives;

import io.realm.AbstractC1490c0;
import io.realm.N4;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: RealmLong.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0096\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmLong;", "Lio/realm/c0;", "", "value", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "Zm", "()J", "setValue", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RealmLong extends AbstractC1490c0 implements N4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private long value;

    /* JADX WARN: Multi-variable type inference failed */
    public RealmLong() {
        this(0L, 1, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public long Zm() {
        return getValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RealmLong) && Zm() == ((RealmLong) other).Zm();
    }

    public int hashCode() {
        return Long.hashCode(Zm());
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public long getValue() {
        return this.value;
    }

    public String toString() {
        return "RealmLong(value=" + Zm() + ")";
    }

    public void uc(long j) {
        this.value = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RealmLong(long j) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        uc(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RealmLong(long j, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }
}
