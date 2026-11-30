package com.disney.wdpro.base_sales_ui_lib.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.TicketSalesConstants;
import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponentProvider;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.ui.providers.TicketSalesLayoutProvider;
import com.disney.wdpro.base_sales_ui_lib.utils.SharedPreferenceUtility;
import com.disney.wdpro.base_sales_ui_lib.views.CustomNumberTicketsPicker;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.google.common.collect.x0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TicketSalesPartyMixFragment extends BasePartyMixFragment {
    private static final String KEY_NUMBER_OF_ADULT_TICKETS = "key_number_of_adult_tickets";
    private static final String KEY_NUMBER_OF_ALL_AGES_TICKETS = "key_number_of_all_ages_tickets";
    private static final String KEY_NUMBER_OF_CHILD_TICKETS = "key_number_of_child_tickets";
    private static final String KEY_NUMBER_OF_SENIOR_TICKETS = "key_number_of_senior_tickets";
    private static final int MIN_NUMBER_OF_TICKETS_SUPPORTED = 0;
    private static final String RESIDENT_OFFER_ENABLE = "resident offer enable";
    private CustomNumberTicketsPicker adultNumberPicker;
    private Collection<AgeGroup> ageGroups;
    private CustomNumberTicketsPicker allAgesNumberPicker;
    private CustomNumberTicketsPicker childNumberPicker;
    private TicketSalesConfigManager configManager;
    private int maxNumberOfTicketsSupported = 0;
    private Map<AgeGroup, CustomNumberTicketsPicker> pickersMap;
    private CustomNumberTicketsPicker seniorNumberPicker;
    private TicketSalesActions ticketSalesActions;
    private WebStoreId webStoreId;

    /* JADX INFO: renamed from: com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesPartyMixFragment$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup;

        static {
            int[] iArr = new int[AgeGroup.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup = iArr;
            try {
                iArr[AgeGroup.ADULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.SENIOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.ALL_AGES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void initPickers() {
        this.ageGroups = this.configManager.getAgeGroups();
        for (Map.Entry<AgeGroup, CustomNumberTicketsPicker> entry : this.pickersMap.entrySet()) {
            AgeGroup key = entry.getKey();
            if (this.ticketSalesActions.getSupportedAgeGroups(this.configManager.isResidentOfferEnabled()).contains(key) && this.ageGroups.contains(key)) {
                entry.getValue().startFadeInAnimation();
                entry.getValue().setVisibility(0);
            } else {
                entry.getValue().initializeValue(0);
                entry.getValue().setVisibility(8);
            }
        }
        this.adultNumberPicker.setRangeText(this.ticketSalesActions.getPartyMixTextByAgeGroup(AgeGroup.ADULT, this.configManager));
        this.childNumberPicker.setRangeText(this.ticketSalesActions.getPartyMixTextByAgeGroup(AgeGroup.CHILD, this.configManager));
        this.seniorNumberPicker.setRangeText(this.ticketSalesActions.getPartyMixTextByAgeGroup(AgeGroup.SENIOR, this.configManager));
        this.allAgesNumberPicker.setRangeText(this.ticketSalesActions.getPartyMixTextByAgeGroup(AgeGroup.ALL_AGES, this.configManager));
        this.adultNumberPicker.updateContentDescription();
        this.childNumberPicker.updateContentDescription();
        this.seniorNumberPicker.updateContentDescription();
        this.allAgesNumberPicker.updateContentDescription();
    }

    public static TicketSalesPartyMixFragment newInstance(WebStoreId webStoreId) {
        TicketSalesPartyMixFragment ticketSalesPartyMixFragment = new TicketSalesPartyMixFragment();
        Bundle bundle = new Bundle();
        bundle.putString(TicketSalesConstants.KEY_ARG_WEB_STORE_ID, webStoreId.name());
        ticketSalesPartyMixFragment.setArguments(bundle);
        return ticketSalesPartyMixFragment;
    }

    private void saveCustomNumberPickerValueIfPresent(String str, CustomNumberTicketsPicker customNumberTicketsPicker) {
        if (customNumberTicketsPicker != null) {
            SharedPreferenceUtility.putInt(getContext(), str, customNumberTicketsPicker.getValue());
        }
    }

    private void saveState() {
        saveCustomNumberPickerValueIfPresent(KEY_NUMBER_OF_CHILD_TICKETS, this.childNumberPicker);
        saveCustomNumberPickerValueIfPresent(KEY_NUMBER_OF_ADULT_TICKETS, this.adultNumberPicker);
        saveCustomNumberPickerValueIfPresent(KEY_NUMBER_OF_SENIOR_TICKETS, this.seniorNumberPicker);
        saveCustomNumberPickerValueIfPresent(KEY_NUMBER_OF_ALL_AGES_TICKETS, this.allAgesNumberPicker);
    }

    private void setPickerButtonClickListeners() {
        Iterator<Map.Entry<AgeGroup, CustomNumberTicketsPicker>> it = this.pickersMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().addButtonListeners(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesPartyMixFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TicketSalesPartyMixFragment.this.setPickerButtonStates();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPickerButtonStates() {
        int value = this.adultNumberPicker.getValue() + this.childNumberPicker.getValue() + this.seniorNumberPicker.getValue() + this.allAgesNumberPicker.getValue();
        Iterator<Map.Entry<AgeGroup, CustomNumberTicketsPicker>> it = this.pickersMap.entrySet().iterator();
        while (it.hasNext()) {
            CustomNumberTicketsPicker value2 = it.next().getValue();
            boolean z = false;
            value2.setPlusButtonState(value < this.maxNumberOfTicketsSupported);
            if (value2.getValue() > 0) {
                z = true;
            }
            value2.setMinusButtonState(z);
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.PartyMixActions
    public Parties getParties() {
        final int value = this.adultNumberPicker.getValue();
        final int value2 = this.childNumberPicker.getValue();
        final int value3 = this.seniorNumberPicker.getValue();
        final int value4 = this.allAgesNumberPicker.getValue();
        return new Parties() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesPartyMixFragment.2
            @Override // com.disney.wdpro.base_sales_ui_lib.fragments.Parties
            public int getNumberOfTickets(AgeGroup ageGroup) {
                int i = AnonymousClass3.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[ageGroup.ordinal()];
                if (i == 1) {
                    return value;
                }
                if (i == 2) {
                    return value2;
                }
                if (i == 3) {
                    return value3;
                }
                if (i == 4) {
                    return value4;
                }
                throw new IllegalArgumentException("Group " + ageGroup.name() + " is not supported");
            }

            @Override // com.disney.wdpro.base_sales_ui_lib.fragments.Parties
            public int getTotalNumberOfTickets() {
                return value + value2 + value3 + value4;
            }
        };
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        int defaultNumberOfChildTickets = this.configManager.getDefaultNumberOfChildTickets();
        int defaultNumberOfAdultTickets = this.configManager.getDefaultNumberOfAdultTickets();
        int defaultNumberOfSeniorTickets = this.configManager.getDefaultNumberOfSeniorTickets();
        int defaultNumberOfAllAgesTicket = this.configManager.getDefaultNumberOfAllAgesTicket();
        if (defaultNumberOfChildTickets + defaultNumberOfAdultTickets + defaultNumberOfSeniorTickets > this.maxNumberOfTicketsSupported) {
            throw new IllegalStateException("Defaults are more than what the park is allowing");
        }
        int i = SharedPreferenceUtility.getInt(getContext(), KEY_NUMBER_OF_CHILD_TICKETS, defaultNumberOfChildTickets);
        int i2 = SharedPreferenceUtility.getInt(getContext(), KEY_NUMBER_OF_ADULT_TICKETS, defaultNumberOfAdultTickets);
        int i3 = SharedPreferenceUtility.getInt(getContext(), KEY_NUMBER_OF_SENIOR_TICKETS, defaultNumberOfSeniorTickets);
        int i4 = SharedPreferenceUtility.getInt(getContext(), KEY_NUMBER_OF_ALL_AGES_TICKETS, defaultNumberOfAllAgesTicket);
        if (i <= 0) {
            i = 0;
        }
        if (i2 <= 0) {
            i2 = 1;
        }
        if (i3 <= 0) {
            i3 = 1;
        }
        if (i4 <= 0) {
            i4 = 1;
        }
        if (i2 + i + i3 <= this.maxNumberOfTicketsSupported) {
            defaultNumberOfChildTickets = i;
            defaultNumberOfAdultTickets = i2;
            defaultNumberOfSeniorTickets = i3;
            defaultNumberOfAllAgesTicket = i4;
        }
        this.childNumberPicker.initializeValue(defaultNumberOfChildTickets);
        this.adultNumberPicker.initializeValue(defaultNumberOfAdultTickets);
        this.seniorNumberPicker.initializeValue(defaultNumberOfSeniorTickets);
        this.allAgesNumberPicker.initializeValue(defaultNumberOfAllAgesTicket);
        initPickers();
        setPickerButtonStates();
        setPickerButtonClickListeners();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.ticketSalesActions = (TicketSalesActions) activity;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.webStoreId = Enum.valueOf(WebStoreId.class, bundle.getString(TicketSalesConstants.KEY_ARG_WEB_STORE_ID));
        } else {
            if (arguments == null) {
                throw new IllegalStateException("args or state not saved");
            }
            this.webStoreId = Enum.valueOf(WebStoreId.class, arguments.getString(TicketSalesConstants.KEY_ARG_WEB_STORE_ID));
        }
        this.maxNumberOfTicketsSupported = new TicketSalesLayoutProvider(this.webStoreId).getMaxNumberOfTicketsSupported();
        this.configManager = ((TicketSalesUIComponentProvider) getActivity().getApplication()).getTicketSalesUIComponent().getTicketSalesConfigManager();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ticket_sales_fragment_number_of_tickets, viewGroup, false);
        this.childNumberPicker = (CustomNumberTicketsPicker) viewInflate.findViewById(R.id.child_tickets_picker);
        this.adultNumberPicker = (CustomNumberTicketsPicker) viewInflate.findViewById(R.id.adult_tickets_picker);
        this.seniorNumberPicker = (CustomNumberTicketsPicker) viewInflate.findViewById(R.id.senior_tickets_picker);
        CustomNumberTicketsPicker customNumberTicketsPicker = (CustomNumberTicketsPicker) viewInflate.findViewById(R.id.all_ages_tickets_picker);
        this.allAgesNumberPicker = customNumberTicketsPicker;
        this.pickersMap = x0.t(AgeGroup.CHILD, this.childNumberPicker, AgeGroup.ADULT, this.adultNumberPicker, AgeGroup.SENIOR, this.seniorNumberPicker, AgeGroup.ALL_AGES, customNumberTicketsPicker);
        return viewInflate;
    }

    public void onPause() {
        super.onPause();
        saveState();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(TicketSalesConstants.KEY_ARG_WEB_STORE_ID, this.webStoreId.name());
        saveState();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.PartyMixActions
    public void setTextChangeListener(TextWatcher textWatcher) {
        Iterator<CustomNumberTicketsPicker> it = this.pickersMap.values().iterator();
        while (it.hasNext()) {
            it.next().addTextChangedListener(textWatcher);
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.PartyMixActions
    public void updatePickers() {
        initPickers();
        setPickerButtonStates();
    }
}
