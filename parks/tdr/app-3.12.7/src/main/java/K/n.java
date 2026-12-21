package K;

import androidx.camera.core.impl.CameraControlInternal;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p287w.InterfaceC5422j;

/* JADX INFO: compiled from: VirtualCameraControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class n extends androidx.camera.core.impl.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f4413c;

    n(CameraControlInternal cameraControlInternal, e.a aVar) {
        super(cameraControlInternal);
        this.f4413c = aVar;
    }

    private int n(androidx.camera.core.impl.i iVar) {
        Integer num = (Integer) iVar.g().g(androidx.camera.core.impl.i.f16822j, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    private int o(androidx.camera.core.impl.i iVar) {
        Integer num = (Integer) iVar.g().g(androidx.camera.core.impl.i.f16821i, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    @Override // androidx.camera.core.impl.m, androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<List<Void>> b(final List<androidx.camera.core.impl.i> list, int i10, int i11) {
        p146l0.h.b(list.size() == 1, "Only support one capture config.");
        final com.google.common.util.concurrent.f<InterfaceC5422j> fVarI = i(i10, i11);
        return A.n.k(Collections.singletonList(A.d.a(fVarI).e(new A.a() { // from class: K.k
            @Override // A.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return ((InterfaceC5422j) fVarI.get()).a();
            }
        }, p326z.a.a()).e(new A.a() { // from class: K.l
            @Override // A.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                n nVar = this.f4410a;
                List list2 = list;
                return nVar.f4413c.a(nVar.n((androidx.camera.core.impl.i) list2.get(0)), nVar.o((androidx.camera.core.impl.i) list2.get(0)));
            }
        }, p326z.a.a()).e(new A.a() { // from class: K.m
            @Override // A.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return ((InterfaceC5422j) fVarI.get()).b();
            }
        }, p326z.a.a())));
    }
}
