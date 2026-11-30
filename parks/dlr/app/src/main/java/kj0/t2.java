package kj0;

import androidx.compose.ui.platform.c3;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitationContent;
import i1.jg;
import i1.z7;
import j3.g3;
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
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a?\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "isLocal", "", "entryId", TextBundle.TEXT_ENTRY, "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;", "citationContent", "contentDescription", "", "g", "(ZLjava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitationContent;Ljava/lang/String;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/TextEntryKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1282#2,6:123\n1282#2,6:129\n1282#2,6:175\n75#3:135\n75#3:185\n87#4:136\n83#4,10:137\n94#4:184\n80#5,6:147\n87#5,3:162\n90#5,2:171\n94#5:183\n391#6,9:153\n400#6:173\n401#6,2:181\n4360#7,6:165\n1#8:174\n*S KotlinDebug\n*F\n+ 1 TextEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/TextEntryKt\n*L\n36#1:123,6\n41#1:129,6\n70#1:175,6\n44#1:135\n59#1:185\n57#1:136\n57#1:137,10\n57#1:184\n57#1:147,6\n57#1:162,3\n57#1:171,2\n57#1:183\n57#1:153,9\n57#1:173\n57#1:181,2\n57#1:165,6\n*E\n"})
public final class t2 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
        a(Object obj) {
            super(1, obj, c3.class, "openUri", "openUri(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "p0");
            ((c3) ((CallableReference) this).receiver).a(str);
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
    public static final void g(final boolean z, @NotNull final String str, @NotNull final String str2, @Nullable CitationContent citationContent, @Nullable String str3, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        CitationContent citationContent2;
        int i4;
        String str4;
        int i5;
        boolean z2;
        final CitationContent citationContent3;
        final String str5;
        w3 w3VarC;
        final CitationContent citationContent4;
        final String str6;
        Object objN;
        androidx.compose.ui.e eVarF;
        boolean z3;
        Object objN2;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(str2, TextBundle.TEXT_ENTRY);
        n1.m mVarA = mVar.A(1611765624);
        if ((i & 6) == 0) {
            i3 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.changed(str2) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                citationContent2 = citationContent;
                i3 |= mVarA.P(citationContent2) ? NewHope.SENDB_BYTES : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    str4 = str3;
                    if (mVarA.changed(str4)) {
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
                if (mVarA.e(z2, i3 & 1)) {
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
                    if (n1.w.P()) {
                        n1.w.Y(1611765624, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry (TextEntry.kt:31)");
                    }
                    if (str6 != null) {
                        mVarA.s(-1624311821);
                        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                        if ((57344 & i3) == 16384) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objN2 = mVarA.N();
                        if (z3 || objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: kj0.n2
                                public final Object invoke(Object obj) {
                                    return t2.h(str6, (g3.g0) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        eVarF = g3.u.f(aVar, false, (Function1) objN2, 1, (Object) null);
                        mVarA.q();
                    } else {
                        mVarA.s(-1624186674);
                        androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: kj0.o2
                                public final Object invoke(Object obj) {
                                    return t2.i((g3.g0) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        eVarF = g3.u.f(aVar2, false, (Function1) objN, 1, (Object) null);
                        mVarA.q();
                    }
                    final c3 c3Var = (c3) mVarA.l(androidx.compose.ui.platform.g1.r());
                    int i7 = i3 << 3;
                    CitationContent citationContent5 = citationContent4;
                    String str7 = str6;
                    p003jj0.y0.h(androidx.compose.ui.e.a.then(eVarF), z, str, null, null, null, 0.0f, false, null, v1.v.e(1890644439, true, new Function2() { // from class: kj0.p2
                        public final Object invoke(Object obj, Object obj2) {
                            return t2.j(z, citationContent4, str2, c3Var, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, (i7 & 112) | 817889280 | (i7 & 896), 376);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    citationContent3 = citationContent5;
                    str5 = str7;
                } else {
                    mVarA.n();
                    citationContent3 = citationContent2;
                    str5 = str4;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: kj0.q2
                        public final Object invoke(Object obj, Object obj2) {
                            return t2.m(z, str, str2, citationContent3, str5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
            if (mVarA.e(z2, i3 & 1)) {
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
                if (n1.w.P()) {
                    n1.w.Y(1611765624, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry (TextEntry.kt:31)");
                }
                if (str6 != null) {
                    mVarA.s(-1624311821);
                    androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN2 = mVarA.N();
                    if (z3) {
                        objN2 = new Function1() { // from class: kj0.n2
                            public final Object invoke(Object obj) {
                                return t2.h(str6, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: kj0.n2
                            public final Object invoke(Object obj) {
                                return t2.h(str6, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    eVarF = g3.u.f(aVar3, false, (Function1) objN2, 1, (Object) null);
                    mVarA.q();
                } else {
                    mVarA.s(-1624186674);
                    androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: kj0.o2
                            public final Object invoke(Object obj) {
                                return t2.i((g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    eVarF = g3.u.f(aVar4, false, (Function1) objN, 1, (Object) null);
                    mVarA.q();
                }
                final c3 c3Var2 = (c3) mVarA.l(androidx.compose.ui.platform.g1.r());
                int i8 = i3 << 3;
                CitationContent citationContent6 = citationContent4;
                String str8 = str6;
                p003jj0.y0.h(androidx.compose.ui.e.a.then(eVarF), z, str, null, null, null, 0.0f, false, null, v1.v.e(1890644439, true, new Function2() { // from class: kj0.p2
                    public final Object invoke(Object obj, Object obj2) {
                        return t2.j(z, citationContent4, str2, c3Var2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, (i8 & 112) | 817889280 | (i8 & 896), 376);
                if (n1.w.P()) {
                    n1.w.X();
                }
                citationContent3 = citationContent6;
                str5 = str8;
            } else {
                mVarA.n();
                citationContent3 = citationContent2;
                str5 = str4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: kj0.q2
                    public final Object invoke(Object obj, Object obj2) {
                        return t2.m(z, str, str2, citationContent3, str5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.changed(str4)) {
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
            if (mVarA.e(z2, i3 & 1)) {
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
                if (n1.w.P()) {
                    n1.w.Y(1611765624, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry (TextEntry.kt:31)");
                }
                if (str6 != null) {
                    mVarA.s(-1624311821);
                    androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN2 = mVarA.N();
                    if (z3) {
                        objN2 = new Function1() { // from class: kj0.n2
                            public final Object invoke(Object obj) {
                                return t2.h(str6, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: kj0.n2
                            public final Object invoke(Object obj) {
                                return t2.h(str6, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    eVarF = g3.u.f(aVar5, false, (Function1) objN2, 1, (Object) null);
                    mVarA.q();
                } else {
                    mVarA.s(-1624186674);
                    androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: kj0.o2
                            public final Object invoke(Object obj) {
                                return t2.i((g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    eVarF = g3.u.f(aVar6, false, (Function1) objN, 1, (Object) null);
                    mVarA.q();
                }
                final c3 c3Var3 = (c3) mVarA.l(androidx.compose.ui.platform.g1.r());
                int i9 = i3 << 3;
                CitationContent citationContent7 = citationContent4;
                String str9 = str6;
                p003jj0.y0.h(androidx.compose.ui.e.a.then(eVarF), z, str, null, null, null, 0.0f, false, null, v1.v.e(1890644439, true, new Function2() { // from class: kj0.p2
                    public final Object invoke(Object obj, Object obj2) {
                        return t2.j(z, citationContent4, str2, c3Var3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, (i9 & 112) | 817889280 | (i9 & 896), 376);
                if (n1.w.P()) {
                    n1.w.X();
                }
                citationContent3 = citationContent7;
                str5 = str9;
            } else {
                mVarA.n();
                citationContent3 = citationContent2;
                str5 = str4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: kj0.q2
                    public final Object invoke(Object obj, Object obj2) {
                        return t2.m(z, str, str2, citationContent3, str5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
        if (mVarA.e(z2, i3 & 1)) {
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
            if (n1.w.P()) {
                n1.w.Y(1611765624, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry (TextEntry.kt:31)");
            }
            if (str6 != null) {
                mVarA.s(-1624311821);
                androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN2 = mVarA.N();
                if (z3) {
                    objN2 = new Function1() { // from class: kj0.n2
                        public final Object invoke(Object obj) {
                            return t2.h(str6, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: kj0.n2
                        public final Object invoke(Object obj) {
                            return t2.h(str6, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                eVarF = g3.u.f(aVar7, false, (Function1) objN2, 1, (Object) null);
                mVarA.q();
            } else {
                mVarA.s(-1624186674);
                androidx.compose.ui.e.a aVar8 = androidx.compose.ui.e.a;
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: kj0.o2
                        public final Object invoke(Object obj) {
                            return t2.i((g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                eVarF = g3.u.f(aVar8, false, (Function1) objN, 1, (Object) null);
                mVarA.q();
            }
            final c3 c3Var4 = (c3) mVarA.l(androidx.compose.ui.platform.g1.r());
            int i10 = i3 << 3;
            CitationContent citationContent8 = citationContent4;
            String str10 = str6;
            p003jj0.y0.h(androidx.compose.ui.e.a.then(eVarF), z, str, null, null, null, 0.0f, false, null, v1.v.e(1890644439, true, new Function2() { // from class: kj0.p2
                public final Object invoke(Object obj, Object obj2) {
                    return t2.j(z, citationContent4, str2, c3Var4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, (i10 & 112) | 817889280 | (i10 & 896), 376);
            if (n1.w.P()) {
                n1.w.X();
            }
            citationContent3 = citationContent8;
            str5 = str10;
        } else {
            mVarA.n();
            citationContent3 = citationContent2;
            str5 = str4;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.q2
                public final Object invoke(Object obj, Object obj2) {
                    return t2.m(z, str, str2, citationContent3, str5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.v(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit j(final boolean z, final CitationContent citationContent, final String str, c3 c3Var, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        long receivedBubbleText;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1890644439, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry.<anonymous> (TextEntry.kt:51)");
            }
            if (z) {
                mVar.s(138143493);
                receivedBubbleText = zj0.k.j(z7.a, mVar, z7.b).getChatFeed().getSentBubbleText();
                mVar.q();
            } else {
                if (z) {
                    mVar.s(138141204);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(138145929);
                receivedBubbleText = zj0.k.j(z7.a, mVar, z7.b).getChatFeed().getReceivedBubbleText();
                mVar.q();
            }
            long j = receivedBubbleText;
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            n1.h0.c(jg.q().d(g3.c(z7.a.e(mVar, z7.b).e(), j, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null)), v1.v.e(1363071969, true, new Function2() { // from class: kj0.r2
                public final Object invoke(Object obj, Object obj2) {
                    return t2.k(citationContent, str, z, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, n1.x2.i | 48);
            CitationContent citationContent2 = null;
            if (citationContent != null && !citationContent.getCitations().isEmpty()) {
                citationContent2 = citationContent;
            }
            if (citationContent2 == null) {
                mVar.s(743569920);
            } else {
                mVar.s(743569921);
                boolean zP = mVar.P(c3Var);
                Object objN = mVar.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new a(c3Var);
                    mVar.G(objN);
                }
                p003jj0.c0.j(citationContent, (KFunction) objN, mVar, 0);
            }
            mVar.q();
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(CitationContent citationContent, String str, final boolean z, n1.m mVar, int i) {
        final String strC;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1363071969, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry.<anonymous>.<anonymous>.<anonymous> (TextEntry.kt:58)");
            }
            ui0.l lVar = (ui0.l) mVar.l(p004xi0.w2.c());
            if (citationContent == null) {
                mVar.s(-1638629371);
                mVar.q();
                strC = null;
            } else {
                mVar.s(-52859012);
                strC = l2.d.c(citationContent, str, mVar, 0);
                mVar.q();
            }
            if (strC == null) {
                strC = str;
            }
            lVar.b(str, v1.v.e(-1759980253, true, new Function2() { // from class: kj0.s2
                public final Object invoke(Object obj, Object obj2) {
                    return t2.l(strC, z, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 48);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit l(String str, boolean z, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1759980253, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.TextEntry.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextEntry.kt:62)");
            }
            lg0.p.j(null, str, z, mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z, String str, String str2, CitationContent citationContent, String str3, int i, int i2, n1.m mVar, int i3) {
        g(z, str, str2, citationContent, str3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
