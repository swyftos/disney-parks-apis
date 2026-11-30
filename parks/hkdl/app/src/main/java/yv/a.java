package yv;

import a30.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lyv/a;", "Ly10/a;", "Lo80/b;", "mapFeatureToggle", "La30/d;", "genericMapPrivacyPermissionHandler", "<init>", "(Lo80/b;La30/d;)V", "", "isEnabled", "", "a", "(Z)V", "Lo80/b;", "La30/d;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements y10.a {
    private d genericMapPrivacyPermissionHandler;
    private o80.b mapFeatureToggle;

    public a(o80.b bVar, d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(dVar, "genericMapPrivacyPermissionHandler");
        this.mapFeatureToggle = bVar;
        this.genericMapPrivacyPermissionHandler = dVar;
    }

    public void a(boolean isEnabled) {
        this.mapFeatureToggle.b(isEnabled);
        this.genericMapPrivacyPermissionHandler.a(isEnabled);
    }
}
