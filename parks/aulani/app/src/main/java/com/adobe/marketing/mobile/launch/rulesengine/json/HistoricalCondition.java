package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.launch.rulesengine.HistoricalEventsQueryingKt;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.rulesengine.ComparisonExpression;
import com.adobe.marketing.mobile.rulesengine.Evaluable;
import com.adobe.marketing.mobile.rulesengine.FunctionBlock;
import com.adobe.marketing.mobile.rulesengine.OperandFunction;
import com.adobe.marketing.mobile.rulesengine.OperandLiteral;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HistoricalCondition.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/HistoricalCondition;", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "definition", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "(Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;Lcom/adobe/marketing/mobile/ExtensionApi;)V", "toEvaluable", "Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class HistoricalCondition extends JSONCondition {
    private static final String LOG_TAG = "HistoricalCondition";
    private final JSONDefinition definition;
    private final ExtensionApi extensionApi;

    public HistoricalCondition(JSONDefinition jSONDefinition, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(jSONDefinition, "definition");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.definition = jSONDefinition;
        this.extensionApi = extensionApi;
    }

    @Override // com.adobe.marketing.mobile.launch.rulesengine.json.JSONCondition
    public Evaluable toEvaluable() {
        Object value = this.definition.getValue();
        String str = MatcherCondition.INSTANCE.getMATCHER_MAPPING$core_phoneRelease().get(this.definition.getMatcher());
        if (this.definition.getEvents() == null || str == null || !(value instanceof Integer)) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, "Failed to build Evaluable from definition JSON: \n " + this.definition, new Object[0]);
            return null;
        }
        Long from = this.definition.getFrom();
        long jLongValue = from != null ? from.longValue() : 0L;
        Long to = this.definition.getTo();
        long jLongValue2 = to != null ? to.longValue() : 0L;
        String searchType = this.definition.getSearchType();
        if (searchType == null) {
            searchType = "any";
        }
        List<Map<String, Object>> events = this.definition.getEvents();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(events, 10));
        Iterator<T> it = events.iterator();
        while (it.hasNext()) {
            arrayList.add(new EventHistoryRequest((Map) it.next(), jLongValue, jLongValue2));
        }
        ArrayList arrayList2 = arrayList;
        if (Intrinsics.areEqual(searchType, HistoricalEventsQueryingKt.SEARCH_TYPE_MOST_RECENT)) {
            return new ComparisonExpression(new OperandFunction(new FunctionBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.HistoricalCondition$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.rulesengine.FunctionBlock
                public final Object execute(Object[] objArr) {
                    return HistoricalCondition.toEvaluable$lambda$1(this.f$0, objArr);
                }
            }, arrayList2), str, new OperandLiteral(value));
        }
        return new ComparisonExpression(new OperandFunction(new FunctionBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.HistoricalCondition$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.rulesengine.FunctionBlock
            public final Object execute(Object[] objArr) {
                return HistoricalCondition.toEvaluable$lambda$2(this.f$0, objArr);
            }
        }, arrayList2, searchType), str, new OperandLiteral(value));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer toEvaluable$lambda$1(HistoricalCondition historicalCondition, Object[] objArr) {
        Intrinsics.checkNotNullParameter(historicalCondition, "this$0");
        int mostRecentHistoricalEvent = 0;
        try {
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.adobe.marketing.mobile.EventHistoryRequest>");
            mostRecentHistoricalEvent = HistoricalEventsQueryingKt.getMostRecentHistoricalEvent((List) obj, historicalCondition.extensionApi);
        } catch (Exception unused) {
        }
        return Integer.valueOf(mostRecentHistoricalEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer toEvaluable$lambda$2(HistoricalCondition historicalCondition, Object[] objArr) {
        Intrinsics.checkNotNullParameter(historicalCondition, "this$0");
        int historicalEventCount = 0;
        try {
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.adobe.marketing.mobile.EventHistoryRequest>");
            Object obj2 = objArr[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            historicalEventCount = HistoricalEventsQueryingKt.getHistoricalEventCount((List) obj, (String) obj2, historicalCondition.extensionApi);
        } catch (Exception unused) {
        }
        return Integer.valueOf(historicalEventCount);
    }
}
