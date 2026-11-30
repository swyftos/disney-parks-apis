package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import c1.oa;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001az\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00072!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0015\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\"\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0017\u0010(\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'\"\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00060²\u0006\u000e\u0010\u000f\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;", "model", "Lkotlin/Function0;", "", "onCloseClick", "Lkotlin/Function1;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreClickEvent;", "onStoreCardClicked", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpItemModel;", "onNeedHelpItemClick", "", "Lkotlin/ParameterName;", ServicesConstants.NAME, "expanded", "onExpandCollapseList", "StoreListScreen", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "StoreListScreenPreview", "(Ln1/m;I)V", "StoreListScreenWithoutCurrentStorePreview", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionModel;", "previewNeedHelp", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionModel;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderModel;", "previewHeader", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListHeaderModel;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;", "previewCurrentStore", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;", "", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreSection;", "previewSections", "Ljava/util/List;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;", "expandedModel", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;", "getExpandedModel", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;", "collapsedModel", "getCollapsedModel", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListToolbarModel;", "toolbarModel", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListToolbarModel;", "getToolbarModel", "()Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListToolbarModel;", "hasInteracted", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreListScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreListScreen.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 13 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,489:1\n1282#2,6:490\n1282#2,6:496\n1282#2,6:502\n1282#2,6:508\n1282#2,3:521\n1285#2,3:525\n1282#2,6:565\n1282#2,6:573\n1282#2,6:583\n1282#2,6:589\n1282#2,6:595\n1282#2,6:601\n1282#2,6:607\n1282#2,6:613\n1282#2,6:619\n1282#2,6:625\n1282#2,6:653\n1282#2,6:696\n1282#2,6:706\n1282#2,6:712\n1282#2,6:755\n1282#2,6:767\n607#3:514\n604#3,6:515\n605#4:524\n87#5:528\n84#5,9:529\n94#5:582\n80#6,6:538\n87#6,3:553\n90#6,2:562\n94#6:581\n80#6,6:669\n87#6,3:684\n90#6,2:693\n94#6:704\n80#6,6:728\n87#6,3:743\n90#6,2:752\n94#6:763\n391#7,9:544\n400#7:564\n401#7,2:579\n391#7,9:675\n400#7:695\n401#7,2:702\n391#7,9:734\n400#7:754\n401#7,2:761\n4360#8,6:556\n4360#8,6:687\n4360#8,6:746\n113#9:571\n113#9:572\n113#9:765\n113#9:766\n85#10:631\n117#10,2:632\n85#10:634\n117#10,2:635\n1878#11,2:637\n1880#11:652\n204#12,13:639\n99#13:659\n96#13,9:660\n106#13:705\n99#13:718\n96#13,9:719\n106#13:764\n*S KotlinDebug\n*F\n+ 1 StoreListScreen.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenKt\n*L\n155#1:490,6\n156#1:496,6\n157#1:502,6\n158#1:508,6\n159#1:521,3\n159#1:525,3\n175#1:565,6\n181#1:573,6\n464#1:583,6\n465#1:589,6\n466#1:595,6\n467#1:601,6\n483#1:607,6\n484#1:613,6\n485#1:619,6\n486#1:625,6\n209#1:653,6\n220#1:696,6\n246#1:706,6\n268#1:712,6\n280#1:755,6\n308#1:767,6\n159#1:514\n159#1:515,6\n159#1:524\n161#1:528\n161#1:529,9\n161#1:582\n161#1:538,6\n161#1:553,3\n161#1:562,2\n161#1:581\n198#1:669,6\n198#1:684,3\n198#1:693,2\n198#1:704\n241#1:728,6\n241#1:743,3\n241#1:752,2\n241#1:763\n161#1:544,9\n161#1:564\n161#1:579,2\n198#1:675,9\n198#1:695\n198#1:702,2\n241#1:734,9\n241#1:754\n241#1:761,2\n161#1:556,6\n198#1:687,6\n241#1:746,6\n179#1:571\n180#1:572\n292#1:765\n293#1:766\n155#1:631\n155#1:632,2\n156#1:634\n156#1:635,2\n195#1:637,2\n195#1:652\n226#1:639,13\n198#1:659\n198#1:660,9\n198#1:705\n241#1:718\n241#1:719,9\n241#1:764\n*E\n"})
public final class StoreListScreenKt {

