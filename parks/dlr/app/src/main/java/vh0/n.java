package vh0;

import android.net.Uri;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.webView.SurveyParameter;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.webView.SurveyParameterValue;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.webView.ValueType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$WebViewFormat;", "", "entryId", "Lvh0/m;", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$WebViewFormat;Ljava/lang/String;)Lvh0/m;", "c", "(Lvh0/m;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$WebViewFormat;", "", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/webView/SurveyParameter;", "a", "(Ljava/util/Map;)Ljava/util/List;", "toSurveyParameters", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseWebView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseWebView.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseWebViewKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,76:1\n1193#2,2:77\n1267#2,4:79\n126#3:83\n153#3,3:84\n*S KotlinDebug\n*F\n+ 1 DatabaseWebView.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseWebViewKt\n*L\n54#1:77,2\n54#1:79,4\n70#1:83\n70#1:84,3\n*E\n"})
public final class n {
    private static final List<SurveyParameter> a(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new SurveyParameter(entry.getKey(), new SurveyParameterValue(ValueType.TextValue, entry.getValue())));
        }
        return arrayList;
    }

    @NotNull
    public static final DatabaseWebView b(@NotNull StaticContentFormat.WebViewFormat webViewFormat, @NotNull String str) {
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(webViewFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        Uri uriD = ym0.l.a.d(webViewFormat.getBaseUrl());
        String title = webViewFormat.getTitle().getTitle();
        List<SurveyParameter> parameters = webViewFormat.getParameters();
        if (parameters != null) {
            List<SurveyParameter> list = parameters;
            mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (SurveyParameter surveyParameter : list) {
                Pair pair = TuplesKt.to(surveyParameter.getName(), surveyParameter.getValue().getTextValue());
                mapEmptyMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new DatabaseWebView(str, title, uriD, mapEmptyMap, MapsKt.emptyMap(), str, webViewFormat.getTemplatedWebView().getFormattedUri());
    }

    @NotNull
    public static final StaticContentFormat.WebViewFormat c(@NotNull DatabaseWebView databaseWebView) {
        Intrinsics.checkNotNullParameter(databaseWebView, "<this>");
        return new StaticContentFormat.WebViewFormat(String.valueOf(databaseWebView.getUri()), new TitleItem.DefaultTitleItem(databaseWebView.getTitle(), null, 2, null), a(databaseWebView.e()), databaseWebView.getFormattedUri());
    }
}
