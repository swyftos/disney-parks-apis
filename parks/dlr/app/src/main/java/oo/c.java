package oo;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import g.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u001aB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Loo/c;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lno/a;", "Lg/f;", "registry", "Lz70/b;", "mapFeatureToggle", "<init>", "(Lg/f;Lz70/b;)V", "Landroidx/lifecycle/e0;", "owner", "", "onCreate", "(Landroidx/lifecycle/e0;)V", "O", "()V", "Lg/f;", "Lz70/b;", "Lg/c;", "", "googleMapsDisabledPermissionFlowLauncher", "Lg/c;", "Lcom/disney/wdpro/facilityui/maps/a$a;", "mapDisplayMode", "Lcom/disney/wdpro/facilityui/maps/a$a;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements DefaultLifecycleObserver, no.a {

    @NotNull
    public static final String GOOGLE_MAPS_DISABLED_LOB_ID = "googleMap";

    @NotNull
    private static final String GOOGLE_MAPS_DISABLED_PERMISSION_FLOW = "googleMapsDisabledPermissionFlow";
    private g.c<String> googleMapsDisabledPermissionFlowLauncher;
    private com.disney.wdpro.facilityui.maps.a.EnumC0015a mapDisplayMode;

    @NotNull
    private final z70.b mapFeatureToggle;

    @NotNull
    private final f registry;

    public c(@NotNull f fVar, @NotNull z70.b bVar) {
        Intrinsics.checkNotNullParameter(fVar, "registry");
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        this.registry = fVar;
        this.mapFeatureToggle = bVar;
    }

    @Override // no.a
    public void O() {
        com.disney.wdpro.facilityui.maps.a.EnumC0015a enumC0015a = this.mapDisplayMode;
        g.c<String> cVar = null;
        if (enumC0015a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDisplayMode");
            enumC0015a = null;
        }
        if (enumC0015a == com.disney.wdpro.facilityui.maps.a.EnumC0015a.FULL_MAP) {
            g.c<String> cVar2 = this.googleMapsDisabledPermissionFlowLauncher;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleMapsDisabledPermissionFlowLauncher");
            } else {
                cVar = cVar2;
            }
            cVar.a(GOOGLE_MAPS_DISABLED_LOB_ID);
        }
    }

    public void onCreate(@NotNull e0 owner) {
        com.disney.wdpro.facilityui.maps.a.EnumC0015a enumC0015aMapDisplayMode;
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.googleMapsDisabledPermissionFlowLauncher = this.registry.n(GOOGLE_MAPS_DISABLED_PERMISSION_FLOW, owner, new b(), new a(this.mapFeatureToggle));
        com.disney.wdpro.facilityui.maps.a aVar = owner instanceof com.disney.wdpro.facilityui.maps.a ? (com.disney.wdpro.facilityui.maps.a) owner : null;
        if (aVar == null || (enumC0015aMapDisplayMode = aVar.mapDisplayMode()) == null) {
            enumC0015aMapDisplayMode = com.disney.wdpro.facilityui.maps.a.EnumC0015a.FULL_MAP;
        }
        this.mapDisplayMode = enumC0015aMapDisplayMode;
    }

    public /* bridge */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public /* bridge */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public /* bridge */ void onResume(@NotNull e0 e0Var) {
        super.onResume(e0Var);
    }

    public /* bridge */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }
}
