package p009p0;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o3.TransformedText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import x2.c0;
import x2.e0;
import x2.x;
import x3.b;
import x3.t;

/* JADX INFO: renamed from: p0.c2, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0015\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lp0/c2;", "Lx2/x;", "Lp0/t4;", "scrollerPosition", "", "cursorOffset", "Lo3/c1;", "transformedText", "Lkotlin/Function0;", "Lp0/z4;", "textLayoutResultProvider", "<init>", "(Lp0/t4;ILo3/c1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lp0/t4;", "getScrollerPosition", "()Lp0/t4;", "e", "I", "getCursorOffset", "f", "Lo3/c1;", "getTransformedText", "()Lo3/c1;", "g", "Lkotlin/jvm/functions/Function0;", "getTextLayoutResultProvider", "()Lkotlin/jvm/functions/Function0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/HorizontalScrollLayoutModifier\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,393:1\n26#2:394\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/HorizontalScrollLayoutModifier\n*L\n229#1:394\n*E\n"})
final /* data */ class HorizontalScrollLayoutModifier implements x {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final t4 scrollerPosition;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int cursorOffset;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final TransformedText transformedText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final Function0<z4> textLayoutResultProvider;

    public HorizontalScrollLayoutModifier(@NotNull t4 t4Var, int i6, @NotNull TransformedText transformedText, @NotNull Function0<z4> function0) {
        this.scrollerPosition = t4Var;
        this.cursorOffset = i6;
        this.transformedText = transformedText;
        this.textLayoutResultProvider = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(HorizontalScrollLayoutModifier horizontalScrollLayoutModifier, m mVar, v vVar, int i6, v.a aVar) {
        int i7 = horizontalScrollLayoutModifier.cursorOffset;
        TransformedText transformedText = horizontalScrollLayoutModifier.transformedText;
        z4 z4Var = (z4) horizontalScrollLayoutModifier.textLayoutResultProvider.invoke();
        horizontalScrollLayoutModifier.scrollerPosition.o(j1.Horizontal, m4.c(aVar, i7, transformedText, z4Var != null ? z4Var.getValue() : null, mVar.getLayoutDirection() == t.Rtl, vVar.getWidth()), i6, vVar.getWidth());
        v.a.Q(aVar, vVar, Math.round(-horizontalScrollLayoutModifier.scrollerPosition.h()), 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HorizontalScrollLayoutModifier)) {
            return false;
        }
        HorizontalScrollLayoutModifier horizontalScrollLayoutModifier = (HorizontalScrollLayoutModifier) other;
        return Intrinsics.areEqual(this.scrollerPosition, horizontalScrollLayoutModifier.scrollerPosition) && this.cursorOffset == horizontalScrollLayoutModifier.cursorOffset && Intrinsics.areEqual(this.transformedText, horizontalScrollLayoutModifier.transformedText) && Intrinsics.areEqual(this.textLayoutResultProvider, horizontalScrollLayoutModifier.textLayoutResultProvider);
    }

    public int hashCode() {
        return (((((this.scrollerPosition.hashCode() * 31) + Integer.hashCode(this.cursorOffset)) * 31) + this.transformedText.hashCode()) * 31) + this.textLayoutResultProvider.hashCode();
    }

    @Override // x2.x
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public e0 mo11measure3p2s80s(@NotNull final m mVar, @NotNull c0 c0Var, long j6) {
        long j7;
        if (c0Var.t0(b.k(j6)) < b.l(j6)) {
            j7 = j6;
        } else {
            j7 = j6;
            j6 = b.d(j7, 0, Integer.MAX_VALUE, 0, 0, 13, null);
        }
        final v vVarU0 = c0Var.u0(j6);
        final int iMin = Math.min(vVarU0.getWidth(), b.l(j7));
        return m.s1(mVar, iMin, vVarU0.getHeight(), null, new Function1() { // from class: p0.b2
            public final Object invoke(Object obj) {
                return HorizontalScrollLayoutModifier.c(this.f20439a, mVar, vVarU0, iMin, (v.a) obj);
            }
        }, 4, null);
    }

    @NotNull
    public String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.scrollerPosition + ", cursorOffset=" + this.cursorOffset + ", transformedText=" + this.transformedText + ", textLayoutResultProvider=" + this.textLayoutResultProvider + ')';
    }
}
