package jp.tokyodisneyresort.portalapp.flux.stores;

import D8.C0312n;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FastPassNonStandardDetailScreenStoreWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/FastPassNonStandardDetailScreenStoreWrapper;", "", "LD8/n;", "store", "<init>", "(LD8/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LD8/n;", "()LD8/n;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class FastPassNonStandardDetailScreenStoreWrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final C0312n store;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardDetailScreenStoreWrapper() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C0312n getStore() {
        return this.store;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FastPassNonStandardDetailScreenStoreWrapper) && C1346t.a(this.store, ((FastPassNonStandardDetailScreenStoreWrapper) other).store);
    }

    public int hashCode() {
        return this.store.hashCode();
    }

    public String toString() {
        return "FastPassNonStandardDetailScreenStoreWrapper(store=" + this.store + ")";
    }

    public FastPassNonStandardDetailScreenStoreWrapper(C0312n store) {
        C1346t.f(store, "store");
        this.store = store;
    }

    public /* synthetic */ FastPassNonStandardDetailScreenStoreWrapper(C0312n c0312n, int i, C1338k c1338k) {
        this((i & 1) != 0 ? new C0312n() : c0312n);
    }
}
