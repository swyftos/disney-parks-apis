package com.disney.wdpro.facilityui.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import iu.ListError;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ts.CategoryItem;
import ts.FinderMapListItem;
import ts.HeaderListItem;
import ts.MapListData;
import ts.MapPinCTA;
import ts.SectionHeaderListItem;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 }2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001~B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\f2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u001f\u0010 \u001a\u00020\f2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002¢\u0006\u0004\b \u0010\u0016J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u0011J\u0019\u0010$\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J-\u0010*\u001a\u0004\u0018\u00010\u00072\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0017¢\u0006\u0004\b-\u0010.J)\u00103\u001a\u00020\f2\u0006\u0010/\u001a\u00020\t2\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b3\u00104J/\u00108\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u0002002\u0006\u00107\u001a\u00020\u0019H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0019H\u0016¢\u0006\u0004\b:\u0010;J-\u0010@\u001a\u00020\f2\u0006\u0010=\u001a\u00020<2\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012H\u0016¢\u0006\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u001c\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\"\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00130d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u001c\u0010k\u001a\b\u0012\u0002\b\u0003\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR$\u0010q\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010u\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010w\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010v¨\u0006\u007f"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/m3;", "Lcom/disney/wdpro/commons/f;", "Lmt/g;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Ls70/b0;", "<init>", "()V", "Landroid/view/View;", "view", "", "J2", "(Landroid/view/View;)Z", "", "L2", "Lts/j;", "mapListData", "b3", "(Lts/j;)V", "", "Lts/k;", "mapListItems", "c3", "(Ljava/util/List;)V", "a3", "e3", "", "title", "subtitle", "d3", "(Ljava/lang/String;Ljava/lang/String;)V", "K2", "listData", "G2", "E2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "viewCreated", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "isExpand", "", "groupPosition", "groupItem", "T1", "(ZILts/k;)V", "previouslyExpanded", "position", "characterId", "A", "(Landroid/view/View;ZILjava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "getInsetTargetViews", "()Ljava/util/List;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lnt/l;", "mapListAdapter", "Lnt/l;", "I2", "()Lnt/l;", "setMapListAdapter", "(Lnt/l;)V", "Lbp/l;", "glueTextUtil", "Lbp/l;", "H2", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "Liu/c2;", "genericMapViewModel", "Liu/c2;", "Lkt/a;", "backgroundMessageMediator", "Lkt/a;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "characterKeysList", "Ljava/util/List;", "Lcom/google/common/collect/k;", "characterFinderItem", "Lcom/google/common/collect/k;", "Lmt/d;", "expandableListAdapter", "Lmt/d;", "Landroidx/recyclerview/widget/RecyclerView$h;", "wrappedExpandableListAdapter", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "expandableItemManager", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "Lmt/e;", "characterAdapterHandler", "Lmt/e;", "showErrorMessages", "Z", "expandedItemsCount", "I", "isSearch", "Ljava/lang/Boolean;", "Lrs/j;", "binding", "Lrs/j;", "previousBottomSheetState", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapListFragment.kt\ncom/disney/wdpro/facilityui/fragments/GenericMapListFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,420:1\n1915#2,2:421\n*S KotlinDebug\n*F\n+ 1 GenericMapListFragment.kt\ncom/disney/wdpro/facilityui/fragments/GenericMapListFragment\n*L\n148#1:421,2\n*E\n"})
public final class m3 extends com.disney.wdpro.commons.f implements mt.g, ActionHandler, s70.b0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private kt.a backgroundMessageMediator;
    private rs.j binding;
    private mt.e<ts.k, ts.k> characterAdapterHandler;
    private com.google.common.collect.k<String, ts.k> characterFinderItem;
    private List<? extends ts.k> characterKeysList;
    private RecyclerViewExpandableItemManager expandableItemManager;
    private mt.d expandableListAdapter;
    private int expandedItemsCount;
    private iu.c2 genericMapViewModel;

    @Inject
    public bp.l glueTextUtil;
    private LinearLayoutManager layoutManager;

    @Inject
    public nt.l mapListAdapter;
    private int previousBottomSheetState;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    private RecyclerView.h<?> wrappedExpandableListAdapter;
    private boolean showErrorMessages = true;
    private Boolean isSearch = Boolean.FALSE;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.m3$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/m3$a;", "", "<init>", "()V", "Liu/c2;", "T", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/facilityui/fragments/m3;", "a", "(Ljava/lang/Class;)Lcom/disney/wdpro/facilityui/fragments/m3;", "", "VIEWMODEL", "Ljava/lang/String;", "", "MARGIN_LINE_DIVIDER", "I", "ON_EXPAND_FOCUS_DELAY", "CHARACTERS", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T extends iu.c2> m3 a(Class<iu.c2> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            m3 m3Var = new m3();
            Bundle bundle = new Bundle();
            bundle.putSerializable("viewModelKey", clazz);
            m3Var.setArguments(bundle);
            return m3Var;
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

    private final void E2(MapListData mapListData) {
        TextView textView;
        RecyclerView recyclerView;
        if (this.expandableItemManager == null) {
            RecyclerView.h<?> hVarD = null;
            RecyclerViewExpandableItemManager recyclerViewExpandableItemManager = new RecyclerViewExpandableItemManager((Parcelable) null);
            this.expandableItemManager = recyclerViewExpandableItemManager;
            rs.j jVar = this.binding;
            if (jVar != null && (recyclerView = jVar.mapListView) != null) {
                recyclerViewExpandableItemManager.a(recyclerView);
            }
            mt.a aVar = new mt.a(this, this.expandableItemManager);
            aVar.o(new mt.a.c() { // from class: com.disney.wdpro.facilityui.fragments.b3
                @Override // mt.a.c
                public final void a(ts.k kVar) {
                    m3.F2(this.a, kVar);
                }
            });
            this.characterAdapterHandler = aVar;
            mt.d dVar = new mt.d(aVar, H2(), this);
            this.expandableListAdapter = dVar;
            RecyclerViewExpandableItemManager recyclerViewExpandableItemManager2 = this.expandableItemManager;
            if (recyclerViewExpandableItemManager2 != null) {
                Intrinsics.checkNotNull(dVar);
                hVarD = recyclerViewExpandableItemManager2.d(dVar);
            }
            this.wrappedExpandableListAdapter = hVarD;
        }
        b3(mapListData);
        int size = mapListData.a().size();
        rs.j jVar2 = this.binding;
        if (jVar2 == null || (textView = jVar2.categoriesListCounter) == null) {
            return;
        }
        gu.w wVar = gu.w.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        textView.setText(wVar.i(resources, size, H2()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F2(m3 m3Var, ts.k kVar) {
        iu.c2 c2Var = m3Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        Intrinsics.checkNotNull(kVar);
        c2Var.Y0(kVar);
    }

    private final void G2(List<? extends ts.k> listData) {
        TextView textView;
        RecyclerViewExpandableItemManager recyclerViewExpandableItemManager = this.expandableItemManager;
        if (recyclerViewExpandableItemManager != null) {
            recyclerViewExpandableItemManager.r();
        }
        this.wrappedExpandableListAdapter = null;
        this.expandableListAdapter = null;
        this.characterAdapterHandler = null;
        this.expandableItemManager = null;
        c3(listData);
        rs.j jVar = this.binding;
        if (jVar == null || (textView = jVar.categoriesListCounter) == null) {
            return;
        }
        gu.w wVar = gu.w.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        textView.setText(wVar.i(resources, listData != null ? listData.size() : 0, H2()));
    }

    private final boolean J2(View view) {
        v80.s.c(view);
        return false;
    }

    private final void K2() {
        iu.c2 c2Var = this.genericMapViewModel;
        kt.a aVar = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        if (!c2Var.B0()) {
            e3();
        } else if (c2Var.C0()) {
            kt.a aVar2 = this.backgroundMessageMediator;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
            } else {
                aVar = aVar2;
            }
            aVar.c();
        } else {
            CategoryItem categoryItem = (CategoryItem) c2Var.i0().getValue();
            if (Intrinsics.areEqual("characters", categoryItem != null ? categoryItem.getClientPopulated() : null)) {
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

    private final void L2() {
        iu.c2 c2Var = this.genericMapViewModel;
        iu.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        manage(c2Var.X()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.g3
            public final Object invoke(Object obj) {
                return m3.M2(this.a, (Integer) obj);
            }
        }));
        iu.c2 c2Var3 = this.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var3 = null;
        }
        manage(c2Var3.i0()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.h3
            public final Object invoke(Object obj) {
                return m3.N2(this.a, (CategoryItem) obj);
            }
        }));
        iu.c2 c2Var4 = this.genericMapViewModel;
        if (c2Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var4 = null;
        }
        manage(c2Var4.H0()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.i3
            public final Object invoke(Object obj) {
                return m3.O2(this.a, (MapListData) obj);
            }
        }));
        iu.c2 c2Var5 = this.genericMapViewModel;
        if (c2Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var5 = null;
        }
        manage(c2Var5.L1()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.j3
            public final Object invoke(Object obj) {
                return m3.P2(this.a, (Boolean) obj);
            }
        }));
        iu.c2 c2Var6 = this.genericMapViewModel;
        if (c2Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var6 = null;
        }
        manage(c2Var6.j1()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.k3
            public final Object invoke(Object obj) {
                return m3.Q2(this.a, (ts.k) obj);
            }
        }));
        iu.c2 c2Var7 = this.genericMapViewModel;
        if (c2Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var7 = null;
        }
        manage(c2Var7.g1()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.l3
            public final Object invoke(Object obj) {
                return m3.R2(this.a, (Void) obj);
            }
        }));
        iu.c2 c2Var8 = this.genericMapViewModel;
        if (c2Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var8 = null;
        }
        manage(c2Var8.I1()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.y2
            public final Object invoke(Object obj) {
                return m3.S2(this.a, (ListError) obj);
            }
        }));
        iu.c2 c2Var9 = this.genericMapViewModel;
        if (c2Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var9 = null;
        }
        manage(c2Var9.W()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.z2
            public final Object invoke(Object obj) {
                return m3.T2(this.a, (Float) obj);
            }
        }));
        iu.c2 c2Var10 = this.genericMapViewModel;
        if (c2Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var2 = c2Var10;
        }
        manage(c2Var2.N0()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.a3
            public final Object invoke(Object obj) {
                return m3.U2(this.a, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M2(m3 m3Var, Integer num) {
        int i = m3Var.previousBottomSheetState;
        if (num == null || num.intValue() != i) {
            Intrinsics.checkNotNull(num);
            m3Var.previousBottomSheetState = num.intValue();
            if (num.intValue() != 5) {
                gu.w.INSTANCE.g(m3Var.binding, m3Var.H2());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(m3 m3Var, CategoryItem categoryItem) {
        TextView textView;
        m3Var.a3();
        rs.j jVar = m3Var.binding;
        if (jVar != null && (textView = jVar.categoriesListTitle) != null) {
            textView.setText(categoryItem != null ? categoryItem.getName() : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(m3 m3Var, MapListData mapListData) {
        if (mapListData != null) {
            if (mapListData.b().isEmpty()) {
                m3Var.G2(mapListData.a());
            } else {
                m3Var.E2(mapListData);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P2(m3 m3Var, Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                gu.w wVar = gu.w.INSTANCE;
                rs.j jVar = m3Var.binding;
                iu.c2 c2Var = m3Var.genericMapViewModel;
                if (c2Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                    c2Var = null;
                }
                wVar.r(jVar, c2Var, m3Var.I2());
            } else {
                gu.w.INSTANCE.e(m3Var.binding);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q2(m3 m3Var, ts.k kVar) {
        MapPinCTA mapPinCTA;
        Action action;
        Lazy<MapPinCTA> lazyA = kVar.a();
        if (lazyA != null && (mapPinCTA = (MapPinCTA) lazyA.getValue()) != null && (action = mapPinCTA.getAction()) != null) {
            ActionHandler.handleAction$default(m3Var, action, (Map) null, 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R2(m3 m3Var, Void r1) {
        RecyclerView recyclerView;
        rs.j jVar = m3Var.binding;
        if (jVar != null && (recyclerView = jVar.mapListView) != null) {
            recyclerView.K1(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(m3 m3Var, ListError listError) {
        if (listError != null) {
            m3Var.d3(listError.getErrorTitle(), listError.getErrorMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(m3 m3Var, Float f) {
        gu.w wVar = gu.w.INSTANCE;
        rs.j jVar = m3Var.binding;
        Intrinsics.checkNotNull(f);
        float fFloatValue = f.floatValue();
        iu.c2 c2Var = m3Var.genericMapViewModel;
        iu.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        String str = (String) c2Var.N0().getValue();
        iu.c2 c2Var3 = m3Var.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var2 = c2Var3;
        }
        wVar.o(jVar, fFloatValue, str, c2Var2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(m3 m3Var, String str) {
        gu.w wVar = gu.w.INSTANCE;
        rs.j jVar = m3Var.binding;
        Intrinsics.checkNotNull(str);
        wVar.q(jVar, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(boolean z, View view, m3 m3Var, int i, String str) {
        RecyclerView recyclerView;
        RecyclerView.q layoutManager;
        com.google.common.collect.k<String, ts.k> kVar = null;
        if (z) {
            view.sendAccessibilityEvent(8);
        } else {
            rs.j jVar = m3Var.binding;
            View viewFindViewByPosition = (jVar == null || (recyclerView = jVar.mapListView) == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(i + m3Var.expandedItemsCount + 1);
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.sendAccessibilityEvent(8);
            } else {
                view.sendAccessibilityEvent(8);
            }
        }
        int i2 = m3Var.expandedItemsCount;
        com.google.common.collect.k<String, ts.k> kVar2 = m3Var.characterFinderItem;
        if (kVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("characterFinderItem");
        } else {
            kVar = kVar2;
        }
        m3Var.expandedItemsCount = i2 + (kVar.J(str).size() * (z ? -1 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W2(m3 m3Var, int i) {
        iu.c2 c2Var = m3Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        MapListData mapListData = (MapListData) c2Var.H0().getValue();
        return mapListData == null || i < 0 || !mapListData.b().isEmpty() || !((m3Var.I2().getItems().get(i) instanceof HeaderListItem) || (m3Var.I2().getItems().get(i) instanceof SectionHeaderListItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X2(m3 m3Var, ts.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "item");
        iu.c2 c2Var = m3Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.Y0(kVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y2(m3 m3Var, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(view);
        return m3Var.J2(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z2(m3 m3Var, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(view);
        return m3Var.J2(view);
    }

    private final void a3() {
        RecyclerView.h adapter;
        rs.j jVar = this.binding;
        if (jVar == null || (adapter = jVar.mapListView.getAdapter()) == null || adapter.getItemCount() <= 0) {
            return;
        }
        jVar.mapListView.K1(0);
    }

    private final void b3(MapListData mapListData) {
        rs.j jVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<ts.k> listA = mapListData.a();
        this.characterFinderItem = mapListData.b();
        kt.a aVar = this.backgroundMessageMediator;
        RecyclerView.h<?> adapter = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
            aVar = null;
        }
        aVar.a();
        if (listA.isEmpty()) {
            K2();
        } else {
            gu.w wVar = gu.w.INSTANCE;
            rs.j jVar2 = this.binding;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            wVar.t(jVar2, resources, false);
        }
        mt.e<ts.k, ts.k> eVar = this.characterAdapterHandler;
        if (eVar != null) {
            Intrinsics.checkNotNull(eVar);
            eVar.c(mapListData.a(), mapListData.b());
            mt.d dVar = this.expandableListAdapter;
            if (dVar != null) {
                dVar.P(this.characterAdapterHandler);
            }
            mt.d dVar2 = this.expandableListAdapter;
            if (dVar2 != null) {
                dVar2.notifyDataSetChanged();
            }
        }
        this.characterKeysList = listA;
        rs.j jVar3 = this.binding;
        if (jVar3 != null && (recyclerView2 = jVar3.mapListView) != null) {
            adapter = recyclerView2.getAdapter();
        }
        RecyclerView.h<?> hVar = this.wrappedExpandableListAdapter;
        if (adapter != hVar && (jVar = this.binding) != null && (recyclerView = jVar.mapListView) != null) {
            recyclerView.setAdapter(hVar);
        }
        mt.d dVar3 = this.expandableListAdapter;
        if (dVar3 != null) {
            dVar3.notifyDataSetChanged();
        }
    }

    private final void c3(List<? extends ts.k> mapListItems) {
        rs.j jVar;
        LinearLayout linearLayout;
        rs.j jVar2;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<? extends ts.k> list = mapListItems;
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
            I2().setItemsAndNotify(mapListItems);
            rs.j jVar4 = this.binding;
            if (jVar4 != null && (recyclerView2 = jVar4.mapListView) != null) {
                adapter = recyclerView2.getAdapter();
            }
            if (adapter == I2() || (jVar2 = this.binding) == null || (recyclerView = jVar2.mapListView) == null) {
                return;
            }
            recyclerView.setAdapter(I2());
            return;
        }
        Boolean bool = this.isSearch;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            K2();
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

    private final void d3(String title, String subtitle) {
        TextView textView;
        TextView textView2;
        rs.j jVar = this.binding;
        if (jVar != null && (textView2 = jVar.viewNoResultsTitle) != null) {
            textView2.setText(title);
        }
        rs.j jVar2 = this.binding;
        if (jVar2 != null && (textView = jVar2.viewNoResultsSubtitle) != null) {
            textView.setText(subtitle);
        }
        gu.w wVar = gu.w.INSTANCE;
        rs.j jVar3 = this.binding;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        wVar.t(jVar3, resources, true);
    }

    private final void e3() {
        d3(bp.m.a(getString(ls.n2.finder_list_internet_required)), bp.m.a(getString(ls.n2.finder_list_please_check_connection)));
    }

    @Override // mt.g
    public void A(final View view, final boolean previouslyExpanded, final int position, final String characterId) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(characterId, "characterId");
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.c3
            @Override // java.lang.Runnable
            public final void run() {
                m3.V2(previouslyExpanded, view, this, position, characterId);
            }
        }, 600L);
    }

    public final bp.l H2() {
        bp.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final nt.l I2() {
        nt.l lVar = this.mapListAdapter;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapListAdapter");
        return null;
    }

    @Override // mt.g
    public void T1(boolean isExpand, int groupPosition, ts.k groupItem) {
        rs.j jVar;
        RecyclerView recyclerView;
        if (groupItem != null && (groupItem instanceof FinderMapListItem)) {
            List<? extends ts.k> list = this.characterKeysList;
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

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public /* bridge */ List<View> getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    public List<View> getInsetTargetViews() {
        rs.j jVar = this.binding;
        return CollectionsKt.listOfNotNull(jVar != null ? jVar.mapListView : null);
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public /* bridge */ void handleAction(Action action, Map<String, String> map, Set<String> set) {
        super.handleAction(action, map, set);
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("viewModelKey") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.lang.Class<com.disney.wdpro.facilityui.viewmodels.GenericMapViewModel>");
        Class cls = (Class) serializable;
        this.isSearch = Boolean.valueOf(Intrinsics.areEqual(cls, eu.l0.class));
        this.genericMapViewModel = (iu.c2) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(cls);
        I2().P(true);
        L2();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        LinearLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        rs.j jVarC = rs.j.c(inflater, container, false);
        this.binding = jVarC;
        return (jVarC == null || (root = jVarC.getRoot()) == null) ? inflater.inflate(ls.l2.fragment_map_list, container, false) : root;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(View viewCreated, Bundle savedInstanceState) {
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        Intrinsics.checkNotNullParameter(viewCreated, "viewCreated");
        super.onViewCreated(viewCreated, savedInstanceState);
        rs.j jVar = this.binding;
        if (jVar != null && (recyclerView5 = jVar.mapListView) != null) {
            androidx.fragment.app.r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            recyclerView5.s(new mt.f(rVarRequireActivity, 16, 16, true, new Function1() { // from class: com.disney.wdpro.facilityui.fragments.x2
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(m3.W2(this.a, ((Integer) obj).intValue()));
                }
            }));
        }
        rs.j jVar2 = this.binding;
        iu.c2 c2Var = null;
        this.backgroundMessageMediator = new kt.a(jVar2 != null ? jVar2.noResultsView : null, H2());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.layoutManager = linearLayoutManager;
        rs.j jVar3 = this.binding;
        if (jVar3 != null && (recyclerView4 = jVar3.mapListView) != null) {
            recyclerView4.setLayoutManager(linearLayoutManager);
        }
        rs.j jVar4 = this.binding;
        if (jVar4 != null && (recyclerView3 = jVar4.mapListView) != null) {
            recyclerView3.setItemAnimator(new ye0.c());
        }
        rs.j jVar5 = this.binding;
        if (jVar5 != null && (recyclerView2 = jVar5.mapListView) != null) {
            recyclerView2.setHasFixedSize(true);
        }
        Iterator<T> it = I2().R().iterator();
        while (it.hasNext()) {
            nt.n nVar = (nt.n) it.next();
            if (nVar instanceof nt.l.a) {
                ((nt.l.a) nVar).g(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.d3
                    public final Object invoke(Object obj) {
                        return m3.X2(this.a, (ts.k) obj);
                    }
                });
            }
        }
        rs.j jVar6 = this.binding;
        if (jVar6 != null && (recyclerView = jVar6.mapListView) != null) {
            recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.e3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return m3.Y2(this.a, view, motionEvent);
                }
            });
        }
        rs.j jVar7 = this.binding;
        if (jVar7 != null && (linearLayout = jVar7.mapListFragmentContainer) != null) {
            linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.f3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return m3.Z2(this.a, view, motionEvent);
                }
            });
        }
        gu.w wVar = gu.w.INSTANCE;
        rs.j jVar8 = this.binding;
        iu.c2 c2Var2 = this.genericMapViewModel;
        if (c2Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var = c2Var2;
        }
        wVar.j(jVar8, c2Var);
    }

    public void handleAction(Action action, Map<String, String> analytics) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof Action.NavigationCall) {
            this.childNavigator.o(((Action.NavigationCall) action).getNavigationEntry());
            return;
        }
        if (action instanceof Action.MethodCall) {
            ((Action.MethodCall) action).getMethod().invoke();
            return;
        }
        Action.DeepLink deepLink = (Action.DeepLink) action;
        if (Patterns.WEB_URL.matcher(deepLink.getUrl()).matches()) {
            this.childNavigator.t(Uri.parse(deepLink.getUrl())).l().navigate();
            return;
        }
        com.disney.wdpro.aligator.c cVar = this.childNavigator;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DeepLinkNavigationEntry.b bVarT = cVar.t(com.disney.wdpro.commons.deeplink.g0.a(contextRequireContext, deepLink.getUrl()));
        String content = deepLink.getContent();
        if (content != null) {
            Bundle bundle = new Bundle();
            bundle.putString("actionContentKey", content);
            bVarT.o(bundle);
        }
        bVarT.navigate();
    }
}
