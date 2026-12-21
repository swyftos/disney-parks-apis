package p144kotlin.jvm.internal;

import Qa.d;
import Qa.f;

/* JADX INFO: compiled from: PropertyReference1Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class H extends G {
    public H(f fVar, String str, String str2) {
        super(AbstractC4435f.NO_RECEIVER, ((InterfaceC4437h) fVar).getJClass(), str, str2, !(fVar instanceof d) ? 1 : 0);
    }

    @Override // Qa.o
    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    public H(Class cls, String str, String str2, int i10) {
        super(AbstractC4435f.NO_RECEIVER, cls, str, str2, i10);
    }

    public H(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
