package com.disney.wdpro.photopasslib.ui.compose.widget;

import androidx.compose.foundation.layout.f3;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBText;
import i1.h7;
import i1.l7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassToolbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassToolbar.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ComposableSingletons$PhotoPassToolbarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,165:1\n1282#2,6:166\n1282#2,6:172\n1282#2,6:178\n*S KotlinDebug\n*F\n+ 1 PhotoPassToolbar.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ComposableSingletons$PhotoPassToolbarKt\n*L\n131#1:166,6\n156#1:172,6\n153#1:178,6\n*E\n"})
public final class ComposableSingletons$PhotoPassToolbarKt {

    @NotNull
    public static final ComposableSingletons$PhotoPassToolbarKt INSTANCE = new ComposableSingletons$PhotoPassToolbarKt();

    /* JADX INFO: renamed from: lambda$-1906179838, reason: not valid java name */
    @NotNull
    private static Function3<f3, n1.m, Integer, Unit> f40lambda$1906179838 = v1.v.c(-1906179838, false, new Function3() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PhotoPassToolbarKt.lambda__1906179838$lambda$0((f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1855172072, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f39lambda$1855172072 = v1.v.c(-1855172072, false, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassToolbarKt.lambda__1855172072$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$594338026 = v1.v.c(594338026, false, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.t
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassToolbarKt.lambda_594338026$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1007223120 = v1.v.c(1007223120, false, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.u
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassToolbarKt.lambda_1007223120$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1132826578, reason: not valid java name */
    @NotNull
    private static Function3<f3, n1.m, Integer, Unit> f38lambda$1132826578 = v1.v.c(-1132826578, false, new Function3() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.v
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PhotoPassToolbarKt.lambda__1132826578$lambda$0((f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$388289181 = v1.v.c(388289181, false, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.w
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassToolbarKt.lambda_388289181$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1007223120$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1007223120, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ComposableSingletons$PhotoPassToolbarKt.lambda$1007223120.<anonymous> (PhotoPassToolbar.kt:156)");
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_388289181$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(388289181, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ComposableSingletons$PhotoPassToolbarKt.lambda$388289181.<anonymous> (PhotoPassToolbar.kt:149)");
            }
            CBText cBText = new CBText("Gallery", "FFFFFF", (String) null, (String) null, "black", 12, (DefaultConstructorMarker) null);
            CBMedia cBMedia = new CBMedia((String) null, (String) null, "Back", 2, (DefaultConstructorMarker) null);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.y
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            PhotoPassToolbarKt.PhotoPassToolbar(null, cBText, cBMedia, (Function0) objN, f38lambda$1132826578, mVar, 27648, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_594338026$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(594338026, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ComposableSingletons$PhotoPassToolbarKt.lambda$594338026.<anonymous> (PhotoPassToolbar.kt:139)");
            }
            PhotoPassToolbarKt.PhotoPassToolbar(null, new CBText("Gallery", "FFFFFF", (String) null, (String) null, "black", 12, (DefaultConstructorMarker) null), null, null, null, mVar, 0, 29);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1132826578$lambda$0(f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$PhotoPassToolbar");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1132826578, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ComposableSingletons$PhotoPassToolbarKt.lambda$-1132826578.<anonymous> (PhotoPassToolbar.kt:155)");
            }
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.x
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            l7.c((Function0) objN, (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (x1) null, lambda$1007223120, mVar, 1572870, 62);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1855172072$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1855172072, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ComposableSingletons$PhotoPassToolbarKt.lambda$-1855172072.<anonymous> (PhotoPassToolbar.kt:127)");
            }
            CBText cBText = new CBText("Disney PhotoPass® Help", "FFFFFF", (String) null, (String) null, "black", 12, (DefaultConstructorMarker) null);
            CBMedia cBMedia = new CBMedia((String) null, (String) null, "Close", 2, (DefaultConstructorMarker) null);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            PhotoPassToolbarKt.PhotoPassToolbar(null, cBText, cBMedia, (Function0) objN, null, mVar, 3072, 17);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1906179838$lambda$0(f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "<this>");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1906179838, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.ComposableSingletons$PhotoPassToolbarKt.lambda$-1906179838.<anonymous> (PhotoPassToolbar.kt:57)");
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1132826578$photopass_release, reason: not valid java name */
    public final Function3<f3, n1.m, Integer, Unit> m408getLambda$1132826578$photopass_release() {
        return f38lambda$1132826578;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1855172072$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m409getLambda$1855172072$photopass_release() {
        return f39lambda$1855172072;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1906179838$photopass_release, reason: not valid java name */
    public final Function3<f3, n1.m, Integer, Unit> m410getLambda$1906179838$photopass_release() {
        return f40lambda$1906179838;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$1007223120$photopass_release() {
        return lambda$1007223120;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$388289181$photopass_release() {
        return lambda$388289181;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$594338026$photopass_release() {
        return lambda$594338026;
    }
}
