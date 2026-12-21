package com.go.disney.disneycruise.widget.adapter.delegate;

import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.profile_ui.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.widget.BookingOrderConfirmedItemView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningBookingConfirmed;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningBookingConfirmedItem;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VacationPlanningBookingConfirmedDelegate implements Delegate<ViewHolder, VacationPlanningBookingConfirmed> {
    private AccessibilityManager accessibilityManager;
    private OnBookingConfirmedListener listener;

    public interface OnBookingConfirmedListener {
        void onViewMoreLinkClicked();
    }

    public VacationPlanningBookingConfirmedDelegate(Context context, OnBookingConfirmedListener onBookingConfirmedListener) {
        this.accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        this.listener = onBookingConfirmedListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, VacationPlanningBookingConfirmed vacationPlanningBookingConfirmed) {
        viewHolder.bind(vacationPlanningBookingConfirmed);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView description;
        private final ConstraintLayout headerContainer;
        private final TextView icon;
        private final ConstraintLayout infoContainer;
        private final LinearLayout itemContainer;
        private final TextView staterooms;
        private final TextView title;
        private final BookingOrderConfirmedItemView totalStateroom;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_booking_confirmed_state, viewGroup, false));
            this.title = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.booking_confirmed_label);
            this.description = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.booking_confirmed_description);
            this.icon = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.booking_confirmed_icon);
            this.staterooms = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.booking_state_staterooms);
            this.totalStateroom = (BookingOrderConfirmedItemView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.state_room_total);
            this.itemContainer = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.stateroom_container);
            this.infoContainer = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.booking_confirmed_info);
            this.headerContainer = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.booking_header_container);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(VacationPlanningBookingConfirmed vacationPlanningBookingConfirmed) {
            this.title.setText(vacationPlanningBookingConfirmed.getTitle());
            this.description.setText(vacationPlanningBookingConfirmed.getDescription());
            this.icon.setText(Html.fromHtml(vacationPlanningBookingConfirmed.getIcon()));
            this.staterooms.setText(vacationPlanningBookingConfirmed.getStateroomTitle());
            this.totalStateroom.setTitle(vacationPlanningBookingConfirmed.getTotalTitle());
            this.totalStateroom.setPrice(vacationPlanningBookingConfirmed.getTotalPrice());
            this.totalStateroom.setDescription(vacationPlanningBookingConfirmed.getTotalDescription());
            createItems(vacationPlanningBookingConfirmed.getItems());
            defineInfoVisibility(vacationPlanningBookingConfirmed);
        }

        private void defineInfoVisibility(final VacationPlanningBookingConfirmed vacationPlanningBookingConfirmed) {
            this.infoContainer.setVisibility(vacationPlanningBookingConfirmed.isInfoShowed() ? 0 : 8);
            if (!vacationPlanningBookingConfirmed.isInfoShowed()) {
                addViewMoreLink(vacationPlanningBookingConfirmed);
            } else {
                this.headerContainer.setContentDescription(vacationPlanningBookingConfirmed.getDescription());
            }
            this.headerContainer.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningBookingConfirmedDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$defineInfoVisibility$0(vacationPlanningBookingConfirmed, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$defineInfoVisibility$0(VacationPlanningBookingConfirmed vacationPlanningBookingConfirmed, View view) {
            if (VacationPlanningBookingConfirmedDelegate.this.accessibilityManager.isEnabled() && VacationPlanningBookingConfirmedDelegate.this.accessibilityManager.isTouchExplorationEnabled()) {
                showStateInfo(vacationPlanningBookingConfirmed);
            }
        }

        private void addViewMoreLink(final VacationPlanningBookingConfirmed vacationPlanningBookingConfirmed) {
            SpannableString spannableString = new SpannableString(vacationPlanningBookingConfirmed.getDescription() + " " + ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.booking_confirmed_view_more));
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningBookingConfirmedDelegate.ViewHolder.1
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    ViewHolder.this.showStateInfo(vacationPlanningBookingConfirmed);
                    VacationPlanningBookingConfirmedDelegate.this.listener.onViewMoreLinkClicked();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                }
            };
            int length = vacationPlanningBookingConfirmed.getDescription().length() + ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.booking_confirmed_view_more).length() + 1;
            spannableString.setSpan(clickableSpan, vacationPlanningBookingConfirmed.getDescription().length(), length, 33);
            spannableString.setSpan(ResourcesCompat.getFont(((RecyclerView.ViewHolder) this).itemView.getContext(), R.font.twdc_font_medium), vacationPlanningBookingConfirmed.getDescription().length(), length, 34);
            this.description.setText(spannableString);
            this.description.setLinksClickable(true);
            this.description.setMovementMethod(LinkMovementMethod.getInstance());
            this.description.setHighlightColor(0);
            this.headerContainer.setContentDescription(vacationPlanningBookingConfirmed.getTitle() + " " + ((Object) this.description.getText()) + ", " + ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.accessibility_future_cruise_button));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void showStateInfo(VacationPlanningBookingConfirmed vacationPlanningBookingConfirmed) {
            vacationPlanningBookingConfirmed.setInfoShowed(true);
            defineInfoVisibility(vacationPlanningBookingConfirmed);
            this.description.setText(vacationPlanningBookingConfirmed.getDescription());
        }

        private void createItems(List<VacationPlanningBookingConfirmedItem> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            this.itemContainer.removeAllViews();
            for (VacationPlanningBookingConfirmedItem vacationPlanningBookingConfirmedItem : list) {
                BookingOrderConfirmedItemView bookingOrderConfirmedItemView = new BookingOrderConfirmedItemView(((RecyclerView.ViewHolder) this).itemView.getContext());
                bookingOrderConfirmedItemView.setTitle(vacationPlanningBookingConfirmedItem.getTitle());
                bookingOrderConfirmedItemView.setPrice(vacationPlanningBookingConfirmedItem.getPrice());
                bookingOrderConfirmedItemView.setDescription(vacationPlanningBookingConfirmedItem.getDescription());
                bookingOrderConfirmedItemView.setContentDescription();
                this.itemContainer.addView(bookingOrderConfirmedItemView);
            }
        }
    }
}
