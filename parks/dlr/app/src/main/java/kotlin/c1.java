package kotlin;

import a0.l;
import androidx.compose.ui.graphics.i0;
import f0.f;
import f0.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p010z.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0003\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b$\u0010\u001fJ-\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b%\u0010#J-\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b&\u0010#J\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u0011\u0010'J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b(\u0010'J-\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0004\b*\u0010#J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b+\u0010'J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001aH\u0017¢\u0006\u0004\b,\u0010'J\u001a\u0010/\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010-H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00104R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00104R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00104R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00104R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00104R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00104R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00104R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00104R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00104R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00104R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00104R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00104R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00104R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00104R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00104R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00104R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00104R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00104¨\u0006B²\u0006\f\u0010A\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, d2 = {"Lc1/c1;", "Lc1/l9;", "Landroidx/compose/ui/graphics/i0;", "textColor", "disabledTextColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "errorIndicatorColor", "disabledIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "backgroundColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "<init>", "(JJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "isError", "Ln1/v4;", "c", "(ZZLn1/m;I)Ln1/v4;", "Lf0/k;", "interactionSource", "a", "(ZZLf0/k;Ln1/m;I)Ln1/v4;", "e", "f", "g", "(ZLn1/m;I)Ln1/v4;", "b", "error", "i", "d", "h", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "focused", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/DefaultTextFieldColors\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,964:1\n85#2:965\n85#2:966\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material/DefaultTextFieldColors\n*L\n831#1:965\n863#1:966\n*E\n"})
final class c1 implements l9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long textColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long disabledTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long cursorColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long errorCursorColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long focusedIndicatorColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedIndicatorColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final long errorIndicatorColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final long disabledIndicatorColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final long leadingIconColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long disabledLeadingIconColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final long errorLeadingIconColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final long trailingIconColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final long disabledTrailingIconColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final long errorTrailingIconColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final long backgroundColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final long focusedLabelColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedLabelColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final long disabledLabelColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final long errorLabelColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final long placeholderColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final long disabledPlaceholderColor;

    public /* synthetic */ c1(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26);
    }

    private static final boolean j(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    private static final boolean k(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    @Override // kotlin.l9
    @NotNull
    public v4<i0> a(boolean z5, boolean z6, @NotNull k kVar, @Nullable m mVar, int i6) {
        long j6;
        mVar.s(-1519634405);
        if (w.P()) {
            w.Y(-1519634405, i6, -1, "androidx.compose.material.DefaultTextFieldColors.leadingIconColor (TextFieldDefaults.kt:787)");
        }
        if (z5) {
            j6 = z6 ? this.errorLeadingIconColor : this.leadingIconColor;
        } else {
            j6 = this.disabledLeadingIconColor;
        }
        v4<i0> v4VarO = j4.o(i0.m(j6), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    @Override // kotlin.l9
    @NotNull
    public v4<i0> b(boolean z5, @Nullable m mVar, int i6) {
        mVar.s(264799724);
        if (w.P()) {
            w.Y(264799724, i6, -1, "androidx.compose.material.DefaultTextFieldColors.placeholderColor (TextFieldDefaults.kt:852)");
        }
        v4<i0> v4VarO = j4.o(i0.m(z5 ? this.placeholderColor : this.disabledPlaceholderColor), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    @Override // kotlin.l9
    @NotNull
    public v4<i0> backgroundColor(boolean z5, @Nullable m mVar, int i6) {
        mVar.s(-1423938813);
        if (w.P()) {
            w.Y(-1423938813, i6, -1, "androidx.compose.material.DefaultTextFieldColors.backgroundColor (TextFieldDefaults.kt:847)");
        }
        v4<i0> v4VarO = j4.o(i0.m(this.backgroundColor), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    @Override // kotlin.l9
    @NotNull
    public v4<i0> c(boolean z5, boolean z6, @Nullable m mVar, int i6) {
        long j6;
        mVar.s(1016171324);
        if (w.P()) {
            w.Y(1016171324, i6, -1, "androidx.compose.material.DefaultTextFieldColors.leadingIconColor (TextFieldDefaults.kt:772)");
        }
        if (z5) {
            j6 = z6 ? this.errorLeadingIconColor : this.leadingIconColor;
        } else {
            j6 = this.disabledLeadingIconColor;
        }
        v4<i0> v4VarO = j4.o(i0.m(j6), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    @Override // kotlin.l9
    @NotNull
    public v4<i0> d(boolean z5, @Nullable m mVar, int i6) {
        mVar.s(9804418);
        if (w.P()) {
            w.Y(9804418, i6, -1, "androidx.compose.material.DefaultTextFieldColors.textColor (TextFieldDefaults.kt:875)");
        }
        v4<i0> v4VarO = j4.o(i0.m(z5 ? this.textColor : this.disabledTextColor), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    @Override // kotlin.l9
    @NotNull
    public v4<i0> e(boolean z5, boolean z6, @Nullable m mVar, int i6) {
        long j6;
        mVar.s(225259054);
        if (w.P()) {
            w.Y(225259054, i6, -1, "androidx.compose.material.DefaultTextFieldColors.trailingIconColor (TextFieldDefaults.kt:799)");
        }
        if (z5) {
            j6 = z6 ? this.errorTrailingIconColor : this.trailingIconColor;
        } else {
            j6 = this.disabledTrailingIconColor;
        }
        v4<i0> v4VarO = j4.o(i0.m(j6), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || c1.class != other.getClass()) {
            return false;
        }
        c1 c1Var = (c1) other;
        return i0.s(this.textColor, c1Var.textColor) && i0.s(this.disabledTextColor, c1Var.disabledTextColor) && i0.s(this.cursorColor, c1Var.cursorColor) && i0.s(this.errorCursorColor, c1Var.errorCursorColor) && i0.s(this.focusedIndicatorColor, c1Var.focusedIndicatorColor) && i0.s(this.unfocusedIndicatorColor, c1Var.unfocusedIndicatorColor) && i0.s(this.errorIndicatorColor, c1Var.errorIndicatorColor) && i0.s(this.disabledIndicatorColor, c1Var.disabledIndicatorColor) && i0.s(this.leadingIconColor, c1Var.leadingIconColor) && i0.s(this.disabledLeadingIconColor, c1Var.disabledLeadingIconColor) && i0.s(this.errorLeadingIconColor, c1Var.errorLeadingIconColor) && i0.s(this.trailingIconColor, c1Var.trailingIconColor) && i0.s(this.disabledTrailingIconColor, c1Var.disabledTrailingIconColor) && i0.s(this.errorTrailingIconColor, c1Var.errorTrailingIconColor) && i0.s(this.backgroundColor, c1Var.backgroundColor) && i0.s(this.focusedLabelColor, c1Var.focusedLabelColor) && i0.s(this.unfocusedLabelColor, c1Var.unfocusedLabelColor) && i0.s(this.disabledLabelColor, c1Var.disabledLabelColor) && i0.s(this.errorLabelColor, c1Var.errorLabelColor) && i0.s(this.placeholderColor, c1Var.placeholderColor) && i0.s(this.disabledPlaceholderColor, c1Var.disabledPlaceholderColor);
    }

    @Override // kotlin.l9
    @NotNull
    public v4<i0> f(boolean z5, boolean z6, @NotNull k kVar, @Nullable m mVar, int i6) {
        long j6;
        mVar.s(1383318157);
        if (w.P()) {
            w.Y(1383318157, i6, -1, "androidx.compose.material.DefaultTextFieldColors.trailingIconColor (TextFieldDefaults.kt:814)");
        }
        if (z5) {
            j6 = z6 ? this.errorTrailingIconColor : this.trailingIconColor;
        } else {
            j6 = this.disabledTrailingIconColor;
        }
        v4<i0> v4VarO = j4.o(i0.m(j6), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    @Override // kotlin.l9
    @NotNull
    public v4<i0> g(boolean z5, boolean z6, @NotNull k kVar, @Nullable m mVar, int i6) {
        long j6;
        m mVar2;
        v4<i0> v4VarO;
        mVar.s(998675979);
        if (w.P()) {
            w.Y(998675979, i6, -1, "androidx.compose.material.DefaultTextFieldColors.indicatorColor (TextFieldDefaults.kt:829)");
        }
        v4<Boolean> v4VarA = f.a(kVar, mVar, (i6 >> 6) & 14);
        if (!z5) {
            j6 = this.disabledIndicatorColor;
        } else if (z6) {
            j6 = this.errorIndicatorColor;
        } else {
            j6 = j(v4VarA) ? this.focusedIndicatorColor : this.unfocusedIndicatorColor;
        }
        long j7 = j6;
        if (z5) {
            mVar.s(318144948);
            mVar2 = mVar;
            v4VarO = t.b(j7, l.l(150, 0, null, 6, null), null, null, mVar2, 48, 12);
            mVar2.q();
        } else {
            mVar2 = mVar;
            mVar2.s(318247806);
            v4VarO = j4.o(i0.m(j7), mVar2, 0);
            mVar2.q();
        }
        if (w.P()) {
            w.X();
        }
        mVar2.q();
        return v4VarO;
    }

    @Override // kotlin.l9
    @NotNull
    public v4<i0> h(boolean z5, @Nullable m mVar, int i6) {
        mVar.s(-1446422485);
        if (w.P()) {
            w.Y(-1446422485, i6, -1, "androidx.compose.material.DefaultTextFieldColors.cursorColor (TextFieldDefaults.kt:880)");
        }
        v4<i0> v4VarO = j4.o(i0.m(z5 ? this.errorCursorColor : this.cursorColor), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((i0.y(this.textColor) * 31) + i0.y(this.disabledTextColor)) * 31) + i0.y(this.cursorColor)) * 31) + i0.y(this.errorCursorColor)) * 31) + i0.y(this.focusedIndicatorColor)) * 31) + i0.y(this.unfocusedIndicatorColor)) * 31) + i0.y(this.errorIndicatorColor)) * 31) + i0.y(this.disabledIndicatorColor)) * 31) + i0.y(this.leadingIconColor)) * 31) + i0.y(this.disabledLeadingIconColor)) * 31) + i0.y(this.errorLeadingIconColor)) * 31) + i0.y(this.trailingIconColor)) * 31) + i0.y(this.disabledTrailingIconColor)) * 31) + i0.y(this.errorTrailingIconColor)) * 31) + i0.y(this.backgroundColor)) * 31) + i0.y(this.focusedLabelColor)) * 31) + i0.y(this.unfocusedLabelColor)) * 31) + i0.y(this.disabledLabelColor)) * 31) + i0.y(this.errorLabelColor)) * 31) + i0.y(this.placeholderColor)) * 31) + i0.y(this.disabledPlaceholderColor);
    }

    @Override // kotlin.l9
    @NotNull
    public v4<i0> i(boolean z5, boolean z6, @NotNull k kVar, @Nullable m mVar, int i6) {
        long j6;
        mVar.s(727091888);
        if (w.P()) {
            w.Y(727091888, i6, -1, "androidx.compose.material.DefaultTextFieldColors.labelColor (TextFieldDefaults.kt:861)");
        }
        v4<Boolean> v4VarA = f.a(kVar, mVar, (i6 >> 6) & 14);
        if (!z5) {
            j6 = this.disabledLabelColor;
        } else if (z6) {
            j6 = this.errorLabelColor;
        } else {
            j6 = k(v4VarA) ? this.focusedLabelColor : this.unfocusedLabelColor;
        }
        v4<i0> v4VarO = j4.o(i0.m(j6), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    private c1(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26) {
        this.textColor = j6;
        this.disabledTextColor = j7;
        this.cursorColor = j8;
        this.errorCursorColor = j9;
        this.focusedIndicatorColor = j10;
        this.unfocusedIndicatorColor = j11;
        this.errorIndicatorColor = j12;
        this.disabledIndicatorColor = j13;
        this.leadingIconColor = j14;
        this.disabledLeadingIconColor = j15;
        this.errorLeadingIconColor = j16;
        this.trailingIconColor = j17;
        this.disabledTrailingIconColor = j18;
        this.errorTrailingIconColor = j19;
        this.backgroundColor = j20;
        this.focusedLabelColor = j21;
        this.unfocusedLabelColor = j22;
        this.disabledLabelColor = j23;
        this.errorLabelColor = j24;
        this.placeholderColor = j25;
        this.disabledPlaceholderColor = j26;
    }
}
