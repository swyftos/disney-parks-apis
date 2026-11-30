package com.disney.wdpro.ma.support.couchbase.plan_data;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentDeserializer;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.plan_data.model.MAPlanData;
import com.google.gson.Gson;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fBE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0015j\b\u0012\u0004\u0012\u00020\b`\u0016H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataDAO;", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataRepository;", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData;", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent;", "mapper", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/google/gson/Gson;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/analytics/o;)V", "", "getDocumentId", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getPlanData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/gson/Gson;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/dash/couchbase/m;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/o;", "Companion", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPlanDataDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPlanDataDAO.kt\ncom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataDAO\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,54:1\n27#2,5:55\n*S KotlinDebug\n*F\n+ 1 MAPlanDataDAO.kt\ncom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataDAO\n*L\n28#1:55,5\n*E\n"})
public final class MAPlanDataDAO implements MAPlanDataRepository {

    @NotNull
    private static final String PLAN_DATA_DOCUMENT = "plan-data";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final m dbManager;

    @NotNull
    private final Gson gson;

    @NotNull
    private final ModelMapper<MAPlanData, MAPlanDataContent> mapper;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @Inject
    public MAPlanDataDAO(@NotNull Gson gson, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull ModelMapper<MAPlanData, MAPlanDataContent> modelMapper, @NotNull m mVar, @NotNull AuthenticationManager authenticationManager, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(mVar, "dbManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.gson = gson;
        this.parkAppConfiguration = mAParkAppConfiguration;
        this.mapper = modelMapper;
        this.dbManager = mVar;
        this.authenticationManager = authenticationManager;
        this.crashHelper = oVar;
    }

    private final String getDocumentId() {
        String str = this.parkAppConfiguration.isDLR() ? MAPlanDataConstants.DEFAULT_EXP_CONTENT_ID_DLR : MAPlanDataConstants.DEFAULT_EXP_CONTENT_ID_WDW;
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        return userSwid + "." + str + PLAN_DATA_DOCUMENT;
    }

    @Override // com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataRepository
    @Nullable
    public Object getPlanData(@NotNull Continuation<? super Result<MAPlanDataContent>> continuation) {
        MAPlanDataContent mAPlanDataContent;
        o oVar = this.crashHelper;
        try {
            w wVarE = this.dbManager.e((String) ResultKt.getData(this.parkAppConfiguration.getPrivateDatabaseName()));
            String documentId = getDocumentId();
            g document = wVarE.getDocument(documentId, MAPlanData.class, new MagicAccessDocumentDeserializer(this.gson, MAPlanData.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            MAPlanData mAPlanData = (MAPlanData) CollectionsKt.firstOrNull(document);
            if (mAPlanData != null && (mAPlanDataContent = (MAPlanDataContent) this.mapper.map(mAPlanData)) != null) {
                return new Result.Success(mAPlanDataContent);
            }
            return new Result.Failure(new MagicAccessDocumentNotFoundException("Document " + documentId + " not found", null, 2, null));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
