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
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.MediaUtils;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.text.ParseException;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DashboardStateroomDelegate implements Delegate<ViewHolder, Item> {

    @Inject
    AtHomeAnalytics atHomeAnalytics;
    private Context context;
    private DashboardStateRoomListener dashboardStateRoomListener;
    private List<ResProfile> profiles;

    public interface DashboardStateRoomListener {
        void onDashboardStateRoomClicked(List<ResProfile> profiles, Item item);
    }

    public DashboardStateroomDelegate(List<ResProfile> profiles, DashboardStateRoomListener dashboardStateRoomListener) {
        this.profiles = profiles;
        this.dashboardStateRoomListener = dashboardStateRoomListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dashboard_stateroom_item, parent, false);
        ((AtHomeComponentProvider) parent.getContext().getApplicationContext()).getAtHomeComponent().provideAtHomeAnalytics();
        this.context = viewInflate.getContext();
        return new ViewHolder(viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(final ViewHolder holder, final Item selectedItem) {
        holder.shipName.setText(selectedItem.getSailingAsset().getResShip().getName().toUpperCase());
        holder.voyageName.setText(selectedItem.getSailingAsset().getProduct().getName());
        try {
            holder.startDate.setText(AtHomeDateUtils.getVoyageDisplayDate(selectedItem.getStartDate()));
            holder.endDate.setText(AtHomeDateUtils.getVoyageDisplayDate(selectedItem.getEndDate()));
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
        }
        holder.stateroomNumber.setText(this.context.getString(R.string.stateroom_text, selectedItem.getItemStateroom().getNumber()));
        List<ResProfile> list = this.profiles;
        if (list != null && list.size() > 0) {
            holder.firstName.setText(ReservationUtils.getStateroomGuestName(this.profiles, selectedItem.getGuests()));
        }
        holder.confirmationNumber.setText(this.context.getString(R.string.stateroom_confirmation_no, selectedItem.getConfirmationNumber()));
        String url = TextUtils.isEmpty(selectedItem.getItemStateroom().getMedias().getStandardFinderThumb().getUrl()) ? null : selectedItem.getItemStateroom().getMedias().getStandardFinderThumb().getUrl();
        if (url != null) {
            Picasso.get().load(MediaUtils.INSTANCE.getResizedImageUrl(url, selectedItem.getItemStateroom().getMedia())).fit().into(holder.imageView, new Callback() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.DashboardStateroomDelegate.1
                @Override // com.squareup.picasso.Callback
                public void onSuccess() {
                    holder.imageIcon.setVisibility(8);
                }

                @Override // com.squareup.picasso.Callback
                public void onError(Exception e2) {
                    holder.imageView.setBackground(ContextCompat.getDrawable(DashboardStateroomDelegate.this.context, R.drawable.circle_athome));
                    holder.imageIcon.setVisibility(0);
                }
            });
        } else {
            holder.imageIcon.setVisibility(0);
        }
        holder.viewContainer.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.DashboardStateroomDelegate$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onBindViewHolder$0(selectedItem, view);
            }
        });
        holder.startDate.setContentDescription(((Object) holder.startDate.getText()) + " To ");
        holder.viewContainer.setContentDescription(holder.stateroomNumber.getText().toString() + ", " + ((Object) holder.firstName.getText()) + ", " + ((Object) holder.confirmationNumber.getText()) + "View Details, Button , ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(Item item, View view) {
        DashboardStateRoomListener dashboardStateRoomListener = this.dashboardStateRoomListener;
        if (dashboardStateRoomListener != null) {
            dashboardStateRoomListener.onDashboardStateRoomClicked(this.profiles, item);
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private TextView confirmationNumber;
        private TextView endDate;
        private TextView firstName;
        private TextView imageIcon;
        private ImageView imageView;
        private TextView shipName;
        private TextView startDate;
        private TextView stateroomNumber;
        private RelativeLayout viewContainer;
        private TextView voyageName;

        public ViewHolder(View itemView) {
            super(itemView);
            this.shipName = (TextView) itemView.findViewById(R.id.dashboard_ship_name);
            this.voyageName = (TextView) itemView.findViewById(R.id.dashboard_voyage_name);
            this.startDate = (TextView) itemView.findViewById(R.id.dashboard_start_date);
            this.endDate = (TextView) itemView.findViewById(R.id.dashboard_end_date);
            this.stateroomNumber = (TextView) itemView.findViewById(R.id.state_room_number);
            this.firstName = (TextView) itemView.findViewById(R.id.profile_first_names);
            this.confirmationNumber = (TextView) itemView.findViewById(R.id.confirmation_number);
            this.viewContainer = (RelativeLayout) itemView.findViewById(R.id.stateroom_detail_container);
            this.imageIcon = (TextView) itemView.findViewById(R.id.state_room_image_icon);
            this.imageView = (ImageView) itemView.findViewById(R.id.state_room_image);
        }
    }
}
