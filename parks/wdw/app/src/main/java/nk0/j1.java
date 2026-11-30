package nk0;

import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.e;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AllowedFileTypes;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import e3.h;
import i1.jg;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import p0.i3;
import sl0.a;
import u3.j;
import u3.k;
import v1.v;
import xk0.b;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposedEntryContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposedEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposableSingletons$ComposedEntryContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,588:1\n1282#2,6:589\n1282#2,6:595\n1282#2,6:601\n1282#2,6:607\n1282#2,6:613\n1282#2,6:620\n1282#2,6:626\n1282#2,6:632\n1282#2,6:638\n1282#2,6:644\n1282#2,6:650\n1282#2,6:656\n1282#2,6:662\n1282#2,6:668\n1282#2,6:674\n1282#2,6:680\n1282#2,6:686\n1282#2,6:692\n1282#2,6:698\n1282#2,6:704\n1#3:619\n*S KotlinDebug\n*F\n+ 1 ComposedEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposableSingletons$ComposedEntryContainerKt\n*L\n526#1:589,6\n527#1:595,6\n528#1:601,6\n529#1:607,6\n530#1:613,6\n544#1:620,6\n545#1:626,6\n546#1:632,6\n547#1:638,6\n548#1:644,6\n562#1:650,6\n563#1:656,6\n564#1:662,6\n565#1:668,6\n566#1:674,6\n580#1:680,6\n581#1:686,6\n582#1:692,6\n583#1:698,6\n584#1:704,6\n*E\n"})
public final class j1 {

    @NotNull
    public static final j1 a = new j1();

