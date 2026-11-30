package nk0;

import android.net.Uri;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.c3;
import androidx.compose.ui.platform.g1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import dl0.c2;
import dl0.d1;
import dl0.g2;
import dl0.k2;
import dl0.m2;
import f0.l;
import g3.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l2.SMIStringResource;
import l2.g;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u0004\u0012\u00020\u00040\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lok0/a$a;", "entry", "", "useHumanAgentAvatar", "", "i", "(Lok0/a$a;ZLn1/m;I)V", "Lkotlin/Function1;", "", "openUri", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "(Lok0/a$a;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "container", "m", "(Lok0/a$a;ZLkotlin/jvm/functions/Function3;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutomatedMessageContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutomatedMessageContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/AutomatedMessageContainerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,228:1\n774#2:229\n865#2,2:230\n1869#2,2:271\n230#2,2:277\n1573#2:279\n1604#2,4:280\n1#3:232\n87#4:233\n83#4,10:234\n94#4:276\n80#5,6:244\n87#5,3:259\n90#5,2:268\n94#5:275\n80#5,6:303\n87#5,3:318\n90#5,2:327\n94#5:332\n391#6,9:250\n400#6:270\n401#6,2:273\n391#6,9:309\n400#6,3:329\n4360#7,6:262\n4360#7,6:321\n75#8:284\n1282#9,6:285\n1282#9,6:291\n99#10,6:297\n106#10:333\n*S KotlinDebug\n*F\n+ 1 AutomatedMessageContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/AutomatedMessageContainerKt\n*L\n125#1:229\n125#1:230,2\n129#1:271,2\n178#1:277,2\n211#1:279\n211#1:280,4\n128#1:233\n128#1:234,10\n128#1:276\n128#1:244,6\n128#1:259,3\n128#1:268,2\n128#1:275\n62#1:303,6\n62#1:318,3\n62#1:327,2\n62#1:332\n128#1:250,9\n128#1:270\n128#1:273,2\n62#1:309,9\n62#1:329,3\n128#1:262,6\n62#1:321,6\n41#1:284\n53#1:285,6\n55#1:291,6\n62#1:297,6\n62#1:333\n*E\n"})
public final class i {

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

