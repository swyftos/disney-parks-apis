package p042o9;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: MainScreenDisplayMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0000H&¢\u0006\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lo9/N1;", "", "<init>", "(Ljava/lang/String;I)V", "", "g", "()Z", "next", "b", "(Lo9/N1;)Z", "a", "c", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public enum N1 {
    MAP { // from class: o9.N1.d
        @Override // p042o9.N1
        public boolean b(N1 next) {
            C1346t.f(next, "next");
            return true;
        }

        @Override // p042o9.N1
        public boolean g() {
            return true;
        }
    },
    FULL_MAP { // from class: o9.N1.b
        @Override // p042o9.N1
        public boolean b(N1 next) {
            C1346t.f(next, "next");
            return true;
        }

        @Override // p042o9.N1
        public boolean g() {
            return true;
        }
    },
    CARD { // from class: o9.N1.a
        @Override // p042o9.N1
        public boolean b(N1 next) {
            C1346t.f(next, "next");
            return next == N1.MAP || next == N1.LIST;
        }

        @Override // p042o9.N1
        public boolean g() {
            return true;
        }
    },
    LIST { // from class: o9.N1.c
        @Override // p042o9.N1
        public boolean b(N1 next) {
            C1346t.f(next, "next");
            return next == N1.MAP;
        }

        @Override // p042o9.N1
        public boolean g() {
            return false;
        }
    };

    private static final /* synthetic */ Ea.a f = Ea.b.a(a());

    /* synthetic */ N1(C1338k c1338k) {
        this();
    }

    public abstract boolean b(N1 next);

    public abstract boolean g();
}
