package com.disney.wdpro.shdr_binding_lib.util;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.disney.wdpro.hybrid_framework.hybridactions.utils.ProgressAlertAction;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.common.GlobalHistogramBinarizer;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.qrcode.QRCodeReader;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.EnumMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0006\u001a\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0086@¢\u0006\u0002\u0010\n\u001a\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u000e\u001a\u0016\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u0010\u001a\u001e\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u0006\u001a\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a7\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010\u0018\u001a&\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"getRealPathFromUri", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "compressPhoto", "Landroid/graphics/Bitmap;", "imgPath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseQRCodeFromBitmap", "Lcom/google/zxing/Result;", "bitmap", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRealPathFromUriByFile", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRealPathFromUriByContent", "isMediaDocument", "", "getDataColumn", "selection", "selectionArgs", "", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "calculateInSampleSize", "", "options", "Landroid/graphics/BitmapFactory$Options;", "reqWidth", "reqHeight", "(Landroid/graphics/BitmapFactory$Options;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shdr-binding-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PhotoUtilKt {

    /* JADX INFO: renamed from: com.disney.wdpro.shdr_binding_lib.util.PhotoUtilKt$compressPhoto$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.shdr_binding_lib.util.PhotoUtilKt", f = "PhotoUtil.kt", l = {37}, m = "compressPhoto")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhotoUtilKt.compressPhoto(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object calculateInSampleSize(BitmapFactory.Options options, int i, int i2, Continuation continuation) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 > i2 || i4 > i) {
            int i6 = i3 / 2;
            int i7 = i4 / 2;
            while (i6 / i5 >= i2 && i7 / i5 >= i) {
                i5 *= 2;
            }
        }
        return Boxing.boxInt(i5);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object compressPhoto(String str, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        BitmapFactory.Options options;
        String str2;
        BitmapFactory.Options options2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            BitmapFactory.Options options3 = new BitmapFactory.Options();
            options3.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeFile(str, options3);
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = options3;
            anonymousClass1.L$2 = options3;
            anonymousClass1.label = 1;
            Object objCalculateInSampleSize = calculateInSampleSize(options3, 512, 512, anonymousClass1);
            if (objCalculateInSampleSize == coroutine_suspended) {
                return coroutine_suspended;
            }
            options = options3;
            obj = objCalculateInSampleSize;
            str2 = str;
            options2 = options;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            options2 = (BitmapFactory.Options) anonymousClass1.L$2;
            options = (BitmapFactory.Options) anonymousClass1.L$1;
            str2 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        options2.inSampleSize = ((Number) obj).intValue();
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str2, options);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeFile, "decodeFile(...)");
        return bitmapDecodeFile;
    }

    private static final String getDataColumn(Context context, Uri uri, String str, String[] strArr) {
        String[] strArr2 = {"_data"};
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, strArr2, str, strArr, null);
            return (cursorQuery == null || !cursorQuery.moveToFirst()) ? "" : cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(strArr2[0]));
        } catch (Exception unused) {
            if (cursorQuery == null) {
                return "";
            }
            cursorQuery.close();
            return "";
        }
    }

    public static final Object getRealPathFromUri(Context context, Uri uri, Continuation continuation) {
        return StringsKt.equals("file", uri.getScheme(), true) ? getRealPathFromUriByFile(uri, continuation) : getRealPathFromUriByContent(context, uri, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getRealPathFromUriByContent(Context context, Uri uri, Continuation continuation) {
        if (!DocumentsContract.isDocumentUri(context, uri)) {
            if (StringsKt.equals("content", uri.getScheme(), true)) {
                return getDataColumn(context, uri, null, null);
            }
            return Intrinsics.areEqual("file", uri.getScheme()) ? String.valueOf(uri.getPath()) : "";
        }
        String documentId = DocumentsContract.getDocumentId(uri);
        if (!isMediaDocument(uri)) {
            return "";
        }
        Intrinsics.checkNotNull(documentId);
        String[] strArr = {(String) StringsKt.split$default((CharSequence) documentId, new String[]{":"}, false, 0, 6, (Object) null).get(1)};
        Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
        return getDataColumn(context, EXTERNAL_CONTENT_URI, "_id=?", strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getRealPathFromUriByFile(Uri uri, Continuation continuation) {
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strSubstring = string.substring(StringsKt.indexOf$default((CharSequence) string, ":", 0, false, 6, (Object) null) + 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private static final boolean isMediaDocument(Uri uri) {
        return Intrinsics.areEqual("com.android.providers.media.documents", uri.getAuthority());
    }

    public static final Object parseQRCodeFromBitmap(Bitmap bitmap, Continuation continuation) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        RGBLuminanceSource rGBLuminanceSource = new RGBLuminanceSource(width, height, iArr);
        BinaryBitmap binaryBitmap = new BinaryBitmap(new HybridBinarizer(rGBLuminanceSource));
        QRCodeReader qRCodeReader = new QRCodeReader();
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.put(DecodeHintType.CHARACTER_SET, ProgressAlertAction.ENCODING);
        enumMap.put(DecodeHintType.TRY_HARDER, Boxing.boxBoolean(true));
        enumMap.put(DecodeHintType.POSSIBLE_FORMATS, BarcodeFormat.QR_CODE);
        try {
            return qRCodeReader.decode(binaryBitmap, enumMap);
        } catch (Exception unused) {
            try {
                return qRCodeReader.decode(new BinaryBitmap(new GlobalHistogramBinarizer(rGBLuminanceSource)), enumMap);
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
                return null;
            }
        }
    }
}
