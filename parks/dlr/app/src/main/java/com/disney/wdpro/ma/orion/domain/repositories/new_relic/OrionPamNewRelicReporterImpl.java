package com.disney.wdpro.ma.orion.domain.repositories.new_relic;

import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionPreferences;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Lcom/disney/wdpro/analytics/o;Landroid/content/SharedPreferences;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl$Companion$AttributeType;", EADetailsManagerImpl.TYPE, "", "message", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;", "reportData", "Lkotlinx/coroutines/p0;", "scope", "", "reportEvent", "(Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl$Companion$AttributeType;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;Lkotlinx/coroutines/p0;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl$Companion$FlowEntryPoint;", "flowEntryPoint", "saveFlowEntryPoint", "(Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl$Companion$FlowEntryPoint;)V", "getFlowEntryPoint", "()Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl$Companion$FlowEntryPoint;", "Lcom/disney/wdpro/analytics/o;", "Landroid/content/SharedPreferences;", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamNewRelicReporterImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamNewRelicReporterImpl.kt\ncom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,91:1\n27#2,5:92\n27#2,5:97\n*S KotlinDebug\n*F\n+ 1 OrionPamNewRelicReporterImpl.kt\ncom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporterImpl\n*L\n42#1:92,5\n50#1:97,5\n*E\n"})
public final class OrionPamNewRelicReporterImpl implements OrionPamNewRelicReporter {

    @NotNull
    public static final String PAM_NEWRELIC_FLOW_TYPE = "PAM_NEWRELIC_FLOW_TYPE";

    @NotNull
    public static final String pamOneClickEventName = "PAM_OneClick";

    @NotNull
    public static final String pamOneClickEventType = "Mobile_PAM";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final SharedPreferences sharedPreferences;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporterImpl$reportEvent$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporterImpl$reportEvent$1", f = "OrionPamNewRelicReporterImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $message;
        final /* synthetic */ OrionPamNewRelicReporter.ReportData $reportData;
        final /* synthetic */ Companion.AttributeType $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Companion.AttributeType attributeType, OrionPamNewRelicReporter.ReportData reportData, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$type = attributeType;
            this.$reportData = reportData;
            this.$message = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamNewRelicReporterImpl.this.new AnonymousClass1(this.$type, this.$reportData, this.$message, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrionPamNewRelicReporterImpl.this.crashHelper.recordCustomEvent(OrionPamNewRelicReporterImpl.pamOneClickEventType, OrionPamNewRelicReporterImpl.pamOneClickEventName, MapsKt.mapOf(new Pair[]{TuplesKt.to("TYPE", this.$type.name()), TuplesKt.to("ORDER_ID", this.$reportData.getOrderId()), TuplesKt.to("GUEST_ID", this.$reportData.getGuestId()), TuplesKt.to("FLOW_ENTRY_POINT", OrionPamNewRelicReporterImpl.this.getFlowEntryPoint()), TuplesKt.to("MESSAGE", this.$message)}));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionPamNewRelicReporterImpl(@NotNull o oVar, @OrionPreferences @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.crashHelper = oVar;
        this.sharedPreferences = sharedPreferences;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter
    @NotNull
    public Companion.FlowEntryPoint getFlowEntryPoint() {
        Result.Success failure;
        o oVar = this.crashHelper;
        try {
            failure = new Result.Success(this.sharedPreferences.getString(PAM_NEWRELIC_FLOW_TYPE, ""));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        Companion.FlowEntryPoint flowEntryPointValueOf = Companion.FlowEntryPoint.valueOf(String.valueOf(com.disney.wdpro.ma.support.core.result.ResultKt.getData(failure)));
        Objects.toString(flowEntryPointValueOf);
        return flowEntryPointValueOf;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter
    public void reportEvent(@NotNull Companion.AttributeType type, @NotNull String message, @NotNull OrionPamNewRelicReporter.ReportData reportData, @NotNull p0 scope) {
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(reportData, "reportData");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Objects.toString(reportData);
        i.d(scope, (CoroutineContext) null, (r0) null, new AnonymousClass1(type, reportData, message, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter
    public void saveFlowEntryPoint(@NotNull Companion.FlowEntryPoint flowEntryPoint) {
        Intrinsics.checkNotNullParameter(flowEntryPoint, "flowEntryPoint");
        Objects.toString(flowEntryPoint);
        o oVar = this.crashHelper;
        try {
            this.sharedPreferences.edit().putString(PAM_NEWRELIC_FLOW_TYPE, flowEntryPoint.name()).apply();
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }
}
