package p005g1;

import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import p008k1.b0;
import p008k1.g2;
import u2.m;
import u2.z0;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\"\u001a\u0010\b\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u000e\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\"\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/Modifier;", "h", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Lu2/m;", "a", "Lu2/m;", "g", "()Lu2/m;", "MinimumInteractiveTopAlignmentLine", "Lu2/z0;", "b", "Lu2/z0;", "f", "()Lu2/z0;", "MinimumInteractiveLeftAlignmentLine", "Lk1/g2;", "", "c", "Lk1/g2;", "getLocalMinimumInteractiveComponentEnforcement", "()Lk1/g2;", "getLocalMinimumInteractiveComponentEnforcement$annotations", "()V", "LocalMinimumInteractiveComponentEnforcement", "Lu3/h;", "d", "e", "LocalMinimumInteractiveComponentSize", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInteractiveComponentSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material3/InteractiveComponentSizeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,200:1\n113#2:201\n*S KotlinDebug\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material3/InteractiveComponentSizeKt\n*L\n198#1:201\n*E\n"})
public final class r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f14651a = new m(b.f14656a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z0 f14652b = new z0(a.f14655a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g2<Boolean> f14653c = b0.j(new Function0() { // from class: g1.p7
        public final Object invoke() {
            return Boolean.valueOf(r7.c());
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final g2<h> f14654d = b0.j(new Function0() { // from class: g1.q7
        public final Object invoke() {
            return r7.d();
        }
    });

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14655a = new a();

        a() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        public final Integer a(int i6, int i7) {
            return Integer.valueOf(Math.min(i6, i7));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), ((Number) obj2).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14656a = new b();

        b() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        public final Integer a(int i6, int i7) {
            return Integer.valueOf(Math.min(i6, i7));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), ((Number) obj2).intValue());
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

    public static final g2<h> e() {
        return f14654d;
    }

    public static final z0 f() {
        return f14652b;
    }

    public static final m g() {
        return f14651a;
    }

    public static final Modifier h(Modifier modifier) {
        return modifier.then(MinimumInteractiveModifier.f4394e);
    }
}
