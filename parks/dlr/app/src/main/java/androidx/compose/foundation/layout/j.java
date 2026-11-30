package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b*\bÇ\u0002\u0018\u00002\u00020\u0001:\u00052\u001c)B$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001e\u0010\u001bJ/\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001f\u0010\u001bJ/\u0010 \u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b \u0010\u001bJ/\u0010!\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b!\u0010\u001bR \u0010'\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010\u0003\u001a\u0004\b$\u0010%R \u0010+\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010#\u0012\u0004\b*\u0010\u0003\u001a\u0004\b)\u0010%R \u00101\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\u0003\u001a\u0004\b.\u0010/R \u00104\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010-\u0012\u0004\b3\u0010\u0003\u001a\u0004\b,\u0010/R \u00108\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u00105\u0012\u0004\b7\u0010\u0003\u001a\u0004\b2\u00106R \u0010<\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u00105\u0012\u0004\b;\u0010\u0003\u001a\u0004\b:\u00106R \u0010?\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u00105\u0012\u0004\b>\u0010\u0003\u001a\u0004\b=\u00106R \u0010A\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u00105\u0012\u0004\b@\u0010\u0003\u001a\u0004\b9\u00106¨\u0006C"}, d2 = {"Landroidx/compose/foundation/layout/j;", "", "<init>", "()V", "Lx3/h;", "space", "Landroidx/compose/foundation/layout/j$f;", "r", "(F)Landroidx/compose/foundation/layout/j$f;", "Lb2/e$b;", "alignment", "Landroidx/compose/foundation/layout/j$e;", "s", "(FLb2/e$b;)Landroidx/compose/foundation/layout/j$e;", "Lb2/e$c;", "Landroidx/compose/foundation/layout/j$m;", "t", "(FLb2/e$c;)Landroidx/compose/foundation/layout/j$m;", "", "totalSize", "", "size", "outPosition", "", "reverseInput", "", "n", "(I[I[IZ)V", "m", "([I[IZ)V", "l", "q", "p", "o", "b", "Landroidx/compose/foundation/layout/j$e;", "j", "()Landroidx/compose/foundation/layout/j$e;", "getStart$annotations", "Start", "c", "f", "getEnd$annotations", "End", "d", "Landroidx/compose/foundation/layout/j$m;", "k", "()Landroidx/compose/foundation/layout/j$m;", "getTop$annotations", "Top", "e", "getBottom$annotations", "Bottom", "Landroidx/compose/foundation/layout/j$f;", "()Landroidx/compose/foundation/layout/j$f;", "getCenter$annotations", "Center", "g", "i", "getSpaceEvenly$annotations", "SpaceEvenly", "h", "getSpaceBetween$annotations", "SpaceBetween", "getSpaceAround$annotations", "SpaceAround", "a", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,711:1\n702#1,2:717\n705#1,5:722\n702#1,2:727\n705#1,5:732\n702#1,2:740\n705#1,5:746\n702#1,2:754\n705#1,5:760\n702#1,2:768\n705#1,5:774\n702#1,2:782\n705#1,5:788\n113#2:712\n113#2:713\n12862#3,3:714\n13504#3,3:719\n13504#3,3:729\n12862#3,3:737\n13504#3,2:742\n13506#3:745\n12862#3,3:751\n13504#3,2:756\n13506#3:759\n12862#3,3:765\n13504#3,2:770\n13506#3:773\n12862#3,3:779\n13504#3,2:784\n13506#3:787\n13504#3,3:793\n26#4:744\n26#4:758\n26#4:772\n26#4:786\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement\n*L\n614#1:717,2\n614#1:722,5\n622#1:727,2\n622#1:732,5\n636#1:740,2\n636#1:746,5\n651#1:754,2\n651#1:760,5\n675#1:768,2\n675#1:774,5\n695#1:782,2\n695#1:788,5\n339#1:712\n351#1:713\n612#1:714,3\n614#1:719,3\n622#1:729,3\n634#1:737,3\n636#1:742,2\n636#1:745\n648#1:751,3\n651#1:756,2\n651#1:759\n665#1:765,3\n675#1:770,2\n675#1:773\n687#1:779,3\n695#1:784,2\n695#1:787\n703#1:793,3\n637#1:744\n652#1:758\n676#1:772\n696#1:786\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f3637a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final e Start = new k();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final e End = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m Top = new l();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m Bottom = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f Center = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f SpaceEvenly = new i();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f SpaceBetween = new h();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f SpaceAround = new g();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\rR \u0010\u0012\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u000b\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0010\u0010\rR \u0010\u0015\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\n\u0010\rR \u0010\u0019\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\rR \u0010\u001d\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u000b\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001b\u0010\rR \u0010!\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u000b\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001f\u0010\r¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/j$a;", "", "<init>", "()V", "Lx3/h;", "space", "Landroidx/compose/foundation/layout/j$f;", "c", "(F)Landroidx/compose/foundation/layout/j$f;", "Landroidx/compose/foundation/layout/j$e;", "b", "Landroidx/compose/foundation/layout/j$e;", "a", "()Landroidx/compose/foundation/layout/j$e;", "getLeft$annotations", "Left", "getCenter", "getCenter$annotations", "Center", "d", "getRight$annotations", "Right", "e", "getSpaceBetween", "getSpaceBetween$annotations", "SpaceBetween", "f", "getSpaceEvenly", "getSpaceEvenly$annotations", "SpaceEvenly", "g", "getSpaceAround", "getSpaceAround$annotations", "SpaceAround", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Absolute\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,711:1\n113#2:712\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Absolute\n*L\n554#1:712\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f3646a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final e Left = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final e Center = new C0034a();

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final e Right = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final e SpaceBetween = new e();

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final e SpaceEvenly = new f();

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final e SpaceAround = new d();

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.j$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/j$a$a", "Landroidx/compose/foundation/layout/j$e;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0034a implements e {
            C0034a() {
            }

            @Override // androidx.compose.foundation.layout.j.e
            public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
                j.f3637a.l(i6, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Center";
            }
        }

        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/j$a$b", "Landroidx/compose/foundation/layout/j$e;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class b implements e {
            b() {
            }

            @Override // androidx.compose.foundation.layout.j.e
            public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
                j.f3637a.m(iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Left";
            }
        }

        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/j$a$c", "Landroidx/compose/foundation/layout/j$e;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class c implements e {
            c() {
            }

            @Override // androidx.compose.foundation.layout.j.e
            public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
                j.f3637a.n(i6, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#Right";
            }
        }

        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/j$a$d", "Landroidx/compose/foundation/layout/j$e;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class d implements e {
            d() {
            }

            @Override // androidx.compose.foundation.layout.j.e
            public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
                j.f3637a.o(i6, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceAround";
            }
        }

        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/j$a$e", "Landroidx/compose/foundation/layout/j$e;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class e implements e {
            e() {
            }

            @Override // androidx.compose.foundation.layout.j.e
            public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
                j.f3637a.p(i6, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceBetween";
            }
        }

        @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/j$a$f", "Landroidx/compose/foundation/layout/j$e;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class f implements e {
            f() {
            }

            @Override // androidx.compose.foundation.layout.j.e
            public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
                j.f3637a.q(i6, iArr, iArr2, false);
            }

            public String toString() {
                return "AbsoluteArrangement#SpaceEvenly";
            }
        }

        private a() {
        }

        @NotNull
        public final e a() {
            return Left;
        }

        @NotNull
        public final e b() {
            return Right;
        }

        @NotNull
        public final f c(float space) {
            Function2 function2 = null;
            return new C0035j(space, false, function2, function2);
        }
    }

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/foundation/layout/j$b", "Landroidx/compose/foundation/layout/j$m;", "Lx3/d;", "", "totalSize", "", "sizes", "outPositions", "", "b", "(Lx3/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements m {
        b() {
        }

        @Override // androidx.compose.foundation.layout.j.m
        public void b(x3.d dVar, int i6, int[] iArr, int[] iArr2) {
            j.f3637a.n(i6, iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Bottom";
        }
    }

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"androidx/compose/foundation/layout/j$c", "Landroidx/compose/foundation/layout/j$f;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "b", "(Lx3/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Lx3/h;", "a", "F", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Center$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,711:1\n113#2:712\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Center$1\n*L\n182#1:712\n*E\n"})
    public static final class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float spacing = x3.h.h(0);

        c() {
        }

        @Override // androidx.compose.foundation.layout.j.e, androidx.compose.foundation.layout.j.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.j.m
        public void b(x3.d dVar, int i6, int[] iArr, int[] iArr2) {
            j.f3637a.l(i6, iArr, iArr2, false);
        }

        @Override // androidx.compose.foundation.layout.j.e
        public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
            if (tVar == x3.t.Ltr) {
                j.f3637a.l(i6, iArr, iArr2, false);
            } else {
                j.f3637a.l(i6, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#Center";
        }
    }

    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/j$d", "Landroidx/compose/foundation/layout/j$e;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements e {
        d() {
        }

        @Override // androidx.compose.foundation.layout.j.e
        public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
            if (tVar == x3.t.Ltr) {
                j.f3637a.n(i6, iArr, iArr2, false);
            } else {
                j.f3637a.m(iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#End";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/j$e;", "", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "Lx3/h;", "a", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Horizontal\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,711:1\n113#2:712\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Horizontal\n*L\n50#1:712\n*E\n"})
    public interface e {
        /* JADX INFO: renamed from: a */
        default float getSpacing() {
            return x3.h.h(0);
        }

        void c(@NotNull x3.d dVar, int i6, @NotNull int[] iArr, @NotNull x3.t tVar, @NotNull int[] iArr2);
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u00012\u00020\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/j$f;", "Landroidx/compose/foundation/layout/j$e;", "Landroidx/compose/foundation/layout/j$m;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,711:1\n113#2:712\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical\n*L\n101#1:712\n*E\n"})
    public interface f extends e, m {
    }

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"androidx/compose/foundation/layout/j$g", "Landroidx/compose/foundation/layout/j$f;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "b", "(Lx3/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Lx3/h;", "a", "F", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceAround$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,711:1\n113#2:712\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceAround$1\n*L\n265#1:712\n*E\n"})
    public static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float spacing = x3.h.h(0);

        g() {
        }

        @Override // androidx.compose.foundation.layout.j.e, androidx.compose.foundation.layout.j.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.j.m
        public void b(x3.d dVar, int i6, int[] iArr, int[] iArr2) {
            j.f3637a.o(i6, iArr, iArr2, false);
        }

        @Override // androidx.compose.foundation.layout.j.e
        public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
            if (tVar == x3.t.Ltr) {
                j.f3637a.o(i6, iArr, iArr2, false);
            } else {
                j.f3637a.o(i6, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#SpaceAround";
        }
    }

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"androidx/compose/foundation/layout/j$h", "Landroidx/compose/foundation/layout/j$f;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "b", "(Lx3/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Lx3/h;", "a", "F", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceBetween$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,711:1\n113#2:712\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceBetween$1\n*L\n237#1:712\n*E\n"})
    public static final class h implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float spacing = x3.h.h(0);

        h() {
        }

        @Override // androidx.compose.foundation.layout.j.e, androidx.compose.foundation.layout.j.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.j.m
        public void b(x3.d dVar, int i6, int[] iArr, int[] iArr2) {
            j.f3637a.p(i6, iArr, iArr2, false);
        }

        @Override // androidx.compose.foundation.layout.j.e
        public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
            if (tVar == x3.t.Ltr) {
                j.f3637a.p(i6, iArr, iArr2, false);
            } else {
                j.f3637a.p(i6, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#SpaceBetween";
        }
    }

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"androidx/compose/foundation/layout/j$i", "Landroidx/compose/foundation/layout/j$f;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "b", "(Lx3/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "Lx3/h;", "a", "F", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceEvenly$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,711:1\n113#2:712\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceEvenly$1\n*L\n210#1:712\n*E\n"})
    public static final class i implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float spacing = x3.h.h(0);

        i() {
        }

        @Override // androidx.compose.foundation.layout.j.e, androidx.compose.foundation.layout.j.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.j.m
        public void b(x3.d dVar, int i6, int[] iArr, int[] iArr2) {
            j.f3637a.q(i6, iArr, iArr2, false);
        }

        @Override // androidx.compose.foundation.layout.j.e
        public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
            if (tVar == x3.t.Ltr) {
                j.f3637a.q(i6, iArr, iArr2, false);
            } else {
                j.f3637a.q(i6, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#SpaceEvenly";
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.j$j, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0013\u001a\u00020\u0012*\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\u00020\u0012*\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b%\u0010&R+\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010+\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b \u0010#¨\u0006,"}, d2 = {"Landroidx/compose/foundation/layout/j$j;", "Landroidx/compose/foundation/layout/j$f;", "Lx3/h;", "space", "", "rtlMirror", "Lkotlin/Function2;", "", "Lx3/t;", "alignment", "<init>", "(FZLkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx3/d;", "totalSize", "", "sizes", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "b", "(Lx3/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "F", "getSpace-D9Ej5fM", "()F", "Z", "getRtlMirror", "()Z", "Lkotlin/jvm/functions/Function2;", "getAlignment", "()Lkotlin/jvm/functions/Function2;", "d", "spacing", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpacedAligned\n+ 2 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,711:1\n702#2,2:712\n705#2,5:717\n13504#3,3:714\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpacedAligned\n*L\n584#1:712,2\n584#1:717,5\n584#1:714,3\n*E\n"})
    public static final /* data */ class C0035j implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float space;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean rtlMirror;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final Function2<Integer, x3.t, Integer> alignment;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final float spacing;

        public /* synthetic */ C0035j(float f6, boolean z5, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f6, z5, function2);
        }

        @Override // androidx.compose.foundation.layout.j.e, androidx.compose.foundation.layout.j.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getSpacing() {
            return this.spacing;
        }

        @Override // androidx.compose.foundation.layout.j.m
        public void b(@NotNull x3.d dVar, int i6, @NotNull int[] iArr, @NotNull int[] iArr2) {
            c(dVar, i6, iArr, x3.t.Ltr, iArr2);
        }

        @Override // androidx.compose.foundation.layout.j.e
        public void c(@NotNull x3.d dVar, int i6, @NotNull int[] iArr, @NotNull x3.t tVar, @NotNull int[] iArr2) {
            int i7;
            int iMin;
            if (iArr.length == 0) {
                return;
            }
            int iR1 = dVar.r1(this.space);
            boolean z5 = this.rtlMirror && tVar == x3.t.Rtl;
            j jVar = j.f3637a;
            if (z5) {
                i7 = 0;
                iMin = 0;
                for (int length = iArr.length - 1; -1 < length; length--) {
                    int i8 = iArr[length];
                    int iMin2 = Math.min(i7, i6 - i8);
                    iArr2[length] = iMin2;
                    iMin = Math.min(iR1, (i6 - iMin2) - i8);
                    i7 = iArr2[length] + i8 + iMin;
                }
            } else {
                int length2 = iArr.length;
                int i9 = 0;
                i7 = 0;
                iMin = 0;
                int i10 = 0;
                while (i9 < length2) {
                    int i11 = iArr[i9];
                    int iMin3 = Math.min(i7, i6 - i11);
                    iArr2[i10] = iMin3;
                    int iMin4 = Math.min(iR1, (i6 - iMin3) - i11);
                    int i12 = iArr2[i10] + i11 + iMin4;
                    i9++;
                    iMin = iMin4;
                    i7 = i12;
                    i10++;
                }
            }
            int i13 = i7 - iMin;
            Function2<Integer, x3.t, Integer> function2 = this.alignment;
            if (function2 == null || i13 >= i6) {
                return;
            }
            int iIntValue = ((Number) function2.invoke(Integer.valueOf(i6 - i13), tVar)).intValue();
            int length3 = iArr2.length;
            for (int i14 = 0; i14 < length3; i14++) {
                iArr2[i14] = iArr2[i14] + iIntValue;
            }
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C0035j)) {
                return false;
            }
            C0035j c0035j = (C0035j) other;
            return x3.h.j(this.space, c0035j.space) && this.rtlMirror == c0035j.rtlMirror && Intrinsics.areEqual(this.alignment, c0035j.alignment);
        }

        public int hashCode() {
            int iK = ((x3.h.k(this.space) * 31) + Boolean.hashCode(this.rtlMirror)) * 31;
            Function2<Integer, x3.t, Integer> function2 = this.alignment;
            return iK + (function2 == null ? 0 : function2.hashCode());
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.rtlMirror ? "" : "Absolute");
            sb.append("Arrangement#spacedAligned(");
            sb.append((Object) x3.h.l(this.space));
            sb.append(", ");
            sb.append(this.alignment);
            sb.append(')');
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private C0035j(float f6, boolean z5, Function2<? super Integer, ? super x3.t, Integer> function2) {
            this.space = f6;
            this.rtlMirror = z5;
            this.alignment = function2;
            this.spacing = f6;
        }
    }

    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/layout/j$k", "Landroidx/compose/foundation/layout/j$e;", "Lx3/d;", "", "totalSize", "", "sizes", "Lx3/t;", "layoutDirection", "outPositions", "", "c", "(Lx3/d;I[ILx3/t;[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class k implements e {
        k() {
        }

        @Override // androidx.compose.foundation.layout.j.e
        public void c(x3.d dVar, int i6, int[] iArr, x3.t tVar, int[] iArr2) {
            if (tVar == x3.t.Ltr) {
                j.f3637a.m(iArr, iArr2, false);
            } else {
                j.f3637a.n(i6, iArr, iArr2, true);
            }
        }

        public String toString() {
            return "Arrangement#Start";
        }
    }

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/foundation/layout/j$l", "Landroidx/compose/foundation/layout/j$m;", "Lx3/d;", "", "totalSize", "", "sizes", "outPositions", "", "b", "(Lx3/d;I[I[I)V", "", "toString", "()Ljava/lang/String;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class l implements m {
        l() {
        }

        @Override // androidx.compose.foundation.layout.j.m
        public void b(x3.d dVar, int i6, int[] iArr, int[] iArr2) {
            j.f3637a.m(iArr, iArr2, false);
        }

        public String toString() {
            return "Arrangement#Top";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/j$m;", "", "Lx3/d;", "", "totalSize", "", "sizes", "outPositions", "", "b", "(Lx3/d;I[I[I)V", "Lx3/h;", "a", "()F", "spacing", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Vertical\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,711:1\n113#2:712\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Vertical\n*L\n78#1:712\n*E\n"})
    public interface m {
        /* JADX INFO: renamed from: a */
        default float getSpacing() {
            return x3.h.h(0);
        }

        void b(@NotNull x3.d dVar, int i6, @NotNull int[] iArr, @NotNull int[] iArr2);
    }

    private j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u(int i6, x3.t tVar) {
        return b2.e.INSTANCE.k().a(0, i6, tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int v(b2.e.b bVar, int i6, x3.t tVar) {
        return bVar.a(0, i6, tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int w(b2.e.c cVar, int i6, x3.t tVar) {
        return cVar.a(0, i6);
    }

    @NotNull
    public final m d() {
        return Bottom;
    }

    @NotNull
    public final f e() {
        return Center;
    }

    @NotNull
    public final e f() {
        return End;
    }

    @NotNull
    public final f g() {
        return SpaceAround;
    }

    @NotNull
    public final f h() {
        return SpaceBetween;
    }

    @NotNull
    public final f i() {
        return SpaceEvenly;
    }

    @NotNull
    public final e j() {
        return Start;
    }

    @NotNull
    public final m k() {
        return Top;
    }

    public final void l(int totalSize, @NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        int i6 = 0;
        int i7 = 0;
        for (int i8 : size) {
            i7 += i8;
        }
        float f6 = (totalSize - i7) / 2;
        if (!reverseInput) {
            int length = size.length;
            int i9 = 0;
            while (i6 < length) {
                int i10 = size[i6];
                outPosition[i9] = Math.round(f6);
                f6 += i10;
                i6++;
                i9++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i11 = size[length2];
            outPosition[length2] = Math.round(f6);
            f6 += i11;
        }
    }

    public final void m(@NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        int i6 = 0;
        if (!reverseInput) {
            int length = size.length;
            int i7 = 0;
            int i8 = 0;
            while (i6 < length) {
                int i9 = size[i6];
                outPosition[i7] = i8;
                i8 += i9;
                i6++;
                i7++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i10 = size[length2];
            outPosition[length2] = i6;
            i6 += i10;
        }
    }

    public final void n(int totalSize, @NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        int i6 = 0;
        int i7 = 0;
        for (int i8 : size) {
            i7 += i8;
        }
        int i9 = totalSize - i7;
        if (!reverseInput) {
            int length = size.length;
            int i10 = 0;
            while (i6 < length) {
                int i11 = size[i6];
                outPosition[i10] = i9;
                i9 += i11;
                i6++;
                i10++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i12 = size[length2];
            outPosition[length2] = i9;
            i9 += i12;
        }
    }

    public final void o(int totalSize, @NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        int i6 = 0;
        int i7 = 0;
        for (int i8 : size) {
            i7 += i8;
        }
        float length = !(size.length == 0) ? (totalSize - i7) / size.length : 0.0f;
        float f6 = length / 2;
        if (reverseInput) {
            for (int length2 = size.length - 1; -1 < length2; length2--) {
                int i9 = size[length2];
                outPosition[length2] = Math.round(f6);
                f6 += i9 + length;
            }
            return;
        }
        int length3 = size.length;
        int i10 = 0;
        while (i6 < length3) {
            int i11 = size[i6];
            outPosition[i10] = Math.round(f6);
            f6 += i11 + length;
            i6++;
            i10++;
        }
    }

    public final void p(int totalSize, @NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        if (size.length == 0) {
            return;
        }
        int i6 = 0;
        int i7 = 0;
        for (int i8 : size) {
            i7 += i8;
        }
        float fMax = (totalSize - i7) / Math.max(ArraysKt.getLastIndex(size), 1);
        float f6 = (reverseInput && size.length == 1) ? fMax : 0.0f;
        if (reverseInput) {
            for (int length = size.length - 1; -1 < length; length--) {
                int i9 = size[length];
                outPosition[length] = Math.round(f6);
                f6 += i9 + fMax;
            }
            return;
        }
        int length2 = size.length;
        int i10 = 0;
        while (i6 < length2) {
            int i11 = size[i6];
            outPosition[i10] = Math.round(f6);
            f6 += i11 + fMax;
            i6++;
            i10++;
        }
    }

    public final void q(int totalSize, @NotNull int[] size, @NotNull int[] outPosition, boolean reverseInput) {
        int i6 = 0;
        int i7 = 0;
        for (int i8 : size) {
            i7 += i8;
        }
        float length = (totalSize - i7) / (size.length + 1);
        if (reverseInput) {
            float f6 = length;
            for (int length2 = size.length - 1; -1 < length2; length2--) {
                int i9 = size[length2];
                outPosition[length2] = Math.round(f6);
                f6 += i9 + length;
            }
            return;
        }
        int length3 = size.length;
        float f7 = length;
        int i10 = 0;
        while (i6 < length3) {
            int i11 = size[i6];
            outPosition[i10] = Math.round(f7);
            f7 += i11 + length;
            i6++;
            i10++;
        }
    }

    @NotNull
    public final f r(float space) {
        return new C0035j(space, true, new Function2() { // from class: androidx.compose.foundation.layout.h
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(j.u(((Integer) obj).intValue(), (x3.t) obj2));
            }
        }, null);
    }

    @NotNull
    public final e s(float space, @NotNull final b2.e.b alignment) {
        return new C0035j(space, true, new Function2() { // from class: androidx.compose.foundation.layout.i
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(j.v(alignment, ((Integer) obj).intValue(), (x3.t) obj2));
            }
        }, null);
    }

    @NotNull
    public final m t(float space, @NotNull final b2.e.c alignment) {
        return new C0035j(space, false, new Function2() { // from class: androidx.compose.foundation.layout.g
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(j.w(alignment, ((Integer) obj).intValue(), (x3.t) obj2));
            }
        }, null);
    }
}
