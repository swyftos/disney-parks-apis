package p004i1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.core.app.NotificationCompat;
import b1.SelectionColors;
import b1.q2;
import f0.f;
import f0.k;
import j1.p2;
import j1.y2;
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
import m1.b0;
import m1.f0;
import o3.TransformedText;
import o3.e1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p010z.t;
import v1.v;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014Jñ\u0001\u0010&\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020#2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017H\u0007¢\u0006\u0004\b&\u0010'J5\u0010,\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020\u000f2\b\b\u0002\u0010)\u001a\u00020\u000f2\b\b\u0002\u0010*\u001a\u00020\u000f2\b\b\u0002\u0010+\u001a\u00020\u000f¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0007¢\u0006\u0004\b.\u0010/J¿\u0003\u0010]\u001a\u00020\u000b2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u0002002\b\b\u0002\u00103\u001a\u0002002\b\b\u0002\u00104\u001a\u0002002\b\b\u0002\u00105\u001a\u0002002\b\b\u0002\u00106\u001a\u0002002\b\b\u0002\u00107\u001a\u0002002\b\b\u0002\u00108\u001a\u0002002\b\b\u0002\u00109\u001a\u0002002\b\b\u0002\u0010:\u001a\u0002002\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\b\b\u0002\u0010=\u001a\u0002002\b\b\u0002\u0010>\u001a\u0002002\b\b\u0002\u0010?\u001a\u0002002\b\b\u0002\u0010@\u001a\u0002002\b\b\u0002\u0010A\u001a\u0002002\b\b\u0002\u0010B\u001a\u0002002\b\b\u0002\u0010C\u001a\u0002002\b\b\u0002\u0010D\u001a\u0002002\b\b\u0002\u0010E\u001a\u0002002\b\b\u0002\u0010F\u001a\u0002002\b\b\u0002\u0010G\u001a\u0002002\b\b\u0002\u0010H\u001a\u0002002\b\b\u0002\u0010I\u001a\u0002002\b\b\u0002\u0010J\u001a\u0002002\b\b\u0002\u0010K\u001a\u0002002\b\b\u0002\u0010L\u001a\u0002002\b\b\u0002\u0010M\u001a\u0002002\b\b\u0002\u0010N\u001a\u0002002\b\b\u0002\u0010O\u001a\u0002002\b\b\u0002\u0010P\u001a\u0002002\b\b\u0002\u0010Q\u001a\u0002002\b\b\u0002\u0010R\u001a\u0002002\b\b\u0002\u0010S\u001a\u0002002\b\b\u0002\u0010T\u001a\u0002002\b\b\u0002\u0010U\u001a\u0002002\b\b\u0002\u0010V\u001a\u0002002\b\b\u0002\u0010W\u001a\u0002002\b\b\u0002\u0010X\u001a\u0002002\b\b\u0002\u0010Y\u001a\u0002002\b\b\u0002\u0010Z\u001a\u0002002\b\b\u0002\u0010[\u001a\u0002002\b\b\u0002\u0010\\\u001a\u000200H\u0007¢\u0006\u0004\b]\u0010^R\u0017\u0010c\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0017\u0010e\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010`\u001a\u0004\bd\u0010bR\u0017\u0010h\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bf\u0010`\u001a\u0004\bg\u0010bR\u0017\u0010j\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b&\u0010`\u001a\u0004\bi\u0010bR\u0011\u0010\u000e\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0018\u0010p\u001a\u00020\u000b*\u00020m8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006q"}, d2 = {"Li1/v9;", "", "<init>", "()V", "", "enabled", "isError", "Lf0/k;", "interactionSource", "Landroidx/compose/ui/e;", "modifier", "Li1/nf;", "colors", "Landroidx/compose/ui/graphics/x1;", "shape", "Lx3/h;", "focusedBorderThickness", "unfocusedBorderThickness", "", "c", "(ZZLf0/k;Landroidx/compose/ui/e;Li1/nf;Landroidx/compose/ui/graphics/x1;FFLn1/m;II)V", "", "value", "Lkotlin/Function0;", "innerTextField", "singleLine", "Lo3/e1;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "container", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLo3/e1;Lf0/k;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Li1/nf;Landroidx/compose/foundation/layout/s2;Lkotlin/jvm/functions/Function2;Ln1/m;III)V", "start", "top", "end", "bottom", "i", "(FFFF)Landroidx/compose/foundation/layout/s2;", "g", "(Ln1/m;I)Li1/nf;", "Landroidx/compose/ui/graphics/i0;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Lb1/o2;", "selectionColors", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "h", "(JJJJJJJJJJLb1/o2;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLn1/m;IIIIIII)Li1/nf;", "b", "F", "m", "()F", "MinHeight", "n", "MinWidth", "d", "p", "UnfocusedBorderThickness", "l", "FocusedBorderThickness", "o", "(Ln1/m;I)Landroidx/compose/ui/graphics/x1;", "Li1/e2;", "k", "(Li1/e2;Ln1/m;I)Li1/nf;", "defaultOutlinedTextFieldColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/OutlinedTextFieldDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,2045:1\n1282#2,6:2046\n1#3:2052\n75#4:2053\n75#4:2054\n113#5:2055\n113#5:2056\n113#5:2057\n113#5:2058\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/OutlinedTextFieldDefaults\n*L\n1171#1:2046,6\n1368#1:2053\n1390#1:2054\n894#1:2055\n900#1:2056\n903#1:2057\n906#1:2058\n*E\n"})
public final class v9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final v9 f15449a = new v9();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float MinHeight = h.h(56);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float MinWidth = h.h(280);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float UnfocusedBorderThickness = h.h(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float FocusedBorderThickness = h.h(2);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f15454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f15456c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ nf f15457d;

        b(boolean z5, boolean z6, k kVar, nf nfVar) {
            this.f15454a = z5;
            this.f15455b = z6;
            this.f15456c = kVar;
            this.f15457d = nfVar;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-896270173, i6, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
            }
            v9 v9Var = v9.f15449a;
            v9Var.c(this.f15454a, this.f15455b, this.f15456c, e.INSTANCE, this.f15457d, v9Var.o(mVar, 6), v9Var.l(), v9Var.p(), mVar, 114822144, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<wf, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<m, Integer, Unit> f15458a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super m, ? super Integer, Unit> function2) {
            this.f15458a = function2;
        }

        public final void a(wf wfVar, m mVar, int i6) {
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1459717586, i6, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
            }
            this.f15458a.invoke(mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((wf) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    private v9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(v9 v9Var, boolean z5, boolean z6, k kVar, e eVar, nf nfVar, x1 x1Var, float f6, float f7, int i6, int i7, m mVar, int i8) {
        v9Var.c(z5, z6, kVar, eVar, nfVar, x1Var, f6, f7, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(v9 v9Var, String str, Function2 function2, boolean z5, boolean z6, e1 e1Var, k kVar, boolean z7, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, nf nfVar, s2 s2Var, Function2 function10, int i6, int i7, int i8, m mVar, int i9) {
        v9Var.e(str, function2, z5, z6, e1Var, kVar, z7, function3, function4, function5, function6, function7, function8, function9, nfVar, s2Var, function10, mVar, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ s2 j(v9 v9Var, float f6, float f7, float f8, float f9, int i6, Object obj) {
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
        return v9Var.i(f6, f7, f8, f9);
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
    public final void c(final boolean z5, final boolean z6, @NotNull final k kVar, @Nullable e eVar, @Nullable nf nfVar, @Nullable x1 x1Var, float f6, float f7, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        e eVar2;
        nf nfVar2;
        x1 x1Var2;
        float f8;
        float f9;
        int i9;
        boolean z7;
        m mVar2;
        final e eVar3;
        final nf nfVar3;
        final x1 x1Var3;
        final float f10;
        final float f11;
        w3 w3VarC;
        e eVar4;
        nf nfVarG;
        x1 x1VarO;
        float f12;
        e eVar5;
        int i10;
        nf nfVar4;
        x1 x1Var4;
        float f13;
        float f14;
        m mVarA = mVar.A(1035477640);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.t(z5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.t(z6) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.changed(kVar) ? 256 : 128;
        }
        int i11 = i7 & 8;
        if (i11 == 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    nfVar2 = nfVar;
                    int i12 = mVarA.changed(nfVar2) ? 16384 : 8192;
                    i8 |= i12;
                } else {
                    nfVar2 = nfVar;
                }
                i8 |= i12;
            } else {
                nfVar2 = nfVar;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    x1Var2 = x1Var;
                    int i13 = mVarA.changed(x1Var2) ? 131072 : 65536;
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
                    int i14 = mVarA.u(f8) ? 1048576 : 524288;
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
                    int i15 = mVarA.u(f9) ? 8388608 : 4194304;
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
                if (mVarA.changed(this)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i8 |= i9;
            }
            if ((38347923 & i8) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0 || mVarA.p()) {
                    if (i11 != 0) {
                        eVar4 = e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 16) != 0) {
                        nfVarG = g(mVarA, (i8 >> 24) & 14);
                        i8 &= -57345;
                    } else {
                        nfVarG = nfVar2;
                    }
                    if ((i7 & 32) != 0) {
                        x1VarO = f15449a.o(mVarA, 6);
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
                        eVar5 = eVar4;
                        i10 = i8 & (-29360129);
                        nfVar4 = nfVarG;
                        f13 = f12;
                    } else {
                        eVar5 = eVar4;
                        i10 = i8;
                        nfVar4 = nfVarG;
                        x1Var4 = x1VarO;
                        f13 = f12;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(1035477640, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
                    }
                    int i16 = i10 >> 6;
                    boolean zBooleanValue = f.a(kVar, mVarA, i16 & 14).getValue().booleanValue();
                    v4<BorderStroke> v4VarY = p2.y(z5, z6, zBooleanValue, nfVar4, f13, f14, mVarA, (i16 & 458752) | ((i10 >> 3) & 7168) | (i10 & 126) | (57344 & i16));
                    e eVar6 = eVar5;
                    x1 x1Var5 = x1Var4;
                    mVar2 = mVarA;
                    q.b(p2.N(androidx.compose.foundation.m.g(eVar6, v4VarY.getValue(), x1Var5), new qf.d(new PropertyReference0Impl(t.b(nfVar4.b(z5, z6, zBooleanValue), s9.b(b0.FastEffects, mVarA, 6), null, null, mVarA, 0, 12)) { // from class: i1.v9.a
                        public Object get() {
                            return ((v4) ((CallableReference) this).receiver).getValue();
                        }
                    }), x1Var5), mVar2, 0);
                    if (w.P()) {
                        w.X();
                    }
                    f10 = f13;
                    f11 = f14;
                    x1Var3 = x1Var5;
                    nfVar3 = nfVar4;
                    eVar3 = eVar6;
                } else {
                    mVarA.n();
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
                    nfVar4 = nfVar2;
                    f13 = f8;
                    x1Var4 = x1Var2;
                    eVar5 = eVar2;
                }
                f14 = f9;
                mVarA.H();
                if (w.P()) {
                    w.Y(1035477640, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
                }
                int i17 = i10 >> 6;
                boolean zBooleanValue2 = f.a(kVar, mVarA, i17 & 14).getValue().booleanValue();
                v4<BorderStroke> v4VarY2 = p2.y(z5, z6, zBooleanValue2, nfVar4, f13, f14, mVarA, (i17 & 458752) | ((i10 >> 3) & 7168) | (i10 & 126) | (57344 & i17));
                e eVar7 = eVar5;
                x1 x1Var6 = x1Var4;
                mVar2 = mVarA;
                q.b(p2.N(androidx.compose.foundation.m.g(eVar7, v4VarY2.getValue(), x1Var6), new qf.d(new PropertyReference0Impl(t.b(nfVar4.b(z5, z6, zBooleanValue2), s9.b(b0.FastEffects, mVarA, 6), null, null, mVarA, 0, 12)) { // from class: i1.v9.a
                    public Object get() {
                        return ((v4) ((CallableReference) this).receiver).getValue();
                    }
                }), x1Var6), mVar2, 0);
                if (w.P()) {
                    w.X();
                }
                f10 = f13;
                f11 = f14;
                x1Var3 = x1Var6;
                nfVar3 = nfVar4;
                eVar3 = eVar7;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                nfVar3 = nfVar2;
                x1Var3 = x1Var2;
                f10 = f8;
                f11 = f9;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.t9
                    public final Object invoke(Object obj, Object obj2) {
                        return v9.d(this.f15130a, z5, z6, kVar, eVar3, nfVar3, x1Var3, f10, f11, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        eVar2 = eVar;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                nfVar2 = nfVar;
                if (mVarA.changed(nfVar2)) {
                }
                i8 |= i12;
            } else {
                nfVar2 = nfVar;
            }
            i8 |= i12;
        } else {
            nfVar2 = nfVar;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                x1Var2 = x1Var;
                if (mVarA.changed(x1Var2)) {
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
                if (mVarA.u(f8)) {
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
                if (mVarA.u(f9)) {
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
            if (mVarA.changed(this)) {
                i9 = 67108864;
            } else {
                i9 = 33554432;
            }
            i8 |= i9;
        }
        if ((38347923 & i8) != 38347922) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i11 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 16) != 0) {
                    nfVarG = g(mVarA, (i8 >> 24) & 14);
                    i8 &= -57345;
                } else {
                    nfVarG = nfVar2;
                }
                if ((i7 & 32) != 0) {
                    x1VarO = f15449a.o(mVarA, 6);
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
                    eVar5 = eVar4;
                    i10 = i8 & (-29360129);
                    nfVar4 = nfVarG;
                    f13 = f12;
                } else {
                    eVar5 = eVar4;
                    i10 = i8;
                    nfVar4 = nfVarG;
                    x1Var4 = x1VarO;
                    f13 = f12;
                    f14 = f9;
                }
            } else {
                if (i11 != 0) {
                    eVar4 = e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 16) != 0) {
                    nfVarG = g(mVarA, (i8 >> 24) & 14);
                    i8 &= -57345;
                } else {
                    nfVarG = nfVar2;
                }
                if ((i7 & 32) != 0) {
                    x1VarO = f15449a.o(mVarA, 6);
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
                    eVar5 = eVar4;
                    i10 = i8 & (-29360129);
                    nfVar4 = nfVarG;
                    f13 = f12;
                } else {
                    eVar5 = eVar4;
                    i10 = i8;
                    nfVar4 = nfVarG;
                    x1Var4 = x1VarO;
                    f13 = f12;
                    f14 = f9;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(1035477640, i10, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
            }
            int i18 = i10 >> 6;
            boolean zBooleanValue3 = f.a(kVar, mVarA, i18 & 14).getValue().booleanValue();
            v4<BorderStroke> v4VarY3 = p2.y(z5, z6, zBooleanValue3, nfVar4, f13, f14, mVarA, (i18 & 458752) | ((i10 >> 3) & 7168) | (i10 & 126) | (57344 & i18));
            e eVar8 = eVar5;
            x1 x1Var7 = x1Var4;
            mVar2 = mVarA;
            q.b(p2.N(androidx.compose.foundation.m.g(eVar8, v4VarY3.getValue(), x1Var7), new qf.d(new PropertyReference0Impl(t.b(nfVar4.b(z5, z6, zBooleanValue3), s9.b(b0.FastEffects, mVarA, 6), null, null, mVarA, 0, 12)) { // from class: i1.v9.a
                public Object get() {
                    return ((v4) ((CallableReference) this).receiver).getValue();
                }
            }), x1Var7), mVar2, 0);
            if (w.P()) {
                w.X();
            }
            f10 = f13;
            f11 = f14;
            x1Var3 = x1Var7;
            nfVar3 = nfVar4;
            eVar3 = eVar8;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            nfVar3 = nfVar2;
            x1Var3 = x1Var2;
            f10 = f8;
            f11 = f9;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.t9
                public final Object invoke(Object obj, Object obj2) {
                    return v9.d(this.f15130a, z5, z6, kVar, eVar3, nfVar3, x1Var3, f10, f11, i6, i7, (m) obj, ((Integer) obj2).intValue());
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
    public final void e(@NotNull final String str, @NotNull final Function2<? super m, ? super Integer, Unit> function2, final boolean z5, final boolean z6, @NotNull final e1 e1Var, @NotNull final k kVar, boolean z7, @Nullable Function2<? super m, ? super Integer, Unit> function3, @Nullable Function2<? super m, ? super Integer, Unit> function4, @Nullable Function2<? super m, ? super Integer, Unit> function5, @Nullable Function2<? super m, ? super Integer, Unit> function6, @Nullable Function2<? super m, ? super Integer, Unit> function7, @Nullable Function2<? super m, ? super Integer, Unit> function8, @Nullable Function2<? super m, ? super Integer, Unit> function9, @Nullable nf nfVar, @Nullable s2 s2Var, @Nullable Function2<? super m, ? super Integer, Unit> function10, @Nullable m mVar, final int i6, final int i7, final int i8) {
        int i9;
        int i10;
        boolean z8;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Function2<? super m, ? super Integer, Unit> function11;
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
        boolean z9;
        m mVar2;
        final boolean z10;
        final Function2<? super m, ? super Integer, Unit> function12;
        final Function2<? super m, ? super Integer, Unit> function13;
        final Function2<? super m, ? super Integer, Unit> function14;
        final Function2<? super m, ? super Integer, Unit> function15;
        final Function2<? super m, ? super Integer, Unit> function16;
        final nf nfVar2;
        final s2 s2Var2;
        final Function2<? super m, ? super Integer, Unit> function17;
        final Function2<? super m, ? super Integer, Unit> function18;
        final Function2<? super m, ? super Integer, Unit> function19;
        w3 w3VarC;
        boolean z11;
        Function2<? super m, ? super Integer, Unit> function20;
        Function2<? super m, ? super Integer, Unit> function21;
        Function2<? super m, ? super Integer, Unit> function22;
        Function2<? super m, ? super Integer, Unit> function23;
        Function2<? super m, ? super Integer, Unit> function24;
        Function2<? super m, ? super Integer, Unit> function25;
        nf nfVarG;
        s2 s2VarJ;
        s2 s2Var3;
        Function2<? super m, ? super Integer, Unit> function26;
        Function2<? super m, ? super Integer, Unit> function27;
        Function2<? super m, ? super Integer, Unit> function28;
        int i36;
        Function2<? super m, ? super Integer, Unit> function29;
        Function2<? super m, ? super Integer, Unit> function30;
        Function2<? super m, ? super Integer, Unit> function31;
        boolean z12;
        nf nfVar3;
        boolean z13;
        Function2<? super m, ? super Integer, Unit> function32;
        boolean z14;
        boolean z15;
        Object objN;
        Object obj;
        v1.b bVarE;
        int i37;
        m mVarA = mVar.A(-1732281618);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (mVarA.changed(str) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 48) == 0) {
                i9 |= mVarA.P(function2) ? 32 : 16;
            }
            if ((i8 & 4) != 0) {
                i9 |= 384;
            } else if ((i6 & 384) == 0) {
                if (mVarA.t(z5)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i9 |= i10;
            }
            if ((i8 & 8) != 0) {
                if ((i6 & 3072) == 0) {
                    z8 = z6;
                    if (mVarA.t(z8)) {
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
                    if (mVarA.changed(e1Var)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i9 |= i13;
                }
                if ((i8 & 32) != 0) {
                    i9 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.changed(kVar)) {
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
                    if (mVarA.t(z7)) {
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
                        if (mVarA.P(function11)) {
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
                        if (mVarA.P(function4)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i9 |= i20;
                    }
                    i21 = i8 & 512;
                    if (i21 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.P(function5)) {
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
                            if (mVarA.P(function6)) {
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
                            if (mVarA.P(function7)) {
                                i27 = 32;
                            } else {
                                i27 = 16;
                            }
                            i24 |= i27;
                        }
                        i28 = i24;
                        i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                        if (i29 != 0) {
                            i30 = i28 | 384;
                        } else if ((i7 & 384) == 0) {
                            i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                        } else {
                            i30 = i28;
                        }
                        i31 = i8 & 8192;
                        if (i31 != 0) {
                            i32 = i30;
                            if ((i7 & 3072) == 0) {
                                i32 |= mVarA.P(function9) ? 2048 : 1024;
                            }
                            if ((i7 & 24576) != 0) {
                                if ((i8 & 16384) == 0 && mVarA.changed(nfVar)) {
                                    i12 = 16384;
                                }
                                i32 |= i12;
                            }
                            if ((i7 & 196608) != 0) {
                                if ((i8 & 32768) == 0 || !mVarA.changed(s2Var)) {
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
                                if (mVarA.P(function10)) {
                                    i34 = 1048576;
                                } else {
                                    i34 = 524288;
                                }
                                i32 |= i34;
                            }
                            if ((i8 & 131072) != 0) {
                                i32 |= 12582912;
                            } else if ((i7 & 12582912) == 0) {
                                if (mVarA.changed(this)) {
                                    i35 = 8388608;
                                } else {
                                    i35 = 4194304;
                                }
                                i32 |= i35;
                            }
                            if ((i9 & 306783379) == 306783378 || (i32 & 4793491) != 4793490) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (mVarA.e(z9, i9 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0 || mVarA.p()) {
                                    if (i15 != 0) {
                                        z11 = false;
                                    } else {
                                        z11 = z7;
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
                                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                                        i32 &= -57345;
                                    } else {
                                        nfVarG = nfVar;
                                    }
                                    if ((i8 & 32768) != 0) {
                                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                        i32 &= -458753;
                                    } else {
                                        s2VarJ = s2Var;
                                    }
                                    if (i33 != 0) {
                                        s2 s2Var4 = s2VarJ;
                                        boolean z16 = z11;
                                        nf nfVar4 = nfVarG;
                                        v1.b bVarE2 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                        s2Var3 = s2Var4;
                                        function27 = function21;
                                        function28 = function24;
                                        function29 = function25;
                                        function31 = function23;
                                        z12 = z16;
                                        function32 = bVarE2;
                                        function26 = function11;
                                        function30 = function22;
                                        z13 = true;
                                        i36 = i32;
                                        nfVar3 = nfVar4;
                                    } else {
                                        boolean z17 = z11;
                                        nf nfVar5 = nfVarG;
                                        s2Var3 = s2VarJ;
                                        function26 = function11;
                                        function27 = function21;
                                        function28 = function24;
                                        i36 = i32;
                                        function29 = function25;
                                        function30 = function22;
                                        function31 = function23;
                                        z12 = z17;
                                        nfVar3 = nfVar5;
                                        z13 = true;
                                        function32 = function10;
                                    }
                                } else {
                                    mVarA.n();
                                    if ((i8 & 16384) != 0) {
                                        i32 &= -57345;
                                    }
                                    if ((32768 & i8) != 0) {
                                        i32 &= -458753;
                                    }
                                    z12 = z7;
                                    function20 = function4;
                                    function27 = function5;
                                    function31 = function7;
                                    function28 = function8;
                                    function29 = function9;
                                    s2Var3 = s2Var;
                                    function32 = function10;
                                    function26 = function11;
                                    i36 = i32;
                                    z13 = true;
                                    function30 = function6;
                                    nfVar3 = nfVar;
                                }
                                mVarA.H();
                                Function2<? super m, ? super Integer, Unit> function33 = function28;
                                if (w.P()) {
                                    w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                                }
                                if ((i9 & 14) == 4) {
                                    z14 = z13;
                                } else {
                                    z14 = r19;
                                }
                                z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                                objN = mVarA.N();
                                if (!z15 || objN == m.INSTANCE.a()) {
                                    obj = null;
                                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                                    mVarA.G(objN);
                                } else {
                                    obj = null;
                                }
                                String text = ((TransformedText) objN).getText().getText();
                                y2 y2Var = y2.Outlined;
                                vf.Attached attached = new vf.Attached(false, null, null, 7, null);
                                if (function26 == null) {
                                    mVarA.s(1927058812);
                                    mVarA.q();
                                    bVarE = null;
                                } else {
                                    mVarA.s(1927058813);
                                    bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                                    mVarA.q();
                                }
                                int i38 = i9 >> 9;
                                int i39 = i36 << 21;
                                int i40 = ((i9 << 3) & 896) | 6 | (458752 & i38) | (3670016 & i38) | (i39 & 29360128) | (i39 & 234881024) | (i39 & 1879048192);
                                int i41 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i38 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                                mVar2 = mVarA;
                                Function2<? super m, ? super Integer, Unit> function34 = function20;
                                p2.l(y2Var, text, function2, attached, bVarE, function34, function27, function30, function31, function33, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i40, i41);
                                if (w.P()) {
                                    w.X();
                                }
                                function15 = function33;
                                function16 = function29;
                                s2Var2 = s2Var3;
                                function17 = function32;
                                function13 = function30;
                                function14 = function31;
                                function19 = function34;
                                function12 = function27;
                                z10 = z12;
                                nfVar2 = nfVar3;
                                function18 = function26;
                            } else {
                                mVar2 = mVarA;
                                mVar2.n();
                                z10 = z7;
                                function12 = function5;
                                function13 = function6;
                                function14 = function7;
                                function15 = function8;
                                function16 = function9;
                                nfVar2 = nfVar;
                                s2Var2 = s2Var;
                                function17 = function10;
                                function18 = function11;
                                function19 = function4;
                            }
                            w3VarC = mVar2.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.u9
                                    public final Object invoke(Object obj2, Object obj3) {
                                        return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                            if (mVarA.P(function10)) {
                                i34 = 1048576;
                            } else {
                                i34 = 524288;
                            }
                            i32 |= i34;
                        }
                        if ((i8 & 131072) != 0) {
                            i32 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (mVarA.changed(this)) {
                                i35 = 8388608;
                            } else {
                                i35 = 4194304;
                            }
                            i32 |= i35;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (mVarA.e(z9, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z7;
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
                                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    nfVarG = nfVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    s2VarJ = s2Var;
                                }
                                if (i33 != 0) {
                                    s2 s2Var5 = s2VarJ;
                                    boolean z18 = z11;
                                    nf nfVar6 = nfVarG;
                                    v1.b bVarE3 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                    s2Var3 = s2Var5;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z12 = z18;
                                    function32 = bVarE3;
                                    function26 = function11;
                                    function30 = function22;
                                    z13 = true;
                                    i36 = i32;
                                    nfVar3 = nfVar6;
                                } else {
                                    boolean z19 = z11;
                                    nf nfVar7 = nfVarG;
                                    s2Var3 = s2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z12 = z19;
                                    nfVar3 = nfVar7;
                                    z13 = true;
                                    function32 = function10;
                                }
                            } else {
                                if (i15 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z7;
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
                                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    nfVarG = nfVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    s2VarJ = s2Var;
                                }
                                if (i33 != 0) {
                                    s2 s2Var6 = s2VarJ;
                                    boolean z110 = z11;
                                    nf nfVar8 = nfVarG;
                                    v1.b bVarE4 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                    s2Var3 = s2Var6;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z12 = z110;
                                    function32 = bVarE4;
                                    function26 = function11;
                                    function30 = function22;
                                    z13 = true;
                                    i36 = i32;
                                    nfVar3 = nfVar8;
                                } else {
                                    boolean z111 = z11;
                                    nf nfVar9 = nfVarG;
                                    s2Var3 = s2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z12 = z111;
                                    nfVar3 = nfVar9;
                                    z13 = true;
                                    function32 = function10;
                                }
                            }
                            mVarA.H();
                            Function2<? super m, ? super Integer, Unit> function35 = function28;
                            if (w.P()) {
                                w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            if ((i9 & 14) == 4) {
                                z14 = z13;
                            } else {
                                z14 = r19;
                            }
                            z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                            objN = mVarA.N();
                            if (z15) {
                                obj = null;
                                objN = e1Var.filter(new j3.e(str, null, 2, null));
                                mVarA.G(objN);
                            } else {
                                obj = null;
                                objN = e1Var.filter(new j3.e(str, null, 2, null));
                                mVarA.G(objN);
                            }
                            String text2 = ((TransformedText) objN).getText().getText();
                            y2 y2Var2 = y2.Outlined;
                            vf.Attached attached2 = new vf.Attached(false, null, null, 7, null);
                            if (function26 == null) {
                                mVarA.s(1927058812);
                                mVarA.q();
                                bVarE = null;
                            } else {
                                mVarA.s(1927058813);
                                bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                                mVarA.q();
                            }
                            int i310 = i9 >> 9;
                            int i311 = i36 << 21;
                            int i42 = ((i9 << 3) & 896) | 6 | (458752 & i310) | (3670016 & i310) | (i311 & 29360128) | (i311 & 234881024) | (i311 & 1879048192);
                            int i43 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i310 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                            mVar2 = mVarA;
                            Function2<? super m, ? super Integer, Unit> function36 = function20;
                            p2.l(y2Var2, text2, function2, attached2, bVarE, function36, function27, function30, function31, function35, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i42, i43);
                            if (w.P()) {
                                w.X();
                            }
                            function15 = function35;
                            function16 = function29;
                            s2Var2 = s2Var3;
                            function17 = function32;
                            function13 = function30;
                            function14 = function31;
                            function19 = function36;
                            function12 = function27;
                            z10 = z12;
                            nfVar2 = nfVar3;
                            function18 = function26;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            z10 = z7;
                            function12 = function5;
                            function13 = function6;
                            function14 = function7;
                            function15 = function8;
                            function16 = function9;
                            nfVar2 = nfVar;
                            s2Var2 = s2Var;
                            function17 = function10;
                            function18 = function11;
                            function19 = function4;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.u9
                                public final Object invoke(Object obj2, Object obj3) {
                                    return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    i23 = i8 & 1024;
                    if (i23 != 0) {
                        i24 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function6)) {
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
                        if (mVarA.P(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                    } else {
                        i30 = i28;
                    }
                    i31 = i8 & 8192;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i7 & 3072) == 0) {
                            i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                            if (mVarA.P(function10)) {
                                i34 = 1048576;
                            } else {
                                i34 = 524288;
                            }
                            i32 |= i34;
                        }
                        if ((i8 & 131072) != 0) {
                            i32 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (mVarA.changed(this)) {
                                i35 = 8388608;
                            } else {
                                i35 = 4194304;
                            }
                            i32 |= i35;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (mVarA.e(z9, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z7;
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
                                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    nfVarG = nfVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    s2VarJ = s2Var;
                                }
                                if (i33 != 0) {
                                    s2 s2Var7 = s2VarJ;
                                    boolean z112 = z11;
                                    nf nfVar10 = nfVarG;
                                    v1.b bVarE5 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                    s2Var3 = s2Var7;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z12 = z112;
                                    function32 = bVarE5;
                                    function26 = function11;
                                    function30 = function22;
                                    z13 = true;
                                    i36 = i32;
                                    nfVar3 = nfVar10;
                                } else {
                                    boolean z113 = z11;
                                    nf nfVar11 = nfVarG;
                                    s2Var3 = s2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z12 = z113;
                                    nfVar3 = nfVar11;
                                    z13 = true;
                                    function32 = function10;
                                }
                            } else {
                                if (i15 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z7;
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
                                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    nfVarG = nfVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    s2VarJ = s2Var;
                                }
                                if (i33 != 0) {
                                    s2 s2Var8 = s2VarJ;
                                    boolean z114 = z11;
                                    nf nfVar12 = nfVarG;
                                    v1.b bVarE6 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                    s2Var3 = s2Var8;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z12 = z114;
                                    function32 = bVarE6;
                                    function26 = function11;
                                    function30 = function22;
                                    z13 = true;
                                    i36 = i32;
                                    nfVar3 = nfVar12;
                                } else {
                                    boolean z115 = z11;
                                    nf nfVar13 = nfVarG;
                                    s2Var3 = s2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z12 = z115;
                                    nfVar3 = nfVar13;
                                    z13 = true;
                                    function32 = function10;
                                }
                            }
                            mVarA.H();
                            Function2<? super m, ? super Integer, Unit> function37 = function28;
                            if (w.P()) {
                                w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            if ((i9 & 14) == 4) {
                                z14 = z13;
                            } else {
                                z14 = r19;
                            }
                            z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                            objN = mVarA.N();
                            if (z15) {
                                obj = null;
                                objN = e1Var.filter(new j3.e(str, null, 2, null));
                                mVarA.G(objN);
                            } else {
                                obj = null;
                                objN = e1Var.filter(new j3.e(str, null, 2, null));
                                mVarA.G(objN);
                            }
                            String text3 = ((TransformedText) objN).getText().getText();
                            y2 y2Var3 = y2.Outlined;
                            vf.Attached attached3 = new vf.Attached(false, null, null, 7, null);
                            if (function26 == null) {
                                mVarA.s(1927058812);
                                mVarA.q();
                                bVarE = null;
                            } else {
                                mVarA.s(1927058813);
                                bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                                mVarA.q();
                            }
                            int i312 = i9 >> 9;
                            int i313 = i36 << 21;
                            int i44 = ((i9 << 3) & 896) | 6 | (458752 & i312) | (3670016 & i312) | (i313 & 29360128) | (i313 & 234881024) | (i313 & 1879048192);
                            int i45 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i312 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                            mVar2 = mVarA;
                            Function2<? super m, ? super Integer, Unit> function38 = function20;
                            p2.l(y2Var3, text3, function2, attached3, bVarE, function38, function27, function30, function31, function37, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i44, i45);
                            if (w.P()) {
                                w.X();
                            }
                            function15 = function37;
                            function16 = function29;
                            s2Var2 = s2Var3;
                            function17 = function32;
                            function13 = function30;
                            function14 = function31;
                            function19 = function38;
                            function12 = function27;
                            z10 = z12;
                            nfVar2 = nfVar3;
                            function18 = function26;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            z10 = z7;
                            function12 = function5;
                            function13 = function6;
                            function14 = function7;
                            function15 = function8;
                            function16 = function9;
                            nfVar2 = nfVar;
                            s2Var2 = s2Var;
                            function17 = function10;
                            function18 = function11;
                            function19 = function4;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.u9
                                public final Object invoke(Object obj2, Object obj3) {
                                    return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                        if (mVarA.P(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var9 = s2VarJ;
                                boolean z116 = z11;
                                nf nfVar14 = nfVarG;
                                v1.b bVarE7 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var9;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z116;
                                function32 = bVarE7;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar14;
                            } else {
                                boolean z117 = z11;
                                nf nfVar15 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z117;
                                nfVar3 = nfVar15;
                                z13 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var10 = s2VarJ;
                                boolean z118 = z11;
                                nf nfVar16 = nfVarG;
                                v1.b bVarE8 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var10;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z118;
                                function32 = bVarE8;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar16;
                            } else {
                                boolean z119 = z11;
                                nf nfVar17 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z119;
                                nfVar3 = nfVar17;
                                z13 = true;
                                function32 = function10;
                            }
                        }
                        mVarA.H();
                        Function2<? super m, ? super Integer, Unit> function39 = function28;
                        if (w.P()) {
                            w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z14 = z13;
                        } else {
                            z14 = r19;
                        }
                        z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                        objN = mVarA.N();
                        if (z15) {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        } else {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        }
                        String text4 = ((TransformedText) objN).getText().getText();
                        y2 y2Var4 = y2.Outlined;
                        vf.Attached attached4 = new vf.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            mVarA.s(1927058812);
                            mVarA.q();
                            bVarE = null;
                        } else {
                            mVarA.s(1927058813);
                            bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                            mVarA.q();
                        }
                        int i314 = i9 >> 9;
                        int i315 = i36 << 21;
                        int i46 = ((i9 << 3) & 896) | 6 | (458752 & i314) | (3670016 & i314) | (i315 & 29360128) | (i315 & 234881024) | (i315 & 1879048192);
                        int i47 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i314 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        mVar2 = mVarA;
                        Function2<? super m, ? super Integer, Unit> function310 = function20;
                        p2.l(y2Var4, text4, function2, attached4, bVarE, function310, function27, function30, function31, function39, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i46, i47);
                        if (w.P()) {
                            w.X();
                        }
                        function15 = function39;
                        function16 = function29;
                        s2Var2 = s2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function310;
                        function12 = function27;
                        z10 = z12;
                        nfVar2 = nfVar3;
                        function18 = function26;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z10 = z7;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        nfVar2 = nfVar;
                        s2Var2 = s2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u9
                            public final Object invoke(Object obj2, Object obj3) {
                                return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function5)) {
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
                        if (mVarA.P(function6)) {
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
                        if (mVarA.P(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                    } else {
                        i30 = i28;
                    }
                    i31 = i8 & 8192;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i7 & 3072) == 0) {
                            i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                            if (mVarA.P(function10)) {
                                i34 = 1048576;
                            } else {
                                i34 = 524288;
                            }
                            i32 |= i34;
                        }
                        if ((i8 & 131072) != 0) {
                            i32 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (mVarA.changed(this)) {
                                i35 = 8388608;
                            } else {
                                i35 = 4194304;
                            }
                            i32 |= i35;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (mVarA.e(z9, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z7;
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
                                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    nfVarG = nfVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    s2VarJ = s2Var;
                                }
                                if (i33 != 0) {
                                    s2 s2Var11 = s2VarJ;
                                    boolean z1110 = z11;
                                    nf nfVar18 = nfVarG;
                                    v1.b bVarE9 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                    s2Var3 = s2Var11;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z12 = z1110;
                                    function32 = bVarE9;
                                    function26 = function11;
                                    function30 = function22;
                                    z13 = true;
                                    i36 = i32;
                                    nfVar3 = nfVar18;
                                } else {
                                    boolean z1111 = z11;
                                    nf nfVar19 = nfVarG;
                                    s2Var3 = s2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z12 = z1111;
                                    nfVar3 = nfVar19;
                                    z13 = true;
                                    function32 = function10;
                                }
                            } else {
                                if (i15 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z7;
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
                                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    nfVarG = nfVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    s2VarJ = s2Var;
                                }
                                if (i33 != 0) {
                                    s2 s2Var12 = s2VarJ;
                                    boolean z1112 = z11;
                                    nf nfVar110 = nfVarG;
                                    v1.b bVarE10 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                    s2Var3 = s2Var12;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z12 = z1112;
                                    function32 = bVarE10;
                                    function26 = function11;
                                    function30 = function22;
                                    z13 = true;
                                    i36 = i32;
                                    nfVar3 = nfVar110;
                                } else {
                                    boolean z1113 = z11;
                                    nf nfVar111 = nfVarG;
                                    s2Var3 = s2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z12 = z1113;
                                    nfVar3 = nfVar111;
                                    z13 = true;
                                    function32 = function10;
                                }
                            }
                            mVarA.H();
                            Function2<? super m, ? super Integer, Unit> function311 = function28;
                            if (w.P()) {
                                w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            if ((i9 & 14) == 4) {
                                z14 = z13;
                            } else {
                                z14 = r19;
                            }
                            z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                            objN = mVarA.N();
                            if (z15) {
                                obj = null;
                                objN = e1Var.filter(new j3.e(str, null, 2, null));
                                mVarA.G(objN);
                            } else {
                                obj = null;
                                objN = e1Var.filter(new j3.e(str, null, 2, null));
                                mVarA.G(objN);
                            }
                            String text5 = ((TransformedText) objN).getText().getText();
                            y2 y2Var5 = y2.Outlined;
                            vf.Attached attached5 = new vf.Attached(false, null, null, 7, null);
                            if (function26 == null) {
                                mVarA.s(1927058812);
                                mVarA.q();
                                bVarE = null;
                            } else {
                                mVarA.s(1927058813);
                                bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                                mVarA.q();
                            }
                            int i316 = i9 >> 9;
                            int i317 = i36 << 21;
                            int i48 = ((i9 << 3) & 896) | 6 | (458752 & i316) | (3670016 & i316) | (i317 & 29360128) | (i317 & 234881024) | (i317 & 1879048192);
                            int i49 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i316 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                            mVar2 = mVarA;
                            Function2<? super m, ? super Integer, Unit> function312 = function20;
                            p2.l(y2Var5, text5, function2, attached5, bVarE, function312, function27, function30, function31, function311, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i48, i49);
                            if (w.P()) {
                                w.X();
                            }
                            function15 = function311;
                            function16 = function29;
                            s2Var2 = s2Var3;
                            function17 = function32;
                            function13 = function30;
                            function14 = function31;
                            function19 = function312;
                            function12 = function27;
                            z10 = z12;
                            nfVar2 = nfVar3;
                            function18 = function26;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            z10 = z7;
                            function12 = function5;
                            function13 = function6;
                            function14 = function7;
                            function15 = function8;
                            function16 = function9;
                            nfVar2 = nfVar;
                            s2Var2 = s2Var;
                            function17 = function10;
                            function18 = function11;
                            function19 = function4;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.u9
                                public final Object invoke(Object obj2, Object obj3) {
                                    return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                        if (mVarA.P(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var13 = s2VarJ;
                                boolean z1114 = z11;
                                nf nfVar112 = nfVarG;
                                v1.b bVarE11 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var13;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z1114;
                                function32 = bVarE11;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar112;
                            } else {
                                boolean z1115 = z11;
                                nf nfVar113 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z1115;
                                nfVar3 = nfVar113;
                                z13 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var14 = s2VarJ;
                                boolean z1116 = z11;
                                nf nfVar114 = nfVarG;
                                v1.b bVarE12 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var14;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z1116;
                                function32 = bVarE12;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar114;
                            } else {
                                boolean z1117 = z11;
                                nf nfVar115 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z1117;
                                nfVar3 = nfVar115;
                                z13 = true;
                                function32 = function10;
                            }
                        }
                        mVarA.H();
                        Function2<? super m, ? super Integer, Unit> function313 = function28;
                        if (w.P()) {
                            w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z14 = z13;
                        } else {
                            z14 = r19;
                        }
                        z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                        objN = mVarA.N();
                        if (z15) {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        } else {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        }
                        String text6 = ((TransformedText) objN).getText().getText();
                        y2 y2Var6 = y2.Outlined;
                        vf.Attached attached6 = new vf.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            mVarA.s(1927058812);
                            mVarA.q();
                            bVarE = null;
                        } else {
                            mVarA.s(1927058813);
                            bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                            mVarA.q();
                        }
                        int i318 = i9 >> 9;
                        int i319 = i36 << 21;
                        int i410 = ((i9 << 3) & 896) | 6 | (458752 & i318) | (3670016 & i318) | (i319 & 29360128) | (i319 & 234881024) | (i319 & 1879048192);
                        int i411 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i318 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        mVar2 = mVarA;
                        Function2<? super m, ? super Integer, Unit> function314 = function20;
                        p2.l(y2Var6, text6, function2, attached6, bVarE, function314, function27, function30, function31, function313, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i410, i411);
                        if (w.P()) {
                            w.X();
                        }
                        function15 = function313;
                        function16 = function29;
                        s2Var2 = s2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function314;
                        function12 = function27;
                        z10 = z12;
                        nfVar2 = nfVar3;
                        function18 = function26;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z10 = z7;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        nfVar2 = nfVar;
                        s2Var2 = s2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u9
                            public final Object invoke(Object obj2, Object obj3) {
                                return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function6)) {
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
                    if (mVarA.P(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                        if (mVarA.P(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var15 = s2VarJ;
                                boolean z1118 = z11;
                                nf nfVar116 = nfVarG;
                                v1.b bVarE13 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var15;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z1118;
                                function32 = bVarE13;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar116;
                            } else {
                                boolean z1119 = z11;
                                nf nfVar117 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z1119;
                                nfVar3 = nfVar117;
                                z13 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var16 = s2VarJ;
                                boolean z11110 = z11;
                                nf nfVar118 = nfVarG;
                                v1.b bVarE14 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var16;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z11110;
                                function32 = bVarE14;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar118;
                            } else {
                                boolean z11111 = z11;
                                nf nfVar119 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z11111;
                                nfVar3 = nfVar119;
                                z13 = true;
                                function32 = function10;
                            }
                        }
                        mVarA.H();
                        Function2<? super m, ? super Integer, Unit> function315 = function28;
                        if (w.P()) {
                            w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z14 = z13;
                        } else {
                            z14 = r19;
                        }
                        z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                        objN = mVarA.N();
                        if (z15) {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        } else {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        }
                        String text7 = ((TransformedText) objN).getText().getText();
                        y2 y2Var7 = y2.Outlined;
                        vf.Attached attached7 = new vf.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            mVarA.s(1927058812);
                            mVarA.q();
                            bVarE = null;
                        } else {
                            mVarA.s(1927058813);
                            bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                            mVarA.q();
                        }
                        int i3110 = i9 >> 9;
                        int i3111 = i36 << 21;
                        int i412 = ((i9 << 3) & 896) | 6 | (458752 & i3110) | (3670016 & i3110) | (i3111 & 29360128) | (i3111 & 234881024) | (i3111 & 1879048192);
                        int i413 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i3110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        mVar2 = mVarA;
                        Function2<? super m, ? super Integer, Unit> function316 = function20;
                        p2.l(y2Var7, text7, function2, attached7, bVarE, function316, function27, function30, function31, function315, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i412, i413);
                        if (w.P()) {
                            w.X();
                        }
                        function15 = function315;
                        function16 = function29;
                        s2Var2 = s2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function316;
                        function12 = function27;
                        z10 = z12;
                        nfVar2 = nfVar3;
                        function18 = function26;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z10 = z7;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        nfVar2 = nfVar;
                        s2Var2 = s2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u9
                            public final Object invoke(Object obj2, Object obj3) {
                                return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                    if (mVarA.P(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var17 = s2VarJ;
                            boolean z11112 = z11;
                            nf nfVar1110 = nfVarG;
                            v1.b bVarE15 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var17;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z11112;
                            function32 = bVarE15;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar1110;
                        } else {
                            boolean z11113 = z11;
                            nf nfVar1111 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z11113;
                            nfVar3 = nfVar1111;
                            z13 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var18 = s2VarJ;
                            boolean z11114 = z11;
                            nf nfVar1112 = nfVarG;
                            v1.b bVarE16 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var18;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z11114;
                            function32 = bVarE16;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar1112;
                        } else {
                            boolean z11115 = z11;
                            nf nfVar1113 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z11115;
                            nfVar3 = nfVar1113;
                            z13 = true;
                            function32 = function10;
                        }
                    }
                    mVarA.H();
                    Function2<? super m, ? super Integer, Unit> function317 = function28;
                    if (w.P()) {
                        w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z14 = z13;
                    } else {
                        z14 = r19;
                    }
                    z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                    objN = mVarA.N();
                    if (z15) {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    } else {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    }
                    String text8 = ((TransformedText) objN).getText().getText();
                    y2 y2Var8 = y2.Outlined;
                    vf.Attached attached8 = new vf.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        mVarA.s(1927058812);
                        mVarA.q();
                        bVarE = null;
                    } else {
                        mVarA.s(1927058813);
                        bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                        mVarA.q();
                    }
                    int i3112 = i9 >> 9;
                    int i3113 = i36 << 21;
                    int i414 = ((i9 << 3) & 896) | 6 | (458752 & i3112) | (3670016 & i3112) | (i3113 & 29360128) | (i3113 & 234881024) | (i3113 & 1879048192);
                    int i415 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i3112 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    mVar2 = mVarA;
                    Function2<? super m, ? super Integer, Unit> function318 = function20;
                    p2.l(y2Var8, text8, function2, attached8, bVarE, function318, function27, function30, function31, function317, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i414, i415);
                    if (w.P()) {
                        w.X();
                    }
                    function15 = function317;
                    function16 = function29;
                    s2Var2 = s2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function318;
                    function12 = function27;
                    z10 = z12;
                    nfVar2 = nfVar3;
                    function18 = function26;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z10 = z7;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    nfVar2 = nfVar;
                    s2Var2 = s2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u9
                        public final Object invoke(Object obj2, Object obj3) {
                            return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i9 |= 3072;
            z8 = z6;
            i12 = 8192;
            if ((i8 & 16) != 0) {
                i9 |= 24576;
            } else if ((i6 & 24576) == 0) {
                if (mVarA.changed(e1Var)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i9 |= i13;
            }
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.changed(kVar)) {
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
                if (mVarA.t(z7)) {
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
                    if (mVarA.P(function11)) {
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
                    if (mVarA.P(function4)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function5)) {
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
                        if (mVarA.P(function6)) {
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
                        if (mVarA.P(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                    } else {
                        i30 = i28;
                    }
                    i31 = i8 & 8192;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i7 & 3072) == 0) {
                            i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                            if (mVarA.P(function10)) {
                                i34 = 1048576;
                            } else {
                                i34 = 524288;
                            }
                            i32 |= i34;
                        }
                        if ((i8 & 131072) != 0) {
                            i32 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (mVarA.changed(this)) {
                                i35 = 8388608;
                            } else {
                                i35 = 4194304;
                            }
                            i32 |= i35;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (mVarA.e(z9, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z7;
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
                                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    nfVarG = nfVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    s2VarJ = s2Var;
                                }
                                if (i33 != 0) {
                                    s2 s2Var19 = s2VarJ;
                                    boolean z11116 = z11;
                                    nf nfVar1114 = nfVarG;
                                    v1.b bVarE17 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                    s2Var3 = s2Var19;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z12 = z11116;
                                    function32 = bVarE17;
                                    function26 = function11;
                                    function30 = function22;
                                    z13 = true;
                                    i36 = i32;
                                    nfVar3 = nfVar1114;
                                } else {
                                    boolean z11117 = z11;
                                    nf nfVar1115 = nfVarG;
                                    s2Var3 = s2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z12 = z11117;
                                    nfVar3 = nfVar1115;
                                    z13 = true;
                                    function32 = function10;
                                }
                            } else {
                                if (i15 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z7;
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
                                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    nfVarG = nfVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    s2VarJ = s2Var;
                                }
                                if (i33 != 0) {
                                    s2 s2Var110 = s2VarJ;
                                    boolean z11118 = z11;
                                    nf nfVar1116 = nfVarG;
                                    v1.b bVarE18 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                    s2Var3 = s2Var110;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z12 = z11118;
                                    function32 = bVarE18;
                                    function26 = function11;
                                    function30 = function22;
                                    z13 = true;
                                    i36 = i32;
                                    nfVar3 = nfVar1116;
                                } else {
                                    boolean z11119 = z11;
                                    nf nfVar1117 = nfVarG;
                                    s2Var3 = s2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z12 = z11119;
                                    nfVar3 = nfVar1117;
                                    z13 = true;
                                    function32 = function10;
                                }
                            }
                            mVarA.H();
                            Function2<? super m, ? super Integer, Unit> function319 = function28;
                            if (w.P()) {
                                w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            if ((i9 & 14) == 4) {
                                z14 = z13;
                            } else {
                                z14 = r19;
                            }
                            z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                            objN = mVarA.N();
                            if (z15) {
                                obj = null;
                                objN = e1Var.filter(new j3.e(str, null, 2, null));
                                mVarA.G(objN);
                            } else {
                                obj = null;
                                objN = e1Var.filter(new j3.e(str, null, 2, null));
                                mVarA.G(objN);
                            }
                            String text9 = ((TransformedText) objN).getText().getText();
                            y2 y2Var9 = y2.Outlined;
                            vf.Attached attached9 = new vf.Attached(false, null, null, 7, null);
                            if (function26 == null) {
                                mVarA.s(1927058812);
                                mVarA.q();
                                bVarE = null;
                            } else {
                                mVarA.s(1927058813);
                                bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                                mVarA.q();
                            }
                            int i3114 = i9 >> 9;
                            int i3115 = i36 << 21;
                            int i416 = ((i9 << 3) & 896) | 6 | (458752 & i3114) | (3670016 & i3114) | (i3115 & 29360128) | (i3115 & 234881024) | (i3115 & 1879048192);
                            int i417 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i3114 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                            mVar2 = mVarA;
                            Function2<? super m, ? super Integer, Unit> function3110 = function20;
                            p2.l(y2Var9, text9, function2, attached9, bVarE, function3110, function27, function30, function31, function319, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i416, i417);
                            if (w.P()) {
                                w.X();
                            }
                            function15 = function319;
                            function16 = function29;
                            s2Var2 = s2Var3;
                            function17 = function32;
                            function13 = function30;
                            function14 = function31;
                            function19 = function3110;
                            function12 = function27;
                            z10 = z12;
                            nfVar2 = nfVar3;
                            function18 = function26;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            z10 = z7;
                            function12 = function5;
                            function13 = function6;
                            function14 = function7;
                            function15 = function8;
                            function16 = function9;
                            nfVar2 = nfVar;
                            s2Var2 = s2Var;
                            function17 = function10;
                            function18 = function11;
                            function19 = function4;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.u9
                                public final Object invoke(Object obj2, Object obj3) {
                                    return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                        if (mVarA.P(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var111 = s2VarJ;
                                boolean z111110 = z11;
                                nf nfVar1118 = nfVarG;
                                v1.b bVarE19 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var111;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z111110;
                                function32 = bVarE19;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar1118;
                            } else {
                                boolean z111111 = z11;
                                nf nfVar1119 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z111111;
                                nfVar3 = nfVar1119;
                                z13 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var112 = s2VarJ;
                                boolean z111112 = z11;
                                nf nfVar11110 = nfVarG;
                                v1.b bVarE110 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var112;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z111112;
                                function32 = bVarE110;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar11110;
                            } else {
                                boolean z111113 = z11;
                                nf nfVar11111 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z111113;
                                nfVar3 = nfVar11111;
                                z13 = true;
                                function32 = function10;
                            }
                        }
                        mVarA.H();
                        Function2<? super m, ? super Integer, Unit> function3111 = function28;
                        if (w.P()) {
                            w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z14 = z13;
                        } else {
                            z14 = r19;
                        }
                        z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                        objN = mVarA.N();
                        if (z15) {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        } else {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        }
                        String text10 = ((TransformedText) objN).getText().getText();
                        y2 y2Var10 = y2.Outlined;
                        vf.Attached attached10 = new vf.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            mVarA.s(1927058812);
                            mVarA.q();
                            bVarE = null;
                        } else {
                            mVarA.s(1927058813);
                            bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                            mVarA.q();
                        }
                        int i3116 = i9 >> 9;
                        int i3117 = i36 << 21;
                        int i418 = ((i9 << 3) & 896) | 6 | (458752 & i3116) | (3670016 & i3116) | (i3117 & 29360128) | (i3117 & 234881024) | (i3117 & 1879048192);
                        int i419 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i3116 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        mVar2 = mVarA;
                        Function2<? super m, ? super Integer, Unit> function3112 = function20;
                        p2.l(y2Var10, text10, function2, attached10, bVarE, function3112, function27, function30, function31, function3111, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i418, i419);
                        if (w.P()) {
                            w.X();
                        }
                        function15 = function3111;
                        function16 = function29;
                        s2Var2 = s2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function3112;
                        function12 = function27;
                        z10 = z12;
                        nfVar2 = nfVar3;
                        function18 = function26;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z10 = z7;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        nfVar2 = nfVar;
                        s2Var2 = s2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u9
                            public final Object invoke(Object obj2, Object obj3) {
                                return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function6)) {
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
                    if (mVarA.P(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                        if (mVarA.P(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var113 = s2VarJ;
                                boolean z111114 = z11;
                                nf nfVar11112 = nfVarG;
                                v1.b bVarE111 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var113;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z111114;
                                function32 = bVarE111;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar11112;
                            } else {
                                boolean z111115 = z11;
                                nf nfVar11113 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z111115;
                                nfVar3 = nfVar11113;
                                z13 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var114 = s2VarJ;
                                boolean z111116 = z11;
                                nf nfVar11114 = nfVarG;
                                v1.b bVarE112 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var114;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z111116;
                                function32 = bVarE112;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar11114;
                            } else {
                                boolean z111117 = z11;
                                nf nfVar11115 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z111117;
                                nfVar3 = nfVar11115;
                                z13 = true;
                                function32 = function10;
                            }
                        }
                        mVarA.H();
                        Function2<? super m, ? super Integer, Unit> function3113 = function28;
                        if (w.P()) {
                            w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z14 = z13;
                        } else {
                            z14 = r19;
                        }
                        z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                        objN = mVarA.N();
                        if (z15) {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        } else {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        }
                        String text11 = ((TransformedText) objN).getText().getText();
                        y2 y2Var11 = y2.Outlined;
                        vf.Attached attached11 = new vf.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            mVarA.s(1927058812);
                            mVarA.q();
                            bVarE = null;
                        } else {
                            mVarA.s(1927058813);
                            bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                            mVarA.q();
                        }
                        int i3118 = i9 >> 9;
                        int i3119 = i36 << 21;
                        int i4110 = ((i9 << 3) & 896) | 6 | (458752 & i3118) | (3670016 & i3118) | (i3119 & 29360128) | (i3119 & 234881024) | (i3119 & 1879048192);
                        int i4111 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i3118 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        mVar2 = mVarA;
                        Function2<? super m, ? super Integer, Unit> function3114 = function20;
                        p2.l(y2Var11, text11, function2, attached11, bVarE, function3114, function27, function30, function31, function3113, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i4110, i4111);
                        if (w.P()) {
                            w.X();
                        }
                        function15 = function3113;
                        function16 = function29;
                        s2Var2 = s2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function3114;
                        function12 = function27;
                        z10 = z12;
                        nfVar2 = nfVar3;
                        function18 = function26;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z10 = z7;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        nfVar2 = nfVar;
                        s2Var2 = s2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u9
                            public final Object invoke(Object obj2, Object obj3) {
                                return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                    if (mVarA.P(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var115 = s2VarJ;
                            boolean z111118 = z11;
                            nf nfVar11116 = nfVarG;
                            v1.b bVarE113 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var115;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z111118;
                            function32 = bVarE113;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar11116;
                        } else {
                            boolean z111119 = z11;
                            nf nfVar11117 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z111119;
                            nfVar3 = nfVar11117;
                            z13 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var116 = s2VarJ;
                            boolean z1111110 = z11;
                            nf nfVar11118 = nfVarG;
                            v1.b bVarE114 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var116;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z1111110;
                            function32 = bVarE114;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar11118;
                        } else {
                            boolean z1111111 = z11;
                            nf nfVar11119 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z1111111;
                            nfVar3 = nfVar11119;
                            z13 = true;
                            function32 = function10;
                        }
                    }
                    mVarA.H();
                    Function2<? super m, ? super Integer, Unit> function3115 = function28;
                    if (w.P()) {
                        w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z14 = z13;
                    } else {
                        z14 = r19;
                    }
                    z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                    objN = mVarA.N();
                    if (z15) {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    } else {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    }
                    String text12 = ((TransformedText) objN).getText().getText();
                    y2 y2Var12 = y2.Outlined;
                    vf.Attached attached12 = new vf.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        mVarA.s(1927058812);
                        mVarA.q();
                        bVarE = null;
                    } else {
                        mVarA.s(1927058813);
                        bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                        mVarA.q();
                    }
                    int i31110 = i9 >> 9;
                    int i31111 = i36 << 21;
                    int i4112 = ((i9 << 3) & 896) | 6 | (458752 & i31110) | (3670016 & i31110) | (i31111 & 29360128) | (i31111 & 234881024) | (i31111 & 1879048192);
                    int i4113 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i31110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    mVar2 = mVarA;
                    Function2<? super m, ? super Integer, Unit> function3116 = function20;
                    p2.l(y2Var12, text12, function2, attached12, bVarE, function3116, function27, function30, function31, function3115, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i4112, i4113);
                    if (w.P()) {
                        w.X();
                    }
                    function15 = function3115;
                    function16 = function29;
                    s2Var2 = s2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function3116;
                    function12 = function27;
                    z10 = z12;
                    nfVar2 = nfVar3;
                    function18 = function26;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z10 = z7;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    nfVar2 = nfVar;
                    s2Var2 = s2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u9
                        public final Object invoke(Object obj2, Object obj3) {
                            return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function5)) {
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
                    if (mVarA.P(function6)) {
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
                    if (mVarA.P(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                        if (mVarA.P(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var117 = s2VarJ;
                                boolean z1111112 = z11;
                                nf nfVar111110 = nfVarG;
                                v1.b bVarE115 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var117;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z1111112;
                                function32 = bVarE115;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar111110;
                            } else {
                                boolean z1111113 = z11;
                                nf nfVar111111 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z1111113;
                                nfVar3 = nfVar111111;
                                z13 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var118 = s2VarJ;
                                boolean z1111114 = z11;
                                nf nfVar111112 = nfVarG;
                                v1.b bVarE116 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var118;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z1111114;
                                function32 = bVarE116;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar111112;
                            } else {
                                boolean z1111115 = z11;
                                nf nfVar111113 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z1111115;
                                nfVar3 = nfVar111113;
                                z13 = true;
                                function32 = function10;
                            }
                        }
                        mVarA.H();
                        Function2<? super m, ? super Integer, Unit> function3117 = function28;
                        if (w.P()) {
                            w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z14 = z13;
                        } else {
                            z14 = r19;
                        }
                        z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                        objN = mVarA.N();
                        if (z15) {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        } else {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        }
                        String text13 = ((TransformedText) objN).getText().getText();
                        y2 y2Var13 = y2.Outlined;
                        vf.Attached attached13 = new vf.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            mVarA.s(1927058812);
                            mVarA.q();
                            bVarE = null;
                        } else {
                            mVarA.s(1927058813);
                            bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                            mVarA.q();
                        }
                        int i31112 = i9 >> 9;
                        int i31113 = i36 << 21;
                        int i4114 = ((i9 << 3) & 896) | 6 | (458752 & i31112) | (3670016 & i31112) | (i31113 & 29360128) | (i31113 & 234881024) | (i31113 & 1879048192);
                        int i4115 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i31112 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        mVar2 = mVarA;
                        Function2<? super m, ? super Integer, Unit> function3118 = function20;
                        p2.l(y2Var13, text13, function2, attached13, bVarE, function3118, function27, function30, function31, function3117, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i4114, i4115);
                        if (w.P()) {
                            w.X();
                        }
                        function15 = function3117;
                        function16 = function29;
                        s2Var2 = s2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function3118;
                        function12 = function27;
                        z10 = z12;
                        nfVar2 = nfVar3;
                        function18 = function26;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z10 = z7;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        nfVar2 = nfVar;
                        s2Var2 = s2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u9
                            public final Object invoke(Object obj2, Object obj3) {
                                return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                    if (mVarA.P(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var119 = s2VarJ;
                            boolean z1111116 = z11;
                            nf nfVar111114 = nfVarG;
                            v1.b bVarE117 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var119;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z1111116;
                            function32 = bVarE117;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar111114;
                        } else {
                            boolean z1111117 = z11;
                            nf nfVar111115 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z1111117;
                            nfVar3 = nfVar111115;
                            z13 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var1110 = s2VarJ;
                            boolean z1111118 = z11;
                            nf nfVar111116 = nfVarG;
                            v1.b bVarE118 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var1110;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z1111118;
                            function32 = bVarE118;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar111116;
                        } else {
                            boolean z1111119 = z11;
                            nf nfVar111117 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z1111119;
                            nfVar3 = nfVar111117;
                            z13 = true;
                            function32 = function10;
                        }
                    }
                    mVarA.H();
                    Function2<? super m, ? super Integer, Unit> function3119 = function28;
                    if (w.P()) {
                        w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z14 = z13;
                    } else {
                        z14 = r19;
                    }
                    z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                    objN = mVarA.N();
                    if (z15) {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    } else {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    }
                    String text14 = ((TransformedText) objN).getText().getText();
                    y2 y2Var14 = y2.Outlined;
                    vf.Attached attached14 = new vf.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        mVarA.s(1927058812);
                        mVarA.q();
                        bVarE = null;
                    } else {
                        mVarA.s(1927058813);
                        bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                        mVarA.q();
                    }
                    int i31114 = i9 >> 9;
                    int i31115 = i36 << 21;
                    int i4116 = ((i9 << 3) & 896) | 6 | (458752 & i31114) | (3670016 & i31114) | (i31115 & 29360128) | (i31115 & 234881024) | (i31115 & 1879048192);
                    int i4117 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i31114 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    mVar2 = mVarA;
                    Function2<? super m, ? super Integer, Unit> function31110 = function20;
                    p2.l(y2Var14, text14, function2, attached14, bVarE, function31110, function27, function30, function31, function3119, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i4116, i4117);
                    if (w.P()) {
                        w.X();
                    }
                    function15 = function3119;
                    function16 = function29;
                    s2Var2 = s2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function31110;
                    function12 = function27;
                    z10 = z12;
                    nfVar2 = nfVar3;
                    function18 = function26;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z10 = z7;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    nfVar2 = nfVar;
                    s2Var2 = s2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u9
                        public final Object invoke(Object obj2, Object obj3) {
                            return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i23 = i8 & 1024;
            if (i23 != 0) {
                i24 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function6)) {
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
                if (mVarA.P(function7)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i8 & NotificationCompat.FLAG_BUBBLE;
            if (i29 != 0) {
                i30 = i28 | 384;
            } else if ((i7 & 384) == 0) {
                i30 = i28 | (mVarA.P(function8) ? 256 : 128);
            } else {
                i30 = i28;
            }
            i31 = i8 & 8192;
            if (i31 != 0) {
                i32 = i30;
                if ((i7 & 3072) == 0) {
                    i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                    if (mVarA.P(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var1111 = s2VarJ;
                            boolean z11111110 = z11;
                            nf nfVar111118 = nfVarG;
                            v1.b bVarE119 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var1111;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z11111110;
                            function32 = bVarE119;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar111118;
                        } else {
                            boolean z11111111 = z11;
                            nf nfVar111119 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z11111111;
                            nfVar3 = nfVar111119;
                            z13 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var1112 = s2VarJ;
                            boolean z11111112 = z11;
                            nf nfVar1111110 = nfVarG;
                            v1.b bVarE1110 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var1112;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z11111112;
                            function32 = bVarE1110;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar1111110;
                        } else {
                            boolean z11111113 = z11;
                            nf nfVar1111111 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z11111113;
                            nfVar3 = nfVar1111111;
                            z13 = true;
                            function32 = function10;
                        }
                    }
                    mVarA.H();
                    Function2<? super m, ? super Integer, Unit> function31111 = function28;
                    if (w.P()) {
                        w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z14 = z13;
                    } else {
                        z14 = r19;
                    }
                    z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                    objN = mVarA.N();
                    if (z15) {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    } else {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    }
                    String text15 = ((TransformedText) objN).getText().getText();
                    y2 y2Var15 = y2.Outlined;
                    vf.Attached attached15 = new vf.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        mVarA.s(1927058812);
                        mVarA.q();
                        bVarE = null;
                    } else {
                        mVarA.s(1927058813);
                        bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                        mVarA.q();
                    }
                    int i31116 = i9 >> 9;
                    int i31117 = i36 << 21;
                    int i4118 = ((i9 << 3) & 896) | 6 | (458752 & i31116) | (3670016 & i31116) | (i31117 & 29360128) | (i31117 & 234881024) | (i31117 & 1879048192);
                    int i4119 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i31116 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    mVar2 = mVarA;
                    Function2<? super m, ? super Integer, Unit> function31112 = function20;
                    p2.l(y2Var15, text15, function2, attached15, bVarE, function31112, function27, function30, function31, function31111, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i4118, i4119);
                    if (w.P()) {
                        w.X();
                    }
                    function15 = function31111;
                    function16 = function29;
                    s2Var2 = s2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function31112;
                    function12 = function27;
                    z10 = z12;
                    nfVar2 = nfVar3;
                    function18 = function26;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z10 = z7;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    nfVar2 = nfVar;
                    s2Var2 = s2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u9
                        public final Object invoke(Object obj2, Object obj3) {
                            return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                if (mVarA.P(function10)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i32 |= i34;
            }
            if ((i8 & 131072) != 0) {
                i32 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (mVarA.changed(this)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i32 |= i35;
            }
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z11 = false;
                    } else {
                        z11 = z7;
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
                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        nfVarG = nfVar;
                    }
                    if ((i8 & 32768) != 0) {
                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        s2VarJ = s2Var;
                    }
                    if (i33 != 0) {
                        s2 s2Var1113 = s2VarJ;
                        boolean z11111114 = z11;
                        nf nfVar1111112 = nfVarG;
                        v1.b bVarE1111 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                        s2Var3 = s2Var1113;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z12 = z11111114;
                        function32 = bVarE1111;
                        function26 = function11;
                        function30 = function22;
                        z13 = true;
                        i36 = i32;
                        nfVar3 = nfVar1111112;
                    } else {
                        boolean z11111115 = z11;
                        nf nfVar1111113 = nfVarG;
                        s2Var3 = s2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z12 = z11111115;
                        nfVar3 = nfVar1111113;
                        z13 = true;
                        function32 = function10;
                    }
                } else {
                    if (i15 != 0) {
                        z11 = false;
                    } else {
                        z11 = z7;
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
                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        nfVarG = nfVar;
                    }
                    if ((i8 & 32768) != 0) {
                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        s2VarJ = s2Var;
                    }
                    if (i33 != 0) {
                        s2 s2Var1114 = s2VarJ;
                        boolean z11111116 = z11;
                        nf nfVar1111114 = nfVarG;
                        v1.b bVarE1112 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                        s2Var3 = s2Var1114;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z12 = z11111116;
                        function32 = bVarE1112;
                        function26 = function11;
                        function30 = function22;
                        z13 = true;
                        i36 = i32;
                        nfVar3 = nfVar1111114;
                    } else {
                        boolean z11111117 = z11;
                        nf nfVar1111115 = nfVarG;
                        s2Var3 = s2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z12 = z11111117;
                        nfVar3 = nfVar1111115;
                        z13 = true;
                        function32 = function10;
                    }
                }
                mVarA.H();
                Function2<? super m, ? super Integer, Unit> function31113 = function28;
                if (w.P()) {
                    w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                if ((i9 & 14) == 4) {
                    z14 = z13;
                } else {
                    z14 = r19;
                }
                z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                objN = mVarA.N();
                if (z15) {
                    obj = null;
                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                    mVarA.G(objN);
                } else {
                    obj = null;
                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                    mVarA.G(objN);
                }
                String text16 = ((TransformedText) objN).getText().getText();
                y2 y2Var16 = y2.Outlined;
                vf.Attached attached16 = new vf.Attached(false, null, null, 7, null);
                if (function26 == null) {
                    mVarA.s(1927058812);
                    mVarA.q();
                    bVarE = null;
                } else {
                    mVarA.s(1927058813);
                    bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                    mVarA.q();
                }
                int i31118 = i9 >> 9;
                int i31119 = i36 << 21;
                int i41110 = ((i9 << 3) & 896) | 6 | (458752 & i31118) | (3670016 & i31118) | (i31119 & 29360128) | (i31119 & 234881024) | (i31119 & 1879048192);
                int i41111 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i31118 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                mVar2 = mVarA;
                Function2<? super m, ? super Integer, Unit> function31114 = function20;
                p2.l(y2Var16, text16, function2, attached16, bVarE, function31114, function27, function30, function31, function31113, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i41110, i41111);
                if (w.P()) {
                    w.X();
                }
                function15 = function31113;
                function16 = function29;
                s2Var2 = s2Var3;
                function17 = function32;
                function13 = function30;
                function14 = function31;
                function19 = function31114;
                function12 = function27;
                z10 = z12;
                nfVar2 = nfVar3;
                function18 = function26;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z10 = z7;
                function12 = function5;
                function13 = function6;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                nfVar2 = nfVar;
                s2Var2 = s2Var;
                function17 = function10;
                function18 = function11;
                function19 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.u9
                    public final Object invoke(Object obj2, Object obj3) {
                        return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        if ((i8 & 4) != 0) {
            i9 |= 384;
        } else if ((i6 & 384) == 0) {
            if (mVarA.t(z5)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i9 |= i10;
        }
        if ((i8 & 8) != 0) {
            if ((i6 & 3072) == 0) {
                z8 = z6;
                if (mVarA.t(z8)) {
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
                if (mVarA.changed(e1Var)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i9 |= i13;
            }
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.changed(kVar)) {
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
                if (mVarA.t(z7)) {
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
                    if (mVarA.P(function11)) {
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
                    if (mVarA.P(function4)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i9 |= i20;
                }
                i21 = i8 & 512;
                if (i21 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function5)) {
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
                        if (mVarA.P(function6)) {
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
                        if (mVarA.P(function7)) {
                            i27 = 32;
                        } else {
                            i27 = 16;
                        }
                        i24 |= i27;
                    }
                    i28 = i24;
                    i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                    if (i29 != 0) {
                        i30 = i28 | 384;
                    } else if ((i7 & 384) == 0) {
                        i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                    } else {
                        i30 = i28;
                    }
                    i31 = i8 & 8192;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i7 & 3072) == 0) {
                            i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                            if (mVarA.P(function10)) {
                                i34 = 1048576;
                            } else {
                                i34 = 524288;
                            }
                            i32 |= i34;
                        }
                        if ((i8 & 131072) != 0) {
                            i32 |= 12582912;
                        } else if ((i7 & 12582912) == 0) {
                            if (mVarA.changed(this)) {
                                i35 = 8388608;
                            } else {
                                i35 = 4194304;
                            }
                            i32 |= i35;
                        }
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (mVarA.e(z9, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i15 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z7;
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
                                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    nfVarG = nfVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    s2VarJ = s2Var;
                                }
                                if (i33 != 0) {
                                    s2 s2Var1115 = s2VarJ;
                                    boolean z11111118 = z11;
                                    nf nfVar1111116 = nfVarG;
                                    v1.b bVarE1113 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                    s2Var3 = s2Var1115;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z12 = z11111118;
                                    function32 = bVarE1113;
                                    function26 = function11;
                                    function30 = function22;
                                    z13 = true;
                                    i36 = i32;
                                    nfVar3 = nfVar1111116;
                                } else {
                                    boolean z11111119 = z11;
                                    nf nfVar1111117 = nfVarG;
                                    s2Var3 = s2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z12 = z11111119;
                                    nfVar3 = nfVar1111117;
                                    z13 = true;
                                    function32 = function10;
                                }
                            } else {
                                if (i15 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z7;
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
                                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                                    i32 &= -57345;
                                } else {
                                    nfVarG = nfVar;
                                }
                                if ((i8 & 32768) != 0) {
                                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i32 &= -458753;
                                } else {
                                    s2VarJ = s2Var;
                                }
                                if (i33 != 0) {
                                    s2 s2Var1116 = s2VarJ;
                                    boolean z111111110 = z11;
                                    nf nfVar1111118 = nfVarG;
                                    v1.b bVarE1114 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                    s2Var3 = s2Var1116;
                                    function27 = function21;
                                    function28 = function24;
                                    function29 = function25;
                                    function31 = function23;
                                    z12 = z111111110;
                                    function32 = bVarE1114;
                                    function26 = function11;
                                    function30 = function22;
                                    z13 = true;
                                    i36 = i32;
                                    nfVar3 = nfVar1111118;
                                } else {
                                    boolean z111111111 = z11;
                                    nf nfVar1111119 = nfVarG;
                                    s2Var3 = s2VarJ;
                                    function26 = function11;
                                    function27 = function21;
                                    function28 = function24;
                                    i36 = i32;
                                    function29 = function25;
                                    function30 = function22;
                                    function31 = function23;
                                    z12 = z111111111;
                                    nfVar3 = nfVar1111119;
                                    z13 = true;
                                    function32 = function10;
                                }
                            }
                            mVarA.H();
                            Function2<? super m, ? super Integer, Unit> function31115 = function28;
                            if (w.P()) {
                                w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            if ((i9 & 14) == 4) {
                                z14 = z13;
                            } else {
                                z14 = r19;
                            }
                            z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                            objN = mVarA.N();
                            if (z15) {
                                obj = null;
                                objN = e1Var.filter(new j3.e(str, null, 2, null));
                                mVarA.G(objN);
                            } else {
                                obj = null;
                                objN = e1Var.filter(new j3.e(str, null, 2, null));
                                mVarA.G(objN);
                            }
                            String text17 = ((TransformedText) objN).getText().getText();
                            y2 y2Var17 = y2.Outlined;
                            vf.Attached attached17 = new vf.Attached(false, null, null, 7, null);
                            if (function26 == null) {
                                mVarA.s(1927058812);
                                mVarA.q();
                                bVarE = null;
                            } else {
                                mVarA.s(1927058813);
                                bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                                mVarA.q();
                            }
                            int i311110 = i9 >> 9;
                            int i311111 = i36 << 21;
                            int i41112 = ((i9 << 3) & 896) | 6 | (458752 & i311110) | (3670016 & i311110) | (i311111 & 29360128) | (i311111 & 234881024) | (i311111 & 1879048192);
                            int i41113 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i311110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                            mVar2 = mVarA;
                            Function2<? super m, ? super Integer, Unit> function31116 = function20;
                            p2.l(y2Var17, text17, function2, attached17, bVarE, function31116, function27, function30, function31, function31115, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i41112, i41113);
                            if (w.P()) {
                                w.X();
                            }
                            function15 = function31115;
                            function16 = function29;
                            s2Var2 = s2Var3;
                            function17 = function32;
                            function13 = function30;
                            function14 = function31;
                            function19 = function31116;
                            function12 = function27;
                            z10 = z12;
                            nfVar2 = nfVar3;
                            function18 = function26;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            z10 = z7;
                            function12 = function5;
                            function13 = function6;
                            function14 = function7;
                            function15 = function8;
                            function16 = function9;
                            nfVar2 = nfVar;
                            s2Var2 = s2Var;
                            function17 = function10;
                            function18 = function11;
                            function19 = function4;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.u9
                                public final Object invoke(Object obj2, Object obj3) {
                                    return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                        if (mVarA.P(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var1117 = s2VarJ;
                                boolean z111111112 = z11;
                                nf nfVar11111110 = nfVarG;
                                v1.b bVarE1115 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var1117;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z111111112;
                                function32 = bVarE1115;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar11111110;
                            } else {
                                boolean z111111113 = z11;
                                nf nfVar11111111 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z111111113;
                                nfVar3 = nfVar11111111;
                                z13 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var1118 = s2VarJ;
                                boolean z111111114 = z11;
                                nf nfVar11111112 = nfVarG;
                                v1.b bVarE1116 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var1118;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z111111114;
                                function32 = bVarE1116;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar11111112;
                            } else {
                                boolean z111111115 = z11;
                                nf nfVar11111113 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z111111115;
                                nfVar3 = nfVar11111113;
                                z13 = true;
                                function32 = function10;
                            }
                        }
                        mVarA.H();
                        Function2<? super m, ? super Integer, Unit> function31117 = function28;
                        if (w.P()) {
                            w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z14 = z13;
                        } else {
                            z14 = r19;
                        }
                        z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                        objN = mVarA.N();
                        if (z15) {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        } else {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        }
                        String text18 = ((TransformedText) objN).getText().getText();
                        y2 y2Var18 = y2.Outlined;
                        vf.Attached attached18 = new vf.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            mVarA.s(1927058812);
                            mVarA.q();
                            bVarE = null;
                        } else {
                            mVarA.s(1927058813);
                            bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                            mVarA.q();
                        }
                        int i311112 = i9 >> 9;
                        int i311113 = i36 << 21;
                        int i41114 = ((i9 << 3) & 896) | 6 | (458752 & i311112) | (3670016 & i311112) | (i311113 & 29360128) | (i311113 & 234881024) | (i311113 & 1879048192);
                        int i41115 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i311112 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        mVar2 = mVarA;
                        Function2<? super m, ? super Integer, Unit> function31118 = function20;
                        p2.l(y2Var18, text18, function2, attached18, bVarE, function31118, function27, function30, function31, function31117, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i41114, i41115);
                        if (w.P()) {
                            w.X();
                        }
                        function15 = function31117;
                        function16 = function29;
                        s2Var2 = s2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function31118;
                        function12 = function27;
                        z10 = z12;
                        nfVar2 = nfVar3;
                        function18 = function26;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z10 = z7;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        nfVar2 = nfVar;
                        s2Var2 = s2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u9
                            public final Object invoke(Object obj2, Object obj3) {
                                return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                i23 = i8 & 1024;
                if (i23 != 0) {
                    i24 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function6)) {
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
                    if (mVarA.P(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                        if (mVarA.P(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var1119 = s2VarJ;
                                boolean z111111116 = z11;
                                nf nfVar11111114 = nfVarG;
                                v1.b bVarE1117 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var1119;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z111111116;
                                function32 = bVarE1117;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar11111114;
                            } else {
                                boolean z111111117 = z11;
                                nf nfVar11111115 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z111111117;
                                nfVar3 = nfVar11111115;
                                z13 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var11110 = s2VarJ;
                                boolean z111111118 = z11;
                                nf nfVar11111116 = nfVarG;
                                v1.b bVarE1118 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var11110;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z111111118;
                                function32 = bVarE1118;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar11111116;
                            } else {
                                boolean z111111119 = z11;
                                nf nfVar11111117 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z111111119;
                                nfVar3 = nfVar11111117;
                                z13 = true;
                                function32 = function10;
                            }
                        }
                        mVarA.H();
                        Function2<? super m, ? super Integer, Unit> function31119 = function28;
                        if (w.P()) {
                            w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z14 = z13;
                        } else {
                            z14 = r19;
                        }
                        z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                        objN = mVarA.N();
                        if (z15) {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        } else {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        }
                        String text19 = ((TransformedText) objN).getText().getText();
                        y2 y2Var19 = y2.Outlined;
                        vf.Attached attached19 = new vf.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            mVarA.s(1927058812);
                            mVarA.q();
                            bVarE = null;
                        } else {
                            mVarA.s(1927058813);
                            bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                            mVarA.q();
                        }
                        int i311114 = i9 >> 9;
                        int i311115 = i36 << 21;
                        int i41116 = ((i9 << 3) & 896) | 6 | (458752 & i311114) | (3670016 & i311114) | (i311115 & 29360128) | (i311115 & 234881024) | (i311115 & 1879048192);
                        int i41117 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i311114 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        mVar2 = mVarA;
                        Function2<? super m, ? super Integer, Unit> function311110 = function20;
                        p2.l(y2Var19, text19, function2, attached19, bVarE, function311110, function27, function30, function31, function31119, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i41116, i41117);
                        if (w.P()) {
                            w.X();
                        }
                        function15 = function31119;
                        function16 = function29;
                        s2Var2 = s2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function311110;
                        function12 = function27;
                        z10 = z12;
                        nfVar2 = nfVar3;
                        function18 = function26;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z10 = z7;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        nfVar2 = nfVar;
                        s2Var2 = s2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u9
                            public final Object invoke(Object obj2, Object obj3) {
                                return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                    if (mVarA.P(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var11111 = s2VarJ;
                            boolean z1111111110 = z11;
                            nf nfVar11111118 = nfVarG;
                            v1.b bVarE1119 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var11111;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z1111111110;
                            function32 = bVarE1119;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar11111118;
                        } else {
                            boolean z1111111111 = z11;
                            nf nfVar11111119 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z1111111111;
                            nfVar3 = nfVar11111119;
                            z13 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var11112 = s2VarJ;
                            boolean z1111111112 = z11;
                            nf nfVar111111110 = nfVarG;
                            v1.b bVarE11110 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var11112;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z1111111112;
                            function32 = bVarE11110;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar111111110;
                        } else {
                            boolean z1111111113 = z11;
                            nf nfVar111111111 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z1111111113;
                            nfVar3 = nfVar111111111;
                            z13 = true;
                            function32 = function10;
                        }
                    }
                    mVarA.H();
                    Function2<? super m, ? super Integer, Unit> function311111 = function28;
                    if (w.P()) {
                        w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z14 = z13;
                    } else {
                        z14 = r19;
                    }
                    z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                    objN = mVarA.N();
                    if (z15) {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    } else {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    }
                    String text110 = ((TransformedText) objN).getText().getText();
                    y2 y2Var110 = y2.Outlined;
                    vf.Attached attached110 = new vf.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        mVarA.s(1927058812);
                        mVarA.q();
                        bVarE = null;
                    } else {
                        mVarA.s(1927058813);
                        bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                        mVarA.q();
                    }
                    int i311116 = i9 >> 9;
                    int i311117 = i36 << 21;
                    int i41118 = ((i9 << 3) & 896) | 6 | (458752 & i311116) | (3670016 & i311116) | (i311117 & 29360128) | (i311117 & 234881024) | (i311117 & 1879048192);
                    int i41119 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i311116 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    mVar2 = mVarA;
                    Function2<? super m, ? super Integer, Unit> function311112 = function20;
                    p2.l(y2Var110, text110, function2, attached110, bVarE, function311112, function27, function30, function31, function311111, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i41118, i41119);
                    if (w.P()) {
                        w.X();
                    }
                    function15 = function311111;
                    function16 = function29;
                    s2Var2 = s2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function311112;
                    function12 = function27;
                    z10 = z12;
                    nfVar2 = nfVar3;
                    function18 = function26;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z10 = z7;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    nfVar2 = nfVar;
                    s2Var2 = s2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u9
                        public final Object invoke(Object obj2, Object obj3) {
                            return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function5)) {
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
                    if (mVarA.P(function6)) {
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
                    if (mVarA.P(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                        if (mVarA.P(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var11113 = s2VarJ;
                                boolean z1111111114 = z11;
                                nf nfVar111111112 = nfVarG;
                                v1.b bVarE11111 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var11113;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z1111111114;
                                function32 = bVarE11111;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar111111112;
                            } else {
                                boolean z1111111115 = z11;
                                nf nfVar111111113 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z1111111115;
                                nfVar3 = nfVar111111113;
                                z13 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var11114 = s2VarJ;
                                boolean z1111111116 = z11;
                                nf nfVar111111114 = nfVarG;
                                v1.b bVarE11112 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var11114;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z1111111116;
                                function32 = bVarE11112;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar111111114;
                            } else {
                                boolean z1111111117 = z11;
                                nf nfVar111111115 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z1111111117;
                                nfVar3 = nfVar111111115;
                                z13 = true;
                                function32 = function10;
                            }
                        }
                        mVarA.H();
                        Function2<? super m, ? super Integer, Unit> function311113 = function28;
                        if (w.P()) {
                            w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z14 = z13;
                        } else {
                            z14 = r19;
                        }
                        z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                        objN = mVarA.N();
                        if (z15) {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        } else {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        }
                        String text111 = ((TransformedText) objN).getText().getText();
                        y2 y2Var111 = y2.Outlined;
                        vf.Attached attached111 = new vf.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            mVarA.s(1927058812);
                            mVarA.q();
                            bVarE = null;
                        } else {
                            mVarA.s(1927058813);
                            bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                            mVarA.q();
                        }
                        int i311118 = i9 >> 9;
                        int i311119 = i36 << 21;
                        int i411110 = ((i9 << 3) & 896) | 6 | (458752 & i311118) | (3670016 & i311118) | (i311119 & 29360128) | (i311119 & 234881024) | (i311119 & 1879048192);
                        int i411111 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i311118 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        mVar2 = mVarA;
                        Function2<? super m, ? super Integer, Unit> function311114 = function20;
                        p2.l(y2Var111, text111, function2, attached111, bVarE, function311114, function27, function30, function31, function311113, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i411110, i411111);
                        if (w.P()) {
                            w.X();
                        }
                        function15 = function311113;
                        function16 = function29;
                        s2Var2 = s2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function311114;
                        function12 = function27;
                        z10 = z12;
                        nfVar2 = nfVar3;
                        function18 = function26;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z10 = z7;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        nfVar2 = nfVar;
                        s2Var2 = s2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u9
                            public final Object invoke(Object obj2, Object obj3) {
                                return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                    if (mVarA.P(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var11115 = s2VarJ;
                            boolean z1111111118 = z11;
                            nf nfVar111111116 = nfVarG;
                            v1.b bVarE11113 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var11115;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z1111111118;
                            function32 = bVarE11113;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar111111116;
                        } else {
                            boolean z1111111119 = z11;
                            nf nfVar111111117 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z1111111119;
                            nfVar3 = nfVar111111117;
                            z13 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var11116 = s2VarJ;
                            boolean z11111111110 = z11;
                            nf nfVar111111118 = nfVarG;
                            v1.b bVarE11114 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var11116;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z11111111110;
                            function32 = bVarE11114;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar111111118;
                        } else {
                            boolean z11111111111 = z11;
                            nf nfVar111111119 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z11111111111;
                            nfVar3 = nfVar111111119;
                            z13 = true;
                            function32 = function10;
                        }
                    }
                    mVarA.H();
                    Function2<? super m, ? super Integer, Unit> function311115 = function28;
                    if (w.P()) {
                        w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z14 = z13;
                    } else {
                        z14 = r19;
                    }
                    z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                    objN = mVarA.N();
                    if (z15) {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    } else {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    }
                    String text112 = ((TransformedText) objN).getText().getText();
                    y2 y2Var112 = y2.Outlined;
                    vf.Attached attached112 = new vf.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        mVarA.s(1927058812);
                        mVarA.q();
                        bVarE = null;
                    } else {
                        mVarA.s(1927058813);
                        bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                        mVarA.q();
                    }
                    int i3111110 = i9 >> 9;
                    int i3111111 = i36 << 21;
                    int i411112 = ((i9 << 3) & 896) | 6 | (458752 & i3111110) | (3670016 & i3111110) | (i3111111 & 29360128) | (i3111111 & 234881024) | (i3111111 & 1879048192);
                    int i411113 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i3111110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    mVar2 = mVarA;
                    Function2<? super m, ? super Integer, Unit> function311116 = function20;
                    p2.l(y2Var112, text112, function2, attached112, bVarE, function311116, function27, function30, function31, function311115, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i411112, i411113);
                    if (w.P()) {
                        w.X();
                    }
                    function15 = function311115;
                    function16 = function29;
                    s2Var2 = s2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function311116;
                    function12 = function27;
                    z10 = z12;
                    nfVar2 = nfVar3;
                    function18 = function26;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z10 = z7;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    nfVar2 = nfVar;
                    s2Var2 = s2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u9
                        public final Object invoke(Object obj2, Object obj3) {
                            return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i23 = i8 & 1024;
            if (i23 != 0) {
                i24 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function6)) {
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
                if (mVarA.P(function7)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i8 & NotificationCompat.FLAG_BUBBLE;
            if (i29 != 0) {
                i30 = i28 | 384;
            } else if ((i7 & 384) == 0) {
                i30 = i28 | (mVarA.P(function8) ? 256 : 128);
            } else {
                i30 = i28;
            }
            i31 = i8 & 8192;
            if (i31 != 0) {
                i32 = i30;
                if ((i7 & 3072) == 0) {
                    i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                    if (mVarA.P(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var11117 = s2VarJ;
                            boolean z11111111112 = z11;
                            nf nfVar1111111110 = nfVarG;
                            v1.b bVarE11115 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var11117;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z11111111112;
                            function32 = bVarE11115;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar1111111110;
                        } else {
                            boolean z11111111113 = z11;
                            nf nfVar1111111111 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z11111111113;
                            nfVar3 = nfVar1111111111;
                            z13 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var11118 = s2VarJ;
                            boolean z11111111114 = z11;
                            nf nfVar1111111112 = nfVarG;
                            v1.b bVarE11116 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var11118;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z11111111114;
                            function32 = bVarE11116;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar1111111112;
                        } else {
                            boolean z11111111115 = z11;
                            nf nfVar1111111113 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z11111111115;
                            nfVar3 = nfVar1111111113;
                            z13 = true;
                            function32 = function10;
                        }
                    }
                    mVarA.H();
                    Function2<? super m, ? super Integer, Unit> function311117 = function28;
                    if (w.P()) {
                        w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z14 = z13;
                    } else {
                        z14 = r19;
                    }
                    z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                    objN = mVarA.N();
                    if (z15) {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    } else {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    }
                    String text113 = ((TransformedText) objN).getText().getText();
                    y2 y2Var113 = y2.Outlined;
                    vf.Attached attached113 = new vf.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        mVarA.s(1927058812);
                        mVarA.q();
                        bVarE = null;
                    } else {
                        mVarA.s(1927058813);
                        bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                        mVarA.q();
                    }
                    int i3111112 = i9 >> 9;
                    int i3111113 = i36 << 21;
                    int i411114 = ((i9 << 3) & 896) | 6 | (458752 & i3111112) | (3670016 & i3111112) | (i3111113 & 29360128) | (i3111113 & 234881024) | (i3111113 & 1879048192);
                    int i411115 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i3111112 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    mVar2 = mVarA;
                    Function2<? super m, ? super Integer, Unit> function311118 = function20;
                    p2.l(y2Var113, text113, function2, attached113, bVarE, function311118, function27, function30, function31, function311117, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i411114, i411115);
                    if (w.P()) {
                        w.X();
                    }
                    function15 = function311117;
                    function16 = function29;
                    s2Var2 = s2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function311118;
                    function12 = function27;
                    z10 = z12;
                    nfVar2 = nfVar3;
                    function18 = function26;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z10 = z7;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    nfVar2 = nfVar;
                    s2Var2 = s2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u9
                        public final Object invoke(Object obj2, Object obj3) {
                            return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                if (mVarA.P(function10)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i32 |= i34;
            }
            if ((i8 & 131072) != 0) {
                i32 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (mVarA.changed(this)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i32 |= i35;
            }
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z11 = false;
                    } else {
                        z11 = z7;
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
                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        nfVarG = nfVar;
                    }
                    if ((i8 & 32768) != 0) {
                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        s2VarJ = s2Var;
                    }
                    if (i33 != 0) {
                        s2 s2Var11119 = s2VarJ;
                        boolean z11111111116 = z11;
                        nf nfVar1111111114 = nfVarG;
                        v1.b bVarE11117 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                        s2Var3 = s2Var11119;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z12 = z11111111116;
                        function32 = bVarE11117;
                        function26 = function11;
                        function30 = function22;
                        z13 = true;
                        i36 = i32;
                        nfVar3 = nfVar1111111114;
                    } else {
                        boolean z11111111117 = z11;
                        nf nfVar1111111115 = nfVarG;
                        s2Var3 = s2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z12 = z11111111117;
                        nfVar3 = nfVar1111111115;
                        z13 = true;
                        function32 = function10;
                    }
                } else {
                    if (i15 != 0) {
                        z11 = false;
                    } else {
                        z11 = z7;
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
                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        nfVarG = nfVar;
                    }
                    if ((i8 & 32768) != 0) {
                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        s2VarJ = s2Var;
                    }
                    if (i33 != 0) {
                        s2 s2Var111110 = s2VarJ;
                        boolean z11111111118 = z11;
                        nf nfVar1111111116 = nfVarG;
                        v1.b bVarE11118 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                        s2Var3 = s2Var111110;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z12 = z11111111118;
                        function32 = bVarE11118;
                        function26 = function11;
                        function30 = function22;
                        z13 = true;
                        i36 = i32;
                        nfVar3 = nfVar1111111116;
                    } else {
                        boolean z11111111119 = z11;
                        nf nfVar1111111117 = nfVarG;
                        s2Var3 = s2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z12 = z11111111119;
                        nfVar3 = nfVar1111111117;
                        z13 = true;
                        function32 = function10;
                    }
                }
                mVarA.H();
                Function2<? super m, ? super Integer, Unit> function311119 = function28;
                if (w.P()) {
                    w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                if ((i9 & 14) == 4) {
                    z14 = z13;
                } else {
                    z14 = r19;
                }
                z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                objN = mVarA.N();
                if (z15) {
                    obj = null;
                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                    mVarA.G(objN);
                } else {
                    obj = null;
                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                    mVarA.G(objN);
                }
                String text114 = ((TransformedText) objN).getText().getText();
                y2 y2Var114 = y2.Outlined;
                vf.Attached attached114 = new vf.Attached(false, null, null, 7, null);
                if (function26 == null) {
                    mVarA.s(1927058812);
                    mVarA.q();
                    bVarE = null;
                } else {
                    mVarA.s(1927058813);
                    bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                    mVarA.q();
                }
                int i3111114 = i9 >> 9;
                int i3111115 = i36 << 21;
                int i411116 = ((i9 << 3) & 896) | 6 | (458752 & i3111114) | (3670016 & i3111114) | (i3111115 & 29360128) | (i3111115 & 234881024) | (i3111115 & 1879048192);
                int i411117 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i3111114 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                mVar2 = mVarA;
                Function2<? super m, ? super Integer, Unit> function3111110 = function20;
                p2.l(y2Var114, text114, function2, attached114, bVarE, function3111110, function27, function30, function31, function311119, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i411116, i411117);
                if (w.P()) {
                    w.X();
                }
                function15 = function311119;
                function16 = function29;
                s2Var2 = s2Var3;
                function17 = function32;
                function13 = function30;
                function14 = function31;
                function19 = function3111110;
                function12 = function27;
                z10 = z12;
                nfVar2 = nfVar3;
                function18 = function26;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z10 = z7;
                function12 = function5;
                function13 = function6;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                nfVar2 = nfVar;
                s2Var2 = s2Var;
                function17 = function10;
                function18 = function11;
                function19 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.u9
                    public final Object invoke(Object obj2, Object obj3) {
                        return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        z8 = z6;
        i12 = 8192;
        if ((i8 & 16) != 0) {
            i9 |= 24576;
        } else if ((i6 & 24576) == 0) {
            if (mVarA.changed(e1Var)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i9 |= i13;
        }
        if ((i8 & 32) != 0) {
            i9 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA.changed(kVar)) {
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
            if (mVarA.t(z7)) {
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
                if (mVarA.P(function11)) {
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
                if (mVarA.P(function4)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i9 |= i20;
            }
            i21 = i8 & 512;
            if (i21 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function5)) {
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
                    if (mVarA.P(function6)) {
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
                    if (mVarA.P(function7)) {
                        i27 = 32;
                    } else {
                        i27 = 16;
                    }
                    i24 |= i27;
                }
                i28 = i24;
                i29 = i8 & NotificationCompat.FLAG_BUBBLE;
                if (i29 != 0) {
                    i30 = i28 | 384;
                } else if ((i7 & 384) == 0) {
                    i30 = i28 | (mVarA.P(function8) ? 256 : 128);
                } else {
                    i30 = i28;
                }
                i31 = i8 & 8192;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i7 & 3072) == 0) {
                        i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                        if (mVarA.P(function10)) {
                            i34 = 1048576;
                        } else {
                            i34 = 524288;
                        }
                        i32 |= i34;
                    }
                    if ((i8 & 131072) != 0) {
                        i32 |= 12582912;
                    } else if ((i7 & 12582912) == 0) {
                        if (mVarA.changed(this)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i32 |= i35;
                    }
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (mVarA.e(z9, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var111111 = s2VarJ;
                                boolean z111111111110 = z11;
                                nf nfVar1111111118 = nfVarG;
                                v1.b bVarE11119 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var111111;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z111111111110;
                                function32 = bVarE11119;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar1111111118;
                            } else {
                                boolean z111111111111 = z11;
                                nf nfVar1111111119 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z111111111111;
                                nfVar3 = nfVar1111111119;
                                z13 = true;
                                function32 = function10;
                            }
                        } else {
                            if (i15 != 0) {
                                z11 = false;
                            } else {
                                z11 = z7;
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
                                nfVarG = g(mVarA, (i32 >> 21) & 14);
                                i32 &= -57345;
                            } else {
                                nfVarG = nfVar;
                            }
                            if ((i8 & 32768) != 0) {
                                s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i32 &= -458753;
                            } else {
                                s2VarJ = s2Var;
                            }
                            if (i33 != 0) {
                                s2 s2Var111112 = s2VarJ;
                                boolean z111111111112 = z11;
                                nf nfVar11111111110 = nfVarG;
                                v1.b bVarE111110 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                                s2Var3 = s2Var111112;
                                function27 = function21;
                                function28 = function24;
                                function29 = function25;
                                function31 = function23;
                                z12 = z111111111112;
                                function32 = bVarE111110;
                                function26 = function11;
                                function30 = function22;
                                z13 = true;
                                i36 = i32;
                                nfVar3 = nfVar11111111110;
                            } else {
                                boolean z111111111113 = z11;
                                nf nfVar11111111111 = nfVarG;
                                s2Var3 = s2VarJ;
                                function26 = function11;
                                function27 = function21;
                                function28 = function24;
                                i36 = i32;
                                function29 = function25;
                                function30 = function22;
                                function31 = function23;
                                z12 = z111111111113;
                                nfVar3 = nfVar11111111111;
                                z13 = true;
                                function32 = function10;
                            }
                        }
                        mVarA.H();
                        Function2<? super m, ? super Integer, Unit> function3111111 = function28;
                        if (w.P()) {
                            w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        if ((i9 & 14) == 4) {
                            z14 = z13;
                        } else {
                            z14 = r19;
                        }
                        z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                        objN = mVarA.N();
                        if (z15) {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        } else {
                            obj = null;
                            objN = e1Var.filter(new j3.e(str, null, 2, null));
                            mVarA.G(objN);
                        }
                        String text115 = ((TransformedText) objN).getText().getText();
                        y2 y2Var115 = y2.Outlined;
                        vf.Attached attached115 = new vf.Attached(false, null, null, 7, null);
                        if (function26 == null) {
                            mVarA.s(1927058812);
                            mVarA.q();
                            bVarE = null;
                        } else {
                            mVarA.s(1927058813);
                            bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                            mVarA.q();
                        }
                        int i3111116 = i9 >> 9;
                        int i3111117 = i36 << 21;
                        int i411118 = ((i9 << 3) & 896) | 6 | (458752 & i3111116) | (3670016 & i3111116) | (i3111117 & 29360128) | (i3111117 & 234881024) | (i3111117 & 1879048192);
                        int i411119 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i3111116 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                        mVar2 = mVarA;
                        Function2<? super m, ? super Integer, Unit> function3111112 = function20;
                        p2.l(y2Var115, text115, function2, attached115, bVarE, function3111112, function27, function30, function31, function3111111, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i411118, i411119);
                        if (w.P()) {
                            w.X();
                        }
                        function15 = function3111111;
                        function16 = function29;
                        s2Var2 = s2Var3;
                        function17 = function32;
                        function13 = function30;
                        function14 = function31;
                        function19 = function3111112;
                        function12 = function27;
                        z10 = z12;
                        nfVar2 = nfVar3;
                        function18 = function26;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z10 = z7;
                        function12 = function5;
                        function13 = function6;
                        function14 = function7;
                        function15 = function8;
                        function16 = function9;
                        nfVar2 = nfVar;
                        s2Var2 = s2Var;
                        function17 = function10;
                        function18 = function11;
                        function19 = function4;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u9
                            public final Object invoke(Object obj2, Object obj3) {
                                return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                    if (mVarA.P(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var111113 = s2VarJ;
                            boolean z111111111114 = z11;
                            nf nfVar11111111112 = nfVarG;
                            v1.b bVarE111111 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var111113;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z111111111114;
                            function32 = bVarE111111;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar11111111112;
                        } else {
                            boolean z111111111115 = z11;
                            nf nfVar11111111113 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z111111111115;
                            nfVar3 = nfVar11111111113;
                            z13 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var111114 = s2VarJ;
                            boolean z111111111116 = z11;
                            nf nfVar11111111114 = nfVarG;
                            v1.b bVarE111112 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var111114;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z111111111116;
                            function32 = bVarE111112;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar11111111114;
                        } else {
                            boolean z111111111117 = z11;
                            nf nfVar11111111115 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z111111111117;
                            nfVar3 = nfVar11111111115;
                            z13 = true;
                            function32 = function10;
                        }
                    }
                    mVarA.H();
                    Function2<? super m, ? super Integer, Unit> function3111113 = function28;
                    if (w.P()) {
                        w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z14 = z13;
                    } else {
                        z14 = r19;
                    }
                    z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                    objN = mVarA.N();
                    if (z15) {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    } else {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    }
                    String text116 = ((TransformedText) objN).getText().getText();
                    y2 y2Var116 = y2.Outlined;
                    vf.Attached attached116 = new vf.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        mVarA.s(1927058812);
                        mVarA.q();
                        bVarE = null;
                    } else {
                        mVarA.s(1927058813);
                        bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                        mVarA.q();
                    }
                    int i3111118 = i9 >> 9;
                    int i3111119 = i36 << 21;
                    int i4111110 = ((i9 << 3) & 896) | 6 | (458752 & i3111118) | (3670016 & i3111118) | (i3111119 & 29360128) | (i3111119 & 234881024) | (i3111119 & 1879048192);
                    int i4111111 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i3111118 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    mVar2 = mVarA;
                    Function2<? super m, ? super Integer, Unit> function3111114 = function20;
                    p2.l(y2Var116, text116, function2, attached116, bVarE, function3111114, function27, function30, function31, function3111113, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i4111110, i4111111);
                    if (w.P()) {
                        w.X();
                    }
                    function15 = function3111113;
                    function16 = function29;
                    s2Var2 = s2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function3111114;
                    function12 = function27;
                    z10 = z12;
                    nfVar2 = nfVar3;
                    function18 = function26;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z10 = z7;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    nfVar2 = nfVar;
                    s2Var2 = s2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u9
                        public final Object invoke(Object obj2, Object obj3) {
                            return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            i23 = i8 & 1024;
            if (i23 != 0) {
                i24 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function6)) {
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
                if (mVarA.P(function7)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i8 & NotificationCompat.FLAG_BUBBLE;
            if (i29 != 0) {
                i30 = i28 | 384;
            } else if ((i7 & 384) == 0) {
                i30 = i28 | (mVarA.P(function8) ? 256 : 128);
            } else {
                i30 = i28;
            }
            i31 = i8 & 8192;
            if (i31 != 0) {
                i32 = i30;
                if ((i7 & 3072) == 0) {
                    i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                    if (mVarA.P(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var111115 = s2VarJ;
                            boolean z111111111118 = z11;
                            nf nfVar11111111116 = nfVarG;
                            v1.b bVarE111113 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var111115;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z111111111118;
                            function32 = bVarE111113;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar11111111116;
                        } else {
                            boolean z111111111119 = z11;
                            nf nfVar11111111117 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z111111111119;
                            nfVar3 = nfVar11111111117;
                            z13 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var111116 = s2VarJ;
                            boolean z1111111111110 = z11;
                            nf nfVar11111111118 = nfVarG;
                            v1.b bVarE111114 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var111116;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z1111111111110;
                            function32 = bVarE111114;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar11111111118;
                        } else {
                            boolean z1111111111111 = z11;
                            nf nfVar11111111119 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z1111111111111;
                            nfVar3 = nfVar11111111119;
                            z13 = true;
                            function32 = function10;
                        }
                    }
                    mVarA.H();
                    Function2<? super m, ? super Integer, Unit> function3111115 = function28;
                    if (w.P()) {
                        w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z14 = z13;
                    } else {
                        z14 = r19;
                    }
                    z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                    objN = mVarA.N();
                    if (z15) {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    } else {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    }
                    String text117 = ((TransformedText) objN).getText().getText();
                    y2 y2Var117 = y2.Outlined;
                    vf.Attached attached117 = new vf.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        mVarA.s(1927058812);
                        mVarA.q();
                        bVarE = null;
                    } else {
                        mVarA.s(1927058813);
                        bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                        mVarA.q();
                    }
                    int i31111110 = i9 >> 9;
                    int i31111111 = i36 << 21;
                    int i4111112 = ((i9 << 3) & 896) | 6 | (458752 & i31111110) | (3670016 & i31111110) | (i31111111 & 29360128) | (i31111111 & 234881024) | (i31111111 & 1879048192);
                    int i4111113 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i31111110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    mVar2 = mVarA;
                    Function2<? super m, ? super Integer, Unit> function3111116 = function20;
                    p2.l(y2Var117, text117, function2, attached117, bVarE, function3111116, function27, function30, function31, function3111115, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i4111112, i4111113);
                    if (w.P()) {
                        w.X();
                    }
                    function15 = function3111115;
                    function16 = function29;
                    s2Var2 = s2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function3111116;
                    function12 = function27;
                    z10 = z12;
                    nfVar2 = nfVar3;
                    function18 = function26;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z10 = z7;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    nfVar2 = nfVar;
                    s2Var2 = s2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u9
                        public final Object invoke(Object obj2, Object obj3) {
                            return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                if (mVarA.P(function10)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i32 |= i34;
            }
            if ((i8 & 131072) != 0) {
                i32 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (mVarA.changed(this)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i32 |= i35;
            }
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z11 = false;
                    } else {
                        z11 = z7;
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
                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        nfVarG = nfVar;
                    }
                    if ((i8 & 32768) != 0) {
                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        s2VarJ = s2Var;
                    }
                    if (i33 != 0) {
                        s2 s2Var111117 = s2VarJ;
                        boolean z1111111111112 = z11;
                        nf nfVar111111111110 = nfVarG;
                        v1.b bVarE111115 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                        s2Var3 = s2Var111117;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z12 = z1111111111112;
                        function32 = bVarE111115;
                        function26 = function11;
                        function30 = function22;
                        z13 = true;
                        i36 = i32;
                        nfVar3 = nfVar111111111110;
                    } else {
                        boolean z1111111111113 = z11;
                        nf nfVar111111111111 = nfVarG;
                        s2Var3 = s2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z12 = z1111111111113;
                        nfVar3 = nfVar111111111111;
                        z13 = true;
                        function32 = function10;
                    }
                } else {
                    if (i15 != 0) {
                        z11 = false;
                    } else {
                        z11 = z7;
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
                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        nfVarG = nfVar;
                    }
                    if ((i8 & 32768) != 0) {
                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        s2VarJ = s2Var;
                    }
                    if (i33 != 0) {
                        s2 s2Var111118 = s2VarJ;
                        boolean z1111111111114 = z11;
                        nf nfVar111111111112 = nfVarG;
                        v1.b bVarE111116 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                        s2Var3 = s2Var111118;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z12 = z1111111111114;
                        function32 = bVarE111116;
                        function26 = function11;
                        function30 = function22;
                        z13 = true;
                        i36 = i32;
                        nfVar3 = nfVar111111111112;
                    } else {
                        boolean z1111111111115 = z11;
                        nf nfVar111111111113 = nfVarG;
                        s2Var3 = s2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z12 = z1111111111115;
                        nfVar3 = nfVar111111111113;
                        z13 = true;
                        function32 = function10;
                    }
                }
                mVarA.H();
                Function2<? super m, ? super Integer, Unit> function3111117 = function28;
                if (w.P()) {
                    w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                if ((i9 & 14) == 4) {
                    z14 = z13;
                } else {
                    z14 = r19;
                }
                z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                objN = mVarA.N();
                if (z15) {
                    obj = null;
                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                    mVarA.G(objN);
                } else {
                    obj = null;
                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                    mVarA.G(objN);
                }
                String text118 = ((TransformedText) objN).getText().getText();
                y2 y2Var118 = y2.Outlined;
                vf.Attached attached118 = new vf.Attached(false, null, null, 7, null);
                if (function26 == null) {
                    mVarA.s(1927058812);
                    mVarA.q();
                    bVarE = null;
                } else {
                    mVarA.s(1927058813);
                    bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                    mVarA.q();
                }
                int i31111112 = i9 >> 9;
                int i31111113 = i36 << 21;
                int i4111114 = ((i9 << 3) & 896) | 6 | (458752 & i31111112) | (3670016 & i31111112) | (i31111113 & 29360128) | (i31111113 & 234881024) | (i31111113 & 1879048192);
                int i4111115 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i31111112 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                mVar2 = mVarA;
                Function2<? super m, ? super Integer, Unit> function3111118 = function20;
                p2.l(y2Var118, text118, function2, attached118, bVarE, function3111118, function27, function30, function31, function3111117, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i4111114, i4111115);
                if (w.P()) {
                    w.X();
                }
                function15 = function3111117;
                function16 = function29;
                s2Var2 = s2Var3;
                function17 = function32;
                function13 = function30;
                function14 = function31;
                function19 = function3111118;
                function12 = function27;
                z10 = z12;
                nfVar2 = nfVar3;
                function18 = function26;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z10 = z7;
                function12 = function5;
                function13 = function6;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                nfVar2 = nfVar;
                s2Var2 = s2Var;
                function17 = function10;
                function18 = function11;
                function19 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.u9
                    public final Object invoke(Object obj2, Object obj3) {
                        return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i9 |= 100663296;
        i21 = i8 & 512;
        if (i21 != 0) {
            if ((i6 & 805306368) == 0) {
                if (mVarA.P(function5)) {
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
                if (mVarA.P(function6)) {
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
                if (mVarA.P(function7)) {
                    i27 = 32;
                } else {
                    i27 = 16;
                }
                i24 |= i27;
            }
            i28 = i24;
            i29 = i8 & NotificationCompat.FLAG_BUBBLE;
            if (i29 != 0) {
                i30 = i28 | 384;
            } else if ((i7 & 384) == 0) {
                i30 = i28 | (mVarA.P(function8) ? 256 : 128);
            } else {
                i30 = i28;
            }
            i31 = i8 & 8192;
            if (i31 != 0) {
                i32 = i30;
                if ((i7 & 3072) == 0) {
                    i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                    if (mVarA.P(function10)) {
                        i34 = 1048576;
                    } else {
                        i34 = 524288;
                    }
                    i32 |= i34;
                }
                if ((i8 & 131072) != 0) {
                    i32 |= 12582912;
                } else if ((i7 & 12582912) == 0) {
                    if (mVarA.changed(this)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i32 |= i35;
                }
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (mVarA.e(z9, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var111119 = s2VarJ;
                            boolean z1111111111116 = z11;
                            nf nfVar111111111114 = nfVarG;
                            v1.b bVarE111117 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var111119;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z1111111111116;
                            function32 = bVarE111117;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar111111111114;
                        } else {
                            boolean z1111111111117 = z11;
                            nf nfVar111111111115 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z1111111111117;
                            nfVar3 = nfVar111111111115;
                            z13 = true;
                            function32 = function10;
                        }
                    } else {
                        if (i15 != 0) {
                            z11 = false;
                        } else {
                            z11 = z7;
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
                            nfVarG = g(mVarA, (i32 >> 21) & 14);
                            i32 &= -57345;
                        } else {
                            nfVarG = nfVar;
                        }
                        if ((i8 & 32768) != 0) {
                            s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i32 &= -458753;
                        } else {
                            s2VarJ = s2Var;
                        }
                        if (i33 != 0) {
                            s2 s2Var1111110 = s2VarJ;
                            boolean z1111111111118 = z11;
                            nf nfVar111111111116 = nfVarG;
                            v1.b bVarE111118 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                            s2Var3 = s2Var1111110;
                            function27 = function21;
                            function28 = function24;
                            function29 = function25;
                            function31 = function23;
                            z12 = z1111111111118;
                            function32 = bVarE111118;
                            function26 = function11;
                            function30 = function22;
                            z13 = true;
                            i36 = i32;
                            nfVar3 = nfVar111111111116;
                        } else {
                            boolean z1111111111119 = z11;
                            nf nfVar111111111117 = nfVarG;
                            s2Var3 = s2VarJ;
                            function26 = function11;
                            function27 = function21;
                            function28 = function24;
                            i36 = i32;
                            function29 = function25;
                            function30 = function22;
                            function31 = function23;
                            z12 = z1111111111119;
                            nfVar3 = nfVar111111111117;
                            z13 = true;
                            function32 = function10;
                        }
                    }
                    mVarA.H();
                    Function2<? super m, ? super Integer, Unit> function3111119 = function28;
                    if (w.P()) {
                        w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    if ((i9 & 14) == 4) {
                        z14 = z13;
                    } else {
                        z14 = r19;
                    }
                    z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                    objN = mVarA.N();
                    if (z15) {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    } else {
                        obj = null;
                        objN = e1Var.filter(new j3.e(str, null, 2, null));
                        mVarA.G(objN);
                    }
                    String text119 = ((TransformedText) objN).getText().getText();
                    y2 y2Var119 = y2.Outlined;
                    vf.Attached attached119 = new vf.Attached(false, null, null, 7, null);
                    if (function26 == null) {
                        mVarA.s(1927058812);
                        mVarA.q();
                        bVarE = null;
                    } else {
                        mVarA.s(1927058813);
                        bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                        mVarA.q();
                    }
                    int i31111114 = i9 >> 9;
                    int i31111115 = i36 << 21;
                    int i4111116 = ((i9 << 3) & 896) | 6 | (458752 & i31111114) | (3670016 & i31111114) | (i31111115 & 29360128) | (i31111115 & 234881024) | (i31111115 & 1879048192);
                    int i4111117 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i31111114 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                    mVar2 = mVarA;
                    Function2<? super m, ? super Integer, Unit> function31111110 = function20;
                    p2.l(y2Var119, text119, function2, attached119, bVarE, function31111110, function27, function30, function31, function3111119, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i4111116, i4111117);
                    if (w.P()) {
                        w.X();
                    }
                    function15 = function3111119;
                    function16 = function29;
                    s2Var2 = s2Var3;
                    function17 = function32;
                    function13 = function30;
                    function14 = function31;
                    function19 = function31111110;
                    function12 = function27;
                    z10 = z12;
                    nfVar2 = nfVar3;
                    function18 = function26;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z10 = z7;
                    function12 = function5;
                    function13 = function6;
                    function14 = function7;
                    function15 = function8;
                    function16 = function9;
                    nfVar2 = nfVar;
                    s2Var2 = s2Var;
                    function17 = function10;
                    function18 = function11;
                    function19 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u9
                        public final Object invoke(Object obj2, Object obj3) {
                            return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
                if (mVarA.P(function10)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i32 |= i34;
            }
            if ((i8 & 131072) != 0) {
                i32 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (mVarA.changed(this)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i32 |= i35;
            }
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z11 = false;
                    } else {
                        z11 = z7;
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
                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        nfVarG = nfVar;
                    }
                    if ((i8 & 32768) != 0) {
                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        s2VarJ = s2Var;
                    }
                    if (i33 != 0) {
                        s2 s2Var1111111 = s2VarJ;
                        boolean z11111111111110 = z11;
                        nf nfVar111111111118 = nfVarG;
                        v1.b bVarE111119 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                        s2Var3 = s2Var1111111;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z12 = z11111111111110;
                        function32 = bVarE111119;
                        function26 = function11;
                        function30 = function22;
                        z13 = true;
                        i36 = i32;
                        nfVar3 = nfVar111111111118;
                    } else {
                        boolean z11111111111111 = z11;
                        nf nfVar111111111119 = nfVarG;
                        s2Var3 = s2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z12 = z11111111111111;
                        nfVar3 = nfVar111111111119;
                        z13 = true;
                        function32 = function10;
                    }
                } else {
                    if (i15 != 0) {
                        z11 = false;
                    } else {
                        z11 = z7;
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
                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        nfVarG = nfVar;
                    }
                    if ((i8 & 32768) != 0) {
                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        s2VarJ = s2Var;
                    }
                    if (i33 != 0) {
                        s2 s2Var1111112 = s2VarJ;
                        boolean z11111111111112 = z11;
                        nf nfVar1111111111110 = nfVarG;
                        v1.b bVarE1111110 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                        s2Var3 = s2Var1111112;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z12 = z11111111111112;
                        function32 = bVarE1111110;
                        function26 = function11;
                        function30 = function22;
                        z13 = true;
                        i36 = i32;
                        nfVar3 = nfVar1111111111110;
                    } else {
                        boolean z11111111111113 = z11;
                        nf nfVar1111111111111 = nfVarG;
                        s2Var3 = s2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z12 = z11111111111113;
                        nfVar3 = nfVar1111111111111;
                        z13 = true;
                        function32 = function10;
                    }
                }
                mVarA.H();
                Function2<? super m, ? super Integer, Unit> function31111111 = function28;
                if (w.P()) {
                    w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                if ((i9 & 14) == 4) {
                    z14 = z13;
                } else {
                    z14 = r19;
                }
                z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                objN = mVarA.N();
                if (z15) {
                    obj = null;
                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                    mVarA.G(objN);
                } else {
                    obj = null;
                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                    mVarA.G(objN);
                }
                String text1110 = ((TransformedText) objN).getText().getText();
                y2 y2Var1110 = y2.Outlined;
                vf.Attached attached1110 = new vf.Attached(false, null, null, 7, null);
                if (function26 == null) {
                    mVarA.s(1927058812);
                    mVarA.q();
                    bVarE = null;
                } else {
                    mVarA.s(1927058813);
                    bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                    mVarA.q();
                }
                int i31111116 = i9 >> 9;
                int i31111117 = i36 << 21;
                int i4111118 = ((i9 << 3) & 896) | 6 | (458752 & i31111116) | (3670016 & i31111116) | (i31111117 & 29360128) | (i31111117 & 234881024) | (i31111117 & 1879048192);
                int i4111119 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i31111116 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                mVar2 = mVarA;
                Function2<? super m, ? super Integer, Unit> function31111112 = function20;
                p2.l(y2Var1110, text1110, function2, attached1110, bVarE, function31111112, function27, function30, function31, function31111111, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i4111118, i4111119);
                if (w.P()) {
                    w.X();
                }
                function15 = function31111111;
                function16 = function29;
                s2Var2 = s2Var3;
                function17 = function32;
                function13 = function30;
                function14 = function31;
                function19 = function31111112;
                function12 = function27;
                z10 = z12;
                nfVar2 = nfVar3;
                function18 = function26;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z10 = z7;
                function12 = function5;
                function13 = function6;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                nfVar2 = nfVar;
                s2Var2 = s2Var;
                function17 = function10;
                function18 = function11;
                function19 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.u9
                    public final Object invoke(Object obj2, Object obj3) {
                        return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        i23 = i8 & 1024;
        if (i23 != 0) {
            i24 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (mVarA.P(function6)) {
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
            if (mVarA.P(function7)) {
                i27 = 32;
            } else {
                i27 = 16;
            }
            i24 |= i27;
        }
        i28 = i24;
        i29 = i8 & NotificationCompat.FLAG_BUBBLE;
        if (i29 != 0) {
            i30 = i28 | 384;
        } else if ((i7 & 384) == 0) {
            i30 = i28 | (mVarA.P(function8) ? 256 : 128);
        } else {
            i30 = i28;
        }
        i31 = i8 & 8192;
        if (i31 != 0) {
            i32 = i30;
            if ((i7 & 3072) == 0) {
                i32 |= mVarA.P(function9) ? 2048 : 1024;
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
                if (mVarA.P(function10)) {
                    i34 = 1048576;
                } else {
                    i34 = 524288;
                }
                i32 |= i34;
            }
            if ((i8 & 131072) != 0) {
                i32 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                if (mVarA.changed(this)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i32 |= i35;
            }
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (mVarA.e(z9, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        z11 = false;
                    } else {
                        z11 = z7;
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
                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        nfVarG = nfVar;
                    }
                    if ((i8 & 32768) != 0) {
                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        s2VarJ = s2Var;
                    }
                    if (i33 != 0) {
                        s2 s2Var1111113 = s2VarJ;
                        boolean z11111111111114 = z11;
                        nf nfVar1111111111112 = nfVarG;
                        v1.b bVarE1111111 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                        s2Var3 = s2Var1111113;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z12 = z11111111111114;
                        function32 = bVarE1111111;
                        function26 = function11;
                        function30 = function22;
                        z13 = true;
                        i36 = i32;
                        nfVar3 = nfVar1111111111112;
                    } else {
                        boolean z11111111111115 = z11;
                        nf nfVar1111111111113 = nfVarG;
                        s2Var3 = s2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z12 = z11111111111115;
                        nfVar3 = nfVar1111111111113;
                        z13 = true;
                        function32 = function10;
                    }
                } else {
                    if (i15 != 0) {
                        z11 = false;
                    } else {
                        z11 = z7;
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
                        nfVarG = g(mVarA, (i32 >> 21) & 14);
                        i32 &= -57345;
                    } else {
                        nfVarG = nfVar;
                    }
                    if ((i8 & 32768) != 0) {
                        s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i32 &= -458753;
                    } else {
                        s2VarJ = s2Var;
                    }
                    if (i33 != 0) {
                        s2 s2Var1111114 = s2VarJ;
                        boolean z11111111111116 = z11;
                        nf nfVar1111111111114 = nfVarG;
                        v1.b bVarE1111112 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                        s2Var3 = s2Var1111114;
                        function27 = function21;
                        function28 = function24;
                        function29 = function25;
                        function31 = function23;
                        z12 = z11111111111116;
                        function32 = bVarE1111112;
                        function26 = function11;
                        function30 = function22;
                        z13 = true;
                        i36 = i32;
                        nfVar3 = nfVar1111111111114;
                    } else {
                        boolean z11111111111117 = z11;
                        nf nfVar1111111111115 = nfVarG;
                        s2Var3 = s2VarJ;
                        function26 = function11;
                        function27 = function21;
                        function28 = function24;
                        i36 = i32;
                        function29 = function25;
                        function30 = function22;
                        function31 = function23;
                        z12 = z11111111111117;
                        nfVar3 = nfVar1111111111115;
                        z13 = true;
                        function32 = function10;
                    }
                }
                mVarA.H();
                Function2<? super m, ? super Integer, Unit> function31111113 = function28;
                if (w.P()) {
                    w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                if ((i9 & 14) == 4) {
                    z14 = z13;
                } else {
                    z14 = r19;
                }
                z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
                objN = mVarA.N();
                if (z15) {
                    obj = null;
                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                    mVarA.G(objN);
                } else {
                    obj = null;
                    objN = e1Var.filter(new j3.e(str, null, 2, null));
                    mVarA.G(objN);
                }
                String text1111 = ((TransformedText) objN).getText().getText();
                y2 y2Var1111 = y2.Outlined;
                vf.Attached attached1111 = new vf.Attached(false, null, null, 7, null);
                if (function26 == null) {
                    mVarA.s(1927058812);
                    mVarA.q();
                    bVarE = null;
                } else {
                    mVarA.s(1927058813);
                    bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                    mVarA.q();
                }
                int i31111118 = i9 >> 9;
                int i31111119 = i36 << 21;
                int i41111110 = ((i9 << 3) & 896) | 6 | (458752 & i31111118) | (3670016 & i31111118) | (i31111119 & 29360128) | (i31111119 & 234881024) | (i31111119 & 1879048192);
                int i41111111 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i31111118 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
                mVar2 = mVarA;
                Function2<? super m, ? super Integer, Unit> function31111114 = function20;
                p2.l(y2Var1111, text1111, function2, attached1111, bVarE, function31111114, function27, function30, function31, function31111113, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i41111110, i41111111);
                if (w.P()) {
                    w.X();
                }
                function15 = function31111113;
                function16 = function29;
                s2Var2 = s2Var3;
                function17 = function32;
                function13 = function30;
                function14 = function31;
                function19 = function31111114;
                function12 = function27;
                z10 = z12;
                nfVar2 = nfVar3;
                function18 = function26;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z10 = z7;
                function12 = function5;
                function13 = function6;
                function14 = function7;
                function15 = function8;
                function16 = function9;
                nfVar2 = nfVar;
                s2Var2 = s2Var;
                function17 = function10;
                function18 = function11;
                function19 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.u9
                    public final Object invoke(Object obj2, Object obj3) {
                        return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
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
            if (mVarA.P(function10)) {
                i34 = 1048576;
            } else {
                i34 = 524288;
            }
            i32 |= i34;
        }
        if ((i8 & 131072) != 0) {
            i32 |= 12582912;
        } else if ((i7 & 12582912) == 0) {
            if (mVarA.changed(this)) {
                i35 = 8388608;
            } else {
                i35 = 4194304;
            }
            i32 |= i35;
        }
        if ((i9 & 306783379) == 306783378) {
            z9 = true;
        } else {
            z9 = true;
        }
        if (mVarA.e(z9, i9 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i15 != 0) {
                    z11 = false;
                } else {
                    z11 = z7;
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
                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                    i32 &= -57345;
                } else {
                    nfVarG = nfVar;
                }
                if ((i8 & 32768) != 0) {
                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i32 &= -458753;
                } else {
                    s2VarJ = s2Var;
                }
                if (i33 != 0) {
                    s2 s2Var1111115 = s2VarJ;
                    boolean z11111111111118 = z11;
                    nf nfVar1111111111116 = nfVarG;
                    v1.b bVarE1111113 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                    s2Var3 = s2Var1111115;
                    function27 = function21;
                    function28 = function24;
                    function29 = function25;
                    function31 = function23;
                    z12 = z11111111111118;
                    function32 = bVarE1111113;
                    function26 = function11;
                    function30 = function22;
                    z13 = true;
                    i36 = i32;
                    nfVar3 = nfVar1111111111116;
                } else {
                    boolean z11111111111119 = z11;
                    nf nfVar1111111111117 = nfVarG;
                    s2Var3 = s2VarJ;
                    function26 = function11;
                    function27 = function21;
                    function28 = function24;
                    i36 = i32;
                    function29 = function25;
                    function30 = function22;
                    function31 = function23;
                    z12 = z11111111111119;
                    nfVar3 = nfVar1111111111117;
                    z13 = true;
                    function32 = function10;
                }
            } else {
                if (i15 != 0) {
                    z11 = false;
                } else {
                    z11 = z7;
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
                    nfVarG = g(mVarA, (i32 >> 21) & 14);
                    i32 &= -57345;
                } else {
                    nfVarG = nfVar;
                }
                if ((i8 & 32768) != 0) {
                    s2VarJ = j(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i32 &= -458753;
                } else {
                    s2VarJ = s2Var;
                }
                if (i33 != 0) {
                    s2 s2Var1111116 = s2VarJ;
                    boolean z111111111111110 = z11;
                    nf nfVar1111111111118 = nfVarG;
                    v1.b bVarE1111114 = v.e(-896270173, true, new b(z5, z11, kVar, nfVarG), mVarA, 54);
                    s2Var3 = s2Var1111116;
                    function27 = function21;
                    function28 = function24;
                    function29 = function25;
                    function31 = function23;
                    z12 = z111111111111110;
                    function32 = bVarE1111114;
                    function26 = function11;
                    function30 = function22;
                    z13 = true;
                    i36 = i32;
                    nfVar3 = nfVar1111111111118;
                } else {
                    boolean z111111111111111 = z11;
                    nf nfVar1111111111119 = nfVarG;
                    s2Var3 = s2VarJ;
                    function26 = function11;
                    function27 = function21;
                    function28 = function24;
                    i36 = i32;
                    function29 = function25;
                    function30 = function22;
                    function31 = function23;
                    z12 = z111111111111111;
                    nfVar3 = nfVar1111111111119;
                    z13 = true;
                    function32 = function10;
                }
            }
            mVarA.H();
            Function2<? super m, ? super Integer, Unit> function31111115 = function28;
            if (w.P()) {
                w.Y(-1732281618, i9, i36, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
            }
            if ((i9 & 14) == 4) {
                z14 = z13;
            } else {
                z14 = r19;
            }
            z15 = z14 | ((57344 & i9) == 16384 ? z13 : false);
            objN = mVarA.N();
            if (z15) {
                obj = null;
                objN = e1Var.filter(new j3.e(str, null, 2, null));
                mVarA.G(objN);
            } else {
                obj = null;
                objN = e1Var.filter(new j3.e(str, null, 2, null));
                mVarA.G(objN);
            }
            String text1112 = ((TransformedText) objN).getText().getText();
            y2 y2Var1112 = y2.Outlined;
            vf.Attached attached1112 = new vf.Attached(false, null, null, 7, null);
            if (function26 == null) {
                mVarA.s(1927058812);
                mVarA.q();
                bVarE = null;
            } else {
                mVarA.s(1927058813);
                bVarE = v.e(-1459717586, z13, new c(function26), mVarA, 54);
                mVarA.q();
            }
            int i311111110 = i9 >> 9;
            int i311111111 = i36 << 21;
            int i41111112 = ((i9 << 3) & 896) | 6 | (458752 & i311111110) | (3670016 & i311111110) | (i311111111 & 29360128) | (i311111111 & 234881024) | (i311111111 & 1879048192);
            int i41111113 = (i9 & 896) | ((i36 >> 9) & 14) | ((i9 >> 6) & 112) | (i311111110 & 7168) | ((i9 >> 3) & 57344) | (i36 & 458752) | ((i36 << 6) & 3670016) | ((i36 << 3) & 29360128);
            mVar2 = mVarA;
            Function2<? super m, ? super Integer, Unit> function31111116 = function20;
            p2.l(y2Var1112, text1112, function2, attached1112, bVarE, function31111116, function27, function30, function31, function31111115, function29, z8, z5, z12, kVar, s2Var3, nfVar3, function32, mVar2, i41111112, i41111113);
            if (w.P()) {
                w.X();
            }
            function15 = function31111115;
            function16 = function29;
            s2Var2 = s2Var3;
            function17 = function32;
            function13 = function30;
            function14 = function31;
            function19 = function31111116;
            function12 = function27;
            z10 = z12;
            nfVar2 = nfVar3;
            function18 = function26;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            z10 = z7;
            function12 = function5;
            function13 = function6;
            function14 = function7;
            function15 = function8;
            function16 = function9;
            nfVar2 = nfVar;
            s2Var2 = s2Var;
            function17 = function10;
            function18 = function11;
            function19 = function4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.u9
                public final Object invoke(Object obj2, Object obj3) {
                    return v9.f(this.f15332a, str, function2, z5, z6, e1Var, kVar, z10, function18, function19, function12, function13, function14, function15, function16, nfVar2, s2Var2, function17, i6, i7, i8, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    @NotNull
    public final nf g(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-471651810, i6, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1215)");
        }
        nf nfVarK = k(z7.f15925a.a(mVar, 6), mVar, (i6 << 3) & 112);
        if (w.P()) {
            w.X();
        }
        return nfVarK;
    }

    @NotNull
    public final nf h(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, @Nullable SelectionColors selectionColors, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, @Nullable m mVar, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        long j48 = (i11 & 1) != 0 ? i0.INSTANCE.j() : j6;
        long j49 = (i11 & 2) != 0 ? i0.INSTANCE.j() : j7;
        long j50 = (i11 & 4) != 0 ? i0.INSTANCE.j() : j8;
        long j51 = (i11 & 8) != 0 ? i0.INSTANCE.j() : j9;
        long j52 = (i11 & 16) != 0 ? i0.INSTANCE.j() : j10;
        long j53 = (i11 & 32) != 0 ? i0.INSTANCE.j() : j11;
        long j54 = (i11 & 64) != 0 ? i0.INSTANCE.j() : j12;
        long j55 = j48;
        long j56 = (i11 & 128) != 0 ? i0.INSTANCE.j() : j13;
        long j57 = (i11 & 256) != 0 ? i0.INSTANCE.j() : j14;
        long j58 = (i11 & 512) != 0 ? i0.INSTANCE.j() : j15;
        SelectionColors selectionColors2 = (i11 & 1024) != 0 ? null : selectionColors;
        long j59 = (i11 & 2048) != 0 ? i0.INSTANCE.j() : j16;
        long j60 = (i11 & NotificationCompat.FLAG_BUBBLE) != 0 ? i0.INSTANCE.j() : j17;
        long j61 = (i11 & 8192) != 0 ? i0.INSTANCE.j() : j18;
        long j62 = (i11 & 16384) != 0 ? i0.INSTANCE.j() : j19;
        long j63 = (32768 & i11) != 0 ? i0.INSTANCE.j() : j20;
        long j64 = (65536 & i11) != 0 ? i0.INSTANCE.j() : j21;
        long j65 = (131072 & i11) != 0 ? i0.INSTANCE.j() : j22;
        long j66 = (262144 & i11) != 0 ? i0.INSTANCE.j() : j23;
        long j67 = (524288 & i11) != 0 ? i0.INSTANCE.j() : j24;
        long j68 = (1048576 & i11) != 0 ? i0.INSTANCE.j() : j25;
        long j69 = (2097152 & i11) != 0 ? i0.INSTANCE.j() : j26;
        long j70 = (4194304 & i11) != 0 ? i0.INSTANCE.j() : j27;
        long j71 = (8388608 & i11) != 0 ? i0.INSTANCE.j() : j28;
        long j72 = (16777216 & i11) != 0 ? i0.INSTANCE.j() : j29;
        long j73 = (33554432 & i11) != 0 ? i0.INSTANCE.j() : j30;
        long j74 = (67108864 & i11) != 0 ? i0.INSTANCE.j() : j31;
        long j75 = (134217728 & i11) != 0 ? i0.INSTANCE.j() : j32;
        long j76 = (268435456 & i11) != 0 ? i0.INSTANCE.j() : j33;
        long j77 = (536870912 & i11) != 0 ? i0.INSTANCE.j() : j34;
        long j78 = (i11 & 1073741824) != 0 ? i0.INSTANCE.j() : j35;
        long j79 = (i12 & 1) != 0 ? i0.INSTANCE.j() : j36;
        long j80 = (i12 & 2) != 0 ? i0.INSTANCE.j() : j37;
        long j81 = (i12 & 4) != 0 ? i0.INSTANCE.j() : j38;
        long j82 = (i12 & 8) != 0 ? i0.INSTANCE.j() : j39;
        long j83 = (i12 & 16) != 0 ? i0.INSTANCE.j() : j40;
        long j84 = (i12 & 32) != 0 ? i0.INSTANCE.j() : j41;
        long j85 = (i12 & 64) != 0 ? i0.INSTANCE.j() : j42;
        long j86 = (i12 & 128) != 0 ? i0.INSTANCE.j() : j43;
        long j87 = (i12 & 256) != 0 ? i0.INSTANCE.j() : j44;
        long j88 = (i12 & 512) != 0 ? i0.INSTANCE.j() : j45;
        long j89 = (i12 & 1024) != 0 ? i0.INSTANCE.j() : j46;
        long j90 = (i12 & 2048) != 0 ? i0.INSTANCE.j() : j47;
        if (w.P()) {
            w.Y(1767617725, i6, i7, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1317)");
        }
        nf nfVarC = k(z7.f15925a.a(mVar, 6), mVar, (i10 >> 6) & 112).c(j55, j49, j50, j51, j52, j53, j54, j56, j57, j58, selectionColors2, j59, j60, j61, j62, j63, j64, j65, j66, j67, j68, j69, j70, j71, j72, j73, j74, j75, j76, j77, j78, j79, j80, j81, j82, j83, j84, j85, j86, j87, j88, j89, j90);
        if (w.P()) {
            w.X();
        }
        return nfVarC;
    }

    @NotNull
    public final s2 i(float start, float top, float end, float bottom) {
        return androidx.compose.foundation.layout.p2.h(start, top, end, bottom);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmName(name = "getDefaultOutlinedTextFieldColors")
    @NotNull
    public final nf k(@NotNull ColorScheme colorScheme, @Nullable m mVar, int i6) throws NoWhenBranchMatchedException {
        nf nfVar;
        if (w.P()) {
            w.Y(-292363577, i6, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-defaultOutlinedTextFieldColors> (TextFieldDefaults.kt:1365)");
        }
        nf defaultOutlinedTextFieldColorsCached = colorScheme.getDefaultOutlinedTextFieldColorsCached();
        if (defaultOutlinedTextFieldColorsCached == null) {
            mVar.s(390452338);
            mVar.q();
            nfVar = null;
        } else {
            mVar.s(390452339);
            SelectionColors selectionColors = (SelectionColors) mVar.l(q2.c());
            if (!Intrinsics.areEqual(defaultOutlinedTextFieldColorsCached.getTextSelectionColors(), selectionColors)) {
                defaultOutlinedTextFieldColorsCached = defaultOutlinedTextFieldColorsCached.c(((-1025) & 1) != 0 ? defaultOutlinedTextFieldColorsCached.focusedTextColor : 0L, ((-1025) & 2) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedTextColor : 0L, ((-1025) & 4) != 0 ? defaultOutlinedTextFieldColorsCached.disabledTextColor : 0L, ((-1025) & 8) != 0 ? defaultOutlinedTextFieldColorsCached.errorTextColor : 0L, ((-1025) & 16) != 0 ? defaultOutlinedTextFieldColorsCached.focusedContainerColor : 0L, ((-1025) & 32) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedContainerColor : 0L, ((-1025) & 64) != 0 ? defaultOutlinedTextFieldColorsCached.disabledContainerColor : 0L, ((-1025) & 128) != 0 ? defaultOutlinedTextFieldColorsCached.errorContainerColor : 0L, ((-1025) & 256) != 0 ? defaultOutlinedTextFieldColorsCached.cursorColor : 0L, ((-1025) & 512) != 0 ? defaultOutlinedTextFieldColorsCached.errorCursorColor : 0L, ((-1025) & 1024) != 0 ? defaultOutlinedTextFieldColorsCached.textSelectionColors : selectionColors, ((-1025) & 2048) != 0 ? defaultOutlinedTextFieldColorsCached.focusedIndicatorColor : 0L, ((-1025) & NotificationCompat.FLAG_BUBBLE) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedIndicatorColor : 0L, ((-1025) & 8192) != 0 ? defaultOutlinedTextFieldColorsCached.disabledIndicatorColor : 0L, ((-1025) & 16384) != 0 ? defaultOutlinedTextFieldColorsCached.errorIndicatorColor : 0L, ((-1025) & 32768) != 0 ? defaultOutlinedTextFieldColorsCached.focusedLeadingIconColor : 0L, ((-1025) & 65536) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedLeadingIconColor : 0L, ((-1025) & 131072) != 0 ? defaultOutlinedTextFieldColorsCached.disabledLeadingIconColor : 0L, ((-1025) & 262144) != 0 ? defaultOutlinedTextFieldColorsCached.errorLeadingIconColor : 0L, ((-1025) & 524288) != 0 ? defaultOutlinedTextFieldColorsCached.focusedTrailingIconColor : 0L, ((-1025) & 1048576) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedTrailingIconColor : 0L, ((-1025) & 2097152) != 0 ? defaultOutlinedTextFieldColorsCached.disabledTrailingIconColor : 0L, ((-1025) & 4194304) != 0 ? defaultOutlinedTextFieldColorsCached.errorTrailingIconColor : 0L, ((-1025) & 8388608) != 0 ? defaultOutlinedTextFieldColorsCached.focusedLabelColor : 0L, ((-1025) & 16777216) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedLabelColor : 0L, ((-1025) & 33554432) != 0 ? defaultOutlinedTextFieldColorsCached.disabledLabelColor : 0L, ((-1025) & 67108864) != 0 ? defaultOutlinedTextFieldColorsCached.errorLabelColor : 0L, ((-1025) & 134217728) != 0 ? defaultOutlinedTextFieldColorsCached.focusedPlaceholderColor : 0L, ((-1025) & 268435456) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedPlaceholderColor : 0L, ((-1025) & 536870912) != 0 ? defaultOutlinedTextFieldColorsCached.disabledPlaceholderColor : 0L, ((-1025) & 1073741824) != 0 ? defaultOutlinedTextFieldColorsCached.errorPlaceholderColor : 0L, ((-1025) & androidx.customview.widget.a.INVALID_ID) != 0 ? defaultOutlinedTextFieldColorsCached.focusedSupportingTextColor : 0L, (2047 & 1) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedSupportingTextColor : 0L, (2047 & 2) != 0 ? defaultOutlinedTextFieldColorsCached.disabledSupportingTextColor : 0L, (2047 & 4) != 0 ? defaultOutlinedTextFieldColorsCached.errorSupportingTextColor : 0L, (2047 & 8) != 0 ? defaultOutlinedTextFieldColorsCached.focusedPrefixColor : 0L, (2047 & 16) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedPrefixColor : 0L, (2047 & 32) != 0 ? defaultOutlinedTextFieldColorsCached.disabledPrefixColor : 0L, (2047 & 64) != 0 ? defaultOutlinedTextFieldColorsCached.errorPrefixColor : 0L, (2047 & 128) != 0 ? defaultOutlinedTextFieldColorsCached.focusedSuffixColor : 0L, (2047 & 256) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedSuffixColor : 0L, (2047 & 512) != 0 ? defaultOutlinedTextFieldColorsCached.disabledSuffixColor : 0L, (2047 & 1024) != 0 ? defaultOutlinedTextFieldColorsCached.errorSuffixColor : 0L);
                colorScheme.y0(defaultOutlinedTextFieldColorsCached);
            }
            mVar.q();
            nfVar = defaultOutlinedTextFieldColorsCached;
        }
        if (nfVar == null) {
            mVar.s(-1788321191);
            f0 f0Var = f0.f18295a;
            long jL = h2.l(colorScheme, f0Var.p());
            long jL2 = h2.l(colorScheme, f0Var.v());
            long jQ = i0.q(h2.l(colorScheme, f0Var.c()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            long jL3 = h2.l(colorScheme, f0Var.j());
            i0.Companion companion = i0.INSTANCE;
            nf nfVar2 = new nf(jL, jL2, jQ, jL3, companion.i(), companion.i(), companion.i(), companion.i(), h2.l(colorScheme, f0Var.a()), h2.l(colorScheme, f0Var.i()), (SelectionColors) mVar.l(q2.c()), h2.l(colorScheme, f0Var.s()), h2.l(colorScheme, f0Var.B()), i0.q(h2.l(colorScheme, f0Var.f()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, f0Var.m()), h2.l(colorScheme, f0Var.r()), h2.l(colorScheme, f0Var.A()), i0.q(h2.l(colorScheme, f0Var.e()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, f0Var.l()), h2.l(colorScheme, f0Var.u()), h2.l(colorScheme, f0Var.D()), i0.q(h2.l(colorScheme, f0Var.h()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, f0Var.o()), h2.l(colorScheme, f0Var.q()), h2.l(colorScheme, f0Var.z()), i0.q(h2.l(colorScheme, f0Var.d()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, f0Var.k()), h2.l(colorScheme, f0Var.w()), h2.l(colorScheme, f0Var.w()), i0.q(h2.l(colorScheme, f0Var.c()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, f0Var.w()), h2.l(colorScheme, f0Var.t()), h2.l(colorScheme, f0Var.C()), i0.q(h2.l(colorScheme, f0Var.g()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, f0Var.n()), h2.l(colorScheme, f0Var.x()), h2.l(colorScheme, f0Var.x()), i0.q(h2.l(colorScheme, f0Var.x()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, f0Var.x()), h2.l(colorScheme, f0Var.y()), h2.l(colorScheme, f0Var.y()), i0.q(h2.l(colorScheme, f0Var.y()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), h2.l(colorScheme, f0Var.y()), null);
            colorScheme.y0(nfVar2);
            mVar.q();
            nfVar = nfVar2;
        } else {
            mVar.s(-1788515437);
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return nfVar;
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
    @NotNull
    public final x1 o(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1066756961, i6, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-shape> (TextFieldDefaults.kt:887)");
        }
        x1 x1VarI = vc.i(f0.f18295a.b(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }

    public final float p() {
        return UnfocusedBorderThickness;
    }
}
