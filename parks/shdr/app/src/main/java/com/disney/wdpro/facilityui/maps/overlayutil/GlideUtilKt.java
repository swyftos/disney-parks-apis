package com.disney.wdpro.facilityui.maps.overlayutil;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a\u001e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0002\u0010\u0005\u001a\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"loadBitmapFromUrl", "Landroid/graphics/Bitmap;", "Landroid/content/Context;", "url", "", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drawableToBitmap", "drawableId", "", "facility-ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GlideUtilKt {

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.overlayutil.GlideUtilKt$loadBitmapFromUrl$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.maps.overlayutil.GlideUtilKt$loadBitmapFromUrl$2", f = "GlideUtil.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, String str, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$context, this.$url, continuation);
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
            Object[] objArr = {null};
            try {
                objArr[0] = Glide.with(this.$context).asBitmap().load(this.$url).submit().get();
                Objects.toString(objArr[0]);
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
            }
            return objArr[0];
        }
    }

    public static final Bitmap drawableToBitmap(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), i);
        if (bitmapDecodeResource == null) {
            return null;
        }
        return bitmapDecodeResource;
    }

    public static final Object loadBitmapFromUrl(Context context, String str, Continuation continuation) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, str, null), continuation);
    }
}
