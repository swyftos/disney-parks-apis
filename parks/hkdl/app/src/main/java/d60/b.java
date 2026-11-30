package d60;

import i50.ItineraryItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import w40.m;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u0015*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u0010B\u0019\u0012\u0010\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007JA\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\rH&¢\u0006\u0004\b\u0010\u0010\u0011R!\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Ld60/b;", "S", "T", "", "Ljava/lang/Class;", "classTarget", "<init>", "(Ljava/lang/Class;)V", "Li50/p;", "itineraryItem", "", "forDashboard", "isFuturePlan", "", "itineraryCacheItems", "Lw40/m;", "a", "(Li50/p;ZZLjava/util/List;)Lw40/m;", "Ljava/lang/Class;", "getClassTarget", "()Ljava/lang/Class;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryItemTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryItemTransformer.kt\ncom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemTransformer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n13805#2:189\n13806#2:193\n774#3:190\n865#3,2:191\n*S KotlinDebug\n*F\n+ 1 ItineraryItemTransformer.kt\ncom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemTransformer\n*L\n59#1:189\n59#1:193\n60#1:190\n60#1:191,2\n*E\n"})
public abstract class b<S, T> {
    private final Class<? extends T> classTarget;
    public static final int $stable = 8;

    public b(Class<? extends T> cls) {
        Intrinsics.checkNotNullParameter(cls, "classTarget");
        this.classTarget = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ m b(b bVar, ItineraryItem itineraryItem, boolean z, boolean z2, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transform");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            list = null;
        }
        return bVar.a(itineraryItem, z, z2, list);
    }

    public abstract m a(ItineraryItem itineraryItem, boolean forDashboard, boolean isFuturePlan, List<ItineraryItem> itineraryCacheItems);
}
