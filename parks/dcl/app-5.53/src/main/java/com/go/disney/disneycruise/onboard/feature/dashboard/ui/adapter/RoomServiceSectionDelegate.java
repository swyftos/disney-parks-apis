package com.go.disney.disneycruise.onboard.feature.dashboard.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.eservices.ui.view.RoomServiceCardView;
import com.go.disney.disneycruise.onboard.eservices.ui.vo.RoomServiceCardItem;
import com.go.disney.disneycruise.onboard.feature.R;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceSectionDelegate implements DelegateAdapter<ViewHolder, RoomServiceCardItem> {
    private ViewHolder holder;
    private RoomServiceCardView.OnInteractionListener listener;
    private boolean wasLottieAnimated;

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public RoomServiceSectionDelegate(RoomServiceCardView.OnInteractionListener listener) {
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, RoomServiceCardItem item) {
        holder.bind(item);
        this.holder = holder;
        this.wasLottieAnimated = false;
    }

    public void startCoveCafeCardAnimation() {
        this.holder.startCoveCafeCardAnimation();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final RoomServiceCardView roomServiceCardView;
        private final TextView sectionTitleTextView;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R.layout.view_dashboard_room_service_section, parent, false));
            this.sectionTitleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.sectionTitleTextView);
            RoomServiceCardView roomServiceCardView = (RoomServiceCardView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.roomServiceCardView);
            this.roomServiceCardView = roomServiceCardView;
            roomServiceCardView.setOnInteractionListener(RoomServiceSectionDelegate.this.listener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(RoomServiceCardItem roomServiceCardItem) {
            this.sectionTitleTextView.setText(roomServiceCardItem.getTitle());
            this.roomServiceCardView.setRoomServiceCardItem(roomServiceCardItem);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startCoveCafeCardAnimation() {
            if (RoomServiceSectionDelegate.this.wasLottieAnimated) {
                return;
            }
            this.roomServiceCardView.startCoveCafeCardAnimation();
            RoomServiceSectionDelegate.this.wasLottieAnimated = true;
        }
    }
}
