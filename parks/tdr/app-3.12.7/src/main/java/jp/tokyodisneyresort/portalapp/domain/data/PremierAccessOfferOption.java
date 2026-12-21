package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1442g0;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3582s3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PremierAccessOfferOption.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u001dR(\u0010'\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessOfferOption;", "Lio/realm/c0;", "", "weight", "", "message", "premierAccessOfferOptionTypeValue", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "U9", "()J", "setWeight", "(J)V", "b", "Ljava/lang/String;", "Fn", "setMessage", "(Ljava/lang/String;)V", "c", "Gn", "setPremierAccessOfferOptionTypeValue", "LL7/g0;", "value", "Hn", "()LL7/g0;", "setType", "(LL7/g0;)V", "type", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessOfferOption extends AbstractC3465c0 implements InterfaceC3582s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("message")
    private String message;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("type")
    private String premierAccessOfferOptionTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessOfferOption() {
        this(0L, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void F1(String str) {
        this.message = str;
    }

    public String Fn() {
        return getMessage();
    }

    public String Gn() {
        return getPremierAccessOfferOptionTypeValue();
    }

    public EnumC1442g0 Hn() {
        for (EnumC1442g0 enumC1442g0 : EnumC1442g0.values()) {
            if (C4448t.a(enumC1442g0.getValue(), Gn())) {
                return enumC1442g0;
            }
        }
        return null;
    }

    public void Id(String str) {
        this.premierAccessOfferOptionTypeValue = str;
    }

    /* JADX INFO: renamed from: Lf, reason: from getter */
    public String getPremierAccessOfferOptionTypeValue() {
        return this.premierAccessOfferOptionTypeValue;
    }

    public long U9() {
        return getWeight();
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
        return U9() == premierAccessOfferOption.U9() && C4448t.a(Fn(), premierAccessOfferOption.Fn()) && C4448t.a(Gn(), premierAccessOfferOption.Gn());
    }

    public int hashCode() {
        return (((Long.hashCode(U9()) * 31) + Fn().hashCode()) * 31) + Gn().hashCode();
    }

    public void j(long j10) {
        this.weight = j10;
    }

    public String toString() {
        return "PremierAccessOfferOption(weight=" + U9() + ", message=" + Fn() + ", premierAccessOfferOptionTypeValue=" + Gn() + ")";
    }

    /* JADX INFO: renamed from: x1, reason: from getter */
    public String getMessage() {
        return this.message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessOfferOption(long j10, String str, String str2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "CHILD_NO" : str2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessOfferOption(long j10, String message, String premierAccessOfferOptionTypeValue) {
        C4448t.f(message, "message");
        C4448t.f(premierAccessOfferOptionTypeValue, "premierAccessOfferOptionTypeValue");
        if (this instanceof o) {
            ((o) this).jj();
        }
        j(j10);
        F1(message);
        Id(premierAccessOfferOptionTypeValue);
    }
}
