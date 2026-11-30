package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.t0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007Jg\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b2\u0019\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e¢\u0006\u0002\b\u00112\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\b*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010!\u001a\u00020\b*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010#\u001a\u00020\u0018*\u00020\bH\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020\u0018*\u00020\u0019H\u0097\u0001¢\u0006\u0004\b%\u0010\u001bJ\u0014\u0010&\u001a\u00020\u0018*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b&\u0010\u001eJ\u0014\u0010'\u001a\u00020\u001c*\u00020\u0019H\u0097\u0001¢\u0006\u0004\b'\u0010(J\u0014\u0010)\u001a\u00020\u001c*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b)\u0010(J\u0014\u0010,\u001a\u00020+*\u00020*H\u0097\u0001¢\u0006\u0004\b,\u0010-J\u0014\u0010.\u001a\u00020**\u00020+H\u0097\u0001¢\u0006\u0004\b.\u0010-R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u0002038VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u00198\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u00198\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b:\u00108¨\u0006<"}, d2 = {"Landroidx/compose/ui/layout/a;", "Lx2/d;", "Lx2/c;", "intrinsicMeasureScope", "Lx3/t;", "layoutDirection", "<init>", "(Lx2/c;Lx3/t;)V", "", "width", "height", "", "Lx2/a;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/v$a;", "placementBlock", "Lx2/e0;", "Z1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/e0;", "Lx3/h;", "", "T1", "(F)F", "Lx3/v;", "v1", "(J)F", "r1", "(F)I", "Y1", "(J)I", "v0", "(I)F", "w0", "P", "V", "(F)J", "X0", "Lx3/k;", "Lh2/k;", "K0", "(J)J", "O", "b", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "", "m1", "()Z", "isLookingAhead", "getDensity", "()F", "density", "Q1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,416:1\n105#2:417\n105#2:418\n394#3:419\n395#3,2:422\n398#3:425\n57#4,2:420\n60#4:424\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope\n*L\n394#1:417\n395#1:418\n396#1:419\n396#1:422,2\n396#1:425\n396#1:420,2\n396#1:424\n*E\n"})
public final class a implements x2.d, x2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ x2.c f5310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.t layoutDirection;

    /* JADX INFO: renamed from: androidx.compose.ui.layout.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/a$a", "Lx2/e0;", "", "s", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Lx2/a;", "q", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Lx2/t0;", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0058a implements x2.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f5312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<x2.a, Integer> f5314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<t0, Unit> f5315d;

        /* JADX WARN: Multi-variable type inference failed */
        C0058a(int i6, int i7, Map<x2.a, Integer> map, Function1<? super t0, Unit> function1) {
            this.f5312a = i6;
            this.f5313b = i7;
            this.f5314c = map;
            this.f5315d = function1;
        }

        @Override // x2.e0
        /* JADX INFO: renamed from: getHeight, reason: from getter */
        public int getF5313b() {
            return this.f5313b;
        }

        @Override // x2.e0
        /* JADX INFO: renamed from: getWidth, reason: from getter */
        public int getF5312a() {
            return this.f5312a;
        }

        @Override // x2.e0
        public Map<x2.a, Integer> q() {
            return this.f5314c;
        }

        @Override // x2.e0
        public Function1<t0, Unit> r() {
            return this.f5315d;
        }

        @Override // x2.e0
        public void s() {
        }
    }

    public a(@NotNull x2.c cVar, @NotNull x3.t tVar) {
        this.f5310a = cVar;
        this.layoutDirection = tVar;
    }

    @Override // x3.d
    public long K0(long j6) {
        return this.f5310a.K0(j6);
    }

    @Override // x3.d
    public long O(long j6) {
        return this.f5310a.O(j6);
    }

    @Override // x3.l
    public float P(long j6) {
        return this.f5310a.P(j6);
    }

    @Override // x3.l
    /* JADX INFO: renamed from: Q1 */
    public float getFontScale() {
        return this.f5310a.getFontScale();
    }

    @Override // x3.d
    public float T1(float f6) {
        return this.f5310a.T1(f6);
    }

    @Override // x3.d
    public long V(float f6) {
        return this.f5310a.V(f6);
    }

    @Override // x3.l
    public long X0(float f6) {
        return this.f5310a.X0(f6);
    }

    @Override // x3.d
    public int Y1(long j6) {
        return this.f5310a.Y1(j6);
    }

    @Override // androidx.compose.ui.layout.m
    @NotNull
    public x2.e0 Z1(int width, int height, @NotNull Map<x2.a, Integer> alignmentLines, @Nullable Function1<? super t0, Unit> rulers, @NotNull Function1<? super v.a, Unit> placementBlock) {
        boolean z5 = false;
        if (width < 0) {
            width = 0;
        }
        if (height < 0) {
            height = 0;
        }
        if ((width & (-16777216)) == 0 && ((-16777216) & height) == 0) {
            z5 = true;
        }
        if (!z5) {
            w2.a.b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C0058a(width, height, alignmentLines, rulers);
    }

    @Override // x3.d
    public float getDensity() {
        return this.f5310a.getDensity();
    }

    @Override // x2.o
    @NotNull
    public x3.t getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // x2.o
    public boolean m1() {
        return this.f5310a.m1();
    }

    @Override // x3.d
    public int r1(float f6) {
        return this.f5310a.r1(f6);
    }

    @Override // x3.d
    public float v0(int i6) {
        return this.f5310a.v0(i6);
    }

    @Override // x3.d
    public float v1(long j6) {
        return this.f5310a.v1(j6);
    }

    @Override // x3.d
    public float w0(float f6) {
        return this.f5310a.w0(f6);
    }
}
