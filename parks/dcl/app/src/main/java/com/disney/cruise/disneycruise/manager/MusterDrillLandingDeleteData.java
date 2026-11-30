package com.disney.cruise.disneycruise.manager;

import android.content.Context;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao;
import com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao;
import com.disney.cruise.disneycruise.db.entities.MusterDatabase;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillLandingDeleteData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/MusterDrillLandingDeleteData;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "", "<init>", "()V", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusterDrillLandingDeleteData extends DatabaseHandler<Boolean> {

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.manager.MusterDrillLandingDeleteData$executeRealTransaction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusterDrillLandingDeleteData.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.manager.MusterDrillLandingDeleteData", f = "MusterDrillLandingDeleteData.kt", i = {0, 1}, l = {15, 16, 18}, m = "executeRealTransaction", n = {"database", "database"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MusterDrillLandingDeleteData.this.executeRealTransaction(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MusterDrillLandingDeleteData() {
        super(false, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
    
        if (r6.deleteMusterDrillContent(r0) == r7) goto L27;
     */
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Object executeRealTransaction(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        MusterDatabase musterDatabase;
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
            HomeScreenContentDao homeScreenContentDaoHomeScreenDao = companion2.homeScreenDao();
            anonymousClass1.L$0 = companion2;
            anonymousClass1.label = 1;
            if (homeScreenContentDaoHomeScreenDao.deleteTemplateByName(AnalyticsConstants.LANDING_PAGE_ENTITY_TYPE, anonymousClass1) != coroutine_suspended) {
                musterDatabase = companion2;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            musterDatabase = (MusterDatabase) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i2 == 2) {
            musterDatabase = (MusterDatabase) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            musterDatabase.musterDrillFlowDao().deleteMusterDrillFlowContent();
            MusterDrillContentDao musterDrillContentDao = musterDatabase.musterDrillContentDao();
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 3;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
        HomeScreenContentDao homeScreenContentDaoHomeScreenDao2 = musterDatabase.homeScreenDao();
        anonymousClass1.L$0 = musterDatabase;
        anonymousClass1.label = 2;
        if (homeScreenContentDaoHomeScreenDao2.deleteTemplateByName("MusterDrill.LearMore", anonymousClass1) != coroutine_suspended) {
            musterDatabase.musterDrillFlowDao().deleteMusterDrillFlowContent();
            MusterDrillContentDao musterDrillContentDao2 = musterDatabase.musterDrillContentDao();
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 3;
        }
        return coroutine_suspended;
    }
}
