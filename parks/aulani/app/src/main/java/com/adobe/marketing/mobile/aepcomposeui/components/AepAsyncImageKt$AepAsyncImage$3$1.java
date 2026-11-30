package com.adobe.marketing.mobile.aepcomposeui.components;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.messaging.ContentCardImageManager;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AepAsyncImage.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt$AepAsyncImage$3$1", f = "AepAsyncImage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AepAsyncImageKt$AepAsyncImage$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $imageBitmap$delegate;
    final /* synthetic */ String $imageUrl;
    final /* synthetic */ MutableState<Boolean> $isLoading$delegate;
    final /* synthetic */ Function1<Throwable, Unit> $onError;
    final /* synthetic */ Function1<Bitmap, Unit> $onSuccess;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AepAsyncImageKt$AepAsyncImage$3$1(String str, MutableState<Boolean> mutableState, Function1<? super Bitmap, Unit> function1, MutableState<Bitmap> mutableState2, Function1<? super Throwable, Unit> function2, Continuation<? super AepAsyncImageKt$AepAsyncImage$3$1> continuation) {
        super(2, continuation);
        this.$imageUrl = str;
        this.$isLoading$delegate = mutableState;
        this.$onSuccess = function1;
        this.$imageBitmap$delegate = mutableState2;
        this.$onError = function2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AepAsyncImageKt$AepAsyncImage$3$1(this.$imageUrl, this.$isLoading$delegate, this.$onSuccess, this.$imageBitmap$delegate, this.$onError, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$imageUrl;
            if (str == null || StringsKt.isBlank(str)) {
                AepAsyncImageKt.AepAsyncImage$lambda$5(this.$isLoading$delegate, false);
                return Unit.INSTANCE;
            }
            ContentCardImageManager contentCardImageManager = ContentCardImageManager.INSTANCE;
            String str2 = this.$imageUrl;
            final Function1<Bitmap, Unit> function1 = this.$onSuccess;
            final MutableState<Bitmap> mutableState = this.$imageBitmap$delegate;
            final MutableState<Boolean> mutableState2 = this.$isLoading$delegate;
            final Function1<Throwable, Unit> function2 = this.$onError;
            ContentCardImageManager.getContentCardImageBitmap$messaging_phoneRelease$default(contentCardImageManager, str2, null, new Function1<Result<? extends Bitmap>, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt$AepAsyncImage$3$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m8invoke(((Result) obj2).unbox-impl());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m8invoke(Object obj2) {
                    Function1<Bitmap, Unit> function3 = function1;
                    MutableState<Bitmap> mutableState3 = mutableState;
                    MutableState<Boolean> mutableState4 = mutableState2;
                    if (Result.isSuccess-impl(obj2)) {
                        Bitmap bitmap = (Bitmap) obj2;
                        mutableState3.setValue(bitmap);
                        AepAsyncImageKt.AepAsyncImage$lambda$5(mutableState4, false);
                        function3.invoke(bitmap);
                    }
                    Function1<Throwable, Unit> function4 = function2;
                    MutableState<Boolean> mutableState5 = mutableState2;
                    Throwable th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        AepAsyncImageKt.AepAsyncImage$lambda$5(mutableState5, false);
                        function4.invoke(th);
                    }
                }
            }, 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
