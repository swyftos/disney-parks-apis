package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1593q1;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: Accessibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0096\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010\u0019¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Accessibility;", "Lio/realm/c0;", "", "id", "", "accessibilityTypeValue", "name", "weight", "<init>", "(JLjava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "Zm", "setAccessibilityTypeValue", "(Ljava/lang/String;)V", "c", "getName", "setName", "d", "N9", "setWeight", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class Accessibility extends AbstractC1490c0 implements InterfaceC1593q1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("type")
    private String accessibilityTypeValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX WARN: Multi-variable type inference failed */
    public Accessibility() {
        this(0L, null, null, 0L, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public long N9() {
        return getWeight();
    }

    /* JADX INFO: renamed from: Vd, reason: from getter */
    public String getAccessibilityTypeValue() {
        return this.accessibilityTypeValue;
    }

    public String Zm() {
        return getAccessibilityTypeValue();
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
        if (!(other instanceof Accessibility)) {
            return false;
        }
        Accessibility accessibility = (Accessibility) other;
        return getId() == accessibility.getId() && t.a(Zm(), accessibility.Zm()) && t.a(getName(), accessibility.getName()) && N9() == accessibility.N9();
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
        return (((((Long.hashCode(getId()) * 31) + Zm().hashCode()) * 31) + getName().hashCode()) * 31) + Long.hashCode(N9());
    }

    public void lc(String str) {
        this.accessibilityTypeValue = str;
    }

    public String toString() {
        return "Accessibility(id=" + getId() + ", accessibilityTypeValue=" + Zm() + ", name=" + getName() + ", weight=" + N9() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Accessibility(long j, String str, String str2, long j2, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "WHEEL_CHAIR" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? 0L : j2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Accessibility(long j, String str, String str2, long j2) {
        t.f(str, "accessibilityTypeValue");
        t.f(str2, "name");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        lc(str);
        b(str2);
        h(j2);
    }
}
