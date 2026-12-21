package com.go.disney.disneycruise.athome.adapter.delegate;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.MediaUtils;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ReservationStateRoomDelegate implements Delegate<ViewHolder, Item> {
    private Context context;
    private ResProfile[] profiles;
    private StateRoomClickListener stateRoomClickListener;

    public interface StateRoomClickListener {
        void onStateRoomClicked(ResProfile[] profiles, Item item);
    }

    public void setProfiles(ResProfile[] profiles) {
        this.profiles = profiles;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.stateroom_detail_layout, parent, false);
        Context context = viewInflate.getContext();
        this.context = context;
        this.stateRoomClickListener = (StateRoomClickListener) context;
        return new ViewHolder(viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(final ViewHolder holder, final Item stateRoom) {
        holder.stateRoomItems = stateRoom.getStateRoomItems();
        holder.stateRoomPosition = stateRoom.getStateRoomPosition();
        holder.mStateRoomNumber.setText(this.context.getString(R.string.stateroom_text, stateRoom.getItemStateroom().getNumber()));
        holder.mFirstNames.setText(ReservationUtils.getStateroomGuestName(this.profiles, stateRoom.getGuests()));
        if (stateRoom.getInvoice().getBalance().getTotal() == null) {
            holder.balanceParentLayout.setVisibility(8);
            holder.mBalanceDue.setText("");
        } else {
            holder.balanceParentLayout.setVisibility(0);
            holder.mBalanceDue.setText(stateRoom.getInvoice().getBalance().getDue() != null ? ReservationUtils.currencyFormat(stateRoom.getInvoice().getBalance().getDue(), stateRoom.getInvoice().getBalance().getCurrency()) : "");
        }
        holder.mConfirmationNumber.setText(this.context.getString(R.string.stateroom_confirmation_no, stateRoom.getConfirmationNumber()));
        String url = TextUtils.isEmpty(stateRoom.getItemStateroom().getMedias().getStandardFinderThumb().getUrl()) ? null : stateRoom.getItemStateroom().getMedias().getStandardFinderThumb().getUrl();
        holder.imageIcon.setVisibility(0);
        holder.imageView.setVisibility(0);
        if (url != null) {
            Picasso.get().load(MediaUtils.INSTANCE.getResizedImageUrl(url, stateRoom.getItemStateroom().getMedia())).placeholder(R.drawable.circle_athome).fit().into(holder.imageView, new Callback() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ReservationStateRoomDelegate.1
                public void onSuccess() {
                    holder.imageIcon.setVisibility(4);
                }

                public void onError(Exception e) {
                    holder.imageView.setBackground(ContextCompat.getDrawable(ReservationStateRoomDelegate.this.context, R.drawable.circle_athome));
                    holder.imageIcon.setVisibility(0);
                }
            });
        }
        setStateRoomContentDescription(holder);
        holder.stateroomCardParent.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ReservationStateRoomDelegate.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ReservationStateRoomDelegate.this.stateRoomClickListener != null) {
                    ReservationStateRoomDelegate.this.stateRoomClickListener.onStateRoomClicked(ReservationStateRoomDelegate.this.profiles, stateRoom);
                }
            }
        });
    }

    private void setStateRoomContentDescription(ViewHolder holder) {
        Context context = ((RecyclerView.ViewHolder) holder).itemView.getContext();
        String[] strArrSplit = holder.mConfirmationNumber.getText().toString().split(Constants.NUMERAL, 2);
        if (holder.mBalanceDue.getText().toString() == null || holder.mBalanceDue.getText().toString().equals("")) {
            holder.stateroomCardParent.setContentDescription(context.getString(R.string.accessibility_state_room_no_balance, holder.mStateRoomNumber.getText().toString(), holder.mFirstNames.getText().toString(), strArrSplit[0], strArrSplit[1].replace("", " "), Integer.valueOf(holder.stateRoomPosition), Integer.valueOf(holder.stateRoomItems)));
        } else {
            holder.stateroomCardParent.setContentDescription(context.getString(R.string.accessibility_state_room_with_balance, holder.mStateRoomNumber.getText().toString(), holder.mFirstNames.getText().toString(), strArrSplit[0], strArrSplit[1].replace("", " "), holder.mBalanceDue.getText().toString(), Integer.valueOf(holder.stateRoomPosition), Integer.valueOf(holder.stateRoomItems)));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private RelativeLayout balanceParentLayout;
        private TextView imageIcon;
        private ImageView imageView;
        private TextView mBalanceDue;
        private TextView mConfirmationNumber;
        private TextView mFirstNames;
        private TextView mStateRoomNumber;
        private int stateRoomItems;
        private int stateRoomPosition;
        private RelativeLayout stateroomCardParent;

        public ViewHolder(View itemView) {
            super(itemView);
            this.mStateRoomNumber = (TextView) itemView.findViewById(R.id.state_room_number);
            this.mBalanceDue = (TextView) itemView.findViewById(R.id.balance_due);
            this.mFirstNames = (TextView) itemView.findViewById(R.id.profile_first_names);
            this.mConfirmationNumber = (TextView) itemView.findViewById(R.id.confirmation_number);
            this.imageView = (ImageView) itemView.findViewById(R.id.state_room_image);
            this.imageIcon = (TextView) itemView.findViewById(R.id.state_room_image_icon);
            this.balanceParentLayout = (RelativeLayout) itemView.findViewById(R.id.balance_parent_layout);
            this.stateroomCardParent = (RelativeLayout) itemView.findViewById(R.id.stateroom_parent);
        }
    }
}
