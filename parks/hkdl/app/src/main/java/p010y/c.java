package p010y;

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
import u2.c0;
import u2.d0;
import u2.e0;
import u2.n;
import u2.o;
import u3.r;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0018\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ly/c;", "Lu2/d0;", "Ly/f;", "scope", "<init>", "(Ly/f;)V", "Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "measurables", "Lu3/b;", "constraints", "Lu2/e0;", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;", "Lu2/o;", "Lu2/n;", "", "height", "c", "(Lu2/o;Ljava/util/List;I)I", "width", "j", "f", "b", "a", "Ly/f;", "getScope", "()Ly/f;", "", "Z", "getHasLookaheadOccurred", "()Z", "setHasLookaheadOccurred", "(Z)V", "hasLookaheadOccurred", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,862:1\n151#2,2:863\n35#2,5:865\n153#2:870\n345#2,7:875\n345#2,7:882\n345#2,7:889\n345#2,7:896\n30#3:871\n30#3:873\n80#4:872\n80#4:874\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy\n*L\n790#1:863,2\n790#1:865,5\n790#1:870\n810#1:875,7\n815#1:882,7\n820#1:889,7\n825#1:896,7\n799#1:871\n802#1:873\n799#1:872\n802#1:874\n*E\n"})
final class c implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f scope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean hasLookaheadOccurred;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy$measure$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,862:1\n35#2,5:863\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy$measure$1\n*L\n804#1:863,5\n*E\n"})
    static final class a extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<v> f23454a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(List<? extends v> list) {
            super(1);
            this.f23454a = list;
        }

        public final void a(v.a aVar) {
            List<v> list = this.f23454a;
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                v.a.J(aVar, list.get(i6), 0, 0, 0.0f, 4, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    public c(f fVar) {
        this.scope = fVar;
    }

    @Override // u2.d0
    public int b(o oVar, List<? extends n> list, int i6) {
        if (list.isEmpty()) {
            return 0;
        }
        int iS = list.get(0).S(i6);
        int lastIndex = CollectionsKt.getLastIndex(list);
        int i7 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iS2 = list.get(i7).S(i6);
                if (iS2 > iS) {
                    iS = iS2;
                }
                if (i7 == lastIndex) {
                    break;
                }
                i7++;
            }
        }
        return iS;
    }

    @Override // u2.d0
    public int c(o oVar, List<? extends n> list, int i6) {
        if (list.isEmpty()) {
            return 0;
        }
        int iK0 = list.get(0).k0(i6);
        int lastIndex = CollectionsKt.getLastIndex(list);
        int i7 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iK1 = list.get(i7).k0(i6);
                if (iK1 > iK0) {
                    iK0 = iK1;
                }
                if (i7 == lastIndex) {
                    break;
                }
                i7++;
            }
        }
        return iK0;
    }

    @Override // u2.d0
    public e0 e(m mVar, List<? extends c0> list, long j6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            v vVarN0 = list.get(i6).n0(j6);
            iMax = Math.max(iMax, vVarN0.getWidth());
            iMax2 = Math.max(iMax2, vVarN0.getHeight());
            arrayList.add(vVarN0);
        }
        if (mVar.i1()) {
            this.hasLookaheadOccurred = true;
            this.scope.a().setValue(r.b(r.c((((long) iMax2) & 4294967295L) | (((long) iMax) << 32))));
        } else if (!this.hasLookaheadOccurred) {
            this.scope.a().setValue(r.b(r.c((((long) iMax2) & 4294967295L) | (((long) iMax) << 32))));
        }
        return m.q1(mVar, iMax, iMax2, null, new a(arrayList), 4, null);
    }

    @Override // u2.d0
    public int f(o oVar, List<? extends n> list, int i6) {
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

    @Override // u2.d0
    public int j(o oVar, List<? extends n> list, int i6) {
        if (list.isEmpty()) {
            return 0;
        }
        int iA0 = list.get(0).a0(i6);
        int lastIndex = CollectionsKt.getLastIndex(list);
        int i7 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int iA1 = list.get(i7).a0(i6);
                if (iA1 > iA0) {
                    iA0 = iA1;
                }
                if (i7 == lastIndex) {
                    break;
                }
                i7++;
            }
        }
        return iA0;
    }
}
