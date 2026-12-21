package com.go.disney.disneycruise.athome.adapter.delegate;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListLabels;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListTitle;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoyageTypeTitleDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/VoyageTypeTitleDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/VoyageTypeTitleDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListLabels;", "isUpcomingVoyages", "", "<init>", "(Z)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "labels", "ViewHolder", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VoyageTypeTitleDelegate implements Delegate<ViewHolder, ReservationListLabels> {
    public static final int $stable = 0;
    private final boolean isUpcomingVoyages;

    public VoyageTypeTitleDelegate(boolean z) {
        this.isUpcomingVoyages = z;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.voyage_type_title, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, ReservationListLabels labels) {
        if (holder != null) {
            holder.bind(labels);
        }
    }

    /* JADX INFO: compiled from: VoyageTypeTitleDelegate.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/VoyageTypeTitleDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/VoyageTypeTitleDelegate;Landroid/view/View;)V", "voyageTypeTitle", "Landroid/widget/TextView;", "addReservationButton", "Landroid/widget/Button;", "bind", "", "labels", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListLabels;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private Button addReservationButton;
        final /* synthetic */ VoyageTypeTitleDelegate this$0;
        private TextView voyageTypeTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(VoyageTypeTitleDelegate voyageTypeTitleDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = voyageTypeTitleDelegate;
            this.voyageTypeTitle = (TextView) view.findViewById(R.id.voyage_type_title);
            this.addReservationButton = (Button) view.findViewById(R.id.add_reservation_button);
        }

        public final void bind(final ReservationListLabels labels) {
            Context context;
            int i;
            ReservationListTitle pastVoyages;
            String text;
            Context context2;
            int i2;
            ReservationListTitle pastVoyages2;
            String accessibility;
            String string;
            String string2;
            AssemblyButtonModel addReservationButton;
            AssemblyButtonModel addReservationButton2;
            ReservationListTitle upcomingVoyages;
            ReservationListTitle upcomingVoyages2;
            TextView textView = this.voyageTypeTitle;
            VoyageTypeTitleDelegate voyageTypeTitleDelegate = this.this$0;
            if (voyageTypeTitleDelegate.isUpcomingVoyages) {
                if (labels == null || (upcomingVoyages2 = labels.getUpcomingVoyages()) == null || (text = upcomingVoyages2.getText()) == null) {
                    context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                    i = R.string.upcoming_cruises;
                    text = context.getString(i);
                    Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
                }
            } else if (labels == null || (pastVoyages = labels.getPastVoyages()) == null || (text = pastVoyages.getText()) == null) {
                context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                i = R.string.past_cruises;
                text = context.getString(i);
                Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
            }
            textView.setText(text);
            if (voyageTypeTitleDelegate.isUpcomingVoyages) {
                if (labels == null || (upcomingVoyages = labels.getUpcomingVoyages()) == null || (accessibility = upcomingVoyages.getAccessibility()) == null) {
                    context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                    i2 = R.string.upcoming_cruises;
                    accessibility = context2.getString(i2);
                    Intrinsics.checkNotNullExpressionValue(accessibility, "getString(...)");
                }
            } else if (labels == null || (pastVoyages2 = labels.getPastVoyages()) == null || (accessibility = pastVoyages2.getAccessibility()) == null) {
                context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                i2 = R.string.past_cruises;
                accessibility = context2.getString(i2);
                Intrinsics.checkNotNullExpressionValue(accessibility, "getString(...)");
            }
            textView.setContentDescription(accessibility);
            final Button button = this.addReservationButton;
            VoyageTypeTitleDelegate voyageTypeTitleDelegate2 = this.this$0;
            if (labels == null || (addReservationButton2 = labels.getAddReservationButton()) == null || (string = addReservationButton2.getLabel()) == null) {
                string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.stateroom_ui_add_reservation_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            button.setText(string);
            if (labels == null || (addReservationButton = labels.getAddReservationButton()) == null || (string2 = addReservationButton.getAlt()) == null) {
                string2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R.string.stateroom_ui_add_reservation_text);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            button.setContentDescription(string2);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.VoyageTypeTitleDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VoyageTypeTitleDelegate.ViewHolder.bind$lambda$2$lambda$1(button, labels, view);
                }
            });
            button.setVisibility(voyageTypeTitleDelegate2.isUpcomingVoyages ? 0 : 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2$lambda$1(Button button, ReservationListLabels reservationListLabels, View view) {
            AssemblyButtonModel addReservationButton;
            Object context = button.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity");
            ((DclFoundationAtHomeActivity) context).trackAddReservationButton();
            Object context2 = button.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity");
            ((DclFoundationAtHomeActivity) context2).deeplinkWith(Uri.parse((reservationListLabels == null || (addReservationButton = reservationListLabels.getAddReservationButton()) == null) ? null : addReservationButton.getAction()));
        }
    }
}
