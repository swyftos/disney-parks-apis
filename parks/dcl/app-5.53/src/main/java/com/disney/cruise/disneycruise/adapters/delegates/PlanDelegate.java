package com.disney.cruise.disneycruise.adapters.delegates;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.model.Guest;
import com.disney.cruise.disneycruise.model.Plan;
import com.disney.cruise.disneycruise.views.MyPlansInfoRowView;
import com.disney.wdpro.R$font;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.profile_ui.R$dimen;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.common.model.LabelWithIcon;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonTheme;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import com.go.disney.disneycruise.common.view.ButtonsLayoutView;
import com.go.disney.disneycruise.common.view.LabelWithIconView;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PlanDelegate implements DelegateAdapter<ViewHolder, Plan> {
    private final boolean dashboardPlanAdapter;
    private OnFavoriteCheckedChangeListener onFavoriteCheckedChangeListener;
    private OnLearnMoreButtonClickListener onLearnMoreButtonClickListener;
    private OnViewMenuButtonClickListener onViewMenuButtonClickListener;
    private RemoteConfig remoteConfig;
    private final Type type;

    public interface OnFavoriteCheckedChangeListener {
        void onFavoriteCheckedChange(Plan plan, int itemPosition);
    }

    public interface OnLearnMoreButtonClickListener {
        void onLearnMoreButtonClicked(Plan plan);
    }

    public interface OnViewMenuButtonClickListener {
        void onViewMenuButtonClicked(Plan plan);
    }

    public enum Type {
        MY_PLANS,
        DINING_ROTATION,
        BOOKABLE
    }

    public PlanDelegate(Type type, RemoteConfig remoteConfig) {
        this(type, false, remoteConfig);
    }

    public PlanDelegate(Type type, boolean dashboardPlanAdapter, RemoteConfig remoteConfig) {
        this.type = type;
        this.dashboardPlanAdapter = dashboardPlanAdapter;
        this.remoteConfig = remoteConfig;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R$layout.my_plans_item, parent, false));
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, Plan plan) {
        holder.bind(plan);
    }

    public void setOnFavoriteCheckedChangeListener(OnFavoriteCheckedChangeListener listener) {
        this.onFavoriteCheckedChangeListener = listener;
    }

    public void setOnViewMenuButtonClickListener(OnViewMenuButtonClickListener listener) {
        this.onViewMenuButtonClickListener = listener;
    }

    public void setOnLearnMoreButtonClickListener(OnLearnMoreButtonClickListener listener) {
        this.onLearnMoreButtonClickListener = listener;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final MyPlansInfoRowView arrivalTimeRow;
        private final MyPlansInfoRowView arriveByTimeRow;
        private final MyPlansInfoRowView attireRow;
        private final int blueColor;
        private final ButtonsLayoutView buttonsLayoutView;
        private final View container;
        private final Context context;
        private final MyPlansInfoRowView dateRow;
        private final LabelWithIconView disclaimerContainer;
        private final MyPlansInfoRowView durationRow;
        private final LinearLayout endTimeContainer;
        private final CheckBox favoriteCheckBox;
        private final MyPlansInfoRowView guestsRow;
        private final TextView hour;
        private final TextView hourEnd;
        private final TextView instructions;
        private final MyPlansInfoRowView locationRow;
        private final MyPlansInfoRowView meetingLocationRow;
        private final TextView name;
        private final int redColor;
        private final MyPlansInfoRowView seatingRow;
        private final TextView timePeriod;
        private final TextView timePeriodEnd;
        private final TextView timePeriodStart;
        private final TextView title;
        private final MyPlansInfoRowView venueRow;

        public ViewHolder(View itemView) {
            super(itemView);
            this.container = itemView.findViewById(R$id.main_container);
            this.dateRow = (MyPlansInfoRowView) itemView.findViewById(R$id.date);
            this.arrivalTimeRow = (MyPlansInfoRowView) itemView.findViewById(R$id.arrival_time);
            this.venueRow = (MyPlansInfoRowView) itemView.findViewById(R$id.venue);
            this.locationRow = (MyPlansInfoRowView) itemView.findViewById(R$id.location);
            this.durationRow = (MyPlansInfoRowView) itemView.findViewById(R$id.duration);
            this.meetingLocationRow = (MyPlansInfoRowView) itemView.findViewById(R$id.meeting_location);
            this.arriveByTimeRow = (MyPlansInfoRowView) itemView.findViewById(R$id.arrive_by_time);
            this.attireRow = (MyPlansInfoRowView) itemView.findViewById(R$id.attire);
            this.seatingRow = (MyPlansInfoRowView) itemView.findViewById(R$id.seating);
            this.guestsRow = (MyPlansInfoRowView) itemView.findViewById(R$id.guests);
            this.title = (TextView) itemView.findViewById(R$id.title);
            this.name = (TextView) itemView.findViewById(R$id.name);
            this.hour = (TextView) itemView.findViewById(R$id.hour);
            this.timePeriod = (TextView) itemView.findViewById(R$id.time_period);
            this.instructions = (TextView) itemView.findViewById(R$id.instructions);
            this.timePeriodStart = (TextView) itemView.findViewById(R$id.time_period_start);
            this.hourEnd = (TextView) itemView.findViewById(R$id.hour_end);
            this.timePeriodEnd = (TextView) itemView.findViewById(R$id.time_period_end);
            this.endTimeContainer = (LinearLayout) itemView.findViewById(R$id.end_time_container);
            this.disclaimerContainer = itemView.findViewById(R$id.disclaimer_container);
            CheckBox checkBox = (CheckBox) itemView.findViewById(R$id.favorite_checkbox);
            this.favoriteCheckBox = checkBox;
            checkBox.setTypeface(ResourcesCompat.getFont(itemView.getContext(), R$font.peptasia));
            Context context = itemView.getContext();
            this.context = context;
            this.redColor = ContextCompat.getColor(context, R.color.snowball_red_alert);
            this.blueColor = ContextCompat.getColor(context, R.color.snowball_blue_native);
            ButtonsLayoutView buttonsLayoutViewFindViewById = itemView.findViewById(R$id.buttons_layout);
            this.buttonsLayoutView = buttonsLayoutViewFindViewById;
            buttonsLayoutViewFindViewById.setPadding(itemView.getContext().getResources().getDimensionPixelSize(R$dimen.no_margin), itemView.getContext().getResources().getDimensionPixelSize(R$dimen.no_margin), itemView.getContext().getResources().getDimensionPixelSize(R$dimen.no_margin), itemView.getContext().getResources().getDimensionPixelSize(R$dimen.no_margin));
        }

        /* JADX WARN: Code duplicated, block: B:75:0x0253  */
        public void bind(final Plan plan) {
            ViewHolder viewHolder;
            Plan plan2;
            String displayDuration;
            String strJoin;
            if (plan.isDrill().booleanValue()) {
                this.title.setTextColor(this.redColor);
            } else {
                this.title.setTextColor(this.blueColor);
            }
            boolean zHasMenu = plan.hasMenu();
            boolean zHasCta = plan.hasCta();
            boolean zShowViewDetailsCta = plan.showViewDetailsCta();
            ArrayList arrayList = new ArrayList();
            boolean z = !isSpecialDiningAvailable(plan) && (zHasMenu || (plan.isOnBoardBookableToggleEnabled().booleanValue() && zHasCta));
            if (shouldShowLearnMoreCta(plan)) {
                renderLearnMoreCta(plan, z, arrayList);
            }
            if (z || zShowViewDetailsCta) {
                viewHolder = this;
                plan2 = plan;
                viewHolder.renderMenuAndViewDetailsCta(arrayList, plan2, zHasMenu, zHasCta, zShowViewDetailsCta);
            } else {
                viewHolder = this;
                plan2 = plan;
            }
            if (arrayList.size() > 0) {
                viewHolder.buttonsLayoutView.setVisibility(0);
                viewHolder.buttonsLayoutView.setButtons(arrayList);
            } else {
                viewHolder.buttonsLayoutView.setVisibility(8);
            }
            viewHolder.favoriteCheckBox.setVisibility(plan2.isFavorite() ? 0 : 8);
            viewHolder.changeSwitchStateSilently(plan2);
            viewHolder.name.setText(plan2.getName());
            viewHolder.hour.setText(DateUtils.format12HourTimeNoPeriod(plan2.getStartDate()));
            viewHolder.timePeriod.setText(DateUtils.format12HourTimePeriod(plan2.getStartDate()));
            viewHolder.timePeriodStart.setText(String.format(viewHolder.context.getString(R$string.time_period_string), DateUtils.format12HourTimePeriod(plan2.getStartDate()), viewHolder.context.getString(R.string.hyphen)));
            viewHolder.hourEnd.setText(DateUtils.format12HourTimeNoPeriod(plan2.getEndDateTime()));
            viewHolder.timePeriodEnd.setText(DateUtils.format12HourTimePeriod(plan2.getEndDateTime()));
            if (plan2.getLocation().isEmpty() || plan2.isDrill().booleanValue()) {
                viewHolder.instructions.setVisibility(8);
            } else {
                viewHolder.instructions.setVisibility(0);
                viewHolder.instructions.setText(plan2.getLocation());
            }
            if (plan2.getVoyageDay() != null) {
                viewHolder.dateRow.bind(OnBoardDateUtils.buildDisplayDateLong(plan2.getDate(), plan2.getVoyageDay().getDay()));
            } else {
                viewHolder.dateRow.bind(null);
            }
            viewHolder.arrivalTimeRow.bind(plan2.getArrivalTime());
            if (plan2.getTableNumber() != null) {
                viewHolder.seatingRow.bind(String.format(viewHolder.context.getString(R$string.meal_periods_table), plan2.getTableNumber().toString()));
            } else {
                viewHolder.seatingRow.bind(null);
            }
            if (plan2.isPortAdventure().booleanValue()) {
                displayDuration = viewHolder.context.getString(R$string.my_plans_port_adventure_duration_disclaimer, plan2.getDisplayDuration());
            } else {
                displayDuration = plan2.getDisplayDuration();
            }
            viewHolder.meetingLocationRow.bind(plan2.getMeetingLocation());
            if (plan2.getArriveByTimeAsDate() != null) {
                viewHolder.arriveByTimeRow.bind(DateUtils.format12HourTime(plan2.getArriveByTimeAsDate()).toLowerCase());
            } else {
                viewHolder.arriveByTimeRow.bind(null);
            }
            if (2 == plan2.getType() || "dining-reservation".equalsIgnoreCase(plan2.getCategoryDining())) {
                viewHolder.instructions.setVisibility(8);
                viewHolder.durationRow.bind(null);
                viewHolder.dateRow.bind(null);
                viewHolder.venueRow.bind(plan2.getLocationName());
                viewHolder.locationRow.bind(plan2.getLocationArea());
                if ("dining-reservation".equalsIgnoreCase(plan2.getCategoryDining())) {
                    viewHolder.dateRow.bind(OnBoardDateUtils.buildDisplayDateLong(plan2.getDate(), plan2.getVoyageDay().getDay()));
                }
            } else {
                viewHolder.durationRow.bind(displayDuration);
                viewHolder.venueRow.bind(null);
                viewHolder.locationRow.bind(null);
            }
            if (plan2.isHasAttire()) {
                viewHolder.attireRow.bind(plan2.getAttire());
            } else {
                viewHolder.attireRow.bind(null);
            }
            if (plan2.getGuests() != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<Guest> it = plan2.getGuests().iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next().getName());
                }
                if (arrayList2.isEmpty()) {
                    strJoin = null;
                } else {
                    strJoin = TextUtils.join(", ", arrayList2);
                }
            } else {
                strJoin = null;
            }
            viewHolder.guestsRow.bind(strJoin);
            if ((plan2.getCategoryDining() != null && "dining-rotation".equalsIgnoreCase(plan2.getCategoryDining())) || plan2.isDisneyPortDay() || plan2.isOpenSeatingLunch() || plan2.isOpenSeatingBreakfast()) {
                viewHolder.title.setText(plan2.getMealPeriodType());
                if (plan2.mealPeriodType.equalsIgnoreCase("breakfast") || plan2.mealPeriodType.equalsIgnoreCase("lunch") || plan2.mealPeriodType.equalsIgnoreCase("dinner")) {
                    viewHolder.dateRow.bind(null);
                }
            } else {
                viewHolder.title.setText(plan2.getDisplayCategory());
            }
            if (plan2.isDisneyPortDay()) {
                viewHolder.showDisneyPortContainer(true, plan2);
            } else if (plan2.isOpenSeatingLunch() || plan2.isOpenSeatingBreakfast()) {
                viewHolder.showOpenSeatingContainer(plan2);
            } else {
                viewHolder.showDisneyPortContainer(false, null);
            }
            viewHolder.setContentDescription(plan2, strJoin, displayDuration);
            viewHolder.name.setId(plan2.getNameAccessibilityId() != -1 ? plan2.getNameAccessibilityId() : R$id.name);
            viewHolder.title.setId(plan2.getTitleAccessibilityId() != -1 ? plan2.getTitleAccessibilityId() : R$id.title);
        }

        private void showDisneyPortContainer(boolean shouldShow, Plan plan) {
            if (shouldShow) {
                this.disclaimerContainer.render(new LabelWithIcon(this.context.getResources().getString(R.string.disclaimer_icon), this.context.getResources().getString(R.string.disclaimer_text), Integer.valueOf(R.style.TextAvenir_C_4)));
                this.endTimeContainer.setVisibility(8);
                this.timePeriodStart.setVisibility(8);
                this.timePeriod.setVisibility(0);
                this.instructions.setVisibility(8);
                this.disclaimerContainer.setVisibility(0);
                this.venueRow.bind(null);
                this.dateRow.bind(null);
                this.attireRow.bind(null);
                this.seatingRow.bind(null);
                this.name.setVisibility(0);
                this.name.setText(plan.getName());
                this.locationRow.bind(plan.getLocationName());
                this.durationRow.bind(plan.getDisplayDuration());
                return;
            }
            this.endTimeContainer.setVisibility(8);
            this.timePeriodStart.setVisibility(8);
            this.timePeriod.setVisibility(0);
            this.disclaimerContainer.setVisibility(8);
        }

        private void showOpenSeatingContainer(Plan plan) {
            this.disclaimerContainer.render(new LabelWithIcon(this.context.getResources().getString(R.string.disclaimer_icon), this.context.getResources().getString(R.string.disclaimer_text_open_seating), Integer.valueOf(R.style.TextAvenir_C_4)));
            this.endTimeContainer.setVisibility(0);
            this.timePeriodStart.setVisibility(0);
            this.timePeriod.setVisibility(8);
            this.disclaimerContainer.setVisibility(0);
            this.dateRow.bind(null);
            this.attireRow.bind(null);
            this.seatingRow.bind(null);
            this.name.setVisibility(0);
            this.name.setText(plan.getName());
            this.instructions.setVisibility(0);
            this.instructions.setText(plan.getLocationName());
        }

        private void changeSwitchStateSilently(final Plan plan) {
            this.favoriteCheckBox.setOnCheckedChangeListener(null);
            this.favoriteCheckBox.setChecked(plan.isFavorite());
            this.favoriteCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate.ViewHolder.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    PlanDelegate.this.onFavoriteCheckedChangeListener.onFavoriteCheckedChange(plan, ViewHolder.this.getAdapterPosition());
                }
            });
        }

        private void setContentDescription(Plan plan, String guestNames, String duration) {
            String mealPeriodType = plan.getMealPeriodType();
            String displayCategory = plan.getDisplayCategory();
            String title = plan.getTitle();
            String str = DateUtils.format12HourTime(plan.getStartDate());
            String str2 = DateUtils.format12HourTime(plan.getEndDateTime());
            String shortName = null;
            String strBuildDisplayDateLong = OnBoardDateUtils.buildDisplayDateLong(plan.getDate(), plan.getVoyageDay() != null ? plan.getVoyageDay().getDay() : null);
            if (plan.getVoyageDay() != null && plan.getVoyageDay().getPortObject() != null) {
                shortName = plan.getVoyageDay().getPortObject().getShortName();
            }
            String str3 = shortName;
            String locationName = plan.getLocationName();
            String locationArea = plan.getLocationArea();
            Boolean boolValueOf = Boolean.valueOf(plan.isHasAttire());
            String attire = plan.getAttire();
            String string = this.context.getString(R$string.my_plans_table, plan.getTableNumber());
            int dayActivityPosition = plan.getDayActivityPosition();
            int dayActivityCount = plan.getDayActivityCount();
            if (plan.isDrill().booleanValue()) {
                setSafetyDrillContentDescription(displayCategory, title, strBuildDisplayDateLong, str, locationName, duration, dayActivityPosition, dayActivityCount);
                return;
            }
            if (plan.isFavorite()) {
                setNonBookableContentDescription(displayCategory, title, strBuildDisplayDateLong, str, locationName, locationArea, duration, dayActivityPosition, dayActivityCount);
                return;
            }
            if (plan.isDisneyPortDay()) {
                setDisneyPortContentDescription(mealPeriodType, strBuildDisplayDateLong, str, str2, str3, locationName, this.context.getString(R.string.disclaimer_text), dayActivityPosition, dayActivityCount);
                return;
            }
            if (plan.isMainDining()) {
                setDashboardDiningRotationContentDescription(mealPeriodType, strBuildDisplayDateLong, str, title, locationArea, boolValueOf, attire, string, dayActivityPosition, dayActivityCount);
                return;
            }
            if (plan.hasMenu()) {
                setDiningReservationContentDescription(displayCategory, strBuildDisplayDateLong, str, title, locationName, locationArea, guestNames, duration, dayActivityPosition, dayActivityCount);
            } else if ("Nursery".equals(plan.getCategory())) {
                setNurseryContentDescription(displayCategory, title, strBuildDisplayDateLong, str, locationName, locationArea, guestNames, duration, dayActivityPosition, dayActivityCount);
            } else {
                setReservationContentDescription(displayCategory, title, strBuildDisplayDateLong, str, locationName, locationArea, guestNames, duration, dayActivityPosition, dayActivityCount);
            }
        }

        private void setSafetyDrillContentDescription(String categoryName, String activityTitle, String voyageDay, String startTime, String locationArea, String duration, int dayPosition, int dayActivityCount) {
            this.container.setContentDescription(this.context.getString(R$string.my_plans_accessibility_safety_drill, categoryName, activityTitle, voyageDay, startTime, locationArea, duration, Integer.valueOf(dayPosition), Integer.valueOf(dayActivityCount)));
        }

        private void setNonBookableContentDescription(String categoryName, String activityTitle, String voyageDay, String startTime, String locationName, String locationArea, String duration, int dayPosition, int dayActivityCount) {
            this.container.setContentDescription(this.context.getString(R$string.my_plans_accessibility_non_bookable, categoryName, activityTitle, voyageDay, startTime, locationName, locationArea, duration, Integer.valueOf(dayPosition), Integer.valueOf(dayActivityCount)));
        }

        private void setDiningReservationContentDescription(String categoryName, String voyageDay, String startTime, String activityTitle, String locationName, String locationArea, String guestNames, String duration, int dayPosition, int dayActivityCount) {
            this.container.setContentDescription(this.context.getString(R$string.my_plans_accessibility_reservation, categoryName, voyageDay, startTime, activityTitle, locationName, locationArea, guestNames, duration, Integer.valueOf(dayPosition), Integer.valueOf(dayActivityCount)));
        }

        private void setNurseryContentDescription(String categoryName, String activityTitle, String voyageDay, String startTime, String locationName, String locationArea, String guestNames, String duration, int dayPosition, int dayActivityCount) {
            this.container.setContentDescription(this.context.getString(R$string.my_plans_accessibility_nursery, categoryName, activityTitle, voyageDay, startTime, locationName, locationArea, guestNames, duration, Integer.valueOf(dayPosition), Integer.valueOf(dayActivityCount)));
        }

        private void setReservationContentDescription(String categoryName, String activityTitle, String voyageDay, String startTime, String locationName, String locationArea, String guestNames, String duration, int dayPosition, int dayActivityCount) {
            this.container.setContentDescription(this.context.getString(R$string.my_plans_accessibility_reservation, categoryName, activityTitle, voyageDay, startTime, locationName, locationArea, guestNames, duration, Integer.valueOf(dayPosition), Integer.valueOf(dayActivityCount)));
        }

        private void setDashboardDiningRotationContentDescription(String mealPeriodType, String voyageDay, String startTime, String activityTitle, String locationArea, Boolean hasAttire, String attire, String table, int dayPosition, int dayActivityCount) {
            String string;
            if (PlanDelegate.this.type.equals(Type.DINING_ROTATION)) {
                if (mealPeriodType.equalsIgnoreCase("dinner") && hasAttire.booleanValue()) {
                    string = this.context.getString(R$string.dashboard_my_plans_accessibility_dining_rotation_without_title_dinner, mealPeriodType, voyageDay, startTime, activityTitle, locationArea, attire, table, Integer.valueOf(dayPosition), Integer.valueOf(dayActivityCount));
                } else {
                    string = this.context.getString(R$string.dashboard_my_plans_accessibility_dining_rotation_without_title, mealPeriodType, voyageDay, startTime, activityTitle, locationArea, table, Integer.valueOf(dayPosition), Integer.valueOf(dayActivityCount));
                }
            } else if (hasAttire.booleanValue()) {
                string = this.context.getString(R$string.dashboard_my_plans_accessibility_dining_rotation, mealPeriodType, voyageDay, startTime, activityTitle, locationArea, attire, table, Integer.valueOf(dayPosition), Integer.valueOf(dayActivityCount));
            } else {
                string = this.context.getString(R$string.dashboard_my_plans_accessibility_dining_rotation_without_attire, mealPeriodType, voyageDay, startTime, activityTitle, locationArea, table, Integer.valueOf(dayPosition), Integer.valueOf(dayActivityCount));
            }
            this.container.setContentDescription(string);
        }

        private void setDisneyPortContentDescription(String mealPeriodType, String voyageDay, String startTime, String endTime, String portName, String locationName, String disclaimer, int dayPosition, int dayActivityCount) {
            this.container.setContentDescription(this.context.getString(R$string.dashboard_my_plans_accessibility_port, mealPeriodType, voyageDay, startTime, endTime, portName, locationName, disclaimer, Integer.valueOf(dayPosition), Integer.valueOf(dayActivityCount)));
        }

        private void renderMenuAndViewDetailsCta(List<RoundedButtonViewState> cardButtons, Plan plan, boolean hasMenu, boolean hasCta, boolean shouldShowViewDetailsCta) {
            this.context.getString(R$string.view_menus);
            String locationName = plan.getLocationName();
            if (hasMenu) {
                addMenuCta(cardButtons, plan, this.context.getString(R$string.view_menus), this.context.getString(R$string.accessibility_itinerary_item_view_menu_button, plan.mealPeriodType, locationName));
            } else if (hasCta || shouldShowViewDetailsCta) {
                addViewDetailsCta(cardButtons, plan, this.context.getString(com.go.disney.disneycruise.athome.R.string.view_details));
            }
        }

        private void renderLearnMoreCta(final Plan plan, boolean shouldShowMenuButton, List<RoundedButtonViewState> cardButtons) {
            if (shouldShowMenuButton) {
                cardButtons.add(new RoundedButtonModel(this.context.getString(com.go.disney.disneycruise.athome.R.string.learn_more), RoundedButtonTheme.PRIMARY, Integer.valueOf(R.style.Polaris_TextAvenir_B_3_P), true, new Function1() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate$ViewHolder$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return this.f$0.lambda$renderLearnMoreCta$0(plan, (RoundedButtonViewState) obj);
                    }
                }, "", Integer.valueOf(R$dimen.no_margin), Integer.valueOf(R.dimen.rounded_buttons_middle_margin)));
            } else {
                cardButtons.add(new RoundedButtonModel(this.context.getString(com.disney.wdpro.profile_ui.R$string.learn_more), RoundedButtonTheme.PRIMARY, Integer.valueOf(R.style.Polaris_TextAvenir_B_3_P), true, new Function1() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate$ViewHolder$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return this.f$0.lambda$renderLearnMoreCta$1(plan, (RoundedButtonViewState) obj);
                    }
                }, "", Integer.valueOf(R$dimen.no_margin), Integer.valueOf(R$dimen.no_margin)));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$renderLearnMoreCta$0(Plan plan, RoundedButtonViewState roundedButtonViewState) {
            return learnMoreOnClick(plan);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$renderLearnMoreCta$1(Plan plan, RoundedButtonViewState roundedButtonViewState) {
            return learnMoreOnClick(plan);
        }

        private void addMenuCta(List<RoundedButtonViewState> cardButtons, final Plan plan, String viewMenu, String contentDescription) {
            if (shouldShowLearnMoreCta(plan)) {
                cardButtons.add(new RoundedButtonModel(viewMenu, RoundedButtonTheme.SECONDARY, Integer.valueOf(R.style.Polaris_TextAvenir_B_3_W), true, new Function1() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate$ViewHolder$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return this.f$0.lambda$addMenuCta$2(plan, (RoundedButtonViewState) obj);
                    }
                }, contentDescription, Integer.valueOf(R.dimen.rounded_buttons_middle_margin), Integer.valueOf(R$dimen.no_margin)));
            } else {
                cardButtons.add(new RoundedButtonModel(viewMenu, RoundedButtonTheme.SECONDARY, Integer.valueOf(R.style.Polaris_TextAvenir_B_3_W), true, new Function1() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate$ViewHolder$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return this.f$0.lambda$addMenuCta$3(plan, (RoundedButtonViewState) obj);
                    }
                }, contentDescription, Integer.valueOf(R$dimen.no_margin), Integer.valueOf(R$dimen.no_margin)));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$addMenuCta$2(Plan plan, RoundedButtonViewState roundedButtonViewState) {
            return viewMenuOnClick(plan);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$addMenuCta$3(Plan plan, RoundedButtonViewState roundedButtonViewState) {
            return viewMenuOnClick(plan);
        }

        private void addViewDetailsCta(List<RoundedButtonViewState> cardButtons, final Plan plan, String viewMenu) {
            cardButtons.add(new RoundedButtonModel(viewMenu, RoundedButtonTheme.PRIMARY, Integer.valueOf(R.style.Polaris_TextAvenir_B_3_P), true, new Function1() { // from class: com.disney.cruise.disneycruise.adapters.delegates.PlanDelegate$ViewHolder$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return this.f$0.lambda$addViewDetailsCta$4(plan, (RoundedButtonViewState) obj);
                }
            }, "", Integer.valueOf(R$dimen.no_margin), Integer.valueOf(R$dimen.no_margin)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$addViewDetailsCta$4(Plan plan, RoundedButtonViewState roundedButtonViewState) {
            return viewMenuOnClick(plan);
        }

        private boolean shouldShowLearnMoreCta(Plan plan) {
            return "dining-rotation".equalsIgnoreCase(plan.getCategoryDining());
        }

        private boolean isSpecialDiningAvailable(Plan plan) {
            return plan.isOpenSeatingLunch() || plan.isOpenSeatingBreakfast() || plan.isDisneyPortDay();
        }

        private Unit viewMenuOnClick(Plan plan) {
            if (PlanDelegate.this.onViewMenuButtonClickListener != null) {
                PlanDelegate.this.onViewMenuButtonClickListener.onViewMenuButtonClicked(plan);
            }
            return Unit.INSTANCE;
        }

        private Unit learnMoreOnClick(Plan plan) {
            if (PlanDelegate.this.onLearnMoreButtonClickListener != null) {
                PlanDelegate.this.onLearnMoreButtonClickListener.onLearnMoreButtonClicked(plan);
            }
            return Unit.INSTANCE;
        }
    }
}