    public static final void i(@NotNull final ok0.a.C0038a c0038a, boolean z, @Nullable m mVar, final int i) {
        int i2;
        final ok0.a.C0038a c0038a2;
        final boolean z2;
        Intrinsics.checkNotNullParameter(c0038a, "entry");
        m mVarA = mVar.A(-1185870877);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(c0038a) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-1185870877, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.AutomatedEntryContainer (AutomatedMessageContainer.kt:38)");
            }
            c0038a2 = c0038a;
            z2 = z;
            m(c0038a2, z2, v.e(-1894351067, true, new Function3() { // from class: bl0.a
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return i.j(c0038a, (Function2) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, (i2 & 14) | 384 | (i2 & 112), 0);
            if (w.P()) {
                w.X();
            }
        } else {
            c0038a2 = c0038a;
            z2 = z;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: bl0.b
                public final Object invoke(Object obj, Object obj2) {
                    return i.l(c0038a2, z2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final ok0.a.C0038a c0038a, Function2 function2, m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function2, "content");
        if ((i & 6) == 0) {
            i2 = i | (mVar.P(function2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-1894351067, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.AutomatedEntryContainer.<anonymous> (AutomatedMessageContainer.kt:40)");
            }
            final c3 c3Var = (c3) mVar.l(g1.r());
            boolean z = (c0038a.getPayload() instanceof EntryPayload.MessagePayload) && (g.f(c0038a) instanceof StaticContentFormat.WebViewFormat);
            mVar.s(594771756);
            e eVarH = i3.h(e.a, 0.0f, 1, (Object) null);
            sl0.a.c cVar = sl0.a.c.a;
            e eVarP = p2.p(eVarH, 0.0f, cVar.f(), 1, (Object) null);
            if (z) {
                mVar.s(-1261302113);
                Object objN = mVar.N();
                m.a aVar = m.a;
                if (objN == aVar.a()) {
                    objN = l.a();
                    mVar.G(objN);
                }
                f0.m mVar2 = (f0.m) objN;
                boolean zP = mVar.P(c0038a) | mVar.P(c3Var);
                Object objN2 = mVar.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: bl0.c
                        public final Object invoke() {
                            return i.k(c0038a, c3Var);
                        }
                    };
                    mVar.G(objN2);
                }
                eVarP = z.f(eVarP, mVar2, (e1) null, false, (String) null, (j) null, (Function0) objN2, 28, (Object) null);
                mVar.q();
            } else {
                mVar.s(-1261010093);
                mVar.q();
            }
            mVar.q();
            d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.r(cVar.f()), b2.e.a.a(), mVar, 54);
            int iHashCode = Long.hashCode(h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            e eVarE = c.e(mVar, eVarP);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            function2.invoke(mVar, Integer.valueOf(i2 & 14));
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(ok0.a.C0038a c0038a, c3 c3Var) {
        s(c0038a, new a(c3Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(ok0.a.C0038a c0038a, boolean z, int i, m mVar, int i2) {
        i(c0038a, z, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x028e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:55:0x0103  */
    /* JADX WARN: Code duplicated, block: B:56:0x0121  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:61:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0161  */
    /* JADX WARN: Code duplicated, block: B:70:0x016c  */
    /* JADX WARN: Code duplicated, block: B:72:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:81:0x01da  */
    /* JADX WARN: Code duplicated, block: B:85:0x0201 A[LOOP:1: B:83:0x01fb->B:85:0x0201, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0230  */
    /* JADX WARN: Code duplicated, block: B:90:0x0234  */
    /* JADX WARN: Code duplicated, block: B:92:0x0242  */
    /* JADX WARN: Code duplicated, block: B:93:0x024c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0271  */
    /* JADX WARN: Code duplicated, block: B:98:0x0280  */
    /* JADX WARN: Code duplicated, block: B:99:0x0284  */
    private static final void m(final ok0.a.C0038a c0038a, final boolean z, Function3<? super Function2<? super m, ? super Integer, Unit>, ? super m, ? super Integer, Unit> function3, m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        Function3<? super Function2<? super m, ? super Integer, Unit>, ? super m, ? super Integer, Unit> function4;
        boolean z2;
        Function3<? super Function2<? super m, ? super Integer, Unit>, ? super m, ? super Integer, Unit> function3D;
        w3 w3VarC;
        final EntryPayload.SessionStatusChangedPayload payload;
        final SMIStringResource sMIStringResourceM;
        ArrayList<ParticipantChangedEntry> arrayList;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        final MessageFormat messageFormatF;
        m mVarA2 = mVar.A(843637356);
        int i3 = (i & 6) == 0 ? (mVarA2.P(c0038a) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= mVarA2.t(z) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                function4 = function3;
                i3 |= mVarA2.P(function4) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA2.e(z2, i3 & 1)) {
                if (i4 != 0) {
                    function3D = j0.a.d();
                } else {
                    function3D = function4;
                }
                if (w.P()) {
                    w.Y(843637356, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType (AutomatedMessageContainer.kt:91)");
                }
                payload = c0038a.getPayload();
                if (payload instanceof EntryPayload.MessagePayload) {
                    mVarA2.s(-1347846738);
                    messageFormatF = g.f(c0038a);
                    if (messageFormatF instanceof StaticContentFormat.TextFormat) {
                        mVarA2.s(-1013307055);
                        function3D.invoke(v.e(-215900105, true, new Function2() { // from class: bl0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return i.n(messageFormatF, (m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                        mVarA2.q();
                    } else if (messageFormatF instanceof StaticContentFormat.WebViewFormat) {
                        mVarA2.s(-1013301153);
                        function3D.invoke(v.e(-956724626, true, new Function2() { // from class: bl0.e
                            public final Object invoke(Object obj, Object obj2) {
                                return i.o(c0038a, messageFormatF, (m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                        mVarA2.q();
                    } else {
                        mVarA2.s(-1013291792);
                        mVarA2.q();
                    }
                    mVarA2.q();
                } else if (payload instanceof EntryPayload.SessionStatusChangedPayload) {
                    mVarA2.s(-1013288227);
                    c2.b(c0038a.getTimestamp(), payload.getSessionStatus(), mVarA2, 0);
                    mVarA2.q();
                } else if (payload instanceof EntryPayload.UnknownEntryPayload) {
                    mVarA2.s(-1013282711);
                    function3D.invoke(j0.a.e(), mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    mVarA2.q();
                } else if (payload instanceof EntryPayload.ParticipantChangedPayload) {
                    mVarA2.s(-1346716664);
                    List entries = ((EntryPayload.ParticipantChangedPayload) payload).getEntries();
                    arrayList = new ArrayList();
                    for (Object obj : entries) {
                        if (!StringsKt.isBlank(((ParticipantChangedEntry) obj).getDisplayName())) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        mVarA2.s(-1346716665);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-1346716664);
                        e.a aVar = e.a;
                        d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                        iHashCode = Long.hashCode(h.b(mVarA2, 0));
                        i0 i0VarF = mVarA2.f();
                        e eVarE = c.e(mVarA2, aVar);
                        z2.g.a aVar2 = z2.g.k0;
                        function0A = aVar2.a();
                        if (mVarA2.B() == null) {
                            h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarA, aVar2.e());
                        z4.b(mVarA, i0VarF, aVar2.g());
                        function2B = aVar2.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar2.f());
                        g0 g0Var = g0.a;
                        mVarA2.s(354613448);
                        for (final ParticipantChangedEntry participantChangedEntry : arrayList) {
                            function3D.invoke(v.e(1741722291, true, new Function2() { // from class: bl0.f
                                public final Object invoke(Object obj2, Object obj3) {
                                    return i.p(c0038a, participantChangedEntry, z, (m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA2, 54), mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                        }
                        mVarA2.q();
                        mVarA2.i();
                        mVarA2.q();
                        Unit unit = Unit.INSTANCE;
                    }
                    mVarA2.q();
                } else if (payload instanceof EntryPayload.RoutingResultPayload) {
                    mVarA2.s(-1346071864);
                    sMIStringResourceM = g.m(c0038a, mVarA2, i3 & 14);
                    if (sMIStringResourceM == null) {
                        mVarA2.s(-1346071865);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-1346071864);
                        function3D.invoke(v.e(539841728, true, new Function2() { // from class: bl0.g
                            public final Object invoke(Object obj2, Object obj3) {
                                return i.q(sMIStringResourceM, payload, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54), mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                        mVarA2.q();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    mVarA2.q();
                } else {
                    mVarA2.s(-1013248016);
                    mVarA2.q();
                }
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
                function3D = function4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final Function3<? super Function2<? super m, ? super Integer, Unit>, ? super m, ? super Integer, Unit> function5 = function3D;
                w3VarC.a(new Function2() { // from class: bl0.h
                    public final Object invoke(Object obj2, Object obj3) {
                        return i.r(c0038a, z, function5, i, i2, (m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function4 = function3;
        if ((i3 & 147) != 146) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (mVarA2.e(z2, i3 & 1)) {
            if (i4 != 0) {
                function3D = j0.a.d();
            } else {
                function3D = function4;
            }
            if (w.P()) {
                w.Y(843637356, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType (AutomatedMessageContainer.kt:91)");
            }
            payload = c0038a.getPayload();
            if (payload instanceof EntryPayload.MessagePayload) {
                mVarA2.s(-1347846738);
                messageFormatF = g.f(c0038a);
                if (messageFormatF instanceof StaticContentFormat.TextFormat) {
                    mVarA2.s(-1013307055);
                    function3D.invoke(v.e(-215900105, true, new Function2() { // from class: bl0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return i.n(messageFormatF, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    mVarA2.q();
                } else if (messageFormatF instanceof StaticContentFormat.WebViewFormat) {
                    mVarA2.s(-1013301153);
                    function3D.invoke(v.e(-956724626, true, new Function2() { // from class: bl0.e
                        public final Object invoke(Object obj2, Object obj3) {
                            return i.o(c0038a, messageFormatF, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    mVarA2.q();
                } else {
                    mVarA2.s(-1013291792);
                    mVarA2.q();
                }
                mVarA2.q();
            } else if (payload instanceof EntryPayload.SessionStatusChangedPayload) {
                mVarA2.s(-1013288227);
                c2.b(c0038a.getTimestamp(), payload.getSessionStatus(), mVarA2, 0);
                mVarA2.q();
            } else if (payload instanceof EntryPayload.UnknownEntryPayload) {
                mVarA2.s(-1013282711);
                function3D.invoke(j0.a.e(), mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                mVarA2.q();
            } else if (payload instanceof EntryPayload.ParticipantChangedPayload) {
                mVarA2.s(-1346716664);
                List entries2 = ((EntryPayload.ParticipantChangedPayload) payload).getEntries();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (!StringsKt.isBlank(((ParticipantChangedEntry) obj).getDisplayName())) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList == null) {
                    mVarA2.s(-1346716665);
                    mVarA2.q();
                } else {
                    mVarA2.s(-1346716664);
                    e.a aVar3 = e.a;
                    d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF2 = mVarA2.f();
                    e eVarE2 = c.e(mVarA2, aVar3);
                    z2.g.a aVar4 = z2.g.k0;
                    function0A = aVar4.a();
                    if (mVarA2.B() == null) {
                        h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarA2, aVar4.e());
                    z4.b(mVarA, i0VarF2, aVar4.g());
                    function2B = aVar4.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE2, aVar4.f());
                    g0 g0Var2 = g0.a;
                    mVarA2.s(354613448);
                    while (r0.hasNext()) {
                        function3D.invoke(v.e(1741722291, true, new Function2() { // from class: bl0.f
                            public final Object invoke(Object obj2, Object obj3) {
                                return i.p(c0038a, participantChangedEntry, z, (m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54), mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    }
                    mVarA2.q();
                    mVarA2.i();
                    mVarA2.q();
                    Unit unit3 = Unit.INSTANCE;
                }
                mVarA2.q();
            } else if (payload instanceof EntryPayload.RoutingResultPayload) {
                mVarA2.s(-1346071864);
                sMIStringResourceM = g.m(c0038a, mVarA2, i3 & 14);
                if (sMIStringResourceM == null) {
                    mVarA2.s(-1346071865);
                    mVarA2.q();
                } else {
                    mVarA2.s(-1346071864);
                    function3D.invoke(v.e(539841728, true, new Function2() { // from class: bl0.g
                        public final Object invoke(Object obj2, Object obj3) {
                            return i.q(sMIStringResourceM, payload, (m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    mVarA2.q();
                    Unit unit4 = Unit.INSTANCE;
                }
                mVarA2.q();
            } else {
                mVarA2.s(-1013248016);
                mVarA2.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA2.n();
            function3D = function4;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final Function3 function6 = function3D;
            w3VarC.a(new Function2() { // from class: bl0.h
                public final Object invoke(Object obj2, Object obj3) {
                    return i.r(c0038a, z, function6, i, i2, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(MessageFormat messageFormat, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-215900105, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType.<anonymous> (AutomatedMessageContainer.kt:97)");
            }
            k2.d(((StaticContentFormat.TextFormat) messageFormat).getText(), null, null, null, mVar, 0, 14);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit o(ok0.a.C0038a c0038a, MessageFormat messageFormat, m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-956724626, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType.<anonymous> (AutomatedMessageContainer.kt:102)");
            }
            StaticContentFormat.WebViewFormat webViewFormat = (StaticContentFormat.WebViewFormat) messageFormat;
            m2.b(c0038a.getEntryId(), webViewFormat.getTitle().getTitle(), webViewFormat.getFormattedUri(), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(ok0.a.C0038a c0038a, ParticipantChangedEntry participantChangedEntry, boolean z, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1741722291, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AutomatedMessageContainer.kt:130)");
            }
            d1.c(c0038a.getTimestamp(), participantChangedEntry.getDisplayName(), participantChangedEntry.getParticipant().getRoleType(), participantChangedEntry.getOperation(), z, mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit q(SMIStringResource sMIStringResource, EntryPayload entryPayload, m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(539841728, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType.<anonymous>.<anonymous> (AutomatedMessageContainer.kt:145)");
            }
            g2.d(sMIStringResource, ((EntryPayload.RoutingResultPayload) entryPayload).getFailureType(), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit r(ok0.a.C0038a c0038a, boolean z, Function3 function3, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        m(c0038a, z, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void s(ok0.a.C0038a c0038a, Function1<? super String, Unit> function1) {
        Uri formattedUri;
        String string;
        if (c0038a.getPayload() instanceof EntryPayload.MessagePayload) {
            StaticContentFormat.WebViewFormat webViewFormatF = g.f(c0038a);
            if (!(webViewFormatF instanceof StaticContentFormat.WebViewFormat) || (formattedUri = webViewFormatF.getFormattedUri()) == null || (string = formattedUri.toString()) == null) {
                return;
            }
            function1.invoke(string);
        }
    }
}
