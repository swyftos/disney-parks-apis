package com.segment.analytics.kotlin.core;

import com.segment.analytics.kotlin.core.platform.plugins.SegmentDestination;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import sovran.kotlin.Store;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
final class Analytics$build$2 extends SuspendLambda implements Function2 {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ Analytics this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Analytics$build$2(Analytics analytics, Continuation continuation) {
        super(2, continuation);
        this.this$0 = analytics;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new Analytics$build$2(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        Store store;
        Analytics analytics;
        Store store2;
        Analytics analytics2;
        Store store3;
        Storage storage;
        Store store4;
        Telemetry telemetry;
        Store store5;
        Analytics analytics3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            store = this.this$0.getStore();
            Analytics analytics4 = this.this$0;
            UserInfo userInfo = analytics4.getUserInfo();
            this.L$0 = store;
            this.L$1 = analytics4;
            this.L$2 = store;
            this.label = 1;
            if (store.provide(userInfo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            analytics = analytics4;
            store2 = store;
        } else {
            if (i == 1) {
                store = (Store) this.L$2;
                analytics = (Analytics) this.L$1;
                store2 = (Store) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                analytics2 = (Analytics) this.L$1;
                store3 = (Store) this.L$0;
                ResultKt.throwOnFailure(obj);
                storage = analytics2.getStorage();
                this.L$0 = store3;
                this.L$1 = analytics2;
                this.label = 3;
                if (storage.subscribeToStore(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                store4 = store3;
                telemetry = Telemetry.INSTANCE;
                store5 = analytics2.getStore();
                this.L$0 = store4;
                this.L$1 = null;
                this.label = 4;
                if (telemetry.subscribe$core(store5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (this.this$0.getConfiguration().getAutoAddSegmentDestination()) {
                    this.this$0.add(new SegmentDestination());
                }
                analytics3 = this.this$0;
                this.L$0 = null;
                this.label = 5;
                if (SettingsKt.checkSettings(analytics3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 3) {
                analytics2 = (Analytics) this.L$1;
                store4 = (Store) this.L$0;
                ResultKt.throwOnFailure(obj);
                telemetry = Telemetry.INSTANCE;
                store5 = analytics2.getStore();
                this.L$0 = store4;
                this.L$1 = null;
                this.label = 4;
                if (telemetry.subscribe$core(store5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (this.this$0.getConfiguration().getAutoAddSegmentDestination()) {
                    this.this$0.add(new SegmentDestination());
                }
                analytics3 = this.this$0;
                this.L$0 = null;
                this.label = 5;
                if (SettingsKt.checkSettings(analytics3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 4) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.getConfiguration().getAutoAddSegmentDestination()) {
                    this.this$0.add(new SegmentDestination());
                }
                analytics3 = this.this$0;
                this.L$0 = null;
                this.label = 5;
                if (SettingsKt.checkSettings(analytics3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        System systemDefaultState = System.INSTANCE.defaultState(analytics.getConfiguration(), analytics.getStorage());
        this.L$0 = store2;
        this.L$1 = analytics;
        this.L$2 = null;
        this.label = 2;
        if (store.provide(systemDefaultState, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        analytics2 = analytics;
        store3 = store2;
        storage = analytics2.getStorage();
        this.L$0 = store3;
        this.L$1 = analytics2;
        this.label = 3;
        if (storage.subscribeToStore(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        store4 = store3;
        telemetry = Telemetry.INSTANCE;
        store5 = analytics2.getStore();
        this.L$0 = store4;
        this.L$1 = null;
        this.label = 4;
        if (telemetry.subscribe$core(store5, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (this.this$0.getConfiguration().getAutoAddSegmentDestination()) {
            this.this$0.add(new SegmentDestination());
        }
        analytics3 = this.this$0;
        this.L$0 = null;
        this.label = 5;
        if (SettingsKt.checkSettings(analytics3, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
