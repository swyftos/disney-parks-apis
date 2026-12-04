package O6;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import com.google.android.gms.common.internal.C0815i;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.mlkit.common.MlKitException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class d {
    private static final C0815i a = new C0815i("MLKitImageUtils", "");
    private static final d b = new d();

    private d() {
    }

    public static d b() {
        return b;
    }

    public IObjectWrapper a(N6.a aVar) throws MlKitException {
        int iE = aVar.e();
        if (iE == -1) {
            return ObjectWrapper.r4((Bitmap) C0819m.l(aVar.b()));
        }
        if (iE != 17) {
            if (iE == 35) {
                return ObjectWrapper.r4(aVar.g());
            }
            if (iE != 842094169) {
                throw new MlKitException("Unsupported image format: " + aVar.e(), 3);
            }
        }
        return ObjectWrapper.r4((ByteBuffer) C0819m.l(aVar.c()));
    }

    public int c(N6.a aVar) {
        if (aVar.e() == -1) {
            return ((Bitmap) C0819m.l(aVar.b())).getAllocationByteCount();
        }
        if (aVar.e() == 17 || aVar.e() == 842094169) {
            return ((ByteBuffer) C0819m.l(aVar.c())).limit();
        }
        if (aVar.e() != 35) {
            return 0;
        }
        return (((Image.Plane[]) C0819m.l(aVar.h()))[0].getBuffer().limit() * 3) / 2;
    }

    public Matrix d(int i, int i2, int i3) {
        if (i3 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
        matrix.postRotate(i3 * 90);
        int i4 = i3 % 2;
        int i9 = i4 != 0 ? i2 : i;
        if (i4 == 0) {
            i = i2;
        }
        matrix.postTranslate(i9 / 2.0f, i / 2.0f);
        return matrix;
    }
}
