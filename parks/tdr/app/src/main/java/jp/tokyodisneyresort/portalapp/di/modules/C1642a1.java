package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConfirmFragment;
import kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestConfirmScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/a1;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment;", "fragment", "LE8/b;", "factory", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestConfirmFragment;LE8/b;)Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestConfirmScreenStore;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1642a1 {
    public final EntryRequestConfirmScreenStore a(EntryRequestConfirmFragment fragment, E8.b factory) {
        kotlin.jvm.internal.t.f(fragment, "fragment");
        kotlin.jvm.internal.t.f(factory, "factory");
        return new androidx.lifecycle.K(fragment, factory).a(EntryRequestConfirmScreenStore.class);
    }
}
