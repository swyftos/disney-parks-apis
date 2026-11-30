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
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.receiver.LinkBandReceiver;
import com.disney.wdpro.facilityui.viewmodels.ListError;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.CategoryItem;
import so.FinderMapListItem;
import so.HeaderListItem;
import so.MapListData;
import so.MapPinCTA;
import so.SectionHeaderListItem;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 }2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001~B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\f2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u001f\u0010 \u001a\u00020\f2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002¢\u0006\u0004\b \u0010\u0016J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u0011J\u0019\u0010$\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J-\u0010*\u001a\u0004\u0018\u00010\u00072\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"H\u0017¢\u0006\u0004\b-\u0010.J)\u00103\u001a\u00020\f2\u0006\u0010/\u001a\u00020\t2\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b3\u00104J/\u00108\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u0002002\u0006\u00107\u001a\u00020\u0019H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0019H\u0016¢\u0006\u0004\b:\u0010;J-\u0010@\u001a\u00020\f2\u0006\u0010=\u001a\u00020<2\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012H\u0016¢\u0006\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u001c\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\"\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00130d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u001c\u0010k\u001a\b\u0012\u0002\b\u0003\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR$\u0010q\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010u\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010w\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010v¨\u0006\u007f"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/m3;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/facilityui/fragments/maplist/g;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Lcom/disney/wdpro/support/bottombar/b0;", "<init>", "()V", "Landroid/view/View;", "view", "", "C0", "(Landroid/view/View;)Z", "", "observeLiveData", "Lso/j;", "mapListData", "X0", "(Lso/j;)V", "", "Lso/k;", "mapListItems", "Y0", "(Ljava/util/List;)V", "W0", "a1", "", "title", "subtitle", "Z0", "(Ljava/lang/String;Ljava/lang/String;)V", "D0", "listData", "A0", "y0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "viewCreated", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "isExpand", "", "groupPosition", "groupItem", "G", "(ZILso/k;)V", "previouslyExpanded", "position", LinkBandReceiver.CHARACTER_ID, "h", "(Landroid/view/View;ZILjava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "getInsetTargetViews", "()Ljava/util/List;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;", "mapListAdapter", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;", "B0", "()Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;", "setMapListAdapter", "(Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "genericMapViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "Lap/a;", "backgroundMessageMediator", "Lap/a;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "characterKeysList", "Ljava/util/List;", "Lcom/google/common/collect/o;", "characterFinderItem", "Lcom/google/common/collect/o;", "Lcom/disney/wdpro/facilityui/fragments/maplist/d;", "expandableListAdapter", "Lcom/disney/wdpro/facilityui/fragments/maplist/d;", "Landroidx/recyclerview/widget/RecyclerView$h;", "wrappedExpandableListAdapter", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "expandableItemManager", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "Lcom/disney/wdpro/facilityui/fragments/maplist/e;", "characterAdapterHandler", "Lcom/disney/wdpro/facilityui/fragments/maplist/e;", "showErrorMessages", "Z", "expandedItemsCount", "I", "isSearch", "Ljava/lang/Boolean;", "Lro/j;", "binding", "Lro/j;", "previousBottomSheetState", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapListFragment.kt\ncom/disney/wdpro/facilityui/fragments/GenericMapListFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,420:1\n1915#2,2:421\n*S KotlinDebug\n*F\n+ 1 GenericMapListFragment.kt\ncom/disney/wdpro/facilityui/fragments/GenericMapListFragment\n*L\n148#1:421,2\n*E\n"})
public final class m3 extends com.disney.wdpro.commons.f implements com.disney.wdpro.facilityui.fragments.maplist.g, ActionHandler, com.disney.wdpro.support.bottombar.b0 {

    @NotNull
    private static final String CHARACTERS = "characters";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int MARGIN_LINE_DIVIDER = 16;
    private static final int ON_EXPAND_FOCUS_DELAY = 600;

    @NotNull
    private static final String VIEWMODEL = "viewModelKey";
    private ap.a backgroundMessageMediator;

    @Nullable
    private ro.j binding;

