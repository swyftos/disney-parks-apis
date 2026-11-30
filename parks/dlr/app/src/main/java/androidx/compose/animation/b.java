package androidx.compose.animation;

import androidx.compose.ui.layout.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import x2.d0;
import x2.e0;
import x2.o;
import x3.n;
import x3.r;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0018\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/animation/b;", "Lx2/d0;", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "rootScope", "<init>", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "Lx2/o;", "Lx2/n;", "", "height", "j", "(Lx2/o;Ljava/util/List;I)I", "width", "i", "d", "k", "a", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,959:1\n71#2,3:960\n75#2:965\n71#2,5:966\n321#2,7:1005\n321#2,7:1012\n321#2,7:1019\n321#2,7:1026\n30#3:963\n30#3:1003\n80#4:964\n85#4:972\n90#4:988\n80#4:1004\n54#5:971\n59#5:987\n13996#6,14:973\n13996#6,14:989\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy\n*L\n888#1:960,3\n888#1:965\n901#1:966,5\n942#1:1005,7\n947#1:1012,7\n952#1:1019,7\n957#1:1026,7\n895#1:963\n920#1:1003\n895#1:964\n908#1:972\n914#1:988\n920#1:1004\n908#1:971\n914#1:987\n910#1:973,14\n916#1:989,14\n*E\n"})
final class b implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AnimatedContentTransitionScopeImpl<?> rootScope;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy$measure$3\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n13409#2:960\n13410#2:965\n30#3:961\n30#3:963\n80#4:962\n80#4:964\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy$measure$3\n*L\n925#1:960\n925#1:965\n929#1:961\n930#1:963\n929#1:962\n930#1:964\n*E\n"})
    static final class a extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v[] f2819l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ b f2820p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f2821q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f2822r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(v[] vVarArr, b bVar, int i6, int i7) {
            super(1);
            this.f2819l = vVarArr;
            this.f2820p = bVar;
            this.f2821q = i6;
            this.f2822r = i7;
        }

        public final void a(v.a aVar) {
            v[] vVarArr = this.f2819l;
            b bVar = this.f2820p;
            int i6 = this.f2821q;
            int i7 = this.f2822r;
            for (v vVar : vVarArr) {
                if (vVar != null) {
                    long jA = bVar.a().getContentAlignment().a(r.c((((long) vVar.getWidth()) << 32) | (((long) vVar.getHeight()) & 4294967295L)), r.c((((long) i6) << 32) | (((long) i7) & 4294967295L)), t.Ltr);
                    v.a.K(aVar, vVar, n.i(jA), n.j(jA), 0.0f, 4, null);
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    public b(@NotNull AnimatedContentTransitionScopeImpl<?> animatedContentTransitionScopeImpl) {
        this.rootScope = animatedContentTransitionScopeImpl;
    }

    @NotNull
    public final AnimatedContentTransitionScopeImpl<?> a() {
        return this.rootScope;
    }

    @Override // x2.d0
    @NotNull
    public e0 c(@NotNull androidx.compose.ui.layout.m mVar, @NotNull List<? extends c0> list, long j6) {
        v vVar;
        int i6;
        v vVar2;
        int width;
        int height;
        int size = list.size();
        v[] vVarArr = new v[size];
        long jA = r.INSTANCE.a();
        List<? extends c0> list2 = list;
        int size2 = list2.size();
        int i7 = 0;
        while (true) {
            vVar = null;
            i6 = 1;
            if (i7 >= size2) {
                break;
            }
            c0 c0Var = list.get(i7);
            Object parentData = c0Var.getParentData();
            AnimatedContentTransitionScopeImpl.a aVar = parentData instanceof AnimatedContentTransitionScopeImpl.a ? (AnimatedContentTransitionScopeImpl.a) parentData : null;
            if (aVar != null && aVar.a()) {
                v vVarU0 = c0Var.u0(j6);
                long jC = r.c((((long) vVarU0.getWidth()) << 32) | (((long) vVarU0.getHeight()) & 4294967295L));
                Unit unit = Unit.INSTANCE;
                vVarArr[i7] = vVarU0;
                jA = jC;
            }
            i7++;
        }
        int size3 = list2.size();
        for (int i8 = 0; i8 < size3; i8++) {
            c0 c0Var2 = list.get(i8);
            if (vVarArr[i8] == null) {
                vVarArr[i8] = c0Var2.u0(j6);
            }
        }
        if (mVar.m1()) {
            width = (int) (jA >> 32);
        } else {
            if (size != 0) {
                vVar2 = vVarArr[0];
                int lastIndex = ArraysKt.getLastIndex(vVarArr);
                if (lastIndex != 0) {
                    int width2 = vVar2 != null ? vVar2.getWidth() : 0;
                    if (1 <= lastIndex) {
                        int i9 = 1;
                        while (true) {
                            v vVar3 = vVarArr[i9];
                            int width3 = vVar3 != null ? vVar3.getWidth() : 0;
                            if (width2 < width3) {
                                vVar2 = vVar3;
                                width2 = width3;
                            }
                            if (i9 == lastIndex) {
                                break;
                            }
                            i9++;
                        }
                    }
                }
            } else {
                vVar2 = null;
            }
            width = vVar2 != null ? vVar2.getWidth() : 0;
        }
        if (mVar.m1()) {
            height = (int) (jA & 4294967295L);
        } else {
            if (size != 0) {
                vVar = vVarArr[0];
                int lastIndex2 = ArraysKt.getLastIndex(vVarArr);
                if (lastIndex2 != 0) {
                    int height2 = vVar != null ? vVar.getHeight() : 0;
                    if (1 <= lastIndex2) {
                        while (true) {
                            v vVar4 = vVarArr[i6];
                            int height3 = vVar4 != null ? vVar4.getHeight() : 0;
                            if (height2 < height3) {
                                vVar = vVar4;
                                height2 = height3;
                            }
                            if (i6 == lastIndex2) {
                                break;
                            }
                            i6++;
                        }
                    }
                }
            }
            height = vVar != null ? vVar.getHeight() : 0;
        }
        if (!mVar.m1()) {
            this.rootScope.m(r.c((((long) width) << 32) | (((long) height) & 4294967295L)));
        }
        return androidx.compose.ui.layout.m.s1(mVar, width, height, null, new a(vVarArr, this, width, height), 4, null);
    }

    @Override // x2.d0
    public int d(@NotNull o oVar, @NotNull List<? extends x2.n> list, int i6) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).t0(i6));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i7 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i7).t0(i6));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i7 == lastIndex) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // x2.d0
    public int i(@NotNull o oVar, @NotNull List<? extends x2.n> list, int i6) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).m0(i6));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i7 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i7).m0(i6));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i7 == lastIndex) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // x2.d0
    public int j(@NotNull o oVar, @NotNull List<? extends x2.n> list, int i6) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).s0(i6));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i7 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i7).s0(i6));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i7 == lastIndex) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // x2.d0
    public int k(@NotNull o oVar, @NotNull List<? extends x2.n> list, int i6) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).X(i6));
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i7 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i7).X(i6));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i7 == lastIndex) {
                        break;
                    }
                    i7++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
