package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager;

import android.content.Context;
import androidx.core.content.res.ResourcesCompat;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$drawable;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.SelectorPagerItem;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabConfigurationStrategy.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/TabConfigurationStrategy;", "Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;", "<init>", "()V", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "", "position", "", "onConfigureTab", "(Lcom/google/android/material/tabs/TabLayout$Tab;I)V", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/SelectorPagerItem;", "tabDataList", "Ljava/util/List;", "getTabDataList", "()Ljava/util/List;", "setTabDataList", "(Ljava/util/List;)V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class TabConfigurationStrategy implements TabLayoutMediator.TabConfigurationStrategy {
    private List<SelectorPagerItem> tabDataList = CollectionsKt.emptyList();

    public final void setTabDataList(List<SelectorPagerItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tabDataList = list;
    }

    public void onConfigureTab(final TabLayout.Tab tab, int position) {
        Context context;
        Intrinsics.checkNotNullParameter(tab, "tab");
        SelectorPagerItem selectorPagerItem = (SelectorPagerItem) CollectionsKt.getOrNull(this.tabDataList, position);
        if (selectorPagerItem == null || (context = tab.view.getContext()) == null) {
            return;
        }
        tab.setContentDescription(selectorPagerItem.getText().getAccessibilityText());
        tab.setIcon(ResourcesCompat.getDrawable(context.getResources(), R$drawable.hawkeye_guest_indicator_selector, context.getTheme()));
        tab.view.post(new Runnable() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager.TabConfigurationStrategy$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TabConfigurationStrategy.onConfigureTab$lambda$1$lambda$0(tab);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigureTab$lambda$1$lambda$0(TabLayout.Tab tab) {
        tab.view.setPadding(0, 0, 0, 0);
    }
}
