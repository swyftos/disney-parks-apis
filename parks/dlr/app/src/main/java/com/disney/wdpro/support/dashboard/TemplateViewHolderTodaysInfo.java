package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.service.utils.Constants;
import com.google.android.material.tabs.TabLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0013\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\u0014\u0010.\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u0010/\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u0014\u00100\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderTodaysInfo;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/TodaysInfoCardViewItem;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "Landroid/widget/TextView;", "txvw", "Lcom/disney/wdpro/support/dashboard/Text;", Constants.VALUE, "", "fill", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/dashboard/Text;)V", "", "selected", "", "hasSecondary", "tabClicked", "fillInParkData", "(IZZ)V", "", "Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "items", "(Ljava/util/List;)Z", "cardViewItem", "bind", "(Lcom/disney/wdpro/support/dashboard/TodaysInfoCardViewItem;)V", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "getActionHandler", "()Lcom/disney/wdpro/support/dashboard/ActionHandler;", "item", "Lcom/disney/wdpro/support/dashboard/TodaysInfoCardViewItem;", "Lcom/disney/wdpro/support/dashboard/TabIconMgr;", "tabIconMgr", "Lcom/disney/wdpro/support/dashboard/TabIconMgr;", "Lcom/google/android/material/tabs/TabLayout;", "tabs", "Lcom/google/android/material/tabs/TabLayout;", "tmptinfoTopguide", "Landroid/view/View;", "tmptinfoTxvwHeaderTitle", "Landroid/widget/TextView;", "tmptinfoTxvwPrimaryTitle", "tmptinfoTxvwPrimaryHours", "tmptinfoTxvwSecondaryTitle", "tmptinfoTxvwSecondaryHours", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "tmptinfoActions", "Lcom/disney/wdpro/support/dashboard/ActionsView;", "Lcom/google/android/material/tabs/TabLayout$d;", "tabListener", "Lcom/google/android/material/tabs/TabLayout$d;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderTodaysInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,2120:1\n1#2:2121\n1803#3,3:2122\n1878#3,3:2127\n257#4,2:2125\n*S KotlinDebug\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderTodaysInfo\n*L\n1824#1:2122,3\n1851#1:2127,3\n1848#1:2125,2\n*E\n"})
public final class TemplateViewHolderTodaysInfo extends ViewHolder<TodaysInfoCardViewItem> {
    public static final int $stable = 8;

    @NotNull
    private final ActionHandler actionHandler;

    @Nullable
    private TodaysInfoCardViewItem item;

    @NotNull
    private final TabIconMgr tabIconMgr;

    @NotNull
    private TabLayout.d tabListener;

    @NotNull
    private final TabLayout tabs;

    @NotNull
    private final ActionsView tmptinfoActions;

    @NotNull
    private final View tmptinfoTopguide;

    @NotNull
    private final TextView tmptinfoTxvwHeaderTitle;

    @NotNull
    private final TextView tmptinfoTxvwPrimaryHours;

    @NotNull
    private final TextView tmptinfoTxvwPrimaryTitle;

    @NotNull
    private final TextView tmptinfoTxvwSecondaryHours;

