package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.managers.BlockoutCalendarAnalyticsManager;
import com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider;
import com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity;
import com.disney.wdpro.apcommerce.ui.managers.accessors.BlockoutCalendarDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.BlockoutFilterItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.collect.q1;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class BlockoutCalendarFragment extends APCommerceBaseFragment {
    private static final String KEY_FRAGMENT_TAG = "fragmentTag";
    private static final String KEY_PRODUCT_TYPE_ID = "productTypeId";
    private static final String KEY_TRACK_STATE = "trackState";
    private static final int NUMBER_OF_BLOCK_OUT_MONTHS = 12;
    private static final int NUMBER_OF_FILTER_LINES = 10;
    private String admissionDays;
    private BlockoutCalendarAnalyticsManager analyticsManager;
    private TextView blockoutCalendarAPNumber;
    private BlockoutCalendarDataAccessor blockoutCalendarDataAccessor;
    private TextView blockoutCalendarDisclaimer;
    private TextView blockoutCalendarSelectedAnnualPassAdmissionDays;
    private TextView blockoutCalendarSelectedAnnualPassType;
    private List<BlockoutFilterItem> blockoutFilterItems;
    private DisneyCalendarView disneyCalendarView;
    private ExpandableFlowLayout filterContainer;
    private LinearLayout monthViewContainer;
    private bn.b navigator;
    private String productTypeId;

    @Inject
    RemoteConfiguration remoteConfiguration;
    private CompoundButton selectedFilterButton;
    private String trackState;
    List<n80.e> blockoutList = q1.i();
    private final View.OnClickListener filterButtonListener = new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.BlockoutCalendarFragment.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BlockoutCalendarFragment.this.updateSelectedFilterButton((ToggleButton) view);
            BlockoutFilterItem blockoutFilterItem = (BlockoutFilterItem) BlockoutCalendarFragment.this.selectedFilterButton.getTag();
            if (!BlockoutCalendarFragment.this.isShowStaticCalendar(blockoutFilterItem.getProductTypeId())) {
                BlockoutCalendarFragment.this.refreshCalendar();
            } else {
                BlockoutCalendarFragment.this.analyticsManager.trackFilterAction(blockoutFilterItem.getProductTypeShortName());
                BlockoutCalendarFragment.this.getActivity().onBlockoutCalendar(BlockoutCalendarFragment.class.getSimpleName(), blockoutFilterItem.getProductTypeId());
            }
        }
    };
    private final View.OnTouchListener toggleButtonTouchListener = new View.OnTouchListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.BlockoutCalendarFragment.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return ((ToggleButton) view).isChecked();
        }
    };
    private final com.disney.wdpro.support.calendar.a blockoutCalendarAdapter = new com.disney.wdpro.support.calendar.a() { // from class: com.disney.wdpro.apcommerce.ui.fragments.BlockoutCalendarFragment.3
        public List<n80.e> getDateRangeListForCategory(n80.c cVar) {
            try {
                if (BlockoutCalendarFragment.this.getString(R.string.blockout_calendar_blocked_category).equals(cVar.c())) {
                    BlockoutCalendarFragment blockoutCalendarFragment = BlockoutCalendarFragment.this;
                    blockoutCalendarFragment.blockoutList = blockoutCalendarFragment.blockoutCalendarDataAccessor.getBlockoutDateRanges(BlockoutCalendarFragment.this.productTypeId);
                }
                if (BlockoutCalendarFragment.this.blockoutList.isEmpty()) {
                    BlockoutCalendarFragment.this.blockoutCalendarSelectedAnnualPassAdmissionDays.setText(R.string.blockout_calendar_enjoy_no_blockouts);
                } else {
                    TextView textView = BlockoutCalendarFragment.this.blockoutCalendarSelectedAnnualPassAdmissionDays;
                    BlockoutCalendarFragment blockoutCalendarFragment2 = BlockoutCalendarFragment.this;
                    textView.setText(blockoutCalendarFragment2.getString(R.string.blockout_calendar_enjoy_x_days, new Object[]{blockoutCalendarFragment2.admissionDays}));
                }
                return BlockoutCalendarFragment.this.blockoutList;
            } catch (ParseException e) {
                e.getMessage();
                BlockoutCalendarFragment.this.setVisibilityToCalendarAndAdmissionDays(8);
                return BlockoutCalendarFragment.this.blockoutList;
            }
        }
    };
    private final DisneyCalendarView.e calendarOnDateSelectedListener = new DisneyCalendarView.e() { // from class: com.disney.wdpro.apcommerce.ui.fragments.BlockoutCalendarFragment.4
        public boolean onDateSelected(Calendar calendar, n80.c cVar) {
            return false;
        }

        public void onNonSelectableDateTapped() {
        }

        public void onSelectionCleared() {
        }
    };

    private void clearBlockOutDates() {
        this.monthViewContainer.removeAllViews();
        this.monthViewContainer.addView(this.disneyCalendarView);
    }

    private CharSequence getFragmentTag() {
        return getArguments().getString(KEY_FRAGMENT_TAG);
    }

    private int getHeaderTitle() {
        return R.string.blockout_calendar_title;
    }

    private void initBlockoutFilter() {
        List<BlockoutFilterItem> blockoutFilterItems = this.blockoutCalendarDataAccessor.getBlockoutFilterItems();
        this.blockoutFilterItems = blockoutFilterItems;
        setBlockOutFilters(this.filterContainer, blockoutFilterItems);
        clearBlockOutDates();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isShowStaticCalendar(String str) {
        return this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForStaticAPBlockoutCalendar", String.class), false) && this.blockoutCalendarDataAccessor.getStaticCalendarFeature(str).d() && (getActivity() instanceof APCommerceBaseActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        String string = getString(R.string.blockout_calendar_ap_phone_number);
        this.navigator.navigate("", new DialogFragmentNavigationEntry.b(new com.disney.wdpro.support.dialog.f.a().e(getString(R.string.dialog_call) + APCommerceConstants.BLANK_SPACE + string).f(string).d()).f());
    }

    public static BlockoutCalendarFragment newInstance(String str, String str2, String str3) {
        BlockoutCalendarFragment blockoutCalendarFragment = new BlockoutCalendarFragment();
        Bundle bundle = new Bundle();
        bundle.putString(KEY_PRODUCT_TYPE_ID, str);
        bundle.putString(KEY_TRACK_STATE, str2);
        bundle.putString(KEY_FRAGMENT_TAG, str3);
        blockoutCalendarFragment.setArguments(bundle);
        return blockoutCalendarFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCalendar() {
        if (this.disneyCalendarView.getVisibility() != 0 || this.blockoutCalendarSelectedAnnualPassAdmissionDays.getVisibility() != 0) {
            setVisibilityToCalendarAndAdmissionDays(0);
        }
        refreshNativeCalendar((BlockoutFilterItem) this.selectedFilterButton.getTag());
    }

    private void refreshNativeCalendar(BlockoutFilterItem blockoutFilterItem) {
        this.blockoutCalendarSelectedAnnualPassType.setText(blockoutFilterItem.getProductTypeFullName());
        this.admissionDays = blockoutFilterItem.getAdmissionDays();
        this.productTypeId = blockoutFilterItem.getProductTypeId();
        this.analyticsManager.trackFilterAction(blockoutFilterItem.getProductTypeShortName());
        this.blockoutCalendarAdapter.notifyDataSetChanged();
    }

    private void setBlockOutFilters(ViewGroup viewGroup, List<BlockoutFilterItem> list) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        for (BlockoutFilterItem blockoutFilterItem : list) {
            ToggleButton toggleButton = (ToggleButton) layoutInflaterFrom.inflate(R.layout.item_block_out_calendar_filter_button, viewGroup, false);
            toggleButton.setText(blockoutFilterItem.getProductTypeShortName());
            toggleButton.setTextOn(blockoutFilterItem.getProductTypeShortName());
            toggleButton.setTextOff(blockoutFilterItem.getProductTypeShortName());
            toggleButton.setTag(blockoutFilterItem);
            toggleButton.setOnTouchListener(this.toggleButtonTouchListener);
            toggleButton.setOnClickListener(this.filterButtonListener);
            androidx.core.widget.i.n(toggleButton, R.style.TWDCFont_Light_B2_B);
            if (blockoutFilterItem.getProductTypeId().equals(this.productTypeId)) {
                updateSelectedFilterButton(toggleButton);
                this.selectedFilterButton.setChecked(true);
                refreshCalendar();
            }
            viewGroup.addView(toggleButton);
        }
        if (this.selectedFilterButton == null) {
            setVisibilityToCalendarAndAdmissionDays(8);
        }
    }

    private void setCalendarCategory() {
        Calendar calendarI = this.time.i();
        try {
            calendarI.setTime(new SimpleDateFormat(APCommerceConstants.BLOCKOUT_CALENDAR_DATE_FORMAT).parse(this.blockoutCalendarDataAccessor.getBlockoutEndDate(this.productTypeId)));
            calendarI.setTimeZone(this.time.F());
        } catch (ParseException unused) {
            calendarI.add(2, 12);
        }
        this.disneyCalendarView.configure(new com.disney.wdpro.support.calendar.configurations.a.a().h(new n80.c.a().h(getString(R.string.blockout_calendar_good_to_go_category)).g()).g(new n80.c.a().h(getString(R.string.blockout_calendar_blocked_category)).g()).b(calendarI).a(this.blockoutCalendarAdapter).e(this.time.F()).f());
        this.disneyCalendarView.setOnDateSelectedListener(this.calendarOnDateSelectedListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVisibilityToCalendarAndAdmissionDays(int i) {
        this.disneyCalendarView.setVisibility(i);
        this.blockoutCalendarSelectedAnnualPassAdmissionDays.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSelectedFilterButton(CompoundButton compoundButton) {
        CompoundButton compoundButton2 = this.selectedFilterButton;
        if (compoundButton2 != null) {
            compoundButton2.setChecked(false);
        }
        this.selectedFilterButton = compoundButton;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getAnalyticsPageName() {
        return this.trackState;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getScreenContentDescription() {
        return getString(getHeaderTitle());
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null) {
            getActivity().showHeaderTitle();
            getActivity().setScreenTitleContentDescription(getString(getHeaderTitle()));
            getActivity().getStackComponent().hideDismissNavigation();
        }
        if (this.blockoutCalendarDataAccessor == null) {
            try {
                this.blockoutCalendarDataAccessor = this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
            } catch (ClassCastException e) {
                e.getMessage();
                throw new UnsupportedOperationException("A Fragment tried to cast a DataManager to the wrong accessor", e.getCause());
            }
        }
        initBlockoutFilter();
        setCalendarCategory();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.analyticsManager = new BlockoutCalendarAnalyticsManager(this.analyticsHelper, this);
        if (getActivity() instanceof bn.b) {
            this.navigator = getActivity();
            return;
        }
        throw new IllegalStateException("Activity must extends " + bn.b.class.getName());
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((APCommerceUIComponentProvider) getActivity().getApplication()).getAPCommerceComponent().inject(this);
        this.productTypeId = getArguments().getString(KEY_PRODUCT_TYPE_ID);
        this.trackState = getArguments().getString(KEY_TRACK_STATE);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_blockout_calendar, viewGroup, false);
        ExpandableFlowLayout expandableFlowLayoutFindViewById = viewInflate.findViewById(R.id.filter_container);
        this.filterContainer = expandableFlowLayoutFindViewById;
        expandableFlowLayoutFindViewById.setNotCollapsibleLines(10);
        this.monthViewContainer = (LinearLayout) viewInflate.findViewById(R.id.calendar_container);
        com.disney.wdpro.support.util.b.u(getContext()).B(viewInflate.findViewById(R.id.blockout_calendar_selected_annual_pass_container));
        this.blockoutCalendarSelectedAnnualPassType = (TextView) viewInflate.findViewById(R.id.blockout_calendar_selected_annual_pass_type);
        this.blockoutCalendarSelectedAnnualPassAdmissionDays = (TextView) viewInflate.findViewById(R.id.blockout_calendar_selected_annual_pass_admission_days);
        this.disneyCalendarView = new DisneyCalendarView(getContext());
        this.blockoutCalendarDisclaimer = (TextView) viewInflate.findViewById(R.id.blockout_calendar_disclaimer);
        this.blockoutCalendarAPNumber = (TextView) viewInflate.findViewById(R.id.blockout_calendar_ap_number);
        String str = getText(R.string.blockout_calendar_ap_please_call).toString() + getText(R.string.blockout_calendar_ap_wdw_pass).toString() + getText(R.string.blockout_calendar_ap_or).toString() + getText(R.string.blockout_calendar_ap_phone_number).toString();
        if (this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW)) {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.calendar_cell_number_enabled_color)), getText(R.string.blockout_calendar_ap_please_call).toString().length(), getText(R.string.blockout_calendar_ap_please_call).toString().length() + getText(R.string.blockout_calendar_ap_wdw_pass).toString().length(), 33);
            SpannableString spannableString2 = new SpannableString(spannableString);
            spannableString2.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.calendar_cell_number_enabled_color)), getText(R.string.blockout_calendar_ap_please_call).toString().length() + getText(R.string.blockout_calendar_ap_wdw_pass).toString().length() + getText(R.string.blockout_calendar_ap_or).toString().length(), str.length(), 33);
            this.blockoutCalendarAPNumber.setText(spannableString2, TextView.BufferType.SPANNABLE);
            this.blockoutCalendarAPNumber.setVisibility(0);
            this.blockoutCalendarAPNumber.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onCreateView$0(view);
                }
            });
        }
        this.blockoutCalendarDisclaimer.setText(Html.fromHtml(this.apCommerceResourceProvider.provideBlockoutTermsAndConditionsText(), 63));
        this.blockoutCalendarDisclaimer.setMovementMethod(LinkMovementMethod.getInstance());
        return viewInflate;
    }
}
