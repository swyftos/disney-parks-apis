package com.disney.cruise.disneycruise.feature.magicband.repositories;

import android.content.Context;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao;
import com.disney.cruise.disneycruise.db.entities.MagicBandGuideDatabase;
import com.disney.cruise.disneycruise.manager.DatabaseHandler;
import com.disney.cruise.disneycruise.mapper.MagicBandGuidePageMapper;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.go.disney.disneycruise.onboard.data.magicband.MagicBandGuideApiRepository;
import com.go.disney.disneycruise.onboard.model.MagicBandGuidePageResponse;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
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
import org.jivesoftware.smack.sasl.packet.SaslNonza;

/* JADX INFO: compiled from: MagicBandGuideRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0016\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u0017\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/magicband/repositories/MagicBandGuideRepository;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "", "magicBandGuideManager", "Lcom/go/disney/disneycruise/onboard/data/magicband/MagicBandGuideApiRepository;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/magicband/MagicBandGuideApiRepository;)V", "dbRoom", "Lcom/disney/cruise/disneycruise/db/entities/MagicBandGuideDatabase;", "fetchMagicBandGuideContent", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMagicBandGuideData", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/cruise/disneycruise/restclient/DatabaseCallback;", "storeMagicBandGuideContent", SaslNonza.Response.ELEMENT, "Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse;", "(Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeTransaction", "landingContent", "executeRealTransaction", "insertLanding", "Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse$Landing;", "(Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse$Landing;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
public final class MagicBandGuideRepository extends DatabaseHandler<String> {
    private MagicBandGuideDatabase dbRoom;
    private final MagicBandGuideApiRepository magicBandGuideManager;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository$executeRealTransaction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MagicBandGuideRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository", f = "MagicBandGuideRepository.kt", i = {}, l = {70}, m = "executeRealTransaction", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandGuideRepository.this.executeRealTransaction(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository$executeTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandGuideRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository", f = "MagicBandGuideRepository.kt", i = {0}, l = {61}, m = "executeTransaction", n = {"success"}, s = {"L$0"})
    static final class C11531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11531(Continuation<? super C11531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandGuideRepository.this.executeTransaction(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository$fetchMagicBandGuideContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MagicBandGuideRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository", f = "MagicBandGuideRepository.kt", i = {0}, l = {35, 37}, m = "fetchMagicBandGuideContent", n = {"this"}, s = {"L$0"})
    static final class C11541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11541(Continuation<? super C11541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MagicBandGuideRepository.this.fetchMagicBandGuideContent(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @Inject
    public MagicBandGuideRepository(MagicBandGuideApiRepository magicBandGuideManager) {
        super(false, null, 3, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(magicBandGuideManager, "magicBandGuideManager");
        this.magicBandGuideManager = magicBandGuideManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchMagicBandGuideContent(Continuation<? super Boolean> continuation) {
        C11541 c11541;
        if (continuation instanceof C11541) {
            c11541 = (C11541) continuation;
            int i = c11541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c11541.label = i - Integer.MIN_VALUE;
            } else {
                c11541 = new C11541(continuation);
            }
        } else {
            c11541 = new C11541(continuation);
        }
        Object objFetchMagicBandGuide = c11541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c11541.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchMagicBandGuide);
            MagicBandGuideApiRepository magicBandGuideApiRepository = this.magicBandGuideManager;
            c11541.L$0 = this;
            c11541.label = 1;
            objFetchMagicBandGuide = magicBandGuideApiRepository.fetchMagicBandGuide(c11541);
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
        this = (MagicBandGuideRepository) c11541.L$0;
        ResultKt.throwOnFailure(objFetchMagicBandGuide);
        MagicBandGuidePageResponse magicBandGuidePageResponse = (MagicBandGuidePageResponse) objFetchMagicBandGuide;
        if (magicBandGuidePageResponse != null) {
            c11541.L$0 = null;
            c11541.label = 2;
            Object objStoreMagicBandGuideContent = this.storeMagicBandGuideContent(magicBandGuidePageResponse, c11541);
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
        C11531 c11531;
        Ref.BooleanRef booleanRef;
        if (continuation instanceof C11531) {
            c11531 = (C11531) continuation;
            int i = c11531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c11531.label = i - Integer.MIN_VALUE;
            } else {
                c11531 = new C11531(continuation);
            }
        } else {
            c11531 = new C11531(continuation);
        }
        Object obj = c11531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c11531.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            MagicBandGuideDatabase.Companion companion = MagicBandGuideDatabase.INSTANCE;
            Context applicationContext = DclApplication.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.dbRoom = companion.getInstance(applicationContext);
            MagicBandGuidePageResponse.Landing magicBandGuide = magicBandGuidePageResponse != null ? magicBandGuidePageResponse.getMagicBandGuide() : null;
            c11531.L$0 = booleanRef2;
            c11531.label = 1;
            if (insertLanding(magicBandGuide, c11531) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) c11531.L$0;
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
