package com.disney.wdpro.park.onetrust;

import com.disney.wdpro.commons.config.LiveConfigurations;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/onetrust/j;", "Lcom/disney/wdpro/park/onetrust/i;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j implements i {
    public static final int $stable = 8;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.onetrust.OneTrustSyncFeatureToggleImpl", f = "OneTrustSyncFeatureToggleImpl.kt", i = {0}, l = {24}, m = "isEnabled", n = {"enabled"}, s = {"I$0"}, v = 1)
    static final class a extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return j.this.a(this);
        }
    }

    @Inject
    public j(@NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        this.liveConfigurations = liveConfigurations;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.park.onetrust.i
    @Nullable
    public Object a(@NotNull Continuation<? super Boolean> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objAwaitIsOneTrustSyncEnabled = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitIsOneTrustSyncEnabled);
            LiveConfigurations liveConfigurations = this.liveConfigurations;
            aVar.I$0 = 1;
            aVar.label = 1;
            objAwaitIsOneTrustSyncEnabled = liveConfigurations.awaitIsOneTrustSyncEnabled(aVar);
            if (objAwaitIsOneTrustSyncEnabled == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitIsOneTrustSyncEnabled);
        }
        return Boxing.boxBoolean(((Boolean) objAwaitIsOneTrustSyncEnabled).booleanValue());
    }
}
