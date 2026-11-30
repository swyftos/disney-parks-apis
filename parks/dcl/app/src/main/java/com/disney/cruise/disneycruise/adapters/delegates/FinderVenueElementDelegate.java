package com.disney.cruise.disneycruise.adapters.delegates;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$drawable;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$integer;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.model.FinderVenueInfo;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.utils.Utils;
import com.disney.wdpro.support.widget.CircleImageView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.squareup.picasso.Picasso;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FinderVenueElementDelegate implements Delegate<ViewHolder, FinderVenueInfo> {
    private OnFinderVenueClickListener onFinderVenueClickListener;

    public interface OnFinderVenueClickListener {
        void onFinderVenueClicked(FinderVenueInfo finderVenueInfo);
    }

    public FinderVenueElementDelegate(OnFinderVenueClickListener onFinderVenueClickListener) {
        this.onFinderVenueClickListener = onFinderVenueClickListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, FinderVenueInfo finderVenueInfo) {
        viewHolder.bind(finderVenueInfo);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView areaTextView;
        private CircleImageView circleImageView;
        private TextView displayHoursTextView;
        private TextView titleTextView;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.finder_venue_element, viewGroup, false));
            this.titleTextView = (TextView) this.itemView.findViewById(R$id.title);
            this.circleImageView = (CircleImageView) this.itemView.findViewById(R$id.venue_image);
            this.areaTextView = (TextView) this.itemView.findViewById(R$id.area);
            this.displayHoursTextView = (TextView) this.itemView.findViewById(R$id.display_hours);
        }

        public void bind(final FinderVenueInfo finderVenueInfo) {
            List<ScheduleTime> scheduleTimeList = finderVenueInfo.getScheduleTimeList();
            this.titleTextView.setText(finderVenueInfo.getName());
            updateAreaVisibility(finderVenueInfo);
            this.displayHoursTextView.setText(finderVenueInfo.getShowtimesText());
            this.displayHoursTextView.setContentDescription(finderVenueInfo.getShowtimesText().replace("-", "to"));
            if (finderVenueInfo.isTheatre() || scheduleTimeList.size() > this.itemView.getResources().getInteger(R$integer.operating_hours_max_number_of_lines)) {
                this.displayHoursTextView.setEllipsize(TextUtils.TruncateAt.END);
            } else {
                this.displayHoursTextView.setEllipsize(null);
            }
            if (finderVenueInfo.isPastVenueDate()) {
                setAlphaInViews(Utils.UNAVAILABLE_ALPHA_COLOR);
                this.itemView.setOnClickListener(null);
            } else {
                setAlphaInViews(Utils.AVAILABLE_ALPHA_COLOR);
                if (FinderVenueElementDelegate.this.onFinderVenueClickListener != null) {
                    this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.FinderVenueElementDelegate$ViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.lambda$bind$0(finderVenueInfo, view);
                        }
                    });
                }
            }
            Picasso.get().load(finderVenueInfo.getThumbnailUrl()).placeholder(R$drawable.venue_placeholder).into(this.circleImageView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(FinderVenueInfo finderVenueInfo, View view) {
            FinderVenueElementDelegate.this.onFinderVenueClickListener.onFinderVenueClicked(finderVenueInfo);
        }

        private void updateAreaVisibility(final FinderVenueInfo finderVenueInfo) {
            if (!TextUtils.isEmpty(finderVenueInfo.getArea())) {
                this.areaTextView.setVisibility(0);
                this.areaTextView.setText(finderVenueInfo.getArea());
            } else {
                this.areaTextView.setVisibility(8);
            }
        }

        private void setAlphaInViews(float alpha) {
            this.titleTextView.setAlpha(alpha);
            this.areaTextView.setAlpha(alpha);
            this.displayHoursTextView.setAlpha(alpha);
            this.circleImageView.setAlpha(alpha);
        }
    }
}
