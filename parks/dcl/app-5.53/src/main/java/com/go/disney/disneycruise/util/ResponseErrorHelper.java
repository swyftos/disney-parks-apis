package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.data.model.ResponseData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ResponseErrorHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u0007J\u001a\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ!\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010\u0015R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/util/ResponseErrorHelper;", "", "<init>", "()V", "errors", "Ljava/util/HashMap;", "", "Lcom/go/disney/disneycruise/data/model/ResponseData;", "Lkotlin/collections/HashMap;", "saveResponseData", "", "correlationId", "responseData", "getResponseData", "reportPrefs", "Lcom/go/disney/disneycruise/data/model/ReportPrefs;", "shouldReturn", "", "useLast", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "(Ljava/lang/Boolean;Ljava/lang/Integer;)Z", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nResponseErrorHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResponseErrorHelper.kt\ncom/go/disney/disneycruise/util/ResponseErrorHelper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n503#2,7:53\n1557#3:60\n1628#3,3:61\n*S KotlinDebug\n*F\n+ 1 ResponseErrorHelper.kt\ncom/go/disney/disneycruise/util/ResponseErrorHelper\n*L\n39#1:53,7\n40#1:60\n40#1:61,3\n*E\n"})
public final class ResponseErrorHelper {
    private final HashMap<String, ResponseData> errors = new HashMap<>();

    @Inject
    public ResponseErrorHelper() {
    }

    public final void saveResponseData(String correlationId, ResponseData responseData) {
        Intrinsics.checkNotNullParameter(responseData, "responseData");
        if (correlationId != null) {
            this.errors.put(correlationId, responseData);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b7  */
    public final ResponseData getResponseData(String correlationId, ReportPrefs reportPrefs) {
        boolean z;
        Integer numValueOf;
        String errorCode;
        String errorCode2;
        String servicePath;
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        int i = 0;
        if (reportPrefs != null && (servicePath = reportPrefs.getServicePath()) != null) {
            HashMap<String, ResponseData> map = this.errors;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ResponseData> entry : map.entrySet()) {
                String requestUrl = entry.getValue().getRequestUrl();
                if (requestUrl != null ? StringsKt.contains$default(requestUrl, servicePath, false, 2, (Object) null) : false) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Set setKeySet = linkedHashMap.keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
            }
            ResponseData responseDataRemove = this.errors.remove(String.valueOf((Long) CollectionsKt.maxOrNull(arrayList)));
            if (responseDataRemove != null) {
                return responseDataRemove;
            }
        }
        Boolean boolValueOf = reportPrefs != null ? Boolean.valueOf(reportPrefs.getUseLast()) : null;
        ResponseData responseData = this.errors.get(correlationId);
        if (responseData != null && (errorCode2 = responseData.getErrorCode()) != null) {
            z = errorCode2.length() > 0;
        }
        if (z) {
            ResponseData responseData2 = this.errors.get(correlationId);
            if (responseData2 == null || (errorCode = responseData2.getErrorCode()) == null) {
                numValueOf = null;
            } else {
                i = Integer.parseInt(errorCode);
                numValueOf = Integer.valueOf(i);
            }
        } else {
            numValueOf = Integer.valueOf(i);
        }
        if (shouldReturn(boolValueOf, numValueOf)) {
            return this.errors.remove(correlationId);
        }
        return null;
    }

    private final boolean shouldReturn(Boolean useLast, Integer errorCode) {
        if (useLast == null || !useLast.booleanValue()) {
            return (errorCode == null || new IntRange(200, 399).contains(errorCode.intValue())) ? false : true;
        }
        return true;
    }
}
