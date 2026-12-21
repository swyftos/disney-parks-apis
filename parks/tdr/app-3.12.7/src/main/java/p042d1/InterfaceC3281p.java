package p042d1;

import java.io.IOException;
import java.util.List;
import org.checkerframework.dataflow.qual.SideEffectFree;
import p267u5.AbstractC5173t;

/* JADX INFO: renamed from: d1.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Extractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface InterfaceC3281p {
    void a();

    void b(long j10, long j11);

    void c(r rVar);

    int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException;

    default List<N> j() {
        return AbstractC5173t.B();
    }

    boolean k(InterfaceC3282q interfaceC3282q) throws IOException;

    @SideEffectFree
    default InterfaceC3281p e() {
        return this;
    }
}
