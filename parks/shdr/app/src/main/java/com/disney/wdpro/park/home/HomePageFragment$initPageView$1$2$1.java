package com.disney.wdpro.park.home;

import com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.park.home.HomePageFragment$initPageView$1$2$1", f = "HomePageFragment.kt", l = {119, 123}, m = "invokeSuspend")
final class HomePageFragment$initPageView$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SecondFloorRefreshLayout $this_apply;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ HomePageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomePageFragment$initPageView$1$2$1(HomePageFragment homePageFragment, SecondFloorRefreshLayout secondFloorRefreshLayout, Continuation continuation) {
        super(2, continuation);
        this.this$0 = homePageFragment;
        this.$this_apply = secondFloorRefreshLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomePageFragment$initPageView$1$2$1(this.this$0, this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomePageFragment$initPageView$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(200, r8) == r0) goto L21;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 200(0xc8, double:9.9E-322)
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L2a
            if (r1 == r5) goto L1e
            if (r1 != r4) goto L15
            kotlin.ResultKt.throwOnFailure(r9)
            goto L65
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1e:
            java.lang.Object r1 = r8.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r5 = r8.L$0
            com.disney.wdpro.park.home.HomePageFragment r5 = (com.disney.wdpro.park.home.HomePageFragment) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4b
        L2a:
            kotlin.ResultKt.throwOnFailure(r9)
            com.disney.wdpro.park.home.HomePageFragment r9 = r8.this$0
            com.disney.wdpro.tangram.config.model.RouteData r9 = com.disney.wdpro.park.home.HomePageFragment.access$getRouteData$p(r9)
            if (r9 == 0) goto L58
            java.lang.String r1 = r9.getPath()
            if (r1 == 0) goto L58
            com.disney.wdpro.park.home.HomePageFragment r9 = r8.this$0
            r8.L$0 = r9
            r8.L$1 = r1
            r8.label = r5
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r2, r8)
            if (r5 != r0) goto L4a
            goto L64
        L4a:
            r5 = r9
        L4b:
            com.disney.wdpro.park.tangram.support.RouterUtil r9 = com.disney.wdpro.park.tangram.support.RouterUtil.INSTANCE
            androidx.fragment.app.FragmentActivity r7 = r5.getActivity()
            android.content.Intent r9 = r9.getRouterClickIntent(r7, r1)
            r5.startActivity(r9)
        L58:
            r8.L$0 = r6
            r8.L$1 = r6
            r8.label = r4
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r2, r8)
            if (r9 != r0) goto L65
        L64:
            return r0
        L65:
            com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout r9 = r8.$this_apply
            r9.changeLoadViewVisible()
            com.disney.wdpro.park.home.HomePageFragment r8 = r8.this$0
            com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout r8 = com.disney.wdpro.park.home.HomePageFragment.access$getRefreshLayout$p(r8)
            if (r8 != 0) goto L79
            java.lang.String r8 = "refreshLayout"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            goto L7a
        L79:
            r6 = r8
        L7a:
            r6.resetToStart()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.park.home.HomePageFragment$initPageView$1$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
