package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.G1;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: ChildDetail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0096\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ChildDetail;", "Lio/realm/c0;", "", "order", "", "name", "age", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "Gn", "setOrder", "(I)V", "b", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "c", "Fn", "setAge", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ChildDetail extends AbstractC3465c0 implements G1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("order")
    private int order;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("age")
    private String age;

    /* JADX WARN: Multi-variable type inference failed */
    public ChildDetail() {
        this(0, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Eb, reason: from getter */
    public String getAge() {
        return this.age;
    }

    public String Fn() {
        return getAge();
    }

    public int Gn() {
        return getOrder();
    }

    public void Sf(String str) {
        this.age = str;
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
        return Gn() == childDetail.Gn() && C4448t.a(getName(), childDetail.getName()) && C4448t.a(Fn(), childDetail.Fn());
    }

    /* JADX INFO: renamed from: ga, reason: from getter */
    public int getOrder() {
        return this.order;
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((Integer.hashCode(Gn()) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (Fn() != null ? Fn().hashCode() : 0);
    }

    public void l7(int i10) {
        this.order = i10;
    }

    public String toString() {
        return "ChildDetail(order=" + Gn() + ", name=" + getName() + ", age=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ChildDetail(int i10, String str, String str2, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChildDetail(int i10, String str, String str2) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        l7(i10);
        b(str);
        Sf(str2);
    }
}
