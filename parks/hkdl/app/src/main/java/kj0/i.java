package kj0;

import ak0.c2;
import ak0.d1;
import ak0.g2;
import ak0.m2;
import android.net.Uri;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.platform.a3;
import androidx.compose.ui.platform.g1;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.twobigears.audio360.AudioEngine;
import d3.j;
import e0.l;
import e0.m;
import i2.SMIStringResource;
import i2.g;
import java.util.ArrayList;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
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
import s1.v;
import u2.d0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u0004\u0012\u00020\u00040\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Llj0/a$a;", "entry", "", "useHumanAgentAvatar", "", "i", "(Llj0/a$a;ZLandroidx/compose/runtime/Composer;I)V", "Lkotlin/Function1;", "", "openUri", "s", "(Llj0/a$a;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "container", "m", "(Llj0/a$a;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutomatedMessageContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutomatedMessageContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/AutomatedMessageContainerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,228:1\n774#2:229\n865#2,2:230\n1869#2,2:271\n230#2,2:277\n1573#2:279\n1604#2,4:280\n1#3:232\n87#4:233\n83#4,10:234\n94#4:276\n80#5,6:244\n87#5,3:259\n90#5,2:268\n94#5:275\n80#5,6:303\n87#5,3:318\n90#5,2:327\n94#5:332\n391#6,9:250\n400#6:270\n401#6,2:273\n391#6,9:309\n400#6,3:329\n4360#7,6:262\n4360#7,6:321\n75#8:284\n1282#9,6:285\n1282#9,6:291\n99#10,6:297\n106#10:333\n*S KotlinDebug\n*F\n+ 1 AutomatedMessageContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/AutomatedMessageContainerKt\n*L\n125#1:229\n125#1:230,2\n129#1:271,2\n178#1:277,2\n211#1:279\n211#1:280,4\n128#1:233\n128#1:234,10\n128#1:276\n128#1:244,6\n128#1:259,3\n128#1:268,2\n128#1:275\n62#1:303,6\n62#1:318,3\n62#1:327,2\n62#1:332\n128#1:250,9\n128#1:270\n128#1:273,2\n62#1:309,9\n62#1:329,3\n128#1:262,6\n62#1:321,6\n41#1:284\n53#1:285,6\n55#1:291,6\n62#1:297,6\n62#1:333\n*E\n"})
public final class i {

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

