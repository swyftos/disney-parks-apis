package com.disney.wdpro.mstemplate.ui.cutsame;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyImages$1$1", f = "CutCompileActivity.kt", l = {316, 335}, m = "invokeSuspend")
final class CutCompileActivity$verifyImages$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $it;
    final /* synthetic */ List<String> $savedPaths;
    final /* synthetic */ Integer $videoTemplateContentCheckMaxCount;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ CutCompileActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CutCompileActivity$verifyImages$1$1(List<String> list, int i, Integer num, CutCompileActivity cutCompileActivity, Continuation continuation) {
        super(2, continuation);
        this.$savedPaths = list;
        this.$it = i;
        this.$videoTemplateContentCheckMaxCount = num;
        this.this$0 = cutCompileActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CutCompileActivity$verifyImages$1$1 cutCompileActivity$verifyImages$1$1 = new CutCompileActivity$verifyImages$1$1(this.$savedPaths, this.$it, this.$videoTemplateContentCheckMaxCount, this.this$0, continuation);
        cutCompileActivity$verifyImages$1$1.L$0 = obj;
        return cutCompileActivity$verifyImages$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CutCompileActivity$verifyImages$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0085  */
    /* JADX WARN: Code duplicated, block: B:15:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:16:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:20:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:25:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:26:0x0103  */
    /* JADX WARN: Code duplicated, block: B:29:0x010d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0133  */
    /* JADX WARN: Code duplicated, block: B:38:0x0150  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0133 -> B:33:0x013b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileActivity$verifyImages$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
