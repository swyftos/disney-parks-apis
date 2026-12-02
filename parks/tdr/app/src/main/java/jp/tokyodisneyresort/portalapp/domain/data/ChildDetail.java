package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.F1;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: ChildDetail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0096\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ChildDetail;", "Lio/realm/c0;", "", "order", "", "name", "age", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "an", "setOrder", "(I)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Zm", "setAge", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ChildDetail extends AbstractC1490c0 implements F1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("order")
    private int order;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("age")
    private String age;

    /* JADX WARN: Multi-variable type inference failed */
    public ChildDetail() {
        this(0, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Bf(String str) {
        this.age = str;
    }

    /* JADX INFO: renamed from: Z9, reason: from getter */
    public int getOrder() {
        return this.order;
    }

    public String Zm() {
        return getAge();
    }

    public int an() {
        return getOrder();
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildDetail)) {
            return false;
        }
        ChildDetail childDetail = (ChildDetail) other;
        return an() == childDetail.an() && t.a(getName(), childDetail.getName()) && t.a(Zm(), childDetail.Zm());
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((Integer.hashCode(an()) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (Zm() != null ? Zm().hashCode() : 0);
    }

    public void k7(int i) {
        this.order = i;
    }

    public String toString() {
        return "ChildDetail(order=" + an() + ", name=" + getName() + ", age=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: ub, reason: from getter */
    public String getAge() {
        return this.age;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ChildDetail(int i, String str, String str2, int i2, k kVar) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChildDetail(int i, String str, String str2) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        k7(i);
        b(str);
        Bf(str2);
    }
}
