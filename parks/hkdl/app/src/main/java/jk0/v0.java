package jk0;

import android.view.KeyEvent;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c0.w0;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.c7;
import g1.g7;
import g1.gb;
import g1.he;
import g1.k7;
import g1.lb;
import g1.tb;
import g1.u7;
import g1.z0;
import g3.z2;
import i2.C0108v;
import java.util.List;
import k1.d3;
import k1.g2;
import k1.h2;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q1;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u001a\u0099\u0001\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001aO\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0015\u001a\u00020\u00022\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0083\u0001\u0010\u001e\u001a\u00020\u000b*\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aM\u0010!\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b!\u0010\"\u001a9\u0010%\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b%\u0010&\u001a3\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010,\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0003¢\u0006\u0004\b,\u0010-¨\u0006.²\u0006\u000e\u0010\u0015\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "useHumanAgentAvatar", "", "", "recentQueries", "searchQuery", "Lkj0/a$a;", "searchResults", "Lkotlin/Function1;", "", "onQueryChanged", "", "onRemoveRecentQuery", "onSelectSearchResult", "isActiveByDefault", "Lkotlin/Function0;", "inactiveSearchContent", "O", "(Landroidx/compose/ui/Modifier;ZLjava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "isSearchActive", "onActiveChange", "Lg1/he;", "inputFieldColors", "J", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lg1/he;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/layout/e0;", "Landroidx/compose/ui/focus/k;", "focusRequester", "H", "(Landroidx/compose/foundation/layout/e0;Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/k;Landroidx/compose/runtime/Composer;I)V", "removeRecentQuery", "A", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/k;Landroidx/compose/runtime/Composer;I)V", "results", "selectSearchResult", "b0", "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "entry", "V", "(Lkj0/a$a;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "title", "subTitle", "y", "(IILandroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchPanel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/components/SearchPanelKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 13 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,516:1\n1282#2,6:517\n1282#2,6:523\n1282#2,6:565\n1282#2,6:571\n1282#2,6:623\n1282#2,6:670\n1282#2,6:676\n1282#2,6:682\n1282#2,6:688\n1282#2,6:694\n1282#2,6:863\n1282#2,6:907\n1282#2,6:913\n1282#2,6:937\n1282#2,6:943\n1282#2,6:949\n1282#2,6:955\n1282#2,6:961\n1282#2,6:967\n87#3:529\n85#3,8:530\n94#3:621\n87#3:733\n83#3,10:734\n94#3:774\n87#3,6:815\n94#3:851\n80#4,6:538\n87#4,3:553\n90#4,2:562\n80#4,6:587\n87#4,3:602\n90#4,2:611\n94#4:616\n94#4:620\n80#4,6:639\n87#4,3:654\n90#4,2:663\n94#4:668\n80#4,6:706\n87#4,3:721\n90#4,2:730\n80#4,6:744\n87#4,3:759\n90#4,2:768\n94#4:773\n94#4:777\n80#4,6:788\n87#4,3:803\n90#4,2:812\n80#4,6:821\n87#4,3:836\n90#4,2:845\n94#4:850\n94#4:854\n80#4,6:880\n87#4,3:895\n90#4,2:904\n94#4:921\n391#5,9:544\n400#5:564\n391#5,9:593\n400#5,3:613\n401#5,2:618\n391#5,9:645\n400#5,3:665\n391#5,9:712\n400#5:732\n391#5,9:750\n400#5,3:770\n401#5,2:775\n391#5,9:794\n400#5:814\n391#5,9:827\n400#5,3:847\n401#5,2:852\n391#5,9:886\n400#5:906\n401#5,2:919\n4360#6,6:556\n4360#6,6:605\n4360#6,6:657\n4360#6,6:724\n4360#6,6:762\n4360#6,6:806\n4360#6,6:839\n4360#6,6:898\n70#7:577\n67#7,9:578\n77#7:617\n70#7:629\n67#7,9:630\n77#7:669\n70#7:779\n68#7,8:780\n77#7:855\n1#8:622\n99#9,6:700\n106#9:778\n99#9:869\n95#9,10:870\n106#9:922\n1563#10:856\n1634#10,3:857\n85#11:860\n117#11,2:861\n168#12,13:923\n75#13:936\n*S KotlinDebug\n*F\n+ 1 SearchPanel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/components/SearchPanelKt\n*L\n98#1:517,6\n99#1:523,6\n102#1:565,6\n134#1:571,6\n190#1:623,6\n266#1:670,6\n319#1:676,6\n325#1:682,6\n351#1:688,6\n355#1:694,6\n206#1:863,6\n280#1:907,6\n295#1:913,6\n467#1:937,6\n468#1:943,6\n469#1:949,6\n488#1:955,6\n489#1:961,6\n490#1:967,6\n101#1:529\n101#1:530,8\n101#1:621\n366#1:733\n366#1:734,10\n366#1:774\n400#1:815,6\n400#1:851\n101#1:538,6\n101#1:553,3\n101#1:562,2\n162#1:587,6\n162#1:602,3\n162#1:611,2\n162#1:616\n101#1:620\n233#1:639,6\n233#1:654,3\n233#1:663,2\n233#1:668\n347#1:706,6\n347#1:721,3\n347#1:730,2\n366#1:744,6\n366#1:759,3\n366#1:768,2\n366#1:773\n347#1:777\n399#1:788,6\n399#1:803,3\n399#1:812,2\n400#1:821,6\n400#1:836,3\n400#1:845,2\n400#1:850\n399#1:854\n277#1:880,6\n277#1:895,3\n277#1:904,2\n277#1:921\n101#1:544,9\n101#1:564\n162#1:593,9\n162#1:613,3\n101#1:618,2\n233#1:645,9\n233#1:665,3\n347#1:712,9\n347#1:732\n366#1:750,9\n366#1:770,3\n347#1:775,2\n399#1:794,9\n399#1:814\n400#1:827,9\n400#1:847,3\n399#1:852,2\n277#1:886,9\n277#1:906\n277#1:919,2\n101#1:556,6\n162#1:605,6\n233#1:657,6\n347#1:724,6\n366#1:762,6\n399#1:806,6\n400#1:839,6\n277#1:898,6\n162#1:577\n162#1:578,9\n162#1:617\n233#1:629\n233#1:630,9\n233#1:669\n399#1:779\n399#1:780,8\n399#1:855\n347#1:700,6\n347#1:778\n277#1:869\n277#1:870,10\n277#1:922\n480#1:856\n480#1:857,3\n98#1:860\n98#1:861,2\n326#1:923,13\n372#1:936\n*E\n"})
public final class v0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function1<o2.b, Boolean> {
        final /* synthetic */ Function1<Boolean, Unit> a;
        final /* synthetic */ o1<Boolean> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Boolean, Unit> function1, o1<Boolean> o1Var) {
            this.a = function1;
            this.b = o1Var;
        }

        public final Boolean a(KeyEvent keyEvent) {
            boolean z;
            Intrinsics.checkNotNullParameter(keyEvent, "$v$c$androidx-compose-ui-input-key-KeyEvent$-keyEvent$0");
            if (o2.a.q(o2.d.a(keyEvent), o2.a.a.h()) && o2.c.e(o2.d.b(keyEvent), o2.c.a.a()) && v0.P(this.b)) {
                this.a.invoke(Boolean.FALSE);
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((o2.b) obj).f());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$1\n*L\n1#1,171:1\n*E\n"})
    public static final class b implements Function1 {
        public static final b a = new b();

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(kj0.a.a aVar) {
            return null;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$3\n*L\n1#1,177:1\n*E\n"})
    public static final class c implements Function1<Integer, Object> {
        final /* synthetic */ Function1 a;
        final /* synthetic */ List b;

        public c(Function1 function1, List list) {
            this.a = function1;
            this.b = list;
        }

        public final Object a(int i) {
            return this.a.invoke(this.b.get(i));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$4\n+ 2 SearchPanel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/components/SearchPanelKt\n*L\n1#1,180:1\n327#2,2:181\n*E\n"})
    public static final class d implements Function4<h0.h, Integer, Composer, Integer, Unit> {
        final /* synthetic */ List a;
        final /* synthetic */ boolean b;
        final /* synthetic */ Function1 c;

        public d(List list, boolean z, Function1 function1) {
            this.a = list;
            this.b = z;
            this.c = function1;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(h0.h hVar, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (composer.changed(hVar) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= composer.z(i) ? 32 : 16;
            }
            if (!composer.g((i3 & 147) != 146, i3 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            kj0.a.a aVar = (kj0.a.a) this.a.get(i);
            composer.v(1223522639);
            v0.V(aVar, this.b, this.c, composer, 0);
            composer.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
            a((h0.h) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    private static final void A(final List<String> list, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2, final androidx.compose.ui.focus.k kVar, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(-790764079);
        if ((i & 6) == 0) {
            i2 = (composerD.R(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.changed(kVar) ? 2048 : 1024;
        }
        if (composerD.g((i2 & 1171) != 1170, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-790764079, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.RecentQueries (SearchPanel.kt:261)");
            }
            Modifier.a aVar = Modifier.a;
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierN = o2.n(aVar, cVar.a());
            androidx.compose.foundation.layout.i.f fVarR = androidx.compose.foundation.layout.i.a.r(cVar.e());
            boolean zR = ((i2 & 112) == 32) | composerD.R(list) | ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: jk0.t0
                    public final Object invoke(Object obj) {
                        return v0.B(list, function1, kVar, function2, (LazyListScope) obj);
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            LazyDslKt.LazyColumn(modifierN, (LazyListState) null, (r2) null, false, fVarR, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO, composer2, 24582, 494);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: jk0.u0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.G(list, function1, function2, kVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(final List list, final Function1 function1, final androidx.compose.ui.focus.k kVar, final Function1 function2, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, w.a.r(), 3, (Object) null);
        LazyListScope.items$default(lazyListScope, list.size(), (Function1) null, (Function1) null, s1.v.c(-207022861, true, new Function4() { // from class: jk0.d0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return v0.C(list, function1, kVar, function2, (h0.h) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(List list, final Function1 function1, final androidx.compose.ui.focus.k kVar, final Function1 function2, h0.h hVar, final int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.z(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (composer.g((i3 & 145) != 144, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-207022861, i3, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.RecentQueries.<anonymous>.<anonymous>.<anonymous> (SearchPanel.kt:275)");
            }
            final String str = (String) list.get(i);
            androidx.compose.foundation.layout.i.f fVarH = androidx.compose.foundation.layout.i.a.h();
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarB = b3.b(fVarH, y1.e.a.l(), composer, 6);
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            Modifier modifierA = f3.a.a(aVar, 1.0f, true);
            int i4 = i3;
            g1.r0 r0VarW = g1.s0.a.w(0L, pk0.k.j(u7.a, composer, u7.b).getOptions().getMessageSearch().getHistoryText(), 0L, 0L, composer, g1.s0.r << 12, 13);
            boolean zChanged = composer.changed(function1) | composer.changed(str) | composer.changed(kVar);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function0() { // from class: jk0.k0
                    public final Object invoke() {
                        return v0.D(function1, str, kVar);
                    }
                };
                composer.I(objO);
            }
            z0.m((Function0) objO, modifierA, false, (x1) null, r0VarW, (g1.t0) null, (androidx.compose.foundation.t) null, (r2) null, (e0.m) null, s1.v.e(-1704924494, true, new Function3() { // from class: jk0.l0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return v0.E(str, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 492);
            boolean zChanged2 = composer.changed(function2) | ((i4 & 112) == 32);
            Object objO2 = composer.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new Function0() { // from class: jk0.m0
                    public final Object invoke() {
                        return v0.F(function2, i);
                    }
                };
                composer.I(objO2);
            }
            g7.c((Function0) objO2, (Modifier) null, false, (c7) null, (e0.m) null, (x1) null, w.a.t(), composer, 1572864, 62);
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
    public static final Unit D(Function1 function1, String str, androidx.compose.ui.focus.k kVar) {
        function1.invoke(str);
        androidx.compose.ui.focus.k.g(kVar, 0, 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(String str, e3 e3Var, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(e3Var, "$this$TextButton");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(e3Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1704924494, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.RecentQueries.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchPanel.kt:287)");
            }
            af.g(str, e3Var.a(Modifier.a, 1.0f, true), 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(r3.j.b.f()), 0L, 0, false, 0, 0, (Function1) null, u7.a.e(composer, u7.b).c(), composer, 0, 0, 130044);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(List list, Function1 function1, Function1 function2, androidx.compose.ui.focus.k kVar, int i, Composer composer, int i2) {
        A(list, function1, function2, kVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void H(final androidx.compose.foundation.layout.e0 e0Var, final String str, final List<String> list, final boolean z, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2, final List<? extends kj0.a.a> list2, final Function1<? super kj0.a.a, Unit> function3, final androidx.compose.ui.focus.k kVar, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composerD = composer.D(-1078794485);
        if ((i & 48) == 0) {
            i2 = (composerD.changed(str) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(list) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.w(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.R(function2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerD.R(list2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerD.R(function3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerD.changed(kVar) ? 67108864 : 33554432;
        }
        if (composerD.g((38347921 & i2) != 38347920, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1078794485, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchContent (SearchPanel.kt:231)");
            }
            Modifier modifierD = androidx.compose.foundation.h.d(g3.f(Modifier.a, 0.0f, 1, (Object) null), pk0.k.j(u7.a, composerD, u7.b).getOptions().getParticipantClientMenuBackground(), (x1) null, 2, (Object) null);
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.o(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            int i3 = i2;
            q3.b(composerA, d0VarI, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            if (StringsKt.isBlank(str)) {
                composerD.v(-1068611934);
                boolean zIsEmpty = list.isEmpty();
                if (zIsEmpty) {
                    composerD.v(796814402);
                    y(kj0.h.K0, kj0.h.I0, composerD, 0);
                    composerD.t();
                } else {
                    if (zIsEmpty) {
                        composerD.v(796812640);
                        composerD.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerD.v(796818326);
                    int i4 = i3 >> 9;
                    A(list, function1, function2, kVar, composerD, ((i3 >> 6) & 14) | (i4 & 112) | (i4 & 896) | ((i3 >> 15) & 7168));
                    composerD.t();
                }
                composerD.t();
            } else if (list2.isEmpty()) {
                composerD.v(796822811);
                y(kj0.h.J0, kj0.h.H0, composerD, 0);
                composerD.t();
            } else {
                composerD.v(796826335);
                b0(list2, z, function3, composerD, ((i3 >> 18) & 14) | ((i3 >> 6) & 112) | ((i3 >> 15) & 896));
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: jk0.p0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.I(e0Var, str, list, z, function1, function2, list2, function3, kVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit I(androidx.compose.foundation.layout.e0 e0Var, String str, List list, boolean z, Function1 function1, Function1 function2, List list2, Function1 function3, androidx.compose.ui.focus.k kVar, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        H(e0Var, str, list, z, function1, function2, list2, function3, kVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void J(final String str, final Function1<? super String, Unit> function1, final boolean z, final Function1<? super Boolean, Unit> function2, final he heVar, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(1592017796);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.changed(heVar) ? 16384 : 8192;
        }
        int i3 = i2;
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1592017796, i3, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchInputField (SearchPanel.kt:182)");
            }
            lb lbVar = lb.a;
            Modifier modifierA = i2.r.a(i2.r.c(Modifier.a, composerD, 6), 0L, composerD, 0, 1);
            Boolean boolValueOf = Boolean.valueOf(z);
            Function2 function2E = null;
            if (!z) {
                boolValueOf = null;
            }
            if (boolValueOf == null) {
                composerD.v(-1520680847);
            } else {
                composerD.v(-1520680846);
                function2E = s1.v.e(-571960138, true, new Function2() { // from class: jk0.q0
                    public final Object invoke(Object obj, Object obj2) {
                        return v0.K(function1, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54);
            }
            composerD.t();
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: jk0.r0
                    public final Object invoke(Object obj) {
                        return v0.M((String) obj);
                    }
                };
                composerD.I(objO);
            }
            w wVar = w.a;
            int i4 = i3 << 3;
            lbVar.e(str, function1, (Function1) objO, z, function2, modifierA, true, wVar.s(), wVar.v(), function2E, heVar, (e0.m) null, composerD, (i4 & 7168) | (i3 & 14) | 114819456 | (i3 & 112) | (57344 & i4), ((i3 >> 12) & 14) | 48 | (lb.f << 6), 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: jk0.s0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.N(str, function1, z, function2, heVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(final Function1 function1, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-571960138, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchInputField.<anonymous>.<anonymous> (SearchPanel.kt:205)");
            }
            boolean zChanged = composer.changed(function1);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function0() { // from class: jk0.b0
                    public final Object invoke() {
                        return v0.L(function1);
                    }
                };
                composer.I(objO);
            }
            g7.c((Function0) objO, (Modifier) null, false, (c7) null, (e0.m) null, (x1) null, w.a.u(), composer, 1572864, 62);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(Function1 function1) {
        function1.invoke(i2.k.a(StringCompanionObject.INSTANCE));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(String str, Function1 function1, boolean z, Function1 function2, he heVar, int i, Composer composer, int i2) {
        J(str, function1, z, function2, heVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void O(Modifier modifier, final boolean z, final List<String> list, final String str, final List<? extends kj0.a.a> list2, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2, final Function1<? super kj0.a.a, Unit> function3, boolean z2, final Function2<? super Composer, ? super Integer, Unit> function4, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z3;
        Composer composer2;
        final boolean z4;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(list, "recentQueries");
        Intrinsics.checkNotNullParameter(str, "searchQuery");
        Intrinsics.checkNotNullParameter(list2, "searchResults");
        Intrinsics.checkNotNullParameter(function1, "onQueryChanged");
        Intrinsics.checkNotNullParameter(function2, "onRemoveRecentQuery");
        Intrinsics.checkNotNullParameter(function3, "onSelectSearchResult");
        Intrinsics.checkNotNullParameter(function4, "inactiveSearchContent");
        Composer composerD = composer.D(-1838024814);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.w(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(list) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(list2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerD.R(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerD.R(function2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerD.R(function3) ? 8388608 : 4194304;
        }
        int i5 = i2 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
        if (i5 != 0) {
            i3 |= 100663296;
            z3 = z2;
        } else {
            z3 = z2;
            if ((i & 100663296) == 0) {
                i3 |= composerD.w(z3) ? 67108864 : 33554432;
            }
        }
        if ((i & 805306368) == 0) {
            i3 |= composerD.R(function4) ? 536870912 : 268435456;
        }
        if (composerD.g((i3 & 306783379) != 306783378, i3 & 1)) {
            Modifier modifier4 = i4 != 0 ? Modifier.a : modifier2;
            boolean z5 = i5 != 0 ? false : z3;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1838024814, i3, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchPanel (SearchPanel.kt:88)");
            }
            u7 u7Var = u7.a;
            int i6 = u7.b;
            long inputBackground = pk0.k.j(u7Var, composerD, i6).getOptions().getMessageSearch().getInputBackground();
            long jP = androidx.compose.ui.graphics.i0.p(pk0.k.j(u7Var, composerD, i6).getOptions().getMessageSearch().getInputBar(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            long jP2 = androidx.compose.ui.graphics.i0.p(pk0.k.j(u7Var, composerD, i6).getOptions().getMessageSearch().getInputPlaceholder(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                o1 o1VarI = androidx.compose.runtime.d0.i(Boolean.valueOf(z5), (l3) null, 2, (Object) null);
                composerD.I(o1VarI);
                objO = o1VarI;
            }
            final o1 o1Var = (o1) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new androidx.compose.ui.focus.k();
                composerD.I(objO2);
            }
            final androidx.compose.ui.focus.k kVar = (androidx.compose.ui.focus.k) objO2;
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            pk0.a.c cVar = pk0.a.c.a;
            androidx.compose.foundation.layout.i.f fVarR = iVar.r(cVar.a());
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(fVarR, aVar2.k(), composerD, 6);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier4);
            w2.g.a aVar3 = w2.g.y0;
            Modifier modifier5 = modifier4;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: jk0.x
                    public final Object invoke(Object obj) {
                        return v0.R(o1Var, ((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO3);
            }
            final Function1 function5 = (Function1) objO3;
            lb lbVar = lb.a;
            int i7 = lb.f;
            int i8 = i3;
            gb gbVarJ = lbVar.j(inputBackground, 0L, (he) null, composerD, i7 << 9, 6);
            final he heVarQ = lbVar.q(jP, jP, 0L, jP, (a1.o2) null, jP, jP, 0L, jP, jP, 0L, jP2, jP2, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, i7 << 9, 8381588);
            s1.b bVarE = s1.v.e(95034300, true, new Function2() { // from class: jk0.i0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.S(str, function1, function5, heVarQ, o1Var, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54);
            boolean zP = P(o1Var);
            Modifier.a aVar4 = Modifier.a;
            Modifier modifierP = o2.p(g3.h(aVar4, 0.0f, 1, (Object) null), !P(o1Var) ? cVar.a() : pk0.a.a.a(), 0.0f, 2, (Object) null);
            Object objO4 = composerD.O();
            if (objO4 == aVar.a()) {
                objO4 = new a(function5, o1Var);
                composerD.I(objO4);
            }
            tb.h(bVarE, zP, function5, androidx.compose.ui.input.key.a.b(modifierP, (Function1) objO4), lbVar.m(composerD, i7), gbVarJ, lbVar.o(), lbVar.n(), lbVar.p(composerD, i7), s1.v.e(1123130261, true, new Function3() { // from class: jk0.n0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return v0.T(str, list, z, function1, function2, list2, function3, kVar, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 805306758, 0);
            composer2 = composerD;
            if (P(o1Var)) {
                composer2.v(991178278);
            } else {
                composer2.v(998927131);
                Modifier modifierP2 = o2.p(androidx.compose.foundation.h.d(g3.f(aVar4, 0.0f, 1, (Object) null), pk0.k.j(u7Var, composer2, i6).getOptions().getParticipantClientMenuBackground(), (x1) null, 2, (Object) null), cVar.a(), 0.0f, 2, (Object) null);
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
                int iHashCode2 = Long.hashCode(k1.g.b(composer2, 0));
                k1.c0 c0VarI2 = composer2.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composer2, modifierP2);
                Function0 function0A2 = aVar3.a();
                if (composer2.E() == null) {
                    k1.g.d();
                }
                composer2.n();
                if (composer2.C()) {
                    composer2.V(function0A2);
                } else {
                    composer2.j();
                }
                Composer composerA2 = q3.a(composer2);
                q3.b(composerA2, d0VarI, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                function4.invoke(composer2, Integer.valueOf((i8 >> 27) & 14));
                composer2.l();
            }
            composer2.t();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z4 = z5;
            modifier3 = modifier5;
        } else {
            composer2 = composerD;
            composer2.r();
            z4 = z3;
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: jk0.o0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.U(modifier3, z, list, str, list2, function1, function2, function3, z4, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void Q(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(o1 o1Var, boolean z) {
        Q(o1Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(String str, Function1 function1, Function1 function2, he heVar, o1 o1Var, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(95034300, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchPanel.<anonymous>.<anonymous> (SearchPanel.kt:118)");
            }
            J(str, function1, P(o1Var), function2, heVar, composer, 3072);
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
    public static final Unit T(String str, List list, boolean z, Function1 function1, Function1 function2, List list2, Function1 function3, androidx.compose.ui.focus.k kVar, androidx.compose.foundation.layout.e0 e0Var, Composer composer, int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(e0Var, "$this$SearchBar");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(e0Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1123130261, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchPanel.<anonymous>.<anonymous> (SearchPanel.kt:147)");
            }
            H(e0Var, str, list, z, function1, function2, list2, function3, kVar, composer, (i2 & 14) | 100663296);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(Modifier modifier, boolean z, List list, String str, List list2, Function1 function1, Function1 function2, Function1 function3, boolean z2, Function2 function4, int i, int i2, Composer composer, int i3) {
        O(modifier, z, list, str, list2, function1, function2, function3, z2, function4, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void V(final kj0.a.a aVar, boolean z, final Function1<? super kj0.a.a, Unit> function1, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final boolean z2 = z;
        Composer composerD = composer.D(-1112752999);
        if ((i & 6) == 0) {
            i2 = (composerD.R(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.w(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1112752999, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchResultItem (SearchPanel.kt:336)");
            }
            String strL = oj0.c.a.l(aVar.getTimestamp());
            final String strI = i2.g.i(aVar);
            if (strI == null) {
                composerD.v(-1466661866);
                composerD.t();
            } else {
                composerD.v(-1466661865);
                final String strB = b3.h.b(kj0.h.C0, new Object[]{i2.g.d(aVar), strL, strI}, composerD, 0);
                Modifier.a aVar2 = Modifier.a;
                Modifier modifierH = g3.h(aVar2, 0.0f, 1, (Object) null);
                boolean zChanged = composerD.changed(strB);
                Object objO = composerD.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: jk0.e0
                        public final Object invoke(Object obj) {
                            return v0.W(strB, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF = d3.u.f(modifierH, false, (Function1) objO, 1, (Object) null);
                boolean zR = ((i2 & 896) == 256) | composerD.R(aVar);
                Object objO2 = composerD.O();
                if (zR || objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: jk0.f0
                        public final Object invoke() {
                            return v0.X(function1, aVar);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierJ = androidx.compose.foundation.z.j(modifierF, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO2, 15, (Object) null);
                androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                pk0.a.c cVar = pk0.a.c.a;
                androidx.compose.foundation.layout.i.f fVarR = iVar.r(cVar.f());
                y1.e.a aVar3 = y1.e.a;
                u2.d0 d0VarB = b3.b(fVarR, aVar3.a(), composerD, 54);
                int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierJ);
                w2.g.a aVar4 = w2.g.y0;
                Function0 function0A = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                Composer composerA = q3.a(composerD);
                q3.b(composerA, d0VarB, aVar4.e());
                q3.b(composerA, c0VarI, aVar4.g());
                Function2 function2B = aVar4.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar4.f());
                f3 f3Var = f3.a;
                String strD = i2.g.d(aVar);
                ParticipantRoleType roleType = aVar.getSender().getRoleType();
                u7 u7Var = u7.a;
                int i3 = u7.b;
                q1.D(strD, roleType, false, 0.0f, null, pk0.k.j(u7Var, composerD, i3).getOptions().getMessageSearch().getAvatarIconForeground(), pk0.k.j(u7Var, composerD, i3).getOptions().getMessageSearch().getAvatarIconBackground(), z2, composerD, (i2 << 18) & 29360128, 28);
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(iVar.r(cVar.e()), aVar3.k(), composerD, 6);
                int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar2);
                Function0 function0A2 = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                Composer composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA, aVar4.e());
                q3.b(composerA2, c0VarI2, aVar4.g());
                Function2 function2B2 = aVar4.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar4.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                k1.b0.c(af.i().d(z2.c(u7Var.e(composerD, i3).c(), pk0.k.j(u7Var, composerD, i3).getOptions().getMessageSearch().getResultText(), 0L, (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null)), s1.v.e(-176289679, true, new Function2() { // from class: jk0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return v0.Y(strI, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, h2.i | 48);
                p003zj0.o0.n(i2.g.d(aVar), aVar.getTimestamp(), false, false, pk0.k.j(u7Var, composerD, i3).getOptions().getMessageSearch().getResultTimestamp(), composerD, 0, 12);
                composerD = composerD;
                composerD.l();
                composerD.l();
                Unit unit = Unit.INSTANCE;
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            z2 = z2;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: jk0.h0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.a0(aVar, z2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        d3.d0.m0(f0Var, d3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(Function1 function1, kj0.a.a aVar) {
        function1.invoke(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(final String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-176289679, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchResultItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchPanel.kt:371)");
            }
            ((kj0.l) composer.p(g2.c())).d(str, s1.v.e(-1344916497, true, new Function2() { // from class: jk0.j0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.Z(str, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit Z(String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1344916497, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchResultItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchPanel.kt:375)");
            }
            fh0.p.e(null, str, null, fh0.p.n(pk0.k.j(u7.a, composer, u7.b).getOptions().getMessageSearch().getUrlText(), 0L, composer, 0, 2), null, null, composer, 0, 53);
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
    public static final Unit a0(kj0.a.a aVar, boolean z, Function1 function1, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        V(aVar, z, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void b0(final List<? extends kj0.a.a> list, final boolean z, final Function1<? super kj0.a.a, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(588441903);
        if ((i & 6) == 0) {
            i2 = (composerD.R(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.w(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? 256 : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(588441903, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchResults (SearchPanel.kt:312)");
            }
            final String strA = b3.h.a(kj0.h.m1, composerD, 0);
            Modifier.a aVar = Modifier.a;
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierN = o2.n(aVar, cVar.a());
            boolean zChanged = composerD.changed(strA);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: jk0.y
                    public final Object invoke(Object obj) {
                        return v0.c0(strA, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = d3.u.f(modifierN, false, (Function1) objO, 1, (Object) null);
            androidx.compose.foundation.layout.i.f fVarR = androidx.compose.foundation.layout.i.a.r(cVar.b());
            boolean zR = composerD.R(list) | ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objO2 = composerD.O();
            if (zR || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: jk0.z
                    public final Object invoke(Object obj) {
                        return v0.d0(list, z, function1, (LazyListScope) obj);
                    }
                };
                composerD.I(objO2);
            }
            LazyDslKt.LazyColumn(modifierF, (LazyListState) null, (r2) null, false, fVarR, (y1.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objO2, composerD, 24576, 494);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: jk0.a0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.e0(list, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.B0(f0Var, true);
        d3.d0.j0(f0Var, d3.g.b.a());
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(List list, boolean z, Function1 function1, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        lazyListScope.items(list.size(), (Function1) null, new c(b.a, list), s1.v.c(802480018, true, new d(list, z, function1)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(List list, boolean z, Function1 function1, int i, Composer composer, int i2) {
        b0(list, z, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void y(final int i, final int i2, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerD = composer.D(-1319210968);
        if ((i3 & 6) == 0) {
            i4 = (composerD.z(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerD.z(i2) ? 32 : 16;
        }
        int i5 = i4;
        if (composerD.g((i5 & 19) != 18, i5 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1319210968, i5, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.NoResultsPlaceholder (SearchPanel.kt:397)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierF = g3.f(aVar, 0.0f, 1, (Object) null);
            y1.e.a aVar2 = y1.e.a;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.e(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierO = o2.o(modifierH, cVar.d(), cVar.b());
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.r(cVar.f()), aVar2.g(), composerD, 54);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierO);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            u7 u7Var = u7.a;
            int i6 = u7.b;
            k7.d(pk0.k.k(u7Var, composerD, i6).y(composerD, 0), (String) null, (Modifier) null, C0108v.b(pk0.k.j(u7Var, composerD, i6).getOptions().getMessageSearch().getEmptyIcon(), pk0.k.k(u7Var, composerD, i6).y(composerD, 0)), composerD, 48, 4);
            String strA = b3.h.a(i, composerD, i5 & 14);
            z2 z2VarA = u7Var.e(composerD, i6).A();
            long emptyHeader = pk0.k.j(u7Var, composerD, i6).getOptions().getMessageSearch().getEmptyHeader();
            r3.j.a aVar4 = r3.j.b;
            composer2 = composerD;
            af.g(strA, (Modifier) null, emptyHeader, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, z2VarA, composer2, 0, 0, 130042);
            af.g(b3.h.a(i2, composer2, (i5 >> 3) & 14), (Modifier) null, pk0.k.j(u7Var, composer2, i6).getOptions().getMessageSearch().getEmptyText(), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, u7Var.e(composer2, i6).e(), composer2, 0, 0, 130042);
            composer2.l();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: jk0.c0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.z(i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(int i, int i2, int i3, Composer composer, int i4) {
        y(i, i2, composer, k2.a(i3 | 1));
        return Unit.INSTANCE;
    }
}
