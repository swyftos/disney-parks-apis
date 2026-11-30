package nl0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import wl0.NodeInfo;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnl0/a;", Utils.Str.EMPTY_STRING, "<init>", "()V", Utils.Str.EMPTY_STRING, "Lwl0/a;", "a", "()Ljava/util/List;", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nActiveContextsRetriever.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActiveContextsRetriever.kt\nio/heap/autocapture/capture/util/ActiveContextsRetriever\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,22:1\n1549#2:23\n1620#2,3:24\n1045#2:27\n*S KotlinDebug\n*F\n+ 1 ActiveContextsRetriever.kt\nio/heap/autocapture/capture/util/ActiveContextsRetriever\n*L\n16#1:23\n16#1:24,3\n19#1:27\n*E\n"})
public final class a {

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: nl0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", Utils.Str.EMPTY_STRING, "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ActiveContextsRetriever.kt\nio/heap/autocapture/capture/util/ActiveContextsRetriever\n*L\n1#1,328:1\n19#2:329\n*E\n"})
    public static final class C0040a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((NodeInfo) t).getNodeName(), ((NodeInfo) t2).getNodeName());
        }
    }

    private a() {
    }

    @NotNull
    public final List<NodeInfo> a() {
        ArrayList arrayList = new ArrayList();
        String strA = sl0.a.a.a();
        if (strA != null) {
            NodeInfo.C0056a c0056a = new NodeInfo.C0056a();
            c0056a.b(strA);
            arrayList.add(c0056a.a());
        }
        Set<g.ComponentData> setD = f.INSTANCE.a().d();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setD, 10));
        Iterator<T> it = setD.iterator();
        while (it.hasNext()) {
            arrayList2.add(((g.ComponentData) it.next()).getNodeInfo());
        }
        arrayList.addAll(arrayList2);
        return CollectionsKt.sortedWith(arrayList, new C0040a());
    }
}
