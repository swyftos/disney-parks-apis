package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.core.Converter;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.model.InvocationData;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvocationProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\rH\u0016R \u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/CachedInvocationProvider;", "Lapptentive/com/android/feedback/engagement/criteria/InvocationProvider;", "data", "", "", "", "Lapptentive/com/android/feedback/model/InvocationData;", "converter", "Lapptentive/com/android/core/Converter;", "Lapptentive/com/android/feedback/engagement/criteria/Invocation;", "(Ljava/util/Map;Lapptentive/com/android/core/Converter;)V", "cache", "", "Lapptentive/com/android/feedback/engagement/Event;", "getInvocations", TextModalViewModel.CODE_POINT_EVENT, "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CachedInvocationProvider implements InvocationProvider {
    private final Map<Event, List<Invocation>> cache;
    private final Converter<InvocationData, Invocation> converter;
    private final Map<String, List<InvocationData>> data;

    /* JADX WARN: Multi-variable type inference failed */
    public CachedInvocationProvider(Map<String, ? extends List<InvocationData>> map, Converter<? super InvocationData, Invocation> converter) {
        Intrinsics.checkNotNullParameter(map, "data");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.data = map;
        this.converter = converter;
        this.cache = new LinkedHashMap();
    }

    @Override // apptentive.com.android.feedback.engagement.criteria.InvocationProvider
    public List<Invocation> getInvocations(Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        List<Invocation> list = this.cache.get(event);
        if (list != null) {
            Log.v(LogTags.INSTANCE.getCRITERIA(), "Using cached invocations for event: " + event);
            return list;
        }
        List<InvocationData> list2 = this.data.get(event.getFullName());
        if (list2 == null) {
            Log.v(LogTags.INSTANCE.getCRITERIA(), "No invocations for event: " + event);
            return null;
        }
        try {
            List<InvocationData> list3 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add((Invocation) this.converter.convert((InvocationData) it.next()));
            }
            this.cache.put(event, arrayList);
            Log.v(LogTags.INSTANCE.getCRITERIA(), "Cached invocations for event: " + event);
            return arrayList;
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getCRITERIA(), "Exception while converting invocations for: " + event, e);
            return null;
        }
    }
}
