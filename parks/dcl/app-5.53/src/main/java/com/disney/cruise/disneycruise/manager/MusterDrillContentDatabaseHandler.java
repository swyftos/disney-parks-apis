package com.disney.cruise.disneycruise.manager;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.entities.MusterDatabase;
import com.disney.cruise.disneycruise.db.entities.MusterDrill;
import com.go.disney.disneycruise.onboard.model.MusterDrillStation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillContentDatabaseHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\nJ\u0016\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0010R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/MusterDrillContentDatabaseHandler;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "", "musterDrillStation", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillStation;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillStation;)V", "dbRoom", "Lcom/disney/cruise/disneycruise/db/entities/MusterDatabase;", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteData", "", "insertData", "musterDrill", "Lcom/disney/cruise/disneycruise/db/entities/MusterDrill;", "(Lcom/disney/cruise/disneycruise/db/entities/MusterDrill;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterDrillContentDatabaseHandler extends DatabaseHandler<Boolean> {
    private MusterDatabase dbRoom;
    private final MusterDrillStation musterDrillStation;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.manager.MusterDrillContentDatabaseHandler$executeRealTransaction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusterDrillContentDatabaseHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.manager.MusterDrillContentDatabaseHandler", f = "MusterDrillContentDatabaseHandler.kt", i = {}, l = {24, 27}, m = "executeRealTransaction", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MusterDrillContentDatabaseHandler.this.executeRealTransaction(this);
        }
    }

    public MusterDrillContentDatabaseHandler(MusterDrillStation musterDrillStation) {
        super(false, null, 3, null);
        this.musterDrillStation = musterDrillStation;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (insertData(r2, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        if (deleteData(r0) == r1) goto L27;
     */
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Object executeRealTransaction(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        MusterDrillStation.MusterStation musterStation;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(true);
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(false);
        }
        ResultKt.throwOnFailure(obj);
        MusterDatabase.Companion companion = MusterDatabase.INSTANCE;
        Context applicationContext = DclApplication.getInstance().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.dbRoom = companion.getInstance(applicationContext);
        MusterDrillStation musterDrillStation = this.musterDrillStation;
        if (musterDrillStation != null && (musterStation = musterDrillStation.getMusterStation()) != null) {
            MusterDrill musterDrill = new MusterDrill(0, musterStation.getStationCode());
            anonymousClass1.label = 1;
        } else {
            anonymousClass1.label = 2;
        }
        return coroutine_suspended;
    }

    private final Object deleteData(Continuation<? super Unit> continuation) {
        MusterDatabase musterDatabase = this.dbRoom;
        if (musterDatabase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
            musterDatabase = null;
        }
        Object objDeleteMusterDrillContent = musterDatabase.musterDrillContentDao().deleteMusterDrillContent(continuation);
        return objDeleteMusterDrillContent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteMusterDrillContent : Unit.INSTANCE;
    }

    private final Object insertData(MusterDrill musterDrill, Continuation<? super Unit> continuation) {
        MusterDatabase musterDatabase = this.dbRoom;
        if (musterDatabase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
            musterDatabase = null;
        }
        Object objInsertMusterDrillContent = musterDatabase.musterDrillContentDao().insertMusterDrillContent(musterDrill, continuation);
        return objInsertMusterDrillContent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertMusterDrillContent : Unit.INSTANCE;
    }
}
