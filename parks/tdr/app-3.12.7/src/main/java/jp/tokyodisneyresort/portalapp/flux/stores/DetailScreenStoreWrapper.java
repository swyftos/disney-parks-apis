package jp.tokyodisneyresort.portalapp.flux.stores;

import C8.C0747f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: DetailScreenStoreWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0005¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/DetailScreenStoreWrapper;", "", "LC8/f;", "store", "<init>", "(LC8/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LC8/f;", "()LC8/f;", "setStore", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DetailScreenStoreWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private C0747f store;

    /* JADX WARN: Multi-variable type inference failed */
    public DetailScreenStoreWrapper() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C0747f getStore() {
        return this.store;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DetailScreenStoreWrapper) && C4448t.a(this.store, ((DetailScreenStoreWrapper) other).store);
    }

    public int hashCode() {
        return this.store.hashCode();
    }

    public String toString() {
        return "DetailScreenStoreWrapper(store=" + this.store + ")";
    }

    public DetailScreenStoreWrapper(C0747f store) {
        C4448t.f(store, "store");
        this.store = store;
    }

    public /* synthetic */ DetailScreenStoreWrapper(C0747f c0747f, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new C0747f() : c0747f);
    }
}
