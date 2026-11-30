package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p009p0.s5;
import t2.w;
import x0.b;
import x3.h;
import z2.DpTouchBoundsExpansion;
import z2.i2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\u000e\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u001a\u0010\u0010\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u000f\u0010\r\"\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\n\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/e;", "", "enabled", "showHoverIcon", "Lkotlin/Function0;", "", "onHandwritingSlopExceeded", "b", "(Landroidx/compose/ui/e;ZZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "Lx3/h;", "a", "F", "getHandwritingBoundsVerticalOffset", "()F", "HandwritingBoundsVerticalOffset", "getHandwritingBoundsHorizontalOffset", "HandwritingBoundsHorizontalOffset", "Lz2/s;", "c", "Lz2/s;", "()Lz2/s;", "HandwritingBoundsExpansion", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStylusHandwriting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,226:1\n113#2:227\n113#2:228\n*S KotlinDebug\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n*L\n217#1:227\n218#1:228\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f4400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f4401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final DpTouchBoundsExpansion f4402c;

    static {
        float fH = h.h(40);
        f4400a = fH;
        float fH2 = h.h(10);
        f4401b = fH2;
        f4402c = i2.a(fH2, fH, fH2, fH);
    }

    @NotNull
    public static final DpTouchBoundsExpansion a() {
        return f4402c;
    }

    @NotNull
    public static final e b(@NotNull e eVar, boolean z5, boolean z6, @NotNull Function0<Unit> function0) {
        if (!z5 || !b.a()) {
            return eVar;
        }
        if (z6) {
            eVar = w.c(eVar, s5.a(), false, f4402c);
        }
        return eVar.then(new StylusHandwritingElement(function0));
    }
}
