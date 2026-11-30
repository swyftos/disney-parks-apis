package com.disney.wdpro.dinecheckin.walkup.wait.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextViewBinder;
import com.disney.wdpro.dinecheckin.checkin.adapter.da.BoldTextViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.EmptyViewBinder;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.ConflictWalkUpCardViewBinder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/ConflictWalkUpModelWrapper;", "", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;", "headerModel", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "subTitleModel", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;", "newWalkUpReservation", "cardSeparatorModel", "conflictingReservationModel", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "toRecyclerViewModelList", "()Ljava/util/List;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;", "getHeaderModel", "()Lcom/disney/wdpro/dinecheckin/checkin/adapter/da/BoldTextViewBinder$Model;", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "getSubTitleModel", "()Lcom/disney/wdpro/dinecheckin/checkin/adapter/CheckInTextViewBinder$Model;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;", "getNewWalkUpReservation", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;", "getCardSeparatorModel", "getConflictingReservationModel", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConflictWalkUpModelWrapper {
    public static final int $stable = 8;

    @NotNull
    private final BoldTextViewBinder.Model cardSeparatorModel;

    @NotNull
    private final ConflictWalkUpCardViewBinder.Model conflictingReservationModel;

    @NotNull
    private final BoldTextViewBinder.Model headerModel;

    @NotNull
    private final ConflictWalkUpCardViewBinder.Model newWalkUpReservation;

    @NotNull
    private final CheckInTextViewBinder.Model subTitleModel;

    public ConflictWalkUpModelWrapper(@NotNull BoldTextViewBinder.Model model, @NotNull CheckInTextViewBinder.Model model2, @NotNull ConflictWalkUpCardViewBinder.Model model3, @NotNull BoldTextViewBinder.Model model4, @NotNull ConflictWalkUpCardViewBinder.Model model5) {
        Intrinsics.checkNotNullParameter(model, "headerModel");
        Intrinsics.checkNotNullParameter(model2, "subTitleModel");
        Intrinsics.checkNotNullParameter(model3, "newWalkUpReservation");
        Intrinsics.checkNotNullParameter(model4, "cardSeparatorModel");
        Intrinsics.checkNotNullParameter(model5, "conflictingReservationModel");
        this.headerModel = model;
        this.subTitleModel = model2;
        this.newWalkUpReservation = model3;
        this.cardSeparatorModel = model4;
        this.conflictingReservationModel = model5;
    }

    @NotNull
    public final BoldTextViewBinder.Model getCardSeparatorModel() {
        return this.cardSeparatorModel;
    }

    @NotNull
    public final ConflictWalkUpCardViewBinder.Model getConflictingReservationModel() {
        return this.conflictingReservationModel;
    }

    @NotNull
    public final BoldTextViewBinder.Model getHeaderModel() {
        return this.headerModel;
    }

    @NotNull
    public final ConflictWalkUpCardViewBinder.Model getNewWalkUpReservation() {
        return this.newWalkUpReservation;
    }

    @NotNull
    public final CheckInTextViewBinder.Model getSubTitleModel() {
        return this.subTitleModel;
    }

    @NotNull
    public final List<g> toRecyclerViewModelList() {
        return CollectionsKt.listOf(new g[]{new EmptyViewBinder.Model(ViewExtKt.dpToPx(20)), this.headerModel, this.subTitleModel, new EmptyViewBinder.Model(ViewExtKt.dpToPx(16)), this.newWalkUpReservation, new EmptyViewBinder.Model(ViewExtKt.dpToPx(16)), this.cardSeparatorModel, new EmptyViewBinder.Model(ViewExtKt.dpToPx(16)), this.conflictingReservationModel});
    }
}
