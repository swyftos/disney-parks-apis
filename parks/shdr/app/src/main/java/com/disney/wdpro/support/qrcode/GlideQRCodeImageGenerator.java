package com.disney.wdpro.support.qrcode;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u000bJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ6\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00010\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/qrcode/GlideQRCodeImageGenerator;", "", "<init>", "()V", "BARCODE_DEFAULT_HEIGHT", "", "qrCodeWriter", "Lcom/google/zxing/qrcode/QRCodeWriter;", "loadQRCode", "", "barcode", "", "imageView", "Landroid/widget/ImageView;", "errorCorrectionLevel", "Lcom/google/zxing/qrcode/decoder/ErrorCorrectionLevel;", "generateCommonQrCode", "Landroid/graphics/Bitmap;", "content", "updateBit", "Lcom/google/zxing/common/BitMatrix;", "matrix", UIProperty.margin, "generateQRCodeImage", "data", "format", "Lcom/google/zxing/BarcodeFormat;", UIProperty.height, "hints", "", "Lcom/google/zxing/EncodeHintType;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GlideQRCodeImageGenerator {
    private final int BARCODE_DEFAULT_HEIGHT = 500;
    private final QRCodeWriter qrCodeWriter = new QRCodeWriter();

    private final Bitmap generateQRCodeImage(String data, BarcodeFormat format, int height, Map<EncodeHintType, ? extends Object> hints) {
        try {
            BitMatrix bitMatrixEncode = this.qrCodeWriter.encode(data, format, height, height, hints);
            Intrinsics.checkNotNullExpressionValue(bitMatrixEncode, "encode(...)");
            int width = bitMatrixEncode.getWidth();
            int height2 = bitMatrixEncode.getHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            for (int i = 0; i < width; i++) {
                for (int i2 = 0; i2 < height2; i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, bitMatrixEncode.get(i, i2) ? -16777216 : -1);
                }
            }
            return bitmapCreateBitmap;
        } catch (WriterException unused) {
            return null;
        }
    }

    public static /* synthetic */ Bitmap generateQRCodeImage$default(GlideQRCodeImageGenerator glideQRCodeImageGenerator, String str, ErrorCorrectionLevel errorCorrectionLevel, int i, Object obj) {
        if ((i & 2) != 0) {
            errorCorrectionLevel = ErrorCorrectionLevel.Q;
        }
        return glideQRCodeImageGenerator.generateQRCodeImage(str, errorCorrectionLevel);
    }

    public static /* synthetic */ void loadQRCode$default(GlideQRCodeImageGenerator glideQRCodeImageGenerator, String str, ImageView imageView, ErrorCorrectionLevel errorCorrectionLevel, int i, Object obj) {
        if ((i & 4) != 0) {
            errorCorrectionLevel = ErrorCorrectionLevel.Q;
        }
        glideQRCodeImageGenerator.loadQRCode(str, imageView, errorCorrectionLevel);
    }

    private final BitMatrix updateBit(BitMatrix matrix, int margin) {
        int i = margin * 2;
        int[] enclosingRectangle = matrix.getEnclosingRectangle();
        int i2 = enclosingRectangle[2] + i;
        int i3 = enclosingRectangle[3] + i;
        BitMatrix bitMatrix = new BitMatrix(i2, i3);
        bitMatrix.clear();
        int i4 = i2 - margin;
        for (int i5 = margin; i5 < i4; i5++) {
            int i6 = i3 - margin;
            for (int i7 = margin; i7 < i6; i7++) {
                if (matrix.get((i5 - margin) + enclosingRectangle[0], (i7 - margin) + enclosingRectangle[1])) {
                    bitMatrix.set(i5, i7);
                }
            }
        }
        return bitMatrix;
    }

    public final Bitmap generateCommonQrCode(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        QRCodeWriter qRCodeWriter = new QRCodeWriter();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        try {
            BarcodeFormat barcodeFormat = BarcodeFormat.QR_CODE;
            int i = this.BARCODE_DEFAULT_HEIGHT;
            BitMatrix bitMatrixEncode = qRCodeWriter.encode(content, barcodeFormat, i, i, linkedHashMap);
            Intrinsics.checkNotNull(bitMatrixEncode);
            BitMatrix bitMatrixUpdateBit = updateBit(bitMatrixEncode, 0);
            int width = bitMatrixUpdateBit.getWidth();
            int height = bitMatrixUpdateBit.getHeight();
            int[] iArr = new int[width * height];
            for (int i2 = 0; i2 < width; i2++) {
                for (int i3 = 0; i3 < height; i3++) {
                    if (bitMatrixUpdateBit.get(i2, i3)) {
                        iArr[(i2 * width) + i3] = -16777216;
                    } else {
                        iArr[(i2 * width) + i3] = -1;
                    }
                }
            }
            return Bitmap.createBitmap(iArr, width, width, Bitmap.Config.RGB_565);
        } catch (WriterException e) {
            ExceptionHandler.normal(e).handleException();
            return null;
        }
    }

    public final Bitmap generateQRCodeImage(String data, ErrorCorrectionLevel errorCorrectionLevel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(errorCorrectionLevel, "errorCorrectionLevel");
        try {
            QRCodeWriter qRCodeWriter = this.qrCodeWriter;
            BarcodeFormat barcodeFormat = BarcodeFormat.QR_CODE;
            int i = this.BARCODE_DEFAULT_HEIGHT;
            BitMatrix bitMatrixEncode = qRCodeWriter.encode(data, barcodeFormat, i, i, MapsKt.mapOf(TuplesKt.to(EncodeHintType.MARGIN, 0), TuplesKt.to(EncodeHintType.ERROR_CORRECTION, errorCorrectionLevel)));
            Intrinsics.checkNotNullExpressionValue(bitMatrixEncode, "encode(...)");
            int width = bitMatrixEncode.getWidth();
            int height = bitMatrixEncode.getHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            for (int i2 = 0; i2 < width; i2++) {
                for (int i3 = 0; i3 < height; i3++) {
                    bitmapCreateBitmap.setPixel(i2, i3, bitMatrixEncode.get(i2, i3) ? -16777216 : -1);
                }
            }
            return bitmapCreateBitmap;
        } catch (WriterException unused) {
            return null;
        }
    }

    public final void loadQRCode(String barcode, ImageView imageView, ErrorCorrectionLevel errorCorrectionLevel) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(errorCorrectionLevel, "errorCorrectionLevel");
        Bitmap bitmapGenerateQRCodeImage = generateQRCodeImage(barcode, errorCorrectionLevel);
        if (bitmapGenerateQRCodeImage == null || imageView == null) {
            return;
        }
        Intrinsics.checkNotNull(Glide.with(imageView.getContext()).asBitmap().load(bitmapGenerateQRCodeImage).into(imageView));
    }
}
