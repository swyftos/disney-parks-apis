package ij0;

import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyntheticEntryContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyntheticEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposableSingletons$SyntheticEntryContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,105:1\n1282#2,6:106\n1282#2,6:112\n*S KotlinDebug\n*F\n+ 1 SyntheticEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposableSingletons$SyntheticEntryContainerKt\n*L\n93#1:106,6\n102#1:112,6\n*E\n"})
public final class p1 {

    @NotNull
    public static final p1 a = new p1();

    @NotNull
    private static Function2<n1.m, Integer, Unit> b = v1.v.c(1868151500, false, new Function2() { // from class: ij0.k1
        public final Object invoke(Object obj, Object obj2) {
            return p1.i((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> c = v1.v.c(1329227285, false, new Function2() { // from class: ij0.l1
        public final Object invoke(Object obj, Object obj2) {
            return p1.g((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> d = v1.v.c(-2096084117, false, new Function2() { // from class: ij0.m1
        public final Object invoke(Object obj, Object obj2) {
            return p1.j((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1329227285, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$SyntheticEntryContainerKt.lambda$1329227285.<anonymous> (SyntheticEntryContainer.kt:92)");
            }
            ui0.a.b bVar = new ui0.a.b(new Date().getTime());
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: ij0.n1
                    public final Object invoke(Object obj) {
                        return p1.h((n1.a) obj);
                    }
                };
                mVar.G(objN);
            }
            l3.i(bVar, (Function1) objN, mVar, 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(n1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1868151500, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$SyntheticEntryContainerKt.lambda$1868151500.<anonymous> (SyntheticEntryContainer.kt:67)");
            }
            kj0.f1.b(mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2096084117, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$SyntheticEntryContainerKt.lambda$-2096084117.<anonymous> (SyntheticEntryContainer.kt:101)");
            }
            ui0.a.c cVar = new ui0.a.c(new Date().getTime());
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: ij0.o1
                    public final Object invoke(Object obj) {
                        return p1.k((n1.a) obj);
                    }
                };
                mVar.G(objN);
            }
            l3.i(cVar, (Function1) objN, mVar, 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(n1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> f() {
        return b;
    }
}
