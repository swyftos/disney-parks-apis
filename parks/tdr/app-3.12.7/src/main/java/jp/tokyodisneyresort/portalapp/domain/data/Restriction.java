package jp.tokyodisneyresort.portalapp.domain.data;

import L7.r0;
import io.realm.AbstractC3465c0;
import io.realm.N3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: Restriction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u001fR\"\u0010\b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR(\u0010/\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "Lio/realm/c0;", "", "id", "", "restrictionTypeValue", "name", "message", "weight", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "Gn", "setRestrictionTypeValue", "(Ljava/lang/String;)V", "c", "getName", "setName", "d", "Fn", "setMessage", "e", "U9", "setWeight", "LL7/r0;", "value", "Hn", "()LL7/r0;", "setType", "(LL7/r0;)V", "type", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Restriction extends AbstractC3465c0 implements N3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("type")
    private String restrictionTypeValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("message")
    private String message;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX WARN: Multi-variable type inference failed */
    public Restriction() {
        this(0L, null, null, null, 0L, 31, null);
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
        return getRestrictionTypeValue();
    }

    public r0 Hn() {
        for (r0 r0Var : r0.values()) {
            if (C4448t.a(r0Var.getValue(), Gn())) {
                return r0Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ng, reason: from getter */
    public String getRestrictionTypeValue() {
        return this.restrictionTypeValue;
    }

    public long U9() {
        return getWeight();
    }

    public void Uh(String str) {
        this.restrictionTypeValue = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void d(long j10) {
        this.id = j10;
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
        return getId() == restriction.getId() && C4448t.a(Gn(), restriction.Gn()) && C4448t.a(getName(), restriction.getName()) && C4448t.a(Fn(), restriction.Fn()) && U9() == restriction.U9();
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((Long.hashCode(getId()) * 31) + Gn().hashCode()) * 31) + getName().hashCode()) * 31) + Fn().hashCode()) * 31) + Long.hashCode(U9());
    }

    public void j(long j10) {
        this.weight = j10;
    }

    public String toString() {
        return "Restriction(id=" + getId() + ", restrictionTypeValue=" + Gn() + ", name=" + getName() + ", message=" + Fn() + ", weight=" + U9() + ")";
    }

    /* JADX INFO: renamed from: x1, reason: from getter */
    public String getMessage() {
        return this.message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Restriction(long j10, String str, String str2, String str3, long j11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "UPPER_HEIGHT" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? 0L : j11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Restriction(long j10, String restrictionTypeValue, String name, String message, long j11) {
        C4448t.f(restrictionTypeValue, "restrictionTypeValue");
        C4448t.f(name, "name");
        C4448t.f(message, "message");
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        Uh(restrictionTypeValue);
        b(name);
        F1(message);
        j(j11);
    }
}
