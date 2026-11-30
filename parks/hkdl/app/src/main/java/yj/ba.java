package yj;

import android.graphics.Bitmap;
import android.util.SparseIntArray;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nRecyclableViewAppearance.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecyclableViewAppearance.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/viewappearance/RecyclableViewAppearance\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,150:1\n117#2:151\n*S KotlinDebug\n*F\n+ 1 RecyclableViewAppearance.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/viewappearance/RecyclableViewAppearance\n*L\n117#1:151\n*E\n"})
public abstract class ba {
    public final d9 a;
    public final jg.a b;
    public final hd c;
    public final sc d;
    public final kh e;
    public final he f;
    public final jf g;

    public ba(d9 d9Var, jg.a aVar, hd hdVar, sc scVar, kh khVar, he heVar, jf jfVar) {
        Intrinsics.checkNotNullParameter(d9Var, "recyclableBitmapScale");
        Intrinsics.checkNotNullParameter(aVar, "bitmapPixelFactory");
        Intrinsics.checkNotNullParameter(hdVar, "bitmapColorAnalyzer");
        Intrinsics.checkNotNullParameter(scVar, "bitmapChangeDetector");
        Intrinsics.checkNotNullParameter(khVar, "perceptualHashGenerator");
        Intrinsics.checkNotNullParameter(heVar, "bitmapCompressor");
        Intrinsics.checkNotNullParameter(jfVar, "bitmapHashCache");
        this.a = d9Var;
        this.b = aVar;
        this.c = hdVar;
        this.d = scVar;
        this.e = khVar;
        this.f = heVar;
        this.g = jfVar;
    }

