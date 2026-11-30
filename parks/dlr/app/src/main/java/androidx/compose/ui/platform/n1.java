package androidx.compose.ui.platform;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 (2\u00020\u0001:\u0002,\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0012j\b\u0012\u0004\u0012\u00020\u0006`\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JC\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0012j\b\u0012\u0004\u0012\u00020\u0006`\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJK\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0012j\b\u0012\u0004\u0012\u00020\u0006`\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0012j\b\u0012\u0004\u0012\u00020\u0006`\u00132\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J;\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0012j\b\u0012\u0004\u0012\u00020\u0006`\u00132\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J'\u0010'\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b'\u0010\rJ'\u0010(\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b(\u0010\u0011R\u0014\u0010+\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u0010.\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010*R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00100R$\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0012j\b\u0012\u0004\u0012\u00020\u0006`\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00102¨\u00064"}, d2 = {"Landroidx/compose/ui/platform/n1;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "root", "Landroid/view/View;", "focused", "j", "(Landroid/view/ViewGroup;Landroid/view/View;)Landroid/view/ViewGroup;", "", "direction", "i", "(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;", "Landroid/graphics/Rect;", "focusedRect", "c", "(Landroid/view/ViewGroup;Landroid/graphics/Rect;I)Landroid/view/View;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "focusables", "e", "(Landroid/view/ViewGroup;Landroid/view/View;Landroid/graphics/Rect;ILjava/util/ArrayList;)Landroid/view/View;", "h", "(Ljava/util/ArrayList;Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;", "", "n", "(Landroid/view/ViewGroup;Landroid/graphics/Rect;)V", "o", "g", "(Landroid/view/ViewGroup;Landroid/view/View;Landroid/graphics/Rect;Ljava/util/ArrayList;I)Landroid/view/View;", "count", "k", "(Landroid/view/View;Ljava/util/ArrayList;I)Landroid/view/View;", "l", "id", "", "m", "(I)Z", "d", "f", "a", "Landroid/graphics/Rect;", "cachedFocusedRect", "b", "bestCandidateRect", "otherRect", "Landroidx/compose/ui/platform/n1$c;", "Landroidx/compose/ui/platform/n1$c;", "userSpecifiedFocusComparator", "Ljava/util/ArrayList;", "tmpList", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusFinderCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusFinderCompat.android.kt\nandroidx/compose/ui/platform/FocusFinderCompat\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,688:1\n1#2:689\n35#3,5:690\n*S KotlinDebug\n*F\n+ 1 FocusFinderCompat.android.kt\nandroidx/compose/ui/platform/FocusFinderCompat\n*L\n309#1:690,5\n*E\n"})
public final class n1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5882g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final a f5883h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Rect cachedFocusedRect = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Rect bestCandidateRect = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Rect otherRect = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c userSpecifiedFocusComparator = new c(new c.a() { // from class: androidx.compose.ui.platform.m1
        @Override // androidx.compose.ui.platform.n1.c.a
        public final View a(View view, View view2) {
            return n1.p(this.f5878a, view, view2);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ArrayList<View> tmpList = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/n1$a", "Ljava/lang/ThreadLocal;", "Landroidx/compose/ui/platform/n1;", "a", "()Landroidx/compose/ui/platform/n1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends ThreadLocal<n1> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n1 initialValue() {
            return new n1();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.n1$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/n1$b;", "", "<init>", "()V", "Landroidx/compose/ui/platform/n1;", "a", "()Landroidx/compose/ui/platform/n1;", "instance", "androidx/compose/ui/platform/n1$a", "FocusFinderThreadLocal", "Landroidx/compose/ui/platform/n1$a;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final n1 a() {
            n1 n1Var = n1.f5883h.get();
            Intrinsics.checkNotNull(n1Var);
            return n1Var;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002`\u0003:\u0001\u0017B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u00020\b2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u000bj\b\u0012\u0004\u0012\u00020\u0002`\f2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Landroidx/compose/ui/platform/n1$c;", "Ljava/util/Comparator;", "Landroid/view/View;", "Lkotlin/Comparator;", "Landroidx/compose/ui/platform/n1$c$a;", "mNextFocusGetter", "<init>", "(Landroidx/compose/ui/platform/n1$c$a;)V", "", "b", "()V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "focusables", "root", "c", "(Ljava/util/ArrayList;Landroid/view/View;)V", "head", "d", "(Landroid/view/View;)V", "first", "second", "", "a", "(Landroid/view/View;Landroid/view/View;)I", "Landroidx/compose/ui/platform/n1$c$a;", "Landroidx/collection/t0;", "Landroidx/collection/t0;", "nextFoci", "Landroidx/collection/u0;", "Landroidx/collection/u0;", "isConnectedTo", "headsOfChains", "Landroidx/collection/p0;", "e", "Landroidx/collection/p0;", "originalOrdinal", "f", "Landroid/view/View;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFocusFinderCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusFinderCompat.android.kt\nandroidx/compose/ui/platform/FocusFinderCompat$UserSpecifiedFocusComparator\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,688:1\n71#2,5:689\n53#2,5:694\n53#2,5:699\n*S KotlinDebug\n*F\n+ 1 FocusFinderCompat.android.kt\nandroidx/compose/ui/platform/FocusFinderCompat$UserSpecifiedFocusComparator\n*L\n389#1:689,5\n391#1:694,5\n399#1:699,5\n*E\n"})
    static final class c implements Comparator<View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final a mNextFocusGetter;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final androidx.collection.t0<View, View> nextFoci = androidx.collection.g1.c();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final androidx.collection.u0<View> isConnectedTo = androidx.collection.i1.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final androidx.collection.t0<View, View> headsOfChains = androidx.collection.g1.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final androidx.collection.p0<View> originalOrdinal = androidx.collection.z0.b();

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private View root;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bæ\u0080\u0001\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/n1$c$a;", "", "Landroid/view/View;", "root", "view", "a", "(Landroid/view/View;Landroid/view/View;)Landroid/view/View;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public interface a {
            @Nullable
            View a(@NotNull View root, @NotNull View view);
        }

        public c(@NotNull a aVar) {
            this.mNextFocusGetter = aVar;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(@Nullable View first, @Nullable View second) {
            if (first == second) {
                return 0;
            }
            if (first == null) {
                return -1;
            }
            if (second == null) {
                return 1;
            }
            View viewE = this.headsOfChains.e(first);
            View viewE2 = this.headsOfChains.e(second);
            if (viewE == viewE2 && viewE != null) {
                if (first == viewE) {
                    return -1;
                }
                return (second == viewE || this.nextFoci.e(first) == null) ? 1 : -1;
            }
            if (viewE != null) {
                first = viewE;
            }
            if (viewE2 != null) {
                second = viewE2;
            }
            if (viewE == null && viewE2 == null) {
                return 0;
            }
            return this.originalOrdinal.c(first) < this.originalOrdinal.c(second) ? -1 : 1;
        }

        public final void b() {
            this.root = null;
            this.headsOfChains.k();
            this.isConnectedTo.m();
            this.originalOrdinal.j();
            this.nextFoci.k();
        }

        public final void c(@NotNull ArrayList<View> focusables, @NotNull View root) {
            this.root = root;
            int size = focusables.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.originalOrdinal.u(focusables.get(i6), i6);
            }
            int size2 = focusables.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    int i7 = size2 - 1;
                    View view = focusables.get(size2);
                    View viewA = this.mNextFocusGetter.a(root, view);
                    if (viewA != null && this.originalOrdinal.a(viewA)) {
                        this.nextFoci.x(view, viewA);
                        this.isConnectedTo.h(viewA);
                    }
                    if (i7 < 0) {
                        break;
                    } else {
                        size2 = i7;
                    }
                }
            }
            int size3 = focusables.size() - 1;
            if (size3 < 0) {
                return;
            }
            while (true) {
                int i8 = size3 - 1;
                View view2 = focusables.get(size3);
                if (this.nextFoci.e(view2) != null && !this.isConnectedTo.a(view2)) {
                    d(view2);
                }
                if (i8 < 0) {
                    return;
                } else {
                    size3 = i8;
                }
            }
        }

        public final void d(@NotNull View head) {
            View view = head;
            while (head != null) {
                View viewE = this.headsOfChains.e(head);
                if (viewE != null) {
                    if (viewE == view) {
                        return;
                    }
                    head = view;
                    view = viewE;
                }
                this.headsOfChains.x(head, view);
                head = this.nextFoci.e(head);
            }
        }
    }

    private final View c(ViewGroup root, Rect focusedRect, int direction) {
        ViewGroup viewGroupJ = j(root, null);
        ArrayList<View> arrayList = this.tmpList;
        try {
            arrayList.clear();
            o1.d(viewGroupJ, arrayList, direction);
            if (arrayList.isEmpty()) {
                return null;
            }
            return e(viewGroupJ, null, focusedRect, direction, arrayList);
        } finally {
            arrayList.clear();
        }
    }

    private final View e(ViewGroup root, View focused, Rect focusedRect, int direction, ArrayList<View> focusables) {
        Rect rect = this.cachedFocusedRect;
        if (focused != null) {
            focused.getFocusedRect(rect);
            root.offsetDescendantRectToMyCoords(focused, rect);
        } else if (focusedRect != null) {
            rect.set(focusedRect);
        } else if (direction != 1) {
            if (direction != 2) {
                if (direction == 17 || direction == 33) {
                    n(root, rect);
                } else if (direction == 66 || direction == 130) {
                    o(root, rect);
                }
            } else if (root.getLayoutDirection() == 1) {
                n(root, rect);
            } else {
                o(root, rect);
            }
        } else if (root.getLayoutDirection() == 1) {
            o(root, rect);
        } else {
            n(root, rect);
        }
        if (direction == 1 || direction == 2) {
            return h(focusables, root, focused, direction);
        }
        if (direction == 17 || direction == 33 || direction == 66 || direction == 130) {
            return g(root, focused, rect, focusables, direction);
        }
        throw new IllegalArgumentException("Unknown direction: " + direction);
    }

    private final View g(ViewGroup root, View focused, Rect focusedRect, ArrayList<View> focusables, int direction) {
        this.bestCandidateRect.set(focusedRect);
        if (direction == 17) {
            this.bestCandidateRect.offset(focusedRect.width() + 1, 0);
        } else if (direction == 33) {
            this.bestCandidateRect.offset(0, focusedRect.height() + 1);
        } else if (direction == 66) {
            this.bestCandidateRect.offset((-focusedRect.width()) - 1, 0);
        } else if (direction == 130) {
            this.bestCandidateRect.offset(0, (-focusedRect.height()) - 1);
        }
        int size = focusables.size();
        View view = null;
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = focusables.get(i6);
            if (!Intrinsics.areEqual(view2, focused) && !Intrinsics.areEqual(view2, root)) {
                view2.getFocusedRect(this.otherRect);
                root.offsetDescendantRectToMyCoords(view2, this.otherRect);
                h2.g gVarE = androidx.compose.ui.graphics.p1.e(this.otherRect);
                h2.g gVarE2 = androidx.compose.ui.graphics.p1.e(this.bestCandidateRect);
                h2.g gVarE3 = androidx.compose.ui.graphics.p1.e(focusedRect);
                androidx.compose.ui.focus.d dVarD = androidx.compose.ui.focus.f.d(direction);
                if (androidx.compose.ui.focus.v.m(gVarE, gVarE2, gVarE3, dVarD != null ? dVarD.getValue() : androidx.compose.ui.focus.d.INSTANCE.e())) {
                    this.bestCandidateRect.set(this.otherRect);
                    view = view2;
                }
            }
        }
        return view;
    }

    @SuppressLint({"AsCollectionCall"})
    private final View h(ArrayList<View> focusables, ViewGroup root, View focused, int direction) {
        ArrayList<View> arrayList;
        try {
            this.userSpecifiedFocusComparator.c(focusables, root);
            Collections.sort(focusables, this.userSpecifiedFocusComparator);
            this.userSpecifiedFocusComparator.b();
            int size = focusables.size();
            View viewL = null;
            if (size < 2) {
                return null;
            }
            if (direction == 1) {
                arrayList = focusables;
                viewL = l(focused, arrayList, size);
            } else if (direction == 2) {
                arrayList = focusables;
                viewL = k(focused, arrayList, size);
            } else if (direction == 17 || direction == 33 || direction == 66 || direction == 130) {
                arrayList = focusables;
                viewL = g(root, focused, this.cachedFocusedRect, arrayList, direction);
            } else {
                arrayList = focusables;
            }
            return viewL == null ? arrayList.get(size - 1) : viewL;
        } catch (Throwable th) {
            this.userSpecifiedFocusComparator.b();
            throw th;
        }
    }

    private final View i(ViewGroup root, View focused, int direction) {
        View viewE = o1.e(focused, root, direction);
        boolean z5 = true;
        View viewE2 = viewE;
        while (viewE != null) {
            if (viewE.isFocusable() && viewE.getVisibility() == 0 && (!viewE.isInTouchMode() || viewE.isFocusableInTouchMode())) {
                return viewE;
            }
            viewE = o1.e(viewE, root, direction);
            boolean z6 = !z5;
            if (!z5) {
                viewE2 = viewE2 != null ? o1.e(viewE2, root, direction) : null;
                if (viewE2 == viewE) {
                    break;
                }
            }
            z5 = z6;
        }
        return null;
    }

    private final ViewGroup j(ViewGroup root, View focused) {
        if (focused != null && focused != root) {
            ViewParent parent = focused.getParent();
            ViewGroup viewGroup = null;
            while (parent instanceof ViewGroup) {
                if (parent == root) {
                    if (viewGroup == null) {
                        break;
                    }
                    return viewGroup;
                }
                ViewGroup viewGroup2 = (ViewGroup) parent;
                if (viewGroup2.getTouchscreenBlocksFocus() && focused.getContext().getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
                    viewGroup = viewGroup2;
                }
                parent = viewGroup2.getParent();
            }
        }
        return root;
    }

    private final View k(View focused, ArrayList<View> focusables, int count) {
        int iLastIndexOf;
        int i6;
        if (count < 2) {
            return null;
        }
        return (focused == null || (iLastIndexOf = focusables.lastIndexOf(focused)) < 0 || (i6 = iLastIndexOf + 1) >= count) ? focusables.get(0) : focusables.get(i6);
    }

    private final View l(View focused, ArrayList<View> focusables, int count) {
        int iIndexOf;
        if (count < 2) {
            return null;
        }
        return (focused == null || (iIndexOf = focusables.indexOf(focused)) <= 0) ? focusables.get(count - 1) : focusables.get(iIndexOf - 1);
    }

    private final boolean m(int id) {
        return (id == 0 || id == -1) ? false : true;
    }

    private final void n(ViewGroup root, Rect focusedRect) {
        int scrollY = root.getScrollY() + root.getHeight();
        int scrollX = root.getScrollX() + root.getWidth();
        focusedRect.set(scrollX, scrollY, scrollX, scrollY);
    }

    private final void o(ViewGroup root, Rect focusedRect) {
        int scrollY = root.getScrollY();
        int scrollX = root.getScrollX();
        focusedRect.set(scrollX, scrollY, scrollX, scrollY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View p(n1 n1Var, View view, View view2) {
        if (n1Var.m(view2.getNextFocusForwardId())) {
            return o1.e(view2, view, 2);
        }
        return null;
    }

    @Nullable
    public final View d(@NotNull ViewGroup root, @NotNull View focused, int direction) {
        ViewGroup viewGroupJ = j(root, focused);
        View viewI = i(viewGroupJ, focused, direction);
        if (viewI != null) {
            return viewI;
        }
        ArrayList<View> arrayList = this.tmpList;
        try {
            arrayList.clear();
            o1.d(viewGroupJ, arrayList, direction);
            if (!arrayList.isEmpty()) {
                viewI = e(viewGroupJ, focused, null, direction, arrayList);
            }
            return viewI;
        } finally {
            arrayList.clear();
        }
    }

    @Nullable
    public final View f(@NotNull ViewGroup root, @NotNull Rect focusedRect, int direction) {
        this.cachedFocusedRect.set(focusedRect);
        return c(root, this.cachedFocusedRect, direction);
    }
}
