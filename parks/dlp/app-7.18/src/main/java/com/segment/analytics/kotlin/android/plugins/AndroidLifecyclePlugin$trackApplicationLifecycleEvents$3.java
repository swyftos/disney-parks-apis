package com.segment.analytics.kotlin.android.plugins;

import com.segment.analytics.kotlin.core.Storage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
final class AndroidLifecyclePlugin$trackApplicationLifecycleEvents$3 extends SuspendLambda implements Function1 {
    final /* synthetic */ String $currentBuild;
    final /* synthetic */ String $currentVersion;
    int label;
    final /* synthetic */ AndroidLifecyclePlugin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidLifecyclePlugin$trackApplicationLifecycleEvents$3(AndroidLifecyclePlugin androidLifecyclePlugin, String str, String str2, Continuation continuation) {
        super(1, continuation);
        this.this$0 = androidLifecyclePlugin;
        this.$currentVersion = str;
        this.$currentBuild = str2;
    }

    public final Continuation create(Continuation continuation) {
        return new AndroidLifecyclePlugin$trackApplicationLifecycleEvents$3(this.this$0, this.$currentVersion, this.$currentBuild, continuation);
    }

    public final Object invoke(Continuation continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Storage storage = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Storage storage2 = this.this$0.storage;
            if (storage2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storage");
                storage2 = null;
            }
            Storage.Constants constants = Storage.Constants.AppVersion;
            String str = this.$currentVersion;
            Intrinsics.checkNotNullExpressionValue(str, "currentVersion");
            this.label = 1;
            if (storage2.write(constants, str, this) == coroutine_suspended) {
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
        Storage storage3 = this.this$0.storage;
        if (storage3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storage");
        } else {
            storage = storage3;
        }
        Storage.Constants constants2 = Storage.Constants.AppBuild;
        String str2 = this.$currentBuild;
        this.label = 2;
        if (storage.write(constants2, str2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
