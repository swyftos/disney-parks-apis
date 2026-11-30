package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.core.j;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.model.InvocationData;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import fb.d;
import fb.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R&\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/CachedInvocationProvider;", "Lapptentive/com/android/feedback/engagement/criteria/InvocationProvider;", "", "", "", "Lapptentive/com/android/feedback/model/InvocationData;", "data", "Lapptentive/com/android/core/j;", "Lapptentive/com/android/feedback/engagement/criteria/Invocation;", "converter", "<init>", "(Ljava/util/Map;Lapptentive/com/android/core/j;)V", "Lapptentive/com/android/feedback/engagement/Event;", TextModalViewModel.CODE_POINT_EVENT, "getInvocations", "(Lapptentive/com/android/feedback/engagement/Event;)Ljava/util/List;", "Ljava/util/Map;", "Lapptentive/com/android/core/j;", "", "cache", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CachedInvocationProvider implements InvocationProvider {

    @NotNull
    private final Map<Event, List<Invocation>> cache;

    @NotNull
    private final j<InvocationData, Invocation> converter;

    @NotNull
    private final Map<String, List<InvocationData>> data;

    /* JADX WARN: Multi-variable type inference failed */
    public CachedInvocationProvider(@NotNull Map<String, ? extends List<InvocationData>> map, @NotNull j<? super InvocationData, Invocation> jVar) {
        Intrinsics.checkNotNullParameter(map, "data");
        Intrinsics.checkNotNullParameter(jVar, "converter");
        this.data = map;
        this.converter = jVar;
        this.cache = new LinkedHashMap();
    }

    @Override // apptentive.com.android.feedback.engagement.criteria.InvocationProvider
    @Nullable
    public List<Invocation> getInvocations(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        List<Invocation> list = this.cache.get(event);
        if (list != null) {
            d.l(g.a.e(), "Using cached invocations for event: " + event);
            return list;
        }
        List<InvocationData> list2 = this.data.get(event.getFullName());
        if (list2 == null) {
            d.l(g.a.e(), "No invocations for event: " + event);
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
            d.l(g.a.e(), "Cached invocations for event: " + event);
            return arrayList;
        } catch (Exception e) {
            d.e(g.a.e(), "Exception while converting invocations for: " + event, e);
            return null;
        }
    }
}
