package com.disney.wdpro.park.fragments;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.preference.CheckBoxPreference;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceScreen;
import com.couchbase.lite.LogLevel;
import com.disney.wdpro.commons.monitor.FakeLocationManager;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.activities.CustomHeadersActivity;
import com.disney.wdpro.park.activities.DebugRemoteConfigurationActivity;
import com.disney.wdpro.park.activities.SettingsActivity;
import com.disney.wdpro.park.c7;
import com.disney.wdpro.park.views.preference.DatePickerPreference;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.function.Consumer;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class r4 extends androidx.preference.g {
    private static final String LOCATION_MOCK_NONE = "None";
    public static final String ZULU_TIMEZONE_ID = "Zulu";

    @Inject
    public com.disney.wdpro.park.analytics.i appInstanceIdProvider;

    @Inject
    public com.disney.wdpro.commons.settings.b appSettings;

    @Inject
    public com.disney.wdpro.park.analytics.j apptentiveFeedbackHandler;

    @Inject
    public com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @Inject
    @Named(com.disney.wdpro.park.n1.DASHBOARD_PROVIDER)
    public com.disney.wdpro.park.dashboard.i dashboardProvider;

    @Inject
    public com.disney.wdpro.park.settings.f dashboardSecretSettings;

    @Inject
    public com.disney.wdpro.dash.couchbase.m dbManager;

    @Inject
    public pm.a disneySqlite;

    @Inject
    public com.disney.wdpro.park.helpers.d eventWatcherHelper;

    @Inject
    public FakeLocationManager fakeLocationManager;

    @Inject
    public com.disney.wdpro.park.finder.b finderConfiguration;

    @Inject
    public com.disney.wdpro.facilityui.maps.r mapConfiguration;

    @Inject
    protected z70.b mapFeatureToggle;

    @Inject
    public Optional<com.disney.wdpro.dash.couchbase.n> mapUtils;

    @Inject
    public com.disney.wdpro.park.onetrust.l oneTrustTokenApi;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public com.disney.wdpro.park.settings.u secretConfig;
    private static final String[] LOG_LEVELS = {"VERBOSE", "DEBUG", "INFO", "WARN", "ERROR", "ASSERT"};
    private static final Map<String, String> COUCHBASE_LOG_LEVELS = com.disney.wdpro.park.activities.n.a(new Map.Entry[]{new AbstractMap.SimpleEntry(LogLevel.DEBUG.toString(), "Debug"), new AbstractMap.SimpleEntry(LogLevel.VERBOSE.toString(), "Verbose"), new AbstractMap.SimpleEntry(LogLevel.INFO.toString(), "Info"), new AbstractMap.SimpleEntry(LogLevel.WARNING.toString(), "Warning"), new AbstractMap.SimpleEntry(LogLevel.ERROR.toString(), "Error"), new AbstractMap.SimpleEntry(LogLevel.NONE.toString(), "None")});

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            r4.this.filterPreferences(editable.toString().trim().toLowerCase());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static /* synthetic */ boolean F0(Preference preference, Object obj) {
        int i;
        String str = (String) obj;
        str.getClass();
        if (str.equals(e1.STATUS_BAR_TEXT_STYLE_DARK)) {
            i = 2;
        } else {
            i = !str.equals(e1.STATUS_BAR_TEXT_STYLE_LIGHT) ? -1 : 1;
        }
        androidx.appcompat.app.g.P(i);
        return true;
    }

    private Map<String, String> createExtraContextMapFromList(List<un.b.a> list) {
        final HashMap map = new HashMap();
        if (list != null) {
            list.forEach(new Consumer() { // from class: com.disney.wdpro.park.fragments.g4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    un.b.a aVar = (un.b.a) obj;
                    map.put(aVar.a(), aVar.b());
                }
            });
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filterPreferences(String str) {
        PreferenceScreen preferenceScreen = getPreferenceScreen();
        if (preferenceScreen == null) {
            return;
        }
        boolean zIsEmpty = str.isEmpty();
        for (int i = 0; i < preferenceScreen.O0(); i++) {
            PreferenceCategory preferenceCategoryN0 = preferenceScreen.N0(i);
            boolean z = true;
            if (preferenceCategoryN0 instanceof PreferenceCategory) {
                PreferenceCategory preferenceCategory = preferenceCategoryN0;
                int i2 = 0;
                for (int i3 = 0; i3 < preferenceCategory.O0(); i3++) {
                    Preference preferenceN0 = preferenceCategory.N0(i3);
                    boolean z2 = zIsEmpty || matchesQuery(preferenceN0, str);
                    preferenceN0.C0(z2);
                    if (z2) {
                        i2++;
                    }
                }
                if (!zIsEmpty && i2 <= 0) {
                    z = false;
                }
                preferenceCategory.C0(z);
            } else {
                if (!zIsEmpty && !matchesQuery(preferenceCategoryN0, str)) {
                    z = false;
                }
                preferenceCategoryN0.C0(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$10(Preference preference, Object obj) {
        this.secretConfig.setAdobeAssuranceEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$11(Preference preference, Object obj) {
        this.secretConfig.setContentSquareEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$12(Preference preference, Object obj) {
        this.secretConfig.setVendoFromCouchbase(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$13(Preference preference, Object obj) {
        this.secretConfig.setSwitchRemoteConfigurationPriorityLaunchDarklyFirst(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h(getString(a7.settings_switch_remote_configuration_priority_launch_darkly_first_restart_message)).setTitle(getString(a7.settings_restart_app_title));
        aVar.setPositiveButton(a7.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$14(Preference preference, Object obj) {
        this.secretConfig.setDiscoverySearchServiceEnabled(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h("Please restart the app to complete the discovery search service change process.").setTitle(getString(a7.settings_restart_app_title));
        aVar.setPositiveButton(a7.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$15(Preference preference, Object obj) {
        this.secretConfig.setFlutterSearchEnabled(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h(getString(a7.settings_flutter_search_restart_message)).setTitle(getString(a7.settings_restart_app_title));
        aVar.setPositiveButton(a7.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$16(Preference preference, Object obj) {
        this.secretConfig.setTripExploreOmnibusEnabled(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h(getString(a7.settings_trip_explore_omnibus_restart_message)).setTitle(getString(a7.settings_restart_app_title));
        aVar.setPositiveButton(a7.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$17(Preference preference, Object obj) {
        this.secretConfig.setSoftLaunchEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$18(Preference preference, Object obj) {
        this.secretConfig.setProdCEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$19(Preference preference, Object obj) {
        this.secretConfig.setAepLogsEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$2(ListPreference listPreference, Preference preference, Object obj) {
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h("Please restart the app to complete the environment change process.").setTitle(getString(a7.settings_restart_app_title));
        aVar.setPositiveButton(a7.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        if (this.authenticationManager.isUserAuthenticated()) {
            this.authenticationManager.logout();
        }
        this.appSettings.b((String) obj);
        listPreference.y0(this.appSettings.f());
        onEnvironmentChanged();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$20(Preference preference, Object obj) {
        this.secretConfig.setDisplayPropertyBoundsEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$23(TreeMap treeMap, ListPreference listPreference, Preference preference, Object obj) {
        String str = (String) obj;
        un.b bVar = (un.b) treeMap.get(str);
        if (bVar != null) {
            this.apptentiveFeedbackHandler.c(str, createExtraContextMapFromList(bVar.c()));
        }
        listPreference.y0((CharSequence) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$24(ListPreference listPreference, Preference preference, Object obj) {
        int iIndexOf = com.google.common.collect.n1.l(LOG_LEVELS).indexOf(obj);
        gn.e.j(gn.e.k((String) obj));
        this.secretConfig.setLogLevel(iIndexOf);
        listPreference.y0((CharSequence) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$25(Map map, ListPreference listPreference, Preference preference, Object obj) {
        FakeLocationManager.b bVar = (FakeLocationManager.b) map.get(obj);
        this.secretConfig.setLocationMock(bVar == null ? null : obj.toString());
        listPreference.y0(bVar == null ? "None" : bVar.c());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$26(Preference preference, Object obj) {
        this.dashboardSecretSettings.g((String) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$27(Preference preference, Object obj) {
        this.mapFeatureToggle.b(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$28(Preference preference, Object obj) {
        this.secretConfig.setTicketSalesScreenshotEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$29(com.disney.wdpro.commons.x xVar, DatePickerPreference datePickerPreference, Preference preference, Object obj) {
        String string;
        Calendar calendar = (Calendar) obj;
        if (xVar.L(calendar.getTimeInMillis())) {
            this.secretConfig.setTicketSalesSellableOnDate(null);
            string = getString(a7.time_machine_disabled);
        } else {
            this.secretConfig.setTicketSalesSellableOnDate(calendar);
            string = getString(a7.commerce_sellable_on_date, new Object[]{xVar.p().format(calendar.getTime())});
        }
        datePickerPreference.y0(string);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$30(Preference preference, Object obj) {
        this.secretConfig.setNewRelicAnalyticsTrackerEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$31(Preference preference, Object obj) {
        this.secretConfig.setProfileScreenRecordingEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$32(Preference preference, Object obj) {
        this.secretConfig.setDineBookingState(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$33(Preference preference, Object obj) {
        this.secretConfig.setDineModsState(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$34(Preference preference) {
        restartApp(requireActivity());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$35(Preference preference, Object obj) {
        this.secretConfig.setCustomHeaderEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$36(Preference preference) {
        startActivity(new Intent((Context) requireActivity(), (Class<?>) CustomHeadersActivity.class));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$37(Preference preference, Object obj) {
        this.secretConfig.setDebugRemoteConfigurationsEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$38(Preference preference) {
        startActivity(new Intent((Context) requireActivity(), (Class<?>) DebugRemoteConfigurationActivity.class));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$39(Preference preference) {
        im.b activity = getActivity();
        if (!(activity instanceof im.b)) {
            return true;
        }
        com.disney.wdpro.commons.n nVar = this.parkAppConfiguration;
        activity.navigate((String) null, CheckInAndWulSettingsActivity.newNavigationEntry(activity, nVar != null ? nVar.h() : ""));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreatePreferences$4(String str) {
        if (str == null) {
            Toast.makeText((Context) requireActivity(), (CharSequence) "FAILED: Token was null (see logs)", 1).show();
        } else {
            str.substring(0, Math.min(50, str.length()));
            Toast.makeText((Context) requireActivity(), (CharSequence) "SUCCESS! Token fetched (see logs)", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$40(Preference preference, Object obj) {
        this.secretConfig.setTimeMachineHeader((String) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$41(EditTextPreference editTextPreference, Preference preference, Object obj) {
        String str = (String) obj;
        this.secretConfig.setProxyIp(str);
        setPreferencesTexts(editTextPreference, a7.ip, str);
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$42(EditTextPreference editTextPreference, Preference preference, Object obj) {
        String str = (String) obj;
        this.secretConfig.setProxyPort(str);
        setPreferencesTexts(editTextPreference, a7.port, str);
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$43(EditTextPreference editTextPreference, EditTextPreference editTextPreference2, Preference preference, Object obj) {
        boolean z = Boolean.parseBoolean(obj.toString());
        this.secretConfig.setProxyEnabled(z);
        editTextPreference.o0(z);
        editTextPreference2.o0(z);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$44(EditTextPreference editTextPreference, Preference preference, Object obj) {
        String str = (String) obj;
        this.secretConfig.setLocalCouchbaseUrl(str);
        setPreferencesTexts(editTextPreference, a7.couchbase_url, str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$45(EditTextPreference editTextPreference, Preference preference, Object obj) {
        boolean z = Boolean.parseBoolean(obj.toString());
        this.secretConfig.setLocalCouchbaseEnabled(z);
        editTextPreference.o0(z);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$46(Preference preference) {
        Intent intent = new Intent((Context) requireActivity(), (Class<?>) com.disney.wdpro.park.activities.l.class);
        intent.setFlags(268435456);
        startActivity(intent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$47(Preference preference, Object obj) {
        String str = (String) obj;
        com.disney.wdpro.commons.utils.x.s(requireContext().getApplicationContext(), getString(a7.settings_couchbase_logging_level_key), str);
        ((com.disney.wdpro.park.o0) requireActivity().getApplication()).P();
        preference.y0(COUCHBASE_LOG_LEVELS.getOrDefault(str, "W"));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$48(Preference preference, Object obj) {
        this.secretConfig.setForceShuriMinAppVersion((String) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$49(Preference preference, Object obj) {
        this.secretConfig.setForceConnectivityInterceptorFailure(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$5(Preference preference) {
        if (!this.authenticationManager.isUserAuthenticated()) {
            Toast.makeText((Context) requireActivity(), (CharSequence) "User not authenticated - please login first", 1).show();
            return true;
        }
        Toast.makeText((Context) requireActivity(), (CharSequence) "Fetching OneTrust token...", 0).show();
        this.oneTrustTokenApi.a(new Consumer() { // from class: com.disney.wdpro.park.fragments.d4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$onCreatePreferences$4((String) obj);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$6(Preference preference, Object obj) {
        this.secretConfig.setReachabilityUrl(obj.toString());
        preference.y0(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$7(Preference preference, Object obj) {
        com.disney.wdpro.commons.utils.x.s(requireContext().getApplicationContext(), "APP_INSTANCE_ID", obj.toString());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h(getString(a7.settings_app_instance_id_change_message)).setTitle(getString(a7.settings_restart_app_title));
        aVar.setPositiveButton(a7.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$8(Preference preference, Object obj) {
        com.disney.wdpro.commons.utils.x.s(requireContext().getApplicationContext(), "vq_debug_key", obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreatePreferences$9(Preference preference, Object obj) {
        this.secretConfig.setBranchIoTestEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$populateAnalyticsTrackingPreference$51(Preference preference, Object obj) {
        this.secretConfig.setTrackingOption(com.disney.wdpro.analytics.n.a.valueOf(obj.toString()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setupAgeGatingPreferences$52(Context context, Preference preference, Object obj) {
        com.disney.wdpro.commons.utils.x.n(context, getString(a7.settings_age_gating_fake_enabled_key), ((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setupAgeGatingPreferences$53(Context context, ListPreference listPreference, Preference preference, Object obj) {
        String str = (String) obj;
        com.disney.wdpro.commons.utils.x.s(context, getString(a7.settings_age_gating_fake_status_key), str);
        listPreference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setupAgeGatingPreferences$54(Context context, EditTextPreference editTextPreference, Preference preference, Object obj) {
        com.disney.wdpro.commons.utils.x.o(context, getString(a7.settings_age_gating_fake_age_lower_key), Integer.parseInt(obj.toString()));
        editTextPreference.y0(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setupAgeGatingPreferences$55(Context context, EditTextPreference editTextPreference, Preference preference, Object obj) {
        com.disney.wdpro.commons.utils.x.o(context, getString(a7.settings_age_gating_fake_age_upper_key), Integer.parseInt(obj.toString()));
        editTextPreference.y0(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setupAgeGatingPreferences$56(Context context, ListPreference listPreference, Preference preference, Object obj) {
        String str = (String) obj;
        com.disney.wdpro.commons.utils.x.s(context, getString(a7.settings_age_gating_fake_error_code_key), str);
        if (str.isEmpty()) {
            str = "(none — use Status)";
        }
        listPreference.y0(str);
        return true;
    }

    public static /* synthetic */ boolean m0(Preference preference) {
        throw new RuntimeException("Crash on purpose using the secret settings!!!!!");
    }

    private boolean matchesQuery(Preference preference, String str) {
        return (preference.E() != null ? preference.E().toString().toLowerCase() : "").contains(str) || (preference.C() != null ? preference.C().toString().toLowerCase() : "").contains(str);
    }

    private void restartApp(Context context) {
        Intent intent = new Intent(context, (Class<?>) SettingsActivity.class);
        intent.setFlags(335544320);
        if (context instanceof Activity) {
            context.startActivity(intent);
        }
        try {
            System.exit(0);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void setPreferencesTexts(EditTextPreference editTextPreference, int i, String str) {
        editTextPreference.B0(Html.fromHtml(String.format(getString(a7.preferences_template), getString(i), str), 0));
    }

    private void setupAgeGatingPreferences() {
        final Context applicationContext = requireContext().getApplicationContext();
        String[] strArr = {"VERIFIED", "SUPERVISED", "SUPERVISED_APPROVAL_PENDING", "SUPERVISED_APPROVAL_DENIED", "UNKNOWN"};
        String[] strArr2 = {"", String.valueOf(-1), String.valueOf(-9), String.valueOf(-5), String.valueOf(-4), String.valueOf(-7), String.valueOf(-2), String.valueOf(-6), String.valueOf(-10), String.valueOf(-3), String.valueOf(-8), String.valueOf(-100)};
        String[] strArr3 = {"(none — use Status)", "API_NOT_AVAILABLE", "APP_NOT_OWNED", "CANNOT_BIND_TO_SERVICE", "PLAY_SERVICES_NOT_FOUND", "PLAY_SERVICES_VERSION_OUTDATED", "PLAY_STORE_NOT_FOUND", "PLAY_STORE_VERSION_OUTDATED", "SDK_VERSION_OUTDATED", "NETWORK_ERROR", "CLIENT_TRANSIENT_ERROR", "INTERNAL_ERROR"};
        CheckBoxPreference checkBoxPreferenceFindPreference = findPreference(getString(a7.settings_age_gating_fake_enabled_key));
        if (checkBoxPreferenceFindPreference != null) {
            checkBoxPreferenceFindPreference.J0(com.disney.wdpro.commons.utils.x.c(applicationContext, getString(a7.settings_age_gating_fake_enabled_key), false));
            checkBoxPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.h4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$setupAgeGatingPreferences$52(applicationContext, preference, obj);
                }
            });
        }
        final ListPreference listPreferenceFindPreference = findPreference(getString(a7.settings_age_gating_fake_status_key));
        if (listPreferenceFindPreference != null) {
            listPreferenceFindPreference.a1(strArr);
            listPreferenceFindPreference.b1(strArr);
            String strL = com.disney.wdpro.commons.utils.x.l(applicationContext, getString(a7.settings_age_gating_fake_status_key), "SUPERVISED");
            listPreferenceFindPreference.c1(strL);
            listPreferenceFindPreference.y0(strL);
            listPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.i4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$setupAgeGatingPreferences$53(applicationContext, listPreferenceFindPreference, preference, obj);
                }
            });
        }
        final EditTextPreference editTextPreferenceFindPreference = findPreference(getString(a7.settings_age_gating_fake_age_lower_key));
        if (editTextPreferenceFindPreference != null) {
            int iH = com.disney.wdpro.commons.utils.x.h(applicationContext, getString(a7.settings_age_gating_fake_age_lower_key), 13);
            editTextPreferenceFindPreference.X0(String.valueOf(iH));
            editTextPreferenceFindPreference.y0(String.valueOf(iH));
            editTextPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.j4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$setupAgeGatingPreferences$54(applicationContext, editTextPreferenceFindPreference, preference, obj);
                }
            });
        }
        final EditTextPreference editTextPreferenceFindPreference2 = findPreference(getString(a7.settings_age_gating_fake_age_upper_key));
        if (editTextPreferenceFindPreference2 != null) {
            int iH2 = com.disney.wdpro.commons.utils.x.h(applicationContext, getString(a7.settings_age_gating_fake_age_upper_key), 15);
            editTextPreferenceFindPreference2.X0(String.valueOf(iH2));
            editTextPreferenceFindPreference2.y0(String.valueOf(iH2));
            editTextPreferenceFindPreference2.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.k4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$setupAgeGatingPreferences$55(applicationContext, editTextPreferenceFindPreference2, preference, obj);
                }
            });
        }
        final ListPreference listPreferenceFindPreference2 = findPreference(getString(a7.settings_age_gating_fake_error_code_key));
        if (listPreferenceFindPreference2 != null) {
            listPreferenceFindPreference2.a1(strArr3);
            listPreferenceFindPreference2.b1(strArr2);
            String strL2 = com.disney.wdpro.commons.utils.x.l(applicationContext, getString(a7.settings_age_gating_fake_error_code_key), "");
            listPreferenceFindPreference2.c1(strL2);
            if (strL2.isEmpty()) {
                strL2 = "(none — use Status)";
            }
            listPreferenceFindPreference2.y0(strL2);
            listPreferenceFindPreference2.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.l4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$setupAgeGatingPreferences$56(applicationContext, listPreferenceFindPreference2, preference, obj);
                }
            });
        }
    }

    private void setupAppearancePreference() {
        ListPreference listPreferenceFindPreference = findPreference("appearance_preference");
        if (listPreferenceFindPreference != null) {
            listPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.v2
                public final boolean a(Preference preference, Object obj) {
                    return r4.F0(preference, obj);
                }
            });
        }
    }

    protected String[] availableEnvironments(String... strArr) {
        ArrayList arrayListL = com.google.common.collect.n1.l(strArr);
        arrayListL.addAll(this.appSettings.d());
        return (String[]) arrayListL.toArray(new String[0]);
    }

    protected void clearDatabases() {
        if (this.dbManager.f()) {
            Toast.makeText(requireContext(), a7.settings_clean_data_base_error, 1).show();
        } else {
            this.dbManager.d();
        }
    }

    public void onAttach(Context context) {
        dagger.android.support.a.b(this);
        super/*androidx.fragment.app.Fragment*/.onAttach(context);
    }

    public void onCreatePreferences(Bundle bundle, String str) {
        String string;
        boolean z;
        String string2 = getString(a7.settings_launches_until_show);
        String string3 = getString(a7.settings_days_until_show);
        SharedPreferences sharedPreferencesL = getPreferenceManager().l();
        if (sharedPreferencesL != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesL.edit();
            if (sharedPreferencesL.contains(string2)) {
                try {
                    int i = sharedPreferencesL.getInt(string2, 0);
                    editorEdit.remove(string2);
                    editorEdit.putString(string2, String.valueOf(i));
                    z = true;
                } catch (ClassCastException unused) {
                    z = false;
                }
            } else {
                z = false;
            }
            if (sharedPreferencesL.contains(string3)) {
                try {
                    int i2 = sharedPreferencesL.getInt(string3, 9);
                    editorEdit.remove(string3);
                    editorEdit.putString(string3, String.valueOf(i2));
                    z = true;
                } catch (ClassCastException unused2) {
                }
            }
            if (z) {
                editorEdit.commit();
            }
        }
        setPreferencesFromResource(c7.settings, str);
        EditTextPreference editTextPreferenceFindPreference = findPreference(string2);
        if (editTextPreferenceFindPreference != null) {
            editTextPreferenceFindPreference.W0(new EditTextPreference.a() { // from class: com.disney.wdpro.park.fragments.g3
                public final void a(EditText editText) {
                    editText.setInputType(2);
                }
            });
        }
        EditTextPreference editTextPreferenceFindPreference2 = findPreference(string3);
        if (editTextPreferenceFindPreference2 != null) {
            editTextPreferenceFindPreference2.W0(new EditTextPreference.a() { // from class: com.disney.wdpro.park.fragments.o2
                public final void a(EditText editText) {
                    editText.setInputType(2);
                }
            });
        }
        final ListPreference listPreferenceFindPreference = findPreference(getString(a7.settings_target_environment_key));
        if (listPreferenceFindPreference != null) {
            String[] strArrAvailableEnvironments = availableEnvironments(new String[0]);
            listPreferenceFindPreference.a1(strArrAvailableEnvironments);
            listPreferenceFindPreference.b1(strArrAvailableEnvironments);
            listPreferenceFindPreference.d1(Arrays.asList(strArrAvailableEnvironments).indexOf(this.appSettings.f()));
            listPreferenceFindPreference.y0(this.appSettings.f());
            listPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.a3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$2(listPreferenceFindPreference, preference, obj);
                }
            });
        }
        Preference preferenceA = getPreferenceManager().a(getString(a7.baidu_map_version_key));
        if (preferenceA != null && this.mapUtils.isPresent()) {
            preferenceA.y0(this.mapUtils.get().a());
        }
        Preference preferenceA2 = getPreferenceManager().a(getString(a7.baidu_map_tile_version_key));
        if (preferenceA2 != null) {
            preferenceA2.y0(this.mapConfiguration.getTileMapVersion());
        }
        Preference preferenceA3 = getPreferenceManager().a(getString(a7.settings_force_crash_key));
        if (preferenceA3 != null) {
            preferenceA3.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.m3
                public final boolean a(Preference preference) {
                    return r4.m0(preference);
                }
            });
        }
        Preference preferenceA4 = getPreferenceManager().a(getString(a7.settings_onetrust_token_test_key));
        if (preferenceA4 != null) {
            preferenceA4.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.w3
                public final boolean a(Preference preference) {
                    return this.a.lambda$onCreatePreferences$5(preference);
                }
            });
        }
        EditTextPreference editTextPreferenceFindPreference3 = findPreference(getString(a7.settings_reachability_url_key));
        if (editTextPreferenceFindPreference3 != null) {
            editTextPreferenceFindPreference3.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.x3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$6(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceFindPreference4 = findPreference(getString(a7.settings_app_instance_id_key));
        if (editTextPreferenceFindPreference4 != null) {
            editTextPreferenceFindPreference4.y0(this.appInstanceIdProvider.getAppId());
            editTextPreferenceFindPreference4.X0(this.appInstanceIdProvider.getAppId());
            editTextPreferenceFindPreference4.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.y3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$7(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceFindPreference5 = findPreference(getString(a7.settings_user_swid_key));
        if (editTextPreferenceFindPreference5 != null) {
            if (this.authenticationManager.isUserAuthenticated()) {
                editTextPreferenceFindPreference5.y0(this.authenticationManager.getUserSwid());
                editTextPreferenceFindPreference5.X0(this.authenticationManager.getUserSwid());
            } else {
                editTextPreferenceFindPreference5.y0(getString(a7.settings_no_swid_available_string));
                editTextPreferenceFindPreference5.X0(getString(a7.settings_no_swid_available_string));
            }
        }
        EditTextPreference editTextPreferenceFindPreference6 = findPreference(getString(a7.settings_vq_debug_key));
        if (editTextPreferenceFindPreference6 != null) {
            editTextPreferenceFindPreference6.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.z3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$8(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference = findPreference(getString(a7.settings_branch_io_key));
        if (checkBoxPreferenceFindPreference != null) {
            checkBoxPreferenceFindPreference.J0(this.secretConfig.getBranchIoTestEnabled());
            checkBoxPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.a4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$9(preference, obj);
                }
            });
        }
        populateAnalyticsTrackingPreference();
        CheckBoxPreference checkBoxPreferenceFindPreference2 = findPreference(getString(a7.settings_adobe_assurance_key));
        if (checkBoxPreferenceFindPreference2 != null) {
            checkBoxPreferenceFindPreference2.J0(this.secretConfig.getAdobeAssuranceEnabled());
            checkBoxPreferenceFindPreference2.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.b4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$10(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference3 = findPreference(getString(a7.settings_content_square_toggle_key));
        if (checkBoxPreferenceFindPreference3 != null) {
            checkBoxPreferenceFindPreference3.J0(this.secretConfig.getContentSquareEnabled());
            checkBoxPreferenceFindPreference3.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.r3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$11(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference4 = findPreference(getString(a7.settings_vendo_couchbase_toggle_key));
        if (checkBoxPreferenceFindPreference4 != null) {
            checkBoxPreferenceFindPreference4.J0(this.secretConfig.getVendoFromCouchbase());
            checkBoxPreferenceFindPreference4.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.c4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$12(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference5 = findPreference(getString(a7.settings_switch_remote_configuration_priority_launch_darkly_first_key));
        if (checkBoxPreferenceFindPreference5 != null) {
            checkBoxPreferenceFindPreference5.J0(this.secretConfig.getSwitchRemoteConfigurationPriorityLaunchDarklyFirst());
            checkBoxPreferenceFindPreference5.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.m4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$13(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference6 = findPreference(getString(a7.settings_discovery_search_service_toggle_key));
        if (checkBoxPreferenceFindPreference6 != null) {
            checkBoxPreferenceFindPreference6.J0(this.secretConfig.getDiscoverySearchServiceEnabled());
            checkBoxPreferenceFindPreference6.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.n4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$14(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference7 = findPreference(getString(a7.settings_flutter_search_toggle_key));
        if (checkBoxPreferenceFindPreference7 != null) {
            checkBoxPreferenceFindPreference7.J0(this.secretConfig.getFlutterSearchEnabled());
            checkBoxPreferenceFindPreference7.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.o4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$15(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference8 = findPreference(getString(a7.settings_trip_explore_omnibus_toggle_key));
        if (checkBoxPreferenceFindPreference8 != null) {
            checkBoxPreferenceFindPreference8.J0(this.secretConfig.getTripExploreOmnibusEnabled());
            checkBoxPreferenceFindPreference8.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.p4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$16(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference9 = findPreference(getString(a7.settings_use_softlaunch_key));
        if (checkBoxPreferenceFindPreference9 != null) {
            checkBoxPreferenceFindPreference9.J0(this.secretConfig.getSoftLaunchEnabled());
            checkBoxPreferenceFindPreference9.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.q4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$17(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference10 = findPreference(getString(a7.settings_prod_c_key));
        if (checkBoxPreferenceFindPreference10 != null) {
            checkBoxPreferenceFindPreference10.J0(this.secretConfig.getProdCEnabled());
            checkBoxPreferenceFindPreference10.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.l2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$18(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference11 = findPreference(getString(a7.settings_aep_logs_key));
        if (checkBoxPreferenceFindPreference11 != null) {
            checkBoxPreferenceFindPreference11.J0(this.secretConfig.getAepLogsEnabled());
            checkBoxPreferenceFindPreference11.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.m2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$19(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference12 = findPreference(getString(a7.settings_display_property_bounds_key));
        if (checkBoxPreferenceFindPreference12 != null) {
            checkBoxPreferenceFindPreference12.J0(this.secretConfig.getDisplayPropertyBoundsEnabled());
            checkBoxPreferenceFindPreference12.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.n2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$20(preference, obj);
                }
            });
        }
        final ListPreference listPreferenceFindPreference2 = findPreference(getString(a7.settings_apptentive));
        if (listPreferenceFindPreference2 != null) {
            Map<String, List<un.b>> mapE = this.eventWatcherHelper.e();
            final TreeMap treeMap = new TreeMap();
            mapE.values().forEach(new Consumer() { // from class: com.disney.wdpro.park.fragments.p2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((List) obj).forEach(new Consumer() { // from class: com.disney.wdpro.park.fragments.f4
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj2) {
                            un.b bVar = (un.b) obj2;
                            treeMap.put((bVar.a() == null || bVar.a().isEmpty()) ? bVar.b() : bVar.a(), bVar);
                        }
                    });
                }
            });
            this.apptentiveFeedbackHandler.a(requireActivity().getApplication());
            String[] strArr = (String[]) treeMap.keySet().toArray(new String[0]);
            listPreferenceFindPreference2.a1(strArr);
            listPreferenceFindPreference2.b1(strArr);
            listPreferenceFindPreference2.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.q2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$23(treeMap, listPreferenceFindPreference2, preference, obj);
                }
            });
        }
        ListPreference listPreferenceFindPreference3 = findPreference(getString(a7.settings_debug_start_clustering_at_key));
        if (listPreferenceFindPreference3 != null) {
            String[] strArr2 = {"14", "15", "16", "17", "18", "19", "20"};
            listPreferenceFindPreference3.a1(strArr2);
            listPreferenceFindPreference3.b1(strArr2);
            for (int i3 = 0; i3 < 7; i3++) {
                if (strArr2[i3].equals(String.valueOf(this.mapConfiguration.getClusterZoom()))) {
                    listPreferenceFindPreference3.d1(i3);
                    break;
                }
            }
        }
        final ListPreference listPreferenceFindPreference4 = findPreference(getString(a7.settings_debug_loglevel_key));
        if (listPreferenceFindPreference4 != null) {
            String[] strArr3 = LOG_LEVELS;
            listPreferenceFindPreference4.a1(strArr3);
            listPreferenceFindPreference4.b1(strArr3);
            listPreferenceFindPreference4.d1(this.secretConfig.getLogLevel());
            listPreferenceFindPreference4.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.r2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$24(listPreferenceFindPreference4, preference, obj);
                }
            });
        }
        final ListPreference listPreferenceFindPreference5 = findPreference(getString(a7.settings_location_mock_key));
        if (listPreferenceFindPreference5 != null) {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("None", null);
            linkedHashMap.putAll(this.fakeLocationManager.g());
            String[] strArr4 = (String[]) linkedHashMap.keySet().toArray(new String[linkedHashMap.size()]);
            String[] strArr5 = new String[strArr4.length];
            int iIndexOf = com.google.common.collect.n1.l(strArr4).indexOf(this.secretConfig.getLocationMock());
            Iterator it = linkedHashMap.entrySet().iterator();
            int i4 = 0;
            while (it.hasNext()) {
                FakeLocationManager.b bVar = (FakeLocationManager.b) ((Map.Entry) it.next()).getValue();
                strArr5[i4] = bVar == null ? "None" : bVar.c();
                i4++;
            }
            FakeLocationManager.b bVar2 = (FakeLocationManager.b) linkedHashMap.get(this.secretConfig.getLocationMock());
            listPreferenceFindPreference5.y0(bVar2 != null ? bVar2.c() : "None");
            listPreferenceFindPreference5.b1(strArr4);
            listPreferenceFindPreference5.a1(strArr5);
            listPreferenceFindPreference5.d1(Math.max(iIndexOf, 0));
            listPreferenceFindPreference5.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.s2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$25(linkedHashMap, listPreferenceFindPreference5, preference, obj);
                }
            });
        }
        ListPreference listPreferenceFindPreference6 = findPreference(getString(a7.settings_dashboard_reload_key));
        if (listPreferenceFindPreference6 != null) {
            listPreferenceFindPreference6.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.t2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$26(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference13 = findPreference(getString(a7.settings_google_maps_enabled_key));
        if (checkBoxPreferenceFindPreference13 != null) {
            checkBoxPreferenceFindPreference13.J0(this.mapFeatureToggle.a());
            checkBoxPreferenceFindPreference13.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.u2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$27(preference, obj);
                }
            });
        }
        if (findPreference(getString(a7.settings_commerce_feature_key)) != null) {
            CheckBoxPreference checkBoxPreferenceFindPreference14 = findPreference(getString(a7.settings_commerce_screenshot_key));
            if (checkBoxPreferenceFindPreference14 != null) {
                checkBoxPreferenceFindPreference14.o0(true);
                checkBoxPreferenceFindPreference14.J0(this.secretConfig.getTicketSalesScreenshotEnabled());
                checkBoxPreferenceFindPreference14.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.w2
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.lambda$onCreatePreferences$28(preference, obj);
                    }
                });
            }
            DatePickerPreference datePickerPreferenceFindPreference = findPreference(getString(a7.settings_commerce_time_machine_key));
            if (datePickerPreferenceFindPreference instanceof DatePickerPreference) {
                final DatePickerPreference datePickerPreference = datePickerPreferenceFindPreference;
                Calendar ticketSalesSellableOnDate = this.secretConfig.getTicketSalesSellableOnDate();
                final com.disney.wdpro.commons.x xVar = new com.disney.wdpro.commons.x(TimeZone.getTimeZone(ZULU_TIMEZONE_ID), Locale.US);
                if (ticketSalesSellableOnDate == null) {
                    string = getString(a7.time_machine_disabled);
                } else {
                    datePickerPreference.V0(ticketSalesSellableOnDate, ticketSalesSellableOnDate.getTimeZone());
                    string = getString(a7.commerce_sellable_on_date, new Object[]{xVar.p().format(ticketSalesSellableOnDate.getTime())});
                }
                datePickerPreference.y0(string);
                datePickerPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.x2
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.lambda$onCreatePreferences$29(xVar, datePickerPreference, preference, obj);
                    }
                });
            }
            CheckBoxPreference checkBoxPreferenceFindPreference15 = findPreference(getString(a7.settings_commerce_new_relic_analytics_key));
            if (checkBoxPreferenceFindPreference15 != null) {
                checkBoxPreferenceFindPreference15.o0(true);
                checkBoxPreferenceFindPreference15.J0(this.secretConfig.getNewRelicAnalyticsTrackerEnabled());
                checkBoxPreferenceFindPreference15.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.y2
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.lambda$onCreatePreferences$30(preference, obj);
                    }
                });
            }
        }
        CheckBoxPreference checkBoxPreferenceFindPreference16 = findPreference(getString(a7.settings_profile_screen_recording_key));
        if (checkBoxPreferenceFindPreference16 != null) {
            checkBoxPreferenceFindPreference16.J0(this.secretConfig.getProfileScreenRecordingEnabled());
            checkBoxPreferenceFindPreference16.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.z2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$31(preference, obj);
                }
            });
        }
        populateRemoteConfigListPreference(getString(a7.settings_dine_booking_override_key), this.secretConfig.getDineBookingState(), new Preference.c() { // from class: com.disney.wdpro.park.fragments.b3
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$onCreatePreferences$32(preference, obj);
            }
        });
        populateRemoteConfigListPreference(getString(a7.settings_dine_mods_override_key), this.secretConfig.getDineModsState(), new Preference.c() { // from class: com.disney.wdpro.park.fragments.c3
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$onCreatePreferences$33(preference, obj);
            }
        });
        Preference preferenceFindPreference = findPreference(getString(a7.settings_restart_app_key));
        if (preferenceFindPreference != null) {
            preferenceFindPreference.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.d3
                public final boolean a(Preference preference) {
                    return this.a.lambda$onCreatePreferences$34(preference);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference17 = findPreference(getString(a7.settings_enable_custom_headers));
        if (checkBoxPreferenceFindPreference17 != null) {
            this.secretConfig.setCustomHeaderEnabled(checkBoxPreferenceFindPreference17.I0());
            checkBoxPreferenceFindPreference17.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.e3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$35(preference, obj);
                }
            });
        }
        Preference preferenceFindPreference2 = findPreference(getString(a7.settings_custom_headers));
        if (preferenceFindPreference2 != null) {
            preferenceFindPreference2.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.f3
                public final boolean a(Preference preference) {
                    return this.a.lambda$onCreatePreferences$36(preference);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference18 = findPreference(getString(a7.settings_enable_debug_remote_configurations));
        if (checkBoxPreferenceFindPreference18 != null) {
            this.secretConfig.setDebugRemoteConfigurationsEnabled(checkBoxPreferenceFindPreference18.I0());
            checkBoxPreferenceFindPreference18.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.h3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$37(preference, obj);
                }
            });
        }
        Preference preferenceFindPreference3 = findPreference(getString(a7.settings_debug_remote_configurations));
        if (preferenceFindPreference3 != null) {
            preferenceFindPreference3.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.i3
                public final boolean a(Preference preference) {
                    return this.a.lambda$onCreatePreferences$38(preference);
                }
            });
        }
        Preference preferenceFindPreference4 = findPreference(getString(a7.settings_dine_check_in_wul_settings_key));
        if (preferenceFindPreference4 != null) {
            preferenceFindPreference4.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.j3
                public final boolean a(Preference preference) {
                    return this.a.lambda$onCreatePreferences$39(preference);
                }
            });
        }
        EditTextPreference editTextPreferenceFindPreference7 = findPreference(getString(a7.settings_dine_time_machine_header_key));
        if (editTextPreferenceFindPreference7 != null) {
            editTextPreferenceFindPreference7.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.k3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$40(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference19 = findPreference(getString(a7.settings_proxy_enabled_key));
        final EditTextPreference editTextPreference = (EditTextPreference) findPreference(getString(a7.settings_proxy_ip_key));
        final EditTextPreference editTextPreference2 = (EditTextPreference) findPreference(getString(a7.proxy_port));
        if (checkBoxPreferenceFindPreference19 != null && editTextPreference != null && editTextPreference2 != null && preferenceFindPreference != null) {
            editTextPreference.o0(checkBoxPreferenceFindPreference19.I0());
            setPreferencesTexts(editTextPreference, a7.ip, this.secretConfig.getProxyIp());
            editTextPreference2.o0(checkBoxPreferenceFindPreference19.I0());
            setPreferencesTexts(editTextPreference2, a7.port, this.secretConfig.getProxyPort());
            editTextPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.l3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$41(editTextPreference, preference, obj);
                }
            });
            editTextPreference2.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.n3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$42(editTextPreference2, preference, obj);
                }
            });
            checkBoxPreferenceFindPreference19.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.o3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$43(editTextPreference, editTextPreference2, preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference20 = findPreference(getString(a7.settings_local_couchbase_enabled_key));
        final EditTextPreference editTextPreference3 = (EditTextPreference) findPreference(getString(a7.settings_couchbase_url_key));
        if (checkBoxPreferenceFindPreference20 != null && editTextPreference3 != null && preferenceFindPreference != null) {
            editTextPreference3.n0(this.secretConfig.getLocalCouchbaseUrl());
            editTextPreference3.X0(this.secretConfig.getLocalCouchbaseUrl());
            editTextPreference3.o0(checkBoxPreferenceFindPreference20.I0());
            setPreferencesTexts(editTextPreference3, a7.couchbase_url, this.secretConfig.getLocalCouchbaseUrl());
            editTextPreference3.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.p3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$44(editTextPreference3, preference, obj);
                }
            });
            checkBoxPreferenceFindPreference20.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.q3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$45(editTextPreference3, preference, obj);
                }
            });
        }
        Preference preferenceA5 = getPreferenceManager().a(getString(a7.settings_deeplink_launcher_key));
        if (preferenceA5 != null) {
            preferenceA5.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.s3
                public final boolean a(Preference preference) {
                    return this.a.lambda$onCreatePreferences$46(preference);
                }
            });
        }
        ListPreference listPreferenceFindPreference7 = findPreference(getString(a7.settings_couchbase_logging_level_key));
        if (listPreferenceFindPreference7 != null) {
            Map<String, String> map = COUCHBASE_LOG_LEVELS;
            listPreferenceFindPreference7.b1((CharSequence[]) map.keySet().toArray(new String[0]));
            listPreferenceFindPreference7.a1((CharSequence[]) map.values().toArray(new String[0]));
            String strL = com.disney.wdpro.commons.utils.x.l(requireContext().getApplicationContext(), getString(a7.settings_couchbase_logging_level_key), LogLevel.WARNING.toString());
            listPreferenceFindPreference7.c1(strL);
            listPreferenceFindPreference7.y0(map.getOrDefault(strL, "W"));
            listPreferenceFindPreference7.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.t3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$47(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceFindPreference8 = findPreference(getString(a7.settings_shuri_dashboard_order_key));
        if (editTextPreferenceFindPreference8 != null) {
            editTextPreferenceFindPreference8.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.u3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$48(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceFindPreference9 = findPreference(getString(a7.settings_last_event_sent_key));
        if (editTextPreferenceFindPreference9 != null) {
            String strE = com.disney.wdpro.commons.utils.x.e(requireContext().getApplicationContext(), "LAST_EVENT_SENT", "");
            editTextPreferenceFindPreference9.y0(strE);
            editTextPreferenceFindPreference9.X0(strE);
        }
        CheckBoxPreference checkBoxPreferenceFindPreference21 = findPreference(getString(a7.settings_force_interceptor_failure_key));
        if (checkBoxPreferenceFindPreference21 != null) {
            checkBoxPreferenceFindPreference21.J0(this.secretConfig.getForceConnectivityInterceptorFailure());
            checkBoxPreferenceFindPreference21.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.v3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreatePreferences$49(preference, obj);
                }
            });
        }
        setupAgeGatingPreferences();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(y6.fragment_settings, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(w6.settings_preference_container);
        frameLayout.addView(super.onCreateView(layoutInflater, frameLayout, bundle));
        ((EditText) viewInflate.findViewById(w6.settings_search_bar)).addTextChangedListener(new a());
        return viewInflate;
    }

    public void onDisplayPreferenceDialog(Preference preference) {
        if (!(preference instanceof DatePickerPreference)) {
            super.onDisplayPreferenceDialog(preference);
            return;
        }
        h40.a aVarB0 = h40.a.b0(preference.r());
        aVarB0.setTargetFragment(this, 0);
        aVarB0.show(getParentFragmentManager(), "DatePickerDialog");
    }

    protected void onEnvironmentChanged() {
        clearDatabases();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setupAppearancePreference();
    }

    void populateAnalyticsTrackingPreference() {
        ListPreference listPreferenceFindPreference = findPreference(getString(a7.settings_adobe_track_key));
        if (listPreferenceFindPreference != null) {
            listPreferenceFindPreference.a1(com.disney.wdpro.analytics.n.a.asArrayOfString());
            listPreferenceFindPreference.b1(com.disney.wdpro.analytics.n.a.asArrayOfString());
            listPreferenceFindPreference.d1(this.secretConfig.getTrackingOption().ordinal());
            listPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.e4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$populateAnalyticsTrackingPreference$51(preference, obj);
                }
            });
        }
    }

    protected void populateRemoteConfigListPreference(String str, com.disney.wdpro.commons.settings.f.b bVar, Preference.c cVar) {
        populateRemoteConfigListPreference(str, bVar, cVar, false);
    }

    protected void populateRemoteConfigListPreference(String str, com.disney.wdpro.commons.settings.f.b bVar, Preference.c cVar, boolean z) {
        ListPreference listPreferenceFindPreference = findPreference(str);
        if (listPreferenceFindPreference != null) {
            String[] strArr = (String[]) com.disney.wdpro.commons.settings.f.b.getStateNames().toArray(new String[0]);
            listPreferenceFindPreference.o0(true);
            listPreferenceFindPreference.a1(strArr);
            listPreferenceFindPreference.b1(strArr);
            if (bVar == null) {
                bVar = com.disney.wdpro.commons.settings.f.b.REMOTE_CONFIG;
            }
            if (z) {
                listPreferenceFindPreference.y0(bVar.name());
            }
            listPreferenceFindPreference.d1(bVar.ordinal());
            listPreferenceFindPreference.v0(cVar);
        }
    }

    protected void populateRemoteConfigListPreference(String str, String str2, List<String> list, Preference.c cVar) {
        ListPreference listPreferenceFindPreference = findPreference(str);
        if (listPreferenceFindPreference != null) {
            String[] strArr = (String[]) list.toArray(new String[0]);
            listPreferenceFindPreference.o0(true);
            listPreferenceFindPreference.a1(strArr);
            listPreferenceFindPreference.b1(strArr);
            listPreferenceFindPreference.d1(list.indexOf(str2));
            listPreferenceFindPreference.v0(cVar);
        }
    }
}
