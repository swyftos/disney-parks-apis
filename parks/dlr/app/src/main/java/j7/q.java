package j7;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface q {
    void b(s sVar);

    default q c() {
        return this;
    }

    default List<r0> d() {
        return com.google.common.collect.v0.y();
    }

    int e(r rVar, m0 m0Var) throws IOException;

    boolean f(r rVar) throws IOException;

    void release();

    void seek(long j, long j2);
}