    @NotNull
    private static Function2<m, Integer, Unit> b = v.c(126849417, false, new Function2() { // from class: bl0.k0
        public final Object invoke(Object obj, Object obj2) {
            return j1.A((m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<m, Integer, Unit> c = v.c(700463610, false, new Function2() { // from class: bl0.v0
        public final Object invoke(Object obj, Object obj2) {
            return j1.H((m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<m, Integer, Unit> d = v.c(2020639980, false, new Function2() { // from class: bl0.b1
        public final Object invoke(Object obj, Object obj2) {
            return j1.B((m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<m, Integer, Unit> e = v.c(89518935, false, new Function2() { // from class: bl0.c1
        public final Object invoke(Object obj, Object obj2) {
            return j1.N((m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<m, Integer, Unit> f = v.c(-780797713, false, new Function2() { // from class: bl0.d1
        public final Object invoke(Object obj, Object obj2) {
            return j1.T((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(126849417, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$ComposedEntryContainerKt.lambda$126849417.<anonymous> (ComposedEntryContainer.kt:426)");
            }
            jg.j(h.a(h.smi_action_copy, mVar, 0), p2.p(e.a, a.c.a.e(), 0.0f, 2, (Object) null), 0L, (i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 48, 0, 262140);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(2020639980, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$ComposedEntryContainerKt.lambda$2020639980.<anonymous> (ComposedEntryContainer.kt:539)");
            }
            ok0.a.b bVar = new ok0.a.b(b.f(b.a, null, 0L, true, null, null, 27, null));
            bVar.d(false);
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 7, (DefaultConstructorMarker) null);
            Object objN = mVar.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: bl0.e1
                    public final Object invoke(Object obj) {
                        return j1.C((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: bl0.f1
                    public final Object invoke(Object obj) {
                        return j1.D((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: bl0.g1
                    public final Object invoke(Object obj) {
                        return j1.E((a.a) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function3 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: bl0.h1
                    public final Object invoke(Object obj) {
                        return j1.F((OptionItem) obj);
                    }
                };
                mVar.G(objN4);
            }
            Function1 function4 = (Function1) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: bl0.i1
                    public final Object invoke(Object obj) {
                        return j1.G((a.a) obj);
                    }
                };
                mVar.G(objN5);
            }
            p2.E(bVar, attachmentConfiguration, false, function1, function2, function3, function4, (Function1) objN5, mVar, 14380416);
            if (w.P()) {
                w.X();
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
    public static final Unit E(a.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(a.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(700463610, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$ComposedEntryContainerKt.lambda$700463610.<anonymous> (ComposedEntryContainer.kt:521)");
            }
            ok0.a.b bVar = new ok0.a.b(b.f(b.a, null, 0L, true, null, null, 27, null));
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 7, (DefaultConstructorMarker) null);
            Object objN = mVar.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: bl0.q0
                    public final Object invoke(Object obj) {
                        return j1.I((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: bl0.r0
                    public final Object invoke(Object obj) {
                        return j1.J((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: bl0.s0
                    public final Object invoke(Object obj) {
                        return j1.K((a.a) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function3 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: bl0.t0
                    public final Object invoke(Object obj) {
                        return j1.L((OptionItem) obj);
                    }
                };
                mVar.G(objN4);
            }
            Function1 function4 = (Function1) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: bl0.u0
                    public final Object invoke(Object obj) {
                        return j1.M((a.a) obj);
                    }
                };
                mVar.G(objN5);
            }
            p2.E(bVar, attachmentConfiguration, false, function1, function2, function3, function4, (Function1) objN5, mVar, 14380416);
            if (w.P()) {
                w.X();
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
    public static final Unit K(a.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(a.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(89518935, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$ComposedEntryContainerKt.lambda$89518935.<anonymous> (ComposedEntryContainer.kt:557)");
            }
            ok0.a.b bVar = new ok0.a.b(b.a.d());
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 7, (DefaultConstructorMarker) null);
            Object objN = mVar.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: bl0.l0
                    public final Object invoke(Object obj) {
                        return j1.O((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: bl0.m0
                    public final Object invoke(Object obj) {
                        return j1.P((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: bl0.n0
                    public final Object invoke(Object obj) {
                        return j1.Q((a.a) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function3 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: bl0.o0
                    public final Object invoke(Object obj) {
                        return j1.R((OptionItem) obj);
                    }
                };
                mVar.G(objN4);
            }
            Function1 function4 = (Function1) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: bl0.p0
                    public final Object invoke(Object obj) {
                        return j1.S((a.a) obj);
                    }
                };
                mVar.G(objN5);
            }
            p2.E(bVar, attachmentConfiguration, false, function1, function2, function3, function4, (Function1) objN5, mVar, 14380416);
            if (w.P()) {
                w.X();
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
    public static final Unit Q(a.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(a.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-780797713, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposableSingletons$ComposedEntryContainerKt.lambda$-780797713.<anonymous> (ComposedEntryContainer.kt:575)");
            }
            ok0.a.b bVar = new ok0.a.b(b.a.d());
            bVar.d(false);
            AttachmentConfiguration attachmentConfiguration = new AttachmentConfiguration(false, (AllowedFileTypes) null, 0L, 7, (DefaultConstructorMarker) null);
            Object objN = mVar.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: bl0.w0
                    public final Object invoke(Object obj) {
                        return j1.U((String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: bl0.x0
                    public final Object invoke(Object obj) {
                        return j1.V((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: bl0.y0
                    public final Object invoke(Object obj) {
                        return j1.W((a.a) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function3 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: bl0.z0
                    public final Object invoke(Object obj) {
                        return j1.X((OptionItem) obj);
                    }
                };
                mVar.G(objN4);
            }
            Function1 function4 = (Function1) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: bl0.a1
                    public final Object invoke(Object obj) {
                        return j1.Y((a.a) obj);
                    }
                };
                mVar.G(objN5);
            }
            p2.E(bVar, attachmentConfiguration, false, function1, function2, function3, function4, (Function1) objN5, mVar, 14380416);
            if (w.P()) {
                w.X();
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
    public static final Unit W(a.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(OptionItem optionItem) {
        Intrinsics.checkNotNullParameter(optionItem, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(a.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<m, Integer, Unit> z() {
        return b;
    }
}
