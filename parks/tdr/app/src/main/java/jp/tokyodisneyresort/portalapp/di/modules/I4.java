package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.PhotoActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/I4;", "", "<init>", "()V", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lw8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/photo/PhotoActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/photo/PhotoActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "photoLogic", "LN7/a;", "creditLogic", "Lt8/f;", "userInformationLogic", "Lf8/l;", "photoDownloadLogic", "Lf8/j;", "photoBillingLogic", "LM7/b;", "clientGeneralLogLogic", "Lx8/h3;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;LN7/a;Lt8/f;Lf8/l;Lf8/j;LM7/b;)Lx8/h3;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I4 {
    public final x8.h3 a(OnlinePhotoLogic photoLogic, N7.a creditLogic, t8.f userInformationLogic, f8.l photoDownloadLogic, f8.j photoBillingLogic, M7.b clientGeneralLogLogic) {
        kotlin.jvm.internal.t.f(photoLogic, "photoLogic");
        kotlin.jvm.internal.t.f(creditLogic, "creditLogic");
        kotlin.jvm.internal.t.f(userInformationLogic, "userInformationLogic");
        kotlin.jvm.internal.t.f(photoDownloadLogic, "photoDownloadLogic");
        kotlin.jvm.internal.t.f(photoBillingLogic, "photoBillingLogic");
        kotlin.jvm.internal.t.f(clientGeneralLogLogic, "clientGeneralLogLogic");
        return new x8.h3(photoLogic, creditLogic, userInformationLogic, photoDownloadLogic, photoBillingLogic, clientGeneralLogLogic);
    }

    public final PhotoScreenStore b(PhotoActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(activity, "activity");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(activity, viewModelFactory).a(PhotoScreenStore.class);
    }

    public final androidx.lifecycle.I c(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new PhotoScreenStore(dispatcher);
    }
}
