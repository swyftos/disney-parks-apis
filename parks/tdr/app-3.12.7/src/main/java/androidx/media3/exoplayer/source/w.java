package androidx.media3.exoplayer.source;

import J0.InterfaceC0890i;
import R0.u1;
import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ProgressiveMediaExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface w {

    /* JADX INFO: compiled from: ProgressiveMediaExtractor.java */
    public interface a {
        w a(u1 u1Var);
    }

    void a();

    void b(long j10, long j11);

    void c();

    void d(InterfaceC0890i interfaceC0890i, Uri uri, Map<String, List<String>> map, long j10, long j11, p042d1.r rVar) throws IOException;

    int e(p042d1.I i10) throws IOException;

    long f();
}
