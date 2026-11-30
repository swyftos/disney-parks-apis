package com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionPreferences;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporterImpl;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "orionPamNewRelicReporter", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType;", "getFlowType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType;", "", "route", "", "setInitialRoute", "(Ljava/lang/String;)V", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "PAM_FLOW_TYPE", "Ljava/lang/String;", "PAM_FLOW_ACTION", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamFlowTypeRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamFlowTypeRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,111:1\n27#2,5:112\n27#2,5:117\n*S KotlinDebug\n*F\n+ 1 PamFlowTypeRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepositoryImpl\n*L\n29#1:112,5\n34#1:117,5\n*E\n"})
public final class PamFlowTypeRepositoryImpl implements PamFlowTypeRepository {

    @NotNull
    private final String PAM_FLOW_ACTION;

    @NotNull
    private final String PAM_FLOW_TYPE;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionPamNewRelicReporter orionPamNewRelicReporter;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @Inject
    public PamFlowTypeRepositoryImpl(@OrionPreferences @NotNull SharedPreferences sharedPreferences, @NotNull o oVar, @NotNull OrionPamNewRelicReporter orionPamNewRelicReporter) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionPamNewRelicReporter, "orionPamNewRelicReporter");
        this.sharedPreferences = sharedPreferences;
        this.crashHelper = oVar;
        this.orionPamNewRelicReporter = orionPamNewRelicReporter;
        this.PAM_FLOW_TYPE = "PAM_FLOW_TYPE";
        this.PAM_FLOW_ACTION = "PAM_FLOW_ACTION";
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository
    @NotNull
    public PamTransactionFlowType getFlowType() {
        Result.Success failure;
        Result.Success failure2;
        o oVar = this.crashHelper;
        try {
            failure = new Result.Success(this.sharedPreferences.getString(this.PAM_FLOW_TYPE, ""));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        PamTransactionFlowType.Flow flowValueOf = PamTransactionFlowType.Flow.valueOf(String.valueOf(ResultKt.getData(failure)));
        o oVar2 = this.crashHelper;
        try {
            failure2 = new Result.Success(this.sharedPreferences.getString(this.PAM_FLOW_ACTION, ""));
        } catch (Exception e2) {
            oVar2.recordHandledException(e2);
            failure2 = new Result.Failure(e2);
        }
        PamTransactionFlowType pamTransactionFlowType = new PamTransactionFlowType(flowValueOf, PamTransactionFlowType.Action.valueOf(String.valueOf(ResultKt.getData(failure2))));
        pamTransactionFlowType.toString();
        return pamTransactionFlowType;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository
    public void setInitialRoute(@NotNull String route) {
        String strName;
        String strName2;
        Intrinsics.checkNotNullParameter(route, "route");
        PamTransactionFlowType pamTransactionFlowType = null;
        if (StringsKt.contains$default(route, "planning/purchase/all", false, 2, (Object) null)) {
            this.orionPamNewRelicReporter.saveFlowEntryPoint(OrionPamNewRelicReporterImpl.Companion.FlowEntryPoint.PURCHASE_ALL);
            pamTransactionFlowType = new PamTransactionFlowType(PamTransactionFlowType.Flow.MULTI, PamTransactionFlowType.Action.PURCHASE);
        } else if (StringsKt.contains$default(route, "planning/purchase/pass", false, 2, (Object) null)) {
            this.orionPamNewRelicReporter.saveFlowEntryPoint(OrionPamNewRelicReporterImpl.Companion.FlowEntryPoint.PURCHASE_SINGLE_PASS);
            pamTransactionFlowType = new PamTransactionFlowType(PamTransactionFlowType.Flow.SINGLE, PamTransactionFlowType.Action.PURCHASE);
        } else if (StringsKt.contains$default(route, "planning/modify/bundle", false, 2, (Object) null)) {
            this.orionPamNewRelicReporter.saveFlowEntryPoint(OrionPamNewRelicReporterImpl.Companion.FlowEntryPoint.MODIFY_MULTI_PASS);
            pamTransactionFlowType = new PamTransactionFlowType(PamTransactionFlowType.Flow.MULTI, PamTransactionFlowType.Action.MODIFICATION);
        } else if (StringsKt.contains$default(route, "planning/modify/singlepass", false, 2, (Object) null)) {
            this.orionPamNewRelicReporter.saveFlowEntryPoint(OrionPamNewRelicReporterImpl.Companion.FlowEntryPoint.MODIFY_SINGLE_PASS);
            pamTransactionFlowType = new PamTransactionFlowType(PamTransactionFlowType.Flow.SINGLE, PamTransactionFlowType.Action.MODIFICATION);
        } else if (StringsKt.contains$default(route, "planning/modify/experience", false, 2, (Object) null)) {
            String lowerCase = route.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.contains$default(lowerCase, "modifytype=flex", false, 2, (Object) null)) {
                this.orionPamNewRelicReporter.saveFlowEntryPoint(OrionPamNewRelicReporterImpl.Companion.FlowEntryPoint.MODIFY_MULTI_PASS);
                pamTransactionFlowType = new PamTransactionFlowType(PamTransactionFlowType.Flow.MULTI, PamTransactionFlowType.Action.MODIFICATION);
            } else {
                this.orionPamNewRelicReporter.saveFlowEntryPoint(OrionPamNewRelicReporterImpl.Companion.FlowEntryPoint.MODIFY_SINGLE_PASS);
                pamTransactionFlowType = new PamTransactionFlowType(PamTransactionFlowType.Flow.SINGLE, PamTransactionFlowType.Action.MODIFICATION);
            }
        } else if (StringsKt.contains$default(route, "planning/purchase/default", false, 2, (Object) null)) {
            this.orionPamNewRelicReporter.saveFlowEntryPoint(OrionPamNewRelicReporterImpl.Companion.FlowEntryPoint.PURCHASE_PREMIER);
            pamTransactionFlowType = new PamTransactionFlowType(PamTransactionFlowType.Flow.PREMIER, PamTransactionFlowType.Action.PURCHASE);
        } else if (StringsKt.contains$default(route, "planning/modify/default", false, 2, (Object) null)) {
            this.orionPamNewRelicReporter.saveFlowEntryPoint(OrionPamNewRelicReporterImpl.Companion.FlowEntryPoint.MODIFY_PREMIER);
            pamTransactionFlowType = new PamTransactionFlowType(PamTransactionFlowType.Flow.PREMIER, PamTransactionFlowType.Action.MODIFICATION);
        }
        if (pamTransactionFlowType != null) {
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            String str = this.PAM_FLOW_TYPE;
            PamTransactionFlowType.Flow flow = pamTransactionFlowType.getFlow();
            String str2 = "";
            if (flow == null || (strName = flow.name()) == null) {
                strName = "";
            }
            editorEdit.putString(str, strName).apply();
            SharedPreferences.Editor editorEdit2 = this.sharedPreferences.edit();
            String str3 = this.PAM_FLOW_ACTION;
            PamTransactionFlowType.Action action = pamTransactionFlowType.getAction();
            if (action != null && (strName2 = action.name()) != null) {
                str2 = strName2;
            }
            editorEdit2.putString(str3, str2).apply();
        }
    }
}
