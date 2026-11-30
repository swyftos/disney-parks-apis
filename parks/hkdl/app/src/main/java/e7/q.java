package e7;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface q {
    void a(long j, long j2);

    void b(s sVar);

    int c(r rVar, m0 m0Var) throws IOException;

    default q d() {
        return this;
    }

    default List<r0> e() {
        return com.google.common.collect.j0.w();
    }

    boolean f(r rVar) throws IOException;

    void release();
}
