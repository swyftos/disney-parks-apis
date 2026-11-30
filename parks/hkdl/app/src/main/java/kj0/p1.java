package kj0;

import ak0.f1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p000sk0.a;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyntheticEntryContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyntheticEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposableSingletons$SyntheticEntryContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,105:1\n1282#2,6:106\n1282#2,6:112\n*S KotlinDebug\n*F\n+ 1 SyntheticEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposableSingletons$SyntheticEntryContainerKt\n*L\n93#1:106,6\n102#1:112,6\n*E\n"})
public final class p1 {
    public static final p1 a = new p1();
    private static Function2<Composer, Integer, Unit> b = v.c(1868151500, false, new Function2() { // from class: yj0.k1
        public final Object invoke(Object obj, Object obj2) {
            return p1.i((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> c = v.c(1329227285, false, new Function2() { // from class: yj0.l1
        public final Object invoke(Object obj, Object obj2) {
            return p1.g((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> d = v.c(-2096084117, false, new Function2() { // from class: yj0.m1
        public final Object invoke(Object obj, Object obj2) {
            return p1.j((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(1329227285, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$SyntheticEntryContainerKt.lambda$1329227285.<anonymous> (SyntheticEntryContainer.kt:92)");
            }
            a.b bVar = new a.b(new Date().getTime());
            Object objO = composer.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: yj0.n1
                    public final Object invoke(Object obj) {
                        return p1.h((a) obj);
                    }
                };
                composer.I(objO);
            }
            C0110l3.i(bVar, (Function1) objO, composer, 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(1868151500, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$SyntheticEntryContainerKt.lambda$1868151500.<anonymous> (SyntheticEntryContainer.kt:67)");
            }
            f1.b(composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-2096084117, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$SyntheticEntryContainerKt.lambda$-2096084117.<anonymous> (SyntheticEntryContainer.kt:101)");
            }
            a.c cVar = new a.c(new Date().getTime());
            Object objO = composer.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: yj0.o1
                    public final Object invoke(Object obj) {
                        return p1.k((a) obj);
                    }
                };
                composer.I(objO);
            }
            C0110l3.i(cVar, (Function1) objO, composer, 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> f() {
        return b;
    }
}
