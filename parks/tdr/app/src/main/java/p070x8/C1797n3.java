package p070x8;

import A8.V;
import D8.PortalFirebaseMessagingScreen;
import Ka.a;
import U7.l;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;

/* JADX INFO: renamed from: x8.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PortalFirebaseMessagingActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lx8/n3;", "", "LU7/l;", "fastPassLogic", "<init>", "(LU7/l;)V", "Lkotlin/Function0;", "Lw8/h;", "LD8/I;", "b", "()LKa/a;", "a", "LU7/l;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1797n3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l fastPassLogic;

    public C1797n3(l fastPassLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        this.fastPassLogic = fastPassLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h c(C1797n3 c1797n3) {
        c1797n3.fastPassLogic.O(c1797n3.fastPassLogic.z());
        return new h(new PortalFirebaseMessagingScreen(null, null, 3, null), V.SYNC_ENTITLEMENTS);
    }

    public final a<h<PortalFirebaseMessagingScreen>> b() {
        return new a() { // from class: x8.m3
            @Override // Ka.a
            public final Object invoke() {
                return C1797n3.c(this.a);
            }
        };
    }
}
