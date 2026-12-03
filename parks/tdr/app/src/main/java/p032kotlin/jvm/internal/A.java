package p032kotlin.jvm.internal;

/* JADX INFO: compiled from: MutablePropertyReference1Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class A extends z {
    public A(Class cls, String str, String str2, int i) {
        super(AbstractC1333f.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // Qa.o
    public Object get(Object obj) {
        return getGetter().call(obj);
    }
}
