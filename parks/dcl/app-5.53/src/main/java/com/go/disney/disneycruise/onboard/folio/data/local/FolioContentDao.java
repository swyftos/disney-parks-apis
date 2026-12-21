package com.go.disney.disneycruise.onboard.folio.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FolioContentDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0097@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\bJ\u0010\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000bH'J\u0010\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\rH'J\u000e\u0010\u000e\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioContentDao;", "", "<init>", "()V", "setContent", "", "content", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "(Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertContent", "getContent", "Landroidx/lifecycle/LiveData;", "getContentAsFlow", "Lkotlinx/coroutines/flow/Flow;", "deleteContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFolioContentDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioContentDao.kt\ncom/go/disney/disneycruise/onboard/folio/data/local/FolioContentDao\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
public abstract class FolioContentDao {

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.folio.data.local.FolioContentDao$setContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: FolioContentDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.data.local.FolioContentDao", f = "FolioContentDao.kt", i = {0, 0}, l = {23, 24}, m = "setContent$suspendImpl", n = {"$this", "content"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FolioContentDao.setContent$suspendImpl(FolioContentDao.this, null, this);
        }
    }

    public abstract Object deleteContent(Continuation<? super Unit> continuation);

    public abstract LiveData<FolioContent> getContent();

    public abstract Flow<FolioContent> getContentAsFlow();

    public abstract Object insertContent(FolioContent folioContent, Continuation<? super Unit> continuation);

    public Object setContent(FolioContent folioContent, Continuation<? super Unit> continuation) {
        return setContent$suspendImpl(this, folioContent, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r5.insertContent(r6, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object setContent$suspendImpl(FolioContentDao folioContentDao, FolioContent folioContent, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = folioContentDao.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = folioContentDao.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = folioContentDao;
            anonymousClass1.L$1 = folioContent;
            anonymousClass1.label = 1;
            if (folioContentDao.deleteContent(anonymousClass1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            folioContent = (FolioContent) anonymousClass1.L$1;
            folioContentDao = (FolioContentDao) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        if (folioContent != null) {
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 2;
        }
        return Unit.INSTANCE;
    }
}
