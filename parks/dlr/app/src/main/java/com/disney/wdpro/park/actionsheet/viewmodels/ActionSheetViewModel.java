package com.disney.wdpro.park.actionsheet.viewmodels;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.livedata.b;
import com.disney.wdpro.facility.feature.dashsecure.CtaDTO;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.park.actionsheet.DynamicActionSheetItemsProvider;
import com.disney.wdpro.park.actionsheet.model.ActionSheetModel;
import com.disney.wdpro.park.model.DynamicActionItem;
import com.google.common.collect.q1;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\r¢\u0006\u0004\b\u0014\u0010\u0010J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0015\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR&\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\"\u0010!\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u001b¨\u0006&"}, d2 = {"Lcom/disney/wdpro/park/actionsheet/viewmodels/ActionSheetViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/park/actionsheet/DynamicActionSheetItemsProvider;", "dynamicActionSheetItemsProvider", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/park/actionsheet/DynamicActionSheetItemsProvider;)V", "", "trackAction", "", "trackActionSheetAnalytics", "(Ljava/lang/String;)V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/park/actionsheet/model/ActionSheetModel;", "actionSheetModel", "()Landroidx/lifecycle/m0;", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/park/model/DynamicActionItem;", "selectedActionItem", "actionSheetClosed", "position", "selectActionItem", "(I)V", "", "closeActionSheet", "(Z)V", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/park/actionsheet/DynamicActionSheetItemsProvider;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "executeDelayedClose", "Z", "getExecuteDelayedClose", "()Z", "setExecuteDelayedClose", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActionSheetViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final b<Unit> actionSheetClosed;

    @NotNull
    private final m0<ActionSheetModel> actionSheetModel;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final DynamicActionSheetItemsProvider dynamicActionSheetItemsProvider;
    private boolean executeDelayedClose;

    @NotNull
    private final b<Pair<Integer, DynamicActionItem>> selectedActionItem;

    @Inject
    public ActionSheetViewModel(@NotNull k kVar, @NotNull DynamicActionSheetItemsProvider dynamicActionSheetItemsProvider) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(dynamicActionSheetItemsProvider, "dynamicActionSheetItemsProvider");
        this.analyticsHelper = kVar;
        this.dynamicActionSheetItemsProvider = dynamicActionSheetItemsProvider;
        this.selectedActionItem = new b<>();
        this.actionSheetClosed = new b<>();
        this.actionSheetModel = dynamicActionSheetItemsProvider.getActionSheet();
    }

    public static /* synthetic */ void closeActionSheet$default(ActionSheetViewModel actionSheetViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        actionSheetViewModel.closeActionSheet(z);
    }

    private final void trackActionSheetAnalytics(String trackAction) {
        this.analyticsHelper.e(trackAction, new Map.Entry[]{q1.m("link.category", "GlobalNavPlus")});
    }

    @NotNull
    public final m0<Unit> actionSheetClosed() {
        return this.actionSheetClosed;
    }

    @NotNull
    public final m0<ActionSheetModel> actionSheetModel() {
        return this.actionSheetModel;
    }

    public final void closeActionSheet(boolean trackAction) {
        ActionSheetModel actionSheetModel;
        String action;
        DynamicAnalytics analytics;
        DynamicAnalytics analytics2;
        this.executeDelayedClose = false;
        if (trackAction && (actionSheetModel = (ActionSheetModel) actionSheetModel().getValue()) != null) {
            CtaDTO closeCta = actionSheetModel.getCloseCta();
            if (closeCta == null || (analytics2 = closeCta.getAnalytics()) == null || (action = analytics2.getAction()) == null) {
                action = "Close";
            }
            k kVar = this.analyticsHelper;
            CtaDTO closeCta2 = actionSheetModel.getCloseCta();
            kVar.b(action, (closeCta2 == null || (analytics = closeCta2.getAnalytics()) == null) ? null : analytics.getData());
        }
        this.actionSheetClosed.call();
    }

    public final boolean getExecuteDelayedClose() {
        return this.executeDelayedClose;
    }

    public final void selectActionItem(int position) {
        ActionSheetModel actionSheetModel;
        if (this.selectedActionItem.getValue() != null || (actionSheetModel = (ActionSheetModel) actionSheetModel().getValue()) == null) {
            return;
        }
        this.executeDelayedClose = true;
        DynamicActionItem dynamicActionItem = actionSheetModel.getItems().get(position);
        this.selectedActionItem.setValue(new Pair(Integer.valueOf(position), dynamicActionItem));
        trackActionSheetAnalytics(dynamicActionItem.getAnalyticsText());
    }

    @NotNull
    public final m0<Pair<Integer, DynamicActionItem>> selectedActionItem() {
        return this.selectedActionItem;
    }

    public final void setExecuteDelayedClose(boolean z) {
        this.executeDelayedClose = z;
    }
}
