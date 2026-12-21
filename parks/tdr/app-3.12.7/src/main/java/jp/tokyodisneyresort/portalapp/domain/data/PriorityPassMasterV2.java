package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3605w3;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PriorityPassMasterV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0096\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterV2;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "categories", "", "priorityPassEnabled", "<init>", "(Lio/realm/W;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setCategories", "(Lio/realm/W;)V", "b", "Z", "Gn", "()Z", "setPriorityPassEnabled", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PriorityPassMasterV2 extends AbstractC3465c0 implements InterfaceC3605w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("categories")
    private W<PriorityPassMasterByCategory> categories;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("priorityPassEnabled")
    private boolean priorityPassEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassMasterV2() {
        this(null, false, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public W<PriorityPassMasterByCategory> Fn() {
        return getCategories();
    }

    public boolean Gn() {
        return getPriorityPassEnabled();
    }

    public void L1(W w10) {
        this.categories = w10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassMasterV2)) {
            return false;
        }
        PriorityPassMasterV2 priorityPassMasterV2 = (PriorityPassMasterV2) other;
        return C4448t.a(Fn(), priorityPassMasterV2.Fn()) && Gn() == priorityPassMasterV2.Gn();
    }

    public int hashCode() {
        return (Fn().hashCode() * 31) + Boolean.hashCode(Gn());
    }

    public String toString() {
        return "PriorityPassMasterV2(categories=" + Fn() + ", priorityPassEnabled=" + Gn() + ")";
    }

    /* JADX INFO: renamed from: va, reason: from getter */
    public boolean getPriorityPassEnabled() {
        return this.priorityPassEnabled;
    }

    public void y7(boolean z10) {
        this.priorityPassEnabled = z10;
    }

    /* JADX INFO: renamed from: z1, reason: from getter */
    public W getCategories() {
        return this.categories;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PriorityPassMasterV2(W w10, boolean z10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? false : z10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassMasterV2(W<PriorityPassMasterByCategory> categories, boolean z10) {
        C4448t.f(categories, "categories");
        if (this instanceof o) {
            ((o) this).jj();
        }
        L1(categories);
        y7(z10);
    }
}
