package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTimeSelectFragment;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StandbyPassTimeSelectScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/t7;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/StandbyPassTimeSelectFragment;", "fragment", "LD8/b;", "factory", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/StandbyPassTimeSelectFragment;LD8/b;)Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenStore;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3842t7 {
    public final ContentTimeSelectScreenStore a(StandbyPassTimeSelectFragment fragment, D8.b factory) {
        C4448t.f(fragment, "fragment");
        C4448t.f(factory, "factory");
        return (ContentTimeSelectScreenStore) new androidx.p013lifecycle.K(fragment, factory).a(ContentTimeSelectScreenStore.class);
    }
}
