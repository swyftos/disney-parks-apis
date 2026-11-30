package com.disney.wdpro.eservices_ui.resort.data.usecase.impl;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.resort.data.usecase.UseCaseInput;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.MediaProductResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.MagicBandApiClient;
import com.disney.wdpro.eservices_ui.resort.utils.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/data/usecase/impl/MagicBandInfoUseCase;", "Lcom/disney/wdpro/eservices_ui/resort/data/usecase/UseCaseInput;", "", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaProductResponse;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "magicBandPlusApiClient", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/MagicBandApiClient;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/MagicBandApiClient;)V", "call", "input", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MagicBandInfoUseCase implements UseCaseInput<String, Result<? extends MediaProductResponse>> {

    @NotNull
    private final Executor executor;

    @NotNull
    private final MagicBandApiClient magicBandPlusApiClient;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.data.usecase.impl.MagicBandInfoUseCase$call$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaProductResponse;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.data.usecase.impl.MagicBandInfoUseCase$call$2", f = "MagicBandInfoUseCase.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends MediaProductResponse>>, Object> {
        final /* synthetic */ String $input;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$input = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MagicBandInfoUseCase.this.new AnonymousClass2(this.$input, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    w0<MediaProductResponse> magicBandImage = MagicBandInfoUseCase.this.magicBandPlusApiClient.getMagicBandImage(this.$input);
                    this.label = 1;
                    obj = magicBandImage.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success((MediaProductResponse) obj);
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<? extends MediaProductResponse>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MagicBandInfoUseCase(@NotNull Executor executor, @NotNull MagicBandApiClient magicBandApiClient) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(magicBandApiClient, "magicBandPlusApiClient");
        this.executor = executor;
        this.magicBandPlusApiClient = magicBandApiClient;
    }

    static /* synthetic */ Object call$suspendImpl(MagicBandInfoUseCase magicBandInfoUseCase, String str, Continuation<? super Result<? extends MediaProductResponse>> continuation) {
        return magicBandInfoUseCase.executor.launchInNetWorkThread(magicBandInfoUseCase.new AnonymousClass2(str, null), continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.data.usecase.UseCaseInput
    @Nullable
    public Object call(@NotNull String str, @NotNull Continuation<? super Result<? extends MediaProductResponse>> continuation) {
        return call$suspendImpl(this, str, continuation);
    }
}
