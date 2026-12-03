package p042o9;

import O7.l;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: o9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentSelectListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u001b\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\u0006J\u001b\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lo9/a;", "", "LO7/l;", "facilityCategory", "Lza/G;", "e", "(LO7/l;)V", "g", "k", "a", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface InterfaceC1457a {

    /* JADX INFO: renamed from: o9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentSelectListener.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0172a {
        public static /* synthetic */ void a(InterfaceC1457a interfaceC1457a, l lVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectEntryRequest");
            }
            if ((i & 1) != 0) {
                lVar = null;
            }
            interfaceC1457a.g(lVar);
        }

        public static /* synthetic */ void b(InterfaceC1457a interfaceC1457a, l lVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectMobileOrder");
            }
            if ((i & 1) != 0) {
                lVar = null;
            }
            interfaceC1457a.i(lVar);
        }

        public static /* synthetic */ void c(InterfaceC1457a interfaceC1457a, l lVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPremierAccess");
            }
            if ((i & 1) != 0) {
                lVar = null;
            }
            interfaceC1457a.k(lVar);
        }

        public static /* synthetic */ void d(InterfaceC1457a interfaceC1457a, l lVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPriorityPass");
            }
            if ((i & 1) != 0) {
                lVar = null;
            }
            interfaceC1457a.a(lVar);
        }

        public static /* synthetic */ void e(InterfaceC1457a interfaceC1457a, l lVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectStandbyPass");
            }
            if ((i & 1) != 0) {
                lVar = null;
            }
            interfaceC1457a.e(lVar);
        }
    }

    void a(l facilityCategory);

    void e(l facilityCategory);

    void g(l facilityCategory);

    void i(l facilityCategory);

    void k(l facilityCategory);
}
