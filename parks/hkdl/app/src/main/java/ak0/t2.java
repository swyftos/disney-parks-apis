package ak0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.a3;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationContent;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.u7;
import g3.z2;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a?\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "isLocal", "", "entryId", "text", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "citationContent", "contentDescription", "", "g", "(ZLjava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/TextEntryKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1282#2,6:123\n1282#2,6:129\n1282#2,6:175\n75#3:135\n75#3:185\n87#4:136\n83#4,10:137\n94#4:184\n80#5,6:147\n87#5,3:162\n90#5,2:171\n94#5:183\n391#6,9:153\n400#6:173\n401#6,2:181\n4360#7,6:165\n1#8:174\n*S KotlinDebug\n*F\n+ 1 TextEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/TextEntryKt\n*L\n36#1:123,6\n41#1:129,6\n70#1:175,6\n44#1:135\n59#1:185\n57#1:136\n57#1:137,10\n57#1:184\n57#1:147,6\n57#1:162,3\n57#1:171,2\n57#1:183\n57#1:153,9\n57#1:173\n57#1:181,2\n57#1:165,6\n*E\n"})
public final class t2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
        a(Object obj) {
            super(1, obj, a3.class, "openUri", "openUri(Ljava/lang/String;)V", 0);
        }

        public final void a(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((a3) ((CallableReference) this).receiver).a(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:79:0x0144  */
    /* JADX WARN: Code duplicated, block: B:81:0x014b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0156  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void g(final boolean z, final String str, final String str2, CitationContent citationContent, String str3, Composer composer, final int i, final int i2) {
        int i3;
        CitationContent citationContent2;
        int i4;
        String str4;
        int i5;
        boolean z2;
        final CitationContent citationContent3;
        final String str5;
        d3 d3VarF;
        final CitationContent citationContent4;
        final String str6;
        Object objO;
        Modifier modifierF;
        boolean z3;
        Object objO2;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(str2, "text");
        Composer composerD = composer.D(1611765624);
        if ((i & 6) == 0) {
            i3 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.changed(str2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                citationContent2 = citationContent;
                i3 |= composerD.R(citationContent2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    str4 = str3;
                    if (composerD.changed(str4)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) != 9362) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerD.g(z2, i3 & 1)) {
                    if (i6 != 0) {
                        citationContent4 = null;
                    } else {
                        citationContent4 = citationContent2;
                    }
                    if (i4 != 0) {
                        str6 = null;
                    } else {
                        str6 = str4;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1611765624, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry (TextEntry.kt:31)");
                    }
                    if (str6 != null) {
                        composerD.v(-1624311821);
                        Modifier.a aVar = Modifier.a;
                        if ((57344 & i3) == 16384) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objO2 = composerD.O();
                        if (z3 || objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: ak0.n2
                                public final Object invoke(Object obj) {
                                    return t2.h(str6, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        modifierF = d3.u.f(aVar, false, (Function1) objO2, 1, (Object) null);
                        composerD.t();
                    } else {
                        composerD.v(-1624186674);
                        Modifier.a aVar2 = Modifier.a;
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: ak0.o2
                                public final Object invoke(Object obj) {
                                    return t2.i((d3.f0) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        modifierF = d3.u.f(aVar2, false, (Function1) objO, 1, (Object) null);
                        composerD.t();
                    }
                    final a3 a3Var = (a3) composerD.p(androidx.compose.ui.platform.g1.r());
                    int i7 = i3 << 3;
                    CitationContent citationContent5 = citationContent4;
                    String str7 = str6;
                    p003zj0.y0.h(Modifier.a.then(modifierF), z, str, null, null, null, 0.0f, false, null, s1.v.e(1890644439, true, new Function2() { // from class: ak0.p2
                        public final Object invoke(Object obj, Object obj2) {
                            return t2.j(z, citationContent4, str2, a3Var, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54), composerD, (i7 & 112) | 817889280 | (i7 & 896), 376);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    citationContent3 = citationContent5;
                    str5 = str7;
                } else {
                    composerD.r();
                    citationContent3 = citationContent2;
                    str5 = str4;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: ak0.q2
                        public final Object invoke(Object obj, Object obj2) {
                            return t2.m(z, str, str2, citationContent3, str5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str4 = str3;
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerD.g(z2, i3 & 1)) {
                if (i6 != 0) {
                    citationContent4 = null;
                } else {
                    citationContent4 = citationContent2;
                }
                if (i4 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1611765624, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry (TextEntry.kt:31)");
                }
                if (str6 != null) {
                    composerD.v(-1624311821);
                    Modifier.a aVar3 = Modifier.a;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO2 = composerD.O();
                    if (z3) {
                        objO2 = new Function1() { // from class: ak0.n2
                            public final Object invoke(Object obj) {
                                return t2.h(str6, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: ak0.n2
                            public final Object invoke(Object obj) {
                                return t2.h(str6, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    modifierF = d3.u.f(aVar3, false, (Function1) objO2, 1, (Object) null);
                    composerD.t();
                } else {
                    composerD.v(-1624186674);
                    Modifier.a aVar4 = Modifier.a;
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: ak0.o2
                            public final Object invoke(Object obj) {
                                return t2.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    modifierF = d3.u.f(aVar4, false, (Function1) objO, 1, (Object) null);
                    composerD.t();
                }
                final a3 a3Var2 = (a3) composerD.p(androidx.compose.ui.platform.g1.r());
                int i8 = i3 << 3;
                CitationContent citationContent6 = citationContent4;
                String str8 = str6;
                p003zj0.y0.h(Modifier.a.then(modifierF), z, str, null, null, null, 0.0f, false, null, s1.v.e(1890644439, true, new Function2() { // from class: ak0.p2
                    public final Object invoke(Object obj, Object obj2) {
                        return t2.j(z, citationContent4, str2, a3Var2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, (i8 & 112) | 817889280 | (i8 & 896), 376);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                citationContent3 = citationContent6;
                str5 = str8;
            } else {
                composerD.r();
                citationContent3 = citationContent2;
                str5 = str4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ak0.q2
                    public final Object invoke(Object obj, Object obj2) {
                        return t2.m(z, str, str2, citationContent3, str5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        citationContent2 = citationContent;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                str4 = str3;
                if (composerD.changed(str4)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerD.g(z2, i3 & 1)) {
                if (i6 != 0) {
                    citationContent4 = null;
                } else {
                    citationContent4 = citationContent2;
                }
                if (i4 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1611765624, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry (TextEntry.kt:31)");
                }
                if (str6 != null) {
                    composerD.v(-1624311821);
                    Modifier.a aVar5 = Modifier.a;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO2 = composerD.O();
                    if (z3) {
                        objO2 = new Function1() { // from class: ak0.n2
                            public final Object invoke(Object obj) {
                                return t2.h(str6, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: ak0.n2
                            public final Object invoke(Object obj) {
                                return t2.h(str6, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    modifierF = d3.u.f(aVar5, false, (Function1) objO2, 1, (Object) null);
                    composerD.t();
                } else {
                    composerD.v(-1624186674);
                    Modifier.a aVar6 = Modifier.a;
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: ak0.o2
                            public final Object invoke(Object obj) {
                                return t2.i((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    modifierF = d3.u.f(aVar6, false, (Function1) objO, 1, (Object) null);
                    composerD.t();
                }
                final a3 a3Var3 = (a3) composerD.p(androidx.compose.ui.platform.g1.r());
                int i9 = i3 << 3;
                CitationContent citationContent7 = citationContent4;
                String str9 = str6;
                p003zj0.y0.h(Modifier.a.then(modifierF), z, str, null, null, null, 0.0f, false, null, s1.v.e(1890644439, true, new Function2() { // from class: ak0.p2
                    public final Object invoke(Object obj, Object obj2) {
                        return t2.j(z, citationContent4, str2, a3Var3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, (i9 & 112) | 817889280 | (i9 & 896), 376);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                citationContent3 = citationContent7;
                str5 = str9;
            } else {
                composerD.r();
                citationContent3 = citationContent2;
                str5 = str4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ak0.q2
                    public final Object invoke(Object obj, Object obj2) {
                        return t2.m(z, str, str2, citationContent3, str5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str4 = str3;
        if ((i3 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerD.g(z2, i3 & 1)) {
            if (i6 != 0) {
                citationContent4 = null;
            } else {
                citationContent4 = citationContent2;
            }
            if (i4 != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1611765624, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry (TextEntry.kt:31)");
            }
            if (str6 != null) {
                composerD.v(-1624311821);
                Modifier.a aVar7 = Modifier.a;
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO2 = composerD.O();
                if (z3) {
                    objO2 = new Function1() { // from class: ak0.n2
                        public final Object invoke(Object obj) {
                            return t2.h(str6, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: ak0.n2
                        public final Object invoke(Object obj) {
                            return t2.h(str6, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                modifierF = d3.u.f(aVar7, false, (Function1) objO2, 1, (Object) null);
                composerD.t();
            } else {
                composerD.v(-1624186674);
                Modifier.a aVar8 = Modifier.a;
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function1() { // from class: ak0.o2
                        public final Object invoke(Object obj) {
                            return t2.i((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                modifierF = d3.u.f(aVar8, false, (Function1) objO, 1, (Object) null);
                composerD.t();
            }
            final a3 a3Var4 = (a3) composerD.p(androidx.compose.ui.platform.g1.r());
            int i10 = i3 << 3;
            CitationContent citationContent8 = citationContent4;
            String str10 = str6;
            p003zj0.y0.h(Modifier.a.then(modifierF), z, str, null, null, null, 0.0f, false, null, s1.v.e(1890644439, true, new Function2() { // from class: ak0.p2
                public final Object invoke(Object obj, Object obj2) {
                    return t2.j(z, citationContent4, str2, a3Var4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, (i10 & 112) | 817889280 | (i10 & 896), 376);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            citationContent3 = citationContent8;
            str5 = str10;
        } else {
            composerD.r();
            citationContent3 = citationContent2;
            str5 = str4;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.q2
                public final Object invoke(Object obj, Object obj2) {
                    return t2.m(z, str, str2, citationContent3, str5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.t(f0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit j(final boolean z, final CitationContent citationContent, final String str, a3 a3Var, Composer composer, int i) throws NoWhenBranchMatchedException {
        long receivedBubbleText;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1890644439, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry.<anonymous> (TextEntry.kt:51)");
            }
            if (z) {
                composer.v(138143493);
                receivedBubbleText = pk0.k.j(u7.a, composer, u7.b).getChatFeed().getSentBubbleText();
                composer.t();
            } else {
                if (z) {
                    composer.v(138141204);
                    composer.t();
                    throw new NoWhenBranchMatchedException();
                }
                composer.v(138145929);
                receivedBubbleText = pk0.k.j(u7.a, composer, u7.b).getChatFeed().getReceivedBubbleText();
                composer.t();
            }
            long j = receivedBubbleText;
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            k1.b0.c(af.i().d(z2.c(u7.a.e(composer, u7.b).c(), j, 0L, (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (androidx.compose.ui.graphics.v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null)), s1.v.e(1363071969, true, new Function2() { // from class: ak0.r2
                public final Object invoke(Object obj, Object obj2) {
                    return t2.k(citationContent, str, z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, k1.h2.i | 48);
            CitationContent citationContent2 = null;
            if (citationContent != null && !citationContent.getCitations().isEmpty()) {
                citationContent2 = citationContent;
            }
            if (citationContent2 == null) {
                composer.v(743569920);
            } else {
                composer.v(743569921);
                boolean zR = composer.R(a3Var);
                Object objO = composer.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new a(a3Var);
                    composer.I(objO);
                }
                p003zj0.c0.j(citationContent, (KFunction) objO, composer, 0);
            }
            composer.t();
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(CitationContent citationContent, String str, final boolean z, Composer composer, int i) {
        final String strB;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1363071969, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry.<anonymous>.<anonymous>.<anonymous> (TextEntry.kt:58)");
            }
            kj0.l lVar = (kj0.l) composer.p(k1.g2.c());
            if (citationContent == null) {
                composer.v(-1638629371);
                composer.t();
                strB = null;
            } else {
                composer.v(-52859012);
                strB = i2.d.b(citationContent, str, composer, 0);
                composer.t();
            }
            if (strB == null) {
                strB = str;
            }
            lVar.d(str, s1.v.e(-1759980253, true, new Function2() { // from class: ak0.s2
                public final Object invoke(Object obj, Object obj2) {
                    return t2.l(strB, z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit l(String str, boolean z, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1759980253, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextEntry.kt:62)");
            }
            fh0.p.j(null, str, z, composer, 0, 1);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z, String str, String str2, CitationContent citationContent, String str3, int i, int i2, Composer composer, int i3) {
        g(z, str, str2, citationContent, str3, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
