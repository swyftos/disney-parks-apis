package ij0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AllowedFileTypes;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposedEntryContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposedEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposableSingletons$ComposedEntryContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,588:1\n1282#2,6:589\n1282#2,6:595\n1282#2,6:601\n1282#2,6:607\n1282#2,6:613\n1282#2,6:620\n1282#2,6:626\n1282#2,6:632\n1282#2,6:638\n1282#2,6:644\n1282#2,6:650\n1282#2,6:656\n1282#2,6:662\n1282#2,6:668\n1282#2,6:674\n1282#2,6:680\n1282#2,6:686\n1282#2,6:692\n1282#2,6:698\n1282#2,6:704\n1#3:619\n*S KotlinDebug\n*F\n+ 1 ComposedEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposableSingletons$ComposedEntryContainerKt\n*L\n526#1:589,6\n527#1:595,6\n528#1:601,6\n529#1:607,6\n530#1:613,6\n544#1:620,6\n545#1:626,6\n546#1:632,6\n547#1:638,6\n548#1:644,6\n562#1:650,6\n563#1:656,6\n564#1:662,6\n565#1:668,6\n566#1:674,6\n580#1:680,6\n581#1:686,6\n582#1:692,6\n583#1:698,6\n584#1:704,6\n*E\n"})
public final class j1 {

    @NotNull
    public static final j1 a = new j1();

