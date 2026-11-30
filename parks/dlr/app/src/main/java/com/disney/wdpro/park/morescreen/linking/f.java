package com.disney.wdpro.park.morescreen.linking;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.facility.model.LinkToAccountHeader;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/park/morescreen/linking/f;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/park/morescreen/linking/g;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "factory", "U", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/park/morescreen/linking/g;", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "Lcom/disney/wdpro/park/morescreen/linking/b;", "adapter", "Lcom/disney/wdpro/park/morescreen/linking/b;", "Landroidx/recyclerview/widget/RecyclerView;", "list", "Landroidx/recyclerview/widget/RecyclerView;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nui.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ui.kt\ncom/disney/wdpro/park/morescreen/linking/MoreLinkingFragment\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,152:1\n561#2:153\n546#2,6:154\n*S KotlinDebug\n*F\n+ 1 ui.kt\ncom/disney/wdpro/park/morescreen/linking/MoreLinkingFragment\n*L\n122#1:153\n122#1:154,6\n*E\n"})
public final class f extends com.disney.wdpro.commons.viewmodels.b<g> implements ActionHandler {
    public static final int $stable = 8;

    @Nullable
    private b adapter;
    private RecyclerView list;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void V(f fVar, List list) {
        b bVar = fVar.adapter;
        Intrinsics.checkNotNull(bVar);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        bVar.setItems(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(f fVar, CTA cta) {
        fVar.handleAction(cta.getAction(), cta.getAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(f fVar, CTA cta, int i) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        ((g) fVar.getViewModel()).h(cta);
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public g getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return v1.d(this, factory).a(h.class);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public /* bridge */ void handleAction(@NotNull Action action, @Nullable Map<String, String> map, @NotNull Set<String> set) {
        super.handleAction(action, map, set);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        SnowballHeader header;
        String title;
        String accessibility;
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        MoreLinkingActivity activity = getActivity();
        MoreLinkingActivity moreLinkingActivity = activity instanceof MoreLinkingActivity ? activity : null;
        if (moreLinkingActivity != null && (header = moreLinkingActivity.getHeader()) != null) {
            LinkToAccountHeader linkToAccountHeader = ((g) getViewModel()).getLinkToAccountHeader();
            String str = "Link to Account";
            if (linkToAccountHeader == null || (title = linkToAccountHeader.getTitle()) == null) {
                title = "Link to Account";
            }
            header.setHeaderTitle(title);
            LinkToAccountHeader linkToAccountHeader2 = ((g) getViewModel()).getLinkToAccountHeader();
            if (linkToAccountHeader2 != null && (accessibility = linkToAccountHeader2.getAccessibility()) != null) {
                str = accessibility;
            }
            header.setTitleContentDescription(str);
        }
        ((g) getViewModel()).getItems().observe(this, new s0() { // from class: com.disney.wdpro.park.morescreen.linking.c
            public final void onChanged(Object obj) {
                f.V(this.a, (List) obj);
            }
        });
        ((g) getViewModel()).m().observe(this, new s0() { // from class: com.disney.wdpro.park.morescreen.linking.d
            public final void onChanged(Object obj) {
                f.X(this.a, (CTA) obj);
            }
        });
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(y6.fragment_more_linking, container, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(w6.list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.list = recyclerViewFindViewById;
        return viewInflate;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        this.adapter = new b(new Function2() { // from class: com.disney.wdpro.park.morescreen.linking.e
            public final Object invoke(Object obj, Object obj2) {
                return f.Z(this.a, (CTA) obj, ((Integer) obj2).intValue());
            }
        });
        RecyclerView recyclerView = this.list;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.adapter);
        RecyclerView recyclerView3 = this.list;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics) {
        String str;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof Action.DeepLink) {
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) this).childNavigator;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Action.DeepLink deepLink = (Action.DeepLink) action;
            DeepLinkNavigationEntry.b bVarT = cVar.t(o0.a(contextRequireContext, deepLink.getUrl()));
            if (Intrinsics.areEqual(deepLink.getLoginRequired(), Boolean.TRUE)) {
                bVarT.withLoginCheck().navigate();
            } else {
                bVarT.navigate();
            }
        }
        if (analytics == null || (str = analytics.get("action")) == null || StringsKt.isBlank(str)) {
            return;
        }
        k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        String str2 = analytics.get("action");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : analytics.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "action")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        kVar.b(str2, linkedHashMap);
    }
}
