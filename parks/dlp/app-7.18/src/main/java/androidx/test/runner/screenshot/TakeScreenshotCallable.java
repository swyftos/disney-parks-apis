package androidx.test.runner.screenshot;

import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
final class TakeScreenshotCallable implements Callable<Bitmap> {
    private WeakReference viewRef;

    @VisibleForTesting
    static class Factory {
        Factory() {
        }

        Callable create(View view) {
            return new TakeScreenshotCallable(view);
        }
    }

    private TakeScreenshotCallable(View view) {
        this.viewRef = new WeakReference(view);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Bitmap call() {
        ((View) this.viewRef.get()).setDrawingCacheEnabled(true);
        try {
            return Bitmap.createBitmap(((View) this.viewRef.get()).getDrawingCache());
        } catch (OutOfMemoryError e) {
            Log.e("TakeScreenshotCallable", "Out of memory exception while trying to take a screenshot.", e);
            return null;
        } finally {
            ((View) this.viewRef.get()).setDrawingCacheEnabled(false);
        }
    }
}
