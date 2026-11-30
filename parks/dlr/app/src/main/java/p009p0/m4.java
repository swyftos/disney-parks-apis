package p009p0;

import androidx.compose.foundation.gestures.p;
import androidx.compose.foundation.r1;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import f0.m;
import h2.g;
import j3.TextLayoutResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o3.TextFieldValue;
import o3.TransformedText;
import o3.e1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p001d0.q1;
import p001d0.z1;
import p008n1.j4;
import p008n1.v4;
import p008n1.w;
import x3.d;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u001c\u001a\u00020\u001b*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/e;", "Lp0/t4;", "scrollerPosition", "Lf0/m;", "interactionSource", "", "enabled", "d", "(Landroidx/compose/ui/e;Lp0/t4;Lf0/m;Z)Landroidx/compose/ui/e;", "Lo3/t0;", "textFieldValue", "Lo3/e1;", "visualTransformation", "Lkotlin/Function0;", "Lp0/z4;", "textLayoutResultProvider", "b", "(Landroidx/compose/ui/e;Lp0/t4;Lo3/t0;Lo3/e1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "Lx3/d;", "", "cursorOffset", "Lo3/c1;", "transformedText", "Lj3/b3;", "textLayoutResult", "rtl", "textFieldWidth", "Lh2/g;", "c", "(Lx3/d;ILo3/c1;Lj3/b3;ZI)Lh2/g;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,393:1\n110#2:394\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n*L\n64#1:394\n*E\n"})
public final class m4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20687a;

        static {
            int[] iArr = new int[j1.values().length];
            try {
                iArr[j1.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j1.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20687a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n*L\n1#1,110:1\n65#2,5:111\n*E\n"})
    public static final class b extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ t4 f20688l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ m f20689p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f20690q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t4 t4Var, m mVar, boolean z5) {
            super(1);
            this.f20688l = t4Var;
            this.f20689p = mVar;
            this.f20690q = z5;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("textFieldScrollable");
            y1Var.getProperties().a("scrollerPosition", this.f20688l);
            y1Var.getProperties().a("interactionSource", this.f20689p);
            y1Var.getProperties().a("enabled", Boolean.valueOf(this.f20690q));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,393:1\n75#2:394\n1282#3,6:395\n1282#3,6:401\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2\n*L\n72#1:394\n74#1:395,6\n89#1:401,6\n*E\n"})
    static final class c implements Function3<e, p008n1.m, Integer, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t4 f20691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f20692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f20693c;

        @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096A¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00118\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00118VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00118VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015¨\u0006\u001f"}, d2 = {"p0/m4$c$a", "Ld0/z1;", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Ld0/q1;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "dispatchRawDelta", "(F)F", "", "b", "Ln1/v4;", "getCanScrollForward", "()Z", "canScrollForward", "c", "getCanScrollBackward", "canScrollBackward", "isScrollInProgress", "getLastScrolledForward", "lastScrolledForward", "getLastScrolledBackward", "lastScrolledBackward", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,393:1\n85#2:394\n85#2:395\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1\n*L\n91#1:394\n94#1:395\n*E\n"})
        public static final class a implements z1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ z1 f20694a;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final v4 canScrollForward;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private final v4 canScrollBackward;

            a(z1 z1Var, final t4 t4Var) {
                this.f20694a = z1Var;
                this.canScrollForward = j4.d(new Function0() { // from class: p0.o4
                    public final Object invoke() {
                        return Boolean.valueOf(m4.c.a.e(t4Var));
                    }
                });
                this.canScrollBackward = j4.d(new Function0() { // from class: p0.p4
                    public final Object invoke() {
                        return Boolean.valueOf(m4.c.a.d(t4Var));
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean d(t4 t4Var) {
                return t4Var.h() > 0.0f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean e(t4 t4Var) {
                return t4Var.h() < t4Var.g();
            }

            @Override // p001d0.z1
            public float dispatchRawDelta(float delta) {
                return this.f20694a.dispatchRawDelta(delta);
            }

            @Override // p001d0.z1
            public boolean getCanScrollBackward() {
                return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
            }

            @Override // p001d0.z1
            public boolean getCanScrollForward() {
                return ((Boolean) this.canScrollForward.getValue()).booleanValue();
            }

            @Override // p001d0.z1
            public boolean getLastScrolledBackward() {
                return this.f20694a.getLastScrolledBackward();
            }

            @Override // p001d0.z1
            public boolean getLastScrolledForward() {
                return this.f20694a.getLastScrolledForward();
            }

            @Override // p001d0.z1
            public boolean isScrollInProgress() {
                return this.f20694a.isScrollInProgress();
            }

            @Override // p001d0.z1
            public Object scroll(r1 r1Var, Function2<? super q1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
                return this.f20694a.scroll(r1Var, function2, continuation);
            }
        }

        c(t4 t4Var, boolean z5, m mVar) {
            this.f20691a = t4Var;
            this.f20692b = z5;
            this.f20693c = mVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float c(t4 t4Var, float f6) {
            float fH = t4Var.h() + f6;
            if (fH > t4Var.g()) {
                f6 = t4Var.g() - t4Var.h();
            } else if (fH < 0.0f) {
                f6 = -t4Var.h();
            }
            t4Var.l(t4Var.h() + f6);
            return f6;
        }

        public final e b(e eVar, p008n1.m mVar, int i6) {
            mVar.s(805428266);
            if (w.P()) {
                w.Y(805428266, i6, -1, "androidx.compose.foundation.text.textFieldScrollable.<anonymous> (TextFieldScroll.kt:71)");
            }
            boolean z5 = this.f20691a.j() == j1.Vertical || !(mVar.l(g1.l()) == t.Rtl);
            boolean zChanged = mVar.changed(this.f20691a);
            final t4 t4Var = this.f20691a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: p0.n4
                    public final Object invoke(Object obj) {
                        return Float.valueOf(m4.c.c(t4Var, ((Float) obj).floatValue()));
                    }
                };
                mVar.G(objN);
            }
            z1 z1VarC = p001d0.Function1.c((Function1) objN, mVar, 0);
            boolean zChanged2 = mVar.changed(z1VarC) | mVar.changed(this.f20691a);
            t4 t4Var2 = this.f20691a;
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = new a(z1VarC, t4Var2);
                mVar.G(objN2);
            }
            e eVarM = p.m(e.INSTANCE, (a) objN2, this.f20691a.j(), this.f20692b && this.f20691a.g() != 0.0f, z5, null, this.f20693c, 16, null);
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarM;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return b((e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final e b(@NotNull e eVar, @NotNull t4 t4Var, @NotNull TextFieldValue textFieldValue, @NotNull e1 e1Var, @NotNull Function0<z4> function0) throws NoWhenBranchMatchedException {
        e d6Var;
        j1 j1VarJ = t4Var.j();
        int i6 = t4Var.i(textFieldValue.getSelection());
        t4Var.m(textFieldValue.getSelection());
        TransformedText transformedTextC = b6.c(e1Var, textFieldValue.getText());
        int i7 = a.f20687a[j1VarJ.ordinal()];
        if (i7 == 1) {
            d6Var = new d6(t4Var, i6, transformedTextC, function0);
        } else {
            if (i7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            d6Var = new c2(t4Var, i6, transformedTextC, function0);
        }
        return f2.e.b(eVar).then(d6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g c(d dVar, int i6, TransformedText transformedText, TextLayoutResult textLayoutResult, boolean z5, int i7) {
        g gVarA;
        if (textLayoutResult == null || (gVarA = textLayoutResult.e(transformedText.getOffsetMapping().originalToTransformed(i6))) == null) {
            gVarA = g.INSTANCE.a();
        }
        g gVar = gVarA;
        int iR1 = dVar.r1(p3.a());
        return g.d(gVar, z5 ? (i7 - gVar.getLeft()) - iR1 : gVar.getLeft(), 0.0f, z5 ? i7 - gVar.getLeft() : iR1 + gVar.getLeft(), 0.0f, 10, null);
    }

    @NotNull
    public static final e d(@NotNull e eVar, @NotNull t4 t4Var, @Nullable m mVar, boolean z5) {
        return androidx.compose.ui.c.b(eVar, w1.b() ? new b(t4Var, mVar, z5) : w1.a(), new c(t4Var, z5, mVar));
    }
}
