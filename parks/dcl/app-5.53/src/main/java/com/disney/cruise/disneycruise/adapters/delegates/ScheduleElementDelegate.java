package com.disney.cruise.disneycruise.adapters.delegates;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ScheduleElementDelegate implements Delegate<ViewHolder, ScheduleElement> {
    private static float AVAILABLE_ALPHA_COLOR = 1.0f;
    private static float UNAVAILABLE_ALPHA_COLOR = 0.4f;
    private boolean isGuestDeactivated;
    private OnClickListener listener;
    private OnFavoriteCheckedChangeListener onFavoriteCheckedChangeListener;

    public interface OnClickListener {
        void onClick(ScheduleElement scheduleElement);
    }

    public interface OnFavoriteCheckedChangeListener {
        void onFavoriteCheckedChange(CompoundButton checkBox, ScheduleElement scheduleElement);
    }

    public ScheduleElementDelegate(boolean isGuestDeactivated) {
        this.isGuestDeactivated = isGuestDeactivated;
    }

    public void setOnFavoriteCheckedChangeListener(OnFavoriteCheckedChangeListener listener) {
        this.onFavoriteCheckedChangeListener = listener;
    }

    public void setOnClickListener(OnClickListener listener) {
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    public void onBindViewHolder(ViewHolder viewHolder, ScheduleElement scheduleElement) {
        viewHolder.bind(scheduleElement);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView areaTextView;
        private TextView durationTextView;
        private CheckBox favoriteCheckBox;
        private TextView timePeriodTextView;
        private TextView timeTextView;
        private TextView titleTextView;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.schedule_info_element, viewGroup, false));
            this.timeTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.time);
            this.timePeriodTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.time_period);
            this.titleTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.title);
            this.areaTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.area);
            this.durationTextView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.duration);
            CheckBox checkBox = (CheckBox) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.favorite_checkbox);
            this.favoriteCheckBox = checkBox;
            checkBox.setTypeface(ResourcesCompat.getFont(((RecyclerView.ViewHolder) this).itemView.getContext(), R.font.peptasia));
        }

        public void bind(final ScheduleElement scheduleElement) {
            String area;
            String displayDuration;
            Date startDate = scheduleElement.getStartDate();
            String str = DateUtils.format12HourTimeNoPeriod(startDate);
            String str2 = DateUtils.format12HourTimePeriod(startDate);
            String title = scheduleElement.getTitle();
            this.timeTextView.setText(str);
            this.timePeriodTextView.setText(str2);
            this.titleTextView.setText(title);
            if (!TextUtils.isEmpty(scheduleElement.getArea())) {
                area = scheduleElement.getArea();
                this.areaTextView.setText(area);
                this.areaTextView.setVisibility(0);
            } else {
                this.areaTextView.setVisibility(8);
                area = "";
            }
            if (!TextUtils.isEmpty(scheduleElement.getAgeGroup()) && !TextUtils.isEmpty(scheduleElement.getDisplayDuration())) {
                displayDuration = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.finder_details_duration_age_group_format, scheduleElement.getDisplayDuration(), scheduleElement.getAgeGroup());
                this.durationTextView.setText(displayDuration);
            } else {
                displayDuration = !TextUtils.isEmpty(scheduleElement.getDisplayDuration()) ? scheduleElement.getDisplayDuration() : scheduleElement.getAgeGroup();
                this.durationTextView.setText(displayDuration);
            }
            changeSwitchStateSilently(scheduleElement);
            this.favoriteCheckBox.setVisibility(scheduleElement.isMandatoryDrill() ? 8 : 0);
            if (scheduleElement.isPastActivity()) {
                setAlphaInViews(ScheduleElementDelegate.UNAVAILABLE_ALPHA_COLOR);
                this.favoriteCheckBox.setEnabled(false);
                CheckBox checkBox = this.favoriteCheckBox;
                checkBox.setImportantForAccessibility(checkBox.isChecked() ? 1 : 2);
                this.favoriteCheckBox.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.favorite_icon_accessibility_past_activity_selected));
                setPastActivityContentDescription(str, str2, title, area, displayDuration, scheduleElement.getElementPosition(), scheduleElement.getSectionElementsCount());
                ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(null);
                return;
            }
            setAlphaInViews(ScheduleElementDelegate.AVAILABLE_ALPHA_COLOR);
            this.favoriteCheckBox.setEnabled(true);
            this.favoriteCheckBox.setImportantForAccessibility(1);
            this.favoriteCheckBox.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.favorite_icon_accessibility_activity_selected));
            setActivityContentDescription(str, str2, title, area, displayDuration, scheduleElement.getElementPosition(), scheduleElement.getSectionElementsCount());
            if (ScheduleElementDelegate.this.listener != null) {
                ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.ScheduleElementDelegate.ViewHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        ScheduleElementDelegate.this.listener.onClick(scheduleElement);
                    }
                });
            }
        }

        private void changeSwitchStateSilently(final ScheduleElement scheduleElement) {
            this.favoriteCheckBox.setOnCheckedChangeListener(null);
            this.favoriteCheckBox.setChecked(scheduleElement.isFavorite() && !ScheduleElementDelegate.this.isGuestDeactivated);
            this.favoriteCheckBox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.ScheduleElementDelegate.ViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ScheduleElementDelegate.this.onFavoriteCheckedChangeListener != null) {
                        ScheduleElementDelegate.this.onFavoriteCheckedChangeListener.onFavoriteCheckedChange(ViewHolder.this.favoriteCheckBox, scheduleElement);
                    }
                }
            });
        }

        private void setAlphaInViews(float alpha) {
            this.timeTextView.setAlpha(alpha);
            this.timePeriodTextView.setAlpha(alpha);
            this.titleTextView.setAlpha(alpha);
            this.areaTextView.setAlpha(alpha);
            this.durationTextView.setAlpha(alpha);
            this.favoriteCheckBox.setAlpha(alpha);
        }

        private void setPastActivityContentDescription(String startTime, String startTimePeriod, String title, String area, String duration, int elementPosition, int elementsCount) {
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.finder_details_accessibility_past_activity, startTime, startTimePeriod, title, area, duration, Integer.valueOf(elementPosition), Integer.valueOf(elementsCount)));
        }

        private void setActivityContentDescription(String startTime, String startTimePeriod, String title, String area, String duration, int elementPosition, int elementsCount) {
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getString(R$string.finder_details_accessibility_activity, startTime, startTimePeriod, title, area, duration, Integer.valueOf(elementPosition), Integer.valueOf(elementsCount)));
        }
    }

    public void setGuestToDeactivated() {
        this.isGuestDeactivated = true;
    }
}
