package androidx.transition;

import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class PathMotion {
    @NonNull
    public abstract Path getPath(float f, float f2, float f3, float f4);

    public PathMotion() {
    }

    public PathMotion(@NonNull Context context, @NonNull AttributeSet attributeSet) {
    }
}
