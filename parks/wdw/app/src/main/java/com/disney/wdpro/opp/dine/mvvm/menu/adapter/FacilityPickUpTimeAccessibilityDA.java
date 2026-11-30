package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeRecyclerModel;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA$HeaderDetailViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA;", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;", "<init>", "()V", "vh", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA$HeaderDetailViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;)V", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityPickUpTimeAccessibilityDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityPickUpTimeAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeAccessibilityDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
public final class FacilityPickUpTimeAccessibilityDA implements com.disney.wdpro.commons.adapter.a<FacilityPickUpTimeDA.HeaderDetailViewHolder, FacilityPickUpTimeRecyclerModel> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeAccessibilityDA$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/support/recyclerview/a;", "createDecorator", "(Lcom/disney/wdpro/commons/x;)Lcom/disney/wdpro/support/recyclerview/a;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final com.disney.wdpro.support.recyclerview.a createDecorator(@NotNull com.disney.wdpro.commons.x time) {
            Intrinsics.checkNotNullParameter(time, "time");
            return new com.disney.wdpro.support.recyclerview.a(new FacilityPickUpTimeDA(time), new FacilityPickUpTimeAccessibilityDA());
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final com.disney.wdpro.support.recyclerview.a createDecorator(@NotNull com.disney.wdpro.commons.x xVar) {
        return INSTANCE.createDecorator(xVar);
    }

    public void onBindViewHolderAccessibility(@Nullable FacilityPickUpTimeDA.HeaderDetailViewHolder vh, @Nullable FacilityPickUpTimeRecyclerModel model) {
        View view;
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d((vh == null || (view = ((RecyclerView.g0) vh).itemView) == null) ? null : view.getContext());
        String pickUpMessageText = (model == null || vh == null) ? null : vh.getPickUpMessageText(model);
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (pickUpMessageText == null) {
            pickUpMessageText = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String pickUpTitleText = vh != null ? vh.getPickUpTitleText() : null;
        if (pickUpTitleText != null) {
            str = pickUpTitleText;
        }
        dVar.m(str).f(pickUpMessageText);
        if (vh != null) {
            vh.setPickUpTimeAccessibility(dVar.p());
        }
    }
}
