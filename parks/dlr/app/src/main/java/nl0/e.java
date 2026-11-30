package nl0;

import android.os.Handler;
import android.os.Looper;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0004R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lnl0/e;", "Lnl0/f$b;", "Lol0/a$c;", "<init>", "()V", Utils.Str.EMPTY_STRING, "Lnl0/g$a;", "componentSet", Utils.Str.EMPTY_STRING, "f", "(Ljava/util/Set;)Ljava/util/List;", "visibleFragments", Utils.Str.EMPTY_STRING, "c", "(Ljava/util/Set;)V", "a", "b", "Lnl0/e$b;", "Lnl0/e$b;", "getConfigChangeDetectionState", "()Lnl0/e$b;", "setConfigChangeDetectionState", "(Lnl0/e$b;)V", "configChangeDetectionState", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", Utils.Str.EMPTY_STRING, "Ljava/util/Set;", "currentVisibleFragments", "Ljava/lang/Runnable;", "d", "Ljava/lang/Runnable;", "runnable", "e", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nDebouncingComponentTransitionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebouncingComponentTransitionHandler.kt\nio/heap/autocapture/capture/util/DebouncingComponentTransitionHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 UnsafeRun.kt\nio/heap/autocapture/util/UnsafeRunKt\n*L\n1#1,123:1\n1549#2:124\n1620#2,3:125\n1045#2:128\n1855#2,2:134\n1855#2,2:136\n1549#2:138\n1620#2,3:139\n1549#2:142\n1620#2,3:143\n35#3,5:129\n40#3,8:146\n*S KotlinDebug\n*F\n+ 1 DebouncingComponentTransitionHandler.kt\nio/heap/autocapture/capture/util/DebouncingComponentTransitionHandler\n*L\n90#1:124\n90#1:125,3\n112#1:128\n45#1:134,2\n50#1:136,2\n56#1:138\n56#1:139,3\n57#1:142\n57#1:143,3\n32#1:129,5\n32#1:146,8\n*E\n"})
public final class e implements f.b, ol0.a.c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final e f = new e();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private b configChangeDetectionState = b.NO_CONFIG_CHANGE_DETECTED;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private Set<g.ComponentData> currentVisibleFragments = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Runnable runnable = new Runnable() { // from class: nl0.d
        @Override // java.lang.Runnable
        public final void run() {
            e.g(this.a);
        }
    };

    /* JADX INFO: renamed from: nl0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnl0/e$a;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Lnl0/e;", "INSTANCE", "Lnl0/e;", "a", "()Lnl0/e;", Utils.Str.EMPTY_STRING, "DEBOUNCING_INTERVAL", "J", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a() {
            return e.f;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnl0/e$b;", Utils.Str.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "NO_CONFIG_CHANGE_DETECTED", "CONFIG_CHANGE_STARTED", "CONFIG_CHANGE_COMPLETED", "autocapture_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public enum b {
        NO_CONFIG_CHANGE_DETECTED,
        CONFIG_CHANGE_STARTED,
        CONFIG_CHANGE_COMPLETED
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", Utils.Str.EMPTY_STRING, "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DebouncingComponentTransitionHandler.kt\nio/heap/autocapture/capture/util/DebouncingComponentTransitionHandler\n*L\n1#1,328:1\n112#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((g.ComponentData) t).getNodeInfo().getNodeName(), ((g.ComponentData) t2).getNodeInfo().getNodeName());
        }
    }

    private final List<g.ComponentData> f(Set<g.ComponentData> componentSet) {
        Set<g.ComponentData> set = componentSet;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (g.ComponentData componentDataB : set) {
            if (this.configChangeDetectionState == b.CONFIG_CHANGE_COMPLETED) {
                componentDataB = g.ComponentData.b(componentDataB, null, null, 0, 3, null);
            } else if (componentDataB.getTag() != null) {
                componentDataB = g.ComponentData.b(componentDataB, null, null, 0, 3, null);
            }
            arrayList.add(componentDataB);
        }
        return CollectionsKt.sortedWith(arrayList, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(e this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            if (am0.a.a.c()) {
                tl0.a aVar = tl0.a.a;
                return;
            }
            List<g.ComponentData> listF = this$0.f(this$0.currentVisibleFragments);
            List<g.ComponentData> listF2 = this$0.f(f.INSTANCE.a().d());
            List mutableList = CollectionsKt.toMutableList((Collection) listF);
            Iterator<T> it = listF2.iterator();
            while (it.hasNext()) {
                mutableList.remove((g.ComponentData) it.next());
            }
            List mutableList2 = CollectionsKt.toMutableList((Collection) listF2);
            Iterator<T> it2 = listF.iterator();
            while (it2.hasNext()) {
                mutableList2.remove((g.ComponentData) it2.next());
            }
            if (!mutableList.isEmpty() || !mutableList2.isEmpty()) {
                nl0.b bVar = nl0.b.a;
                List list = mutableList2;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((g.ComponentData) it3.next()).getNodeInfo());
                }
                List list2 = mutableList;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((g.ComponentData) it4.next()).getNodeInfo());
                }
                bVar.a(arrayList, arrayList2);
            }
            if (this$0.configChangeDetectionState == b.CONFIG_CHANGE_COMPLETED) {
                this$0.configChangeDetectionState = b.NO_CONFIG_CHANGE_DETECTED;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            this$0.currentVisibleFragments = linkedHashSet;
            linkedHashSet.addAll(f.INSTANCE.a().d());
            tl0.d dVar = tl0.d.a;
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            tl0.b bVar2 = tl0.b.a;
        }
    }

    @Override // ol0.a.c
    public void a() {
        this.configChangeDetectionState = b.CONFIG_CHANGE_STARTED;
    }

    @Override // ol0.a.c
    public void b() {
        this.configChangeDetectionState = b.CONFIG_CHANGE_COMPLETED;
    }

    @Override // nl0.f.b
    public void c(@NotNull Set<g.ComponentData> visibleFragments) {
        Intrinsics.checkNotNullParameter(visibleFragments, "visibleFragments");
        this.handler.removeCallbacks(this.runnable);
        this.handler.postDelayed(this.runnable, 100L);
    }
}
