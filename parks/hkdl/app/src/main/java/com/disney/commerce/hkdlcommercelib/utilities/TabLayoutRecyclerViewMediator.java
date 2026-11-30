package com.disney.commerce.hkdlcommercelib.utilities;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001*Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00126\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dRD\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010 \u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/utilities/TabLayoutRecyclerViewMediator;", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "context", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/google/android/material/tabs/TabLayout;", "tabLayout", C4Constants.LogDomain.DEFAULT, "headerCount", C4Constants.LogDomain.DEFAULT, "autoRefresh", "Lkotlin/Function2;", "Lcom/google/android/material/tabs/TabLayout$f;", "Lkotlin/ParameterName;", "name", "tab", "position", C4Constants.LogDomain.DEFAULT, "tabConfigurationStrategy", "<init>", "(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;Lcom/google/android/material/tabs/TabLayout;IZLkotlin/jvm/functions/Function2;)V", "populateTabsLayout", "()V", "attach", "Landroid/content/Context;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/google/android/material/tabs/TabLayout;", "I", "Z", "Lkotlin/jvm/functions/Function2;", "isProgrammaticallyScrolled", "tabProgrammaticallySelected", "Landroidx/recyclerview/widget/RecyclerView$j;", "recyclerAdapterObserver", "Landroidx/recyclerview/widget/RecyclerView$j;", "Landroidx/recyclerview/widget/RecyclerView$v;", "onScrollListener", "Landroidx/recyclerview/widget/RecyclerView$v;", "Lcom/google/android/material/tabs/TabLayout$d;", "tabSelectedListener", "Lcom/google/android/material/tabs/TabLayout$d;", "TabLayoutOnPageChangeCallback", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TabLayoutRecyclerViewMediator {
    public static final int $stable = 8;
    private final boolean autoRefresh;
    private final Context context;
    private final int headerCount;
    private boolean isProgrammaticallyScrolled;
    private RecyclerView.v onScrollListener;
    private RecyclerView.j recyclerAdapterObserver;
    private final RecyclerView recyclerView;
    private final Function2<TabLayout.f, Integer, Unit> tabConfigurationStrategy;
    private final TabLayout tabLayout;
    private boolean tabProgrammaticallySelected;
    private TabLayout.d tabSelectedListener;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/utilities/TabLayoutRecyclerViewMediator$TabLayoutOnPageChangeCallback;", "Landroidx/recyclerview/widget/RecyclerView$v;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/utilities/TabLayoutRecyclerViewMediator;)V", C4Constants.LogDomain.DEFAULT, "position", C4Constants.LogDomain.DEFAULT, "selectTab", "(I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "newState", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private final class TabLayoutOnPageChangeCallback extends RecyclerView.v {
        public TabLayoutOnPageChangeCallback() {
        }

        private final void selectTab(int position) {
            TabLayoutRecyclerViewMediator.this.tabProgrammaticallySelected = true;
            TabLayoutRecyclerViewMediator.this.tabLayout.L(TabLayoutRecyclerViewMediator.this.tabLayout.B(position), true);
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (newState == 0) {
                TabLayoutRecyclerViewMediator.this.isProgrammaticallyScrolled = false;
                LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
                if (TabLayoutRecyclerViewMediator.this.tabLayout.getSelectedTabPosition() != iFindFirstVisibleItemPosition) {
                    selectTab(iFindFirstVisibleItemPosition);
                }
            }
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (TabLayoutRecyclerViewMediator.this.isProgrammaticallyScrolled || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
                return;
            }
            LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            selectTab(layoutManager.findFirstVisibleItemPosition());
        }
    }

    public TabLayoutRecyclerViewMediator(Context context, RecyclerView recyclerView, TabLayout tabLayout, int i, boolean z, Function2<? super TabLayout.f, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(function2, "tabConfigurationStrategy");
        this.context = context;
        this.recyclerView = recyclerView;
        this.tabLayout = tabLayout;
        this.headerCount = i;
        this.autoRefresh = z;
        this.tabConfigurationStrategy = function2;
        this.tabProgrammaticallySelected = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void populateTabsLayout() {
        this.tabLayout.H();
        int i = this.headerCount;
        for (int i2 = 0; i2 < i; i2++) {
            TabLayout.f fVarE = this.tabLayout.E();
            Intrinsics.checkNotNullExpressionValue(fVarE, "newTab(...)");
            this.tabConfigurationStrategy.invoke(fVarE, Integer.valueOf(i2));
            this.tabLayout.k(fVarE, false);
        }
        this.tabLayout.post(new Runnable() { // from class: com.disney.commerce.hkdlcommercelib.utilities.b
            @Override // java.lang.Runnable
            public final void run() {
                TabLayoutRecyclerViewMediator.populateTabsLayout$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateTabsLayout$lambda$0(TabLayoutRecyclerViewMediator tabLayoutRecyclerViewMediator) {
        int i = tabLayoutRecyclerViewMediator.context.getResources().getDisplayMetrics().widthPixels;
        tabLayoutRecyclerViewMediator.tabLayout.measure(0, 0);
        if (i > tabLayoutRecyclerViewMediator.tabLayout.getMeasuredWidth()) {
            tabLayoutRecyclerViewMediator.tabLayout.setTabMode(1);
            tabLayoutRecyclerViewMediator.tabLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }
    }

    public final void attach() {
        if (this.autoRefresh && this.recyclerView.getAdapter() != null) {
            this.recyclerAdapterObserver = new RecyclerView.j() { // from class: com.disney.commerce.hkdlcommercelib.utilities.TabLayoutRecyclerViewMediator.attach.1
                public void onChanged() {
                    TabLayoutRecyclerViewMediator.this.populateTabsLayout();
                }

                public void onItemRangeChanged(int positionStart, int itemCount) {
                    TabLayoutRecyclerViewMediator.this.populateTabsLayout();
                }

                public void onItemRangeInserted(int positionStart, int itemCount) {
                    TabLayoutRecyclerViewMediator.this.populateTabsLayout();
                }

                public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
                    TabLayoutRecyclerViewMediator.this.populateTabsLayout();
                }

                public void onItemRangeRemoved(int positionStart, int itemCount) {
                    TabLayoutRecyclerViewMediator.this.populateTabsLayout();
                }

                public void onItemRangeChanged(int positionStart, int itemCount, Object payload) {
                    TabLayoutRecyclerViewMediator.this.populateTabsLayout();
                }
            };
            RecyclerView.h adapter = this.recyclerView.getAdapter();
            if (adapter != null) {
                RecyclerView.j jVar = this.recyclerAdapterObserver;
                Intrinsics.checkNotNull(jVar, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.AdapterDataObserver");
                adapter.registerAdapterDataObserver(jVar);
            }
        }
        TabLayoutOnPageChangeCallback tabLayoutOnPageChangeCallback = new TabLayoutOnPageChangeCallback();
        this.onScrollListener = tabLayoutOnPageChangeCallback;
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkNotNull(tabLayoutOnPageChangeCallback, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.utilities.TabLayoutRecyclerViewMediator.TabLayoutOnPageChangeCallback");
        recyclerView.w(tabLayoutOnPageChangeCallback);
        TabLayout.d dVar = new TabLayout.d() { // from class: com.disney.commerce.hkdlcommercelib.utilities.TabLayoutRecyclerViewMediator.attach.2
            public void onTabReselected(TabLayout.f tab) {
                TabLayoutRecyclerViewMediator.this.tabProgrammaticallySelected = false;
            }

            public void onTabSelected(TabLayout.f tab) {
                if (TabLayoutRecyclerViewMediator.this.tabProgrammaticallySelected) {
                    TabLayoutRecyclerViewMediator.this.tabProgrammaticallySelected = false;
                    return;
                }
                Integer numValueOf = tab != null ? Integer.valueOf(tab.g()) : null;
                if (numValueOf != null) {
                    TabLayoutRecyclerViewMediator.this.recyclerView.K1(numValueOf.intValue());
                    TabLayoutRecyclerViewMediator.this.isProgrammaticallyScrolled = true;
                }
            }

            public void onTabUnselected(TabLayout.f tab) {
            }
        };
        this.tabSelectedListener = dVar;
        TabLayout tabLayout = this.tabLayout;
        Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type com.google.android.material.tabs.TabLayout.OnTabSelectedListener");
        tabLayout.h(dVar);
        populateTabsLayout();
    }

    public /* synthetic */ TabLayoutRecyclerViewMediator(Context context, RecyclerView recyclerView, TabLayout tabLayout, int i, boolean z, Function2 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, recyclerView, tabLayout, i, (i2 & 16) != 0 ? true : z, function2);
    }
}
