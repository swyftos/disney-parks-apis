package p171n;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.AbstractC2272a;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.x;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p146l0.h;
import p183o.q;
import p300x.InterfaceC5674w;
import p300x.u0;

/* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class E0 implements InterfaceC5674w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, G1> f48090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC4570d f48091b;

    /* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
    class a implements InterfaceC4570d {
        a() {
        }

        @Override // p171n.InterfaceC4570d
        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // p171n.InterfaceC4570d
        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    public E0(Context context, Object obj, Set<String> set) throws CameraUnavailableException {
        this(context, new a(), obj, set);
    }

    private void c(Context context, q qVar, Set<String> set) throws CameraUnavailableException {
        h.g(context);
        for (String str : set) {
            this.f48090a.put(str, new G1(context, str, qVar, this.f48091b));
        }
    }

    @Override // p300x.InterfaceC5674w
    public Pair<Map<D<?>, x>, Map<AbstractC2272a, x>> a(int i10, String str, List<AbstractC2272a> list, Map<D<?>, List<Size>> map, boolean z10, boolean z11) {
        h.b(!map.isEmpty(), "No new use cases to be bound.");
        G1 g10 = this.f48090a.get(str);
        if (g10 != null) {
            return g10.A(i10, list, map, z10, z11);
        }
        throw new IllegalArgumentException("No such camera id in supported combination list: " + str);
    }

    @Override // p300x.InterfaceC5674w
    public u0 b(int i10, String str, int i11, Size size) {
        G1 g10 = this.f48090a.get(str);
        if (g10 != null) {
            return g10.M(i10, i11, size);
        }
        return null;
    }

    E0(Context context, InterfaceC4570d interfaceC4570d, Object obj, Set<String> set) throws CameraUnavailableException {
        this.f48090a = new HashMap();
        h.g(interfaceC4570d);
        this.f48091b = interfaceC4570d;
        c(context, obj instanceof q ? (q) obj : q.a(context), set);
    }
}
