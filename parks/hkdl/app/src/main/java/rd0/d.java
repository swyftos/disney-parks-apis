package rd0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@KeepForSdk
public class d {
    private static final GmsLogger a = new GmsLogger("MLKitImageUtils", "");
    private static final d b = new d();

    private d() {
    }

    @KeepForSdk
    public static d b() {
        return b;
    }

    @KeepForSdk
    public IObjectWrapper a(qd0.a aVar) throws fd0.a {
        int iE = aVar.e();
        if (iE == -1) {
            return ObjectWrapper.wrap((Bitmap) Preconditions.checkNotNull(aVar.b()));
        }
        if (iE != 17) {
            if (iE == 35) {
                return ObjectWrapper.wrap(aVar.g());
            }
            if (iE != 842094169) {
                throw new fd0.a("Unsupported image format: " + aVar.e(), 3);
            }
        }
        return ObjectWrapper.wrap((ByteBuffer) Preconditions.checkNotNull(aVar.c()));
    }

    @KeepForSdk
    public int c(qd0.a aVar) {
        if (aVar.e() == -1) {
            return ((Bitmap) Preconditions.checkNotNull(aVar.b())).getAllocationByteCount();
        }
        if (aVar.e() == 17 || aVar.e() == 842094169) {
            return ((ByteBuffer) Preconditions.checkNotNull(aVar.c())).limit();
        }
        if (aVar.e() != 35) {
            return 0;
        }
        return (((Image.Plane[]) Preconditions.checkNotNull(aVar.h()))[0].getBuffer().limit() * 3) / 2;
    }

    @KeepForSdk
    public Matrix d(int i, int i2, int i3) {
        if (i3 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
        matrix.postRotate(i3 * 90);
        int i4 = i3 % 2;
        int i5 = i4 != 0 ? i2 : i;
        if (i4 == 0) {
            i = i2;
        }
        matrix.postTranslate(i5 / 2.0f, i / 2.0f);
        return matrix;
    }
}
