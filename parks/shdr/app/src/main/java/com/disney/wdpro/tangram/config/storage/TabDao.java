package com.disney.wdpro.tangram.config.storage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H§@¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0007H'J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\rH§@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0097@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram/config/storage/TabDao;", "Lcom/disney/wdpro/tangram/config/storage/TangramBaseDao;", "Lcom/disney/wdpro/tangram/config/storage/TabEntity;", "getTabEntityList", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTabEntitiesFlow", "Lkotlinx/coroutines/flow/Flow;", "getTabEntityById", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletedAll", "", "insertOrUpdateTab", "", "tabEntity", "(Lcom/disney/wdpro/tangram/config/storage/TabEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TabDao extends TangramBaseDao<TabEntity> {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
        
            if (r5.insertEntity(r6, r0) == r1) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object insertOrUpdateTab(com.disney.wdpro.tangram.config.storage.TabDao r5, com.disney.wdpro.tangram.config.storage.TabEntity r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
            /*
                boolean r0 = r7 instanceof com.disney.wdpro.tangram.config.storage.TabDao.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.disney.wdpro.tangram.config.storage.TabDao$insertOrUpdateTab$1 r0 = (com.disney.wdpro.tangram.config.storage.TabDao.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.disney.wdpro.tangram.config.storage.TabDao$insertOrUpdateTab$1 r0 = new com.disney.wdpro.tangram.config.storage.TabDao$insertOrUpdateTab$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L42
                if (r2 == r4) goto L35
                if (r2 != r3) goto L2c
                kotlin.ResultKt.throwOnFailure(r7)
                goto L60
            L2c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L35:
                java.lang.Object r5 = r0.L$1
                r6 = r5
                com.disney.wdpro.tangram.config.storage.TabEntity r6 = (com.disney.wdpro.tangram.config.storage.TabEntity) r6
                java.lang.Object r5 = r0.L$0
                com.disney.wdpro.tangram.config.storage.TabDao r5 = (com.disney.wdpro.tangram.config.storage.TabDao) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L52
            L42:
                kotlin.ResultKt.throwOnFailure(r7)
                r0.L$0 = r5
                r0.L$1 = r6
                r0.label = r4
                java.lang.Object r7 = r5.deletedAll(r0)
                if (r7 != r1) goto L52
                goto L5f
            L52:
                r7 = 0
                r0.L$0 = r7
                r0.L$1 = r7
                r0.label = r3
                java.lang.Object r5 = r5.insertEntity(r6, r0)
                if (r5 != r1) goto L60
            L5f:
                return r1
            L60:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.tangram.config.storage.TabDao.DefaultImpls.insertOrUpdateTab(com.disney.wdpro.tangram.config.storage.TabDao, com.disney.wdpro.tangram.config.storage.TabEntity, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.config.storage.TabDao$insertOrUpdateTab$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.config.storage.TabDao$DefaultImpls", f = "TabDao.kt", l = {27, 28}, m = "insertOrUpdateTab")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.insertOrUpdateTab(null, null, this);
        }
    }

    Object deletedAll(Continuation continuation);

    Flow getTabEntitiesFlow();

    Object getTabEntityById(String str, Continuation continuation);

    Object getTabEntityList(Continuation continuation);

    Object insertOrUpdateTab(TabEntity tabEntity, Continuation continuation);
}
