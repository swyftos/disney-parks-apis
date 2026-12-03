package p032kotlin.jvm.internal;

import Qa.d;
import Qa.f;

/* JADX INFO: compiled from: PropertyReference1Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class H extends G {
    public H(f fVar, String str, String str2) {
        super(AbstractC1333f.NO_RECEIVER, ((InterfaceC1335h) fVar).getJClass(), str, str2, !(fVar instanceof d) ? 1 : 0);
    }

    @Override // Qa.o
    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    public H(Class cls, String str, String str2, int i) {
        super(AbstractC1333f.NO_RECEIVER, cls, str, str2, i);
    }

    public H(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
