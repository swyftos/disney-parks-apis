package com.disney.wdpro.recommender.ui.common.reporting;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/reporting/RecommenderNewRelicReporterImpl;", "Lcom/disney/wdpro/recommender/ui/common/reporting/RecommenderNewRelicReporter;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "", "moduleName", "eventType", "eventValue", "", "attributes", "", "reportCustomEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/disney/wdpro/analytics/o;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderNewRelicReporterImpl implements RecommenderNewRelicReporter {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @Inject
    public RecommenderNewRelicReporterImpl(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.recommender.ui.common.reporting.RecommenderNewRelicReporter
    public void reportCustomEvent(@NotNull String moduleName, @NotNull String eventType, @NotNull String eventValue, @Nullable Map<String, String> attributes) {
        Object obj;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        try {
            Result.Companion companion = Result.Companion;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(RecommenderNewRelicAttributeNameConstants.ATTRIBUTE_EVENT_TYPE, eventType);
            linkedHashMap.put(RecommenderNewRelicAttributeNameConstants.ATTRIBUTE_EVENT_VALUE, eventValue);
            o oVar = this.crashHelper;
            if (attributes == null) {
                attributes = MapsKt.emptyMap();
            }
            obj = Result.constructor-impl(Boolean.valueOf(oVar.recordCustomEvent(RecommenderNewRelicTableNameConstants.TABLE_NAME_RECOMMENDER, moduleName, MapsKt.plus(linkedHashMap, attributes))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            this.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th2));
        }
    }
}
