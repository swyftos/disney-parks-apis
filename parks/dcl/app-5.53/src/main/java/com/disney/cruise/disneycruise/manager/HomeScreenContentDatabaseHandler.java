package com.disney.cruise.disneycruise.manager;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.db.entities.MusterDatabase;
import com.disney.cruise.disneycruise.mapper.BookablesMapper;
import com.disney.cruise.disneycruise.mapper.DisneyUnchartedAdventureMapper;
import com.disney.cruise.disneycruise.mapper.MagicBandPlusMapper;
import com.disney.cruise.disneycruise.mapper.MusterDrillMapper;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeScreenContentDatabaseHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0002\u0010\u001dR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/HomeScreenContentDatabaseHandler;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "", "homeScreenContent", "Lcom/go/disney/disneycruise/home/HomeScreenContent;", "<init>", "(Lcom/go/disney/disneycruise/home/HomeScreenContent;)V", "dbRoom", "Lcom/disney/cruise/disneycruise/db/DCLDatabase;", "musterDB", "Lcom/disney/cruise/disneycruise/db/entities/MusterDatabase;", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMusterDrill", "", "musterDrillContent", "Lcom/go/disney/disneycruise/home/HomeScreenContent$MusterDrillContent;", "(Lcom/go/disney/disneycruise/home/HomeScreenContent$MusterDrillContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertBookable", "bookables", "Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables;", "(Lcom/go/disney/disneycruise/home/HomeScreenContent$Bookables;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDisneyUnchartedAdventure", "disneyUnchartedAdventure", "Lcom/go/disney/disneycruise/home/HomeScreenContent$DisneyUnchartedAdventure;", "(Lcom/go/disney/disneycruise/home/HomeScreenContent$DisneyUnchartedAdventure;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMagicBandPlus", "magicBandPlus", "Lcom/go/disney/disneycruise/home/HomeScreenContent$MagicBand;", "(Lcom/go/disney/disneycruise/home/HomeScreenContent$MagicBand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class HomeScreenContentDatabaseHandler extends DatabaseHandler<Boolean> {
    private DCLDatabase dbRoom;
    private final HomeScreenContent homeScreenContent;
    private MusterDatabase musterDB;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.manager.HomeScreenContentDatabaseHandler$executeRealTransaction$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomeScreenContentDatabaseHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.manager.HomeScreenContentDatabaseHandler", f = "HomeScreenContentDatabaseHandler.kt", i = {0, 1, 2}, l = {30, 31, 32, 33}, m = "executeRealTransaction", n = {"this", "this", "this"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeScreenContentDatabaseHandler.this.executeRealTransaction(this);
        }
    }

    public HomeScreenContentDatabaseHandler(HomeScreenContent homeScreenContent) {
        super(false, null, 3, null);
        this.homeScreenContent = homeScreenContent;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0099 A[PHI: r8
  0x0099: PHI (r8v2 'this' com.disney.cruise.disneycruise.manager.HomeScreenContentDatabaseHandler) = 
  (r8v1 'this' com.disney.cruise.disneycruise.manager.HomeScreenContentDatabaseHandler)
  (r8v9 'this' com.disney.cruise.disneycruise.manager.HomeScreenContentDatabaseHandler)
 binds: [B:26:0x0096, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa A[PHI: r8
  0x00aa: PHI (r8v3 'this' com.disney.cruise.disneycruise.manager.HomeScreenContentDatabaseHandler) = 
  (r8v2 'this' com.disney.cruise.disneycruise.manager.HomeScreenContentDatabaseHandler)
  (r8v11 'this' com.disney.cruise.disneycruise.manager.HomeScreenContentDatabaseHandler)
 binds: [B:29:0x00a7, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b9, code lost:
    
        if (r8.insertMagicBandPlus(r9, r0) == r1) goto L33;
     */
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Object executeRealTransaction(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        HomeScreenContent.MusterDrillContent musterDrill;
        HomeScreenContent.DisneyUnchartedAdventure disneyUnchartedAdventure;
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
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MusterDatabase.Companion companion = MusterDatabase.INSTANCE;
            Context applicationContext = DclApplication.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.musterDB = companion.getInstance(applicationContext);
            this.dbRoom = DCLDatabaseManager.getInstance().getBackDB();
            HomeScreenContent homeScreenContent = this.homeScreenContent;
            if (homeScreenContent != null) {
                HomeScreenContent.Bookables bookables = homeScreenContent.getBookables();
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                if (insertBookable(bookables, anonymousClass1) != coroutine_suspended) {
                    musterDrill = this.homeScreenContent.getMusterDrill();
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 2;
                    if (this.insertMusterDrill(musterDrill, anonymousClass1) != coroutine_suspended) {
                        disneyUnchartedAdventure = this.homeScreenContent.getDisneyUnchartedAdventure();
                        anonymousClass1.L$0 = this;
                        anonymousClass1.label = 3;
                        if (this.insertDisneyUnchartedAdventure(disneyUnchartedAdventure, anonymousClass1) != coroutine_suspended) {
                            HomeScreenContent.MagicBand magicBand = this.homeScreenContent.getMagicBand();
                            anonymousClass1.L$0 = null;
                            anonymousClass1.label = 4;
                        }
                    }
                }
                return coroutine_suspended;
            }
            z = false;
            return Boxing.boxBoolean(z);
        }
        if (i2 == 1) {
            this = (HomeScreenContentDatabaseHandler) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            musterDrill = this.homeScreenContent.getMusterDrill();
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 2;
            if (this.insertMusterDrill(musterDrill, anonymousClass1) != coroutine_suspended) {
                disneyUnchartedAdventure = this.homeScreenContent.getDisneyUnchartedAdventure();
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 3;
                if (this.insertDisneyUnchartedAdventure(disneyUnchartedAdventure, anonymousClass1) != coroutine_suspended) {
                    HomeScreenContent.MagicBand magicBand2 = this.homeScreenContent.getMagicBand();
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 4;
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 2) {
            this = (HomeScreenContentDatabaseHandler) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            disneyUnchartedAdventure = this.homeScreenContent.getDisneyUnchartedAdventure();
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 3;
            if (this.insertDisneyUnchartedAdventure(disneyUnchartedAdventure, anonymousClass1) != coroutine_suspended) {
                HomeScreenContent.MagicBand magicBand3 = this.homeScreenContent.getMagicBand();
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 4;
            }
            return coroutine_suspended;
        }
        if (i2 == 3) {
            this = (HomeScreenContentDatabaseHandler) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            HomeScreenContent.MagicBand magicBand4 = this.homeScreenContent.getMagicBand();
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 4;
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(z);
    }

    private final Object insertMusterDrill(HomeScreenContent.MusterDrillContent musterDrillContent, Continuation<? super Unit> continuation) {
        MusterDrillMapper musterDrillMapper = new MusterDrillMapper();
        String json = GsonInstrumentation.toJson(new Gson(), musterDrillContent);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Template template = musterDrillMapper.getTemplate(json);
        MusterDatabase musterDatabase = this.musterDB;
        if (musterDatabase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musterDB");
            musterDatabase = null;
        }
        Object objInsertTemplate = musterDatabase.homeScreenDao().insertTemplate(template, continuation);
        return objInsertTemplate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertTemplate : Unit.INSTANCE;
    }

    private final Object insertBookable(HomeScreenContent.Bookables bookables, Continuation<? super Unit> continuation) {
        BookablesMapper bookablesMapper = new BookablesMapper();
        String json = GsonInstrumentation.toJson(new Gson(), bookables);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Template template = bookablesMapper.getTemplate(json);
        DCLDatabase dCLDatabase = this.dbRoom;
        if (dCLDatabase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
            dCLDatabase = null;
        }
        Object objInsertTemplate = dCLDatabase.homeScreenContentDao().insertTemplate(template, continuation);
        return objInsertTemplate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertTemplate : Unit.INSTANCE;
    }

    private final Object insertDisneyUnchartedAdventure(HomeScreenContent.DisneyUnchartedAdventure disneyUnchartedAdventure, Continuation<? super Unit> continuation) {
        DisneyUnchartedAdventureMapper disneyUnchartedAdventureMapper = new DisneyUnchartedAdventureMapper();
        String json = GsonInstrumentation.toJson(new Gson(), disneyUnchartedAdventure);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Template template = disneyUnchartedAdventureMapper.getTemplate(json);
        DCLDatabase dCLDatabase = this.dbRoom;
        if (dCLDatabase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
            dCLDatabase = null;
        }
        Object objInsertTemplate = dCLDatabase.homeScreenContentDao().insertTemplate(template, continuation);
        return objInsertTemplate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertTemplate : Unit.INSTANCE;
    }

    private final Object insertMagicBandPlus(HomeScreenContent.MagicBand magicBand, Continuation<? super Unit> continuation) {
        MagicBandPlusMapper magicBandPlusMapper = new MagicBandPlusMapper();
        String json = GsonInstrumentation.toJson(new Gson(), magicBand);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Template template = magicBandPlusMapper.getTemplate(json);
        DCLDatabase dCLDatabase = this.dbRoom;
        if (dCLDatabase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
            dCLDatabase = null;
        }
        Object objInsertTemplate = dCLDatabase.homeScreenContentDao().insertTemplate(template, continuation);
        return objInsertTemplate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertTemplate : Unit.INSTANCE;
    }
}
