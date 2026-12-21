package com.google.android.gms.maps;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import com.google.android.gms.maps.model.C3101f;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.o;
import com.google.android.gms.maps.model.p;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IGoogleMapDelegate f29357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f29358b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f29359c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface b {
        View b(C3101f c3101f);

        View e(C3101f c3101f);
    }

    /* JADX INFO: renamed from: com.google.android.gms.maps.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface InterfaceC0290c {
        void b();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface d {
        void a(C3101f c3101f);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface e {
        void h(C3101f c3101f);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface f {
        void b(LatLng latLng);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface g {
        boolean f(C3101f c3101f);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface h {
        void c(C3101f c3101f);

        void d(C3101f c3101f);

        void g(C3101f c3101f);
    }

    public c(IGoogleMapDelegate iGoogleMapDelegate) {
        this.f29357a = (IGoogleMapDelegate) C2608m.l(iGoogleMapDelegate);
    }

    public final C3101f a(com.google.android.gms.maps.model.g gVar) {
        try {
            C2608m.m(gVar, "MarkerOptions must not be null.");
            com.google.android.gms.internal.maps.zzaa zzaaVarK2 = this.f29357a.k2(gVar);
            if (zzaaVarK2 != null) {
                return new C3101f(zzaaVarK2);
            }
            return null;
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final o b(p pVar) {
        try {
            C2608m.m(pVar, "TileOverlayOptions must not be null.");
            com.google.android.gms.internal.maps.zzaj zzajVarN4 = this.f29357a.n4(pVar);
            if (zzajVarN4 != null) {
                return new o(zzajVarN4);
            }
            return null;
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void c(com.google.android.gms.maps.a aVar) {
        try {
            C2608m.m(aVar, "CameraUpdate must not be null.");
            this.f29357a.S1(aVar.a());
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void d(com.google.android.gms.maps.a aVar, a aVar2) {
        try {
            C2608m.m(aVar, "CameraUpdate must not be null.");
            this.f29357a.x2(aVar.a(), aVar2 == null ? null : new zzaa(aVar2));
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final CameraPosition e() {
        try {
            return this.f29357a.I0();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final com.google.android.gms.maps.h f() {
        try {
            return new com.google.android.gms.maps.h(this.f29357a.getProjection());
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final j g() {
        try {
            if (this.f29359c == null) {
                this.f29359c = new j(this.f29357a.T3());
            }
            return this.f29359c;
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void h(com.google.android.gms.maps.a aVar) {
        try {
            C2608m.m(aVar, "CameraUpdate must not be null.");
            this.f29357a.k3(aVar.a());
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void i(boolean z10) {
        try {
            this.f29357a.t2(z10);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final boolean j(boolean z10) {
        try {
            return this.f29357a.I2(z10);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void k(b bVar) {
        try {
            if (bVar == null) {
                this.f29357a.E0(null);
            } else {
                this.f29357a.E0(new zzf(this, bVar));
            }
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public void l(LatLngBounds latLngBounds) {
        try {
            this.f29357a.q0(latLngBounds);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void m(int i10) {
        try {
            this.f29357a.i1(i10);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public void n(float f10) {
        try {
            this.f29357a.a1(f10);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public void o(float f10) {
        try {
            this.f29357a.D3(f10);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void p(boolean z10) {
        try {
            this.f29357a.g4(z10);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void q(InterfaceC0290c interfaceC0290c) {
        try {
            if (interfaceC0290c == null) {
                this.f29357a.j3(null);
            } else {
                this.f29357a.j3(new zzx(this, interfaceC0290c));
            }
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void r(d dVar) {
        try {
            if (dVar == null) {
                this.f29357a.h0(null);
            } else {
                this.f29357a.h0(new zzc(this, dVar));
            }
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void s(e eVar) {
        try {
            if (eVar == null) {
                this.f29357a.t1(null);
            } else {
                this.f29357a.t1(new zzd(this, eVar));
            }
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void t(f fVar) {
        try {
            if (fVar == null) {
                this.f29357a.k1(null);
            } else {
                this.f29357a.k1(new zzy(this, fVar));
            }
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void u(g gVar) {
        try {
            if (gVar == null) {
                this.f29357a.s3(null);
            } else {
                this.f29357a.s3(new zza(this, gVar));
            }
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void v(h hVar) {
        try {
            if (hVar == null) {
                this.f29357a.y2(null);
            } else {
                this.f29357a.y2(new zzb(this, hVar));
            }
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final void w(int i10, int i11, int i12, int i13) {
        try {
            this.f29357a.a3(i10, i11, i12, i13);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }
}
