package com.google.mlkit.vision.barcode.bundled.internal;

import K6.d;
import L6.B;
import L6.C1413a;
import L6.C1419g;
import L6.C1420h;
import L6.C1422j;
import L6.C1425m;
import L6.D;
import L6.F;
import L6.H;
import L6.L;
import L6.P;
import L6.q;
import L6.s;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.A;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2864f0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2874h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2894l0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2898m;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2903n;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2908o;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2913p;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2918q;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2927s;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2932t;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2937u;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2942v;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2947w;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2952x;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2957y;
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
import p241s5.C4870a;
import p241s5.C4873d;
import p241s5.f;
import p241s5.g;
import p241s5.i;
import p241s5.j;
import p241s5.l;
import p241s5.m;
import p241s5.o;
import p314y0.e;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zza extends zzbm {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f32286i = {5, 7, 7, 7, 5, 5};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final double[][] f32287j = {new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, new double[]{0.5d, 1.0d}, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f32288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final A f32289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BarhopperV3 f32290h;

    zza(Context context, A a10) {
        this.f32288f = context;
        this.f32289g = a10;
    }

    private final RecognitionOptions S() {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        recognitionOptions.a(this.f32289g.h());
        recognitionOptions.f(this.f32289g.X());
        recognitionOptions.b(true);
        recognitionOptions.c(true);
        return recognitionOptions;
    }

    private static C2903n V(B b10, String str, String str2) {
        if (b10 == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return new C2903n(b10.O(), b10.M(), b10.J(), b10.K(), b10.L(), b10.N(), b10.R(), matcher.find() ? matcher.group(1) : null);
    }

    private final C1413a r4(ByteBuffer byteBuffer, Z z10, RecognitionOptions recognitionOptions) {
        BarhopperV3 barhopperV3 = (BarhopperV3) C2608m.l(this.f32290h);
        if (((ByteBuffer) C2608m.l(byteBuffer)).isDirect()) {
            return barhopperV3.c(z10.Z(), z10.h(), byteBuffer, recognitionOptions);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.h(z10.Z(), z10.h(), byteBuffer.array(), recognitionOptions);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.h(z10.Z(), z10.h(), bArr, recognitionOptions);
    }

    private final List s4(IObjectWrapper iObjectWrapper, Z z10, RecognitionOptions recognitionOptions) {
        C1413a c1413aI;
        r rVar;
        C2937u c2937u;
        C2942v c2942v;
        C2952x c2952x;
        C2947w c2947w;
        C2927s c2927s;
        C2908o c2908o;
        C2913p c2913p;
        C2918q c2918q;
        int i10;
        int i11;
        Point[] pointArr;
        int i12;
        C2937u[] c2937uArr;
        r[] rVarArr;
        C2898m[] c2898mArr;
        int iX = z10.X();
        int i13 = -1;
        if (iX == -1) {
            c1413aI = ((BarhopperV3) C2608m.l(this.f32290h)).i((Bitmap) ObjectWrapper.V(iObjectWrapper), recognitionOptions);
        } else if (iX == 17) {
            c1413aI = r4((ByteBuffer) ObjectWrapper.V(iObjectWrapper), z10, recognitionOptions);
        } else if (iX != 35) {
            if (iX != 842094169) {
                throw new IllegalArgumentException("Unsupported image format: " + z10.X());
            }
            c1413aI = r4((ByteBuffer) ObjectWrapper.V(iObjectWrapper), z10, recognitionOptions);
        } else {
            c1413aI = r4(((Image) C2608m.l((Image) ObjectWrapper.V(iObjectWrapper))).getPlanes()[0].getBuffer(), z10, recognitionOptions);
        }
        ArrayList arrayList = new ArrayList();
        Matrix matrixD = d.b().d(z10.Z(), z10.h(), z10.Y());
        for (s sVar : c1413aI.L()) {
            if (sVar.K() > 0 && matrixD != null) {
                float[] fArr = new float[8];
                List listX = sVar.X();
                int iK = sVar.K();
                for (int i14 = 0; i14 < iK; i14++) {
                    int i15 = i14 + i14;
                    fArr[i15] = ((C1420h) listX.get(i14)).J();
                    fArr[i15 + 1] = ((C1420h) listX.get(i14)).K();
                }
                matrixD.mapPoints(fArr);
                int iY = z10.Y();
                int i16 = 0;
                while (i16 < iK) {
                    L6.r rVar2 = (L6.r) sVar.n();
                    int i17 = i16 + i16;
                    C1419g c1419gL = C1420h.L();
                    c1419gL.t((int) fArr[i17]);
                    c1419gL.u((int) fArr[i17 + 1]);
                    rVar2.t((i16 + iY) % iK, (C1420h) c1419gL.i());
                    sVar = (s) rVar2.i();
                    i16++;
                    i13 = i13;
                }
            }
            int i18 = i13;
            if (sVar.c0()) {
                L lQ = sVar.Q();
                rVar = new r(lQ.O() - 1, lQ.L(), lQ.N(), lQ.M());
            } else {
                rVar = null;
            }
            if (sVar.e0()) {
                C2894l0 c2894l0L = sVar.L();
                c2937u = new C2937u(c2894l0L.M() - 1, c2894l0L.L());
            } else {
                c2937u = null;
            }
            if (sVar.f0()) {
                C1422j c1422jS = sVar.S();
                c2942v = new C2942v(c1422jS.L(), c1422jS.M());
            } else {
                c2942v = null;
            }
            if (sVar.h0()) {
                q qVarU = sVar.U();
                c2952x = new C2952x(qVarU.M(), qVarU.L(), qVarU.N() - 1);
            } else {
                c2952x = null;
            }
            if (sVar.g0()) {
                C1425m c1425mT = sVar.T();
                c2947w = new C2947w(c1425mT.L(), c1425mT.M());
            } else {
                c2947w = null;
            }
            if (sVar.d0()) {
                P pR = sVar.R();
                c2927s = new C2927s(pR.J(), pR.K());
            } else {
                c2927s = null;
            }
            if (sVar.Z()) {
                D dN = sVar.N();
                c2908o = new C2908o(dN.R(), dN.N(), dN.O(), dN.P(), dN.Q(), V(dN.K(), sVar.V().v() ? sVar.V().D() : null, "DTSTART:([0-9TZ]*)"), V(dN.J(), sVar.V().v() ? sVar.V().D() : null, "DTEND:([0-9TZ]*)"));
            } else {
                c2908o = null;
            }
            if (sVar.a0()) {
                F fO = sVar.O();
                C2874h0 c2874h0J = fO.J();
                C2932t c2932t = c2874h0J != null ? new C2932t(c2874h0J.M(), c2874h0J.Q(), c2874h0J.P(), c2874h0J.L(), c2874h0J.O(), c2874h0J.N(), c2874h0J.R()) : null;
                String strM = fO.M();
                String strN = fO.N();
                List listQ = fO.Q();
                if (listQ.isEmpty()) {
                    c2937uArr = null;
                } else {
                    C2937u[] c2937uArr2 = new C2937u[listQ.size()];
                    for (int i19 = 0; i19 < listQ.size(); i19++) {
                        c2937uArr2[i19] = new C2937u(((C2894l0) listQ.get(i19)).M() - 1, ((C2894l0) listQ.get(i19)).L());
                    }
                    c2937uArr = c2937uArr2;
                }
                List listP = fO.P();
                if (listP.isEmpty()) {
                    rVarArr = null;
                } else {
                    r[] rVarArr2 = new r[listP.size()];
                    for (int i20 = 0; i20 < listP.size(); i20++) {
                        rVarArr2[i20] = new r(((L) listP.get(i20)).O() - 1, ((L) listP.get(i20)).L(), ((L) listP.get(i20)).N(), ((L) listP.get(i20)).M());
                    }
                    rVarArr = rVarArr2;
                }
                String[] strArr = (String[]) fO.R().toArray(new String[0]);
                List listO = fO.O();
                if (listO.isEmpty()) {
                    c2898mArr = null;
                } else {
                    C2898m[] c2898mArr2 = new C2898m[listO.size()];
                    for (int i21 = 0; i21 < listO.size(); i21++) {
                        c2898mArr2[i21] = new C2898m(((C2864f0) listO.get(i21)).L() - 1, (String[]) ((C2864f0) listO.get(i21)).K().toArray(new String[0]));
                    }
                    c2898mArr = c2898mArr2;
                }
                c2913p = new C2913p(c2932t, strM, strN, c2937uArr, rVarArr, strArr, c2898mArr);
            } else {
                c2913p = null;
            }
            if (sVar.b0()) {
                H hP = sVar.P();
                c2918q = new C2918q(hP.Q(), hP.S(), hP.Y(), hP.W(), hP.T(), hP.N(), hP.L(), hP.M(), hP.O(), hP.X(), hP.U(), hP.R(), hP.P(), hP.V());
            } else {
                c2918q = null;
            }
            int i22 = 4;
            switch (sVar.i0() - 1) {
                case 0:
                    i10 = 0;
                    break;
                case 1:
                    i10 = 1;
                    break;
                case 2:
                    i10 = 2;
                    break;
                case 3:
                    i10 = 4;
                    break;
                case 4:
                    i10 = 8;
                    break;
                case 5:
                    i11 = 16;
                    i10 = i11;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i11 = 32;
                    i10 = i11;
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    i11 = 64;
                    i10 = i11;
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    i11 = 128;
                    i10 = i11;
                    break;
                case 9:
                    i11 = 256;
                    i10 = i11;
                    break;
                case 10:
                    i11 = 512;
                    i10 = i11;
                    break;
                case 11:
                    i11 = 1024;
                    i10 = i11;
                    break;
                case 12:
                    i11 = 2048;
                    i10 = i11;
                    break;
                case 13:
                    i11 = 4096;
                    i10 = i11;
                    break;
                default:
                    i10 = i18;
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
                for (int i23 = 0; i23 < listX2.size(); i23++) {
                    pointArr2[i23] = new Point(((C1420h) listX2.get(i23)).J(), ((C1420h) listX2.get(i23)).K());
                }
                pointArr = pointArr2;
            }
            switch (sVar.J() - 1) {
                case 1:
                    i12 = 1;
                    continue;
                    arrayList.add(new C2957y(i10, strW, strD, bArrJ, pointArr, i12, rVar, c2937u, c2942v, c2952x, c2947w, c2927s, c2908o, c2913p, c2918q));
                    i13 = i18;
                    break;
                case 2:
                    i12 = 2;
                    continue;
                    arrayList.add(new C2957y(i10, strW, strD, bArrJ, pointArr, i12, rVar, c2937u, c2942v, c2952x, c2947w, c2927s, c2908o, c2913p, c2918q));
                    i13 = i18;
                    break;
                case 3:
                    i22 = 3;
                    break;
                case 4:
                    break;
                case 5:
                    i22 = 5;
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i22 = 6;
                    break;
                case e.DOUBLE_FIELD_NUMBER /* 7 */:
                    i22 = 7;
                    break;
                case e.BYTES_FIELD_NUMBER /* 8 */:
                    i12 = 8;
                    continue;
                    arrayList.add(new C2957y(i10, strW, strD, bArrJ, pointArr, i12, rVar, c2937u, c2942v, c2952x, c2947w, c2927s, c2908o, c2913p, c2918q));
                    i13 = i18;
                    break;
                case 9:
                    i22 = 9;
                    break;
                case 10:
                    i22 = 10;
                    break;
                case 11:
                    i22 = 11;
                    break;
                case 12:
                    i22 = 12;
                    break;
                default:
                    i12 = 0;
                    continue;
                    arrayList.add(new C2957y(i10, strW, strD, bArrJ, pointArr, i12, rVar, c2937u, c2942v, c2952x, c2947w, c2927s, c2908o, c2913p, c2918q));
                    i13 = i18;
                    break;
            }
            i12 = i22;
            arrayList.add(new C2957y(i10, strW, strD, bArrJ, pointArr, i12, rVar, c2937u, c2942v, c2952x, c2947w, c2927s, c2908o, c2913p, c2918q));
            i13 = i18;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbn
    public final void U0(E e10) {
        d();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbn
    public final List U2(IObjectWrapper iObjectWrapper, Z z10) {
        return s4(iObjectWrapper, z10, S());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbn
    public final List W0(IObjectWrapper iObjectWrapper, Z z10, C c10) {
        RecognitionOptions recognitionOptionsS = S();
        MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
        multiScaleDecodingOptions.a(c10.h().Y());
        multiScaleDecodingOptions.b(c10.h().h());
        multiScaleDecodingOptions.c(c10.h().X());
        recognitionOptionsS.d(multiScaleDecodingOptions);
        MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
        multiScaleDetectionOptions.a(c10.h().Y());
        recognitionOptionsS.e(multiScaleDetectionOptions);
        recognitionOptionsS.g(c10.X());
        return s4(iObjectWrapper, z10, recognitionOptionsS);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbn
    public final void d() {
        if (this.f32290h != null) {
            return;
        }
        this.f32290h = new BarhopperV3();
        l lVarJ = m.J();
        i iVarJ = j.J();
        int i10 = 16;
        int i11 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            f fVarJ = g.J();
            fVarJ.v(i10);
            fVarJ.w(i10);
            for (int i13 = 0; i13 < f32286i[i12]; i13++) {
                double[] dArr = f32287j[i11];
                double d10 = dArr[0] * 320.0d;
                float fSqrt = (float) Math.sqrt(dArr[1]);
                float f10 = (float) d10;
                fVarJ.t(f10 / fSqrt);
                fVarJ.u(f10 * fSqrt);
                i11++;
            }
            i10 += i10;
            iVarJ.t(fVarJ);
        }
        lVarJ.t(iVarJ);
        try {
            InputStream inputStreamOpen = this.f32288f.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
            try {
                InputStream inputStreamOpen2 = this.f32288f.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                try {
                    InputStream inputStreamOpen3 = this.f32288f.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                    try {
                        BarhopperV3 barhopperV3 = (BarhopperV3) C2608m.l(this.f32290h);
                        o oVarJ = C4870a.J();
                        lVarJ.u(D0.C(inputStreamOpen));
                        oVarJ.t(lVarJ);
                        C4873d c4873dJ = p241s5.e.J();
                        c4873dJ.t(D0.C(inputStreamOpen2));
                        c4873dJ.u(D0.C(inputStreamOpen3));
                        oVarJ.u(c4873dJ);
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
        } catch (IOException e10) {
            throw new IllegalStateException("Failed to open Barcode models", e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbn
    public final void f() {
        BarhopperV3 barhopperV3 = this.f32290h;
        if (barhopperV3 != null) {
            barhopperV3.close();
            this.f32290h = null;
        }
    }
}
