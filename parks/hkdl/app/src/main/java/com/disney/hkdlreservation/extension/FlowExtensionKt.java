package com.disney.hkdlreservation.extension;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ln0.i;
import ln0.j;
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "Lln0/i;", "", "periodMillis", "throttleFirst", "(Lln0/i;J)Lln0/i;", "hkdl-reservation-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExtension.kt\ncom/disney/hkdlreservation/extension/FlowExtensionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,20:1\n1#2:21\n*E\n"})
public final class FlowExtensionKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.disney.hkdlreservation.extension.FlowExtensionKt$throttleFirst$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lln0/j;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlreservation.extension.FlowExtensionKt$throttleFirst$2", f = "FlowExtension.kt", i = {0, 0}, l = {12}, m = "invokeSuspend", n = {"$this$flow", "lastTime"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<j<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $periodMillis;
        final /* synthetic */ i<T> $this_throttleFirst;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(i<? extends T> iVar, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_throttleFirst = iVar;
            this.$periodMillis = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_throttleFirst, this.$periodMillis, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            final j jVar = (j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Ref.LongRef longRef = new Ref.LongRef();
                i<T> iVar = this.$this_throttleFirst;
                final long j = this.$periodMillis;
                j jVar2 = new j() { // from class: com.disney.hkdlreservation.extension.FlowExtensionKt.throttleFirst.2.1
                    public final Object emit(T t, Continuation<? super Unit> continuation) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Ref.LongRef longRef2 = longRef;
                        if (jCurrentTimeMillis - longRef2.element < j) {
                            return Unit.INSTANCE;
                        }
                        longRef2.element = jCurrentTimeMillis;
                        Object objEmit = jVar.emit(t, continuation);
                        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(longRef);
                this.label = 1;
                if (iVar.collect(jVar2, this) == coroutine_suspended) {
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

        public final Object invoke(j<? super T> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final <T> i<T> throttleFirst(i<? extends T> iVar, long j) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        if (j > 0) {
            return k.J(new AnonymousClass2(iVar, j, null));
        }
        throw new IllegalArgumentException("period should be positive");
    }
}
