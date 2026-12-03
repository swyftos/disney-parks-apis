package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1607t1;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: Area.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010\u001fR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "Lio/realm/c0;", "", "id", "", "name", "", "weight", "sponsor", "", "isOutsidePark", "<init>", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "I", "Zm", "setWeight", "(I)V", "d", "od", "setSponsor", "e", "Ljava/lang/Boolean;", "an", "()Ljava/lang/Boolean;", "setOutsidePark", "(Ljava/lang/Boolean;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Area extends AbstractC1490c0 implements InterfaceC1607t1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("weight")
    private int weight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("sponsor")
    private String sponsor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("isOutsidePark")
    private Boolean isOutsidePark;

    /* JADX WARN: Multi-variable type inference failed */
    public Area() {
        this(0L, null, 0, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Ff, reason: from getter */
    public Boolean getIsOutsidePark() {
        return this.isOutsidePark;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public String getSponsor() {
        return this.sponsor;
    }

    public void X(String str) {
        this.sponsor = str;
    }

    public int Zm() {
        return getWeight();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public Boolean an() {
        return getIsOutsidePark();
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void d(long j) {
        this.id = j;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public int getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Area)) {
            return false;
        }
        Area area = (Area) other;
        return getId() == area.getId() && t.a(getName(), area.getName()) && Zm() == area.Zm() && t.a(od(), area.od()) && t.a(an(), area.an());
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + Integer.hashCode(Zm())) * 31) + (od() == null ? 0 : od().hashCode())) * 31) + (an() != null ? an().hashCode() : 0);
    }

    public String od() {
        return getSponsor();
    }

    public void s1(int i) {
        this.weight = i;
    }

    public String toString() {
        return "Area(id=" + getId() + ", name=" + getName() + ", weight=" + Zm() + ", sponsor=" + od() + ", isOutsidePark=" + an() + ")";
    }

    public void zf(Boolean bool) {
        this.isOutsidePark = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Area(long j, String str, int i, String str2, Boolean bool, int i2, k kVar) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : bool);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Area(long j, String str, int i, String str2, Boolean bool) {
        t.f(str, "name");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        b(str);
        s1(i);
        X(str2);
        zf(bool);
    }
}
