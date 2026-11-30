package com.disney.wdpro.general_ticket_sales_ui.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.base_sales_ui_lib.analytics.ResidentOffersAnalyticsUtils;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BlockOutDatesActionListener;
import com.disney.wdpro.base_sales_ui_lib.fragments.Parties;
import com.disney.wdpro.base_sales_ui_lib.fragments.PartyMixActions;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SelectedProductsUIHelper;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketOptionListAdapter;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesPartyMixFragment;
import com.disney.wdpro.base_sales_ui_lib.manager.CMSTicketSalesManager;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesFragmentDataEvent;
import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesHeroImageEvent;
import com.disney.wdpro.base_sales_ui_lib.model.cms.CMSTicketSalesResponse;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSelectionCalendarLegend;
import com.disney.wdpro.base_sales_ui_lib.ui.BLockOutDatesCTAClickableSpan;
import com.disney.wdpro.base_sales_ui_lib.ui.models.SpannableAboutElement;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.ThemeParkPricePerTicketCreator;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.TicketSalesLayoutProvider;
import com.disney.wdpro.base_sales_ui_lib.utils.AnimationControls;
import com.disney.wdpro.base_sales_ui_lib.utils.DisplayPriceFormatter;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.SharedPreferenceUtility;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.base_sales_ui_lib.views.CustomRadioButtonNumberOfDaysSelection;
import com.disney.wdpro.base_sales_ui_lib.views.StateViewRadioButton;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.friendsservices.utils.TimeUtility;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.general_ticket_sales_ui.activities.TicketSalesHybridActivity;
import com.disney.wdpro.general_ticket_sales_ui.calendar.delta.PriceCalendarMonthCellViewAdapter;
import com.disney.wdpro.general_ticket_sales_ui.calendar.delta.PriceCell;
import com.disney.wdpro.general_ticket_sales_ui.calendar.delta.PriceSelectedItemDecoration;
import com.disney.wdpro.general_ticket_sales_ui.di.GeneralTicketSalesUiComponentProvider;
import com.disney.wdpro.general_ticket_sales_ui.ui.OfferSelectionUiHelper;
import com.disney.wdpro.general_ticket_sales_ui.ui.linkhelper.AffiliationCTAClickableSpan;
import com.disney.wdpro.general_ticket_sales_ui.ui.linkhelper.RichTextView;
import com.disney.wdpro.general_ticket_sales_ui.ui.providers.GeneralBrickTitleCreator;
import com.disney.wdpro.general_ticket_sales_ui.ui.utils.HybridUtilities;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.calendar.configurations.j;
import com.disney.wdpro.support.calendar.configurations.k;
import com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketsCalendar;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.AboutElement;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DiscountGroupType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PricePerDay;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.TicketTierName;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.TicketTierNameDescription;
import com.disney.wdpro.ticket_sales_base_lib.utils.DateUtils;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketDay;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketProductServiceResponse;
import com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseSelectionVASFragment;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.d3;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import com.google.common.collect.x0;
import com.squareup.otto.Subscribe;
import com.squareup.picasso.v;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class GeneralTicketSalesFragment extends BaseSelectionVASFragment implements AffiliationCTAClickableSpan.AffiliationCTAClickableSpanListener, OfferSelectionUiHelper.OfferSelectionListener, BlockOutDatesActionListener {
    private static final String ANALYTICS_TICKET_SALES_CARTADD_DEFAULT = "1";
    private static final String ANALYTICS_TICKET_SALES_CARTOPEN_DEFAULT = "1";
    private static final String ANALYTICS_TICKET_SALES_CHECKOUT_DEFAULT = "1";
    private static final String ANALYTICS_TICKET_SALES_PRODUCT_ATS_DEFAULT = "MYW";
    private static final String ANALYTICS_TICKET_SALES_PRODUCT_PRICE_DEFAULT = "0.00";
    private static final String ANALYTICS_TICKET_SALES_SEARCH_DEFAULT = "1";
    private static final int AUTO_VERTICAL_SCROLL_DURATION = 300;
    private static final double BASELINE_FACTOR = 4.0d;
    private static final String BLOCK_OUT_DATES_STRING = "blockout dates";
    private static final int DEFAULT_LAYOUT_HEIGHT = 0;
    private static final int DEFAULT_LOWEST_PRIORITY = 1;
    private static final boolean ENABLE_TICKET_SALES = true;
    private static final int FADE_DURATION = 1000;
    private static final boolean IS_TIERED_DAY = true;
    private static final String KEY_CHECKED_STATE_PICK_DATE_BUTTON = "key_checked_state_pick_date_button";
    private static final String KEY_CHECKED_STATE_TODAY_BUTTON = "key_checked_state_today_button";
    private static final String KEY_SELECTED_DATE = "key_selected_date";
    private static final String KEY_SELECTED_DATE_TIME_ZONE = "key_selected_date_timezone";
    private static final String KEY_SELECTED_DAY_COUNT = "key_selected_day_count";
    private static final int NO_ID = -1;
    private static final int POSITION_OF_DAY_SELECTION = 0;
    private static final int PRIORITY_1 = 1;
    private static final float PROPORTION = 0.8f;
    private static final int SCROLL_ANIMATION_DURATION = 800;
    private static final int SELECTION_ANIMATION_DELAY = 600;
    private static final int SINGLE_DAY = 1;
    private static final int SINGLE_TIER = 1;
    private static final int SLIDE_PRICE_ANIMATION_DELAY = 50;
    private static final int SLIDE_PRICE_ANIMATION_DURATION = 1000;
    private static final int SLIDE_PRICE_ANIMATION_INITIAL_DELAY = 600;
    private Button aboutTieredDayTicketButton;
    private TicketSalesActions actionListener;
    private AnimationControls animationControls;

    @Inject
    com.disney.wdpro.commons.utils.a appVersionUtils;
    private LinearLayout authenticationCTA;
    private RichTextView authenticationCTAMessage;
    private TextView availCalendarCTA;
    private TextView availCalendarDescription;
    private CardView availCalendarSection;
    private TextView availCalendarTitle;
    private StateViewRadioButton btnPickDate;
    private StateViewRadioButton btnToday;
    private LinearLayout calendarContainerLayout;
    private LinearLayout calendarDrawerLayout;
    private ClickableSpan clickableSpan;
    protected CMSTicketSalesManager cmsTicketSalesManager;
    private RelativeLayout dateOptionsLayout;
    private RadioGroup dateOptionsRadioGroup;
    private String disclaimerTierLegendMobile;
    private DisneyCalendarView disneyCalendar;
    private View dividerAfterHeader;
    private Calendar endDate;
    private TextView headerBelowImage;
    private ImageView heroImage;
    private boolean heroImageLoaded;
    private boolean isPickDateChecked;
    private boolean isTodayChecked;
    private TextView numberOfDaysHeader;
    private OfferSelectionUiHelper offerSelectorUiHelper;
    private TextView oneDayNote;
    private boolean onlyDateChanged;
    private PartyMixActions partyMixActions;

    @Inject
    PaymentsEnvironment paymentsEnvironment;
    private String pepTieredCalendarSeasonalContentMobile;
    private String pepTieredCalendarSeasonalTitleMobile;
    private PriceCalendarMonthCellViewAdapter priceCalendarMonthCellViewAdapter;
    private Map<String, PriceCell> priceCells;

    @Inject
    ProfileConfiguration profileConfiguration;

    @Inject
    RemoteConfiguration remoteConfiguration;
    private TextView selectParkThemeTitle;
    private LinearLayout selectTicketSelectionHeaderLayout;
    private Calendar selectedDate;
    private TicketDay selectedDayCount;
    private String selectedTier;
    private String tierHighValidityDetailMobile;
    private String tierLowValidityDetailMobile;
    private LinearLayout tieredContainerLayout;

    @Inject
    x time;

    @Inject
    UniversalCheckoutDataManager universalCheckoutDataManager;
    private String validityTitleMobile;
    private int viewIdForScroll = NO_ID;

    private void addRangeByCategory(TieredTicketsCalendar.TieredTicketDate tieredTicketDate, TieredTicketsCalendar.TieredTicketDate tieredTicketDate2, List<n70.e> list, List<n70.e> list2, List<n70.e> list3, List<n70.e> list4) {
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class))) {
            list4.add(new n70.e(tieredTicketDate.getDate(), tieredTicketDate2.getDate()));
            return;
        }
        if (tieredTicketDate.getTicketTierName().equals(TicketTierName.VALUE.name())) {
            list.add(new n70.e(tieredTicketDate.getDate(), tieredTicketDate2.getDate()));
        } else if (tieredTicketDate.getTicketTierName().equals(TicketTierName.REGULAR.name())) {
            list2.add(new n70.e(tieredTicketDate.getDate(), tieredTicketDate2.getDate()));
        } else if (tieredTicketDate.getTicketTierName().equals(TicketTierName.PEAK.name())) {
            list3.add(new n70.e(tieredTicketDate.getDate(), tieredTicketDate2.getDate()));
        }
    }

    private void addToPriceCells(Map<String, TicketTierNameDescription> map, p<TieredTicketsCalendar> pVar, TieredTicketsCalendar.TieredTicketDate tieredTicketDate) {
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class))) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(TimeUtility.SERVICE_YEAR_MONTH_DAY, this.time.r());
            Map dateToTicketTierNameMap = ((TieredTicketsCalendar) pVar.c()).getDateToTicketTierNameMap();
            TicketTierNameDescription ticketTierNameDescription = dateToTicketTierNameMap.get(tieredTicketDate.getDate()) != null ? map.get(((TieredTicketsCalendar.TieredTicketDate) dateToTicketTierNameMap.get(tieredTicketDate.getDate())).getTicketTierName()) : null;
            if (ticketTierNameDescription != null && ticketTierNameDescription.getTextName().d() && ticketTierNameDescription.getStartingFromPrice().d()) {
                this.priceCells.put(simpleDateFormat.format(tieredTicketDate.getDate().getTime()), new PriceCell(tieredTicketDate.getDate(), (String) ticketTierNameDescription.getTextName().c(), ((Price) ticketTierNameDescription.getStartingFromPrice().c()).getFormatCurrencyWithoutDecimals(), ticketTierNameDescription.getPriority()));
            }
        }
    }

    private com.disney.wdpro.support.calendar.a calendarAdapter(final p<TieredTicketsCalendar> pVar, final List<n70.e> list, final List<n70.e> list2, final List<n70.e> list3, final List<n70.e> list4) {
        return new com.disney.wdpro.support.calendar.a() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.12
            public List<n70.e> getDateRangeListForCategory(n70.c cVar) {
                if (pVar.d()) {
                    String strD = cVar.d();
                    if ("SELECTABLE_CATEGORY".equals(strD)) {
                        return list4;
                    }
                    if (GeneralTicketSalesFragment.this.compareCategory(strD, pVar, TicketTierName.VALUE.name())) {
                        return list;
                    }
                    if (GeneralTicketSalesFragment.this.compareCategory(strD, pVar, TicketTierName.REGULAR.name())) {
                        return list2;
                    }
                    if (GeneralTicketSalesFragment.this.compareCategory(strD, pVar, TicketTierName.PEAK.name())) {
                        return list3;
                    }
                }
                return new ArrayList();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTieredDaySelections() {
        this.selectedTier = null;
        this.dateOptionsRadioGroup.clearCheck();
        getAdapter().clear();
        this.selectParkThemeTitle.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean compareCategory(String str, p<TieredTicketsCalendar> pVar, String str2) {
        return (((TieredTicketsCalendar) pVar.c()).getTierNameToTierDescriptionMap() == null || ((TieredTicketsCalendar) pVar.c()).getTierNameToTierDescriptionMap().get(str2) == null || ((TicketTierNameDescription) ((TieredTicketsCalendar) pVar.c()).getTierNameToTierDescriptionMap().get(str2)).getTextName() == null || !str.equals(((TicketTierNameDescription) ((TieredTicketsCalendar) pVar.c()).getTierNameToTierDescriptionMap().get(str2)).getTextName().c())) ? false : true;
    }

    private void createDaysSelection() {
        final ViewGroup viewGroup = (LinearLayout) this.selectTicketSelectionHeaderLayout.findViewById(R.id.days_view_group);
        if (viewGroup.getChildCount() > 0) {
            return;
        }
        v0<TicketDay> offerTicketDayList = (((BaseSelectionFragment) this).residentOfferManager.isResidentOffersEnabled() && ((BaseSelectionFragment) this).residentOfferManager.isSpecialOfferSelected()) ? ((BaseSelectionFragment) this).residentOfferManager.getOfferTicketDayList() : getFragmentDataManager().getNumberOfSupportedDays(getServiceResponse());
        if (offerTicketDayList != null && offerTicketDayList.size() > 1) {
            TextView textView = this.numberOfDaysHeader;
            int i = R.string.ticket_sales_number_of_days_header;
            Integer numDay = ((TicketDay) offerTicketDayList.get(0)).getNumDay();
            numDay.intValue();
            Integer numDay2 = ((TicketDay) offerTicketDayList.get(offerTicketDayList.size() - 1)).getNumDay();
            numDay2.intValue();
            textView.setContentDescription(getString(i, new Object[]{numDay, numDay2}));
        }
        updateHeaderLayoutVisibility(offerTicketDayList);
        d3 d3VarJ = offerTicketDayList.j();
        boolean z = false;
        while (d3VarJ.hasNext()) {
            TicketDay ticketDay = (TicketDay) d3VarJ.next();
            if (!ticketDay.getCalendarId().d() || getFragmentDataManager().getCalendarForDay(getServiceResponse(), ticketDay).d()) {
                final View customRadioButtonNumberOfDaysSelection = new CustomRadioButtonNumberOfDaysSelection(getActivity(), (AttributeSet) null);
                customRadioButtonNumberOfDaysSelection.setTag(ticketDay);
                customRadioButtonNumberOfDaysSelection.setNumberOfDays(String.valueOf(ticketDay.getNumDay()));
                if (o.a(ticketDay, this.selectedDayCount)) {
                    this.selectedDayCount = ticketDay;
                    z = true;
                }
                setTextBelowDayButton(ticketDay, customRadioButtonNumberOfDaysSelection);
                customRadioButtonNumberOfDaysSelection.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        View viewForCurrentDaysSelection;
                        int iIntValue = GeneralTicketSalesFragment.this.selectedDayCount.getNumDay().intValue();
                        if (o.a(customRadioButtonNumberOfDaysSelection.getTag(), GeneralTicketSalesFragment.this.selectedDayCount) || GeneralTicketSalesFragment.this.animationControls.isAnimationInProgress()) {
                            return;
                        }
                        customRadioButtonNumberOfDaysSelection.setSelected(true);
                        if (iIntValue > 0 && (viewForCurrentDaysSelection = GeneralTicketSalesFragment.this.getViewForCurrentDaysSelection(viewGroup)) != null) {
                            viewForCurrentDaysSelection.setSelected(false);
                        }
                        GeneralTicketSalesFragment.this.selectedDayCount = (TicketDay) customRadioButtonNumberOfDaysSelection.getTag();
                        GeneralTicketSalesFragment.this.focusDaySelected(customRadioButtonNumberOfDaysSelection);
                        GeneralTicketSalesFragment.this.sendAnalyticDaysSelection();
                        GeneralTicketSalesFragment.this.clearTieredDaySelections();
                        if (((BaseSelectionFragment) GeneralTicketSalesFragment.this).residentOfferManager.isResidentOffersEnabled()) {
                            GeneralTicketSalesFragment.this.getListView().smoothScrollToPositionFromTop(0, GeneralTicketSalesFragment.this.partyMixActions.getView().getTop() - (GeneralTicketSalesFragment.this.partyMixActions.getView().findViewById(R.id.senior_tickets_picker).getBottom() + GeneralTicketSalesFragment.this.partyMixActions.getView().getHeight()), GeneralTicketSalesFragment.AUTO_VERTICAL_SCROLL_DURATION);
                        }
                        GeneralTicketSalesFragment.this.restoreDateOption();
                        GeneralTicketSalesFragment.this.displayCalendarIfNeeded();
                    }
                });
                customRadioButtonNumberOfDaysSelection.setClickable(false);
                viewGroup.addView(customRadioButtonNumberOfDaysSelection);
            }
        }
        if (!z) {
            this.selectedDayCount = createEmptyDay();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.TRANSLATION_X, viewGroup.getWidth(), 0.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                GeneralTicketSalesFragment.this.displayCalendarIfNeeded();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                viewGroup.setVisibility(0);
            }
        });
        objectAnimatorOfFloat.start();
        int i2 = 600;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            i2 += 50;
            ((CustomRadioButtonNumberOfDaysSelection) viewGroup.getChildAt(i3)).startPriceAnimation(i2);
        }
        if (viewGroup.getChildCount() <= 0 || this.selectedDayCount.getNumDay().intValue() <= 0) {
            makeChildClickable(viewGroup);
            clearTieredDaySelections();
        } else {
            final View viewForCurrentDaysSelection = getViewForCurrentDaysSelection(viewGroup);
            focusDaySelected(viewForCurrentDaysSelection);
            new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    View view = viewForCurrentDaysSelection;
                    if (view != null) {
                        view.setSelected(true);
                    } else {
                        GeneralTicketSalesFragment.this.clearTieredDaySelections();
                    }
                    GeneralTicketSalesFragment.this.makeChildClickable(viewGroup);
                }
            }, (this.selectedDayCount.getNumDay().intValue() * 50) + 600);
        }
        TextView textView2 = (TextView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.price_per_day_note);
        textView2.setText(getString(this.actionListener.getDaySelectorPricePerDayStringId(), new Object[]{Integer.valueOf(((SalesBaseFragment) this).ticketSalesConfigManager.getLowerBoundForAdultAge())}));
        textView2.setVisibility(0);
        if (offerTicketDayList.size() == 1) {
            viewGroup.getChildAt(0).performClick();
        }
    }

    private TicketDay createEmptyDay() {
        return new TicketDay(Boolean.FALSE, Integer.valueOf(((SalesBaseFragment) this).ticketSalesConfigManager.getDefaultNumberOfDays()), (Price) null, (String) null, (List) null);
    }

    private Map<String, String> createSalesAnalyticContext() {
        String analyticsDefaultProductString = TicketSalesAnalyticsUtil.getAnalyticsDefaultProductString(this.partyMixActions.getParties().getTotalNumberOfTickets());
        Map<String, String> mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        mapR.put("&&products", analyticsDefaultProductString);
        mapR.put("link.category", ((SalesBaseFragment) this).productCategoryDetails.getProductCategoryType().getAnalyticsLinkCategory());
        mapR.put("ticket.days", String.valueOf(this.selectedDayCount.getNumDay()));
        mapR.put("store", "Consumer");
        return mapR;
    }

    private Spannable createSpannableString(String str, String str2) {
        s.t(str, "resident message cannot be null");
        s.t(str2, "cta message cannot be null");
        SpannableString spannableString = new SpannableString(String.format(str, str2));
        int length = spannableString.length() - str2.length();
        if (length < 0) {
            length = 0;
        }
        spannableString.setSpan(this.clickableSpan, length, spannableString.length(), 33);
        return spannableString;
    }

    private void displayAvailCalendarInformation(String str, String str2, final String str3, final String str4) {
        this.availCalendarTitle.setText(str);
        this.availCalendarDescription.setText(str2);
        this.availCalendarCTA.setText(str3);
        this.availCalendarCTA.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$displayAvailCalendarInformation$6(str3, str4, view);
            }
        });
    }

    private void displayCalendar(AnimatorListenerAdapter animatorListenerAdapter) {
        TicketProductServiceResponse serviceResponse = getServiceResponse();
        TicketSalesFragmentDataManager fragmentDataManager = getFragmentDataManager();
        p<TieredTicketsCalendar> calendarForDay = fragmentDataManager.getCalendarForDay(serviceResponse, this.selectedDayCount);
        if (!calendarForDay.d()) {
            this.animationControls.hideViewWithObjectAnimator(this.calendarContainerLayout, AnimationControls.Direction.FADE_OUT, getActivity(), (AnimatorListenerAdapter) null);
            return;
        }
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class))) {
            populateDisneyCalendar(calendarForDay, fragmentDataManager.getAvailableTicketTierDeltaData(serviceResponse, this.selectedDayCount));
        } else {
            populateDisneyCalendar(calendarForDay, fragmentDataManager.getAvailableTicketTierLegendData(serviceResponse, this.selectedDayCount));
        }
        if (this.selectedDate == null || this.calendarContainerLayout.getVisibility() != 0) {
            this.animationControls.showViewWithObjectAnimator(this.calendarContainerLayout, AnimationControls.Direction.FADE_IN, getActivity(), animatorListenerAdapter);
            return;
        }
        MonthModeRecyclerView monthModeRecyclerViewFindViewById = this.disneyCalendar.findViewById(R.id.calendar_month_mode_recycler);
        if (monthModeRecyclerViewFindViewById == null || monthModeRecyclerViewFindViewById.getSelectedDate() != null) {
            return;
        }
        this.disneyCalendar.setSelectedDate(this.selectedDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void displayCalendarIfNeeded() {
        if (isTieredTicketsEnabled()) {
            updateTieredTicketsEnabledUI();
        } else {
            clearTieredDaySelections();
            updateTieredTicketsDisabledUI();
        }
    }

    private void displayPartyMixAndTickets(final AnimatorListenerAdapter animatorListenerAdapter) {
        if (isVisible()) {
            if (this.partyMixActions.getView() == null || this.partyMixActions.getView().getVisibility() == 0) {
                updateListWithTicketSelection();
                return;
            }
            updatePartyMixView();
            this.animationControls.showViewWithObjectAnimator(this.partyMixActions.getView(), AnimationControls.Direction.FAST_FADE_IN, getActivity(), new AnimatorListenerAdapter() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.13
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    GeneralTicketSalesFragment.this.updateListWithTicketSelection();
                    AnimatorListenerAdapter animatorListenerAdapter2 = animatorListenerAdapter;
                    if (animatorListenerAdapter2 != null) {
                        animatorListenerAdapter2.onAnimationEnd(animator);
                    }
                }
            });
            if (!((BaseSelectionFragment) this).residentOfferManager.isResidentOffersEnabled() || this.btnToday.getVisibility() == 0) {
                return;
            }
            this.viewIdForScroll = R.id.divider_after_fragment_ticket_sales_days_selector;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void displayPartyMixIfDaysSelected() {
        if (this.selectedDayCount.getNumDay().intValue() > 0) {
            displayPartyMixAndTickets(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void focusDaySelected(final View view) {
        if (view == null) {
            return;
        }
        final HorizontalScrollView horizontalScrollView = (HorizontalScrollView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.days_scroll_view);
        new Handler().post(new Runnable() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.5
            @Override // java.lang.Runnable
            public void run() {
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(horizontalScrollView, "scrollX", view.getLeft() - view.getWidth());
                objectAnimatorOfInt.setDuration(800L);
                objectAnimatorOfInt.start();
            }
        });
    }

    public static /* synthetic */ RecyclerView.n g0() {
        return new androidx.recyclerview.widget.g();
    }

    private com.disney.wdpro.support.calendar.a getCalendarAdapter(p<TieredTicketsCalendar> pVar, Map map) {
        GeneralTicketSalesFragment generalTicketSalesFragment;
        TieredTicketsCalendar.TieredTicketDate tieredTicketDate;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.priceCells.clear();
        if (pVar.d()) {
            Iterator it = ((TieredTicketsCalendar) pVar.c()).getDateToTicketTierNameMap().entrySet().iterator();
            if (it.hasNext()) {
                TieredTicketsCalendar.TieredTicketDate tieredTicketDate2 = (TieredTicketsCalendar.TieredTicketDate) ((Map.Entry) it.next()).getValue();
                TieredTicketsCalendar.TieredTicketDate tieredTicketDate3 = tieredTicketDate2;
                TieredTicketsCalendar.TieredTicketDate tieredTicketDate4 = tieredTicketDate3;
                String ticketTierName = tieredTicketDate2.getTicketTierName();
                TieredTicketsCalendar.TieredTicketDate tieredTicketDate5 = tieredTicketDate4;
                while (it.hasNext()) {
                    this.addToPriceCells(map, pVar, tieredTicketDate4);
                    if (ticketTierName.equals(tieredTicketDate5.getTicketTierName())) {
                        generalTicketSalesFragment = this;
                        if (tieredTicketDate3.getTicketTierName().equals(ticketTierName)) {
                            tieredTicketDate3 = tieredTicketDate4;
                        }
                    } else {
                        generalTicketSalesFragment = this;
                        generalTicketSalesFragment.addRangeByCategory(tieredTicketDate5, tieredTicketDate3, arrayList, arrayList2, arrayList3, arrayList4);
                        tieredTicketDate5 = tieredTicketDate4;
                        tieredTicketDate3 = tieredTicketDate5;
                    }
                    TieredTicketsCalendar.TieredTicketDate tieredTicketDate6 = (TieredTicketsCalendar.TieredTicketDate) ((Map.Entry) it.next()).getValue();
                    ticketTierName = tieredTicketDate6.getTicketTierName();
                    if (generalTicketSalesFragment.time.f(tieredTicketDate4.getDate().getTime(), tieredTicketDate6.getDate().getTime()) > 1) {
                        generalTicketSalesFragment.addRangeByCategory(tieredTicketDate5, tieredTicketDate3, arrayList, arrayList2, arrayList3, arrayList4);
                        tieredTicketDate5 = tieredTicketDate6;
                        tieredTicketDate3 = tieredTicketDate5;
                    }
                    if (it.hasNext()) {
                        tieredTicketDate = tieredTicketDate6;
                    } else {
                        generalTicketSalesFragment.addRangeByCategory(tieredTicketDate5, tieredTicketDate3, arrayList, arrayList2, arrayList3, arrayList4);
                        tieredTicketDate = tieredTicketDate6;
                        generalTicketSalesFragment.addRangeByCategory(tieredTicketDate, tieredTicketDate6, arrayList, arrayList2, arrayList3, arrayList4);
                        generalTicketSalesFragment.addToPriceCells(map, pVar, tieredTicketDate);
                    }
                    tieredTicketDate4 = tieredTicketDate;
                    tieredTicketDate5 = tieredTicketDate5;
                    this = generalTicketSalesFragment;
                    tieredTicketDate3 = tieredTicketDate3;
                }
            }
        }
        return this.calendarAdapter(pVar, arrayList, arrayList2, arrayList3, arrayList4);
    }

    private p<Calendar> getCurrentDateAtThePark(TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        SimpleDateFormat dateFormat = getDateFormat(timeZone);
        try {
            calendar.setTime(dateFormat.parse(dateFormat.format(calendar.getTime())));
            return p.b(calendar);
        } catch (ParseException unused) {
            return p.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SimpleDateFormat getDateFormat(TimeZone timeZone) {
        return getDateFormat(timeZone, Locale.getDefault());
    }

    private SpannableString getFormattedPrice(TicketSelectionCalendarLegend ticketSelectionCalendarLegend) {
        return SpannableString.valueOf(new SpannableStringBuilder(getString(R.string.ticket_sales_starting_from)).append((CharSequence) StringUtils.SPACE).append((CharSequence) DisplayPriceFormatter.formatDisplayPriceAndExtraText((Price) ticketSelectionCalendarLegend.getStartingFromPrice().c(), getString(R.string.ticket_sales_dagger))));
    }

    private p<Spanned> getMinDisplayPricePerDay(TicketDay ticketDay) {
        TicketProductParameters ticketProductParameterForPricePerDay;
        Price minDisplayPricePerDay;
        SpannableString displayPriceAndExtraText = (ticketDay.getStartingFromPrice().d() && o.a(1, ticketDay.getNumDay())) ? DisplayPriceFormatter.formatDisplayPriceAndExtraText((Price) ticketDay.getStartingFromPrice().c(), getString(R.string.ticket_sales_dagger)) : null;
        if (((BaseSelectionFragment) this).residentOfferManager.isResidentOffersEnabled() && ((BaseSelectionFragment) this).residentOfferManager.isSpecialOfferSelected() && (minDisplayPricePerDay = ((BaseSelectionFragment) this).residentOfferManager.getMinDisplayPricePerDay(ticketDay, getServiceResponse())) != null) {
            displayPriceAndExtraText = DisplayPriceFormatter.formatDisplayPriceAndExtraText(minDisplayPricePerDay, getString(R.string.ticket_sales_dagger));
        }
        if (displayPriceAndExtraText == null) {
            if (o.a(1, ticketDay.getNumDay())) {
                String str = (String) ((BaseSelectionVASFragment) this).fragmentDataManager.getTierNameByPriority(getServiceResponse(), this.selectedDayCount).get(1);
                ticketProductParameterForPricePerDay = this.actionListener.getTicketProductParameterForPricePerDay(ticketDay.getNumDay().intValue(), str, ((BaseSelectionVASFragment) this).fragmentDataManager.getProductIdByTier(getServiceResponse(), str));
            } else {
                ticketProductParameterForPricePerDay = this.actionListener.getTicketProductParameterForPricePerDay(ticketDay.getNumDay().intValue(), (String) null, (String) null);
            }
            PricePerDay pricePerDay = getFragmentDataManager().getPricePerDay(ticketProductParameterForPricePerDay, getServiceResponse());
            if (pricePerDay.getAdultPricePerDay().d() || pricePerDay.getChildPricePerDay().d()) {
                displayPriceAndExtraText = DisplayPriceFormatter.formatDisplayPriceAndExtraText((Price) pricePerDay.getAdultPricePerDay().c(), getString(R.string.ticket_sales_dagger));
            }
        }
        return p.b(displayPriceAndExtraText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getViewForCurrentDaysSelection(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (o.a(viewGroup.getChildAt(i).getTag(), this.selectedDayCount)) {
                return viewGroup.getChildAt(i);
            }
        }
        return null;
    }

    public static /* synthetic */ int h0(Map.Entry entry, Map.Entry entry2) {
        return ((TicketTierNameDescription) entry2.getValue()).getPriority() - ((TicketTierNameDescription) entry.getValue()).getPriority();
    }

    private void hideCalendarDrawerFadeOutAnimation() {
        this.animationControls.hideViewWithObjectAnimator(this.calendarDrawerLayout, AnimationControls.Direction.FAST_FADE_OUT, getActivity(), (AnimatorListenerAdapter) null);
    }

    private void hidePartyMixAndTickets(AnimatorListenerAdapter animatorListenerAdapter, boolean z) {
        if (isVisible()) {
            getAdapter().clear();
            getAdapter().notifyDataSetChanged();
            this.selectParkThemeTitle.setVisibility(8);
            if (z) {
                this.animationControls.hideViewWithObjectAnimator(this.partyMixActions.getView(), AnimationControls.Direction.FADE_OUT, getActivity(), animatorListenerAdapter);
            } else {
                this.partyMixActions.getView().setVisibility(8);
            }
        }
    }

    private boolean isTieredTicketsEnabled() {
        return getFragmentDataManager().isTieredTicketsEnabled(getServiceResponse());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayAvailCalendarInformation$6(String str, String str2, View view) {
        sendAnalyticsViewCalendar(str);
        navigateToAvailCalendar(str2, "&int_cmp=ILC_DLRapp_reopening_ticketlisting");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewDetailClicked$2(String str, View view) {
        ResidentOfferManager residentOfferManager = ((BaseSelectionFragment) this).residentOfferManager;
        this.actionListener.showAboutFragment(n1.l(new AboutElement[]{new AboutElement((String) null, residentOfferManager.getBlockOutDatesMessage(residentOfferManager.getOfferById(str)))}), getString(R.string.blockout_dates));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCalendarViewListener$4(Calendar calendar) {
        if (!Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class)) || this.selectedDate == null) {
            return;
        }
        showCalendarDrawerFadeInAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCalendarViewListener$5() {
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class))) {
            hideCalendarDrawerFadeOutAnimation();
            Calendar calendar = this.endDate;
            if (calendar != null) {
                Calendar calendar2 = (Calendar) calendar.clone();
                calendar2.add(2, 1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMM");
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy");
                TextView textView = (TextView) this.disneyCalendar.findViewById(R.id.calendar_month_header);
                TextView textView2 = (TextView) this.disneyCalendar.findViewById(R.id.calendar_year_header);
                textView.setText(simpleDateFormat.format(calendar2.getTime()));
                textView2.setText(simpleDateFormat2.format(calendar2.getTime()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateAboutTieredDayTicketsButton$0(String str, View view) {
        this.actionListener.showAboutFragment(getAboutTierTicketsContent(str), getString(R.string.ticket_sales_about_tier_tickets_fragment_title), true);
        sendAnalyticsAboutTieredDay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void makeChildClickable(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            viewGroup.getChildAt(i).setClickable(true);
        }
    }

    private void navigateToAuthentication() {
        clearProductSelectionActionPending();
        ((com.disney.wdpro.commons.f) this).childNavigator.o(this.profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(getActivity()).build());
    }

    private void navigateToAvailCalendar(String str, String str2) {
        String str3;
        if (this.paymentsEnvironment.getPaymentServiceEnvironment() == PaymentsEnvironment.PaymentServiceEnv.PROD) {
            str3 = StringUtils.EMPTY;
        } else {
            str3 = this.paymentsEnvironment.getPaymentServiceEnvironment().getName() + ".";
        }
        String strReplace = str.replace("[environment]", str3);
        ((com.disney.wdpro.commons.f) this).childNavigator.w(TicketSalesHybridActivity.createIntent(getActivity(), HybridUtilities.ENTRY_POINT_RESERVATION_AVAIL_CALENDAR, strReplace + str2)).withAnimations(new com.disney.wdpro.support.anim.e()).navigate();
    }

    public static final GeneralTicketSalesFragment newInstance(ProductCategoryDetails productCategoryDetails, WebStoreId webStoreId, DestinationId destinationId, AffiliationType affiliationType, String str, Calendar calendar) {
        s.t(productCategoryDetails, "categoryDetails == null");
        s.t(webStoreId, "webStoreId == null");
        s.t(destinationId, "destinationId == null");
        s.t(affiliationType, "affiliationType == null");
        GeneralTicketSalesFragment generalTicketSalesFragment = new GeneralTicketSalesFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_product_category_details", productCategoryDetails);
        bundle.putString("key_web_store_id", webStoreId.name());
        bundle.putSerializable("key_sellable_on_date", calendar);
        bundle.putSerializable("key_destination_id", destinationId);
        bundle.putString("key_affiliation_type", affiliationType.name());
        bundle.putString("key_session_id", str);
        generalTicketSalesFragment.setArguments(bundle);
        return generalTicketSalesFragment;
    }

    private void populateDisneyCalendar(p<TieredTicketsCalendar> pVar, Map map) {
        TimeZone timeZone = ((TieredTicketsCalendar) pVar.c()).getTimeZone();
        this.endDate = getLastTieredTicketDate(((TieredTicketsCalendar) pVar.c()).getDateToTicketTierNameMap());
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class))) {
            com.disney.wdpro.support.calendar.a calendarAdapter = getCalendarAdapter(pVar, map);
            if (this.priceCalendarMonthCellViewAdapter == null) {
                this.priceCalendarMonthCellViewAdapter = new PriceCalendarMonthCellViewAdapter(this.time.r());
            }
            this.priceCalendarMonthCellViewAdapter.setPrices(this.priceCells);
            this.disneyCalendar.configure(new k.a().o(R.style.CalendarDateText).n(R.style.CalendarDateDisabledText).p(R.style.CalendarDateSelectedText).f(new m70.a(getContext())).f(new PriceSelectedItemDecoration(getContext())).k(this.pepTieredCalendarSeasonalTitleMobile, this.pepTieredCalendarSeasonalContentMobile).a(calendarAdapter).b(this.endDate).e(timeZone).l(this.priceCalendarMonthCellViewAdapter).m(new j() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.f
                public final RecyclerView.n a() {
                    return GeneralTicketSalesFragment.g0();
                }
            }).g());
            return;
        }
        com.disney.wdpro.support.calendar.configurations.e.a aVar = new com.disney.wdpro.support.calendar.configurations.e.a();
        TicketTierName ticketTierName = TicketTierName.VALUE;
        if (map.get(ticketTierName) != null) {
            aVar.g(new n70.c.a().j((String) ((TicketSelectionCalendarLegend) map.get(ticketTierName)).getGuestFacingTierName().c()).k(getFormattedPrice((TicketSelectionCalendarLegend) map.get(ticketTierName))).g(getString(R.string.ticket_sales_cd_ticket_starting_at, new Object[]{((Price) ((TicketSelectionCalendarLegend) map.get(ticketTierName)).getStartingFromPrice().c()).getDisplayPrice()})).h(getString(R.string.ticket_sales_cd_price_for_one_park_suffix, new Object[]{String.valueOf(((SalesBaseFragment) this).ticketSalesConfigManager.getLowerBoundForAdultAge())})).l(R.drawable.value_legend_background_selector).i());
        }
        TicketTierName ticketTierName2 = TicketTierName.REGULAR;
        if (map.get(ticketTierName2) != null) {
            aVar.i(new n70.c.a().j((String) ((TicketSelectionCalendarLegend) map.get(ticketTierName2)).getGuestFacingTierName().c()).k(getFormattedPrice((TicketSelectionCalendarLegend) map.get(ticketTierName2))).g(getString(R.string.ticket_sales_cd_ticket_starting_at, new Object[]{((Price) ((TicketSelectionCalendarLegend) map.get(ticketTierName2)).getStartingFromPrice().c()).getDisplayPrice()})).h(getString(R.string.ticket_sales_cd_price_for_one_park_suffix, new Object[]{String.valueOf(((SalesBaseFragment) this).ticketSalesConfigManager.getLowerBoundForAdultAge())})).l(R.drawable.regular_legend_background_selector).i());
        }
        TicketTierName ticketTierName3 = TicketTierName.PEAK;
        if (map.get(ticketTierName3) != null) {
            aVar.h(new n70.c.a().j((String) ((TicketSelectionCalendarLegend) map.get(ticketTierName3)).getGuestFacingTierName().c()).k(getFormattedPrice((TicketSelectionCalendarLegend) map.get(ticketTierName3))).g(getString(R.string.ticket_sales_cd_ticket_starting_at, new Object[]{((Price) ((TicketSelectionCalendarLegend) map.get(ticketTierName3)).getStartingFromPrice().c()).getDisplayPrice()})).h(getString(R.string.ticket_sales_cd_price_for_one_park_suffix, new Object[]{String.valueOf(((SalesBaseFragment) this).ticketSalesConfigManager.getLowerBoundForAdultAge())})).l(R.drawable.peak_legend_background_selector).i());
        }
        aVar.j(this.pepTieredCalendarSeasonalTitleMobile, getString(R.string.ticket_sales_bravo_end_of_calendar_message_body)).a(getCalendarAdapter(pVar, null)).b(this.endDate).e(timeZone).k(6);
        this.disneyCalendar.configure(aVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreDateOption() {
        if (this.selectedDayCount.isTieredDay().booleanValue()) {
            this.btnPickDate.setChecked(this.isPickDateChecked);
            this.btnToday.setChecked(this.isTodayChecked);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreSelectedCalendarDate() {
        String string = SharedPreferenceUtility.getString(getActivity(), KEY_SELECTED_DATE, (String) null);
        String string2 = SharedPreferenceUtility.getString(getActivity(), KEY_SELECTED_DATE_TIME_ZONE, (String) null);
        TimeZone timeZone = !y.b(string2) ? TimeZone.getTimeZone(string2) : TimeZone.getDefault();
        this.selectedDate = null;
        if (y.b(string)) {
            return;
        }
        try {
            Date date = getDateFormat(timeZone).parse(string);
            Calendar calendar = Calendar.getInstance(timeZone);
            calendar.setTime(date);
            this.selectedDate = (Calendar) calendar.clone();
        } catch (ParseException unused) {
        }
    }

    private void retrieveAndDisplayHeaderImage(String str) {
        Context context = getContext();
        if (y.b(str) || context == null) {
            setHeroImageFromResources();
        } else {
            new v.b(context).b().l(str).r(getResources().getDrawable(R.drawable.ticket_sales_landing_header_dlr)).j(this.heroImage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveSelectedCalendarDate() {
        Calendar calendar = this.selectedDate;
        if (calendar != null) {
            SharedPreferenceUtility.putString(getActivity(), KEY_SELECTED_DATE, getDateFormat(calendar.getTimeZone()).format(this.selectedDate.getTime()));
            SharedPreferenceUtility.putString(getActivity(), KEY_SELECTED_DATE_TIME_ZONE, this.selectedDate.getTimeZone().getID());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendAnalyticDaysSelection() {
        Parties parties = this.partyMixActions.getParties();
        int totalNumberOfTickets = parties.getTotalNumberOfTickets();
        Map<String, String> mapCreateSalesAnalyticContext = createSalesAnalyticContext();
        mapCreateSalesAnalyticContext.put("party.size", String.valueOf(totalNumberOfTickets));
        mapCreateSalesAnalyticContext.put("ticketsales.search", "1");
        mapCreateSalesAnalyticContext.put("party.makeup", String.format("%1$sA:%2$sC", Integer.valueOf(parties.getNumberOfTickets(AgeGroup.ADULT)), Integer.valueOf(parties.getNumberOfTickets(AgeGroup.CHILD))));
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction("ticketsales.search", mapCreateSalesAnalyticContext);
    }

    private void sendAnalyticsAboutTieredDay() {
        String analyticsDefaultProductString = TicketSalesAnalyticsUtil.getAnalyticsDefaultProductString(this.partyMixActions.getParties().getTotalNumberOfTickets());
        Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        mapR.put("&&products", analyticsDefaultProductString);
        mapR.put("link.category", ((SalesBaseFragment) this).productCategoryDetails.getProductCategoryType().getAnalyticsLinkCategory());
        mapR.put("prodview", "1");
        mapR.put("store", "Consumer");
        mapR.put("ticket.tier", this.selectedTier);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b("ticketsales.About1DayTkts", mapR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendAnalyticsDateSelectedOnCalendar() {
        Map<String, String> mapCreateSalesAnalyticContext = createSalesAnalyticContext();
        mapCreateSalesAnalyticContext.put("cal.date", getDateFormat(this.selectedDate.getTimeZone(), Locale.US).format(this.selectedDate.getTime()));
        Calendar calendar = this.selectedDate;
        mapCreateSalesAnalyticContext.put("cal.window", String.valueOf(DateUtils.subtractDays(calendar, Calendar.getInstance(calendar.getTimeZone()))));
        mapCreateSalesAnalyticContext.put("ticket.tier", this.selectedTier);
        mapCreateSalesAnalyticContext.put("ticketsales.search", "1");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b("ticketsales.CalPickADate", mapCreateSalesAnalyticContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendAnalyticsPickADate() {
        Map<String, String> mapCreateSalesAnalyticContext = createSalesAnalyticContext();
        mapCreateSalesAnalyticContext.put("ticketsales.search", "1");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b("ticketsales.PickADate", mapCreateSalesAnalyticContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendAnalyticsToday() {
        Map<String, String> mapCreateSalesAnalyticContext = createSalesAnalyticContext();
        mapCreateSalesAnalyticContext.put("ticket.tier", this.selectedTier);
        mapCreateSalesAnalyticContext.put("cal.date", getDateFormat(this.selectedDate.getTimeZone(), Locale.US).format(new Date()));
        mapCreateSalesAnalyticContext.put("cal.window", Constants.START_ITEM_VALUE);
        mapCreateSalesAnalyticContext.put("ticketsales.search", "1");
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b("ticketsales.Today", mapCreateSalesAnalyticContext);
    }

    private void sendAnalyticsViewCalendar(String str) {
        Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
        mapR.put("link.category", "ticketlisting");
        mapR.put("link.type", "Content:" + str);
        mapR.put("templateType", "parkavailabilitycalendar_reopening");
        mapR.put("assetid", "None");
        mapR.put("page.detailname", "Park Availability Calendar");
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction("ModuleClick", mapR);
    }

    private void setCalendarViewListener() {
        this.disneyCalendar.setOnDateSelectedListener(new DisneyCalendarView.e() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.11
            public boolean onDateSelected(Calendar calendar, n70.c cVar) {
                TimeZone timeZone = calendar.getTimeZone();
                Calendar calendar2 = (Calendar) calendar.clone();
                SimpleDateFormat dateFormat = GeneralTicketSalesFragment.this.getDateFormat(timeZone);
                try {
                    calendar2.setTime(dateFormat.parse(dateFormat.format(calendar2.getTime())));
                } catch (ParseException unused) {
                }
                calendar2.setTime(calendar2.getTime());
                calendar2.setTimeZone(timeZone);
                GeneralTicketSalesFragment.this.selectedDate = calendar2;
                if (Boolean.TRUE.equals(GeneralTicketSalesFragment.this.remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class))) {
                    GeneralTicketSalesFragment.this.priceCalendarMonthCellViewAdapter.setSelectedDate(GeneralTicketSalesFragment.this.selectedDate);
                    GeneralTicketSalesFragment.this.updateCalendarDrawerItem();
                    GeneralTicketSalesFragment.this.showCalendarDrawerFadeInAnimation();
                }
                ((BaseSelectionFragment) GeneralTicketSalesFragment.this).residentOfferManager.setSelectedDate(GeneralTicketSalesFragment.this.selectedDate);
                GeneralTicketSalesFragment.this.onlyDateChanged = true;
                GeneralTicketSalesFragment.this.viewIdForScroll = R.id.divider_after_calendar;
                GeneralTicketSalesFragment.this.updateUI();
                GeneralTicketSalesFragment.this.onlyDateChanged = false;
                GeneralTicketSalesFragment.this.sendAnalyticsDateSelectedOnCalendar();
                GeneralTicketSalesFragment.this.saveSelectedCalendarDate();
                return true;
            }

            public void onNonSelectableDateTapped() {
            }

            public void onSelectionCleared() {
            }
        });
        this.disneyCalendar.setOnMonthChangedListener(new DisneyCalendarView.g() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.d
            public final void a(Calendar calendar) {
                this.a.lambda$setCalendarViewListener$4(calendar);
            }
        });
        this.disneyCalendar.setOnEndOfCalendarDisplayedListener(new DisneyCalendarView.f() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.e
            public final void a() {
                this.a.lambda$setCalendarViewListener$5();
            }
        });
    }

    private void setHeroImageFromResources() {
        this.heroImage.setBackground(getResources().getDrawable(R.drawable.ticket_sales_landing_header_dlr));
    }

    private void setTextBelowDayButton(TicketDay ticketDay, CustomRadioButtonNumberOfDaysSelection customRadioButtonNumberOfDaysSelection) {
        String quantityString = getResources().getQuantityString(R.plurals.days, ticketDay.getNumDay().intValue(), ticketDay.getNumDay());
        if (ticketDay.getPolicyText().d()) {
            customRadioButtonNumberOfDaysSelection.setPolicyText((String) ticketDay.getPolicyText().c());
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
            dVar.f(ticketDay.getNumDay().toString()).f(quantityString).f((String) ticketDay.getPolicyText().c()).m(getString(R.string.accessibility_button_suffix));
            customRadioButtonNumberOfDaysSelection.setContentDescription(dVar.toString());
            return;
        }
        p<Spanned> minDisplayPricePerDay = getMinDisplayPricePerDay(ticketDay);
        if (!minDisplayPricePerDay.d()) {
            customRadioButtonNumberOfDaysSelection.hidePriceTextViews();
        } else {
            customRadioButtonNumberOfDaysSelection.setMinimumTextPricePerDay((Spanned) minDisplayPricePerDay.c());
            customRadioButtonNumberOfDaysSelection.setContentDescription(getString(this.actionListener.getDaySelectorPricePerDayContentDescriptionStringId(), new Object[]{ticketDay.getNumDay(), quantityString, minDisplayPricePerDay.c(), Integer.valueOf(((SalesBaseFragment) this).ticketSalesConfigManager.getLowerBoundForAdultAge())}));
        }
    }

    private void showCalendar(AnimatorListenerAdapter animatorListenerAdapter) {
        if (!this.onlyDateChanged) {
            displayCalendar(animatorListenerAdapter);
        }
        updateAboutTieredDayTicketsButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCalendarDrawerFadeInAnimation() {
        this.animationControls.showViewWithObjectAnimator(this.calendarDrawerLayout, AnimationControls.Direction.FADE_IN, getActivity(), (AnimatorListenerAdapter) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smoothScroll(int i) {
        int i2 = this.viewIdForScroll;
        if (i2 != NO_ID) {
            getListView().smoothScrollToPositionFromTop(0, this.selectTicketSelectionHeaderLayout.getTop() - (this.selectTicketSelectionHeaderLayout.findViewById(i2).getBottom() + i), AUTO_VERTICAL_SCROLL_DURATION);
            this.viewIdForScroll = NO_ID;
        }
    }

    private void swapPartyMixWithPickDate(boolean z) {
        if (this.partyMixActions.getView() == null || !this.partyMixActions.getView().isShown()) {
            this.animationControls.showViewWithObjectAnimator(this.tieredContainerLayout, AnimationControls.Direction.FADE_IN, getActivity(), (AnimatorListenerAdapter) null);
            return;
        }
        if (!z) {
            this.animationControls.showViewWithObjectAnimator(this.tieredContainerLayout, AnimationControls.Direction.FADE_IN, getActivity(), (AnimatorListenerAdapter) null);
        }
        hidePartyMixAndTickets(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.14
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                GeneralTicketSalesFragment.this.animationControls.showViewWithObjectAnimator(GeneralTicketSalesFragment.this.tieredContainerLayout, AnimationControls.Direction.FADE_IN, GeneralTicketSalesFragment.this.getActivity(), (AnimatorListenerAdapter) null);
            }
        }, z);
    }

    @SuppressLint({"StringFormatMatches"})
    private void updateAboutTieredDayTicketsButton() {
        TextView textView = (TextView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.price_per_ticket_note);
        final String strE = y.e((String) this.remoteConfiguration.getAsType("oneDayTicketExpirationDate", String.class));
        if (this.disclaimerTierLegendMobile.contains("%2$")) {
            String str = ((SalesBaseFragment) this).ticketSalesConfigManager.getLowerBoundForAdultAge() + "+";
            if (((BaseSelectionFragment) this).residentOfferManager.getAgeGroups().contains(AgeGroup.CHILD) && !((BaseSelectionFragment) this).residentOfferManager.getAgeGroups().contains(AgeGroup.ADULT)) {
                str = ((SalesBaseFragment) this).ticketSalesConfigManager.getLowerBoundForChildAge() + "-" + ((SalesBaseFragment) this).ticketSalesConfigManager.getUpperBoundForChildAge();
            }
            textView.setText(String.format(this.disclaimerTierLegendMobile.replaceAll("@", "s"), str, strE));
        } else {
            textView.setText(String.format(this.disclaimerTierLegendMobile.replaceAll("@", "s"), strE));
        }
        if (o.a(1, this.selectedDayCount.getNumDay())) {
            this.aboutTieredDayTicketButton.setText(getString(R.string.ticket_sales_about_tiered_day_tickets_label, new Object[]{this.selectedDayCount.getNumDay()}));
            this.aboutTieredDayTicketButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$updateAboutTieredDayTicketsButton$0(strE, view);
                }
            });
            this.aboutTieredDayTicketButton.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCalendarDrawerItem() {
        TextView textView = (TextView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.tv_calendarts_valid_for);
        TextView textView2 = (TextView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.tv_calendarts_validity);
        TextView textView3 = (TextView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.tv_calendarts_tier);
        TextView textView4 = (TextView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.tv_calendarts_price_per_ticket);
        textView.setText(this.validityTitleMobile);
        PriceCell priceCellSelected = this.priceCalendarMonthCellViewAdapter.getPriceCellSelected();
        if (priceCellSelected != null) {
            if (priceCellSelected.getPriority() == 1) {
                textView2.setText(String.format(this.tierLowValidityDetailMobile.replaceAll("@", "s"), priceCellSelected.getTierName()));
            } else {
                textView2.setText(String.format(this.tierHighValidityDetailMobile.replaceAll("@", "s"), priceCellSelected.getTierName()));
            }
            textView3.setText(getString(R.string.ticket_sales_tier_calendar_drawer, new Object[]{priceCellSelected.getTierName()}));
            textView4.setText(getString(R.string.ticket_sales_price_calendar_drawer, new Object[]{priceCellSelected.getPrice()}));
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
            dVar.m(getString(R.string.ticket_sales_valid_calendar)).m(textView2.getText().toString()).m(getString(R.string.ticket_sales_tier_calendar_drawer, new Object[]{priceCellSelected.getTierName()})).m(getString(R.string.ticket_sales_price_calendar_drawer, new Object[]{priceCellSelected.getPrice()}));
            this.calendarDrawerLayout.setImportantForAccessibility(1);
            this.calendarDrawerLayout.setContentDescription(dVar.toString());
        }
    }

    private void updateHeaderLayoutVisibility(v0<TicketDay> v0Var) {
        this.selectTicketSelectionHeaderLayout.setVisibility((v0Var == null || v0Var.isEmpty()) ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"StringFormatMatches"})
    public void updateListWithTicketSelection() {
        if (isVisible()) {
            getAdapter().clear();
            if (getServiceResponse() == null || this.selectedDayCount.getNumDay().intValue() < 1 || this.partyMixActions.getParties().getTotalNumberOfTickets() < 1 || (this.selectedDayCount.getNumDay().intValue() == 1 && this.selectedDate == null)) {
                this.selectParkThemeTitle.setVisibility(8);
                return;
            }
            this.selectParkThemeTitle.setVisibility(0);
            d3 d3VarJ = this.actionListener.getTicketProducts(this.selectedDayCount.getNumDay().intValue(), this.partyMixActions.getParties(), this.selectedTier, ((BaseSelectionFragment) this).residentOfferManager, getServiceResponse().getProductIdList(DiscountGroupType.STD_GST.getDiscountGroupId())).j();
            while (d3VarJ.hasNext()) {
                addTicketProductsIfPresent((TicketProductParameters) d3VarJ.next());
            }
            getAdapter().notifyDataSetChanged();
            this.selectParkThemeTitle.setContentDescription(getString(R.string.ticket_sales_cd_ticket_selection_title, new Object[]{getString(R.string.ticket_sales_ticket_selection_title) + getString(R.string.ticket_sales_accessibility_heading), Integer.valueOf(getAdapter().getCount())}));
        }
    }

    private void updatePartyMixView() {
        if (((BaseSelectionFragment) this).residentOfferManager.shouldHandleResidentOffer()) {
            ((BaseSelectionFragment) this).residentOfferManager.updateAgeGroups(getServiceResponse());
            if (((BaseSelectionFragment) this).residentOfferManager.getAgeGroups().contains(AgeGroup.CHILD) && !((BaseSelectionFragment) this).residentOfferManager.getAgeGroups().contains(AgeGroup.ADULT)) {
                ((TextView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.price_per_day_note)).setText(getString(this.actionListener.getDaySelectorPricePerDayStringIdForChild(), new Object[]{Integer.valueOf(((SalesBaseFragment) this).ticketSalesConfigManager.getLowerBoundForChildAge()), Integer.valueOf(((SalesBaseFragment) this).ticketSalesConfigManager.getUpperBoundForChildAge())}));
            }
        } else {
            ((BaseSelectionFragment) this).residentOfferManager.useDefaultAgeGroups();
        }
        this.partyMixActions.setTextChangeListener(new TextWatcher() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.16
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                GeneralTicketSalesFragment.this.updateListWithTicketSelection();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        if (this.selectedDayCount.getNumDay().intValue() != 0) {
            this.partyMixActions.updatePickers();
        } else {
            hidePartyMixAndTickets(null, true);
        }
    }

    private void updateTieredTicketsDisabledUI() {
        this.tieredContainerLayout.setVisibility(8);
        displayPartyMixAndTickets(null);
    }

    private void updateTieredTicketsEnabledUI() {
        if (!this.selectedDayCount.isTieredDay().booleanValue()) {
            this.dateOptionsRadioGroup.clearCheck();
            if (this.tieredContainerLayout.getVisibility() != 0) {
                displayPartyMixIfDaysSelected();
                return;
            } else {
                this.animationControls.hideViewWithObjectAnimator(this.tieredContainerLayout, AnimationControls.Direction.FAST_FADE_OUT, getActivity(), new AnimatorListenerAdapter() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.6
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        GeneralTicketSalesFragment.this.displayPartyMixIfDaysSelected();
                    }
                });
                return;
            }
        }
        TieredTicketsCalendar tieredTicketsCalendar = (TieredTicketsCalendar) getFragmentDataManager().getCalendarForDay(getServiceResponse(), this.selectedDayCount).c();
        p<Calendar> currentDateAtThePark = getCurrentDateAtThePark(tieredTicketsCalendar.getTimeZone());
        Map dateToTicketTierNameMap = tieredTicketsCalendar.getDateToTicketTierNameMap();
        this.btnToday.setVisibility((currentDateAtThePark.d() && dateToTicketTierNameMap.containsKey(currentDateAtThePark.c())) ? 0 : 8);
        TieredTicketsCalendar.TieredTicketDate tieredTicketDate = (TieredTicketsCalendar.TieredTicketDate) dateToTicketTierNameMap.get(this.selectedDate);
        this.selectedTier = null;
        if (tieredTicketDate != null) {
            this.selectedTier = tieredTicketDate.getTicketTierName();
        }
        int checkedRadioButtonId = this.dateOptionsRadioGroup.getCheckedRadioButtonId();
        if (checkedRadioButtonId == NO_ID) {
            this.calendarContainerLayout.setVisibility(8);
            swapPartyMixWithPickDate(false);
            return;
        }
        if (checkedRadioButtonId == R.id.btn_today) {
            this.animationControls.hideViewWithObjectAnimator(this.calendarContainerLayout, AnimationControls.Direction.FADE_OUT, getActivity(), (AnimatorListenerAdapter) null);
            this.animationControls.showViewWithObjectAnimator(this.tieredContainerLayout, AnimationControls.Direction.FADE_IN, getActivity(), (AnimatorListenerAdapter) null);
            displayPartyMixAndTickets(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    GeneralTicketSalesFragment generalTicketSalesFragment = GeneralTicketSalesFragment.this;
                    generalTicketSalesFragment.smoothScroll(generalTicketSalesFragment.dateOptionsLayout.getHeight());
                    GeneralTicketSalesFragment.this.updateTodayTicketSelection();
                }
            });
        } else if (checkedRadioButtonId == R.id.btn_pick_date) {
            if (this.tieredContainerLayout.getVisibility() != 0) {
                this.tieredContainerLayout.setVisibility(4);
            }
            if (this.selectedDate == null) {
                swapPartyMixWithPickDate(true);
                showCalendar(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.10
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        GeneralTicketSalesFragment generalTicketSalesFragment = GeneralTicketSalesFragment.this;
                        generalTicketSalesFragment.smoothScroll(generalTicketSalesFragment.dateOptionsLayout.getHeight());
                    }
                });
            } else {
                this.animationControls.showViewWithObjectAnimator(this.tieredContainerLayout, AnimationControls.Direction.FADE_IN, getActivity(), (AnimatorListenerAdapter) null);
                showCalendar(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.8
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        GeneralTicketSalesFragment.this.disneyCalendar.setSelectedDate(GeneralTicketSalesFragment.this.selectedDate);
                    }
                });
                displayPartyMixAndTickets(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.9
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTodayTicketSelection() {
        this.selectParkThemeTitle.setVisibility(8);
        if (this.priceCalendarMonthCellViewAdapter != null && Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class))) {
            this.priceCalendarMonthCellViewAdapter.setCalendarToDefaultView();
            hideCalendarDrawerFadeOutAnimation();
        }
        this.selectedDate = (Calendar) getCurrentDateAtThePark(((TieredTicketsCalendar) getFragmentDataManager().getCalendarForDay(getServiceResponse(), this.selectedDayCount).c()).getTimeZone()).c();
        this.viewIdForScroll = R.id.divider_after_fragment_ticket_sales_days_selector;
        updateUI();
    }

    protected void cleanDateSelection() {
        SharedPreferenceUtility.remove(getActivity(), KEY_SELECTED_DATE);
        SharedPreferenceUtility.remove(getActivity(), KEY_SELECTED_DATE_TIME_ZONE);
    }

    protected void cleanGuestSelection() {
        SharedPreferenceUtility.remove(getActivity(), KEY_SELECTED_DAY_COUNT);
        SharedPreferenceUtility.remove(getActivity(), KEY_CHECKED_STATE_TODAY_BUTTON);
        SharedPreferenceUtility.remove(getActivity(), KEY_CHECKED_STATE_PICK_DATE_BUTTON);
        cleanDateSelection();
    }

    public List<AboutElement> getAboutTierTicketsContent(String str) {
        if (!Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class))) {
            return n1.l(new AboutElement[]{new AboutElement((String) null, getString(R.string.dlr_ticket_sales_about_header)), new AboutElement(getString(R.string.ticket_sales_for_peak_title), getString(R.string.dlr_ticket_sales_for_peak_content)), new AboutElement(getString(R.string.ticket_sales_for_regular_title), getString(R.string.dlr_ticket_sales_for_regular_content)), new AboutElement(getString(R.string.ticket_sales_for_value_title), getString(R.string.dlr_ticket_sales_for_value_content)), new AboutElement((String) null, getString(R.string.dlr_ticket_sales_about_sub_footer, new Object[]{str})), new AboutElement(getString(R.string.ticket_sales_about_multi_day_title), getString(R.string.dlr_ticket_sales_about_multi_day_content))});
        }
        x0 availableTicketTierDeltaData = ((BaseSelectionVASFragment) this).fragmentDataManager.getAvailableTicketTierDeltaData(getServiceResponse(), this.selectedDayCount);
        LinkedHashMap linkedHashMapX = q1.x();
        StringBuilder sb = new StringBuilder();
        LinkedHashMap linkedHashMapX2 = q1.x();
        LinkedList linkedList = new LinkedList(availableTicketTierDeltaData.entrySet());
        Collections.sort(linkedList, new Comparator() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return GeneralTicketSalesFragment.h0((Map.Entry) obj, (Map.Entry) obj2);
            }
        });
        int i = 0;
        int i2 = 1;
        while (i < linkedList.size()) {
            Map.Entry entry = (Map.Entry) linkedList.get(i);
            int priority = ((TicketTierNameDescription) entry.getValue()).getPriority();
            String str2 = (String) ((TicketTierNameDescription) entry.getValue()).getTextName().c();
            if (i == 0 || i == linkedList.size() - 1) {
                sb.append(i == 0 ? str2 : " or " + str2);
            } else {
                sb.append(", " + str2);
            }
            linkedHashMapX.put((String) entry.getKey(), (TicketTierNameDescription) entry.getValue());
            linkedHashMapX2.put(Integer.valueOf(priority), str2);
            i++;
            i2 = priority;
        }
        ArrayList arrayListI = n1.i();
        arrayListI.add(new AboutElement((String) null, getString(R.string.dlr_ticket_sales_delta_about_header, new Object[]{Integer.valueOf(availableTicketTierDeltaData.size()), sb.toString()})));
        Iterator it = linkedHashMapX.entrySet().iterator();
        while (it.hasNext()) {
            TicketTierNameDescription ticketTierNameDescription = (TicketTierNameDescription) ((Map.Entry) it.next()).getValue();
            if (ticketTierNameDescription.getTextName().d()) {
                String str3 = (String) ticketTierNameDescription.getTextName().c();
                int priority2 = ticketTierNameDescription.getPriority();
                StringBuilder sb2 = new StringBuilder();
                for (int i3 = priority2; i3 > 0; i3 += NO_ID) {
                    if (i3 == priority2 || i3 == i2) {
                        sb2.append((linkedHashMapX2.size() <= 1 || i3 != i2 || i3 == priority2) ? (String) linkedHashMapX2.get(Integer.valueOf(i3)) : " or " + ((String) linkedHashMapX2.get(Integer.valueOf(i3))));
                    } else {
                        sb2.append(", " + ((String) linkedHashMapX2.get(Integer.valueOf(i3))));
                    }
                }
                arrayListI.add(new AboutElement(getString(R.string.ticket_sales_tier_calendar_drawer, new Object[]{str3}), getString(R.string.dlr_ticket_sales_delta_content, new Object[]{str3, sb2.toString()})));
            }
        }
        arrayListI.add(new AboutElement((String) null, getString(R.string.dlr_ticket_sales_delta_about_sub_footer, new Object[]{sb.toString(), str, sb.toString()})));
        arrayListI.add(new AboutElement(getString(R.string.ticket_sales_about_multi_day_title), getString(R.string.dlr_ticket_sales_about_multi_day_content)));
        return arrayListI;
    }

    public Calendar getLastTieredTicketDate(Map<Calendar, TieredTicketsCalendar.TieredTicketDate> map) {
        Iterator<Map.Entry<Calendar, TieredTicketsCalendar.TieredTicketDate>> it = map.entrySet().iterator();
        TieredTicketsCalendar.TieredTicketDate value = it.next().getValue();
        TieredTicketsCalendar.TieredTicketDate tieredTicketDate = value;
        while (it.hasNext()) {
            if (value.getDate().getTimeInMillis() >= tieredTicketDate.getDate().getTimeInMillis()) {
                tieredTicketDate = value;
                value = it.next().getValue();
            }
        }
        return value.getDate();
    }

    protected TicketSalesLayoutProvider getLayoutProvider(WebStoreId webStoreId) {
        return new TicketSalesLayoutProvider(webStoreId);
    }

    protected TicketOptionListAdapter getNewAdapter(Context context, int i, TicketSalesConfigManager ticketSalesConfigManager, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketOptionListAdapter.CheckoutButtonListener checkoutButtonListener) {
        GeneralBrickTitleCreator generalBrickTitleCreator = new GeneralBrickTitleCreator();
        ThemeParkPricePerTicketCreator themeParkPricePerTicketCreator = new ThemeParkPricePerTicketCreator();
        ResidentOfferManager residentOfferManager = ((BaseSelectionFragment) this).residentOfferManager;
        return new TicketOptionListAdapter(getActivity(), ((BaseSelectionFragment) this).ticketSalesLayoutProvider.getBrickListItemLayoutID().intValue(), ticketSalesConfigManager, checkoutButtonListener, new SelectedProductsUIHelper(flippedViewVisibilityNotifier, ticketSalesAnalyticsHelper, generalBrickTitleCreator, themeParkPricePerTicketCreator, residentOfferManager, this, residentOfferManager.isResidentOffersEnabled()));
    }

    protected View getTicketOptionListFooterView(LayoutInflater layoutInflater) {
        return null;
    }

    protected View getTicketOptionListHeaderView(LayoutInflater layoutInflater, ListView listView) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_sales_fragment_ticket_selection_header, (ViewGroup) listView, false);
        this.animationControls = new AnimationControls();
        this.authenticationCTA = (LinearLayout) viewInflate.findViewById(R.id.authentication_cta_item);
        this.authenticationCTAMessage = (RichTextView) viewInflate.findViewById(R.id.authentication_cta_message);
        this.dividerAfterHeader = viewInflate.findViewById(R.id.divider_after_header);
        CardView cardViewFindViewById = viewInflate.findViewById(R.id.avail_calendar_layout);
        this.availCalendarSection = cardViewFindViewById;
        this.availCalendarTitle = (TextView) cardViewFindViewById.findViewById(R.id.avail_calendar_title);
        this.availCalendarDescription = (TextView) this.availCalendarSection.findViewById(R.id.avail_calendar_description);
        this.availCalendarCTA = (TextView) this.availCalendarSection.findViewById(R.id.view_calendar_cta);
        this.selectParkThemeTitle = (TextView) viewInflate.findViewById(R.id.select_park_theme_title);
        this.selectTicketSelectionHeaderLayout = (LinearLayout) viewInflate.findViewById(R.id.fragment_ticket_sales_ticket_selection_header);
        updateHeaderLayoutVisibility(null);
        this.selectParkThemeTitle.setVisibility(8);
        this.tieredContainerLayout = (LinearLayout) this.selectTicketSelectionHeaderLayout.findViewById(R.id.tier_container);
        this.calendarContainerLayout = (LinearLayout) this.selectTicketSelectionHeaderLayout.findViewById(R.id.calendar_container);
        this.calendarDrawerLayout = (LinearLayout) this.selectTicketSelectionHeaderLayout.findViewById(R.id.item_calendar_drawer_layout);
        this.numberOfDaysHeader = (TextView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.select_number_of_days_title);
        RelativeLayout relativeLayout = (RelativeLayout) this.selectTicketSelectionHeaderLayout.findViewById(R.id.today_pick_date);
        this.dateOptionsLayout = relativeLayout;
        this.btnToday = relativeLayout.findViewById(R.id.btn_today);
        this.btnPickDate = this.dateOptionsLayout.findViewById(R.id.btn_pick_date);
        this.dateOptionsRadioGroup = (RadioGroup) this.dateOptionsLayout.findViewById(R.id.group_day_pick_date);
        DisneyCalendarView disneyCalendarViewFindViewById = this.selectTicketSelectionHeaderLayout.findViewById(R.id.month_view_calendar);
        this.disneyCalendar = disneyCalendarViewFindViewById;
        final MonthModeRecyclerView monthModeRecyclerViewFindViewById = disneyCalendarViewFindViewById.findViewById(h70.g.calendar_month_mode_recycler);
        monthModeRecyclerViewFindViewById.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.1
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 1) {
                    monthModeRecyclerViewFindViewById.H();
                }
            }
        });
        setCalendarViewListener();
        this.aboutTieredDayTicketButton = (Button) this.selectTicketSelectionHeaderLayout.findViewById(R.id.btn_about_tiered_day_ticket);
        this.headerBelowImage = (TextView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.header_below_image);
        this.heroImage = (ImageView) this.selectTicketSelectionHeaderLayout.findViewById(R.id.ticket_sales_header_image);
        this.priceCells = q1.t();
        return viewInflate;
    }

    protected CharSequence getTitle() {
        return getText(R.string.ticket_sales_title);
    }

    public void navigateToBlockOutDates(SelectedTicketProducts selectedTicketProducts, boolean z) {
        ArrayList arrayListL = n1.l(new AboutElement[]{new AboutElement((String) null, ((BaseSelectionFragment) this).residentOfferManager.getBlockOutDatesMessage(selectedTicketProducts))});
        ResidentOffersAnalyticsUtils.trackActionBlockOutDates(((SalesBaseFragment) this).ticketSalesAnalyticsHelper, selectedTicketProducts, z ? "BlockoutCalendar" : "BlockOutDatesApply");
        this.actionListener.showAboutFragment(arrayListL, getString(R.string.blockout_dates), "commerce/tktsales/blockoutdates", getWebStoreId());
    }

    public void onActivityCreated(Bundle bundle) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment*/.onActivityCreated(bundle);
        this.clickableSpan = new AffiliationCTAClickableSpan(getContext(), this);
        this.authenticationCTAMessage.setText(createSpannableString(getString(R.string.login_cta_message), getString(R.string.login_cta_action_message)), TextView.BufferType.SPANNABLE);
        this.oneDayNote = (TextView) this.dateOptionsLayout.findViewById(R.id.txt_one_day_note);
        this.dateOptionsLayout.findViewById(R.id.pick_day_header).setContentDescription(getString(R.string.ticket_sales_one_day_prices_title) + getString(R.string.ticket_sales_newline) + getString(this.actionListener.getOneDayVaryNoteStringId()));
        setupDateOptionsSelection();
        this.cmsTicketSalesManager.fetchCMSContent("ticket-sales");
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (isProductSelectionActionPending()) {
            super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
            return;
        }
        if (i == 109 && i2 == 101 && intent != null && intent.hasExtra("FINISH_FLOW_EXTRA_DATA")) {
            this.selectedDate = null;
            cleanDateSelection();
            this.selectParkThemeTitle.setVisibility(8);
            if (this.priceCalendarMonthCellViewAdapter == null || !Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableCommerceCalendar", Boolean.class))) {
                return;
            }
            this.priceCalendarMonthCellViewAdapter.setCalendarToDefaultView();
            hideCalendarDrawerFadeOutAnimation();
        }
    }

    public void onAttach(Context context) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment*/.onAttach(context);
        ((GeneralTicketSalesUiComponentProvider) context.getApplicationContext()).getGeneralTicketSalesUiComponent().inject(this);
        TicketSalesActions activity = getActivity();
        try {
            this.actionListener = activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement TicketSalesActions");
        }
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.ui.linkhelper.AffiliationCTAClickableSpan.AffiliationCTAClickableSpanListener
    public void onAuthenticationCTAClick(View view) {
        navigateToAuthentication();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.cmsTicketSalesManager = getActivity().getApplication().getTicketSalesUIComponent().getFetchTicketSalesContentManager();
        this.pepTieredCalendarSeasonalTitleMobile = getString(R.string.ticket_sales_end_of_calendar_message_title);
        this.pepTieredCalendarSeasonalContentMobile = getString(R.string.ticket_sales_delta_end_of_calendar_message_body);
        this.validityTitleMobile = getString(R.string.ticket_sales_valid_calendar);
        this.tierLowValidityDetailMobile = getString(R.string.ticket_sales_any_date_in_tier);
        this.tierHighValidityDetailMobile = getString(R.string.ticket_sales_any_date_or_lower);
        this.disclaimerTierLegendMobile = getString(R.string.dlr_ticket_sales_price_per_ticket_note);
        TicketSalesPartyMixFragment partyMixFragment = this.actionListener.getPartyMixFragment(getWebStoreId(), ((BaseSelectionFragment) this).residentOfferManager);
        this.partyMixActions = partyMixFragment;
        getChildFragmentManager().r().c(R.id.ticket_sales_number_of_tickets_placeholder, partyMixFragment, (String) null).k();
        ((SalesBaseFragment) this).hideSnowballHeaderTitle = ((BaseSelectionFragment) this).residentOfferManager.isResidentOffersEnabled();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment*/.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Subscribe
    public void onFetchAffiliationEvent(ProfileManager.FetchAffiliationEvent fetchAffiliationEvent) {
        if (!fetchAffiliationEvent.isSuccess()) {
            showContentAndHideLoadingViews();
            showGenericErrorDialogAndClose();
            return;
        }
        if (((BaseSelectionFragment) this).residentOfferManager.isResidentOffersEnabled()) {
            ((BaseSelectionFragment) this).residentOfferManager.setUserAffiliationsId(((Affiliations) fetchAffiliationEvent.getPayload()).getAffiliationsList());
            ((BaseSelectionFragment) this).residentOfferManager.clearSelectedOffer();
            this.offerSelectorUiHelper.clearResidentOffersRadioButtons();
        }
        processNextLoadingStepWithUpdatedAffiliations();
    }

    @Subscribe
    public void onFetchCMSContent(CMSTicketSalesManager.CMSTicketSalesDataEvent cMSTicketSalesDataEvent) {
        if (cMSTicketSalesDataEvent == null || !cMSTicketSalesDataEvent.isSuccess() || cMSTicketSalesDataEvent.getPayload() == null) {
            return;
        }
        CMSTicketSalesResponse cMSTicketSalesResponse = (CMSTicketSalesResponse) cMSTicketSalesDataEvent.getPayload();
        if ("tickets".equals(cMSTicketSalesDataEvent.getCategory()) && this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForDynamicMessagingAndroid", String.class), false)) {
            this.oneDayNote.setText((CharSequence) cMSTicketSalesResponse.getLearnMoreOneDayTicketsMobile().g(StringUtils.EMPTY));
            this.pepTieredCalendarSeasonalTitleMobile = (String) cMSTicketSalesResponse.getPepTieredCalendarSeasonalTitleMobile().g(getString(R.string.ticket_sales_end_of_calendar_message_title));
            this.pepTieredCalendarSeasonalContentMobile = (String) cMSTicketSalesResponse.getPepTieredCalendarSeasonalContentMobile().g(getString(R.string.ticket_sales_delta_end_of_calendar_message_body));
            this.validityTitleMobile = (String) cMSTicketSalesResponse.getValidityTitleMobile().g(getString(R.string.ticket_sales_valid_calendar));
            this.tierLowValidityDetailMobile = (String) cMSTicketSalesResponse.getTierLowValidityDetailMobile().g(getString(R.string.ticket_sales_any_date_in_tier));
            this.tierHighValidityDetailMobile = (String) cMSTicketSalesResponse.getTierHighValidityDetailMobile().g(getString(R.string.ticket_sales_any_date_or_lower));
            this.disclaimerTierLegendMobile = (String) cMSTicketSalesResponse.getDisclaimerTierLegendMobile().g(getString(R.string.dlr_ticket_sales_price_per_ticket_note));
            return;
        }
        if ("ticket-sales".equals(cMSTicketSalesDataEvent.getCategory())) {
            if (!this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketConfigBlockoutMessage", String.class), false)) {
                this.dividerAfterHeader.setVisibility(0);
                this.availCalendarSection.setVisibility(8);
            } else {
                this.dividerAfterHeader.setVisibility(8);
                this.availCalendarSection.setVisibility(0);
                displayAvailCalendarInformation((String) cMSTicketSalesResponse.getBlockoutNotificationTitle().g(getString(R.string.avail_calendar_title)), (String) cMSTicketSalesResponse.getBlockoutNotificationDescription().g(getString(R.string.avail_calendar_description)), (String) cMSTicketSalesResponse.getBlockoutNotificationButtonText().g(getString(R.string.avail_calendar_link_text)), (String) cMSTicketSalesResponse.getBlockoutNotificationUrl().g("https://[environment]avail-calendar-dlr.wdprapps.disney.com/?locale=en-us&segments=tickets,resorts&defaultSegment=tickets"));
            }
        }
    }

    @Subscribe
    public void onFragmentDataCompletedEvent(TicketSalesFragmentDataEvent ticketSalesFragmentDataEvent) {
        super.onFragmentDataCompletedEvent(ticketSalesFragmentDataEvent);
    }

    @Subscribe
    public void onHeroImageEvent(TicketSalesHeroImageEvent ticketSalesHeroImageEvent) {
        ((com.disney.wdpro.commons.f) this).crashHelper.trackTimedActionEnd("LoadTimeCommerce", "HeroImages");
        if (this.heroImageLoaded) {
            return;
        }
        retrieveAndDisplayHeaderImage((String) ticketSalesHeroImageEvent.getPayload());
        this.heroImageLoaded = true;
    }

    @Subscribe
    public void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        if (loginDataEvent.isSuccess()) {
            processNextLoadingStep();
            if (((BaseSelectionFragment) this).residentOfferManager.isResidentOffersEnabled()) {
                this.offerSelectorUiHelper.initialize();
                restoreGuestSelection();
            }
            this.cmsTicketSalesManager.fetchCMSContent("tickets");
            this.universalCheckoutDataManager.setJwt((String) null);
            this.universalCheckoutDataManager.fetchJwtToken();
        }
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.ui.OfferSelectionUiHelper.OfferSelectionListener
    public void onOfferRadioButtonsUpdate(String str) {
        ((LinearLayout) this.selectTicketSelectionHeaderLayout.findViewById(R.id.days_view_group)).removeAllViews();
        clearTieredDaySelections();
        ResidentOffersAnalyticsUtils.sendAnalyticsPickAnOffer(((com.disney.wdpro.commons.f) this).analyticsHelper, ((SalesBaseFragment) this).productCategoryDetails.getProductCategoryType().getAnalyticsLinkCategory(), str);
        updateUI();
    }

    public void onResume() {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment*/.onResume();
        if (((BaseSelectionFragment) this).residentOfferManager.isResidentOffersEnabled()) {
            this.offerSelectorUiHelper.initialize();
            restoreGuestSelection();
        }
        this.cmsTicketSalesManager.fetchCMSContent("tickets");
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment*/.onViewCreated(view, bundle);
        this.offerSelectorUiHelper = new OfferSelectionUiHelper(((BaseSelectionFragment) this).residentOfferManager, (LinearLayout) view.findViewById(R.id.ts_offer_selection), this);
        if (((BaseSelectionFragment) this).residentOfferManager.isResidentOffersEnabled()) {
            this.heroImageLoaded = false;
            getFragmentDataManager().loadTicketSalesHeroImageUrlEvent();
        }
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.ui.OfferSelectionUiHelper.OfferSelectionListener
    public void onViewDetailClicked(final String str) {
        int iIndexOf;
        ArrayList arrayListI = n1.i();
        SpannableString spannableString = new SpannableString(Html.fromHtml(((BaseSelectionFragment) this).residentOfferManager.getOfferById(str).getOfferDetails()));
        if (((BaseSelectionFragment) this).residentOfferManager.isResidentOffersEnabled()) {
            ResidentOfferManager residentOfferManager = ((BaseSelectionFragment) this).residentOfferManager;
            if (residentOfferManager.areThereBlockOutDates(residentOfferManager.getOfferById(str)) && (iIndexOf = spannableString.toString().toLowerCase().indexOf(BLOCK_OUT_DATES_STRING)) != NO_ID) {
                spannableString.setSpan(new BLockOutDatesCTAClickableSpan(getContext(), new BLockOutDatesCTAClickableSpan.BLockOutDatesCTAClickableSpanListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.c
                    public final void onBlockOutDatesCTAClick(View view) {
                        this.a.lambda$onViewDetailClicked$2(str, view);
                    }
                }), iIndexOf, iIndexOf + 14, 33);
            }
        }
        arrayListI.add(new SpannableAboutElement((String) null, spannableString));
        ResidentOffersAnalyticsUtils.sendAnalyticsViewOfferDetails(((com.disney.wdpro.commons.f) this).analyticsHelper, ((SalesBaseFragment) this).productCategoryDetails.getProductCategoryType().getAnalyticsLinkCategory());
        this.actionListener.showSpannableAboutFragment(arrayListI, getString(R.string.offer_details), str, ((BaseSelectionFragment) this).residentOfferManager.getUserAffiliationForAnalytics(), getWebStoreId());
    }

    protected void restoreGuestSelection() {
        TicketDay ticketDayCreateEmptyDay = (TicketDay) SharedPreferenceUtility.getObject(getActivity(), KEY_SELECTED_DAY_COUNT, (String) null, TicketDay.class);
        if (ticketDayCreateEmptyDay == null) {
            ticketDayCreateEmptyDay = createEmptyDay();
        }
        this.selectedDayCount = ticketDayCreateEmptyDay;
        this.isTodayChecked = SharedPreferenceUtility.getBoolean(getActivity(), KEY_CHECKED_STATE_TODAY_BUTTON, false);
        this.isPickDateChecked = SharedPreferenceUtility.getBoolean(getActivity(), KEY_CHECKED_STATE_PICK_DATE_BUTTON, false);
        String string = SharedPreferenceUtility.getString(getActivity(), KEY_SELECTED_DATE_TIME_ZONE, (String) null);
        TimeZone timeZone = !y.b(string) ? TimeZone.getTimeZone(string) : TimeZone.getDefault();
        this.selectedDate = null;
        if (this.isTodayChecked) {
            this.selectedDate = (Calendar) getCurrentDateAtThePark(timeZone).h();
        } else {
            restoreSelectedCalendarDate();
        }
        ((BaseSelectionFragment) this).residentOfferManager.setSelectedDate(this.selectedDate);
        this.selectedTier = null;
    }

    protected void saveGuestDaySelection() {
        SharedPreferenceUtility.putObject(getActivity(), KEY_SELECTED_DAY_COUNT, this.selectedDayCount, TicketDay.class);
    }

    protected void saveGuestSelection() {
        SharedPreferenceUtility.putObject(getActivity(), KEY_SELECTED_DAY_COUNT, this.selectedDayCount, TicketDay.class);
        SharedPreferenceUtility.putBoolean(getActivity(), KEY_CHECKED_STATE_TODAY_BUTTON, this.btnToday.isChecked());
        SharedPreferenceUtility.putBoolean(getActivity(), KEY_CHECKED_STATE_PICK_DATE_BUTTON, this.btnPickDate.isChecked());
        if (this.btnPickDate.isChecked()) {
            saveSelectedCalendarDate();
        }
    }

    protected void sendAnalyticCardCheckout(String str, SelectedTicketProducts selectedTicketProducts) {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("&&products", TicketSalesAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(selectedTicketProducts));
        defaultContext.put("ticket.days", String.valueOf(this.selectedDayCount.getNumDay()));
        defaultContext.put("store", "Consumer");
        defaultContext.put("cardtype", str);
        defaultContext.put("cartopen", "1");
        defaultContext.put("cartadd", "1");
        defaultContext.put("checkout", "1");
        if (this.selectedDayCount.isTieredDay().booleanValue()) {
            defaultContext.put("cal.date", getDateFormat(this.selectedDate.getTimeZone(), Locale.US).format(this.selectedDate.getTime()));
            Calendar calendar = this.selectedDate;
            defaultContext.put("cal.window", String.valueOf(DateUtils.subtractDays(calendar, Calendar.getInstance(calendar.getTimeZone()))));
            defaultContext.put("ticket.tier", this.selectedTier);
        }
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction("ticketsales.checkout", defaultContext);
    }

    protected void sendAnalyticsTrackState() {
        String analyticsDefaultProductString = TicketSalesAnalyticsUtil.getAnalyticsDefaultProductString(this.partyMixActions.getParties().getTotalNumberOfTickets());
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("&&products", analyticsDefaultProductString);
        defaultContext.put("store", "Consumer");
        defaultContext.put("affiliation", ((BaseSelectionFragment) this).residentOfferManager.getUserAffiliationForAnalytics());
        defaultContext.put("offer", ((BaseSelectionFragment) this).residentOfferManager.getResidentOffersForAnalytics());
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketSalesMobileSalesChat", String.class), false)) {
            defaultContext.put("chat.option", "1");
        }
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackStateWithSTEM("commerce/tktsales/choosetkts", getClass().getSimpleName(), defaultContext);
    }

    protected void setupDateOptionsSelection() {
        this.btnToday.setChecked(this.isTodayChecked);
        this.btnPickDate.setChecked(this.isPickDateChecked);
        this.dateOptionsRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesFragment.15
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (GeneralTicketSalesFragment.this.btnToday.isChecked() && GeneralTicketSalesFragment.this.btnToday.getVisibility() == 0 && !GeneralTicketSalesFragment.this.animationControls.isAnimationInProgress()) {
                    GeneralTicketSalesFragment.this.updateTodayTicketSelection();
                    GeneralTicketSalesFragment.this.sendAnalyticsToday();
                } else if (GeneralTicketSalesFragment.this.btnPickDate.isChecked() && !GeneralTicketSalesFragment.this.animationControls.isAnimationInProgress()) {
                    GeneralTicketSalesFragment.this.restoreSelectedCalendarDate();
                    GeneralTicketSalesFragment.this.viewIdForScroll = R.id.divider_after_fragment_ticket_sales_days_selector;
                    GeneralTicketSalesFragment.this.updateUI();
                    GeneralTicketSalesFragment.this.sendAnalyticsPickADate();
                    GeneralTicketSalesFragment.this.isPickDateChecked = true;
                }
                ((BaseSelectionFragment) GeneralTicketSalesFragment.this).residentOfferManager.setSelectedDate(GeneralTicketSalesFragment.this.selectedDate);
            }
        });
    }

    protected void trackReportServiceError(String str, String str2, TicketSalesFragmentDataEvent ticketSalesFragmentDataEvent) {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("failed.service", "ticket_sales_load_tickets_data");
        TicketSalesAnalyticsUtil.addEventDataToContext(defaultContext, ticketSalesFragmentDataEvent);
        defaultContext.put("alert.title", str);
        defaultContext.put("alert.message", str2);
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction("Service Error", defaultContext);
    }

    protected void updateUI() {
        if (isVisible()) {
            if (((BaseSelectionFragment) this).residentOfferManager.isResidentOffersEnabled()) {
                this.headerBelowImage.setVisibility(0);
                this.offerSelectorUiHelper.createResidentOffersRadioButtons();
                if (((BaseSelectionFragment) this).residentOfferManager.isUserAuthenticated()) {
                    this.authenticationCTA.setVisibility(8);
                } else {
                    this.authenticationCTA.setVisibility(0);
                }
            }
            createDaysSelection();
            updatePartyMixView();
            displayCalendarIfNeeded();
        }
    }

    private SimpleDateFormat getDateFormat(TimeZone timeZone, Locale locale) {
        return new x(timeZone, locale).y();
    }
}
