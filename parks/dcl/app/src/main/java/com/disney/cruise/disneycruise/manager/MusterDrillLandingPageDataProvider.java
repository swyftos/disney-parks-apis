package com.disney.cruise.disneycruise.manager;

import android.content.Context;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao;
import com.disney.cruise.disneycruise.db.entities.MusterDatabase;
import com.disney.cruise.disneycruise.mapper.MusterDrillLandingPageMapper;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.google.gson.JsonParseException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillLandingPageDataProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/MusterDrillLandingPageDataProvider;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "", "<init>", "()V", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusterDrillLandingPageDataProvider extends DatabaseHandler<String> {

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.manager.MusterDrillLandingPageDataProvider$executeRealTransaction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusterDrillLandingPageDataProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.manager.MusterDrillLandingPageDataProvider", f = "MusterDrillLandingPageDataProvider.kt", i = {}, l = {17}, m = "executeRealTransaction", n = {}, s = {})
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
            return MusterDrillLandingPageDataProvider.this.executeRealTransaction(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MusterDrillLandingPageDataProvider() {
        super(false, null, 3, 0 == true ? 1 : 0);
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
            MusterDatabase.Companion companion = MusterDatabase.INSTANCE;
            Context applicationContext = DclApplication.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            HomeScreenContentDao homeScreenContentDaoHomeScreenDao = companion.getInstance(applicationContext).homeScreenDao();
            anonymousClass1.label = 1;
            templateByName = homeScreenContentDaoHomeScreenDao.getTemplateByName(AnalyticsConstants.LANDING_PAGE_ENTITY_TYPE, anonymousClass1);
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
        return new MusterDrillLandingPageMapper().getLandingPage(template != null ? template.getSections() : null);
    }
}
