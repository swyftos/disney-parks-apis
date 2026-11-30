package p009o0;

import androidx.compose.foundation.gestures.p;
import androidx.compose.foundation.r1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import c2.e;
import e0.m;
import e2.g;
import g3.TextLayoutResult;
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
import l3.TextFieldValue;
import l3.TransformedText;
import l3.e1;
import p002c0.j1;
import p002c0.p1;
import p008k1.n3;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u001c\u001a\u00020\u001b*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lo0/t4;", "scrollerPosition", "Le0/m;", "interactionSource", "", "enabled", "d", "(Landroidx/compose/ui/Modifier;Lo0/t4;Le0/m;Z)Landroidx/compose/ui/Modifier;", "Ll3/t0;", "textFieldValue", "Ll3/e1;", "visualTransformation", "Lkotlin/Function0;", "Lo0/z4;", "textLayoutResultProvider", "b", "(Landroidx/compose/ui/Modifier;Lo0/t4;Ll3/t0;Ll3/e1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Lu3/d;", "", "cursorOffset", "Ll3/c1;", "transformedText", "Lg3/u2;", "textLayoutResult", "rtl", "textFieldWidth", "Le2/g;", "c", "(Lu3/d;ILl3/c1;Lg3/u2;ZI)Le2/g;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,393:1\n110#2:394\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n*L\n64#1:394\n*E\n"})
public final class m4 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20191a;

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
            f20191a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt\n*L\n1#1,110:1\n65#2,5:111\n*E\n"})
    public static final class b extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t4 f20192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f20193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f20194c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t4 t4Var, m mVar, boolean z6) {
            super(1);
            this.f20192a = t4Var;
            this.f20193b = mVar;
            this.f20194c = z6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("textFieldScrollable");
            y1Var.getProperties().a("scrollerPosition", this.f20192a);
            y1Var.getProperties().a("interactionSource", this.f20193b);
            y1Var.getProperties().a("enabled", Boolean.valueOf(this.f20194c));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,393:1\n75#2:394\n1282#3,6:395\n1282#3,6:401\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2\n*L\n72#1:394\n74#1:395,6\n89#1:401,6\n*E\n"})
    static final class c implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t4 f20195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f20196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f20197c;

        @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096A¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00118\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00118VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00118VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015¨\u0006\u001f"}, d2 = {"o0/m4$c$a", "Lc0/y1;", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Lc0/p1;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "dispatchRawDelta", "(F)F", "", "b", "Lk1/n3;", "getCanScrollForward", "()Z", "canScrollForward", "c", "getCanScrollBackward", "canScrollBackward", "isScrollInProgress", "getLastScrolledForward", "lastScrolledForward", "getLastScrolledBackward", "lastScrolledBackward", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,393:1\n85#2:394\n85#2:395\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1\n*L\n91#1:394\n94#1:395\n*E\n"})
        public static final class a implements p002c0.y1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ p002c0.y1 f20198a;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final n3 canScrollForward;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private final n3 canScrollBackward;

            a(p002c0.y1 y1Var, final t4 t4Var) {
                this.f20198a = y1Var;
                this.canScrollForward = d0.e(new Function0() { // from class: o0.o4
                    public final Object invoke() {
                        return Boolean.valueOf(m4.c.a.e(t4Var));
                    }
                });
                this.canScrollBackward = d0.e(new Function0() { // from class: o0.p4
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

            @Override // p002c0.y1
            public float dispatchRawDelta(float delta) {
                return this.f20198a.dispatchRawDelta(delta);
            }

            @Override // p002c0.y1
            public boolean getCanScrollBackward() {
                return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
            }

            @Override // p002c0.y1
            public boolean getCanScrollForward() {
                return ((Boolean) this.canScrollForward.getValue()).booleanValue();
            }

            @Override // p002c0.y1
            public boolean getLastScrolledBackward() {
                return this.f20198a.getLastScrolledBackward();
            }

            @Override // p002c0.y1
            public boolean getLastScrolledForward() {
                return this.f20198a.getLastScrolledForward();
            }

            @Override // p002c0.y1
            public boolean isScrollInProgress() {
                return this.f20198a.isScrollInProgress();
            }

            @Override // p002c0.y1
            public Object scroll(r1 r1Var, Function2<? super p1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
                return this.f20198a.scroll(r1Var, function2, continuation);
            }
        }

        c(t4 t4Var, boolean z6, m mVar) {
            this.f20195a = t4Var;
            this.f20196b = z6;
            this.f20197c = mVar;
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

        public final Modifier b(Modifier modifier, Composer composer, int i6) {
            composer.v(805428266);
            if (d.P()) {
                d.Y(805428266, i6, -1, "androidx.compose.foundation.text.textFieldScrollable.<anonymous> (TextFieldScroll.kt:71)");
            }
            boolean z6 = this.f20195a.j() == j1.Vertical || !(composer.p(g1.l()) == t.Rtl);
            boolean zChanged = composer.changed(this.f20195a);
            final t4 t4Var = this.f20195a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: o0.n4
                    public final Object invoke(Object obj) {
                        return Float.valueOf(m4.c.c(t4Var, ((Float) obj).floatValue()));
                    }
                };
                composer.I(objO);
            }
            p002c0.y1 y1VarC = p002c0.Function1.c((Function1) objO, composer, 0);
            boolean zChanged2 = composer.changed(y1VarC) | composer.changed(this.f20195a);
            t4 t4Var2 = this.f20195a;
            Object objO2 = composer.O();
            if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                objO2 = new a(y1VarC, t4Var2);
                composer.I(objO2);
            }
            Modifier modifierM = p.m(Modifier.INSTANCE, (a) objO2, this.f20195a.j(), this.f20196b && this.f20195a.g() != 0.0f, z6, null, this.f20197c, 16, null);
            if (d.P()) {
                d.X();
            }
            composer.t();
            return modifierM;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Modifier b(Modifier modifier, t4 t4Var, TextFieldValue textFieldValue, e1 e1Var, Function0<z4> function0) throws NoWhenBranchMatchedException {
        Modifier d6Var;
        j1 j1VarJ = t4Var.j();
        int i6 = t4Var.i(textFieldValue.getSelection());
        t4Var.m(textFieldValue.getSelection());
        TransformedText transformedTextC = b6.c(e1Var, textFieldValue.getText());
        int i7 = a.f20191a[j1VarJ.ordinal()];
        if (i7 == 1) {
            d6Var = new d6(t4Var, i6, transformedTextC, function0);
        } else {
            if (i7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            d6Var = new c2(t4Var, i6, transformedTextC, function0);
        }
        return e.b(modifier).then(d6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g c(u3.d dVar, int i6, TransformedText transformedText, TextLayoutResult textLayoutResult, boolean z6, int i7) {
        g gVarA;
        if (textLayoutResult == null || (gVarA = textLayoutResult.e(transformedText.getOffsetMapping().b(i6))) == null) {
            gVarA = g.INSTANCE.a();
        }
        g gVar = gVarA;
        int iO1 = dVar.o1(p3.a());
        return g.d(gVar, z6 ? (i7 - gVar.getLeft()) - iO1 : gVar.getLeft(), 0.0f, z6 ? i7 - gVar.getLeft() : iO1 + gVar.getLeft(), 0.0f, 10, null);
    }

    public static final Modifier d(Modifier modifier, t4 t4Var, m mVar, boolean z6) {
        return androidx.compose.ui.c.b(modifier, w1.b() ? new b(t4Var, mVar, z6) : w1.a(), new c(t4Var, z6, mVar));
    }
}
