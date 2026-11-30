package x3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0017¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8&X§\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lx3/l;", "", "Lx3/h;", "Lx3/v;", "X0", "(F)J", "P", "(J)F", "", "Q1", "()F", "getFontScale$annotations", "()V", "fontScale", "ui-unit"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontScaling.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontScaling.android.kt\nandroidx/compose/ui/unit/FontScaling\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,64:1\n53#2,4:65\n*S KotlinDebug\n*F\n+ 1 FontScaling.android.kt\nandroidx/compose/ui/unit/FontScaling\n*L\n55#1:65,4\n*E\n"})
public interface l {
    default float P(long j6) {
        y3.a aVarB;
        if (!x.g(v.g(j6), x.INSTANCE.b())) {
            m.b("Only Sp can convert to Px");
        }
        y3.b bVar = y3.b.f22906a;
        if (bVar.f(getFontScale()) && (aVarB = bVar.b(getFontScale())) != null) {
            return h.h(aVarB.b(v.h(j6)));
        }
        return h.h(v.h(j6) * getFontScale());
    }

    /* JADX INFO: renamed from: Q1 */
    float getFontScale();

    default long X0(float f6) {
        y3.b bVar = y3.b.f22906a;
        if (!bVar.f(getFontScale())) {
            return w.h(f6 / getFontScale());
        }
        y3.a aVarB = bVar.b(getFontScale());
        return w.h(aVarB != null ? aVarB.a(f6) : f6 / getFontScale());
    }
}
