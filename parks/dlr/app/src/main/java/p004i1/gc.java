package p004i1;

import androidx.compose.animation.f;
import androidx.compose.animation.j;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.u;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.i0;
import j1.m1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.b0;
import m1.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p010z.d;
import p010z.e;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0087\u0001\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u001b2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u00072\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b$\u0010%R\u0017\u0010*\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010,\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0017\u0010'\u001a\u0004\b+\u0010)R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0018\u00106\u001a\u00020\u0004*\u0002038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Li1/gc;", "", "<init>", "()V", "Li1/bc;", "i", "(Ln1/m;I)Li1/bc;", "Landroidx/compose/ui/graphics/i0;", "activeContainerColor", "activeContentColor", "activeBorderColor", "inactiveContainerColor", "inactiveContentColor", "inactiveBorderColor", "disabledActiveContainerColor", "disabledActiveContentColor", "disabledActiveBorderColor", "disabledInactiveContainerColor", "disabledInactiveContentColor", "disabledInactiveBorderColor", "j", "(JJJJJJJJJJJJLn1/m;III)Li1/bc;", "", "c", "(Ln1/m;I)V", "", "active", "Lkotlin/Function0;", "activeContent", "inactiveContent", "e", "(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "color", "Lx3/h;", "width", "Landroidx/compose/foundation/t;", "g", "(JF)Landroidx/compose/foundation/t;", "b", "F", "k", "()F", "BorderWidth", "n", "IconSize", "Landroidx/compose/foundation/layout/s2;", "d", "Landroidx/compose/foundation/layout/s2;", "l", "()Landroidx/compose/foundation/layout/s2;", "ContentPadding", "Li1/e2;", "m", "(Li1/e2;)Li1/bc;", "defaultSegmentedButtonColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,848:1\n1#2:849\n*E\n"})
public final class gc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final gc f13467a = new gc();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float BorderWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final s2 ContentPadding;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<e, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13471a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super m, ? super Integer, Unit> function2) {
            this.f13471a = function2;
        }

        public final void a(e eVar, m mVar, int i6) {
            if (w.P()) {
                w.Y(2059591811, i6, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:649)");
            }
            this.f13471a.invoke(mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<Boolean, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f13473b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super m, ? super Integer, Unit> function2, Function2<? super m, ? super Integer, Unit> function3) {
            this.f13472a = function2;
            this.f13473b = function3;
        }

        public final void a(boolean z5, m mVar, int i6) {
            Function2<m, Integer, Unit> function2;
            if ((i6 & 6) == 0) {
                i6 |= mVar.t(z5) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1785818285, i6, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:657)");
            }
            if (z5) {
                mVar.s(1815547362);
                function2 = this.f13472a;
            } else {
                mVar.s(1815548036);
                function2 = this.f13473b;
            }
            function2.invoke(mVar, 0);
            mVar.q();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(((Boolean) obj).booleanValue(), (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        e0 e0Var = e0.f18254a;
        BorderWidth = e0Var.h();
        IconSize = e0Var.e();
        ContentPadding = r0.f14685a.q();
    }

    private gc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(gc gcVar, int i6, m mVar, int i7) {
        gcVar.c(mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(gc gcVar, boolean z5, Function2 function2, Function2 function3, int i6, int i7, m mVar, int i8) {
        gcVar.e(z5, function2, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ BorderStroke h(gc gcVar, long j6, float f6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            f6 = BorderWidth;
        }
        return gcVar.g(j6, f6);
    }

    public final void c(@Nullable m mVar, final int i6) {
        int i7;
        m mVarA = mVar.A(-1273041460);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(this) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (mVarA.e((i7 & 3) != 2, i7 & 1)) {
            if (w.P()) {
                w.Y(-1273041460, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.ActiveIcon (SegmentedButton.kt:614)");
            }
            p7.e(m1.f16604a.b(), null, i3.r(androidx.compose.ui.e.INSTANCE, IconSize), 0L, mVarA, 48, 8);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.fc
                public final Object invoke(Object obj, Object obj2) {
                    return gc.d(this.f13313a, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x00db  */
    /* JADX WARN: Code duplicated, block: B:57:0x010b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0110  */
    /* JADX WARN: Code duplicated, block: B:62:0x011b  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public final void e(final boolean z5, @Nullable Function2<? super m, ? super Integer, Unit> function2, @Nullable Function2<? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7) {
        boolean z6;
        int i8;
        Function2<? super m, ? super Integer, Unit> function4;
        int i9;
        Function2<? super m, ? super Integer, Unit> function5;
        int i10;
        boolean z7;
        final Function2<? super m, ? super Integer, Unit> function2A;
        final Function2<? super m, ? super Integer, Unit> function6;
        w3 w3VarC;
        Function2<? super m, ? super Integer, Unit> function7;
        m mVarA = mVar.A(-657462570);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            z6 = z5;
        } else {
            z6 = z5;
            if ((i6 & 6) == 0) {
                i8 = (mVarA.t(z6) ? 4 : 2) | i6;
            } else {
                i8 = i6;
            }
        }
        int i11 = i7 & 2;
        if (i11 == 0) {
            if ((i6 & 48) == 0) {
                function4 = function2;
                i8 |= mVarA.P(function4) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    function5 = function3;
                    if (mVarA.P(function5)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i8 & 147) != 146) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i11 != 0) {
                        function2A = n2.f14285a.a();
                    } else {
                        function2A = function4;
                    }
                    if (i9 != 0) {
                        function7 = null;
                    } else {
                        function7 = function5;
                    }
                    if (w.P()) {
                        w.Y(-657462570, i8, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:635)");
                    }
                    if (function7 == null) {
                        mVarA.s(-1416314439);
                        d.g(z6, null, f.o(s9.b(b0.DefaultEffects, mVarA, 6), 0.0f, 2, null).c(f.r(s9.b(b0.FastSpatial, mVarA, 6), 0.0f, g2.a(0.0f, 1.0f))), j.INSTANCE.a(), null, v.e(2059591811, true, new a(function2A), mVarA, 54), mVarA, (i8 & 14) | 196608, 18);
                        mVarA = mVarA;
                        mVarA.q();
                    } else {
                        mVarA.s(-1415695803);
                        p010z.j.b(Boolean.valueOf(z5), null, s9.b(b0.DefaultEffects, mVarA, 6), null, v.e(-1785818285, true, new b(function2A, function7), mVarA, 54), mVarA, (i8 & 14) | 24576, 10);
                        mVarA.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    function6 = function7;
                } else {
                    mVarA.n();
                    function2A = function4;
                    function6 = function5;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.ec
                        public final Object invoke(Object obj, Object obj2) {
                            return gc.f(this.f13187a, z5, function2A, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            function5 = function3;
            if ((i8 & 147) != 146) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i11 != 0) {
                    function2A = n2.f14285a.a();
                } else {
                    function2A = function4;
                }
                if (i9 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (w.P()) {
                    w.Y(-657462570, i8, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:635)");
                }
                if (function7 == null) {
                    mVarA.s(-1416314439);
                    d.g(z6, null, f.o(s9.b(b0.DefaultEffects, mVarA, 6), 0.0f, 2, null).c(f.r(s9.b(b0.FastSpatial, mVarA, 6), 0.0f, g2.a(0.0f, 1.0f))), j.INSTANCE.a(), null, v.e(2059591811, true, new a(function2A), mVarA, 54), mVarA, (i8 & 14) | 196608, 18);
                    mVarA = mVarA;
                    mVarA.q();
                } else {
                    mVarA.s(-1415695803);
                    p010z.j.b(Boolean.valueOf(z5), null, s9.b(b0.DefaultEffects, mVarA, 6), null, v.e(-1785818285, true, new b(function2A, function7), mVarA, 54), mVarA, (i8 & 14) | 24576, 10);
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
                function6 = function7;
            } else {
                mVarA.n();
                function2A = function4;
                function6 = function5;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ec
                    public final Object invoke(Object obj, Object obj2) {
                        return gc.f(this.f13187a, z5, function2A, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        function4 = function2;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                function5 = function3;
                if (mVarA.P(function5)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i8 & 147) != 146) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i11 != 0) {
                    function2A = n2.f14285a.a();
                } else {
                    function2A = function4;
                }
                if (i9 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (w.P()) {
                    w.Y(-657462570, i8, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:635)");
                }
                if (function7 == null) {
                    mVarA.s(-1416314439);
                    d.g(z6, null, f.o(s9.b(b0.DefaultEffects, mVarA, 6), 0.0f, 2, null).c(f.r(s9.b(b0.FastSpatial, mVarA, 6), 0.0f, g2.a(0.0f, 1.0f))), j.INSTANCE.a(), null, v.e(2059591811, true, new a(function2A), mVarA, 54), mVarA, (i8 & 14) | 196608, 18);
                    mVarA = mVarA;
                    mVarA.q();
                } else {
                    mVarA.s(-1415695803);
                    p010z.j.b(Boolean.valueOf(z5), null, s9.b(b0.DefaultEffects, mVarA, 6), null, v.e(-1785818285, true, new b(function2A, function7), mVarA, 54), mVarA, (i8 & 14) | 24576, 10);
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
                function6 = function7;
            } else {
                mVarA.n();
                function2A = function4;
                function6 = function5;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ec
                    public final Object invoke(Object obj, Object obj2) {
                        return gc.f(this.f13187a, z5, function2A, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        function5 = function3;
        if ((i8 & 147) != 146) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            if (i11 != 0) {
                function2A = n2.f14285a.a();
            } else {
                function2A = function4;
            }
            if (i9 != 0) {
                function7 = null;
            } else {
                function7 = function5;
            }
            if (w.P()) {
                w.Y(-657462570, i8, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:635)");
            }
            if (function7 == null) {
                mVarA.s(-1416314439);
                d.g(z6, null, f.o(s9.b(b0.DefaultEffects, mVarA, 6), 0.0f, 2, null).c(f.r(s9.b(b0.FastSpatial, mVarA, 6), 0.0f, g2.a(0.0f, 1.0f))), j.INSTANCE.a(), null, v.e(2059591811, true, new a(function2A), mVarA, 54), mVarA, (i8 & 14) | 196608, 18);
                mVarA = mVarA;
                mVarA.q();
            } else {
                mVarA.s(-1415695803);
                p010z.j.b(Boolean.valueOf(z5), null, s9.b(b0.DefaultEffects, mVarA, 6), null, v.e(-1785818285, true, new b(function2A, function7), mVarA, 54), mVarA, (i8 & 14) | 24576, 10);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
            function6 = function7;
        } else {
            mVarA.n();
            function2A = function4;
            function6 = function5;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.ec
                public final Object invoke(Object obj, Object obj2) {
                    return gc.f(this.f13187a, z5, function2A, function6, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final BorderStroke g(long color, float width) {
        return u.a(width, color);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final bc i(@Nullable m mVar, int i6) throws NoWhenBranchMatchedException {
        if (w.P()) {
            w.Y(679457321, i6, -1, "androidx.compose.material3.SegmentedButtonDefaults.colors (SegmentedButton.kt:494)");
        }
        bc bcVarM = m(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return bcVarM;
    }

    @NotNull
    public final bc j(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, @Nullable m mVar, int i6, int i7, int i8) {
        long j18 = (i8 & 1) != 0 ? i0.INSTANCE.j() : j6;
        long j19 = (i8 & 2) != 0 ? i0.INSTANCE.j() : j7;
        long j20 = (i8 & 4) != 0 ? i0.INSTANCE.j() : j8;
        long j21 = (i8 & 8) != 0 ? i0.INSTANCE.j() : j9;
        long j22 = (i8 & 16) != 0 ? i0.INSTANCE.j() : j10;
        long j23 = (i8 & 32) != 0 ? i0.INSTANCE.j() : j11;
        long j24 = (i8 & 64) != 0 ? i0.INSTANCE.j() : j12;
        long j25 = (i8 & 128) != 0 ? i0.INSTANCE.j() : j13;
        long j26 = j18;
        long j27 = (i8 & 256) != 0 ? i0.INSTANCE.j() : j14;
        long j28 = (i8 & 512) != 0 ? i0.INSTANCE.j() : j15;
        long j29 = (i8 & 1024) != 0 ? i0.INSTANCE.j() : j16;
        long j30 = (i8 & 2048) != 0 ? i0.INSTANCE.j() : j17;
        if (w.P()) {
            w.Y(132526205, i6, i7, "androidx.compose.material3.SegmentedButtonDefaults.colors (SegmentedButton.kt:530)");
        }
        bc bcVarD = m(z7.f15925a.a(mVar, 6)).d(j26, j19, j20, j21, j22, j23, j24, j25, j27, j28, j29, j30);
        if (w.P()) {
            w.X();
        }
        return bcVarD;
    }

    public final float k() {
        return BorderWidth;
    }

    @NotNull
    public final s2 l() {
        return ContentPadding;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final bc m(@NotNull ColorScheme colorScheme) throws NoWhenBranchMatchedException {
        bc defaultSegmentedButtonColorsCached = colorScheme.getDefaultSegmentedButtonColorsCached();
        if (defaultSegmentedButtonColorsCached != null) {
            return defaultSegmentedButtonColorsCached;
        }
        e0 e0Var = e0.f18254a;
        long jL = h2.l(colorScheme, e0Var.i());
        long jL2 = h2.l(colorScheme, e0Var.j());
        long jL3 = h2.l(colorScheme, e0Var.g());
        i0.Companion companion = i0.INSTANCE;
        bc bcVar = new bc(jL, jL2, jL3, companion.i(), h2.l(colorScheme, e0Var.k()), h2.l(colorScheme, e0Var.g()), h2.l(colorScheme, e0Var.i()), i0.q(h2.l(colorScheme, e0Var.b()), e0Var.c(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, e0Var.g()), e0Var.d(), 0.0f, 0.0f, 0.0f, 14, null), companion.i(), i0.q(h2.l(colorScheme, e0Var.b()), e0Var.c(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, e0Var.g()), e0Var.d(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.z0(bcVar);
        return bcVar;
    }

    public final float n() {
        return IconSize;
    }
}
