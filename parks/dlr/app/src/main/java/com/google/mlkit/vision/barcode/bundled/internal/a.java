package com.google.mlkit.vision.barcode.bundled.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzam;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzan;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzao;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzap;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaq;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzar;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzas;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzau;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzav;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzax;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzay;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzba;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbe;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbm;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzci;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzck;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzco;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.MultiScaleDecodingOptions;
import com.google.android.libraries.barhopper.MultiScaleDetectionOptions;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import ia0.e;
import ia0.f;
import ia0.i;
import ia0.l;
import ia0.o;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import wc0.d;
import xc0.b0;
import xc0.d0;
import xc0.f0;
import xc0.g;
import xc0.h;
import xc0.h0;
import xc0.j;
import xc0.l0;
import xc0.m;
import xc0.p0;
import xc0.q;
import xc0.r;
import xc0.s;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class a extends zzbm {
    private static final int[] d = {5, 7, 7, 7, 5, 5};
    private static final double[][] e = {new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, new double[]{0.5d, 1.0d}, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};
    private final Context a;
    private final zzba b;
    private BarhopperV3 c;

    a(Context context, zzba zzbaVar) {
        this.a = context;
        this.b = zzbaVar;
    }

    private final RecognitionOptions B() {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        recognitionOptions.a(this.b.zza());
        recognitionOptions.f(this.b.zzb());
        recognitionOptions.b(true);
        recognitionOptions.c(true);
        return recognitionOptions;
    }

    private static zzan C(b0 b0Var, String str, String str2) {
        if (b0Var == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return new zzan(b0Var.d(), b0Var.zzd(), b0Var.a(), b0Var.b(), b0Var.zzc(), b0Var.c(), b0Var.g(), matcher.find() ? matcher.group(1) : null);
    }

    private final xc0.a D(ByteBuffer byteBuffer, zzcc zzccVar, RecognitionOptions recognitionOptions) {
        BarhopperV3 barhopperV3 = (BarhopperV3) Preconditions.checkNotNull(this.c);
        if (((ByteBuffer) Preconditions.checkNotNull(byteBuffer)).isDirect()) {
            return barhopperV3.b(zzccVar.zzd(), zzccVar.zza(), byteBuffer, recognitionOptions);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.c(zzccVar.zzd(), zzccVar.zza(), byteBuffer.array(), recognitionOptions);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.c(zzccVar.zzd(), zzccVar.zza(), bArr, recognitionOptions);
    }

    private final List E(IObjectWrapper iObjectWrapper, zzcc zzccVar, RecognitionOptions recognitionOptions) {
        xc0.a aVarM;
        zzar zzarVar;
        zzau zzauVar;
        zzav zzavVar;
        zzax zzaxVar;
        zzaw zzawVar;
        zzas zzasVar;
        zzao zzaoVar;
        zzap zzapVar;
        zzaq zzaqVar;
        int i;
        int i2;
        Point[] pointArr;
        int i3;
        zzau[] zzauVarArr;
        zzar[] zzarVarArr;
        zzam[] zzamVarArr;
        int iZzb = zzccVar.zzb();
        int i4 = -1;
        if (iZzb == -1) {
            aVarM = ((BarhopperV3) Preconditions.checkNotNull(this.c)).m((Bitmap) ObjectWrapper.unwrap(iObjectWrapper), recognitionOptions);
        } else if (iZzb == 17) {
            aVarM = D((ByteBuffer) ObjectWrapper.unwrap(iObjectWrapper), zzccVar, recognitionOptions);
        } else if (iZzb != 35) {
            if (iZzb != 842094169) {
                throw new IllegalArgumentException("Unsupported image format: " + zzccVar.zzb());
            }
            aVarM = D((ByteBuffer) ObjectWrapper.unwrap(iObjectWrapper), zzccVar, recognitionOptions);
        } else {
            aVarM = D(((Image) Preconditions.checkNotNull((Image) ObjectWrapper.unwrap(iObjectWrapper))).getPlanes()[0].getBuffer(), zzccVar, recognitionOptions);
        }
        ArrayList arrayList = new ArrayList();
        Matrix matrixD = d.b().d(zzccVar.zzd(), zzccVar.zza(), zzccVar.zzc());
        for (s sVar : aVarM.c()) {
            if (sVar.b() > 0 && matrixD != null) {
                float[] fArr = new float[8];
                List listN = sVar.n();
                int iB = sVar.b();
                for (int i5 = 0; i5 < iB; i5++) {
                    int i6 = i5 + i5;
                    fArr[i6] = ((h) listN.get(i5)).a();
                    fArr[i6 + 1] = ((h) listN.get(i5)).b();
                }
                matrixD.mapPoints(fArr);
                int iZzc = zzccVar.zzc();
                int i7 = 0;
                while (i7 < iB) {
                    r rVar = (r) sVar.zzH();
                    int i8 = i7 + i7;
                    g gVarC = h.c();
                    gVarC.a((int) fArr[i8]);
                    gVarC.b((int) fArr[i8 + 1]);
                    rVar.a((i7 + iZzc) % iB, (h) gVarC.zzh());
                    sVar = (s) rVar.zzh();
                    i7++;
                    i4 = i4;
                }
            }
            int i9 = i4;
            if (sVar.s()) {
                l0 l0VarG = sVar.g();
                zzarVar = new zzar(l0VarG.c() - 1, l0VarG.zzc(), l0VarG.zze(), l0VarG.zzd());
            } else {
                zzarVar = null;
            }
            if (sVar.u()) {
                zzco zzcoVarZzb = sVar.zzb();
                zzauVar = new zzau(zzcoVarZzb.zzd() - 1, zzcoVarZzb.zzc());
            } else {
                zzauVar = null;
            }
            if (sVar.v()) {
                j jVarI = sVar.i();
                zzavVar = new zzav(jVarI.zzc(), jVarI.zzd());
            } else {
                zzavVar = null;
            }
            if (sVar.x()) {
                q qVarK = sVar.k();
                zzaxVar = new zzax(qVarK.zzd(), qVarK.zzc(), qVarK.c() - 1);
            } else {
                zzaxVar = null;
            }
            if (sVar.w()) {
                m mVarJ = sVar.j();
                zzawVar = new zzaw(mVarJ.zzc(), mVarJ.zzd());
            } else {
                zzawVar = null;
            }
            if (sVar.t()) {
                p0 p0VarH = sVar.h();
                zzasVar = new zzas(p0VarH.a(), p0VarH.b());
            } else {
                zzasVar = null;
            }
            if (sVar.p()) {
                d0 d0VarD = sVar.d();
                zzaoVar = new zzao(d0VarD.zzj(), d0VarD.zze(), d0VarD.zzf(), d0VarD.zzh(), d0VarD.zzi(), C(d0VarD.b(), sVar.l().zzn() ? sVar.l().zzt() : null, "DTSTART:([0-9TZ]*)"), C(d0VarD.a(), sVar.l().zzn() ? sVar.l().zzt() : null, "DTEND:([0-9TZ]*)"));
            } else {
                zzaoVar = null;
            }
            if (sVar.q()) {
                f0 f0VarE = sVar.e();
                zzck zzckVarZza = f0VarE.zza();
                zzat zzatVar = zzckVarZza != null ? new zzat(zzckVarZza.zzd(), zzckVarZza.zzi(), zzckVarZza.zzh(), zzckVarZza.zzc(), zzckVarZza.zzf(), zzckVarZza.zze(), zzckVarZza.zzj()) : null;
                String strZzd = f0VarE.zzd();
                String strZze = f0VarE.zze();
                List listE = f0VarE.e();
                if (listE.isEmpty()) {
                    zzauVarArr = null;
                } else {
                    zzau[] zzauVarArr2 = new zzau[listE.size()];
                    for (int i10 = 0; i10 < listE.size(); i10++) {
                        zzauVarArr2[i10] = new zzau(((zzco) listE.get(i10)).zzd() - 1, ((zzco) listE.get(i10)).zzc());
                    }
                    zzauVarArr = zzauVarArr2;
                }
                List listD = f0VarE.d();
                if (listD.isEmpty()) {
                    zzarVarArr = null;
                } else {
                    zzar[] zzarVarArr2 = new zzar[listD.size()];
                    for (int i11 = 0; i11 < listD.size(); i11++) {
                        zzarVarArr2[i11] = new zzar(((l0) listD.get(i11)).c() - 1, ((l0) listD.get(i11)).zzc(), ((l0) listD.get(i11)).zze(), ((l0) listD.get(i11)).zzd());
                    }
                    zzarVarArr = zzarVarArr2;
                }
                String[] strArr = (String[]) f0VarE.f().toArray(new String[0]);
                List listC = f0VarE.c();
                if (listC.isEmpty()) {
                    zzamVarArr = null;
                } else {
                    zzam[] zzamVarArr2 = new zzam[listC.size()];
                    for (int i12 = 0; i12 < listC.size(); i12++) {
                        zzamVarArr2[i12] = new zzam(((zzci) listC.get(i12)).zzc() - 1, (String[]) ((zzci) listC.get(i12)).zzb().toArray(new String[0]));
                    }
                    zzamVarArr = zzamVarArr2;
                }
                zzapVar = new zzap(zzatVar, strZzd, strZze, zzauVarArr, zzarVarArr, strArr, zzamVarArr);
            } else {
                zzapVar = null;
            }
            if (sVar.r()) {
                h0 h0VarF = sVar.f();
                zzaqVar = new zzaq(h0VarF.zzi(), h0VarF.c(), h0VarF.i(), h0VarF.g(), h0VarF.d(), h0VarF.zze(), h0VarF.zzc(), h0VarF.zzd(), h0VarF.zzf(), h0VarF.h(), h0VarF.e(), h0VarF.zzj(), h0VarF.zzh(), h0VarF.f());
            } else {
                zzaqVar = null;
            }
            int i13 = 4;
            switch (sVar.y() - 1) {
                case 0:
                    i = 0;
                    break;
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 8;
                    break;
                case 5:
                    i2 = 16;
                    i = i2;
                    break;
                case 6:
                    i2 = 32;
                    i = i2;
                    break;
                case 7:
                    i2 = 64;
                    i = i2;
                    break;
                case 8:
                    i2 = Gestures.TYPE_LONG_PRESS;
                    i = i2;
                    break;
                case 9:
                    i2 = 256;
                    i = i2;
                    break;
                case 10:
                    i2 = 512;
                    i = i2;
                    break;
                case TYPE_MESSAGE_VALUE:
                    i2 = Defaults.RESPONSE_BODY_LIMIT;
                    i = i2;
                    break;
                case TYPE_BYTES_VALUE:
                    i2 = 2048;
                    i = i2;
                    break;
                case TYPE_UINT32_VALUE:
                    i2 = AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                    i = i2;
                    break;
                default:
                    i = i9;
                    break;
            }
            String strM = sVar.m();
            String strZzt = sVar.l().zzn() ? sVar.l().zzt() : null;
            byte[] bArrZzw = sVar.l().zzw();
            List listN2 = sVar.n();
            if (listN2.isEmpty()) {
                pointArr = null;
            } else {
                Point[] pointArr2 = new Point[listN2.size()];
                for (int i14 = 0; i14 < listN2.size(); i14++) {
                    pointArr2[i14] = new Point(((h) listN2.get(i14)).a(), ((h) listN2.get(i14)).b());
                }
                pointArr = pointArr2;
            }
            switch (sVar.a() - 1) {
                case 1:
                    i3 = 1;
                    continue;
                    arrayList.add(new zzay(i, strM, strZzt, bArrZzw, pointArr, i3, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
                    i4 = i9;
                    break;
                case 2:
                    i3 = 2;
                    continue;
                    arrayList.add(new zzay(i, strM, strZzt, bArrZzw, pointArr, i3, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
                    i4 = i9;
                    break;
                case 3:
                    i13 = 3;
                    break;
                case 4:
                    break;
                case 5:
                    i13 = 5;
                    break;
                case 6:
                    i13 = 6;
                    break;
                case 7:
                    i13 = 7;
                    break;
                case 8:
                    i3 = 8;
                    continue;
                    arrayList.add(new zzay(i, strM, strZzt, bArrZzw, pointArr, i3, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
                    i4 = i9;
                    break;
                case 9:
                    i13 = 9;
                    break;
                case 10:
                    i13 = 10;
                    break;
                case TYPE_MESSAGE_VALUE:
                    i13 = 11;
                    break;
                case TYPE_BYTES_VALUE:
                    i13 = 12;
                    break;
                default:
                    i3 = 0;
                    continue;
                    arrayList.add(new zzay(i, strM, strZzt, bArrZzw, pointArr, i3, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
                    i4 = i9;
                    break;
            }
            i3 = i13;
            arrayList.add(new zzay(i, strM, strZzt, bArrZzw, pointArr, i3, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
            i4 = i9;
        }
        return arrayList;
    }

    public final List zzb(IObjectWrapper iObjectWrapper, zzcc zzccVar) {
        return E(iObjectWrapper, zzccVar, B());
    }

    public final List zzc(IObjectWrapper iObjectWrapper, zzcc zzccVar, zzbc zzbcVar) {
        RecognitionOptions recognitionOptionsB = B();
        MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
        multiScaleDecodingOptions.a(zzbcVar.zza().zzc());
        multiScaleDecodingOptions.b(zzbcVar.zza().zza());
        multiScaleDecodingOptions.c(zzbcVar.zza().zzb());
        recognitionOptionsB.d(multiScaleDecodingOptions);
        MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
        multiScaleDetectionOptions.a(zzbcVar.zza().zzc());
        recognitionOptionsB.e(multiScaleDetectionOptions);
        recognitionOptionsB.g(zzbcVar.zzb());
        return E(iObjectWrapper, zzccVar, recognitionOptionsB);
    }

    public final void zzd() {
        if (this.c != null) {
            return;
        }
        this.c = new BarhopperV3();
        l lVarA = ia0.m.a();
        i iVarA = ia0.j.a();
        int i = 16;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            f fVarA = ia0.g.a();
            fVarA.c(i);
            fVarA.d(i);
            for (int i4 = 0; i4 < d[i3]; i4++) {
                double[] dArr = e[i2];
                double d2 = dArr[0] * 320.0d;
                float fSqrt = (float) Math.sqrt(dArr[1]);
                float f = (float) d2;
                fVarA.a(f / fSqrt);
                fVarA.b(f * fSqrt);
                i2++;
            }
            i += i;
            iVarA.a(fVarA);
        }
        lVarA.a(iVarA);
        try {
            InputStream inputStreamOpen = this.a.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
            try {
                InputStream inputStreamOpen2 = this.a.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                try {
                    InputStream inputStreamOpen3 = this.a.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                    try {
                        BarhopperV3 barhopperV3 = (BarhopperV3) Preconditions.checkNotNull(this.c);
                        o oVarA = ia0.a.a();
                        lVarA.b(zzdf.zzs(inputStreamOpen));
                        oVarA.a(lVarA);
                        ia0.d dVarA = e.a();
                        dVarA.a(zzdf.zzs(inputStreamOpen2));
                        dVarA.b(zzdf.zzs(inputStreamOpen3));
                        oVarA.b(dVarA);
                        barhopperV3.a(oVarA.zzh());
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
        } catch (IOException e2) {
            throw new IllegalStateException("Failed to open Barcode models", e2);
        }
    }

    public final void zze(zzbe zzbeVar) {
        zzd();
    }

    public final void zzf() {
        BarhopperV3 barhopperV3 = this.c;
        if (barhopperV3 != null) {
            barhopperV3.close();
            this.c = null;
        }
    }
}
