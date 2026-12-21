package com.disney.cruise.disneycruise.adapters;

import android.content.Context;
import android.text.TextUtils;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.adapters.delegates.BookableCtaDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.ConnectAtSeaDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.DateElementDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.JoinPlanningDeskLineDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.LoadingShipAnimationDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.MealsDisplayMenuCtaDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.PositionInLinePlanningDeskDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.VenueOperatingHoursDelegate;
import com.disney.cruise.disneycruise.model.BookableCta;
import com.disney.cruise.disneycruise.model.FinderDetailsInfo;
import com.disney.cruise.disneycruise.model.FutureCruiseState;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleSectionDelegate;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewDA;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewRM;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.ResourceUtils;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.DividerDelegate;
import com.go.disney.disneycruise.widget.adapter.EmptySpaceDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderDetailsOverviewAdapter extends MultiViewTypeAdapter implements MealsDisplayMenuCtaDelegate.DiningCtaListener, JoinPlanningDeskLineDelegate.OnLineMeUpListener, PositionInLinePlanningDeskDelegate.PositionInLineClickListener, ConnectAtSeaDelegate.OnInteractionListener, BookableCtaDelegate.BookableCTAListener {
    private Context context;
    private FutureCruiseState futureCruiseSectionState;
    private boolean isRoomService;
    private OnInteractionListener listener;
    private String source;
    private VacationPlanningDesk vacationPlanningDesk;

    public interface OnInteractionListener {
        void navigateToLearnMore();

        void onBookableCtaClicked(BookableCta bookableCTA);

        void onConnectAtSeaLearnMoreClicked();

        void onDiningClicked(boolean isRoomService, List<String> menus, String scheduleTimeId, String mealPeriodType, String mealPeriod);

        void onLineMeUpButtonClicked();

        void onRemoveFromLineButtonClicked();
    }

    public FinderDetailsOverviewAdapter(OnInteractionListener listener, OnHyperlinkClickListener onHyperlinkClickListener, Context context, String source) {
        this.listener = listener;
        this.context = context;
        this.source = source;
        putDelegate(ViewType.DATE_ELEMENT.ordinal(), new DateElementDelegate());
        putDelegate(ViewType.VENUE_DISPLAY_HOURS.ordinal(), new VenueOperatingHoursDelegate());
        putDelegate(ViewType.MEALS_DISPLAY_MENU_CTA.ordinal(), new MealsDisplayMenuCtaDelegate(this));
        putDelegate(ViewType.DIVIDER.ordinal(), new DividerDelegate());
        putDelegate(ViewType.CTA_BOOKABLE.ordinal(), new BookableCtaDelegate(this));
        putDelegate(ViewType.ARTICLE_SECTION.ordinal(), new ArticleSectionDelegate(ResourceUtils.getColorFromThemeAttribute(context, R.attr.backgroundColor), onHyperlinkClickListener));
        putDelegate(ViewType.EMPTY_SPACE.ordinal(), new EmptySpaceDelegate());
        putDelegate(ViewType.JOIN_PLANNING_DESK_LINE.ordinal(), new JoinPlanningDeskLineDelegate(this));
        putDelegate(ViewType.POSITION_IN_LINE.ordinal(), new PositionInLinePlanningDeskDelegate(this));
        putDelegate(ViewType.LOADER_SHIP_ANIMATION.ordinal(), new LoadingShipAnimationDelegate());
        putDelegate(ViewType.CONNECT_AT_SEA.ordinal(), new ConnectAtSeaDelegate(this));
        putDelegate(ViewType.MESSAGE_WITH_ICON_ITEM.ordinal(), new MessageWithIconViewDA());
        this.futureCruiseSectionState = FutureCruiseState.NONE;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.adapters.FinderDetailsOverviewAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$cruise$disneycruise$model$FutureCruiseState;

        static {
            int[] iArr = new int[FutureCruiseState.values().length];
            $SwitchMap$com$disney$cruise$disneycruise$model$FutureCruiseState = iArr;
            try {
                iArr[FutureCruiseState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$model$FutureCruiseState[FutureCruiseState.LINE_ME_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$cruise$disneycruise$model$FutureCruiseState[FutureCruiseState.POSITION_IN_LINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void setOverviewInfo(FinderDetailsInfo info) {
        clearItemList();
        int i = AnonymousClass1.$SwitchMap$com$disney$cruise$disneycruise$model$FutureCruiseState[this.futureCruiseSectionState.ordinal()];
        if (i == 1) {
            addItem(ViewType.LOADER_SHIP_ANIMATION.ordinal(), this.vacationPlanningDesk);
        } else if (i == 2) {
            addItem(ViewType.JOIN_PLANNING_DESK_LINE.ordinal(), this.vacationPlanningDesk);
        } else if (i == 3) {
            addItem(ViewType.POSITION_IN_LINE.ordinal(), this.vacationPlanningDesk);
        }
        List<VenueOperatingHours> venueOperatingHoursList = info.getVenueOperatingHoursList();
        if (!info.isActivity()) {
            this.isRoomService = info.isRoomService().booleanValue();
            if (info.isDiningVenue()) {
                ArrayList<VenueOperatingHours> arrayListCombineMenuMealsRotationalType = combineMenuMealsRotationalType(venueOperatingHoursList);
                if (arrayListCombineMenuMealsRotationalType.size() > 0) {
                    addItem(ViewType.DATE_ELEMENT.ordinal(), "qrcode".equals(this.source) ? getCurrentVoyageDay() : getVoyageDay());
                }
                for (int i2 = 0; i2 < arrayListCombineMenuMealsRotationalType.size(); i2++) {
                    addItem(ViewType.MEALS_DISPLAY_MENU_CTA.ordinal(), Collections.singletonList(arrayListCombineMenuMealsRotationalType.get(i2)));
                }
                if (arrayListCombineMenuMealsRotationalType.size() == 0) {
                    addItem(ViewType.MESSAGE_WITH_ICON_ITEM.ordinal(), new MessageWithIconViewRM(new MessageWithIcon(this.context.getString(R$string.venue_not_found_error), this.context.getString(R$string.warning_icon))));
                }
            } else if (!CollectionsUtils.isNullOrEmpty(venueOperatingHoursList)) {
                addItem(ViewType.VENUE_DISPLAY_HOURS.ordinal(), venueOperatingHoursList);
            } else {
                addItem(ViewType.MESSAGE_WITH_ICON_ITEM.ordinal(), new MessageWithIconViewRM(new MessageWithIcon(this.context.getString(R$string.venue_not_found_error), this.context.getString(R$string.warning_icon))));
            }
            addItem(ViewType.EMPTY_SPACE.ordinal(), EmptySpaceDelegate.Dimension.DIMEN_11dp);
            addItem(ViewType.DIVIDER.ordinal(), DividerDelegate.Type.MINI);
        }
        if (info.isBookableEnabled() && info.hasCta()) {
            ViewType viewType = ViewType.EMPTY_SPACE;
            int iOrdinal = viewType.ordinal();
            EmptySpaceDelegate.Dimension dimension = EmptySpaceDelegate.Dimension.DIMEN_24dp;
            addItem(iOrdinal, dimension);
            addItem(ViewType.CTA_BOOKABLE.ordinal(), info.getCtas().get(0));
            addItem(viewType.ordinal(), dimension);
            addItem(ViewType.DIVIDER.ordinal(), DividerDelegate.Type.MINI);
        }
        if (!TextUtils.isEmpty(info.getDescription())) {
            addItem(ViewType.EMPTY_SPACE.ordinal(), EmptySpaceDelegate.Dimension.DIMEN_16dp);
            addItems(ViewType.ARTICLE_SECTION.ordinal(), StringUtils.splitIntoTextSections(info.getDescription()));
        }
        addItem(ViewType.EMPTY_SPACE.ordinal(), EmptySpaceDelegate.Dimension.DIMEN_16dp);
    }

    private ArrayList<VenueOperatingHours> combineMenuMealsRotationalType(List<VenueOperatingHours> venueOperatingHoursList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < venueOperatingHoursList.size(); i++) {
            LinkedHashMap<String, String> linkedHashMap2 = new LinkedHashMap<>();
            VenueOperatingHours venueOperatingHours = venueOperatingHoursList.get(i);
            String mealPeriodType = venueOperatingHours.getMealPeriodType();
            if (mealPeriodType != null && !mealPeriodType.isEmpty()) {
                VenueOperatingHours venueOperatingHours2 = new VenueOperatingHours(venueOperatingHours.getScheduleTimeId(), venueOperatingHours.getDisplayHours(), venueOperatingHours.getDate(), venueOperatingHours.getStartTime(), venueOperatingHours.getEndTime(), venueOperatingHours.getMealPeriodName(), venueOperatingHours.isDiningVenue(), venueOperatingHours.isTheatre(), venueOperatingHours.getMealPeriod(), mealPeriodType, venueOperatingHours.getMenus(), venueOperatingHours.getRoomService(), venueOperatingHours.isPreAssignedSeating());
                linkedHashMap2.put(venueOperatingHours.getStartTime() + i, venueOperatingHours.getDisplayHours());
                venueOperatingHours2.setDisplayMealPeriods(linkedHashMap2);
                if (venueOperatingHours.isPreAssignedSeating()) {
                    mealPeriodType = mealPeriodType + "Reserved Dining Time";
                }
                if (!linkedHashMap.containsKey(mealPeriodType)) {
                    linkedHashMap.put(mealPeriodType, venueOperatingHours2);
                } else if (!venueOperatingHours.isPreAssignedSeating()) {
                    VenueOperatingHours venueOperatingHours3 = (VenueOperatingHours) linkedHashMap.get(mealPeriodType);
                    HashMap<String, String> displayMealPeriods = venueOperatingHours3.getDisplayMealPeriods();
                    displayMealPeriods.putAll(venueOperatingHours2.getDisplayMealPeriods());
                    venueOperatingHours3.setDisplayMealPeriods(new LinkedHashMap<>(displayMealPeriods));
                    linkedHashMap.put(mealPeriodType, venueOperatingHours3);
                }
            }
        }
        return new ArrayList<>(linkedHashMap.values());
    }

    public void setDeletedEventDescription(String description) {
        clearItemList();
        addItem(ViewType.EMPTY_SPACE.ordinal(), EmptySpaceDelegate.Dimension.DIMEN_24dp);
        addItems(ViewType.ARTICLE_SECTION.ordinal(), StringUtils.splitIntoTextSections(description));
    }

    public void setVenueError() {
        clearItemList();
        addItem(ViewType.MESSAGE_WITH_ICON_ITEM.ordinal(), new MessageWithIconViewRM(new MessageWithIcon(this.context.getString(R$string.venue_not_found_error), this.context.getString(R$string.warning_icon))));
    }

    public void showLineMeUp(VacationPlanningDesk desk) {
        if (isFutureCruiseSectionAdded()) {
            replaceItem(ViewType.JOIN_PLANNING_DESK_LINE.ordinal(), desk, 0);
            if (isLineMeUpSectionAdded()) {
                notifyDataSetChanged();
            }
        } else {
            insertItem(ViewType.JOIN_PLANNING_DESK_LINE.ordinal(), desk, 0);
            notifyDataSetChanged();
        }
        this.vacationPlanningDesk = desk;
        this.futureCruiseSectionState = FutureCruiseState.LINE_ME_UP;
    }

    public void showPositionInLine(VacationPlanningDesk desk) {
        if (isFutureCruiseSectionAdded()) {
            replaceItem(ViewType.POSITION_IN_LINE.ordinal(), desk, 0);
            if (isPositionInLineSectionAdded()) {
                notifyDataSetChanged();
            }
        } else {
            insertItem(ViewType.POSITION_IN_LINE.ordinal(), desk, 0);
            notifyDataSetChanged();
        }
        this.vacationPlanningDesk = desk;
        this.futureCruiseSectionState = FutureCruiseState.POSITION_IN_LINE;
    }

    public void showFutureCruiseLoader(VacationPlanningDesk desk) {
        if (isFutureCruiseSectionAdded()) {
            replaceItem(ViewType.LOADER_SHIP_ANIMATION.ordinal(), desk, 0);
        } else {
            insertItem(ViewType.LOADER_SHIP_ANIMATION.ordinal(), desk, 0);
            notifyDataSetChanged();
        }
        this.vacationPlanningDesk = desk;
        this.futureCruiseSectionState = FutureCruiseState.LOADING;
    }

    public void hideFutureCruiseSection() {
        if (isFutureCruiseSectionAdded()) {
            removeItem(0);
        }
        this.futureCruiseSectionState = FutureCruiseState.NONE;
    }

    public void showConnectAtSeaSection() {
        insertItem(ViewType.CONNECT_AT_SEA.ordinal(), (Object) null, 0);
    }

    private boolean isFutureCruiseSectionAdded() {
        return this.futureCruiseSectionState != FutureCruiseState.NONE;
    }

    private boolean isLineMeUpSectionAdded() {
        return this.futureCruiseSectionState == FutureCruiseState.LINE_ME_UP;
    }

    private boolean isPositionInLineSectionAdded() {
        return this.futureCruiseSectionState == FutureCruiseState.POSITION_IN_LINE;
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.PositionInLinePlanningDeskDelegate.PositionInLineClickListener
    public void onPositionInLineRemoveButtonClicked() {
        OnInteractionListener onInteractionListener = this.listener;
        if (onInteractionListener != null) {
            onInteractionListener.onRemoveFromLineButtonClicked();
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.JoinPlanningDeskLineDelegate.OnLineMeUpListener
    public void onLineMeUpButtonClicked() {
        OnInteractionListener onInteractionListener = this.listener;
        if (onInteractionListener != null) {
            onInteractionListener.onLineMeUpButtonClicked();
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.MealsDisplayMenuCtaDelegate.DiningCtaListener
    public void onDiningViewMenuClicked(List<String> menus, String scheduleTimeId, String mealPeriodType, String mealPeriod) {
        OnInteractionListener onInteractionListener = this.listener;
        if (onInteractionListener != null) {
            onInteractionListener.onDiningClicked(this.isRoomService, menus, scheduleTimeId, mealPeriodType, mealPeriod);
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.MealsDisplayMenuCtaDelegate.DiningCtaListener
    public void navigateToLearnMore() {
        OnInteractionListener onInteractionListener = this.listener;
        if (onInteractionListener != null) {
            onInteractionListener.navigateToLearnMore();
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.ConnectAtSeaDelegate.OnInteractionListener
    public void onConnectAtSeaLearnMoreButtonClicked() {
        OnInteractionListener onInteractionListener = this.listener;
        if (onInteractionListener != null) {
            onInteractionListener.onConnectAtSeaLearnMoreClicked();
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.delegates.BookableCtaDelegate.BookableCTAListener
    public void onBookableCTAButtonClicked(BookableCta bookableCTA) {
        OnInteractionListener onInteractionListener = this.listener;
        if (onInteractionListener != null) {
            onInteractionListener.onBookableCtaClicked(bookableCTA);
        }
    }

    private String getVoyageDay() {
        Date daySelectDate = UserDataSession.getInstance().getDaySelectDate();
        String daySelectDay = UserDataSession.getInstance().getDaySelectDay();
        String displayDateShort = DateUtils.formatDisplayDateShort(daySelectDate);
        if (OnBoardDateUtils.isToday(daySelectDate)) {
            return this.context.getString(R$string.finder_details_date_today, displayDateShort);
        }
        return this.context.getString(R$string.finder_details_date, daySelectDay, displayDateShort);
    }

    private String getCurrentVoyageDay() {
        return this.context.getString(R$string.finder_details_date_today, DateUtils.formatDisplayDateShort(OnBoardDateUtils.getCurrentDateNoTime()));
    }
}
