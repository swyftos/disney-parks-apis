package com.disney.wdpro.base_sales_ui_lib.product.manager;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.utils.SharedPreferenceUtility;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.google.common.base.s;
import com.google.common.collect.t1;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes34.dex */
@Singleton
public class TicketSalesConfigManagerImpl implements TicketSalesConfigManager {
    private static final int DEFAULT_LOWER_ALL_AGES = 3;
    private static final int DEFAULT_LOWER_BOUND_FOR_ADULT_AGE = 10;
    private static final String DEFAULT_LOWER_BOUND_FOR_ADULT_HEIGHT_M = "1.4";
    private static final int DEFAULT_LOWER_BOUND_FOR_CHILD_AGE = 3;
    private static final String DEFAULT_LOWER_BOUND_FOR_CHILD_HEIGHT_M = "1.0";
    private static final int DEFAULT_LOWER_BOUND_FOR_SENIOR_AGE = 65;
    private static final int DEFAULT_NUMBER_OF_ADULT_TICKETS = 1;
    private static final int DEFAULT_NUMBER_OF_ADULT_TICKETS_RESIDENT_OFFERS = 0;
    private static final int DEFAULT_NUMBER_OF_ALL_AGES_TICKETS = 0;
    private static final int DEFAULT_NUMBER_OF_CHILD_TICKETS = 0;
    private static final int DEFAULT_NUMBER_OF_DAYS = 0;
    private static final int DEFAULT_NUMBER_OF_SENIOR_TICKETS = 0;
    private static final int DEFAULT_UPPER_BOUND_FOR_CHILD_AGE = 9;
    private static final String DEFAULT_UPPER_BOUND_FOR_CHILD_HEIGHT_M = "1.4";
    private final Context appContext;
    private ResidentOfferManager residentOfferManager;

    public enum Settings {
        SETTINGS_NUMBER_OF_ADULT_TICKETS_SUPPORTED("settings.ticket_sales.supported.max_number_of_adult_tickets"),
        SETTINGS_NUMBER_OF_CHILD_TICKETS_SUPPORTED("settings.ticket_sales.supported.max_number_of_child_tickets"),
        SETTINGS_NUMBER_OF_SENIOR_TICKETS_SUPPORTED("settings.ticket_sales.supported.max_number_of_senior_tickets"),
        SETTINGS_LOWER_BOUND_FOR_CHILD_AGE("settings.ticket_sales.age.lower_bound_for_child"),
        SETTINGS_UPPER_BOUND_FOR_CHILD_AGE("settings.ticket_sales.age.upper_bound_for_child"),
        SETTINGS_LOWER_BOUND_FOR_CHILD_HEIGHT("settings.ticket_sales.height.lower_bound_for_child"),
        SETTINGS_UPPER_BOUND_FOR_CHILD_HEIGHT("settings.ticket_sales.height.upper_bound_for_child"),
        SETTINGS_LOWER_BOUND_FOR_ADULT_AGE("settings.ticket_sales.age.lower_bound_for_adult"),
        SETTINGS_LOWER_BOUND_FOR_ADULT_HEIGHT("settings.ticket_sales.height.lower_bound_for_adult"),
        SETTINGS_LOWER_BOUND_FOR_SENIOR_AGE("settings.ticket_sales.age.lower_bound_for_senior"),
        SETTINGS_LOWER_BOUND_FOR_ALL_AGES("settings.ticket_sales.age.lower_bound_for_all_ages"),
        SETTINGS_DEFAULT_NUMBER_OF_ADULT_TICKETS("settings.ticket_sales.default.number_of_adult_tickets"),
        SETTINGS_DEFAULT_NUMBER_OF_ALL_AGES_TICKETS("settings.ticket_sales.default.number_of_all_ages"),
        SETTINGS_DEFAULT_NUMBER_OF_CHILD_TICKETS("settings.ticket_sales.default.number_of_child_tickets"),
        SETTINGS_DEFAULT_NUMBER_OF_SENIOR_TICKETS("settings.ticket_sales.default.number_of_senior_tickets"),
        SETTINGS_DEFAULT_NUMBER_OF_DAYS("settings.ticket_sales.default.number_of_days");

