package jp.tokyodisneyresort.portalapp.flux.stores;

import C8.C0755n;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: FastPassNonStandardDetailScreenStoreWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;", "", "LC8/n;", "store", "<init>", "(LC8/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LC8/n;", "()LC8/n;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FastPassNonStandardDetailScreenStoreWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final C0755n store;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardDetailScreenStoreWrapper() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C0755n getStore() {
        return this.store;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FastPassNonStandardDetailScreenStoreWrapper) && C4448t.a(this.store, ((FastPassNonStandardDetailScreenStoreWrapper) other).store);
    }

    public int hashCode() {
        return this.store.hashCode();
    }

    public String toString() {
        return "FastPassNonStandardDetailScreenStoreWrapper(store=" + this.store + ")";
    }

    public FastPassNonStandardDetailScreenStoreWrapper(C0755n store) {
        C4448t.f(store, "store");
        this.store = store;
    }

    public /* synthetic */ FastPassNonStandardDetailScreenStoreWrapper(C0755n c0755n, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new C0755n() : c0755n);
    }
}
