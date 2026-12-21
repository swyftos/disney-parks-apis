package androidx.camera.core.impl;

import android.content.Context;
import androidx.camera.core.InitializationException;

/* JADX INFO: compiled from: UseCaseConfigFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f16766a = new a();

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    class a implements E {
        a() {
        }

        @Override // androidx.camera.core.impl.E
        public k a(b bVar, int i10) {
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

    k a(b bVar, int i10);
}
