package p084r;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p066n.H1;
import p112x.k0;

/* JADX INFO: compiled from: ForceCloseCaptureSession.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CaptureSessionOnClosedNotCalledQuirk f19634a;

    /* JADX INFO: compiled from: ForceCloseCaptureSession.java */
    @FunctionalInterface
    public interface a {
        void a(H1 h5);
    }

    public h(k0 k0Var) {
        this.f19634a = (CaptureSessionOnClosedNotCalledQuirk) k0Var.b(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    private void a(Set<H1> set) {
        for (H1 h5 : set) {
            h5.m().q(h5);
        }
    }

    private void b(Set<H1> set) {
        for (H1 h5 : set) {
            h5.m().r(h5);
        }
    }

    public void c(H1 h5, List<H1> list, List<H1> list2, a aVar) {
        H1 next;
        H1 next2;
        if (d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<H1> it = list.iterator();
            while (it.hasNext() && (next2 = it.next()) != h5) {
                linkedHashSet.add(next2);
            }
            b(linkedHashSet);
        }
        aVar.a(h5);
        if (d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<H1> it2 = list2.iterator();
            while (it2.hasNext() && (next = it2.next()) != h5) {
                linkedHashSet2.add(next);
            }
            a(linkedHashSet2);
        }
    }

    public boolean d() {
        return this.f19634a != null;
    }
}
