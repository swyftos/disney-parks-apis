package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.delegates.KNoClickNoSelectedAccessibilityDelegate;
import com.disney.wdpro.ticketcommerce.ui.delegates.KNoClickableItemAccessibilityDelegate;
import com.disney.wdpro.ticketcommerce.ui.delegates.KNoSelectedItemAccessibilityDelegate;
import com.disney.wdpro.ticketcommerce.ui.model.ParkAdapterOptions;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ParkViewDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ParkViewHolder, ParkItem>, com.disney.wdpro.commons.adapter.a<ParkViewHolder, ParkItem> {
    private ParkDelegateListener listener;
    ParkAdapterOptions parkAdapterOptions;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;
    private x time;

    public interface ParkDelegateListener {
        void onParkSelected(int i, boolean z);
    }

    public class ParkViewHolder extends RecyclerView.g0 {
        private View divider;
        private TextView fromTextView;
        private TextView hoursTextView;
        private ImageView imagePark;
        private ImageView imageParkUnavailableOverlay;
        private TextView parkName;
        private TextView priceTextView;
        private RadioButton radioButton;

        public ParkViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_park_details, viewGroup, false));
            this.parkName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_park_name);
            this.radioButton = (RadioButton) ((RecyclerView.g0) this).itemView.findViewById(R.id.radio_select_park_item);
            this.imagePark = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.image_park);
            this.fromTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_from);
            this.priceTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_price);
            this.hoursTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_hours);
            this.imageParkUnavailableOverlay = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.image_park_unavailable_overlay);
            this.divider = ((RecyclerView.g0) this).itemView.findViewById(R.id.park_details_divider);
            this.radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$new$0(view);
                }
            });
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$new$1(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            int adapterPosition = getAdapterPosition();
            if (ParkViewDelegateAdapter.this.listener == null || adapterPosition == -1) {
                return;
            }
            ParkViewDelegateAdapter.this.listener.onParkSelected(adapterPosition, this.radioButton.isSelected());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$1(View view) {
            int adapterPosition = getAdapterPosition();
            if (ParkViewDelegateAdapter.this.listener == null || adapterPosition == -1) {
                return;
            }
            ParkViewDelegateAdapter.this.listener.onParkSelected(adapterPosition, this.radioButton.isSelected());
        }
    }

    public ParkViewDelegateAdapter(ParkDelegateListener parkDelegateListener, TicketCommerceResourceProvider ticketCommerceResourceProvider, ParkAdapterOptions parkAdapterOptions, x xVar) {
        this.listener = parkDelegateListener;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.parkAdapterOptions = parkAdapterOptions;
        this.time = xVar;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(ParkViewHolder parkViewHolder, ParkItem parkItem) {
        String string;
        String str = String.format("%1$s to %2$s", com.disney.wdpro.facilityui.util.g.c(((RecyclerView.g0) parkViewHolder).itemView.getContext(), this.time, parkItem.getStartDate()), com.disney.wdpro.facilityui.util.g.c(((RecyclerView.g0) parkViewHolder).itemView.getContext(), this.time, parkItem.getEndDate()));
        if (!parkItem.isEligible()) {
            Resources resources = ((RecyclerView.g0) parkViewHolder).itemView.getContext().getResources();
            int i = R.string.accessibility_hub_unavailable_park_name;
            String park = parkItem.getPark();
            if (!parkItem.isTicketParkHoursEnabled() || parkItem.getStartDate() == 0 || parkItem.getEndDate() == 0) {
                str = "";
            }
            string = resources.getString(i, park, str);
            ((RecyclerView.g0) parkViewHolder).itemView.setAccessibilityDelegate(new KNoClickNoSelectedAccessibilityDelegate());
        } else if (this.parkAdapterOptions.getShowByTicketText()) {
            if (parkItem.isSelected()) {
                Resources resources2 = ((RecyclerView.g0) parkViewHolder).itemView.getContext().getResources();
                int i2 = R.string.accessibility_ticket_sales_selected_park_name_and_price;
                String park2 = parkItem.getPark();
                if (!parkItem.isTicketParkHoursEnabled() || parkItem.getStartDate() == 0 || parkItem.getEndDate() == 0) {
                    str = "";
                }
                string = resources2.getString(i2, park2, str, parkItem.getPrice());
                ((RecyclerView.g0) parkViewHolder).itemView.setAccessibilityDelegate(new KNoClickNoSelectedAccessibilityDelegate());
            } else {
                Resources resources3 = ((RecyclerView.g0) parkViewHolder).itemView.getContext().getResources();
                int i3 = R.string.accessibility_ticket_sales_unselected_park_name_and_price;
                String park3 = parkItem.getPark();
                if (!parkItem.isTicketParkHoursEnabled() || parkItem.getStartDate() == 0 || parkItem.getEndDate() == 0) {
                    str = "";
                }
                string = resources3.getString(i3, park3, str, parkItem.getPrice());
                ((RecyclerView.g0) parkViewHolder).itemView.setAccessibilityDelegate(new KNoSelectedItemAccessibilityDelegate());
            }
        } else if (parkItem.isSelected()) {
            Resources resources4 = ((RecyclerView.g0) parkViewHolder).itemView.getContext().getResources();
            int i4 = R.string.accessibility_hub_selected_park_name_and_price;
            String park4 = parkItem.getPark();
            if (!parkItem.isTicketParkHoursEnabled() || parkItem.getStartDate() == 0 || parkItem.getEndDate() == 0) {
                str = "";
            }
            string = resources4.getString(i4, park4, str, parkItem.getPrice());
            ((RecyclerView.g0) parkViewHolder).itemView.setAccessibilityDelegate(new KNoClickableItemAccessibilityDelegate());
        } else {
            Resources resources5 = ((RecyclerView.g0) parkViewHolder).itemView.getContext().getResources();
            int i5 = R.string.accessibility_hub_unselected_park_name_and_price;
            String park5 = parkItem.getPark();
            if (!parkItem.isTicketParkHoursEnabled() || parkItem.getStartDate() == 0 || parkItem.getEndDate() == 0) {
                str = "";
            }
            string = resources5.getString(i5, park5, str, parkItem.getPrice());
        }
        ((RecyclerView.g0) parkViewHolder).itemView.setImportantForAccessibility(1);
        ((RecyclerView.g0) parkViewHolder).itemView.setContentDescription(string);
    }

    public ParkViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ParkViewHolder(viewGroup);
    }

    public void onBindViewHolder(ParkViewHolder parkViewHolder, ParkItem parkItem) {
        Context context = ((RecyclerView.g0) parkViewHolder).itemView.getContext();
        String price = "";
        com.disney.wdpro.support.util.f.a(parkViewHolder.imagePark, parkItem.getParkImageUrl() != null ? parkItem.getParkImageUrl() : "", R.drawable.defaut_avatar_selector);
        parkViewHolder.parkName.setText(parkItem.getPark());
        parkViewHolder.radioButton.setEnabled(parkItem.isEligible());
        String str = String.format("%1$s - %2$s", com.disney.wdpro.facilityui.util.g.c(context, this.time, parkItem.getStartDate()), com.disney.wdpro.facilityui.util.g.c(context, this.time, parkItem.getEndDate()));
        if (parkItem.isEligible()) {
            parkViewHolder.radioButton.setChecked(parkItem.isSelected());
            parkViewHolder.imageParkUnavailableOverlay.setVisibility(8);
            parkViewHolder.parkName.setTextColor(context.getColor(R.color.text_dark_blue));
            parkViewHolder.priceTextView.setTextColor(context.getColor(R.color.text_dark_blue));
            parkViewHolder.hoursTextView.setTextColor(context.getColor(R.color.text_dark_blue));
            if (this.parkAdapterOptions.getShowFromPrice()) {
                parkViewHolder.fromTextView.setVisibility(0);
                parkViewHolder.fromTextView.setText(this.ticketCommerceResourceProvider.provideFromText());
            } else {
                parkViewHolder.fromTextView.setVisibility(8);
                price = parkItem.getPrice();
            }
            if (this.parkAdapterOptions.getShowByTicketText()) {
                SpannableString spannableString = new SpannableString(this.ticketCommerceResourceProvider.provideStartFromPriceForParkSelection(parkItem.getPrice()));
                spannableString.setSpan(new StyleSpan(1), 0, parkItem.getPrice().length() + 1, 33);
                parkViewHolder.priceTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
            } else {
                parkViewHolder.priceTextView.setText(price);
            }
        } else {
            parkViewHolder.radioButton.setChecked(false);
            parkViewHolder.fromTextView.setVisibility(8);
            parkViewHolder.priceTextView.setText(parkItem.getUnavailableText());
            parkViewHolder.priceTextView.setTextColor(context.getColor(R.color.hyperion_cool_gray_400));
            parkViewHolder.parkName.setTextColor(context.getColor(R.color.hyperion_cool_gray_400));
            parkViewHolder.imageParkUnavailableOverlay.setVisibility(0);
            parkViewHolder.hoursTextView.setTextColor(context.getColor(R.color.hyperion_cool_gray_400));
        }
        if (parkItem.isTicketParkHoursEnabled() && parkItem.getStartDate() != 0 && parkItem.getEndDate() != 0) {
            parkViewHolder.hoursTextView.setVisibility(0);
            parkViewHolder.hoursTextView.setText(str);
        } else {
            parkViewHolder.hoursTextView.setVisibility(8);
        }
        if (parkViewHolder.getBindingAdapterPosition() != parkViewHolder.getBindingAdapter().getItemCount() - 1) {
            parkViewHolder.divider.setVisibility(0);
            ((RecyclerView.g0) parkViewHolder).itemView.setPadding(0, 0, 0, 0);
        } else {
            parkViewHolder.divider.setVisibility(8);
            ((RecyclerView.g0) parkViewHolder).itemView.setPadding(0, 0, 0, context.getResources().getDimensionPixelOffset(R.dimen.margin_normal));
        }
    }
}
