package p042o9;

import Ua.s;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;

/* JADX INFO: compiled from: TimeTakenMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\u0005j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lo9/Z1;", "", "<init>", "(Ljava/lang/String;I)V", "", "b", "()Z", "isShow", "a", "c", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public enum Z1 {
    ITG { // from class: o9.Z1.b
        @Override // p042o9.Z1
        public boolean b() {
            return s.T("prd", "itg", false, 2, null) || s.T("prd", "stg", false, 2, null) || s.T("prd", "dev", false, 2, null);
        }
    },
    STG { // from class: o9.Z1.d
        @Override // p042o9.Z1
        public boolean b() {
            return s.T("prd", "stg", false, 2, null) || s.T("prd", "dev", false, 2, null);
        }
    },
    DEV { // from class: o9.Z1.a
        @Override // p042o9.Z1
        public boolean b() {
            return s.T("prd", "dev", false, 2, null);
        }
    },
    NON { // from class: o9.Z1.c
        @Override // p042o9.Z1
        public boolean b() {
            return false;
        }
    };

    private static final /* synthetic */ Ea.a f = Ea.b.a(a());

    /* synthetic */ Z1(C1338k c1338k) {
        this();
    }

    public abstract boolean b();
}