    @NotNull
    private static Function2<n1.m, Integer, Unit> b = v1.v.c(126849417, false, new Function2() { // from class: ij0.k0
        public final Object invoke(Object obj, Object obj2) {
            return j1.A((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> c = v1.v.c(700463610, false, new Function2() { // from class: ij0.v0
        public final Object invoke(Object obj, Object obj2) {
            return j1.H((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> d = v1.v.c(2020639980, false, new Function2() { // from class: ij0.b1
        public final Object invoke(Object obj, Object obj2) {
            return j1.B((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> e = v1.v.c(89518935, false, new Function2() { // from class: ij0.c1
        public final Object invoke(Object obj, Object obj2) {
            return j1.N((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> f = v1.v.c(-780797713, false, new Function2() { // from class: ij0.d1
        public final Object invoke(Object obj, Object obj2) {
            return j1.T((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(126849417, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$ComposedEntryContainerKt.lambda$126849417.<anonymous> (ComposedEntryContainer.kt:426)");
            }
            jg.j(e3.h.a(ui0.h.b, mVar, 0), androidx.compose.foundation.layout.p2.p(androidx.compose.ui.e.a, zj0.a.c.a.e(), 0.0f, 2, (Object) null), 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 48, 0, 262140);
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
                n1.w.Y(2020639980, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$ComposedEntryContainerKt.lambda$2020639980.<anonymous> (ComposedEntryContainer.kt:539)");
            }
            vi0.a.b bVar = new vi0.a.b(ej0.b.f(ej0.b.a, null, 0L, true, null, null, 27, null));
            bVar.d(false);
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 7, (DefaultConstructorMarker) null);
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: ij0.e1
                    public final Object invoke(Object obj) {
                        return j1.C((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: ij0.f1
                    public final Object invoke(Object obj) {
                        return j1.D((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: ij0.g1
                    public final Object invoke(Object obj) {
                        return j1.E((ui0.a.C0085a) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function3 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: ij0.h1
                    public final Object invoke(Object obj) {
                        return j1.F((OptionItem) obj);
                    }
                };
                mVar.G(objN4);
            }
            Function1 function4 = (Function1) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: ij0.i1
                    public final Object invoke(Object obj) {
                        return j1.G((ui0.a.C0085a) obj);
                    }
                };
                mVar.G(objN5);
            }
            p2.E(bVar, attachmentConfiguration, false, function1, function2, function3, function4, (Function1) objN5, mVar, 14380416);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(ui0.a.C0085a c0085a) {
        Intrinsics.checkNotNullParameter(c0085a, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(ui0.a.C0085a c0085a) {
        Intrinsics.checkNotNullParameter(c0085a, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(700463610, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$ComposedEntryContainerKt.lambda$700463610.<anonymous> (ComposedEntryContainer.kt:521)");
            }
            vi0.a.b bVar = new vi0.a.b(ej0.b.f(ej0.b.a, null, 0L, true, null, null, 27, null));
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 7, (DefaultConstructorMarker) null);
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: ij0.q0
                    public final Object invoke(Object obj) {
                        return j1.I((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: ij0.r0
                    public final Object invoke(Object obj) {
                        return j1.J((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: ij0.s0
                    public final Object invoke(Object obj) {
                        return j1.K((ui0.a.C0085a) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function3 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: ij0.t0
                    public final Object invoke(Object obj) {
                        return j1.L((OptionItem) obj);
                    }
                };
                mVar.G(objN4);
            }
            Function1 function4 = (Function1) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: ij0.u0
                    public final Object invoke(Object obj) {
                        return j1.M((ui0.a.C0085a) obj);
                    }
                };
                mVar.G(objN5);
            }
            p2.E(bVar, attachmentConfiguration, false, function1, function2, function3, function4, (Function1) objN5, mVar, 14380416);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(ui0.a.C0085a c0085a) {
        Intrinsics.checkNotNullParameter(c0085a, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(ui0.a.C0085a c0085a) {
        Intrinsics.checkNotNullParameter(c0085a, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(89518935, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$ComposedEntryContainerKt.lambda$89518935.<anonymous> (ComposedEntryContainer.kt:557)");
            }
            vi0.a.b bVar = new vi0.a.b(ej0.b.a.d());
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 7, (DefaultConstructorMarker) null);
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: ij0.l0
                    public final Object invoke(Object obj) {
                        return j1.O((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: ij0.m0
                    public final Object invoke(Object obj) {
                        return j1.P((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: ij0.n0
                    public final Object invoke(Object obj) {
                        return j1.Q((ui0.a.C0085a) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function3 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: ij0.o0
                    public final Object invoke(Object obj) {
                        return j1.R((OptionItem) obj);
                    }
                };
                mVar.G(objN4);
            }
            Function1 function4 = (Function1) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: ij0.p0
                    public final Object invoke(Object obj) {
                        return j1.S((ui0.a.C0085a) obj);
                    }
                };
                mVar.G(objN5);
            }
            p2.E(bVar, attachmentConfiguration, false, function1, function2, function3, function4, (Function1) objN5, mVar, 14380416);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(ui0.a.C0085a c0085a) {
        Intrinsics.checkNotNullParameter(c0085a, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(ui0.a.C0085a c0085a) {
        Intrinsics.checkNotNullParameter(c0085a, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-780797713, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$ComposedEntryContainerKt.lambda$-780797713.<anonymous> (ComposedEntryContainer.kt:575)");
            }
            vi0.a.b bVar = new vi0.a.b(ej0.b.a.d());
            bVar.d(false);
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 7, (DefaultConstructorMarker) null);
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: ij0.w0
                    public final Object invoke(Object obj) {
                        return j1.U((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: ij0.x0
                    public final Object invoke(Object obj) {
                        return j1.V((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: ij0.y0
                    public final Object invoke(Object obj) {
                        return j1.W((ui0.a.C0085a) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function3 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: ij0.z0
                    public final Object invoke(Object obj) {
                        return j1.X((OptionItem) obj);
                    }
                };
                mVar.G(objN4);
            }
            Function1 function4 = (Function1) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: ij0.a1
                    public final Object invoke(Object obj) {
                        return j1.Y((ui0.a.C0085a) obj);
                    }
                };
                mVar.G(objN5);
            }
            p2.E(bVar, attachmentConfiguration, false, function1, function2, function3, function4, (Function1) objN5, mVar, 14380416);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(ui0.a.C0085a c0085a) {
        Intrinsics.checkNotNullParameter(c0085a, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(ui0.a.C0085a c0085a) {
        Intrinsics.checkNotNullParameter(c0085a, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> z() {
        return b;
    }
}
