package androidx.media3.exoplayer.upstream;

import X0.i;
import X0.j;
import java.io.IOException;

/* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface b {

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i f20720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f20721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f20722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f20723d;

        public a(i iVar, j jVar, IOException iOException, int i10) {
            this.f20720a = iVar;
            this.f20721b = jVar;
            this.f20722c = iOException;
            this.f20723d = i10;
        }
    }

    long a(a aVar);

    int b(int i10);

    default void c(long j10) {
    }
}
