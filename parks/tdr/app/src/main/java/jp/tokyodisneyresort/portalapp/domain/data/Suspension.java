package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1573m4;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: Suspension.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010$R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010$R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010$R\"\u0010\n\u001a\u00020\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010@\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006A"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;", "Lio/realm/c0;", "", "id", "", "name", "nameKana", "parkTypeValue", "area", "Ljava/util/Date;", "startDate", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/SuspensionAnnotaion;", "annotations", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Zg", "setNameKana", "d", "bn", "setParkTypeValue", "e", "an", "setArea", "f", "Ljava/util/Date;", "cn", "()Ljava/util/Date;", "setStartDate", "(Ljava/util/Date;)V", "g", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setAnnotations", "(Lio/realm/W;)V", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Suspension extends AbstractC1490c0 implements InterfaceC1573m4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("nameKana")
    private String nameKana;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("area")
    private String area;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("startDate")
    private Date startDate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("annotations")
    private W<SuspensionAnnotaion> annotations;

    /* JADX WARN: Multi-variable type inference failed */
    public Suspension() {
        this(0L, null, null, null, null, null, null, 127, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public N K6() {
        for (N n : N.values()) {
            if (t.a(n.getValue(), bn())) {
                return n;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public String getArea() {
        return this.area;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public String getNameKana() {
        return this.nameKana;
    }

    public void R(String str) {
        this.nameKana = str;
    }

    /* JADX INFO: renamed from: Z3, reason: from getter */
    public W getAnnotations() {
        return this.annotations;
    }

    public String Zg() {
        return getNameKana();
    }

    public W<SuspensionAnnotaion> Zm() {
        return getAnnotations();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public void aj(Date date) {
        this.startDate = date;
    }

    public String an() {
        return getArea();
    }

    public void b(String str) {
        this.name = str;
    }

    public String bn() {
        return getParkTypeValue();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public Date cn() {
        return getStartDate();
    }

    public void d(long j) {
        this.id = j;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Suspension)) {
            return false;
        }
        Suspension suspension = (Suspension) other;
        return getId() == suspension.getId() && t.a(getName(), suspension.getName()) && t.a(Zg(), suspension.Zg()) && t.a(bn(), suspension.bn()) && t.a(an(), suspension.an()) && t.a(cn(), suspension.cn()) && t.a(Zm(), suspension.Zm());
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public void h3(W w) {
        this.annotations = w;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + Zg().hashCode()) * 31) + bn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + cn().hashCode()) * 31) + Zm().hashCode();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public String toString() {
        return "Suspension(id=" + getId() + ", name=" + getName() + ", nameKana=" + Zg() + ", parkTypeValue=" + bn() + ", area=" + an() + ", startDate=" + cn() + ", annotations=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: zg, reason: from getter */
    public Date getStartDate() {
        return this.startDate;
    }

    public void zi(String str) {
        this.area = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Suspension(long j, String str, String str2, String str3, String str4, Date date, W w, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) == 0 ? str2 : "", (i & 8) != 0 ? "TDL" : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? new Date() : date, (i & 64) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Suspension(long j, String str, String str2, String str3, String str4, Date date, W<SuspensionAnnotaion> w) {
        t.f(str, "name");
        t.f(str2, "nameKana");
        t.f(str3, "parkTypeValue");
        t.f(date, "startDate");
        t.f(w, "annotations");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        b(str);
        R(str2);
        l(str3);
        zi(str4);
        aj(date);
        h3(w);
    }
}
