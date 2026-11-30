package com.disney.wdpro.facilityui.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.receiver.LinkBandReceiver;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Character;
import com.disney.wdpro.facilityui.viewmodels.ListError;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import gp.SearchFinderItem;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ¶\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002·\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000b2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\b'\u0010(J)\u0010-\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b-\u0010.J/\u00103\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u000b¢\u0006\u0004\b5\u0010\u0005J\r\u00106\u001a\u00020\u000b¢\u0006\u0004\b6\u0010\u0005J\u001d\u00109\u001a\u00020\u000b2\u0006\u00107\u001a\u0002012\u0006\u00108\u001a\u000201¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000201H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010\u0005J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0016¢\u0006\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R(\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010?\"\u0004\ba\u0010\u0015R\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR(\u0010j\u001a\b\u0012\u0004\u0012\u00020i0\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010_\u001a\u0004\bk\u0010?\"\u0004\bl\u0010\u0015R(\u0010m\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010_\u001a\u0004\bn\u0010?\"\u0004\bo\u0010\u0015R\"\u0010q\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R'\u0010\u007f\u001a\u00020~8\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0017\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u000e\u0010\u0098\u0001R\u001f\u0010\u009a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010\\8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010_R&\u0010\u009c\u0001\u001a\u000f\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00120\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R \u0010¢\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R)\u0010¨\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0099\u0001\u0012\u0004\u0012\u00020\u0012\u0018\u00010§\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0019\u0010\u00ad\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010²\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001b\u0010´\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001¨\u0006¸\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/o;", "Lcom/disney/wdpro/commons/f;", "Lap/e;", "Lcom/disney/wdpro/support/bottombar/b0;", "<init>", "()V", "Landroid/view/View;", "view", "", "D0", "(Landroid/view/View;)Z", "", "observeLiveData", "Lcom/disney/wdpro/facilityui/event/e;", "charactersEvent", "Y0", "(Lcom/disney/wdpro/facilityui/event/e;)V", "", "Lgp/x;", "facilities", "Z0", "(Ljava/util/List;)V", "X0", "E0", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "viewCreated", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "isExpand", "", "groupPosition", "finderItem", "O", "(ZILgp/x;)V", "previouslyExpanded", "position", "", LinkBandReceiver.CHARACTER_ID, "h", "(Landroid/view/View;ZILjava/lang/String;)V", "x0", "b1", "title", "subtitle", "a1", "(Ljava/lang/String;Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "getInsetTargetViews", "()Ljava/util/List;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityManager", "Lcom/disney/wdpro/facilityui/manager/p;", "getFacilityManager", "()Lcom/disney/wdpro/facilityui/manager/p;", "setFacilityManager", "(Lcom/disney/wdpro/facilityui/manager/p;)V", "Lcom/disney/wdpro/facilityui/adapters/e;", "finderListAdapter", "Lcom/disney/wdpro/facilityui/adapters/e;", "getFinderListAdapter", "()Lcom/disney/wdpro/facilityui/adapters/e;", "setFinderListAdapter", "(Lcom/disney/wdpro/facilityui/adapters/e;)V", "Lcom/disney/wdpro/facilityui/manager/m;", "facilityTypeContainer", "Lcom/disney/wdpro/facilityui/manager/m;", "A0", "()Lcom/disney/wdpro/facilityui/manager/m;", "setFacilityTypeContainer", "(Lcom/disney/wdpro/facilityui/manager/m;)V", "", "Lgp/a0;", "parkHours", "Ljava/util/List;", "getParkHours", "setParkHours", "Loo/e0;", "schedulesRepository", "Loo/e0;", "getSchedulesRepository", "()Loo/e0;", "setSchedulesRepository", "(Loo/e0;)V", "Lgp/b0;", "properties", "getProperties", "setProperties", "themeParks", "C0", "setThemeParks", "Lcom/disney/wdpro/facilityui/business/u;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/u;", "z0", "()Lcom/disney/wdpro/facilityui/business/u;", "setFacilityLocationRule", "(Lcom/disney/wdpro/facilityui/business/u;)V", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "facilityDetailNavigationProvider", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "y0", "()Lcom/disney/wdpro/facilityui/fragments/finder/d;", "setFacilityDetailNavigationProvider", "(Lcom/disney/wdpro/facilityui/fragments/finder/d;)V", "Lcom/disney/wdpro/facilityui/search/h;", "searchScreenAnalytics", "Lcom/disney/wdpro/facilityui/search/h;", "B0", "()Lcom/disney/wdpro/facilityui/search/h;", "setSearchScreenAnalytics", "(Lcom/disney/wdpro/facilityui/search/h;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Lcom/disney/wdpro/facilityui/viewmodels/l0;", "finderListViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/l0;", "Lcom/disney/wdpro/facilityui/viewmodels/g1;", "finderViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/g1;", "Lap/a;", "backgroundMessageMediator", "Lap/a;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/facilityui/event/e;", "Lcom/disney/wdpro/facility/model/Character;", "characterKeysList", "Lcom/google/common/collect/o;", "characterFinderItem", "Lcom/google/common/collect/o;", "Lcom/disney/wdpro/facilityui/fragments/finders/adapters/b;", "expandableListAdapter", "Lcom/disney/wdpro/facilityui/fragments/finders/adapters/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "wrappedExpandableListAdapter", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "expandableItemManager", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "Lap/b;", "characterAdapterHandler", "Lap/b;", "Lro/j;", "binding", "Lro/j;", "showErrorMessages", "Z", "Lbn/b;", "navigator", "Lbn/b;", "expandedItemsCount", "I", "isSearch", "Ljava/lang/Boolean;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class o extends com.disney.wdpro.commons.f implements ap.e, com.disney.wdpro.support.bottombar.b0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int MARGIN_LINE_DIVIDER = 16;
    private static final int ON_EXPAND_FOCUS_DELAY = 600;
    private static final int RESULT_DETAIL_PAGE = 1;

    @NotNull
    private static final String VIEWMODEL = "viewModelKey";
    private ap.a backgroundMessageMediator;

    @Nullable
    private ro.j binding;

    @Nullable
    private ap.b<Character, gp.x> characterAdapterHandler;
    private com.google.common.collect.o<String, gp.x> characterFinderItem;
    private List<Character> characterKeysList;
    private com.disney.wdpro.facilityui.event.e charactersEvent;

    @Nullable
    private RecyclerViewExpandableItemManager expandableItemManager;

    @Nullable
    private com.disney.wdpro.facilityui.fragments.finders.adapters.b expandableListAdapter;
    private int expandedItemsCount;

    @Inject
    public com.disney.wdpro.facilityui.fragments.finder.d facilityDetailNavigationProvider;

    @Inject
    public com.disney.wdpro.facilityui.business.u facilityLocationRule;

    @Inject
    public com.disney.wdpro.facilityui.manager.p facilityManager;

    @Inject
    public com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @Inject
    public com.disney.wdpro.facilityui.adapters.e finderListAdapter;
    private com.disney.wdpro.facilityui.viewmodels.l0 finderListViewModel;
    private com.disney.wdpro.facilityui.viewmodels.g1 finderViewModel;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    private LinearLayoutManager layoutManager;

    @Nullable
    private bn.b navigator;

    @Inject
    public List<gp.a0> parkHours;

    @Inject
    public List<gp.b0> properties;

    @Inject
    public oo.e0 schedulesRepository;

    @Inject
    public com.disney.wdpro.facilityui.search.h searchScreenAnalytics;

    @Inject
    public List<gp.a0> themeParks;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @Nullable
    private RecyclerView.h<?> wrappedExpandableListAdapter;
    private boolean showErrorMessages = true;

    @Nullable
    private Boolean isSearch = Boolean.FALSE;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.o$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/o$a;", "", "<init>", "()V", "Lcom/disney/wdpro/facilityui/viewmodels/l0;", "T", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/facilityui/fragments/o;", "a", "(Ljava/lang/Class;)Lcom/disney/wdpro/facilityui/fragments/o;", "", "VIEWMODEL", "Ljava/lang/String;", "", "MARGIN_LINE_DIVIDER", "I", "ON_EXPAND_FOCUS_DELAY", "RESULT_DETAIL_PAGE", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T extends com.disney.wdpro.facilityui.viewmodels.l0> o a(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            o oVar = new o();
            Bundle bundle = new Bundle();
            bundle.putSerializable(o.VIEWMODEL, clazz);
            oVar.setArguments(bundle);
            return oVar;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final boolean D0(View view) {
        com.disney.wdpro.support.util.v.c(view);
        return false;
    }

    private final void E0() {
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var = this.finderListViewModel;
        ap.a aVar = null;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var = null;
        }
        if (l0Var instanceof com.disney.wdpro.facilityui.viewmodels.g1) {
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var = (com.disney.wdpro.facilityui.viewmodels.g1) l0Var;
            if (!g1Var.L0()) {
                b1();
            } else if (g1Var.M0()) {
                ap.a aVar2 = this.backgroundMessageMediator;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
                } else {
                    aVar = aVar2;
                }
                aVar.c();
            } else {
                CategoryListItem.ClientPopulated clientPopulated = CategoryListItem.ClientPopulated.CHARACTERS;
                CategoryListItem categoryListItemC0 = g1Var.C0();
                if (clientPopulated == (categoryListItemC0 != null ? categoryListItemC0.getClientPopulated() : null)) {
                    ap.a aVar3 = this.backgroundMessageMediator;
                    if (aVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
                    } else {
                        aVar = aVar3;
                    }
                    aVar.b();
                } else {
                    ap.a aVar4 = this.backgroundMessageMediator;
                    if (aVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
                    } else {
                        aVar = aVar4;
                    }
                    aVar.d();
                }
            }
            com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
            ro.j jVar = this.binding;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            wVar.t(jVar, resources, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F0(o oVar, CategoryListItem categoryListItem) {
        TextView textView;
        oVar.X0();
        ro.j jVar = oVar.binding;
        if (jVar != null && (textView = jVar.categoriesListTitle) != null) {
            textView.setText(categoryListItem != null ? categoryListItem.getName() : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(o oVar, List list) {
        TextView textView;
        RecyclerViewExpandableItemManager recyclerViewExpandableItemManager = oVar.expandableItemManager;
        if (recyclerViewExpandableItemManager != null) {
            recyclerViewExpandableItemManager.r();
        }
        oVar.wrappedExpandableListAdapter = null;
        oVar.expandableListAdapter = null;
        oVar.characterAdapterHandler = null;
        oVar.expandableItemManager = null;
        oVar.Z0(list);
        int size = list != null ? list.size() : 0;
        ro.j jVar = oVar.binding;
        if (jVar != null && (textView = jVar.categoriesListCounter) != null) {
            com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
            Resources resources = oVar.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            textView.setText(wVar.i(resources, size, oVar.getGlueTextUtil()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K0(o oVar, Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
                ro.j jVar = oVar.binding;
                com.disney.wdpro.facilityui.viewmodels.l0 l0Var = oVar.finderListViewModel;
                if (l0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
                    l0Var = null;
                }
                wVar.r(jVar, l0Var, oVar.getFinderListAdapter());
            } else {
                com.disney.wdpro.facilityui.util.w.INSTANCE.e(oVar.binding);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L0(o oVar, com.disney.wdpro.facilityui.event.e eVar) {
        o oVar2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNull(eVar);
        oVar.charactersEvent = eVar;
        if (oVar.expandableItemManager == null) {
            RecyclerView.h<?> hVarD = null;
            RecyclerViewExpandableItemManager recyclerViewExpandableItemManager = new RecyclerViewExpandableItemManager((Parcelable) null);
            oVar.expandableItemManager = recyclerViewExpandableItemManager;
            ro.j jVar = oVar.binding;
            if (jVar != null && (recyclerView = jVar.mapListView) != null) {
                recyclerViewExpandableItemManager.a(recyclerView);
            }
            oVar2 = oVar;
            com.disney.wdpro.facilityui.fragments.finders.adapters.a aVar = new com.disney.wdpro.facilityui.fragments.finders.adapters.a(oVar2, oVar.A0().a(gp.w.a.CHARACTERS), oVar.C0(), oVar.z0(), oVar.expandableItemManager);
            oVar2.characterAdapterHandler = aVar;
            com.disney.wdpro.facilityui.fragments.finders.adapters.b bVar = new com.disney.wdpro.facilityui.fragments.finders.adapters.b(aVar);
            oVar2.expandableListAdapter = bVar;
            RecyclerViewExpandableItemManager recyclerViewExpandableItemManager2 = oVar2.expandableItemManager;
            if (recyclerViewExpandableItemManager2 != null) {
                Intrinsics.checkNotNull(bVar);
                hVarD = recyclerViewExpandableItemManager2.d(bVar);
            }
            oVar2.wrappedExpandableListAdapter = hVarD;
        } else {
            oVar2 = oVar;
        }
        oVar2.Y0(eVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M0(o oVar, com.disney.wdpro.facilityui.event.i iVar) {
        oVar.getFinderListAdapter().r0(iVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O0(o oVar, com.disney.wdpro.facilityui.event.g gVar) {
        oVar.getFinderListAdapter().q0(gVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P0(o oVar, Pair pair) {
        DeepLinkNavigationEntry deepLinkNavigationEntryC;
        if (pair != null) {
            if (pair.getFirst() instanceof SearchFinderItem) {
                Object first = pair.getFirst();
                Intrinsics.checkNotNull(first, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.SearchFinderItem");
                deepLinkNavigationEntryC = new DeepLinkNavigationEntry.b(((SearchFinderItem) first).n()).k();
            } else {
                com.disney.wdpro.facilityui.fragments.finder.d dVarY0 = oVar.y0();
                androidx.fragment.app.r rVarRequireActivity = oVar.requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                deepLinkNavigationEntryC = com.disney.wdpro.facilityui.fragments.finder.d.c(dVarY0, rVarRequireActivity, (gp.x) pair.getFirst(), false, (gp.q) pair.getSecond(), 3, null, false, null, null, null, 992, null);
            }
            bn.b bVar = oVar.navigator;
            if (bVar != null) {
                bVar.navigate((String) null, deepLinkNavigationEntryC);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q0(o oVar, Void r1) {
        RecyclerView recyclerView;
        ro.j jVar = oVar.binding;
        if (jVar != null && (recyclerView = jVar.mapListView) != null) {
            recyclerView.scrollToPosition(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R0(o oVar, ListError listError) {
        if (listError != null) {
            oVar.a1(listError.getErrorTitle(), listError.getErrorMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S0(o oVar, Float f) {
        com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
        ro.j jVar = oVar.binding;
        Intrinsics.checkNotNull(f);
        com.disney.wdpro.facilityui.util.w.p(wVar, jVar, f.floatValue(), null, null, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(boolean z, View view, o oVar, int i, String str) {
        RecyclerView recyclerView;
        RecyclerView.q layoutManager;
        com.google.common.collect.o<String, gp.x> oVar2 = null;
        if (z) {
            view.sendAccessibilityEvent(8);
        } else {
            ro.j jVar = oVar.binding;
            View viewFindViewByPosition = (jVar == null || (recyclerView = jVar.mapListView) == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(i + oVar.expandedItemsCount + 1);
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.sendAccessibilityEvent(8);
            } else {
                view.sendAccessibilityEvent(8);
            }
        }
        int i2 = oVar.expandedItemsCount;
        com.google.common.collect.o<String, gp.x> oVar3 = oVar.characterFinderItem;
        if (oVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("characterFinderItem");
        } else {
            oVar2 = oVar3;
        }
        oVar.expandedItemsCount = i2 + (oVar2.get(str).size() * (z ? -1 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(o oVar, View view, int i) {
        RecyclerView recyclerView;
        ro.j jVar = oVar.binding;
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var = null;
        RecyclerView.g0 childViewHolder = (jVar == null || (recyclerView = jVar.mapListView) == null) ? null : recyclerView.getChildViewHolder(view);
        com.disney.wdpro.facilityui.adapters.f fVar = childViewHolder instanceof com.disney.wdpro.facilityui.adapters.f ? (com.disney.wdpro.facilityui.adapters.f) childViewHolder : null;
        if ((fVar != null ? fVar.finderItem : null) != null) {
            com.disney.wdpro.facilityui.viewmodels.l0 l0Var2 = oVar.finderListViewModel;
            if (l0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            } else {
                l0Var = l0Var2;
            }
            gp.x xVar = fVar.finderItem;
            Intrinsics.checkNotNullExpressionValue(xVar, "finderItem");
            l0Var.A(xVar, i + 1);
            Boolean bool = oVar.isSearch;
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                oVar.B0().a(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V0(o oVar, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(view);
        return oVar.D0(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W0(o oVar, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(view);
        return oVar.D0(view);
    }

    private final void X0() {
        RecyclerView.h adapter;
        ro.j jVar = this.binding;
        if (jVar == null || (adapter = jVar.mapListView.getAdapter()) == null || adapter.getItemCount() <= 0) {
            return;
        }
        jVar.mapListView.scrollToPosition(0);
    }

    private final void Y0(com.disney.wdpro.facilityui.event.e charactersEvent) {
        ro.j jVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.charactersEvent = charactersEvent;
        List<Character> listE = charactersEvent.e();
        com.google.common.collect.o<String, gp.x> oVarF = charactersEvent.f();
        Intrinsics.checkNotNullExpressionValue(oVarF, "getCharacters(...)");
        this.characterFinderItem = oVarF;
        ap.a aVar = this.backgroundMessageMediator;
        RecyclerView.h<?> adapter = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
            aVar = null;
        }
        aVar.a();
        if (listE == null || listE.isEmpty()) {
            E0();
        } else {
            com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
            ro.j jVar2 = this.binding;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            wVar.t(jVar2, resources, false);
        }
        ap.b<Character, gp.x> bVar = this.characterAdapterHandler;
        if (bVar != null) {
            Intrinsics.checkNotNull(bVar);
            com.google.common.collect.o<String, gp.x> oVar = this.characterFinderItem;
            if (oVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("characterFinderItem");
                oVar = null;
            }
            bVar.d(listE, oVar);
            com.disney.wdpro.facilityui.fragments.finders.adapters.b bVar2 = this.expandableListAdapter;
            if (bVar2 != null) {
                bVar2.i0(this.characterAdapterHandler);
            }
            com.disney.wdpro.facilityui.fragments.finders.adapters.b bVar3 = this.expandableListAdapter;
            if (bVar3 != null) {
                bVar3.notifyDataSetChanged();
            }
        }
        Intrinsics.checkNotNull(listE);
        this.characterKeysList = listE;
        ro.j jVar3 = this.binding;
        if (jVar3 != null && (recyclerView2 = jVar3.mapListView) != null) {
            adapter = recyclerView2.getAdapter();
        }
        RecyclerView.h<?> hVar = this.wrappedExpandableListAdapter;
        if (adapter != hVar && (jVar = this.binding) != null && (recyclerView = jVar.mapListView) != null) {
            recyclerView.setAdapter(hVar);
        }
        com.disney.wdpro.facilityui.fragments.finders.adapters.b bVar4 = this.expandableListAdapter;
        if (bVar4 != null) {
            bVar4.notifyDataSetChanged();
        }
    }

    private final void Z0(List<? extends gp.x> facilities) {
        ro.j jVar;
        LinearLayout linearLayout;
        ro.j jVar2;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<? extends gp.x> list = facilities;
        if ((list == null || list.isEmpty()) && !this.showErrorMessages) {
            this.showErrorMessages = true;
            return;
        }
        RecyclerView.h adapter = null;
        if (list != null && !list.isEmpty()) {
            com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
            ro.j jVar3 = this.binding;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            wVar.t(jVar3, resources, false);
            getFinderListAdapter().m0(facilities);
            ro.j jVar4 = this.binding;
            if (jVar4 != null && (recyclerView2 = jVar4.mapListView) != null) {
                adapter = recyclerView2.getAdapter();
            }
            if (adapter == getFinderListAdapter() || (jVar2 = this.binding) == null || (recyclerView = jVar2.mapListView) == null) {
                return;
            }
            recyclerView.setAdapter(getFinderListAdapter());
            return;
        }
        Boolean bool = this.isSearch;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            E0();
            return;
        }
        RecyclerView.h hVar = this.backgroundMessageMediator;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
        } else {
            adapter = hVar;
        }
        adapter.e();
        Context context = getContext();
        if (context != null && (jVar = this.binding) != null && (linearLayout = jVar.noResultsView) != null) {
            linearLayout.setBackgroundColor(androidx.core.content.a.getColor(context, com.disney.wdpro.facilityui.g2.search_background_color));
        }
        com.disney.wdpro.facilityui.util.w wVar2 = com.disney.wdpro.facilityui.util.w.INSTANCE;
        ro.j jVar5 = this.binding;
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        wVar2.t(jVar5, resources2, true);
    }

    private final void observeLiveData() {
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var = this.finderListViewModel;
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = null;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var = null;
        }
        manage(l0Var.s()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.a
            public final Object invoke(Object obj) {
                return o.F0(this.a, (CategoryListItem) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var2 = this.finderListViewModel;
        if (l0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var2 = null;
        }
        manage(l0Var2.u()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.f
            public final Object invoke(Object obj) {
                return o.G0(this.a, (List) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var3 = this.finderListViewModel;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var3 = null;
        }
        androidx.lifecycle.m0<Boolean> m0VarE = l0Var3.E();
        if (m0VarE != null) {
            manage(m0VarE).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.g
                public final Object invoke(Object obj) {
                    return o.K0(this.a, (Boolean) obj);
                }
            }));
        }
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var4 = this.finderListViewModel;
        if (l0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var4 = null;
        }
        manage(l0Var4.r()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.h
            public final Object invoke(Object obj) {
                return o.L0(this.a, (com.disney.wdpro.facilityui.event.e) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var5 = this.finderListViewModel;
        if (l0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var5 = null;
        }
        manage(l0Var5.F()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.i
            public final Object invoke(Object obj) {
                return o.M0(this.a, (com.disney.wdpro.facilityui.event.i) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var6 = this.finderListViewModel;
        if (l0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var6 = null;
        }
        manage(l0Var6.B()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.j
            public final Object invoke(Object obj) {
                return o.O0(this.a, (com.disney.wdpro.facilityui.event.g) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var7 = this.finderListViewModel;
        if (l0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var7 = null;
        }
        manage(l0Var7.t()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.k
            public final Object invoke(Object obj) {
                return o.P0(this.a, (Pair) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var8 = this.finderListViewModel;
        if (l0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var8 = null;
        }
        manage(l0Var8.C()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.l
            public final Object invoke(Object obj) {
                return o.Q0(this.a, (Void) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var9 = this.finderListViewModel;
        if (l0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var9 = null;
        }
        manage(l0Var9.D()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.m
            public final Object invoke(Object obj) {
                return o.R0(this.a, (ListError) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var2 = this.finderViewModel;
        if (g1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            g1Var = g1Var2;
        }
        manage(g1Var.k0()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.n
            public final Object invoke(Object obj) {
                return o.S0(this.a, (Float) obj);
            }
        }));
    }

    @NotNull
    public final com.disney.wdpro.facilityui.manager.m A0() {
        com.disney.wdpro.facilityui.manager.m mVar = this.facilityTypeContainer;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityTypeContainer");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.facilityui.search.h B0() {
        com.disney.wdpro.facilityui.search.h hVar = this.searchScreenAnalytics;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchScreenAnalytics");
        return null;
    }

    @NotNull
    public final List<gp.a0> C0() {
        List<gp.a0> list = this.themeParks;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeParks");
        return null;
    }

    @Override // ap.e
    public void O(boolean isExpand, int groupPosition, @Nullable gp.x finderItem) {
        ro.j jVar;
        RecyclerView recyclerView;
        if (finderItem != null && finderItem.getBuildingFacilityType().getType() == gp.w.a.CHARACTERS) {
            if (this.characterKeysList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("characterKeysList");
            }
            List<Character> list = this.characterKeysList;
            RecyclerView.q qVar = null;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("characterKeysList");
                list = null;
            }
            if (list.size() - 1 != groupPosition || (jVar = this.binding) == null || (recyclerView = jVar.mapListView) == null) {
                return;
            }
            RecyclerView.q qVar2 = this.layoutManager;
            if (qVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            } else {
                qVar = qVar2;
            }
            recyclerView.smoothScrollToPosition(qVar.getItemCount() - 1);
        }
    }

    public final void a1(@NotNull String title, @NotNull String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        ro.j jVar = this.binding;
        if (jVar != null) {
            jVar.viewNoResultsTitle.setText(title);
            jVar.viewNoResultsSubtitle.setText(subtitle);
            com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
            ro.j jVar2 = this.binding;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            wVar.t(jVar2, resources, true);
        }
    }

    public final void b1() {
        a1(com.disney.wdpro.commons.utils.m.a(getString(com.disney.wdpro.facilityui.o2.finder_list_internet_required)), com.disney.wdpro.commons.utils.m.a(getString(com.disney.wdpro.facilityui.o2.finder_list_please_check_connection)));
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final com.disney.wdpro.facilityui.adapters.e getFinderListAdapter() {
        com.disney.wdpro.facilityui.adapters.e eVar = this.finderListAdapter;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderListAdapter");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    @NotNull
    public /* bridge */ List<View> getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    @NotNull
    public List<View> getInsetTargetViews() {
        RecyclerView recyclerView;
        List<View> listListOf;
        ro.j jVar = this.binding;
        return (jVar == null || (recyclerView = jVar.mapListView) == null || (listListOf = CollectionsKt.listOf(recyclerView)) == null) ? CollectionsKt.emptyList() : listListOf;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // ap.e
    public void h(@NotNull final View view, final boolean previouslyExpanded, final int position, @NotNull final String characterId) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(characterId, LinkBandReceiver.CHARACTER_ID);
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.e
            @Override // java.lang.Runnable
            public final void run() {
                o.T0(previouslyExpanded, view, this, position, characterId);
            }
        }, 600L);
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.navigator = (bn.b) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(VIEWMODEL) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.lang.Class<com.disney.wdpro.facilityui.viewmodels.FinderListViewModel>");
        Class cls = (Class) serializable;
        this.isSearch = Boolean.valueOf(Intrinsics.areEqual(cls, com.disney.wdpro.facilityui.search.l0.class));
        this.finderListViewModel = (com.disney.wdpro.facilityui.viewmodels.l0) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(cls);
        this.finderViewModel = (com.disney.wdpro.facilityui.viewmodels.g1) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(com.disney.wdpro.facilityui.viewmodels.g1.class);
        observeLiveData();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        LinearLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ro.j jVarC = ro.j.c(inflater, container, false);
        this.binding = jVarC;
        return (jVarC == null || (root = jVarC.getRoot()) == null) ? inflater.inflate(com.disney.wdpro.facilityui.m2.fragment_map_list, container, false) : root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(@NotNull View viewCreated, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        RecyclerView recyclerView6;
        Intrinsics.checkNotNullParameter(viewCreated, "viewCreated");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(viewCreated, savedInstanceState);
        ro.j jVar = this.binding;
        if (jVar != null && (recyclerView6 = jVar.mapListView) != null) {
            recyclerView6.addItemDecoration(new com.disney.wdpro.support.widget.i(requireActivity(), 16, 16, true));
        }
        ro.j jVar2 = this.binding;
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = null;
        this.backgroundMessageMediator = new ap.a(jVar2 != null ? jVar2.noResultsView : null, getGlueTextUtil());
        com.disney.wdpro.support.views.g0 g0Var = new com.disney.wdpro.support.views.g0(getContext(), new com.disney.wdpro.support.views.g0.b() { // from class: com.disney.wdpro.facilityui.fragments.b
            public final void a(View view, int i) {
                o.U0(this.a, view, i);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.layoutManager = linearLayoutManager;
        ro.j jVar3 = this.binding;
        if (jVar3 != null && (recyclerView5 = jVar3.mapListView) != null) {
            recyclerView5.setLayoutManager(linearLayoutManager);
        }
        ro.j jVar4 = this.binding;
        if (jVar4 != null && (recyclerView4 = jVar4.mapListView) != null) {
            recyclerView4.setItemAnimator(new mf0.c());
        }
        ro.j jVar5 = this.binding;
        if (jVar5 != null && (recyclerView3 = jVar5.mapListView) != null) {
            recyclerView3.setHasFixedSize(true);
        }
        ro.j jVar6 = this.binding;
        if (jVar6 != null && (recyclerView2 = jVar6.mapListView) != null) {
            recyclerView2.addOnItemTouchListener(g0Var);
        }
        ro.j jVar7 = this.binding;
        if (jVar7 != null && (recyclerView = jVar7.mapListView) != null) {
            recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return o.V0(this.a, view, motionEvent);
                }
            });
        }
        ro.j jVar8 = this.binding;
        if (jVar8 != null && (linearLayout = jVar8.mapListFragmentContainer) != null) {
            linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.d
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return o.W0(this.a, view, motionEvent);
                }
            });
        }
        com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
        ro.j jVar9 = this.binding;
        com.disney.wdpro.facilityui.viewmodels.l0 l0Var = this.finderListViewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var = null;
        }
        wVar.m(jVar9, l0Var);
        ro.j jVar10 = this.binding;
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var2 = this.finderViewModel;
        if (g1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            g1Var = g1Var2;
        }
        wVar.j(jVar10, g1Var);
    }

    public final void x0() {
        com.disney.wdpro.facilityui.util.w.INSTANCE.g(this.binding, getGlueTextUtil());
    }

    @NotNull
    public final com.disney.wdpro.facilityui.fragments.finder.d y0() {
        com.disney.wdpro.facilityui.fragments.finder.d dVar = this.facilityDetailNavigationProvider;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDetailNavigationProvider");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.facilityui.business.u z0() {
        com.disney.wdpro.facilityui.business.u uVar = this.facilityLocationRule;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityLocationRule");
        return null;
    }
}
