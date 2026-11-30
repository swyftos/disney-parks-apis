package com.disney.ix.disneyme.http;

import com.disney.ix.disneyme.core.domain.IxDisneyMeRepository;
import com.disney.ix.disneyme.core.models.dna.Dna;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: DisneyMeClientManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.ix.disneyme.http.DisneyMeClientManager$getAvatarDNA$2$1", f = "DisneyMeClientManager.kt", i = {0}, l = {EACTags.MESSAGE_REFERENCE, EACTags.MESSAGE_REFERENCE}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class DisneyMeClientManager$getAvatarDNA$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Continuation<Dna> $continuation;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DisneyMeClientManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DisneyMeClientManager$getAvatarDNA$2$1(DisneyMeClientManager disneyMeClientManager, Continuation<? super Dna> continuation, Continuation<? super DisneyMeClientManager$getAvatarDNA$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = disneyMeClientManager;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DisneyMeClientManager$getAvatarDNA$2$1 disneyMeClientManager$getAvatarDNA$2$1 = new DisneyMeClientManager$getAvatarDNA$2$1(this.this$0, this.$continuation, continuation);
        disneyMeClientManager$getAvatarDNA$2$1.L$0 = obj;
        return disneyMeClientManager$getAvatarDNA$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DisneyMeClientManager$getAvatarDNA$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (((kotlinx.coroutines.flow.Flow) r7).collect(r4, r6) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                IxDisneyMeRepository ixDisneyMeRepository = this.this$0.repository;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = ixDisneyMeRepository.watchDna(this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            final Continuation<Dna> continuation = this.$continuation;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.ix.disneyme.http.DisneyMeClientManager$getAvatarDNA$2$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation2) {
                    return emit((Dna) obj2, (Continuation<? super Unit>) continuation2);
                }

                public final Object emit(Dna dna, Continuation<? super Unit> continuation2) {
                    if (dna != null) {
                        continuation.resumeWith(Result.m7411constructorimpl(dna));
                    } else {
                        continuation.resumeWith(Result.m7411constructorimpl(null));
                    }
                    return Unit.INSTANCE;
                }
            };
            this.L$0 = null;
            this.label = 2;
        } catch (Exception e) {
            System.out.print((Object) e.getMessage());
            this.$continuation.resumeWith(Result.m7411constructorimpl(null));
        }
    }
}
