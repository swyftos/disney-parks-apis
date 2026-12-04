package jp.tokyodisneyresort.portalapp.domain.data;

import O7.r0;
import io.realm.AbstractC1490c0;
import io.realm.J3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: Restriction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u001fR\"\u0010\b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR(\u0010/\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "Lio/realm/c0;", "", "id", "", "restrictionTypeValue", "name", "message", "weight", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "an", "setRestrictionTypeValue", "(Ljava/lang/String;)V", "c", "getName", "setName", "d", "Zm", "setMessage", "e", "N9", "setWeight", "LO7/r0;", "value", "bn", "()LO7/r0;", "setType", "(LO7/r0;)V", "type", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Restriction extends AbstractC1490c0 implements J3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("type")
    private String restrictionTypeValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("message")
    private String message;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX WARN: Multi-variable type inference failed */
    public Restriction() {
        this(0L, null, null, null, 0L, 31, null);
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

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public String an() {
        return getRestrictionTypeValue();
    }

    public void b(String str) {
        this.name = str;
    }

    public r0 bn() {
        for (r0 r0Var : r0.values()) {
            if (t.a(r0Var.getValue(), an())) {
                return r0Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void d(long j) {
        this.id = j;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Restriction)) {
            return false;
        }
        Restriction restriction = (Restriction) other;
        return getId() == restriction.getId() && t.a(an(), restriction.an()) && t.a(getName(), restriction.getName()) && t.a(Zm(), restriction.Zm()) && N9() == restriction.N9();
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public void h(long j) {
        this.weight = j;
    }

    public int hashCode() {
        return (((((((Long.hashCode(getId()) * 31) + an().hashCode()) * 31) + getName().hashCode()) * 31) + Zm().hashCode()) * 31) + Long.hashCode(N9());
    }

    public void j2(String str) {
        this.message = str;
    }

    public String toString() {
        return "Restriction(id=" + getId() + ", restrictionTypeValue=" + an() + ", name=" + getName() + ", message=" + Zm() + ", weight=" + N9() + ")";
    }

    /* JADX INFO: renamed from: vg, reason: from getter */
    public String getRestrictionTypeValue() {
        return this.restrictionTypeValue;
    }

    public void yh(String str) {
        this.restrictionTypeValue = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Restriction(long j, String str, String str2, String str3, long j2, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "UPPER_HEIGHT" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? 0L : j2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Restriction(long j, String str, String str2, String str3, long j2) {
        t.f(str, "restrictionTypeValue");
        t.f(str2, "name");
        t.f(str3, "message");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        yh(str);
        b(str2);
        j2(str3);
        h(j2);
    }
}
