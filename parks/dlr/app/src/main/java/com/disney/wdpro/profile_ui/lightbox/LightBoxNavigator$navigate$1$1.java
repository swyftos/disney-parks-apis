package com.disney.wdpro.profile_ui.lightbox;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.profile_ui.identity.events.CloseEvent;
import com.disney.wdpro.profile_ui.identity.events.IdentityEvent;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator$navigate$1$1", f = "LightBoxNavigator.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class LightBoxNavigator$navigate$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ LightBoxNavigationEntry $lightBoxNavigationEntry;
    final /* synthetic */ LightBoxNavigatorAction $lightBoxNavigatorAction;
    final /* synthetic */ c $navigator;
    int label;
    final /* synthetic */ LightBoxNavigator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightBoxNavigator$navigate$1$1(LightBoxNavigator lightBoxNavigator, LightBoxNavigatorAction lightBoxNavigatorAction, LightBoxNavigationEntry lightBoxNavigationEntry, c cVar, Continuation<? super LightBoxNavigator$navigate$1$1> continuation) {
        super(2, continuation);
        this.this$0 = lightBoxNavigator;
        this.$lightBoxNavigatorAction = lightBoxNavigatorAction;
        this.$lightBoxNavigationEntry = lightBoxNavigationEntry;
        this.$navigator = cVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LightBoxNavigator$navigate$1$1(this.this$0, this.$lightBoxNavigatorAction, this.$lightBoxNavigationEntry, this.$navigator, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        NavigationEntry<?> errorNavigationEntry;
        NavigationEntry<?> successNavigationEntry;
        NavigationEntry<?> cancelNavigationEntry;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LightBoxNavigator lightBoxNavigator = this.this$0;
                LightBoxNavigatorAction lightBoxNavigatorAction = this.$lightBoxNavigatorAction;
                NewRelicLogger.EventData eventData = this.$lightBoxNavigationEntry.getEventData();
                this.label = 1;
                obj = lightBoxNavigator.navigateWithLightBox(lightBoxNavigatorAction, eventData, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((IdentityEvent) obj) instanceof CloseEvent) {
                if (this.$lightBoxNavigationEntry.getCallbacks().onCancel() && (cancelNavigationEntry = this.$lightBoxNavigationEntry.getCancelNavigationEntry()) != null) {
                    this.$navigator.o(cancelNavigationEntry);
                }
            } else if (this.$lightBoxNavigationEntry.getCallbacks().onSuccess() && (successNavigationEntry = this.$lightBoxNavigationEntry.getSuccessNavigationEntry()) != null) {
                this.$navigator.o(successNavigationEntry);
            }
        } catch (Exception unused) {
            if (this.$lightBoxNavigationEntry.getCallbacks().onError() && (errorNavigationEntry = this.$lightBoxNavigationEntry.getErrorNavigationEntry()) != null) {
                this.$navigator.o(errorNavigationEntry);
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
