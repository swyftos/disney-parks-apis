package androidx.camera.core.impl;

import android.content.Context;
import androidx.camera.core.InitializationException;

/* JADX INFO: compiled from: UseCaseConfigFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f7414a = new a();

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    class a implements E {
        a() {
        }

        @Override // androidx.camera.core.impl.E
        public k a(b bVar, int i5) {
            return null;
        }
    }

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public enum b {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public interface c {
        E a(Context context) throws InitializationException;
    }

    k a(b bVar, int i5);
}
