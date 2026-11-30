package p004i1;

import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x1;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import m1.m0;
import o0.b;
import o0.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.h0;
import p008n1.m;
import p008n1.w;
import p008n1.w2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001d\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001d\u0010\b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a\u001d\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\" \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0018\u0010\r\u001a\u00020\u000e*\u00020\f8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lo0/a;", "Lo0/b;", "bottomSize", "l", "(Lo0/a;Lo0/b;)Lo0/a;", "topSize", "c", "endSize", "j", "startSize", "e", "Li1/tc;", "Lm1/m0;", "value", "Landroidx/compose/ui/graphics/x1;", "g", "(Li1/tc;Lm1/m0;)Landroidx/compose/ui/graphics/x1;", "Ln1/w2;", "a", "Ln1/w2;", "h", "()Ln1/w2;", "LocalShapes", "i", "(Lm1/m0;Ln1/m;I)Landroidx/compose/ui/graphics/x1;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<Shapes> f15480a = h0.j(new Function0() { // from class: i1.uc
        public final Object invoke() {
            return vc.b();
        }
    });

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15481a;

        static {
            int[] iArr = new int[m0.values().length];
            try {
                iArr[m0.CornerExtraLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m0.CornerExtraLargeIncreased.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m0.CornerExtraExtraLarge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m0.CornerExtraLargeTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[m0.CornerExtraSmall.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[m0.CornerExtraSmallTop.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[m0.CornerFull.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[m0.CornerLarge.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[m0.CornerLargeIncreased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[m0.CornerLargeEnd.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[m0.CornerLargeTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[m0.CornerMedium.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[m0.CornerNone.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[m0.CornerSmall.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[m0.CornerLargeStart.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f15481a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shapes b() {
        return new Shapes(null, null, null, null, null, 31, null);
    }

    @NotNull
    public static final o0.a c(@NotNull o0.a aVar, @NotNull b bVar) {
        return o0.a.d(aVar, bVar, bVar, null, null, 12, null);
    }

    public static /* synthetic */ o0.a d(o0.a aVar, b bVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            bVar = sc.f15020a.a();
        }
        return c(aVar, bVar);
    }

    @NotNull
    public static final o0.a e(@NotNull o0.a aVar, @NotNull b bVar) {
        return o0.a.d(aVar, bVar, null, null, bVar, 6, null);
    }

    public static /* synthetic */ o0.a f(o0.a aVar, b bVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            bVar = sc.f15020a.a();
        }
        return e(aVar, bVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final x1 g(@NotNull Shapes shapes, @NotNull m0 m0Var) throws NoWhenBranchMatchedException {
        switch (a.f15481a[m0Var.ordinal()]) {
            case 1:
                return shapes.getExtraLarge();
            case 2:
                return shapes.getExtralargeIncreased();
            case 3:
                return shapes.getExtraExtraLarge();
            case 4:
                return m(shapes.getExtraLarge(), null, 1, null);
            case 5:
                return shapes.getExtraSmall();
            case 6:
                return m(shapes.getExtraSmall(), null, 1, null);
            case 7:
                return h.g();
            case 8:
                return shapes.getLarge();
            case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                return shapes.getLargeIncreased();
            case 10:
                return f(shapes.getLarge(), null, 1, null);
            case 11:
                return m(shapes.getLarge(), null, 1, null);
            case 12:
                return shapes.getMedium();
            case 13:
                return q1.a();
            case 14:
                return shapes.getSmall();
            case 15:
                return k(shapes.getLarge(), null, 1, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final w2<Shapes> h() {
        return f15480a;
    }

    @JvmName(name = "getValue")
    @NotNull
    public static final x1 i(@NotNull m0 m0Var, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1629172543, i6, -1, "androidx.compose.material3.<get-value> (Shapes.kt:358)");
        }
        x1 x1VarG = g(z7.f15925a.d(mVar, 6), m0Var);
        if (w.P()) {
            w.X();
        }
        return x1VarG;
    }

    @NotNull
    public static final o0.a j(@NotNull o0.a aVar, @NotNull b bVar) {
        return o0.a.d(aVar, null, bVar, bVar, null, 9, null);
    }

    public static /* synthetic */ o0.a k(o0.a aVar, b bVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            bVar = sc.f15020a.a();
        }
        return j(aVar, bVar);
    }

    @NotNull
    public static final o0.a l(@NotNull o0.a aVar, @NotNull b bVar) {
        return o0.a.d(aVar, null, null, bVar, bVar, 3, null);
    }

    public static /* synthetic */ o0.a m(o0.a aVar, b bVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            bVar = sc.f15020a.a();
        }
        return l(aVar, bVar);
    }
}
