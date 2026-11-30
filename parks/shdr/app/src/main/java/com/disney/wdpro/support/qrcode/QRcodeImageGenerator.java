package com.disney.wdpro.support.qrcode;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.disney.wdpro.support.barcode.BarcodeImageGenerator;
import com.google.common.collect.Maps;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Request;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.RequestHandler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class QRcodeImageGenerator extends BarcodeImageGenerator {
    private Picasso picasso;

    private static class QRcodeRequestHandler extends RequestHandler {
        private static final String BARCODE_URI_PREFIX = "/SHDR.CN/T/?VID=";
        private static final int QRCODE_MIN_HEIGHT = 1;
        private static final int QRCODE_MIN_WIDTH = 1;
        private static final String SCHEME_QRCODE = "HTTPS";
        private final Map<EncodeHintType, Integer> hints;
        private final Writer writer;

        public QRcodeRequestHandler(Writer writer) {
            this.writer = writer;
            HashMap mapNewHashMap = Maps.newHashMap();
            this.hints = mapNewHashMap;
            mapNewHashMap.put(EncodeHintType.MARGIN, 0);
        }

        private Bitmap generateQRcodeImage(String str, int i, int i2) {
            Bitmap bitmapCreateBitmap = null;
            try {
                BitMatrix bitMatrixEncode = this.writer.encode(str, BarcodeFormat.QR_CODE, i == 0 ? 1 : i, i2 == 0 ? 1 : i2, this.hints);
                int height = bitMatrixEncode.getHeight();
                int width = bitMatrixEncode.getWidth();
                bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                for (int i3 = 0; i3 < width; i3++) {
                    for (int i4 = 0; i4 < height; i4++) {
                        bitmapCreateBitmap.setPixel(i3, i4, bitMatrixEncode.get(i3, i4) ? -16777216 : -1);
                    }
                }
                return bitmapCreateBitmap;
            } catch (WriterException e) {
                e.getMessage();
                return bitmapCreateBitmap;
            }
        }

        public static Uri toUri(String str) {
            return new Uri.Builder().scheme(SCHEME_QRCODE).appendEncodedPath(BARCODE_URI_PREFIX + str).build();
        }

        @Override // com.squareup.picasso.RequestHandler
        public boolean canHandleRequest(Request request) {
            return true;
        }

        @Override // com.squareup.picasso.RequestHandler
        public RequestHandler.Result load(Request request, int i) throws IOException {
            String string;
            if (request.uri.getScheme() == null || !request.uri.getScheme().equals(SCHEME_QRCODE)) {
                string = request.uri.toString();
            } else {
                string = String.format("%s:%s", request.uri.getScheme(), request.uri.getPath());
                if (string.charAt(0) == '/') {
                    string = string.substring(1);
                }
            }
            Bitmap bitmapGenerateQRcodeImage = generateQRcodeImage(string, request.targetWidth, request.targetHeight);
            if (bitmapGenerateQRcodeImage != null) {
                return new RequestHandler.Result(bitmapGenerateQRcodeImage, Picasso.LoadedFrom.MEMORY);
            }
            return null;
        }
    }

    public QRcodeImageGenerator(Context context) {
        super(context);
        this.picasso = new Picasso.Builder(context).addRequestHandler(new QRcodeRequestHandler(new QRCodeWriter())).build();
    }

    @Override // com.disney.wdpro.support.barcode.BarcodeImageGenerator
    public RequestCreator getPicassoBarcodeRequestCreatorFor(String str) {
        return this.picasso.load(QRcodeRequestHandler.toUri(str)).fit();
    }

    public RequestCreator getPicassoBarcodeRequestForContent(String str) {
        return this.picasso.load(str).fit();
    }
}