    @NotNull
    private static final NeedHelpSectionModel previewNeedHelp = new NeedHelpSectionModel("Need Help?", CollectionsKt.listOf(new NeedHelpItemModel[]{new NeedHelpItemModel("Check Purchase History", com.disney.wdpro.fnb.commons.util.y.n("e086", ""), NeedHelpAction.PURCHASE_HISTORY, null, 8, null), new NeedHelpItemModel("View Tutorial", com.disney.wdpro.fnb.commons.util.y.n("e25b", ""), NeedHelpAction.VIEW_TUTORIAL, null, 8, null), new NeedHelpItemModel("Learn More", com.disney.wdpro.fnb.commons.util.y.n("e0d1", ""), NeedHelpAction.LEARN_MORE, null, 8, null)}));

    @NotNull
    private static final StoreListHeaderModel previewHeader = new StoreListHeaderModel("Other Participating Stores", "Save time at select shops when you scan and pay for merchandise items right on your phone!");

    @NotNull
    private static final CurrentStoreSectionModel previewCurrentStore = new CurrentStoreSectionModel("You're Here", new StoreCardModel("", "Tomorrowland Launch Depot", "Magic Kingdom Park", CollectionsKt.listOf("Operating – 8:00 AM to 7:00 PM"), "", "Start Scanning Items"));

    @NotNull
    private static final List<StoreSection> previewSections = CollectionsKt.listOf(new StoreSection[]{new StoreSection("Magic Kingdom", CollectionsKt.listOf(new StoreCardModel[]{new StoreCardModel("", "Emporium", "Magic Kingdom Park", CollectionsKt.listOf("Operating – 8:00 AM to 7:00 PM"), "", null, 32, null), new StoreCardModel("", "Star Traders", "Magic Kingdom Park", CollectionsKt.listOf("Operating – 9:00 AM to 6:00 PM"), "", null, 32, null)})), new StoreSection("EPCOT", CollectionsKt.listOf(new StoreCardModel[]{new StoreCardModel("", "Creations Shop", "EPCOT", CollectionsKt.listOf("Operating – 8:00 AM to 7:00 PM"), "", null, 32, null), new StoreCardModel("", "Treasures of Xandar", "EPCOT", CollectionsKt.listOf("Operating – 9:00 AM to 6:00 PM"), "", null, 32, null)})), new StoreSection("Disney's Hollywood Studios", CollectionsKt.listOf(new StoreCardModel("", "Mickey's of Hollywood", "Disney's Hollywood Studios", CollectionsKt.listOf("Operating – 8:00 AM to 7:00 PM"), "", null, 32, null))), new StoreSection("Disney's Animal Kingdom", CollectionsKt.listOf(new StoreCardModel[]{new StoreCardModel("", "Discovery Trading Company", "Disney's Animal Kingdom", CollectionsKt.listOf("Operating – 8:00 AM to 7:00 PM"), "", null, 32, null), new StoreCardModel("", "Island Mercantile", "Disney's Animal Kingdom", CollectionsKt.listOf("Operating – 8:00 AM to 7:00 PM"), "", null, 32, null)})), new StoreSection("Disney Springs", CollectionsKt.listOf(new StoreCardModel("", "World of Disney", "Disney Springs", CollectionsKt.listOf("Operating – 8:00 AM to 7:00 PM"), "", null, 32, null)))});

    @NotNull
    private static final StoreListExpandableCta expandedModel = new StoreListExpandableCta("Show Less", com.disney.wdpro.fnb.commons.util.y.n("e502", ""));

    @NotNull
    private static final StoreListExpandableCta collapsedModel = new StoreListExpandableCta("View All Locations", com.disney.wdpro.fnb.commons.util.y.n("e33f", ""));

    @NotNull
    private static final StoreListToolbarModel toolbarModel = new StoreListToolbarModel("Merchandise Mobile Checkout", com.disney.wdpro.fnb.commons.util.y.n("e33e", ""));

