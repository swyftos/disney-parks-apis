package com.disney.wdpro.photopasslib.business;

import ae0.b;
import android.graphics.Bitmap;
import com.google.zxing.a;
import com.google.zxing.c;
import com.google.zxing.d;
import com.google.zxing.g;
import com.google.zxing.h;
import com.google.zxing.o;
import com.google.zxing.p;
import com.google.zxing.r;
import com.google.zxing.w;
import id0.m;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopasslib/business/QRCodeGeneratorImpl;", "Lcom/disney/wdpro/photopasslib/business/QRCodeGenerator;", "Lae0/b;", "qrCodeWriter", "Lcom/google/zxing/p;", "reader", "<init>", "(Lae0/b;Lcom/google/zxing/p;)V", "", "code", "", "width", "height", "backgroundColor", "filledColor", "Landroid/graphics/Bitmap;", "generateBitmap", "(Ljava/lang/String;IIII)Landroid/graphics/Bitmap;", "bitmapQRCode", "decodeQRBitmap", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "Lae0/b;", "Lcom/google/zxing/p;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRCodeGeneratorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRCodeGeneratorImpl.kt\ncom/disney/wdpro/photopasslib/business/QRCodeGeneratorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
public final class QRCodeGeneratorImpl implements QRCodeGenerator {
    public static final int $stable = 8;

    @NotNull
    private final b qrCodeWriter;

    @NotNull
    private final p reader;

    @Inject
    public QRCodeGeneratorImpl(@NotNull b bVar, @NotNull p pVar) {
        Intrinsics.checkNotNullParameter(bVar, "qrCodeWriter");
        Intrinsics.checkNotNullParameter(pVar, "reader");
        this.qrCodeWriter = bVar;
        this.reader = pVar;
    }

    @Override // com.disney.wdpro.photopasslib.business.QRCodeGenerator
    @NotNull
    public String decodeQRBitmap(@NotNull Bitmap bitmapQRCode) {
        Intrinsics.checkNotNullParameter(bitmapQRCode, "bitmapQRCode");
        int width = bitmapQRCode.getWidth();
        int height = bitmapQRCode.getHeight();
        int[] iArr = new int[width * height];
        bitmapQRCode.getPixels(iArr, 0, width, 0, 0, width, height);
        try {
            r rVarB = this.reader.b(new c(new m(new o(width, height, iArr))));
            Intrinsics.checkNotNull(rVarB);
            String strF = rVarB.f();
            Intrinsics.checkNotNullExpressionValue(strF, "getText(...)");
            return strF;
        } catch (com.google.zxing.m e) {
            e.printStackTrace();
            return "";
        } catch (d e2) {
            e2.printStackTrace();
            return "";
        } catch (h e3) {
            e3.printStackTrace();
            return "";
        }
    }

    @Override // com.disney.wdpro.photopasslib.business.QRCodeGenerator
    @Nullable
    public Bitmap generateBitmap(@NotNull String code, int width, int height, int backgroundColor, int filledColor) {
        Intrinsics.checkNotNullParameter(code, "code");
        try {
            HashMap map = new HashMap();
            map.put(g.MARGIN, 0);
            id0.b bVarA = this.qrCodeWriter.a(code, a.QR_CODE, width, height, map);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVarA.l(), bVarA.i(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            for (int i = 0; i < height; i++) {
                for (int i2 = 0; i2 < width; i2++) {
                    if (bVarA.f(i2, i)) {
                        bitmapCreateBitmap.setPixel(i2, i, filledColor);
                    } else {
                        bitmapCreateBitmap.setPixel(i2, i, backgroundColor);
                    }
                }
            }
            return bitmapCreateBitmap;
        } catch (w unused) {
            return null;
        }
    }
}
