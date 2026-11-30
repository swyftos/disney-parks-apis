package com.disney.wdpro.recommender.ui.interfaces;

import android.view.View;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJW\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u000f\u001a\u00020\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fH&¢\u0006\u0004\b\t\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;", "", "Landroid/view/View;", "view", "Lcom/disney/wdpro/commons/adapter/g;", "viewType", "", "onMenuItemCLick", "(Landroid/view/View;Lcom/disney/wdpro/commons/adapter/g;)V", "onTooManyItemsSelected", "Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;", "errorDescription", "", "", "replacementDescription", "errorTitle", "replacementTitle", "(Landroid/view/View;Lcom/disney/wdpro/commons/adapter/g;Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;Ljava/util/Map;Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;Ljava/util/Map;)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface RecyclerViewItemClickListener {
    void onMenuItemCLick(@NotNull View view, @NotNull g viewType);

    void onTooManyItemsSelected(@NotNull View view, @NotNull g viewType);

    void onTooManyItemsSelected(@NotNull View view, @NotNull g viewType, @NotNull MerlinStringType errorDescription, @NotNull Map<String, ? extends Object> replacementDescription, @NotNull MerlinStringType errorTitle, @NotNull Map<String, ? extends Object> replacementTitle);
}
