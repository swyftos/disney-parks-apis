package com.google.android.gms.maps;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import com.google.android.gms.maps.model.C1312f;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.o;
import com.google.android.gms.maps.model.p;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c {
    private final IGoogleMapDelegate a;
    private final HashMap b = new HashMap();
    private j c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface b {
        View b(C1312f c1312f);

        View e(C1312f c1312f);
    }

    /* JADX INFO: renamed from: com.google.android.gms.maps.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface InterfaceC0056c {
        void b();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface d {
        void a(C1312f c1312f);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface e {
        void h(C1312f c1312f);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface f {
        void b(LatLng latLng);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface g {
        boolean f(C1312f c1312f);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
    public interface h {
        void c(C1312f c1312f);

        void d(C1312f c1312f);

        void g(C1312f c1312f);
    }

    public c(IGoogleMapDelegate iGoogleMapDelegate) {
        this.a = (IGoogleMapDelegate) C0819m.l(iGoogleMapDelegate);
    }

    public final C1312f a(com.google.android.gms.maps.model.g gVar) {
        try {
            C0819m.m(gVar, "MarkerOptions must not be null.");
            com.google.android.gms.internal.maps.zzaa zzaaVarJ2 = this.a.j2(gVar);
            if (zzaaVarJ2 != null) {
                return new C1312f(zzaaVarJ2);
            }
            return null;
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final o b(p pVar) {
        try {
            C0819m.m(pVar, "TileOverlayOptions must not be null.");
            com.google.android.gms.internal.maps.zzaj zzajVarN4 = this.a.n4(pVar);
            if (zzajVarN4 != null) {
                return new o(zzajVarN4);
            }
            return null;
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void c(com.google.android.gms.maps.a aVar) {
        try {
            C0819m.m(aVar, "CameraUpdate must not be null.");
            this.a.S1(aVar.a());
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void d(com.google.android.gms.maps.a aVar, a aVar2) {
        try {
            C0819m.m(aVar, "CameraUpdate must not be null.");
            this.a.v2(aVar.a(), aVar2 == null ? null : new zzaa(aVar2));
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final CameraPosition e() {
        try {
            return this.a.J0();
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final com.google.android.gms.maps.h f() {
        try {
            return new com.google.android.gms.maps.h(this.a.getProjection());
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final j g() {
        try {
            if (this.c == null) {
                this.c = new j(this.a.S3());
            }
            return this.c;
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void h(com.google.android.gms.maps.a aVar) {
        try {
            C0819m.m(aVar, "CameraUpdate must not be null.");
            this.a.l3(aVar.a());
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void i(boolean z) {
        try {
            this.a.r2(z);
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final boolean j(boolean z) {
        try {
            return this.a.G2(z);
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void k(b bVar) {
        try {
            if (bVar == null) {
                this.a.E0(null);
            } else {
                this.a.E0(new zzf(this, bVar));
            }
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public void l(LatLngBounds latLngBounds) {
        try {
            this.a.q0(latLngBounds);
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void m(int i) {
        try {
            this.a.j1(i);
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public void n(float f2) {
        try {
            this.a.b1(f2);
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public void o(float f2) {
        try {
            this.a.E3(f2);
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void p(boolean z) {
        try {
            this.a.h4(z);
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void q(InterfaceC0056c interfaceC0056c) {
        try {
            if (interfaceC0056c == null) {
                this.a.k3(null);
            } else {
                this.a.k3(new zzx(this, interfaceC0056c));
            }
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void r(d dVar) {
        try {
            if (dVar == null) {
                this.a.g0(null);
            } else {
                this.a.g0(new zzc(this, dVar));
            }
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void s(e eVar) {
        try {
            if (eVar == null) {
                this.a.u1(null);
            } else {
                this.a.u1(new zzd(this, eVar));
            }
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void t(f fVar) {
        try {
            if (fVar == null) {
                this.a.l1(null);
            } else {
                this.a.l1(new zzy(this, fVar));
            }
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void u(g gVar) {
        try {
            if (gVar == null) {
                this.a.t3(null);
            } else {
                this.a.t3(new zza(this, gVar));
            }
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void v(h hVar) {
        try {
            if (hVar == null) {
                this.a.w2(null);
            } else {
                this.a.w2(new zzb(this, hVar));
            }
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void w(int i, int i2, int i3, int i4) {
        try {
            this.a.Z2(i, i2, i3, i4);
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }
}
