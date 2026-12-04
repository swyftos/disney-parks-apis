package androidx.camera.camera2;

import android.content.Context;
import androidx.camera.camera2.Camera2Config;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.E;
import java.util.Set;
import p066n.C1277v;
import p066n.E0;
import p066n.J0;
import p098u.C1395p;
import p098u.C1400v;
import p112x.F;
import p112x.InterfaceC1461w;
import p112x.InterfaceC1462x;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class Camera2Config {

    public static final class DefaultProvider implements C1400v.b {
        @Override // p098u.C1400v.b
        public C1400v getCameraXConfig() {
            return Camera2Config.c();
        }
    }

    public static /* synthetic */ E a(Context context) {
        return new J0(context);
    }

    public static /* synthetic */ InterfaceC1461w b(Context context, Object obj, Set set) throws InitializationException {
        try {
            return new E0(context, obj, set);
        } catch (CameraUnavailableException e5) {
            throw new InitializationException(e5);
        }
    }

    public static C1400v c() {
        InterfaceC1462x.a aVar = new InterfaceC1462x.a() { // from class: l.a
            @Override // p112x.InterfaceC1462x.a
            public final InterfaceC1462x a(Context context, F f5, C1395p c1395p, long j5) {
                return new C1277v(context, f5, c1395p, j5);
            }
        };
        InterfaceC1461w.a aVar2 = new InterfaceC1461w.a() { // from class: l.b
            @Override // p112x.InterfaceC1461w.a
            public final InterfaceC1461w a(Context context, Object obj, Set set) {
                return Camera2Config.b(context, obj, set);
            }
        };
        return new C1400v.a().c(aVar).d(aVar2).g(new E.c() { // from class: l.c
            @Override // androidx.camera.core.impl.E.c
            public final E a(Context context) {
                return Camera2Config.a(context);
            }
        }).a();
    }
}
