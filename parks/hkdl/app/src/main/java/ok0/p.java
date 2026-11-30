package ok0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import com.salesforce.android.smi.common.api.Result;
import g1.c7;
import g1.g7;
import g1.k7;
import g1.u7;
import i2.C0108v;
import java.io.File;
import k1.PermissionGateScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTranscriptViewerScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/ComposableSingletons$TranscriptViewerScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,265:1\n1282#2,6:266\n1282#2,6:272\n1282#2,6:278\n*S KotlinDebug\n*F\n+ 1 TranscriptViewerScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/transcriptViewer/ComposableSingletons$TranscriptViewerScreenKt\n*L\n244#1:266,6\n253#1:272,6\n262#1:278,6\n*E\n"})
public final class p {
    public static final p a = new p();
    private static Function2<Composer, Integer, Unit> b = s1.v.c(-163381603, false, new Function2() { // from class: ok0.a
        public final Object invoke(Object obj, Object obj2) {
            return p.A((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<PermissionGateScope, Composer, Integer, Unit> c = s1.v.c(-701665541, false, new Function3() { // from class: ok0.g
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return p.F((PermissionGateScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> d = s1.v.c(1133546707, false, new Function2() { // from class: ok0.h
        public final Object invoke(Object obj, Object obj2) {
            return p.r((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> e = s1.v.c(1348255369, false, new Function2() { // from class: ok0.i
        public final Object invoke(Object obj, Object obj2) {
            return p.s((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> f = s1.v.c(1409245634, false, new Function2() { // from class: ok0.j
        public final Object invoke(Object obj, Object obj2) {
            return p.w((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> g = s1.v.c(-1985073648, false, new Function2() { // from class: ok0.k
        public final Object invoke(Object obj, Object obj2) {
            return p.B((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-163381603, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$-163381603.<anonymous> (TranscriptViewerScreen.kt:179)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).l(composer, 0), b3.h.a(kj0.h.D1, composer, 0), (Modifier) null, C0108v.b(pk0.k.j(u7Var, composer, i2).getCommon().getCtaButtons(), pk0.k.k(u7Var, composer, i2).l(composer, 0)), composer, 0, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1985073648, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$-1985073648.<anonymous> (TranscriptViewerScreen.kt:261)");
            }
            Result.Error error = new Result.Error(new Exception("Fake error"));
            Object objO = composer.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function0() { // from class: ok0.l
                    public final Object invoke() {
                        return p.C();
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: ok0.m
                    public final Object invoke(Object obj) {
                        return p.D((File) obj);
                    }
                };
                composer.I(objO2);
            }
            Function1 function1 = (Function1) objO2;
            Object objO3 = composer.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function2() { // from class: ok0.n
                    public final Object invoke(Object obj, Object obj2) {
                        return p.E((File) obj, (String) obj2);
                    }
                };
                composer.I(objO3);
            }
            e0.B(error, "title", function0, function1, (Function2) objO3, composer, 28080, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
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
    public static final Unit F(PermissionGateScope permissionGateScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(permissionGateScope, "$this$PermissionGate");
        if ((i & 6) == 0) {
            i |= composer.changed(permissionGateScope) ? 4 : 2;
        }
        if (composer.g((i & 19) != 18, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-701665541, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$-701665541.<anonymous> (TranscriptViewerScreen.kt:178)");
            }
            g7.c(permissionGateScope.a(), (Modifier) null, false, (c7) null, (e0.m) null, (x1) null, b, composer, 1572864, 62);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1133546707, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$1133546707.<anonymous> (TranscriptViewerScreen.kt:190)");
            }
            u7 u7Var = u7.a;
            int i2 = u7.b;
            k7.d(pk0.k.k(u7Var, composer, i2).G(composer, 0), b3.h.a(kj0.h.E1, composer, 0), (Modifier) null, C0108v.b(pk0.k.j(u7Var, composer, i2).getCommon().getCtaButtons(), pk0.k.k(u7Var, composer, i2).G(composer, 0)), composer, 0, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1348255369, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$1348255369.<anonymous> (TranscriptViewerScreen.kt:243)");
            }
            Result.Success success = new Result.Success(new File(""));
            Object objO = composer.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function0() { // from class: ok0.o
                    public final Object invoke() {
                        return p.t();
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: ok0.b
                    public final Object invoke(Object obj) {
                        return p.u((File) obj);
                    }
                };
                composer.I(objO2);
            }
            Function1 function1 = (Function1) objO2;
            Object objO3 = composer.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function2() { // from class: ok0.c
                    public final Object invoke(Object obj, Object obj2) {
                        return p.v((File) obj, (String) obj2);
                    }
                };
                composer.I(objO3);
            }
            e0.B(success, "title", function0, function1, (Function2) objO3, composer, 28080, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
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
    public static final Unit w(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1409245634, i, -1, "com.salesforce.android.smi.ui.internal.screens.transcriptViewer.ComposableSingletons$TranscriptViewerScreenKt.lambda$1409245634.<anonymous> (TranscriptViewerScreen.kt:252)");
            }
            Result.Loading loading = Result.Loading.INSTANCE;
            Object objO = composer.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function0() { // from class: ok0.d
                    public final Object invoke() {
                        return p.x();
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            Object objO2 = composer.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: ok0.e
                    public final Object invoke(Object obj) {
                        return p.y((File) obj);
                    }
                };
                composer.I(objO2);
            }
            Function1 function1 = (Function1) objO2;
            Object objO3 = composer.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function2() { // from class: ok0.f
                    public final Object invoke(Object obj, Object obj2) {
                        return p.z((File) obj, (String) obj2);
                    }
                };
                composer.I(objO3);
            }
            e0.B(loading, "title", function0, function1, (Function2) objO3, composer, 28080, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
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

    public final Function3<PermissionGateScope, Composer, Integer, Unit> p() {
        return c;
    }

    public final Function2<Composer, Integer, Unit> q() {
        return d;
    }
}
