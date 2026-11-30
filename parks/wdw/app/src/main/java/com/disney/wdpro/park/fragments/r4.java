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
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.activities.CustomHeadersActivity;
import com.disney.wdpro.park.activities.DebugRemoteConfigurationActivity;
import com.disney.wdpro.park.activities.SettingsActivity;
import com.disney.wdpro.park.b7;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.park.views.preference.DatePickerPreference;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.park.z6;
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

/* JADX INFO: loaded from: classes22.dex */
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
    public AuthenticationManager authenticationManager;

    @Inject
    @Named(com.disney.wdpro.park.n1.DASHBOARD_PROVIDER)
    public com.disney.wdpro.park.dashboard.i dashboardProvider;

    @Inject
    public com.disney.wdpro.park.settings.f dashboardSecretSettings;

    @Inject
    public com.disney.wdpro.dash.couchbase.m dbManager;

    @Inject
    public hn.a disneySqlite;

    @Inject
    public com.disney.wdpro.park.helpers.d eventWatcherHelper;

    @Inject
    public FakeLocationManager fakeLocationManager;

    @Inject
    public com.disney.wdpro.park.finder.b finderConfiguration;

    @Inject
    public com.disney.wdpro.facilityui.maps.r mapConfiguration;

    @Inject
    protected z80.b mapFeatureToggle;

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
            r4.this.U1(editable.toString().trim().toLowerCase());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean A2(Preference preference, Object obj) {
        this.secretConfig.f0((String) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean B2(EditTextPreference editTextPreference, Preference preference, Object obj) {
        String str = (String) obj;
        this.secretConfig.Z(str);
        b3(editTextPreference, z6.ip, str);
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean C2(EditTextPreference editTextPreference, Preference preference, Object obj) {
        String str = (String) obj;
        this.secretConfig.a0(str);
        b3(editTextPreference, z6.port, str);
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean D2(EditTextPreference editTextPreference, EditTextPreference editTextPreference2, Preference preference, Object obj) {
        boolean z = Boolean.parseBoolean(obj.toString());
        this.secretConfig.Y(z);
        editTextPreference.p0(z);
        editTextPreference2.p0(z);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean E2(EditTextPreference editTextPreference, Preference preference, Object obj) {
        String str = (String) obj;
        this.secretConfig.setLocalCouchbaseUrl(str);
        b3(editTextPreference, z6.couchbase_url, str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean F2(EditTextPreference editTextPreference, Preference preference, Object obj) {
        boolean z = Boolean.parseBoolean(obj.toString());
        this.secretConfig.setLocalCouchbaseEnabled(z);
        editTextPreference.p0(z);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean G2(Preference preference) {
        Intent intent = new Intent((Context) requireActivity(), (Class<?>) com.disney.wdpro.park.activities.l.class);
        intent.setFlags(268435456);
        startActivity(intent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean H2(Preference preference, Object obj) {
        String str = (String) obj;
        com.disney.wdpro.commons.utils.x.s(requireContext().getApplicationContext(), getString(z6.settings_couchbase_logging_level_key), str);
        ((com.disney.wdpro.park.o0) requireActivity().getApplication()).V();
        preference.A0(COUCHBASE_LOG_LEVELS.getOrDefault(str, "W"));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean I2(Preference preference, Object obj) {
        this.secretConfig.T((String) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean J2(Preference preference, Object obj) {
        this.secretConfig.setForceConnectivityInterceptorFailure(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean K2(Preference preference) {
        if (!this.authenticationManager.isUserAuthenticated()) {
            Toast.makeText((Context) requireActivity(), (CharSequence) "User not authenticated - please login first", 1).show();
            return true;
        }
        Toast.makeText((Context) requireActivity(), (CharSequence) "Fetching OneTrust token...", 0).show();
        this.oneTrustTokenApi.a(new Consumer() { // from class: com.disney.wdpro.park.fragments.d4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.z2((String) obj);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean L2(Preference preference, Object obj) {
        this.secretConfig.b0(obj.toString());
        preference.A0(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean M2(Preference preference, Object obj) {
        com.disney.wdpro.commons.utils.x.s(requireContext().getApplicationContext(), "APP_INSTANCE_ID", obj.toString());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h(getString(z6.settings_app_instance_id_change_message)).setTitle(getString(z6.settings_restart_app_title));
        aVar.setPositiveButton(z6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean N2(Preference preference, Object obj) {
        com.disney.wdpro.commons.utils.x.s(requireContext().getApplicationContext(), "vq_debug_key", obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean O2(Preference preference, Object obj) {
        this.secretConfig.J(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean P2(Preference preference, Object obj) {
        this.secretConfig.g0(com.disney.wdpro.analytics.n.a.valueOf(obj.toString()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Q2(Context context, Preference preference, Object obj) {
        com.disney.wdpro.commons.utils.x.n(context, getString(z6.settings_age_gating_fake_enabled_key), ((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean R2(Context context, ListPreference listPreference, Preference preference, Object obj) {
        String str = (String) obj;
        com.disney.wdpro.commons.utils.x.s(context, getString(z6.settings_age_gating_fake_status_key), str);
        listPreference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean S2(Context context, EditTextPreference editTextPreference, Preference preference, Object obj) {
        com.disney.wdpro.commons.utils.x.o(context, getString(z6.settings_age_gating_fake_age_lower_key), Integer.parseInt(obj.toString()));
        editTextPreference.A0(obj.toString());
        return true;
    }

    private Map<String, String> T1(List<ko.b.a> list) {
        final HashMap map = new HashMap();
        if (list != null) {
            list.forEach(new Consumer() { // from class: com.disney.wdpro.park.fragments.g4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ko.b.a aVar = (ko.b.a) obj;
                    map.put(aVar.a(), aVar.b());
                }
            });
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean T2(Context context, EditTextPreference editTextPreference, Preference preference, Object obj) {
        com.disney.wdpro.commons.utils.x.o(context, getString(z6.settings_age_gating_fake_age_upper_key), Integer.parseInt(obj.toString()));
        editTextPreference.A0(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U1(String str) {
        PreferenceScreen preferenceScreenO0 = o0();
        if (preferenceScreenO0 == null) {
            return;
        }
        boolean zIsEmpty = str.isEmpty();
        for (int i = 0; i < preferenceScreenO0.Q0(); i++) {
            PreferenceCategory preferenceCategoryP0 = preferenceScreenO0.P0(i);
            boolean z = true;
            if (preferenceCategoryP0 instanceof PreferenceCategory) {
                PreferenceCategory preferenceCategory = preferenceCategoryP0;
                int i2 = 0;
                for (int i3 = 0; i3 < preferenceCategory.Q0(); i3++) {
                    Preference preferenceP0 = preferenceCategory.P0(i3);
                    boolean z2 = zIsEmpty || V2(preferenceP0, str);
                    preferenceP0.E0(z2);
                    if (z2) {
                        i2++;
                    }
                }
                if (!zIsEmpty && i2 <= 0) {
                    z = false;
                }
                preferenceCategory.E0(z);
            } else {
                if (!zIsEmpty && !V2(preferenceCategoryP0, str)) {
                    z = false;
                }
                preferenceCategoryP0.E0(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean U2(Context context, ListPreference listPreference, Preference preference, Object obj) {
        String str = (String) obj;
        com.disney.wdpro.commons.utils.x.s(context, getString(z6.settings_age_gating_fake_error_code_key), str);
        if (str.isEmpty()) {
            str = "(none — use Status)";
        }
        listPreference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean V1(Preference preference, Object obj) {
        this.secretConfig.G(((Boolean) obj).booleanValue());
        return true;
    }

    private boolean V2(Preference preference, String str) {
        return (preference.E() != null ? preference.E().toString().toLowerCase() : "").contains(str) || (preference.C() != null ? preference.C().toString().toLowerCase() : "").contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean W1(Preference preference, Object obj) {
        this.secretConfig.K(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean X1(Preference preference, Object obj) {
        this.secretConfig.i0(((Boolean) obj).booleanValue());
        return true;
    }

    public static /* synthetic */ boolean Y0(Preference preference) {
        throw new RuntimeException("Crash on purpose using the secret settings!!!!!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Y1(Preference preference, Object obj) {
        this.secretConfig.c0(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h(getString(z6.settings_switch_remote_configuration_priority_launch_darkly_first_restart_message)).setTitle(getString(z6.settings_restart_app_title));
        aVar.setPositiveButton(z6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a2(Preference preference, Object obj) {
        this.secretConfig.R(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h("Please restart the app to complete the discovery search service change process.").setTitle(getString(z6.settings_restart_app_title));
        aVar.setPositiveButton(z6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    private void a3(Context context) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b2(Preference preference, Object obj) {
        this.secretConfig.S(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h(getString(z6.settings_flutter_search_restart_message)).setTitle(getString(z6.settings_restart_app_title));
        aVar.setPositiveButton(z6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    private void b3(EditTextPreference editTextPreference, int i, String str) {
        editTextPreference.D0(Html.fromHtml(String.format(getString(z6.preferences_template), getString(i), str), 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c2(Preference preference, Object obj) {
        this.secretConfig.h0(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h(getString(z6.settings_trip_explore_omnibus_restart_message)).setTitle(getString(z6.settings_restart_app_title));
        aVar.setPositiveButton(z6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    private void c3() {
        final Context applicationContext = requireContext().getApplicationContext();
        String[] strArr = {"VERIFIED", "SUPERVISED", "SUPERVISED_APPROVAL_PENDING", "SUPERVISED_APPROVAL_DENIED", "UNKNOWN"};
        String[] strArr2 = {"", String.valueOf(-1), String.valueOf(-9), String.valueOf(-5), String.valueOf(-4), String.valueOf(-7), String.valueOf(-2), String.valueOf(-6), String.valueOf(-10), String.valueOf(-3), String.valueOf(-8), String.valueOf(-100)};
        String[] strArr3 = {"(none — use Status)", "API_NOT_AVAILABLE", "APP_NOT_OWNED", "CANNOT_BIND_TO_SERVICE", "PLAY_SERVICES_NOT_FOUND", "PLAY_SERVICES_VERSION_OUTDATED", "PLAY_STORE_NOT_FOUND", "PLAY_STORE_VERSION_OUTDATED", "SDK_VERSION_OUTDATED", "NETWORK_ERROR", "CLIENT_TRANSIENT_ERROR", "INTERNAL_ERROR"};
        CheckBoxPreference checkBoxPreferenceY = y(getString(z6.settings_age_gating_fake_enabled_key));
        if (checkBoxPreferenceY != null) {
            checkBoxPreferenceY.L0(com.disney.wdpro.commons.utils.x.c(applicationContext, getString(z6.settings_age_gating_fake_enabled_key), false));
            checkBoxPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.h4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.Q2(applicationContext, preference, obj);
                }
            });
        }
        final ListPreference listPreferenceY = y(getString(z6.settings_age_gating_fake_status_key));
        if (listPreferenceY != null) {
            listPreferenceY.c1(strArr);
            listPreferenceY.d1(strArr);
            String strL = com.disney.wdpro.commons.utils.x.l(applicationContext, getString(z6.settings_age_gating_fake_status_key), "SUPERVISED");
            listPreferenceY.e1(strL);
            listPreferenceY.A0(strL);
            listPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.i4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.R2(applicationContext, listPreferenceY, preference, obj);
                }
            });
        }
        final EditTextPreference editTextPreferenceY = y(getString(z6.settings_age_gating_fake_age_lower_key));
        if (editTextPreferenceY != null) {
            int iH = com.disney.wdpro.commons.utils.x.h(applicationContext, getString(z6.settings_age_gating_fake_age_lower_key), 13);
            editTextPreferenceY.Z0(String.valueOf(iH));
            editTextPreferenceY.A0(String.valueOf(iH));
            editTextPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.j4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.S2(applicationContext, editTextPreferenceY, preference, obj);
                }
            });
        }
        final EditTextPreference editTextPreferenceY2 = y(getString(z6.settings_age_gating_fake_age_upper_key));
        if (editTextPreferenceY2 != null) {
            int iH2 = com.disney.wdpro.commons.utils.x.h(applicationContext, getString(z6.settings_age_gating_fake_age_upper_key), 15);
            editTextPreferenceY2.Z0(String.valueOf(iH2));
            editTextPreferenceY2.A0(String.valueOf(iH2));
            editTextPreferenceY2.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.k4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.T2(applicationContext, editTextPreferenceY2, preference, obj);
                }
            });
        }
        final ListPreference listPreferenceY2 = y(getString(z6.settings_age_gating_fake_error_code_key));
        if (listPreferenceY2 != null) {
            listPreferenceY2.c1(strArr3);
            listPreferenceY2.d1(strArr2);
            String strL2 = com.disney.wdpro.commons.utils.x.l(applicationContext, getString(z6.settings_age_gating_fake_error_code_key), "");
            listPreferenceY2.e1(strL2);
            if (strL2.isEmpty()) {
                strL2 = "(none — use Status)";
            }
            listPreferenceY2.A0(strL2);
            listPreferenceY2.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.l4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.U2(applicationContext, listPreferenceY2, preference, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean d2(Preference preference, Object obj) {
        this.secretConfig.setSoftLaunchEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    private void d3() {
        ListPreference listPreferenceY = y("appearance_preference");
        if (listPreferenceY != null) {
            listPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.v2
                public final boolean a(Preference preference, Object obj) {
                    return r4.t1(preference, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean e2(Preference preference, Object obj) {
        this.secretConfig.W(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean f2(Preference preference, Object obj) {
        this.secretConfig.H(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean g2(ListPreference listPreference, Preference preference, Object obj) {
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.h("Please restart the app to complete the environment change process.").setTitle(getString(z6.settings_restart_app_title));
        aVar.setPositiveButton(z6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        if (this.authenticationManager.isUserAuthenticated()) {
            this.authenticationManager.logout();
        }
        this.appSettings.b((String) obj);
        listPreference.A0(this.appSettings.f());
        W2();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean h2(Preference preference, Object obj) {
        this.secretConfig.setDisplayPropertyBoundsEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean i2(TreeMap treeMap, ListPreference listPreference, Preference preference, Object obj) {
        String str = (String) obj;
        ko.b bVar = (ko.b) treeMap.get(str);
        if (bVar != null) {
            this.apptentiveFeedbackHandler.c(str, T1(bVar.c()));
        }
        listPreference.A0((CharSequence) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean j2(ListPreference listPreference, Preference preference, Object obj) {
        int iIndexOf = com.google.common.collect.q1.l(LOG_LEVELS).indexOf(obj);
        yn.e.j(yn.e.k((String) obj));
        this.secretConfig.setLogLevel(iIndexOf);
        listPreference.A0((CharSequence) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean k2(Map map, ListPreference listPreference, Preference preference, Object obj) {
        FakeLocationManager.b bVar = (FakeLocationManager.b) map.get(obj);
        this.secretConfig.setLocationMock(bVar == null ? null : obj.toString());
        listPreference.A0(bVar == null ? "None" : bVar.c());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean l2(Preference preference, Object obj) {
        this.dashboardSecretSettings.g((String) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean m2(Preference preference, Object obj) {
        this.mapFeatureToggle.b(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean n2(Preference preference, Object obj) {
        this.secretConfig.d0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean o2(com.disney.wdpro.commons.x xVar, DatePickerPreference datePickerPreference, Preference preference, Object obj) {
        String string;
        Calendar calendar = (Calendar) obj;
        if (xVar.L(calendar.getTimeInMillis())) {
            this.secretConfig.e0(null);
            string = getString(z6.time_machine_disabled);
        } else {
            this.secretConfig.e0(calendar);
            string = getString(z6.commerce_sellable_on_date, new Object[]{xVar.p().format(calendar.getTime())});
        }
        datePickerPreference.A0(string);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean p2(Preference preference, Object obj) {
        this.secretConfig.V(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean q2(Preference preference, Object obj) {
        this.secretConfig.X(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean r2(Preference preference, Object obj) {
        this.secretConfig.P(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean s2(Preference preference, Object obj) {
        this.secretConfig.Q(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    public static /* synthetic */ boolean t1(Preference preference, Object obj) {
        int i;
        String str = (String) obj;
        str.getClass();
        if (str.equals(e1.STATUS_BAR_TEXT_STYLE_DARK)) {
            i = 2;
        } else {
            i = !str.equals(e1.STATUS_BAR_TEXT_STYLE_LIGHT) ? -1 : 1;
        }
        androidx.appcompat.app.g.N(i);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean t2(Preference preference) {
        a3(requireActivity());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean u2(Preference preference, Object obj) {
        this.secretConfig.setCustomHeaderEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean v2(Preference preference) {
        startActivity(new Intent((Context) requireActivity(), (Class<?>) CustomHeadersActivity.class));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean w2(Preference preference, Object obj) {
        this.secretConfig.O(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean x2(Preference preference) {
        startActivity(new Intent((Context) requireActivity(), (Class<?>) DebugRemoteConfigurationActivity.class));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean y2(Preference preference) {
        bn.b activity = getActivity();
        if (!(activity instanceof bn.b)) {
            return true;
        }
        com.disney.wdpro.commons.n nVar = this.parkAppConfiguration;
        activity.navigate((String) null, CheckInAndWulSettingsActivity.newNavigationEntry(activity, nVar != null ? nVar.h() : ""));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z2(String str) {
        if (str == null) {
            Toast.makeText((Context) requireActivity(), (CharSequence) "FAILED: Token was null (see logs)", 1).show();
        } else {
            str.substring(0, Math.min(50, str.length()));
            Toast.makeText((Context) requireActivity(), (CharSequence) "SUCCESS! Token fetched (see logs)", 1).show();
        }
    }

    public void E(Preference preference) {
        if (!(preference instanceof DatePickerPreference)) {
            super.E(preference);
            return;
        }
        u40.a aVarR0 = u40.a.r0(preference.r());
        aVarR0.setTargetFragment(this, 0);
        aVarR0.show(getParentFragmentManager(), "DatePickerDialog");
    }

    protected String[] R1(String... strArr) {
        ArrayList arrayListL = com.google.common.collect.q1.l(strArr);
        arrayListL.addAll(this.appSettings.d());
        return (String[]) arrayListL.toArray(new String[0]);
    }

    protected void S1() {
        if (this.dbManager.f()) {
            Toast.makeText(requireContext(), z6.settings_clean_data_base_error, 1).show();
        } else {
            this.dbManager.d();
        }
    }

    protected void W2() {
        S1();
    }

    void X2() {
        ListPreference listPreferenceY = y(getString(z6.settings_adobe_track_key));
        if (listPreferenceY != null) {
            listPreferenceY.c1(com.disney.wdpro.analytics.n.a.asArrayOfString());
            listPreferenceY.d1(com.disney.wdpro.analytics.n.a.asArrayOfString());
            listPreferenceY.f1(this.secretConfig.getTrackingOption().ordinal());
            listPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.e4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.P2(preference, obj);
                }
            });
        }
    }

    protected void Y2(String str, com.disney.wdpro.commons.settings.f.b bVar, Preference.c cVar) {
        Z2(str, bVar, cVar, false);
    }

    protected void Z2(String str, com.disney.wdpro.commons.settings.f.b bVar, Preference.c cVar, boolean z) {
        ListPreference listPreferenceY = y(str);
        if (listPreferenceY != null) {
            String[] strArr = (String[]) com.disney.wdpro.commons.settings.f.b.getStateNames().toArray(new String[0]);
            listPreferenceY.p0(true);
            listPreferenceY.c1(strArr);
            listPreferenceY.d1(strArr);
            if (bVar == null) {
                bVar = com.disney.wdpro.commons.settings.f.b.REMOTE_CONFIG;
            }
            if (z) {
                listPreferenceY.A0(bVar.name());
            }
            listPreferenceY.f1(bVar.ordinal());
            listPreferenceY.x0(cVar);
        }
    }

    public void onAttach(Context context) {
        dagger.android.support.a.b(this);
        super/*androidx.fragment.app.Fragment*/.onAttach(context);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(x6.fragment_settings, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(v6.settings_preference_container);
        frameLayout.addView(super.onCreateView(layoutInflater, frameLayout, bundle));
        ((EditText) viewInflate.findViewById(v6.settings_search_bar)).addTextChangedListener(new a());
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        d3();
    }

    public void s0(Bundle bundle, String str) {
        String string;
        boolean z;
        String string2 = getString(z6.settings_launches_until_show);
        String string3 = getString(z6.settings_days_until_show);
        SharedPreferences sharedPreferencesL = m0().l();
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
        A0(b7.settings, str);
        EditTextPreference editTextPreferenceY = y(string2);
        if (editTextPreferenceY != null) {
            editTextPreferenceY.Y0(new EditTextPreference.a() { // from class: com.disney.wdpro.park.fragments.g3
                public final void a(EditText editText) {
                    editText.setInputType(2);
                }
            });
        }
        EditTextPreference editTextPreferenceY2 = y(string3);
        if (editTextPreferenceY2 != null) {
            editTextPreferenceY2.Y0(new EditTextPreference.a() { // from class: com.disney.wdpro.park.fragments.o2
                public final void a(EditText editText) {
                    editText.setInputType(2);
                }
            });
        }
        final ListPreference listPreferenceY = y(getString(z6.settings_target_environment_key));
        if (listPreferenceY != null) {
            String[] strArrR1 = R1(new String[0]);
            listPreferenceY.c1(strArrR1);
            listPreferenceY.d1(strArrR1);
            listPreferenceY.f1(Arrays.asList(strArrR1).indexOf(this.appSettings.f()));
            listPreferenceY.A0(this.appSettings.f());
            listPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.a3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.g2(listPreferenceY, preference, obj);
                }
            });
        }
        Preference preferenceA = m0().a(getString(z6.baidu_map_version_key));
        if (preferenceA != null && this.mapUtils.isPresent()) {
            preferenceA.A0(this.mapUtils.get().a());
        }
        Preference preferenceA2 = m0().a(getString(z6.baidu_map_tile_version_key));
        if (preferenceA2 != null) {
            preferenceA2.A0(this.mapConfiguration.getTileMapVersion());
        }
        Preference preferenceA3 = m0().a(getString(z6.settings_force_crash_key));
        if (preferenceA3 != null) {
            preferenceA3.y0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.m3
                public final boolean a(Preference preference) {
                    return r4.Y0(preference);
                }
            });
        }
        Preference preferenceA4 = m0().a(getString(z6.settings_onetrust_token_test_key));
        if (preferenceA4 != null) {
            preferenceA4.y0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.w3
                public final boolean a(Preference preference) {
                    return this.a.K2(preference);
                }
            });
        }
        EditTextPreference editTextPreferenceY3 = y(getString(z6.settings_reachability_url_key));
        if (editTextPreferenceY3 != null) {
            editTextPreferenceY3.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.x3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.L2(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceY4 = y(getString(z6.settings_app_instance_id_key));
        if (editTextPreferenceY4 != null) {
            editTextPreferenceY4.A0(this.appInstanceIdProvider.getAppId());
            editTextPreferenceY4.Z0(this.appInstanceIdProvider.getAppId());
            editTextPreferenceY4.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.y3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.M2(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceY5 = y(getString(z6.settings_user_swid_key));
        if (editTextPreferenceY5 != null) {
            if (this.authenticationManager.isUserAuthenticated()) {
                editTextPreferenceY5.A0(this.authenticationManager.getUserSwid());
                editTextPreferenceY5.Z0(this.authenticationManager.getUserSwid());
            } else {
                editTextPreferenceY5.A0(getString(z6.settings_no_swid_available_string));
                editTextPreferenceY5.Z0(getString(z6.settings_no_swid_available_string));
            }
        }
        EditTextPreference editTextPreferenceY6 = y(getString(z6.settings_vq_debug_key));
        if (editTextPreferenceY6 != null) {
            editTextPreferenceY6.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.z3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.N2(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY = y(getString(z6.settings_branch_io_key));
        if (checkBoxPreferenceY != null) {
            checkBoxPreferenceY.L0(this.secretConfig.getBranchIoTestEnabled());
            checkBoxPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.a4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.O2(preference, obj);
                }
            });
        }
        X2();
        CheckBoxPreference checkBoxPreferenceY2 = y(getString(z6.settings_adobe_assurance_key));
        if (checkBoxPreferenceY2 != null) {
            checkBoxPreferenceY2.L0(this.secretConfig.getAdobeAssuranceEnabled());
            checkBoxPreferenceY2.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.b4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.V1(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY3 = y(getString(z6.settings_content_square_toggle_key));
        if (checkBoxPreferenceY3 != null) {
            checkBoxPreferenceY3.L0(this.secretConfig.getContentSquareEnabled());
            checkBoxPreferenceY3.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.r3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.W1(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY4 = y(getString(z6.settings_vendo_couchbase_toggle_key));
        if (checkBoxPreferenceY4 != null) {
            checkBoxPreferenceY4.L0(this.secretConfig.getVendoFromCouchbase());
            checkBoxPreferenceY4.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.c4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.X1(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY5 = y(getString(z6.settings_switch_remote_configuration_priority_launch_darkly_first_key));
        if (checkBoxPreferenceY5 != null) {
            checkBoxPreferenceY5.L0(this.secretConfig.getSwitchRemoteConfigurationPriorityLaunchDarklyFirst());
            checkBoxPreferenceY5.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.m4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.Y1(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY6 = y(getString(z6.settings_discovery_search_service_toggle_key));
        if (checkBoxPreferenceY6 != null) {
            checkBoxPreferenceY6.L0(this.secretConfig.getDiscoverySearchServiceEnabled());
            checkBoxPreferenceY6.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.n4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.a2(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY7 = y(getString(z6.settings_flutter_search_toggle_key));
        if (checkBoxPreferenceY7 != null) {
            checkBoxPreferenceY7.L0(this.secretConfig.getFlutterSearchEnabled());
            checkBoxPreferenceY7.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.o4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.b2(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY8 = y(getString(z6.settings_trip_explore_omnibus_toggle_key));
        if (checkBoxPreferenceY8 != null) {
            checkBoxPreferenceY8.L0(this.secretConfig.getTripExploreOmnibusEnabled());
            checkBoxPreferenceY8.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.p4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.c2(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY9 = y(getString(z6.settings_use_softlaunch_key));
        if (checkBoxPreferenceY9 != null) {
            checkBoxPreferenceY9.L0(this.secretConfig.getSoftLaunchEnabled());
            checkBoxPreferenceY9.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.q4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.d2(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY10 = y(getString(z6.settings_prod_c_key));
        if (checkBoxPreferenceY10 != null) {
            checkBoxPreferenceY10.L0(this.secretConfig.getProdCEnabled());
            checkBoxPreferenceY10.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.l2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.e2(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY11 = y(getString(z6.settings_aep_logs_key));
        if (checkBoxPreferenceY11 != null) {
            checkBoxPreferenceY11.L0(this.secretConfig.getAepLogsEnabled());
            checkBoxPreferenceY11.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.m2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.f2(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY12 = y(getString(z6.settings_display_property_bounds_key));
        if (checkBoxPreferenceY12 != null) {
            checkBoxPreferenceY12.L0(this.secretConfig.getDisplayPropertyBoundsEnabled());
            checkBoxPreferenceY12.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.n2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.h2(preference, obj);
                }
            });
        }
        final ListPreference listPreferenceY2 = y(getString(z6.settings_apptentive));
        if (listPreferenceY2 != null) {
            Map<String, List<ko.b>> mapE = this.eventWatcherHelper.e();
            final TreeMap treeMap = new TreeMap();
            mapE.values().forEach(new Consumer() { // from class: com.disney.wdpro.park.fragments.p2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((List) obj).forEach(new Consumer() { // from class: com.disney.wdpro.park.fragments.f4
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj2) {
                            ko.b bVar = (ko.b) obj2;
                            treeMap.put((bVar.a() == null || bVar.a().isEmpty()) ? bVar.b() : bVar.a(), bVar);
                        }
                    });
                }
            });
            this.apptentiveFeedbackHandler.a(requireActivity().getApplication());
            String[] strArr = (String[]) treeMap.keySet().toArray(new String[0]);
            listPreferenceY2.c1(strArr);
            listPreferenceY2.d1(strArr);
            listPreferenceY2.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.q2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.i2(treeMap, listPreferenceY2, preference, obj);
                }
            });
        }
        ListPreference listPreferenceY3 = y(getString(z6.settings_debug_start_clustering_at_key));
        if (listPreferenceY3 != null) {
            String[] strArr2 = {"14", "15", "16", "17", "18", "19", "20"};
            listPreferenceY3.c1(strArr2);
            listPreferenceY3.d1(strArr2);
            for (int i3 = 0; i3 < 7; i3++) {
                if (strArr2[i3].equals(String.valueOf(this.mapConfiguration.getClusterZoom()))) {
                    listPreferenceY3.f1(i3);
                    break;
                }
            }
        }
        final ListPreference listPreferenceY4 = y(getString(z6.settings_debug_loglevel_key));
        if (listPreferenceY4 != null) {
            String[] strArr3 = LOG_LEVELS;
            listPreferenceY4.c1(strArr3);
            listPreferenceY4.d1(strArr3);
            listPreferenceY4.f1(this.secretConfig.getLogLevel());
            listPreferenceY4.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.r2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.j2(listPreferenceY4, preference, obj);
                }
            });
        }
        final ListPreference listPreferenceY5 = y(getString(z6.settings_location_mock_key));
        if (listPreferenceY5 != null) {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("None", null);
            linkedHashMap.putAll(this.fakeLocationManager.g());
            String[] strArr4 = (String[]) linkedHashMap.keySet().toArray(new String[linkedHashMap.size()]);
            String[] strArr5 = new String[strArr4.length];
            int iIndexOf = com.google.common.collect.q1.l(strArr4).indexOf(this.secretConfig.getLocationMock());
            Iterator it = linkedHashMap.entrySet().iterator();
            int i4 = 0;
            while (it.hasNext()) {
                FakeLocationManager.b bVar = (FakeLocationManager.b) ((Map.Entry) it.next()).getValue();
                strArr5[i4] = bVar == null ? "None" : bVar.c();
                i4++;
            }
            FakeLocationManager.b bVar2 = (FakeLocationManager.b) linkedHashMap.get(this.secretConfig.getLocationMock());
            listPreferenceY5.A0(bVar2 != null ? bVar2.c() : "None");
            listPreferenceY5.d1(strArr4);
            listPreferenceY5.c1(strArr5);
            listPreferenceY5.f1(Math.max(iIndexOf, 0));
            listPreferenceY5.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.s2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.k2(linkedHashMap, listPreferenceY5, preference, obj);
                }
            });
        }
        ListPreference listPreferenceY6 = y(getString(z6.settings_dashboard_reload_key));
        if (listPreferenceY6 != null) {
            listPreferenceY6.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.t2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.l2(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY13 = y(getString(z6.settings_google_maps_enabled_key));
        if (checkBoxPreferenceY13 != null) {
            checkBoxPreferenceY13.L0(this.mapFeatureToggle.a());
            checkBoxPreferenceY13.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.u2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.m2(preference, obj);
                }
            });
        }
        if (y(getString(z6.settings_commerce_feature_key)) != null) {
            CheckBoxPreference checkBoxPreferenceY14 = y(getString(z6.settings_commerce_screenshot_key));
            if (checkBoxPreferenceY14 != null) {
                checkBoxPreferenceY14.p0(true);
                checkBoxPreferenceY14.L0(this.secretConfig.getTicketSalesScreenshotEnabled());
                checkBoxPreferenceY14.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.w2
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.n2(preference, obj);
                    }
                });
            }
            DatePickerPreference datePickerPreferenceY = y(getString(z6.settings_commerce_time_machine_key));
            if (datePickerPreferenceY instanceof DatePickerPreference) {
                final DatePickerPreference datePickerPreference = datePickerPreferenceY;
                Calendar calendarB = this.secretConfig.B();
                final com.disney.wdpro.commons.x xVar = new com.disney.wdpro.commons.x(TimeZone.getTimeZone(ZULU_TIMEZONE_ID), Locale.US);
                if (calendarB == null) {
                    string = getString(z6.time_machine_disabled);
                } else {
                    datePickerPreference.X0(calendarB, calendarB.getTimeZone());
                    string = getString(z6.commerce_sellable_on_date, new Object[]{xVar.p().format(calendarB.getTime())});
                }
                datePickerPreference.A0(string);
                datePickerPreference.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.x2
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.o2(xVar, datePickerPreference, preference, obj);
                    }
                });
            }
            CheckBoxPreference checkBoxPreferenceY15 = y(getString(z6.settings_commerce_new_relic_analytics_key));
            if (checkBoxPreferenceY15 != null) {
                checkBoxPreferenceY15.p0(true);
                checkBoxPreferenceY15.L0(this.secretConfig.getNewRelicAnalyticsTrackerEnabled());
                checkBoxPreferenceY15.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.y2
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.p2(preference, obj);
                    }
                });
            }
        }
        CheckBoxPreference checkBoxPreferenceY16 = y(getString(z6.settings_profile_screen_recording_key));
        if (checkBoxPreferenceY16 != null) {
            checkBoxPreferenceY16.L0(this.secretConfig.getProfileScreenRecordingEnabled());
            checkBoxPreferenceY16.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.z2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.q2(preference, obj);
                }
            });
        }
        Y2(getString(z6.settings_dine_booking_override_key), this.secretConfig.getDineBookingState(), new Preference.c() { // from class: com.disney.wdpro.park.fragments.b3
            public final boolean a(Preference preference, Object obj) {
                return this.a.r2(preference, obj);
            }
        });
        Y2(getString(z6.settings_dine_mods_override_key), this.secretConfig.getDineModsState(), new Preference.c() { // from class: com.disney.wdpro.park.fragments.c3
            public final boolean a(Preference preference, Object obj) {
                return this.a.s2(preference, obj);
            }
        });
        Preference preferenceY = y(getString(z6.settings_restart_app_key));
        if (preferenceY != null) {
            preferenceY.y0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.d3
                public final boolean a(Preference preference) {
                    return this.a.t2(preference);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY17 = y(getString(z6.settings_enable_custom_headers));
        if (checkBoxPreferenceY17 != null) {
            this.secretConfig.setCustomHeaderEnabled(checkBoxPreferenceY17.K0());
            checkBoxPreferenceY17.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.e3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.u2(preference, obj);
                }
            });
        }
        Preference preferenceY2 = y(getString(z6.settings_custom_headers));
        if (preferenceY2 != null) {
            preferenceY2.y0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.f3
                public final boolean a(Preference preference) {
                    return this.a.v2(preference);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY18 = y(getString(z6.settings_enable_debug_remote_configurations));
        if (checkBoxPreferenceY18 != null) {
            this.secretConfig.O(checkBoxPreferenceY18.K0());
            checkBoxPreferenceY18.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.h3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.w2(preference, obj);
                }
            });
        }
        Preference preferenceY3 = y(getString(z6.settings_debug_remote_configurations));
        if (preferenceY3 != null) {
            preferenceY3.y0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.i3
                public final boolean a(Preference preference) {
                    return this.a.x2(preference);
                }
            });
        }
        Preference preferenceY4 = y(getString(z6.settings_dine_check_in_wul_settings_key));
        if (preferenceY4 != null) {
            preferenceY4.y0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.j3
                public final boolean a(Preference preference) {
                    return this.a.y2(preference);
                }
            });
        }
        EditTextPreference editTextPreferenceY7 = y(getString(z6.settings_dine_time_machine_header_key));
        if (editTextPreferenceY7 != null) {
            editTextPreferenceY7.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.k3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.A2(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY19 = y(getString(z6.settings_proxy_enabled_key));
        final EditTextPreference editTextPreference = (EditTextPreference) y(getString(z6.settings_proxy_ip_key));
        final EditTextPreference editTextPreference2 = (EditTextPreference) y(getString(z6.proxy_port));
        if (checkBoxPreferenceY19 != null && editTextPreference != null && editTextPreference2 != null && preferenceY != null) {
            editTextPreference.p0(checkBoxPreferenceY19.K0());
            b3(editTextPreference, z6.ip, this.secretConfig.getProxyIp());
            editTextPreference2.p0(checkBoxPreferenceY19.K0());
            b3(editTextPreference2, z6.port, this.secretConfig.getProxyPort());
            editTextPreference.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.l3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.B2(editTextPreference, preference, obj);
                }
            });
            editTextPreference2.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.n3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.C2(editTextPreference2, preference, obj);
                }
            });
            checkBoxPreferenceY19.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.o3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.D2(editTextPreference, editTextPreference2, preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY20 = y(getString(z6.settings_local_couchbase_enabled_key));
        final EditTextPreference editTextPreference3 = (EditTextPreference) y(getString(z6.settings_couchbase_url_key));
        if (checkBoxPreferenceY20 != null && editTextPreference3 != null && preferenceY != null) {
            editTextPreference3.o0(this.secretConfig.getLocalCouchbaseUrl());
            editTextPreference3.Z0(this.secretConfig.getLocalCouchbaseUrl());
            editTextPreference3.p0(checkBoxPreferenceY20.K0());
            b3(editTextPreference3, z6.couchbase_url, this.secretConfig.getLocalCouchbaseUrl());
            editTextPreference3.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.p3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.E2(editTextPreference3, preference, obj);
                }
            });
            checkBoxPreferenceY20.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.q3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.F2(editTextPreference3, preference, obj);
                }
            });
        }
        Preference preferenceA5 = m0().a(getString(z6.settings_deeplink_launcher_key));
        if (preferenceA5 != null) {
            preferenceA5.y0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.s3
                public final boolean a(Preference preference) {
                    return this.a.G2(preference);
                }
            });
        }
        ListPreference listPreferenceY7 = y(getString(z6.settings_couchbase_logging_level_key));
        if (listPreferenceY7 != null) {
            Map<String, String> map = COUCHBASE_LOG_LEVELS;
            listPreferenceY7.d1((CharSequence[]) map.keySet().toArray(new String[0]));
            listPreferenceY7.c1((CharSequence[]) map.values().toArray(new String[0]));
            String strL = com.disney.wdpro.commons.utils.x.l(requireContext().getApplicationContext(), getString(z6.settings_couchbase_logging_level_key), LogLevel.WARNING.toString());
            listPreferenceY7.e1(strL);
            listPreferenceY7.A0(map.getOrDefault(strL, "W"));
            listPreferenceY7.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.t3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.H2(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceY8 = y(getString(z6.settings_shuri_dashboard_order_key));
        if (editTextPreferenceY8 != null) {
            editTextPreferenceY8.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.u3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.I2(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceY9 = y(getString(z6.settings_last_event_sent_key));
        if (editTextPreferenceY9 != null) {
            String strE = com.disney.wdpro.commons.utils.x.e(requireContext().getApplicationContext(), "LAST_EVENT_SENT", "");
            editTextPreferenceY9.A0(strE);
            editTextPreferenceY9.Z0(strE);
        }
        CheckBoxPreference checkBoxPreferenceY21 = y(getString(z6.settings_force_interceptor_failure_key));
        if (checkBoxPreferenceY21 != null) {
            checkBoxPreferenceY21.L0(this.secretConfig.getForceConnectivityInterceptorFailure());
            checkBoxPreferenceY21.x0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.v3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.J2(preference, obj);
                }
            });
        }
        c3();
    }
}
