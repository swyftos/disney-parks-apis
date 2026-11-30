package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import p009o0.s5;
import q2.w;
import u3.h;
import w0.b;
import w2.DpTouchBoundsExpansion;
import w2.i2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\u000e\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u001a\u0010\u0010\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u000f\u0010\r\"\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\n\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "showHoverIcon", "Lkotlin/Function0;", "", "onHandwritingSlopExceeded", "b", "(Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Lu3/h;", "a", "F", "getHandwritingBoundsVerticalOffset", "()F", "HandwritingBoundsVerticalOffset", "getHandwritingBoundsHorizontalOffset", "HandwritingBoundsHorizontalOffset", "Lw2/s;", "c", "Lw2/s;", "()Lw2/s;", "HandwritingBoundsExpansion", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStylusHandwriting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,226:1\n113#2:227\n113#2:228\n*S KotlinDebug\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n*L\n217#1:227\n218#1:228\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f4194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f4195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final DpTouchBoundsExpansion f4196c;

    static {
        float fH = h.h(40);
        f4194a = fH;
        float fH2 = h.h(10);
        f4195b = fH2;
        f4196c = i2.a(fH2, fH, fH2, fH);
    }

    public static final DpTouchBoundsExpansion a() {
        return f4196c;
    }

    public static final Modifier b(Modifier modifier, boolean z6, boolean z7, Function0<Unit> function0) {
        if (!z6 || !b.a()) {
            return modifier;
        }
        if (z7) {
            modifier = w.c(modifier, s5.a(), false, f4196c);
        }
        return modifier.then(new StylusHandwritingElement(function0));
    }
}
