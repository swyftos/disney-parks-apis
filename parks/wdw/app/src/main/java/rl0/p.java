package rl0;

import androidx.compose.ui.graphics.x1;
import com.salesforce.android.smi.common.api.Result;
import i1.h7;
import i1.l7;
import i1.p7;
import i1.z7;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.C0077v;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import p000qk0.PermissionGateScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTranscriptViewerScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/ComposableSingletons$TranscriptViewerScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,265:1\n1282#2,6:266\n1282#2,6:272\n1282#2,6:278\n*S KotlinDebug\n*F\n+ 1 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/ComposableSingletons$TranscriptViewerScreenKt\n*L\n244#1:266,6\n253#1:272,6\n262#1:278,6\n*E\n"})
public final class p {

    @NotNull
    public static final p a = new p();

    @NotNull
    private static Function2<n1.m, Integer, Unit> b = v1.v.c(-163381603, false, new Function2() { // from class: rl0.a
        public final Object invoke(Object obj, Object obj2) {
            return p.A((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function3<PermissionGateScope, n1.m, Integer, Unit> c = v1.v.c(-701665541, false, new Function3() { // from class: rl0.g
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return p.F((PermissionGateScope) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> d = v1.v.c(1133546707, false, new Function2() { // from class: rl0.h
        public final Object invoke(Object obj, Object obj2) {
            return p.r((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> e = v1.v.c(1348255369, false, new Function2() { // from class: rl0.i
        public final Object invoke(Object obj, Object obj2) {
            return p.s((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> f = v1.v.c(1409245634, false, new Function2() { // from class: rl0.j
        public final Object invoke(Object obj, Object obj2) {
            return p.w((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> g = v1.v.c(-1985073648, false, new Function2() { // from class: rl0.k
        public final Object invoke(Object obj, Object obj2) {
            return p.B((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-163381603, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$-163381603.<anonymous> (TranscriptViewerScreen.kt:179)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            p7.d(sl0.k.k(z7Var, mVar, i2).l(mVar, 0), e3.h.a(nk0.h.smi_transcript_save_button_accessibility, mVar, 0), (androidx.compose.ui.e) null, C0077v.b(sl0.k.j(z7Var, mVar, i2).getCommon().getCtaButtons(), sl0.k.k(z7Var, mVar, i2).l(mVar, 0)), mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1985073648, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$-1985073648.<anonymous> (TranscriptViewerScreen.kt:261)");
            }
            Result.Error error = new Result.Error(new Exception("Fake error"));
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: rl0.l
                    public final Object invoke() {
                        return p.C();
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: rl0.m
                    public final Object invoke(Object obj) {
                        return p.D((File) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function2() { // from class: rl0.n
                    public final Object invoke(Object obj, Object obj2) {
                        return p.E((File) obj, (String) obj2);
                    }
                };
                mVar.G(objN3);
            }
            e0.B(error, MessageBundle.TITLE_ENTRY, function0, function1, (Function2) objN3, mVar, 28080, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(File file) {
        Intrinsics.checkNotNullParameter(file, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(File file, String str) {
        Intrinsics.checkNotNullParameter(file, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(PermissionGateScope permissionGateScope, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(permissionGateScope, "$this$PermissionGate");
        if ((i & 6) == 0) {
            i |= mVar.changed(permissionGateScope) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-701665541, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$-701665541.<anonymous> (TranscriptViewerScreen.kt:178)");
            }
            l7.c(permissionGateScope.a(), (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (x1) null, b, mVar, 1572864, 62);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1133546707, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$1133546707.<anonymous> (TranscriptViewerScreen.kt:190)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            p7.d(sl0.k.k(z7Var, mVar, i2).G(mVar, 0), e3.h.a(nk0.h.smi_transcript_share_button_accessibility, mVar, 0), (androidx.compose.ui.e) null, C0077v.b(sl0.k.j(z7Var, mVar, i2).getCommon().getCtaButtons(), sl0.k.k(z7Var, mVar, i2).G(mVar, 0)), mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1348255369, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$1348255369.<anonymous> (TranscriptViewerScreen.kt:243)");
            }
            Result.Success success = new Result.Success(new File(""));
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: rl0.o
                    public final Object invoke() {
                        return p.t();
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: rl0.b
                    public final Object invoke(Object obj) {
                        return p.u((File) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function2() { // from class: rl0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return p.v((File) obj, (String) obj2);
                    }
                };
                mVar.G(objN3);
            }
            e0.B(success, MessageBundle.TITLE_ENTRY, function0, function1, (Function2) objN3, mVar, 28080, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(File file) {
        Intrinsics.checkNotNullParameter(file, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(File file, String str) {
        Intrinsics.checkNotNullParameter(file, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1409245634, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$1409245634.<anonymous> (TranscriptViewerScreen.kt:252)");
            }
            Result.Loading loading = Result.Loading.INSTANCE;
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: rl0.d
                    public final Object invoke() {
                        return p.x();
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: rl0.e
                    public final Object invoke(Object obj) {
                        return p.y((File) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function2() { // from class: rl0.f
                    public final Object invoke(Object obj, Object obj2) {
                        return p.z((File) obj, (String) obj2);
                    }
                };
                mVar.G(objN3);
            }
            e0.B(loading, MessageBundle.TITLE_ENTRY, function0, function1, (Function2) objN3, mVar, 28080, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(File file) {
        Intrinsics.checkNotNullParameter(file, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(File file, String str) {
        Intrinsics.checkNotNullParameter(file, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function3<PermissionGateScope, n1.m, Integer, Unit> p() {
        return c;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> q() {
        return d;
    }
}
