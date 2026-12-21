package com.disney.cruise.disneycruise.manager;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.dao.MusterDrillRefreshDataDao;
import com.disney.cruise.disneycruise.db.entities.MusterDatabase;
import com.disney.cruise.disneycruise.db.entities.RefreshData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillRefreshHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/MusterDrillRefreshHandler;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "", "refreshLanding", "refreshDashboard", "<init>", "(ZZ)V", "dbRoom", "Lcom/disney/cruise/disneycruise/db/entities/MusterDatabase;", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterDrillRefreshHandler extends DatabaseHandler<Boolean> {
    private MusterDatabase dbRoom;
    private final boolean refreshDashboard;
    private final boolean refreshLanding;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.manager.MusterDrillRefreshHandler$executeRealTransaction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusterDrillRefreshHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.manager.MusterDrillRefreshHandler", f = "MusterDrillRefreshHandler.kt", i = {}, l = {17}, m = "executeRealTransaction", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MusterDrillRefreshHandler.this.executeRealTransaction(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MusterDrillRefreshHandler() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public MusterDrillRefreshHandler(boolean z, boolean z2) {
        super(false, null, 3, null);
        this.refreshLanding = z;
        this.refreshDashboard = z2;
    }

    public /* synthetic */ MusterDrillRefreshHandler(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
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
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MusterDatabase.Companion companion = MusterDatabase.INSTANCE;
            Context applicationContext = DclApplication.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            MusterDatabase companion2 = companion.getInstance(applicationContext);
            this.dbRoom = companion2;
            if (companion2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
                companion2 = null;
            }
            MusterDrillRefreshDataDao musterDrillRefreshDataDao = companion2.musterDrillRefreshDataDao();
            RefreshData refreshData = new RefreshData();
            refreshData.setRefreshLanding(Boxing.boxBoolean(this.refreshLanding));
            refreshData.setRefreshDashboard(Boxing.boxBoolean(this.refreshDashboard));
            anonymousClass1.label = 1;
            if (musterDrillRefreshDataDao.insertRefreshData(refreshData, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
    }
}
