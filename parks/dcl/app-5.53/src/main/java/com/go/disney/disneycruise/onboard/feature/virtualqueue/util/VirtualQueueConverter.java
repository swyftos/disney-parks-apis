package com.go.disney.disneycruise.onboard.feature.virtualqueue.util;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.Description;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: VirtualQueueConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0007¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/util/VirtualQueueConverter;", "", "<init>", "()V", "fromString", "", "Lcom/go/disney/disneycruise/onboard/model/Description;", "value", "", "fromArrayList", "list", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class VirtualQueueConverter {
    public final List<Description> fromString(String value) {
        if (value == null) {
            return CollectionsKt.emptyList();
        }
        return (List) GsonInstrumentation.fromJson(new Gson(), value, new TypeToken<List<? extends Description>>() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.util.VirtualQueueConverter$fromString$listType$1
        }.getType());
    }

    public final String fromArrayList(List<Description> list) {
        if (list == null) {
            return "";
        }
        return GsonInstrumentation.toJson(new Gson(), list);
    }
}
