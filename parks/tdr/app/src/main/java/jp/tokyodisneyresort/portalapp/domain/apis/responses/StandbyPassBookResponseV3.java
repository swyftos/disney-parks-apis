package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1570m1;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: StandbyPassBookResponseV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0096\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassBookResponseV3;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "standard", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "setStandard", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class StandbyPassBookResponseV3 extends AbstractC1490c0 implements InterfaceC1570m1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("standard")
    private FastPassStandardV2 standard;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassBookResponseV3() {
        FastPassStandardV2 fastPassStandardV2 = null;
        this(fastPassStandardV2, 1, fastPassStandardV2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: U3, reason: from getter */
    public FastPassStandardV2 getStandard() {
        return this.standard;
    }

    public FastPassStandardV2 Zm() {
        return getStandard();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StandbyPassBookResponseV3) && t.a(Zm(), ((StandbyPassBookResponseV3) other).Zm());
    }

    public int hashCode() {
        if (Zm() == null) {
            return 0;
        }
        return Zm().hashCode();
    }

    public void p3(FastPassStandardV2 fastPassStandardV2) {
        this.standard = fastPassStandardV2;
    }

    public String toString() {
        return "StandbyPassBookResponseV3(standard=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StandbyPassBookResponseV3(FastPassStandardV2 fastPassStandardV2, int i, k kVar) {
        this((i & 1) != 0 ? null : fastPassStandardV2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassBookResponseV3(FastPassStandardV2 fastPassStandardV2) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        p3(fastPassStandardV2);
    }
}
