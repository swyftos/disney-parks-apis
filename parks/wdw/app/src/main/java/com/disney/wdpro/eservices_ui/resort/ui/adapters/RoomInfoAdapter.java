package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.databinding.ResortRoomInfoBinding;
import com.disney.wdpro.eservices_ui.databinding.ResortRoomTypeBinding;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.RoomInfoAdapterPresenter;
import com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomInfoView;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.models.RoomInfoItem;
import com.disney.wdpro.support.views.GlueTextView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0011\b\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/RoomInfoAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/RoomInfoAdapter$FacilityRoomInfoViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/RoomInfoItem;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomInfoAdapterPresenter;", "presenter", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomInfoAdapterPresenter;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/RoomInfoAdapter$FacilityRoomInfoViewHolder;", "holder", MMEConstants.ML_MODEL, "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/RoomInfoAdapter$FacilityRoomInfoViewHolder;Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/models/RoomInfoItem;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/RoomInfoAdapterPresenter;", "FacilityRoomInfoViewHolder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RoomInfoAdapter implements com.disney.wdpro.commons.adapter.c<FacilityRoomInfoViewHolder, RoomInfoItem> {

    @NotNull
    private final RoomInfoAdapterPresenter presenter;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u001a\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/RoomInfoAdapter$FacilityRoomInfoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortRoomInfoView;", "Lcom/disney/wdpro/eservices_ui/databinding/ResortRoomInfoBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/RoomInfoAdapter;Lcom/disney/wdpro/eservices_ui/databinding/ResortRoomInfoBinding;)V", "Landroid/widget/LinearLayout;", "getRoomTypesParentLayout", "()Landroid/widget/LinearLayout;", "", "text", "", "setConfirmation", "(Ljava/lang/String;)V", "setDetail", "setConfirmationContentDescription", "setDetailContentDescription", "hideRoomTypeParentView", "()V", "roomType", "", "totalAccommodations", "thisAccommodation", "labelContentDescription", "valueContentDescription", "inflateAndAddRoomTypeView", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "mRoomTypesParentLayout", "Landroid/widget/LinearLayout;", "Landroidx/appcompat/widget/AppCompatTextView;", "mConfirmationTextView", "Landroidx/appcompat/widget/AppCompatTextView;", "mDetailsTextView", "Lcom/disney/wdpro/support/views/GlueTextView;", "mDetailsLabelView", "Lcom/disney/wdpro/support/views/GlueTextView;", "getParentChildCount", "()I", "parentChildCount", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class FacilityRoomInfoViewHolder extends RecyclerView.g0 implements ResortRoomInfoView {

        @NotNull
        private final AppCompatTextView mConfirmationTextView;

        @NotNull
        private final GlueTextView mDetailsLabelView;

        @NotNull
        private final AppCompatTextView mDetailsTextView;

        @NotNull
        private final LinearLayout mRoomTypesParentLayout;
        final /* synthetic */ RoomInfoAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityRoomInfoViewHolder(@NotNull RoomInfoAdapter roomInfoAdapter, ResortRoomInfoBinding resortRoomInfoBinding) {
            super(resortRoomInfoBinding.getRoot());
            Intrinsics.checkNotNullParameter(resortRoomInfoBinding, "binding");
            this.this$0 = roomInfoAdapter;
            LinearLayout linearLayout = resortRoomInfoBinding.roomTypesParentLayout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "roomTypesParentLayout");
            this.mRoomTypesParentLayout = linearLayout;
            AppCompatTextView appCompatTextView = resortRoomInfoBinding.confirmationValue;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "confirmationValue");
            this.mConfirmationTextView = appCompatTextView;
            AppCompatTextView appCompatTextView2 = resortRoomInfoBinding.packageDetailsValue;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "packageDetailsValue");
            this.mDetailsTextView = appCompatTextView2;
            GlueTextView glueTextView = resortRoomInfoBinding.packageDetailsLabel;
            Intrinsics.checkNotNullExpressionValue(glueTextView, "packageDetailsLabel");
            this.mDetailsLabelView = glueTextView;
            appCompatTextView.setVisibility(8);
            appCompatTextView2.setVisibility(8);
            glueTextView.setVisibility(8);
            linearLayout.setVisibility(0);
        }

        /* JADX INFO: renamed from: getRoomTypesParentLayout, reason: from getter */
        private final LinearLayout getMRoomTypesParentLayout() {
            return this.mRoomTypesParentLayout;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomInfoView
        public int getParentChildCount() {
            return getMRoomTypesParentLayout().getChildCount();
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomInfoView
        public void hideRoomTypeParentView() {
            this.mRoomTypesParentLayout.setVisibility(8);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomInfoView
        public void inflateAndAddRoomTypeView(@Nullable String roomType, int totalAccommodations, @Nullable String thisAccommodation, @Nullable String labelContentDescription, @Nullable String valueContentDescription) {
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            ResortRoomTypeBinding resortRoomTypeBindingInflate = ResortRoomTypeBinding.inflate(LayoutInflater.from(context), getMRoomTypesParentLayout(), false);
            Intrinsics.checkNotNullExpressionValue(resortRoomTypeBindingInflate, "inflate(...)");
            AppCompatTextView appCompatTextView = resortRoomTypeBindingInflate.roomTypeLabel;
            appCompatTextView.setText(GlueTextUtilKt.asEServicesGlueTextFormattedAndroid(context.getResources().getQuantityString(R.plurals.room_type, totalAccommodations), new Object[]{thisAccommodation}));
            appCompatTextView.setContentDescription(labelContentDescription);
            AppCompatTextView appCompatTextView2 = resortRoomTypeBindingInflate.roomTypeValue;
            appCompatTextView2.setText(roomType);
            appCompatTextView2.setContentDescription(valueContentDescription);
            getMRoomTypesParentLayout().addView(resortRoomTypeBindingInflate.roomTypeLayout);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomInfoView
        public void setConfirmation(@Nullable String text) {
            this.mConfirmationTextView.setText(text);
            this.mConfirmationTextView.setVisibility(0);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomInfoView
        public void setConfirmationContentDescription(@Nullable String text) {
            this.mConfirmationTextView.setContentDescription(text);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomInfoView
        public void setDetail(@Nullable String text) {
            AppCompatTextView appCompatTextView = this.mDetailsTextView;
            appCompatTextView.setText(text);
            appCompatTextView.setVisibility(0);
            this.mDetailsLabelView.setVisibility(0);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.mvp.view.ResortRoomInfoView
        public void setDetailContentDescription(@Nullable String text) {
            this.mDetailsTextView.setContentDescription(text);
        }
    }

    @Inject
    public RoomInfoAdapter(@NotNull RoomInfoAdapterPresenter roomInfoAdapterPresenter) {
        Intrinsics.checkNotNullParameter(roomInfoAdapterPresenter, "presenter");
        this.presenter = roomInfoAdapterPresenter;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public FacilityRoomInfoViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ResortRoomInfoBinding resortRoomInfoBindingInflate = ResortRoomInfoBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(resortRoomInfoBindingInflate, "inflate(...)");
        return new FacilityRoomInfoViewHolder(this, resortRoomInfoBindingInflate);
    }

    public void onBindViewHolder(@NotNull FacilityRoomInfoViewHolder holder, @NotNull RoomInfoItem model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
        this.presenter.setViewAndModel(holder, model.getResortReservationModel());
    }
}
