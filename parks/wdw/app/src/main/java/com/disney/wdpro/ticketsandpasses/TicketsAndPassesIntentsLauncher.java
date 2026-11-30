package com.disney.wdpro.ticketsandpasses;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesReassignActivity;
import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesStaticBlockoutCalendarActivity;
import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity;
import com.google.common.base.p;
import com.google.common.collect.t1;
import java.io.Serializable;
import java.util.Calendar;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class TicketsAndPassesIntentsLauncher {

    public enum CalendarType {
        MONTH_CALENDAR,
        WEEK_CALENDAR,
        NONE
    }

    public static class HybridCalendarViewIntentBuilder {
        public static final String KEY_INTENT_EXTRA_WEBVIEW_TITLE = "KEY_INTENT_EXTRA_WEBVIEW_TITLE";
        public static final String KEY_INTENT_EXTRA_WEBVIEW_URL = "KEY_INTENT_EXTRA_WEBVIEW_URL";
        private Context context;
        private String title;
        private String url;

        public HybridCalendarViewIntentBuilder(Context context, String str, String str2) {
            this.context = context;
            this.url = str;
            this.title = str2;
        }

        public Intent build() {
            Intent intent = new Intent(this.context, (Class<?>) TicketsAndPassesStaticBlockoutCalendarActivity.class);
            intent.putExtra(KEY_INTENT_EXTRA_WEBVIEW_URL, this.url);
            intent.putExtra(KEY_INTENT_EXTRA_WEBVIEW_TITLE, this.title);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }
    }

    public static class MainViewActivityIntentBuilder {
        private final Context context;
        private boolean isAPRenewalAvailable;
        private boolean isAPSalesAvailable;
        private boolean isAPUpgradeAvailable;
        private boolean isDeleteAvailable;
        private boolean isFastPassEnabled;
        private boolean isLinkingSuccess;
        private boolean isPassReminderAvailable;
        private boolean isTicketCountAvailable;
        private boolean isTicketModificationAvailable;
        private boolean isTicketSalesAvailable;
        private boolean isTicketTransferAvailable;
        private p<Calendar> ticketsSellableOnDate = p.a();
        private Map<Entitlement.Type, CalendarType> calendarConfig = t1.s(Entitlement.Type.class);
        private Map<Entitlement.Type, PolicyType> policyConfig = t1.s(Entitlement.Type.class);

        public MainViewActivityIntentBuilder(Context context) {
            this.context = context;
        }

        public Intent build() {
            Intent intent = new Intent(this.context, (Class<?>) TicketsAndPassesViewActivity.class);
            intent.putExtra(TicketsAndPassesConstants.KEY_IS_TICKET_SALES_AVAILABLE, this.isTicketSalesAvailable);
            intent.putExtra(TicketsAndPassesConstants.TIME_MACHINE_DATE_OVERRIDE_HEADER_KEY, (Serializable) this.ticketsSellableOnDate);
            intent.putExtra(TicketsAndPassesConstants.KEY_IS_DELETE_FEATURE_AVAILABLE, this.isDeleteAvailable);
            intent.putExtra(TicketsAndPassesConstants.KEY_IS_TICKET_COUNT_AVAILABLE, this.isTicketCountAvailable);
            intent.putExtra(TicketsAndPassesConstants.KEY_IS_TICKET_TRANSFER_AVAILABLE, this.isTicketTransferAvailable);
            intent.putExtra(TicketsAndPassesConstants.KEY_IS_TICKET_MODIFICATION_AVAILABLE, this.isTicketModificationAvailable);
            intent.putExtra(TicketsAndPassesConstants.KEY_IS_PASS_REMINDER_AVAILABLE, this.isPassReminderAvailable);
            intent.putExtra(TicketsAndPassesConstants.KEY_IS_AP_RENEWAL_AVAILABLE, this.isAPRenewalAvailable);
            intent.putExtra(TicketsAndPassesConstants.KEY_CALENDAR_CONFIG, (EnumMap) this.calendarConfig);
            intent.putExtra(TicketsAndPassesConstants.KEY_POLICY_CONFIG, (EnumMap) this.policyConfig);
            intent.putExtra("isFastPassAvailable", this.isFastPassEnabled);
            intent.putExtra(TicketsAndPassesConstants.KEY_IS_AP_UPGRADE_AVAILABLE, this.isAPUpgradeAvailable);
            intent.putExtra(TicketsAndPassesConstants.KEY_IS_AP_SALES_AVAILABLE, this.isAPSalesAvailable);
            intent.putExtra("success", this.isLinkingSuccess);
            return intent;
        }

        public MainViewActivityIntentBuilder withAPRenewalFeature(boolean z) {
            this.isAPRenewalAvailable = z;
            return this;
        }

        public MainViewActivityIntentBuilder withAPSalesFeature(boolean z) {
            this.isAPSalesAvailable = z;
            return this;
        }

        public MainViewActivityIntentBuilder withAPUpgradeFeature(boolean z) {
            this.isAPUpgradeAvailable = z;
            return this;
        }

        public MainViewActivityIntentBuilder withCalendarConfig(Map<Entitlement.Type, CalendarType> map) {
            this.calendarConfig = map;
            return this;
        }

        public MainViewActivityIntentBuilder withDeleteFeature() {
            this.isDeleteAvailable = true;
            return this;
        }

        public MainViewActivityIntentBuilder withFastPassEnabled() {
            this.isFastPassEnabled = true;
            return this;
        }

        public MainViewActivityIntentBuilder withLinkingSuccessMessage() {
            this.isLinkingSuccess = true;
            return this;
        }

        public MainViewActivityIntentBuilder withPassReminderFeature() {
            this.isPassReminderAvailable = true;
            return this;
        }

        public MainViewActivityIntentBuilder withPolicyConfig(Map<Entitlement.Type, PolicyType> map) {
            this.policyConfig = map;
            return this;
        }

        public MainViewActivityIntentBuilder withTicketCountFeature() {
            this.isTicketCountAvailable = true;
            return this;
        }

        public MainViewActivityIntentBuilder withTicketModificationFeature() {
            this.isTicketModificationAvailable = true;
            return this;
        }

        public MainViewActivityIntentBuilder withTicketSalesAvailable(boolean z) {
            this.isTicketSalesAvailable = z;
            return this;
        }

        public MainViewActivityIntentBuilder withTicketTransferFeature() {
            this.isTicketTransferAvailable = true;
            return this;
        }

        public MainViewActivityIntentBuilder withTicketsSellableOnDate(p pVar) {
            this.ticketsSellableOnDate = pVar;
            return this;
        }
    }

    public enum PolicyType {
        NORMAL_POLICY,
        EXPANDABLE_LIST_POLICY,
        NONE
    }

    public static class ReassignActivityBuilder {
        private Context context;
        private Entitlement entitlement;

        public ReassignActivityBuilder(Context context, Entitlement entitlement) {
            this.context = context;
            this.entitlement = entitlement;
        }

        public Intent build() {
            Intent intent = new Intent(this.context, (Class<?>) TicketsAndPassesReassignActivity.class);
            intent.putExtra("entitlement", (Parcelable) this.entitlement);
            return intent;
        }
    }
}
