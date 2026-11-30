package z8;

import androidx.collection.m1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.i1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.k1;
import kotlin.o1;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010)\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00192\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010\u000b2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#J7\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010!\u001a\u00020 2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\bH\u0001¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0,H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0000¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00192\u0006\u00102\u001a\u00020 H\u0000¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u0006H\u0000¢\u0006\u0004\b6\u00107J!\u00109\u001a\u00020\u0019\"\b\b\u0000\u00108*\u00020\u00012\u0006\u00105\u001a\u00028\u0000H\u0000¢\u0006\u0004\b9\u0010:J7\u0010?\u001a\u00020\u0019\"\u0004\b\u0000\u001082\f\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000;2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060=H\u0000¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0E8AX\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010F\u001a\u0004\bG\u0010HR\"\u00102\u001a\u00020 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u00104R$\u0010Q\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u00107R.\u0010T\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00068\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010M\u001a\u0004\bR\u0010O\"\u0004\bS\u00107R$\u0010W\u001a\u00020 2\u0006\u00102\u001a\u00020 8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bU\u0010K\"\u0004\bV\u00104R\u0014\u0010Y\u001a\u00020\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010O¨\u0006Z"}, d2 = {"Lz8/b0;", ResidentOffersDataFactory.EMPTY_STRING, "Lu8/o1;", "graph", "<init>", "(Lu8/o1;)V", ResidentOffersDataFactory.EMPTY_STRING, "route", ResidentOffersDataFactory.EMPTY_STRING, "searchChildren", "searchParent", "Lu8/k1;", "lastVisited", "Lu8/k1$b;", "s", "(Ljava/lang/String;ZZLu8/k1;)Lu8/k1$b;", "bestMatch", "Lu8/i1;", "navDeepLinkRequest", "r", "(Lu8/k1$b;Lu8/i1;ZZLu8/k1;)Lu8/k1$b;", "superBestMatch", "q", "(Lu8/k1$b;Lu8/i1;)Lu8/k1$b;", "node", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Lu8/k1;)V", ResidentOffersDataFactory.EMPTY_STRING, "nodes", "c", "(Ljava/util/Collection;)V", ResidentOffersDataFactory.EMPTY_STRING, "resId", "d", "(I)Lu8/k1;", "matchingDest", "g", "(ILu8/k1;ZLu8/k1;)Lu8/k1;", "e", "(Ljava/lang/String;)Lu8/k1;", "searchParents", "f", "(Ljava/lang/String;Z)Lu8/k1;", ResidentOffersDataFactory.EMPTY_STRING, "p", "()Ljava/util/Iterator;", "superName", "i", "(Ljava/lang/String;)Ljava/lang/String;", "startDestId", "v", "(I)V", "startDestRoute", "x", "(Ljava/lang/String;)V", "T", "w", "(Ljava/lang/Object;)V", "Lkotlinx/serialization/KSerializer;", "serializer", "Lkotlin/Function1;", "parseRoute", "y", "(Lkotlinx/serialization/KSerializer;Lkotlin/jvm/functions/Function1;)V", "a", "Lu8/o1;", "getGraph", "()Lu8/o1;", "Landroidx/collection/m1;", "Landroidx/collection/m1;", "j", "()Landroidx/collection/m1;", "I", "l", "()I", "setStartDestId$navigation_common_release", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "t", "startDestIdName", "o", "A", "startDestinationRoute", "n", "z", "startDestinationId", "k", "startDestDisplayName", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavGraphImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphImpl.kt\nandroidx/navigation/internal/NavGraphImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,372:1\n1611#2,9:373\n1863#2:382\n1864#2:384\n1620#2:385\n1611#2,9:386\n1863#2:395\n1864#2:397\n1620#2:398\n1246#2,4:404\n1#3:383\n1#3:396\n1#3:399\n183#4,2:400\n462#5:402\n412#5:403\n*S KotlinDebug\n*F\n+ 1 NavGraphImpl.kt\nandroidx/navigation/internal/NavGraphImpl\n*L\n55#1:373,9\n55#1:382\n55#1:384\n55#1:385\n94#1:386,9\n94#1:395\n94#1:397\n94#1:398\n322#1:404,4\n55#1:383\n94#1:396\n221#1:400,2\n322#1:402\n322#1:403\n*E\n"})
public final class b0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final o1 graph;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final m1<k1> nodes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int startDestId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private String startDestIdName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private String startDestinationRoute;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0011"}, d2 = {"z8/b0$a", ResidentOffersDataFactory.EMPTY_STRING, "Lu8/k1;", ResidentOffersDataFactory.EMPTY_STRING, "hasNext", "()Z", "b", "()Lu8/k1;", ResidentOffersDataFactory.EMPTY_STRING, "remove", "()V", ResidentOffersDataFactory.EMPTY_STRING, "a", "I", "index", "Z", "wentToNext", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavGraphImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphImpl.kt\nandroidx/navigation/internal/NavGraphImpl$iterator$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1#2:373\n*E\n"})
    public static final class a implements Iterator<k1>, KMutableIterator {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private int index = -1;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean wentToNext;

        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k1 next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.wentToNext = true;
            m1<k1> m1VarJ = b0.this.j();
            int i = this.index + 1;
            this.index = i;
            return (k1) m1VarJ.r(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index + 1 < b0.this.j().p();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.wentToNext) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            m1<k1> m1VarJ = b0.this.j();
            ((k1) m1VarJ.r(this.index)).C(null);
            m1VarJ.n(this.index);
            this.index--;
            this.wentToNext = false;
        }
    }

    public b0(@NotNull o1 o1Var) {
        Intrinsics.checkNotNullParameter(o1Var, "graph");
        this.graph = o1Var;
        this.nodes = new m1<>(0, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ k1 h(b0 b0Var, int i, k1 k1Var, boolean z, k1 k1Var2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            k1Var2 = null;
        }
        return b0Var.g(i, k1Var, z, k1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String u(Object obj, k1 k1Var) {
        Intrinsics.checkNotNullParameter(k1Var, "startDestination");
        Map<String, kotlin.b0> mapK = k1Var.k();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapK.size()));
        Iterator<T> it = mapK.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((kotlin.b0) entry.getValue()).a());
        }
        return a9.o.r(obj, linkedHashMap);
    }

    public final void A(@Nullable String str) {
        int iHashCode;
        if (str == null) {
            iHashCode = 0;
        } else {
            if (Intrinsics.areEqual(str, this.graph.t())) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this.graph).toString());
            }
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            iHashCode = k1.INSTANCE.c(str).hashCode();
        }
        this.startDestId = iHashCode;
        this.startDestinationRoute = str;
    }

    public final void b(@NotNull k1 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int iP = node.p();
        String strT = node.t();
        if (iP == 0 && strT == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (this.graph.t() != null && Intrinsics.areEqual(strT, this.graph.t())) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + this.graph).toString());
        }
        if (iP == this.graph.p()) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + this.graph).toString());
        }
        k1 k1Var = (k1) this.nodes.e(iP);
        if (k1Var == node) {
            return;
        }
        if (node.getParent() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (k1Var != null) {
            k1Var.C(null);
        }
        node.C(this.graph);
        this.nodes.k(node.p(), node);
    }

    public final void c(@NotNull Collection<? extends k1> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        for (k1 k1Var : nodes) {
            if (k1Var != null) {
                b(k1Var);
            }
        }
    }

    @Nullable
    public final k1 d(int resId) {
        return h(this, resId, this.graph, false, null, 8, null);
    }

    @Nullable
    public final k1 e(@Nullable String route) {
        if (route == null || StringsKt.isBlank(route)) {
            return null;
        }
        return f(route, true);
    }

    @Nullable
    public final k1 f(@NotNull String route, boolean searchParents) {
        Object next;
        k1 k1Var;
        Intrinsics.checkNotNullParameter(route, "route");
        Iterator it = SequencesKt.asSequence(androidx.collection.o1.b(this.nodes)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            k1Var = (k1) next;
            if (StringsKt.equals$default(k1Var.t(), route, false, 2, (Object) null)) {
                break;
            }
        } while (k1Var.w(route) == null);
        k1 k1Var2 = (k1) next;
        if (k1Var2 != null) {
            return k1Var2;
        }
        if (!searchParents || this.graph.getParent() == null) {
            return null;
        }
        o1 parent = this.graph.getParent();
        Intrinsics.checkNotNull(parent);
        return parent.I(route);
    }

    @Nullable
    public final k1 g(int resId, @Nullable k1 lastVisited, boolean searchChildren, @Nullable k1 matchingDest) {
        k1 k1Var = (k1) this.nodes.e(resId);
        if (matchingDest != null) {
            if (Intrinsics.areEqual(k1Var, matchingDest) && Intrinsics.areEqual(k1Var.getParent(), matchingDest.getParent())) {
                return k1Var;
            }
            k1Var = null;
        } else if (k1Var != null) {
            return k1Var;
        }
        if (searchChildren) {
            Iterator it = SequencesKt.asSequence(androidx.collection.o1.b(this.nodes)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    k1Var = null;
                    break;
                }
                k1 k1Var2 = (k1) it.next();
                k1 k1VarK = (!(k1Var2 instanceof o1) || Intrinsics.areEqual(k1Var2, lastVisited)) ? null : ((o1) k1Var2).K(resId, this.graph, true, matchingDest);
                if (k1VarK != null) {
                    k1Var = k1VarK;
                    break;
                }
            }
        }
        if (k1Var != null) {
            return k1Var;
        }
        if (this.graph.getParent() == null || Intrinsics.areEqual(this.graph.getParent(), lastVisited)) {
            return null;
        }
        o1 parent = this.graph.getParent();
        Intrinsics.checkNotNull(parent);
        return parent.K(resId, this.graph, searchChildren, matchingDest);
    }

    @NotNull
    public final String i(@NotNull String superName) {
        Intrinsics.checkNotNullParameter(superName, "superName");
        return this.graph.p() != 0 ? superName : "the root navigation";
    }

    @NotNull
    public final m1<k1> j() {
        return this.nodes;
    }

    @NotNull
    public final String k() {
        if (this.startDestIdName == null) {
            String strValueOf = this.startDestinationRoute;
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.startDestId);
            }
            this.startDestIdName = strValueOf;
        }
        String str = this.startDestIdName;
        Intrinsics.checkNotNull(str);
        return str;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getStartDestId() {
        return this.startDestId;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getStartDestIdName() {
        return this.startDestIdName;
    }

    public final int n() {
        return this.startDestId;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getStartDestinationRoute() {
        return this.startDestinationRoute;
    }

    @NotNull
    public final Iterator<k1> p() {
        return new a();
    }

    @Nullable
    public final k1.b q(@Nullable k1.b superBestMatch, @NotNull i1 navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        return r(superBestMatch, navDeepLinkRequest, true, false, this.graph);
    }

    @Nullable
    public final k1.b r(@Nullable k1.b bestMatch, @NotNull i1 navDeepLinkRequest, boolean searchChildren, boolean searchParent, @NotNull k1 lastVisited) {
        k1.b bVar;
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        Intrinsics.checkNotNullParameter(lastVisited, "lastVisited");
        k1.b bVarP = null;
        if (searchChildren) {
            o1 o1Var = this.graph;
            ArrayList arrayList = new ArrayList();
            for (k1 k1Var : o1Var) {
                k1.b bVarV = !Intrinsics.areEqual(k1Var, lastVisited) ? k1Var.v(navDeepLinkRequest) : null;
                if (bVarV != null) {
                    arrayList.add(bVarV);
                }
            }
            bVar = (k1.b) CollectionsKt.maxOrNull(arrayList);
        } else {
            bVar = null;
        }
        o1 parent = this.graph.getParent();
        if (parent != null && searchParent && !Intrinsics.areEqual(parent, lastVisited)) {
            bVarP = parent.P(navDeepLinkRequest, searchChildren, true, this.graph);
        }
        return (k1.b) CollectionsKt.maxOrNull(CollectionsKt.listOfNotNull(new k1.b[]{bestMatch, bVar, bVarP}));
    }

    @Nullable
    public final k1.b s(@NotNull String route, boolean searchChildren, boolean searchParent, @NotNull k1 lastVisited) {
        k1.b bVar;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(lastVisited, "lastVisited");
        k1.b bVarW = this.graph.w(route);
        k1.b bVarR = null;
        if (searchChildren) {
            o1 o1Var = this.graph;
            ArrayList arrayList = new ArrayList();
            for (k1 k1Var : o1Var) {
                k1.b bVarR2 = Intrinsics.areEqual(k1Var, lastVisited) ? null : k1Var instanceof o1 ? ((o1) k1Var).R(route, true, false, this.graph) : k1Var.w(route);
                if (bVarR2 != null) {
                    arrayList.add(bVarR2);
                }
            }
            bVar = (k1.b) CollectionsKt.maxOrNull(arrayList);
        } else {
            bVar = null;
        }
        o1 parent = this.graph.getParent();
        if (parent != null && searchParent && !Intrinsics.areEqual(parent, lastVisited)) {
            bVarR = parent.R(route, searchChildren, true, this.graph);
        }
        return (k1.b) CollectionsKt.maxOrNull(CollectionsKt.listOfNotNull(new k1.b[]{bVarW, bVar, bVarR}));
    }

    public final void t(@Nullable String str) {
        this.startDestIdName = str;
    }

    public final void v(int startDestId) {
        z(startDestId);
    }

    public final <T> void w(@NotNull final T startDestRoute) {
        Intrinsics.checkNotNullParameter(startDestRoute, "startDestRoute");
        y(SerializersKt.serializer(Reflection.getOrCreateKotlinClass(startDestRoute.getClass())), new Function1() { // from class: z8.a0
            public final Object invoke(Object obj) {
                return b0.u(startDestRoute, (k1) obj);
            }
        });
    }

    public final void x(@NotNull String startDestRoute) {
        Intrinsics.checkNotNullParameter(startDestRoute, "startDestRoute");
        A(startDestRoute);
    }

    public final <T> void y(@NotNull KSerializer<T> serializer, @NotNull Function1<? super k1, String> parseRoute) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(parseRoute, "parseRoute");
        int iJ = a9.o.j(serializer);
        k1 k1VarD = d(iJ);
        if (k1VarD != null) {
            A((String) parseRoute.invoke(k1VarD));
            this.startDestId = iJ;
        } else {
            throw new IllegalStateException(("Cannot find startDestination " + serializer.getDescriptor().getSerialName() + " from NavGraph. Ensure the starting NavDestination was added with route from KClass.").toString());
        }
    }

    public final void z(int i) {
        if (i != this.graph.p()) {
            if (this.startDestinationRoute != null) {
                A(null);
            }
            this.startDestId = i;
            this.startDestIdName = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i + " cannot use the same id as the graph " + this.graph).toString());
    }
}
