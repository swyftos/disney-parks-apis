package jp.tokyodisneyresort.portalapp.utils;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/OnBackPressedDispatcher;", "", "LifecycleOnBackPressedCallback", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnBackPressedDispatcher {

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/OnBackPressedDispatcher$LifecycleOnBackPressedCallback;", "Landroidx/lifecycle/l;", "Lza/G;", "onStart", "()V", "onStop", "onDestroy", "Landroidx/lifecycle/h;", "a", "Landroidx/lifecycle/h;", "lifecycle", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class LifecycleOnBackPressedCallback implements androidx.lifecycle.l {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final androidx.lifecycle.h lifecycle;

        @androidx.lifecycle.v(androidx.lifecycle.h.a.ON_DESTROY)
        public final void onDestroy() {
            this.lifecycle.c(this);
            OnBackPressedDispatcher.b(null, this);
        }

        @androidx.lifecycle.v(androidx.lifecycle.h.a.ON_START)
        public final void onStart() {
            OnBackPressedDispatcher.a(null, this);
        }

        @androidx.lifecycle.v(androidx.lifecycle.h.a.ON_STOP)
        public final void onStop() {
            OnBackPressedDispatcher.b(null, this);
        }
    }

    public static final /* synthetic */ void a(OnBackPressedDispatcher onBackPressedDispatcher, LifecycleOnBackPressedCallback lifecycleOnBackPressedCallback) {
        throw null;
    }

    public static final /* synthetic */ void b(OnBackPressedDispatcher onBackPressedDispatcher, LifecycleOnBackPressedCallback lifecycleOnBackPressedCallback) {
        throw null;
    }
}
