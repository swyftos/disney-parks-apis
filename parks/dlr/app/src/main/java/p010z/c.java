package p010z;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import x2.d0;
import x2.e0;
import x2.n;
import x2.o;
import x3.r;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0018\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lz/c;", "Lx2/d0;", "Lz/f;", "scope", "<init>", "(Lz/f;)V", "Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "Lx2/o;", "Lx2/n;", "", "height", "j", "(Lx2/o;Ljava/util/List;I)I", "width", "i", "d", "k", "a", "Lz/f;", "getScope", "()Lz/f;", "", "b", "Z", "getHasLookaheadOccurred", "()Z", "setHasLookaheadOccurred", "(Z)V", "hasLookaheadOccurred", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,862:1\n151#2,2:863\n35#2,5:865\n153#2:870\n345#2,7:875\n345#2,7:882\n345#2,7:889\n345#2,7:896\n30#3:871\n30#3:873\n80#4:872\n80#4:874\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy\n*L\n790#1:863,2\n790#1:865,5\n790#1:870\n810#1:875,7\n815#1:882,7\n820#1:889,7\n825#1:896,7\n799#1:871\n802#1:873\n799#1:872\n802#1:874\n*E\n"})
final class c implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f scope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean hasLookaheadOccurred;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy$measure$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,862:1\n35#2,5:863\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy$measure$1\n*L\n804#1:863,5\n*E\n"})
    static final class a extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ List<v> f22963l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(List<? extends v> list) {
            super(1);
            this.f22963l = list;
        }

        public final void a(v.a aVar) {
            List<v> list = this.f22963l;
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                v.a.K(aVar, list.get(i6), 0, 0, 0.0f, 4, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    public c(@NotNull f fVar) {
        this.scope = fVar;
    }

    @Override // x2.d0
    @NotNull
    public e0 c(@NotNull m mVar, @NotNull List<? extends c0> list, long j6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            v vVarU0 = list.get(i6).u0(j6);
            iMax = Math.max(iMax, vVarU0.getWidth());
            iMax2 = Math.max(iMax2, vVarU0.getHeight());
            arrayList.add(vVarU0);
        }
        if (mVar.m1()) {
            this.hasLookaheadOccurred = true;
            this.scope.a().setValue(r.b(r.c((((long) iMax2) & 4294967295L) | (((long) iMax) << 32))));
        } else if (!this.hasLookaheadOccurred) {
            this.scope.a().setValue(r.b(r.c((((long) iMax2) & 4294967295L) | (((long) iMax) << 32))));
        }
        return m.s1(mVar, iMax, iMax2, null, new a(arrayList), 4, null);
    }

    @Override // x2.d0
    public int d(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        if (list.isEmpty()) {
            return 0;
        }
        int iT0 = list.get(0).t0(i6);
        int lastIndex = CollectionsKt.getLastIndex(list);
        int i7 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iT1 = list.get(i7).t0(i6);
                if (iT1 > iT0) {
                    iT0 = iT1;
                }
                if (i7 == lastIndex) {
                    break;
                }
                i7++;
            }
        }
        return iT0;
    }

    @Override // x2.d0
    public int i(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        if (list.isEmpty()) {
            return 0;
        }
        int iM0 = list.get(0).m0(i6);
        int lastIndex = CollectionsKt.getLastIndex(list);
        int i7 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iM1 = list.get(i7).m0(i6);
                if (iM1 > iM0) {
                    iM0 = iM1;
                }
                if (i7 == lastIndex) {
                    break;
                }
                i7++;
            }
        }
        return iM0;
    }

    @Override // x2.d0
    public int j(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        if (list.isEmpty()) {
            return 0;
        }
        int iS0 = list.get(0).s0(i6);
        int lastIndex = CollectionsKt.getLastIndex(list);
        int i7 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iS1 = list.get(i7).s0(i6);
                if (iS1 > iS0) {
                    iS0 = iS1;
                }
                if (i7 == lastIndex) {
                    break;
                }
                i7++;
            }
        }
        return iS0;
    }

    @Override // x2.d0
    public int k(@NotNull o oVar, @NotNull List<? extends n> list, int i6) {
        if (list.isEmpty()) {
            return 0;
        }
        int iX = list.get(0).X(i6);
        int lastIndex = CollectionsKt.getLastIndex(list);
        int i7 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iX2 = list.get(i7).X(i6);
                if (iX2 > iX) {
                    iX = iX2;
                }
                if (i7 == lastIndex) {
                    break;
                }
                i7++;
            }
        }
        return iX;
    }
}
