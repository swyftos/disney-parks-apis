package tj0;

import android.view.KeyEvent;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import b1.o2;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import d0.w0;
import i1.h7;
import i1.jg;
import i1.l7;
import i1.lb;
import i1.nf;
import i1.p7;
import i1.qb;
import i1.y0;
import i1.yb;
import i1.z7;
import java.util.List;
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
import l2.C0120v;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.x2;
import n1.z4;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;
import p004xi0.q1;
import p004xi0.w2;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u001a\u0099\u0001\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001aO\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0015\u001a\u00020\u00022\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0083\u0001\u0010\u001e\u001a\u00020\u000b*\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aM\u0010!\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b!\u0010\"\u001a9\u0010%\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b%\u0010&\u001a3\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010,\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0003¢\u0006\u0004\b,\u0010-¨\u0006.²\u0006\u000e\u0010\u0015\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "useHumanAgentAvatar", "", "", "recentQueries", "searchQuery", "Lui0/a$a;", "searchResults", "Lkotlin/Function1;", "", "onQueryChanged", "", "onRemoveRecentQuery", "onSelectSearchResult", "isActiveByDefault", "Lkotlin/Function0;", "inactiveSearchContent", "O", "(Landroidx/compose/ui/e;ZLjava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;Ln1/m;II)V", "isSearchActive", "onActiveChange", "Li1/nf;", "inputFieldColors", "J", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Li1/nf;Ln1/m;I)V", "Landroidx/compose/foundation/layout/f0;", "Landroidx/compose/ui/focus/k;", "focusRequester", "H", "(Landroidx/compose/foundation/layout/f0;Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/k;Ln1/m;I)V", "removeRecentQuery", "A", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/k;Ln1/m;I)V", "results", "selectSearchResult", "b0", "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;Ln1/m;I)V", "entry", "V", "(Lui0/a$a;ZLkotlin/jvm/functions/Function1;Ln1/m;I)V", MessageBundle.TITLE_ENTRY, "subTitle", "y", "(IILn1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchPanel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/components/SearchPanelKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 13 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,516:1\n1282#2,6:517\n1282#2,6:523\n1282#2,6:565\n1282#2,6:571\n1282#2,6:623\n1282#2,6:670\n1282#2,6:676\n1282#2,6:682\n1282#2,6:688\n1282#2,6:694\n1282#2,6:863\n1282#2,6:907\n1282#2,6:913\n1282#2,6:937\n1282#2,6:943\n1282#2,6:949\n1282#2,6:955\n1282#2,6:961\n1282#2,6:967\n87#3:529\n85#3,8:530\n94#3:621\n87#3:733\n83#3,10:734\n94#3:774\n87#3,6:815\n94#3:851\n80#4,6:538\n87#4,3:553\n90#4,2:562\n80#4,6:587\n87#4,3:602\n90#4,2:611\n94#4:616\n94#4:620\n80#4,6:639\n87#4,3:654\n90#4,2:663\n94#4:668\n80#4,6:706\n87#4,3:721\n90#4,2:730\n80#4,6:744\n87#4,3:759\n90#4,2:768\n94#4:773\n94#4:777\n80#4,6:788\n87#4,3:803\n90#4,2:812\n80#4,6:821\n87#4,3:836\n90#4,2:845\n94#4:850\n94#4:854\n80#4,6:880\n87#4,3:895\n90#4,2:904\n94#4:921\n391#5,9:544\n400#5:564\n391#5,9:593\n400#5,3:613\n401#5,2:618\n391#5,9:645\n400#5,3:665\n391#5,9:712\n400#5:732\n391#5,9:750\n400#5,3:770\n401#5,2:775\n391#5,9:794\n400#5:814\n391#5,9:827\n400#5,3:847\n401#5,2:852\n391#5,9:886\n400#5:906\n401#5,2:919\n4360#6,6:556\n4360#6,6:605\n4360#6,6:657\n4360#6,6:724\n4360#6,6:762\n4360#6,6:806\n4360#6,6:839\n4360#6,6:898\n70#7:577\n67#7,9:578\n77#7:617\n70#7:629\n67#7,9:630\n77#7:669\n70#7:779\n68#7,8:780\n77#7:855\n1#8:622\n99#9,6:700\n106#9:778\n99#9:869\n95#9,10:870\n106#9:922\n1563#10:856\n1634#10,3:857\n85#11:860\n117#11,2:861\n168#12,13:923\n75#13:936\n*S KotlinDebug\n*F\n+ 1 SearchPanel.kt\ncom/salesforce/android/smi/ui/internal/screens/options/components/SearchPanelKt\n*L\n98#1:517,6\n99#1:523,6\n102#1:565,6\n134#1:571,6\n190#1:623,6\n266#1:670,6\n319#1:676,6\n325#1:682,6\n351#1:688,6\n355#1:694,6\n206#1:863,6\n280#1:907,6\n295#1:913,6\n467#1:937,6\n468#1:943,6\n469#1:949,6\n488#1:955,6\n489#1:961,6\n490#1:967,6\n101#1:529\n101#1:530,8\n101#1:621\n366#1:733\n366#1:734,10\n366#1:774\n400#1:815,6\n400#1:851\n101#1:538,6\n101#1:553,3\n101#1:562,2\n162#1:587,6\n162#1:602,3\n162#1:611,2\n162#1:616\n101#1:620\n233#1:639,6\n233#1:654,3\n233#1:663,2\n233#1:668\n347#1:706,6\n347#1:721,3\n347#1:730,2\n366#1:744,6\n366#1:759,3\n366#1:768,2\n366#1:773\n347#1:777\n399#1:788,6\n399#1:803,3\n399#1:812,2\n400#1:821,6\n400#1:836,3\n400#1:845,2\n400#1:850\n399#1:854\n277#1:880,6\n277#1:895,3\n277#1:904,2\n277#1:921\n101#1:544,9\n101#1:564\n162#1:593,9\n162#1:613,3\n101#1:618,2\n233#1:645,9\n233#1:665,3\n347#1:712,9\n347#1:732\n366#1:750,9\n366#1:770,3\n347#1:775,2\n399#1:794,9\n399#1:814\n400#1:827,9\n400#1:847,3\n399#1:852,2\n277#1:886,9\n277#1:906\n277#1:919,2\n101#1:556,6\n162#1:605,6\n233#1:657,6\n347#1:724,6\n366#1:762,6\n399#1:806,6\n400#1:839,6\n277#1:898,6\n162#1:577\n162#1:578,9\n162#1:617\n233#1:629\n233#1:630,9\n233#1:669\n399#1:779\n399#1:780,8\n399#1:855\n347#1:700,6\n347#1:778\n277#1:869\n277#1:870,10\n277#1:922\n480#1:856\n480#1:857,3\n98#1:860\n98#1:861,2\n326#1:923,13\n372#1:936\n*E\n"})
public final class v0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function1<r2.b, Boolean> {
        final /* synthetic */ Function1<Boolean, Unit> a;
        final /* synthetic */ b2<Boolean> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Boolean, Unit> function1, b2<Boolean> b2Var) {
            this.a = function1;
            this.b = b2Var;
        }

        public final Boolean a(KeyEvent keyEvent) {
            boolean z;
            Intrinsics.checkNotNullParameter(keyEvent, "$v$c$androidx-compose-ui-input-key-KeyEvent$-keyEvent$0");
            if (r2.a.s(r2.d.a(keyEvent), r2.a.a.h()) && r2.c.e(r2.d.b(keyEvent), r2.c.a.a()) && v0.P(this.b)) {
                this.a.invoke(Boolean.FALSE);
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((r2.b) obj).f());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$1\n*L\n1#1,171:1\n*E\n"})
    public static final class b implements Function1 {
        public static final b a = new b();

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(ui0.a.C0085a c0085a) {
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
    public static final class d implements Function4<i0.h, Integer, n1.m, Integer, Unit> {
        final /* synthetic */ List a;
        final /* synthetic */ boolean b;
        final /* synthetic */ Function1 c;

        public d(List list, boolean z, Function1 function1) {
            this.a = list;
            this.b = z;
            this.c = function1;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = (mVar.changed(hVar) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= mVar.w(i) ? 32 : 16;
            }
            if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                mVar.n();
                return;
            }
            if (n1.w.P()) {
                n1.w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            ui0.a.C0085a c0085a = (ui0.a.C0085a) this.a.get(i);
            mVar.s(1223522639);
            v0.V(c0085a, this.b, this.c, mVar, 0);
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
            a((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    private static final void A(final List<String> list, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2, final androidx.compose.ui.focus.k kVar, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-790764079);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(kVar) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-790764079, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.RecentQueries (SearchPanel.kt:261)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.ui.e eVarN = p2.n(aVar, cVar.a());
            androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(cVar.e());
            boolean zP = ((i2 & 112) == 32) | mVarA.P(list) | ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: tj0.t0
                    public final Object invoke(Object obj) {
                        return v0.B(list, function1, kVar, function2, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            LazyDslKt.LazyColumn(eVarN, (LazyListState) null, (s2) null, false, fVarR, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVar2, 24582, 494);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: tj0.u0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.G(list, function1, function2, kVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(final List list, final Function1 function1, final androidx.compose.ui.focus.k kVar, final Function1 function2, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, w.a.r(), 3, (Object) null);
        LazyListScope.items$default(lazyListScope, list.size(), (Function1) null, (Function1) null, v1.v.c(-207022861, true, new Function4() { // from class: tj0.d0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return v0.C(list, function1, kVar, function2, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(List list, final Function1 function1, final androidx.compose.ui.focus.k kVar, final Function1 function2, i0.h hVar, final int i, n1.m mVar, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (mVar.w(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (mVar.e((i3 & 145) != 144, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-207022861, i3, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.RecentQueries.<anonymous>.<anonymous>.<anonymous> (SearchPanel.kt:275)");
            }
            final String str = (String) list.get(i);
            androidx.compose.foundation.layout.j.f fVarH = androidx.compose.foundation.layout.j.a.h();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarB = c3.b(fVarH, b2.e.a.l(), mVar, 6);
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
            z4.b(mVarA, d0VarB, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.ui.e eVarA = g3.a.a(aVar, 1.0f, true);
            int i4 = i3;
            i1.q0 q0VarW = i1.r0.a.w(0L, zj0.k.j(z7.a, mVar, z7.b).getOptions().getMessageSearch().getHistoryText(), 0L, 0L, mVar, i1.r0.r << 12, 13);
            boolean zChanged = mVar.changed(function1) | mVar.changed(str) | mVar.changed(kVar);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: tj0.k0
                    public final Object invoke() {
                        return v0.D(function1, str, kVar);
                    }
                };
                mVar.G(objN);
            }
            y0.m((Function0) objN, eVarA, false, (x1) null, q0VarW, (i1.s0) null, (androidx.compose.foundation.t) null, (s2) null, (f0.m) null, v1.v.e(-1704924494, true, new Function3() { // from class: tj0.l0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return v0.E(str, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 805306368, 492);
            boolean zChanged2 = mVar.changed(function2) | ((i4 & 112) == 32);
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: tj0.m0
                    public final Object invoke() {
                        return v0.F(function2, i);
                    }
                };
                mVar.G(objN2);
            }
            l7.c((Function0) objN2, (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (x1) null, w.a.t(), mVar, 1572864, 62);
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
    public static final Unit D(Function1 function1, String str, androidx.compose.ui.focus.k kVar) {
        function1.invoke(str);
        androidx.compose.ui.focus.k.g(kVar, 0, 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(String str, f3 f3Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(f3Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1704924494, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.RecentQueries.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchPanel.kt:287)");
            }
            jg.j(str, f3Var.a(androidx.compose.ui.e.a, 1.0f, true), 0L, (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.f()), 0L, 0, false, 0, 0, (Function1) null, z7.a.e(mVar, z7.b).e(), mVar, 0, 0, 130044);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(List list, Function1 function1, Function1 function2, androidx.compose.ui.focus.k kVar, int i, n1.m mVar, int i2) {
        A(list, function1, function2, kVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void H(final androidx.compose.foundation.layout.f0 f0Var, final String str, final List<String> list, final boolean z, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2, final List<? extends ui0.a.C0085a> list2, final Function1<? super ui0.a.C0085a, Unit> function3, final androidx.compose.ui.focus.k kVar, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(-1078794485);
        if ((i & 48) == 0) {
            i2 = (mVarA.changed(str) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.t(z) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(list2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= mVarA.P(function3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= mVarA.changed(kVar) ? 67108864 : 33554432;
        }
        if (mVarA.e((38347921 & i2) != 38347920, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1078794485, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchContent (SearchPanel.kt:231)");
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), zj0.k.j(z7.a, mVarA, z7.b).getOptions().getParticipantClientMenuBackground(), (x1) null, 2, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            int i3 = i2;
            z4.b(mVarA2, d0VarI, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            if (StringsKt.isBlank(str)) {
                mVarA.s(-1068611934);
                boolean zIsEmpty = list.isEmpty();
                if (zIsEmpty) {
                    mVarA.s(796814402);
                    y(ui0.h.K0, ui0.h.I0, mVarA, 0);
                    mVarA.q();
                } else {
                    if (zIsEmpty) {
                        mVarA.s(796812640);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(796818326);
                    int i4 = i3 >> 9;
                    A(list, function1, function2, kVar, mVarA, ((i3 >> 6) & 14) | (i4 & 112) | (i4 & 896) | ((i3 >> 15) & 7168));
                    mVarA.q();
                }
                mVarA.q();
            } else if (list2.isEmpty()) {
                mVarA.s(796822811);
                y(ui0.h.J0, ui0.h.H0, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(796826335);
                b0(list2, z, function3, mVarA, ((i3 >> 18) & 14) | ((i3 >> 6) & 112) | ((i3 >> 15) & 896));
                mVarA.q();
            }
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: tj0.p0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.I(f0Var, str, list, z, function1, function2, list2, function3, kVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit I(androidx.compose.foundation.layout.f0 f0Var, String str, List list, boolean z, Function1 function1, Function1 function2, List list2, Function1 function3, androidx.compose.ui.focus.k kVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        H(f0Var, str, list, z, function1, function2, list2, function3, kVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void J(final String str, final Function1<? super String, Unit> function1, final boolean z, final Function1<? super Boolean, Unit> function2, final nf nfVar, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(1592017796);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function2) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.changed(nfVar) ? 16384 : 8192;
        }
        int i3 = i2;
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1592017796, i3, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchInputField (SearchPanel.kt:182)");
            }
            qb qbVar = qb.a;
            androidx.compose.ui.e eVarA = l2.r.a(l2.r.c(androidx.compose.ui.e.a, mVarA, 6), 0L, mVarA, 0, 1);
            Boolean boolValueOf = Boolean.valueOf(z);
            Function2 function2E = null;
            if (!z) {
                boolValueOf = null;
            }
            if (boolValueOf == null) {
                mVarA.s(-1520680847);
            } else {
                mVarA.s(-1520680846);
                function2E = v1.v.e(-571960138, true, new Function2() { // from class: tj0.q0
                    public final Object invoke(Object obj, Object obj2) {
                        return v0.K(function1, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
            }
            mVarA.q();
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: tj0.r0
                    public final Object invoke(Object obj) {
                        return v0.M((String) obj);
                    }
                };
                mVarA.G(objN);
            }
            w wVar = w.a;
            int i4 = i3 << 3;
            qbVar.e(str, function1, (Function1) objN, z, function2, eVarA, true, wVar.s(), wVar.v(), function2E, nfVar, (f0.m) null, mVarA, (i4 & 7168) | (i3 & 14) | 114819456 | (i3 & 112) | (57344 & i4), ((i3 >> 12) & 14) | 48 | (qb.f << 6), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: tj0.s0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.N(str, function1, z, function2, nfVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(final Function1 function1, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-571960138, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchInputField.<anonymous>.<anonymous> (SearchPanel.kt:205)");
            }
            boolean zChanged = mVar.changed(function1);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: tj0.b0
                    public final Object invoke() {
                        return v0.L(function1);
                    }
                };
                mVar.G(objN);
            }
            l7.c((Function0) objN, (androidx.compose.ui.e) null, false, (h7) null, (f0.m) null, (x1) null, w.a.u(), mVar, 1572864, 62);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(Function1 function1) {
        function1.invoke(l2.k.a(StringCompanionObject.INSTANCE));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(String str, Function1 function1, boolean z, Function1 function2, nf nfVar, int i, n1.m mVar, int i2) {
        J(str, function1, z, function2, nfVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void O(@Nullable androidx.compose.ui.e eVar, final boolean z, @NotNull final List<String> list, @NotNull final String str, @NotNull final List<? extends ui0.a.C0085a> list2, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function1<? super Integer, Unit> function2, @NotNull final Function1<? super ui0.a.C0085a, Unit> function3, boolean z2, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function4, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        boolean z3;
        n1.m mVar2;
        final boolean z4;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(list, "recentQueries");
        Intrinsics.checkNotNullParameter(str, "searchQuery");
        Intrinsics.checkNotNullParameter(list2, "searchResults");
        Intrinsics.checkNotNullParameter(function1, "onQueryChanged");
        Intrinsics.checkNotNullParameter(function2, "onRemoveRecentQuery");
        Intrinsics.checkNotNullParameter(function3, "onSelectSearchResult");
        Intrinsics.checkNotNullParameter(function4, "inactiveSearchContent");
        n1.m mVarA = mVar.A(-1838024814);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.changed(str) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(list2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= mVarA.P(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= mVarA.P(function2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= mVarA.P(function3) ? 8388608 : 4194304;
        }
        int i5 = i2 & 256;
        if (i5 != 0) {
            i3 |= 100663296;
            z3 = z2;
        } else {
            z3 = z2;
            if ((i & 100663296) == 0) {
                i3 |= mVarA.t(z3) ? 67108864 : 33554432;
            }
        }
        if ((i & 805306368) == 0) {
            i3 |= mVarA.P(function4) ? 536870912 : 268435456;
        }
        if (mVarA.e((i3 & 306783379) != 306783378, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            boolean z5 = i5 != 0 ? false : z3;
            if (n1.w.P()) {
                n1.w.Y(-1838024814, i3, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchPanel (SearchPanel.kt:88)");
            }
            z7 z7Var = z7.a;
            int i6 = z7.b;
            long inputBackground = zj0.k.j(z7Var, mVarA, i6).getOptions().getMessageSearch().getInputBackground();
            long jQ = androidx.compose.ui.graphics.i0.q(zj0.k.j(z7Var, mVarA, i6).getOptions().getMessageSearch().getInputBar(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            long jQ2 = androidx.compose.ui.graphics.i0.q(zj0.k.j(z7Var, mVarA, i6).getOptions().getMessageSearch().getInputPlaceholder(), 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                b2 b2VarI = j4.i(Boolean.valueOf(z5), (i4) null, 2, (Object) null);
                mVarA.G(b2VarI);
                objN = b2VarI;
            }
            final b2 b2Var = (b2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new androidx.compose.ui.focus.k();
                mVarA.G(objN2);
            }
            final androidx.compose.ui.focus.k kVar = (androidx.compose.ui.focus.k) objN2;
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.foundation.layout.j.f fVarR = jVar.r(cVar.a());
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(fVarR, aVar2.k(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar4);
            z2.g.a aVar3 = z2.g.k0;
            androidx.compose.ui.e eVar5 = eVar4;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: tj0.x
                    public final Object invoke(Object obj) {
                        return v0.R(b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN3);
            }
            final Function1 function5 = (Function1) objN3;
            qb qbVar = qb.a;
            int i7 = qb.f;
            int i8 = i3;
            lb lbVarJ = qbVar.j(inputBackground, 0L, (nf) null, mVarA, i7 << 9, 6);
            final nf nfVarQ = qbVar.q(jQ, jQ, 0L, jQ, (o2) null, jQ, jQ, 0L, jQ, jQ, 0L, jQ2, jQ2, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 0, 0, i7 << 9, 8381588);
            v1.b bVarE = v1.v.e(95034300, true, new Function2() { // from class: tj0.i0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.S(str, function1, function5, nfVarQ, b2Var, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            boolean zP = P(b2Var);
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarP = p2.p(androidx.compose.foundation.layout.i3.h(aVar4, 0.0f, 1, (Object) null), !P(b2Var) ? cVar.a() : zj0.a.a.a(), 0.0f, 2, (Object) null);
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new a(function5, b2Var);
                mVarA.G(objN4);
            }
            yb.h(bVarE, zP, function5, androidx.compose.ui.input.key.a.b(eVarP, (Function1) objN4), qbVar.m(mVarA, i7), lbVarJ, qbVar.o(), qbVar.n(), qbVar.p(mVarA, i7), v1.v.e(1123130261, true, new Function3() { // from class: tj0.n0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return v0.T(str, list, z, function1, function2, list2, function3, kVar, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 805306758, 0);
            mVar2 = mVarA;
            if (P(b2Var)) {
                mVar2.s(991178278);
            } else {
                mVar2.s(998927131);
                androidx.compose.ui.e eVarP2 = p2.p(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(aVar4, 0.0f, 1, (Object) null), zj0.k.j(z7Var, mVar2, i6).getOptions().getParticipantClientMenuBackground(), (x1) null, 2, (Object) null), cVar.a(), 0.0f, 2, (Object) null);
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
                int iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
                n1.i0 i0VarF2 = mVar2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar2, eVarP2);
                Function0 function0A2 = aVar3.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A2);
                } else {
                    mVar2.g();
                }
                n1.m mVarA3 = z4.a(mVar2);
                z4.b(mVarA3, d0VarI, aVar3.e());
                z4.b(mVarA3, i0VarF2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                    mVarA3.G(Integer.valueOf(iHashCode2));
                    mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA3, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                function4.invoke(mVar2, Integer.valueOf((i8 >> 27) & 14));
                mVar2.i();
            }
            mVar2.q();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            z4 = z5;
            eVar3 = eVar5;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            z4 = z3;
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: tj0.o0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.U(eVar3, z, list, str, list2, function1, function2, function3, z4, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void Q(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(b2 b2Var, boolean z) {
        Q(b2Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(String str, Function1 function1, Function1 function2, nf nfVar, b2 b2Var, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(95034300, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchPanel.<anonymous>.<anonymous> (SearchPanel.kt:118)");
            }
            J(str, function1, P(b2Var), function2, nfVar, mVar, 3072);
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
    public static final Unit T(String str, List list, boolean z, Function1 function1, Function1 function2, List list2, Function1 function3, androidx.compose.ui.focus.k kVar, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(f0Var, "$this$SearchBar");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(f0Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1123130261, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchPanel.<anonymous>.<anonymous> (SearchPanel.kt:147)");
            }
            H(f0Var, str, list, z, function1, function2, list2, function3, kVar, mVar, (i2 & 14) | 100663296);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(androidx.compose.ui.e eVar, boolean z, List list, String str, List list2, Function1 function1, Function1 function2, Function1 function3, boolean z2, Function2 function4, int i, int i2, n1.m mVar, int i3) {
        O(eVar, z, list, str, list2, function1, function2, function3, z2, function4, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void V(final ui0.a.C0085a c0085a, boolean z, final Function1<? super ui0.a.C0085a, Unit> function1, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final boolean z2 = z;
        n1.m mVarA = mVar.A(-1112752999);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(c0085a) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1112752999, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchResultItem (SearchPanel.kt:336)");
            }
            String strL = yi0.c.a.l(c0085a.getTimestamp());
            final String strI = l2.g.i(c0085a);
            if (strI == null) {
                mVarA.s(-1466661866);
                mVarA.q();
            } else {
                mVarA.s(-1466661865);
                final String strB = e3.h.b(ui0.h.C0, new Object[]{l2.g.d(c0085a), strL, strI}, mVarA, 0);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(aVar, 0.0f, 1, (Object) null);
                boolean zChanged = mVarA.changed(strB);
                Object objN = mVarA.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: tj0.e0
                        public final Object invoke(Object obj) {
                            return v0.W(strB, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarF = g3.u.f(eVarH, false, (Function1) objN, 1, (Object) null);
                boolean zP = ((i2 & 896) == 256) | mVarA.P(c0085a);
                Object objN2 = mVarA.N();
                if (zP || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: tj0.f0
                        public final Object invoke() {
                            return v0.X(function1, c0085a);
                        }
                    };
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarF, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
                androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                zj0.a.c cVar = zj0.a.c.a;
                androidx.compose.foundation.layout.j.f fVarR = jVar.r(cVar.f());
                b2.e.a aVar2 = b2.e.a;
                x2.d0 d0VarB = c3.b(fVarR, aVar2.a(), mVarA, 54);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarJ);
                z2.g.a aVar3 = z2.g.k0;
                Function0 function0A = aVar3.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A);
                } else {
                    mVarA.g();
                }
                n1.m mVarA2 = z4.a(mVarA);
                z4.b(mVarA2, d0VarB, aVar3.e());
                z4.b(mVarA2, i0VarF, aVar3.g());
                Function2 function2B = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE, aVar3.f());
                g3 g3Var = g3.a;
                String strD = l2.g.d(c0085a);
                ParticipantRoleType roleType = c0085a.getSender().getRoleType();
                z7 z7Var = z7.a;
                int i3 = z7.b;
                q1.D(strD, roleType, false, 0.0f, null, zj0.k.j(z7Var, mVarA, i3).getOptions().getMessageSearch().getAvatarIconForeground(), zj0.k.j(z7Var, mVarA, i3).getOptions().getMessageSearch().getAvatarIconBackground(), z2, mVarA, (i2 << 18) & 29360128, 28);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.r(cVar.e()), aVar2.k(), mVarA, 6);
                int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, aVar);
                Function0 function0A2 = aVar3.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                n1.m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarA, aVar3.e());
                z4.b(mVarA3, i0VarF2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                    mVarA3.G(Integer.valueOf(iHashCode2));
                    mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA3, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                n1.h0.c(jg.q().d(j3.g3.c(z7Var.e(mVarA, i3).e(), zj0.k.j(z7Var, mVarA, i3).getOptions().getMessageSearch().getResultText(), 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null)), v1.v.e(-176289679, true, new Function2() { // from class: tj0.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return v0.Y(strI, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, x2.i | 48);
                p003jj0.o0.n(l2.g.d(c0085a), c0085a.getTimestamp(), false, false, zj0.k.j(z7Var, mVarA, i3).getOptions().getMessageSearch().getResultTimestamp(), mVarA, 0, 12);
                mVarA = mVarA;
                mVarA.i();
                mVarA.i();
                Unit unit = Unit.INSTANCE;
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            z2 = z2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: tj0.h0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.a0(c0085a, z2, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(Function1 function1, ui0.a.C0085a c0085a) {
        function1.invoke(c0085a);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(final String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-176289679, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchResultItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchPanel.kt:371)");
            }
            ((ui0.l) mVar.l(w2.c())).b(str, v1.v.e(-1344916497, true, new Function2() { // from class: tj0.j0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.Z(str, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit Z(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1344916497, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchResultItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchPanel.kt:375)");
            }
            lg0.p.e(null, str, null, lg0.p.n(zj0.k.j(z7.a, mVar, z7.b).getOptions().getMessageSearch().getUrlText(), 0L, mVar, 0, 2), null, null, mVar, 0, 53);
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
    public static final Unit a0(ui0.a.C0085a c0085a, boolean z, Function1 function1, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        V(c0085a, z, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void b0(final List<? extends ui0.a.C0085a> list, final boolean z, final Function1<? super ui0.a.C0085a, Unit> function1, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(588441903);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(588441903, i2, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.SearchResults (SearchPanel.kt:312)");
            }
            final String strA = e3.h.a(ui0.h.m1, mVarA, 0);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.ui.e eVarN = p2.n(aVar, cVar.a());
            boolean zChanged = mVarA.changed(strA);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: tj0.y
                    public final Object invoke(Object obj) {
                        return v0.c0(strA, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarF = g3.u.f(eVarN, false, (Function1) objN, 1, (Object) null);
            androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(cVar.b());
            boolean zP = mVarA.P(list) | ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objN2 = mVarA.N();
            if (zP || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: tj0.z
                    public final Object invoke(Object obj) {
                        return v0.d0(list, z, function1, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN2);
            }
            LazyDslKt.LazyColumn(eVarF, (LazyListState) null, (s2) null, false, fVarR, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN2, mVarA, 24576, 494);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: tj0.a0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.e0(list, z, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.F0(g0Var, true);
        g3.d0.l0(g0Var, g3.g.b.a());
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(List list, boolean z, Function1 function1, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        lazyListScope.items(list.size(), (Function1) null, new c(b.a, list), v1.v.c(802480018, true, new d(list, z, function1)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(List list, boolean z, Function1 function1, int i, n1.m mVar, int i2) {
        b0(list, z, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void y(final int i, final int i2, n1.m mVar, final int i3) {
        int i4;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-1319210968);
        if ((i3 & 6) == 0) {
            i4 = (mVarA.w(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= mVarA.w(i2) ? 32 : 16;
        }
        int i5 = i4;
        if (mVarA.e((i5 & 19) != 18, i5 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1319210968, i5, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.NoResultsPlaceholder (SearchPanel.kt:397)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(aVar, 0.0f, 1, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.e(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(aVar, 0.0f, 1, (Object) null);
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.ui.e eVarO = p2.o(eVarH, cVar.d(), cVar.b());
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.r(cVar.f()), aVar2.g(), mVarA, 54);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarO);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            z7 z7Var = z7.a;
            int i6 = z7.b;
            p7.d(zj0.k.k(z7Var, mVarA, i6).y(mVarA, 0), (String) null, (androidx.compose.ui.e) null, C0120v.b(zj0.k.j(z7Var, mVarA, i6).getOptions().getMessageSearch().getEmptyIcon(), zj0.k.k(z7Var, mVarA, i6).y(mVarA, 0)), mVarA, 48, 4);
            String strA = e3.h.a(i, mVarA, i5 & 14);
            j3.g3 g3VarC = z7Var.e(mVarA, i6).C();
            long emptyHeader = zj0.k.j(z7Var, mVarA, i6).getOptions().getMessageSearch().getEmptyHeader();
            u3.j.a aVar4 = u3.j.b;
            mVar2 = mVarA;
            jg.j(strA, (androidx.compose.ui.e) null, emptyHeader, (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, g3VarC, mVar2, 0, 0, 130042);
            jg.j(e3.h.a(i2, mVar2, (i5 >> 3) & 14), (androidx.compose.ui.e) null, zj0.k.j(z7Var, mVar2, i6).getOptions().getMessageSearch().getEmptyText(), (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, z7Var.e(mVar2, i6).g(), mVar2, 0, 0, 130042);
            mVar2.i();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: tj0.c0
                public final Object invoke(Object obj, Object obj2) {
                    return v0.z(i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(int i, int i2, int i3, n1.m mVar, int i4) {
        y(i, i2, mVar, b3.a(i3 | 1));
        return Unit.INSTANCE;
    }
}
