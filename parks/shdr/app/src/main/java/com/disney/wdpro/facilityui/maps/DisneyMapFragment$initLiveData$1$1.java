package com.disney.wdpro.facilityui.maps;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.facilityui.maps.overlayutil.GlideUtilKt;
import com.disney.wdpro.support.acp.model.navigation.NavigationRouteItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.facilityui.maps.DisneyMapFragment$initLiveData$1$1", f = "DisneyMapFragment.kt", l = {88}, m = "invokeSuspend")
final class DisneyMapFragment$initLiveData$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NavigationRouteItem $routeItem;
    int label;
    final /* synthetic */ DisneyMapFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DisneyMapFragment$initLiveData$1$1(DisneyMapFragment disneyMapFragment, NavigationRouteItem navigationRouteItem, Continuation continuation) {
        super(2, continuation);
        this.this$0 = disneyMapFragment;
        this.$routeItem = navigationRouteItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DisneyMapFragment$initLiveData$1$1(this.this$0, this.$routeItem, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DisneyMapFragment$initLiveData$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.this$0.getContext();
            if (context != null) {
                String displayImage = this.$routeItem.getDisplayImage();
                this.label = 1;
                obj = GlideUtilKt.loadBitmapFromUrl(context, displayImage, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                bitmap = null;
            }
            this.this$0.getMapProvider().displayRoutes(bitmap, this.$routeItem);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        bitmap = (Bitmap) obj;
        this.this$0.getMapProvider().displayRoutes(bitmap, this.$routeItem);
        return Unit.INSTANCE;
    }
}
