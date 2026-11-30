package com.disney.wdpro.hawkeye.headless.agt.directive.operation;

import ct.Gadget;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0094@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/operation/c;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/operation/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$a;", StringUtils.EMPTY, "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "animations", "Lct/b;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "directiveExecutor", "Lwt/a;", "c", "(Ljava/util/List;Lct/b;Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayAnimationByIdAGTDirectiveOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayAnimationByIdAGTDirectiveOperation.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/operation/PlayAnimationByIdAGTDirectiveOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1740#2,3:44\n*S KotlinDebug\n*F\n+ 1 PlayAnimationByIdAGTDirectiveOperation.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/operation/PlayAnimationByIdAGTDirectiveOperation\n*L\n23#1:44,3\n*E\n"})
public final class c extends com.disney.wdpro.hawkeye.headless.agt.directive.operation.a<List<? extends com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a>, Boolean> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.directive.operation.PlayAnimationByIdAGTDirectiveOperation", f = "PlayAnimationByIdAGTDirectiveOperation.kt", i = {0, 0, 0, 0, 0}, l = {27}, m = "execute", n = {"animations", "gadget", "directiveExecutor", "gadget", "allAnimationsAreValid"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    static final class a extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.a(null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull l0 l0Var) {
        super(l0Var);
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.agt.directive.operation.a
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object a(@NotNull List<com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a> list, @Nullable Gadget gadget, @Nullable com.disney.wdpro.hawkeye.headless.agt.directive.g gVar, @NotNull Continuation<? super wt.a<Boolean>> continuation) throws Exception {
        a aVar;
        int i;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.label = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (gadget == null) {
                throw new Exception(new at.b());
            }
            List<com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = 1;
                        break;
                    }
                    if (wt.b.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b.INSTANCE.a(((com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a) it.next()).getId().getValue())) == null) {
                        i = 0;
                        break;
                    }
                }
            } else {
                i = 1;
                break;
            }
            if (i == 0) {
                throw new at.a(null, 1, null);
            }
            if (gVar != null) {
                com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation playAnimation = new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation(gadget, list);
                aVar.L$0 = SpillingKt.nullOutSpilledVariable(list);
                aVar.L$1 = SpillingKt.nullOutSpilledVariable(gadget);
                aVar.L$2 = SpillingKt.nullOutSpilledVariable(gVar);
                aVar.L$3 = SpillingKt.nullOutSpilledVariable(gadget);
                aVar.I$0 = i;
                aVar.label = 1;
                objA = gVar.a(playAnimation, null, aVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new wt.a.Failure(new at.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        wt.a aVar2 = (wt.a) objA;
        if (aVar2 != null) {
            if (aVar2 instanceof wt.a.Success) {
                return new wt.a.Success(Boxing.boxBoolean(true));
            }
            if (aVar2 instanceof wt.a.Failure) {
                return new wt.a.Failure(((wt.a.Failure) aVar2).getException());
            }
            throw new NoWhenBranchMatchedException();
        }
        return new wt.a.Failure(new at.a(null, 1, null));
    }
}
