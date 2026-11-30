package dh;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class v implements ug.k<ParcelFileDescriptor, Bitmap> {
    private final m a;

    public v(m mVar) {
        this.a = mVar;
    }

    private boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // ug.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public wg.v<Bitmap> b(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, ug.i iVar) throws IOException {
        return this.a.d(parcelFileDescriptor, i, i2, iVar);
    }

    @Override // ug.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ParcelFileDescriptor parcelFileDescriptor, ug.i iVar) {
        return e(parcelFileDescriptor) && this.a.o(parcelFileDescriptor);
    }
}
