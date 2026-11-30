package com.adobe.marketing.mobile.assurance.internal;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallback;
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
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0014B\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B1\b\u0016\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t0\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u00060\u0012j\u0002`\u00130\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0001¢\u0006\u0004\b\u0014\u0010\u0015R&\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/i0;", "", "Lcom/adobe/marketing/mobile/AdobeCallback;", "Lcom/adobe/marketing/mobile/assurance/internal/k;", "notifier", "<init>", "(Lcom/adobe/marketing/mobile/AdobeCallback;)V", "", "", "", "queue", "(Ljava/util/Map;Lcom/adobe/marketing/mobile/AdobeCallback;)V", TextModalViewModel.CODE_POINT_EVENT, "", "onEvent", "(Lcom/adobe/marketing/mobile/assurance/internal/k;)V", "chunkedEvents", "Lcom/adobe/marketing/mobile/assurance/internal/u0;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "(Ljava/util/List;)Lcom/adobe/marketing/mobile/assurance/internal/u0;", "Ljava/util/Map;", "b", "Lcom/adobe/marketing/mobile/AdobeCallback;", "c", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nEventStitcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventStitcher.kt\ncom/adobe/marketing/mobile/assurance/internal/EventStitcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1002#2,2:145\n1855#2,2:147\n*S KotlinDebug\n*F\n+ 1 EventStitcher.kt\ncom/adobe/marketing/mobile/assurance/internal/EventStitcher\n*L\n108#1:145,2\n118#1:147,2\n*E\n"})
public final class i0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, List<k>> queue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AdobeCallback<k> notifier;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.i0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/i0$a;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/assurance/internal/k;", TextModalViewModel.CODE_POINT_EVENT, "", "a", "(Lcom/adobe/marketing/mobile/assurance/internal/k;)Z", "", "LOG_TAG", "Ljava/lang/String;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmName(name = "isChunked")
        public final boolean a(@NotNull k event) {
            Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
            Map<String, Object> map = event.d;
            if (map == null) {
                return false;
            }
            return (((String) map.get("chunkId")) == null || ((Integer) event.d.get("chunkSequenceNumber")) == null) ? false : true;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 EventStitcher.kt\ncom/adobe/marketing/mobile/assurance/internal/EventStitcher\n*L\n1#1,328:1\n108#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Object obj = ((k) t).d.get("chunkSequenceNumber");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            Object obj2 = ((k) t2).d.get("chunkSequenceNumber");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            return ComparisonsKt.compareValues((Integer) obj, (Integer) obj2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i0(@NotNull AdobeCallback<k> adobeCallback) {
        this(new LinkedHashMap(), adobeCallback);
        Intrinsics.checkNotNullParameter(adobeCallback, "notifier");
    }

    @NotNull
    public final u0<k, Exception> a(@NotNull List<k> chunkedEvents) {
        Intrinsics.checkNotNullParameter(chunkedEvents, "chunkedEvents");
        if (chunkedEvents.isEmpty()) {
            return new u0.a(new Exception("No events to stitch"));
        }
        ld.t.e("Assurance", "EventStitcher", "Stitching " + chunkedEvents.size() + " events", new Object[0]);
        if (chunkedEvents.size() > 1) {
            CollectionsKt.sortWith(chunkedEvents, new b());
        }
        String strC = chunkedEvents.get(0).c();
        String str = chunkedEvents.get(0).b;
        long j = chunkedEvents.get(0).f;
        StringBuilder sb2 = new StringBuilder();
        Iterator<T> it = chunkedEvents.iterator();
        while (it.hasNext()) {
            String str2 = (String) ((k) it.next()).e.get("chunkData");
            if (str2 != null) {
                Charset charset = Charsets.UTF_8;
                byte[] bytes = str2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                sb2.append(new String(bytes, charset));
            }
        }
        try {
            return new u0.b(new k(str, strC, null, ae.g.e(new JSONObject(sb2.toString())), j));
        } catch (JSONException e) {
            return new u0.a(e);
        }
    }

    @JvmName(name = "onEvent")
    public final void onEvent(@NotNull k event) {
        Integer num;
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (!INSTANCE.a(event)) {
            this.notifier.b(event);
            return;
        }
        String str = (String) event.d.get("chunkId");
        if (str == null || (num = (Integer) event.d.get("chunkTotal")) == null) {
            return;
        }
        int iIntValue = num.intValue();
        List<k> arrayList = this.queue.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(event);
        if (arrayList.size() != iIntValue) {
            this.queue.put(str, arrayList);
            return;
        }
        u0<k, Exception> u0VarA = a(arrayList);
        if (u0VarA instanceof u0.b) {
            this.notifier.b((k) ((u0.b) u0VarA).a());
        } else if (u0VarA instanceof u0.a) {
            ld.t.b("Assurance", "EventStitcher", "Failed to stitch events for chunkId: " + str + " due to: " + ((Exception) ((u0.a) u0VarA).a()).getMessage(), new Object[0]);
        }
        this.queue.remove(str);
    }

    public i0(@NotNull Map<String, List<k>> map, @NotNull AdobeCallback<k> adobeCallback) {
        Intrinsics.checkNotNullParameter(map, "queue");
        Intrinsics.checkNotNullParameter(adobeCallback, "notifier");
        this.queue = map;
        this.notifier = adobeCallback;
    }
}
