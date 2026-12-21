package com.disney.cruise.disneycruise.feature.magicband.repositories;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao;
import com.disney.cruise.disneycruise.db.entities.MagicBandGuideDatabase;
import com.disney.cruise.disneycruise.manager.DatabaseHandler;
import com.disney.cruise.disneycruise.mapper.MagicBandGuidePageMapper;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository;
import com.go.disney.disneycruise.onboard.model.MagicBandGuidePageResponse;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import io.flutter.Build;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: MagicBandGuideRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0016\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u0017\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/magicband/repositories/MagicBandGuideRepository;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "", "magicBandGuideManager", "Lcom/go/disney/disneycruise/onboard/data/magicband/MagicBandGuideApiRepository;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/magicband/MagicBandGuideApiRepository;)V", "dbRoom", "Lcom/disney/cruise/disneycruise/db/entities/MagicBandGuideDatabase;", "fetchMagicBandGuideContent", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMagicBandGuideData", "", "listener", "Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;", "storeMagicBandGuideContent", "response", "Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse;", "(Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeTransaction", "landingContent", "executeRealTransaction", "insertLanding", "Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse$Landing;", "(Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse$Landing;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class MagicBandGuideRepository extends DatabaseHandler<String> {
    private MagicBandGuideDatabase dbRoom;
    private final MagicBandGuideApiRepository magicBandGuideManager;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository$executeRealTransaction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MagicBandGuideRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository", f = "MagicBandGuideRepository.kt", i = {}, l = {70}, m = "executeRealTransaction", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandGuideRepository.this.executeRealTransaction(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository$executeTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandGuideRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository", f = "MagicBandGuideRepository.kt", i = {0}, l = {61}, m = "executeTransaction", n = {"success"}, s = {"L$0"})
    static final class C02741 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02741(Continuation<? super C02741> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandGuideRepository.this.executeTransaction(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository$fetchMagicBandGuideContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandGuideRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository", f = "MagicBandGuideRepository.kt", i = {0}, l = {Build.API_LEVELS.API_35, 37}, m = "fetchMagicBandGuideContent", n = {"this"}, s = {"L$0"})
    static final class C02751 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02751(Continuation<? super C02751> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandGuideRepository.this.fetchMagicBandGuideContent(this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public MagicBandGuideRepository(MagicBandGuideApiRepository magicBandGuideApiRepository) {
        Intrinsics.checkNotNullParameter(magicBandGuideApiRepository, "magicBandGuideManager");
        CoroutineDispatcher coroutineDispatcher = null;
        super(false, coroutineDispatcher, 3, coroutineDispatcher);
        this.magicBandGuideManager = magicBandGuideApiRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchMagicBandGuideContent(Continuation<? super Boolean> continuation) {
        C02751 c02751;
        if (continuation instanceof C02751) {
            c02751 = (C02751) continuation;
            int i = c02751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02751.label = i - Integer.MIN_VALUE;
            } else {
                c02751 = new C02751(continuation);
            }
        } else {
            c02751 = new C02751(continuation);
        }
        Object objFetchMagicBandGuide = c02751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02751.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchMagicBandGuide);
            MagicBandGuideApiRepository magicBandGuideApiRepository = this.magicBandGuideManager;
            c02751.L$0 = this;
            c02751.label = 1;
            objFetchMagicBandGuide = magicBandGuideApiRepository.fetchMagicBandGuide(c02751);
            if (objFetchMagicBandGuide != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFetchMagicBandGuide);
            return objFetchMagicBandGuide;
        }
        this = (MagicBandGuideRepository) c02751.L$0;
        ResultKt.throwOnFailure(objFetchMagicBandGuide);
        MagicBandGuidePageResponse magicBandGuidePageResponse = (MagicBandGuidePageResponse) objFetchMagicBandGuide;
        if (magicBandGuidePageResponse != null) {
            c02751.L$0 = null;
            c02751.label = 2;
            Object objStoreMagicBandGuideContent = this.storeMagicBandGuideContent(magicBandGuidePageResponse, c02751);
            return objStoreMagicBandGuideContent == coroutine_suspended ? coroutine_suspended : objStoreMagicBandGuideContent;
        }
        return Boxing.boxBoolean(false);
    }

    public final void getMagicBandGuideData(DatabaseCallback<String> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        executeTransaction(listener);
    }

    private final Object storeMagicBandGuideContent(MagicBandGuidePageResponse magicBandGuidePageResponse, Continuation<? super Boolean> continuation) {
        return executeTransaction(magicBandGuidePageResponse, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeTransaction(MagicBandGuidePageResponse magicBandGuidePageResponse, Continuation<? super Boolean> continuation) {
        C02741 c02741;
        Ref.BooleanRef booleanRef;
        if (continuation instanceof C02741) {
            c02741 = (C02741) continuation;
            int i = c02741.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02741.label = i - Integer.MIN_VALUE;
            } else {
                c02741 = new C02741(continuation);
            }
        } else {
            c02741 = new C02741(continuation);
        }
        Object obj = c02741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02741.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            MagicBandGuideDatabase.Companion companion = MagicBandGuideDatabase.INSTANCE;
            Context applicationContext = DclApplication.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.dbRoom = companion.getInstance(applicationContext);
            MagicBandGuidePageResponse.Landing magicBandGuide = magicBandGuidePageResponse != null ? magicBandGuidePageResponse.getMagicBandGuide() : null;
            c02741.L$0 = booleanRef2;
            c02741.label = 1;
            if (insertLanding(magicBandGuide, c02741) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) c02741.L$0;
            ResultKt.throwOnFailure(obj);
        }
        booleanRef.element = true;
        return Boxing.boxBoolean(true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super String> continuation) throws JsonParseException {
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
        Object templateByName = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(templateByName);
            MagicBandGuideDatabase.Companion companion = MagicBandGuideDatabase.INSTANCE;
            Context applicationContext = DclApplication.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            HomeScreenContentDao homeScreenContentDaoHomeScreenDao = companion.getInstance(applicationContext).homeScreenDao();
            anonymousClass1.label = 1;
            templateByName = homeScreenContentDaoHomeScreenDao.getTemplateByName("GuidePage", anonymousClass1);
            if (templateByName == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(templateByName);
        }
        Template template = (Template) templateByName;
        return new MagicBandGuidePageMapper().getLandingPage(template != null ? template.getSections() : null);
    }

    private final Object insertLanding(MagicBandGuidePageResponse.Landing landing, Continuation<? super Unit> continuation) {
        MagicBandGuideDatabase magicBandGuideDatabase = null;
        if (landing != null) {
            MagicBandGuidePageMapper magicBandGuidePageMapper = new MagicBandGuidePageMapper();
            String json = GsonInstrumentation.toJson(new Gson(), landing);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            Template template = magicBandGuidePageMapper.getTemplate(json);
            MagicBandGuideDatabase magicBandGuideDatabase2 = this.dbRoom;
            if (magicBandGuideDatabase2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
            } else {
                magicBandGuideDatabase = magicBandGuideDatabase2;
            }
            Object objInsertTemplate = magicBandGuideDatabase.homeScreenDao().insertTemplate(template, continuation);
            return objInsertTemplate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertTemplate : Unit.INSTANCE;
        }
        MagicBandGuideDatabase magicBandGuideDatabase3 = this.dbRoom;
        if (magicBandGuideDatabase3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
        } else {
            magicBandGuideDatabase = magicBandGuideDatabase3;
        }
        HomeScreenContentDao homeScreenContentDaoHomeScreenDao = magicBandGuideDatabase.homeScreenDao();
        Template template2 = new Template();
        template2.setId(10109);
        template2.setCode("00000038");
        template2.setName("GuidePage");
        template2.setSections(new JsonArray());
        Object objInsertTemplate2 = homeScreenContentDaoHomeScreenDao.insertTemplate(template2, continuation);
        return objInsertTemplate2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertTemplate2 : Unit.INSTANCE;
    }
}
