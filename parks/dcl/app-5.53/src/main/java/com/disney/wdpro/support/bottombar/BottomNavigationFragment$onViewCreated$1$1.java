package com.disney.wdpro.support.bottombar;

import android.view.View;
import android.view.ViewGroup;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.databinding.BottomNavigationLayoutBinding;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BottomNavigationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "", "Lcom/disney/wdpro/support/bottombar/BottomTabBarItem;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nBottomNavigationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigationFragment.kt\ncom/disney/wdpro/support/bottombar/BottomNavigationFragment$onViewCreated$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,319:1\n1864#2,3:320\n256#3,2:323\n310#3:325\n326#3,4:326\n311#3:330\n*S KotlinDebug\n*F\n+ 1 BottomNavigationFragment.kt\ncom/disney/wdpro/support/bottombar/BottomNavigationFragment$onViewCreated$1$1\n*L\n140#1:320,3\n145#1:323,2\n146#1:325\n146#1:326,4\n146#1:330\n*E\n"})
final class BottomNavigationFragment$onViewCreated$1$1 extends Lambda implements Function1<List<? extends BottomTabBarItem>, Unit> {
    final /* synthetic */ BottomNavigationLayoutBinding $bottomNavigationBinding;
    final /* synthetic */ View $view;
    final /* synthetic */ BottomNavigationFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BottomNavigationFragment$onViewCreated$1$1(BottomNavigationLayoutBinding bottomNavigationLayoutBinding, BottomNavigationFragment bottomNavigationFragment, View view) {
        super(1);
        this.$bottomNavigationBinding = bottomNavigationLayoutBinding;
        this.this$0 = bottomNavigationFragment;
        this.$view = view;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List<BottomTabBarItem>) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(List<BottomTabBarItem> list) {
        final TabLayout.TabView tabView;
        int selectedTabPosition = this.$bottomNavigationBinding.bottomTabBar.getSelectedTabPosition();
        this.$bottomNavigationBinding.bottomTabBar.removeAllTabs();
        if (list != null) {
            BottomNavigationLayoutBinding bottomNavigationLayoutBinding = this.$bottomNavigationBinding;
            BottomNavigationFragment bottomNavigationFragment = this.this$0;
            final View view = this.$view;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final BottomTabBarItem bottomTabBarItem = (BottomTabBarItem) obj;
                TabLayout tabLayout = bottomNavigationLayoutBinding.bottomTabBar;
                tabLayout.addTab(tabLayout.newTab(), selectedTabPosition == i);
                TabLayout.Tab tabAt = bottomNavigationLayoutBinding.bottomTabBar.getTabAt(i);
                if (tabAt != null) {
                    tabAt.setCustomView(bottomNavigationFragment.getTabView(i, bottomTabBarItem, list.size()));
                }
                TabLayout.Tab tabAt2 = bottomNavigationLayoutBinding.bottomTabBar.getTabAt(i);
                if (tabAt2 != null && (tabView = tabAt2.view) != null) {
                    tabView.post(new Runnable() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationFragment$onViewCreated$1$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            BottomNavigationFragment$onViewCreated$1$1.invoke$lambda$3$lambda$2$lambda$1(tabView, bottomTabBarItem, view);
                        }
                    });
                }
                i = i2;
            }
        }
        this.this$0.badgeListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$3$lambda$2$lambda$1(TabLayout.TabView tabView, BottomTabBarItem bottomTabBarItem, View view) {
        Intrinsics.checkNotNullParameter(tabView, "$this_apply");
        Intrinsics.checkNotNullParameter(bottomTabBarItem, "$value");
        Intrinsics.checkNotNullParameter(view, "$view");
        tabView.setVisibility(bottomTabBarItem.getIsTabVisible() ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = tabView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = bottomTabBarItem.getIsTabVisible() ? view.getContext().getResources().getDimensionPixelSize(R$dimen.default_tab_icon_size) : 0;
            tabView.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
