package com.disney.wdpro.facilityui.maps;

import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import co.FinderMapListItem;
import co.MapPinCTA;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.views.g0;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 @2\u00020\u0001:\u0003ABCB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0004\u0018\u0001098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010?¨\u0006D"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/k;", "Landroidx/fragment/app/l;", "<init>", "()V", "", "percentage", "", "e0", "(I)V", "", "Lco/k;", "mapListItems", "f0", "(Ljava/util/List;)Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onDetach", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lcom/disney/wdpro/facilityui/maps/k$c;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "c0", "(Lcom/disney/wdpro/facilityui/maps/k$c;)V", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;", "infoWindowListAdapter", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;", "a0", "()Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;", "setInfoWindowListAdapter", "(Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;)V", "Landroidx/recyclerview/widget/RecyclerView;", "rvInfoWindow", "Landroidx/recyclerview/widget/RecyclerView;", "dismissListener", "Lcom/disney/wdpro/facilityui/maps/k$c;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Lcom/disney/wdpro/facilityui/maps/k$b;", "infoWindowDialogListener", "Lcom/disney/wdpro/facilityui/maps/k$b;", "", "canNavigateToDetails", "Z", "Ljava/util/List;", "Companion", "b", "c", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nGenericMapInfoWindowDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapInfoWindowDialogFragment.kt\ncom/disney/wdpro/facilityui/maps/GenericMapInfoWindowDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,223:1\n1#2:224\n1#2:236\n1642#3,10:225\n1915#3:235\n1916#3:237\n1652#3:238\n*S KotlinDebug\n*F\n+ 1 GenericMapInfoWindowDialogFragment.kt\ncom/disney/wdpro/facilityui/maps/GenericMapInfoWindowDialogFragment\n*L\n187#1:236\n187#1:225,10\n187#1:235\n187#1:237\n187#1:238\n*E\n"})
public final class k extends androidx.fragment.app.l implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int MARGIN_LINE_DIVIDER = 16;
    public Trace _nr_trace;

    @Nullable
    private ActionHandler actionHandler;

    @Inject
    public com.disney.wdpro.analytics.k analyticsHelper;
    private boolean canNavigateToDetails;

    @Nullable
    private c dismissListener;

    @Nullable
    private final b infoWindowDialogListener;

    @Inject
    public com.disney.wdpro.facilityui.fragments.maplist.adapters.l infoWindowListAdapter;

    @Nullable
    private List<? extends co.k> mapListItems;
    private RecyclerView rvInfoWindow;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/k$a;", "", "<init>", "()V", "", "Lco/k;", "mapListItems", "", "canNavigateToDetails", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "Lcom/disney/wdpro/facilityui/maps/k;", "a", "(Ljava/util/List;ZLcom/disney/wdpro/support/dashboard/ActionHandler;)Lcom/disney/wdpro/facilityui/maps/k;", "", "MARGIN_LINE_DIVIDER", "I", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final k a(@NotNull List<? extends co.k> mapListItems, boolean canNavigateToDetails, @NotNull ActionHandler actionHandler) {
            Intrinsics.checkNotNullParameter(mapListItems, "mapListItems");
            Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
            k kVar = new k();
            kVar.setArguments(new Bundle());
            kVar.actionHandler = actionHandler;
            kVar.canNavigateToDetails = canNavigateToDetails;
            kVar.mapListItems = mapListItems;
            return kVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/k$b;", "", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/k$c;", "", "", "onDismiss", "()V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        void onDismiss();
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/facilityui/maps/k$d", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View $view;

        d(View view) {
            this.$view = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewGroup viewGroup = k.this.rvInfoWindow;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvInfoWindow");
                viewGroup = null;
            }
            int iMin = Math.min(viewGroup.getChildCount(), 5);
            int height = 0;
            for (int i = 0; i < iMin; i++) {
                ViewGroup viewGroup2 = k.this.rvInfoWindow;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvInfoWindow");
                    viewGroup2 = null;
                }
                height += viewGroup2.getChildAt(i).getHeight();
            }
            if (this.$view.getHeight() < height) {
                return true;
            }
            ViewGroup.LayoutParams layoutParams = this.$view.getLayoutParams();
            layoutParams.height = height;
            this.$view.setLayoutParams(layoutParams);
            this.$view.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(k kVar, View view, int i) {
        Lazy<MapPinCTA> lazyA;
        MapPinCTA mapPinCTA;
        ActionHandler actionHandler;
        MapPinCTA mapPinCTA2;
        Map<String, String> mapE;
        com.disney.wdpro.commons.adapter.g gVar = kVar.a0().getItems().get(i);
        co.k kVar2 = gVar instanceof co.k ? (co.k) gVar : null;
        if (kVar2 != null) {
            HashMap map = new HashMap();
            Lazy<MapPinCTA> lazyA2 = kVar2.a();
            if (lazyA2 != null && (mapPinCTA2 = (MapPinCTA) lazyA2.getValue()) != null && (mapE = mapPinCTA2.e()) != null) {
                map.putAll(mapE);
                kVar.getAnalyticsHelper().b("OpenPinStackDetail", map);
            }
            if (!kVar.canNavigateToDetails || (lazyA = kVar2.a()) == null || (mapPinCTA = (MapPinCTA) lazyA.getValue()) == null || (actionHandler = kVar.actionHandler) == null) {
                return;
            }
            actionHandler.handleAction(mapPinCTA.getAction(), mapPinCTA.e());
        }
    }

    private final void e0(int percentage) {
        Window window;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        float fWidth = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels).width() * (percentage / 100);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout((int) fWidth, -2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<co.k> f0(List<? extends co.k> mapListItems) {
        if (mapListItems == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (co.k kVar : mapListItems) {
            FinderMapListItem finderMapListItem = kVar instanceof FinderMapListItem ? (FinderMapListItem) kVar : null;
            if (finderMapListItem != null) {
                arrayList.add(finderMapListItem);
            }
        }
        if (arrayList.size() != mapListItems.size()) {
            return mapListItems;
        }
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.facilityui.maps.i
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(k.g0((FinderMapListItem) obj, (FinderMapListItem) obj2));
            }
        };
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.facilityui.maps.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return k.h0(function2, obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g0(FinderMapListItem finderMapListItem, FinderMapListItem finderMapListItem2) {
        return finderMapListItem.getSortingKey().compareTo(finderMapListItem2.getSortingKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h0(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @NotNull
    public final com.disney.wdpro.facilityui.fragments.maplist.adapters.l a0() {
        com.disney.wdpro.facilityui.fragments.maplist.adapters.l lVar = this.infoWindowListAdapter;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("infoWindowListAdapter");
        return null;
    }

    public final void c0(@Nullable c listener) {
        this.dismissListener = listener;
    }

    @NotNull
    public final com.disney.wdpro.analytics.k getAnalyticsHelper() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        e0(100);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("GenericMapInfoWindowDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "GenericMapInfoWindowDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "GenericMapInfoWindowDialogFragment#onCreate", (ArrayList) null);
        }
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((com.disney.wdpro.facilityui.b) application).m().h(this);
        super.onCreate(savedInstanceState);
        TraceMachine.exitMethod();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Window window;
        Window window2;
        RecyclerView recyclerView = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "GenericMapInfoWindowDialogFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "GenericMapInfoWindowDialogFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(l2.fragment_finder_info_window_dialog, container, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(j2.info_window_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView2 = recyclerViewFindViewById;
        this.rvInfoWindow = recyclerView2;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInfoWindow");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(viewInflate.getContext(), 1, false));
        RecyclerView recyclerView3 = this.rvInfoWindow;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvInfoWindow");
            recyclerView3 = null;
        }
        recyclerView3.addItemDecoration(new com.disney.wdpro.support.widget.i(requireActivity(), 16, 16));
        if (getArguments() != null) {
            a0().S(this.actionHandler);
            a0().P(true);
            RecyclerView recyclerView4 = this.rvInfoWindow;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvInfoWindow");
                recyclerView4 = null;
            }
            recyclerView4.setAdapter(a0());
            a0().N();
            a0().setItemsAndNotify(f0(this.mapListItems));
            viewInflate.getViewTreeObserver().addOnPreDrawListener(new d(viewInflate));
            RecyclerView recyclerView5 = this.rvInfoWindow;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvInfoWindow");
            } else {
                recyclerView = recyclerView5;
            }
            recyclerView.addOnItemTouchListener(new g0(requireActivity(), new g0.b() { // from class: com.disney.wdpro.facilityui.maps.h
                public final void a(View view, int i) {
                    k.b0(this.a, view, i);
                }
            }));
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.requestFeature(1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDetach() {
        super.onDetach();
        this.dismissListener = null;
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        c cVar = this.dismissListener;
        if (cVar == null || cVar == null) {
            return;
        }
        cVar.onDismiss();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
