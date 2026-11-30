package com.disney.wdpro.glimmer.utils;

import android.content.Context;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class VideoDownloader$downloadVideo$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ File $file;
    final /* synthetic */ String $fileName;
    final /* synthetic */ String $keyVideoName;
    final /* synthetic */ Function2 $onDownloadComplete;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VideoDownloader$downloadVideo$1$2$1(Context context, String str, String str2, Function2 function2, File file, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$keyVideoName = str;
        this.$fileName = str2;
        this.$onDownloadComplete = function2;
        this.$file = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VideoDownloader$downloadVideo$1$2$1(this.$context, this.$keyVideoName, this.$fileName, this.$onDownloadComplete, this.$file, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((VideoDownloader$downloadVideo$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SharedPreferenceUtility.putString(this.$context, this.$keyVideoName, this.$fileName);
        this.$onDownloadComplete.invoke("file://" + this.$file.getAbsolutePath(), null);
        return Unit.INSTANCE;
    }
}
