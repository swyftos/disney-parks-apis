package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0710g0;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1584o3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PremierAccessOfferOption.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u001dR(\u0010'\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "Lio/realm/c0;", "", "weight", "", "message", "premierAccessOfferOptionTypeValue", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "N9", "()J", "setWeight", "(J)V", "b", "Ljava/lang/String;", "Zm", "setMessage", "(Ljava/lang/String;)V", "c", "an", "setPremierAccessOfferOptionTypeValue", "LO7/g0;", "value", "bn", "()LO7/g0;", "setType", "(LO7/g0;)V", "type", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessOfferOption extends AbstractC1490c0 implements InterfaceC1584o3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("message")
    private String message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("type")
    private String premierAccessOfferOptionTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessOfferOption() {
        this(0L, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public long N9() {
        return getWeight();
    }

    /* JADX INFO: renamed from: X1, reason: from getter */
    public String getMessage() {
        return this.message;
    }

    public String Zm() {
        return getMessage();
    }

    public String an() {
        return getPremierAccessOfferOptionTypeValue();
    }

    public EnumC0710g0 bn() {
        for (EnumC0710g0 enumC0710g0 : EnumC0710g0.values()) {
            if (t.a(enumC0710g0.getValue(), an())) {
                return enumC0710g0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessOfferOption)) {
            return false;
        }
        PremierAccessOfferOption premierAccessOfferOption = (PremierAccessOfferOption) other;
        return N9() == premierAccessOfferOption.N9() && t.a(Zm(), premierAccessOfferOption.Zm()) && t.a(an(), premierAccessOfferOption.an());
    }

    public void h(long j) {
        this.weight = j;
    }

    public int hashCode() {
        return (((Long.hashCode(N9()) * 31) + Zm().hashCode()) * 31) + an().hashCode();
    }

    public void j2(String str) {
        this.message = str;
    }

    public String toString() {
        return "PremierAccessOfferOption(weight=" + N9() + ", message=" + Zm() + ", premierAccessOfferOptionTypeValue=" + an() + ")";
    }

    public void ud(String str) {
        this.premierAccessOfferOptionTypeValue = str;
    }

    /* JADX INFO: renamed from: uf, reason: from getter */
    public String getPremierAccessOfferOptionTypeValue() {
        return this.premierAccessOfferOptionTypeValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessOfferOption(long j, String str, String str2, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "CHILD_NO" : str2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessOfferOption(long j, String str, String str2) {
        t.f(str, "message");
        t.f(str2, "premierAccessOfferOptionTypeValue");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        h(j);
        j2(str);
        ud(str2);
    }
}
