package com.disney.wdpro.mblecore.data.manager;

import com.disney.wdpro.mblecore.data.storage.MbleTokenEntity;
import com.disney.wdpro.mblecore.data.storage.TokenDao;
import com.disney.wdpro.mblecore.utils.AdvertisementUtils;
import com.disney.wdpro.mblecore.utils.RandomNumberUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MbleDataManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/mblecore/data/manager/MbleDataManager$UnusedTokenEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl$getRandomUnusedToken$event$1", f = "MbleDataManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MbleDataManagerImpl$getRandomUnusedToken$event$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MbleDataManager.UnusedTokenEvent>, Object> {
    int label;
    final /* synthetic */ MbleDataManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MbleDataManagerImpl$getRandomUnusedToken$event$1(MbleDataManagerImpl mbleDataManagerImpl, Continuation<? super MbleDataManagerImpl$getRandomUnusedToken$event$1> continuation) {
        super(2, continuation);
        this.this$0 = mbleDataManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MbleDataManagerImpl$getRandomUnusedToken$event$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MbleDataManager.UnusedTokenEvent> continuation) {
        return ((MbleDataManagerImpl$getRandomUnusedToken$event$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MbleDataManager.UnusedTokenEvent unusedTokenEvent = new MbleDataManager.UnusedTokenEvent();
        TokenDao tokenDao = this.this$0.getTokenDao();
        List<MbleTokenEntity> listLoadAllUnusedIds = tokenDao.loadAllUnusedIds();
        if (listLoadAllUnusedIds.isEmpty()) {
            AdvertisementUtils advertisementUtils = AdvertisementUtils.INSTANCE;
            advertisementUtils.showLog("No more unused tokens available.", this.this$0.getMbleCoreLogger());
            List<MbleTokenEntity> all = tokenDao.getAll();
            advertisementUtils.showLog("No. of unused token " + all.size() + ".", this.this$0.getMbleCoreLogger());
            if (!all.isEmpty()) {
                Iterator<MbleTokenEntity> it = all.iterator();
                while (it.hasNext()) {
                    it.next().setUsed(false);
                }
                tokenDao.updateAll(all.subList(0, all.size()));
            }
            listLoadAllUnusedIds = all;
        }
        if (!listLoadAllUnusedIds.isEmpty()) {
            int size = listLoadAllUnusedIds.size() - 1;
            int between = RandomNumberUtils.INSTANCE.getBetween(0, size);
            AdvertisementUtils advertisementUtils2 = AdvertisementUtils.INSTANCE;
            advertisementUtils2.showLog(" Token Index : " + between + ".");
            if (between >= 0 && between <= size) {
                MbleTokenEntity mbleTokenEntity = listLoadAllUnusedIds.get(between);
                unusedTokenEvent.setResult(MapsKt.hashMapOf(TuplesKt.to("token", mbleTokenEntity.getToken()), TuplesKt.to("tokenIndex", String.valueOf(between + 1)), TuplesKt.to("expirationTTL", AdvertisementUtils.timestampToDateTime$default(advertisementUtils2, mbleTokenEntity.getExpirationTTL(), null, 2, null)), TuplesKt.to("dropTTL", AdvertisementUtils.timestampToDateTime$default(advertisementUtils2, mbleTokenEntity.getDropTTL(), null, 2, null))));
                mbleTokenEntity.setUsed(true);
                tokenDao.update(mbleTokenEntity);
            }
        }
        return unusedTokenEvent;
    }
}
