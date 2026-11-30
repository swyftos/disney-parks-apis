package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$cardsReadyToProcess$1$3", f = "OrionPamOneClickViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {607, 619, 620}, m = "invokeSuspend", n = {"$this$any$iv", "element$iv", "it", "$i$f$any", "$i$a$-any-OrionPamOneClickViewModel$cardsReadyToProcess$1$3$isOntario$1", "it", "isOntario", "$i$a$-let-OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1", "it", "email", "isOntario", "$i$a$-let-OrionPamOneClickViewModel$cardsReadyToProcess$1$3$1"}, s = {"L$0", "L$3", "L$4", "I$0", "I$1", "L$3", "I$0", "I$1", "L$3", "L$4", "I$0", "I$1"}, v = 1)
@SourceDebugExtension({"SMAP\nOrionPamOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$cardsReadyToProcess$1$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,967:1\n1761#2,3:968\n1573#2:971\n1604#2,4:972\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$cardsReadyToProcess$1$3\n*L\n606#1:968,3\n642#1:971\n642#1:972,4\n*E\n"})
final class OrionPamOneClickViewModel$cardsReadyToProcess$1$3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<BasicCardDetails> $cards;
    final /* synthetic */ OrionPamOneClickPaymentScreenContent $content;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ OrionPamOneClickViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionPamOneClickViewModel$cardsReadyToProcess$1$3(List<BasicCardDetails> list, OrionPamOneClickViewModel orionPamOneClickViewModel, OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, Continuation<? super OrionPamOneClickViewModel$cardsReadyToProcess$1$3> continuation) {
        super(2, continuation);
        this.$cards = list;
        this.this$0 = orionPamOneClickViewModel;
        this.$content = orionPamOneClickPaymentScreenContent;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionPamOneClickViewModel$cardsReadyToProcess$1$3(this.$cards, this.this$0, this.$content, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:47:0x0128  */
    /* JADX WARN: Code duplicated, block: B:48:0x0129  */
    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ce, code lost:
    
        if (r12 == r1) goto L54;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ce -> B:32:0x00d2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$cardsReadyToProcess$1$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
