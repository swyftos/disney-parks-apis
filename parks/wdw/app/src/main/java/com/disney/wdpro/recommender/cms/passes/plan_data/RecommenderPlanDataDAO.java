package com.disney.wdpro.recommender.cms.passes.plan_data;

import android.annotation.SuppressLint;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.RecommenderCMSException;
import com.disney.wdpro.recommender.cms.database.RecommenderDocumentDeserializer;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.RecommenderPlanDataData;
import com.disney.wdpro.recommender.cms.di.RecommenderExpDocumentId;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.google.gson.Gson;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \"2\u00020\u0001:\u0001\"BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0083@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0097@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataDAO;", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataRepository;", "Lcom/google/gson/Gson;", "gson", "", "expContentId", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData;", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;", "mapper", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/google/gson/Gson;Ljava/lang/String;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "privateDatabaseName", "Lcom/disney/wdpro/dash/couchbase/w;", "tryGetDatabase", "(Lcom/disney/wdpro/dash/couchbase/m;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocumentId", "()Ljava/lang/String;", "Lkotlin/Result;", "getPlanData-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlanData", "Lcom/google/gson/Gson;", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/dash/couchbase/m;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderPlanDataDAO implements RecommenderPlanDataRepository {

    @NotNull
    private static final String PLAN_DATA_DOCUMENT = "plan-data";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final m dbManager;

    @NotNull
    private final String expContentId;

    @NotNull
    private final Gson gson;

    @NotNull
    private final ModelMapper<RecommenderPlanDataData, RecommenderPlanDataContent> mapper;

    @NotNull
    private final n parkAppConfiguration;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataDAO$tryGetDatabase$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataDAO", f = "RecommenderPlanDataDAO.kt", i = {0, 0, 0, 0, 0}, l = {PriorityOrderConstantsGenieCards.NON_STANDARD_ADR_AGSR_MULTIPLE_EXP_ORDER_LEVEL}, m = "tryGetDatabase", n = {"dbManager", "privateDatabaseName", "privateDatabase", "it", "$i$a$-repeat-RecommenderPlanDataDAO$tryGetDatabase$2"}, s = {"L$0", "L$1", "L$2", "I$2", "I$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommenderPlanDataDAO.this.tryGetDatabase(null, null, this);
        }
    }

    @Inject
    public RecommenderPlanDataDAO(@NotNull Gson gson, @RecommenderExpDocumentId @NotNull String str, @NotNull n nVar, @NotNull ModelMapper<RecommenderPlanDataData, RecommenderPlanDataContent> modelMapper, @NotNull m mVar, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(str, "expContentId");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(mVar, "dbManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.gson = gson;
        this.expContentId = str;
        this.parkAppConfiguration = nVar;
        this.mapper = modelMapper;
        this.dbManager = mVar;
        this.authenticationManager = authenticationManager;
    }

    private final String getDocumentId() {
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        return userSwid + RecommenderConstants.POINT + this.expContentId + PLAN_DATA_DOCUMENT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0072 -> B:22:0x0075). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @android.annotation.SuppressLint({"VisibleForTests"})
    public final java.lang.Object tryGetDatabase(com.disney.wdpro.dash.couchbase.m r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.disney.wdpro.dash.couchbase.w> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataDAO.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataDAO$tryGetDatabase$1 r0 = (com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataDAO.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataDAO$tryGetDatabase$1 r0 = new com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataDAO$tryGetDatabase$1
            r0.<init>(r9)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L46
            if (r1 != r3) goto L3e
            int r7 = r0.I$1
            int r8 = r0.I$0
            java.lang.Object r1 = r0.L$2
            com.disney.wdpro.dash.couchbase.w r1 = (com.disney.wdpro.dash.couchbase.w) r1
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r0.L$0
            com.disney.wdpro.dash.couchbase.m r4 = (com.disney.wdpro.dash.couchbase.m) r4
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r1
            r1 = r0
            r0 = r6
            r6 = r4
            goto L75
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = 5
            r1 = r0
            r0 = r8
            r8 = r6
            r6 = r7
            r7 = r2
        L4f:
            if (r7 >= r8) goto L77
            com.disney.wdpro.dash.couchbase.w r4 = r6.e(r0)
            if (r4 == 0) goto L58
            return r4
        L58:
            r1.L$0 = r6
            r1.L$1 = r0
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r1.L$2 = r4
            r1.I$0 = r8
            r1.I$1 = r7
            r1.I$2 = r7
            r1.I$3 = r2
            r1.label = r3
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r4 = kotlinx.coroutines.z0.b(r4, r1)
            if (r4 != r9) goto L75
            return r9
        L75:
            int r7 = r7 + r3
            goto L4f
        L77:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataDAO.tryGetDatabase(com.disney.wdpro.dash.couchbase.m, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataRepository
    @SuppressLint({"VisibleForTests"})
    @Nullable
    /* JADX INFO: renamed from: getPlanData-IoAF18A, reason: not valid java name */
    public Object mo20getPlanDataIoAF18A(@NotNull Continuation<? super Result<RecommenderPlanDataContent>> continuation) {
        RecommenderPlanDataDAO$getPlanData$1 recommenderPlanDataDAO$getPlanData$1;
        RecommenderPlanDataContent recommenderPlanDataContent;
        if (continuation instanceof RecommenderPlanDataDAO$getPlanData$1) {
            recommenderPlanDataDAO$getPlanData$1 = (RecommenderPlanDataDAO$getPlanData$1) continuation;
            int i = recommenderPlanDataDAO$getPlanData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommenderPlanDataDAO$getPlanData$1.label = i - Integer.MIN_VALUE;
            } else {
                recommenderPlanDataDAO$getPlanData$1 = new RecommenderPlanDataDAO$getPlanData$1(this, continuation);
            }
        } else {
            recommenderPlanDataDAO$getPlanData$1 = new RecommenderPlanDataDAO$getPlanData$1(this, continuation);
        }
        Object objTryGetDatabase = recommenderPlanDataDAO$getPlanData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommenderPlanDataDAO$getPlanData$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objTryGetDatabase);
                Result.Companion companion = Result.Companion;
                String strA = this.parkAppConfiguration.g().a();
                m mVar = this.dbManager;
                Intrinsics.checkNotNull(strA);
                recommenderPlanDataDAO$getPlanData$1.L$0 = this;
                recommenderPlanDataDAO$getPlanData$1.L$1 = SpillingKt.nullOutSpilledVariable(strA);
                recommenderPlanDataDAO$getPlanData$1.I$0 = 0;
                recommenderPlanDataDAO$getPlanData$1.label = 1;
                objTryGetDatabase = tryGetDatabase(mVar, strA, recommenderPlanDataDAO$getPlanData$1);
                if (objTryGetDatabase == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (RecommenderPlanDataDAO) recommenderPlanDataDAO$getPlanData$1.L$0;
                ResultKt.throwOnFailure(objTryGetDatabase);
            }
            w wVar = (w) objTryGetDatabase;
            if (wVar == null) {
                throw new RecommenderCMSException("Failed to get finder-private database", null, 2, null);
            }
            String documentId = this.getDocumentId();
            g document = wVar.getDocument(documentId, RecommenderPlanDataData.class, new RecommenderDocumentDeserializer(this.gson, RecommenderPlanDataData.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            RecommenderPlanDataData recommenderPlanDataData = (RecommenderPlanDataData) CollectionsKt.firstOrNull(document);
            if (recommenderPlanDataData == null || (recommenderPlanDataContent = (RecommenderPlanDataContent) this.mapper.map(recommenderPlanDataData)) == null) {
                throw new RecommenderCMSException(documentId, null, 2, null);
            }
            return Result.constructor-impl(recommenderPlanDataContent);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
