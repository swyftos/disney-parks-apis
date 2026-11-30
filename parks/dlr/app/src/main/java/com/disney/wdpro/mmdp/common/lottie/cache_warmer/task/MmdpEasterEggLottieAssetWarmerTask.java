package com.disney.wdpro.mmdp.common.lottie.cache_warmer.task;

import android.content.Context;
import be.v;
import com.disney.wdpro.ma.support.core.AppCoroutineScope;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.lottie.cache_warmer.MmdpLottieAnimationCacheWarmer;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import com.disney.wdpro.mmdp.di.annotations.MmdpAppCoroutineScope;
import com.disney.wdpro.mmdp.di.annotations.MmdpDispatcherIO;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/task/MmdpEasterEggLottieAssetWarmerTask;", "Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer$LottieAssetWarmerTask;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;", "partySelectionContentRepository", "Lkotlinx/coroutines/l0;", "dispatcher", "Lcom/disney/wdpro/ma/support/core/AppCoroutineScope;", "appCoroutineScope", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/ma/support/core/AppCoroutineScope;)V", "Landroid/content/Context;", "context", "", "warmAsset", "(Landroid/content/Context;)V", "stopTask", "()V", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/ma/support/core/AppCoroutineScope;", "Lkotlinx/coroutines/f2;", "easterEggAssetWarmerJob", "Lkotlinx/coroutines/f2;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpEasterEggLottieAssetWarmerTask implements MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask {

    @NotNull
    private final AppCoroutineScope appCoroutineScope;

    @NotNull
    private final l0 dispatcher;

    @Nullable
    private f2 easterEggAssetWarmerJob;

    @NotNull
    private final MmdpPartySelectionContentRepository partySelectionContentRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.common.lottie.cache_warmer.task.MmdpEasterEggLottieAssetWarmerTask$warmAsset$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.common.lottie.cache_warmer.task.MmdpEasterEggLottieAssetWarmerTask$warmAsset$1", f = "MmdpEasterEggLottieAssetWarmerTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nMmdpEasterEggLottieAssetWarmerTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpEasterEggLottieAssetWarmerTask.kt\ncom/disney/wdpro/mmdp/common/lottie/cache_warmer/task/MmdpEasterEggLottieAssetWarmerTask$warmAsset$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpEasterEggLottieAssetWarmerTask.this.new AnonymousClass1(this.$context, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent mmdpPartySelectionScreenVariationContent;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Result<MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent> partySelectionContent = MmdpEasterEggLottieAssetWarmerTask.this.partySelectionContentRepository.getPartySelectionContent(MmdpPartySelectionContentRepository.ScreenVariation.FIRST_TIME_ENROLLMENT);
            if (!(partySelectionContent instanceof Result.Success)) {
                partySelectionContent = null;
            }
            if (partySelectionContent != null && (mmdpPartySelectionScreenVariationContent = (MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent) com.disney.wdpro.ma.support.core.result.ResultKt.getData(partySelectionContent)) != null) {
                Context context = this.$context;
                if (mmdpPartySelectionScreenVariationContent instanceof MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent.MmdpEnrollmentWithEasterEgg) {
                    v.J(context, ((MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent.MmdpEnrollmentWithEasterEgg) mmdpPartySelectionScreenVariationContent).getEasterEggLottieJsonUrl());
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MmdpEasterEggLottieAssetWarmerTask(@NotNull MmdpPartySelectionContentRepository mmdpPartySelectionContentRepository, @MmdpDispatcherIO @NotNull l0 l0Var, @MmdpAppCoroutineScope @NotNull AppCoroutineScope appCoroutineScope) {
        Intrinsics.checkNotNullParameter(mmdpPartySelectionContentRepository, "partySelectionContentRepository");
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
        Intrinsics.checkNotNullParameter(appCoroutineScope, "appCoroutineScope");
        this.partySelectionContentRepository = mmdpPartySelectionContentRepository;
        this.dispatcher = l0Var;
        this.appCoroutineScope = appCoroutineScope;
    }

    @Override // com.disney.wdpro.mmdp.common.lottie.cache_warmer.MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask
    public void stopTask() {
        f2 f2Var = this.easterEggAssetWarmerJob;
        if (f2Var != null) {
            f2Var.cancel(new CancellationException("Stopped lottie asset warming due to context being destroyed"));
        }
    }

    @Override // com.disney.wdpro.mmdp.common.lottie.cache_warmer.MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask
    public void warmAsset(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.easterEggAssetWarmerJob = i.d(this.appCoroutineScope, this.dispatcher, (r0) null, new AnonymousClass1(context, null), 2, (Object) null);
    }
}
