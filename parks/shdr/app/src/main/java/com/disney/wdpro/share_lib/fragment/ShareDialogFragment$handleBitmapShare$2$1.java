package com.disney.wdpro.share_lib.fragment;

import android.graphics.Bitmap;
import android.view.View;
import com.disney.wdpro.share_lib.BitmapConvertHelper;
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
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.share_lib.fragment.ShareDialogFragment$handleBitmapShare$2$1", f = "ShareDialogFragment.kt", l = {473}, m = "invokeSuspend")
final class ShareDialogFragment$handleBitmapShare$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $channelMethodsCode;
    final /* synthetic */ View $it;
    int label;
    final /* synthetic */ ShareDialogFragment this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.share_lib.fragment.ShareDialogFragment$handleBitmapShare$2$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.share_lib.fragment.ShareDialogFragment$handleBitmapShare$2$1$1", f = "ShareDialogFragment.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $channelMethodsCode;
        final /* synthetic */ Bitmap $combinBitmap;
        int label;
        final /* synthetic */ ShareDialogFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ShareDialogFragment shareDialogFragment, Bitmap bitmap, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = shareDialogFragment;
            this.$combinBitmap = bitmap;
            this.$channelMethodsCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$combinBitmap, this.$channelMethodsCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ShareDialogFragment shareDialogFragment = this.this$0;
            Bitmap bitmap = this.$combinBitmap;
            Intrinsics.checkNotNull(bitmap);
            shareDialogFragment.sharePosterChannelMethodsHandle(bitmap, this.$channelMethodsCode);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ShareDialogFragment$handleBitmapShare$2$1(View view, ShareDialogFragment shareDialogFragment, String str, Continuation continuation) {
        super(2, continuation);
        this.$it = view;
        this.this$0 = shareDialogFragment;
        this.$channelMethodsCode = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShareDialogFragment$handleBitmapShare$2$1(this.$it, this.this$0, this.$channelMethodsCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ShareDialogFragment$handleBitmapShare$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmapCaptureVisibleView = BitmapConvertHelper.INSTANCE.captureVisibleView(this.$it);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, bitmapCaptureVisibleView, this.$channelMethodsCode, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
