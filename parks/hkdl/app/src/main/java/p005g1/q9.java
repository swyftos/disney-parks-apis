package p005g1;

import a1.SelectionColors;
import a1.q2;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.m;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.baidu.location.LocationConst;
import e0.f;
import e0.k;
import g3.e;
import h1.p2;
import h1.y2;
import j1.a0;
import j1.e0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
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
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014Jñ\u0001\u0010&\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020#2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017H\u0007¢\u0006\u0004\b&\u0010'J5\u0010,\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020\u000f2\b\b\u0002\u0010)\u001a\u00020\u000f2\b\b\u0002\u0010*\u001a\u00020\u000f2\b\b\u0002\u0010+\u001a\u00020\u000f¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0007¢\u0006\u0004\b.\u0010/J¿\u0003\u0010]\u001a\u00020\u000b2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u0002002\b\b\u0002\u00103\u001a\u0002002\b\b\u0002\u00104\u001a\u0002002\b\b\u0002\u00105\u001a\u0002002\b\b\u0002\u00106\u001a\u0002002\b\b\u0002\u00107\u001a\u0002002\b\b\u0002\u00108\u001a\u0002002\b\b\u0002\u00109\u001a\u0002002\b\b\u0002\u0010:\u001a\u0002002\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\b\b\u0002\u0010=\u001a\u0002002\b\b\u0002\u0010>\u001a\u0002002\b\b\u0002\u0010?\u001a\u0002002\b\b\u0002\u0010@\u001a\u0002002\b\b\u0002\u0010A\u001a\u0002002\b\b\u0002\u0010B\u001a\u0002002\b\b\u0002\u0010C\u001a\u0002002\b\b\u0002\u0010D\u001a\u0002002\b\b\u0002\u0010E\u001a\u0002002\b\b\u0002\u0010F\u001a\u0002002\b\b\u0002\u0010G\u001a\u0002002\b\b\u0002\u0010H\u001a\u0002002\b\b\u0002\u0010I\u001a\u0002002\b\b\u0002\u0010J\u001a\u0002002\b\b\u0002\u0010K\u001a\u0002002\b\b\u0002\u0010L\u001a\u0002002\b\b\u0002\u0010M\u001a\u0002002\b\b\u0002\u0010N\u001a\u0002002\b\b\u0002\u0010O\u001a\u0002002\b\b\u0002\u0010P\u001a\u0002002\b\b\u0002\u0010Q\u001a\u0002002\b\b\u0002\u0010R\u001a\u0002002\b\b\u0002\u0010S\u001a\u0002002\b\b\u0002\u0010T\u001a\u0002002\b\b\u0002\u0010U\u001a\u0002002\b\b\u0002\u0010V\u001a\u0002002\b\b\u0002\u0010W\u001a\u0002002\b\b\u0002\u0010X\u001a\u0002002\b\b\u0002\u0010Y\u001a\u0002002\b\b\u0002\u0010Z\u001a\u0002002\b\b\u0002\u0010[\u001a\u0002002\b\b\u0002\u0010\\\u001a\u000200H\u0007¢\u0006\u0004\b]\u0010^R\u0017\u0010c\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0017\u0010e\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010`\u001a\u0004\bd\u0010bR\u0017\u0010h\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bf\u0010`\u001a\u0004\bg\u0010bR\u0017\u0010j\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b&\u0010`\u001a\u0004\bi\u0010bR\u0011\u0010\u000e\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0018\u0010p\u001a\u00020\u000b*\u00020m8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006q"}, d2 = {"Lg1/q9;", "", "<init>", "()V", "", "enabled", "isError", "Le0/k;", "interactionSource", "Landroidx/compose/ui/Modifier;", "modifier", "Lg1/he;", "colors", "Landroidx/compose/ui/graphics/x1;", "shape", "Lu3/h;", "focusedBorderThickness", "unfocusedBorderThickness", "", "c", "(ZZLe0/k;Landroidx/compose/ui/Modifier;Lg1/he;Landroidx/compose/ui/graphics/x1;FFLandroidx/compose/runtime/Composer;II)V", "", "value", "Lkotlin/Function0;", "innerTextField", "singleLine", "Ll3/e1;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "container", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLl3/e1;Le0/k;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lg1/he;Landroidx/compose/foundation/layout/r2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "start", "top", "end", "bottom", "i", "(FFFF)Landroidx/compose/foundation/layout/r2;", "g", "(Landroidx/compose/runtime/Composer;I)Lg1/he;", "Landroidx/compose/ui/graphics/i0;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "La1/o2;", "selectionColors", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "h", "(JJJJJJJJJJLa1/o2;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIIIIII)Lg1/he;", "b", "F", "m", "()F", "MinHeight", "n", "MinWidth", "d", "p", "UnfocusedBorderThickness", "l", "FocusedBorderThickness", "o", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/x1;", "Lg1/a2;", "k", "(Lg1/a2;Landroidx/compose/runtime/Composer;I)Lg1/he;", "defaultOutlinedTextFieldColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/OutlinedTextFieldDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,2045:1\n1282#2,6:2046\n1#3:2052\n75#4:2053\n75#4:2054\n113#5:2055\n113#5:2056\n113#5:2057\n113#5:2058\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/OutlinedTextFieldDefaults\n*L\n1171#1:2046,6\n1368#1:2053\n1390#1:2054\n894#1:2055\n900#1:2056\n903#1:2057\n906#1:2058\n*E\n"})
public final class q9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q9 f14541a = new q9();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float MinHeight = h.h(56);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float MinWidth = h.h(280);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float UnfocusedBorderThickness = h.h(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float FocusedBorderThickness = h.h(2);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f14546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f14547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f14548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ he f14549d;

        b(boolean z6, boolean z7, k kVar, he heVar) {
            this.f14546a = z6;
            this.f14547b = z7;
            this.f14548c = kVar;
            this.f14549d = heVar;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-896270173, i6, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
            }
            q9 q9Var = q9.f14541a;
            q9Var.c(this.f14546a, this.f14547b, this.f14548c, Modifier.INSTANCE, this.f14549d, q9Var.o(composer, 6), q9Var.l(), q9Var.p(), composer, 114822144, 0);
            if (d.P()) {
                d.X();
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
        final /* synthetic */ Function2<Composer, Integer, Unit> f14550a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f14550a = function2;
        }

        public final void a(qe qeVar, Composer composer, int i6) {
            if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1459717586, i6, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
            }
            this.f14550a.invoke(composer, 0);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((qe) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    private q9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(q9 q9Var, boolean z6, boolean z7, k kVar, Modifier modifier, he heVar, x1 x1Var, float f6, float f7, int i6, int i7, Composer composer, int i8) {
        q9Var.c(z6, z7, kVar, modifier, heVar, x1Var, f6, f7, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(q9 q9Var, String str, Function2 function2, boolean z6, boolean z7, e1 e1Var, k kVar, boolean z8, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, he heVar, r2 r2Var, Function2 function10, int i6, int i7, int i8, Composer composer, int i9) {
        q9Var.e(str, function2, z6, z7, e1Var, kVar, z8, function3, function4, function5, function6, function7, function8, function9, heVar, r2Var, function10, composer, k2.a(i6 | 1), k2.a(i7), i8);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ r2 j(q9 q9Var, float f6, float f7, float f8, float f9, int i6, Object obj) {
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
        return q9Var.i(f6, f7, f8, f9);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0106  */
    /* JADX WARN: Code duplicated, block: B:101:0x0108  */
    /* JADX WARN: Code duplicated, block: B:104:0x0111  */
    /* JADX WARN: Code duplicated, block: B:123:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0150  */
    /* JADX WARN: Code duplicated, block: B:125:0x0153  */
    /* JADX WARN: Code duplicated, block: B:128:0x0158  */
    /* JADX WARN: Code duplicated, block: B:129:0x0163  */
    /* JADX WARN: Code duplicated, block: B:132:0x0168  */
    /* JADX WARN: Code duplicated, block: B:133:0x0171  */
    /* JADX WARN: Code duplicated, block: B:136:0x0176  */
    /* JADX WARN: Code duplicated, block: B:137:0x017b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0180  */
    /* JADX WARN: Code duplicated, block: B:141:0x018b  */
    /* JADX WARN: Code duplicated, block: B:144:0x019a  */
    /* JADX WARN: Code duplicated, block: B:147:0x0209  */
    /* JADX WARN: Code duplicated, block: B:149:0x0212  */
    /* JADX WARN: Code duplicated, block: B:152:0x0221  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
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
        he heVar2;
        x1 x1Var2;
        float f8;
        float f9;
        int i9;
        boolean z8;
        Composer composer2;
        final Modifier modifier3;
        final he heVar3;
        final x1 x1Var3;
        final float f10;
        final float f11;
        d3 d3VarF;
        Modifier modifier4;
        he heVarG;
        x1 x1VarO;
        float f12;
        Modifier modifier5;
        int i10;
        he heVar4;
        x1 x1Var4;
        float f13;
        float f14;
        Composer composerD = composer.D(1035477640);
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
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    heVar2 = heVar;
                    int i12 = composerD.changed(heVar2) ? 16384 : 8192;
                    i8 |= i12;
                } else {
                    heVar2 = heVar;
                }
                i8 |= i12;
            } else {
                heVar2 = heVar;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1Var2 = x1Var;
                    int i13 = composerD.changed(x1Var2) ? 131072 : 65536;
                    i8 |= i13;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i13;
            } else {
                x1Var2 = x1Var;
            }
            if ((1572864 & i6) == 0) {
                if ((i7 & 64) == 0) {
                    f8 = f6;
                    int i14 = composerD.x(f8) ? 1048576 : 524288;
                    i8 |= i14;
                } else {
                    f8 = f6;
                }
                i8 |= i14;
            } else {
                f8 = f6;
            }
            if ((12582912 & i6) == 0) {
                if ((i7 & 128) == 0) {
                    f9 = f7;
                    int i15 = composerD.x(f9) ? 8388608 : 4194304;
                    i8 |= i15;
                } else {
                    f9 = f7;
                }
                i8 |= i15;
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
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 16) != 0) {
                        heVarG = g(composerD, (i8 >> 24) & 14);
                        i8 &= -57345;
                    } else {
                        heVarG = heVar2;
                    }
                    if ((i7 & 32) != 0) {
                        x1VarO = f14541a.o(composerD, 6);
                        i8 &= -458753;
                    } else {
                        x1VarO = x1Var2;
                    }
                    if ((i7 & 64) != 0) {
                        f12 = FocusedBorderThickness;
                        i8 &= -3670017;
                    } else {
                        f12 = f8;
                    }
                    if ((i7 & 128) != 0) {
                        x1Var4 = x1VarO;
                        f14 = UnfocusedBorderThickness;
                        modifier5 = modifier4;
                        i10 = i8 & (-29360129);
                        heVar4 = heVarG;
                        f13 = f12;
                    } else {
                        modifier5 = modifier4;
                        i10 = i8;
                        heVar4 = heVarG;
                        x1Var4 = x1VarO;
                        f13 = f12;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(1035477640, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
                    }
                    int i16 = i10 >> 6;
                    boolean zBooleanValue = f.a(kVar, composerD, i16 & 14).getValue().booleanValue();
                    n3<BorderStroke> n3VarY = p2.y(z6, z7, zBooleanValue, heVar4, f13, f14, composerD, (i16 & 458752) | ((i10 >> 3) & 7168) | (i10 & 126) | (57344 & i16));
                    Modifier modifier6 = modifier5;
                    x1 x1Var5 = x1Var4;
                    composer2 = composerD;
                    p.b(p2.N(m.g(modifier6, n3VarY.getValue(), x1Var5), new ke.d(new PropertyReference0Impl(t.b(heVar4.b(z6, z7, zBooleanValue), n9.b(a0.FastEffects, composerD, 6), null, null, composerD, 0, 12)) { // from class: g1.q9.a
                        public Object get() {
                            return ((n3) ((CallableReference) this).receiver).getValue();
                        }
                    }), x1Var5), composer2, 0);
                    if (d.P()) {
                        d.X();
                    }
                    f10 = f13;
                    f11 = f14;
                    x1Var3 = x1Var5;
                    heVar3 = heVar4;
                    modifier3 = modifier6;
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
                    i10 = i8;
                    heVar4 = heVar2;
                    f13 = f8;
                    x1Var4 = x1Var2;
                    modifier5 = modifier2;
                }
                f14 = f9;
                composerD.J();
                if (d.P()) {
                    d.Y(1035477640, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
                }
                int i17 = i10 >> 6;
                boolean zBooleanValue2 = f.a(kVar, composerD, i17 & 14).getValue().booleanValue();
                n3<BorderStroke> n3VarY2 = p2.y(z6, z7, zBooleanValue2, heVar4, f13, f14, composerD, (i17 & 458752) | ((i10 >> 3) & 7168) | (i10 & 126) | (57344 & i17));
                Modifier modifier7 = modifier5;
                x1 x1Var6 = x1Var4;
                composer2 = composerD;
                p.b(p2.N(m.g(modifier7, n3VarY2.getValue(), x1Var6), new ke.d(new PropertyReference0Impl(t.b(heVar4.b(z6, z7, zBooleanValue2), n9.b(a0.FastEffects, composerD, 6), null, null, composerD, 0, 12)) { // from class: g1.q9.a
                    public Object get() {
                        return ((n3) ((CallableReference) this).receiver).getValue();
                    }
                }), x1Var6), composer2, 0);
                if (d.P()) {
                    d.X();
                }
                f10 = f13;
                f11 = f14;
                x1Var3 = x1Var6;
                heVar3 = heVar4;
                modifier3 = modifier7;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                heVar3 = heVar2;
                x1Var3 = x1Var2;
                f10 = f8;
                f11 = f9;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.o9
                    public final Object invoke(Object obj, Object obj2) {
                        return q9.d(this.f14359a, z6, z7, kVar, modifier3, heVar3, x1Var3, f10, f11, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        modifier2 = modifier;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                heVar2 = heVar;
                if (composerD.changed(heVar2)) {
                }
                i8 |= i12;
            } else {
                heVar2 = heVar;
            }
            i8 |= i12;
        } else {
            heVar2 = heVar;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                x1Var2 = x1Var;
                if (composerD.changed(x1Var2)) {
                }
                i8 |= i13;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i13;
        } else {
            x1Var2 = x1Var;
        }
        if ((1572864 & i6) == 0) {
            if ((i7 & 64) == 0) {
                f8 = f6;
                if (composerD.x(f8)) {
                }
                i8 |= i14;
            } else {
                f8 = f6;
            }
            i8 |= i14;
        } else {
            f8 = f6;
        }
        if ((12582912 & i6) == 0) {
            if ((i7 & 128) == 0) {
                f9 = f7;
                if (composerD.x(f9)) {
                }
                i8 |= i15;
            } else {
                f9 = f7;
            }
            i8 |= i15;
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
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 16) != 0) {
                    heVarG = g(composerD, (i8 >> 24) & 14);
                    i8 &= -57345;
                } else {
                    heVarG = heVar2;
                }
                if ((i7 & 32) != 0) {
                    x1VarO = f14541a.o(composerD, 6);
                    i8 &= -458753;
                } else {
                    x1VarO = x1Var2;
                }
                if ((i7 & 64) != 0) {
                    f12 = FocusedBorderThickness;
                    i8 &= -3670017;
                } else {
                    f12 = f8;
                }
                if ((i7 & 128) != 0) {
                    x1Var4 = x1VarO;
                    f14 = UnfocusedBorderThickness;
                    modifier5 = modifier4;
                    i10 = i8 & (-29360129);
                    heVar4 = heVarG;
                    f13 = f12;
                } else {
                    modifier5 = modifier4;
                    i10 = i8;
                    heVar4 = heVarG;
                    x1Var4 = x1VarO;
                    f13 = f12;
                    f14 = f9;
                }
            } else {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 16) != 0) {
                    heVarG = g(composerD, (i8 >> 24) & 14);
                    i8 &= -57345;
                } else {
                    heVarG = heVar2;
                }
                if ((i7 & 32) != 0) {
                    x1VarO = f14541a.o(composerD, 6);
                    i8 &= -458753;
                } else {
                    x1VarO = x1Var2;
                }
                if ((i7 & 64) != 0) {
                    f12 = FocusedBorderThickness;
                    i8 &= -3670017;
                } else {
                    f12 = f8;
                }
                if ((i7 & 128) != 0) {
                    x1Var4 = x1VarO;
                    f14 = UnfocusedBorderThickness;
                    modifier5 = modifier4;
                    i10 = i8 & (-29360129);
                    heVar4 = heVarG;
                    f13 = f12;
                } else {
                    modifier5 = modifier4;
                    i10 = i8;
                    heVar4 = heVarG;
                    x1Var4 = x1VarO;
                    f13 = f12;
                    f14 = f9;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(1035477640, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
            }
            int i18 = i10 >> 6;
            boolean zBooleanValue3 = f.a(kVar, composerD, i18 & 14).getValue().booleanValue();
            n3<BorderStroke> n3VarY3 = p2.y(z6, z7, zBooleanValue3, heVar4, f13, f14, composerD, (i18 & 458752) | ((i10 >> 3) & 7168) | (i10 & 126) | (57344 & i18));
            Modifier modifier8 = modifier5;
            x1 x1Var7 = x1Var4;
            composer2 = composerD;
            p.b(p2.N(m.g(modifier8, n3VarY3.getValue(), x1Var7), new ke.d(new PropertyReference0Impl(t.b(heVar4.b(z6, z7, zBooleanValue3), n9.b(a0.FastEffects, composerD, 6), null, null, composerD, 0, 12)) { // from class: g1.q9.a
                public Object get() {
                    return ((n3) ((CallableReference) this).receiver).getValue();
                }
            }), x1Var7), composer2, 0);
            if (d.P()) {
                d.X();
            }
            f10 = f13;
            f11 = f14;
            x1Var3 = x1Var7;
            heVar3 = heVar4;
            modifier3 = modifier8;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            heVar3 = heVar2;
            x1Var3 = x1Var2;
            f10 = f8;
            f11 = f9;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.o9
                public final Object invoke(Object obj, Object obj2) {
                    return q9.d(this.f14359a, z6, z7, kVar, modifier3, heVar3, x1Var3, f10, f11, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0125  */
    /* JADX WARN: Code duplicated, block: B:102:0x0129  */
    /* JADX WARN: Code duplicated, block: B:104:0x0133  */
    /* JADX WARN: Code duplicated, block: B:105:0x0136  */
    /* JADX WARN: Code duplicated, block: B:109:0x013e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0147  */
    /* JADX WARN: Code duplicated, block: B:112:0x014b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0155  */
    /* JADX WARN: Code duplicated, block: B:115:0x0158  */
    /* JADX WARN: Code duplicated, block: B:117:0x015d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0167  */
    /* JADX WARN: Code duplicated, block: B:122:0x016e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0172  */
    /* JADX WARN: Code duplicated, block: B:126:0x017c  */
    /* JADX WARN: Code duplicated, block: B:127:0x017f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0184  */
    /* JADX WARN: Code duplicated, block: B:132:0x018d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0190  */
    /* JADX WARN: Code duplicated, block: B:135:0x0196  */
    /* JADX WARN: Code duplicated, block: B:137:0x019e  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01af  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:152:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:157:0x01db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:167:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:169:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:172:0x0205  */
    /* JADX WARN: Code duplicated, block: B:173:0x020a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0210  */
    /* JADX WARN: Code duplicated, block: B:177:0x0216  */
    /* JADX WARN: Code duplicated, block: B:178:0x0219  */
    /* JADX WARN: Code duplicated, block: B:182:0x0221  */
    /* JADX WARN: Code duplicated, block: B:183:0x0224  */
    /* JADX WARN: Code duplicated, block: B:185:0x0228  */
    /* JADX WARN: Code duplicated, block: B:187:0x022e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0231  */
    /* JADX WARN: Code duplicated, block: B:192:0x0243  */
    /* JADX WARN: Code duplicated, block: B:196:0x0251  */
    /* JADX WARN: Code duplicated, block: B:199:0x025a  */
    /* JADX WARN: Code duplicated, block: B:201:0x0261  */
    /* JADX WARN: Code duplicated, block: B:211:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x029e  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:215:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:217:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:218:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:220:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:221:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:223:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:224:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:226:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:227:0x02be  */
    /* JADX WARN: Code duplicated, block: B:229:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:230:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:232:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:233:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:236:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:237:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:240:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:241:0x030d  */
    /* JADX WARN: Code duplicated, block: B:243:0x0311  */
    /* JADX WARN: Code duplicated, block: B:244:0x033f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0368  */
    /* JADX WARN: Code duplicated, block: B:250:0x0375  */
    /* JADX WARN: Code duplicated, block: B:251:0x0378  */
    /* JADX WARN: Code duplicated, block: B:254:0x0384  */
    /* JADX WARN: Code duplicated, block: B:257:0x038e  */
    /* JADX WARN: Code duplicated, block: B:261:0x039b  */
    /* JADX WARN: Code duplicated, block: B:264:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:265:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:268:0x0464  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:270:0x0478  */
    /* JADX WARN: Code duplicated, block: B:273:0x0498  */
    /* JADX WARN: Code duplicated, block: B:275:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00de  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0103  */
    /* JADX WARN: Code duplicated, block: B:91:0x0107  */
    /* JADX WARN: Code duplicated, block: B:93:0x0111  */
    /* JADX WARN: Code duplicated, block: B:94:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e  */
    public final void e(final String str, final Function2<? super Composer, ? super Integer, Unit> function2, final boolean z6, final boolean z7, final e1 e1Var, final k kVar, boolean z8, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Function2<? super Composer, ? super Integer, Unit> function7, Function2<? super Composer, ? super Integer, Unit> function8, Function2<? super Composer, ? super Integer, Unit> function9, he heVar, r2 r2Var, Function2<? super Composer, ? super Integer, Unit> function10, Composer composer, final int i6, final int i7, final int i8) {
        int i9;
        int i10;
        boolean z9;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Function2<? super Composer, ? super Integer, Unit> function11;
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
        boolean z10;
        Composer composer2;
        final boolean z11;
        final Function2<? super Composer, ? super Integer, Unit> function12;
        final Function2<? super Composer, ? super Integer, Unit> function13;
        final Function2<? super Composer, ? super Integer, Unit> function14;
        final Function2<? super Composer, ? super Integer, Unit> function15;
        final Function2<? super Composer, ? super Integer, Unit> function16;
        final he heVar2;
        final r2 r2Var2;
        final Function2<? super Composer, ? super Integer, Unit> function17;
        final Function2<? super Composer, ? super Integer, Unit> function18;
        final Function2<? super Composer, ? super Integer, Unit> function19;
        d3 d3VarF;
        boolean z12;
        Function2<? super Composer, ? super Integer, Unit> function20;
        Function2<? super Composer, ? super Integer, Unit> function21;
        Function2<? super Composer, ? super Integer, Unit> function22;
        Function2<? super Composer, ? super Integer, Unit> function23;
        Function2<? super Composer, ? super Integer, Unit> function24;
        Function2<? super Composer, ? super Integer, Unit> function25;
        he heVarG;
        r2 r2VarJ;
        r2 r2Var3;
        Function2<? super Composer, ? super Integer, Unit> function26;
        Function2<? super Composer, ? super Integer, Unit> function27;
        Function2<? super Composer, ? super Integer, Unit> function28;
        int i36;
        Function2<? super Composer, ? super Integer, Unit> function29;
        Function2<? super Composer, ? super Integer, Unit> function30;
        Function2<? super Composer, ? super Integer, Unit> function31;
        boolean z13;
        he heVar3;
        boolean z14;
        Function2<? super Composer, ? super Integer, Unit> function32;
        boolean z15;
        boolean z16;
        Object objO;
        Object obj;
        s1.b bVarE;
        int i37;
        Composer composerD = composer.D(-1732281618);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (composerD.changed(str) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 48) == 0) {
                i9 |= composerD.R(function2) ? 32 : 16;
            }
            if ((i8 & 4) != 0) {
                i9 |= 384;
            } else if ((i6 & 384) == 0) {
                if (composerD.w(z6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i9 |= i10;
            }
            if ((i8 & 8) != 0) {
                if ((i6 & 3072) == 0) {
                    z9 = z7;
                    if (composerD.w(z9)) {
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
                    i9 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.changed(kVar)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i9 |= i14;
                }
                i15 = i8 & 64;
                if (i15 != 0) {
                    i9 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.w(z8)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i9 |= i16;
                }
                i17 = i8 & 128;
                if (i17 != 0) {
                    i9 |= 12582912;
                    function11 = function3;
                } else {
                    function11 = function3;
                    if ((i6 & 12582912) == 0) {
                        if (composerD.R(function11)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i9 |= i18;
                    }
                }
                i19 = i8 & 256;
                if (i19 != 0) {
                    if ((i6 & 100663296) == 0) {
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
                            i30 = i28 | (composerD.R(function8) ? 256 : 128);
                        } else {
                            i30 = i28;
                        }
                        i31 = i8 & 8192;
                        if (i31 != 0) {
                            i32 = i30;
                            if ((i7 & 3072) == 0) {
                                i32 |= composerD.R(function9) ? 2048 : 1024;
                            }
                            if ((i7 & 24576) != 0) {
                                if ((i8 & 16384) == 0 && composerD.changed(heVar)) {
                                    i12 = 16384;
                                }
                                i32 |= i12;
                            }
                            if ((i7 & 196608) != 0) {
                                if ((i8 & 32768) == 0 || !composerD.changed(r2Var)) {
                                    i37 = 65536;
                                } else {
                                    i37 = 131072;
                                }
                                i32 |= i37;
                            }
                            i33 = i8 & 65536;
                            if (i33 != 0) {
                                i32 |= 1572864;
                            } else if ((i7 & 1572864) == 0) {
                                if (composerD.R(function10)) {
                                    i34 = 1048576;
                                } else {
                                    i34 = 524288;
                                }
                                i32 |= i34;
                            }
                            if ((i8 & 131072) != 0) {
                                i32 |= 12582912;
                            } else if ((i7 & 12582912) == 0) {
                                if (composerD.changed(this)) {
                                    i35 = 8388608;
                                } else {
                                    i35 = 4194304;
                                }
                                i32 |= i35;
                            }
                            if ((i9 & 306783379) == 306783378 || (i32 & 4793491) != 4793490) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (composerD.g(z10, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0 || composerD.s()) {
                                    if (i15 != 0) {
                                        z12 = false;
                                    } else {
                                        z12 = z8;
                                    }
                                    if (i17 != 0) {
                                        function11 = null;
                                    }
                                    if (i19 != 0) {
                                        function20 = null;
                                    } else {
                                        function20 = function4;
                                    }
                                    if (i21 != 0) {
                                        function21 = null;
                                    } else {
                                        function21 = function5;
                                    }
                                    if (i23 != 0) {
                                        function22 = null;
                                    } else {
                                        function22 = function6;
                                    }
                                    if (i26 != 0) {
                                        function23 = null;
                                    } else {
                                        function23 = function7;
                                    }
                                    if (i29 != 0) {
                                        function24 = null;
                                    } else {
                                        function24 = function8;
                                    }
                                    if (i31 != 0) {
                                        function25 = null;
                                    } else {
                                        function25 = function9;
                                    }
                                    if ((i8 & 16384) != 0) {
                                        heVarG = g(composerD, (i32 >> 21) & 14);
                                        i32 &= -57345;
                                    } else {
                                        heVarG = heVar;
                                    }
                                    if ((i8 & 32768) != 0) {
                                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                        i32 &= -458753;
                                    } else {
                                        r2VarJ = r2Var;
                                    }
                                    if (i33 != 0) {
                                        r2 r2Var4 = r2VarJ;
                                        boolean z17 = z12;
                                        he heVar4 = heVarG;
                                        s1.b bVarE2 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                        r2Var3 = r2Var4;
                                        function27 = function21;
                                        function28 = function24;
                                        function29 = function25;
                                        function31 = function23;
                                        z13 = z17;
                                        function32 = bVarE2;
                                        function26 = function11;
                                        function30 = function22;
                                        z14 = true;
                                        i36 = i32;
                                        heVar3 = heVar4;
                                    } else {
                                        boolean z18 = z12;
                                        he heVar5 = heVarG;
                                        r2Var3 = r2VarJ;
                                        function26 = function11;
                                        function27 = function21;
                                        function28 = function24;
                                        i36 = i32;
                                        function29 = function25;
                                        function30 = function22;
                                        function31 = function23;
                                        z13 = z18;
                                        heVar3 = heVar5;
                                        z14 = true;
                                        function32 = function10;
                                    }
                                } else {
                                    composerD.r();
                                    if ((i8 & 16384) != 0) {
                                        i32 &= -57345;
                                    }
                                    if ((32768 & i8) != 0) {
                                        i32 &= -458753;
                                    }
                                    z13 = z8;
                                    function20 = function4;
                                    function27 = function5;
                                    function31 = function7;
                                    function28 = function8;
                                    function29 = function9;
                                    r2Var3 = r2Var;
                                    function32 = function10;
                                    function26 = function11;
                                    i36 = i32;
                                    z14 = true;
                                    function30 = function6;
                                    heVar3 = heVar;
                                }
                                composerD.J();
                                Function2<? super Composer, ? super Integer, Unit> function33 = function28;
                                if (d.P()) {
                                    d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                                }
                                if ((i9 & 14) == 4) {
                                    z15 = z14;
                                } else {
                                    z15 = r19;
                                }
                                z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                                objO = composerD.O();
                                if (!z16 || objO == Composer.INSTANCE.a()) {
                                    obj = null;
                                    objO = e1Var.a(new e(str, null, 2, null));
                                    composerD.I(objO);
                                } else {
                                    obj = null;
                                }
                                String text = ((TransformedText) objO).getText().getText();
                                y2 y2Var = y2.Outlined;
                                pe.Attached attached = new pe.Attached(false, null, null, 7, null);
                                if (function26 == null) {
                                    composerD.v(1927058812);
                                    composerD.t();
                                    bVarE = null;
                                } else {
                                    composerD.v(1927058813);
                                    bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                                    composerD.t();
                                }
                                int i38 = i9 >> 9;
                                int i39 = i36 << 21;
                                int i40 = ((i9 << 3) & 896) | 6 | (458752 & i38) | (3670016 & i38) | (i39 & 29360128) | (i39 & 234881024) | (i39 & 1879048192);
                                int i41 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i38 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                                composer2 = composerD;
                                Function2<? super Composer, ? super Integer, Unit> function34 = function20;
                                p2.l(y2Var, text, function2, attached, bVarE, function34, function27, function30, function31, function33, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i40, i41);
                                if (d.P()) {
                                    d.X();
                                }
                                function15 = function33;
                                function16 = function29;
                                r2Var2 = r2Var3;
                                function17 = function32;
                                function13 = function30;
                                function14 = function31;
                                function19 = function34;
                                function12 = function27;
                                z11 = z13;
                                heVar2 = heVar3;
                                function18 = function26;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                z11 = z8;
                                function12 = function5;
                                function13 = function6;
                                function14 = function7;
                                function15 = function8;
                                function16 = function9;
                                heVar2 = heVar;
                                r2Var2 = r2Var;
                                function17 = function10;
                                function18 = function11;
                                function19 = function4;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.p9
                                    public final Object invoke(Object obj2, Object obj3) {
                                        return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                                    }
                                });
                            }
                        }
                        i32 = i30 | 3072;
                        if ((i7 & 24576) != 0) {
                            if ((i8 & 16384) == 0) {
                                i12 = 16384;
                            }
                            i32 |= i12;
                        }
                        if ((i7 & 196608) != 0) {
                            if ((i8 & 32768) == 0) {
                                i37 = 65536;
                            } else {
                                i37 = 65536;
                            }
                            i32 |= i37;
                        }
                        i33 = i8 & 65536;
                        if (i33 != 0) {
                            i32 |= 1572864;
                        } else if ((i7 & 1572864) == 0) {
                            if (composerD.R(function10)) {
                                i34 = 1048576;
                            } else {
                                i34 = 524288;
                            }
                            i32 |= i34;
                        }
                        if ((i8 & 131072) != 0) {
                            i32 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (composerD.changed(this)) {
                                i35 = 8388608;
                            } else {
                                i35 = 4194304;
                            }
                            i32 |= i35;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (composerD.g(z10, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z8;
                                }
                                if (i17 != 0) {
                                    function11 = null;
                                }
                                if (i19 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i21 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i23 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i26 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i29 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i31 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    heVarG = g(composerD, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i33 != 0) {
                                    r2 r2Var5 = r2VarJ;
                                    boolean z19 = z12;
                                    he heVar6 = heVarG;
                                    s1.b bVarE3 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                    r2Var3 = r2Var5;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z13 = z19;
                                    function32 = bVarE3;
                                    function26 = function11;
                                    function30 = function22;
                                    z14 = true;
                                    i36 = i32;
                                    heVar3 = heVar6;
                                } else {
                                    boolean z110 = z12;
                                    he heVar7 = heVarG;
                                    r2Var3 = r2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z13 = z110;
                                    heVar3 = heVar7;
                                    z14 = true;
                                    function32 = function10;
                                }
                            } else {
                                if (i15 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z8;
                                }
                                if (i17 != 0) {
                                    function11 = null;
                                }
                                if (i19 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i21 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i23 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i26 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i29 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i31 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    heVarG = g(composerD, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i33 != 0) {
                                    r2 r2Var6 = r2VarJ;
                                    boolean z111 = z12;
                                    he heVar8 = heVarG;
                                    s1.b bVarE4 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                    r2Var3 = r2Var6;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z13 = z111;
                                    function32 = bVarE4;
                                    function26 = function11;
                                    function30 = function22;
                                    z14 = true;
                                    i36 = i32;
                                    heVar3 = heVar8;
                                } else {
                                    boolean z112 = z12;
                                    he heVar9 = heVarG;
                                    r2Var3 = r2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z13 = z112;
                                    heVar3 = heVar9;
                                    z14 = true;
                                    function32 = function10;
                                }
                            }
                            composerD.J();
                            Function2<? super Composer, ? super Integer, Unit> function35 = function28;
                            if (d.P()) {
                                d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            if ((i9 & 14) == 4) {
                                z15 = z14;
                            } else {
                                z15 = r19;
                            }
                            z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                            objO = composerD.O();
                            if (z16) {
                                obj = null;
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            } else {
                                obj = null;
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            }
                            String text2 = ((TransformedText) objO).getText().getText();
                            y2 y2Var2 = y2.Outlined;
                            pe.Attached attached2 = new pe.Attached(false, null, null, 7, null);
                            if (function26 == null) {
                                composerD.v(1927058812);
                                composerD.t();
                                bVarE = null;
                            } else {
                                composerD.v(1927058813);
                                bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                                composerD.t();
                            }
                            int i310 = i9 >> 9;
                            int i311 = i36 << 21;
                            int i42 = ((i9 << 3) & 896) | 6 | (458752 & i310) | (3670016 & i310) | (i311 & 29360128) | (i311 & 234881024) | (i311 & 1879048192);
                            int i43 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i310 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                            composer2 = composerD;
                            Function2<? super Composer, ? super Integer, Unit> function36 = function20;
                            p2.l(y2Var2, text2, function2, attached2, bVarE, function36, function27, function30, function31, function35, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i42, i43);
                            if (d.P()) {
                                d.X();
                            }
                            function15 = function35;
                            function16 = function29;
                            r2Var2 = r2Var3;
                            function17 = function32;
                            function13 = function30;
                            function14 = function31;
                            function19 = function36;
                            function12 = function27;
                            z11 = z13;
                            heVar2 = heVar3;
                            function18 = function26;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            z11 = z8;
                            function12 = function5;
                            function13 = function6;
                            function14 = function7;
                            function15 = function8;
                            function16 = function9;
                            heVar2 = heVar;
                            r2Var2 = r2Var;
                            function17 = function10;
                            function18 = function11;
                            function19 = function4;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.p9
                                public final Object invoke(Object obj2, Object obj3) {
                                    return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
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
                        i30 = i28 | (composerD.R(function8) ? 256 : 128);
                    } else {
                        i30 = i28;
                    }
                    i31 = i8 & 8192;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i7 & 3072) == 0) {
                            i32 |= composerD.R(function9) ? 2048 : 1024;
                        }
                        if ((i7 & 24576) != 0) {
                            if ((i8 & 16384) == 0) {
                                i12 = 16384;
                            }
                            i32 |= i12;
                        }
                        if ((i7 & 196608) != 0) {
                            if ((i8 & 32768) == 0) {
                                i37 = 65536;
                            } else {
                                i37 = 65536;
                            }
                            i32 |= i37;
                        }
                        i33 = i8 & 65536;
                        if (i33 != 0) {
                            i32 |= 1572864;
                        } else if ((i7 & 1572864) == 0) {
                            if (composerD.R(function10)) {
                                i34 = 1048576;
                            } else {
                                i34 = 524288;
                            }
                            i32 |= i34;
                        }
                        if ((i8 & 131072) != 0) {
                            i32 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (composerD.changed(this)) {
                                i35 = 8388608;
                            } else {
                                i35 = 4194304;
                            }
                            i32 |= i35;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (composerD.g(z10, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z8;
                                }
                                if (i17 != 0) {
                                    function11 = null;
                                }
                                if (i19 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i21 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i23 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i26 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i29 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i31 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    heVarG = g(composerD, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i33 != 0) {
                                    r2 r2Var7 = r2VarJ;
                                    boolean z113 = z12;
                                    he heVar10 = heVarG;
                                    s1.b bVarE5 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                    r2Var3 = r2Var7;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z13 = z113;
                                    function32 = bVarE5;
                                    function26 = function11;
                                    function30 = function22;
                                    z14 = true;
                                    i36 = i32;
                                    heVar3 = heVar10;
                                } else {
                                    boolean z114 = z12;
                                    he heVar11 = heVarG;
                                    r2Var3 = r2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z13 = z114;
                                    heVar3 = heVar11;
                                    z14 = true;
                                    function32 = function10;
                                }
                            } else {
                                if (i15 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z8;
                                }
                                if (i17 != 0) {
                                    function11 = null;
                                }
                                if (i19 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i21 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i23 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i26 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i29 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i31 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    heVarG = g(composerD, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i33 != 0) {
                                    r2 r2Var8 = r2VarJ;
                                    boolean z115 = z12;
                                    he heVar12 = heVarG;
                                    s1.b bVarE6 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                    r2Var3 = r2Var8;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z13 = z115;
                                    function32 = bVarE6;
                                    function26 = function11;
                                    function30 = function22;
                                    z14 = true;
                                    i36 = i32;
                                    heVar3 = heVar12;
                                } else {
                                    boolean z116 = z12;
                                    he heVar13 = heVarG;
                                    r2Var3 = r2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z13 = z116;
                                    heVar3 = heVar13;
                                    z14 = true;
                                    function32 = function10;
                                }
                            }
                            composerD.J();
                            Function2<? super Composer, ? super Integer, Unit> function37 = function28;
                            if (d.P()) {
                                d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            if ((i9 & 14) == 4) {
                                z15 = z14;
                            } else {
                                z15 = r19;
                            }
                            z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                            objO = composerD.O();
                            if (z16) {
                                obj = null;
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            } else {
                                obj = null;
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            }
                            String text3 = ((TransformedText) objO).getText().getText();
                            y2 y2Var3 = y2.Outlined;
                            pe.Attached attached3 = new pe.Attached(false, null, null, 7, null);
                            if (function26 == null) {
                                composerD.v(1927058812);
                                composerD.t();
                                bVarE = null;
                            } else {
                                composerD.v(1927058813);
                                bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                                composerD.t();
                            }
                            int i312 = i9 >> 9;
                            int i313 = i36 << 21;
                            int i44 = ((i9 << 3) & 896) | 6 | (458752 & i312) | (3670016 & i312) | (i313 & 29360128) | (i313 & 234881024) | (i313 & 1879048192);
                            int i45 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i312 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                            composer2 = composerD;
                            Function2<? super Composer, ? super Integer, Unit> function38 = function20;
                            p2.l(y2Var3, text3, function2, attached3, bVarE, function38, function27, function30, function31, function37, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i44, i45);
                            if (d.P()) {
                                d.X();
                            }
                            function15 = function37;
                            function16 = function29;
                            r2Var2 = r2Var3;
                            function17 = function32;
                            function13 = function30;
                            function14 = function31;
                            function19 = function38;
                            function12 = function27;
                            z11 = z13;
                            heVar2 = heVar3;
                            function18 = function26;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            z11 = z8;
                            function12 = function5;
                            function13 = function6;
                            function14 = function7;
                            function15 = function8;
                            function16 = function9;
                            heVar2 = heVar;
                            r2Var2 = r2Var;
                            function17 = function10;
                            function18 = function11;
                            function19 = function4;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.p9
                                public final Object invoke(Object obj2, Object obj3) {
                                    return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }
                    i32 = i30 | 3072;
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i32 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i37 = 65536;
                        } else {
                            i37 = 65536;
                        }
                        i32 |= i37;
                    }
                    i33 = i8 & 65536;
                    if (i33 != 0) {
                        i32 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
                        if (composerD.R(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var9 = r2VarJ;
                                boolean z117 = z12;
                                he heVar14 = heVarG;
                                s1.b bVarE7 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var9;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z117;
                                function32 = bVarE7;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar14;
                            } else {
                                boolean z118 = z12;
                                he heVar15 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z118;
                                heVar3 = heVar15;
                                z14 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var10 = r2VarJ;
                                boolean z119 = z12;
                                he heVar16 = heVarG;
                                s1.b bVarE8 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var10;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z119;
                                function32 = bVarE8;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar16;
                            } else {
                                boolean z1110 = z12;
                                he heVar17 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z1110;
                                heVar3 = heVar17;
                                z14 = true;
                                function32 = function10;
                            }
                        }
                        composerD.J();
                        Function2<? super Composer, ? super Integer, Unit> function39 = function28;
                        if (d.P()) {
                            d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = z14;
                        } else {
                            z15 = r19;
                        }
                        z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                        objO = composerD.O();
                        if (z16) {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text4 = ((TransformedText) objO).getText().getText();
                        y2 y2Var4 = y2.Outlined;
                        pe.Attached attached4 = new pe.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            composerD.v(1927058812);
                            composerD.t();
                            bVarE = null;
                        } else {
                            composerD.v(1927058813);
                            bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                            composerD.t();
                        }
                        int i314 = i9 >> 9;
                        int i315 = i36 << 21;
                        int i46 = ((i9 << 3) & 896) | 6 | (458752 & i314) | (3670016 & i314) | (i315 & 29360128) | (i315 & 234881024) | (i315 & 1879048192);
                        int i47 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i314 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        composer2 = composerD;
                        Function2<? super Composer, ? super Integer, Unit> function310 = function20;
                        p2.l(y2Var4, text4, function2, attached4, bVarE, function310, function27, function30, function31, function39, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i46, i47);
                        if (d.P()) {
                            d.X();
                        }
                        function15 = function39;
                        function16 = function29;
                        r2Var2 = r2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function310;
                        function12 = function27;
                        z11 = z13;
                        heVar2 = heVar3;
                        function18 = function26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z11 = z8;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p9
                            public final Object invoke(Object obj2, Object obj3) {
                                return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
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
                        i30 = i28 | (composerD.R(function8) ? 256 : 128);
                    } else {
                        i30 = i28;
                    }
                    i31 = i8 & 8192;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i7 & 3072) == 0) {
                            i32 |= composerD.R(function9) ? 2048 : 1024;
                        }
                        if ((i7 & 24576) != 0) {
                            if ((i8 & 16384) == 0) {
                                i12 = 16384;
                            }
                            i32 |= i12;
                        }
                        if ((i7 & 196608) != 0) {
                            if ((i8 & 32768) == 0) {
                                i37 = 65536;
                            } else {
                                i37 = 65536;
                            }
                            i32 |= i37;
                        }
                        i33 = i8 & 65536;
                        if (i33 != 0) {
                            i32 |= 1572864;
                        } else if ((i7 & 1572864) == 0) {
                            if (composerD.R(function10)) {
                                i34 = 1048576;
                            } else {
                                i34 = 524288;
                            }
                            i32 |= i34;
                        }
                        if ((i8 & 131072) != 0) {
                            i32 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (composerD.changed(this)) {
                                i35 = 8388608;
                            } else {
                                i35 = 4194304;
                            }
                            i32 |= i35;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (composerD.g(z10, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z8;
                                }
                                if (i17 != 0) {
                                    function11 = null;
                                }
                                if (i19 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i21 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i23 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i26 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i29 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i31 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    heVarG = g(composerD, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i33 != 0) {
                                    r2 r2Var11 = r2VarJ;
                                    boolean z1111 = z12;
                                    he heVar18 = heVarG;
                                    s1.b bVarE9 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                    r2Var3 = r2Var11;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z13 = z1111;
                                    function32 = bVarE9;
                                    function26 = function11;
                                    function30 = function22;
                                    z14 = true;
                                    i36 = i32;
                                    heVar3 = heVar18;
                                } else {
                                    boolean z1112 = z12;
                                    he heVar19 = heVarG;
                                    r2Var3 = r2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z13 = z1112;
                                    heVar3 = heVar19;
                                    z14 = true;
                                    function32 = function10;
                                }
                            } else {
                                if (i15 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z8;
                                }
                                if (i17 != 0) {
                                    function11 = null;
                                }
                                if (i19 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i21 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i23 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i26 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i29 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i31 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    heVarG = g(composerD, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i33 != 0) {
                                    r2 r2Var12 = r2VarJ;
                                    boolean z1113 = z12;
                                    he heVar110 = heVarG;
                                    s1.b bVarE10 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                    r2Var3 = r2Var12;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z13 = z1113;
                                    function32 = bVarE10;
                                    function26 = function11;
                                    function30 = function22;
                                    z14 = true;
                                    i36 = i32;
                                    heVar3 = heVar110;
                                } else {
                                    boolean z1114 = z12;
                                    he heVar111 = heVarG;
                                    r2Var3 = r2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z13 = z1114;
                                    heVar3 = heVar111;
                                    z14 = true;
                                    function32 = function10;
                                }
                            }
                            composerD.J();
                            Function2<? super Composer, ? super Integer, Unit> function311 = function28;
                            if (d.P()) {
                                d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            if ((i9 & 14) == 4) {
                                z15 = z14;
                            } else {
                                z15 = r19;
                            }
                            z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                            objO = composerD.O();
                            if (z16) {
                                obj = null;
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            } else {
                                obj = null;
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            }
                            String text5 = ((TransformedText) objO).getText().getText();
                            y2 y2Var5 = y2.Outlined;
                            pe.Attached attached5 = new pe.Attached(false, null, null, 7, null);
                            if (function26 == null) {
                                composerD.v(1927058812);
                                composerD.t();
                                bVarE = null;
                            } else {
                                composerD.v(1927058813);
                                bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                                composerD.t();
                            }
                            int i316 = i9 >> 9;
                            int i317 = i36 << 21;
                            int i48 = ((i9 << 3) & 896) | 6 | (458752 & i316) | (3670016 & i316) | (i317 & 29360128) | (i317 & 234881024) | (i317 & 1879048192);
                            int i49 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i316 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                            composer2 = composerD;
                            Function2<? super Composer, ? super Integer, Unit> function312 = function20;
                            p2.l(y2Var5, text5, function2, attached5, bVarE, function312, function27, function30, function31, function311, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i48, i49);
                            if (d.P()) {
                                d.X();
                            }
                            function15 = function311;
                            function16 = function29;
                            r2Var2 = r2Var3;
                            function17 = function32;
                            function13 = function30;
                            function14 = function31;
                            function19 = function312;
                            function12 = function27;
                            z11 = z13;
                            heVar2 = heVar3;
                            function18 = function26;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            z11 = z8;
                            function12 = function5;
                            function13 = function6;
                            function14 = function7;
                            function15 = function8;
                            function16 = function9;
                            heVar2 = heVar;
                            r2Var2 = r2Var;
                            function17 = function10;
                            function18 = function11;
                            function19 = function4;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.p9
                                public final Object invoke(Object obj2, Object obj3) {
                                    return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }
                    i32 = i30 | 3072;
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i32 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i37 = 65536;
                        } else {
                            i37 = 65536;
                        }
                        i32 |= i37;
                    }
                    i33 = i8 & 65536;
                    if (i33 != 0) {
                        i32 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
                        if (composerD.R(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var13 = r2VarJ;
                                boolean z1115 = z12;
                                he heVar112 = heVarG;
                                s1.b bVarE11 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var13;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z1115;
                                function32 = bVarE11;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar112;
                            } else {
                                boolean z1116 = z12;
                                he heVar113 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z1116;
                                heVar3 = heVar113;
                                z14 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var14 = r2VarJ;
                                boolean z1117 = z12;
                                he heVar114 = heVarG;
                                s1.b bVarE12 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var14;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z1117;
                                function32 = bVarE12;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar114;
                            } else {
                                boolean z1118 = z12;
                                he heVar115 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z1118;
                                heVar3 = heVar115;
                                z14 = true;
                                function32 = function10;
                            }
                        }
                        composerD.J();
                        Function2<? super Composer, ? super Integer, Unit> function313 = function28;
                        if (d.P()) {
                            d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = z14;
                        } else {
                            z15 = r19;
                        }
                        z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                        objO = composerD.O();
                        if (z16) {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text6 = ((TransformedText) objO).getText().getText();
                        y2 y2Var6 = y2.Outlined;
                        pe.Attached attached6 = new pe.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            composerD.v(1927058812);
                            composerD.t();
                            bVarE = null;
                        } else {
                            composerD.v(1927058813);
                            bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                            composerD.t();
                        }
                        int i318 = i9 >> 9;
                        int i319 = i36 << 21;
                        int i410 = ((i9 << 3) & 896) | 6 | (458752 & i318) | (3670016 & i318) | (i319 & 29360128) | (i319 & 234881024) | (i319 & 1879048192);
                        int i411 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i318 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        composer2 = composerD;
                        Function2<? super Composer, ? super Integer, Unit> function314 = function20;
                        p2.l(y2Var6, text6, function2, attached6, bVarE, function314, function27, function30, function31, function313, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i410, i411);
                        if (d.P()) {
                            d.X();
                        }
                        function15 = function313;
                        function16 = function29;
                        r2Var2 = r2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function314;
                        function12 = function27;
                        z11 = z13;
                        heVar2 = heVar3;
                        function18 = function26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z11 = z8;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p9
                            public final Object invoke(Object obj2, Object obj3) {
                                return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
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
                    i30 = i28 | (composerD.R(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= composerD.R(function9) ? 2048 : 1024;
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i32 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i37 = 65536;
                        } else {
                            i37 = 65536;
                        }
                        i32 |= i37;
                    }
                    i33 = i8 & 65536;
                    if (i33 != 0) {
                        i32 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
                        if (composerD.R(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var15 = r2VarJ;
                                boolean z1119 = z12;
                                he heVar116 = heVarG;
                                s1.b bVarE13 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var15;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z1119;
                                function32 = bVarE13;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar116;
                            } else {
                                boolean z11110 = z12;
                                he heVar117 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z11110;
                                heVar3 = heVar117;
                                z14 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var16 = r2VarJ;
                                boolean z11111 = z12;
                                he heVar118 = heVarG;
                                s1.b bVarE14 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var16;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z11111;
                                function32 = bVarE14;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar118;
                            } else {
                                boolean z11112 = z12;
                                he heVar119 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z11112;
                                heVar3 = heVar119;
                                z14 = true;
                                function32 = function10;
                            }
                        }
                        composerD.J();
                        Function2<? super Composer, ? super Integer, Unit> function315 = function28;
                        if (d.P()) {
                            d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = z14;
                        } else {
                            z15 = r19;
                        }
                        z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                        objO = composerD.O();
                        if (z16) {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text7 = ((TransformedText) objO).getText().getText();
                        y2 y2Var7 = y2.Outlined;
                        pe.Attached attached7 = new pe.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            composerD.v(1927058812);
                            composerD.t();
                            bVarE = null;
                        } else {
                            composerD.v(1927058813);
                            bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                            composerD.t();
                        }
                        int i3110 = i9 >> 9;
                        int i3111 = i36 << 21;
                        int i412 = ((i9 << 3) & 896) | 6 | (458752 & i3110) | (3670016 & i3110) | (i3111 & 29360128) | (i3111 & 234881024) | (i3111 & 1879048192);
                        int i413 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i3110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        composer2 = composerD;
                        Function2<? super Composer, ? super Integer, Unit> function316 = function20;
                        p2.l(y2Var7, text7, function2, attached7, bVarE, function316, function27, function30, function31, function315, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i412, i413);
                        if (d.P()) {
                            d.X();
                        }
                        function15 = function315;
                        function16 = function29;
                        r2Var2 = r2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function316;
                        function12 = function27;
                        z11 = z13;
                        heVar2 = heVar3;
                        function18 = function26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z11 = z8;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p9
                            public final Object invoke(Object obj2, Object obj3) {
                                return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i32 = i30 | 3072;
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i32 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i37 = 65536;
                    } else {
                        i37 = 65536;
                    }
                    i32 |= i37;
                }
                i33 = i8 & 65536;
                if (i33 != 0) {
                    i32 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.R(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var17 = r2VarJ;
                            boolean z11113 = z12;
                            he heVar1110 = heVarG;
                            s1.b bVarE15 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var17;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z11113;
                            function32 = bVarE15;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar1110;
                        } else {
                            boolean z11114 = z12;
                            he heVar1111 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z11114;
                            heVar3 = heVar1111;
                            z14 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var18 = r2VarJ;
                            boolean z11115 = z12;
                            he heVar1112 = heVarG;
                            s1.b bVarE16 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var18;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z11115;
                            function32 = bVarE16;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar1112;
                        } else {
                            boolean z11116 = z12;
                            he heVar1113 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z11116;
                            heVar3 = heVar1113;
                            z14 = true;
                            function32 = function10;
                        }
                    }
                    composerD.J();
                    Function2<? super Composer, ? super Integer, Unit> function317 = function28;
                    if (d.P()) {
                        d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = z14;
                    } else {
                        z15 = r19;
                    }
                    z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                    objO = composerD.O();
                    if (z16) {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text8 = ((TransformedText) objO).getText().getText();
                    y2 y2Var8 = y2.Outlined;
                    pe.Attached attached8 = new pe.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        composerD.v(1927058812);
                        composerD.t();
                        bVarE = null;
                    } else {
                        composerD.v(1927058813);
                        bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                        composerD.t();
                    }
                    int i3112 = i9 >> 9;
                    int i3113 = i36 << 21;
                    int i414 = ((i9 << 3) & 896) | 6 | (458752 & i3112) | (3670016 & i3112) | (i3113 & 29360128) | (i3113 & 234881024) | (i3113 & 1879048192);
                    int i415 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i3112 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function318 = function20;
                    p2.l(y2Var8, text8, function2, attached8, bVarE, function318, function27, function30, function31, function317, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i414, i415);
                    if (d.P()) {
                        d.X();
                    }
                    function15 = function317;
                    function16 = function29;
                    r2Var2 = r2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function318;
                    function12 = function27;
                    z11 = z13;
                    heVar2 = heVar3;
                    function18 = function26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z11 = z8;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p9
                        public final Object invoke(Object obj2, Object obj3) {
                            return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            z9 = z7;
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
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.changed(kVar)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i9 |= i14;
            }
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.w(z8)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i9 |= i16;
            }
            i17 = i8 & 128;
            if (i17 != 0) {
                i9 |= 12582912;
                function11 = function3;
            } else {
                function11 = function3;
                if ((i6 & 12582912) == 0) {
                    if (composerD.R(function11)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i9 |= i18;
                }
            }
            i19 = i8 & 256;
            if (i19 != 0) {
                if ((i6 & 100663296) == 0) {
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
                        i30 = i28 | (composerD.R(function8) ? 256 : 128);
                    } else {
                        i30 = i28;
                    }
                    i31 = i8 & 8192;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i7 & 3072) == 0) {
                            i32 |= composerD.R(function9) ? 2048 : 1024;
                        }
                        if ((i7 & 24576) != 0) {
                            if ((i8 & 16384) == 0) {
                                i12 = 16384;
                            }
                            i32 |= i12;
                        }
                        if ((i7 & 196608) != 0) {
                            if ((i8 & 32768) == 0) {
                                i37 = 65536;
                            } else {
                                i37 = 65536;
                            }
                            i32 |= i37;
                        }
                        i33 = i8 & 65536;
                        if (i33 != 0) {
                            i32 |= 1572864;
                        } else if ((i7 & 1572864) == 0) {
                            if (composerD.R(function10)) {
                                i34 = 1048576;
                            } else {
                                i34 = 524288;
                            }
                            i32 |= i34;
                        }
                        if ((i8 & 131072) != 0) {
                            i32 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (composerD.changed(this)) {
                                i35 = 8388608;
                            } else {
                                i35 = 4194304;
                            }
                            i32 |= i35;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (composerD.g(z10, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z8;
                                }
                                if (i17 != 0) {
                                    function11 = null;
                                }
                                if (i19 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i21 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i23 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i26 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i29 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i31 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    heVarG = g(composerD, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i33 != 0) {
                                    r2 r2Var19 = r2VarJ;
                                    boolean z11117 = z12;
                                    he heVar1114 = heVarG;
                                    s1.b bVarE17 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                    r2Var3 = r2Var19;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z13 = z11117;
                                    function32 = bVarE17;
                                    function26 = function11;
                                    function30 = function22;
                                    z14 = true;
                                    i36 = i32;
                                    heVar3 = heVar1114;
                                } else {
                                    boolean z11118 = z12;
                                    he heVar1115 = heVarG;
                                    r2Var3 = r2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z13 = z11118;
                                    heVar3 = heVar1115;
                                    z14 = true;
                                    function32 = function10;
                                }
                            } else {
                                if (i15 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z8;
                                }
                                if (i17 != 0) {
                                    function11 = null;
                                }
                                if (i19 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i21 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i23 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i26 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i29 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i31 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    heVarG = g(composerD, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i33 != 0) {
                                    r2 r2Var110 = r2VarJ;
                                    boolean z11119 = z12;
                                    he heVar1116 = heVarG;
                                    s1.b bVarE18 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                    r2Var3 = r2Var110;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z13 = z11119;
                                    function32 = bVarE18;
                                    function26 = function11;
                                    function30 = function22;
                                    z14 = true;
                                    i36 = i32;
                                    heVar3 = heVar1116;
                                } else {
                                    boolean z111110 = z12;
                                    he heVar1117 = heVarG;
                                    r2Var3 = r2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z13 = z111110;
                                    heVar3 = heVar1117;
                                    z14 = true;
                                    function32 = function10;
                                }
                            }
                            composerD.J();
                            Function2<? super Composer, ? super Integer, Unit> function319 = function28;
                            if (d.P()) {
                                d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            if ((i9 & 14) == 4) {
                                z15 = z14;
                            } else {
                                z15 = r19;
                            }
                            z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                            objO = composerD.O();
                            if (z16) {
                                obj = null;
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            } else {
                                obj = null;
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            }
                            String text9 = ((TransformedText) objO).getText().getText();
                            y2 y2Var9 = y2.Outlined;
                            pe.Attached attached9 = new pe.Attached(false, null, null, 7, null);
                            if (function26 == null) {
                                composerD.v(1927058812);
                                composerD.t();
                                bVarE = null;
                            } else {
                                composerD.v(1927058813);
                                bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                                composerD.t();
                            }
                            int i3114 = i9 >> 9;
                            int i3115 = i36 << 21;
                            int i416 = ((i9 << 3) & 896) | 6 | (458752 & i3114) | (3670016 & i3114) | (i3115 & 29360128) | (i3115 & 234881024) | (i3115 & 1879048192);
                            int i417 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i3114 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                            composer2 = composerD;
                            Function2<? super Composer, ? super Integer, Unit> function3110 = function20;
                            p2.l(y2Var9, text9, function2, attached9, bVarE, function3110, function27, function30, function31, function319, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i416, i417);
                            if (d.P()) {
                                d.X();
                            }
                            function15 = function319;
                            function16 = function29;
                            r2Var2 = r2Var3;
                            function17 = function32;
                            function13 = function30;
                            function14 = function31;
                            function19 = function3110;
                            function12 = function27;
                            z11 = z13;
                            heVar2 = heVar3;
                            function18 = function26;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            z11 = z8;
                            function12 = function5;
                            function13 = function6;
                            function14 = function7;
                            function15 = function8;
                            function16 = function9;
                            heVar2 = heVar;
                            r2Var2 = r2Var;
                            function17 = function10;
                            function18 = function11;
                            function19 = function4;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.p9
                                public final Object invoke(Object obj2, Object obj3) {
                                    return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }
                    i32 = i30 | 3072;
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i32 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i37 = 65536;
                        } else {
                            i37 = 65536;
                        }
                        i32 |= i37;
                    }
                    i33 = i8 & 65536;
                    if (i33 != 0) {
                        i32 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
                        if (composerD.R(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var111 = r2VarJ;
                                boolean z111111 = z12;
                                he heVar1118 = heVarG;
                                s1.b bVarE19 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var111;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z111111;
                                function32 = bVarE19;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar1118;
                            } else {
                                boolean z111112 = z12;
                                he heVar1119 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z111112;
                                heVar3 = heVar1119;
                                z14 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var112 = r2VarJ;
                                boolean z111113 = z12;
                                he heVar11110 = heVarG;
                                s1.b bVarE110 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var112;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z111113;
                                function32 = bVarE110;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar11110;
                            } else {
                                boolean z111114 = z12;
                                he heVar11111 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z111114;
                                heVar3 = heVar11111;
                                z14 = true;
                                function32 = function10;
                            }
                        }
                        composerD.J();
                        Function2<? super Composer, ? super Integer, Unit> function3111 = function28;
                        if (d.P()) {
                            d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = z14;
                        } else {
                            z15 = r19;
                        }
                        z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                        objO = composerD.O();
                        if (z16) {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text10 = ((TransformedText) objO).getText().getText();
                        y2 y2Var10 = y2.Outlined;
                        pe.Attached attached10 = new pe.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            composerD.v(1927058812);
                            composerD.t();
                            bVarE = null;
                        } else {
                            composerD.v(1927058813);
                            bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                            composerD.t();
                        }
                        int i3116 = i9 >> 9;
                        int i3117 = i36 << 21;
                        int i418 = ((i9 << 3) & 896) | 6 | (458752 & i3116) | (3670016 & i3116) | (i3117 & 29360128) | (i3117 & 234881024) | (i3117 & 1879048192);
                        int i419 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i3116 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        composer2 = composerD;
                        Function2<? super Composer, ? super Integer, Unit> function3112 = function20;
                        p2.l(y2Var10, text10, function2, attached10, bVarE, function3112, function27, function30, function31, function3111, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i418, i419);
                        if (d.P()) {
                            d.X();
                        }
                        function15 = function3111;
                        function16 = function29;
                        r2Var2 = r2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function3112;
                        function12 = function27;
                        z11 = z13;
                        heVar2 = heVar3;
                        function18 = function26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z11 = z8;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p9
                            public final Object invoke(Object obj2, Object obj3) {
                                return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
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
                    i30 = i28 | (composerD.R(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= composerD.R(function9) ? 2048 : 1024;
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i32 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i37 = 65536;
                        } else {
                            i37 = 65536;
                        }
                        i32 |= i37;
                    }
                    i33 = i8 & 65536;
                    if (i33 != 0) {
                        i32 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
                        if (composerD.R(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var113 = r2VarJ;
                                boolean z111115 = z12;
                                he heVar11112 = heVarG;
                                s1.b bVarE111 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var113;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z111115;
                                function32 = bVarE111;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar11112;
                            } else {
                                boolean z111116 = z12;
                                he heVar11113 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z111116;
                                heVar3 = heVar11113;
                                z14 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var114 = r2VarJ;
                                boolean z111117 = z12;
                                he heVar11114 = heVarG;
                                s1.b bVarE112 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var114;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z111117;
                                function32 = bVarE112;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar11114;
                            } else {
                                boolean z111118 = z12;
                                he heVar11115 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z111118;
                                heVar3 = heVar11115;
                                z14 = true;
                                function32 = function10;
                            }
                        }
                        composerD.J();
                        Function2<? super Composer, ? super Integer, Unit> function3113 = function28;
                        if (d.P()) {
                            d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = z14;
                        } else {
                            z15 = r19;
                        }
                        z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                        objO = composerD.O();
                        if (z16) {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text11 = ((TransformedText) objO).getText().getText();
                        y2 y2Var11 = y2.Outlined;
                        pe.Attached attached11 = new pe.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            composerD.v(1927058812);
                            composerD.t();
                            bVarE = null;
                        } else {
                            composerD.v(1927058813);
                            bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                            composerD.t();
                        }
                        int i3118 = i9 >> 9;
                        int i3119 = i36 << 21;
                        int i4110 = ((i9 << 3) & 896) | 6 | (458752 & i3118) | (3670016 & i3118) | (i3119 & 29360128) | (i3119 & 234881024) | (i3119 & 1879048192);
                        int i4111 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i3118 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        composer2 = composerD;
                        Function2<? super Composer, ? super Integer, Unit> function3114 = function20;
                        p2.l(y2Var11, text11, function2, attached11, bVarE, function3114, function27, function30, function31, function3113, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i4110, i4111);
                        if (d.P()) {
                            d.X();
                        }
                        function15 = function3113;
                        function16 = function29;
                        r2Var2 = r2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function3114;
                        function12 = function27;
                        z11 = z13;
                        heVar2 = heVar3;
                        function18 = function26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z11 = z8;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p9
                            public final Object invoke(Object obj2, Object obj3) {
                                return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i32 = i30 | 3072;
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i32 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i37 = 65536;
                    } else {
                        i37 = 65536;
                    }
                    i32 |= i37;
                }
                i33 = i8 & 65536;
                if (i33 != 0) {
                    i32 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.R(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var115 = r2VarJ;
                            boolean z111119 = z12;
                            he heVar11116 = heVarG;
                            s1.b bVarE113 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var115;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z111119;
                            function32 = bVarE113;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar11116;
                        } else {
                            boolean z1111110 = z12;
                            he heVar11117 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z1111110;
                            heVar3 = heVar11117;
                            z14 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var116 = r2VarJ;
                            boolean z1111111 = z12;
                            he heVar11118 = heVarG;
                            s1.b bVarE114 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var116;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z1111111;
                            function32 = bVarE114;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar11118;
                        } else {
                            boolean z1111112 = z12;
                            he heVar11119 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z1111112;
                            heVar3 = heVar11119;
                            z14 = true;
                            function32 = function10;
                        }
                    }
                    composerD.J();
                    Function2<? super Composer, ? super Integer, Unit> function3115 = function28;
                    if (d.P()) {
                        d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = z14;
                    } else {
                        z15 = r19;
                    }
                    z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                    objO = composerD.O();
                    if (z16) {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text12 = ((TransformedText) objO).getText().getText();
                    y2 y2Var12 = y2.Outlined;
                    pe.Attached attached12 = new pe.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        composerD.v(1927058812);
                        composerD.t();
                        bVarE = null;
                    } else {
                        composerD.v(1927058813);
                        bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                        composerD.t();
                    }
                    int i31110 = i9 >> 9;
                    int i31111 = i36 << 21;
                    int i4112 = ((i9 << 3) & 896) | 6 | (458752 & i31110) | (3670016 & i31110) | (i31111 & 29360128) | (i31111 & 234881024) | (i31111 & 1879048192);
                    int i4113 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i31110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function3116 = function20;
                    p2.l(y2Var12, text12, function2, attached12, bVarE, function3116, function27, function30, function31, function3115, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i4112, i4113);
                    if (d.P()) {
                        d.X();
                    }
                    function15 = function3115;
                    function16 = function29;
                    r2Var2 = r2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function3116;
                    function12 = function27;
                    z11 = z13;
                    heVar2 = heVar3;
                    function18 = function26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z11 = z8;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p9
                        public final Object invoke(Object obj2, Object obj3) {
                            return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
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
                    i30 = i28 | (composerD.R(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= composerD.R(function9) ? 2048 : 1024;
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i32 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i37 = 65536;
                        } else {
                            i37 = 65536;
                        }
                        i32 |= i37;
                    }
                    i33 = i8 & 65536;
                    if (i33 != 0) {
                        i32 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
                        if (composerD.R(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var117 = r2VarJ;
                                boolean z1111113 = z12;
                                he heVar111110 = heVarG;
                                s1.b bVarE115 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var117;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z1111113;
                                function32 = bVarE115;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar111110;
                            } else {
                                boolean z1111114 = z12;
                                he heVar111111 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z1111114;
                                heVar3 = heVar111111;
                                z14 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var118 = r2VarJ;
                                boolean z1111115 = z12;
                                he heVar111112 = heVarG;
                                s1.b bVarE116 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var118;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z1111115;
                                function32 = bVarE116;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar111112;
                            } else {
                                boolean z1111116 = z12;
                                he heVar111113 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z1111116;
                                heVar3 = heVar111113;
                                z14 = true;
                                function32 = function10;
                            }
                        }
                        composerD.J();
                        Function2<? super Composer, ? super Integer, Unit> function3117 = function28;
                        if (d.P()) {
                            d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = z14;
                        } else {
                            z15 = r19;
                        }
                        z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                        objO = composerD.O();
                        if (z16) {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text13 = ((TransformedText) objO).getText().getText();
                        y2 y2Var13 = y2.Outlined;
                        pe.Attached attached13 = new pe.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            composerD.v(1927058812);
                            composerD.t();
                            bVarE = null;
                        } else {
                            composerD.v(1927058813);
                            bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                            composerD.t();
                        }
                        int i31112 = i9 >> 9;
                        int i31113 = i36 << 21;
                        int i4114 = ((i9 << 3) & 896) | 6 | (458752 & i31112) | (3670016 & i31112) | (i31113 & 29360128) | (i31113 & 234881024) | (i31113 & 1879048192);
                        int i4115 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i31112 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        composer2 = composerD;
                        Function2<? super Composer, ? super Integer, Unit> function3118 = function20;
                        p2.l(y2Var13, text13, function2, attached13, bVarE, function3118, function27, function30, function31, function3117, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i4114, i4115);
                        if (d.P()) {
                            d.X();
                        }
                        function15 = function3117;
                        function16 = function29;
                        r2Var2 = r2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function3118;
                        function12 = function27;
                        z11 = z13;
                        heVar2 = heVar3;
                        function18 = function26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z11 = z8;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p9
                            public final Object invoke(Object obj2, Object obj3) {
                                return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i32 = i30 | 3072;
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i32 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i37 = 65536;
                    } else {
                        i37 = 65536;
                    }
                    i32 |= i37;
                }
                i33 = i8 & 65536;
                if (i33 != 0) {
                    i32 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.R(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var119 = r2VarJ;
                            boolean z1111117 = z12;
                            he heVar111114 = heVarG;
                            s1.b bVarE117 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var119;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z1111117;
                            function32 = bVarE117;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar111114;
                        } else {
                            boolean z1111118 = z12;
                            he heVar111115 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z1111118;
                            heVar3 = heVar111115;
                            z14 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var1110 = r2VarJ;
                            boolean z1111119 = z12;
                            he heVar111116 = heVarG;
                            s1.b bVarE118 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var1110;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z1111119;
                            function32 = bVarE118;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar111116;
                        } else {
                            boolean z11111110 = z12;
                            he heVar111117 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z11111110;
                            heVar3 = heVar111117;
                            z14 = true;
                            function32 = function10;
                        }
                    }
                    composerD.J();
                    Function2<? super Composer, ? super Integer, Unit> function3119 = function28;
                    if (d.P()) {
                        d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = z14;
                    } else {
                        z15 = r19;
                    }
                    z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                    objO = composerD.O();
                    if (z16) {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text14 = ((TransformedText) objO).getText().getText();
                    y2 y2Var14 = y2.Outlined;
                    pe.Attached attached14 = new pe.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        composerD.v(1927058812);
                        composerD.t();
                        bVarE = null;
                    } else {
                        composerD.v(1927058813);
                        bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                        composerD.t();
                    }
                    int i31114 = i9 >> 9;
                    int i31115 = i36 << 21;
                    int i4116 = ((i9 << 3) & 896) | 6 | (458752 & i31114) | (3670016 & i31114) | (i31115 & 29360128) | (i31115 & 234881024) | (i31115 & 1879048192);
                    int i4117 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i31114 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function31110 = function20;
                    p2.l(y2Var14, text14, function2, attached14, bVarE, function31110, function27, function30, function31, function3119, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i4116, i4117);
                    if (d.P()) {
                        d.X();
                    }
                    function15 = function3119;
                    function16 = function29;
                    r2Var2 = r2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function31110;
                    function12 = function27;
                    z11 = z13;
                    heVar2 = heVar3;
                    function18 = function26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z11 = z8;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p9
                        public final Object invoke(Object obj2, Object obj3) {
                            return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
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
                i30 = i28 | (composerD.R(function8) ? 256 : 128);
            } else {
                i30 = i28;
            }
            i31 = i8 & 8192;
            if (i31 != 0) {
                i32 = i30;
                if ((i7 & 3072) == 0) {
                    i32 |= composerD.R(function9) ? 2048 : 1024;
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i32 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i37 = 65536;
                    } else {
                        i37 = 65536;
                    }
                    i32 |= i37;
                }
                i33 = i8 & 65536;
                if (i33 != 0) {
                    i32 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.R(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var1111 = r2VarJ;
                            boolean z11111111 = z12;
                            he heVar111118 = heVarG;
                            s1.b bVarE119 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var1111;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z11111111;
                            function32 = bVarE119;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar111118;
                        } else {
                            boolean z11111112 = z12;
                            he heVar111119 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z11111112;
                            heVar3 = heVar111119;
                            z14 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var1112 = r2VarJ;
                            boolean z11111113 = z12;
                            he heVar1111110 = heVarG;
                            s1.b bVarE1110 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var1112;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z11111113;
                            function32 = bVarE1110;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar1111110;
                        } else {
                            boolean z11111114 = z12;
                            he heVar1111111 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z11111114;
                            heVar3 = heVar1111111;
                            z14 = true;
                            function32 = function10;
                        }
                    }
                    composerD.J();
                    Function2<? super Composer, ? super Integer, Unit> function31111 = function28;
                    if (d.P()) {
                        d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = z14;
                    } else {
                        z15 = r19;
                    }
                    z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                    objO = composerD.O();
                    if (z16) {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text15 = ((TransformedText) objO).getText().getText();
                    y2 y2Var15 = y2.Outlined;
                    pe.Attached attached15 = new pe.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        composerD.v(1927058812);
                        composerD.t();
                        bVarE = null;
                    } else {
                        composerD.v(1927058813);
                        bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                        composerD.t();
                    }
                    int i31116 = i9 >> 9;
                    int i31117 = i36 << 21;
                    int i4118 = ((i9 << 3) & 896) | 6 | (458752 & i31116) | (3670016 & i31116) | (i31117 & 29360128) | (i31117 & 234881024) | (i31117 & 1879048192);
                    int i4119 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i31116 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function31112 = function20;
                    p2.l(y2Var15, text15, function2, attached15, bVarE, function31112, function27, function30, function31, function31111, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i4118, i4119);
                    if (d.P()) {
                        d.X();
                    }
                    function15 = function31111;
                    function16 = function29;
                    r2Var2 = r2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function31112;
                    function12 = function27;
                    z11 = z13;
                    heVar2 = heVar3;
                    function18 = function26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z11 = z8;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p9
                        public final Object invoke(Object obj2, Object obj3) {
                            return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i32 = i30 | 3072;
            if ((i7 & 24576) != 0) {
                if ((i8 & 16384) == 0) {
                    i12 = 16384;
                }
                i32 |= i12;
            }
            if ((i7 & 196608) != 0) {
                if ((i8 & 32768) == 0) {
                    i37 = 65536;
                } else {
                    i37 = 65536;
                }
                i32 |= i37;
            }
            i33 = i8 & 65536;
            if (i33 != 0) {
                i32 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
                if (composerD.R(function10)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i32 |= i34;
            }
            if ((i8 & 131072) != 0) {
                i32 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (composerD.changed(this)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i32 |= i35;
            }
            if ((i9 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (composerD.g(z10, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z8;
                    }
                    if (i17 != 0) {
                        function11 = null;
                    }
                    if (i19 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i21 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i23 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i26 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i29 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i31 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        heVarG = g(composerD, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 32768) != 0) {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i33 != 0) {
                        r2 r2Var1113 = r2VarJ;
                        boolean z11111115 = z12;
                        he heVar1111112 = heVarG;
                        s1.b bVarE1111 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                        r2Var3 = r2Var1113;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z13 = z11111115;
                        function32 = bVarE1111;
                        function26 = function11;
                        function30 = function22;
                        z14 = true;
                        i36 = i32;
                        heVar3 = heVar1111112;
                    } else {
                        boolean z11111116 = z12;
                        he heVar1111113 = heVarG;
                        r2Var3 = r2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z13 = z11111116;
                        heVar3 = heVar1111113;
                        z14 = true;
                        function32 = function10;
                    }
                } else {
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z8;
                    }
                    if (i17 != 0) {
                        function11 = null;
                    }
                    if (i19 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i21 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i23 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i26 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i29 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i31 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        heVarG = g(composerD, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 32768) != 0) {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i33 != 0) {
                        r2 r2Var1114 = r2VarJ;
                        boolean z11111117 = z12;
                        he heVar1111114 = heVarG;
                        s1.b bVarE1112 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                        r2Var3 = r2Var1114;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z13 = z11111117;
                        function32 = bVarE1112;
                        function26 = function11;
                        function30 = function22;
                        z14 = true;
                        i36 = i32;
                        heVar3 = heVar1111114;
                    } else {
                        boolean z11111118 = z12;
                        he heVar1111115 = heVarG;
                        r2Var3 = r2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z13 = z11111118;
                        heVar3 = heVar1111115;
                        z14 = true;
                        function32 = function10;
                    }
                }
                composerD.J();
                Function2<? super Composer, ? super Integer, Unit> function31113 = function28;
                if (d.P()) {
                    d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                if ((i9 & 14) == 4) {
                    z15 = z14;
                } else {
                    z15 = r19;
                }
                z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                objO = composerD.O();
                if (z16) {
                    obj = null;
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                } else {
                    obj = null;
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                }
                String text16 = ((TransformedText) objO).getText().getText();
                y2 y2Var16 = y2.Outlined;
                pe.Attached attached16 = new pe.Attached(false, null, null, 7, null);
                if (function26 == null) {
                    composerD.v(1927058812);
                    composerD.t();
                    bVarE = null;
                } else {
                    composerD.v(1927058813);
                    bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                    composerD.t();
                }
                int i31118 = i9 >> 9;
                int i31119 = i36 << 21;
                int i41110 = ((i9 << 3) & 896) | 6 | (458752 & i31118) | (3670016 & i31118) | (i31119 & 29360128) | (i31119 & 234881024) | (i31119 & 1879048192);
                int i41111 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i31118 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                composer2 = composerD;
                Function2<? super Composer, ? super Integer, Unit> function31114 = function20;
                p2.l(y2Var16, text16, function2, attached16, bVarE, function31114, function27, function30, function31, function31113, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i41110, i41111);
                if (d.P()) {
                    d.X();
                }
                function15 = function31113;
                function16 = function29;
                r2Var2 = r2Var3;
                function17 = function32;
                function13 = function30;
                function14 = function31;
                function19 = function31114;
                function12 = function27;
                z11 = z13;
                heVar2 = heVar3;
                function18 = function26;
            } else {
                composer2 = composerD;
                composer2.r();
                z11 = z8;
                function12 = function5;
                function13 = function6;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                heVar2 = heVar;
                r2Var2 = r2Var;
                function17 = function10;
                function18 = function11;
                function19 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.p9
                    public final Object invoke(Object obj2, Object obj3) {
                        return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        if ((i8 & 4) != 0) {
            i9 |= 384;
        } else if ((i6 & 384) == 0) {
            if (composerD.w(z6)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i9 |= i10;
        }
        if ((i8 & 8) != 0) {
            if ((i6 & 3072) == 0) {
                z9 = z7;
                if (composerD.w(z9)) {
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
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.changed(kVar)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i9 |= i14;
            }
            i15 = i8 & 64;
            if (i15 != 0) {
                i9 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.w(z8)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i9 |= i16;
            }
            i17 = i8 & 128;
            if (i17 != 0) {
                i9 |= 12582912;
                function11 = function3;
            } else {
                function11 = function3;
                if ((i6 & 12582912) == 0) {
                    if (composerD.R(function11)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i9 |= i18;
                }
            }
            i19 = i8 & 256;
            if (i19 != 0) {
                if ((i6 & 100663296) == 0) {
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
                        i30 = i28 | (composerD.R(function8) ? 256 : 128);
                    } else {
                        i30 = i28;
                    }
                    i31 = i8 & 8192;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i7 & 3072) == 0) {
                            i32 |= composerD.R(function9) ? 2048 : 1024;
                        }
                        if ((i7 & 24576) != 0) {
                            if ((i8 & 16384) == 0) {
                                i12 = 16384;
                            }
                            i32 |= i12;
                        }
                        if ((i7 & 196608) != 0) {
                            if ((i8 & 32768) == 0) {
                                i37 = 65536;
                            } else {
                                i37 = 65536;
                            }
                            i32 |= i37;
                        }
                        i33 = i8 & 65536;
                        if (i33 != 0) {
                            i32 |= 1572864;
                        } else if ((i7 & 1572864) == 0) {
                            if (composerD.R(function10)) {
                                i34 = 1048576;
                            } else {
                                i34 = 524288;
                            }
                            i32 |= i34;
                        }
                        if ((i8 & 131072) != 0) {
                            i32 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (composerD.changed(this)) {
                                i35 = 8388608;
                            } else {
                                i35 = 4194304;
                            }
                            i32 |= i35;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (composerD.g(z10, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z8;
                                }
                                if (i17 != 0) {
                                    function11 = null;
                                }
                                if (i19 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i21 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i23 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i26 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i29 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i31 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    heVarG = g(composerD, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i33 != 0) {
                                    r2 r2Var1115 = r2VarJ;
                                    boolean z11111119 = z12;
                                    he heVar1111116 = heVarG;
                                    s1.b bVarE1113 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                    r2Var3 = r2Var1115;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z13 = z11111119;
                                    function32 = bVarE1113;
                                    function26 = function11;
                                    function30 = function22;
                                    z14 = true;
                                    i36 = i32;
                                    heVar3 = heVar1111116;
                                } else {
                                    boolean z111111110 = z12;
                                    he heVar1111117 = heVarG;
                                    r2Var3 = r2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z13 = z111111110;
                                    heVar3 = heVar1111117;
                                    z14 = true;
                                    function32 = function10;
                                }
                            } else {
                                if (i15 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z8;
                                }
                                if (i17 != 0) {
                                    function11 = null;
                                }
                                if (i19 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i21 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i23 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i26 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i29 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i31 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i8 & 16384) != 0) {
                                    heVarG = g(composerD, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    heVarG = heVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    r2VarJ = r2Var;
                                }
                                if (i33 != 0) {
                                    r2 r2Var1116 = r2VarJ;
                                    boolean z111111111 = z12;
                                    he heVar1111118 = heVarG;
                                    s1.b bVarE1114 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                    r2Var3 = r2Var1116;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z13 = z111111111;
                                    function32 = bVarE1114;
                                    function26 = function11;
                                    function30 = function22;
                                    z14 = true;
                                    i36 = i32;
                                    heVar3 = heVar1111118;
                                } else {
                                    boolean z111111112 = z12;
                                    he heVar1111119 = heVarG;
                                    r2Var3 = r2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z13 = z111111112;
                                    heVar3 = heVar1111119;
                                    z14 = true;
                                    function32 = function10;
                                }
                            }
                            composerD.J();
                            Function2<? super Composer, ? super Integer, Unit> function31115 = function28;
                            if (d.P()) {
                                d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            if ((i9 & 14) == 4) {
                                z15 = z14;
                            } else {
                                z15 = r19;
                            }
                            z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                            objO = composerD.O();
                            if (z16) {
                                obj = null;
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            } else {
                                obj = null;
                                objO = e1Var.a(new e(str, null, 2, null));
                                composerD.I(objO);
                            }
                            String text17 = ((TransformedText) objO).getText().getText();
                            y2 y2Var17 = y2.Outlined;
                            pe.Attached attached17 = new pe.Attached(false, null, null, 7, null);
                            if (function26 == null) {
                                composerD.v(1927058812);
                                composerD.t();
                                bVarE = null;
                            } else {
                                composerD.v(1927058813);
                                bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                                composerD.t();
                            }
                            int i311110 = i9 >> 9;
                            int i311111 = i36 << 21;
                            int i41112 = ((i9 << 3) & 896) | 6 | (458752 & i311110) | (3670016 & i311110) | (i311111 & 29360128) | (i311111 & 234881024) | (i311111 & 1879048192);
                            int i41113 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i311110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                            composer2 = composerD;
                            Function2<? super Composer, ? super Integer, Unit> function31116 = function20;
                            p2.l(y2Var17, text17, function2, attached17, bVarE, function31116, function27, function30, function31, function31115, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i41112, i41113);
                            if (d.P()) {
                                d.X();
                            }
                            function15 = function31115;
                            function16 = function29;
                            r2Var2 = r2Var3;
                            function17 = function32;
                            function13 = function30;
                            function14 = function31;
                            function19 = function31116;
                            function12 = function27;
                            z11 = z13;
                            heVar2 = heVar3;
                            function18 = function26;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            z11 = z8;
                            function12 = function5;
                            function13 = function6;
                            function14 = function7;
                            function15 = function8;
                            function16 = function9;
                            heVar2 = heVar;
                            r2Var2 = r2Var;
                            function17 = function10;
                            function18 = function11;
                            function19 = function4;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.p9
                                public final Object invoke(Object obj2, Object obj3) {
                                    return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }
                    i32 = i30 | 3072;
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i32 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i37 = 65536;
                        } else {
                            i37 = 65536;
                        }
                        i32 |= i37;
                    }
                    i33 = i8 & 65536;
                    if (i33 != 0) {
                        i32 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
                        if (composerD.R(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var1117 = r2VarJ;
                                boolean z111111113 = z12;
                                he heVar11111110 = heVarG;
                                s1.b bVarE1115 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var1117;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z111111113;
                                function32 = bVarE1115;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar11111110;
                            } else {
                                boolean z111111114 = z12;
                                he heVar11111111 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z111111114;
                                heVar3 = heVar11111111;
                                z14 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var1118 = r2VarJ;
                                boolean z111111115 = z12;
                                he heVar11111112 = heVarG;
                                s1.b bVarE1116 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var1118;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z111111115;
                                function32 = bVarE1116;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar11111112;
                            } else {
                                boolean z111111116 = z12;
                                he heVar11111113 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z111111116;
                                heVar3 = heVar11111113;
                                z14 = true;
                                function32 = function10;
                            }
                        }
                        composerD.J();
                        Function2<? super Composer, ? super Integer, Unit> function31117 = function28;
                        if (d.P()) {
                            d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = z14;
                        } else {
                            z15 = r19;
                        }
                        z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                        objO = composerD.O();
                        if (z16) {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text18 = ((TransformedText) objO).getText().getText();
                        y2 y2Var18 = y2.Outlined;
                        pe.Attached attached18 = new pe.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            composerD.v(1927058812);
                            composerD.t();
                            bVarE = null;
                        } else {
                            composerD.v(1927058813);
                            bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                            composerD.t();
                        }
                        int i311112 = i9 >> 9;
                        int i311113 = i36 << 21;
                        int i41114 = ((i9 << 3) & 896) | 6 | (458752 & i311112) | (3670016 & i311112) | (i311113 & 29360128) | (i311113 & 234881024) | (i311113 & 1879048192);
                        int i41115 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i311112 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        composer2 = composerD;
                        Function2<? super Composer, ? super Integer, Unit> function31118 = function20;
                        p2.l(y2Var18, text18, function2, attached18, bVarE, function31118, function27, function30, function31, function31117, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i41114, i41115);
                        if (d.P()) {
                            d.X();
                        }
                        function15 = function31117;
                        function16 = function29;
                        r2Var2 = r2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function31118;
                        function12 = function27;
                        z11 = z13;
                        heVar2 = heVar3;
                        function18 = function26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z11 = z8;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p9
                            public final Object invoke(Object obj2, Object obj3) {
                                return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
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
                    i30 = i28 | (composerD.R(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= composerD.R(function9) ? 2048 : 1024;
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i32 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i37 = 65536;
                        } else {
                            i37 = 65536;
                        }
                        i32 |= i37;
                    }
                    i33 = i8 & 65536;
                    if (i33 != 0) {
                        i32 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
                        if (composerD.R(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var1119 = r2VarJ;
                                boolean z111111117 = z12;
                                he heVar11111114 = heVarG;
                                s1.b bVarE1117 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var1119;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z111111117;
                                function32 = bVarE1117;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar11111114;
                            } else {
                                boolean z111111118 = z12;
                                he heVar11111115 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z111111118;
                                heVar3 = heVar11111115;
                                z14 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var11110 = r2VarJ;
                                boolean z111111119 = z12;
                                he heVar11111116 = heVarG;
                                s1.b bVarE1118 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var11110;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z111111119;
                                function32 = bVarE1118;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar11111116;
                            } else {
                                boolean z1111111110 = z12;
                                he heVar11111117 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z1111111110;
                                heVar3 = heVar11111117;
                                z14 = true;
                                function32 = function10;
                            }
                        }
                        composerD.J();
                        Function2<? super Composer, ? super Integer, Unit> function31119 = function28;
                        if (d.P()) {
                            d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = z14;
                        } else {
                            z15 = r19;
                        }
                        z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                        objO = composerD.O();
                        if (z16) {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text19 = ((TransformedText) objO).getText().getText();
                        y2 y2Var19 = y2.Outlined;
                        pe.Attached attached19 = new pe.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            composerD.v(1927058812);
                            composerD.t();
                            bVarE = null;
                        } else {
                            composerD.v(1927058813);
                            bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                            composerD.t();
                        }
                        int i311114 = i9 >> 9;
                        int i311115 = i36 << 21;
                        int i41116 = ((i9 << 3) & 896) | 6 | (458752 & i311114) | (3670016 & i311114) | (i311115 & 29360128) | (i311115 & 234881024) | (i311115 & 1879048192);
                        int i41117 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i311114 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        composer2 = composerD;
                        Function2<? super Composer, ? super Integer, Unit> function311110 = function20;
                        p2.l(y2Var19, text19, function2, attached19, bVarE, function311110, function27, function30, function31, function31119, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i41116, i41117);
                        if (d.P()) {
                            d.X();
                        }
                        function15 = function31119;
                        function16 = function29;
                        r2Var2 = r2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function311110;
                        function12 = function27;
                        z11 = z13;
                        heVar2 = heVar3;
                        function18 = function26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z11 = z8;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p9
                            public final Object invoke(Object obj2, Object obj3) {
                                return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i32 = i30 | 3072;
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i32 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i37 = 65536;
                    } else {
                        i37 = 65536;
                    }
                    i32 |= i37;
                }
                i33 = i8 & 65536;
                if (i33 != 0) {
                    i32 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.R(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var11111 = r2VarJ;
                            boolean z1111111111 = z12;
                            he heVar11111118 = heVarG;
                            s1.b bVarE1119 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var11111;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z1111111111;
                            function32 = bVarE1119;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar11111118;
                        } else {
                            boolean z1111111112 = z12;
                            he heVar11111119 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z1111111112;
                            heVar3 = heVar11111119;
                            z14 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var11112 = r2VarJ;
                            boolean z1111111113 = z12;
                            he heVar111111110 = heVarG;
                            s1.b bVarE11110 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var11112;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z1111111113;
                            function32 = bVarE11110;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar111111110;
                        } else {
                            boolean z1111111114 = z12;
                            he heVar111111111 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z1111111114;
                            heVar3 = heVar111111111;
                            z14 = true;
                            function32 = function10;
                        }
                    }
                    composerD.J();
                    Function2<? super Composer, ? super Integer, Unit> function311111 = function28;
                    if (d.P()) {
                        d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = z14;
                    } else {
                        z15 = r19;
                    }
                    z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                    objO = composerD.O();
                    if (z16) {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text110 = ((TransformedText) objO).getText().getText();
                    y2 y2Var110 = y2.Outlined;
                    pe.Attached attached110 = new pe.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        composerD.v(1927058812);
                        composerD.t();
                        bVarE = null;
                    } else {
                        composerD.v(1927058813);
                        bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                        composerD.t();
                    }
                    int i311116 = i9 >> 9;
                    int i311117 = i36 << 21;
                    int i41118 = ((i9 << 3) & 896) | 6 | (458752 & i311116) | (3670016 & i311116) | (i311117 & 29360128) | (i311117 & 234881024) | (i311117 & 1879048192);
                    int i41119 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i311116 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function311112 = function20;
                    p2.l(y2Var110, text110, function2, attached110, bVarE, function311112, function27, function30, function31, function311111, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i41118, i41119);
                    if (d.P()) {
                        d.X();
                    }
                    function15 = function311111;
                    function16 = function29;
                    r2Var2 = r2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function311112;
                    function12 = function27;
                    z11 = z13;
                    heVar2 = heVar3;
                    function18 = function26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z11 = z8;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p9
                        public final Object invoke(Object obj2, Object obj3) {
                            return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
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
                    i30 = i28 | (composerD.R(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= composerD.R(function9) ? 2048 : 1024;
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i32 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i37 = 65536;
                        } else {
                            i37 = 65536;
                        }
                        i32 |= i37;
                    }
                    i33 = i8 & 65536;
                    if (i33 != 0) {
                        i32 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
                        if (composerD.R(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var11113 = r2VarJ;
                                boolean z1111111115 = z12;
                                he heVar111111112 = heVarG;
                                s1.b bVarE11111 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var11113;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z1111111115;
                                function32 = bVarE11111;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar111111112;
                            } else {
                                boolean z1111111116 = z12;
                                he heVar111111113 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z1111111116;
                                heVar3 = heVar111111113;
                                z14 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var11114 = r2VarJ;
                                boolean z1111111117 = z12;
                                he heVar111111114 = heVarG;
                                s1.b bVarE11112 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var11114;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z1111111117;
                                function32 = bVarE11112;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar111111114;
                            } else {
                                boolean z1111111118 = z12;
                                he heVar111111115 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z1111111118;
                                heVar3 = heVar111111115;
                                z14 = true;
                                function32 = function10;
                            }
                        }
                        composerD.J();
                        Function2<? super Composer, ? super Integer, Unit> function311113 = function28;
                        if (d.P()) {
                            d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = z14;
                        } else {
                            z15 = r19;
                        }
                        z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                        objO = composerD.O();
                        if (z16) {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text111 = ((TransformedText) objO).getText().getText();
                        y2 y2Var111 = y2.Outlined;
                        pe.Attached attached111 = new pe.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            composerD.v(1927058812);
                            composerD.t();
                            bVarE = null;
                        } else {
                            composerD.v(1927058813);
                            bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                            composerD.t();
                        }
                        int i311118 = i9 >> 9;
                        int i311119 = i36 << 21;
                        int i411110 = ((i9 << 3) & 896) | 6 | (458752 & i311118) | (3670016 & i311118) | (i311119 & 29360128) | (i311119 & 234881024) | (i311119 & 1879048192);
                        int i411111 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i311118 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        composer2 = composerD;
                        Function2<? super Composer, ? super Integer, Unit> function311114 = function20;
                        p2.l(y2Var111, text111, function2, attached111, bVarE, function311114, function27, function30, function31, function311113, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i411110, i411111);
                        if (d.P()) {
                            d.X();
                        }
                        function15 = function311113;
                        function16 = function29;
                        r2Var2 = r2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function311114;
                        function12 = function27;
                        z11 = z13;
                        heVar2 = heVar3;
                        function18 = function26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z11 = z8;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p9
                            public final Object invoke(Object obj2, Object obj3) {
                                return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i32 = i30 | 3072;
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i32 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i37 = 65536;
                    } else {
                        i37 = 65536;
                    }
                    i32 |= i37;
                }
                i33 = i8 & 65536;
                if (i33 != 0) {
                    i32 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.R(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var11115 = r2VarJ;
                            boolean z1111111119 = z12;
                            he heVar111111116 = heVarG;
                            s1.b bVarE11113 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var11115;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z1111111119;
                            function32 = bVarE11113;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar111111116;
                        } else {
                            boolean z11111111110 = z12;
                            he heVar111111117 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z11111111110;
                            heVar3 = heVar111111117;
                            z14 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var11116 = r2VarJ;
                            boolean z11111111111 = z12;
                            he heVar111111118 = heVarG;
                            s1.b bVarE11114 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var11116;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z11111111111;
                            function32 = bVarE11114;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar111111118;
                        } else {
                            boolean z11111111112 = z12;
                            he heVar111111119 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z11111111112;
                            heVar3 = heVar111111119;
                            z14 = true;
                            function32 = function10;
                        }
                    }
                    composerD.J();
                    Function2<? super Composer, ? super Integer, Unit> function311115 = function28;
                    if (d.P()) {
                        d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = z14;
                    } else {
                        z15 = r19;
                    }
                    z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                    objO = composerD.O();
                    if (z16) {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text112 = ((TransformedText) objO).getText().getText();
                    y2 y2Var112 = y2.Outlined;
                    pe.Attached attached112 = new pe.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        composerD.v(1927058812);
                        composerD.t();
                        bVarE = null;
                    } else {
                        composerD.v(1927058813);
                        bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                        composerD.t();
                    }
                    int i3111110 = i9 >> 9;
                    int i3111111 = i36 << 21;
                    int i411112 = ((i9 << 3) & 896) | 6 | (458752 & i3111110) | (3670016 & i3111110) | (i3111111 & 29360128) | (i3111111 & 234881024) | (i3111111 & 1879048192);
                    int i411113 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i3111110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function311116 = function20;
                    p2.l(y2Var112, text112, function2, attached112, bVarE, function311116, function27, function30, function31, function311115, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i411112, i411113);
                    if (d.P()) {
                        d.X();
                    }
                    function15 = function311115;
                    function16 = function29;
                    r2Var2 = r2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function311116;
                    function12 = function27;
                    z11 = z13;
                    heVar2 = heVar3;
                    function18 = function26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z11 = z8;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p9
                        public final Object invoke(Object obj2, Object obj3) {
                            return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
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
                i30 = i28 | (composerD.R(function8) ? 256 : 128);
            } else {
                i30 = i28;
            }
            i31 = i8 & 8192;
            if (i31 != 0) {
                i32 = i30;
                if ((i7 & 3072) == 0) {
                    i32 |= composerD.R(function9) ? 2048 : 1024;
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i32 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i37 = 65536;
                    } else {
                        i37 = 65536;
                    }
                    i32 |= i37;
                }
                i33 = i8 & 65536;
                if (i33 != 0) {
                    i32 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.R(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var11117 = r2VarJ;
                            boolean z11111111113 = z12;
                            he heVar1111111110 = heVarG;
                            s1.b bVarE11115 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var11117;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z11111111113;
                            function32 = bVarE11115;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar1111111110;
                        } else {
                            boolean z11111111114 = z12;
                            he heVar1111111111 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z11111111114;
                            heVar3 = heVar1111111111;
                            z14 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var11118 = r2VarJ;
                            boolean z11111111115 = z12;
                            he heVar1111111112 = heVarG;
                            s1.b bVarE11116 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var11118;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z11111111115;
                            function32 = bVarE11116;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar1111111112;
                        } else {
                            boolean z11111111116 = z12;
                            he heVar1111111113 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z11111111116;
                            heVar3 = heVar1111111113;
                            z14 = true;
                            function32 = function10;
                        }
                    }
                    composerD.J();
                    Function2<? super Composer, ? super Integer, Unit> function311117 = function28;
                    if (d.P()) {
                        d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = z14;
                    } else {
                        z15 = r19;
                    }
                    z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                    objO = composerD.O();
                    if (z16) {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text113 = ((TransformedText) objO).getText().getText();
                    y2 y2Var113 = y2.Outlined;
                    pe.Attached attached113 = new pe.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        composerD.v(1927058812);
                        composerD.t();
                        bVarE = null;
                    } else {
                        composerD.v(1927058813);
                        bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                        composerD.t();
                    }
                    int i3111112 = i9 >> 9;
                    int i3111113 = i36 << 21;
                    int i411114 = ((i9 << 3) & 896) | 6 | (458752 & i3111112) | (3670016 & i3111112) | (i3111113 & 29360128) | (i3111113 & 234881024) | (i3111113 & 1879048192);
                    int i411115 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i3111112 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function311118 = function20;
                    p2.l(y2Var113, text113, function2, attached113, bVarE, function311118, function27, function30, function31, function311117, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i411114, i411115);
                    if (d.P()) {
                        d.X();
                    }
                    function15 = function311117;
                    function16 = function29;
                    r2Var2 = r2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function311118;
                    function12 = function27;
                    z11 = z13;
                    heVar2 = heVar3;
                    function18 = function26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z11 = z8;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p9
                        public final Object invoke(Object obj2, Object obj3) {
                            return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i32 = i30 | 3072;
            if ((i7 & 24576) != 0) {
                if ((i8 & 16384) == 0) {
                    i12 = 16384;
                }
                i32 |= i12;
            }
            if ((i7 & 196608) != 0) {
                if ((i8 & 32768) == 0) {
                    i37 = 65536;
                } else {
                    i37 = 65536;
                }
                i32 |= i37;
            }
            i33 = i8 & 65536;
            if (i33 != 0) {
                i32 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
                if (composerD.R(function10)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i32 |= i34;
            }
            if ((i8 & 131072) != 0) {
                i32 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (composerD.changed(this)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i32 |= i35;
            }
            if ((i9 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (composerD.g(z10, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z8;
                    }
                    if (i17 != 0) {
                        function11 = null;
                    }
                    if (i19 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i21 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i23 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i26 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i29 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i31 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        heVarG = g(composerD, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 32768) != 0) {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i33 != 0) {
                        r2 r2Var11119 = r2VarJ;
                        boolean z11111111117 = z12;
                        he heVar1111111114 = heVarG;
                        s1.b bVarE11117 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                        r2Var3 = r2Var11119;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z13 = z11111111117;
                        function32 = bVarE11117;
                        function26 = function11;
                        function30 = function22;
                        z14 = true;
                        i36 = i32;
                        heVar3 = heVar1111111114;
                    } else {
                        boolean z11111111118 = z12;
                        he heVar1111111115 = heVarG;
                        r2Var3 = r2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z13 = z11111111118;
                        heVar3 = heVar1111111115;
                        z14 = true;
                        function32 = function10;
                    }
                } else {
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z8;
                    }
                    if (i17 != 0) {
                        function11 = null;
                    }
                    if (i19 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i21 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i23 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i26 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i29 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i31 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        heVarG = g(composerD, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 32768) != 0) {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i33 != 0) {
                        r2 r2Var111110 = r2VarJ;
                        boolean z11111111119 = z12;
                        he heVar1111111116 = heVarG;
                        s1.b bVarE11118 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                        r2Var3 = r2Var111110;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z13 = z11111111119;
                        function32 = bVarE11118;
                        function26 = function11;
                        function30 = function22;
                        z14 = true;
                        i36 = i32;
                        heVar3 = heVar1111111116;
                    } else {
                        boolean z111111111110 = z12;
                        he heVar1111111117 = heVarG;
                        r2Var3 = r2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z13 = z111111111110;
                        heVar3 = heVar1111111117;
                        z14 = true;
                        function32 = function10;
                    }
                }
                composerD.J();
                Function2<? super Composer, ? super Integer, Unit> function311119 = function28;
                if (d.P()) {
                    d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                if ((i9 & 14) == 4) {
                    z15 = z14;
                } else {
                    z15 = r19;
                }
                z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                objO = composerD.O();
                if (z16) {
                    obj = null;
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                } else {
                    obj = null;
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                }
                String text114 = ((TransformedText) objO).getText().getText();
                y2 y2Var114 = y2.Outlined;
                pe.Attached attached114 = new pe.Attached(false, null, null, 7, null);
                if (function26 == null) {
                    composerD.v(1927058812);
                    composerD.t();
                    bVarE = null;
                } else {
                    composerD.v(1927058813);
                    bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                    composerD.t();
                }
                int i3111114 = i9 >> 9;
                int i3111115 = i36 << 21;
                int i411116 = ((i9 << 3) & 896) | 6 | (458752 & i3111114) | (3670016 & i3111114) | (i3111115 & 29360128) | (i3111115 & 234881024) | (i3111115 & 1879048192);
                int i411117 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i3111114 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                composer2 = composerD;
                Function2<? super Composer, ? super Integer, Unit> function3111110 = function20;
                p2.l(y2Var114, text114, function2, attached114, bVarE, function3111110, function27, function30, function31, function311119, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i411116, i411117);
                if (d.P()) {
                    d.X();
                }
                function15 = function311119;
                function16 = function29;
                r2Var2 = r2Var3;
                function17 = function32;
                function13 = function30;
                function14 = function31;
                function19 = function3111110;
                function12 = function27;
                z11 = z13;
                heVar2 = heVar3;
                function18 = function26;
            } else {
                composer2 = composerD;
                composer2.r();
                z11 = z8;
                function12 = function5;
                function13 = function6;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                heVar2 = heVar;
                r2Var2 = r2Var;
                function17 = function10;
                function18 = function11;
                function19 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.p9
                    public final Object invoke(Object obj2, Object obj3) {
                        return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        z9 = z7;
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
            i9 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (composerD.changed(kVar)) {
                i14 = 131072;
            } else {
                i14 = 65536;
            }
            i9 |= i14;
        }
        i15 = i8 & 64;
        if (i15 != 0) {
            i9 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.w(z8)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i9 |= i16;
        }
        i17 = i8 & 128;
        if (i17 != 0) {
            i9 |= 12582912;
            function11 = function3;
        } else {
            function11 = function3;
            if ((i6 & 12582912) == 0) {
                if (composerD.R(function11)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i9 |= i18;
            }
        }
        i19 = i8 & 256;
        if (i19 != 0) {
            if ((i6 & 100663296) == 0) {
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
                    i30 = i28 | (composerD.R(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= composerD.R(function9) ? 2048 : 1024;
                    }
                    if ((i7 & 24576) != 0) {
                        if ((i8 & 16384) == 0) {
                            i12 = 16384;
                        }
                        i32 |= i12;
                    }
                    if ((i7 & 196608) != 0) {
                        if ((i8 & 32768) == 0) {
                            i37 = 65536;
                        } else {
                            i37 = 65536;
                        }
                        i32 |= i37;
                    }
                    i33 = i8 & 65536;
                    if (i33 != 0) {
                        i32 |= 1572864;
                    } else if ((i7 & 1572864) == 0) {
                        if (composerD.R(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (composerD.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (composerD.g(z10, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var111111 = r2VarJ;
                                boolean z111111111111 = z12;
                                he heVar1111111118 = heVarG;
                                s1.b bVarE11119 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var111111;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z111111111111;
                                function32 = bVarE11119;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar1111111118;
                            } else {
                                boolean z111111111112 = z12;
                                he heVar1111111119 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z111111111112;
                                heVar3 = heVar1111111119;
                                z14 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z12 = false;
                            } else {
                                z12 = z8;
                            }
                            if (i17 != 0) {
                                function11 = null;
                            }
                            if (i19 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i21 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i23 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i26 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i29 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i31 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i8 & 16384) != 0) {
                                heVarG = g(composerD, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                heVarG = heVar;
                            }
                            if ((i8 & 32768) != 0) {
                                r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                r2VarJ = r2Var;
                            }
                            if (i33 != 0) {
                                r2 r2Var111112 = r2VarJ;
                                boolean z111111111113 = z12;
                                he heVar11111111110 = heVarG;
                                s1.b bVarE111110 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                                r2Var3 = r2Var111112;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z13 = z111111111113;
                                function32 = bVarE111110;
                                function26 = function11;
                                function30 = function22;
                                z14 = true;
                                i36 = i32;
                                heVar3 = heVar11111111110;
                            } else {
                                boolean z111111111114 = z12;
                                he heVar11111111111 = heVarG;
                                r2Var3 = r2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z13 = z111111111114;
                                heVar3 = heVar11111111111;
                                z14 = true;
                                function32 = function10;
                            }
                        }
                        composerD.J();
                        Function2<? super Composer, ? super Integer, Unit> function3111111 = function28;
                        if (d.P()) {
                            d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z15 = z14;
                        } else {
                            z15 = r19;
                        }
                        z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                        objO = composerD.O();
                        if (z16) {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        } else {
                            obj = null;
                            objO = e1Var.a(new e(str, null, 2, null));
                            composerD.I(objO);
                        }
                        String text115 = ((TransformedText) objO).getText().getText();
                        y2 y2Var115 = y2.Outlined;
                        pe.Attached attached115 = new pe.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            composerD.v(1927058812);
                            composerD.t();
                            bVarE = null;
                        } else {
                            composerD.v(1927058813);
                            bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                            composerD.t();
                        }
                        int i3111116 = i9 >> 9;
                        int i3111117 = i36 << 21;
                        int i411118 = ((i9 << 3) & 896) | 6 | (458752 & i3111116) | (3670016 & i3111116) | (i3111117 & 29360128) | (i3111117 & 234881024) | (i3111117 & 1879048192);
                        int i411119 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i3111116 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        composer2 = composerD;
                        Function2<? super Composer, ? super Integer, Unit> function3111112 = function20;
                        p2.l(y2Var115, text115, function2, attached115, bVarE, function3111112, function27, function30, function31, function3111111, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i411118, i411119);
                        if (d.P()) {
                            d.X();
                        }
                        function15 = function3111111;
                        function16 = function29;
                        r2Var2 = r2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function3111112;
                        function12 = function27;
                        z11 = z13;
                        heVar2 = heVar3;
                        function18 = function26;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z11 = z8;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        heVar2 = heVar;
                        r2Var2 = r2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.p9
                            public final Object invoke(Object obj2, Object obj3) {
                                return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i32 = i30 | 3072;
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i32 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i37 = 65536;
                    } else {
                        i37 = 65536;
                    }
                    i32 |= i37;
                }
                i33 = i8 & 65536;
                if (i33 != 0) {
                    i32 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.R(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var111113 = r2VarJ;
                            boolean z111111111115 = z12;
                            he heVar11111111112 = heVarG;
                            s1.b bVarE111111 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var111113;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z111111111115;
                            function32 = bVarE111111;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar11111111112;
                        } else {
                            boolean z111111111116 = z12;
                            he heVar11111111113 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z111111111116;
                            heVar3 = heVar11111111113;
                            z14 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var111114 = r2VarJ;
                            boolean z111111111117 = z12;
                            he heVar11111111114 = heVarG;
                            s1.b bVarE111112 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var111114;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z111111111117;
                            function32 = bVarE111112;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar11111111114;
                        } else {
                            boolean z111111111118 = z12;
                            he heVar11111111115 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z111111111118;
                            heVar3 = heVar11111111115;
                            z14 = true;
                            function32 = function10;
                        }
                    }
                    composerD.J();
                    Function2<? super Composer, ? super Integer, Unit> function3111113 = function28;
                    if (d.P()) {
                        d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = z14;
                    } else {
                        z15 = r19;
                    }
                    z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                    objO = composerD.O();
                    if (z16) {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text116 = ((TransformedText) objO).getText().getText();
                    y2 y2Var116 = y2.Outlined;
                    pe.Attached attached116 = new pe.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        composerD.v(1927058812);
                        composerD.t();
                        bVarE = null;
                    } else {
                        composerD.v(1927058813);
                        bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                        composerD.t();
                    }
                    int i3111118 = i9 >> 9;
                    int i3111119 = i36 << 21;
                    int i4111110 = ((i9 << 3) & 896) | 6 | (458752 & i3111118) | (3670016 & i3111118) | (i3111119 & 29360128) | (i3111119 & 234881024) | (i3111119 & 1879048192);
                    int i4111111 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i3111118 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function3111114 = function20;
                    p2.l(y2Var116, text116, function2, attached116, bVarE, function3111114, function27, function30, function31, function3111113, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i4111110, i4111111);
                    if (d.P()) {
                        d.X();
                    }
                    function15 = function3111113;
                    function16 = function29;
                    r2Var2 = r2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function3111114;
                    function12 = function27;
                    z11 = z13;
                    heVar2 = heVar3;
                    function18 = function26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z11 = z8;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p9
                        public final Object invoke(Object obj2, Object obj3) {
                            return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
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
                i30 = i28 | (composerD.R(function8) ? 256 : 128);
            } else {
                i30 = i28;
            }
            i31 = i8 & 8192;
            if (i31 != 0) {
                i32 = i30;
                if ((i7 & 3072) == 0) {
                    i32 |= composerD.R(function9) ? 2048 : 1024;
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i32 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i37 = 65536;
                    } else {
                        i37 = 65536;
                    }
                    i32 |= i37;
                }
                i33 = i8 & 65536;
                if (i33 != 0) {
                    i32 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.R(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var111115 = r2VarJ;
                            boolean z111111111119 = z12;
                            he heVar11111111116 = heVarG;
                            s1.b bVarE111113 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var111115;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z111111111119;
                            function32 = bVarE111113;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar11111111116;
                        } else {
                            boolean z1111111111110 = z12;
                            he heVar11111111117 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z1111111111110;
                            heVar3 = heVar11111111117;
                            z14 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var111116 = r2VarJ;
                            boolean z1111111111111 = z12;
                            he heVar11111111118 = heVarG;
                            s1.b bVarE111114 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var111116;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z1111111111111;
                            function32 = bVarE111114;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar11111111118;
                        } else {
                            boolean z1111111111112 = z12;
                            he heVar11111111119 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z1111111111112;
                            heVar3 = heVar11111111119;
                            z14 = true;
                            function32 = function10;
                        }
                    }
                    composerD.J();
                    Function2<? super Composer, ? super Integer, Unit> function3111115 = function28;
                    if (d.P()) {
                        d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = z14;
                    } else {
                        z15 = r19;
                    }
                    z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                    objO = composerD.O();
                    if (z16) {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text117 = ((TransformedText) objO).getText().getText();
                    y2 y2Var117 = y2.Outlined;
                    pe.Attached attached117 = new pe.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        composerD.v(1927058812);
                        composerD.t();
                        bVarE = null;
                    } else {
                        composerD.v(1927058813);
                        bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                        composerD.t();
                    }
                    int i31111110 = i9 >> 9;
                    int i31111111 = i36 << 21;
                    int i4111112 = ((i9 << 3) & 896) | 6 | (458752 & i31111110) | (3670016 & i31111110) | (i31111111 & 29360128) | (i31111111 & 234881024) | (i31111111 & 1879048192);
                    int i4111113 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i31111110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function3111116 = function20;
                    p2.l(y2Var117, text117, function2, attached117, bVarE, function3111116, function27, function30, function31, function3111115, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i4111112, i4111113);
                    if (d.P()) {
                        d.X();
                    }
                    function15 = function3111115;
                    function16 = function29;
                    r2Var2 = r2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function3111116;
                    function12 = function27;
                    z11 = z13;
                    heVar2 = heVar3;
                    function18 = function26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z11 = z8;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p9
                        public final Object invoke(Object obj2, Object obj3) {
                            return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i32 = i30 | 3072;
            if ((i7 & 24576) != 0) {
                if ((i8 & 16384) == 0) {
                    i12 = 16384;
                }
                i32 |= i12;
            }
            if ((i7 & 196608) != 0) {
                if ((i8 & 32768) == 0) {
                    i37 = 65536;
                } else {
                    i37 = 65536;
                }
                i32 |= i37;
            }
            i33 = i8 & 65536;
            if (i33 != 0) {
                i32 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
                if (composerD.R(function10)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i32 |= i34;
            }
            if ((i8 & 131072) != 0) {
                i32 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (composerD.changed(this)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i32 |= i35;
            }
            if ((i9 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (composerD.g(z10, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z8;
                    }
                    if (i17 != 0) {
                        function11 = null;
                    }
                    if (i19 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i21 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i23 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i26 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i29 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i31 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        heVarG = g(composerD, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 32768) != 0) {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i33 != 0) {
                        r2 r2Var111117 = r2VarJ;
                        boolean z1111111111113 = z12;
                        he heVar111111111110 = heVarG;
                        s1.b bVarE111115 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                        r2Var3 = r2Var111117;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z13 = z1111111111113;
                        function32 = bVarE111115;
                        function26 = function11;
                        function30 = function22;
                        z14 = true;
                        i36 = i32;
                        heVar3 = heVar111111111110;
                    } else {
                        boolean z1111111111114 = z12;
                        he heVar111111111111 = heVarG;
                        r2Var3 = r2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z13 = z1111111111114;
                        heVar3 = heVar111111111111;
                        z14 = true;
                        function32 = function10;
                    }
                } else {
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z8;
                    }
                    if (i17 != 0) {
                        function11 = null;
                    }
                    if (i19 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i21 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i23 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i26 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i29 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i31 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        heVarG = g(composerD, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 32768) != 0) {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i33 != 0) {
                        r2 r2Var111118 = r2VarJ;
                        boolean z1111111111115 = z12;
                        he heVar111111111112 = heVarG;
                        s1.b bVarE111116 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                        r2Var3 = r2Var111118;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z13 = z1111111111115;
                        function32 = bVarE111116;
                        function26 = function11;
                        function30 = function22;
                        z14 = true;
                        i36 = i32;
                        heVar3 = heVar111111111112;
                    } else {
                        boolean z1111111111116 = z12;
                        he heVar111111111113 = heVarG;
                        r2Var3 = r2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z13 = z1111111111116;
                        heVar3 = heVar111111111113;
                        z14 = true;
                        function32 = function10;
                    }
                }
                composerD.J();
                Function2<? super Composer, ? super Integer, Unit> function3111117 = function28;
                if (d.P()) {
                    d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                if ((i9 & 14) == 4) {
                    z15 = z14;
                } else {
                    z15 = r19;
                }
                z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                objO = composerD.O();
                if (z16) {
                    obj = null;
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                } else {
                    obj = null;
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                }
                String text118 = ((TransformedText) objO).getText().getText();
                y2 y2Var118 = y2.Outlined;
                pe.Attached attached118 = new pe.Attached(false, null, null, 7, null);
                if (function26 == null) {
                    composerD.v(1927058812);
                    composerD.t();
                    bVarE = null;
                } else {
                    composerD.v(1927058813);
                    bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                    composerD.t();
                }
                int i31111112 = i9 >> 9;
                int i31111113 = i36 << 21;
                int i4111114 = ((i9 << 3) & 896) | 6 | (458752 & i31111112) | (3670016 & i31111112) | (i31111113 & 29360128) | (i31111113 & 234881024) | (i31111113 & 1879048192);
                int i4111115 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i31111112 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                composer2 = composerD;
                Function2<? super Composer, ? super Integer, Unit> function3111118 = function20;
                p2.l(y2Var118, text118, function2, attached118, bVarE, function3111118, function27, function30, function31, function3111117, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i4111114, i4111115);
                if (d.P()) {
                    d.X();
                }
                function15 = function3111117;
                function16 = function29;
                r2Var2 = r2Var3;
                function17 = function32;
                function13 = function30;
                function14 = function31;
                function19 = function3111118;
                function12 = function27;
                z11 = z13;
                heVar2 = heVar3;
                function18 = function26;
            } else {
                composer2 = composerD;
                composer2.r();
                z11 = z8;
                function12 = function5;
                function13 = function6;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                heVar2 = heVar;
                r2Var2 = r2Var;
                function17 = function10;
                function18 = function11;
                function19 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.p9
                    public final Object invoke(Object obj2, Object obj3) {
                        return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i9 |= 100663296;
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
                i30 = i28 | (composerD.R(function8) ? 256 : 128);
            } else {
                i30 = i28;
            }
            i31 = i8 & 8192;
            if (i31 != 0) {
                i32 = i30;
                if ((i7 & 3072) == 0) {
                    i32 |= composerD.R(function9) ? 2048 : 1024;
                }
                if ((i7 & 24576) != 0) {
                    if ((i8 & 16384) == 0) {
                        i12 = 16384;
                    }
                    i32 |= i12;
                }
                if ((i7 & 196608) != 0) {
                    if ((i8 & 32768) == 0) {
                        i37 = 65536;
                    } else {
                        i37 = 65536;
                    }
                    i32 |= i37;
                }
                i33 = i8 & 65536;
                if (i33 != 0) {
                    i32 |= 1572864;
                } else if ((i7 & 1572864) == 0) {
                    if (composerD.R(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (composerD.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (composerD.g(z10, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var111119 = r2VarJ;
                            boolean z1111111111117 = z12;
                            he heVar111111111114 = heVarG;
                            s1.b bVarE111117 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var111119;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z1111111111117;
                            function32 = bVarE111117;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar111111111114;
                        } else {
                            boolean z1111111111118 = z12;
                            he heVar111111111115 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z1111111111118;
                            heVar3 = heVar111111111115;
                            z14 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z12 = false;
                        } else {
                            z12 = z8;
                        }
                        if (i17 != 0) {
                            function11 = null;
                        }
                        if (i19 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i21 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i23 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i26 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i29 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i31 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i8 & 16384) != 0) {
                            heVarG = g(composerD, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            heVarG = heVar;
                        }
                        if ((i8 & 32768) != 0) {
                            r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            r2VarJ = r2Var;
                        }
                        if (i33 != 0) {
                            r2 r2Var1111110 = r2VarJ;
                            boolean z1111111111119 = z12;
                            he heVar111111111116 = heVarG;
                            s1.b bVarE111118 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                            r2Var3 = r2Var1111110;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z13 = z1111111111119;
                            function32 = bVarE111118;
                            function26 = function11;
                            function30 = function22;
                            z14 = true;
                            i36 = i32;
                            heVar3 = heVar111111111116;
                        } else {
                            boolean z11111111111110 = z12;
                            he heVar111111111117 = heVarG;
                            r2Var3 = r2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z13 = z11111111111110;
                            heVar3 = heVar111111111117;
                            z14 = true;
                            function32 = function10;
                        }
                    }
                    composerD.J();
                    Function2<? super Composer, ? super Integer, Unit> function3111119 = function28;
                    if (d.P()) {
                        d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z15 = z14;
                    } else {
                        z15 = r19;
                    }
                    z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                    objO = composerD.O();
                    if (z16) {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    } else {
                        obj = null;
                        objO = e1Var.a(new e(str, null, 2, null));
                        composerD.I(objO);
                    }
                    String text119 = ((TransformedText) objO).getText().getText();
                    y2 y2Var119 = y2.Outlined;
                    pe.Attached attached119 = new pe.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        composerD.v(1927058812);
                        composerD.t();
                        bVarE = null;
                    } else {
                        composerD.v(1927058813);
                        bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                        composerD.t();
                    }
                    int i31111114 = i9 >> 9;
                    int i31111115 = i36 << 21;
                    int i4111116 = ((i9 << 3) & 896) | 6 | (458752 & i31111114) | (3670016 & i31111114) | (i31111115 & 29360128) | (i31111115 & 234881024) | (i31111115 & 1879048192);
                    int i4111117 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i31111114 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    composer2 = composerD;
                    Function2<? super Composer, ? super Integer, Unit> function31111110 = function20;
                    p2.l(y2Var119, text119, function2, attached119, bVarE, function31111110, function27, function30, function31, function3111119, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i4111116, i4111117);
                    if (d.P()) {
                        d.X();
                    }
                    function15 = function3111119;
                    function16 = function29;
                    r2Var2 = r2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function31111110;
                    function12 = function27;
                    z11 = z13;
                    heVar2 = heVar3;
                    function18 = function26;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z11 = z8;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    heVar2 = heVar;
                    r2Var2 = r2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.p9
                        public final Object invoke(Object obj2, Object obj3) {
                            return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i32 = i30 | 3072;
            if ((i7 & 24576) != 0) {
                if ((i8 & 16384) == 0) {
                    i12 = 16384;
                }
                i32 |= i12;
            }
            if ((i7 & 196608) != 0) {
                if ((i8 & 32768) == 0) {
                    i37 = 65536;
                } else {
                    i37 = 65536;
                }
                i32 |= i37;
            }
            i33 = i8 & 65536;
            if (i33 != 0) {
                i32 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
                if (composerD.R(function10)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i32 |= i34;
            }
            if ((i8 & 131072) != 0) {
                i32 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (composerD.changed(this)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i32 |= i35;
            }
            if ((i9 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (composerD.g(z10, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z8;
                    }
                    if (i17 != 0) {
                        function11 = null;
                    }
                    if (i19 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i21 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i23 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i26 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i29 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i31 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        heVarG = g(composerD, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 32768) != 0) {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i33 != 0) {
                        r2 r2Var1111111 = r2VarJ;
                        boolean z11111111111111 = z12;
                        he heVar111111111118 = heVarG;
                        s1.b bVarE111119 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                        r2Var3 = r2Var1111111;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z13 = z11111111111111;
                        function32 = bVarE111119;
                        function26 = function11;
                        function30 = function22;
                        z14 = true;
                        i36 = i32;
                        heVar3 = heVar111111111118;
                    } else {
                        boolean z11111111111112 = z12;
                        he heVar111111111119 = heVarG;
                        r2Var3 = r2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z13 = z11111111111112;
                        heVar3 = heVar111111111119;
                        z14 = true;
                        function32 = function10;
                    }
                } else {
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z8;
                    }
                    if (i17 != 0) {
                        function11 = null;
                    }
                    if (i19 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i21 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i23 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i26 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i29 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i31 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        heVarG = g(composerD, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 32768) != 0) {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i33 != 0) {
                        r2 r2Var1111112 = r2VarJ;
                        boolean z11111111111113 = z12;
                        he heVar1111111111110 = heVarG;
                        s1.b bVarE1111110 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                        r2Var3 = r2Var1111112;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z13 = z11111111111113;
                        function32 = bVarE1111110;
                        function26 = function11;
                        function30 = function22;
                        z14 = true;
                        i36 = i32;
                        heVar3 = heVar1111111111110;
                    } else {
                        boolean z11111111111114 = z12;
                        he heVar1111111111111 = heVarG;
                        r2Var3 = r2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z13 = z11111111111114;
                        heVar3 = heVar1111111111111;
                        z14 = true;
                        function32 = function10;
                    }
                }
                composerD.J();
                Function2<? super Composer, ? super Integer, Unit> function31111111 = function28;
                if (d.P()) {
                    d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                if ((i9 & 14) == 4) {
                    z15 = z14;
                } else {
                    z15 = r19;
                }
                z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                objO = composerD.O();
                if (z16) {
                    obj = null;
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                } else {
                    obj = null;
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                }
                String text1110 = ((TransformedText) objO).getText().getText();
                y2 y2Var1110 = y2.Outlined;
                pe.Attached attached1110 = new pe.Attached(false, null, null, 7, null);
                if (function26 == null) {
                    composerD.v(1927058812);
                    composerD.t();
                    bVarE = null;
                } else {
                    composerD.v(1927058813);
                    bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                    composerD.t();
                }
                int i31111116 = i9 >> 9;
                int i31111117 = i36 << 21;
                int i4111118 = ((i9 << 3) & 896) | 6 | (458752 & i31111116) | (3670016 & i31111116) | (i31111117 & 29360128) | (i31111117 & 234881024) | (i31111117 & 1879048192);
                int i4111119 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i31111116 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                composer2 = composerD;
                Function2<? super Composer, ? super Integer, Unit> function31111112 = function20;
                p2.l(y2Var1110, text1110, function2, attached1110, bVarE, function31111112, function27, function30, function31, function31111111, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i4111118, i4111119);
                if (d.P()) {
                    d.X();
                }
                function15 = function31111111;
                function16 = function29;
                r2Var2 = r2Var3;
                function17 = function32;
                function13 = function30;
                function14 = function31;
                function19 = function31111112;
                function12 = function27;
                z11 = z13;
                heVar2 = heVar3;
                function18 = function26;
            } else {
                composer2 = composerD;
                composer2.r();
                z11 = z8;
                function12 = function5;
                function13 = function6;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                heVar2 = heVar;
                r2Var2 = r2Var;
                function17 = function10;
                function18 = function11;
                function19 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.p9
                    public final Object invoke(Object obj2, Object obj3) {
                        return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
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
            i30 = i28 | (composerD.R(function8) ? 256 : 128);
        } else {
            i30 = i28;
        }
        i31 = i8 & 8192;
        if (i31 != 0) {
            i32 = i30;
            if ((i7 & 3072) == 0) {
                i32 |= composerD.R(function9) ? 2048 : 1024;
            }
            if ((i7 & 24576) != 0) {
                if ((i8 & 16384) == 0) {
                    i12 = 16384;
                }
                i32 |= i12;
            }
            if ((i7 & 196608) != 0) {
                if ((i8 & 32768) == 0) {
                    i37 = 65536;
                } else {
                    i37 = 65536;
                }
                i32 |= i37;
            }
            i33 = i8 & 65536;
            if (i33 != 0) {
                i32 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
                if (composerD.R(function10)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i32 |= i34;
            }
            if ((i8 & 131072) != 0) {
                i32 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (composerD.changed(this)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i32 |= i35;
            }
            if ((i9 & 306783379) == 306783378) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (composerD.g(z10, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z8;
                    }
                    if (i17 != 0) {
                        function11 = null;
                    }
                    if (i19 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i21 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i23 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i26 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i29 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i31 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        heVarG = g(composerD, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 32768) != 0) {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i33 != 0) {
                        r2 r2Var1111113 = r2VarJ;
                        boolean z11111111111115 = z12;
                        he heVar1111111111112 = heVarG;
                        s1.b bVarE1111111 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                        r2Var3 = r2Var1111113;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z13 = z11111111111115;
                        function32 = bVarE1111111;
                        function26 = function11;
                        function30 = function22;
                        z14 = true;
                        i36 = i32;
                        heVar3 = heVar1111111111112;
                    } else {
                        boolean z11111111111116 = z12;
                        he heVar1111111111113 = heVarG;
                        r2Var3 = r2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z13 = z11111111111116;
                        heVar3 = heVar1111111111113;
                        z14 = true;
                        function32 = function10;
                    }
                } else {
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z8;
                    }
                    if (i17 != 0) {
                        function11 = null;
                    }
                    if (i19 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i21 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i23 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i26 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i29 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i31 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i8 & 16384) != 0) {
                        heVarG = g(composerD, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        heVarG = heVar;
                    }
                    if ((i8 & 32768) != 0) {
                        r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        r2VarJ = r2Var;
                    }
                    if (i33 != 0) {
                        r2 r2Var1111114 = r2VarJ;
                        boolean z11111111111117 = z12;
                        he heVar1111111111114 = heVarG;
                        s1.b bVarE1111112 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                        r2Var3 = r2Var1111114;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z13 = z11111111111117;
                        function32 = bVarE1111112;
                        function26 = function11;
                        function30 = function22;
                        z14 = true;
                        i36 = i32;
                        heVar3 = heVar1111111111114;
                    } else {
                        boolean z11111111111118 = z12;
                        he heVar1111111111115 = heVarG;
                        r2Var3 = r2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z13 = z11111111111118;
                        heVar3 = heVar1111111111115;
                        z14 = true;
                        function32 = function10;
                    }
                }
                composerD.J();
                Function2<? super Composer, ? super Integer, Unit> function31111113 = function28;
                if (d.P()) {
                    d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                if ((i9 & 14) == 4) {
                    z15 = z14;
                } else {
                    z15 = r19;
                }
                z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
                objO = composerD.O();
                if (z16) {
                    obj = null;
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                } else {
                    obj = null;
                    objO = e1Var.a(new e(str, null, 2, null));
                    composerD.I(objO);
                }
                String text1111 = ((TransformedText) objO).getText().getText();
                y2 y2Var1111 = y2.Outlined;
                pe.Attached attached1111 = new pe.Attached(false, null, null, 7, null);
                if (function26 == null) {
                    composerD.v(1927058812);
                    composerD.t();
                    bVarE = null;
                } else {
                    composerD.v(1927058813);
                    bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                    composerD.t();
                }
                int i31111118 = i9 >> 9;
                int i31111119 = i36 << 21;
                int i41111110 = ((i9 << 3) & 896) | 6 | (458752 & i31111118) | (3670016 & i31111118) | (i31111119 & 29360128) | (i31111119 & 234881024) | (i31111119 & 1879048192);
                int i41111111 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i31111118 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                composer2 = composerD;
                Function2<? super Composer, ? super Integer, Unit> function31111114 = function20;
                p2.l(y2Var1111, text1111, function2, attached1111, bVarE, function31111114, function27, function30, function31, function31111113, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i41111110, i41111111);
                if (d.P()) {
                    d.X();
                }
                function15 = function31111113;
                function16 = function29;
                r2Var2 = r2Var3;
                function17 = function32;
                function13 = function30;
                function14 = function31;
                function19 = function31111114;
                function12 = function27;
                z11 = z13;
                heVar2 = heVar3;
                function18 = function26;
            } else {
                composer2 = composerD;
                composer2.r();
                z11 = z8;
                function12 = function5;
                function13 = function6;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                heVar2 = heVar;
                r2Var2 = r2Var;
                function17 = function10;
                function18 = function11;
                function19 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.p9
                    public final Object invoke(Object obj2, Object obj3) {
                        return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i32 = i30 | 3072;
        if ((i7 & 24576) != 0) {
            if ((i8 & 16384) == 0) {
                i12 = 16384;
            }
            i32 |= i12;
        }
        if ((i7 & 196608) != 0) {
            if ((i8 & 32768) == 0) {
                i37 = 65536;
            } else {
                i37 = 65536;
            }
            i32 |= i37;
        }
        i33 = i8 & 65536;
        if (i33 != 0) {
            i32 |= 1572864;
        } else if ((i7 & 1572864) == 0) {
            if (composerD.R(function10)) {
                i34 = 1048576;
            } else {
                i34 = 524288;
            }
            i32 |= i34;
        }
        if ((i8 & 131072) != 0) {
            i32 |= 12582912;
        } else if ((i7 & 12582912) == 0) {
            if (composerD.changed(this)) {
                i35 = 8388608;
            } else {
                i35 = 4194304;
            }
            i32 |= i35;
        }
        if ((i9 & 306783379) == 306783378) {
            z10 = true;
        } else {
            z10 = true;
        }
        if (composerD.g(z10, i9 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i15 != 0) {
                    z12 = false;
                } else {
                    z12 = z8;
                }
                if (i17 != 0) {
                    function11 = null;
                }
                if (i19 != 0) {
                    function20 = null;
                } else {
                    function20 = function4;
                }
                if (i21 != 0) {
                    function21 = null;
                } else {
                    function21 = function5;
                }
                if (i23 != 0) {
                    function22 = null;
                } else {
                    function22 = function6;
                }
                if (i26 != 0) {
                    function23 = null;
                } else {
                    function23 = function7;
                }
                if (i29 != 0) {
                    function24 = null;
                } else {
                    function24 = function8;
                }
                if (i31 != 0) {
                    function25 = null;
                } else {
                    function25 = function9;
                }
                if ((i8 & 16384) != 0) {
                    heVarG = g(composerD, (i32 >> 21) & 14);
                    i32 &= -57345;
                } else {
                    heVarG = heVar;
                }
                if ((i8 & 32768) != 0) {
                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i32 &= -458753;
                } else {
                    r2VarJ = r2Var;
                }
                if (i33 != 0) {
                    r2 r2Var1111115 = r2VarJ;
                    boolean z11111111111119 = z12;
                    he heVar1111111111116 = heVarG;
                    s1.b bVarE1111113 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                    r2Var3 = r2Var1111115;
                    function27 = function21;
                    function28 = function24;
                    function29 = function25;
                    function31 = function23;
                    z13 = z11111111111119;
                    function32 = bVarE1111113;
                    function26 = function11;
                    function30 = function22;
                    z14 = true;
                    i36 = i32;
                    heVar3 = heVar1111111111116;
                } else {
                    boolean z111111111111110 = z12;
                    he heVar1111111111117 = heVarG;
                    r2Var3 = r2VarJ;
                    function26 = function11;
                    function27 = function21;
                    function28 = function24;
                    i36 = i32;
                    function29 = function25;
                    function30 = function22;
                    function31 = function23;
                    z13 = z111111111111110;
                    heVar3 = heVar1111111111117;
                    z14 = true;
                    function32 = function10;
                }
            } else {
                if (i15 != 0) {
                    z12 = false;
                } else {
                    z12 = z8;
                }
                if (i17 != 0) {
                    function11 = null;
                }
                if (i19 != 0) {
                    function20 = null;
                } else {
                    function20 = function4;
                }
                if (i21 != 0) {
                    function21 = null;
                } else {
                    function21 = function5;
                }
                if (i23 != 0) {
                    function22 = null;
                } else {
                    function22 = function6;
                }
                if (i26 != 0) {
                    function23 = null;
                } else {
                    function23 = function7;
                }
                if (i29 != 0) {
                    function24 = null;
                } else {
                    function24 = function8;
                }
                if (i31 != 0) {
                    function25 = null;
                } else {
                    function25 = function9;
                }
                if ((i8 & 16384) != 0) {
                    heVarG = g(composerD, (i32 >> 21) & 14);
                    i32 &= -57345;
                } else {
                    heVarG = heVar;
                }
                if ((i8 & 32768) != 0) {
                    r2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i32 &= -458753;
                } else {
                    r2VarJ = r2Var;
                }
                if (i33 != 0) {
                    r2 r2Var1111116 = r2VarJ;
                    boolean z111111111111111 = z12;
                    he heVar1111111111118 = heVarG;
                    s1.b bVarE1111114 = v.e(-896270173, true, new b(z6, z12, kVar, heVarG), composerD, 54);
                    r2Var3 = r2Var1111116;
                    function27 = function21;
                    function28 = function24;
                    function29 = function25;
                    function31 = function23;
                    z13 = z111111111111111;
                    function32 = bVarE1111114;
                    function26 = function11;
                    function30 = function22;
                    z14 = true;
                    i36 = i32;
                    heVar3 = heVar1111111111118;
                } else {
                    boolean z111111111111112 = z12;
                    he heVar1111111111119 = heVarG;
                    r2Var3 = r2VarJ;
                    function26 = function11;
                    function27 = function21;
                    function28 = function24;
                    i36 = i32;
                    function29 = function25;
                    function30 = function22;
                    function31 = function23;
                    z13 = z111111111111112;
                    heVar3 = heVar1111111111119;
                    z14 = true;
                    function32 = function10;
                }
            }
            composerD.J();
            Function2<? super Composer, ? super Integer, Unit> function31111115 = function28;
            if (d.P()) {
                d.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
            }
            if ((i9 & 14) == 4) {
                z15 = z14;
            } else {
                z15 = r19;
            }
            z16 = z15 | ((57344 & i9) == 16384 ? z14 : false);
            objO = composerD.O();
            if (z16) {
                obj = null;
                objO = e1Var.a(new e(str, null, 2, null));
                composerD.I(objO);
            } else {
                obj = null;
                objO = e1Var.a(new e(str, null, 2, null));
                composerD.I(objO);
            }
            String text1112 = ((TransformedText) objO).getText().getText();
            y2 y2Var1112 = y2.Outlined;
            pe.Attached attached1112 = new pe.Attached(false, null, null, 7, null);
            if (function26 == null) {
                composerD.v(1927058812);
                composerD.t();
                bVarE = null;
            } else {
                composerD.v(1927058813);
                bVarE = v.e(-1459717586, z14, new c(function26), composerD, 54);
                composerD.t();
            }
            int i311111110 = i9 >> 9;
            int i311111111 = i36 << 21;
            int i41111112 = ((i9 << 3) & 896) | 6 | (458752 & i311111110) | (3670016 & i311111110) | (i311111111 & 29360128) | (i311111111 & 234881024) | (i311111111 & 1879048192);
            int i41111113 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i311111110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
            composer2 = composerD;
            Function2<? super Composer, ? super Integer, Unit> function31111116 = function20;
            p2.l(y2Var1112, text1112, function2, attached1112, bVarE, function31111116, function27, function30, function31, function31111115, function29, z9, z6, z13, kVar, r2Var3, heVar3, function32, composer2, i41111112, i41111113);
            if (d.P()) {
                d.X();
            }
            function15 = function31111115;
            function16 = function29;
            r2Var2 = r2Var3;
            function17 = function32;
            function13 = function30;
            function14 = function31;
            function19 = function31111116;
            function12 = function27;
            z11 = z13;
            heVar2 = heVar3;
            function18 = function26;
        } else {
            composer2 = composerD;
            composer2.r();
            z11 = z8;
            function12 = function5;
            function13 = function6;
            function14 = function7;
            function15 = function8;
            function16 = function9;
            heVar2 = heVar;
            r2Var2 = r2Var;
            function17 = function10;
            function18 = function11;
            function19 = function4;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.p9
                public final Object invoke(Object obj2, Object obj3) {
                    return q9.f(this.f14440a, str, function2, z6, z7, e1Var, kVar, z11, function18, function19, function12, function13, function14, function15, function16, heVar2, r2Var2, function17, i6, i7, i8, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final he g(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-471651810, i6, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1215)");
        }
        he heVarK = k(u7.f14993a.a(composer, 6), composer, (i6 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
        if (d.P()) {
            d.X();
        }
        return heVarK;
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
        if (d.P()) {
            d.Y(1767617725, i6, i7, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1317)");
        }
        he heVarC = k(u7.f14993a.a(composer, 6), composer, (i10 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA).c(j48, jI2, jI3, jI4, jI5, jI6, jI7, jI8, jI9, jI10, selectionColors2, jI11, jI12, jI13, jI14, jI15, jI16, jI17, jI18, jI19, jI20, jI21, jI22, jI23, jI24, jI25, jI26, jI27, jI28, jI29, jI30, jI31, jI32, jI33, jI34, jI35, jI36, jI37, jI38, jI39, jI40, jI41, jI42);
        if (d.P()) {
            d.X();
        }
        return heVarC;
    }

    public final r2 i(float start, float top, float end, float bottom) {
        return o2.h(start, top, end, bottom);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmName(name = "getDefaultOutlinedTextFieldColors")
    public final he k(ColorScheme colorScheme, Composer composer, int i6) throws NoWhenBranchMatchedException {
        he heVar;
        if (d.P()) {
            d.Y(-292363577, i6, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-defaultOutlinedTextFieldColors> (TextFieldDefaults.kt:1365)");
        }
        he defaultOutlinedTextFieldColorsCached = colorScheme.getDefaultOutlinedTextFieldColorsCached();
        if (defaultOutlinedTextFieldColorsCached == null) {
            composer.v(390452338);
            composer.t();
            heVar = null;
        } else {
            composer.v(390452339);
            SelectionColors selectionColors = (SelectionColors) composer.p(q2.c());
            if (!Intrinsics.areEqual(defaultOutlinedTextFieldColorsCached.getTextSelectionColors(), selectionColors)) {
                defaultOutlinedTextFieldColorsCached = defaultOutlinedTextFieldColorsCached.c(((-1025) & 1) != 0 ? defaultOutlinedTextFieldColorsCached.focusedTextColor : 0L, ((-1025) & 2) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedTextColor : 0L, ((-1025) & 4) != 0 ? defaultOutlinedTextFieldColorsCached.disabledTextColor : 0L, ((-1025) & 8) != 0 ? defaultOutlinedTextFieldColorsCached.errorTextColor : 0L, ((-1025) & 16) != 0 ? defaultOutlinedTextFieldColorsCached.focusedContainerColor : 0L, ((-1025) & 32) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedContainerColor : 0L, ((-1025) & 64) != 0 ? defaultOutlinedTextFieldColorsCached.disabledContainerColor : 0L, ((-1025) & 128) != 0 ? defaultOutlinedTextFieldColorsCached.errorContainerColor : 0L, ((-1025) & 256) != 0 ? defaultOutlinedTextFieldColorsCached.cursorColor : 0L, ((-1025) & 512) != 0 ? defaultOutlinedTextFieldColorsCached.errorCursorColor : 0L, ((-1025) & 1024) != 0 ? defaultOutlinedTextFieldColorsCached.textSelectionColors : selectionColors, ((-1025) & 2048) != 0 ? defaultOutlinedTextFieldColorsCached.focusedIndicatorColor : 0L, ((-1025) & 4096) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedIndicatorColor : 0L, ((-1025) & 8192) != 0 ? defaultOutlinedTextFieldColorsCached.disabledIndicatorColor : 0L, ((-1025) & 16384) != 0 ? defaultOutlinedTextFieldColorsCached.errorIndicatorColor : 0L, ((-1025) & 32768) != 0 ? defaultOutlinedTextFieldColorsCached.focusedLeadingIconColor : 0L, ((-1025) & 65536) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedLeadingIconColor : 0L, ((-1025) & 131072) != 0 ? defaultOutlinedTextFieldColorsCached.disabledLeadingIconColor : 0L, ((-1025) & 262144) != 0 ? defaultOutlinedTextFieldColorsCached.errorLeadingIconColor : 0L, ((-1025) & 524288) != 0 ? defaultOutlinedTextFieldColorsCached.focusedTrailingIconColor : 0L, ((-1025) & 1048576) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedTrailingIconColor : 0L, ((-1025) & 2097152) != 0 ? defaultOutlinedTextFieldColorsCached.disabledTrailingIconColor : 0L, ((-1025) & 4194304) != 0 ? defaultOutlinedTextFieldColorsCached.errorTrailingIconColor : 0L, ((-1025) & 8388608) != 0 ? defaultOutlinedTextFieldColorsCached.focusedLabelColor : 0L, ((-1025) & 16777216) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedLabelColor : 0L, ((-1025) & 33554432) != 0 ? defaultOutlinedTextFieldColorsCached.disabledLabelColor : 0L, ((-1025) & 67108864) != 0 ? defaultOutlinedTextFieldColorsCached.errorLabelColor : 0L, ((-1025) & 134217728) != 0 ? defaultOutlinedTextFieldColorsCached.focusedPlaceholderColor : 0L, ((-1025) & 268435456) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedPlaceholderColor : 0L, ((-1025) & 536870912) != 0 ? defaultOutlinedTextFieldColorsCached.disabledPlaceholderColor : 0L, ((-1025) & 1073741824) != 0 ? defaultOutlinedTextFieldColorsCached.errorPlaceholderColor : 0L, ((-1025) & Integer.MIN_VALUE) != 0 ? defaultOutlinedTextFieldColorsCached.focusedSupportingTextColor : 0L, (2047 & 1) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedSupportingTextColor : 0L, (2047 & 2) != 0 ? defaultOutlinedTextFieldColorsCached.disabledSupportingTextColor : 0L, (2047 & 4) != 0 ? defaultOutlinedTextFieldColorsCached.errorSupportingTextColor : 0L, (2047 & 8) != 0 ? defaultOutlinedTextFieldColorsCached.focusedPrefixColor : 0L, (2047 & 16) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedPrefixColor : 0L, (2047 & 32) != 0 ? defaultOutlinedTextFieldColorsCached.disabledPrefixColor : 0L, (2047 & 64) != 0 ? defaultOutlinedTextFieldColorsCached.errorPrefixColor : 0L, (2047 & 128) != 0 ? defaultOutlinedTextFieldColorsCached.focusedSuffixColor : 0L, (2047 & 256) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedSuffixColor : 0L, (2047 & 512) != 0 ? defaultOutlinedTextFieldColorsCached.disabledSuffixColor : 0L, (2047 & 1024) != 0 ? defaultOutlinedTextFieldColorsCached.errorSuffixColor : 0L);
                colorScheme.v0(defaultOutlinedTextFieldColorsCached);
            }
            composer.t();
            heVar = defaultOutlinedTextFieldColorsCached;
        }
        if (heVar == null) {
            composer.v(-1788321191);
            e0 e0Var = e0.f17648a;
            long jL = d2.l(colorScheme, e0Var.p());
            long jL2 = d2.l(colorScheme, e0Var.v());
            long jP = i0.p(d2.l(colorScheme, e0Var.c()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            long jL3 = d2.l(colorScheme, e0Var.j());
            i0.Companion companion = i0.INSTANCE;
            he heVar2 = new he(jL, jL2, jP, jL3, companion.h(), companion.h(), companion.h(), companion.h(), d2.l(colorScheme, e0Var.a()), d2.l(colorScheme, e0Var.i()), (SelectionColors) composer.p(q2.c()), d2.l(colorScheme, e0Var.s()), d2.l(colorScheme, e0Var.B()), i0.p(d2.l(colorScheme, e0Var.f()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, e0Var.m()), d2.l(colorScheme, e0Var.r()), d2.l(colorScheme, e0Var.A()), i0.p(d2.l(colorScheme, e0Var.e()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, e0Var.l()), d2.l(colorScheme, e0Var.u()), d2.l(colorScheme, e0Var.D()), i0.p(d2.l(colorScheme, e0Var.h()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, e0Var.o()), d2.l(colorScheme, e0Var.q()), d2.l(colorScheme, e0Var.z()), i0.p(d2.l(colorScheme, e0Var.d()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, e0Var.k()), d2.l(colorScheme, e0Var.w()), d2.l(colorScheme, e0Var.w()), i0.p(d2.l(colorScheme, e0Var.c()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, e0Var.w()), d2.l(colorScheme, e0Var.t()), d2.l(colorScheme, e0Var.C()), i0.p(d2.l(colorScheme, e0Var.g()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, e0Var.n()), d2.l(colorScheme, e0Var.x()), d2.l(colorScheme, e0Var.x()), i0.p(d2.l(colorScheme, e0Var.x()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, e0Var.x()), d2.l(colorScheme, e0Var.y()), d2.l(colorScheme, e0Var.y()), i0.p(d2.l(colorScheme, e0Var.y()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), d2.l(colorScheme, e0Var.y()), null);
            colorScheme.v0(heVar2);
            composer.t();
            heVar = heVar2;
        } else {
            composer.v(-1788515437);
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        return heVar;
    }

    public final float l() {
        return FocusedBorderThickness;
    }

    public final float m() {
        return MinHeight;
    }

    public final float n() {
        return MinWidth;
    }

    @JvmName(name = "getShape")
    public final x1 o(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1066756961, i6, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-shape> (TextFieldDefaults.kt:887)");
        }
        x1 x1VarI = bc.i(e0.f17648a.b(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    public final float p() {
        return UnfocusedBorderThickness;
    }
}
