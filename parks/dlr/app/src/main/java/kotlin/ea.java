package kotlin;

import a0.g0;
import a0.h0;
import a0.i2;
import a0.l;
import a0.o;
import a0.q3;
import a0.t2;
import a0.v2;
import a0.w2;
import androidx.compose.ui.graphics.i0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p010z.Function1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J¥\u0001\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\f\u001a\u00020\u000b2`\u0010\u0016\u001a\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019²\u0006\f\u0010\u0011\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lc1/ea;", "", "<init>", "()V", "Lc1/u3;", "inputState", "Landroidx/compose/ui/graphics/i0;", "focusedTextStyleColor", "unfocusedTextStyleColor", "Lkotlin/Function1;", "contentColor", "", "showLabel", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "labelProgress", "labelTextStyleColor", "labelContentColor", "placeholderOpacity", "", "content", "b", "(Lc1/u3;JJLkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function6;Ln1/m;I)V", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldTransitionScope\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,381:1\n1925#2:382\n1832#2,7:383\n1925#2:390\n1832#2,7:391\n1832#2,7:408\n1832#2,7:425\n67#3,3:398\n71#3:407\n67#3,3:415\n71#3:424\n1247#4,6:401\n1247#4,6:418\n85#5:432\n85#5:433\n85#5:434\n85#5:435\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material/TextFieldTransitionScope\n*L\n291#1:382\n291#1:383,7\n303#1:390\n303#1:391,7\n333#1:408,7\n344#1:425,7\n333#1:398,3\n333#1:407\n344#1:415,3\n344#1:424\n333#1:401,6\n344#1:418,6\n291#1:432\n303#1:433\n333#1:434\n344#1:435\n*E\n"})
final class ea {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ea f8936a = new ea();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<i2.b<u3>, m, Integer, h0<i0>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8937a = new a();

        a() {
        }

        public final h0<i0> a(i2.b<u3> bVar, m mVar, int i6) {
            mVar.s(-1176639650);
            if (w.P()) {
                w.Y(-1176639650, i6, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:344)");
            }
            v2 v2VarL = l.l(150, 0, null, 6, null);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return v2VarL;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<i2.b<u3>, m, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f8938a = new b();

        b() {
        }

        public final h0<Float> a(i2.b<u3> bVar, m mVar, int i6) {
            mVar.s(-883519390);
            if (w.P()) {
                w.Y(-883519390, i6, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:292)");
            }
            v2 v2VarL = l.l(150, 0, null, 6, null);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return v2VarL;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<i2.b<u3>, m, Integer, h0<i0>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f8939a = new c();

        c() {
        }

        public final h0<i0> a(i2.b<u3> bVar, m mVar, int i6) {
            mVar.s(-2017811095);
            if (w.P()) {
                w.Y(-2017811095, i6, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:333)");
            }
            v2 v2VarL = l.l(150, 0, null, 6, null);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return v2VarL;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function3<i2.b<u3>, m, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f8940a = new d();

        d() {
        }

        public final h0<Float> a(i2.b<u3> bVar, m mVar, int i6) {
            h0<Float> h0VarK;
            mVar.s(1849239065);
            if (w.P()) {
                w.Y(1849239065, i6, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:305)");
            }
            u3 u3Var = u3.Focused;
            u3 u3Var2 = u3.UnfocusedEmpty;
            if (bVar.b(u3Var, u3Var2)) {
                h0VarK = l.l(67, 0, g0.e(), 2, null);
            } else {
                h0VarK = (bVar.b(u3Var2, u3Var) || bVar.b(u3.UnfocusedNotEmpty, u3Var2)) ? l.k(83, 67, g0.e()) : l.j(0.0f, 0.0f, null, 7, null);
            }
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return h0VarK;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((i2.b) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8941a;

        static {
            int[] iArr = new int[u3.values().length];
            try {
                iArr[u3.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u3.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[u3.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8941a = iArr;
        }
    }

    private ea() {
    }

    private static final float c(v4<Float> v4Var) {
        return v4Var.getValue().floatValue();
    }

    private static final float d(v4<Float> v4Var) {
        return v4Var.getValue().floatValue();
    }

    private static final long e(v4<i0> v4Var) {
        return v4Var.getValue().getValue();
    }

    private static final long f(v4<i0> v4Var) {
        return v4Var.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(ea eaVar, u3 u3Var, long j6, long j7, Function3 function3, boolean z5, Function6 function6, int i6, m mVar, int i7) {
        eaVar.b(u3Var, j6, j7, function3, z5, function6, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019b  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d9  */
    public final void b(@NotNull final u3 u3Var, final long j6, final long j7, @NotNull final Function3<? super u3, ? super m, ? super Integer, i0> function3, final boolean z5, @NotNull final Function6<? super Float, ? super i0, ? super i0, ? super Float, ? super m, ? super Integer, Unit> function6, @Nullable m mVar, final int i6) {
        int i7;
        m mVar2;
        float f6;
        int i8;
        float f7;
        float f8;
        m mVarA = mVar.A(509439888);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.w(u3Var.ordinal()) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.x(j6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.x(j7) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.P(function3) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.t(z5) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.P(function6) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i7) != 74898, i7 & 1)) {
            if (w.P()) {
                w.Y(509439888, i7, -1, "androidx.compose.material.TextFieldTransitionScope.Transition (TextFieldImpl.kt:283)");
            }
            i2 i2VarZ = t2.z(u3Var, "TextFieldInputState", mVarA, (i7 & 14) | 48, 0);
            b bVar = b.f8938a;
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            w2<Float, o> w2VarO = q3.O(floatCompanionObject);
            u3 u3Var2 = (u3) i2VarZ.p();
            mVarA.s(389927550);
            if (w.P()) {
                w.Y(389927550, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:294)");
            }
            int[] iArr = e.f8941a;
            int i9 = iArr[u3Var2.ordinal()];
            float f9 = 0.0f;
            if (i9 == 1) {
                f6 = 1.0f;
            } else if (i9 != 2) {
                if (i9 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            Float fValueOf = Float.valueOf(f6);
            u3 u3Var3 = (u3) i2VarZ.w();
            mVarA.s(389927550);
            if (w.P()) {
                i8 = -1;
                w.Y(389927550, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:294)");
            } else {
                i8 = -1;
            }
            int i10 = iArr[u3Var3.ordinal()];
            if (i10 == 1) {
                f7 = 1.0f;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            v4 v4VarT = t2.t(i2VarZ, fValueOf, Float.valueOf(f7), (h0) bVar.invoke(i2VarZ.u(), mVarA, 0), w2VarO, "LabelProgress", mVarA, 196608);
            d dVar = d.f8940a;
            w2<Float, o> w2VarO2 = q3.O(floatCompanionObject);
            u3 u3Var4 = (u3) i2VarZ.p();
            mVarA.s(1246942589);
            if (w.P()) {
                w.Y(1246942589, 0, i8, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:324)");
            }
            int i11 = iArr[u3Var4.ordinal()];
            if (i11 == 1) {
                f8 = 1.0f;
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z5) {
                    f8 = 1.0f;
                }
                f8 = 0.0f;
            }
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            Float fValueOf2 = Float.valueOf(f8);
            u3 u3Var5 = (u3) i2VarZ.w();
            mVarA.s(1246942589);
            if (w.P()) {
                w.Y(1246942589, 0, i8, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:324)");
            }
            int i12 = iArr[u3Var5.ordinal()];
            if (i12 == 1) {
                f9 = 1.0f;
            } else if (i12 != 2) {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (!z5) {
                f9 = 1.0f;
            }
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            v4 v4VarT2 = t2.t(i2VarZ, fValueOf2, Float.valueOf(f9), (h0) dVar.invoke(i2VarZ.u(), mVarA, 0), w2VarO2, "PlaceholderOpacity", mVarA, 196608);
            c cVar = c.f8939a;
            u3 u3Var6 = (u3) i2VarZ.w();
            mVarA.s(-2001931362);
            if (w.P()) {
                w.Y(-2001931362, 0, i8, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:336)");
            }
            long j8 = iArr[u3Var6.ordinal()] == 1 ? j6 : j7;
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            i2.c cVarV = i0.v(j8);
            boolean zChanged = mVarA.changed(cVarV);
            Object objN = mVarA.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                objN = (w2) Function1.a(i0.INSTANCE).invoke(cVarV);
                mVarA.G(objN);
            }
            w2 w2Var = (w2) objN;
            u3 u3Var7 = (u3) i2VarZ.p();
            mVarA.s(-2001931362);
            if (w.P()) {
                w.Y(-2001931362, 0, i8, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:336)");
            }
            long j9 = iArr[u3Var7.ordinal()] == 1 ? j6 : j7;
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            i0 i0VarM = i0.m(j9);
            u3 u3Var8 = (u3) i2VarZ.w();
            mVarA.s(-2001931362);
            if (w.P()) {
                w.Y(-2001931362, 0, i8, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:336)");
            }
            long j10 = iArr[u3Var8.ordinal()] == 1 ? j6 : j7;
            if (w.P()) {
                w.X();
            }
            mVarA.q();
            v4 v4VarT3 = t2.t(i2VarZ, i0VarM, i0.m(j10), (h0) cVar.invoke(i2VarZ.u(), mVarA, 0), w2Var, "LabelTextStyleColor", mVarA, 196608);
            a aVar = a.f8937a;
            int i13 = (i7 & 7168) | 384;
            i2.c cVarV2 = i0.v(((i0) function3.invoke(i2VarZ.w(), mVarA, Integer.valueOf((i13 >> 6) & 112))).getValue());
            boolean zChanged2 = mVarA.changed(cVarV2);
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == m.INSTANCE.a()) {
                objN2 = (w2) Function1.a(i0.INSTANCE).invoke(cVarV2);
                mVarA.G(objN2);
            }
            int i14 = ((((i13 << 3) & 57344) | 3072) >> 9) & 112;
            function6.invoke(Float.valueOf(c(v4VarT)), i0.m(e(v4VarT3)), i0.m(f(t2.t(i2VarZ, function3.invoke(i2VarZ.p(), mVarA, Integer.valueOf(i14)), function3.invoke(i2VarZ.w(), mVarA, Integer.valueOf(i14)), (h0) aVar.invoke(i2VarZ.u(), mVarA, 0), (w2) objN2, "LabelContentColor", mVarA, 196608))), Float.valueOf(d(v4VarT2)), mVarA, Integer.valueOf((i7 >> 3) & 57344));
            mVar2 = mVarA;
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.da
                public final Object invoke(Object obj, Object obj2) {
                    return ea.g(this.f8898a, u3Var, j6, j7, function3, z5, function6, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
