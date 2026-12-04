package com.google.mlkit.vision.barcode.bundled.internal;

import O6.d;
import P6.B;
import P6.C0734a;
import P6.C0740g;
import P6.C0741h;
import P6.C0743j;
import P6.C0746m;
import P6.D;
import P6.F;
import P6.H;
import P6.L;
import P6.P;
import P6.q;
import P6.s;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.A;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1075f0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1085h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1105l0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1109m;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1114n;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1119o;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1124p;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1129q;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1138s;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1143t;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1148u;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1153v;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1158w;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1163x;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1168y;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.E;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.Z;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.r;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbm;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.MultiScaleDecodingOptions;
import com.google.android.libraries.barhopper.MultiScaleDetectionOptions;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p055t5.C1902a;
import p055t5.C1905d;
import p055t5.e;
import p055t5.f;
import p055t5.g;
import p055t5.i;
import p055t5.j;
import p055t5.l;
import p055t5.m;
import p055t5.o;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zza extends zzbm {
    private static final int[] i = {5, 7, 7, 7, 5, 5};
    private static final double[][] j = {new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, new double[]{0.5d, 1.0d}, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};
    private final Context f;
    private final A g;
    private BarhopperV3 h;

    zza(Context context, A a) {
        this.f = context;
        this.g = a;
    }

    private final RecognitionOptions S() {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        recognitionOptions.a(this.g.h());
        recognitionOptions.f(this.g.X());
        recognitionOptions.b(true);
        recognitionOptions.c(true);
        return recognitionOptions;
    }

    private static C1114n V(B b, String str, String str2) {
        if (b == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return new C1114n(b.O(), b.M(), b.J(), b.K(), b.L(), b.N(), b.R(), matcher.find() ? matcher.group(1) : null);
    }

    private final C0734a r4(ByteBuffer byteBuffer, Z z, RecognitionOptions recognitionOptions) {
        BarhopperV3 barhopperV3 = (BarhopperV3) C0819m.l(this.h);
        if (((ByteBuffer) C0819m.l(byteBuffer)).isDirect()) {
            return barhopperV3.c(z.Z(), z.h(), byteBuffer, recognitionOptions);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.h(z.Z(), z.h(), byteBuffer.array(), recognitionOptions);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.h(z.Z(), z.h(), bArr, recognitionOptions);
    }

    private final List s4(IObjectWrapper iObjectWrapper, Z z, RecognitionOptions recognitionOptions) {
        C0734a c0734aI;
        r rVar;
        C1148u c1148u;
        C1153v c1153v;
        C1163x c1163x;
        C1158w c1158w;
        C1138s c1138s;
        C1119o c1119o;
        C1124p c1124p;
        C1129q c1129q;
        int i2;
        int i3;
        Point[] pointArr;
        int i4;
        C1148u[] c1148uArr;
        r[] rVarArr;
        C1109m[] c1109mArr;
        int iX = z.X();
        int i9 = -1;
        if (iX == -1) {
            c0734aI = ((BarhopperV3) C0819m.l(this.h)).i((Bitmap) ObjectWrapper.V(iObjectWrapper), recognitionOptions);
        } else if (iX == 17) {
            c0734aI = r4((ByteBuffer) ObjectWrapper.V(iObjectWrapper), z, recognitionOptions);
        } else if (iX != 35) {
            if (iX != 842094169) {
                throw new IllegalArgumentException("Unsupported image format: " + z.X());
            }
            c0734aI = r4((ByteBuffer) ObjectWrapper.V(iObjectWrapper), z, recognitionOptions);
        } else {
            c0734aI = r4(((Image) C0819m.l((Image) ObjectWrapper.V(iObjectWrapper))).getPlanes()[0].getBuffer(), z, recognitionOptions);
        }
        ArrayList arrayList = new ArrayList();
        Matrix matrixD = d.b().d(z.Z(), z.h(), z.Y());
        for (s sVar : c0734aI.L()) {
            if (sVar.K() > 0 && matrixD != null) {
                float[] fArr = new float[8];
                List listX = sVar.X();
                int iK = sVar.K();
                for (int i10 = 0; i10 < iK; i10++) {
                    int i11 = i10 + i10;
                    fArr[i11] = ((C0741h) listX.get(i10)).J();
                    fArr[i11 + 1] = ((C0741h) listX.get(i10)).K();
                }
                matrixD.mapPoints(fArr);
                int iY = z.Y();
                int i12 = 0;
                while (i12 < iK) {
                    P6.r rVar2 = (P6.r) sVar.n();
                    int i13 = i12 + i12;
                    C0740g c0740gL = C0741h.L();
                    c0740gL.t((int) fArr[i13]);
                    c0740gL.u((int) fArr[i13 + 1]);
                    rVar2.t((i12 + iY) % iK, (C0741h) c0740gL.i());
                    sVar = (s) rVar2.i();
                    i12++;
                    i9 = i9;
                }
            }
            int i14 = i9;
            if (sVar.c0()) {
                L lQ = sVar.Q();
                rVar = new r(lQ.O() - 1, lQ.L(), lQ.N(), lQ.M());
            } else {
                rVar = null;
            }
            if (sVar.e0()) {
                C1105l0 c1105l0L = sVar.L();
                c1148u = new C1148u(c1105l0L.M() - 1, c1105l0L.L());
            } else {
                c1148u = null;
            }
            if (sVar.f0()) {
                C0743j c0743jS = sVar.S();
                c1153v = new C1153v(c0743jS.L(), c0743jS.M());
            } else {
                c1153v = null;
            }
            if (sVar.h0()) {
                q qVarU = sVar.U();
                c1163x = new C1163x(qVarU.M(), qVarU.L(), qVarU.N() - 1);
            } else {
                c1163x = null;
            }
            if (sVar.g0()) {
                C0746m c0746mT = sVar.T();
                c1158w = new C1158w(c0746mT.L(), c0746mT.M());
            } else {
                c1158w = null;
            }
            if (sVar.d0()) {
                P pR = sVar.R();
                c1138s = new C1138s(pR.J(), pR.K());
            } else {
                c1138s = null;
            }
            if (sVar.Z()) {
                D dN = sVar.N();
                c1119o = new C1119o(dN.R(), dN.N(), dN.O(), dN.P(), dN.Q(), V(dN.K(), sVar.V().v() ? sVar.V().D() : null, "DTSTART:([0-9TZ]*)"), V(dN.J(), sVar.V().v() ? sVar.V().D() : null, "DTEND:([0-9TZ]*)"));
            } else {
                c1119o = null;
            }
            if (sVar.a0()) {
                F fO = sVar.O();
                C1085h0 c1085h0J = fO.J();
                C1143t c1143t = c1085h0J != null ? new C1143t(c1085h0J.M(), c1085h0J.Q(), c1085h0J.P(), c1085h0J.L(), c1085h0J.O(), c1085h0J.N(), c1085h0J.R()) : null;
                String strM = fO.M();
                String strN = fO.N();
                List listQ = fO.Q();
                if (listQ.isEmpty()) {
                    c1148uArr = null;
                } else {
                    C1148u[] c1148uArr2 = new C1148u[listQ.size()];
                    for (int i15 = 0; i15 < listQ.size(); i15++) {
                        c1148uArr2[i15] = new C1148u(((C1105l0) listQ.get(i15)).M() - 1, ((C1105l0) listQ.get(i15)).L());
                    }
                    c1148uArr = c1148uArr2;
                }
                List listP = fO.P();
                if (listP.isEmpty()) {
                    rVarArr = null;
                } else {
                    r[] rVarArr2 = new r[listP.size()];
                    for (int i16 = 0; i16 < listP.size(); i16++) {
                        rVarArr2[i16] = new r(((L) listP.get(i16)).O() - 1, ((L) listP.get(i16)).L(), ((L) listP.get(i16)).N(), ((L) listP.get(i16)).M());
                    }
                    rVarArr = rVarArr2;
                }
                String[] strArr = (String[]) fO.R().toArray(new String[0]);
                List listO = fO.O();
                if (listO.isEmpty()) {
                    c1109mArr = null;
                } else {
                    C1109m[] c1109mArr2 = new C1109m[listO.size()];
                    for (int i17 = 0; i17 < listO.size(); i17++) {
                        c1109mArr2[i17] = new C1109m(((C1075f0) listO.get(i17)).L() - 1, (String[]) ((C1075f0) listO.get(i17)).K().toArray(new String[0]));
                    }
                    c1109mArr = c1109mArr2;
                }
                c1124p = new C1124p(c1143t, strM, strN, c1148uArr, rVarArr, strArr, c1109mArr);
            } else {
                c1124p = null;
            }
            if (sVar.b0()) {
                H hP = sVar.P();
                c1129q = new C1129q(hP.Q(), hP.S(), hP.Y(), hP.W(), hP.T(), hP.N(), hP.L(), hP.M(), hP.O(), hP.X(), hP.U(), hP.R(), hP.P(), hP.V());
            } else {
                c1129q = null;
            }
            int i18 = 4;
            switch (sVar.i0() - 1) {
                case 0:
                    i2 = 0;
                    break;
                case 1:
                    i2 = 1;
                    break;
                case 2:
                    i2 = 2;
                    break;
                case 3:
                    i2 = 4;
                    break;
                case 4:
                    i2 = 8;
                    break;
                case 5:
                    i3 = 16;
                    i2 = i3;
                    break;
                case 6:
                    i3 = 32;
                    i2 = i3;
                    break;
                case 7:
                    i3 = 64;
                    i2 = i3;
                    break;
                case 8:
                    i3 = 128;
                    i2 = i3;
                    break;
                case 9:
                    i3 = 256;
                    i2 = i3;
                    break;
                case 10:
                    i3 = 512;
                    i2 = i3;
                    break;
                case 11:
                    i3 = 1024;
                    i2 = i3;
                    break;
                case 12:
                    i3 = 2048;
                    i2 = i3;
                    break;
                case 13:
                    i3 = 4096;
                    i2 = i3;
                    break;
                default:
                    i2 = i14;
                    break;
            }
            String strW = sVar.W();
            String strD = sVar.V().v() ? sVar.V().D() : null;
            byte[] bArrJ = sVar.V().J();
            List listX2 = sVar.X();
            if (listX2.isEmpty()) {
                pointArr = null;
            } else {
                Point[] pointArr2 = new Point[listX2.size()];
                for (int i19 = 0; i19 < listX2.size(); i19++) {
                    pointArr2[i19] = new Point(((C0741h) listX2.get(i19)).J(), ((C0741h) listX2.get(i19)).K());
                }
                pointArr = pointArr2;
            }
            switch (sVar.J() - 1) {
                case 1:
                    i4 = 1;
                    continue;
                    arrayList.add(new C1168y(i2, strW, strD, bArrJ, pointArr, i4, rVar, c1148u, c1153v, c1163x, c1158w, c1138s, c1119o, c1124p, c1129q));
                    i9 = i14;
                    break;
                case 2:
                    i4 = 2;
                    continue;
                    arrayList.add(new C1168y(i2, strW, strD, bArrJ, pointArr, i4, rVar, c1148u, c1153v, c1163x, c1158w, c1138s, c1119o, c1124p, c1129q));
                    i9 = i14;
                    break;
                case 3:
                    i18 = 3;
                    break;
                case 4:
                    break;
                case 5:
                    i18 = 5;
                    break;
                case 6:
                    i18 = 6;
                    break;
                case 7:
                    i18 = 7;
                    break;
                case 8:
                    i4 = 8;
                    continue;
                    arrayList.add(new C1168y(i2, strW, strD, bArrJ, pointArr, i4, rVar, c1148u, c1153v, c1163x, c1158w, c1138s, c1119o, c1124p, c1129q));
                    i9 = i14;
                    break;
                case 9:
                    i18 = 9;
                    break;
                case 10:
                    i18 = 10;
                    break;
                case 11:
                    i18 = 11;
                    break;
                case 12:
                    i18 = 12;
                    break;
                default:
                    i4 = 0;
                    continue;
                    arrayList.add(new C1168y(i2, strW, strD, bArrJ, pointArr, i4, rVar, c1148u, c1153v, c1163x, c1158w, c1138s, c1119o, c1124p, c1129q));
                    i9 = i14;
                    break;
            }
            i4 = i18;
            arrayList.add(new C1168y(i2, strW, strD, bArrJ, pointArr, i4, rVar, c1148u, c1153v, c1163x, c1158w, c1138s, c1119o, c1124p, c1129q));
            i9 = i14;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbn
    public final List T2(IObjectWrapper iObjectWrapper, Z z) {
        return s4(iObjectWrapper, z, S());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbn
    public final void V0(E e) {
        d();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbn
    public final List X0(IObjectWrapper iObjectWrapper, Z z, C c) {
        RecognitionOptions recognitionOptionsS = S();
        MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
        multiScaleDecodingOptions.a(c.h().Y());
        multiScaleDecodingOptions.b(c.h().h());
        multiScaleDecodingOptions.c(c.h().X());
        recognitionOptionsS.d(multiScaleDecodingOptions);
        MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
        multiScaleDetectionOptions.a(c.h().Y());
        recognitionOptionsS.e(multiScaleDetectionOptions);
        recognitionOptionsS.g(c.X());
        return s4(iObjectWrapper, z, recognitionOptionsS);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbn
    public final void d() {
        if (this.h != null) {
            return;
        }
        this.h = new BarhopperV3();
        l lVarJ = m.J();
        i iVarJ = j.J();
        int i2 = 16;
        int i3 = 0;
        for (int i4 = 0; i4 < 6; i4++) {
            f fVarJ = g.J();
            fVarJ.v(i2);
            fVarJ.w(i2);
            for (int i9 = 0; i9 < i[i4]; i9++) {
                double[] dArr = j[i3];
                double d = dArr[0] * 320.0d;
                float fSqrt = (float) Math.sqrt(dArr[1]);
                float f = (float) d;
                fVarJ.t(f / fSqrt);
                fVarJ.u(f * fSqrt);
                i3++;
            }
            i2 += i2;
            iVarJ.t(fVarJ);
        }
        lVarJ.t(iVarJ);
        try {
            InputStream inputStreamOpen = this.f.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
            try {
                InputStream inputStreamOpen2 = this.f.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                try {
                    InputStream inputStreamOpen3 = this.f.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                    try {
                        BarhopperV3 barhopperV3 = (BarhopperV3) C0819m.l(this.h);
                        o oVarJ = C1902a.J();
                        lVarJ.u(D0.C(inputStreamOpen));
                        oVarJ.t(lVarJ);
                        C1905d c1905dJ = e.J();
                        c1905dJ.t(D0.C(inputStreamOpen2));
                        c1905dJ.u(D0.C(inputStreamOpen3));
                        oVarJ.u(c1905dJ);
                        barhopperV3.a(oVarJ.i());
                        if (inputStreamOpen3 != null) {
                            inputStreamOpen3.close();
                        }
                        if (inputStreamOpen2 != null) {
                            inputStreamOpen2.close();
                        }
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                    } catch (Throwable th) {
                        if (inputStreamOpen3 != null) {
                            try {
                                inputStreamOpen3.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (inputStreamOpen2 != null) {
                        try {
                            inputStreamOpen2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to open Barcode models", e);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbn
    public final void f() {
        BarhopperV3 barhopperV3 = this.h;
        if (barhopperV3 != null) {
            barhopperV3.close();
            this.h = null;
        }
    }
}