    @Nullable
    private com.disney.wdpro.facilityui.fragments.maplist.e<so.k, so.k> characterAdapterHandler;
    private com.google.common.collect.o<String, so.k> characterFinderItem;
    private List<? extends so.k> characterKeysList;

    @Nullable
    private RecyclerViewExpandableItemManager expandableItemManager;

    @Nullable
    private com.disney.wdpro.facilityui.fragments.maplist.d expandableListAdapter;
    private int expandedItemsCount;
    private com.disney.wdpro.facilityui.viewmodels.c2 genericMapViewModel;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    private LinearLayoutManager layoutManager;

    @Inject
    public com.disney.wdpro.facilityui.fragments.maplist.adapters.l mapListAdapter;
    private int previousBottomSheetState;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @Nullable
    private RecyclerView.h<?> wrappedExpandableListAdapter;
    private boolean showErrorMessages = true;

    @Nullable
    private Boolean isSearch = Boolean.FALSE;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.m3$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/m3$a;", "", "<init>", "()V", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "T", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/facilityui/fragments/m3;", "a", "(Ljava/lang/Class;)Lcom/disney/wdpro/facilityui/fragments/m3;", "", "VIEWMODEL", "Ljava/lang/String;", "", "MARGIN_LINE_DIVIDER", "I", "ON_EXPAND_FOCUS_DELAY", "CHARACTERS", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T extends com.disney.wdpro.facilityui.viewmodels.c2> m3 a(@NotNull Class<com.disney.wdpro.facilityui.viewmodels.c2> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            m3 m3Var = new m3();
            Bundle bundle = new Bundle();
            bundle.putSerializable(m3.VIEWMODEL, clazz);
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

    private final void A0(List<? extends so.k> listData) {
        TextView textView;
        RecyclerViewExpandableItemManager recyclerViewExpandableItemManager = this.expandableItemManager;
        if (recyclerViewExpandableItemManager != null) {
            recyclerViewExpandableItemManager.r();
        }
        this.wrappedExpandableListAdapter = null;
        this.expandableListAdapter = null;
        this.characterAdapterHandler = null;
        this.expandableItemManager = null;
        Y0(listData);
        ro.j jVar = this.binding;
        if (jVar == null || (textView = jVar.categoriesListCounter) == null) {
            return;
        }
        com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        textView.setText(wVar.i(resources, listData != null ? listData.size() : 0, getGlueTextUtil()));
    }

    private final boolean C0(View view) {
        com.disney.wdpro.support.util.v.c(view);
        return false;
    }

    private final void D0() {
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = this.genericMapViewModel;
        ap.a aVar = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        if (!c2Var.p0()) {
            a1();
        } else if (c2Var.q0()) {
            ap.a aVar2 = this.backgroundMessageMediator;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
            } else {
                aVar = aVar2;
            }
            aVar.c();
        } else {
            CategoryItem categoryItem = (CategoryItem) c2Var.V().getValue();
            if (Intrinsics.areEqual(CHARACTERS, categoryItem != null ? categoryItem.getClientPopulated() : null)) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E0(m3 m3Var, Integer num) {
        int i = m3Var.previousBottomSheetState;
        if (num == null || num.intValue() != i) {
            Intrinsics.checkNotNull(num);
            m3Var.previousBottomSheetState = num.intValue();
            if (num.intValue() != 5) {
                com.disney.wdpro.facilityui.util.w.INSTANCE.g(m3Var.binding, m3Var.getGlueTextUtil());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F0(m3 m3Var, CategoryItem categoryItem) {
        TextView textView;
        m3Var.W0();
        ro.j jVar = m3Var.binding;
        if (jVar != null && (textView = jVar.categoriesListTitle) != null) {
            textView.setText(categoryItem != null ? categoryItem.getName() : null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(m3 m3Var, MapListData mapListData) {
        if (mapListData != null) {
            if (mapListData.b().isEmpty()) {
                m3Var.A0(mapListData.a());
            } else {
                m3Var.y0(mapListData);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K0(m3 m3Var, Boolean bool) {
        if (bool != null) {
            if (bool.booleanValue()) {
                com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
                ro.j jVar = m3Var.binding;
                com.disney.wdpro.facilityui.viewmodels.c2 c2Var = m3Var.genericMapViewModel;
                if (c2Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                    c2Var = null;
                }
                wVar.r(jVar, c2Var, m3Var.B0());
            } else {
                com.disney.wdpro.facilityui.util.w.INSTANCE.e(m3Var.binding);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L0(m3 m3Var, so.k kVar) {
        MapPinCTA mapPinCTA;
        Action action;
        Lazy<MapPinCTA> lazyA = kVar.a();
        if (lazyA != null && (mapPinCTA = (MapPinCTA) lazyA.getValue()) != null && (action = mapPinCTA.getAction()) != null) {
            ActionHandler.handleAction$default(m3Var, action, (Map) null, 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M0(m3 m3Var, Void r1) {
        RecyclerView recyclerView;
        ro.j jVar = m3Var.binding;
        if (jVar != null && (recyclerView = jVar.mapListView) != null) {
            recyclerView.scrollToPosition(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O0(m3 m3Var, ListError listError) {
        if (listError != null) {
            m3Var.Z0(listError.getErrorTitle(), listError.getErrorMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P0(m3 m3Var, Float f) {
        com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
        ro.j jVar = m3Var.binding;
        Intrinsics.checkNotNull(f);
        float fFloatValue = f.floatValue();
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = m3Var.genericMapViewModel;
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        String str = (String) c2Var.z0().getValue();
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var3 = m3Var.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var2 = c2Var3;
        }
        wVar.o(jVar, fFloatValue, str, c2Var2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q0(m3 m3Var, String str) {
        com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
        ro.j jVar = m3Var.binding;
        Intrinsics.checkNotNull(str);
        wVar.q(jVar, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(boolean z, View view, m3 m3Var, int i, String str) {
        RecyclerView recyclerView;
        RecyclerView.q layoutManager;
        com.google.common.collect.o<String, so.k> oVar = null;
        if (z) {
            view.sendAccessibilityEvent(8);
        } else {
            ro.j jVar = m3Var.binding;
            View viewFindViewByPosition = (jVar == null || (recyclerView = jVar.mapListView) == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(i + m3Var.expandedItemsCount + 1);
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.sendAccessibilityEvent(8);
            } else {
                view.sendAccessibilityEvent(8);
            }
        }
        int i2 = m3Var.expandedItemsCount;
        com.google.common.collect.o<String, so.k> oVar2 = m3Var.characterFinderItem;
        if (oVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("characterFinderItem");
        } else {
            oVar = oVar2;
        }
        m3Var.expandedItemsCount = i2 + (oVar.get(str).size() * (z ? -1 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S0(m3 m3Var, int i) {
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = m3Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        MapListData mapListData = (MapListData) c2Var.v0().getValue();
        return mapListData == null || i < 0 || !mapListData.b().isEmpty() || !((m3Var.B0().getItems().get(i) instanceof HeaderListItem) || (m3Var.B0().getItems().get(i) instanceof SectionHeaderListItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T0(m3 m3Var, so.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "item");
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = m3Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.L0(kVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U0(m3 m3Var, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(view);
        return m3Var.C0(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V0(m3 m3Var, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(view);
        return m3Var.C0(view);
    }

    private final void W0() {
        RecyclerView.h adapter;
        ro.j jVar = this.binding;
        if (jVar == null || (adapter = jVar.mapListView.getAdapter()) == null || adapter.getItemCount() <= 0) {
            return;
        }
        jVar.mapListView.scrollToPosition(0);
    }

    private final void X0(MapListData mapListData) {
        ro.j jVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<so.k> listA = mapListData.a();
        this.characterFinderItem = mapListData.b();
        ap.a aVar = this.backgroundMessageMediator;
        RecyclerView.h<?> adapter = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundMessageMediator");
            aVar = null;
        }
        aVar.a();
        if (listA.isEmpty()) {
            D0();
        } else {
            com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
            ro.j jVar2 = this.binding;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            wVar.t(jVar2, resources, false);
        }
        com.disney.wdpro.facilityui.fragments.maplist.e<so.k, so.k> eVar = this.characterAdapterHandler;
        if (eVar != null) {
            Intrinsics.checkNotNull(eVar);
            eVar.d(mapListData.a(), mapListData.b());
            com.disney.wdpro.facilityui.fragments.maplist.d dVar = this.expandableListAdapter;
            if (dVar != null) {
                dVar.i0(this.characterAdapterHandler);
            }
            com.disney.wdpro.facilityui.fragments.maplist.d dVar2 = this.expandableListAdapter;
            if (dVar2 != null) {
                dVar2.notifyDataSetChanged();
            }
        }
        this.characterKeysList = listA;
        ro.j jVar3 = this.binding;
        if (jVar3 != null && (recyclerView2 = jVar3.mapListView) != null) {
            adapter = recyclerView2.getAdapter();
        }
        RecyclerView.h<?> hVar = this.wrappedExpandableListAdapter;
        if (adapter != hVar && (jVar = this.binding) != null && (recyclerView = jVar.mapListView) != null) {
            recyclerView.setAdapter(hVar);
        }
        com.disney.wdpro.facilityui.fragments.maplist.d dVar3 = this.expandableListAdapter;
        if (dVar3 != null) {
            dVar3.notifyDataSetChanged();
        }
    }

    private final void Y0(List<? extends so.k> mapListItems) {
        ro.j jVar;
        LinearLayout linearLayout;
        ro.j jVar2;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<? extends so.k> list = mapListItems;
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
            B0().setItemsAndNotify(mapListItems);
            ro.j jVar4 = this.binding;
            if (jVar4 != null && (recyclerView2 = jVar4.mapListView) != null) {
                adapter = recyclerView2.getAdapter();
            }
            if (adapter == B0() || (jVar2 = this.binding) == null || (recyclerView = jVar2.mapListView) == null) {
                return;
            }
            recyclerView.setAdapter(B0());
            return;
        }
        Boolean bool = this.isSearch;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            D0();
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

    private final void Z0(String title, String subtitle) {
        TextView textView;
        TextView textView2;
        ro.j jVar = this.binding;
        if (jVar != null && (textView2 = jVar.viewNoResultsTitle) != null) {
            textView2.setText(title);
        }
        ro.j jVar2 = this.binding;
        if (jVar2 != null && (textView = jVar2.viewNoResultsSubtitle) != null) {
            textView.setText(subtitle);
        }
        com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
        ro.j jVar3 = this.binding;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        wVar.t(jVar3, resources, true);
    }

    private final void a1() {
        Z0(com.disney.wdpro.commons.utils.m.a(getString(com.disney.wdpro.facilityui.o2.finder_list_internet_required)), com.disney.wdpro.commons.utils.m.a(getString(com.disney.wdpro.facilityui.o2.finder_list_please_check_connection)));
    }

    private final void observeLiveData() {
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = this.genericMapViewModel;
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        manage(c2Var.K()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.g3
            public final Object invoke(Object obj) {
                return m3.E0(this.a, (Integer) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var3 = this.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var3 = null;
        }
        manage(c2Var3.V()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.h3
            public final Object invoke(Object obj) {
                return m3.F0(this.a, (CategoryItem) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var4 = this.genericMapViewModel;
        if (c2Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var4 = null;
        }
        manage(c2Var4.v0()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.i3
            public final Object invoke(Object obj) {
                return m3.G0(this.a, (MapListData) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var5 = this.genericMapViewModel;
        if (c2Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var5 = null;
        }
        manage(c2Var5.x1()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.j3
            public final Object invoke(Object obj) {
                return m3.K0(this.a, (Boolean) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var6 = this.genericMapViewModel;
        if (c2Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var6 = null;
        }
        manage(c2Var6.V0()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.k3
            public final Object invoke(Object obj) {
                return m3.L0(this.a, (so.k) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var7 = this.genericMapViewModel;
        if (c2Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var7 = null;
        }
        manage(c2Var7.S0()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.l3
            public final Object invoke(Object obj) {
                return m3.M0(this.a, (Void) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var8 = this.genericMapViewModel;
        if (c2Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var8 = null;
        }
        manage(c2Var8.u1()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.y2
            public final Object invoke(Object obj) {
                return m3.O0(this.a, (ListError) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var9 = this.genericMapViewModel;
        if (c2Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var9 = null;
        }
        manage(c2Var9.J()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.z2
            public final Object invoke(Object obj) {
                return m3.P0(this.a, (Float) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var10 = this.genericMapViewModel;
        if (c2Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var2 = c2Var10;
        }
        manage(c2Var2.z0()).observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.a3
            public final Object invoke(Object obj) {
                return m3.Q0(this.a, (String) obj);
            }
        }));
    }

    private final void y0(MapListData mapListData) {
        TextView textView;
        RecyclerView recyclerView;
        if (this.expandableItemManager == null) {
            RecyclerView.h<?> hVarD = null;
            RecyclerViewExpandableItemManager recyclerViewExpandableItemManager = new RecyclerViewExpandableItemManager((Parcelable) null);
            this.expandableItemManager = recyclerViewExpandableItemManager;
            ro.j jVar = this.binding;
            if (jVar != null && (recyclerView = jVar.mapListView) != null) {
                recyclerViewExpandableItemManager.a(recyclerView);
            }
            com.disney.wdpro.facilityui.fragments.maplist.a aVar = new com.disney.wdpro.facilityui.fragments.maplist.a(this, this.expandableItemManager);
            aVar.n(new com.disney.wdpro.facilityui.fragments.maplist.a.c() { // from class: com.disney.wdpro.facilityui.fragments.b3
                @Override // com.disney.wdpro.facilityui.fragments.maplist.a.c
                public final void a(so.k kVar) {
                    m3.z0(this.a, kVar);
                }
            });
            this.characterAdapterHandler = aVar;
            com.disney.wdpro.facilityui.fragments.maplist.d dVar = new com.disney.wdpro.facilityui.fragments.maplist.d(aVar, getGlueTextUtil(), this);
            this.expandableListAdapter = dVar;
            RecyclerViewExpandableItemManager recyclerViewExpandableItemManager2 = this.expandableItemManager;
            if (recyclerViewExpandableItemManager2 != null) {
                Intrinsics.checkNotNull(dVar);
                hVarD = recyclerViewExpandableItemManager2.d(dVar);
            }
            this.wrappedExpandableListAdapter = hVarD;
        }
        X0(mapListData);
        int size = mapListData.a().size();
        ro.j jVar2 = this.binding;
        if (jVar2 == null || (textView = jVar2.categoriesListCounter) == null) {
            return;
        }
        com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        textView.setText(wVar.i(resources, size, getGlueTextUtil()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(m3 m3Var, so.k kVar) {
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = m3Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        Intrinsics.checkNotNull(kVar);
        c2Var.L0(kVar);
    }

    @NotNull
    public final com.disney.wdpro.facilityui.fragments.maplist.adapters.l B0() {
        com.disney.wdpro.facilityui.fragments.maplist.adapters.l lVar = this.mapListAdapter;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapListAdapter");
        return null;
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.g
    public void G(boolean isExpand, int groupPosition, @Nullable so.k groupItem) {
        ro.j jVar;
        RecyclerView recyclerView;
        if (groupItem != null && (groupItem instanceof FinderMapListItem)) {
            List<? extends so.k> list = this.characterKeysList;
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

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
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
        ro.j jVar = this.binding;
        return CollectionsKt.listOfNotNull(jVar != null ? jVar.mapListView : null);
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

    @Override // com.disney.wdpro.facilityui.fragments.maplist.g
    public void h(@NotNull final View view, final boolean previouslyExpanded, final int position, @NotNull final String characterId) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(characterId, LinkBandReceiver.CHARACTER_ID);
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.c3
            @Override // java.lang.Runnable
            public final void run() {
                m3.R0(previouslyExpanded, view, this, position, characterId);
            }
        }, 600L);
    }

    public /* bridge */ void handleAction(@NotNull Action action, @Nullable Map<String, String> map, @NotNull Set<String> set) {
        super.handleAction(action, map, set);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(VIEWMODEL) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.lang.Class<com.disney.wdpro.facilityui.viewmodels.GenericMapViewModel>");
        Class cls = (Class) serializable;
        this.isSearch = Boolean.valueOf(Intrinsics.areEqual(cls, com.disney.wdpro.facilityui.search.l0.class));
        this.genericMapViewModel = (com.disney.wdpro.facilityui.viewmodels.c2) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(cls);
        B0().i0(true);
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

    @SuppressLint({"ClickableViewAccessibility"})
    public void onViewCreated(@NotNull View viewCreated, @Nullable Bundle savedInstanceState) {
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        Intrinsics.checkNotNullParameter(viewCreated, "viewCreated");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(viewCreated, savedInstanceState);
        ro.j jVar = this.binding;
        if (jVar != null && (recyclerView5 = jVar.mapListView) != null) {
            androidx.fragment.app.r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            recyclerView5.addItemDecoration(new com.disney.wdpro.facilityui.fragments.maplist.f(rVarRequireActivity, 16, 16, true, new Function1() { // from class: com.disney.wdpro.facilityui.fragments.x2
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(m3.S0(this.a, ((Integer) obj).intValue()));
                }
            }));
        }
        ro.j jVar2 = this.binding;
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = null;
        this.backgroundMessageMediator = new ap.a(jVar2 != null ? jVar2.noResultsView : null, getGlueTextUtil());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        this.layoutManager = linearLayoutManager;
        ro.j jVar3 = this.binding;
        if (jVar3 != null && (recyclerView4 = jVar3.mapListView) != null) {
            recyclerView4.setLayoutManager(linearLayoutManager);
        }
        ro.j jVar4 = this.binding;
        if (jVar4 != null && (recyclerView3 = jVar4.mapListView) != null) {
            recyclerView3.setItemAnimator(new mf0.c());
        }
        ro.j jVar5 = this.binding;
        if (jVar5 != null && (recyclerView2 = jVar5.mapListView) != null) {
            recyclerView2.setHasFixedSize(true);
        }
        Iterator<T> it = B0().k0().iterator();
        while (it.hasNext()) {
            com.disney.wdpro.facilityui.fragments.maplist.adapters.n nVar = (com.disney.wdpro.facilityui.fragments.maplist.adapters.n) it.next();
            if (nVar instanceof com.disney.wdpro.facilityui.fragments.maplist.adapters.l.a) {
                ((com.disney.wdpro.facilityui.fragments.maplist.adapters.l.a) nVar).d(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.d3
                    public final Object invoke(Object obj) {
                        return m3.T0(this.a, (so.k) obj);
                    }
                });
            }
        }
        ro.j jVar6 = this.binding;
        if (jVar6 != null && (recyclerView = jVar6.mapListView) != null) {
            recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.e3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return m3.U0(this.a, view, motionEvent);
                }
            });
        }
        ro.j jVar7 = this.binding;
        if (jVar7 != null && (linearLayout = jVar7.mapListFragmentContainer) != null) {
            linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.fragments.f3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return m3.V0(this.a, view, motionEvent);
                }
            });
        }
        com.disney.wdpro.facilityui.util.w wVar = com.disney.wdpro.facilityui.util.w.INSTANCE;
        ro.j jVar8 = this.binding;
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var2 = this.genericMapViewModel;
        if (c2Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var = c2Var2;
        }
        wVar.j(jVar8, c2Var);
    }

    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof Action.NavigationCall) {
            ((com.disney.wdpro.commons.f) this).childNavigator.o(((Action.NavigationCall) action).getNavigationEntry());
            return;
        }
        if (action instanceof Action.MethodCall) {
            ((Action.MethodCall) action).getMethod().invoke();
            return;
        }
        Action.DeepLink deepLink = (Action.DeepLink) action;
        if (Patterns.WEB_URL.matcher(deepLink.getUrl()).matches()) {
            ((com.disney.wdpro.commons.f) this).childNavigator.t(Uri.parse(deepLink.getUrl())).l().navigate();
            return;
        }
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) this).childNavigator;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DeepLinkNavigationEntry.b bVarT = cVar.t(com.disney.wdpro.commons.deeplink.q0.a(contextRequireContext, deepLink.getUrl()));
        String content = deepLink.getContent();
        if (content != null) {
            Bundle bundle = new Bundle();
            bundle.putString("actionContentKey", content);
            bVarT.o(bundle);
        }
        bVarT.navigate();
    }
}
