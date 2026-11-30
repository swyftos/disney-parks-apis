package p004i1;

import a0.b;
import a0.k;
import a0.o;
import a0.q3;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.c0;
import x2.e0;
import x2.i0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R0\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Li1/dc;", "Lx2/i0;", "Lkotlinx/coroutines/p0;", "scope", "La0/k;", "", "animationSpec", "<init>", "(Lkotlinx/coroutines/p0;La0/k;)V", "Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "a", "Lkotlinx/coroutines/p0;", "getScope", "()Lkotlinx/coroutines/p0;", "b", "La0/k;", "()La0/k;", "La0/b;", "La0/o;", "La0/b;", "getAnimatable", "()La0/b;", "setAnimatable", "(La0/b;)V", "animatable", "d", "Ljava/lang/Integer;", "initialOffset", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,848:1\n150#2,3:849\n34#2,6:852\n153#2:858\n168#2,13:859\n150#2,3:872\n34#2,6:875\n153#2:881\n168#2,13:882\n168#2,13:895\n34#2,6:909\n34#2,6:915\n1#3:908\n*S KotlinDebug\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonContentMeasurePolicy\n*L\n419#1:849,3\n419#1:852,6\n419#1:858\n420#1:859,13\n421#1:872,3\n421#1:875,6\n421#1:881\n422#1:882,13\n423#1:895,13\n447#1:909,6\n454#1:915,6\n*E\n"})
public final class dc implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0 scope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k<Integer> animationSpec;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b<Integer, o> animatable;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Integer initialOffset;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$1", f = "SegmentedButton.kt", i = {}, l = {442}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f13056o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ b<Integer, o> f13057p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f13058q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ dc f13059r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<Integer, o> bVar, int i6, dc dcVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13057p = bVar;
            this.f13058q = i6;
            this.f13059r = dcVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f13057p, this.f13058q, this.f13059r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13056o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                b<Integer, o> bVar = this.f13057p;
                Integer numBoxInt = Boxing.boxInt(this.f13058q);
                k<Integer> kVarB = this.f13059r.b();
                this.f13056o = 1;
                if (b.g(bVar, numBoxInt, kVarB, null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public dc(@NotNull p0 p0Var, @NotNull k<Integer> kVar) {
        this.scope = p0Var;
        this.animationSpec = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(List list, m mVar, dc dcVar, int i6, List list2, int i7, v.a aVar) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            v vVar = (v) list.get(i8);
            v.a.K(aVar, vVar, 0, (i7 - vVar.getHeight()) / 2, 0.0f, 4, null);
        }
        int iR1 = mVar.r1(gc.f13467a.n()) + mVar.r1(nc.f14312a);
        b<Integer, o> bVar = dcVar.animatable;
        int iIntValue = iR1 + (bVar != null ? bVar.n().intValue() : i6);
        int size2 = list2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            v vVar2 = (v) list2.get(i9);
            v.a.K(aVar, vVar2, iIntValue, (i7 - vVar2.getHeight()) / 2, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final k<Integer> b() {
        return this.animationSpec;
    }

    @Override // x2.i0
    @NotNull
    public e0 c(@NotNull final m mVar, @NotNull List<? extends List<? extends c0>> list, long j6) {
        Object obj;
        Object obj2;
        Object obj3;
        List<? extends c0> list2 = list.get(0);
        int i6 = 1;
        List<? extends c0> list3 = list.get(1);
        final ArrayList arrayList = new ArrayList(list2.size());
        int size = list2.size();
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(list2.get(i7).u0(j6));
        }
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int width = ((v) obj).getWidth();
            int lastIndex = CollectionsKt.getLastIndex(arrayList);
            if (1 <= lastIndex) {
                int i8 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i8);
                    int width2 = ((v) obj4).getWidth();
                    if (width < width2) {
                        obj = obj4;
                        width = width2;
                    }
                    if (i8 == lastIndex) {
                        break;
                    }
                    i8++;
                }
            }
        } else {
            obj = null;
        }
        v vVar = (v) obj;
        int width3 = vVar != null ? vVar.getWidth() : 0;
        final ArrayList arrayList2 = new ArrayList(list3.size());
        int size2 = list3.size();
        for (int i9 = 0; i9 < size2; i9++) {
            arrayList2.add(list3.get(i9).u0(j6));
        }
        if (!arrayList2.isEmpty()) {
            obj2 = arrayList2.get(0);
            int width4 = ((v) obj2).getWidth();
            int lastIndex2 = CollectionsKt.getLastIndex(arrayList2);
            if (1 <= lastIndex2) {
                int i10 = 1;
                while (true) {
                    Object obj5 = arrayList2.get(i10);
                    int width5 = ((v) obj5).getWidth();
                    if (width4 < width5) {
                        obj2 = obj5;
                        width4 = width5;
                    }
                    if (i10 == lastIndex2) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            obj2 = null;
        }
        v vVar2 = (v) obj2;
        Integer numValueOf = vVar2 != null ? Integer.valueOf(vVar2.getWidth()) : null;
        if (!arrayList2.isEmpty()) {
            obj3 = arrayList2.get(0);
            int height = ((v) obj3).getHeight();
            int lastIndex3 = CollectionsKt.getLastIndex(arrayList2);
            if (1 <= lastIndex3) {
                while (true) {
                    Object obj6 = arrayList2.get(i6);
                    int height2 = ((v) obj6).getHeight();
                    if (height < height2) {
                        obj3 = obj6;
                        height = height2;
                    }
                    if (i6 == lastIndex3) {
                        break;
                    }
                    i6++;
                }
            }
        } else {
            obj3 = null;
        }
        v vVar3 = (v) obj3;
        int height3 = vVar3 != null ? vVar3.getHeight() : 0;
        gc gcVar = gc.f13467a;
        int iMax = Math.max(mVar.r1(gcVar.n()), width3) + mVar.r1(nc.f14312a) + (numValueOf != null ? numValueOf.intValue() : 0);
        int i11 = width3 == 0 ? (-(mVar.r1(gcVar.n()) + mVar.r1(nc.f14312a))) / 2 : 0;
        if (this.initialOffset == null) {
            this.initialOffset = Integer.valueOf(i11);
        } else {
            b<Integer, o> bVar = this.animatable;
            if (bVar == null) {
                Integer num = this.initialOffset;
                Intrinsics.checkNotNull(num);
                b<Integer, o> bVar2 = new b<>(num, q3.P(IntCompanionObject.INSTANCE), null, null, 12, null);
                this.animatable = bVar2;
                bVar = bVar2;
            }
            if (bVar.l().intValue() != i11) {
                i.d(this.scope, (CoroutineContext) null, (r0) null, new a(bVar, i11, this, null), 3, (Object) null);
            }
        }
        final int i12 = height3;
        final int i13 = i11;
        return m.s1(mVar, iMax, i12, null, new Function1() { // from class: i1.cc
            public final Object invoke(Object obj7) {
                return dc.e(arrayList, mVar, this, i13, arrayList2, i12, (v.a) obj7);
            }
        }, 4, null);
    }
}
