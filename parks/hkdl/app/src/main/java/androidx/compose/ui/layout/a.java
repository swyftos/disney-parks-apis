package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007Jg\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b2\u0019\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e¢\u0006\u0002\b\u00112\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\b*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010!\u001a\u00020\b*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010#\u001a\u00020\u0018*\u00020\bH\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020\u0018*\u00020\u0019H\u0097\u0001¢\u0006\u0004\b%\u0010\u001bJ\u0014\u0010&\u001a\u00020\u0018*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b&\u0010\u001eJ\u0014\u0010'\u001a\u00020\u001c*\u00020\u0019H\u0097\u0001¢\u0006\u0004\b'\u0010(J\u0014\u0010)\u001a\u00020\u001c*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b)\u0010(J\u0014\u0010,\u001a\u00020+*\u00020*H\u0097\u0001¢\u0006\u0004\b,\u0010-J\u0014\u0010.\u001a\u00020**\u00020+H\u0097\u0001¢\u0006\u0004\b.\u0010-R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u0002038VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u00198\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u00198\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b:\u00108¨\u0006<"}, d2 = {"Landroidx/compose/ui/layout/a;", "Lu2/d;", "Lu2/c;", "intrinsicMeasureScope", "Lu3/t;", "layoutDirection", "<init>", "(Lu2/c;Lu3/t;)V", "", "width", "height", "", "Lu2/a;", "alignmentLines", "Lkotlin/Function1;", "Lu2/t0;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/v$a;", "placementBlock", "Lu2/e0;", "b2", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu2/e0;", "Lu3/h;", "", "V1", "(F)F", "Lu3/v;", "u1", "(J)F", "o1", "(F)I", "Z1", "(J)I", "z0", "(I)F", "A0", "M", "Q", "(F)J", "V0", "Lu3/k;", "Le2/k;", "J0", "(J)J", "L", "b", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "", "i1", "()Z", "isLookingAhead", "getDensity", "()F", "density", "R1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,416:1\n105#2:417\n105#2:418\n394#3:419\n395#3,2:422\n398#3:425\n57#4,2:420\n60#4:424\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope\n*L\n394#1:417\n395#1:418\n396#1:419\n396#1:422,2\n396#1:425\n396#1:420,2\n396#1:424\n*E\n"})
public final class a implements u2.d, u2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ u2.c f5257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u3.t layoutDirection;

    /* JADX INFO: renamed from: androidx.compose.ui.layout.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/a$a", "Lu2/e0;", "", "s", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Lu2/a;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lu2/t0;", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0061a implements u2.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f5259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<u2.a, Integer> f5261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<t0, Unit> f5262d;

        /* JADX WARN: Multi-variable type inference failed */
        C0061a(int i6, int i7, Map<u2.a, Integer> map, Function1<? super t0, Unit> function1) {
            this.f5259a = i6;
            this.f5260b = i7;
            this.f5261c = map;
            this.f5262d = function1;
        }

        @Override // u2.e0
        /* JADX INFO: renamed from: getHeight, reason: from getter */
        public int getF5260b() {
            return this.f5260b;
        }

        @Override // u2.e0
        /* JADX INFO: renamed from: getWidth, reason: from getter */
        public int getF5259a() {
            return this.f5259a;
        }

        @Override // u2.e0
        public Map<u2.a, Integer> q() {
            return this.f5261c;
        }

        @Override // u2.e0
        public Function1<t0, Unit> r() {
            return this.f5262d;
        }

        @Override // u2.e0
        public void s() {
        }
    }

    public a(u2.c cVar, u3.t tVar) {
        this.f5257a = cVar;
        this.layoutDirection = tVar;
    }

    @Override // u3.d
    public float A0(float f6) {
        return this.f5257a.A0(f6);
    }

    @Override // u3.d
    public long J0(long j6) {
        return this.f5257a.J0(j6);
    }

    @Override // u3.d
    public long L(long j6) {
        return this.f5257a.L(j6);
    }

    @Override // u3.l
    public float M(long j6) {
        return this.f5257a.M(j6);
    }

    @Override // u3.d
    public long Q(float f6) {
        return this.f5257a.Q(f6);
    }

    @Override // u3.l
    /* JADX INFO: renamed from: R1 */
    public float getFontScale() {
        return this.f5257a.getFontScale();
    }

    @Override // u3.l
    public long V0(float f6) {
        return this.f5257a.V0(f6);
    }

    @Override // u3.d
    public float V1(float f6) {
        return this.f5257a.V1(f6);
    }

    @Override // u3.d
    public int Z1(long j6) {
        return this.f5257a.Z1(j6);
    }

    @Override // androidx.compose.ui.layout.m
    public u2.e0 b2(int width, int height, Map<u2.a, Integer> alignmentLines, Function1<? super t0, Unit> rulers, Function1<? super v.a, Unit> placementBlock) {
        boolean z6 = false;
        if (width < 0) {
            width = 0;
        }
        if (height < 0) {
            height = 0;
        }
        if ((width & (-16777216)) == 0 && ((-16777216) & height) == 0) {
            z6 = true;
        }
        if (!z6) {
            t2.a.b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C0061a(width, height, alignmentLines, rulers);
    }

    @Override // u3.d
    public float getDensity() {
        return this.f5257a.getDensity();
    }

    @Override // u2.o
    public u3.t getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // u2.o
    public boolean i1() {
        return this.f5257a.i1();
    }

    @Override // u3.d
    public int o1(float f6) {
        return this.f5257a.o1(f6);
    }

    @Override // u3.d
    public float u1(long j6) {
        return this.f5257a.u1(j6);
    }

    @Override // u3.d
    public float z0(int i6) {
        return this.f5257a.z0(i6);
    }
}
