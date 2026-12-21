package p144kotlin.jvm.internal;

/* JADX INFO: compiled from: MutablePropertyReference1Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class A extends z {
    public A(Class cls, String str, String str2, int i10) {
        super(AbstractC4435f.NO_RECEIVER, cls, str, str2, i10);
    }

    @Override // Qa.o
    public Object get(Object obj) {
        return getGetter().call(obj);
    }
}
