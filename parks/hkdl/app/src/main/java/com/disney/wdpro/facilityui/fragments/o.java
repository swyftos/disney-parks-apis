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
import au.SearchFinderItem;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Character;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import iu.ListError;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ¶\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002·\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000b2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\b'\u0010(J)\u0010-\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b-\u0010.J/\u00103\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u000b¢\u0006\u0004\b5\u0010\u0005J\r\u00106\u001a\u00020\u000b¢\u0006\u0004\b6\u0010\u0005J\u001d\u00109\u001a\u00020\u000b2\u0006\u00107\u001a\u0002012\u0006\u00108\u001a\u000201¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000201H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010\u0005J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0016¢\u0006\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R(\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010?\"\u0004\ba\u0010\u0015R\"\u0010c\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR(\u0010j\u001a\b\u0012\u0004\u0012\u00020i0\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010_\u001a\u0004\bk\u0010?\"\u0004\bl\u0010\u0015R(\u0010m\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010_\u001a\u0004\bn\u0010?\"\u0004\bo\u0010\u0015R\"\u0010q\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R'\u0010\u007f\u001a\u00020~8\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0017\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u000e\u0010\u0098\u0001R\u001f\u0010\u009a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010\\8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010_R&\u0010\u009c\u0001\u001a\u000f\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00120\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R \u0010¢\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R)\u0010¨\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0099\u0001\u0012\u0004\u0012\u00020\u0012\u0018\u00010§\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0019\u0010\u00ad\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010²\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001b\u0010´\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001¨\u0006¸\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/o;", "Lcom/disney/wdpro/commons/f;", "Lkt/e;", "Ls70/b0;", "<init>", "()V", "Landroid/view/View;", "view", "", "L2", "(Landroid/view/View;)Z", "", "N2", "Lws/e;", "charactersEvent", "d3", "(Lws/e;)V", "", "Lau/x;", "facilities", "e3", "(Ljava/util/List;)V", "c3", "M2", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "viewCreated", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "isExpand", "", "groupPosition", "finderItem", "A1", "(ZILau/x;)V", "previouslyExpanded", "position", "", "characterId", "A", "(Landroid/view/View;ZILjava/lang/String;)V", "D2", "g3", "title", "subtitle", "f3", "(Ljava/lang/String;Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "getInsetTargetViews", "()Ljava/util/List;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lqt/m;", "facilityManager", "Lqt/m;", "getFacilityManager", "()Lqt/m;", "setFacilityManager", "(Lqt/m;)V", "Lns/e;", "finderListAdapter", "Lns/e;", "H2", "()Lns/e;", "setFinderListAdapter", "(Lns/e;)V", "Lqt/j;", "facilityTypeContainer", "Lqt/j;", "G2", "()Lqt/j;", "setFacilityTypeContainer", "(Lqt/j;)V", "", "Lau/z;", "parkHours", "Ljava/util/List;", "getParkHours", "setParkHours", "Ljs/d0;", "schedulesRepository", "Ljs/d0;", "getSchedulesRepository", "()Ljs/d0;", "setSchedulesRepository", "(Ljs/d0;)V", "Lau/a0;", "properties", "getProperties", "setProperties", "themeParks", "K2", "setThemeParks", "Lqs/u;", "facilityLocationRule", "Lqs/u;", "F2", "()Lqs/u;", "setFacilityLocationRule", "(Lqs/u;)V", "Ljt/d;", "facilityDetailNavigationProvider", "Ljt/d;", "E2", "()Ljt/d;", "setFacilityDetailNavigationProvider", "(Ljt/d;)V", "Leu/h;", "searchScreenAnalytics", "Leu/h;", "J2", "()Leu/h;", "setSearchScreenAnalytics", "(Leu/h;)V", "Lbp/l;", "glueTextUtil", "Lbp/l;", "I2", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "Liu/l0;", "finderListViewModel", "Liu/l0;", "Liu/g1;", "finderViewModel", "Liu/g1;", "Lkt/a;", "backgroundMessageMediator", "Lkt/a;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lws/e;", "Lcom/disney/wdpro/facility/model/Character;", "characterKeysList", "Lcom/google/common/collect/k;", "characterFinderItem", "Lcom/google/common/collect/k;", "Llt/b;", "expandableListAdapter", "Llt/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "wrappedExpandableListAdapter", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "expandableItemManager", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "Lkt/b;", "characterAdapterHandler", "Lkt/b;", "Lrs/j;", "binding", "Lrs/j;", "showErrorMessages", "Z", "Lvo/b;", "navigator", "Lvo/b;", "expandedItemsCount", "I", "isSearch", "Ljava/lang/Boolean;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class o extends com.disney.wdpro.commons.f implements kt.e, s70.b0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private kt.a backgroundMessageMediator;
    private rs.j binding;
    private kt.b<Character, au.x> characterAdapterHandler;
    private com.google.common.collect.k<String, au.x> characterFinderItem;
    private List<Character> characterKeysList;
    private ws.e charactersEvent;
    private RecyclerViewExpandableItemManager expandableItemManager;
    private lt.b expandableListAdapter;
    private int expandedItemsCount;

    @Inject
    public jt.d facilityDetailNavigationProvider;

    @Inject
    public qs.u facilityLocationRule;

    @Inject
    public qt.m facilityManager;

    @Inject
    public qt.j facilityTypeContainer;

    @Inject
    public ns.e finderListAdapter;
    private iu.l0 finderListViewModel;
    private iu.g1 finderViewModel;

    @Inject
    public bp.l glueTextUtil;
    private LinearLayoutManager layoutManager;
    private vo.b navigator;

    @Inject
    public List<au.z> parkHours;

    @Inject
    public List<au.a0> properties;

    @Inject
    public js.d0 schedulesRepository;

    @Inject
    public eu.h searchScreenAnalytics;

    @Inject
    public List<au.z> themeParks;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    private RecyclerView.h<?> wrappedExpandableListAdapter;
    private boolean showErrorMessages = true;
    private Boolean isSearch = Boolean.FALSE;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.o$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/o$a;", "", "<init>", "()V", "Liu/l0;", "T", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/facilityui/fragments/o;", "a", "(Ljava/lang/Class;)Lcom/disney/wdpro/facilityui/fragments/o;", "", "VIEWMODEL", "Ljava/lang/String;", "", "MARGIN_LINE_DIVIDER", "I", "ON_EXPAND_FOCUS_DELAY", "RESULT_DETAIL_PAGE", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T extends iu.l0> o a(Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            o oVar = new o();
            Bundle bundle = new Bundle();
            bundle.putSerializable("viewModelKey", clazz);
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

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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

    private final boolean L2(View view) {
        v80.s.c(view);
        return false;
    }

    private final void M2() {
        iu.l0 l0Var = this.finderListViewModel;
        kt.a aVar = null;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var = null;
        }
        if (l0Var instanceof iu.g1) {
            iu.g1 g1Var = (iu.g1) l0Var;
            if (!g1Var.X0()) {
                g3();
            } else if (g1Var.Y0()) {
                kt.a aVar2 = this.backgroundMessageMediator;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
                } else {
                    aVar = aVar2;
                }
                aVar.c();
            } else {
                CategoryListItem.ClientPopulated clientPopulated = CategoryListItem.ClientPopulated.CHARACTERS;
                CategoryListItem categoryListItemP0 = g1Var.P0();
                if (clientPopulated == (categoryListItemP0 != null ? categoryListItemP0.getClientPopulated() : null)) {
                    kt.a aVar3 = this.backgroundMessageMediator;
                    if (aVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
                    } else {
                        aVar = aVar3;
                    }
                    aVar.b();
                } else {
                    kt.a aVar4 = this.backgroundMessageMediator;
                    if (aVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
                    } else {
                        aVar = aVar4;
                    }
                    aVar.d();
                }
            }
            gu.w wVar = gu.w.INSTANCE;
            rs.j jVar = this.binding;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            wVar.t(jVar, resources, true);
        }
    }

    private final void N2() {
        iu.l0 l0Var = this.finderListViewModel;
        iu.g1 g1Var = null;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var = null;
        }
        manage(l0Var.F()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.a
            public final Object invoke(Object obj) {
                return o.O2(this.a, (CategoryListItem) obj);
            }
        }));
        iu.l0 l0Var2 = this.finderListViewModel;
        if (l0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var2 = null;
        }
        manage(l0Var2.H()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.f
            public final Object invoke(Object obj) {
                return o.P2(this.a, (List) obj);
            }
        }));
        iu.l0 l0Var3 = this.finderListViewModel;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var3 = null;
        }
        androidx.lifecycle.m0<Boolean> m0VarR = l0Var3.R();
        if (m0VarR != null) {
            manage(m0VarR).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.g
                public final Object invoke(Object obj) {
                    return o.Q2(this.a, (Boolean) obj);
                }
            }));
        }
        iu.l0 l0Var4 = this.finderListViewModel;
        if (l0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var4 = null;
        }
        manage(l0Var4.E()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.h
            public final Object invoke(Object obj) {
                return o.R2(this.a, (ws.e) obj);
            }
        }));
        iu.l0 l0Var5 = this.finderListViewModel;
        if (l0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var5 = null;
        }
        manage(l0Var5.S()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.i
            public final Object invoke(Object obj) {
                return o.S2(this.a, (ws.i) obj);
            }
        }));
        iu.l0 l0Var6 = this.finderListViewModel;
        if (l0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var6 = null;
        }
        manage(l0Var6.O()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.j
            public final Object invoke(Object obj) {
                return o.T2(this.a, (ws.g) obj);
            }
        }));
        iu.l0 l0Var7 = this.finderListViewModel;
        if (l0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var7 = null;
        }
        manage(l0Var7.G()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.k
            public final Object invoke(Object obj) {
                return o.U2(this.a, (Pair) obj);
            }
        }));
        iu.l0 l0Var8 = this.finderListViewModel;
        if (l0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var8 = null;
        }
        manage(l0Var8.P()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.l
            public final Object invoke(Object obj) {
                return o.V2(this.a, (Void) obj);
            }
        }));
        iu.l0 l0Var9 = this.finderListViewModel;
        if (l0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var9 = null;
        }
        manage(l0Var9.Q()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.m
            public final Object invoke(Object obj) {
                return o.W2(this.a, (ListError) obj);
            }
        }));
        iu.g1 g1Var2 = this.finderViewModel;
        if (g1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            g1Var = g1Var2;
        }
        manage(g1Var.w0()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.n
            public final Object invoke(Object obj) {
                return o.X2(this.a, (Float) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(o oVar, CategoryListItem categoryListItem) {
        TextView textView;
        oVar.c3();
        rs.j jVar = oVar.binding;
        if (jVar != null && (textView = jVar.categoriesListTitle) != null) {
            textView.setText(categoryListItem != null ? categoryListItem.getName() : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P2(o oVar, List list) {
        TextView textView;
        RecyclerViewExpandableItemManager recyclerViewExpandableItemManager = oVar.expandableItemManager;
        if (recyclerViewExpandableItemManager != null) {
            recyclerViewExpandableItemManager.r();
        }
        oVar.wrappedExpandableListAdapter = null;
        oVar.expandableListAdapter = null;
        oVar.characterAdapterHandler = null;
        oVar.expandableItemManager = null;
        oVar.e3(list);
        int size = list != null ? list.size() : 0;
        rs.j jVar = oVar.binding;
        if (jVar != null && (textView = jVar.categoriesListCounter) != null) {
            gu.w wVar = gu.w.INSTANCE;
            Resources resources = oVar.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            textView.setText(wVar.i(resources, size, oVar.I2()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q2(o oVar, Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                gu.w wVar = gu.w.INSTANCE;
                rs.j jVar = oVar.binding;
                iu.l0 l0Var = oVar.finderListViewModel;
                if (l0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
                    l0Var = null;
                }
                wVar.r(jVar, l0Var, oVar.H2());
            } else {
                gu.w.INSTANCE.e(oVar.binding);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R2(o oVar, ws.e eVar) {
        o oVar2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNull(eVar);
        oVar.charactersEvent = eVar;
        if (oVar.expandableItemManager == null) {
            RecyclerView.h<?> hVarD = null;
            RecyclerViewExpandableItemManager recyclerViewExpandableItemManager = new RecyclerViewExpandableItemManager((Parcelable) null);
            oVar.expandableItemManager = recyclerViewExpandableItemManager;
            rs.j jVar = oVar.binding;
            if (jVar != null && (recyclerView = jVar.mapListView) != null) {
                recyclerViewExpandableItemManager.a(recyclerView);
            }
            oVar2 = oVar;
            lt.a aVar = new lt.a(oVar2, oVar.G2().a(au.w.a.CHARACTERS), oVar.K2(), oVar.F2(), oVar.expandableItemManager);
            oVar2.characterAdapterHandler = aVar;
            lt.b bVar = new lt.b(aVar);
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
        oVar2.d3(eVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(o oVar, ws.i iVar) {
        oVar.H2().Y(iVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(o oVar, ws.g gVar) {
        oVar.H2().X(gVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(o oVar, Pair pair) {
        NavigationEntry<?> navigationEntryC;
        if (pair != null) {
            if (pair.getFirst() instanceof SearchFinderItem) {
                Object first = pair.getFirst();
                Intrinsics.checkNotNull(first, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.SearchFinderItem");
                navigationEntryC = new DeepLinkNavigationEntry.b(((SearchFinderItem) first).m()).build2();
            } else {
                jt.d dVarE2 = oVar.E2();
                androidx.fragment.app.r rVarRequireActivity = oVar.requireActivity();
                Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
                navigationEntryC = jt.d.c(dVarE2, rVarRequireActivity, (au.x) pair.getFirst(), false, (au.q) pair.getSecond(), 3, null, false, null, null, null, 992, null);
            }
            vo.b bVar = oVar.navigator;
            if (bVar != null) {
                bVar.navigate(null, navigationEntryC);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V2(o oVar, Void r1) {
        RecyclerView recyclerView;
        rs.j jVar = oVar.binding;
        if (jVar != null && (recyclerView = jVar.mapListView) != null) {
            recyclerView.K1(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(o oVar, ListError listError) {
        if (listError != null) {
            oVar.f3(listError.getErrorTitle(), listError.getErrorMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X2(o oVar, Float f) {
        gu.w wVar = gu.w.INSTANCE;
        rs.j jVar = oVar.binding;
        Intrinsics.checkNotNull(f);
        gu.w.p(wVar, jVar, f.floatValue(), null, null, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y2(boolean z, View view, o oVar, int i, String str) {
        RecyclerView recyclerView;
        RecyclerView.q layoutManager;
        com.google.common.collect.k<String, au.x> kVar = null;
        if (z) {
            view.sendAccessibilityEvent(8);
        } else {
            rs.j jVar = oVar.binding;
            View viewFindViewByPosition = (jVar == null || (recyclerView = jVar.mapListView) == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(i + oVar.expandedItemsCount + 1);
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.sendAccessibilityEvent(8);
            } else {
                view.sendAccessibilityEvent(8);
            }
        }
        int i2 = oVar.expandedItemsCount;
        com.google.common.collect.k<String, au.x> kVar2 = oVar.characterFinderItem;
        if (kVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("characterFinderItem");
        } else {
            kVar = kVar2;
        }
        oVar.expandedItemsCount = i2 + (kVar.J(str).size() * (z ? -1 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z2(o oVar, View view, int i) {
        RecyclerView recyclerView;
        rs.j jVar = oVar.binding;
        iu.l0 l0Var = null;
        RecyclerView.f0 f0VarZ0 = (jVar == null || (recyclerView = jVar.mapListView) == null) ? null : recyclerView.z0(view);
        ns.f fVar = f0VarZ0 instanceof ns.f ? (ns.f) f0VarZ0 : null;
        if ((fVar != null ? fVar.finderItem : null) != null) {
            iu.l0 l0Var2 = oVar.finderListViewModel;
            if (l0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            } else {
                l0Var = l0Var2;
            }
            au.x xVar = fVar.finderItem;
            Intrinsics.checkNotNullExpressionValue(xVar, "finderItem");
            l0Var.N(xVar, i + 1);
            Boolean bool = oVar.isSearch;
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                oVar.J2().a(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a3(o oVar, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(view);
        return oVar.L2(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b3(o oVar, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(view);
        return oVar.L2(view);
    }

    private final void c3() {
        RecyclerView.h adapter;
        rs.j jVar = this.binding;
        if (jVar == null || (adapter = jVar.mapListView.getAdapter()) == null || adapter.getItemCount() <= 0) {
            return;
        }
        jVar.mapListView.K1(0);
    }

    private final void d3(ws.e charactersEvent) {
        rs.j jVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.charactersEvent = charactersEvent;
        List<Character> listE = charactersEvent.e();
        com.google.common.collect.k<String, au.x> kVarF = charactersEvent.f();
        Intrinsics.checkNotNullExpressionValue(kVarF, "getCharacters(...)");
        this.characterFinderItem = kVarF;
        kt.a aVar = this.backgroundMessageMediator;
        RecyclerView.h<?> adapter = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
            aVar = null;
        }
        aVar.a();
        if (listE == null || listE.isEmpty()) {
            M2();
        } else {
            gu.w wVar = gu.w.INSTANCE;
            rs.j jVar2 = this.binding;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            wVar.t(jVar2, resources, false);
        }
        kt.b<Character, au.x> bVar = this.characterAdapterHandler;
        if (bVar != null) {
            Intrinsics.checkNotNull(bVar);
            com.google.common.collect.k<String, au.x> kVar = this.characterFinderItem;
            if (kVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("characterFinderItem");
                kVar = null;
            }
            bVar.c(listE, kVar);
            lt.b bVar2 = this.expandableListAdapter;
            if (bVar2 != null) {
                bVar2.P(this.characterAdapterHandler);
            }
            lt.b bVar3 = this.expandableListAdapter;
            if (bVar3 != null) {
                bVar3.notifyDataSetChanged();
            }
        }
        Intrinsics.checkNotNull(listE);
        this.characterKeysList = listE;
        rs.j jVar3 = this.binding;
        if (jVar3 != null && (recyclerView2 = jVar3.mapListView) != null) {
            adapter = recyclerView2.getAdapter();
        }
        RecyclerView.h<?> hVar = this.wrappedExpandableListAdapter;
        if (adapter != hVar && (jVar = this.binding) != null && (recyclerView = jVar.mapListView) != null) {
            recyclerView.setAdapter(hVar);
        }
        lt.b bVar4 = this.expandableListAdapter;
        if (bVar4 != null) {
            bVar4.notifyDataSetChanged();
        }
    }

    private final void e3(List<? extends au.x> facilities) {
        rs.j jVar;
        LinearLayout linearLayout;
        rs.j jVar2;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<? extends au.x> list = facilities;
        if ((list == null || list.isEmpty()) && !this.showErrorMessages) {
            this.showErrorMessages = true;
            return;
        }
        RecyclerView.h adapter = null;
        if (list != null && !list.isEmpty()) {
            gu.w wVar = gu.w.INSTANCE;
            rs.j jVar3 = this.binding;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            wVar.t(jVar3, resources, false);
            H2().T(facilities);
            rs.j jVar4 = this.binding;
            if (jVar4 != null && (recyclerView2 = jVar4.mapListView) != null) {
                adapter = recyclerView2.getAdapter();
            }
            if (adapter == H2() || (jVar2 = this.binding) == null || (recyclerView = jVar2.mapListView) == null) {
                return;
            }
            recyclerView.setAdapter(H2());
            return;
        }
        Boolean bool = this.isSearch;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            M2();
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
            linearLayout.setBackgroundColor(androidx.core.content.a.getColor(context, ls.f2.search_background_color));
        }
        gu.w wVar2 = gu.w.INSTANCE;
        rs.j jVar5 = this.binding;
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        wVar2.t(jVar5, resources2, true);
    }

    @Override // kt.e
    public void A(final View view, final boolean previouslyExpanded, final int position, final String characterId) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(characterId, "characterId");
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.e
            @Override // java.lang.Runnable
            public final void run() {
                o.Y2(previouslyExpanded, view, this, position, characterId);
            }
        }, 600L);
    }

    @Override // kt.e
    public void A1(boolean isExpand, int groupPosition, au.x finderItem) {
        rs.j jVar;
        RecyclerView recyclerView;
        if (finderItem != null && finderItem.F1().getType() == au.w.a.CHARACTERS) {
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
            recyclerView.T1(qVar.getItemCount() - 1);
        }
    }

    public final void D2() {
        gu.w.INSTANCE.g(this.binding, I2());
    }

    public final jt.d E2() {
        jt.d dVar = this.facilityDetailNavigationProvider;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDetailNavigationProvider");
        return null;
    }

    public final qs.u F2() {
        qs.u uVar = this.facilityLocationRule;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityLocationRule");
        return null;
    }

    public final qt.j G2() {
        qt.j jVar = this.facilityTypeContainer;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityTypeContainer");
        return null;
    }

    public final ns.e H2() {
        ns.e eVar = this.finderListAdapter;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderListAdapter");
        return null;
    }

    public final bp.l I2() {
        bp.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final eu.h J2() {
        eu.h hVar = this.searchScreenAnalytics;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchScreenAnalytics");
        return null;
    }

    public final List<au.z> K2() {
        List<au.z> list = this.themeParks;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeParks");
        return null;
    }

    public final void f3(String title, String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        rs.j jVar = this.binding;
        if (jVar != null) {
            jVar.viewNoResultsTitle.setText(title);
            jVar.viewNoResultsSubtitle.setText(subtitle);
            gu.w wVar = gu.w.INSTANCE;
            rs.j jVar2 = this.binding;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            wVar.t(jVar2, resources, true);
        }
    }

    public final void g3() {
        f3(bp.m.a(getString(ls.n2.finder_list_internet_required)), bp.m.a(getString(ls.n2.finder_list_please_check_connection)));
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public /* bridge */ List<View> getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    public List<View> getInsetTargetViews() {
        RecyclerView recyclerView;
        List<View> listListOf;
        rs.j jVar = this.binding;
        return (jVar == null || (recyclerView = jVar.mapListView) == null || (listListOf = CollectionsKt.listOf(recyclerView)) == null) ? CollectionsKt.emptyList() : listListOf;
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.f
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        super.onAttach(context);
        this.navigator = (vo.b) context;
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("viewModelKey") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.lang.Class<com.disney.wdpro.facilityui.viewmodels.FinderListViewModel>");
        Class cls = (Class) serializable;
        this.isSearch = Boolean.valueOf(Intrinsics.areEqual(cls, eu.l0.class));
        this.finderListViewModel = (iu.l0) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(cls);
        this.finderViewModel = (iu.g1) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(iu.g1.class);
        N2();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        LinearLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        rs.j jVarC = rs.j.c(inflater, container, false);
        this.binding = jVarC;
        return (jVarC == null || (root = jVarC.getRoot()) == null) ? inflater.inflate(ls.l2.fragment_map_list, container, false) : root;
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(View viewCreated, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        RecyclerView recyclerView6;
        Intrinsics.checkNotNullParameter(viewCreated, "viewCreated");
        super.onViewCreated(viewCreated, savedInstanceState);
        rs.j jVar = this.binding;
        if (jVar != null && (recyclerView6 = jVar.mapListView) != null) {
            recyclerView6.s(new com.disney.wdpro.support.widget.i(requireActivity(), 16, 16, true));
        }
        rs.j jVar2 = this.binding;
        iu.g1 g1Var = null;
        this.backgroundMessageMediator = new kt.a(jVar2 != null ? jVar2.noResultsView : null, I2());
        com.disney.wdpro.support.views.f0 f0Var = new com.disney.wdpro.support.views.f0(getContext(), new com.disney.wdpro.support.views.f0.b() { // from class: com.disney.wdpro.facilityui.fragments.b
            public final void a(View view, int i) {
                o.Z2(this.a, view, i);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.layoutManager = linearLayoutManager;
        rs.j jVar3 = this.binding;
        if (jVar3 != null && (recyclerView5 = jVar3.mapListView) != null) {
            recyclerView5.setLayoutManager(linearLayoutManager);
        }
        rs.j jVar4 = this.binding;
        if (jVar4 != null && (recyclerView4 = jVar4.mapListView) != null) {
            recyclerView4.setItemAnimator(new ye0.c());
        }
        rs.j jVar5 = this.binding;
        if (jVar5 != null && (recyclerView3 = jVar5.mapListView) != null) {
            recyclerView3.setHasFixedSize(true);
        }
        rs.j jVar6 = this.binding;
        if (jVar6 != null && (recyclerView2 = jVar6.mapListView) != null) {
            recyclerView2.v(f0Var);
        }
        rs.j jVar7 = this.binding;
        if (jVar7 != null && (recyclerView = jVar7.mapListView) != null) {
            recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return o.a3(this.a, view, motionEvent);
                }
            });
        }
        rs.j jVar8 = this.binding;
        if (jVar8 != null && (linearLayout = jVar8.mapListFragmentContainer) != null) {
            linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.d
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return o.b3(this.a, view, motionEvent);
                }
            });
        }
        gu.w wVar = gu.w.INSTANCE;
        rs.j jVar9 = this.binding;
        iu.l0 l0Var = this.finderListViewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderListViewModel");
            l0Var = null;
        }
        wVar.m(jVar9, l0Var);
        rs.j jVar10 = this.binding;
        iu.g1 g1Var2 = this.finderViewModel;
        if (g1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            g1Var = g1Var2;
        }
        wVar.j(jVar10, g1Var);
    }
}
