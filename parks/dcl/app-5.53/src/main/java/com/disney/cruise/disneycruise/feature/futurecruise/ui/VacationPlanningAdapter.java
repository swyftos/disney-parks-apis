package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.content.Context;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.cruise.disneycruise.model.FutureCruiseState;
import com.disney.cruise.disneycruise.utils.Utils;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleSectionDelegate;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewDA;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewRM;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.util.ResourceUtils;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.delegate.HowDoesItWorkDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.JoinNewPlanningDeskLineDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.LoadingBookingFlowDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.LoadingNewShipAnimationDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.PositionInLineNewPlanningDeskDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningBookingConfirmedDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningBookingStateDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningCarouselDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningOperatingHoursDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningOperatingHoursPlaceholderDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningReadyToBookDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.VacationPlanningTitleSectionDelegate;
import com.go.disney.disneycruise.widget.adapter.delegate.model.BookingFlowLoading;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDescriptionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningOperationHoursItem;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VacationPlanningAdapter extends MultiViewTypeAdapter implements JoinNewPlanningDeskLineDelegate.OnLineMeUpListener, PositionInLineNewPlanningDeskDelegate.PositionInLineClickListener, HowDoesItWorkDelegate.HowDoesItWorkListener, VacationPlanningReadyToBookDelegate.OnReadyToBookListener, VacationPlanningBookingConfirmedDelegate.OnBookingConfirmedListener, VacationPlanningCarouselDelegate.CarouselListener {
    private Context context;
    private FutureCruiseState futureCruiseSectionState;
    private List<FutureCruiseSection> futureCruiseVacationPlanning;
    private boolean isCarouselAttached;
    private OnInteractionListener listener;
    private int statePosition;
    private VacationPlanningDesk vacationPlanningDesk;
    private int virtualQueuePosition;

    public interface OnInteractionListener {
        void onHowDoesItWorkCtaClicked();

        void onLineMeUpButtonClicked();

        void onPageSelected(int position, String title, int pages);

        void onRemoveFromLineButtonClicked();

        void onReservePlaceholderButtonClicked();

        void onViewMoreLinkClicked();
    }

    public VacationPlanningAdapter(OnInteractionListener listener, OnHyperlinkClickListener onHyperlinkClickListener, Context context) {
        this.listener = listener;
        this.context = context;
        putDelegate(ViewType.CAROUSEL_VIEW.ordinal(), new VacationPlanningCarouselDelegate(this));
        putDelegate(ViewType.JOIN_PLANNING_DESK_LINE.ordinal(), new JoinNewPlanningDeskLineDelegate(this, true));
        putDelegate(ViewType.POSITION_IN_LINE.ordinal(), new PositionInLineNewPlanningDeskDelegate(this, true));
        putDelegate(ViewType.LOADER_SHIP_ANIMATION.ordinal(), new LoadingNewShipAnimationDelegate(true));
        putDelegate(ViewType.HOW_DOES_IT_WORK.ordinal(), new HowDoesItWorkDelegate(this, Utils.getPlaceHolderImageIdByShipName()));
        putDelegate(ViewType.ARTICLE_SECTION.ordinal(), new ArticleSectionDelegate(ResourceUtils.getColorFromThemeAttribute(context, R.attr.backgroundColor), onHyperlinkClickListener));
        putDelegate(ViewType.VACATION_PLANNING_OPERATION_HOURS.ordinal(), new VacationPlanningOperatingHoursDelegate());
        putDelegate(ViewType.VACATION_PLANNING_TITLE_SECTION.ordinal(), new VacationPlanningTitleSectionDelegate(true));
        putDelegate(ViewType.VACATION_PLANNING_READY_TO_BOOK.ordinal(), new VacationPlanningReadyToBookDelegate(this));
        putDelegate(ViewType.VACATION_PLANNING_BOOKING_STATE.ordinal(), new VacationPlanningBookingStateDelegate());
        putDelegate(ViewType.VACATION_PLANNING_BOOKING_CONFIRMED.ordinal(), new VacationPlanningBookingConfirmedDelegate(context, this));
        putDelegate(ViewType.VACATION_PLANNING_BOOKING_LOADING.ordinal(), new LoadingBookingFlowDelegate());
        putDelegate(ViewType.VACATION_PLANNING_OPERATION_HOURS_PLACEHOLDER.ordinal(), new VacationPlanningOperatingHoursPlaceholderDelegate());
        putDelegate(ViewType.MESSAGE_WITH_ICON_ITEM.ordinal(), new MessageWithIconViewDA());
        this.futureCruiseSectionState = FutureCruiseState.NONE;
    }

    public void setOverviewInfo() {
        if (this.futureCruiseVacationPlanning != null) {
            clearItemList();
            int i = 0;
            for (FutureCruiseSection futureCruiseSection : this.futureCruiseVacationPlanning) {
                String code = futureCruiseSection.getCode();
                code.getClass();
                switch (code) {
                    case "00000041":
                        addItem(ViewType.VACATION_PLANNING_OPERATION_HOURS_PLACEHOLDER.ordinal(), futureCruiseSection.getValue());
                        break;
                    case "500":
                        addItem(ViewType.VACATION_PLANNING_BOOKING_LOADING.ordinal(), futureCruiseSection.getValue());
                        break;
                    case "0000001":
                        addItem(ViewType.CAROUSEL_VIEW.ordinal(), futureCruiseSection.getValue());
                        break;
                    case "0000002":
                        addItem(ViewType.VACATION_PLANNING_TITLE_SECTION.ordinal(), futureCruiseSection.getValue());
                        break;
                    case "0000003":
                        this.statePosition = i;
                        addItem(ViewType.VACATION_PLANNING_READY_TO_BOOK.ordinal(), futureCruiseSection.getValue());
                        break;
                    case "0000004":
                        this.statePosition = i;
                        addItem(ViewType.VACATION_PLANNING_BOOKING_STATE.ordinal(), futureCruiseSection.getValue());
                        break;
                    case "0000005":
                        this.statePosition = i;
                        addItem(ViewType.VACATION_PLANNING_BOOKING_CONFIRMED.ordinal(), futureCruiseSection.getValue());
                        break;
                    case "0000006":
                        this.virtualQueuePosition = i;
                        int i2 = AnonymousClass1.$SwitchMap$com$disney$cruise$disneycruise$model$FutureCruiseState[this.futureCruiseSectionState.ordinal()];
                        if (i2 == 1) {
                            addItem(ViewType.LOADER_SHIP_ANIMATION.ordinal(), this.vacationPlanningDesk);
                            break;
                        } else {
                            if (i2 == 2) {
                                addItem(ViewType.JOIN_PLANNING_DESK_LINE.ordinal(), this.vacationPlanningDesk);
                            } else if (i2 == 3) {
                                addItem(ViewType.POSITION_IN_LINE.ordinal(), this.vacationPlanningDesk);
                            }
                            break;
                        }
                        break;
                    case "0000007":
                        addItem(ViewType.HOW_DOES_IT_WORK.ordinal(), futureCruiseSection.getValue());
                        break;
                    case "0000016":
                        VacationPlanningOperationHoursItem vacationPlanningOperationHoursItem = (VacationPlanningOperationHoursItem) futureCruiseSection.getValue();
                        if (vacationPlanningOperationHoursItem.getDisplayHour() == null) {
                            break;
                        } else {
                            addItem(ViewType.VACATION_PLANNING_OPERATION_HOURS.ordinal(), vacationPlanningOperationHoursItem);
                            break;
                        }
                        break;
                    case "0000017":
                        if (!TextUtils.isEmpty(((VacationPlanningDescriptionItem) futureCruiseSection.getValue()).getDescription())) {
                            addItems(ViewType.ARTICLE_SECTION.ordinal(), StringUtils.splitIntoTextSections(((VacationPlanningDescriptionItem) futureCruiseSection.getValue()).getDescription()));
                            break;
                        } else {
                            break;
                        }
                        break;
                }
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningAdapter$1, reason: invalid class name */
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

    public void setVacationPlanningData(List<FutureCruiseSection> futureCruiseVacationPlanning) {
        this.futureCruiseVacationPlanning = futureCruiseVacationPlanning;
        setOverviewInfo();
    }

    public void showLineMeUp(VacationPlanningDesk desk) {
        if (isFutureCruiseSectionAdded()) {
            replaceItem(ViewType.JOIN_PLANNING_DESK_LINE.ordinal(), desk, this.virtualQueuePosition);
            if (isLineMeUpSectionAdded()) {
                notifyDataSetChanged();
            }
        } else {
            insertItem(ViewType.JOIN_PLANNING_DESK_LINE.ordinal(), desk, this.virtualQueuePosition);
            notifyDataSetChanged();
        }
        this.vacationPlanningDesk = desk;
        this.futureCruiseSectionState = FutureCruiseState.LINE_ME_UP;
    }

    public void showPositionInLine(VacationPlanningDesk desk) {
        if (isFutureCruiseSectionAdded()) {
            replaceItem(ViewType.POSITION_IN_LINE.ordinal(), desk, this.virtualQueuePosition);
            if (isPositionInLineSectionAdded()) {
                notifyDataSetChanged();
            }
        } else {
            insertItem(ViewType.POSITION_IN_LINE.ordinal(), desk, this.virtualQueuePosition);
            notifyDataSetChanged();
        }
        this.vacationPlanningDesk = desk;
        this.futureCruiseSectionState = FutureCruiseState.POSITION_IN_LINE;
    }

    public void showFutureCruiseLoader(VacationPlanningDesk desk) {
        if (isFutureCruiseSectionAdded()) {
            replaceItem(ViewType.LOADER_SHIP_ANIMATION.ordinal(), desk, this.virtualQueuePosition);
        } else {
            insertItem(ViewType.LOADER_SHIP_ANIMATION.ordinal(), desk, this.virtualQueuePosition);
            notifyDataSetChanged();
        }
        this.vacationPlanningDesk = desk;
        this.futureCruiseSectionState = FutureCruiseState.LOADING;
    }

    public void hideFutureCruiseSection() {
        if (isFutureCruiseSectionAdded()) {
            removeItem(this.virtualQueuePosition);
        }
        this.futureCruiseSectionState = FutureCruiseState.NONE;
    }

    public void showLoadingStateItem() {
        List<FutureCruiseSection> list = this.futureCruiseVacationPlanning;
        if (list != null) {
            list.get(this.statePosition).setCode("500");
            this.futureCruiseVacationPlanning.get(this.statePosition).setValue(new BookingFlowLoading());
            replaceItem(ViewType.VACATION_PLANNING_BOOKING_LOADING.ordinal(), this.futureCruiseVacationPlanning.get(this.statePosition).getValue(), this.statePosition);
            notifyItemChanged(this.statePosition);
        }
    }

    public void setVenueError() {
        clearItemList();
        addItem(ViewType.MESSAGE_WITH_ICON_ITEM.ordinal(), new MessageWithIconViewRM(new MessageWithIcon(this.context.getString(R$string.venue_not_found_error), this.context.getString(R$string.warning_icon))));
        this.futureCruiseSectionState = FutureCruiseState.NONE;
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

    public int getStatePosition() {
        return this.statePosition;
    }

    public void onPositionInLineRemoveButtonClicked() {
        OnInteractionListener onInteractionListener = this.listener;
        if (onInteractionListener != null) {
            onInteractionListener.onRemoveFromLineButtonClicked();
        }
    }

    public void onLineMeUpButtonClicked() {
        OnInteractionListener onInteractionListener = this.listener;
        if (onInteractionListener != null) {
            onInteractionListener.onLineMeUpButtonClicked();
        }
    }

    public void onHowDoesItWorkCtaClicked() {
        this.listener.onHowDoesItWorkCtaClicked();
    }

    public void onReservePlaceholderButtonClicked() {
        this.listener.onReservePlaceholderButtonClicked();
    }

    public void onViewMoreLinkClicked() {
        this.listener.onViewMoreLinkClicked();
    }

    public void onPageSelected(int pos, String title, int pages) {
        this.listener.onPageSelected(pos, title, pages);
    }

    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        if (holder instanceof VacationPlanningCarouselDelegate.ViewHolder) {
            if (this.isCarouselAttached) {
                ((VacationPlanningCarouselDelegate.ViewHolder) holder).resumeAnimation();
            }
            this.isCarouselAttached = true;
        }
    }
}
