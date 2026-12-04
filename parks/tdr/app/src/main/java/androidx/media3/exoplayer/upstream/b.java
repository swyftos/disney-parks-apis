package androidx.media3.exoplayer.upstream;

import Y0.i;
import Y0.j;
import java.io.IOException;

/* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface b {

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i f11368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f11369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f11370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f11371d;

        public a(i iVar, j jVar, IOException iOException, int i5) {
            this.f11368a = iVar;
            this.f11369b = jVar;
            this.f11370c = iOException;
            this.f11371d = i5;
        }
    }

    long a(a aVar);

    int b(int i5);

    default void c(long j5) {
    }
}
