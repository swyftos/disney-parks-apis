package com.segment.analytics.kotlin.core.platform;

import com.segment.analytics.kotlin.core.Analytics;
import com.segment.analytics.kotlin.core.Settings;
import com.segment.analytics.kotlin.core.System;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;
import sovran.kotlin.Store;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
final class Timeline$add$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Plugin $plugin;
    final /* synthetic */ Analytics $this_with;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Timeline$add$3$1(Analytics analytics, Plugin plugin, Continuation continuation) {
        super(2, continuation);
        this.$this_with = analytics;
        this.$plugin = plugin;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new Timeline$add$3$1(this.$this_with, this.$plugin, continuation);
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
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(System.class);
            this.label = 1;
            obj = store.currentState(orCreateKotlinClass, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        System system = (System) obj;
        Settings settings = system != null ? system.getSettings() : null;
        if (settings != null) {
            Plugin plugin = this.$plugin;
            Analytics analytics = this.$this_with;
            if (!system.getInitializedPlugins().isEmpty()) {
                plugin.update(settings, Plugin.UpdateType.Initial);
                Store store2 = analytics.getStore();
                System.AddInitializedPlugins addInitializedPlugins = new System.AddInitializedPlugins(SetsKt.setOf(Boxing.boxInt(plugin.hashCode())));
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(System.class);
                this.label = 2;
                if (store2.dispatch(addInitializedPlugins, orCreateKotlinClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
