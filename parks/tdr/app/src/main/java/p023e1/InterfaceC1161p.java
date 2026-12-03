package p023e1;

import java.io.IOException;
import java.util.List;
import org.checkerframework.dataflow.qual.SideEffectFree;
import v5.t;

/* JADX INFO: renamed from: e1.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Extractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface InterfaceC1161p {
    void a();

    void b(long j5, long j6);

    boolean c(InterfaceC1162q interfaceC1162q) throws IOException;

    int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException;

    void h(r rVar);

    default List<N> k() {
        return t.z();
    }

    @SideEffectFree
    default InterfaceC1161p f() {
        return this;
    }
}
