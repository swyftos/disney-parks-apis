package com.segment.analytics.kotlin.core.platform.plugins;

import com.segment.analytics.kotlin.core.Analytics;
import com.segment.analytics.kotlin.core.System;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import sovran.kotlin.Store;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
final class SegmentDestination$setup$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Analytics $this_with;
    int label;
    final /* synthetic */ SegmentDestination this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SegmentDestination$setup$1$1(Analytics analytics, SegmentDestination segmentDestination, Continuation continuation) {
        super(2, continuation);
        this.$this_with = analytics;
        this.this$0 = segmentDestination;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new SegmentDestination$setup$1$1(this.$this_with, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Store store = this.$this_with.getStore();
            SegmentDestination segmentDestination = this.this$0;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(System.class);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0);
            this.label = 1;
            if (Store.subscribe$default(store, segmentDestination, orCreateKotlinClass, true, (CoroutineDispatcher) null, anonymousClass1, this, 8, (Object) null) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.platform.plugins.SegmentDestination$setup$1$1$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function2, SuspendFunction {
        AnonymousClass1(Object obj) {
            super(2, obj, SegmentDestination.class, "onEnableToggled", "onEnableToggled$core(Lcom/segment/analytics/kotlin/core/System;)V", 4);
        }

        public final Object invoke(System system, Continuation continuation) {
            return SegmentDestination$setup$1$1.invokeSuspend$onEnableToggled((SegmentDestination) ((AdaptedFunctionReference) this).receiver, system, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$onEnableToggled(SegmentDestination segmentDestination, System system, Continuation continuation) {
        segmentDestination.onEnableToggled$core(system);
        return Unit.INSTANCE;
    }
}
