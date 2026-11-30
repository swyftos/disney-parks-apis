package p005g1;

import a1.SelectionColors;
import a1.q2;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.material3.IndicatorLineElement;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l0;
import androidx.compose.ui.graphics.x1;
import com.baidu.location.LocationConst;
import e0.f;
import e0.k;
import g3.e;
import h1.p2;
import h1.y2;
import j1.a0;
import j1.w;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import l3.TransformedText;
import l3.e1;
import p008k1.d3;
import p008k1.k2;
import p008k1.n3;
import p010y.t;
import s1.v;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014JU\u0010\u0016\u001a\u00020\t*\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017Jû\u0001\u0010)\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001a2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020&2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0007¢\u0006\u0004\b)\u0010*J5\u0010/\u001a\u00020&2\b\b\u0002\u0010+\u001a\u00020\u000f2\b\b\u0002\u0010,\u001a\u00020\u000f2\b\b\u0002\u0010-\u001a\u00020\u000f2\b\b\u0002\u0010.\u001a\u00020\u000f¢\u0006\u0004\b/\u00100J5\u00101\u001a\u00020&2\b\b\u0002\u0010+\u001a\u00020\u000f2\b\b\u0002\u0010-\u001a\u00020\u000f2\b\b\u0002\u0010,\u001a\u00020\u000f2\b\b\u0002\u0010.\u001a\u00020\u000f¢\u0006\u0004\b1\u00100J7\u00102\u001a\u00020&2\b\b\u0002\u0010+\u001a\u00020\u000f2\b\b\u0002\u0010-\u001a\u00020\u000f2\b\b\u0002\u0010,\u001a\u00020\u000f2\b\b\u0002\u0010.\u001a\u00020\u000fH\u0000¢\u0006\u0004\b2\u00100J\u000f\u00103\u001a\u00020\u000bH\u0007¢\u0006\u0004\b3\u00104J¿\u0003\u0010b\u001a\u00020\u000b2\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u00107\u001a\u0002052\b\b\u0002\u00108\u001a\u0002052\b\b\u0002\u00109\u001a\u0002052\b\b\u0002\u0010:\u001a\u0002052\b\b\u0002\u0010;\u001a\u0002052\b\b\u0002\u0010<\u001a\u0002052\b\b\u0002\u0010=\u001a\u0002052\b\b\u0002\u0010>\u001a\u0002052\b\b\u0002\u0010?\u001a\u0002052\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\b\b\u0002\u0010B\u001a\u0002052\b\b\u0002\u0010C\u001a\u0002052\b\b\u0002\u0010D\u001a\u0002052\b\b\u0002\u0010E\u001a\u0002052\b\b\u0002\u0010F\u001a\u0002052\b\b\u0002\u0010G\u001a\u0002052\b\b\u0002\u0010H\u001a\u0002052\b\b\u0002\u0010I\u001a\u0002052\b\b\u0002\u0010J\u001a\u0002052\b\b\u0002\u0010K\u001a\u0002052\b\b\u0002\u0010L\u001a\u0002052\b\b\u0002\u0010M\u001a\u0002052\b\b\u0002\u0010N\u001a\u0002052\b\b\u0002\u0010O\u001a\u0002052\b\b\u0002\u0010P\u001a\u0002052\b\b\u0002\u0010Q\u001a\u0002052\b\b\u0002\u0010R\u001a\u0002052\b\b\u0002\u0010S\u001a\u0002052\b\b\u0002\u0010T\u001a\u0002052\b\b\u0002\u0010U\u001a\u0002052\b\b\u0002\u0010V\u001a\u0002052\b\b\u0002\u0010W\u001a\u0002052\b\b\u0002\u0010X\u001a\u0002052\b\b\u0002\u0010Y\u001a\u0002052\b\b\u0002\u0010Z\u001a\u0002052\b\b\u0002\u0010[\u001a\u0002052\b\b\u0002\u0010\\\u001a\u0002052\b\b\u0002\u0010]\u001a\u0002052\b\b\u0002\u0010^\u001a\u0002052\b\b\u0002\u0010_\u001a\u0002052\b\b\u0002\u0010`\u001a\u0002052\b\b\u0002\u0010a\u001a\u000205H\u0007¢\u0006\u0004\bb\u0010cJ\u001b\u0010f\u001a\u00020\u000b*\u00020d2\u0006\u0010e\u001a\u00020@H\u0000¢\u0006\u0004\bf\u0010gR\u0017\u0010l\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010n\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010i\u001a\u0004\bm\u0010kR\u0017\u0010q\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bo\u0010i\u001a\u0004\bp\u0010kR\u0017\u0010s\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b)\u0010i\u001a\u0004\br\u0010kR \u0010w\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bt\u0010i\u0012\u0004\bv\u0010\u0003\u001a\u0004\bu\u0010kR \u0010z\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010i\u0012\u0004\by\u0010\u0003\u001a\u0004\bx\u0010kR\u0011\u0010\u000e\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006}"}, d2 = {"Lg1/ke;", "", "<init>", "()V", "", "enabled", "isError", "Le0/k;", "interactionSource", "Landroidx/compose/ui/Modifier;", "modifier", "Lg1/he;", "colors", "Landroidx/compose/ui/graphics/x1;", "shape", "Lu3/h;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "", "c", "(ZZLe0/k;Landroidx/compose/ui/Modifier;Lg1/he;Landroidx/compose/ui/graphics/x1;FFLandroidx/compose/runtime/Composer;II)V", "textFieldShape", "s", "(Landroidx/compose/ui/Modifier;ZZLe0/k;Lg1/he;Landroidx/compose/ui/graphics/x1;FF)Landroidx/compose/ui/Modifier;", "", "value", "Lkotlin/Function0;", "innerTextField", "singleLine", "Ll3/e1;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "container", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLl3/e1;Le0/k;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;Lg1/he;Landroidx/compose/foundation/layout/r2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "start", "end", "top", "bottom", "i", "(FFFF)Landroidx/compose/foundation/layout/r2;", "k", "t", "g", "(Landroidx/compose/runtime/Composer;I)Lg1/he;", "Landroidx/compose/ui/graphics/i0;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "La1/o2;", "selectionColors", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "h", "(JJJJJJJJJJLa1/o2;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIIIIII)Lg1/he;", "Lg1/a2;", "localTextSelectionColors", "m", "(Lg1/a2;La1/o2;)Lg1/he;", "b", "F", "o", "()F", "MinHeight", "p", "MinWidth", "d", "r", "UnfocusedIndicatorThickness", "n", "FocusedIndicatorThickness", "f", "getUnfocusedBorderThickness-D9Ej5fM", "getUnfocusedBorderThickness-D9Ej5fM$annotations", "UnfocusedBorderThickness", "getFocusedBorderThickness-D9Ej5fM", "getFocusedBorderThickness-D9Ej5fM$annotations", "FocusedBorderThickness", "q", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/x1;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/TextFieldDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,2045:1\n1282#2,6:2046\n1#3:2052\n113#4:2053\n113#4:2056\n113#4:2057\n113#4:2058\n113#4:2059\n75#5:2054\n75#5:2055\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/TextFieldDefaults\n*L\n404#1:2046,6\n470#1:2053\n75#1:2056\n81#1:2057\n84#1:2058\n87#1:2059\n479#1:2054\n582#1:2055\n*E\n"})
public final class ke {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ke f13800a = new ke();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float MinHeight = h.h(56);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float MinWidth = h.h(280);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float UnfocusedIndicatorThickness;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float FocusedIndicatorThickness;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float UnfocusedBorderThickness;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float FocusedBorderThickness;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f13807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f13808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f13809c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ he f13810d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ x1 f13811e;

        b(boolean z6, boolean z7, k kVar, he heVar, x1 x1Var) {
            this.f13807a = z6;
            this.f13808b = z7;
            this.f13809c = kVar;
            this.f13810d = heVar;
            this.f13811e = x1Var;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(417908150, i6, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
            }
            ke keVar = ke.f13800a;
            keVar.c(this.f13807a, this.f13808b, this.f13809c, Modifier.INSTANCE, this.f13810d, this.f13811e, keVar.n(), keVar.r(), composer, 114822144, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<qe, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f13812a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f13812a = function2;
        }

        public final void a(qe qeVar, Composer composer, int i6) {
            if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1110058497, i6, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
            }
            this.f13812a.invoke(composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((qe) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements l0, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function0 f13813a;

        d(Function0 function0) {
            this.f13813a = function0;
        }

        @Override // androidx.compose.ui.graphics.l0
        public final /* synthetic */ long a() {
            return ((i0) this.f13813a.invoke()).getValue();
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof l0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.f13813a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    static {
        float fH = h.h(1);
        UnfocusedIndicatorThickness = fH;
        float fH2 = h.h(2);
        FocusedIndicatorThickness = fH2;
        UnfocusedBorderThickness = fH;
        FocusedBorderThickness = fH2;
    }

    private ke() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(ke keVar, boolean z6, boolean z7, k kVar, Modifier modifier, he heVar, x1 x1Var, float f6, float f7, int i6, int i7, Composer composer, int i8) {
        keVar.c(z6, z7, kVar, modifier, heVar, x1Var, f6, f7, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(ke keVar, String str, Function2 function2, boolean z6, boolean z7, e1 e1Var, k kVar, boolean z8, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, x1 x1Var, he heVar, r2 r2Var, Function2 function10, int i6, int i7, int i8, Composer composer, int i9) {
        keVar.e(str, function2, z6, z7, e1Var, kVar, z8, function3, function4, function5, function6, function7, function8, function9, x1Var, heVar, r2Var, function10, composer, k2.a(i6 | 1), k2.a(i7), i8);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ r2 j(ke keVar, float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = p2.L();
        }
        if ((i6 & 2) != 0) {
            f7 = p2.L();
        }
        if ((i6 & 4) != 0) {
            f8 = oe.i();
        }
        if ((i6 & 8) != 0) {
            f9 = oe.i();
        }
        return keVar.i(f6, f7, f8, f9);
    }

    public static /* synthetic */ r2 l(ke keVar, float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = p2.L();
        }
        if ((i6 & 2) != 0) {
            f7 = p2.L();
        }
        if ((i6 & 4) != 0) {
            f8 = p2.L();
        }
        if ((i6 & 8) != 0) {
            f9 = p2.L();
        }
        return keVar.k(f6, f7, f8, f9);
    }

    public static /* synthetic */ r2 u(ke keVar, float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = p2.L();
        }
        if ((i6 & 2) != 0) {
            f7 = p2.K();
        }
        if ((i6 & 4) != 0) {
            f8 = p2.L();
        }
        if ((i6 & 8) != 0) {
            f9 = h.h(0);
        }
        return keVar.t(f6, f7, f8, f9);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0106  */
    /* JADX WARN: Code duplicated, block: B:101:0x0108  */
    /* JADX WARN: Code duplicated, block: B:104:0x0111  */
    /* JADX WARN: Code duplicated, block: B:122:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0152  */
    /* JADX WARN: Code duplicated, block: B:126:0x0159  */
    /* JADX WARN: Code duplicated, block: B:127:0x0164  */
    /* JADX WARN: Code duplicated, block: B:130:0x016a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0173  */
    /* JADX WARN: Code duplicated, block: B:134:0x0178  */
    /* JADX WARN: Code duplicated, block: B:135:0x017d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0182  */
    /* JADX WARN: Code duplicated, block: B:139:0x0190  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:147:0x0204  */
    /* JADX WARN: Code duplicated, block: B:150:0x0216  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x00fa  */
    public final void c(final boolean z6, final boolean z7, final k kVar, Modifier modifier, he heVar, x1 x1Var, float f6, float f7, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        x1 x1Var2;
        float f8;
        float f9;
        int i9;
        boolean z8;
        final he heVar2;
        final Modifier modifier3;
        Composer composer2;
        final x1 x1Var3;
        final float f10;
        final float f11;
        d3 d3VarF;
        he heVarG;
        x1 x1VarQ;
        float f12;
        he heVar3;
        Modifier modifier4;
        float f13;
        int i10;
        float f14;
        Composer composerD = composer.D(-818661242);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.w(z7) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.changed(kVar) ? 256 : 128;
        }
        int i11 = i7 & 8;
        if (i11 == 0) {
            if ((i6 & 3072) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            if ((i6 & 24576) != 0) {
                i8 |= ((i7 & 16) == 0 || !composerD.changed(heVar)) ? 8192 : 16384;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1Var2 = x1Var;
                    int i12 = composerD.changed(x1Var2) ? 131072 : 65536;
                    i8 |= i12;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i12;
            } else {
                x1Var2 = x1Var;
            }
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    f8 = f6;
                    int i13 = composerD.x(f8) ? 1048576 : 524288;
                    i8 |= i13;
                } else {
                    f8 = f6;
                }
                i8 |= i13;
            } else {
                f8 = f6;
            }
            if ((12582912 & i6) == 0) {
                if ((i7 & 128) == 0) {
                    f9 = f7;
                    int i14 = composerD.x(f9) ? 8388608 : 4194304;
                    i8 |= i14;
                } else {
                    f9 = f7;
                }
                i8 |= i14;
            } else {
                f9 = f7;
            }
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.changed(this)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i8 |= i9;
            }
            if ((38347923 & i8) != 38347922) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0 || composerD.s()) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        heVarG = g(composerD, (i8 >> 24) & 14);
                        i8 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i7 & 32) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i8 &= -458753;
                    } else {
                        x1VarQ = x1Var2;
                    }
                    if ((i7 & 64) != 0) {
                        f12 = FocusedIndicatorThickness;
                        i8 &= -3670017;
                    } else {
                        f12 = f8;
                    }
                    if ((i7 & 128) != 0) {
                        int i15 = i8 & (-29360129);
                        heVar3 = heVarG;
                        modifier4 = modifier2;
                        f13 = f12;
                        i10 = i15;
                        f14 = UnfocusedIndicatorThickness;
                    } else {
                        int i16 = i8;
                        heVar3 = heVarG;
                        modifier4 = modifier2;
                        f13 = f12;
                        i10 = i16;
                        f14 = f9;
                    }
                } else {
                    composerD.r();
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                    }
                    if ((i7 & 128) != 0) {
                        i8 &= -29360129;
                    }
                    modifier4 = modifier2;
                    x1VarQ = x1Var2;
                    f13 = f8;
                    f14 = f9;
                    i10 = i8;
                    heVar3 = heVar;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-818661242, i10, -1, "androidx.compose.material3.TextFieldDefaults.Container (TextFieldDefaults.kt:241)");
                }
                Modifier modifierN = p2.N(modifier4, new d(new PropertyReference0Impl(t.b(heVar3.b(z6, z7, f.a(kVar, composerD, (i10 >> 6) & 14).getValue().booleanValue()), n9.b(a0.FastEffects, composerD, 6), null, null, composerD, 0, 12)) { // from class: g1.ke.a
                    public Object get() {
                        return ((n3) ((CallableReference) this).receiver).getValue();
                    }
                }), x1VarQ);
                Modifier modifier5 = modifier4;
                he heVar4 = heVar3;
                x1 x1Var4 = x1VarQ;
                float f15 = f13;
                float f16 = f14;
                p.b(s(modifierN, z6, z7, kVar, heVar4, x1Var4, f15, f16), composerD, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer2 = composerD;
                f11 = f16;
                f10 = f15;
                x1Var3 = x1Var4;
                heVar2 = heVar4;
                modifier3 = modifier5;
            } else {
                composerD.r();
                heVar2 = heVar;
                modifier3 = modifier2;
                composer2 = composerD;
                x1Var3 = x1Var2;
                f10 = f8;
                f11 = f9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.je
                    public final Object invoke(Object obj, Object obj2) {
                        return ke.d(this.f13702a, z6, z7, kVar, modifier3, heVar2, x1Var3, f10, f11, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        modifier2 = modifier;
        if ((i6 & 24576) != 0) {
            i8 |= ((i7 & 16) == 0 || !composerD.changed(heVar)) ? 8192 : 16384;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                x1Var2 = x1Var;
                if (composerD.changed(x1Var2)) {
                }
                i8 |= i12;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i12;
        } else {
            x1Var2 = x1Var;
        }
        if ((1572864 & i6) == 0) {
            if ((i7 & 64) == 0) {
                f8 = f6;
                if (composerD.x(f8)) {
                }
                i8 |= i13;
            } else {
                f8 = f6;
            }
            i8 |= i13;
        } else {
            f8 = f6;
        }
        if ((12582912 & i6) == 0) {
            if ((i7 & 128) == 0) {
                f9 = f7;
                if (composerD.x(f9)) {
                }
                i8 |= i14;
            } else {
                f9 = f7;
            }
            i8 |= i14;
        } else {
            f9 = f7;
        }
        if ((i7 & 256) != 0) {
            i8 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (composerD.changed(this)) {
                i9 = 67108864;
            } else {
                i9 = 33554432;
            }
            i8 |= i9;
        }
        if ((38347923 & i8) != 38347922) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i7 & 16) != 0) {
                    heVarG = g(composerD, (i8 >> 24) & 14);
                    i8 &= -57345;
                } else {
                    heVarG = heVar;
                }
                if ((i7 & 32) != 0) {
                    x1VarQ = f13800a.q(composerD, 6);
                    i8 &= -458753;
                } else {
                    x1VarQ = x1Var2;
                }
                if ((i7 & 64) != 0) {
                    f12 = FocusedIndicatorThickness;
                    i8 &= -3670017;
                } else {
                    f12 = f8;
                }
                if ((i7 & 128) != 0) {
                    int i17 = i8 & (-29360129);
                    heVar3 = heVarG;
                    modifier4 = modifier2;
                    f13 = f12;
                    i10 = i17;
                    f14 = UnfocusedIndicatorThickness;
                } else {
                    int i18 = i8;
                    heVar3 = heVarG;
                    modifier4 = modifier2;
                    f13 = f12;
                    i10 = i18;
                    f14 = f9;
                }
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i7 & 16) != 0) {
                    heVarG = g(composerD, (i8 >> 24) & 14);
                    i8 &= -57345;
                } else {
                    heVarG = heVar;
                }
                if ((i7 & 32) != 0) {
                    x1VarQ = f13800a.q(composerD, 6);
                    i8 &= -458753;
                } else {
                    x1VarQ = x1Var2;
                }
                if ((i7 & 64) != 0) {
                    f12 = FocusedIndicatorThickness;
                    i8 &= -3670017;
                } else {
                    f12 = f8;
                }
                if ((i7 & 128) != 0) {
                    int i19 = i8 & (-29360129);
                    heVar3 = heVarG;
                    modifier4 = modifier2;
                    f13 = f12;
                    i10 = i19;
                    f14 = UnfocusedIndicatorThickness;
                } else {
                    int i110 = i8;
                    heVar3 = heVarG;
                    modifier4 = modifier2;
                    f13 = f12;
                    i10 = i110;
                    f14 = f9;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-818661242, i10, -1, "androidx.compose.material3.TextFieldDefaults.Container (TextFieldDefaults.kt:241)");
            }
            Modifier modifierN2 = p2.N(modifier4, new d(new PropertyReference0Impl(t.b(heVar3.b(z6, z7, f.a(kVar, composerD, (i10 >> 6) & 14).getValue().booleanValue()), n9.b(a0.FastEffects, composerD, 6), null, null, composerD, 0, 12)) { // from class: g1.ke.a
                public Object get() {
                    return ((n3) ((CallableReference) this).receiver).getValue();
                }
            }), x1VarQ);
            Modifier modifier6 = modifier4;
            he heVar5 = heVar3;
            x1 x1Var5 = x1VarQ;
            float f17 = f13;
            float f18 = f14;
            p.b(s(modifierN2, z6, z7, kVar, heVar5, x1Var5, f17, f18), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer2 = composerD;
            f11 = f18;
            f10 = f17;
            x1Var3 = x1Var5;
            heVar2 = heVar5;
            modifier3 = modifier6;
        } else {
            composerD.r();
            heVar2 = heVar;
            modifier3 = modifier2;
            composer2 = composerD;
            x1Var3 = x1Var2;
            f10 = f8;
            f11 = f9;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.je
                public final Object invoke(Object obj, Object obj2) {
                    return ke.d(this.f13702a, z6, z7, kVar, modifier3, heVar2, x1Var3, f10, f11, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x0127  */
    /* JADX WARN: Code duplicated, block: B:105:0x0131  */
    /* JADX WARN: Code duplicated, block: B:106:0x0134  */
    /* JADX WARN: Code duplicated, block: B:110:0x013c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0145  */
    /* JADX WARN: Code duplicated, block: B:113:0x0149  */
    /* JADX WARN: Code duplicated, block: B:115:0x0153  */
    /* JADX WARN: Code duplicated, block: B:116:0x0156  */
    /* JADX WARN: Code duplicated, block: B:118:0x015b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0165  */
    /* JADX WARN: Code duplicated, block: B:123:0x016c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0170  */
    /* JADX WARN: Code duplicated, block: B:127:0x017a  */
    /* JADX WARN: Code duplicated, block: B:128:0x017d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0182  */
    /* JADX WARN: Code duplicated, block: B:133:0x018d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0190  */
    /* JADX WARN: Code duplicated, block: B:136:0x0196  */
    /* JADX WARN: Code duplicated, block: B:138:0x019e  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:147:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:164:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:166:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:169:0x0202  */
    /* JADX WARN: Code duplicated, block: B:171:0x0207  */
    /* JADX WARN: Code duplicated, block: B:174:0x020f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0215  */
    /* JADX WARN: Code duplicated, block: B:179:0x021e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0223  */
    /* JADX WARN: Code duplicated, block: B:184:0x022b  */
    /* JADX WARN: Code duplicated, block: B:185:0x0230  */
    /* JADX WARN: Code duplicated, block: B:187:0x0236  */
    /* JADX WARN: Code duplicated, block: B:189:0x023c  */
    /* JADX WARN: Code duplicated, block: B:190:0x023f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0249  */
    /* JADX WARN: Code duplicated, block: B:195:0x024c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0250  */
    /* JADX WARN: Code duplicated, block: B:199:0x0256  */
    /* JADX WARN: Code duplicated, block: B:200:0x0259  */
    /* JADX WARN: Code duplicated, block: B:204:0x026b  */
    /* JADX WARN: Code duplicated, block: B:208:0x0279  */
    /* JADX WARN: Code duplicated, block: B:211:0x0282  */
    /* JADX WARN: Code duplicated, block: B:213:0x028a  */
    /* JADX WARN: Code duplicated, block: B:226:0x02cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:227:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:229:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:231:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:232:0x02da  */
    /* JADX WARN: Code duplicated, block: B:234:0x02de  */
    /* JADX WARN: Code duplicated, block: B:235:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:237:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:238:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:240:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:241:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:243:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:244:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:246:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:247:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:250:0x0302  */
    /* JADX WARN: Code duplicated, block: B:251:0x030e  */
    /* JADX WARN: Code duplicated, block: B:254:0x0317  */
    /* JADX WARN: Code duplicated, block: B:255:0x0327  */
    /* JADX WARN: Code duplicated, block: B:258:0x032f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x0331  */
    /* JADX WARN: Code duplicated, block: B:260:0x0350  */
    /* JADX WARN: Code duplicated, block: B:262:0x0374  */
    /* JADX WARN: Code duplicated, block: B:264:0x0378  */
    /* JADX WARN: Code duplicated, block: B:266:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:269:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:272:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:273:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:276:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:279:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:283:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:286:0x0431  */
    /* JADX WARN: Code duplicated, block: B:287:0x0441  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:290:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:292:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:295:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0103  */
    /* JADX WARN: Code duplicated, block: B:92:0x0109  */
    /* JADX WARN: Code duplicated, block: B:94:0x010f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x011c  */
    public final void e(final String str, final Function2<? super Composer, ? super Integer, Unit> function2, final boolean z6, final boolean z7, final e1 e1Var, final k kVar, boolean z8, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Function2<? super Composer, ? super Integer, Unit> function7, Function2<? super Composer, ? super Integer, Unit> function8, Function2<? super Composer, ? super Integer, Unit> function9, x1 x1Var, he heVar, r2 r2Var, Function2<? super Composer, ? super Integer, Unit> function10, Composer composer, final int i6, final int i7, final int i8) {
        int i9;
        Function2<? super Composer, ? super Integer, Unit> function11;
        boolean z9;
        int i10;
        boolean z10;
        int i11;
        int i12;
        int i13;
        k kVar2;
        int i14;
        int i15;
        boolean z11;
        int i16;
        int i17;
        Function2<? super Composer, ? super Integer, Unit> function12;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        boolean z12;
        Composer composer2;
        final Function2<? super Composer, ? super Integer, Unit> function13;
        final Function2<? super Composer, ? super Integer, Unit> function14;
        final Function2<? super Composer, ? super Integer, Unit> function15;
        final Function2<? super Composer, ? super Integer, Unit> function16;
        final x1 x1Var2;
        final he heVar2;
        final r2 r2Var2;
        final Function2<? super Composer, ? super Integer, Unit> function17;
        final Function2<? super Composer, ? super Integer, Unit> function18;
        final boolean z13;
        final Function2<? super Composer, ? super Integer, Unit> function19;
        final Function2<? super Composer, ? super Integer, Unit> function20;
        d3 d3VarF;
        Function2<? super Composer, ? super Integer, Unit> function21;
        Function2<? super Composer, ? super Integer, Unit> function22;
        Function2<? super Composer, ? super Integer, Unit> function23;
        Function2<? super Composer, ? super Integer, Unit> function24;
        Function2<? super Composer, ? super Integer, Unit> function25;
        Function2<? super Composer, ? super Integer, Unit> function26;
        x1 x1VarQ;
        he heVarG;
        r2 r2VarJ;
        Function2<? super Composer, ? super Integer, Unit> function27;
        Function2<? super Composer, ? super Integer, Unit> function2E;
        x1 x1Var3;
        Function2<? super Composer, ? super Integer, Unit> function28;
        Function2<? super Composer, ? super Integer, Unit> function29;
        Function2<? super Composer, ? super Integer, Unit> function30;
        Function2<? super Composer, ? super Integer, Unit> function31;
        boolean z14;
        Function2<? super Composer, ? super Integer, Unit> function32;
        r2 r2Var3;
        boolean z15;
        boolean z16;
        Object objO;
        s1.b bVar;
        int i38;
        int i39;
        Composer composerD = composer.D(1806980801);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (composerD.changed(str) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 48) == 0) {
                function11 = function2;
                i9 |= composerD.R(function11) ? 32 : 16;
            }
            if ((i8 & 4) != 0) {
                if ((i6 & 384) == 0) {
                    z9 = z6;
                    if (composerD.w(z9)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i9 |= i10;
                }
                if ((i8 & 8) != 0) {
                    if ((i6 & 3072) == 0) {
                        z10 = z7;
                        if (composerD.w(z10)) {
                            i11 = 2048;
                        } else {
                            i11 = 1024;
                        }
                        i9 |= i11;
                    }
                    i12 = 8192;
                    if ((i8 & 16) != 0) {
                        i9 |= 24576;
                    } else if ((i6 & 24576) == 0) {
                        if (composerD.changed(e1Var)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i9 |= i13;
                    }
                    if ((i8 & 32) != 0) {
                        if ((196608 & i6) == 0) {
                            kVar2 = kVar;
                            if (composerD.changed(kVar2)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i9 |= i14;
                        }
                        i15 = i8 & 64;
                        if (i15 != 0) {
                            i9 |= 1572864;
                            z11 = z8;
                        } else {
                            z11 = z8;
                            if ((i6 & 1572864) == 0) {
                                if (composerD.w(z11)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i9 |= i16;
                            }
                        }
                        i17 = i8 & 128;
                        if (i17 != 0) {
                            i9 |= 12582912;
                            function12 = function3;
                        } else {
                            function12 = function3;
                            if ((i6 & 12582912) == 0) {
                                if (composerD.R(function12)) {
                                    i18 = 8388608;
                                } else {
                                    i18 = 4194304;
                                }
                                i9 |= i18;
                            }
                        }
                        i19 = i8 & 256;
                        if (i19 != 0) {
                            i9 |= 100663296;
                        } else if ((i6 & 100663296) == 0) {
                            if (composerD.R(function4)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i9 |= i20;
                        }
                        i21 = i8 & 512;
                        if (i21 != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (composerD.R(function5)) {
                                    i22 = 536870912;
                                } else {
                                    i22 = 268435456;
                                }
                                i9 |= i22;
                            }
                            i23 = i8 & 1024;
                            if (i23 != 0) {
                                i24 = i7 | 6;
                            } else if ((i7 & 6) == 0) {
                                if (composerD.R(function6)) {
                                    i25 = 4;
                                } else {
                                    i25 = 2;
                                }
                                i24 = i7 | i25;
                            } else {
                                i24 = i7;
                            }
                            i26 = i8 & 2048;
                            if (i26 != 0) {
                                i24 |= 48;
                            } else if ((i7 & 48) != 0) {
                                if (composerD.R(function7)) {
                                    i27 = 32;
                                } else {
                                    i27 = 16;
                                }
                                i24 |= i27;
                            }
                            i28 = i24;
                            i29 = i8 & 4096;
                            if (i29 != 0) {
                                i30 = i28 | 384;
                            } else if ((i7 & 384) == 0) {
                                if (composerD.R(function8)) {
                                    i31 = 256;
                                } else {
                                    i31 = 128;
                                }
                                i30 = i28 | i31;
                            } else {
                                i30 = i28;
                            }
                            i32 = i8 & 8192;
                            if (i32 != 0) {
                                i34 = i30 | 3072;
                            } else {
                                i33 = i30;
                                if ((i7 & 3072) == 0) {
                                    i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                                } else {
                                    i34 = i33;
                                }
                            }
                            if ((i7 & 24576) != 0) {
                                if ((i8 & 16384) == 0 && composerD.changed(x1Var)) {
                                    i12 = 16384;
                                }
                                i34 |= i12;
                            }
                            if ((i7 & 196608) != 0) {
                                if ((i8 & 32768) == 0 || !composerD.changed(heVar)) {
                                    i39 = 65536;
                                } else {
                                    i39 = 131072;
                                }
                                i34 |= i39;
                            }
                            if ((i7 & 1572864) != 0) {
                                if ((i8 & 65536) == 0 || !composerD.changed(r2Var)) {
                                    i38 = 524288;
                                } else {
                                    i38 = 1048576;
                                }
                                i34 |= i38;
                            }
                            i35 = i8 & 131072;
                            if (i35 != 0) {
                                i34 |= 12582912;
                            } else if ((i7 & 12582912) == 0) {
                                if (composerD.R(function10)) {
                                    i36 = 8388608;
                                } else {
                                    i36 = 4194304;
                                }
                                i34 |= i36;
                            }
                            if ((i8 & 262144) != 0) {
                                i34 |= 100663296;
                            } else if ((i7 & 100663296) == 0) {
                                if (composerD.changed(this)) {
                                    i37 = 67108864;
                                } else {
                                    i37 = 33554432;
                                }
                                i34 |= i37;
                            }
                            if ((i9 & 306783379) == 306783378 || (i34 & 38347923) != 38347922) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (composerD.g(z12, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0 || composerD.s()) {
                                    if (i15 != 0) {
                                        z11 = false;
                                    }
                                    if (i17 != 0) {
                                        function12 = null;
                                    }
                                    if (i19 != 0) {
                                        function21 = null;
                                    } else {
                                        function21 = function4;
                                    }
                                    if (i21 != 0) {
                                        function22 = null;
                                    } else {
                                        function22 = function5;
                                    }
                                    if (i23 != 0) {
                                        function23 = null;
                                    } else {
                                        function23 = function6;
                                    }
                                    if (i26 != 0) {
                                        function24 = null;
                                    } else {
                                        function24 = function7;
                                    }
                                    if (i29 != 0) {
                                        function25 = null;
                                    } else {
                                        function25 = function8;
                                    }
                                    if (i32 != 0) {
                                        function26 = null;
                                    } else {
                                        function26 = function9;
                                    }
                                    if ((i8 & 16384) != 0) {
                                        x1VarQ = f13800a.q(composerD, 6);
                                        i34 &= -57345;
                                    } else {
                                        x1VarQ = x1Var;
                                    }
                                    if ((i8 & 32768) != 0) {
                                        heVarG = g(composerD, (i34 >> 24) & 14);
                                        i34 &= -458753;
                                    } else {
                                        heVarG = heVar;
                                    }
                                    if ((i8 & 65536) != 0) {
                                        if (function12 == null) {
                                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                        } else {
                                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                        }
                                        i34 &= -3670017;
                                    } else {
                                        r2VarJ = r2Var;
                                    }
                                    if (i35 != 0) {
                                        function27 = function26;
                                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                    } else {
                                        function27 = function26;
                                        function2E = function10;
                                    }
                                    x1Var3 = x1VarQ;
                                    function28 = function22;
                                    function29 = function12;
                                    function30 = function23;
                                    function31 = function21;
                                    z14 = z11;
                                    function32 = function24;
                                    r2Var3 = r2VarJ;
                                } else {
                                    composerD.r();
                                    if ((i8 & 16384) != 0) {
                                        i34 &= -57345;
                                    }
                                    if ((32768 & i8) != 0) {
                                        i34 &= -458753;
                                    }
                                    if ((i8 & 65536) != 0) {
                                        i34 &= -3670017;
                                    }
                                    function28 = function5;
                                    function30 = function6;
                                    function25 = function8;
                                    x1Var3 = x1Var;
                                    heVarG = heVar;
                                    r2Var3 = r2Var;
                                    function2E = function10;
                                    function29 = function12;
                                    z14 = z11;
                                    i34 = i34;
                                    function31 = function4;
                                    function32 = function7;
                                    function27 = function9;
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                                }
                                if ((i9 & 14) == 4) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                x1 x1Var4 = x1Var3;
                                z16 = z15 | ((57344 & i9) == 16384);
                                objO = composerD.O();
                                if (z16 || objO == Composer.INSTANCE.a()) {
                                    objO = e1Var.a(new e(str, null, 2, null));
                                    composerD.I(objO);
                                }
                                String text = ((TransformedText) objO).getText().getText();
                                y2 y2Var = y2.Filled;
                                pe.Attached attached = new pe.Attached(false, null, null, 7, null);
                                if (function29 == null) {
                                    composerD.v(-1353131191);
                                    composerD.t();
                                    bVar = null;
                                } else {
                                    composerD.v(-1353131190);
                                    s1.b bVarE = v.e(1110058497, true, new c(function29), composerD, 54);
                                    composerD.t();
                                    bVar = bVarE;
                                }
                                int i40 = i9 >> 9;
                                int i41 = i34 << 21;
                                boolean z17 = z10;
                                s1.b bVar2 = bVar;
                                composer2 = composerD;
                                p2.l(y2Var, text, function11, attached, bVar2, function31, function28, function30, function32, function25, function27, z17, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i40) | (3670016 & i40) | (29360128 & i41) | (234881024 & i41) | (i41 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i40 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                function18 = function29;
                                function13 = function31;
                                function14 = function28;
                                function19 = function30;
                                function15 = function32;
                                function16 = function25;
                                function20 = function27;
                                z13 = z14;
                                r2Var2 = r2Var3;
                                heVar2 = heVarG;
                                function17 = function2E;
                                x1Var2 = x1Var4;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                function13 = function4;
                                function14 = function5;
                                function15 = function7;
                                function16 = function8;
                                x1Var2 = x1Var;
                                heVar2 = heVar;
                                r2Var2 = r2Var;
                                function17 = function10;
                                function18 = function12;
                                z13 = z11;
                                function19 = function6;
                                function20 = function9;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.ie
                                    public final Object invoke(Object obj, Object obj2) {
                                        return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i9 |= 805306368;
                        i23 = i8 & 1024;
                        if (i23 != 0) {
                            i24 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.R(function6)) {
                                i25 = 4;
                            } else {
                                i25 = 2;
                            }
                            i24 = i7 | i25;
                        } else {
                            i24 = i7;
                        }
                        i26 = i8 & 2048;
                        if (i26 != 0) {
                            i24 |= 48;
                        } else if ((i7 & 48) != 0) {
                            if (composerD.R(function7)) {
                                i27 = 32;
                            } else {
                                i27 = 16;
                            }
                            i24 |= i27;
                        }
                        i28 = i24;
                        i29 = i8 & 4096;
                        if (i29 != 0) {
                            i30 = i28 | 384;
                        } else if ((i7 & 384) == 0) {
                            if (composerD.R(function8)) {
                                i31 = 256;
                            } else {
                                i31 = 128;
                            }
                            i30 = i28 | i31;
                        } else {
                            i30 = i28;
                        }
                        i32 = i8 & 8192;
                        if (i32 != 0) {
                            i34 = i30 | 3072;
                        } else {
                            i33 = i30;
                            if ((i7 & 3072) == 0) {
                                i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                            } else {
                                i34 = i33;
                            }
                        }
                        if ((i7 & 24576) != 0) {
                            if ((i8 & 16384) == 0) {
                                i12 = 16384;
                            }
                            i34 |= i12;
                        }
                        if ((i7 & 196608) != 0) {
                            if ((i8 & 32768) == 0) {
                                i39 = 65536;
                            } else {
                                i39 = 65536;
                            }
                            i34 |= i39;
                        }
                        if ((i7 & 1572864) != 0) {
                            if ((i8 & 65536) == 0) {
                                i38 = 524288;
                            } else {
                                i38 = 524288;
                            }
                            i34 |= i38;
                        }
                        i35 = i8 & 131072;
                        if (i35 != 0) {
                            i34 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (composerD.R(function10)) {
                                i36 = 8388608;
                            } else {
                                i36 = 4194304;
                            }
                            i34 |= i36;
                        }
                        if ((i8 & 262144) != 0) {
                            i34 |= 100663296;
                        } else if ((i7 & 100663296) == 0) {
                            if (composerD.changed(this)) {
                                i37 = 67108864;
                            } else {
                                i37 = 33554432;
                            }
                            i34 |= i37;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        if (composerD.g(z12, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z11 = false;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                }
                                if (i19 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i21 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i23 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i26 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i29 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i32 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    x1VarQ = f13800a.q(composerD, 6);
                                    i34 &= -57345;
                                } else {
                                    x1VarQ = x1Var;
                                }
                                if ((i8 & 32768) != 0) {
                                    heVarG = g(composerD, (i34 >> 24) & 14);
                                    i34 &= -458753;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 65536) != 0) {
                                    if (function12 == null) {
                                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i34 &= -3670017;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i35 != 0) {
                                    function27 = function26;
                                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                } else {
                                    function27 = function26;
                                    function2E = function10;
                                }
                                x1Var3 = x1VarQ;
                                function28 = function22;
                                function29 = function12;
                                function30 = function23;
                                function31 = function21;
                                z14 = z11;
                                function32 = function24;
                                r2Var3 = r2VarJ;
                            } else {
                                if (i15 != 0) {
                                    z11 = false;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                }
                                if (i19 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i21 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i23 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i26 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i29 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i32 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    x1VarQ = f13800a.q(composerD, 6);
                                    i34 &= -57345;
                                } else {
                                    x1VarQ = x1Var;
                                }
                                if ((i8 & 32768) != 0) {
                                    heVarG = g(composerD, (i34 >> 24) & 14);
                                    i34 &= -458753;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 65536) != 0) {
                                    if (function12 == null) {
                                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i34 &= -3670017;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i35 != 0) {
                                    function27 = function26;
                                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                } else {
                                    function27 = function26;
                                    function2E = function10;
                                }
                                x1Var3 = x1VarQ;
                                function28 = function22;
                                function29 = function12;
                                function30 = function23;
                                function31 = function21;
                                z14 = z11;
                                function32 = function24;
                                r2Var3 = r2VarJ;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                            }
                            if ((i9 & 14) == 4) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            x1 x1Var5 = x1Var3;
                            z16 = z15 | ((57344 & i9) == 16384);
                            objO = composerD.O();
                            if (z16) {
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            } else {
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            }
                            String text2 = ((TransformedText) objO).getText().getText();
                            y2 y2Var2 = y2.Filled;
                            pe.Attached attached2 = new pe.Attached(false, null, null, 7, null);
                            if (function29 == null) {
                                composerD.v(-1353131191);
                                composerD.t();
                                bVar = null;
                            } else {
                                composerD.v(-1353131190);
                                s1.b bVarE2 = v.e(1110058497, true, new c(function29), composerD, 54);
                                composerD.t();
                                bVar = bVarE2;
                            }
                            int i42 = i9 >> 9;
                            int i43 = i34 << 21;
                            boolean z18 = z10;
                            s1.b bVar3 = bVar;
                            composer2 = composerD;
                            p2.l(y2Var2, text2, function11, attached2, bVar3, function31, function28, function30, function32, function25, function27, z18, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i42) | (3670016 & i42) | (29360128 & i43) | (234881024 & i43) | (i43 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i42 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            function18 = function29;
                            function13 = function31;
                            function14 = function28;
                            function19 = function30;
                            function15 = function32;
                            function16 = function25;
                            function20 = function27;
                            z13 = z14;
                            r2Var2 = r2Var3;
                            heVar2 = heVarG;
                            function17 = function2E;
                            x1Var2 = x1Var5;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function13 = function4;
                            function14 = function5;
                            function15 = function7;
                            function16 = function8;
                            x1Var2 = x1Var;
                            heVar2 = heVar;
                            r2Var2 = r2Var;
                            function17 = function10;
                            function18 = function12;
                            z13 = z11;
                            function19 = function6;
                            function20 = function9;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ie
                                public final Object invoke(Object obj, Object obj2) {
                                    return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 196608;
                    kVar2 = kVar;
                    i15 = i8 & 64;
                    if (i15 != 0) {
                        i9 |= 1572864;
                        z11 = z8;
                    } else {
                        z11 = z8;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.w(z11)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i9 |= i16;
                        }
                    }
                    i17 = i8 & 128;
                    if (i17 != 0) {
                        i9 |= 12582912;
                        function12 = function3;
                    } else {
                        function12 = function3;
                        if ((i6 & 12582912) == 0) {
                            if (composerD.R(function12)) {
                                i18 = 8388608;
                            } else {
                                i18 = 4194304;
                            }
                            i9 |= i18;
                        }
                    }
                    i19 = i8 & 256;
                    if (i19 != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.R(function4)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i9 |= i20;
                    }
                    i21 = i8 & 512;
                    if (i21 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function5)) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i9 |= i22;
                        }
                        i23 = i8 & 1024;
                        if (i23 != 0) {
                            i24 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.R(function6)) {
                                i25 = 4;
                            } else {
                                i25 = 2;
                            }
                            i24 = i7 | i25;
                        } else {
                            i24 = i7;
                        }
                        i26 = i8 & 2048;
                        if (i26 != 0) {
                            i24 |= 48;
                        } else if ((i7 & 48) != 0) {
                            if (composerD.R(function7)) {
                                i27 = 32;
                            } else {
                                i27 = 16;
                            }
                            i24 |= i27;
                        }
                        i28 = i24;
                        i29 = i8 & 4096;
                        if (i29 != 0) {
                            i30 = i28 | 384;
                        } else if ((i7 & 384) == 0) {
                            if (composerD.R(function8)) {
                                i31 = 256;
                            } else {
                                i31 = 128;
                            }
                            i30 = i28 | i31;
                        } else {
                            i30 = i28;
                        }
                        i32 = i8 & 8192;
                        if (i32 != 0) {
                            i34 = i30 | 3072;
                        } else {
                            i33 = i30;
                            if ((i7 & 3072) == 0) {
                                i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                            } else {
                                i34 = i33;
                            }
                        }
                        if ((i7 & 24576) != 0) {
                            if ((i8 & 16384) == 0) {
                                i12 = 16384;
                            }
                            i34 |= i12;
                        }
                        if ((i7 & 196608) != 0) {
                            if ((i8 & 32768) == 0) {
                                i39 = 65536;
                            } else {
                                i39 = 65536;
                            }
                            i34 |= i39;
                        }
                        if ((i7 & 1572864) != 0) {
                            if ((i8 & 65536) == 0) {
                                i38 = 524288;
                            } else {
                                i38 = 524288;
                            }
                            i34 |= i38;
                        }
                        i35 = i8 & 131072;
                        if (i35 != 0) {
                            i34 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (composerD.R(function10)) {
                                i36 = 8388608;
                            } else {
                                i36 = 4194304;
                            }
                            i34 |= i36;
                        }
                        if ((i8 & 262144) != 0) {
                            i34 |= 100663296;
                        } else if ((i7 & 100663296) == 0) {
                            if (composerD.changed(this)) {
                                i37 = 67108864;
                            } else {
                                i37 = 33554432;
                            }
                            i34 |= i37;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        if (composerD.g(z12, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z11 = false;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                }
                                if (i19 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i21 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i23 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i26 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i29 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i32 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    x1VarQ = f13800a.q(composerD, 6);
                                    i34 &= -57345;
                                } else {
                                    x1VarQ = x1Var;
                                }
                                if ((i8 & 32768) != 0) {
                                    heVarG = g(composerD, (i34 >> 24) & 14);
                                    i34 &= -458753;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 65536) != 0) {
                                    if (function12 == null) {
                                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i34 &= -3670017;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i35 != 0) {
                                    function27 = function26;
                                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                } else {
                                    function27 = function26;
                                    function2E = function10;
                                }
                                x1Var3 = x1VarQ;
                                function28 = function22;
                                function29 = function12;
                                function30 = function23;
                                function31 = function21;
                                z14 = z11;
                                function32 = function24;
                                r2Var3 = r2VarJ;
                            } else {
                                if (i15 != 0) {
                                    z11 = false;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                }
                                if (i19 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i21 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i23 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i26 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i29 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i32 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    x1VarQ = f13800a.q(composerD, 6);
                                    i34 &= -57345;
                                } else {
                                    x1VarQ = x1Var;
                                }
                                if ((i8 & 32768) != 0) {
                                    heVarG = g(composerD, (i34 >> 24) & 14);
                                    i34 &= -458753;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 65536) != 0) {
                                    if (function12 == null) {
                                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i34 &= -3670017;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i35 != 0) {
                                    function27 = function26;
                                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                } else {
                                    function27 = function26;
                                    function2E = function10;
                                }
                                x1Var3 = x1VarQ;
                                function28 = function22;
                                function29 = function12;
                                function30 = function23;
                                function31 = function21;
                                z14 = z11;
                                function32 = function24;
                                r2Var3 = r2VarJ;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                            }
                            if ((i9 & 14) == 4) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            x1 x1Var6 = x1Var3;
                            z16 = z15 | ((57344 & i9) == 16384);
                            objO = composerD.O();
                            if (z16) {
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            } else {
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            }
                            String text3 = ((TransformedText) objO).getText().getText();
                            y2 y2Var3 = y2.Filled;
                            pe.Attached attached3 = new pe.Attached(false, null, null, 7, null);
                            if (function29 == null) {
                                composerD.v(-1353131191);
                                composerD.t();
                                bVar = null;
                            } else {
                                composerD.v(-1353131190);
                                s1.b bVarE3 = v.e(1110058497, true, new c(function29), composerD, 54);
                                composerD.t();
                                bVar = bVarE3;
                            }
                            int i44 = i9 >> 9;
                            int i45 = i34 << 21;
                            boolean z19 = z10;
                            s1.b bVar4 = bVar;
                            composer2 = composerD;
                            p2.l(y2Var3, text3, function11, attached3, bVar4, function31, function28, function30, function32, function25, function27, z19, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i44) | (3670016 & i44) | (29360128 & i45) | (234881024 & i45) | (i45 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i44 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            function18 = function29;
                            function13 = function31;
                            function14 = function28;
                            function19 = function30;
                            function15 = function32;
                            function16 = function25;
                            function20 = function27;
                            z13 = z14;
                            r2Var2 = r2Var3;
                            heVar2 = heVarG;
                            function17 = function2E;
                            x1Var2 = x1Var6;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function13 = function4;
                            function14 = function5;
                            function15 = function7;
                            function16 = function8;
                            x1Var2 = x1Var;
                            heVar2 = heVar;
                            r2Var2 = r2Var;
                            function17 = function10;
                            function18 = function12;
                            z13 = z11;
                            function19 = function6;
                            function20 = function9;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ie
                                public final Object invoke(Object obj, Object obj2) {
                                    return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function6)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i7 | i25;
                    } else {
                        i24 = i7;
                    }
                    i26 = i8 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (composerD.R(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & 4096;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        if (composerD.R(function8)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i30 = i28 | i31;
                    } else {
                        i30 = i28;
                    }
                    i32 = i8 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i7 & 3072) == 0) {
                            i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i34 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i39 = 65536;
                        } else {
                            i39 = 65536;
                        }
                        i34 |= i39;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 65536) == 0) {
                            i38 = 524288;
                        } else {
                            i38 = 524288;
                        }
                        i34 |= i38;
                    }
                    i35 = i8 & 131072;
                    if (i35 != 0) {
                        i34 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.R(function10)) {
                            i36 = 8388608;
                        } else {
                            i36 = 4194304;
                        }
                        i34 |= i36;
                    }
                    if ((i8 & 262144) != 0) {
                        i34 |= 100663296;
                    } else if ((i7 & 100663296) == 0) {
                        if (composerD.changed(this)) {
                            i37 = 67108864;
                        } else {
                            i37 = 33554432;
                        }
                        i34 |= i37;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (composerD.g(z12, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        x1 x1Var7 = x1Var3;
                        z16 = z15 | ((57344 & i9) == 16384);
                        objO = composerD.O();
                        if (z16) {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text4 = ((TransformedText) objO).getText().getText();
                        y2 y2Var4 = y2.Filled;
                        pe.Attached attached4 = new pe.Attached(false, null, null, 7, null);
                        if (function29 == null) {
                            composerD.v(-1353131191);
                            composerD.t();
                            bVar = null;
                        } else {
                            composerD.v(-1353131190);
                            s1.b bVarE4 = v.e(1110058497, true, new c(function29), composerD, 54);
                            composerD.t();
                            bVar = bVarE4;
                        }
                        int i46 = i9 >> 9;
                        int i47 = i34 << 21;
                        boolean z110 = z10;
                        s1.b bVar5 = bVar;
                        composer2 = composerD;
                        p2.l(y2Var4, text4, function11, attached4, bVar5, function31, function28, function30, function32, function25, function27, z110, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i46) | (3670016 & i46) | (29360128 & i47) | (234881024 & i47) | (i47 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i46 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function18 = function29;
                        function13 = function31;
                        function14 = function28;
                        function19 = function30;
                        function15 = function32;
                        function16 = function25;
                        function20 = function27;
                        z13 = z14;
                        r2Var2 = r2Var3;
                        heVar2 = heVarG;
                        function17 = function2E;
                        x1Var2 = x1Var7;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        x1Var2 = x1Var;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function12;
                        z13 = z11;
                        function19 = function6;
                        function20 = function9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ie
                            public final Object invoke(Object obj, Object obj2) {
                                return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 3072;
                z10 = z7;
                i12 = 8192;
                if ((i8 & 16) != 0) {
                    i9 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (composerD.changed(e1Var)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i9 |= i13;
                }
                if ((i8 & 32) != 0) {
                    if ((196608 & i6) == 0) {
                        kVar2 = kVar;
                        if (composerD.changed(kVar2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i9 |= i14;
                    }
                    i15 = i8 & 64;
                    if (i15 != 0) {
                        i9 |= 1572864;
                        z11 = z8;
                    } else {
                        z11 = z8;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.w(z11)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i9 |= i16;
                        }
                    }
                    i17 = i8 & 128;
                    if (i17 != 0) {
                        i9 |= 12582912;
                        function12 = function3;
                    } else {
                        function12 = function3;
                        if ((i6 & 12582912) == 0) {
                            if (composerD.R(function12)) {
                                i18 = 8388608;
                            } else {
                                i18 = 4194304;
                            }
                            i9 |= i18;
                        }
                    }
                    i19 = i8 & 256;
                    if (i19 != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.R(function4)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i9 |= i20;
                    }
                    i21 = i8 & 512;
                    if (i21 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function5)) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i9 |= i22;
                        }
                        i23 = i8 & 1024;
                        if (i23 != 0) {
                            i24 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.R(function6)) {
                                i25 = 4;
                            } else {
                                i25 = 2;
                            }
                            i24 = i7 | i25;
                        } else {
                            i24 = i7;
                        }
                        i26 = i8 & 2048;
                        if (i26 != 0) {
                            i24 |= 48;
                        } else if ((i7 & 48) != 0) {
                            if (composerD.R(function7)) {
                                i27 = 32;
                            } else {
                                i27 = 16;
                            }
                            i24 |= i27;
                        }
                        i28 = i24;
                        i29 = i8 & 4096;
                        if (i29 != 0) {
                            i30 = i28 | 384;
                        } else if ((i7 & 384) == 0) {
                            if (composerD.R(function8)) {
                                i31 = 256;
                            } else {
                                i31 = 128;
                            }
                            i30 = i28 | i31;
                        } else {
                            i30 = i28;
                        }
                        i32 = i8 & 8192;
                        if (i32 != 0) {
                            i34 = i30 | 3072;
                        } else {
                            i33 = i30;
                            if ((i7 & 3072) == 0) {
                                i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                            } else {
                                i34 = i33;
                            }
                        }
                        if ((i7 & 24576) != 0) {
                            if ((i8 & 16384) == 0) {
                                i12 = 16384;
                            }
                            i34 |= i12;
                        }
                        if ((i7 & 196608) != 0) {
                            if ((i8 & 32768) == 0) {
                                i39 = 65536;
                            } else {
                                i39 = 65536;
                            }
                            i34 |= i39;
                        }
                        if ((i7 & 1572864) != 0) {
                            if ((i8 & 65536) == 0) {
                                i38 = 524288;
                            } else {
                                i38 = 524288;
                            }
                            i34 |= i38;
                        }
                        i35 = i8 & 131072;
                        if (i35 != 0) {
                            i34 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (composerD.R(function10)) {
                                i36 = 8388608;
                            } else {
                                i36 = 4194304;
                            }
                            i34 |= i36;
                        }
                        if ((i8 & 262144) != 0) {
                            i34 |= 100663296;
                        } else if ((i7 & 100663296) == 0) {
                            if (composerD.changed(this)) {
                                i37 = 67108864;
                            } else {
                                i37 = 33554432;
                            }
                            i34 |= i37;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        if (composerD.g(z12, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z11 = false;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                }
                                if (i19 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i21 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i23 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i26 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i29 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i32 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    x1VarQ = f13800a.q(composerD, 6);
                                    i34 &= -57345;
                                } else {
                                    x1VarQ = x1Var;
                                }
                                if ((i8 & 32768) != 0) {
                                    heVarG = g(composerD, (i34 >> 24) & 14);
                                    i34 &= -458753;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 65536) != 0) {
                                    if (function12 == null) {
                                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i34 &= -3670017;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i35 != 0) {
                                    function27 = function26;
                                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                } else {
                                    function27 = function26;
                                    function2E = function10;
                                }
                                x1Var3 = x1VarQ;
                                function28 = function22;
                                function29 = function12;
                                function30 = function23;
                                function31 = function21;
                                z14 = z11;
                                function32 = function24;
                                r2Var3 = r2VarJ;
                            } else {
                                if (i15 != 0) {
                                    z11 = false;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                }
                                if (i19 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i21 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i23 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i26 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i29 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i32 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    x1VarQ = f13800a.q(composerD, 6);
                                    i34 &= -57345;
                                } else {
                                    x1VarQ = x1Var;
                                }
                                if ((i8 & 32768) != 0) {
                                    heVarG = g(composerD, (i34 >> 24) & 14);
                                    i34 &= -458753;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 65536) != 0) {
                                    if (function12 == null) {
                                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i34 &= -3670017;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i35 != 0) {
                                    function27 = function26;
                                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                } else {
                                    function27 = function26;
                                    function2E = function10;
                                }
                                x1Var3 = x1VarQ;
                                function28 = function22;
                                function29 = function12;
                                function30 = function23;
                                function31 = function21;
                                z14 = z11;
                                function32 = function24;
                                r2Var3 = r2VarJ;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                            }
                            if ((i9 & 14) == 4) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            x1 x1Var8 = x1Var3;
                            z16 = z15 | ((57344 & i9) == 16384);
                            objO = composerD.O();
                            if (z16) {
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            } else {
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            }
                            String text5 = ((TransformedText) objO).getText().getText();
                            y2 y2Var5 = y2.Filled;
                            pe.Attached attached5 = new pe.Attached(false, null, null, 7, null);
                            if (function29 == null) {
                                composerD.v(-1353131191);
                                composerD.t();
                                bVar = null;
                            } else {
                                composerD.v(-1353131190);
                                s1.b bVarE5 = v.e(1110058497, true, new c(function29), composerD, 54);
                                composerD.t();
                                bVar = bVarE5;
                            }
                            int i48 = i9 >> 9;
                            int i49 = i34 << 21;
                            boolean z111 = z10;
                            s1.b bVar6 = bVar;
                            composer2 = composerD;
                            p2.l(y2Var5, text5, function11, attached5, bVar6, function31, function28, function30, function32, function25, function27, z111, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i48) | (3670016 & i48) | (29360128 & i49) | (234881024 & i49) | (i49 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i48 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            function18 = function29;
                            function13 = function31;
                            function14 = function28;
                            function19 = function30;
                            function15 = function32;
                            function16 = function25;
                            function20 = function27;
                            z13 = z14;
                            r2Var2 = r2Var3;
                            heVar2 = heVarG;
                            function17 = function2E;
                            x1Var2 = x1Var8;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function13 = function4;
                            function14 = function5;
                            function15 = function7;
                            function16 = function8;
                            x1Var2 = x1Var;
                            heVar2 = heVar;
                            r2Var2 = r2Var;
                            function17 = function10;
                            function18 = function12;
                            z13 = z11;
                            function19 = function6;
                            function20 = function9;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ie
                                public final Object invoke(Object obj, Object obj2) {
                                    return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function6)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i7 | i25;
                    } else {
                        i24 = i7;
                    }
                    i26 = i8 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (composerD.R(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & 4096;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        if (composerD.R(function8)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i30 = i28 | i31;
                    } else {
                        i30 = i28;
                    }
                    i32 = i8 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i7 & 3072) == 0) {
                            i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i34 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i39 = 65536;
                        } else {
                            i39 = 65536;
                        }
                        i34 |= i39;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 65536) == 0) {
                            i38 = 524288;
                        } else {
                            i38 = 524288;
                        }
                        i34 |= i38;
                    }
                    i35 = i8 & 131072;
                    if (i35 != 0) {
                        i34 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.R(function10)) {
                            i36 = 8388608;
                        } else {
                            i36 = 4194304;
                        }
                        i34 |= i36;
                    }
                    if ((i8 & 262144) != 0) {
                        i34 |= 100663296;
                    } else if ((i7 & 100663296) == 0) {
                        if (composerD.changed(this)) {
                            i37 = 67108864;
                        } else {
                            i37 = 33554432;
                        }
                        i34 |= i37;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (composerD.g(z12, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        x1 x1Var9 = x1Var3;
                        z16 = z15 | ((57344 & i9) == 16384);
                        objO = composerD.O();
                        if (z16) {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text6 = ((TransformedText) objO).getText().getText();
                        y2 y2Var6 = y2.Filled;
                        pe.Attached attached6 = new pe.Attached(false, null, null, 7, null);
                        if (function29 == null) {
                            composerD.v(-1353131191);
                            composerD.t();
                            bVar = null;
                        } else {
                            composerD.v(-1353131190);
                            s1.b bVarE6 = v.e(1110058497, true, new c(function29), composerD, 54);
                            composerD.t();
                            bVar = bVarE6;
                        }
                        int i410 = i9 >> 9;
                        int i411 = i34 << 21;
                        boolean z112 = z10;
                        s1.b bVar7 = bVar;
                        composer2 = composerD;
                        p2.l(y2Var6, text6, function11, attached6, bVar7, function31, function28, function30, function32, function25, function27, z112, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i410) | (3670016 & i410) | (29360128 & i411) | (234881024 & i411) | (i411 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i410 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function18 = function29;
                        function13 = function31;
                        function14 = function28;
                        function19 = function30;
                        function15 = function32;
                        function16 = function25;
                        function20 = function27;
                        z13 = z14;
                        r2Var2 = r2Var3;
                        heVar2 = heVarG;
                        function17 = function2E;
                        x1Var2 = x1Var9;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        x1Var2 = x1Var;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function12;
                        z13 = z11;
                        function19 = function6;
                        function20 = function9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ie
                            public final Object invoke(Object obj, Object obj2) {
                                return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 196608;
                kVar2 = kVar;
                i15 = i8 & 64;
                if (i15 != 0) {
                    i9 |= 1572864;
                    z11 = z8;
                } else {
                    z11 = z8;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.w(z11)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i9 |= i16;
                    }
                }
                i17 = i8 & 128;
                if (i17 != 0) {
                    i9 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i6 & 12582912) == 0) {
                        if (composerD.R(function12)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i9 |= i18;
                    }
                }
                i19 = i8 & 256;
                if (i19 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function4)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function5)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i9 |= i22;
                    }
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function6)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i7 | i25;
                    } else {
                        i24 = i7;
                    }
                    i26 = i8 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (composerD.R(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & 4096;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        if (composerD.R(function8)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i30 = i28 | i31;
                    } else {
                        i30 = i28;
                    }
                    i32 = i8 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i7 & 3072) == 0) {
                            i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i34 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i39 = 65536;
                        } else {
                            i39 = 65536;
                        }
                        i34 |= i39;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 65536) == 0) {
                            i38 = 524288;
                        } else {
                            i38 = 524288;
                        }
                        i34 |= i38;
                    }
                    i35 = i8 & 131072;
                    if (i35 != 0) {
                        i34 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.R(function10)) {
                            i36 = 8388608;
                        } else {
                            i36 = 4194304;
                        }
                        i34 |= i36;
                    }
                    if ((i8 & 262144) != 0) {
                        i34 |= 100663296;
                    } else if ((i7 & 100663296) == 0) {
                        if (composerD.changed(this)) {
                            i37 = 67108864;
                        } else {
                            i37 = 33554432;
                        }
                        i34 |= i37;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (composerD.g(z12, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        x1 x1Var10 = x1Var3;
                        z16 = z15 | ((57344 & i9) == 16384);
                        objO = composerD.O();
                        if (z16) {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text7 = ((TransformedText) objO).getText().getText();
                        y2 y2Var7 = y2.Filled;
                        pe.Attached attached7 = new pe.Attached(false, null, null, 7, null);
                        if (function29 == null) {
                            composerD.v(-1353131191);
                            composerD.t();
                            bVar = null;
                        } else {
                            composerD.v(-1353131190);
                            s1.b bVarE7 = v.e(1110058497, true, new c(function29), composerD, 54);
                            composerD.t();
                            bVar = bVarE7;
                        }
                        int i412 = i9 >> 9;
                        int i413 = i34 << 21;
                        boolean z113 = z10;
                        s1.b bVar8 = bVar;
                        composer2 = composerD;
                        p2.l(y2Var7, text7, function11, attached7, bVar8, function31, function28, function30, function32, function25, function27, z113, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i412) | (3670016 & i412) | (29360128 & i413) | (234881024 & i413) | (i413 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i412 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function18 = function29;
                        function13 = function31;
                        function14 = function28;
                        function19 = function30;
                        function15 = function32;
                        function16 = function25;
                        function20 = function27;
                        z13 = z14;
                        r2Var2 = r2Var3;
                        heVar2 = heVarG;
                        function17 = function2E;
                        x1Var2 = x1Var10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        x1Var2 = x1Var;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function12;
                        z13 = z11;
                        function19 = function6;
                        function20 = function9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ie
                            public final Object invoke(Object obj, Object obj2) {
                                return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function6)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i7 | i25;
                } else {
                    i24 = i7;
                }
                i26 = i8 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (composerD.R(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & 4096;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    if (composerD.R(function8)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i30 = i28 | i31;
                } else {
                    i30 = i28;
                }
                i32 = i8 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i7 & 3072) == 0) {
                        i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i34 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i39 = 65536;
                    } else {
                        i39 = 65536;
                    }
                    i34 |= i39;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 65536) == 0) {
                        i38 = 524288;
                    } else {
                        i38 = 524288;
                    }
                    i34 |= i38;
                }
                i35 = i8 & 131072;
                if (i35 != 0) {
                    i34 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.R(function10)) {
                        i36 = 8388608;
                    } else {
                        i36 = 4194304;
                    }
                    i34 |= i36;
                }
                if ((i8 & 262144) != 0) {
                    i34 |= 100663296;
                } else if ((i7 & 100663296) == 0) {
                    if (composerD.changed(this)) {
                        i37 = 67108864;
                    } else {
                        i37 = 33554432;
                    }
                    i34 |= i37;
                }
                if ((i9 & 306783379) == 306783378) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (composerD.g(z12, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    x1 x1Var11 = x1Var3;
                    z16 = z15 | ((57344 & i9) == 16384);
                    objO = composerD.O();
                    if (z16) {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text8 = ((TransformedText) objO).getText().getText();
                    y2 y2Var8 = y2.Filled;
                    pe.Attached attached8 = new pe.Attached(false, null, null, 7, null);
                    if (function29 == null) {
                        composerD.v(-1353131191);
                        composerD.t();
                        bVar = null;
                    } else {
                        composerD.v(-1353131190);
                        s1.b bVarE8 = v.e(1110058497, true, new c(function29), composerD, 54);
                        composerD.t();
                        bVar = bVarE8;
                    }
                    int i414 = i9 >> 9;
                    int i415 = i34 << 21;
                    boolean z114 = z10;
                    s1.b bVar9 = bVar;
                    composer2 = composerD;
                    p2.l(y2Var8, text8, function11, attached8, bVar9, function31, function28, function30, function32, function25, function27, z114, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i414) | (3670016 & i414) | (29360128 & i415) | (234881024 & i415) | (i415 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i414 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function18 = function29;
                    function13 = function31;
                    function14 = function28;
                    function19 = function30;
                    function15 = function32;
                    function16 = function25;
                    function20 = function27;
                    z13 = z14;
                    r2Var2 = r2Var3;
                    heVar2 = heVarG;
                    function17 = function2E;
                    x1Var2 = x1Var11;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    x1Var2 = x1Var;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function12;
                    z13 = z11;
                    function19 = function6;
                    function20 = function9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ie
                        public final Object invoke(Object obj, Object obj2) {
                            return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 384;
            z9 = z6;
            if ((i8 & 8) != 0) {
                if ((i6 & 3072) == 0) {
                    z10 = z7;
                    if (composerD.w(z10)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i9 |= i11;
                }
                i12 = 8192;
                if ((i8 & 16) != 0) {
                    i9 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (composerD.changed(e1Var)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i9 |= i13;
                }
                if ((i8 & 32) != 0) {
                    if ((196608 & i6) == 0) {
                        kVar2 = kVar;
                        if (composerD.changed(kVar2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i9 |= i14;
                    }
                    i15 = i8 & 64;
                    if (i15 != 0) {
                        i9 |= 1572864;
                        z11 = z8;
                    } else {
                        z11 = z8;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.w(z11)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i9 |= i16;
                        }
                    }
                    i17 = i8 & 128;
                    if (i17 != 0) {
                        i9 |= 12582912;
                        function12 = function3;
                    } else {
                        function12 = function3;
                        if ((i6 & 12582912) == 0) {
                            if (composerD.R(function12)) {
                                i18 = 8388608;
                            } else {
                                i18 = 4194304;
                            }
                            i9 |= i18;
                        }
                    }
                    i19 = i8 & 256;
                    if (i19 != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.R(function4)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i9 |= i20;
                    }
                    i21 = i8 & 512;
                    if (i21 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function5)) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i9 |= i22;
                        }
                        i23 = i8 & 1024;
                        if (i23 != 0) {
                            i24 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.R(function6)) {
                                i25 = 4;
                            } else {
                                i25 = 2;
                            }
                            i24 = i7 | i25;
                        } else {
                            i24 = i7;
                        }
                        i26 = i8 & 2048;
                        if (i26 != 0) {
                            i24 |= 48;
                        } else if ((i7 & 48) != 0) {
                            if (composerD.R(function7)) {
                                i27 = 32;
                            } else {
                                i27 = 16;
                            }
                            i24 |= i27;
                        }
                        i28 = i24;
                        i29 = i8 & 4096;
                        if (i29 != 0) {
                            i30 = i28 | 384;
                        } else if ((i7 & 384) == 0) {
                            if (composerD.R(function8)) {
                                i31 = 256;
                            } else {
                                i31 = 128;
                            }
                            i30 = i28 | i31;
                        } else {
                            i30 = i28;
                        }
                        i32 = i8 & 8192;
                        if (i32 != 0) {
                            i34 = i30 | 3072;
                        } else {
                            i33 = i30;
                            if ((i7 & 3072) == 0) {
                                i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                            } else {
                                i34 = i33;
                            }
                        }
                        if ((i7 & 24576) != 0) {
                            if ((i8 & 16384) == 0) {
                                i12 = 16384;
                            }
                            i34 |= i12;
                        }
                        if ((i7 & 196608) != 0) {
                            if ((i8 & 32768) == 0) {
                                i39 = 65536;
                            } else {
                                i39 = 65536;
                            }
                            i34 |= i39;
                        }
                        if ((i7 & 1572864) != 0) {
                            if ((i8 & 65536) == 0) {
                                i38 = 524288;
                            } else {
                                i38 = 524288;
                            }
                            i34 |= i38;
                        }
                        i35 = i8 & 131072;
                        if (i35 != 0) {
                            i34 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (composerD.R(function10)) {
                                i36 = 8388608;
                            } else {
                                i36 = 4194304;
                            }
                            i34 |= i36;
                        }
                        if ((i8 & 262144) != 0) {
                            i34 |= 100663296;
                        } else if ((i7 & 100663296) == 0) {
                            if (composerD.changed(this)) {
                                i37 = 67108864;
                            } else {
                                i37 = 33554432;
                            }
                            i34 |= i37;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        if (composerD.g(z12, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z11 = false;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                }
                                if (i19 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i21 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i23 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i26 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i29 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i32 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    x1VarQ = f13800a.q(composerD, 6);
                                    i34 &= -57345;
                                } else {
                                    x1VarQ = x1Var;
                                }
                                if ((i8 & 32768) != 0) {
                                    heVarG = g(composerD, (i34 >> 24) & 14);
                                    i34 &= -458753;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 65536) != 0) {
                                    if (function12 == null) {
                                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i34 &= -3670017;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i35 != 0) {
                                    function27 = function26;
                                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                } else {
                                    function27 = function26;
                                    function2E = function10;
                                }
                                x1Var3 = x1VarQ;
                                function28 = function22;
                                function29 = function12;
                                function30 = function23;
                                function31 = function21;
                                z14 = z11;
                                function32 = function24;
                                r2Var3 = r2VarJ;
                            } else {
                                if (i15 != 0) {
                                    z11 = false;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                }
                                if (i19 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i21 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i23 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i26 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i29 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i32 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    x1VarQ = f13800a.q(composerD, 6);
                                    i34 &= -57345;
                                } else {
                                    x1VarQ = x1Var;
                                }
                                if ((i8 & 32768) != 0) {
                                    heVarG = g(composerD, (i34 >> 24) & 14);
                                    i34 &= -458753;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 65536) != 0) {
                                    if (function12 == null) {
                                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i34 &= -3670017;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i35 != 0) {
                                    function27 = function26;
                                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                } else {
                                    function27 = function26;
                                    function2E = function10;
                                }
                                x1Var3 = x1VarQ;
                                function28 = function22;
                                function29 = function12;
                                function30 = function23;
                                function31 = function21;
                                z14 = z11;
                                function32 = function24;
                                r2Var3 = r2VarJ;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                            }
                            if ((i9 & 14) == 4) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            x1 x1Var12 = x1Var3;
                            z16 = z15 | ((57344 & i9) == 16384);
                            objO = composerD.O();
                            if (z16) {
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            } else {
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            }
                            String text9 = ((TransformedText) objO).getText().getText();
                            y2 y2Var9 = y2.Filled;
                            pe.Attached attached9 = new pe.Attached(false, null, null, 7, null);
                            if (function29 == null) {
                                composerD.v(-1353131191);
                                composerD.t();
                                bVar = null;
                            } else {
                                composerD.v(-1353131190);
                                s1.b bVarE9 = v.e(1110058497, true, new c(function29), composerD, 54);
                                composerD.t();
                                bVar = bVarE9;
                            }
                            int i416 = i9 >> 9;
                            int i417 = i34 << 21;
                            boolean z115 = z10;
                            s1.b bVar10 = bVar;
                            composer2 = composerD;
                            p2.l(y2Var9, text9, function11, attached9, bVar10, function31, function28, function30, function32, function25, function27, z115, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i416) | (3670016 & i416) | (29360128 & i417) | (234881024 & i417) | (i417 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i416 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            function18 = function29;
                            function13 = function31;
                            function14 = function28;
                            function19 = function30;
                            function15 = function32;
                            function16 = function25;
                            function20 = function27;
                            z13 = z14;
                            r2Var2 = r2Var3;
                            heVar2 = heVarG;
                            function17 = function2E;
                            x1Var2 = x1Var12;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function13 = function4;
                            function14 = function5;
                            function15 = function7;
                            function16 = function8;
                            x1Var2 = x1Var;
                            heVar2 = heVar;
                            r2Var2 = r2Var;
                            function17 = function10;
                            function18 = function12;
                            z13 = z11;
                            function19 = function6;
                            function20 = function9;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ie
                                public final Object invoke(Object obj, Object obj2) {
                                    return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function6)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i7 | i25;
                    } else {
                        i24 = i7;
                    }
                    i26 = i8 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (composerD.R(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & 4096;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        if (composerD.R(function8)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i30 = i28 | i31;
                    } else {
                        i30 = i28;
                    }
                    i32 = i8 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i7 & 3072) == 0) {
                            i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i34 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i39 = 65536;
                        } else {
                            i39 = 65536;
                        }
                        i34 |= i39;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 65536) == 0) {
                            i38 = 524288;
                        } else {
                            i38 = 524288;
                        }
                        i34 |= i38;
                    }
                    i35 = i8 & 131072;
                    if (i35 != 0) {
                        i34 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.R(function10)) {
                            i36 = 8388608;
                        } else {
                            i36 = 4194304;
                        }
                        i34 |= i36;
                    }
                    if ((i8 & 262144) != 0) {
                        i34 |= 100663296;
                    } else if ((i7 & 100663296) == 0) {
                        if (composerD.changed(this)) {
                            i37 = 67108864;
                        } else {
                            i37 = 33554432;
                        }
                        i34 |= i37;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (composerD.g(z12, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        x1 x1Var13 = x1Var3;
                        z16 = z15 | ((57344 & i9) == 16384);
                        objO = composerD.O();
                        if (z16) {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text10 = ((TransformedText) objO).getText().getText();
                        y2 y2Var10 = y2.Filled;
                        pe.Attached attached10 = new pe.Attached(false, null, null, 7, null);
                        if (function29 == null) {
                            composerD.v(-1353131191);
                            composerD.t();
                            bVar = null;
                        } else {
                            composerD.v(-1353131190);
                            s1.b bVarE10 = v.e(1110058497, true, new c(function29), composerD, 54);
                            composerD.t();
                            bVar = bVarE10;
                        }
                        int i418 = i9 >> 9;
                        int i419 = i34 << 21;
                        boolean z116 = z10;
                        s1.b bVar11 = bVar;
                        composer2 = composerD;
                        p2.l(y2Var10, text10, function11, attached10, bVar11, function31, function28, function30, function32, function25, function27, z116, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i418) | (3670016 & i418) | (29360128 & i419) | (234881024 & i419) | (i419 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i418 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function18 = function29;
                        function13 = function31;
                        function14 = function28;
                        function19 = function30;
                        function15 = function32;
                        function16 = function25;
                        function20 = function27;
                        z13 = z14;
                        r2Var2 = r2Var3;
                        heVar2 = heVarG;
                        function17 = function2E;
                        x1Var2 = x1Var13;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        x1Var2 = x1Var;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function12;
                        z13 = z11;
                        function19 = function6;
                        function20 = function9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ie
                            public final Object invoke(Object obj, Object obj2) {
                                return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 196608;
                kVar2 = kVar;
                i15 = i8 & 64;
                if (i15 != 0) {
                    i9 |= 1572864;
                    z11 = z8;
                } else {
                    z11 = z8;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.w(z11)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i9 |= i16;
                    }
                }
                i17 = i8 & 128;
                if (i17 != 0) {
                    i9 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i6 & 12582912) == 0) {
                        if (composerD.R(function12)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i9 |= i18;
                    }
                }
                i19 = i8 & 256;
                if (i19 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function4)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function5)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i9 |= i22;
                    }
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function6)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i7 | i25;
                    } else {
                        i24 = i7;
                    }
                    i26 = i8 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (composerD.R(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & 4096;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        if (composerD.R(function8)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i30 = i28 | i31;
                    } else {
                        i30 = i28;
                    }
                    i32 = i8 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i7 & 3072) == 0) {
                            i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i34 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i39 = 65536;
                        } else {
                            i39 = 65536;
                        }
                        i34 |= i39;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 65536) == 0) {
                            i38 = 524288;
                        } else {
                            i38 = 524288;
                        }
                        i34 |= i38;
                    }
                    i35 = i8 & 131072;
                    if (i35 != 0) {
                        i34 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.R(function10)) {
                            i36 = 8388608;
                        } else {
                            i36 = 4194304;
                        }
                        i34 |= i36;
                    }
                    if ((i8 & 262144) != 0) {
                        i34 |= 100663296;
                    } else if ((i7 & 100663296) == 0) {
                        if (composerD.changed(this)) {
                            i37 = 67108864;
                        } else {
                            i37 = 33554432;
                        }
                        i34 |= i37;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (composerD.g(z12, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        x1 x1Var14 = x1Var3;
                        z16 = z15 | ((57344 & i9) == 16384);
                        objO = composerD.O();
                        if (z16) {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text11 = ((TransformedText) objO).getText().getText();
                        y2 y2Var11 = y2.Filled;
                        pe.Attached attached11 = new pe.Attached(false, null, null, 7, null);
                        if (function29 == null) {
                            composerD.v(-1353131191);
                            composerD.t();
                            bVar = null;
                        } else {
                            composerD.v(-1353131190);
                            s1.b bVarE11 = v.e(1110058497, true, new c(function29), composerD, 54);
                            composerD.t();
                            bVar = bVarE11;
                        }
                        int i4110 = i9 >> 9;
                        int i4111 = i34 << 21;
                        boolean z117 = z10;
                        s1.b bVar12 = bVar;
                        composer2 = composerD;
                        p2.l(y2Var11, text11, function11, attached11, bVar12, function31, function28, function30, function32, function25, function27, z117, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i4110) | (3670016 & i4110) | (29360128 & i4111) | (234881024 & i4111) | (i4111 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i4110 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function18 = function29;
                        function13 = function31;
                        function14 = function28;
                        function19 = function30;
                        function15 = function32;
                        function16 = function25;
                        function20 = function27;
                        z13 = z14;
                        r2Var2 = r2Var3;
                        heVar2 = heVarG;
                        function17 = function2E;
                        x1Var2 = x1Var14;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        x1Var2 = x1Var;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function12;
                        z13 = z11;
                        function19 = function6;
                        function20 = function9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ie
                            public final Object invoke(Object obj, Object obj2) {
                                return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function6)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i7 | i25;
                } else {
                    i24 = i7;
                }
                i26 = i8 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (composerD.R(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & 4096;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    if (composerD.R(function8)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i30 = i28 | i31;
                } else {
                    i30 = i28;
                }
                i32 = i8 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i7 & 3072) == 0) {
                        i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i34 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i39 = 65536;
                    } else {
                        i39 = 65536;
                    }
                    i34 |= i39;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 65536) == 0) {
                        i38 = 524288;
                    } else {
                        i38 = 524288;
                    }
                    i34 |= i38;
                }
                i35 = i8 & 131072;
                if (i35 != 0) {
                    i34 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.R(function10)) {
                        i36 = 8388608;
                    } else {
                        i36 = 4194304;
                    }
                    i34 |= i36;
                }
                if ((i8 & 262144) != 0) {
                    i34 |= 100663296;
                } else if ((i7 & 100663296) == 0) {
                    if (composerD.changed(this)) {
                        i37 = 67108864;
                    } else {
                        i37 = 33554432;
                    }
                    i34 |= i37;
                }
                if ((i9 & 306783379) == 306783378) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (composerD.g(z12, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    x1 x1Var15 = x1Var3;
                    z16 = z15 | ((57344 & i9) == 16384);
                    objO = composerD.O();
                    if (z16) {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text12 = ((TransformedText) objO).getText().getText();
                    y2 y2Var12 = y2.Filled;
                    pe.Attached attached12 = new pe.Attached(false, null, null, 7, null);
                    if (function29 == null) {
                        composerD.v(-1353131191);
                        composerD.t();
                        bVar = null;
                    } else {
                        composerD.v(-1353131190);
                        s1.b bVarE12 = v.e(1110058497, true, new c(function29), composerD, 54);
                        composerD.t();
                        bVar = bVarE12;
                    }
                    int i4112 = i9 >> 9;
                    int i4113 = i34 << 21;
                    boolean z118 = z10;
                    s1.b bVar13 = bVar;
                    composer2 = composerD;
                    p2.l(y2Var12, text12, function11, attached12, bVar13, function31, function28, function30, function32, function25, function27, z118, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i4112) | (3670016 & i4112) | (29360128 & i4113) | (234881024 & i4113) | (i4113 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i4112 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function18 = function29;
                    function13 = function31;
                    function14 = function28;
                    function19 = function30;
                    function15 = function32;
                    function16 = function25;
                    function20 = function27;
                    z13 = z14;
                    r2Var2 = r2Var3;
                    heVar2 = heVarG;
                    function17 = function2E;
                    x1Var2 = x1Var15;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    x1Var2 = x1Var;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function12;
                    z13 = z11;
                    function19 = function6;
                    function20 = function9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ie
                        public final Object invoke(Object obj, Object obj2) {
                            return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            z10 = z7;
            i12 = 8192;
            if ((i8 & 16) != 0) {
                i9 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (composerD.changed(e1Var)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i9 |= i13;
            }
            if ((i8 & 32) != 0) {
                if ((196608 & i6) == 0) {
                    kVar2 = kVar;
                    if (composerD.changed(kVar2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
                i15 = i8 & 64;
                if (i15 != 0) {
                    i9 |= 1572864;
                    z11 = z8;
                } else {
                    z11 = z8;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.w(z11)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i9 |= i16;
                    }
                }
                i17 = i8 & 128;
                if (i17 != 0) {
                    i9 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i6 & 12582912) == 0) {
                        if (composerD.R(function12)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i9 |= i18;
                    }
                }
                i19 = i8 & 256;
                if (i19 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function4)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function5)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i9 |= i22;
                    }
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function6)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i7 | i25;
                    } else {
                        i24 = i7;
                    }
                    i26 = i8 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (composerD.R(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & 4096;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        if (composerD.R(function8)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i30 = i28 | i31;
                    } else {
                        i30 = i28;
                    }
                    i32 = i8 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i7 & 3072) == 0) {
                            i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i34 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i39 = 65536;
                        } else {
                            i39 = 65536;
                        }
                        i34 |= i39;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 65536) == 0) {
                            i38 = 524288;
                        } else {
                            i38 = 524288;
                        }
                        i34 |= i38;
                    }
                    i35 = i8 & 131072;
                    if (i35 != 0) {
                        i34 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.R(function10)) {
                            i36 = 8388608;
                        } else {
                            i36 = 4194304;
                        }
                        i34 |= i36;
                    }
                    if ((i8 & 262144) != 0) {
                        i34 |= 100663296;
                    } else if ((i7 & 100663296) == 0) {
                        if (composerD.changed(this)) {
                            i37 = 67108864;
                        } else {
                            i37 = 33554432;
                        }
                        i34 |= i37;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (composerD.g(z12, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        x1 x1Var16 = x1Var3;
                        z16 = z15 | ((57344 & i9) == 16384);
                        objO = composerD.O();
                        if (z16) {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text13 = ((TransformedText) objO).getText().getText();
                        y2 y2Var13 = y2.Filled;
                        pe.Attached attached13 = new pe.Attached(false, null, null, 7, null);
                        if (function29 == null) {
                            composerD.v(-1353131191);
                            composerD.t();
                            bVar = null;
                        } else {
                            composerD.v(-1353131190);
                            s1.b bVarE13 = v.e(1110058497, true, new c(function29), composerD, 54);
                            composerD.t();
                            bVar = bVarE13;
                        }
                        int i4114 = i9 >> 9;
                        int i4115 = i34 << 21;
                        boolean z119 = z10;
                        s1.b bVar14 = bVar;
                        composer2 = composerD;
                        p2.l(y2Var13, text13, function11, attached13, bVar14, function31, function28, function30, function32, function25, function27, z119, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i4114) | (3670016 & i4114) | (29360128 & i4115) | (234881024 & i4115) | (i4115 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i4114 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function18 = function29;
                        function13 = function31;
                        function14 = function28;
                        function19 = function30;
                        function15 = function32;
                        function16 = function25;
                        function20 = function27;
                        z13 = z14;
                        r2Var2 = r2Var3;
                        heVar2 = heVarG;
                        function17 = function2E;
                        x1Var2 = x1Var16;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        x1Var2 = x1Var;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function12;
                        z13 = z11;
                        function19 = function6;
                        function20 = function9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ie
                            public final Object invoke(Object obj, Object obj2) {
                                return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function6)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i7 | i25;
                } else {
                    i24 = i7;
                }
                i26 = i8 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (composerD.R(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & 4096;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    if (composerD.R(function8)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i30 = i28 | i31;
                } else {
                    i30 = i28;
                }
                i32 = i8 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i7 & 3072) == 0) {
                        i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i34 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i39 = 65536;
                    } else {
                        i39 = 65536;
                    }
                    i34 |= i39;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 65536) == 0) {
                        i38 = 524288;
                    } else {
                        i38 = 524288;
                    }
                    i34 |= i38;
                }
                i35 = i8 & 131072;
                if (i35 != 0) {
                    i34 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.R(function10)) {
                        i36 = 8388608;
                    } else {
                        i36 = 4194304;
                    }
                    i34 |= i36;
                }
                if ((i8 & 262144) != 0) {
                    i34 |= 100663296;
                } else if ((i7 & 100663296) == 0) {
                    if (composerD.changed(this)) {
                        i37 = 67108864;
                    } else {
                        i37 = 33554432;
                    }
                    i34 |= i37;
                }
                if ((i9 & 306783379) == 306783378) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (composerD.g(z12, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    x1 x1Var17 = x1Var3;
                    z16 = z15 | ((57344 & i9) == 16384);
                    objO = composerD.O();
                    if (z16) {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text14 = ((TransformedText) objO).getText().getText();
                    y2 y2Var14 = y2.Filled;
                    pe.Attached attached14 = new pe.Attached(false, null, null, 7, null);
                    if (function29 == null) {
                        composerD.v(-1353131191);
                        composerD.t();
                        bVar = null;
                    } else {
                        composerD.v(-1353131190);
                        s1.b bVarE14 = v.e(1110058497, true, new c(function29), composerD, 54);
                        composerD.t();
                        bVar = bVarE14;
                    }
                    int i4116 = i9 >> 9;
                    int i4117 = i34 << 21;
                    boolean z1110 = z10;
                    s1.b bVar15 = bVar;
                    composer2 = composerD;
                    p2.l(y2Var14, text14, function11, attached14, bVar15, function31, function28, function30, function32, function25, function27, z1110, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i4116) | (3670016 & i4116) | (29360128 & i4117) | (234881024 & i4117) | (i4117 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i4116 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function18 = function29;
                    function13 = function31;
                    function14 = function28;
                    function19 = function30;
                    function15 = function32;
                    function16 = function25;
                    function20 = function27;
                    z13 = z14;
                    r2Var2 = r2Var3;
                    heVar2 = heVarG;
                    function17 = function2E;
                    x1Var2 = x1Var17;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    x1Var2 = x1Var;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function12;
                    z13 = z11;
                    function19 = function6;
                    function20 = function9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ie
                        public final Object invoke(Object obj, Object obj2) {
                            return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 196608;
            kVar2 = kVar;
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 1572864;
                z11 = z8;
            } else {
                z11 = z8;
                if ((i6 & 1572864) == 0) {
                    if (composerD.w(z11)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i9 |= i16;
                }
            }
            i17 = i8 & 128;
            if (i17 != 0) {
                i9 |= 12582912;
                function12 = function3;
            } else {
                function12 = function3;
                if ((i6 & 12582912) == 0) {
                    if (composerD.R(function12)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i9 |= i18;
                }
            }
            i19 = i8 & 256;
            if (i19 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function4)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i9 |= i20;
            }
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function5)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i9 |= i22;
                }
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function6)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i7 | i25;
                } else {
                    i24 = i7;
                }
                i26 = i8 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (composerD.R(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & 4096;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    if (composerD.R(function8)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i30 = i28 | i31;
                } else {
                    i30 = i28;
                }
                i32 = i8 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i7 & 3072) == 0) {
                        i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i34 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i39 = 65536;
                    } else {
                        i39 = 65536;
                    }
                    i34 |= i39;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 65536) == 0) {
                        i38 = 524288;
                    } else {
                        i38 = 524288;
                    }
                    i34 |= i38;
                }
                i35 = i8 & 131072;
                if (i35 != 0) {
                    i34 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.R(function10)) {
                        i36 = 8388608;
                    } else {
                        i36 = 4194304;
                    }
                    i34 |= i36;
                }
                if ((i8 & 262144) != 0) {
                    i34 |= 100663296;
                } else if ((i7 & 100663296) == 0) {
                    if (composerD.changed(this)) {
                        i37 = 67108864;
                    } else {
                        i37 = 33554432;
                    }
                    i34 |= i37;
                }
                if ((i9 & 306783379) == 306783378) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (composerD.g(z12, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    x1 x1Var18 = x1Var3;
                    z16 = z15 | ((57344 & i9) == 16384);
                    objO = composerD.O();
                    if (z16) {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text15 = ((TransformedText) objO).getText().getText();
                    y2 y2Var15 = y2.Filled;
                    pe.Attached attached15 = new pe.Attached(false, null, null, 7, null);
                    if (function29 == null) {
                        composerD.v(-1353131191);
                        composerD.t();
                        bVar = null;
                    } else {
                        composerD.v(-1353131190);
                        s1.b bVarE15 = v.e(1110058497, true, new c(function29), composerD, 54);
                        composerD.t();
                        bVar = bVarE15;
                    }
                    int i4118 = i9 >> 9;
                    int i4119 = i34 << 21;
                    boolean z1111 = z10;
                    s1.b bVar16 = bVar;
                    composer2 = composerD;
                    p2.l(y2Var15, text15, function11, attached15, bVar16, function31, function28, function30, function32, function25, function27, z1111, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i4118) | (3670016 & i4118) | (29360128 & i4119) | (234881024 & i4119) | (i4119 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i4118 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function18 = function29;
                    function13 = function31;
                    function14 = function28;
                    function19 = function30;
                    function15 = function32;
                    function16 = function25;
                    function20 = function27;
                    z13 = z14;
                    r2Var2 = r2Var3;
                    heVar2 = heVarG;
                    function17 = function2E;
                    x1Var2 = x1Var18;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    x1Var2 = x1Var;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function12;
                    z13 = z11;
                    function19 = function6;
                    function20 = function9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ie
                        public final Object invoke(Object obj, Object obj2) {
                            return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i23 = i8 & 1024;
            if (i23 != 0) {
                i24 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.R(function6)) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i7 | i25;
            } else {
                i24 = i7;
            }
            i26 = i8 & 2048;
            if (i26 != 0) {
                i24 |= 48;
            } else if ((i7 & 48) != 0) {
                if (composerD.R(function7)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i8 & 4096;
            if (i29 != 0) {
                i30 = i28 | 384;
            } else if ((i7 & 384) == 0) {
                if (composerD.R(function8)) {
                    i31 = 256;
                } else {
                    i31 = 128;
                }
                i30 = i28 | i31;
            } else {
                i30 = i28;
            }
            i32 = i8 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i7 & 3072) == 0) {
                    i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            if ((i7 & 24576) != 0) {
                if ((i8 & 16384) == 0) {
                    i12 = 16384;
                }
                i34 |= i12;
            }
            if ((i7 & 196608) != 0) {
                if ((i8 & 32768) == 0) {
                    i39 = 65536;
                } else {
                    i39 = 65536;
                }
                i34 |= i39;
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 65536) == 0) {
                    i38 = 524288;
                } else {
                    i38 = 524288;
                }
                i34 |= i38;
            }
            i35 = i8 & 131072;
            if (i35 != 0) {
                i34 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (composerD.R(function10)) {
                    i36 = 8388608;
                } else {
                    i36 = 4194304;
                }
                i34 |= i36;
            }
            if ((i8 & 262144) != 0) {
                i34 |= 100663296;
            } else if ((i7 & 100663296) == 0) {
                if (composerD.changed(this)) {
                    i37 = 67108864;
                } else {
                    i37 = 33554432;
                }
                i34 |= i37;
            }
            if ((i9 & 306783379) == 306783378) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (composerD.g(z12, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    }
                    if (i19 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i21 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i23 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i26 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i32 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i34 &= -57345;
                    } else {
                        x1VarQ = x1Var;
                    }
                    if ((i8 & 32768) != 0) {
                        heVarG = g(composerD, (i34 >> 24) & 14);
                        i34 &= -458753;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 65536) != 0) {
                        if (function12 == null) {
                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i34 &= -3670017;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i35 != 0) {
                        function27 = function26;
                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                    } else {
                        function27 = function26;
                        function2E = function10;
                    }
                    x1Var3 = x1VarQ;
                    function28 = function22;
                    function29 = function12;
                    function30 = function23;
                    function31 = function21;
                    z14 = z11;
                    function32 = function24;
                    r2Var3 = r2VarJ;
                } else {
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    }
                    if (i19 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i21 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i23 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i26 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i32 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i34 &= -57345;
                    } else {
                        x1VarQ = x1Var;
                    }
                    if ((i8 & 32768) != 0) {
                        heVarG = g(composerD, (i34 >> 24) & 14);
                        i34 &= -458753;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 65536) != 0) {
                        if (function12 == null) {
                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i34 &= -3670017;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i35 != 0) {
                        function27 = function26;
                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                    } else {
                        function27 = function26;
                        function2E = function10;
                    }
                    x1Var3 = x1VarQ;
                    function28 = function22;
                    function29 = function12;
                    function30 = function23;
                    function31 = function21;
                    z14 = z11;
                    function32 = function24;
                    r2Var3 = r2VarJ;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                }
                if ((i9 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                x1 x1Var19 = x1Var3;
                z16 = z15 | ((57344 & i9) == 16384);
                objO = composerD.O();
                if (z16) {
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                } else {
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                }
                String text16 = ((TransformedText) objO).getText().getText();
                y2 y2Var16 = y2.Filled;
                pe.Attached attached16 = new pe.Attached(false, null, null, 7, null);
                if (function29 == null) {
                    composerD.v(-1353131191);
                    composerD.t();
                    bVar = null;
                } else {
                    composerD.v(-1353131190);
                    s1.b bVarE16 = v.e(1110058497, true, new c(function29), composerD, 54);
                    composerD.t();
                    bVar = bVarE16;
                }
                int i41110 = i9 >> 9;
                int i41111 = i34 << 21;
                boolean z1112 = z10;
                s1.b bVar17 = bVar;
                composer2 = composerD;
                p2.l(y2Var16, text16, function11, attached16, bVar17, function31, function28, function30, function32, function25, function27, z1112, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i41110) | (3670016 & i41110) | (29360128 & i41111) | (234881024 & i41111) | (i41111 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i41110 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function18 = function29;
                function13 = function31;
                function14 = function28;
                function19 = function30;
                function15 = function32;
                function16 = function25;
                function20 = function27;
                z13 = z14;
                r2Var2 = r2Var3;
                heVar2 = heVarG;
                function17 = function2E;
                x1Var2 = x1Var19;
            } else {
                composer2 = composerD;
                composer2.r();
                function13 = function4;
                function14 = function5;
                function15 = function7;
                function16 = function8;
                x1Var2 = x1Var;
                heVar2 = heVar;
                r2Var2 = r2Var;
                function17 = function10;
                function18 = function12;
                z13 = z11;
                function19 = function6;
                function20 = function9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ie
                    public final Object invoke(Object obj, Object obj2) {
                        return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        function11 = function2;
        if ((i8 & 4) != 0) {
            if ((i6 & 384) == 0) {
                z9 = z6;
                if (composerD.w(z9)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i9 |= i10;
            }
            if ((i8 & 8) != 0) {
                if ((i6 & 3072) == 0) {
                    z10 = z7;
                    if (composerD.w(z10)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i9 |= i11;
                }
                i12 = 8192;
                if ((i8 & 16) != 0) {
                    i9 |= 24576;
                } else if ((i6 & 24576) == 0) {
                    if (composerD.changed(e1Var)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i9 |= i13;
                }
                if ((i8 & 32) != 0) {
                    if ((196608 & i6) == 0) {
                        kVar2 = kVar;
                        if (composerD.changed(kVar2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i9 |= i14;
                    }
                    i15 = i8 & 64;
                    if (i15 != 0) {
                        i9 |= 1572864;
                        z11 = z8;
                    } else {
                        z11 = z8;
                        if ((i6 & 1572864) == 0) {
                            if (composerD.w(z11)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i9 |= i16;
                        }
                    }
                    i17 = i8 & 128;
                    if (i17 != 0) {
                        i9 |= 12582912;
                        function12 = function3;
                    } else {
                        function12 = function3;
                        if ((i6 & 12582912) == 0) {
                            if (composerD.R(function12)) {
                                i18 = 8388608;
                            } else {
                                i18 = 4194304;
                            }
                            i9 |= i18;
                        }
                    }
                    i19 = i8 & 256;
                    if (i19 != 0) {
                        i9 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.R(function4)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i9 |= i20;
                    }
                    i21 = i8 & 512;
                    if (i21 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.R(function5)) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i9 |= i22;
                        }
                        i23 = i8 & 1024;
                        if (i23 != 0) {
                            i24 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.R(function6)) {
                                i25 = 4;
                            } else {
                                i25 = 2;
                            }
                            i24 = i7 | i25;
                        } else {
                            i24 = i7;
                        }
                        i26 = i8 & 2048;
                        if (i26 != 0) {
                            i24 |= 48;
                        } else if ((i7 & 48) != 0) {
                            if (composerD.R(function7)) {
                                i27 = 32;
                            } else {
                                i27 = 16;
                            }
                            i24 |= i27;
                        }
                        i28 = i24;
                        i29 = i8 & 4096;
                        if (i29 != 0) {
                            i30 = i28 | 384;
                        } else if ((i7 & 384) == 0) {
                            if (composerD.R(function8)) {
                                i31 = 256;
                            } else {
                                i31 = 128;
                            }
                            i30 = i28 | i31;
                        } else {
                            i30 = i28;
                        }
                        i32 = i8 & 8192;
                        if (i32 != 0) {
                            i34 = i30 | 3072;
                        } else {
                            i33 = i30;
                            if ((i7 & 3072) == 0) {
                                i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                            } else {
                                i34 = i33;
                            }
                        }
                        if ((i7 & 24576) != 0) {
                            if ((i8 & 16384) == 0) {
                                i12 = 16384;
                            }
                            i34 |= i12;
                        }
                        if ((i7 & 196608) != 0) {
                            if ((i8 & 32768) == 0) {
                                i39 = 65536;
                            } else {
                                i39 = 65536;
                            }
                            i34 |= i39;
                        }
                        if ((i7 & 1572864) != 0) {
                            if ((i8 & 65536) == 0) {
                                i38 = 524288;
                            } else {
                                i38 = 524288;
                            }
                            i34 |= i38;
                        }
                        i35 = i8 & 131072;
                        if (i35 != 0) {
                            i34 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (composerD.R(function10)) {
                                i36 = 8388608;
                            } else {
                                i36 = 4194304;
                            }
                            i34 |= i36;
                        }
                        if ((i8 & 262144) != 0) {
                            i34 |= 100663296;
                        } else if ((i7 & 100663296) == 0) {
                            if (composerD.changed(this)) {
                                i37 = 67108864;
                            } else {
                                i37 = 33554432;
                            }
                            i34 |= i37;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        if (composerD.g(z12, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z11 = false;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                }
                                if (i19 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i21 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i23 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i26 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i29 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i32 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    x1VarQ = f13800a.q(composerD, 6);
                                    i34 &= -57345;
                                } else {
                                    x1VarQ = x1Var;
                                }
                                if ((i8 & 32768) != 0) {
                                    heVarG = g(composerD, (i34 >> 24) & 14);
                                    i34 &= -458753;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 65536) != 0) {
                                    if (function12 == null) {
                                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i34 &= -3670017;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i35 != 0) {
                                    function27 = function26;
                                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                } else {
                                    function27 = function26;
                                    function2E = function10;
                                }
                                x1Var3 = x1VarQ;
                                function28 = function22;
                                function29 = function12;
                                function30 = function23;
                                function31 = function21;
                                z14 = z11;
                                function32 = function24;
                                r2Var3 = r2VarJ;
                            } else {
                                if (i15 != 0) {
                                    z11 = false;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                }
                                if (i19 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i21 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i23 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i26 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i29 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i32 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    x1VarQ = f13800a.q(composerD, 6);
                                    i34 &= -57345;
                                } else {
                                    x1VarQ = x1Var;
                                }
                                if ((i8 & 32768) != 0) {
                                    heVarG = g(composerD, (i34 >> 24) & 14);
                                    i34 &= -458753;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 65536) != 0) {
                                    if (function12 == null) {
                                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i34 &= -3670017;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i35 != 0) {
                                    function27 = function26;
                                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                                } else {
                                    function27 = function26;
                                    function2E = function10;
                                }
                                x1Var3 = x1VarQ;
                                function28 = function22;
                                function29 = function12;
                                function30 = function23;
                                function31 = function21;
                                z14 = z11;
                                function32 = function24;
                                r2Var3 = r2VarJ;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                            }
                            if ((i9 & 14) == 4) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            x1 x1Var110 = x1Var3;
                            z16 = z15 | ((57344 & i9) == 16384);
                            objO = composerD.O();
                            if (z16) {
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            } else {
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            }
                            String text17 = ((TransformedText) objO).getText().getText();
                            y2 y2Var17 = y2.Filled;
                            pe.Attached attached17 = new pe.Attached(false, null, null, 7, null);
                            if (function29 == null) {
                                composerD.v(-1353131191);
                                composerD.t();
                                bVar = null;
                            } else {
                                composerD.v(-1353131190);
                                s1.b bVarE17 = v.e(1110058497, true, new c(function29), composerD, 54);
                                composerD.t();
                                bVar = bVarE17;
                            }
                            int i41112 = i9 >> 9;
                            int i41113 = i34 << 21;
                            boolean z1113 = z10;
                            s1.b bVar18 = bVar;
                            composer2 = composerD;
                            p2.l(y2Var17, text17, function11, attached17, bVar18, function31, function28, function30, function32, function25, function27, z1113, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i41112) | (3670016 & i41112) | (29360128 & i41113) | (234881024 & i41113) | (i41113 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i41112 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            function18 = function29;
                            function13 = function31;
                            function14 = function28;
                            function19 = function30;
                            function15 = function32;
                            function16 = function25;
                            function20 = function27;
                            z13 = z14;
                            r2Var2 = r2Var3;
                            heVar2 = heVarG;
                            function17 = function2E;
                            x1Var2 = x1Var110;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function13 = function4;
                            function14 = function5;
                            function15 = function7;
                            function16 = function8;
                            x1Var2 = x1Var;
                            heVar2 = heVar;
                            r2Var2 = r2Var;
                            function17 = function10;
                            function18 = function12;
                            z13 = z11;
                            function19 = function6;
                            function20 = function9;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.ie
                                public final Object invoke(Object obj, Object obj2) {
                                    return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function6)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i7 | i25;
                    } else {
                        i24 = i7;
                    }
                    i26 = i8 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (composerD.R(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & 4096;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        if (composerD.R(function8)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i30 = i28 | i31;
                    } else {
                        i30 = i28;
                    }
                    i32 = i8 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i7 & 3072) == 0) {
                            i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i34 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i39 = 65536;
                        } else {
                            i39 = 65536;
                        }
                        i34 |= i39;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 65536) == 0) {
                            i38 = 524288;
                        } else {
                            i38 = 524288;
                        }
                        i34 |= i38;
                    }
                    i35 = i8 & 131072;
                    if (i35 != 0) {
                        i34 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.R(function10)) {
                            i36 = 8388608;
                        } else {
                            i36 = 4194304;
                        }
                        i34 |= i36;
                    }
                    if ((i8 & 262144) != 0) {
                        i34 |= 100663296;
                    } else if ((i7 & 100663296) == 0) {
                        if (composerD.changed(this)) {
                            i37 = 67108864;
                        } else {
                            i37 = 33554432;
                        }
                        i34 |= i37;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (composerD.g(z12, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        x1 x1Var111 = x1Var3;
                        z16 = z15 | ((57344 & i9) == 16384);
                        objO = composerD.O();
                        if (z16) {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text18 = ((TransformedText) objO).getText().getText();
                        y2 y2Var18 = y2.Filled;
                        pe.Attached attached18 = new pe.Attached(false, null, null, 7, null);
                        if (function29 == null) {
                            composerD.v(-1353131191);
                            composerD.t();
                            bVar = null;
                        } else {
                            composerD.v(-1353131190);
                            s1.b bVarE18 = v.e(1110058497, true, new c(function29), composerD, 54);
                            composerD.t();
                            bVar = bVarE18;
                        }
                        int i41114 = i9 >> 9;
                        int i41115 = i34 << 21;
                        boolean z1114 = z10;
                        s1.b bVar19 = bVar;
                        composer2 = composerD;
                        p2.l(y2Var18, text18, function11, attached18, bVar19, function31, function28, function30, function32, function25, function27, z1114, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i41114) | (3670016 & i41114) | (29360128 & i41115) | (234881024 & i41115) | (i41115 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i41114 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function18 = function29;
                        function13 = function31;
                        function14 = function28;
                        function19 = function30;
                        function15 = function32;
                        function16 = function25;
                        function20 = function27;
                        z13 = z14;
                        r2Var2 = r2Var3;
                        heVar2 = heVarG;
                        function17 = function2E;
                        x1Var2 = x1Var111;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        x1Var2 = x1Var;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function12;
                        z13 = z11;
                        function19 = function6;
                        function20 = function9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ie
                            public final Object invoke(Object obj, Object obj2) {
                                return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 196608;
                kVar2 = kVar;
                i15 = i8 & 64;
                if (i15 != 0) {
                    i9 |= 1572864;
                    z11 = z8;
                } else {
                    z11 = z8;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.w(z11)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i9 |= i16;
                    }
                }
                i17 = i8 & 128;
                if (i17 != 0) {
                    i9 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i6 & 12582912) == 0) {
                        if (composerD.R(function12)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i9 |= i18;
                    }
                }
                i19 = i8 & 256;
                if (i19 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function4)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function5)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i9 |= i22;
                    }
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function6)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i7 | i25;
                    } else {
                        i24 = i7;
                    }
                    i26 = i8 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (composerD.R(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & 4096;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        if (composerD.R(function8)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i30 = i28 | i31;
                    } else {
                        i30 = i28;
                    }
                    i32 = i8 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i7 & 3072) == 0) {
                            i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i34 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i39 = 65536;
                        } else {
                            i39 = 65536;
                        }
                        i34 |= i39;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 65536) == 0) {
                            i38 = 524288;
                        } else {
                            i38 = 524288;
                        }
                        i34 |= i38;
                    }
                    i35 = i8 & 131072;
                    if (i35 != 0) {
                        i34 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.R(function10)) {
                            i36 = 8388608;
                        } else {
                            i36 = 4194304;
                        }
                        i34 |= i36;
                    }
                    if ((i8 & 262144) != 0) {
                        i34 |= 100663296;
                    } else if ((i7 & 100663296) == 0) {
                        if (composerD.changed(this)) {
                            i37 = 67108864;
                        } else {
                            i37 = 33554432;
                        }
                        i34 |= i37;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (composerD.g(z12, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        x1 x1Var112 = x1Var3;
                        z16 = z15 | ((57344 & i9) == 16384);
                        objO = composerD.O();
                        if (z16) {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text19 = ((TransformedText) objO).getText().getText();
                        y2 y2Var19 = y2.Filled;
                        pe.Attached attached19 = new pe.Attached(false, null, null, 7, null);
                        if (function29 == null) {
                            composerD.v(-1353131191);
                            composerD.t();
                            bVar = null;
                        } else {
                            composerD.v(-1353131190);
                            s1.b bVarE19 = v.e(1110058497, true, new c(function29), composerD, 54);
                            composerD.t();
                            bVar = bVarE19;
                        }
                        int i41116 = i9 >> 9;
                        int i41117 = i34 << 21;
                        boolean z1115 = z10;
                        s1.b bVar110 = bVar;
                        composer2 = composerD;
                        p2.l(y2Var19, text19, function11, attached19, bVar110, function31, function28, function30, function32, function25, function27, z1115, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i41116) | (3670016 & i41116) | (29360128 & i41117) | (234881024 & i41117) | (i41117 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i41116 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function18 = function29;
                        function13 = function31;
                        function14 = function28;
                        function19 = function30;
                        function15 = function32;
                        function16 = function25;
                        function20 = function27;
                        z13 = z14;
                        r2Var2 = r2Var3;
                        heVar2 = heVarG;
                        function17 = function2E;
                        x1Var2 = x1Var112;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        x1Var2 = x1Var;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function12;
                        z13 = z11;
                        function19 = function6;
                        function20 = function9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ie
                            public final Object invoke(Object obj, Object obj2) {
                                return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function6)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i7 | i25;
                } else {
                    i24 = i7;
                }
                i26 = i8 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (composerD.R(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & 4096;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    if (composerD.R(function8)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i30 = i28 | i31;
                } else {
                    i30 = i28;
                }
                i32 = i8 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i7 & 3072) == 0) {
                        i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i34 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i39 = 65536;
                    } else {
                        i39 = 65536;
                    }
                    i34 |= i39;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 65536) == 0) {
                        i38 = 524288;
                    } else {
                        i38 = 524288;
                    }
                    i34 |= i38;
                }
                i35 = i8 & 131072;
                if (i35 != 0) {
                    i34 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.R(function10)) {
                        i36 = 8388608;
                    } else {
                        i36 = 4194304;
                    }
                    i34 |= i36;
                }
                if ((i8 & 262144) != 0) {
                    i34 |= 100663296;
                } else if ((i7 & 100663296) == 0) {
                    if (composerD.changed(this)) {
                        i37 = 67108864;
                    } else {
                        i37 = 33554432;
                    }
                    i34 |= i37;
                }
                if ((i9 & 306783379) == 306783378) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (composerD.g(z12, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    x1 x1Var113 = x1Var3;
                    z16 = z15 | ((57344 & i9) == 16384);
                    objO = composerD.O();
                    if (z16) {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text110 = ((TransformedText) objO).getText().getText();
                    y2 y2Var110 = y2.Filled;
                    pe.Attached attached110 = new pe.Attached(false, null, null, 7, null);
                    if (function29 == null) {
                        composerD.v(-1353131191);
                        composerD.t();
                        bVar = null;
                    } else {
                        composerD.v(-1353131190);
                        s1.b bVarE110 = v.e(1110058497, true, new c(function29), composerD, 54);
                        composerD.t();
                        bVar = bVarE110;
                    }
                    int i41118 = i9 >> 9;
                    int i41119 = i34 << 21;
                    boolean z1116 = z10;
                    s1.b bVar111 = bVar;
                    composer2 = composerD;
                    p2.l(y2Var110, text110, function11, attached110, bVar111, function31, function28, function30, function32, function25, function27, z1116, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i41118) | (3670016 & i41118) | (29360128 & i41119) | (234881024 & i41119) | (i41119 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i41118 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function18 = function29;
                    function13 = function31;
                    function14 = function28;
                    function19 = function30;
                    function15 = function32;
                    function16 = function25;
                    function20 = function27;
                    z13 = z14;
                    r2Var2 = r2Var3;
                    heVar2 = heVarG;
                    function17 = function2E;
                    x1Var2 = x1Var113;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    x1Var2 = x1Var;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function12;
                    z13 = z11;
                    function19 = function6;
                    function20 = function9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ie
                        public final Object invoke(Object obj, Object obj2) {
                            return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            z10 = z7;
            i12 = 8192;
            if ((i8 & 16) != 0) {
                i9 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (composerD.changed(e1Var)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i9 |= i13;
            }
            if ((i8 & 32) != 0) {
                if ((196608 & i6) == 0) {
                    kVar2 = kVar;
                    if (composerD.changed(kVar2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
                i15 = i8 & 64;
                if (i15 != 0) {
                    i9 |= 1572864;
                    z11 = z8;
                } else {
                    z11 = z8;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.w(z11)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i9 |= i16;
                    }
                }
                i17 = i8 & 128;
                if (i17 != 0) {
                    i9 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i6 & 12582912) == 0) {
                        if (composerD.R(function12)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i9 |= i18;
                    }
                }
                i19 = i8 & 256;
                if (i19 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function4)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function5)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i9 |= i22;
                    }
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function6)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i7 | i25;
                    } else {
                        i24 = i7;
                    }
                    i26 = i8 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (composerD.R(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & 4096;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        if (composerD.R(function8)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i30 = i28 | i31;
                    } else {
                        i30 = i28;
                    }
                    i32 = i8 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i7 & 3072) == 0) {
                            i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i34 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i39 = 65536;
                        } else {
                            i39 = 65536;
                        }
                        i34 |= i39;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 65536) == 0) {
                            i38 = 524288;
                        } else {
                            i38 = 524288;
                        }
                        i34 |= i38;
                    }
                    i35 = i8 & 131072;
                    if (i35 != 0) {
                        i34 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.R(function10)) {
                            i36 = 8388608;
                        } else {
                            i36 = 4194304;
                        }
                        i34 |= i36;
                    }
                    if ((i8 & 262144) != 0) {
                        i34 |= 100663296;
                    } else if ((i7 & 100663296) == 0) {
                        if (composerD.changed(this)) {
                            i37 = 67108864;
                        } else {
                            i37 = 33554432;
                        }
                        i34 |= i37;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (composerD.g(z12, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        x1 x1Var114 = x1Var3;
                        z16 = z15 | ((57344 & i9) == 16384);
                        objO = composerD.O();
                        if (z16) {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text111 = ((TransformedText) objO).getText().getText();
                        y2 y2Var111 = y2.Filled;
                        pe.Attached attached111 = new pe.Attached(false, null, null, 7, null);
                        if (function29 == null) {
                            composerD.v(-1353131191);
                            composerD.t();
                            bVar = null;
                        } else {
                            composerD.v(-1353131190);
                            s1.b bVarE111 = v.e(1110058497, true, new c(function29), composerD, 54);
                            composerD.t();
                            bVar = bVarE111;
                        }
                        int i411110 = i9 >> 9;
                        int i411111 = i34 << 21;
                        boolean z1117 = z10;
                        s1.b bVar112 = bVar;
                        composer2 = composerD;
                        p2.l(y2Var111, text111, function11, attached111, bVar112, function31, function28, function30, function32, function25, function27, z1117, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i411110) | (3670016 & i411110) | (29360128 & i411111) | (234881024 & i411111) | (i411111 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i411110 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function18 = function29;
                        function13 = function31;
                        function14 = function28;
                        function19 = function30;
                        function15 = function32;
                        function16 = function25;
                        function20 = function27;
                        z13 = z14;
                        r2Var2 = r2Var3;
                        heVar2 = heVarG;
                        function17 = function2E;
                        x1Var2 = x1Var114;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        x1Var2 = x1Var;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function12;
                        z13 = z11;
                        function19 = function6;
                        function20 = function9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ie
                            public final Object invoke(Object obj, Object obj2) {
                                return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function6)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i7 | i25;
                } else {
                    i24 = i7;
                }
                i26 = i8 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (composerD.R(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & 4096;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    if (composerD.R(function8)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i30 = i28 | i31;
                } else {
                    i30 = i28;
                }
                i32 = i8 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i7 & 3072) == 0) {
                        i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i34 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i39 = 65536;
                    } else {
                        i39 = 65536;
                    }
                    i34 |= i39;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 65536) == 0) {
                        i38 = 524288;
                    } else {
                        i38 = 524288;
                    }
                    i34 |= i38;
                }
                i35 = i8 & 131072;
                if (i35 != 0) {
                    i34 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.R(function10)) {
                        i36 = 8388608;
                    } else {
                        i36 = 4194304;
                    }
                    i34 |= i36;
                }
                if ((i8 & 262144) != 0) {
                    i34 |= 100663296;
                } else if ((i7 & 100663296) == 0) {
                    if (composerD.changed(this)) {
                        i37 = 67108864;
                    } else {
                        i37 = 33554432;
                    }
                    i34 |= i37;
                }
                if ((i9 & 306783379) == 306783378) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (composerD.g(z12, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    x1 x1Var115 = x1Var3;
                    z16 = z15 | ((57344 & i9) == 16384);
                    objO = composerD.O();
                    if (z16) {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text112 = ((TransformedText) objO).getText().getText();
                    y2 y2Var112 = y2.Filled;
                    pe.Attached attached112 = new pe.Attached(false, null, null, 7, null);
                    if (function29 == null) {
                        composerD.v(-1353131191);
                        composerD.t();
                        bVar = null;
                    } else {
                        composerD.v(-1353131190);
                        s1.b bVarE112 = v.e(1110058497, true, new c(function29), composerD, 54);
                        composerD.t();
                        bVar = bVarE112;
                    }
                    int i411112 = i9 >> 9;
                    int i411113 = i34 << 21;
                    boolean z1118 = z10;
                    s1.b bVar113 = bVar;
                    composer2 = composerD;
                    p2.l(y2Var112, text112, function11, attached112, bVar113, function31, function28, function30, function32, function25, function27, z1118, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i411112) | (3670016 & i411112) | (29360128 & i411113) | (234881024 & i411113) | (i411113 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i411112 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function18 = function29;
                    function13 = function31;
                    function14 = function28;
                    function19 = function30;
                    function15 = function32;
                    function16 = function25;
                    function20 = function27;
                    z13 = z14;
                    r2Var2 = r2Var3;
                    heVar2 = heVarG;
                    function17 = function2E;
                    x1Var2 = x1Var115;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    x1Var2 = x1Var;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function12;
                    z13 = z11;
                    function19 = function6;
                    function20 = function9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ie
                        public final Object invoke(Object obj, Object obj2) {
                            return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 196608;
            kVar2 = kVar;
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 1572864;
                z11 = z8;
            } else {
                z11 = z8;
                if ((i6 & 1572864) == 0) {
                    if (composerD.w(z11)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i9 |= i16;
                }
            }
            i17 = i8 & 128;
            if (i17 != 0) {
                i9 |= 12582912;
                function12 = function3;
            } else {
                function12 = function3;
                if ((i6 & 12582912) == 0) {
                    if (composerD.R(function12)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i9 |= i18;
                }
            }
            i19 = i8 & 256;
            if (i19 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function4)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i9 |= i20;
            }
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function5)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i9 |= i22;
                }
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function6)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i7 | i25;
                } else {
                    i24 = i7;
                }
                i26 = i8 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (composerD.R(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & 4096;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    if (composerD.R(function8)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i30 = i28 | i31;
                } else {
                    i30 = i28;
                }
                i32 = i8 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i7 & 3072) == 0) {
                        i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i34 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i39 = 65536;
                    } else {
                        i39 = 65536;
                    }
                    i34 |= i39;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 65536) == 0) {
                        i38 = 524288;
                    } else {
                        i38 = 524288;
                    }
                    i34 |= i38;
                }
                i35 = i8 & 131072;
                if (i35 != 0) {
                    i34 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.R(function10)) {
                        i36 = 8388608;
                    } else {
                        i36 = 4194304;
                    }
                    i34 |= i36;
                }
                if ((i8 & 262144) != 0) {
                    i34 |= 100663296;
                } else if ((i7 & 100663296) == 0) {
                    if (composerD.changed(this)) {
                        i37 = 67108864;
                    } else {
                        i37 = 33554432;
                    }
                    i34 |= i37;
                }
                if ((i9 & 306783379) == 306783378) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (composerD.g(z12, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    x1 x1Var116 = x1Var3;
                    z16 = z15 | ((57344 & i9) == 16384);
                    objO = composerD.O();
                    if (z16) {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text113 = ((TransformedText) objO).getText().getText();
                    y2 y2Var113 = y2.Filled;
                    pe.Attached attached113 = new pe.Attached(false, null, null, 7, null);
                    if (function29 == null) {
                        composerD.v(-1353131191);
                        composerD.t();
                        bVar = null;
                    } else {
                        composerD.v(-1353131190);
                        s1.b bVarE113 = v.e(1110058497, true, new c(function29), composerD, 54);
                        composerD.t();
                        bVar = bVarE113;
                    }
                    int i411114 = i9 >> 9;
                    int i411115 = i34 << 21;
                    boolean z1119 = z10;
                    s1.b bVar114 = bVar;
                    composer2 = composerD;
                    p2.l(y2Var113, text113, function11, attached113, bVar114, function31, function28, function30, function32, function25, function27, z1119, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i411114) | (3670016 & i411114) | (29360128 & i411115) | (234881024 & i411115) | (i411115 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i411114 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function18 = function29;
                    function13 = function31;
                    function14 = function28;
                    function19 = function30;
                    function15 = function32;
                    function16 = function25;
                    function20 = function27;
                    z13 = z14;
                    r2Var2 = r2Var3;
                    heVar2 = heVarG;
                    function17 = function2E;
                    x1Var2 = x1Var116;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    x1Var2 = x1Var;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function12;
                    z13 = z11;
                    function19 = function6;
                    function20 = function9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ie
                        public final Object invoke(Object obj, Object obj2) {
                            return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i23 = i8 & 1024;
            if (i23 != 0) {
                i24 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.R(function6)) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i7 | i25;
            } else {
                i24 = i7;
            }
            i26 = i8 & 2048;
            if (i26 != 0) {
                i24 |= 48;
            } else if ((i7 & 48) != 0) {
                if (composerD.R(function7)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i8 & 4096;
            if (i29 != 0) {
                i30 = i28 | 384;
            } else if ((i7 & 384) == 0) {
                if (composerD.R(function8)) {
                    i31 = 256;
                } else {
                    i31 = 128;
                }
                i30 = i28 | i31;
            } else {
                i30 = i28;
            }
            i32 = i8 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i7 & 3072) == 0) {
                    i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            if ((i7 & 24576) != 0) {
                if ((i8 & 16384) == 0) {
                    i12 = 16384;
                }
                i34 |= i12;
            }
            if ((i7 & 196608) != 0) {
                if ((i8 & 32768) == 0) {
                    i39 = 65536;
                } else {
                    i39 = 65536;
                }
                i34 |= i39;
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 65536) == 0) {
                    i38 = 524288;
                } else {
                    i38 = 524288;
                }
                i34 |= i38;
            }
            i35 = i8 & 131072;
            if (i35 != 0) {
                i34 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (composerD.R(function10)) {
                    i36 = 8388608;
                } else {
                    i36 = 4194304;
                }
                i34 |= i36;
            }
            if ((i8 & 262144) != 0) {
                i34 |= 100663296;
            } else if ((i7 & 100663296) == 0) {
                if (composerD.changed(this)) {
                    i37 = 67108864;
                } else {
                    i37 = 33554432;
                }
                i34 |= i37;
            }
            if ((i9 & 306783379) == 306783378) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (composerD.g(z12, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    }
                    if (i19 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i21 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i23 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i26 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i32 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i34 &= -57345;
                    } else {
                        x1VarQ = x1Var;
                    }
                    if ((i8 & 32768) != 0) {
                        heVarG = g(composerD, (i34 >> 24) & 14);
                        i34 &= -458753;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 65536) != 0) {
                        if (function12 == null) {
                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i34 &= -3670017;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i35 != 0) {
                        function27 = function26;
                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                    } else {
                        function27 = function26;
                        function2E = function10;
                    }
                    x1Var3 = x1VarQ;
                    function28 = function22;
                    function29 = function12;
                    function30 = function23;
                    function31 = function21;
                    z14 = z11;
                    function32 = function24;
                    r2Var3 = r2VarJ;
                } else {
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    }
                    if (i19 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i21 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i23 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i26 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i32 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i34 &= -57345;
                    } else {
                        x1VarQ = x1Var;
                    }
                    if ((i8 & 32768) != 0) {
                        heVarG = g(composerD, (i34 >> 24) & 14);
                        i34 &= -458753;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 65536) != 0) {
                        if (function12 == null) {
                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i34 &= -3670017;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i35 != 0) {
                        function27 = function26;
                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                    } else {
                        function27 = function26;
                        function2E = function10;
                    }
                    x1Var3 = x1VarQ;
                    function28 = function22;
                    function29 = function12;
                    function30 = function23;
                    function31 = function21;
                    z14 = z11;
                    function32 = function24;
                    r2Var3 = r2VarJ;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                }
                if ((i9 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                x1 x1Var117 = x1Var3;
                z16 = z15 | ((57344 & i9) == 16384);
                objO = composerD.O();
                if (z16) {
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                } else {
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                }
                String text114 = ((TransformedText) objO).getText().getText();
                y2 y2Var114 = y2.Filled;
                pe.Attached attached114 = new pe.Attached(false, null, null, 7, null);
                if (function29 == null) {
                    composerD.v(-1353131191);
                    composerD.t();
                    bVar = null;
                } else {
                    composerD.v(-1353131190);
                    s1.b bVarE114 = v.e(1110058497, true, new c(function29), composerD, 54);
                    composerD.t();
                    bVar = bVarE114;
                }
                int i411116 = i9 >> 9;
                int i411117 = i34 << 21;
                boolean z11110 = z10;
                s1.b bVar115 = bVar;
                composer2 = composerD;
                p2.l(y2Var114, text114, function11, attached114, bVar115, function31, function28, function30, function32, function25, function27, z11110, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i411116) | (3670016 & i411116) | (29360128 & i411117) | (234881024 & i411117) | (i411117 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i411116 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function18 = function29;
                function13 = function31;
                function14 = function28;
                function19 = function30;
                function15 = function32;
                function16 = function25;
                function20 = function27;
                z13 = z14;
                r2Var2 = r2Var3;
                heVar2 = heVarG;
                function17 = function2E;
                x1Var2 = x1Var117;
            } else {
                composer2 = composerD;
                composer2.r();
                function13 = function4;
                function14 = function5;
                function15 = function7;
                function16 = function8;
                x1Var2 = x1Var;
                heVar2 = heVar;
                r2Var2 = r2Var;
                function17 = function10;
                function18 = function12;
                z13 = z11;
                function19 = function6;
                function20 = function9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ie
                    public final Object invoke(Object obj, Object obj2) {
                        return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        z9 = z6;
        if ((i8 & 8) != 0) {
            if ((i6 & 3072) == 0) {
                z10 = z7;
                if (composerD.w(z10)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i9 |= i11;
            }
            i12 = 8192;
            if ((i8 & 16) != 0) {
                i9 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (composerD.changed(e1Var)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i9 |= i13;
            }
            if ((i8 & 32) != 0) {
                if ((196608 & i6) == 0) {
                    kVar2 = kVar;
                    if (composerD.changed(kVar2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
                i15 = i8 & 64;
                if (i15 != 0) {
                    i9 |= 1572864;
                    z11 = z8;
                } else {
                    z11 = z8;
                    if ((i6 & 1572864) == 0) {
                        if (composerD.w(z11)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i9 |= i16;
                    }
                }
                i17 = i8 & 128;
                if (i17 != 0) {
                    i9 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i6 & 12582912) == 0) {
                        if (composerD.R(function12)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i9 |= i18;
                    }
                }
                i19 = i8 & 256;
                if (i19 != 0) {
                    i9 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function4)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function5)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i9 |= i22;
                    }
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function6)) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i7 | i25;
                    } else {
                        i24 = i7;
                    }
                    i26 = i8 & 2048;
                    if (i26 != 0) {
                        i24 |= 48;
                    } else if ((i7 & 48) != 0) {
                        if (composerD.R(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & 4096;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        if (composerD.R(function8)) {
                            i31 = 256;
                        } else {
                            i31 = 128;
                        }
                        i30 = i28 | i31;
                    } else {
                        i30 = i28;
                    }
                    i32 = i8 & 8192;
                    if (i32 != 0) {
                        i34 = i30 | 3072;
                    } else {
                        i33 = i30;
                        if ((i7 & 3072) == 0) {
                            i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                        } else {
                            i34 = i33;
                        }
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i34 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i39 = 65536;
                        } else {
                            i39 = 65536;
                        }
                        i34 |= i39;
                    }
                    if ((i7 & 1572864) != 0) {
                        if ((i8 & 65536) == 0) {
                            i38 = 524288;
                        } else {
                            i38 = 524288;
                        }
                        i34 |= i38;
                    }
                    i35 = i8 & 131072;
                    if (i35 != 0) {
                        i34 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.R(function10)) {
                            i36 = 8388608;
                        } else {
                            i36 = 4194304;
                        }
                        i34 |= i36;
                    }
                    if ((i8 & 262144) != 0) {
                        i34 |= 100663296;
                    } else if ((i7 & 100663296) == 0) {
                        if (composerD.changed(this)) {
                            i37 = 67108864;
                        } else {
                            i37 = 33554432;
                        }
                        i34 |= i37;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (composerD.g(z12, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            }
                            if (i19 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i21 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i23 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i26 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i29 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i32 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                x1VarQ = f13800a.q(composerD, 6);
                                i34 &= -57345;
                            } else {
                                x1VarQ = x1Var;
                            }
                            if ((i8 & 32768) != 0) {
                                heVarG = g(composerD, (i34 >> 24) & 14);
                                i34 &= -458753;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 65536) != 0) {
                                if (function12 == null) {
                                    r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i34 &= -3670017;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i35 != 0) {
                                function27 = function26;
                                function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                            } else {
                                function27 = function26;
                                function2E = function10;
                            }
                            x1Var3 = x1VarQ;
                            function28 = function22;
                            function29 = function12;
                            function30 = function23;
                            function31 = function21;
                            z14 = z11;
                            function32 = function24;
                            r2Var3 = r2VarJ;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        x1 x1Var118 = x1Var3;
                        z16 = z15 | ((57344 & i9) == 16384);
                        objO = composerD.O();
                        if (z16) {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text115 = ((TransformedText) objO).getText().getText();
                        y2 y2Var115 = y2.Filled;
                        pe.Attached attached115 = new pe.Attached(false, null, null, 7, null);
                        if (function29 == null) {
                            composerD.v(-1353131191);
                            composerD.t();
                            bVar = null;
                        } else {
                            composerD.v(-1353131190);
                            s1.b bVarE115 = v.e(1110058497, true, new c(function29), composerD, 54);
                            composerD.t();
                            bVar = bVarE115;
                        }
                        int i411118 = i9 >> 9;
                        int i411119 = i34 << 21;
                        boolean z11111 = z10;
                        s1.b bVar116 = bVar;
                        composer2 = composerD;
                        p2.l(y2Var115, text115, function11, attached115, bVar116, function31, function28, function30, function32, function25, function27, z11111, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i411118) | (3670016 & i411118) | (29360128 & i411119) | (234881024 & i411119) | (i411119 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i411118 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function18 = function29;
                        function13 = function31;
                        function14 = function28;
                        function19 = function30;
                        function15 = function32;
                        function16 = function25;
                        function20 = function27;
                        z13 = z14;
                        r2Var2 = r2Var3;
                        heVar2 = heVarG;
                        function17 = function2E;
                        x1Var2 = x1Var118;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        x1Var2 = x1Var;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function12;
                        z13 = z11;
                        function19 = function6;
                        function20 = function9;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.ie
                            public final Object invoke(Object obj, Object obj2) {
                                return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function6)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i7 | i25;
                } else {
                    i24 = i7;
                }
                i26 = i8 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (composerD.R(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & 4096;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    if (composerD.R(function8)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i30 = i28 | i31;
                } else {
                    i30 = i28;
                }
                i32 = i8 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i7 & 3072) == 0) {
                        i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i34 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i39 = 65536;
                    } else {
                        i39 = 65536;
                    }
                    i34 |= i39;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 65536) == 0) {
                        i38 = 524288;
                    } else {
                        i38 = 524288;
                    }
                    i34 |= i38;
                }
                i35 = i8 & 131072;
                if (i35 != 0) {
                    i34 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.R(function10)) {
                        i36 = 8388608;
                    } else {
                        i36 = 4194304;
                    }
                    i34 |= i36;
                }
                if ((i8 & 262144) != 0) {
                    i34 |= 100663296;
                } else if ((i7 & 100663296) == 0) {
                    if (composerD.changed(this)) {
                        i37 = 67108864;
                    } else {
                        i37 = 33554432;
                    }
                    i34 |= i37;
                }
                if ((i9 & 306783379) == 306783378) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (composerD.g(z12, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    x1 x1Var119 = x1Var3;
                    z16 = z15 | ((57344 & i9) == 16384);
                    objO = composerD.O();
                    if (z16) {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text116 = ((TransformedText) objO).getText().getText();
                    y2 y2Var116 = y2.Filled;
                    pe.Attached attached116 = new pe.Attached(false, null, null, 7, null);
                    if (function29 == null) {
                        composerD.v(-1353131191);
                        composerD.t();
                        bVar = null;
                    } else {
                        composerD.v(-1353131190);
                        s1.b bVarE116 = v.e(1110058497, true, new c(function29), composerD, 54);
                        composerD.t();
                        bVar = bVarE116;
                    }
                    int i4111110 = i9 >> 9;
                    int i4111111 = i34 << 21;
                    boolean z11112 = z10;
                    s1.b bVar117 = bVar;
                    composer2 = composerD;
                    p2.l(y2Var116, text116, function11, attached116, bVar117, function31, function28, function30, function32, function25, function27, z11112, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i4111110) | (3670016 & i4111110) | (29360128 & i4111111) | (234881024 & i4111111) | (i4111111 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i4111110 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function18 = function29;
                    function13 = function31;
                    function14 = function28;
                    function19 = function30;
                    function15 = function32;
                    function16 = function25;
                    function20 = function27;
                    z13 = z14;
                    r2Var2 = r2Var3;
                    heVar2 = heVarG;
                    function17 = function2E;
                    x1Var2 = x1Var119;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    x1Var2 = x1Var;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function12;
                    z13 = z11;
                    function19 = function6;
                    function20 = function9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ie
                        public final Object invoke(Object obj, Object obj2) {
                            return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 196608;
            kVar2 = kVar;
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 1572864;
                z11 = z8;
            } else {
                z11 = z8;
                if ((i6 & 1572864) == 0) {
                    if (composerD.w(z11)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i9 |= i16;
                }
            }
            i17 = i8 & 128;
            if (i17 != 0) {
                i9 |= 12582912;
                function12 = function3;
            } else {
                function12 = function3;
                if ((i6 & 12582912) == 0) {
                    if (composerD.R(function12)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i9 |= i18;
                }
            }
            i19 = i8 & 256;
            if (i19 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function4)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i9 |= i20;
            }
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function5)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i9 |= i22;
                }
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function6)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i7 | i25;
                } else {
                    i24 = i7;
                }
                i26 = i8 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (composerD.R(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & 4096;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    if (composerD.R(function8)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i30 = i28 | i31;
                } else {
                    i30 = i28;
                }
                i32 = i8 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i7 & 3072) == 0) {
                        i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i34 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i39 = 65536;
                    } else {
                        i39 = 65536;
                    }
                    i34 |= i39;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 65536) == 0) {
                        i38 = 524288;
                    } else {
                        i38 = 524288;
                    }
                    i34 |= i38;
                }
                i35 = i8 & 131072;
                if (i35 != 0) {
                    i34 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.R(function10)) {
                        i36 = 8388608;
                    } else {
                        i36 = 4194304;
                    }
                    i34 |= i36;
                }
                if ((i8 & 262144) != 0) {
                    i34 |= 100663296;
                } else if ((i7 & 100663296) == 0) {
                    if (composerD.changed(this)) {
                        i37 = 67108864;
                    } else {
                        i37 = 33554432;
                    }
                    i34 |= i37;
                }
                if ((i9 & 306783379) == 306783378) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (composerD.g(z12, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    x1 x1Var1110 = x1Var3;
                    z16 = z15 | ((57344 & i9) == 16384);
                    objO = composerD.O();
                    if (z16) {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text117 = ((TransformedText) objO).getText().getText();
                    y2 y2Var117 = y2.Filled;
                    pe.Attached attached117 = new pe.Attached(false, null, null, 7, null);
                    if (function29 == null) {
                        composerD.v(-1353131191);
                        composerD.t();
                        bVar = null;
                    } else {
                        composerD.v(-1353131190);
                        s1.b bVarE117 = v.e(1110058497, true, new c(function29), composerD, 54);
                        composerD.t();
                        bVar = bVarE117;
                    }
                    int i4111112 = i9 >> 9;
                    int i4111113 = i34 << 21;
                    boolean z11113 = z10;
                    s1.b bVar118 = bVar;
                    composer2 = composerD;
                    p2.l(y2Var117, text117, function11, attached117, bVar118, function31, function28, function30, function32, function25, function27, z11113, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i4111112) | (3670016 & i4111112) | (29360128 & i4111113) | (234881024 & i4111113) | (i4111113 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i4111112 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function18 = function29;
                    function13 = function31;
                    function14 = function28;
                    function19 = function30;
                    function15 = function32;
                    function16 = function25;
                    function20 = function27;
                    z13 = z14;
                    r2Var2 = r2Var3;
                    heVar2 = heVarG;
                    function17 = function2E;
                    x1Var2 = x1Var1110;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    x1Var2 = x1Var;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function12;
                    z13 = z11;
                    function19 = function6;
                    function20 = function9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ie
                        public final Object invoke(Object obj, Object obj2) {
                            return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i23 = i8 & 1024;
            if (i23 != 0) {
                i24 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.R(function6)) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i7 | i25;
            } else {
                i24 = i7;
            }
            i26 = i8 & 2048;
            if (i26 != 0) {
                i24 |= 48;
            } else if ((i7 & 48) != 0) {
                if (composerD.R(function7)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i8 & 4096;
            if (i29 != 0) {
                i30 = i28 | 384;
            } else if ((i7 & 384) == 0) {
                if (composerD.R(function8)) {
                    i31 = 256;
                } else {
                    i31 = 128;
                }
                i30 = i28 | i31;
            } else {
                i30 = i28;
            }
            i32 = i8 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i7 & 3072) == 0) {
                    i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            if ((i7 & 24576) != 0) {
                if ((i8 & 16384) == 0) {
                    i12 = 16384;
                }
                i34 |= i12;
            }
            if ((i7 & 196608) != 0) {
                if ((i8 & 32768) == 0) {
                    i39 = 65536;
                } else {
                    i39 = 65536;
                }
                i34 |= i39;
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 65536) == 0) {
                    i38 = 524288;
                } else {
                    i38 = 524288;
                }
                i34 |= i38;
            }
            i35 = i8 & 131072;
            if (i35 != 0) {
                i34 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (composerD.R(function10)) {
                    i36 = 8388608;
                } else {
                    i36 = 4194304;
                }
                i34 |= i36;
            }
            if ((i8 & 262144) != 0) {
                i34 |= 100663296;
            } else if ((i7 & 100663296) == 0) {
                if (composerD.changed(this)) {
                    i37 = 67108864;
                } else {
                    i37 = 33554432;
                }
                i34 |= i37;
            }
            if ((i9 & 306783379) == 306783378) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (composerD.g(z12, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    }
                    if (i19 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i21 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i23 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i26 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i32 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i34 &= -57345;
                    } else {
                        x1VarQ = x1Var;
                    }
                    if ((i8 & 32768) != 0) {
                        heVarG = g(composerD, (i34 >> 24) & 14);
                        i34 &= -458753;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 65536) != 0) {
                        if (function12 == null) {
                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i34 &= -3670017;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i35 != 0) {
                        function27 = function26;
                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                    } else {
                        function27 = function26;
                        function2E = function10;
                    }
                    x1Var3 = x1VarQ;
                    function28 = function22;
                    function29 = function12;
                    function30 = function23;
                    function31 = function21;
                    z14 = z11;
                    function32 = function24;
                    r2Var3 = r2VarJ;
                } else {
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    }
                    if (i19 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i21 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i23 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i26 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i32 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i34 &= -57345;
                    } else {
                        x1VarQ = x1Var;
                    }
                    if ((i8 & 32768) != 0) {
                        heVarG = g(composerD, (i34 >> 24) & 14);
                        i34 &= -458753;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 65536) != 0) {
                        if (function12 == null) {
                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i34 &= -3670017;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i35 != 0) {
                        function27 = function26;
                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                    } else {
                        function27 = function26;
                        function2E = function10;
                    }
                    x1Var3 = x1VarQ;
                    function28 = function22;
                    function29 = function12;
                    function30 = function23;
                    function31 = function21;
                    z14 = z11;
                    function32 = function24;
                    r2Var3 = r2VarJ;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                }
                if ((i9 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                x1 x1Var1111 = x1Var3;
                z16 = z15 | ((57344 & i9) == 16384);
                objO = composerD.O();
                if (z16) {
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                } else {
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                }
                String text118 = ((TransformedText) objO).getText().getText();
                y2 y2Var118 = y2.Filled;
                pe.Attached attached118 = new pe.Attached(false, null, null, 7, null);
                if (function29 == null) {
                    composerD.v(-1353131191);
                    composerD.t();
                    bVar = null;
                } else {
                    composerD.v(-1353131190);
                    s1.b bVarE118 = v.e(1110058497, true, new c(function29), composerD, 54);
                    composerD.t();
                    bVar = bVarE118;
                }
                int i4111114 = i9 >> 9;
                int i4111115 = i34 << 21;
                boolean z11114 = z10;
                s1.b bVar119 = bVar;
                composer2 = composerD;
                p2.l(y2Var118, text118, function11, attached118, bVar119, function31, function28, function30, function32, function25, function27, z11114, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i4111114) | (3670016 & i4111114) | (29360128 & i4111115) | (234881024 & i4111115) | (i4111115 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i4111114 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function18 = function29;
                function13 = function31;
                function14 = function28;
                function19 = function30;
                function15 = function32;
                function16 = function25;
                function20 = function27;
                z13 = z14;
                r2Var2 = r2Var3;
                heVar2 = heVarG;
                function17 = function2E;
                x1Var2 = x1Var1111;
            } else {
                composer2 = composerD;
                composer2.r();
                function13 = function4;
                function14 = function5;
                function15 = function7;
                function16 = function8;
                x1Var2 = x1Var;
                heVar2 = heVar;
                r2Var2 = r2Var;
                function17 = function10;
                function18 = function12;
                z13 = z11;
                function19 = function6;
                function20 = function9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ie
                    public final Object invoke(Object obj, Object obj2) {
                        return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        z10 = z7;
        i12 = 8192;
        if ((i8 & 16) != 0) {
            i9 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (composerD.changed(e1Var)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i9 |= i13;
        }
        if ((i8 & 32) != 0) {
            if ((196608 & i6) == 0) {
                kVar2 = kVar;
                if (composerD.changed(kVar2)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i9 |= i14;
            }
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 1572864;
                z11 = z8;
            } else {
                z11 = z8;
                if ((i6 & 1572864) == 0) {
                    if (composerD.w(z11)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i9 |= i16;
                }
            }
            i17 = i8 & 128;
            if (i17 != 0) {
                i9 |= 12582912;
                function12 = function3;
            } else {
                function12 = function3;
                if ((i6 & 12582912) == 0) {
                    if (composerD.R(function12)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i9 |= i18;
                }
            }
            i19 = i8 & 256;
            if (i19 != 0) {
                i9 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function4)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i9 |= i20;
            }
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function5)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i9 |= i22;
                }
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function6)) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i7 | i25;
                } else {
                    i24 = i7;
                }
                i26 = i8 & 2048;
                if (i26 != 0) {
                    i24 |= 48;
                } else if ((i7 & 48) != 0) {
                    if (composerD.R(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & 4096;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    if (composerD.R(function8)) {
                        i31 = 256;
                    } else {
                        i31 = 128;
                    }
                    i30 = i28 | i31;
                } else {
                    i30 = i28;
                }
                i32 = i8 & 8192;
                if (i32 != 0) {
                    i34 = i30 | 3072;
                } else {
                    i33 = i30;
                    if ((i7 & 3072) == 0) {
                        i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                    } else {
                        i34 = i33;
                    }
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i34 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i39 = 65536;
                    } else {
                        i39 = 65536;
                    }
                    i34 |= i39;
                }
                if ((i7 & 1572864) != 0) {
                    if ((i8 & 65536) == 0) {
                        i38 = 524288;
                    } else {
                        i38 = 524288;
                    }
                    i34 |= i38;
                }
                i35 = i8 & 131072;
                if (i35 != 0) {
                    i34 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.R(function10)) {
                        i36 = 8388608;
                    } else {
                        i36 = 4194304;
                    }
                    i34 |= i36;
                }
                if ((i8 & 262144) != 0) {
                    i34 |= 100663296;
                } else if ((i7 & 100663296) == 0) {
                    if (composerD.changed(this)) {
                        i37 = 67108864;
                    } else {
                        i37 = 33554432;
                    }
                    i34 |= i37;
                }
                if ((i9 & 306783379) == 306783378) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (composerD.g(z12, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        }
                        if (i19 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i21 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i23 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i26 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i29 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i32 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            x1VarQ = f13800a.q(composerD, 6);
                            i34 &= -57345;
                        } else {
                            x1VarQ = x1Var;
                        }
                        if ((i8 & 32768) != 0) {
                            heVarG = g(composerD, (i34 >> 24) & 14);
                            i34 &= -458753;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 65536) != 0) {
                            if (function12 == null) {
                                r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i34 &= -3670017;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i35 != 0) {
                            function27 = function26;
                            function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                        } else {
                            function27 = function26;
                            function2E = function10;
                        }
                        x1Var3 = x1VarQ;
                        function28 = function22;
                        function29 = function12;
                        function30 = function23;
                        function31 = function21;
                        z14 = z11;
                        function32 = function24;
                        r2Var3 = r2VarJ;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    x1 x1Var1112 = x1Var3;
                    z16 = z15 | ((57344 & i9) == 16384);
                    objO = composerD.O();
                    if (z16) {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text119 = ((TransformedText) objO).getText().getText();
                    y2 y2Var119 = y2.Filled;
                    pe.Attached attached119 = new pe.Attached(false, null, null, 7, null);
                    if (function29 == null) {
                        composerD.v(-1353131191);
                        composerD.t();
                        bVar = null;
                    } else {
                        composerD.v(-1353131190);
                        s1.b bVarE119 = v.e(1110058497, true, new c(function29), composerD, 54);
                        composerD.t();
                        bVar = bVarE119;
                    }
                    int i4111116 = i9 >> 9;
                    int i4111117 = i34 << 21;
                    boolean z11115 = z10;
                    s1.b bVar1110 = bVar;
                    composer2 = composerD;
                    p2.l(y2Var119, text119, function11, attached119, bVar1110, function31, function28, function30, function32, function25, function27, z11115, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i4111116) | (3670016 & i4111116) | (29360128 & i4111117) | (234881024 & i4111117) | (i4111117 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i4111116 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function18 = function29;
                    function13 = function31;
                    function14 = function28;
                    function19 = function30;
                    function15 = function32;
                    function16 = function25;
                    function20 = function27;
                    z13 = z14;
                    r2Var2 = r2Var3;
                    heVar2 = heVarG;
                    function17 = function2E;
                    x1Var2 = x1Var1112;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    x1Var2 = x1Var;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function12;
                    z13 = z11;
                    function19 = function6;
                    function20 = function9;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.ie
                        public final Object invoke(Object obj, Object obj2) {
                            return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i23 = i8 & 1024;
            if (i23 != 0) {
                i24 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.R(function6)) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i7 | i25;
            } else {
                i24 = i7;
            }
            i26 = i8 & 2048;
            if (i26 != 0) {
                i24 |= 48;
            } else if ((i7 & 48) != 0) {
                if (composerD.R(function7)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i8 & 4096;
            if (i29 != 0) {
                i30 = i28 | 384;
            } else if ((i7 & 384) == 0) {
                if (composerD.R(function8)) {
                    i31 = 256;
                } else {
                    i31 = 128;
                }
                i30 = i28 | i31;
            } else {
                i30 = i28;
            }
            i32 = i8 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i7 & 3072) == 0) {
                    i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            if ((i7 & 24576) != 0) {
                if ((i8 & 16384) == 0) {
                    i12 = 16384;
                }
                i34 |= i12;
            }
            if ((i7 & 196608) != 0) {
                if ((i8 & 32768) == 0) {
                    i39 = 65536;
                } else {
                    i39 = 65536;
                }
                i34 |= i39;
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 65536) == 0) {
                    i38 = 524288;
                } else {
                    i38 = 524288;
                }
                i34 |= i38;
            }
            i35 = i8 & 131072;
            if (i35 != 0) {
                i34 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (composerD.R(function10)) {
                    i36 = 8388608;
                } else {
                    i36 = 4194304;
                }
                i34 |= i36;
            }
            if ((i8 & 262144) != 0) {
                i34 |= 100663296;
            } else if ((i7 & 100663296) == 0) {
                if (composerD.changed(this)) {
                    i37 = 67108864;
                } else {
                    i37 = 33554432;
                }
                i34 |= i37;
            }
            if ((i9 & 306783379) == 306783378) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (composerD.g(z12, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    }
                    if (i19 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i21 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i23 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i26 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i32 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i34 &= -57345;
                    } else {
                        x1VarQ = x1Var;
                    }
                    if ((i8 & 32768) != 0) {
                        heVarG = g(composerD, (i34 >> 24) & 14);
                        i34 &= -458753;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 65536) != 0) {
                        if (function12 == null) {
                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i34 &= -3670017;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i35 != 0) {
                        function27 = function26;
                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                    } else {
                        function27 = function26;
                        function2E = function10;
                    }
                    x1Var3 = x1VarQ;
                    function28 = function22;
                    function29 = function12;
                    function30 = function23;
                    function31 = function21;
                    z14 = z11;
                    function32 = function24;
                    r2Var3 = r2VarJ;
                } else {
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    }
                    if (i19 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i21 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i23 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i26 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i32 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i34 &= -57345;
                    } else {
                        x1VarQ = x1Var;
                    }
                    if ((i8 & 32768) != 0) {
                        heVarG = g(composerD, (i34 >> 24) & 14);
                        i34 &= -458753;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 65536) != 0) {
                        if (function12 == null) {
                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i34 &= -3670017;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i35 != 0) {
                        function27 = function26;
                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                    } else {
                        function27 = function26;
                        function2E = function10;
                    }
                    x1Var3 = x1VarQ;
                    function28 = function22;
                    function29 = function12;
                    function30 = function23;
                    function31 = function21;
                    z14 = z11;
                    function32 = function24;
                    r2Var3 = r2VarJ;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                }
                if ((i9 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                x1 x1Var1113 = x1Var3;
                z16 = z15 | ((57344 & i9) == 16384);
                objO = composerD.O();
                if (z16) {
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                } else {
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                }
                String text1110 = ((TransformedText) objO).getText().getText();
                y2 y2Var1110 = y2.Filled;
                pe.Attached attached1110 = new pe.Attached(false, null, null, 7, null);
                if (function29 == null) {
                    composerD.v(-1353131191);
                    composerD.t();
                    bVar = null;
                } else {
                    composerD.v(-1353131190);
                    s1.b bVarE1110 = v.e(1110058497, true, new c(function29), composerD, 54);
                    composerD.t();
                    bVar = bVarE1110;
                }
                int i4111118 = i9 >> 9;
                int i4111119 = i34 << 21;
                boolean z11116 = z10;
                s1.b bVar1111 = bVar;
                composer2 = composerD;
                p2.l(y2Var1110, text1110, function11, attached1110, bVar1111, function31, function28, function30, function32, function25, function27, z11116, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i4111118) | (3670016 & i4111118) | (29360128 & i4111119) | (234881024 & i4111119) | (i4111119 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i4111118 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function18 = function29;
                function13 = function31;
                function14 = function28;
                function19 = function30;
                function15 = function32;
                function16 = function25;
                function20 = function27;
                z13 = z14;
                r2Var2 = r2Var3;
                heVar2 = heVarG;
                function17 = function2E;
                x1Var2 = x1Var1113;
            } else {
                composer2 = composerD;
                composer2.r();
                function13 = function4;
                function14 = function5;
                function15 = function7;
                function16 = function8;
                x1Var2 = x1Var;
                heVar2 = heVar;
                r2Var2 = r2Var;
                function17 = function10;
                function18 = function12;
                z13 = z11;
                function19 = function6;
                function20 = function9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ie
                    public final Object invoke(Object obj, Object obj2) {
                        return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 196608;
        kVar2 = kVar;
        i15 = i8 & 64;
        if (i15 != 0) {
            i9 |= 1572864;
            z11 = z8;
        } else {
            z11 = z8;
            if ((i6 & 1572864) == 0) {
                if (composerD.w(z11)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i9 |= i16;
            }
        }
        i17 = i8 & 128;
        if (i17 != 0) {
            i9 |= 12582912;
            function12 = function3;
        } else {
            function12 = function3;
            if ((i6 & 12582912) == 0) {
                if (composerD.R(function12)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i9 |= i18;
            }
        }
        i19 = i8 & 256;
        if (i19 != 0) {
            i9 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (composerD.R(function4)) {
                i20 = 67108864;
            } else {
                i20 = 33554432;
            }
            i9 |= i20;
        }
        i21 = i8 & 512;
        if (i21 != 0) {
            if ((i6 & 805306368) == 0) {
                if (composerD.R(function5)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i9 |= i22;
            }
            i23 = i8 & 1024;
            if (i23 != 0) {
                i24 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.R(function6)) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i7 | i25;
            } else {
                i24 = i7;
            }
            i26 = i8 & 2048;
            if (i26 != 0) {
                i24 |= 48;
            } else if ((i7 & 48) != 0) {
                if (composerD.R(function7)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i8 & 4096;
            if (i29 != 0) {
                i30 = i28 | 384;
            } else if ((i7 & 384) == 0) {
                if (composerD.R(function8)) {
                    i31 = 256;
                } else {
                    i31 = 128;
                }
                i30 = i28 | i31;
            } else {
                i30 = i28;
            }
            i32 = i8 & 8192;
            if (i32 != 0) {
                i34 = i30 | 3072;
            } else {
                i33 = i30;
                if ((i7 & 3072) == 0) {
                    i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
                } else {
                    i34 = i33;
                }
            }
            if ((i7 & 24576) != 0) {
                if ((i8 & 16384) == 0) {
                    i12 = 16384;
                }
                i34 |= i12;
            }
            if ((i7 & 196608) != 0) {
                if ((i8 & 32768) == 0) {
                    i39 = 65536;
                } else {
                    i39 = 65536;
                }
                i34 |= i39;
            }
            if ((i7 & 1572864) != 0) {
                if ((i8 & 65536) == 0) {
                    i38 = 524288;
                } else {
                    i38 = 524288;
                }
                i34 |= i38;
            }
            i35 = i8 & 131072;
            if (i35 != 0) {
                i34 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (composerD.R(function10)) {
                    i36 = 8388608;
                } else {
                    i36 = 4194304;
                }
                i34 |= i36;
            }
            if ((i8 & 262144) != 0) {
                i34 |= 100663296;
            } else if ((i7 & 100663296) == 0) {
                if (composerD.changed(this)) {
                    i37 = 67108864;
                } else {
                    i37 = 33554432;
                }
                i34 |= i37;
            }
            if ((i9 & 306783379) == 306783378) {
                z12 = true;
            } else {
                z12 = true;
            }
            if (composerD.g(z12, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    }
                    if (i19 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i21 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i23 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i26 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i32 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i34 &= -57345;
                    } else {
                        x1VarQ = x1Var;
                    }
                    if ((i8 & 32768) != 0) {
                        heVarG = g(composerD, (i34 >> 24) & 14);
                        i34 &= -458753;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 65536) != 0) {
                        if (function12 == null) {
                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i34 &= -3670017;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i35 != 0) {
                        function27 = function26;
                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                    } else {
                        function27 = function26;
                        function2E = function10;
                    }
                    x1Var3 = x1VarQ;
                    function28 = function22;
                    function29 = function12;
                    function30 = function23;
                    function31 = function21;
                    z14 = z11;
                    function32 = function24;
                    r2Var3 = r2VarJ;
                } else {
                    if (i15 != 0) {
                        z11 = false;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    }
                    if (i19 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i21 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i23 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i26 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i29 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i32 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        x1VarQ = f13800a.q(composerD, 6);
                        i34 &= -57345;
                    } else {
                        x1VarQ = x1Var;
                    }
                    if ((i8 & 32768) != 0) {
                        heVarG = g(composerD, (i34 >> 24) & 14);
                        i34 &= -458753;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 65536) != 0) {
                        if (function12 == null) {
                            r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i34 &= -3670017;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i35 != 0) {
                        function27 = function26;
                        function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                    } else {
                        function27 = function26;
                        function2E = function10;
                    }
                    x1Var3 = x1VarQ;
                    function28 = function22;
                    function29 = function12;
                    function30 = function23;
                    function31 = function21;
                    z14 = z11;
                    function32 = function24;
                    r2Var3 = r2VarJ;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                }
                if ((i9 & 14) == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                x1 x1Var1114 = x1Var3;
                z16 = z15 | ((57344 & i9) == 16384);
                objO = composerD.O();
                if (z16) {
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                } else {
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                }
                String text1111 = ((TransformedText) objO).getText().getText();
                y2 y2Var1111 = y2.Filled;
                pe.Attached attached1111 = new pe.Attached(false, null, null, 7, null);
                if (function29 == null) {
                    composerD.v(-1353131191);
                    composerD.t();
                    bVar = null;
                } else {
                    composerD.v(-1353131190);
                    s1.b bVarE1111 = v.e(1110058497, true, new c(function29), composerD, 54);
                    composerD.t();
                    bVar = bVarE1111;
                }
                int i41111110 = i9 >> 9;
                int i41111111 = i34 << 21;
                boolean z11117 = z10;
                s1.b bVar1112 = bVar;
                composer2 = composerD;
                p2.l(y2Var1111, text1111, function11, attached1111, bVar1112, function31, function28, function30, function32, function25, function27, z11117, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i41111110) | (3670016 & i41111110) | (29360128 & i41111111) | (234881024 & i41111111) | (i41111111 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i41111110 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function18 = function29;
                function13 = function31;
                function14 = function28;
                function19 = function30;
                function15 = function32;
                function16 = function25;
                function20 = function27;
                z13 = z14;
                r2Var2 = r2Var3;
                heVar2 = heVarG;
                function17 = function2E;
                x1Var2 = x1Var1114;
            } else {
                composer2 = composerD;
                composer2.r();
                function13 = function4;
                function14 = function5;
                function15 = function7;
                function16 = function8;
                x1Var2 = x1Var;
                heVar2 = heVar;
                r2Var2 = r2Var;
                function17 = function10;
                function18 = function12;
                z13 = z11;
                function19 = function6;
                function20 = function9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ie
                    public final Object invoke(Object obj, Object obj2) {
                        return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        i23 = i8 & 1024;
        if (i23 != 0) {
            i24 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (composerD.R(function6)) {
                i25 = 4;
            } else {
                i25 = 2;
            }
            i24 = i7 | i25;
        } else {
            i24 = i7;
        }
        i26 = i8 & 2048;
        if (i26 != 0) {
            i24 |= 48;
        } else if ((i7 & 48) != 0) {
            if (composerD.R(function7)) {
                i27 = 32;
            } else {
                i27 = 16;
            }
            i24 |= i27;
        }
        i28 = i24;
        i29 = i8 & 4096;
        if (i29 != 0) {
            i30 = i28 | 384;
        } else if ((i7 & 384) == 0) {
            if (composerD.R(function8)) {
                i31 = 256;
            } else {
                i31 = 128;
            }
            i30 = i28 | i31;
        } else {
            i30 = i28;
        }
        i32 = i8 & 8192;
        if (i32 != 0) {
            i34 = i30 | 3072;
        } else {
            i33 = i30;
            if ((i7 & 3072) == 0) {
                i34 = i33 | (composerD.R(function9) ? 2048 : 1024);
            } else {
                i34 = i33;
            }
        }
        if ((i7 & 24576) != 0) {
            if ((i8 & 16384) == 0) {
                i12 = 16384;
            }
            i34 |= i12;
        }
        if ((i7 & 196608) != 0) {
            if ((i8 & 32768) == 0) {
                i39 = 65536;
            } else {
                i39 = 65536;
            }
            i34 |= i39;
        }
        if ((i7 & 1572864) != 0) {
            if ((i8 & 65536) == 0) {
                i38 = 524288;
            } else {
                i38 = 524288;
            }
            i34 |= i38;
        }
        i35 = i8 & 131072;
        if (i35 != 0) {
            i34 |= 12582912;
        } else if ((i7 & 12582912) == 0) {
            if (composerD.R(function10)) {
                i36 = 8388608;
            } else {
                i36 = 4194304;
            }
            i34 |= i36;
        }
        if ((i8 & 262144) != 0) {
            i34 |= 100663296;
        } else if ((i7 & 100663296) == 0) {
            if (composerD.changed(this)) {
                i37 = 67108864;
            } else {
                i37 = 33554432;
            }
            i34 |= i37;
        }
        if ((i9 & 306783379) == 306783378) {
            z12 = true;
        } else {
            z12 = true;
        }
        if (composerD.g(z12, i9 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i15 != 0) {
                    z11 = false;
                }
                if (i17 != 0) {
                    function12 = null;
                }
                if (i19 != 0) {
                    function21 = null;
                } else {
                    function21 = function4;
                }
                if (i21 != 0) {
                    function22 = null;
                } else {
                    function22 = function5;
                }
                if (i23 != 0) {
                    function23 = null;
                } else {
                    function23 = function6;
                }
                if (i26 != 0) {
                    function24 = null;
                } else {
                    function24 = function7;
                }
                if (i29 != 0) {
                    function25 = null;
                } else {
                    function25 = function8;
                }
                if (i32 != 0) {
                    function26 = null;
                } else {
                    function26 = function9;
                }
                if ((i8 & 16384) != 0) {
                    x1VarQ = f13800a.q(composerD, 6);
                    i34 &= -57345;
                } else {
                    x1VarQ = x1Var;
                }
                if ((i8 & 32768) != 0) {
                    heVarG = g(composerD, (i34 >> 24) & 14);
                    i34 &= -458753;
                } else {
                    heVarG = heVar;
                }
                if ((i8 & 65536) != 0) {
                    if (function12 == null) {
                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i34 &= -3670017;
                } else {
                    r2VarJ = r2Var;
                }
                if (i35 != 0) {
                    function27 = function26;
                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                } else {
                    function27 = function26;
                    function2E = function10;
                }
                x1Var3 = x1VarQ;
                function28 = function22;
                function29 = function12;
                function30 = function23;
                function31 = function21;
                z14 = z11;
                function32 = function24;
                r2Var3 = r2VarJ;
            } else {
                if (i15 != 0) {
                    z11 = false;
                }
                if (i17 != 0) {
                    function12 = null;
                }
                if (i19 != 0) {
                    function21 = null;
                } else {
                    function21 = function4;
                }
                if (i21 != 0) {
                    function22 = null;
                } else {
                    function22 = function5;
                }
                if (i23 != 0) {
                    function23 = null;
                } else {
                    function23 = function6;
                }
                if (i26 != 0) {
                    function24 = null;
                } else {
                    function24 = function7;
                }
                if (i29 != 0) {
                    function25 = null;
                } else {
                    function25 = function8;
                }
                if (i32 != 0) {
                    function26 = null;
                } else {
                    function26 = function9;
                }
                if ((i8 & 16384) != 0) {
                    x1VarQ = f13800a.q(composerD, 6);
                    i34 &= -57345;
                } else {
                    x1VarQ = x1Var;
                }
                if ((i8 & 32768) != 0) {
                    heVarG = g(composerD, (i34 >> 24) & 14);
                    i34 &= -458753;
                } else {
                    heVarG = heVar;
                }
                if ((i8 & 65536) != 0) {
                    if (function12 == null) {
                        r2VarJ = l(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i34 &= -3670017;
                } else {
                    r2VarJ = r2Var;
                }
                if (i35 != 0) {
                    function27 = function26;
                    function2E = v.e(417908150, true, new b(z9, z11, kVar2, heVarG, x1VarQ), composerD, 54);
                } else {
                    function27 = function26;
                    function2E = function10;
                }
                x1Var3 = x1VarQ;
                function28 = function22;
                function29 = function12;
                function30 = function23;
                function31 = function21;
                z14 = z11;
                function32 = function24;
                r2Var3 = r2VarJ;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1806980801, i9, i34, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
            }
            if ((i9 & 14) == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            x1 x1Var1115 = x1Var3;
            z16 = z15 | ((57344 & i9) == 16384);
            objO = composerD.O();
            if (z16) {
                objO = e1Var.a(new e(str, null, 2, null));
                composerD.I(objO);
            } else {
                objO = e1Var.a(new e(str, null, 2, null));
                composerD.I(objO);
            }
            String text1112 = ((TransformedText) objO).getText().getText();
            y2 y2Var1112 = y2.Filled;
            pe.Attached attached1112 = new pe.Attached(false, null, null, 7, null);
            if (function29 == null) {
                composerD.v(-1353131191);
                composerD.t();
                bVar = null;
            } else {
                composerD.v(-1353131190);
                s1.b bVarE1112 = v.e(1110058497, true, new c(function29), composerD, 54);
                composerD.t();
                bVar = bVarE1112;
            }
            int i41111112 = i9 >> 9;
            int i41111113 = i34 << 21;
            boolean z11118 = z10;
            s1.b bVar1113 = bVar;
            composer2 = composerD;
            p2.l(y2Var1112, text1112, function11, attached1112, bVar1113, function31, function28, function30, function32, function25, function27, z11118, z6, z14, kVar, r2Var3, heVarG, function2E, composer2, ((i9 << 3) & 896) | 6 | (458752 & i41111112) | (3670016 & i41111112) | (29360128 & i41111113) | (234881024 & i41111113) | (i41111113 & 1879048192), ((i34 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i9 & 896) | (i41111112 & 7168) | (57344 & (i9 >> 3)) | ((i34 >> 3) & 458752) | ((i34 << 3) & 3670016) | (29360128 & i34));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function18 = function29;
            function13 = function31;
            function14 = function28;
            function19 = function30;
            function15 = function32;
            function16 = function25;
            function20 = function27;
            z13 = z14;
            r2Var2 = r2Var3;
            heVar2 = heVarG;
            function17 = function2E;
            x1Var2 = x1Var1115;
        } else {
            composer2 = composerD;
            composer2.r();
            function13 = function4;
            function14 = function5;
            function15 = function7;
            function16 = function8;
            x1Var2 = x1Var;
            heVar2 = heVar;
            r2Var2 = r2Var;
            function17 = function10;
            function18 = function12;
            z13 = z11;
            function19 = function6;
            function20 = function9;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.ie
                public final Object invoke(Object obj, Object obj2) {
                    return ke.f(this.f13619a, str, function2, z6, z7, e1Var, kVar, z13, function18, function13, function14, function19, function15, function16, function20, x1Var2, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final he g(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(831731228, i6, -1, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:478)");
        }
        he heVarM = m(u7.f14993a.a(composer, 6), (SelectionColors) composer.p(q2.c()));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return heVarM;
    }

    public final he h(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, SelectionColors selectionColors, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, Composer composer, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        long jI = (i11 & 1) != 0 ? i0.INSTANCE.i() : j6;
        long jI2 = (i11 & 2) != 0 ? i0.INSTANCE.i() : j7;
        long jI3 = (i11 & 4) != 0 ? i0.INSTANCE.i() : j8;
        long jI4 = (i11 & 8) != 0 ? i0.INSTANCE.i() : j9;
        long jI5 = (i11 & 16) != 0 ? i0.INSTANCE.i() : j10;
        long jI6 = (i11 & 32) != 0 ? i0.INSTANCE.i() : j11;
        long jI7 = (i11 & 64) != 0 ? i0.INSTANCE.i() : j12;
        long j48 = jI;
        long jI8 = (i11 & 128) != 0 ? i0.INSTANCE.i() : j13;
        long jI9 = (i11 & 256) != 0 ? i0.INSTANCE.i() : j14;
        long jI10 = (i11 & 512) != 0 ? i0.INSTANCE.i() : j15;
        SelectionColors selectionColors2 = (i11 & 1024) != 0 ? null : selectionColors;
        long jI11 = (i11 & 2048) != 0 ? i0.INSTANCE.i() : j16;
        long jI12 = (i11 & 4096) != 0 ? i0.INSTANCE.i() : j17;
        long jI13 = (i11 & 8192) != 0 ? i0.INSTANCE.i() : j18;
        long jI14 = (i11 & 16384) != 0 ? i0.INSTANCE.i() : j19;
        long jI15 = (32768 & i11) != 0 ? i0.INSTANCE.i() : j20;
        long jI16 = (65536 & i11) != 0 ? i0.INSTANCE.i() : j21;
        long jI17 = (131072 & i11) != 0 ? i0.INSTANCE.i() : j22;
        long jI18 = (262144 & i11) != 0 ? i0.INSTANCE.i() : j23;
        long jI19 = (524288 & i11) != 0 ? i0.INSTANCE.i() : j24;
        long jI20 = (1048576 & i11) != 0 ? i0.INSTANCE.i() : j25;
        long jI21 = (2097152 & i11) != 0 ? i0.INSTANCE.i() : j26;
        long jI22 = (4194304 & i11) != 0 ? i0.INSTANCE.i() : j27;
        long jI23 = (8388608 & i11) != 0 ? i0.INSTANCE.i() : j28;
        long jI24 = (16777216 & i11) != 0 ? i0.INSTANCE.i() : j29;
        long jI25 = (33554432 & i11) != 0 ? i0.INSTANCE.i() : j30;
        long jI26 = (67108864 & i11) != 0 ? i0.INSTANCE.i() : j31;
        long jI27 = (134217728 & i11) != 0 ? i0.INSTANCE.i() : j32;
        long jI28 = (268435456 & i11) != 0 ? i0.INSTANCE.i() : j33;
        long jI29 = (536870912 & i11) != 0 ? i0.INSTANCE.i() : j34;
        long jI30 = (i11 & 1073741824) != 0 ? i0.INSTANCE.i() : j35;
        long jI31 = (i12 & 1) != 0 ? i0.INSTANCE.i() : j36;
        long jI32 = (i12 & 2) != 0 ? i0.INSTANCE.i() : j37;
        long jI33 = (i12 & 4) != 0 ? i0.INSTANCE.i() : j38;
        long jI34 = (i12 & 8) != 0 ? i0.INSTANCE.i() : j39;
        long jI35 = (i12 & 16) != 0 ? i0.INSTANCE.i() : j40;
        long jI36 = (i12 & 32) != 0 ? i0.INSTANCE.i() : j41;
        long jI37 = (i12 & 64) != 0 ? i0.INSTANCE.i() : j42;
        long jI38 = (i12 & 128) != 0 ? i0.INSTANCE.i() : j43;
        long jI39 = (i12 & 256) != 0 ? i0.INSTANCE.i() : j44;
        long jI40 = (i12 & 512) != 0 ? i0.INSTANCE.i() : j45;
        long jI41 = (i12 & 1024) != 0 ? i0.INSTANCE.i() : j46;
        long jI42 = (i12 & 2048) != 0 ? i0.INSTANCE.i() : j47;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1513344955, i6, i7, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:580)");
        }
        he heVarC = m(u7.f14993a.a(composer, 6), (SelectionColors) composer.p(q2.c())).c(j48, jI2, jI3, jI4, jI5, jI6, jI7, jI8, jI9, jI10, selectionColors2, jI11, jI12, jI13, jI14, jI15, jI16, jI17, jI18, jI19, jI20, jI21, jI22, jI23, jI24, jI25, jI26, jI27, jI28, jI29, jI30, jI31, jI32, jI33, jI34, jI35, jI36, jI37, jI38, jI39, jI40, jI41, jI42);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return heVarC;
    }

    public final r2 i(float start, float end, float top, float bottom) {
        return o2.h(start, top, end, bottom);
    }

    public final r2 k(float start, float top, float end, float bottom) {
        return o2.h(start, top, end, bottom);
    }

    public final he m(ColorScheme colorScheme, SelectionColors selectionColors) {
        he defaultTextFieldColorsCached = colorScheme.getDefaultTextFieldColorsCached();
        if (defaultTextFieldColorsCached != null) {
            if (!Intrinsics.areEqual(defaultTextFieldColorsCached.getTextSelectionColors(), selectionColors)) {
                defaultTextFieldColorsCached = defaultTextFieldColorsCached.c(((-1025) & 1) != 0 ? defaultTextFieldColorsCached.focusedTextColor : 0L, ((-1025) & 2) != 0 ? defaultTextFieldColorsCached.unfocusedTextColor : 0L, ((-1025) & 4) != 0 ? defaultTextFieldColorsCached.disabledTextColor : 0L, ((-1025) & 8) != 0 ? defaultTextFieldColorsCached.errorTextColor : 0L, ((-1025) & 16) != 0 ? defaultTextFieldColorsCached.focusedContainerColor : 0L, ((-1025) & 32) != 0 ? defaultTextFieldColorsCached.unfocusedContainerColor : 0L, ((-1025) & 64) != 0 ? defaultTextFieldColorsCached.disabledContainerColor : 0L, ((-1025) & 128) != 0 ? defaultTextFieldColorsCached.errorContainerColor : 0L, ((-1025) & 256) != 0 ? defaultTextFieldColorsCached.cursorColor : 0L, ((-1025) & 512) != 0 ? defaultTextFieldColorsCached.errorCursorColor : 0L, ((-1025) & 1024) != 0 ? defaultTextFieldColorsCached.textSelectionColors : selectionColors, ((-1025) & 2048) != 0 ? defaultTextFieldColorsCached.focusedIndicatorColor : 0L, ((-1025) & 4096) != 0 ? defaultTextFieldColorsCached.unfocusedIndicatorColor : 0L, ((-1025) & 8192) != 0 ? defaultTextFieldColorsCached.disabledIndicatorColor : 0L, ((-1025) & 16384) != 0 ? defaultTextFieldColorsCached.errorIndicatorColor : 0L, ((-1025) & 32768) != 0 ? defaultTextFieldColorsCached.focusedLeadingIconColor : 0L, ((-1025) & 65536) != 0 ? defaultTextFieldColorsCached.unfocusedLeadingIconColor : 0L, ((-1025) & 131072) != 0 ? defaultTextFieldColorsCached.disabledLeadingIconColor : 0L, ((-1025) & 262144) != 0 ? defaultTextFieldColorsCached.errorLeadingIconColor : 0L, ((-1025) & 524288) != 0 ? defaultTextFieldColorsCached.focusedTrailingIconColor : 0L, ((-1025) & 1048576) != 0 ? defaultTextFieldColorsCached.unfocusedTrailingIconColor : 0L, ((-1025) & 2097152) != 0 ? defaultTextFieldColorsCached.disabledTrailingIconColor : 0L, ((-1025) & 4194304) != 0 ? defaultTextFieldColorsCached.errorTrailingIconColor : 0L, ((-1025) & 8388608) != 0 ? defaultTextFieldColorsCached.focusedLabelColor : 0L, ((-1025) & 16777216) != 0 ? defaultTextFieldColorsCached.unfocusedLabelColor : 0L, ((-1025) & 33554432) != 0 ? defaultTextFieldColorsCached.disabledLabelColor : 0L, ((-1025) & 67108864) != 0 ? defaultTextFieldColorsCached.errorLabelColor : 0L, ((-1025) & 134217728) != 0 ? defaultTextFieldColorsCached.focusedPlaceholderColor : 0L, ((-1025) & 268435456) != 0 ? defaultTextFieldColorsCached.unfocusedPlaceholderColor : 0L, ((-1025) & 536870912) != 0 ? defaultTextFieldColorsCached.disabledPlaceholderColor : 0L, ((-1025) & 1073741824) != 0 ? defaultTextFieldColorsCached.errorPlaceholderColor : 0L, ((-1025) & Integer.MIN_VALUE) != 0 ? defaultTextFieldColorsCached.focusedSupportingTextColor : 0L, (2047 & 1) != 0 ? defaultTextFieldColorsCached.unfocusedSupportingTextColor : 0L, (2047 & 2) != 0 ? defaultTextFieldColorsCached.disabledSupportingTextColor : 0L, (2047 & 4) != 0 ? defaultTextFieldColorsCached.errorSupportingTextColor : 0L, (2047 & 8) != 0 ? defaultTextFieldColorsCached.focusedPrefixColor : 0L, (2047 & 16) != 0 ? defaultTextFieldColorsCached.unfocusedPrefixColor : 0L, (2047 & 32) != 0 ? defaultTextFieldColorsCached.disabledPrefixColor : 0L, (2047 & 64) != 0 ? defaultTextFieldColorsCached.errorPrefixColor : 0L, (2047 & 128) != 0 ? defaultTextFieldColorsCached.focusedSuffixColor : 0L, (2047 & 256) != 0 ? defaultTextFieldColorsCached.unfocusedSuffixColor : 0L, (2047 & 512) != 0 ? defaultTextFieldColorsCached.disabledSuffixColor : 0L, (2047 & 1024) != 0 ? defaultTextFieldColorsCached.errorSuffixColor : 0L);
                colorScheme.x0(defaultTextFieldColorsCached);
            }
            if (defaultTextFieldColorsCached != null) {
                return defaultTextFieldColorsCached;
            }
        }
        w wVar = w.f18247a;
        he heVar = new he(d2.l(colorScheme, wVar.y()), d2.l(colorScheme, wVar.D()), i0.p(d2.l(colorScheme, wVar.g()), wVar.h(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, wVar.s()), d2.l(colorScheme, wVar.c()), d2.l(colorScheme, wVar.c()), d2.l(colorScheme, wVar.c()), d2.l(colorScheme, wVar.c()), d2.l(colorScheme, wVar.b()), d2.l(colorScheme, wVar.r()), selectionColors, d2.l(colorScheme, wVar.x()), d2.l(colorScheme, wVar.a()), i0.p(d2.l(colorScheme, wVar.e()), wVar.f(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, wVar.q()), d2.l(colorScheme, wVar.A()), d2.l(colorScheme, wVar.I()), i0.p(d2.l(colorScheme, wVar.k()), wVar.l(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, wVar.u()), d2.l(colorScheme, wVar.C()), d2.l(colorScheme, wVar.K()), i0.p(d2.l(colorScheme, wVar.o()), wVar.p(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, wVar.w()), d2.l(colorScheme, wVar.z()), d2.l(colorScheme, wVar.H()), i0.p(d2.l(colorScheme, wVar.i()), wVar.j(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, wVar.t()), d2.l(colorScheme, wVar.E()), d2.l(colorScheme, wVar.E()), i0.p(d2.l(colorScheme, wVar.g()), wVar.h(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, wVar.E()), d2.l(colorScheme, wVar.B()), d2.l(colorScheme, wVar.J()), i0.p(d2.l(colorScheme, wVar.m()), wVar.n(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, wVar.v()), d2.l(colorScheme, wVar.F()), d2.l(colorScheme, wVar.F()), i0.p(d2.l(colorScheme, wVar.F()), wVar.h(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, wVar.F()), d2.l(colorScheme, wVar.G()), d2.l(colorScheme, wVar.G()), i0.p(d2.l(colorScheme, wVar.G()), wVar.h(), 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, wVar.G()), null);
        colorScheme.x0(heVar);
        return heVar;
    }

    public final float n() {
        return FocusedIndicatorThickness;
    }

    public final float o() {
        return MinHeight;
    }

    public final float p() {
        return MinWidth;
    }

    @JvmName(name = "getShape")
    public final x1 q(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1941327459, i6, -1, "androidx.compose.material3.TextFieldDefaults.<get-shape> (TextFieldDefaults.kt:68)");
        }
        x1 x1VarI = bc.i(w.f18247a.d(), composer, 6);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return x1VarI;
    }

    public final float r() {
        return UnfocusedIndicatorThickness;
    }

    public final Modifier s(Modifier modifier, boolean z6, boolean z7, k kVar, he heVar, x1 x1Var, float f6, float f7) {
        return modifier.then(new IndicatorLineElement(z6, z7, kVar, heVar, x1Var, f6, f7, null));
    }

    public final r2 t(float start, float top, float end, float bottom) {
        return o2.h(start, top, end, bottom);
    }
}
