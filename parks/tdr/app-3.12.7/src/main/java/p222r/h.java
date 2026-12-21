package p222r;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p171n.H1;
import p300x.k0;

/* JADX INFO: compiled from: ForceCloseCaptureSession.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CaptureSessionOnClosedNotCalledQuirk f50912a;

    /* JADX INFO: compiled from: ForceCloseCaptureSession.java */
    @FunctionalInterface
    public interface a {
        void a(H1 h10);
    }

    public h(k0 k0Var) {
        this.f50912a = (CaptureSessionOnClosedNotCalledQuirk) k0Var.b(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    private void a(Set<H1> set) {
        for (H1 h10 : set) {
            h10.m().q(h10);
        }
    }

    private void b(Set<H1> set) {
        for (H1 h10 : set) {
            h10.m().r(h10);
        }
    }

    public void c(H1 h10, List<H1> list, List<H1> list2, a aVar) {
        H1 next;
        H1 next2;
        if (d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<H1> it = list.iterator();
            while (it.hasNext() && (next2 = it.next()) != h10) {
                linkedHashSet.add(next2);
            }
            b(linkedHashSet);
        }
        aVar.a(h10);
        if (d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<H1> it2 = list2.iterator();
            while (it2.hasNext() && (next = it2.next()) != h10) {
                linkedHashSet2.add(next);
            }
            a(linkedHashSet2);
        }
    }

    public boolean d() {
        return this.f50912a != null;
    }
}
