package gh;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class w implements xg.j<ParcelFileDescriptor, Bitmap> {
    private final n a;

    public w(n nVar) {
        this.a = nVar;
    }

    private boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // xg.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public zg.v<Bitmap> a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, xg.h hVar) throws IOException {
        return this.a.d(parcelFileDescriptor, i, i2, hVar);
    }

    @Override // xg.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(ParcelFileDescriptor parcelFileDescriptor, xg.h hVar) {
        return e(parcelFileDescriptor) && this.a.o(parcelFileDescriptor);
    }
}
