package d0;

import a0.a0;
import a0.k;
import km0.a;
import km0.d;
import km0.e;
import km0.f;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z.y;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0085\u0001\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2<\u0010\u0014\u001a8\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000f0\rH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019R,\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u001b\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001c\u0010\u001dRV\u0010%\u001a8\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000f0\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010\u0003\u001a\u0004\b\"\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lz90/c;", "", "<init>", "()V", "Lz90/f;", "state", "La0/a0;", "", "decayAnimationSpec", "La0/k;", "snapAnimationSpec", "Lx3/h;", "endContentPadding", "Lkotlin/Function3;", "Lkm0/h;", "", "Lkotlin/ParameterName;", "name", "startIndex", "targetIndex", "snapIndex", "Ld0/w0;", "b", "(Lz90/f;La0/a0;La0/k;FLkotlin/jvm/functions/Function3;Ln1/m;II)Ld0/w0;", "a", "(Lz90/f;La0/a0;La0/k;FLn1/m;II)Ld0/w0;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getSinglePageFlingDistance", "()Lkotlin/jvm/functions/Function1;", "getSinglePageFlingDistance$annotations", "singlePageFlingDistance", "c", "Lkotlin/jvm/functions/Function3;", "getSinglePageSnapIndex", "()Lkotlin/jvm/functions/Function3;", "getSinglePageSnapIndex$annotations", "singlePageSnapIndex", "pager_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c {

    @NotNull
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Function1<km0.h, Float> singlePageFlingDistance = h.l;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Function3<km0.h, Integer, Integer, Integer> singlePageSnapIndex = C0096b.l;

    /* JADX INFO: renamed from: z90.c$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkm0/h;", "layoutInfo", "", "a", "(Lkm0/h;)Ljava/lang/Float;"}, k = 3, mv = {1, 7, 1})
    static final class h extends Lambda implements Function1<km0.h, Float> {
        public static final h l = new h();

        h() {
            super(1);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(@NotNull km0.h hVar) {
            Intrinsics.checkNotNullParameter(hVar, "layoutInfo");
            return Float.valueOf(hVar.f() - hVar.g());
        }
    }

    /* JADX INFO: renamed from: z90.c$b, reason: from Kotlin metadata and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkm0/h;", "layoutInfo", "", "startIndex", "targetIndex", "a", "(Lkm0/h;II)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
    static final class C0096b extends Lambda implements Function3<km0.h, Integer, Integer, Integer> {
        public static final C0096b l = new C0096b();

        C0096b() {
            super(3);
        }

        @NotNull
        public final Integer a(@NotNull km0.h hVar, int i, int i2) {
            Intrinsics.checkNotNullParameter(hVar, "layoutInfo");
            return Integer.valueOf(RangesKt.coerceIn(RangesKt.coerceIn(i2, i - 1, i + 1), 0, hVar.h() - 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((km0.h) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        }
    }

    private c() {
    }

    @NotNull
    public final w0 a(@NotNull PagerState pagerState, @Nullable a0<Float> a0Var, @Nullable k<Float> kVar, float f, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(pagerState, "state");
        mVar.L(132228799);
        a0<Float> a0VarB = (i2 & 2) != 0 ? y.b(mVar, 0) : a0Var;
        k<Float> kVarB = (i2 & 4) != 0 ? f.a.b() : kVar;
        float fH = (i2 & 8) != 0 ? x3.h.h(0) : f;
        if (w.P()) {
            w.Y(132228799, i, -1, "com.google.accompanist.pager.PagerDefaults.flingBehavior (Pager.kt:181)");
        }
        w0 w0VarB = b(pagerState, a0VarB, kVarB, fH, singlePageSnapIndex, mVar, (i & 14) | 576 | (i & 7168) | ((i << 3) & 458752), 0);
        if (w.P()) {
            w.X();
        }
        mVar.X();
        return w0VarB;
    }

    @NotNull
    public final w0 b(@NotNull PagerState pagerState, @Nullable a0<Float> a0Var, @Nullable k<Float> kVar, float f, @NotNull Function3<? super km0.h, ? super Integer, ? super Integer, Integer> function3, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(pagerState, "state");
        Intrinsics.checkNotNullParameter(function3, "snapIndex");
        mVar.L(-776119664);
        if ((i2 & 2) != 0) {
            a0Var = y.b(mVar, 0);
        }
        a0<Float> a0Var2 = a0Var;
        if ((i2 & 4) != 0) {
            kVar = f.a.b();
        }
        k<Float> kVar2 = kVar;
        if ((i2 & 8) != 0) {
            f = x3.h.h(0);
        }
        float f2 = f;
        if (w.P()) {
            w.Y(-776119664, i, -1, "com.google.accompanist.pager.PagerDefaults.flingBehavior (Pager.kt:151)");
        }
        e eVarB = a.b(pagerState.getLazyListState(), d.a.b(), f2, a0Var2, kVar2, function3, mVar, ((i >> 3) & 896) | 36864 | ((i << 3) & 458752), 0);
        if (w.P()) {
            w.X();
        }
        mVar.X();
        return eVarB;
    }
}
