package com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.exceptions.OrionReportingFailureException;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/OrionNewRelicReporterImpl;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/reporting/OrionNewRelicReporter;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "", "moduleName", ServicesConstants.TYPE, "message", "", "attributes", "", "reportCustomEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionNewRelicReporterImpl implements OrionNewRelicReporter {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionNewRelicReporterImpl(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.OrionNewRelicReporter
    public void reportCustomEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull Map<String, String> attributes) {
        Object obj;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        try {
            Result.Companion companion = Result.Companion;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(OrionNewRelicAttributeNameConstants.ATTRIBUTE_TYPE, type);
            linkedHashMap.put(OrionNewRelicAttributeNameConstants.ATTRIBUTE_MESSAGE, message);
            obj = Result.constructor-impl(Boolean.valueOf(this.crashHelper.recordCustomEvent(OrionNewRelicTableNameConstants.TABLE_NAME_MAGIC_ACCESS, moduleName, MapsKt.plus(linkedHashMap, attributes))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            this.crashHelper.recordHandledException(new OrionReportingFailureException(th2));
        }
    }
}
