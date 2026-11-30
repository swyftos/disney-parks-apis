package com.disney.wdpro.dinecheckin.checkin.view;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroid/graphics/drawable/Drawable;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroid/graphics/drawable/Drawable;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$loadIcons$2$deferredCompleteDrawable$1", f = "CheckInCollapsibleSectionHeader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInCollapsibleSectionHeader$loadIcons$2$deferredCompleteDrawable$1 extends SuspendLambda implements Function2<p0, Continuation<? super Drawable>, Object> {
    final /* synthetic */ String $completeUrl;
    int label;
    final /* synthetic */ CheckInCollapsibleSectionHeader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInCollapsibleSectionHeader$loadIcons$2$deferredCompleteDrawable$1(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, String str, Continuation<? super CheckInCollapsibleSectionHeader$loadIcons$2$deferredCompleteDrawable$1> continuation) {
        super(2, continuation);
        this.this$0 = checkInCollapsibleSectionHeader;
        this.$completeUrl = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInCollapsibleSectionHeader$loadIcons$2$deferredCompleteDrawable$1(this.this$0, this.$completeUrl, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.loadIconFromUrl(this.$completeUrl);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Drawable> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
