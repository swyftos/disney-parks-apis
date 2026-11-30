package com.disney.hkdlcore.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.repository.StandardRemoteAssetsRepository;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/hkdlcore/domain/StandardRemoteAssetsUseCase;", C4Constants.LogDomain.DEFAULT, "standardRemoteAssetsRepository", "Lcom/disney/hkdlcore/data/repository/StandardRemoteAssetsRepository;", "<init>", "(Lcom/disney/hkdlcore/data/repository/StandardRemoteAssetsRepository;)V", "getTextFromUrl", C4Constants.LogDomain.DEFAULT, "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class StandardRemoteAssetsUseCase {
    public static final int $stable = 8;
    private final StandardRemoteAssetsRepository standardRemoteAssetsRepository;

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.StandardRemoteAssetsUseCase$getTextFromUrl$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.domain.StandardRemoteAssetsUseCase$getTextFromUrl$2", f = "StandardRemoteAssetsUseCase.kt", i = {}, l = {12}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StandardRemoteAssetsUseCase.this.new AnonymousClass2(this.$url, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            StandardRemoteAssetsRepository standardRemoteAssetsRepository = StandardRemoteAssetsUseCase.this.standardRemoteAssetsRepository;
            String str = this.$url;
            this.label = 1;
            Object textFromUrl = standardRemoteAssetsRepository.getTextFromUrl(str, this);
            return textFromUrl == coroutine_suspended ? coroutine_suspended : textFromUrl;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public StandardRemoteAssetsUseCase(StandardRemoteAssetsRepository standardRemoteAssetsRepository) {
        Intrinsics.checkNotNullParameter(standardRemoteAssetsRepository, "standardRemoteAssetsRepository");
        this.standardRemoteAssetsRepository = standardRemoteAssetsRepository;
    }

    public final Object getTextFromUrl(String str, Continuation<? super String> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }
}
