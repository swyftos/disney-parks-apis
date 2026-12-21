package com.adobe.marketing.mobile.assurance.internal;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.JSONUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventStitcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005B/\b\u0016\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0001J+\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060\u0010j\u0002`\u00110\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0001¢\u0006\u0002\b\u0013R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/EventStitcher;", "", "notifier", "Lcom/adobe/marketing/mobile/AdobeCallback;", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceEvent;", "(Lcom/adobe/marketing/mobile/AdobeCallback;)V", "queue", "", "", "", "(Ljava/util/Map;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "onEvent", "", TextModalViewModel.CODE_POINT_EVENT, "stitch", "Lcom/adobe/marketing/mobile/assurance/internal/Response;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "chunkedEvents", "stitch$assurance_phoneRelease", "Companion", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nEventStitcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventStitcher.kt\ncom/adobe/marketing/mobile/assurance/internal/EventStitcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1002#2,2:145\n1855#2,2:147\n*S KotlinDebug\n*F\n+ 1 EventStitcher.kt\ncom/adobe/marketing/mobile/assurance/internal/EventStitcher\n*L\n108#1:145,2\n118#1:147,2\n*E\n"})
public final class EventStitcher {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String LOG_TAG = "EventStitcher";
    private final AdobeCallback<AssuranceEvent> notifier;
    private final Map<String, List<AssuranceEvent>> queue;

    /* JADX INFO: compiled from: EventStitcher.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/EventStitcher$Companion;", "", "()V", "LOG_TAG", "", "isChunked", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceEvent;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmName(name = "isChunked")
        public final boolean isChunked(AssuranceEvent event) {
            Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
            Map<String, Object> map = event.metadata;
            if (map == null) {
                return false;
            }
            return (((String) map.get(AssuranceConstants.AssuranceEventKeys.CHUNK_ID)) == null || ((Integer) event.metadata.get(AssuranceConstants.AssuranceEventKeys.CHUNK_SEQUENCE_NUMBER)) == null) ? false : true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventStitcher(AdobeCallback<AssuranceEvent> adobeCallback) {
        this(new LinkedHashMap(), adobeCallback);
        Intrinsics.checkNotNullParameter(adobeCallback, "notifier");
    }

    public EventStitcher(Map<String, List<AssuranceEvent>> map, AdobeCallback<AssuranceEvent> adobeCallback) {
        Intrinsics.checkNotNullParameter(map, "queue");
        Intrinsics.checkNotNullParameter(adobeCallback, "notifier");
        this.queue = map;
        this.notifier = adobeCallback;
    }

    @JvmName(name = "onEvent")
    public final void onEvent(AssuranceEvent event) {
        Integer num;
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (!INSTANCE.isChunked(event)) {
            this.notifier.call(event);
            return;
        }
        String str = (String) event.metadata.get(AssuranceConstants.AssuranceEventKeys.CHUNK_ID);
        if (str == null || (num = (Integer) event.metadata.get(AssuranceConstants.AssuranceEventKeys.CHUNK_TOTAL)) == null) {
            return;
        }
        int iIntValue = num.intValue();
        List<AssuranceEvent> arrayList = this.queue.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(event);
        if (arrayList.size() == iIntValue) {
            Response<AssuranceEvent, Exception> responseStitch$assurance_phoneRelease = stitch$assurance_phoneRelease(arrayList);
            if (responseStitch$assurance_phoneRelease instanceof Response.Success) {
                this.notifier.call((AssuranceEvent) ((Response.Success) responseStitch$assurance_phoneRelease).getData());
            } else if (responseStitch$assurance_phoneRelease instanceof Response.Failure) {
                Log.error("Assurance", LOG_TAG, "Failed to stitch events for chunkId: " + str + " due to: " + ((Exception) ((Response.Failure) responseStitch$assurance_phoneRelease).getError()).getMessage(), new Object[0]);
            }
            this.queue.remove(str);
            return;
        }
        this.queue.put(str, arrayList);
    }

    public final Response<AssuranceEvent, Exception> stitch$assurance_phoneRelease(List<AssuranceEvent> chunkedEvents) {
        Intrinsics.checkNotNullParameter(chunkedEvents, "chunkedEvents");
        if (chunkedEvents.isEmpty()) {
            return new Response.Failure(new Exception("No events to stitch"));
        }
        Log.trace("Assurance", LOG_TAG, "Stitching " + chunkedEvents.size() + " events", new Object[0]);
        if (chunkedEvents.size() > 1) {
            CollectionsKt.sortWith(chunkedEvents, new Comparator() { // from class: com.adobe.marketing.mobile.assurance.internal.EventStitcher$stitch$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Object obj = ((AssuranceEvent) t).metadata.get(AssuranceConstants.AssuranceEventKeys.CHUNK_SEQUENCE_NUMBER);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    Object obj2 = ((AssuranceEvent) t2).metadata.get(AssuranceConstants.AssuranceEventKeys.CHUNK_SEQUENCE_NUMBER);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    return ComparisonsKt.compareValues((Integer) obj, (Integer) obj2);
                }
            });
        }
        String eventType = chunkedEvents.get(0).getEventType();
        String str = chunkedEvents.get(0).vendor;
        long j = chunkedEvents.get(0).timestamp;
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = chunkedEvents.iterator();
        while (it.hasNext()) {
            String str2 = (String) ((AssuranceEvent) it.next()).payload.get(AssuranceConstants.AssuranceEventKeys.CHUNK_DATA);
            if (str2 != null) {
                Charset charset = Charsets.UTF_8;
                byte[] bytes = str2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                sb.append(new String(bytes, charset));
            }
        }
        try {
            return new Response.Success(new AssuranceEvent(str, eventType, null, JSONUtils.toMap(new JSONObject(sb.toString())), j));
        } catch (JSONException e) {
            return new Response.Failure(e);
        }
    }
}
