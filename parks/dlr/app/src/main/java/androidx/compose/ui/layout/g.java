package androidx.compose.ui.layout;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.collection.f1;
import androidx.collection.q0;
import androidx.collection.t0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.core.view.g1;
import androidx.core.view.l1;
import androidx.core.view.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.e4;
import p008n1.j4;
import p008n1.q4;
import p008n1.z1;
import x2.a1;
import x2.x0;
import x2.y0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u0017J\u001f\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b)\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010*\u001a\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010.R\u0016\u00102\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00103R#\u0010;\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\t058\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010A\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R#\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C0B8\u0006¢\u0006\f\n\u0004\b?\u0010E\u001a\u0004\b=\u0010FR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020I0H8\u0006¢\u0006\f\n\u0004\b9\u0010J\u001a\u0004\b7\u0010K¨\u0006M"}, d2 = {"Landroidx/compose/ui/layout/g;", "Landroidx/core/view/g1$b;", "Ljava/lang/Runnable;", "Landroidx/core/view/d0;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/ui/platform/AndroidComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "Lx2/a1;", "insetsValue", "Landroidx/core/view/g1;", "animation", "", "l", "(Lx2/a1;Landroidx/core/view/g1;)V", "k", "(Lx2/a1;)V", "Landroidx/core/view/l1;", "insets", "m", "(Landroidx/core/view/l1;)V", "d", "(Landroidx/core/view/g1;)V", "Landroidx/core/view/g1$a;", "bounds", "f", "(Landroidx/core/view/g1;Landroidx/core/view/g1$a;)Landroidx/core/view/g1$a;", "", "runningAnimations", "e", "(Landroidx/core/view/l1;Ljava/util/List;)Landroidx/core/view/l1;", "c", "Landroid/view/View;", "view", "a", "(Landroid/view/View;Landroidx/core/view/l1;)Landroidx/core/view/l1;", "run", "()V", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "Landroidx/compose/ui/platform/AndroidComposeView;", "getComposeView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "", "Z", "prepared", "", "I", "runningAnimationMask", "Landroidx/core/view/l1;", "savedInsets", "Landroidx/collection/f1;", "", "g", "Landroidx/collection/f1;", "j", "()Landroidx/collection/f1;", "insetsValues", "Ln1/z1;", "h", "Ln1/z1;", "i", "()Ln1/z1;", "generation", "Landroidx/collection/q0;", "Ln1/b2;", "Landroid/graphics/Rect;", "Landroidx/collection/q0;", "()Landroidx/collection/q0;", "displayCutouts", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/compose/ui/layout/x;", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "displayCutoutRulers", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/InsetsListener\n+ 2 ValueInsets.android.kt\nandroidx/compose/ui/layout/ValueInsets_androidKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,576:1\n47#2,4:577\n46#2,6:581\n47#2,4:609\n46#2,6:613\n47#2,4:643\n46#2,6:647\n47#2,4:660\n46#2,6:664\n56#2,4:670\n55#2,6:674\n35#3,5:587\n71#3,5:682\n382#4,4:592\n354#4,6:596\n364#4,3:603\n367#4,2:607\n370#4,6:619\n386#4:625\n382#4,4:626\n354#4,6:630\n364#4,3:637\n367#4,2:641\n370#4,6:653\n386#4:659\n1399#5:602\n1270#5:606\n1399#5:636\n1270#5:640\n919#6,2:680\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/InsetsListener\n*L\n308#1:577,4\n308#1:581,6\n405#1:609,4\n405#1:613,6\n418#1:643,4\n418#1:647,6\n434#1:660,4\n434#1:664,6\n450#1:670,4\n450#1:674,6\n338#1:587,5\n482#1:682,5\n404#1:592,4\n404#1:596,6\n404#1:603,3\n404#1:607,2\n404#1:619,6\n404#1:625\n415#1:626,4\n415#1:630,6\n415#1:637,3\n415#1:641,2\n415#1:653,6\n415#1:659\n404#1:602\n404#1:606\n415#1:636\n415#1:640\n476#1:680,2\n*E\n"})
public final class g extends g1.b implements Runnable, androidx.core.view.d0, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AndroidComposeView composeView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean prepared;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int runningAnimationMask;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private l1 savedInsets;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f1<Object, a1> insetsValues;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1 generation;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final q0<b2<Rect>> displayCutouts;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final SnapshotStateList<x> displayCutoutRulers;

    public g(@NotNull AndroidComposeView androidComposeView) {
        super(1);
        this.composeView = androidComposeView;
        t0 t0Var = new t0(9);
        j0.Companion companion = j0.INSTANCE;
        t0Var.x(companion.a(), new a1("caption bar"));
        t0Var.x(companion.b(), new a1("display cutout"));
        t0Var.x(companion.c(), new a1("ime"));
        t0Var.x(companion.d(), new a1("mandatory system gestures"));
        t0Var.x(companion.e(), new a1("navigation bars"));
        t0Var.x(companion.f(), new a1("status bars"));
        t0Var.x(companion.g(), new a1("system gestures"));
        t0Var.x(companion.h(), new a1("tappable element"));
        t0Var.x(companion.i(), new a1("waterfall"));
        this.insetsValues = t0Var;
        this.generation = e4.a(0);
        this.displayCutouts = new q0<>(4);
        this.displayCutoutRulers = j4.f();
    }

    private final void k(a1 insetsValue) {
        insetsValue.i(false);
        insetsValue.n(y0.a());
        insetsValue.o(y0.a());
    }

    private final void l(a1 insetsValue, g1 animation) {
        insetsValue.l(animation.c());
        insetsValue.h(animation.a());
        insetsValue.k(animation.b());
    }

    private final void m(l1 insets) {
        long j6;
        boolean z5;
        long j7;
        char c6;
        char c7;
        char c8;
        char c9;
        int i6;
        boolean z6;
        boolean z7;
        long jA;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        long[] jArr3;
        int[] iArr3;
        long[] jArr4;
        int[] iArr4;
        int i7;
        long j8;
        int i8;
        androidx.collection.r rVar = l0.f5472a;
        int[] iArr5 = rVar.keys;
        Object[] objArr = rVar.values;
        long[] jArr5 = rVar.metadata;
        int i9 = 2;
        int length = jArr5.length - 2;
        long j9 = -9187201950435737472L;
        int i10 = 8;
        if (length >= 0) {
            int i11 = 0;
            z6 = false;
            z7 = false;
            z5 = true;
            j7 = 255;
            while (true) {
                long j10 = jArr5[i11];
                c6 = 7;
                c7 = 16;
                if ((((~j10) << 7) & j10 & j9) != j9) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j10 & 255) < 128) {
                            int i14 = (i11 << 3) + i13;
                            int i15 = iArr5[i14];
                            j0 j0Var = (j0) objArr[i14];
                            m4.e eVarG = insets.g(i15);
                            j8 = j9;
                            i8 = i9;
                            i7 = i10;
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            long jA2 = x0.a((((long) eVarG.f19368b) << 32) | (((long) eVarG.f19367a) << 48) | (((long) eVarG.f19369c) << 16) | ((long) eVarG.f19370d));
                            a1 a1VarE = this.insetsValues.e(j0Var);
                            Intrinsics.checkNotNull(a1VarE);
                            a1 a1Var = a1VarE;
                            if (!x0.b(jA2, a1Var.getCurrent())) {
                                a1Var.j(jA2);
                                z6 = true;
                                if (!x0.b(jA2, y0.b())) {
                                    z7 = true;
                                }
                            }
                        } else {
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            i7 = i10;
                            j8 = j9;
                            i8 = i9;
                        }
                        j10 >>= i7;
                        i13++;
                        i9 = i8;
                        i10 = i7;
                        j9 = j8;
                        iArr5 = iArr4;
                        jArr5 = jArr4;
                    }
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    j6 = j9;
                    c8 = ' ';
                    c9 = '0';
                    i6 = i9;
                    if (i12 != i10) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    j6 = j9;
                    c8 = ' ';
                    c9 = '0';
                    i6 = i9;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                i9 = i6;
                j9 = j6;
                iArr5 = iArr3;
                jArr5 = jArr3;
                i10 = 8;
            }
        } else {
            j6 = -9187201950435737472L;
            z5 = true;
            j7 = 255;
            c6 = 7;
            c7 = 16;
            c8 = ' ';
            c9 = '0';
            i6 = 2;
            z6 = false;
            z7 = false;
        }
        androidx.collection.j0 j0Var2 = l0.f5474c;
        int[] iArr6 = j0Var2.keys;
        Object[] objArr2 = j0Var2.values;
        long[] jArr6 = j0Var2.metadata;
        int length2 = jArr6.length - 2;
        if (length2 >= 0) {
            int i16 = 0;
            while (true) {
                long j11 = jArr6[i16];
                if ((((~j11) << c6) & j11 & j6) != j6) {
                    int i17 = 8 - ((~(i16 - length2)) >>> 31);
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j11 & j7) < 128) {
                            int i19 = (i16 << 3) + i18;
                            int i20 = iArr6[i19];
                            a1 a1VarE2 = this.insetsValues.e((j0) objArr2[i19]);
                            Intrinsics.checkNotNull(a1VarE2);
                            a1 a1Var2 = a1VarE2;
                            if (i20 != l1.r.d()) {
                                m4.e eVarH = insets.h(i20);
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                                long jA3 = x0.a((((long) eVarH.f19368b) << c8) | (((long) eVarH.f19367a) << c9) | (((long) eVarH.f19369c) << c7) | ((long) eVarH.f19370d));
                                if (!x0.b(a1Var2.getMaximum(), jA3)) {
                                    a1Var2.m(jA3);
                                    z6 = z5;
                                    if (!x0.b(jA3, y0.b())) {
                                        z7 = z6;
                                    }
                                }
                            } else {
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                            }
                            a1Var2.p(insets.v(i20));
                        } else {
                            jArr2 = jArr6;
                            iArr2 = iArr6;
                        }
                        j11 >>= 8;
                        i18++;
                        jArr6 = jArr2;
                        iArr6 = iArr2;
                    }
                    jArr = jArr6;
                    iArr = iArr6;
                    if (i17 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr6;
                    iArr = iArr6;
                }
                if (i16 == length2) {
                    break;
                }
                i16++;
                jArr6 = jArr;
                iArr6 = iArr;
            }
        }
        androidx.core.view.k kVarF = insets.f();
        if (kVarF == null) {
            jA = y0.b();
        } else {
            m4.e eVarF = kVarF.f();
            jA = x0.a((((long) eVarF.f19367a) << c9) | (((long) eVarF.f19368b) << c8) | (((long) eVarF.f19369c) << c7) | ((long) eVarF.f19370d));
        }
        f1<Object, a1> f1Var = this.insetsValues;
        j0.Companion companion = j0.INSTANCE;
        a1 a1VarE3 = f1Var.e(companion.i());
        Intrinsics.checkNotNull(a1VarE3);
        a1 a1Var3 = a1VarE3;
        if (!x0.b(a1Var3.getCurrent(), jA)) {
            a1Var3.j(jA);
            a1Var3.m(jA);
            z6 = z5;
            if (!x0.b(jA, y0.b())) {
                z7 = z6;
            }
        }
        long jB = kVarF == null ? y0.b() : x0.a((((long) kVarF.e()) << c8) | (((long) kVarF.c()) << c9) | (((long) kVarF.d()) << c7) | ((long) kVarF.b()));
        a1 a1VarE4 = this.insetsValues.e(companion.b());
        Intrinsics.checkNotNull(a1VarE4);
        a1 a1Var4 = a1VarE4;
        if (!x0.b(jB, a1Var4.getCurrent())) {
            a1Var4.j(jB);
            a1Var4.m(jB);
            z6 = z5;
            if (!x0.b(jB, y0.b())) {
                z7 = z6;
            }
        }
        if (kVarF != null) {
            List<Rect> listA = kVarF.a();
            if (listA.size() < this.displayCutouts.get_size()) {
                this.displayCutouts.C(listA.size(), this.displayCutouts.get_size());
                this.displayCutoutRulers.j(listA.size(), this.displayCutoutRulers.size());
                z6 = z5;
            } else {
                int size = listA.size() - this.displayCutouts.get_size();
                int i21 = 0;
                while (i21 < size) {
                    q0<b2<Rect>> q0Var = this.displayCutouts;
                    q0Var.n(q4.d(listA.get(q0Var.get_size()), null, i6, null));
                    this.displayCutoutRulers.add(z.a("display cutout rect " + this.displayCutouts.get_size()));
                    i21++;
                    z6 = z5;
                }
            }
            List<Rect> list = listA;
            int size2 = list.size();
            for (int i22 = 0; i22 < size2; i22++) {
                Rect rect = listA.get(i22);
                b2<Rect> b2VarD = this.displayCutouts.d(i22);
                if (!Intrinsics.areEqual(b2VarD.getValue(), rect)) {
                    b2VarD.setValue(rect);
                    z6 = z5;
                }
            }
            if (!list.isEmpty()) {
                z7 = z5;
            }
        } else if (this.displayCutouts.get_size() > 0) {
            this.displayCutouts.u();
            this.displayCutoutRulers.clear();
            z6 = z5;
        }
        if ((z7 || this.generation.c() != 0) && z6) {
            z1 z1Var = this.generation;
            z1Var.f(z1Var.c() + 1);
            androidx.compose.runtime.snapshots.g.INSTANCE.m();
        }
    }

    @Override // androidx.core.view.d0
    @NotNull
    public l1 a(@NotNull View view, @NotNull l1 insets) {
        if (this.prepared) {
            this.savedInsets = insets;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return insets;
            }
        } else if (this.runningAnimationMask == 0) {
            m(insets);
        }
        return insets;
    }

    @Override // androidx.core.view.g1.b
    public void c(@NotNull g1 animation) {
        this.prepared = false;
        int iD = animation.d();
        this.runningAnimationMask &= ~iD;
        this.savedInsets = null;
        j0 j0Var = (j0) l0.f5474c.b(iD);
        if (j0Var != null) {
            a1 a1VarE = this.insetsValues.e(j0Var);
            Intrinsics.checkNotNull(a1VarE);
            a1 a1Var = a1VarE;
            a1Var.l(0.0f);
            a1Var.h(1.0f);
            a1Var.k(0L);
            a1Var.l(0.0f);
            k(a1Var);
            z1 z1Var = this.generation;
            z1Var.f(z1Var.c() + 1);
            androidx.compose.runtime.snapshots.g.INSTANCE.m();
        }
        super.c(animation);
    }

    @Override // androidx.core.view.g1.b
    public void d(@NotNull g1 animation) {
        this.prepared = true;
        super.d(animation);
    }

    @Override // androidx.core.view.g1.b
    @NotNull
    public l1 e(@NotNull l1 insets, @NotNull List<g1> runningAnimations) {
        int size = runningAnimations.size();
        for (int i6 = 0; i6 < size; i6++) {
            g1 g1Var = runningAnimations.get(i6);
            j0 j0Var = (j0) l0.f5474c.b(g1Var.d());
            if (j0Var != null) {
                a1 a1VarE = this.insetsValues.e(j0Var);
                Intrinsics.checkNotNull(a1VarE);
                a1 a1Var = a1VarE;
                if (a1Var.g()) {
                    l(a1Var, g1Var);
                }
            }
        }
        m(insets);
        return insets;
    }

    @Override // androidx.core.view.g1.b
    @NotNull
    public g1.a f(@NotNull g1 animation, @NotNull g1.a bounds) {
        l1 l1Var = this.savedInsets;
        this.prepared = false;
        this.savedInsets = null;
        if (animation.b() > 0 && l1Var != null) {
            int iD = animation.d();
            this.runningAnimationMask |= iD;
            j0 j0Var = (j0) l0.f5474c.b(iD);
            if (j0Var != null) {
                a1 a1VarE = this.insetsValues.e(j0Var);
                Intrinsics.checkNotNull(a1VarE);
                a1 a1Var = a1VarE;
                m4.e eVarG = l1Var.g(iD);
                long jA = x0.a(((long) eVarG.f19370d) | (((long) eVarG.f19367a) << 48) | (((long) eVarG.f19368b) << 32) | (((long) eVarG.f19369c) << 16));
                long current = a1Var.getCurrent();
                if (!x0.b(jA, current)) {
                    a1Var.n(current);
                    a1Var.o(jA);
                    a1Var.i(true);
                    l(a1Var, animation);
                    z1 z1Var = this.generation;
                    z1Var.f(z1Var.c() + 1);
                    androidx.compose.runtime.snapshots.g.INSTANCE.m();
                }
            }
        }
        return super.f(animation, bounds);
    }

    @NotNull
    public final SnapshotStateList<x> g() {
        return this.displayCutoutRulers;
    }

    @NotNull
    public final q0<b2<Rect>> h() {
        return this.displayCutouts;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final z1 getGeneration() {
        return this.generation;
    }

    @NotNull
    public final f1<Object, a1> j() {
        return this.insetsValues;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        r0.A0(view, this);
        r0.J0(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        r0.A0(view, null);
        r0.J0(view, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.prepared) {
            this.runningAnimationMask = 0;
            this.prepared = false;
            l1 l1Var = this.savedInsets;
            if (l1Var != null) {
                m(l1Var);
                this.savedInsets = null;
            }
        }
    }
}
