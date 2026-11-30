package com.disney.wdpro.zootopia_ui_lib.standard;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import androidx.media3.common.MimeTypes;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0001\u001a\u001a\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\n\u001a\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0001H\u0086@¢\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"childDirName", "", "PicDir", "Ljava/io/File;", "getMimeType", "saveBitmapToAlbum", "", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "(Landroid/graphics/Bitmap;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "convertBase64ToPic", "base64", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "zootopia-ui-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaAlbumStandardKt {
    private static final String childDirName = "ZootopiaPictures";
    private static final File PicDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), childDirName);

    /* JADX INFO: renamed from: com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaAlbumStandardKt$convertBase64ToPic$2, reason: invalid class name */
    @NBSInstrumented
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaAlbumStandardKt$convertBase64ToPic$2", f = "ZootopiaAlbumStandard.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $base64;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation continuation) {
            super(2, continuation);
            this.$base64 = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$base64, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$base64;
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) ",", false, 2, (Object) null)) {
                str = (String) StringsKt.split$default((CharSequence) this.$base64, new String[]{","}, false, 0, 6, (Object) null).get(1);
            }
            byte[] bArrDecode = Base64.decode(str, 0);
            return NBSBitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaAlbumStandardKt$saveBitmapToAlbum$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaAlbumStandardKt$saveBitmapToAlbum$2", f = "ZootopiaAlbumStandard.kt", l = {}, m = "invokeSuspend")
    static final class C04672 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Bitmap $this_saveBitmapToAlbum;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04672(Context context, Bitmap bitmap, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$this_saveBitmapToAlbum = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04672(this.$context, this.$this_saveBitmapToAlbum, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04672) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00d8 A[Catch: IOException -> 0x00d4, TRY_LEAVE, TryCatch #2 {IOException -> 0x00d4, blocks: (B:33:0x00d0, B:37:0x00d8), top: B:45:0x00d0 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = System.currentTimeMillis() + FacialPassConstants.PICTURE_FORMAT;
            boolean zCompress = false;
            OutputStream outputStreamOpenOutputStream = null;
            try {
                try {
                    try {
                        ContentValues contentValues = new ContentValues();
                        String mimeType = ZootopiaAlbumStandardKt.getMimeType(str);
                        if (mimeType != null) {
                            contentValues.put("mime_type", mimeType);
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        StringBuilder sb = new StringBuilder();
                        sb.append(jCurrentTimeMillis);
                        contentValues.put("datetaken", sb.toString());
                        contentValues.put("_display_name", str);
                        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + File.separator + ZootopiaAlbumStandardKt.childDirName);
                        contentValues.put("is_pending", Boxing.boxInt(0));
                        Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                        ContentResolver contentResolver = this.$context.getContentResolver();
                        Uri uriInsert = contentResolver.insert(contentUri, contentValues);
                        if (uriInsert != null && (outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert)) != null) {
                            zCompress = this.$this_saveBitmapToAlbum.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                        }
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.flush();
                        }
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.close();
                        }
                    } catch (IOException e) {
                        ExceptionHandler.normal(e).handleException();
                    }
                } catch (Exception e2) {
                    ExceptionHandler.normal(e2).handleException();
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.flush();
                    }
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.close();
                    }
                }
                return Boxing.boxBoolean(zCompress);
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        outputStreamOpenOutputStream.flush();
                        if (0 != 0) {
                            outputStreamOpenOutputStream.close();
                        }
                    } catch (IOException e3) {
                        ExceptionHandler.normal(e3).handleException();
                        throw th;
                    }
                } else if (0 != 0) {
                    outputStreamOpenOutputStream.close();
                }
                throw th;
            }
        }
    }

    public static final Object convertBase64ToPic(String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    public static final String getMimeType(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.endsWith$default(lowerCase, ".png", false, 2, (Object) null)) {
            return MimeTypes.IMAGE_PNG;
        }
        if (StringsKt.endsWith$default(lowerCase, FacialPassConstants.PICTURE_FORMAT, false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".jpeg", false, 2, (Object) null)) {
            return "image/jpeg";
        }
        if (StringsKt.endsWith$default(lowerCase, ".webp", false, 2, (Object) null)) {
            return MimeTypes.IMAGE_WEBP;
        }
        if (StringsKt.endsWith$default(lowerCase, ".gif", false, 2, (Object) null)) {
            return "image/gif";
        }
        return null;
    }

    public static final Object saveBitmapToAlbum(Bitmap bitmap, Context context, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04672(context, bitmap, null), continuation);
    }
}
