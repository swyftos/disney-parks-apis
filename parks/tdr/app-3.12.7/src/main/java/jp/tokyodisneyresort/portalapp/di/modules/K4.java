package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PhotoScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/K4;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/photo/PhotoActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/photo/PhotoActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "photoLogic", "LK7/a;", "creditLogic", "Lt8/f;", "userInformationLogic", "Le8/l;", "photoDownloadLogic", "Le8/j;", "photoBillingLogic", "LJ7/b;", "clientGeneralLogLogic", "Lw8/H3;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;LK7/a;Lt8/f;Le8/l;Le8/j;LJ7/b;)Lw8/H3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class K4 {
    public final p296w8.H3 a(OnlinePhotoLogic photoLogic, K7.a creditLogic, p257t8.f userInformationLogic, p062e8.l photoDownloadLogic, p062e8.j photoBillingLogic, J7.b clientGeneralLogLogic) {
        C4448t.f(photoLogic, "photoLogic");
        C4448t.f(creditLogic, "creditLogic");
        C4448t.f(userInformationLogic, "userInformationLogic");
        C4448t.f(photoDownloadLogic, "photoDownloadLogic");
        C4448t.f(photoBillingLogic, "photoBillingLogic");
        C4448t.f(clientGeneralLogLogic, "clientGeneralLogLogic");
        return new p296w8.H3(photoLogic, creditLogic, userInformationLogic, photoDownloadLogic, photoBillingLogic, clientGeneralLogLogic);
    }

    public final PhotoScreenStore b(PhotoActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (PhotoScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(PhotoScreenStore.class);
    }

    public final androidx.p013lifecycle.I c(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new PhotoScreenStore(dispatcher);
    }
}
