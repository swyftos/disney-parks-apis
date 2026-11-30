package p002c0;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p008k1.b0;
import p008k1.g2;
import p008k1.y;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\"&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005\" \u0010\u000e\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lk1/g2;", "Lc0/s;", "a", "Lk1/g2;", "c", "()Lk1/g2;", "getLocalBringIntoViewSpec$annotations", "()V", "LocalBringIntoViewSpec", "b", "Lc0/s;", "getPivotBringIntoViewSpec", "()Lc0/s;", "getPivotBringIntoViewSpec$annotations", "PivotBringIntoViewSpec", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g2<s> f10435a = b0.i(new Function1() { // from class: c0.t
        public final Object invoke(Object obj) {
            return u.b((y) obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s f10436b = new a();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"c0/u$a", "Lc0/s;", "", "offset", "size", "containerSize", "b", "(FFF)F", "F", "getParentFraction", "()F", "parentFraction", "c", "getChildFraction", "childFraction", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements s {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final float parentFraction = 0.3f;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final float childFraction;

        a() {
        }

        @Override // p002c0.s
        public float b(float offset, float size, float containerSize) {
            float fAbs = Math.abs((size + offset) - offset);
            boolean z6 = fAbs <= containerSize;
            float f6 = (this.parentFraction * containerSize) - (this.childFraction * fAbs);
            float f7 = containerSize - f6;
            if (z6 && f7 < fAbs) {
                f6 = containerSize - fAbs;
            }
            return offset - f6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s b(y yVar) {
        return !((Context) yVar.a(AndroidCompositionLocals_androidKt.g())).getPackageManager().hasSystemFeature("android.software.leanback") ? s.INSTANCE.b() : f10436b;
    }

    public static final g2<s> c() {
        return f10435a;
    }
}