    @NotNull
    private final TextView tmptinfoTxvwSecondaryTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderTodaysInfo(@NotNull final View view, @NotNull ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.tabIconMgr = new TabIconMgr();
        TabLayout tabLayoutFindViewById = view.findViewById(h70.g.tabs);
        Intrinsics.checkNotNullExpressionValue(tabLayoutFindViewById, "findViewById(...)");
        TabLayout tabLayout = tabLayoutFindViewById;
        this.tabs = tabLayout;
        View viewFindViewById = view.findViewById(h70.g.tmptinfo_topguide);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tmptinfoTopguide = viewFindViewById;
        View viewFindViewById2 = view.findViewById(h70.g.tmptinfo_txvw_header_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tmptinfoTxvwHeaderTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(h70.g.tmptinfo_txvw_primary_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tmptinfoTxvwPrimaryTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(h70.g.tmptinfo_txvw_primary_hours);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tmptinfoTxvwPrimaryHours = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(h70.g.tmptinfo_txvw_secondary_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tmptinfoTxvwSecondaryTitle = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(h70.g.tmptinfo_txvw_secondary_hours);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tmptinfoTxvwSecondaryHours = (TextView) viewFindViewById6;
        Object objFindViewById = view.findViewById(h70.g.tmptinfo_actions);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.tmptinfoActions = (ActionsView) objFindViewById;
        TabLayout.d dVar = new TabLayout.d() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderTodaysInfo$tabListener$1
            private boolean tabClicked;

            public void onTabReselected(TabLayout.f tab) {
            }

            public void onTabSelected(TabLayout.f tab) {
                TodaysInfoCardViewItem todaysInfoCardViewItem = this.this$0.item;
                if (todaysInfoCardViewItem != null) {
                    View view2 = view;
                    TemplateViewHolderTodaysInfo templateViewHolderTodaysInfo = this.this$0;
                    if (this.tabClicked) {
                        todaysInfoCardViewItem.setSelected(templateViewHolderTodaysInfo.tabs.getSelectedTabPosition());
                    }
                    templateViewHolderTodaysInfo.fillInParkData(templateViewHolderTodaysInfo.tabs.getSelectedTabPosition(), templateViewHolderTodaysInfo.hasSecondary(todaysInfoCardViewItem.getCardItem().getItems()), this.tabClicked);
                    this.tabClicked = false;
                    TodaysInfoItem todaysInfoItem = todaysInfoCardViewItem.getCardItem().getItems().get(todaysInfoCardViewItem.getSelected());
                    if (tab != null) {
                        TabIconMgr tabIconMgr = templateViewHolderTodaysInfo.tabIconMgr;
                        Context context = view2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        tab.r(tabIconMgr.getSelectedIcon(context, todaysInfoItem));
                    }
                    TabIconMgr tabIconMgr2 = templateViewHolderTodaysInfo.tabIconMgr;
                    Context context2 = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    tabIconMgr2.setSelectedTabColor(context2, templateViewHolderTodaysInfo.tabs, todaysInfoItem);
                }
            }

            public void onTabUnselected(TabLayout.f tab) {
                if (tab != null) {
                    TemplateViewHolderTodaysInfo templateViewHolderTodaysInfo = this.this$0;
                    View view2 = view;
                    TodaysInfoCardViewItem todaysInfoCardViewItem = templateViewHolderTodaysInfo.item;
                    if (todaysInfoCardViewItem != null) {
                        TodaysInfoItem todaysInfoItem = todaysInfoCardViewItem.getCardItem().getItems().get(tab.g());
                        TabIconMgr tabIconMgr = templateViewHolderTodaysInfo.tabIconMgr;
                        Context context = view2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        tab.r(tabIconMgr.getUnselectedIcon(context, todaysInfoItem));
                    }
                }
                this.tabClicked = true;
            }
        };
        this.tabListener = dVar;
        tabLayout.addOnTabSelectedListener(dVar);
    }

    private final void fill(TextView txvw, Text value) {
        txvw.setText(value != null ? value.getText() : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fillInParkData(int selected, boolean hasSecondary, boolean tabClicked) {
        String text;
        String text2;
        String text3;
        String text4;
        String accessibilityText;
        TodaysInfoCardViewItem todaysInfoCardViewItem = this.item;
        if (todaysInfoCardViewItem != null) {
            TodaysInfoItem todaysInfoItem = todaysInfoCardViewItem.getCardItem().getItems().get(selected);
            fill(this.tmptinfoTxvwPrimaryTitle, todaysInfoItem.getPrimaryTitle());
            fill(this.tmptinfoTxvwPrimaryHours, todaysInfoItem.getPrimaryHours());
            if (hasSecondary) {
                fill(this.tmptinfoTxvwSecondaryTitle, todaysInfoItem.getSecondaryTitle());
                fill(this.tmptinfoTxvwSecondaryHours, todaysInfoItem.getSecondaryHours());
            }
            ActionsView.setActions$default(this.tmptinfoActions, todaysInfoItem.getPrimaryCta(), todaysInfoItem.getSecondaryCta(), this.actionHandler, false, false, 24, null);
            final CTA moduleCta = todaysInfoItem.getModuleCta();
            if (moduleCta != null) {
                ((RecyclerView.g0) this).itemView.setOnClickListener(new com.disney.wdpro.support.views.n() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderTodaysInfo$fillInParkData$1$1$1$1
                    @Override // com.disney.wdpro.support.views.n
                    public void onDebouncedClick(View v) {
                        this.this$0.getActionHandler().handleAction(moduleCta.getAction(), moduleCta.getAnalytics());
                    }
                });
            }
            CTA actionIcon = todaysInfoItem.getActionIcon();
            if (actionIcon != null && tabClicked) {
                this.actionHandler.handleAction(actionIcon.getAction(), actionIcon.getAnalytics());
            }
            Text headerTitle = todaysInfoCardViewItem.getCardItem().getHeaderTitle();
            String text5 = null;
            if (headerTitle == null || (text = headerTitle.getAccessibilityText()) == null) {
                Text headerTitle2 = todaysInfoCardViewItem.getCardItem().getHeaderTitle();
                text = headerTitle2 != null ? headerTitle2.getText() : null;
            }
            Text primaryTitle = todaysInfoItem.getPrimaryTitle();
            if (primaryTitle == null || (text2 = primaryTitle.getAccessibilityText()) == null) {
                Text primaryTitle2 = todaysInfoItem.getPrimaryTitle();
                text2 = primaryTitle2 != null ? primaryTitle2.getText() : null;
            }
            Text primaryHours = todaysInfoItem.getPrimaryHours();
            if (primaryHours == null || (text3 = primaryHours.getAccessibilityText()) == null) {
                Text primaryHours2 = todaysInfoItem.getPrimaryHours();
                text3 = primaryHours2 != null ? primaryHours2.getText() : null;
            }
            Text secondaryTitle = todaysInfoItem.getSecondaryTitle();
            if (secondaryTitle == null || (text4 = secondaryTitle.getAccessibilityText()) == null) {
                Text secondaryTitle2 = todaysInfoItem.getSecondaryTitle();
                text4 = secondaryTitle2 != null ? secondaryTitle2.getText() : null;
            }
            Text secondaryHours = todaysInfoItem.getSecondaryHours();
            if (secondaryHours == null || (accessibilityText = secondaryHours.getAccessibilityText()) == null) {
                Text secondaryHours2 = todaysInfoItem.getSecondaryHours();
                if (secondaryHours2 != null) {
                    text5 = secondaryHours2.getText();
                }
            } else {
                text5 = accessibilityText;
            }
            this.tmptinfoTxvwHeaderTitle.setContentDescription(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{text, text2, text3, text4, text5}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
    }

    static /* synthetic */ void fillInParkData$default(TemplateViewHolderTodaysInfo templateViewHolderTodaysInfo, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        templateViewHolderTodaysInfo.fillInParkData(i, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasSecondary(List<TodaysInfoItem> items) {
        Iterator<T> it = items.iterator();
        return it.hasNext() && ((TodaysInfoItem) it.next()).getSecondaryTitle() != null;
    }

    @NotNull
    public final ActionHandler getActionHandler() {
        return this.actionHandler;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull TodaysInfoCardViewItem cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.g0) this).itemView;
        this.item = cardViewItem;
        TodaysInfoCardItem cardItem = cardViewItem.getCardItem();
        if (hasSecondary(cardItem.getItems())) {
            this.tmptinfoTxvwSecondaryTitle.setVisibility(0);
            this.tmptinfoTxvwSecondaryHours.setVisibility(0);
        } else {
            this.tmptinfoTxvwSecondaryTitle.setVisibility(8);
            this.tmptinfoTxvwSecondaryHours.setVisibility(8);
        }
        fill(this.tmptinfoTxvwHeaderTitle, cardItem.getHeaderTitle());
        this.tabs.removeAllTabs();
        this.tabs.setVisibility(cardItem.getItems().size() > 1 ? 0 : 8);
        if (cardItem.getItems().size() <= 1) {
            fillInParkData$default(this, 0, hasSecondary(cardItem.getItems()), false, 4, null);
            return;
        }
        int i = 0;
        for (Object obj : cardItem.getItems()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TodaysInfoItem todaysInfoItem = (TodaysInfoItem) obj;
            TabLayout tabLayout = this.tabs;
            TabLayout.f fVarNewTab = tabLayout.newTab();
            TabIconMgr tabIconMgr = this.tabIconMgr;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            tabLayout.addTab(fVarNewTab.r(tabIconMgr.getUnselectedIcon(context, todaysInfoItem)), false);
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(view.getContext());
            String string = view.getContext().getString(h70.l.accessibility_dashboard_park_tabs);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Text primaryTitle = todaysInfoItem.getPrimaryTitle();
            dVar.m(com.disney.wdpro.commons.utils.m.e(string, new Object[]{String.valueOf(primaryTitle != null ? primaryTitle.getText() : null)})).j(i2, cardItem.getItems().size()).f(view.getContext().getResources().getString(h70.l.accessibility_button_suffix));
            TabLayout.f tabAt = this.tabs.getTabAt(i);
            if (tabAt != null) {
                tabAt.o(h70.i.view_todays_info_icon);
                tabAt.n(dVar.toString());
            }
            i = i2;
        }
        TabLayout.f tabAt2 = this.tabs.getTabAt(cardViewItem.getSelected());
        if (tabAt2 != null) {
            tabAt2.m();
        }
    }
}
