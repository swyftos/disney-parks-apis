package c70;

import android.graphics.Bitmap;
import vd0.q;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public interface d {
    void onScanError(Throwable th);

    void onScanSuccess(q qVar, Bitmap bitmap);

    void onScanTimeOut();
}
