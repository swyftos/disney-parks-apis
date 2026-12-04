package p066n;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.AbstractC0799a;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.x;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p062m0.h;
import p070o.q;
import p112x.InterfaceC1461w;
import p112x.u0;

/* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class E0 implements InterfaceC1461w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, G1> f18342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1224d f18343b;

    /* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
    class a implements InterfaceC1224d {
        a() {
        }

        @Override // p066n.InterfaceC1224d
        public CamcorderProfile a(int i5, int i6) {
            return CamcorderProfile.get(i5, i6);
        }

        @Override // p066n.InterfaceC1224d
        public boolean b(int i5, int i6) {
            return CamcorderProfile.hasProfile(i5, i6);
        }
    }

    public E0(Context context, Object obj, Set<String> set) throws CameraUnavailableException {
        this(context, new a(), obj, set);
    }

    private void c(Context context, q qVar, Set<String> set) throws CameraUnavailableException {
        h.g(context);
        for (String str : set) {
            this.f18342a.put(str, new G1(context, str, qVar, this.f18343b));
        }
    }

    @Override // p112x.InterfaceC1461w
    public Pair<Map<D<?>, x>, Map<AbstractC0799a, x>> a(int i5, String str, List<AbstractC0799a> list, Map<D<?>, List<Size>> map, boolean z4, boolean z5) {
        h.b(!map.isEmpty(), "No new use cases to be bound.");
        G1 g5 = this.f18342a.get(str);
        if (g5 != null) {
            return g5.A(i5, list, map, z4, z5);
        }
        throw new IllegalArgumentException("No such camera id in supported combination list: " + str);
    }

    @Override // p112x.InterfaceC1461w
    public u0 b(int i5, String str, int i6, Size size) {
        G1 g5 = this.f18342a.get(str);
        if (g5 != null) {
            return g5.M(i5, i6, size);
        }
        return null;
    }

    E0(Context context, InterfaceC1224d interfaceC1224d, Object obj, Set<String> set) throws CameraUnavailableException {
        this.f18342a = new HashMap();
        h.g(interfaceC1224d);
        this.f18343b = interfaceC1224d;
        c(context, obj instanceof q ? (q) obj : q.a(context), set);
    }
}
