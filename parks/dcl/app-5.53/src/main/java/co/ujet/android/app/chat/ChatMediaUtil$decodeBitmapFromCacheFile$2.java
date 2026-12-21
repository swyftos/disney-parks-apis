package co.ujet.android.app.chat;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import co.ujet.android.commons.libs.graffiti.decoder.BitmapDecoder;
import co.ujet.android.commons.libs.graffiti.decoder.DecodeOptions;
import co.ujet.android.commons.util.IOUtil;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@Instrumented
@DebugMetadata(c = "co.ujet.android.app.chat.ChatMediaUtil$decodeBitmapFromCacheFile$2", f = "ChatMediaUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatMediaUtil$decodeBitmapFromCacheFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ File a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatMediaUtil$decodeBitmapFromCacheFile$2(File file, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.a = file;
        this.b = i;
        this.c = i2;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new ChatMediaUtil$decodeBitmapFromCacheFile$2(this.a, this.b, this.c, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            FileInputStream fileInputStream = new FileInputStream(this.a);
            FileDescriptor fd = fileInputStream.getFD();
            BitmapFactory.Options options = new BitmapFactory.Options();
            if (this.b > 0 && this.c > 0) {
                options.inJustDecodeBounds = true;
                BitmapFactoryInstrumentation.decodeFileDescriptor(fd, (Rect) null, options);
                options.inSampleSize = ChatMediaUtil.a(options, Boxing.boxInt(this.b), Boxing.boxInt(this.c));
            }
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFileDescriptor = BitmapFactoryInstrumentation.decodeFileDescriptor(fd, (Rect) null, options);
            IOUtil.closeQuietly(fileInputStream);
            BitmapDecoder bitmapDecoder = new BitmapDecoder(new DecodeOptions());
            File file = this.a;
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeFileDescriptor, "bitmap");
            return bitmapDecoder.rotate(file, bitmapDecodeFileDescriptor);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
