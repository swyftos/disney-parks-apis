package androidx.camera.camera2;

import android.content.Context;
import androidx.camera.camera2.Camera2Config;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.E;
import java.util.Set;
import p171n.C4623v;
import p171n.E0;
import p171n.J0;
import p261u.C5144p;
import p261u.C5149v;
import p300x.F;
import p300x.InterfaceC5674w;
import p300x.InterfaceC5675x;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class Camera2Config {

    public static final class DefaultProvider implements C5149v.b {
        @Override // p261u.C5149v.b
        public C5149v getCameraXConfig() {
            return Camera2Config.c();
        }
    }

    public static /* synthetic */ E a(Context context) {
        return new J0(context);
    }

    public static /* synthetic */ InterfaceC5674w b(Context context, Object obj, Set set) throws InitializationException {
        try {
            return new E0(context, obj, set);
        } catch (CameraUnavailableException e10) {
            throw new InitializationException(e10);
        }
    }

    public static C5149v c() {
        InterfaceC5675x.a aVar = new InterfaceC5675x.a() { // from class: l.a
            @Override // p300x.InterfaceC5675x.a
            public final InterfaceC5675x a(Context context, F f10, C5144p c5144p, long j10) {
                return new C4623v(context, f10, c5144p, j10);
            }
        };
        InterfaceC5674w.a aVar2 = new InterfaceC5674w.a() { // from class: l.b
            @Override // p300x.InterfaceC5674w.a
            public final InterfaceC5674w a(Context context, Object obj, Set set) {
                return Camera2Config.b(context, obj, set);
            }
        };
        return new C5149v.a().c(aVar).d(aVar2).g(new E.c() { // from class: l.c
            @Override // androidx.camera.core.impl.E.c
            public final E a(Context context) {
                return Camera2Config.a(context);
            }
        }).a();
    }
}
