package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.extensions.CommonExtensionsKt;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.tabs.TabLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J\u001a\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\"\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002J\u0016\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderTodaysInfo;", "Lcom/disney/wdpro/support/dashboard/ViewHolder;", "Lcom/disney/wdpro/support/dashboard/TodaysInfoCardViewItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "getActionHandler", "()Lcom/disney/wdpro/support/dashboard/ActionHandler;", "item", "tabIconMgr", "Lcom/disney/wdpro/support/dashboard/TabIconMgr;", "tabListener", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "bind", "", "cardViewItem", "fill", "txvw", "Landroid/widget/TextView;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lcom/disney/wdpro/support/dashboard/Text;", "fillInParkData", "selected", "", "hasSecondary", "", "tabClicked", "items", "", "Lcom/disney/wdpro/support/dashboard/TodaysInfoItem;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderTodaysInfo extends ViewHolder<TodaysInfoCardViewItem> {
    private final ActionHandler actionHandler;
    private TodaysInfoCardViewItem item;
    private final TabIconMgr tabIconMgr;
    private TabLayout.OnTabSelectedListener tabListener;

    public final ActionHandler getActionHandler() {
        return this.actionHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderTodaysInfo(final View view, ActionHandler actionHandler) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
        this.tabIconMgr = new TabIconMgr();
        this.tabListener = new TabLayout.OnTabSelectedListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderTodaysInfo$tabListener$1
            private boolean tabClicked;

            public void onTabReselected(TabLayout.Tab tab) {
            }

            public void onTabSelected(TabLayout.Tab tab) {
                TodaysInfoCardViewItem todaysInfoCardViewItem = this.this$0.item;
                if (todaysInfoCardViewItem != null) {
                    View view2 = view;
                    TemplateViewHolderTodaysInfo templateViewHolderTodaysInfo = this.this$0;
                    if (this.tabClicked) {
                        todaysInfoCardViewItem.setSelected(view2.findViewById(R.id.tabs).getSelectedTabPosition());
                    }
                    templateViewHolderTodaysInfo.fillInParkData(view2.findViewById(R.id.tabs).getSelectedTabPosition(), templateViewHolderTodaysInfo.hasSecondary(todaysInfoCardViewItem.getCardItem().getItems()), this.tabClicked);
                    this.tabClicked = false;
                    TodaysInfoItem todaysInfoItem = todaysInfoCardViewItem.getCardItem().getItems().get(todaysInfoCardViewItem.getSelected());
                    if (tab != null) {
                        TabIconMgr tabIconMgr = templateViewHolderTodaysInfo.tabIconMgr;
                        Context context = view2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        tab.setIcon(tabIconMgr.getSelectedIcon(context, todaysInfoItem));
                    }
                    TabIconMgr tabIconMgr2 = templateViewHolderTodaysInfo.tabIconMgr;
                    Context context2 = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    TabLayout tabLayout = (TabLayout) view2.findViewById(R.id.tabs);
                    Intrinsics.checkNotNullExpressionValue(tabLayout, "tabs");
                    tabIconMgr2.setSelectedTabColor(context2, tabLayout, todaysInfoItem);
                }
            }

            public void onTabUnselected(TabLayout.Tab tab) {
                if (tab != null) {
                    TemplateViewHolderTodaysInfo templateViewHolderTodaysInfo = this.this$0;
                    View view2 = view;
                    TodaysInfoCardViewItem todaysInfoCardViewItem = templateViewHolderTodaysInfo.item;
                    if (todaysInfoCardViewItem != null) {
                        TodaysInfoItem todaysInfoItem = todaysInfoCardViewItem.getCardItem().getItems().get(tab.getPosition());
                        TabIconMgr tabIconMgr = templateViewHolderTodaysInfo.tabIconMgr;
                        Context context = view2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
                        tab.setIcon(tabIconMgr.getUnselectedIcon(context, todaysInfoItem));
                    }
                }
                this.tabClicked = true;
            }
        };
        view.findViewById(R.id.tabs).addOnTabSelectedListener(this.tabListener);
    }

    private final void fill(TextView txvw, Text value) {
        Unit unit;
        if (value != null) {
            txvw.setText(value.getText());
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            txvw.setText("");
        }
    }

    static /* synthetic */ void fillInParkData$default(TemplateViewHolderTodaysInfo templateViewHolderTodaysInfo, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        templateViewHolderTodaysInfo.fillInParkData(i, z, z2);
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
            TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmptinfo_txvw_primary_title);
            Intrinsics.checkNotNullExpressionValue(textView, "itemView.tmptinfo_txvw_primary_title");
            fill(textView, todaysInfoItem.getPrimaryTitle());
            TextView textView2 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmptinfo_txvw_primary_hours);
            Intrinsics.checkNotNullExpressionValue(textView2, "itemView.tmptinfo_txvw_primary_hours");
            fill(textView2, todaysInfoItem.getPrimaryHours());
            if (hasSecondary) {
                TextView textView3 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmptinfo_txvw_secondary_title);
                Intrinsics.checkNotNullExpressionValue(textView3, "itemView.tmptinfo_txvw_secondary_title");
                fill(textView3, todaysInfoItem.getSecondaryTitle());
                TextView textView4 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmptinfo_txvw_secondary_hours);
                Intrinsics.checkNotNullExpressionValue(textView4, "itemView.tmptinfo_txvw_secondary_hours");
                fill(textView4, todaysInfoItem.getSecondaryHours());
            }
            ((ActionsView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmptinfo_actions)).setActions(todaysInfoItem.getPrimaryCta(), todaysInfoItem.getSecondaryCta(), this.actionHandler, CommonExtensionsKt.isDeeplinkSame(todaysInfoItem.getPrimaryCta(), todaysInfoItem.getModuleCta()), CommonExtensionsKt.isDeeplinkSame(todaysInfoItem.getSecondaryCta(), todaysInfoItem.getModuleCta()));
            final CTA moduleCta = todaysInfoItem.getModuleCta();
            if (moduleCta != null) {
                ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.dashboard.TemplateViewHolderTodaysInfo$fillInParkData$1$1$1$1
                    @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
                    public void onDebouncedClick(View v) {
                        this.this$0.getActionHandler().handleAction(moduleCta.getAction(), moduleCta.getAnalytics());
                    }
                });
            }
            CTA actionIcon = todaysInfoItem.getActionIcon();
            if (actionIcon != null && tabClicked) {
                this.actionHandler.handleAction(actionIcon.getAction(), actionIcon.getAnalytics());
            }
            String[] strArr = new String[5];
            Text headerTitle = todaysInfoCardViewItem.getCardItem().getHeaderTitle();
            String text5 = null;
            if (headerTitle == null || (text = headerTitle.getAccessibilityText()) == null) {
                Text headerTitle2 = todaysInfoCardViewItem.getCardItem().getHeaderTitle();
                text = headerTitle2 != null ? headerTitle2.getText() : null;
            }
            strArr[0] = text;
            Text primaryTitle = todaysInfoItem.getPrimaryTitle();
            if (primaryTitle == null || (text2 = primaryTitle.getAccessibilityText()) == null) {
                Text primaryTitle2 = todaysInfoItem.getPrimaryTitle();
                text2 = primaryTitle2 != null ? primaryTitle2.getText() : null;
            }
            strArr[1] = text2;
            Text primaryHours = todaysInfoItem.getPrimaryHours();
            if (primaryHours == null || (text3 = primaryHours.getAccessibilityText()) == null) {
                Text primaryHours2 = todaysInfoItem.getPrimaryHours();
                text3 = primaryHours2 != null ? primaryHours2.getText() : null;
            }
            strArr[2] = text3;
            Text secondaryTitle = todaysInfoItem.getSecondaryTitle();
            if (secondaryTitle == null || (text4 = secondaryTitle.getAccessibilityText()) == null) {
                Text secondaryTitle2 = todaysInfoItem.getSecondaryTitle();
                text4 = secondaryTitle2 != null ? secondaryTitle2.getText() : null;
            }
            strArr[3] = text4;
            Text secondaryHours = todaysInfoItem.getSecondaryHours();
            if (secondaryHours == null || (accessibilityText = secondaryHours.getAccessibilityText()) == null) {
                Text secondaryHours2 = todaysInfoItem.getSecondaryHours();
                if (secondaryHours2 != null) {
                    text5 = secondaryHours2.getText();
                }
            } else {
                text5 = accessibilityText;
            }
            strArr[4] = text5;
            List listListOfNotNull = CollectionsKt.listOfNotNull(strArr);
            TextView textView5 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.tmptinfo_txvw_header_title);
            if (textView5 == null) {
                return;
            }
            textView5.setContentDescription(CollectionsKt.joinToString$default(listListOfNotNull, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasSecondary(List<TodaysInfoItem> items) {
        Iterator<T> it = items.iterator();
        return it.hasNext() && ((TodaysInfoItem) it.next()).getSecondaryTitle() != null;
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(TodaysInfoCardViewItem cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        View view = ((RecyclerView.ViewHolder) this).itemView;
        this.item = cardViewItem;
        TodaysInfoCardItem cardItem = cardViewItem.getCardItem();
        if (!hasSecondary(cardItem.getItems())) {
            ((TextView) view.findViewById(R.id.tmptinfo_txvw_secondary_title)).setVisibility(8);
            ((TextView) view.findViewById(R.id.tmptinfo_txvw_secondary_hours)).setVisibility(8);
        } else {
            ((TextView) view.findViewById(R.id.tmptinfo_txvw_secondary_title)).setVisibility(0);
            ((TextView) view.findViewById(R.id.tmptinfo_txvw_secondary_hours)).setVisibility(0);
        }
        TextView textView = (TextView) view.findViewById(R.id.tmptinfo_txvw_header_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tmptinfo_txvw_header_title");
        fill(textView, cardItem.getHeaderTitle());
        view.findViewById(R.id.tabs).removeAllTabs();
        View view2 = (TabLayout) view.findViewById(R.id.tabs);
        Intrinsics.checkNotNullExpressionValue(view2, "tabs");
        view2.setVisibility(cardItem.getItems().size() > 1 ? 0 : 8);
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
            TabLayout tabLayoutFindViewById = view.findViewById(R.id.tabs);
            TabLayout.Tab tabNewTab = view.findViewById(R.id.tabs).newTab();
            TabIconMgr tabIconMgr = this.tabIconMgr;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            tabLayoutFindViewById.addTab(tabNewTab.setIcon(tabIconMgr.getUnselectedIcon(context, todaysInfoItem)), false);
            ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(view.getContext());
            Context context2 = view.getContext();
            int i3 = R.string.accessibility_dashboard_park_tabs;
            Text primaryTitle = todaysInfoItem.getPrimaryTitle();
            String string = context2.getString(i3, String.valueOf(primaryTitle != null ? primaryTitle.getText() : null));
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(\n     …g()\n                    )");
            contentDescriptionBuilder.appendWithSeparator(string).appendPosition(i2, cardItem.getItems().size()).append(view.getContext().getResources().getString(R.string.accessibility_button_suffix));
            TabLayout.Tab tabAt = view.findViewById(R.id.tabs).getTabAt(i);
            if (tabAt != null) {
                tabAt.setCustomView(R.layout.view_todays_info_icon);
                tabAt.setContentDescription(contentDescriptionBuilder.toString());
            }
            i = i2;
        }
        TabLayout.Tab tabAt2 = view.findViewById(R.id.tabs).getTabAt(cardViewItem.getSelected());
        if (tabAt2 != null) {
            tabAt2.select();
        }
    }
}
