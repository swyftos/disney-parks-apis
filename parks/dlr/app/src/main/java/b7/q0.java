package b7;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import m6.k2;

/* JADX INFO: loaded from: classes13.dex */
public interface q0 {

    public interface a {
        q0 a(k2 k2Var);
    }

    int a(j7.m0 m0Var) throws IOException;

    void b(e6.h hVar, Uri uri, Map<String, List<String>> map, long j, long j2, j7.s sVar) throws IOException;

    void disableSeekingOnMp3Streams();

    long getCurrentInputPosition();

    void release();

    void seek(long j, long j2);
}
