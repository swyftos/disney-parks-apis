package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ReservationListFooterDelegate implements Delegate<ViewHolder, Void> {
    private ReservationListFooterListener reservationListFooterListener;

    public interface ReservationListFooterListener {
        void addReservationClick();
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.reservation_list_footer, parent, false);
        this.reservationListFooterListener = (ReservationListFooterListener) viewInflate.getContext();
        return new ViewHolder(viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Void aVoid) {
        setFooterContentDescription(holder);
        holder.addReservation.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ReservationListFooterDelegate.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ReservationListFooterDelegate.this.reservationListFooterListener != null) {
                    ReservationListFooterDelegate.this.reservationListFooterListener.addReservationClick();
                }
            }
        });
    }

    private void setFooterContentDescription(ViewHolder holder) {
        holder.addReservation.setContentDescription(holder.addReservation.getContext().getString(R.string.accessibility_add_reservation));
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private LinearLayout addReservation;

        public ViewHolder(View itemView) {
            super(itemView);
            this.addReservation = (LinearLayout) itemView.findViewById(R.id.add_reservation_layout);
        }
    }
}