    public static final void i(final lj0.a.C0023a c0023a, boolean z, Composer composer, final int i) {
        int i2;
        final lj0.a.C0023a c0023a2;
        final boolean z2;
        Intrinsics.checkNotNullParameter(c0023a, "entry");
        Composer composerD = composer.D(-1185870877);
        if ((i & 6) == 0) {
            i2 = (composerD.R(c0023a) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.w(z) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-1185870877, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.AutomatedEntryContainer (AutomatedMessageContainer.kt:38)");
            }
            c0023a2 = c0023a;
            z2 = z;
            m(c0023a2, z2, v.e(-1894351067, true, new Function3() { // from class: yj0.a
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return i.j(c0023a, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, (i2 & 14) | 384 | (i2 & 112), 0);
            if (d.P()) {
                d.X();
            }
        } else {
            c0023a2 = c0023a;
            z2 = z;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.b
                public final Object invoke(Object obj, Object obj2) {
                    return i.l(c0023a2, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final lj0.a.C0023a c0023a, Function2 function2, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function2, "content");
        if ((i & 6) == 0) {
            i2 = i | (composer.R(function2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (d.P()) {
                d.Y(-1894351067, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.AutomatedEntryContainer.<anonymous> (AutomatedMessageContainer.kt:40)");
            }
            final a3 a3Var = (a3) composer.p(g1.r());
            boolean z = (c0023a.getPayload() instanceof EntryPayload.MessagePayload) && (g.f(c0023a) instanceof StaticContentFormat.WebViewFormat);
            composer.v(594771756);
            Modifier modifierH = g3.h(Modifier.a, 0.0f, 1, (Object) null);
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierP = o2.p(modifierH, 0.0f, cVar.f(), 1, (Object) null);
            if (z) {
                composer.v(-1261302113);
                Object objO = composer.O();
                Composer.a aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = l.a();
                    composer.I(objO);
                }
                m mVar = (m) objO;
                boolean zR = composer.R(c0023a) | composer.R(a3Var);
                Object objO2 = composer.O();
                if (zR || objO2 == aVar.a()) {
                    objO2 = new Function0() { // from class: yj0.c
                        public final Object invoke() {
                            return i.k(c0023a, a3Var);
                        }
                    };
                    composer.I(objO2);
                }
                modifierP = z.f(modifierP, mVar, (e1) null, false, (String) null, (j) null, (Function0) objO2, 28, (Object) null);
                composer.t();
            } else {
                composer.v(-1261010093);
                composer.t();
            }
            composer.t();
            d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.r(cVar.f()), e.a.a(), composer, 54);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, modifierP);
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            function2.invoke(composer, Integer.valueOf(i2 & 14));
            composer.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(lj0.a.C0023a c0023a, a3 a3Var) {
        s(c0023a, new a(a3Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(lj0.a.C0023a c0023a, boolean z, int i, Composer composer, int i2) {
        i(c0023a, z, composer, k2.a(i | 1));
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
    private static final void m(final lj0.a.C0023a c0023a, final boolean z, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function4;
        boolean z2;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3D;
        d3 d3VarF;
        final EntryPayload.SessionStatusChangedPayload payload;
        final SMIStringResource sMIStringResourceM;
        ArrayList<ParticipantChangedEntry> arrayList;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        final MessageFormat messageFormatF;
        Composer composerD = composer.D(843637356);
        int i3 = (i & 6) == 0 ? (composerD.R(c0023a) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerD.w(z) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                function4 = function3;
                i3 |= composerD.R(function4) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            if ((i3 & 147) != 146) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerD.g(z2, i3 & 1)) {
                if (i4 != 0) {
                    function3D = j0.a.d();
                } else {
                    function3D = function4;
                }
                if (d.P()) {
                    d.Y(843637356, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType (AutomatedMessageContainer.kt:91)");
                }
                payload = c0023a.getPayload();
                if (payload instanceof EntryPayload.MessagePayload) {
                    composerD.v(-1347846738);
                    messageFormatF = g.f(c0023a);
                    if (messageFormatF instanceof StaticContentFormat.TextFormat) {
                        composerD.v(-1013307055);
                        function3D.invoke(v.e(-215900105, true, new Function2() { // from class: yj0.d
                            public final Object invoke(Object obj, Object obj2) {
                                return i.n(messageFormatF, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerD, 54), composerD, Integer.valueOf(((i3 >> 3) & 112) | 6));
                        composerD.t();
                    } else if (messageFormatF instanceof StaticContentFormat.WebViewFormat) {
                        composerD.v(-1013301153);
                        function3D.invoke(v.e(-956724626, true, new Function2() { // from class: yj0.e
                            public final Object invoke(Object obj, Object obj2) {
                                return i.o(c0023a, messageFormatF, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerD, 54), composerD, Integer.valueOf(((i3 >> 3) & 112) | 6));
                        composerD.t();
                    } else {
                        composerD.v(-1013291792);
                        composerD.t();
                    }
                    composerD.t();
                } else if (payload instanceof EntryPayload.SessionStatusChangedPayload) {
                    composerD.v(-1013288227);
                    c2.b(c0023a.getTimestamp(), payload.getSessionStatus(), composerD, 0);
                    composerD.t();
                } else if (payload instanceof EntryPayload.UnknownEntryPayload) {
                    composerD.v(-1013282711);
                    function3D.invoke(j0.a.e(), composerD, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    composerD.t();
                } else if (payload instanceof EntryPayload.ParticipantChangedPayload) {
                    composerD.v(-1346716664);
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
                        composerD.v(-1346716665);
                        composerD.t();
                    } else {
                        composerD.v(-1346716664);
                        Modifier.a aVar = Modifier.a;
                        d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), e.a.k(), composerD, 0);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI = composerD.i();
                        Modifier modifierE = c.e(composerD, aVar);
                        w2.g.a aVar2 = w2.g.y0;
                        function0A = aVar2.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarA, aVar2.e());
                        q3.b(composerA, c0VarI, aVar2.g());
                        function2B = aVar2.b();
                        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE, aVar2.f());
                        f0 f0Var = f0.a;
                        composerD.v(354613448);
                        for (final ParticipantChangedEntry participantChangedEntry : arrayList) {
                            function3D.invoke(v.e(1741722291, true, new Function2() { // from class: yj0.f
                                public final Object invoke(Object obj2, Object obj3) {
                                    return i.p(c0023a, participantChangedEntry, z, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerD, 54), composerD, Integer.valueOf(((i3 >> 3) & 112) | 6));
                        }
                        composerD.t();
                        composerD.l();
                        composerD.t();
                        Unit unit = Unit.INSTANCE;
                    }
                    composerD.t();
                } else if (payload instanceof EntryPayload.RoutingResultPayload) {
                    composerD.v(-1346071864);
                    sMIStringResourceM = g.m(c0023a, composerD, i3 & 14);
                    if (sMIStringResourceM == null) {
                        composerD.v(-1346071865);
                        composerD.t();
                    } else {
                        composerD.v(-1346071864);
                        function3D.invoke(v.e(539841728, true, new Function2() { // from class: yj0.g
                            public final Object invoke(Object obj2, Object obj3) {
                                return i.q(sMIStringResourceM, payload, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, Integer.valueOf(((i3 >> 3) & 112) | 6));
                        composerD.t();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composerD.t();
                } else {
                    composerD.v(-1013248016);
                    composerD.t();
                }
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                function3D = function4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function5 = function3D;
                d3VarF.a(new Function2() { // from class: yj0.h
                    public final Object invoke(Object obj2, Object obj3) {
                        return i.r(c0023a, z, function5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
        if (composerD.g(z2, i3 & 1)) {
            if (i4 != 0) {
                function3D = j0.a.d();
            } else {
                function3D = function4;
            }
            if (d.P()) {
                d.Y(843637356, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType (AutomatedMessageContainer.kt:91)");
            }
            payload = c0023a.getPayload();
            if (payload instanceof EntryPayload.MessagePayload) {
                composerD.v(-1347846738);
                messageFormatF = g.f(c0023a);
                if (messageFormatF instanceof StaticContentFormat.TextFormat) {
                    composerD.v(-1013307055);
                    function3D.invoke(v.e(-215900105, true, new Function2() { // from class: yj0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return i.n(messageFormatF, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    composerD.t();
                } else if (messageFormatF instanceof StaticContentFormat.WebViewFormat) {
                    composerD.v(-1013301153);
                    function3D.invoke(v.e(-956724626, true, new Function2() { // from class: yj0.e
                        public final Object invoke(Object obj2, Object obj3) {
                            return i.o(c0023a, messageFormatF, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    composerD.t();
                } else {
                    composerD.v(-1013291792);
                    composerD.t();
                }
                composerD.t();
            } else if (payload instanceof EntryPayload.SessionStatusChangedPayload) {
                composerD.v(-1013288227);
                c2.b(c0023a.getTimestamp(), payload.getSessionStatus(), composerD, 0);
                composerD.t();
            } else if (payload instanceof EntryPayload.UnknownEntryPayload) {
                composerD.v(-1013282711);
                function3D.invoke(j0.a.e(), composerD, Integer.valueOf(((i3 >> 3) & 112) | 6));
                composerD.t();
            } else if (payload instanceof EntryPayload.ParticipantChangedPayload) {
                composerD.v(-1346716664);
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
                    composerD.v(-1346716665);
                    composerD.t();
                } else {
                    composerD.v(-1346716664);
                    Modifier.a aVar3 = Modifier.a;
                    d0 d0VarA2 = b0.a(androidx.compose.foundation.layout.i.a.k(), e.a.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = c.e(composerD, aVar3);
                    w2.g.a aVar4 = w2.g.y0;
                    function0A = aVar4.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA2, aVar4.e());
                    q3.b(composerA, c0VarI2, aVar4.g());
                    function2B = aVar4.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE2, aVar4.f());
                    f0 f0Var2 = f0.a;
                    composerD.v(354613448);
                    while (r0.hasNext()) {
                        function3D.invoke(v.e(1741722291, true, new Function2() { // from class: yj0.f
                            public final Object invoke(Object obj2, Object obj3) {
                                return i.p(c0023a, participantChangedEntry, z, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    }
                    composerD.t();
                    composerD.l();
                    composerD.t();
                    Unit unit3 = Unit.INSTANCE;
                }
                composerD.t();
            } else if (payload instanceof EntryPayload.RoutingResultPayload) {
                composerD.v(-1346071864);
                sMIStringResourceM = g.m(c0023a, composerD, i3 & 14);
                if (sMIStringResourceM == null) {
                    composerD.v(-1346071865);
                    composerD.t();
                } else {
                    composerD.v(-1346071864);
                    function3D.invoke(v.e(539841728, true, new Function2() { // from class: yj0.g
                        public final Object invoke(Object obj2, Object obj3) {
                            return i.q(sMIStringResourceM, payload, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    composerD.t();
                    Unit unit4 = Unit.INSTANCE;
                }
                composerD.t();
            } else {
                composerD.v(-1013248016);
                composerD.t();
            }
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            function3D = function4;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Function3 function6 = function3D;
            d3VarF.a(new Function2() { // from class: yj0.h
                public final Object invoke(Object obj2, Object obj3) {
                    return i.r(c0023a, z, function6, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(MessageFormat messageFormat, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-215900105, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType.<anonymous> (AutomatedMessageContainer.kt:97)");
            }
            ak0.k2.d(((StaticContentFormat.TextFormat) messageFormat).getText(), null, null, null, composer, 0, 14);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit o(lj0.a.C0023a c0023a, MessageFormat messageFormat, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-956724626, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType.<anonymous> (AutomatedMessageContainer.kt:102)");
            }
            StaticContentFormat.WebViewFormat webViewFormat = (StaticContentFormat.WebViewFormat) messageFormat;
            m2.b(c0023a.getEntryId(), webViewFormat.getTitle().getTitle(), webViewFormat.getFormattedUri(), composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(lj0.a.C0023a c0023a, ParticipantChangedEntry participantChangedEntry, boolean z, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(1741722291, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AutomatedMessageContainer.kt:130)");
            }
            d1.c(c0023a.getTimestamp(), participantChangedEntry.getDisplayName(), participantChangedEntry.getParticipant().getRoleType(), participantChangedEntry.getOperation(), z, composer, 0, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit q(SMIStringResource sMIStringResource, EntryPayload entryPayload, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(539841728, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderEntryType.<anonymous>.<anonymous> (AutomatedMessageContainer.kt:145)");
            }
            g2.d(sMIStringResource, ((EntryPayload.RoutingResultPayload) entryPayload).getFailureType(), composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit r(lj0.a.C0023a c0023a, boolean z, Function3 function3, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        m(c0023a, z, function3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void s(lj0.a.C0023a c0023a, Function1<? super String, Unit> function1) {
        Uri formattedUri;
        String string;
        if (c0023a.getPayload() instanceof EntryPayload.MessagePayload) {
            StaticContentFormat.WebViewFormat webViewFormatF = g.f(c0023a);
            if (!(webViewFormatF instanceof StaticContentFormat.WebViewFormat) || (formattedUri = webViewFormatF.getFormattedUri()) == null || (string = formattedUri.toString()) == null) {
                return;
            }
            function1.invoke(string);
        }
    }
}
