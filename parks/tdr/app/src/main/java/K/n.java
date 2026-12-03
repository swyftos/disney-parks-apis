package K;

import androidx.camera.core.impl.CameraControlInternal;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p108w.InterfaceC1414j;

/* JADX INFO: compiled from: VirtualCameraControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class n extends androidx.camera.core.impl.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f1531c;

    n(CameraControlInternal cameraControlInternal, e.a aVar) {
        super(cameraControlInternal);
        this.f1531c = aVar;
    }

    private int n(androidx.camera.core.impl.i iVar) {
        Integer num = (Integer) iVar.g().g(androidx.camera.core.impl.i.f7470j, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    private int o(androidx.camera.core.impl.i iVar) {
        Integer num = (Integer) iVar.g().g(androidx.camera.core.impl.i.f7469i, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    @Override // androidx.camera.core.impl.m, androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<List<Void>> b(final List<androidx.camera.core.impl.i> list, int i5, int i6) {
        p062m0.h.b(list.size() == 1, "Only support one capture config.");
        final com.google.common.util.concurrent.f<InterfaceC1414j> fVarI = i(i5, i6);
        return A.n.k(Collections.singletonList(A.d.a(fVarI).f(new A.a() { // from class: K.k
            @Override // A.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return ((InterfaceC1414j) fVarI.get()).a();
            }
        }, p122z.a.a()).f(new A.a() { // from class: K.l
            @Override // A.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                n nVar = this.f1528a;
                List list2 = list;
                return nVar.f1531c.a(nVar.n((androidx.camera.core.impl.i) list2.get(0)), nVar.o((androidx.camera.core.impl.i) list2.get(0)));
            }
        }, p122z.a.a()).f(new A.a() { // from class: K.m
            @Override // A.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return ((InterfaceC1414j) fVarI.get()).b();
            }
        }, p122z.a.a())));
    }
}