    public final jg a(Bitmap bitmap, wi.c cVar) {
        wi.a aVar;
        wi.a aVar2;
        Intrinsics.checkNotNullParameter(bitmap, "viewBitmap");
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        CharSequence text = cVar.getText();
        int i = 1;
        boolean z = text != null && text.length() <= 3;
        int i2 = z ? 4 : 8;
        int i3 = z ? 4 : 8;
        d9 d9Var = this.a;
        int iMin = Math.min(i2, bitmap.getWidth());
        int iMin2 = Math.min(i3, bitmap.getHeight());
        d9Var.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "bitmapSource");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        d9Var.c = 0;
        if (width > iMin || height > iMin2) {
            while (true) {
                if (width == iMin && height == iMin2) {
                    break;
                }
                int iMax = Math.max(width / 2, iMin);
                int iMax2 = Math.max(height / 2, iMin2);
                int i4 = d9Var.c;
                if (d9Var.b.size() > i4) {
                    aVar = (wi.a) d9Var.b.get(i4);
                    aVar.l(iMax, iMax2);
                    height = iMax2;
                    width = iMax;
                } else {
                    d9Var.a.getClass();
                    wi.a aVar3 = new wi.a(iMax, iMax2, null, null, 12, null);
                    width = iMax;
                    height = iMax2;
                    aVar = aVar3;
                }
                int i5 = d9Var.c;
                aVar.c(i5 == 0 ? bitmap : ((wi.a) d9Var.b.get(i5 - 1)).getBitmap(), width, height, d9Var.d);
                int size = d9Var.b.size();
                int i10 = d9Var.c;
                if (size > i10) {
                    d9Var.b.set(i10, aVar);
                } else {
                    d9Var.b.add(aVar);
                }
                d9Var.c++;
                i = 1;
            }
        } else {
            if (d9Var.b.size() > 0) {
                aVar2 = (wi.a) d9Var.b.get(0);
                aVar2.l(iMin, iMin2);
            } else {
                d9Var.a.getClass();
                aVar2 = new wi.a(iMin, iMin2, null, null, 12, null);
            }
            aVar2.b(bitmap, iMin, iMin2);
            int size2 = d9Var.b.size();
            int i11 = d9Var.c;
            if (size2 > i11) {
                d9Var.b.set(i11, aVar2);
            } else {
                d9Var.b.add(aVar2);
            }
            d9Var.c++;
        }
        jg.a aVar4 = this.b;
        d9 d9Var2 = this.a;
        Bitmap bitmap2 = ((wi.a) d9Var2.b.get(d9Var2.c - i)).getBitmap();
        hd hdVar = this.c;
        aVar4.getClass();
        Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
        Intrinsics.checkNotNullParameter(hdVar, "bitmapColorAnalyzer");
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        int i12 = width2 * height2;
        int[] iArr = new int[i12];
        bitmap2.getPixels(iArr, 0, width2, 0, 0, width2, height2);
        hdVar.getClass();
        Intrinsics.checkNotNullParameter(iArr, "pixels");
        hdVar.a.clear();
        float f = 0.0f;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        float f2 = 0.0f;
        while (i13 < i12) {
            int i19 = iArr[i13];
            int i20 = i19 >>> 24;
            int i21 = i;
            i18 += ((i19 >> 16) & 255) * i20;
            i17 += ((i19 >> 8) & 255) * i20;
            i16 += (i19 & 255) * i20;
            i15 += i20;
            i14 += i20;
            if (i20 == 0) {
                f2 += 1.0f;
            }
            if (i20 == 255) {
                SparseIntArray sparseIntArray = hdVar.a;
                sparseIntArray.put(i19, sparseIntArray.get(i19) + 1);
            } else {
                f += 1.0f;
            }
            i13++;
            i = i21;
        }
        int iMax3 = Math.max(i14, i);
        int iMax4 = Math.max(i12, i);
        int i22 = ((i15 / iMax4) << 24) | ((i18 / iMax3) << 16) | ((i17 / iMax3) << 8) | (i16 / iMax3);
        float f3 = iMax4;
        hdVar.b = f2 / f3;
        hdVar.c = f / f3;
        return new jg(iArr, i22, hdVar.a.size(), hdVar.b, hdVar.c);
    }

    public final void b() {
        sc scVar = this.d;
        scVar.getClass();
        try {
            scVar.a.k(scVar.b);
            scVar.b.a();
        } catch (Exception unused) {
            scVar.a.a();
            scVar.b.a();
        }
    }

    public final void c(wi.c cVar, jg jgVar) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(jgVar, "bitmapPixel");
        this.e.getClass();
        Intrinsics.checkNotNullParameter(jgVar, "bitmapPixel");
        int i = jgVar.b;
        int i2 = ((((i >> 16) & 255) + ((i >> 8) & 255)) + (i & 255)) / 3;
        int[] iArr = jgVar.a;
        int length = iArr.length;
        long j = 0;
        long j2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            int i5 = ((((i4 >> 16) & 255) + ((i4 >> 8) & 255)) + (i4 & 255)) / 3;
            j = ULong.constructor-impl(j + (((i4 >> 24) & 255) > ((i >> 24) & 255) ? ULong.constructor-impl(1 << i3) : 0L));
            j2 = ULong.constructor-impl(j2 + (i5 > i2 ? ULong.constructor-impl(1 << i3) : 0L));
        }
        ve veVar = new ve(new yg(j, j2, jgVar.b), cVar);
        cVar.q0(veVar.g);
        sc scVar = this.d;
        scVar.getClass();
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(veVar, "currentBitmapHash");
        try {
            ve veVar2 = (ve) scVar.a.d(cVar.getRecordingId());
            if (veVar2 == null) {
                veVar2 = veVar;
            } else if (!veVar2.a(veVar)) {
                cVar.R(true);
                veVar2 = veVar;
            }
            cVar.q0(veVar2.g);
            long recordingId = cVar.getRecordingId();
            Intrinsics.checkNotNullParameter(veVar2, "bitmapHash");
            scVar.b.j(recordingId, veVar2);
        } catch (Exception unused) {
            cVar.q0(veVar.g);
            cVar.R(true);
        }
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(jgVar, "bitmapPixel");
        cVar.r0((1.0f - jgVar.d) * (1.0f - cVar.getClippedPercentage()));
    }

    public abstract void d(wi.c cVar, gn.c cVar2);

    public final void e(Bitmap bitmap, wi.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        Intrinsics.checkNotNullParameter(bitmap, "viewBitmap");
        String viewBitmapHash = cVar.getViewBitmapHash();
        if (viewBitmapHash != null) {
            jf jfVar = this.g;
            jfVar.getClass();
            Intrinsics.checkNotNullParameter(viewBitmapHash, "bitmapHash");
            byte[] byteArray = null;
            if (jfVar.a.get(viewBitmapHash) != null) {
                cVar.X(null);
                return;
            }
            he heVar = this.f;
            boolean zF = f();
            heVar.getClass();
            Intrinsics.checkNotNullParameter(cVar, "viewLight");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int iA = q4.a(cVar.getVisibilityPercentage() == 1.0f ? 1 : 2);
            if (iA == 0) {
                he.a(bitmap, zF ? 60 : 10, byteArrayOutputStream);
            } else if (iA == 1) {
                he.a(bitmap, zF ? 60 : 0, byteArrayOutputStream);
            }
            try {
                byteArrayOutputStream.flush();
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (IOException e) {
                wd.a(heVar.a, "Cannot encode bitmap", e);
            }
            cVar.X(byteArray);
            jf jfVar2 = this.g;
            jfVar2.getClass();
            Intrinsics.checkNotNullParameter(viewBitmapHash, "bitmapHash");
            jfVar2.a.put(viewBitmapHash, Boolean.TRUE);
        }
    }

    public abstract boolean f();
}
