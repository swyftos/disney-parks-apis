package p282v7;

import B8.j;
import C8.LoadingScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.LoadingScreenStoreWrapper;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p283v8.l;
import p283v8.r;

/* JADX INFO: compiled from: LoadingScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lv7/a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;", "b", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;", "wrapper", "Lv8/r;", "LC8/s;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;)Lv8/r;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public final r<LoadingScreen> a(LoadingScreenStoreWrapper wrapper) {
        C4448t.f(wrapper, "wrapper");
        return new r<>(new j(), wrapper.getStore(), new l());
    }

    public final LoadingScreenStoreWrapper b() {
        return new LoadingScreenStoreWrapper(null, 1, null);
    }
}
