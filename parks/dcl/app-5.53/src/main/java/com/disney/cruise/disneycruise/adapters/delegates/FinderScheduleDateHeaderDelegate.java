package com.disney.cruise.disneycruise.adapters.delegates;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.utils.Utils;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderScheduleDateHeaderDelegate implements Delegate<ViewHolder, ScheduleElement> {
    private boolean isGuestDeactivated;
    private FinderScheduleDelegate.OnInteractionListener onInteractionListener;

    public FinderScheduleDateHeaderDelegate(boolean isGuestDeactivated, FinderScheduleDelegate.OnInteractionListener listener) {
        this.onInteractionListener = listener;
        this.isGuestDeactivated = isGuestDeactivated;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, ScheduleElement scheduleElement) {
        holder.bind(scheduleElement);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView areaTextView;
        private TextView durationTextView;
        private CheckBox favoriteCheckBox;
        private TextView timePeriodTextView;
        private TextView timeTextView;
        private TextView titleTextView;
        private TextView venueTextView;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.finder_schedule_element, viewGroup, false));
            this.timeTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.time);
            this.timePeriodTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.time_period);
            this.titleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.title);
            this.venueTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.venue_name);
            this.areaTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.area);
            this.durationTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.duration);
            CheckBox checkBox = (CheckBox) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.favorite_checkbox);
            this.favoriteCheckBox = checkBox;
            checkBox.setTypeface(ResourcesCompat.getFont(((RecyclerView.ViewHolder) this).itemView.getContext(), R.font.peptasia));
        }

        public void bind(final ScheduleElement scheduleElement) {
            String displayDuration;
            Date startDate = scheduleElement.getStartDate();
            String str = DateUtils.format12HourTimeNoPeriod(startDate);
            String str2 = DateUtils.format12HourTimePeriod(startDate);
            String title = scheduleElement.getTitle();
            this.timeTextView.setText(str);
            this.timePeriodTextView.setText(str2);
            this.titleTextView.setText(title);
            this.favoriteCheckBox.setVisibility(scheduleElement.isMandatoryDrill() ? 8 : 0);
            if (!TextUtils.isEmpty(scheduleElement.getVenueName())) {
                this.venueTextView.setText(scheduleElement.getVenueName());
                this.venueTextView.setVisibility(0);
            } else {
                this.venueTextView.setText("");
                this.venueTextView.setVisibility(8);
            }
            if (!TextUtils.isEmpty(scheduleElement.getArea())) {
                this.areaTextView.setText(scheduleElement.getArea());
                this.areaTextView.setVisibility(0);
            } else {
                this.areaTextView.setText("");
                this.areaTextView.setVisibility(8);
            }
            if (!TextUtils.isEmpty(scheduleElement.getAgeGroup()) && !TextUtils.isEmpty(scheduleElement.getDisplayDuration())) {
                displayDuration = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.finder_details_duration_age_group_format, scheduleElement.getDisplayDuration(), scheduleElement.getAgeGroup());
            } else {
                displayDuration = !TextUtils.isEmpty(scheduleElement.getDisplayDuration()) ? scheduleElement.getDisplayDuration() : scheduleElement.getAgeGroup();
            }
            String str3 = displayDuration;
            this.durationTextView.setText(str3);
            this.favoriteCheckBox.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.accessibility_finder_favorite));
            this.favoriteCheckBox.setChecked(scheduleElement.isFavorite() && !FinderScheduleDateHeaderDelegate.this.isGuestDeactivated);
            this.favoriteCheckBox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.FinderScheduleDateHeaderDelegate.ViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (FinderScheduleDateHeaderDelegate.this.onInteractionListener != null) {
                        FinderScheduleDateHeaderDelegate.this.onInteractionListener.onFavoriteCheckedChange(ViewHolder.this.favoriteCheckBox, scheduleElement);
                    }
                }
            });
            if (scheduleElement.isPastActivity()) {
                setAlphaInViews(Utils.UNAVAILABLE_ALPHA_COLOR);
                this.favoriteCheckBox.setEnabled(false);
                ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(null);
            } else {
                setAlphaInViews(Utils.AVAILABLE_ALPHA_COLOR);
                this.favoriteCheckBox.setEnabled(true);
                if (FinderScheduleDateHeaderDelegate.this.onInteractionListener != null) {
                    ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.FinderScheduleDateHeaderDelegate.ViewHolder.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            FinderScheduleDateHeaderDelegate.this.onInteractionListener.onScheduleElementClicked(scheduleElement);
                        }
                    });
                }
            }
            Date currentDate = OnBoardDateUtils.getCurrentDate();
            Iterator<Date> it = scheduleElement.getEndTimeElementList().iterator();
            while (it.hasNext()) {
                if (!it.next().before(currentDate)) {
                    setHeaderAlpha(Utils.AVAILABLE_ALPHA_COLOR);
                    setAccessibilityContent(str, str2, title, this.venueTextView.getText().toString(), this.areaTextView.getText().toString(), str3, scheduleElement.getElementPosition(), scheduleElement.getSectionElementsCount(), scheduleElement.isPastActivity());
                    setFavoriteAccessibilityContent(this.favoriteCheckBox);
                }
            }
            setHeaderAlpha(Utils.UNAVAILABLE_ALPHA_COLOR);
            setAccessibilityContent(str, str2, title, this.venueTextView.getText().toString(), this.areaTextView.getText().toString(), str3, scheduleElement.getElementPosition(), scheduleElement.getSectionElementsCount(), scheduleElement.isPastActivity());
            setFavoriteAccessibilityContent(this.favoriteCheckBox);
        }

        private void setAlphaInViews(float alpha) {
            this.titleTextView.setAlpha(alpha);
            this.venueTextView.setAlpha(alpha);
            this.areaTextView.setAlpha(alpha);
            this.durationTextView.setAlpha(alpha);
            this.favoriteCheckBox.setAlpha(alpha);
        }

        private void setHeaderAlpha(float alpha) {
            this.timeTextView.setAlpha(alpha);
            this.timePeriodTextView.setAlpha(alpha);
        }

        private void setAccessibilityContent(final String startTime, final String startTimePeriod, final String title, final String venueName, final String area, final String duration, final int position, final int totalItems, final boolean isPastActivity) {
            int i;
            if (isPastActivity) {
                i = R$string.accessibility_finder_list_description_past_activity;
            } else {
                i = R$string.accessibility_finder_list_description;
            }
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getResources().getString(i, startTime, startTimePeriod, title, venueName, area, duration, Integer.valueOf(position), Integer.valueOf(totalItems), !isPastActivity ? ((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.accessibility_button) : ""));
        }

        private void setFavoriteAccessibilityContent(final CheckBox favoriteCheckBox) {
            favoriteCheckBox.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.accessibility_finder_favorite));
        }
    }

    public void setGuestStateToDeactivated() {
        this.isGuestDeactivated = true;
    }
}