    public static final void StoreListScreen(@Nullable androidx.compose.ui.e eVar, @NotNull final StoreListScreenModel storeListScreenModel, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super StoreClickEvent, Unit> function1, @NotNull final Function1<? super NeedHelpItemModel, Unit> function2, @NotNull final Function1<? super Boolean, Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        n1.m mVar3;
        Intrinsics.checkNotNullParameter(storeListScreenModel, "model");
        Intrinsics.checkNotNullParameter(function0, "onCloseClick");
        Intrinsics.checkNotNullParameter(function1, "onStoreCardClicked");
        Intrinsics.checkNotNullParameter(function2, "onNeedHelpItemClick");
        Intrinsics.checkNotNullParameter(function3, "onExpandCollapseList");
        n1.m mVarA = mVar.A(1507648033);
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
            i3 |= mVarA.P(storeListScreenModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i3) != 74898, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1507648033, i3, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreen (StoreListScreen.kt:153)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN2);
            }
            final b2 b2Var2 = (b2) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new androidx.compose.ui.focus.k();
                mVarA.G(objN3);
            }
            final androidx.compose.ui.focus.k kVar = (androidx.compose.ui.focus.k) objN3;
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new androidx.compose.ui.focus.k();
                mVarA.G(objN4);
            }
            final androidx.compose.ui.focus.k kVar2 = (androidx.compose.ui.focus.k) objN4;
            Object objN5 = mVarA.N();
            if (objN5 == aVar.a()) {
                objN5 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN5);
            }
            final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN5;
            androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.h.d(i3.f(eVar3, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), StoreListTestTags.SCREEN_ROOT);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarA);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            StoreListToolbarModel toolbarModel2 = storeListScreenModel.getToolbarModel();
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            StoreListToolbarKt.StoreListToolbar(toolbarModel2, function0, androidx.compose.foundation.h.d(i3.h(aVar3, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), mVarA, (i3 >> 3) & 112, 0);
            androidx.compose.ui.e eVarC = androidx.compose.foundation.layout.f0.c(g0Var, aVar3, 1.0f, false, 2, (Object) null);
            Object objN6 = mVarA.N();
            if (objN6 == aVar.a()) {
                objN6 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.p0
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreen$lambda$8$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN6);
            }
            androidx.compose.ui.e eVarF = g3.u.f(eVarC, false, (Function1) objN6, 1, (Object) null);
            float f = 16;
            s2 s2VarE = p2.e(x3.h.h(f));
            androidx.compose.foundation.layout.j.f fVarR = jVar.r(x3.h.h(f));
            boolean zP = mVarA.P(storeListScreenModel) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072) | mVarA.P(p0Var) | ((57344 & i3) == 16384);
            Object objN7 = mVarA.N();
            if (zP || objN7 == aVar.a()) {
                mVar3 = mVarA;
                Function1 function4 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.q0
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreen$lambda$8$1$0(storeListScreenModel, function1, b2Var, kVar, b2Var2, function3, p0Var, kVar2, function2, (LazyListScope) obj);
                    }
                };
                mVar3.G(function4);
                objN7 = function4;
            } else {
                mVar3 = mVarA;
            }
            mVar2 = mVar3;
            eVar2 = eVar3;
            LazyDslKt.LazyColumn(eVarF, (LazyListState) null, s2VarE, false, fVarR, (b2.e.b) null, (d0.w0) null, false, (OverscrollEffect) null, (Function1) objN7, mVar2, 24960, 490);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        final androidx.compose.ui.e eVar4 = eVar2;
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.s0
                public final Object invoke(Object obj, Object obj2) {
                    return StoreListScreenKt.StoreListScreen$lambda$9(eVar4, storeListScreenModel, function0, function1, function2, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean StoreListScreen$lambda$1(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void StoreListScreen$lambda$2(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    private static final boolean StoreListScreen$lambda$4(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StoreListScreen$lambda$5(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.b0(g0Var, new g3.b(-1, -1));
        g3.d0.F0(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0(final StoreListScreenModel storeListScreenModel, final Function1 function1, final b2 b2Var, final androidx.compose.ui.focus.k kVar, final b2 b2Var2, final Function1 function2, final kotlinx.coroutines.p0 p0Var, final androidx.compose.ui.focus.k kVar2, final Function1 function3, LazyListScope lazyListScope) {
        final StoreListScreenModel storeListScreenModel2;
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        final CurrentStoreSectionModel currentStore = storeListScreenModel.getCurrentStore();
        if (currentStore != null) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-104236857, true, new Function3() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.g0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return StoreListScreenKt.StoreListScreen$lambda$8$1$0$0$0(currentStore, function1, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        final StoreListHeaderModel header = storeListScreenModel.getHeader();
        if (header != null) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1341813231, true, new Function3() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.r0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return StoreListScreenKt.StoreListScreen$lambda$8$1$0$1$0(header, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        final int i = 0;
        for (Object obj : storeListScreenModel.getSections()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final StoreSection storeSection = (StoreSection) obj;
            if (i == 0 || StoreListScreen$lambda$1(b2Var)) {
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1581574042, true, new Function3() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.x0
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return StoreListScreenKt.StoreListScreen$lambda$8$1$0$2$0(i, kVar, storeSection, b2Var, b2Var2, (i0.h) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                    }
                }), 3, (Object) null);
                final List<StoreCardModel> stores = storeSection.getStores();
                lazyListScope.items(stores.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenKt$StoreListScreen$lambda$8$1$0$2$$inlined$itemsIndexed$default$2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        return invoke(((Number) obj2).intValue());
                    }

                    public final Object invoke(int i3) {
                        stores.get(i3);
                        return null;
                    }
                }, v1.v.c(2039820996, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenKt$StoreListScreen$lambda$8$1$0$2$$inlined$itemsIndexed$default$3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        invoke((i0.h) obj2, ((Number) obj3).intValue(), (n1.m) obj4, ((Number) obj5).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(i0.h hVar, int i3, n1.m mVar, int i4) {
                        int i5;
                        if ((i4 & 6) == 0) {
                            i5 = (mVar.changed(hVar) ? 4 : 2) | i4;
                        } else {
                            i5 = i4;
                        }
                        if ((i4 & 48) == 0) {
                            i5 |= mVar.w(i3) ? 32 : 16;
                        }
                        if (!mVar.e((i5 & 147) != 146, i5 & 1)) {
                            mVar.n();
                            return;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(2039820996, i5, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                        }
                        StoreCardModel storeCardModel = (StoreCardModel) stores.get(i3);
                        mVar.s(-951080981);
                        StoreCardKt.StoreCard(storeCardModel, null, StoreListTestTags.STORE_CARD_PREFIX + i + "_" + i3, function1, mVar, 0, 2);
                        mVar.q();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                    }
                }));
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableSingletons$StoreListScreenKt.INSTANCE.m312getLambda$17297647$scan_and_go_lib_release(), 3, (Object) null);
            }
            i = i2;
        }
        if (storeListScreenModel.getSections().size() > 1) {
            storeListScreenModel2 = storeListScreenModel;
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(2146776263, true, new Function3() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.y0
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return StoreListScreenKt.StoreListScreen$lambda$8$1$0$3(storeListScreenModel, function2, p0Var, b2Var, b2Var2, kVar, kVar2, (i0.h) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }), 3, (Object) null);
        } else {
            storeListScreenModel2 = storeListScreenModel;
        }
        LazyListScope.item$default(lazyListScope, "need_help_anchor", (Object) null, v1.v.c(739673708, true, new Function3() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.z0
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return StoreListScreenKt.StoreListScreen$lambda$8$1$0$4(storeListScreenModel2, kVar2, b2Var, b2Var2, (i0.h) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default(lazyListScope, "need_help", (Object) null, v1.v.c(1630830243, true, new Function3() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.a1
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return StoreListScreenKt.StoreListScreen$lambda$8$1$0$5(storeListScreenModel2, function3, (i0.h) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0$0$0(CurrentStoreSectionModel currentStoreSectionModel, Function1 function1, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-104236857, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreListScreen.kt:183)");
            }
            CurrentStoreSectionKt.CurrentStoreSection(currentStoreSectionModel, function1, null, mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0$1$0(StoreListHeaderModel storeListHeaderModel, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1341813231, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreListScreen.kt:191)");
            }
            StoreListHeaderKt.StoreListHeader(storeListHeaderModel, null, mVar, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0$2$0(int i, androidx.compose.ui.focus.k kVar, final StoreSection storeSection, b2 b2Var, b2 b2Var2, i0.h hVar, n1.m mVar, int i2) {
        androidx.compose.ui.e eVarF;
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i2 & 17) != 16, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1581574042, i2, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreListScreen.kt:197)");
            }
            androidx.compose.ui.e eVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.h.d(i3.h(eVar, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), StoreListTestTags.SECTION_TITLE_PREFIX + i);
            if (i == 1 && StoreListScreen$lambda$1(b2Var) && StoreListScreen$lambda$4(b2Var2)) {
                mVar.s(-525743414);
                androidx.compose.ui.e eVarB = androidx.compose.foundation.q0.b(androidx.compose.ui.focus.l.a(eVar, kVar), false, (f0.m) null, 3, (Object) null);
                boolean zP = mVar.P(storeSection);
                Object objN = mVar.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.b1
                        public final Object invoke(Object obj) {
                            return StoreListScreenKt.StoreListScreen$lambda$8$1$0$2$0$0$0(storeSection, (g3.g0) obj);
                        }
                    };
                    mVar.G(objN);
                }
                eVarF = g3.u.f(eVarB, false, (Function1) objN, 1, (Object) null);
                mVar.q();
            } else {
                mVar.s(-525740574);
                mVar.q();
                eVarF = eVar;
            }
            androidx.compose.ui.e eVarThen = eVarA.then(eVarF);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarThen);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA, d0VarB, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            g3 g3Var = g3.a;
            String title = storeSection.getTitle();
            j3.g3 g3VarH = xp.b.h();
            int iB = u3.v.a.b();
            androidx.compose.ui.e eVarD = f3.d(g3Var, eVar, 1.0f, false, 2, (Object) null);
            Object objN2 = mVar.N();
            if (objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.c1
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreen$lambda$8$1$0$2$0$1$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN2);
            }
            oa.l(title, g3.u.f(eVarD, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, iB, false, 0, 0, (Function1) null, g3VarH, mVar, 0, 48, 63484);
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
    public static final Unit StoreListScreen$lambda$8$1$0$2$0$0$0(StoreSection storeSection, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, storeSection.getTitle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0$2$0$1$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0$3(StoreListScreenModel storeListScreenModel, final Function1 function1, final kotlinx.coroutines.p0 p0Var, final b2 b2Var, final b2 b2Var2, final androidx.compose.ui.focus.k kVar, final androidx.compose.ui.focus.k kVar2, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2146776263, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreListScreen.kt:239)");
            }
            StoreListExpandableCta expanded = StoreListScreen$lambda$1(b2Var) ? storeListScreenModel.getExpanded() : storeListScreenModel.getCollapsed();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.h.d(i3.h(aVar, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), StoreListTestTags.EXPAND_COLLAPSE_CTA);
            boolean zChanged = mVar.changed(function1) | mVar.P(p0Var);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.u0
                    public final Object invoke() {
                        return StoreListScreenKt.StoreListScreen$lambda$8$1$0$3$0$0(function1, p0Var, b2Var, b2Var2, kVar, kVar2);
                    }
                };
                mVar.G(function0);
                objN = function0;
            }
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarA, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
            Object objN2 = mVar.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN2 == aVar2.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.v0
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreen$lambda$8$1$0$3$1$0((g3.g0) obj);
                    }
                };
                mVar.G(objN2);
            }
            androidx.compose.ui.e eVarF = g3.u.f(eVarJ, false, (Function1) objN2, 1, (Object) null);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA, d0VarB, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            oa.l(expanded.getText(), f3.d(g3.a, aVar, 1.0f, false, 2, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, u3.v.a.b(), false, 1, 0, (Function1) null, xp.b.e(), mVar, 0, 3120, 55292);
            Object objN3 = mVar.N();
            if (objN3 == aVar2.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.w0
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreen$lambda$8$1$0$3$2$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN3);
            }
            androidx.compose.ui.e eVarC = g3.u.c(aVar, (Function1) objN3);
            int arrow = expanded.getArrow();
            if (arrow < 0 || arrow > 65535) {
                throw new IllegalArgumentException("Invalid Char code: " + arrow);
            }
            oa.l(String.valueOf((char) arrow), eVarC, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.a(), xp.a.c(), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), mVar, 0, 0, 65532);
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
    public static final Unit StoreListScreen$lambda$8$1$0$3$0$0(Function1 function1, kotlinx.coroutines.p0 p0Var, b2 b2Var, b2 b2Var2, androidx.compose.ui.focus.k kVar, androidx.compose.ui.focus.k kVar2) {
        StoreListScreen$lambda$2(b2Var, !StoreListScreen$lambda$1(b2Var));
        StoreListScreen$lambda$5(b2Var2, true);
        function1.invoke(Boolean.valueOf(StoreListScreen$lambda$1(b2Var)));
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new StoreListScreenKt$StoreListScreen$1$2$1$4$1$1$1(kVar, kVar2, b2Var, b2Var2, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0$3$1$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0$3$2$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0$4(StoreListScreenModel storeListScreenModel, androidx.compose.ui.focus.k kVar, b2 b2Var, b2 b2Var2, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(739673708, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreListScreen.kt:289)");
            }
            long jX = xp.a.x();
            float fH = x3.h.h(1);
            androidx.compose.ui.e eVarB = androidx.compose.ui.e.a;
            c1.h1.b(p2.p(eVarB, 0.0f, x3.h.h(16), 1, (Object) null), jX, fH, 0.0f, mVar, 390, 8);
            String title = storeListScreenModel.getNeedHelp().getTitle();
            j3.g3 g3VarI = xp.b.i();
            androidx.compose.ui.e eVarA = androidx.compose.ui.focus.l.a(x2.a(androidx.compose.foundation.h.d(i3.h(eVarB, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), StoreListTestTags.NEED_HELP_TITLE), kVar);
            if (!StoreListScreen$lambda$1(b2Var) && StoreListScreen$lambda$4(b2Var2)) {
                eVarB = androidx.compose.foundation.q0.b(eVarB, false, (f0.m) null, 3, (Object) null);
            }
            androidx.compose.ui.e eVarThen = eVarA.then(eVarB);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.t0
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreen$lambda$8$1$0$4$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            oa.l(title, g3.u.f(eVarThen, false, (Function1) objN, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarI, mVar, 0, 0, 65532);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0$4$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$8$1$0$5(StoreListScreenModel storeListScreenModel, Function1 function1, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1630830243, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StoreListScreen.kt:311)");
            }
            NeedHelpSectionKt.NeedHelpSection(storeListScreenModel.getNeedHelp(), function1, null, mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreen$lambda$9(androidx.compose.ui.e eVar, StoreListScreenModel storeListScreenModel, Function0 function0, Function1 function1, Function1 function2, Function1 function3, int i, int i2, n1.m mVar, int i3) {
        StoreListScreen(eVar, storeListScreenModel, function0, function1, function2, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void StoreListScreenPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-233435421);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-233435421, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenPreview (StoreListScreen.kt:452)");
            }
            StoreListScreenModel storeListScreenModel = new StoreListScreenModel(toolbarModel, expandedModel, collapsedModel, previewSections, previewCurrentStore, previewHeader, previewNeedHelp);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.d1
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.e1
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreenPreview$lambda$1$0((StoreClickEvent) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.h0
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreenPreview$lambda$2$0((NeedHelpItemModel) obj);
                    }
                };
                mVarA.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.i0
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreenPreview$lambda$3$0(((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN4);
            }
            StoreListScreen(null, storeListScreenModel, function0, function1, function2, (Function1) objN4, mVarA, 224640, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.j0
                public final Object invoke(Object obj, Object obj2) {
                    return StoreListScreenKt.StoreListScreenPreview$lambda$4(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreenPreview$lambda$1$0(StoreClickEvent storeClickEvent) {
        Intrinsics.checkNotNullParameter(storeClickEvent, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreenPreview$lambda$2$0(NeedHelpItemModel needHelpItemModel) {
        Intrinsics.checkNotNullParameter(needHelpItemModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreenPreview$lambda$3$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreenPreview$lambda$4(int i, n1.m mVar, int i2) {
        StoreListScreenPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void StoreListScreenWithoutCurrentStorePreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1274756743);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1274756743, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenWithoutCurrentStorePreview (StoreListScreen.kt:472)");
            }
            StoreListScreenModel storeListScreenModel = new StoreListScreenModel(toolbarModel, expandedModel, collapsedModel, previewSections, null, previewHeader, previewNeedHelp, 16, null);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.k0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.l0
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreenWithoutCurrentStorePreview$lambda$1$0((StoreClickEvent) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.m0
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreenWithoutCurrentStorePreview$lambda$2$0((NeedHelpItemModel) obj);
                    }
                };
                mVarA.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.n0
                    public final Object invoke(Object obj) {
                        return StoreListScreenKt.StoreListScreenWithoutCurrentStorePreview$lambda$3$0(((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN4);
            }
            StoreListScreen(null, storeListScreenModel, function0, function1, function2, (Function1) objN4, mVarA, 224640, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.o0
                public final Object invoke(Object obj, Object obj2) {
                    return StoreListScreenKt.StoreListScreenWithoutCurrentStorePreview$lambda$4(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreenWithoutCurrentStorePreview$lambda$1$0(StoreClickEvent storeClickEvent) {
        Intrinsics.checkNotNullParameter(storeClickEvent, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreenWithoutCurrentStorePreview$lambda$2$0(NeedHelpItemModel needHelpItemModel) {
        Intrinsics.checkNotNullParameter(needHelpItemModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreenWithoutCurrentStorePreview$lambda$3$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreListScreenWithoutCurrentStorePreview$lambda$4(int i, n1.m mVar, int i2) {
        StoreListScreenWithoutCurrentStorePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final StoreListExpandableCta getCollapsedModel() {
        return collapsedModel;
    }

    @NotNull
    public static final StoreListExpandableCta getExpandedModel() {
        return expandedModel;
    }

    @NotNull
    public static final StoreListToolbarModel getToolbarModel() {
        return toolbarModel;
    }
}
