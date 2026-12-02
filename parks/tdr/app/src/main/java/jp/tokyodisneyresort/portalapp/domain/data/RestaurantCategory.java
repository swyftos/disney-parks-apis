package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.B3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: RestaurantCategory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0096\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantCategory;", "Lio/realm/c0;", "", "id", "", "name", "weight", "", "displayFlavor", "isSnack", "<init>", "(JLjava/lang/String;JZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "N9", "setWeight", "d", "Z", "Zm", "()Z", "setDisplayFlavor", "(Z)V", "e", "an", "setSnack", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RestaurantCategory extends AbstractC1490c0 implements B3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("displayFlavor")
    private boolean displayFlavor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("isSnack")
    private boolean isSnack;

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantCategory() {
        this(0L, null, 0L, false, false, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void E9(boolean z) {
        this.displayFlavor = z;
    }

    /* JADX INFO: renamed from: I9, reason: from getter */
    public boolean getDisplayFlavor() {
        return this.displayFlavor;
    }

    public long N9() {
        return getWeight();
    }

    /* JADX INFO: renamed from: O7, reason: from getter */
    public boolean getIsSnack() {
        return this.isSnack;
    }

    public boolean Zm() {
        return getDisplayFlavor();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public boolean an() {
        return getIsSnack();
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
        if (!(other instanceof RestaurantCategory)) {
            return false;
        }
        RestaurantCategory restaurantCategory = (RestaurantCategory) other;
        return getId() == restaurantCategory.getId() && t.a(getName(), restaurantCategory.getName()) && N9() == restaurantCategory.N9() && Zm() == restaurantCategory.Zm() && an() == restaurantCategory.an();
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
        return (((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + Long.hashCode(N9())) * 31) + Boolean.hashCode(Zm())) * 31) + Boolean.hashCode(an());
    }

    public void sm(boolean z) {
        this.isSnack = z;
    }

    public String toString() {
        return "RestaurantCategory(id=" + getId() + ", name=" + getName() + ", weight=" + N9() + ", displayFlavor=" + Zm() + ", isSnack=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RestaurantCategory(long j, String str, long j2, boolean z, boolean z2, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? 0L : j2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantCategory(long j, String str, long j2, boolean z, boolean z2) {
        t.f(str, "name");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        b(str);
        h(j2);
        E9(z);
        sm(z2);
    }
}
