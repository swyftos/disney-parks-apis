package com.disney.wdpro.opp.dine.review.adapter;

import com.disney.wdpro.opp.dine.launcher.adapter.MenuErrorMessageDA;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/RestaurantClosedErrorViewAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/opp/dine/launcher/adapter/MenuErrorMessageDA$MenuErrorMessageActions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/launcher/adapter/MenuErrorMessageDA$MenuErrorMessageActions;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "displayError", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/launcher/adapter/MenuErrorMessageDA$MenuErrorMessageActions;", "getActions", "()Lcom/disney/wdpro/opp/dine/launcher/adapter/MenuErrorMessageDA$MenuErrorMessageActions;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RestaurantClosedErrorViewAdapter extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> {
    public static final int $stable = 8;

    @NotNull
    private final MenuErrorMessageDA.MenuErrorMessageActions actions;

    public RestaurantClosedErrorViewAdapter(@NotNull MenuErrorMessageDA.MenuErrorMessageActions menuErrorMessageActions) {
        Intrinsics.checkNotNullParameter(menuErrorMessageActions, "actions");
        this.actions = menuErrorMessageActions;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(500, new MenuErrorMessageDA(menuErrorMessageActions));
    }

    public final void displayError(@NotNull MenuErrorRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(model);
    }

    @NotNull
    public final MenuErrorMessageDA.MenuErrorMessageActions getActions() {
        return this.actions;
    }
}
