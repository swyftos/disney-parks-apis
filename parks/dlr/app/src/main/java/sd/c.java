package sd;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pd.n;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0001¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\nH\u0001¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lsd/c;", "", "<init>", "()V", "Lpd/n;", "presentation", "", "d", "(Lpd/n;)V", "c", "", "b", "()Ljava/util/List;", "", "", "Ljava/lang/ref/WeakReference;", "a", "Ljava/util/Map;", "visiblePresentations", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAEPPresentable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEPPresentable.kt\ncom/adobe/marketing/mobile/services/ui/common/PresentationObserver\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,513:1\n483#2,7:514\n1855#3,2:521\n1603#3,9:523\n1855#3:532\n1856#3:534\n1612#3:535\n1#4:533\n*S KotlinDebug\n*F\n+ 1 AEPPresentable.kt\ncom/adobe/marketing/mobile/services/ui/common/PresentationObserver\n*L\n506#1:514,7\n507#1:521,2\n510#1:523,9\n510#1:532\n510#1:534\n510#1:535\n510#1:533\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<c> c = LazyKt.lazy(a.l);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, WeakReference<n<?>>> visiblePresentations;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lsd/c;", "f", "()Lsd/c;"}, k = 3, mv = {1, 5, 1})
    static final class a extends Lambda implements Function0<c> {
        public static final a l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            return new c(null);
        }
    }

    /* JADX INFO: renamed from: sd.c$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lsd/c$b;", "", "<init>", "()V", "Lsd/c;", "INSTANCE$delegate", "Lkotlin/Lazy;", "a", "()Lsd/c;", "INSTANCE", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c a() {
            return (c) c.c.getValue();
        }

        private Companion() {
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final List<n<?>> b() {
        Map<String, WeakReference<n<?>>> map = this.visiblePresentations;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, WeakReference<n<?>>> entry : map.entrySet()) {
            if (entry.getValue().get() == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.visiblePresentations.remove((String) it.next());
        }
        Collection<WeakReference<n<?>>> collectionValues = this.visiblePresentations.values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            n nVar = (n) ((WeakReference) it2.next()).get();
            if (nVar != null) {
                arrayList.add(nVar);
            }
        }
        return arrayList;
    }

    public final void c(@NotNull n<?> presentation) {
        Intrinsics.checkNotNullParameter(presentation, "presentation");
        this.visiblePresentations.remove(presentation.getId());
    }

    public final void d(@NotNull n<?> presentation) {
        Intrinsics.checkNotNullParameter(presentation, "presentation");
        this.visiblePresentations.put(presentation.getId(), new WeakReference<>(presentation));
    }

    private c() {
        this.visiblePresentations = new LinkedHashMap();
    }
}
