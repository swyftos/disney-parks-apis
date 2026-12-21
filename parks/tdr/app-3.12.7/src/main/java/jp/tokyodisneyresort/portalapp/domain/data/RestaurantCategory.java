package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.F3;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: RestaurantCategory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0096\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantCategory;", "Lio/realm/c0;", "", "id", "", "name", "weight", "", "displayFlavor", "isSnack", "<init>", "(JLjava/lang/String;JZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "U9", "setWeight", "d", "Z", "Fn", "()Z", "setDisplayFlavor", "(Z)V", "e", "Gn", "setSnack", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RestaurantCategory extends AbstractC3465c0 implements F3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("displayFlavor")
    private boolean displayFlavor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("isSnack")
    private boolean isSnack;

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantCategory() {
        this(0L, null, 0L, false, false, 31, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public boolean Fn() {
        return getDisplayFlavor();
    }

    public boolean Gn() {
        return getIsSnack();
    }

    public void L9(boolean z10) {
        this.displayFlavor = z10;
    }

    /* JADX INFO: renamed from: P9, reason: from getter */
    public boolean getDisplayFlavor() {
        return this.displayFlavor;
    }

    /* JADX INFO: renamed from: R7, reason: from getter */
    public boolean getIsSnack() {
        return this.isSnack;
    }

    public long U9() {
        return getWeight();
    }

    public void Wm(boolean z10) {
        this.isSnack = z10;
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
        if (!(other instanceof RestaurantCategory)) {
            return false;
        }
        RestaurantCategory restaurantCategory = (RestaurantCategory) other;
        return getId() == restaurantCategory.getId() && C4448t.a(getName(), restaurantCategory.getName()) && U9() == restaurantCategory.U9() && Fn() == restaurantCategory.Fn() && Gn() == restaurantCategory.Gn();
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((Long.hashCode(getId()) * 31) + getName().hashCode()) * 31) + Long.hashCode(U9())) * 31) + Boolean.hashCode(Fn())) * 31) + Boolean.hashCode(Gn());
    }

    public void j(long j10) {
        this.weight = j10;
    }

    public String toString() {
        return "RestaurantCategory(id=" + getId() + ", name=" + getName() + ", weight=" + U9() + ", displayFlavor=" + Fn() + ", isSnack=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RestaurantCategory(long j10, String str, long j11, boolean z10, boolean z11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? 0L : j11, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantCategory(long j10, String name, long j11, boolean z10, boolean z11) {
        C4448t.f(name, "name");
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        b(name);
        j(j11);
        L9(z10);
        Wm(z11);
    }
}
