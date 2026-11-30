package com.disney.wdpro.zootopia_ui_lib.share;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$loadCardImage$1$1", f = "ZootopiaShareActivity.kt", l = {288, 296}, m = "invokeSuspend")
final class ZootopiaShareActivity$loadCardImage$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $shareData;
    int label;
    final /* synthetic */ ZootopiaShareActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ZootopiaShareActivity$loadCardImage$1$1(String str, ZootopiaShareActivity zootopiaShareActivity, Continuation continuation) {
        super(2, continuation);
        this.$shareData = str;
        this.this$0 = zootopiaShareActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ZootopiaShareActivity$loadCardImage$1$1(this.$shareData, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ZootopiaShareActivity$loadCardImage$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r5 == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L12
            goto L5e
        L12:
            r5 = move-exception
            goto L65
        L14:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L2f
        L21:
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.String r5 = r4.$shareData
            r4.label = r3
            java.lang.Object r5 = com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaAlbumStandardKt.convertBase64ToPic(r5, r4)
            if (r5 != r0) goto L2f
            goto L5d
        L2f:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            if (r5 == 0) goto L80
            com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity r1 = r4.this$0
            com.bumptech.glide.RequestManager r1 = com.bumptech.glide.Glide.with(r1)
            com.bumptech.glide.RequestBuilder r1 = r1.load(r5)
            com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity r3 = r4.this$0
            com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaActivityShareBinding r3 = com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity.access$getMViewBinding$p(r3)
            if (r3 != 0) goto L4c
            java.lang.String r3 = "mViewBinding"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r3 = 0
        L4c:
            androidx.appcompat.widget.AppCompatImageView r3 = r3.ivShareImage
            r1.into(r3)
            com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity r1 = r4.this$0
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L12
            r4.label = r2     // Catch: java.lang.Throwable -> L12
            java.lang.Object r5 = com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity.access$setExtensionAreaBackgroundColor(r1, r5, r4)     // Catch: java.lang.Throwable -> L12
            if (r5 != r0) goto L5e
        L5d:
            return r0
        L5e:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5     // Catch: java.lang.Throwable -> L12
            java.lang.Object r5 = kotlin.Result.m3346constructorimpl(r5)     // Catch: java.lang.Throwable -> L12
            goto L6f
        L65:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m3346constructorimpl(r5)
        L6f:
            com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity r4 = r4.this$0
            boolean r0 = kotlin.Result.m3351isSuccessimpl(r5)
            if (r0 == 0) goto L7d
            r0 = r5
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity.access$setMSourceCardImgBitmap$p(r4, r0)
        L7d:
            kotlin.Result.m3348exceptionOrNullimpl(r5)
        L80:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.zootopia_ui_lib.share.ZootopiaShareActivity$loadCardImage$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
