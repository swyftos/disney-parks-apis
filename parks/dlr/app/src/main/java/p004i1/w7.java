package p004i1;

import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import p008n1.h0;
import p008n1.w2;
import x2.m;
import x2.z0;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\"\u001a\u0010\b\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u000e\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\"\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/e;", "h", "(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "Lx2/m;", "a", "Lx2/m;", "g", "()Lx2/m;", "MinimumInteractiveTopAlignmentLine", "Lx2/z0;", "b", "Lx2/z0;", "f", "()Lx2/z0;", "MinimumInteractiveLeftAlignmentLine", "Ln1/w2;", "", "c", "Ln1/w2;", "getLocalMinimumInteractiveComponentEnforcement", "()Ln1/w2;", "getLocalMinimumInteractiveComponentEnforcement$annotations", "()V", "LocalMinimumInteractiveComponentEnforcement", "Lx3/h;", "d", "e", "LocalMinimumInteractiveComponentSize", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInteractiveComponentSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material3/InteractiveComponentSizeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,200:1\n113#2:201\n*S KotlinDebug\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material3/InteractiveComponentSizeKt\n*L\n198#1:201\n*E\n"})
public final class w7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final m f15525a = new m(b.f15530l);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final z0 f15526b = new z0(a.f15529l);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final w2<Boolean> f15527c = h0.j(new Function0() { // from class: i1.u7
        public final Object invoke() {
            return Boolean.valueOf(w7.c());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final w2<h> f15528d = h0.j(new Function0() { // from class: i1.v7
        public final Object invoke() {
            return w7.d();
        }
    });

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f15529l = new a();

        a() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        public final Integer c(int i6, int i7) {
            return Integer.valueOf(Math.min(i6, i7));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return c(((Number) obj).intValue(), ((Number) obj2).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f15530l = new b();

        b() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        public final Integer c(int i6, int i7) {
            return Integer.valueOf(Math.min(i6, i7));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return c(((Number) obj).intValue(), ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h d() {
        return h.e(h.h(48));
    }

    @NotNull
    public static final w2<h> e() {
        return f15528d;
    }

    @NotNull
    public static final z0 f() {
        return f15526b;
    }

    @NotNull
    public static final m g() {
        return f15525a;
    }

    @NotNull
    public static final e h(@NotNull e eVar) {
        return eVar.then(MinimumInteractiveModifier.f4644e);
    }
}