        private static final Map<String, Settings> LOOKUP = t1.t();
        private final String key;

        static {
            for (Settings settings : EnumSet.allOf(Settings.class)) {
                s.z(LOOKUP.put(settings.getKey(), settings) == null, "Settings key needs to be unique");
            }
        }

        Settings(String str) {
            this.key = str;
        }

        public String getKey() {
            return this.key;
        }
    }

    @Inject
    public TicketSalesConfigManagerImpl(Context context, ResidentOfferManager residentOfferManager) {
        this.appContext = context;
        this.residentOfferManager = residentOfferManager;
    }

    private SharedPreferences getSharedPreferences() {
        return SharedPreferenceUtility.getSharedPreferences(this.appContext);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public Collection<AgeGroup> getAgeGroups() {
        return this.residentOfferManager.getAgeGroups();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public int getDefaultNumberOfAdultTickets() {
        return this.residentOfferManager.isResidentOffersEnabled() ? getSharedPreferences().getInt(Settings.SETTINGS_DEFAULT_NUMBER_OF_ADULT_TICKETS.getKey(), 0) : getSharedPreferences().getInt(Settings.SETTINGS_DEFAULT_NUMBER_OF_ADULT_TICKETS.getKey(), 1);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public int getDefaultNumberOfAllAgesTicket() {
        return getSharedPreferences().getInt(Settings.SETTINGS_DEFAULT_NUMBER_OF_ALL_AGES_TICKETS.getKey(), 0);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public int getDefaultNumberOfChildTickets() {
        return getSharedPreferences().getInt(Settings.SETTINGS_DEFAULT_NUMBER_OF_CHILD_TICKETS.getKey(), 0);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public int getDefaultNumberOfDays() {
        return getSharedPreferences().getInt(Settings.SETTINGS_DEFAULT_NUMBER_OF_DAYS.getKey(), 0);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public int getDefaultNumberOfSeniorTickets() {
        return getSharedPreferences().getInt(Settings.SETTINGS_DEFAULT_NUMBER_OF_SENIOR_TICKETS.getKey(), 0);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public int getLowerBoundForAdultAge() {
        return getSharedPreferences().getInt(Settings.SETTINGS_LOWER_BOUND_FOR_ADULT_AGE.getKey(), DEFAULT_LOWER_BOUND_FOR_ADULT_AGE);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public String getLowerBoundForAdultHeightMeters() {
        return getSharedPreferences().getString(Settings.SETTINGS_LOWER_BOUND_FOR_ADULT_HEIGHT.getKey(), "1.4");
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public int getLowerBoundForAllAges() {
        return getSharedPreferences().getInt(Settings.SETTINGS_LOWER_BOUND_FOR_ALL_AGES.getKey(), 3);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public int getLowerBoundForChildAge() {
        return getSharedPreferences().getInt(Settings.SETTINGS_LOWER_BOUND_FOR_CHILD_AGE.getKey(), 3);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public String getLowerBoundForChildHeightMeters() {
        return getSharedPreferences().getString(Settings.SETTINGS_LOWER_BOUND_FOR_CHILD_HEIGHT.getKey(), DEFAULT_LOWER_BOUND_FOR_CHILD_HEIGHT_M);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public int getLowerBoundForSeniorAge() {
        return getSharedPreferences().getInt(Settings.SETTINGS_LOWER_BOUND_FOR_SENIOR_AGE.getKey(), DEFAULT_LOWER_BOUND_FOR_SENIOR_AGE);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public int getUpperBoundForChildAge() {
        return getSharedPreferences().getInt(Settings.SETTINGS_UPPER_BOUND_FOR_CHILD_AGE.getKey(), 9);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public String getUpperBoundForChildHeightMeters() {
        return getSharedPreferences().getString(Settings.SETTINGS_UPPER_BOUND_FOR_CHILD_HEIGHT.getKey(), "1.4");
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager
    public boolean isResidentOfferEnabled() {
        return this.residentOfferManager.isResidentOffersEnabled();
    }
}
