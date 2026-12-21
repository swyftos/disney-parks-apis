package com.swmansion.rnscreens.gamma.tabs;

import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.view.ContextThemeWrapper;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/TabsHostAppearanceCoordinator;", "", TCEventPropertiesNames.TCE_CONTEXT, "Landroidx/appcompat/view/ContextThemeWrapper;", "bottomNavigationView", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "tabScreenFragments", "", "Lcom/swmansion/rnscreens/gamma/tabs/TabScreenFragment;", "<init>", "(Landroidx/appcompat/view/ContextThemeWrapper;Lcom/google/android/material/bottomnavigation/BottomNavigationView;Ljava/util/List;)V", "appearanceApplicator", "Lcom/swmansion/rnscreens/gamma/tabs/TabsHostAppearanceApplicator;", "updateTabAppearance", "", "tabsHost", "Lcom/swmansion/rnscreens/gamma/tabs/TabsHost;", "updateMenuItems", "updateMenuItemAppearance", "menuItem", "Landroid/view/MenuItem;", "tabScreen", "Lcom/swmansion/rnscreens/gamma/tabs/TabScreen;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabsHostAppearanceCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabsHostAppearanceCoordinator.kt\ncom/swmansion/rnscreens/gamma/tabs/TabsHostAppearanceCoordinator\n+ 2 Menu.kt\nandroidx/core/view/MenuKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n46#2:48\n1872#3,2:49\n1874#3:52\n1#4:51\n*S KotlinDebug\n*F\n+ 1 TabsHostAppearanceCoordinator.kt\ncom/swmansion/rnscreens/gamma/tabs/TabsHostAppearanceCoordinator\n*L\n23#1:48\n27#1:49,2\n27#1:52\n*E\n"})
public final class TabsHostAppearanceCoordinator {

    @NotNull
    private final TabsHostAppearanceApplicator appearanceApplicator;

    @NotNull
    private final BottomNavigationView bottomNavigationView;

    @NotNull
    private final List<TabScreenFragment> tabScreenFragments;

    public TabsHostAppearanceCoordinator(@NotNull ContextThemeWrapper contextThemeWrapper, @NotNull BottomNavigationView bottomNavigationView, @NotNull List<TabScreenFragment> list) {
        Intrinsics.checkNotNullParameter(contextThemeWrapper, TCEventPropertiesNames.TCE_CONTEXT);
        Intrinsics.checkNotNullParameter(bottomNavigationView, "bottomNavigationView");
        Intrinsics.checkNotNullParameter(list, "tabScreenFragments");
        this.bottomNavigationView = bottomNavigationView;
        this.tabScreenFragments = list;
        this.appearanceApplicator = new TabsHostAppearanceApplicator(contextThemeWrapper, bottomNavigationView);
    }

    public final void updateTabAppearance(@NotNull TabsHost tabsHost) {
        Intrinsics.checkNotNullParameter(tabsHost, "tabsHost");
        this.appearanceApplicator.updateSharedAppearance(tabsHost);
        updateMenuItems();
        this.appearanceApplicator.updateFontStyles(tabsHost);
    }

    private final void updateMenuItems() {
        Menu menu = this.bottomNavigationView.getMenu();
        Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
        if (menu.size() != this.tabScreenFragments.size()) {
            this.bottomNavigationView.getMenu().clear();
        }
        int i = 0;
        for (Object obj : this.tabScreenFragments) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TabScreenFragment tabScreenFragment = (TabScreenFragment) obj;
            Menu menu2 = this.bottomNavigationView.getMenu();
            Intrinsics.checkNotNullExpressionValue(menu2, "getMenu(...)");
            MenuItem orCreateMenuItem = TabsHostAppearanceCoordinatorKt.getOrCreateMenuItem(menu2, i, tabScreenFragment.getTabScreen());
            if (orCreateMenuItem.getItemId() != i) {
                throw new IllegalStateException("[RNScreens] Illegal state: menu items are shuffled");
            }
            updateMenuItemAppearance(orCreateMenuItem, tabScreenFragment.getTabScreen());
            i = i2;
        }
    }

    public final void updateMenuItemAppearance(@NotNull MenuItem menuItem, @NotNull TabScreen tabScreen) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(tabScreen, "tabScreen");
        this.appearanceApplicator.updateMenuItemAppearance(menuItem, tabScreen);
        this.appearanceApplicator.updateBadgeAppearance(menuItem, tabScreen);
    }
}
