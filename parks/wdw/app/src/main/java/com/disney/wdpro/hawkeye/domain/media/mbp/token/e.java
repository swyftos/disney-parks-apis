package com.disney.wdpro.hawkeye.domain.media.mbp.token;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.hawkeye.domain.media.mbp.db.HawkeyeMagicBandPlusTokens;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zt.HawkeyeDeviceTokenConfig;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ<\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0010j\b\u0012\u0004\u0012\u00020\u0018`\u0012H\u0086B¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/e;", "", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "tokensDao", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/a;", "getMbpsWithTokensExpiring", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lbt/e;", "reporter", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/a;Lcom/disney/wdpro/analytics/o;Lbt/e;)V", "", "vid", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lyt/a;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "connectionResult", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/a;", "newTokenState", "h", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/result/Result;Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/a;", "Lcom/disney/wdpro/analytics/o;", "Lbt/e;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeUploadTokensToMbpsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeUploadTokensToMbpsUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/token/HawkeyeUploadTokensToMbpsUseCase\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,115:1\n38#2,2:116\n29#2,2:118\n38#2,2:120\n*S KotlinDebug\n*F\n+ 1 HawkeyeUploadTokensToMbpsUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/token/HawkeyeUploadTokensToMbpsUseCase\n*L\n92#1:116,2\n95#1:118,2\n98#1:120,2\n*E\n"})
public final class e {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.token.a getMbpsWithTokensExpiring;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headless;

    @NotNull
    private final bt.e reporter;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.db.b tokensDao;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.token.HawkeyeUploadTokensToMbpsUseCase$invoke$2", f = "HawkeyeUploadTokensToMbpsUseCase.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {37, 43, 56, 54}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "devicesExpiringResult", "mbpsThatNeedRefresh", "$this$withContext", "devicesExpiringResult", "mbpsThatNeedRefresh", "allMbpTokens", "mbp", "newTokenState", "$this$withContext", "devicesExpiringResult", "mbpsThatNeedRefresh", "allMbpTokens", "mbp", "newTokenState"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeUploadTokensToMbpsUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeUploadTokensToMbpsUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/token/HawkeyeUploadTokensToMbpsUseCase$invoke$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n295#2,2:116\n*S KotlinDebug\n*F\n+ 1 HawkeyeUploadTokensToMbpsUseCase.kt\ncom/disney/wdpro/hawkeye/domain/media/mbp/token/HawkeyeUploadTokensToMbpsUseCase$invoke$2\n*L\n46#1:116,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = e.this.new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0101  */
        /* JADX WARN: Code duplicated, block: B:38:0x0116  */
        /* JADX WARN: Code duplicated, block: B:44:0x0136 A[LOOP:0: B:33:0x00fb->B:44:0x0136, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:47:0x016b  */
        /* JADX WARN: Code duplicated, block: B:51:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:55:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:67:0x0154 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:69:0x0130 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x01f6 -> B:56:0x01f7). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 541
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.domain.media.mbp.token.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.domain.media.mbp.token.HawkeyeUploadTokensToMbpsUseCase", f = "HawkeyeUploadTokensToMbpsUseCase.kt", i = {0, 0, 0, 0, 0}, l = {92}, m = "updateTokensWithHub", n = {"vid", "connectionResult", "newTokenState", "mbpHub", "tokensConfig"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.h(null, null, null, this);
        }
    }

    public e(@NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.db.b bVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.token.a aVar, @NotNull o oVar, @NotNull bt.e eVar) {
        Intrinsics.checkNotNullParameter(cVar, "headless");
        Intrinsics.checkNotNullParameter(bVar, "tokensDao");
        Intrinsics.checkNotNullParameter(aVar, "getMbpsWithTokensExpiring");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(eVar, "reporter");
        this.headless = cVar;
        this.tokensDao = bVar;
        this.getMbpsWithTokensExpiring = aVar;
        this.crashHelper = oVar;
        this.reporter = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, Result<? extends yt.a> result, HawkeyeMagicBandPlusTokens hawkeyeMagicBandPlusTokens, Continuation<? super yt.a> continuation) throws NoWhenBranchMatchedException {
        b bVar;
        String str2;
        yt.a aVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (result instanceof Result.Failure) {
                bt.e eVar = this.reporter;
                if (str == null) {
                    str = "";
                }
                Result.Failure failure = (Result.Failure) result;
                String message = failure.getException().getMessage();
                eVar.d(str, message != null ? message : "");
                this.crashHelper.recordHandledException(failure.getException());
                return null;
            }
            if (!(result instanceof Result.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            yt.a aVar2 = (yt.a) ((Result.Success) result).getData();
            HawkeyeDeviceTokenConfig hawkeyeDeviceTokenConfig = new HawkeyeDeviceTokenConfig(hawkeyeMagicBandPlusTokens.b(), hawkeyeMagicBandPlusTokens.getExpirationTimestamp());
            com.disney.wdpro.hawkeye.headless.api.c cVar = this.headless;
            bVar.L$0 = str;
            bVar.L$1 = SpillingKt.nullOutSpilledVariable(result);
            bVar.L$2 = SpillingKt.nullOutSpilledVariable(hawkeyeMagicBandPlusTokens);
            bVar.L$3 = aVar2;
            bVar.L$4 = SpillingKt.nullOutSpilledVariable(hawkeyeDeviceTokenConfig);
            bVar.label = 1;
            Object objS = cVar.s(aVar2, hawkeyeDeviceTokenConfig, bVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            aVar = aVar2;
            obj = objS;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (yt.a) bVar.L$3;
            str2 = (String) bVar.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ju.a aVar3 = (ju.a) obj;
        boolean z = aVar3 instanceof ju.a.Failure;
        if (z) {
            this.crashHelper.recordHandledException(new d(((ju.a.Failure) aVar3).getException()));
        }
        if (aVar3 instanceof ju.a.Success) {
            this.reporter.f(aVar.c());
        }
        if (z) {
            Exception exception = ((ju.a.Failure) aVar3).getException();
            bt.e eVar2 = this.reporter;
            if (str2 == null) {
                str2 = "";
            }
            String message2 = exception.getMessage();
            eVar2.d(str2, message2 != null ? message2 : "");
        }
        return aVar;
    }

    @Nullable
    public final Object g(@NotNull Continuation<? super Result<Unit>> continuation) {
        return i.g(g1.b(), new a(null), continuation);
    }
}
