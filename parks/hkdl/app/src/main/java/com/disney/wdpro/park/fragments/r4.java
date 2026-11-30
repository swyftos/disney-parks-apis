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
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.activities.CustomHeadersActivity;
import com.disney.wdpro.park.activities.DebugRemoteConfigurationActivity;
import com.disney.wdpro.park.activities.SettingsActivity;
import com.disney.wdpro.park.views.preference.DatePickerPreference;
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
import w00.k6;
import w00.m6;
import w00.o6;
import w00.q6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class r4 extends androidx.preference.g {

    @Inject
    public com.disney.wdpro.park.analytics.i appInstanceIdProvider;

    @Inject
    public com.disney.wdpro.commons.settings.b appSettings;

    @Inject
    public com.disney.wdpro.park.analytics.j apptentiveFeedbackHandler;

    @Inject
    public AuthenticationManager authenticationManager;

    @Inject
    @Named("DashboardProvider")
    public m10.i dashboardProvider;

    @Inject
    public y20.f dashboardSecretSettings;

    @Inject
    public ep.m dbManager;

    @Inject
    public lp.a disneySqlite;

    @Inject
    public e20.d eventWatcherHelper;

    @Inject
    public FakeLocationManager fakeLocationManager;

    @Inject
    public b20.b finderConfiguration;

    @Inject
    public com.disney.wdpro.facilityui.maps.r mapConfiguration;

    @Inject
    protected o80.b mapFeatureToggle;

    @Inject
    public Optional<ep.p> mapUtils;

    @Inject
    public x20.l oneTrustTokenApi;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public y20.u secretConfig;
    private static final String[] LOG_LEVELS = {"VERBOSE", "DEBUG", "INFO", "WARN", "ERROR", "ASSERT"};
    private static final Map<String, String> COUCHBASE_LOG_LEVELS = com.disney.wdpro.park.activities.n.a(new Map.Entry[]{new AbstractMap.SimpleEntry(LogLevel.DEBUG.toString(), "Debug"), new AbstractMap.SimpleEntry(LogLevel.VERBOSE.toString(), "Verbose"), new AbstractMap.SimpleEntry(LogLevel.INFO.toString(), "Info"), new AbstractMap.SimpleEntry(LogLevel.WARNING.toString(), "Warning"), new AbstractMap.SimpleEntry(LogLevel.ERROR.toString(), "Error"), new AbstractMap.SimpleEntry(LogLevel.NONE.toString(), "None")});

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            r4.this.R3(editable.toString().trim().toLowerCase());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean A4(EditTextPreference editTextPreference, Preference preference, Object obj) {
        String str = (String) obj;
        this.secretConfig.u(str);
        X4(editTextPreference, o6.couchbase_url, str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean B4(EditTextPreference editTextPreference, Preference preference, Object obj) {
        boolean z = Boolean.parseBoolean(obj.toString());
        this.secretConfig.t(z);
        editTextPreference.o0(z);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean C4(Preference preference) {
        Intent intent = new Intent((Context) requireActivity(), (Class<?>) com.disney.wdpro.park.activities.l.class);
        intent.setFlags(268435456);
        startActivity(intent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean D4(Preference preference, Object obj) {
        String str = (String) obj;
        bp.x.s(requireContext().getApplicationContext(), getString(o6.settings_couchbase_logging_level_key), str);
        ((w00.l0) requireActivity().getApplication()).N();
        preference.y0(COUCHBASE_LOG_LEVELS.getOrDefault(str, "W"));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean E4(Preference preference, Object obj) {
        this.secretConfig.o0((String) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean F4(Preference preference, Object obj) {
        this.secretConfig.s(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean G4(Preference preference) {
        if (!this.authenticationManager.isUserAuthenticated()) {
            Toast.makeText((Context) requireActivity(), (CharSequence) "User not authenticated - please login first", 1).show();
            return true;
        }
        Toast.makeText((Context) requireActivity(), (CharSequence) "Fetching OneTrust token...", 0).show();
        this.oneTrustTokenApi.a(new Consumer() { // from class: com.disney.wdpro.park.fragments.d4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.v4((String) obj);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean H4(Preference preference, Object obj) {
        this.secretConfig.x0(obj.toString());
        preference.y0(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean I4(Preference preference, Object obj) {
        bp.x.s(requireContext().getApplicationContext(), "APP_INSTANCE_ID", obj.toString());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.i(getString(o6.settings_app_instance_id_change_message)).setTitle(getString(o6.settings_restart_app_title));
        aVar.setPositiveButton(o6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean J4(Preference preference, Object obj) {
        bp.x.s(requireContext().getApplicationContext(), "vq_debug_key", obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean K4(Preference preference, Object obj) {
        this.secretConfig.d0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean L4(Preference preference, Object obj) {
        this.secretConfig.C0(qm.m.a.valueOf(obj.toString()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean M4(Context context, Preference preference, Object obj) {
        bp.x.n(context, getString(o6.settings_age_gating_fake_enabled_key), ((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean N4(Context context, ListPreference listPreference, Preference preference, Object obj) {
        String str = (String) obj;
        bp.x.s(context, getString(o6.settings_age_gating_fake_status_key), str);
        listPreference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean O4(Context context, EditTextPreference editTextPreference, Preference preference, Object obj) {
        bp.x.o(context, getString(o6.settings_age_gating_fake_age_lower_key), Integer.parseInt(obj.toString()));
        editTextPreference.y0(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean P4(Context context, EditTextPreference editTextPreference, Preference preference, Object obj) {
        bp.x.o(context, getString(o6.settings_age_gating_fake_age_upper_key), Integer.parseInt(obj.toString()));
        editTextPreference.y0(obj.toString());
        return true;
    }

    private Map<String, String> Q3(List<gs.b.a> list) {
        final HashMap map = new HashMap();
        if (list != null) {
            list.forEach(new Consumer() { // from class: com.disney.wdpro.park.fragments.g4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    gs.b.a aVar = (gs.b.a) obj;
                    map.put(aVar.a(), aVar.b());
                }
            });
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Q4(Context context, ListPreference listPreference, Preference preference, Object obj) {
        String str = (String) obj;
        bp.x.s(context, getString(o6.settings_age_gating_fake_error_code_key), str);
        if (str.isEmpty()) {
            str = "(none — use Status)";
        }
        listPreference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R3(String str) {
        PreferenceScreen preferenceScreenT2 = t2();
        if (preferenceScreenT2 == null) {
            return;
        }
        boolean zIsEmpty = str.isEmpty();
        for (int i = 0; i < preferenceScreenT2.O0(); i++) {
            PreferenceCategory preferenceCategoryN0 = preferenceScreenT2.N0(i);
            boolean z = true;
            if (preferenceCategoryN0 instanceof PreferenceCategory) {
                PreferenceCategory preferenceCategory = preferenceCategoryN0;
                int i2 = 0;
                for (int i3 = 0; i3 < preferenceCategory.O0(); i3++) {
                    Preference preferenceN0 = preferenceCategory.N0(i3);
                    boolean z2 = zIsEmpty || R4(preferenceN0, str);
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
                if (!zIsEmpty && !R4(preferenceCategoryN0, str)) {
                    z = false;
                }
                preferenceCategoryN0.C0(z);
            }
        }
    }

    private boolean R4(Preference preference, String str) {
        return (preference.E() != null ? preference.E().toString().toLowerCase() : "").contains(str) || (preference.C() != null ? preference.C().toString().toLowerCase() : "").contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean S3(Preference preference, Object obj) {
        this.secretConfig.a0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean T3(Preference preference, Object obj) {
        this.secretConfig.e0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean U3(Preference preference, Object obj) {
        this.secretConfig.E0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean V3(Preference preference, Object obj) {
        this.secretConfig.y0(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.i(getString(o6.settings_switch_remote_configuration_priority_launch_darkly_first_restart_message)).setTitle(getString(o6.settings_restart_app_title));
        aVar.setPositiveButton(o6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean W3(Preference preference, Object obj) {
        this.secretConfig.m0(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.i("Please restart the app to complete the discovery search service change process.").setTitle(getString(o6.settings_restart_app_title));
        aVar.setPositiveButton(o6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    private void W4(Context context) {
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
    public /* synthetic */ boolean X3(Preference preference, Object obj) {
        this.secretConfig.n0(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.i(getString(o6.settings_flutter_search_restart_message)).setTitle(getString(o6.settings_restart_app_title));
        aVar.setPositiveButton(o6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    private void X4(EditTextPreference editTextPreference, int i, String str) {
        editTextPreference.B0(Html.fromHtml(String.format(getString(o6.preferences_template), getString(i), str), 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Y3(Preference preference, Object obj) {
        this.secretConfig.D0(((Boolean) obj).booleanValue());
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.i(getString(o6.settings_trip_explore_omnibus_restart_message)).setTitle(getString(o6.settings_restart_app_title));
        aVar.setPositiveButton(o6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        return true;
    }

    private void Y4() {
        final Context applicationContext = requireContext().getApplicationContext();
        String[] strArr = {"VERIFIED", "SUPERVISED", "SUPERVISED_APPROVAL_PENDING", "SUPERVISED_APPROVAL_DENIED", "UNKNOWN"};
        String[] strArr2 = {"", String.valueOf(-1), String.valueOf(-9), String.valueOf(-5), String.valueOf(-4), String.valueOf(-7), String.valueOf(-2), String.valueOf(-6), String.valueOf(-10), String.valueOf(-3), String.valueOf(-8), String.valueOf(-100)};
        String[] strArr3 = {"(none — use Status)", "API_NOT_AVAILABLE", "APP_NOT_OWNED", "CANNOT_BIND_TO_SERVICE", "PLAY_SERVICES_NOT_FOUND", "PLAY_SERVICES_VERSION_OUTDATED", "PLAY_STORE_NOT_FOUND", "PLAY_STORE_VERSION_OUTDATED", "SDK_VERSION_OUTDATED", "NETWORK_ERROR", "CLIENT_TRANSIENT_ERROR", "INTERNAL_ERROR"};
        CheckBoxPreference checkBoxPreferenceR0 = r0(getString(o6.settings_age_gating_fake_enabled_key));
        if (checkBoxPreferenceR0 != null) {
            checkBoxPreferenceR0.J0(bp.x.c(applicationContext, getString(o6.settings_age_gating_fake_enabled_key), false));
            checkBoxPreferenceR0.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.h4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.M4(applicationContext, preference, obj);
                }
            });
        }
        final ListPreference listPreferenceR0 = r0(getString(o6.settings_age_gating_fake_status_key));
        if (listPreferenceR0 != null) {
            listPreferenceR0.a1(strArr);
            listPreferenceR0.b1(strArr);
            String strL = bp.x.l(applicationContext, getString(o6.settings_age_gating_fake_status_key), "SUPERVISED");
            listPreferenceR0.c1(strL);
            listPreferenceR0.y0(strL);
            listPreferenceR0.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.i4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.N4(applicationContext, listPreferenceR0, preference, obj);
                }
            });
        }
        final EditTextPreference editTextPreferenceR0 = r0(getString(o6.settings_age_gating_fake_age_lower_key));
        if (editTextPreferenceR0 != null) {
            int iH = bp.x.h(applicationContext, getString(o6.settings_age_gating_fake_age_lower_key), 13);
            editTextPreferenceR0.X0(String.valueOf(iH));
            editTextPreferenceR0.y0(String.valueOf(iH));
            editTextPreferenceR0.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.j4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.O4(applicationContext, editTextPreferenceR0, preference, obj);
                }
            });
        }
        final EditTextPreference editTextPreferenceR1 = r0(getString(o6.settings_age_gating_fake_age_upper_key));
        if (editTextPreferenceR1 != null) {
            int iH2 = bp.x.h(applicationContext, getString(o6.settings_age_gating_fake_age_upper_key), 15);
            editTextPreferenceR1.X0(String.valueOf(iH2));
            editTextPreferenceR1.y0(String.valueOf(iH2));
            editTextPreferenceR1.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.k4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.P4(applicationContext, editTextPreferenceR1, preference, obj);
                }
            });
        }
        final ListPreference listPreferenceR1 = r0(getString(o6.settings_age_gating_fake_error_code_key));
        if (listPreferenceR1 != null) {
            listPreferenceR1.a1(strArr3);
            listPreferenceR1.b1(strArr2);
            String strL2 = bp.x.l(applicationContext, getString(o6.settings_age_gating_fake_error_code_key), "");
            listPreferenceR1.c1(strL2);
            if (strL2.isEmpty()) {
                strL2 = "(none — use Status)";
            }
            listPreferenceR1.y0(strL2);
            listPreferenceR1.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.l4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.Q4(applicationContext, listPreferenceR1, preference, obj);
                }
            });
        }
    }

    public static /* synthetic */ boolean Z2(Preference preference) {
        throw new RuntimeException("Crash on purpose using the secret settings!!!!!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Z3(Preference preference, Object obj) {
        this.secretConfig.x(((Boolean) obj).booleanValue());
        return true;
    }

    private void Z4() {
        ListPreference listPreferenceR0 = r0("appearance_preference");
        if (listPreferenceR0 != null) {
            listPreferenceR0.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.v2
                public final boolean a(Preference preference, Object obj) {
                    return r4.s3(preference, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a4(Preference preference, Object obj) {
        this.secretConfig.s0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b4(Preference preference, Object obj) {
        this.secretConfig.b0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c4(ListPreference listPreference, Preference preference, Object obj) {
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(requireActivity());
        aVar.i("Please restart the app to complete the environment change process.").setTitle(getString(o6.settings_restart_app_title));
        aVar.setPositiveButton(o6.dialog_ok_button, (DialogInterface.OnClickListener) null);
        aVar.create().show();
        if (this.authenticationManager.isUserAuthenticated()) {
            this.authenticationManager.logout();
        }
        this.appSettings.b((String) obj);
        listPreference.y0(this.appSettings.f());
        S4();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean d4(Preference preference, Object obj) {
        this.secretConfig.r(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean e4(TreeMap treeMap, ListPreference listPreference, Preference preference, Object obj) {
        String str = (String) obj;
        gs.b bVar = (gs.b) treeMap.get(str);
        if (bVar != null) {
            this.apptentiveFeedbackHandler.c(str, Q3(bVar.c()));
        }
        listPreference.y0((CharSequence) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean f4(ListPreference listPreference, Preference preference, Object obj) {
        int iIndexOf = com.google.common.collect.u0.k(LOG_LEVELS).indexOf(obj);
        jr.e.g(jr.e.h((String) obj));
        this.secretConfig.v(iIndexOf);
        listPreference.y0((CharSequence) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean g4(Map map, ListPreference listPreference, Preference preference, Object obj) {
        FakeLocationManager.b bVar = (FakeLocationManager.b) map.get(obj);
        this.secretConfig.q0(bVar == null ? null : obj.toString());
        listPreference.y0(bVar == null ? "None" : bVar.c());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean h4(Preference preference, Object obj) {
        this.dashboardSecretSettings.g((String) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean i4(Preference preference, Object obj) {
        this.mapFeatureToggle.b(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean j4(Preference preference, Object obj) {
        this.secretConfig.z0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean k4(com.disney.wdpro.commons.x xVar, DatePickerPreference datePickerPreference, Preference preference, Object obj) {
        String string;
        Calendar calendar = (Calendar) obj;
        if (xVar.z(calendar.getTimeInMillis())) {
            this.secretConfig.A0(null);
            string = getString(o6.time_machine_disabled);
        } else {
            this.secretConfig.A0(calendar);
            string = getString(o6.commerce_sellable_on_date, new Object[]{xVar.k().format(calendar.getTime())});
        }
        datePickerPreference.y0(string);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean l4(Preference preference, Object obj) {
        this.secretConfig.r0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean m4(Preference preference, Object obj) {
        this.secretConfig.t0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean n4(Preference preference, Object obj) {
        this.secretConfig.k0(SecretConfig.FeatureState.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean o4(Preference preference, Object obj) {
        this.secretConfig.l0(SecretConfig.FeatureState.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean p4(Preference preference) {
        W4(requireActivity());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean q4(Preference preference, Object obj) {
        this.secretConfig.g0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean r4(Preference preference) {
        startActivity(new Intent((Context) requireActivity(), (Class<?>) CustomHeadersActivity.class));
        return true;
    }

    public static /* synthetic */ boolean s3(Preference preference, Object obj) {
        int i;
        String str = (String) obj;
        str.getClass();
        if (str.equals("dark")) {
            i = 2;
        } else {
            i = !str.equals("light") ? -1 : 1;
        }
        androidx.appcompat.app.g.N(i);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean s4(Preference preference, Object obj) {
        this.secretConfig.j0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean t4(Preference preference) {
        startActivity(new Intent((Context) requireActivity(), (Class<?>) DebugRemoteConfigurationActivity.class));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean u4(Preference preference) {
        vo.b activity = getActivity();
        if (!(activity instanceof vo.b)) {
            return true;
        }
        com.disney.wdpro.commons.n nVar = this.parkAppConfiguration;
        activity.navigate((String) null, CheckInAndWulSettingsActivity.c2(activity, nVar != null ? nVar.h() : ""));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v4(String str) {
        if (str == null) {
            Toast.makeText((Context) requireActivity(), (CharSequence) "FAILED: Token was null (see logs)", 1).show();
        } else {
            str.substring(0, Math.min(50, str.length()));
            Toast.makeText((Context) requireActivity(), (CharSequence) "SUCCESS! Token fetched (see logs)", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean w4(Preference preference, Object obj) {
        this.secretConfig.B0((String) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean x4(EditTextPreference editTextPreference, Preference preference, Object obj) {
        String str = (String) obj;
        this.secretConfig.v0(str);
        X4(editTextPreference, o6.ip, str);
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean y4(EditTextPreference editTextPreference, Preference preference, Object obj) {
        String str = (String) obj;
        this.secretConfig.w0(str);
        X4(editTextPreference, o6.port, str);
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean z4(EditTextPreference editTextPreference, EditTextPreference editTextPreference2, Preference preference, Object obj) {
        boolean z = Boolean.parseBoolean(obj.toString());
        this.secretConfig.u0(z);
        editTextPreference.o0(z);
        editTextPreference2.o0(z);
        return true;
    }

    public void I0(Preference preference) {
        if (!(preference instanceof DatePickerPreference)) {
            super.I0(preference);
            return;
        }
        d30.a aVarX2 = d30.a.x2(preference.r());
        aVarX2.setTargetFragment(this, 0);
        aVarX2.show(getParentFragmentManager(), "DatePickerDialog");
    }

    protected String[] O3(String... strArr) {
        ArrayList arrayListK = com.google.common.collect.u0.k(strArr);
        arrayListK.addAll(this.appSettings.d());
        return (String[]) arrayListK.toArray(new String[0]);
    }

    protected void P3() {
        if (this.dbManager.e()) {
            Toast.makeText(requireContext(), o6.settings_clean_data_base_error, 1).show();
        } else {
            this.dbManager.c();
        }
    }

    protected void S4() {
        P3();
    }

    void T4() {
        ListPreference listPreferenceR0 = r0(getString(o6.settings_adobe_track_key));
        if (listPreferenceR0 != null) {
            listPreferenceR0.a1(qm.m.a.asArrayOfString());
            listPreferenceR0.b1(qm.m.a.asArrayOfString());
            listPreferenceR0.d1(this.secretConfig.getTrackingOption().ordinal());
            listPreferenceR0.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.e4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.L4(preference, obj);
                }
            });
        }
    }

    protected void U4(String str, SecretConfig.FeatureState featureState, Preference.c cVar) {
        V4(str, featureState, cVar, false);
    }

    protected void V4(String str, SecretConfig.FeatureState featureState, Preference.c cVar, boolean z) {
        ListPreference listPreferenceR0 = r0(str);
        if (listPreferenceR0 != null) {
            String[] strArr = (String[]) SecretConfig.FeatureState.getStateNames().toArray(new String[0]);
            listPreferenceR0.o0(true);
            listPreferenceR0.a1(strArr);
            listPreferenceR0.b1(strArr);
            if (featureState == null) {
                featureState = SecretConfig.FeatureState.REMOTE_CONFIG;
            }
            if (z) {
                listPreferenceR0.y0(featureState.name());
            }
            listPreferenceR0.d1(featureState.ordinal());
            listPreferenceR0.v0(cVar);
        }
    }

    public void onAttach(Context context) {
        dagger.android.support.a.b(this);
        super/*androidx.fragment.app.Fragment*/.onAttach(context);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(m6.fragment_settings, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(k6.settings_preference_container);
        frameLayout.addView(super.onCreateView(layoutInflater, frameLayout, bundle));
        ((EditText) viewInflate.findViewById(k6.settings_search_bar)).addTextChangedListener(new a());
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Z4();
    }

    public void x2(Bundle bundle, String str) {
        String string;
        boolean z;
        String string2 = getString(o6.settings_launches_until_show);
        String string3 = getString(o6.settings_days_until_show);
        SharedPreferences sharedPreferencesL = s2().l();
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
        F2(q6.settings, str);
        EditTextPreference editTextPreferenceR0 = r0(string2);
        if (editTextPreferenceR0 != null) {
            editTextPreferenceR0.W0(new EditTextPreference.a() { // from class: com.disney.wdpro.park.fragments.g3
                public final void a(EditText editText) {
                    editText.setInputType(2);
                }
            });
        }
        EditTextPreference editTextPreferenceR1 = r0(string3);
        if (editTextPreferenceR1 != null) {
            editTextPreferenceR1.W0(new EditTextPreference.a() { // from class: com.disney.wdpro.park.fragments.o2
                public final void a(EditText editText) {
                    editText.setInputType(2);
                }
            });
        }
        final ListPreference listPreferenceR0 = r0(getString(o6.settings_target_environment_key));
        if (listPreferenceR0 != null) {
            String[] strArrO3 = O3(new String[0]);
            listPreferenceR0.a1(strArrO3);
            listPreferenceR0.b1(strArrO3);
            listPreferenceR0.d1(Arrays.asList(strArrO3).indexOf(this.appSettings.f()));
            listPreferenceR0.y0(this.appSettings.f());
            listPreferenceR0.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.a3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.c4(listPreferenceR0, preference, obj);
                }
            });
        }
        Preference preferenceA = s2().a(getString(o6.baidu_map_version_key));
        if (preferenceA != null && this.mapUtils.isPresent()) {
            preferenceA.y0(this.mapUtils.get().a());
        }
        Preference preferenceA2 = s2().a(getString(o6.baidu_map_tile_version_key));
        if (preferenceA2 != null) {
            preferenceA2.y0(this.mapConfiguration.h());
        }
        Preference preferenceA3 = s2().a(getString(o6.settings_force_crash_key));
        if (preferenceA3 != null) {
            preferenceA3.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.m3
                public final boolean a(Preference preference) {
                    return r4.Z2(preference);
                }
            });
        }
        Preference preferenceA4 = s2().a(getString(o6.settings_onetrust_token_test_key));
        if (preferenceA4 != null) {
            preferenceA4.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.w3
                public final boolean a(Preference preference) {
                    return this.a.G4(preference);
                }
            });
        }
        EditTextPreference editTextPreferenceR2 = r0(getString(o6.settings_reachability_url_key));
        if (editTextPreferenceR2 != null) {
            editTextPreferenceR2.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.x3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.H4(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceR3 = r0(getString(o6.settings_app_instance_id_key));
        if (editTextPreferenceR3 != null) {
            editTextPreferenceR3.y0(this.appInstanceIdProvider.getAppId());
            editTextPreferenceR3.X0(this.appInstanceIdProvider.getAppId());
            editTextPreferenceR3.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.y3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.I4(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceR4 = r0(getString(o6.settings_user_swid_key));
        if (editTextPreferenceR4 != null) {
            if (this.authenticationManager.isUserAuthenticated()) {
                editTextPreferenceR4.y0(this.authenticationManager.getUserSwid());
                editTextPreferenceR4.X0(this.authenticationManager.getUserSwid());
            } else {
                editTextPreferenceR4.y0(getString(o6.settings_no_swid_available_string));
                editTextPreferenceR4.X0(getString(o6.settings_no_swid_available_string));
            }
        }
        EditTextPreference editTextPreferenceR5 = r0(getString(o6.settings_vq_debug_key));
        if (editTextPreferenceR5 != null) {
            editTextPreferenceR5.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.z3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.J4(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR0 = r0(getString(o6.settings_branch_io_key));
        if (checkBoxPreferenceR0 != null) {
            checkBoxPreferenceR0.J0(this.secretConfig.getBranchIoTestEnabled());
            checkBoxPreferenceR0.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.a4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.K4(preference, obj);
                }
            });
        }
        T4();
        CheckBoxPreference checkBoxPreferenceR1 = r0(getString(o6.settings_adobe_assurance_key));
        if (checkBoxPreferenceR1 != null) {
            checkBoxPreferenceR1.J0(this.secretConfig.getAdobeAssuranceEnabled());
            checkBoxPreferenceR1.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.b4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.S3(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR2 = r0(getString(o6.settings_content_square_toggle_key));
        if (checkBoxPreferenceR2 != null) {
            checkBoxPreferenceR2.J0(this.secretConfig.getContentSquareEnabled());
            checkBoxPreferenceR2.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.r3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.T3(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR3 = r0(getString(o6.settings_vendo_couchbase_toggle_key));
        if (checkBoxPreferenceR3 != null) {
            checkBoxPreferenceR3.J0(this.secretConfig.getVendoFromCouchbase());
            checkBoxPreferenceR3.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.c4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.U3(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR4 = r0(getString(o6.settings_switch_remote_configuration_priority_launch_darkly_first_key));
        if (checkBoxPreferenceR4 != null) {
            checkBoxPreferenceR4.J0(this.secretConfig.getSwitchRemoteConfigurationPriorityLaunchDarklyFirst());
            checkBoxPreferenceR4.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.m4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.V3(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR5 = r0(getString(o6.settings_discovery_search_service_toggle_key));
        if (checkBoxPreferenceR5 != null) {
            checkBoxPreferenceR5.J0(this.secretConfig.getDiscoverySearchServiceEnabled());
            checkBoxPreferenceR5.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.n4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.W3(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR6 = r0(getString(o6.settings_flutter_search_toggle_key));
        if (checkBoxPreferenceR6 != null) {
            checkBoxPreferenceR6.J0(this.secretConfig.getFlutterSearchEnabled());
            checkBoxPreferenceR6.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.o4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.X3(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR7 = r0(getString(o6.settings_trip_explore_omnibus_toggle_key));
        if (checkBoxPreferenceR7 != null) {
            checkBoxPreferenceR7.J0(this.secretConfig.getTripExploreOmnibusEnabled());
            checkBoxPreferenceR7.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.p4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.Y3(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR8 = r0(getString(o6.settings_use_softlaunch_key));
        if (checkBoxPreferenceR8 != null) {
            checkBoxPreferenceR8.J0(this.secretConfig.o());
            checkBoxPreferenceR8.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.q4
                public final boolean a(Preference preference, Object obj) {
                    return this.a.Z3(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR9 = r0(getString(o6.settings_prod_c_key));
        if (checkBoxPreferenceR9 != null) {
            checkBoxPreferenceR9.J0(this.secretConfig.getProdCEnabled());
            checkBoxPreferenceR9.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.l2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.a4(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR10 = r0(getString(o6.settings_aep_logs_key));
        if (checkBoxPreferenceR10 != null) {
            checkBoxPreferenceR10.J0(this.secretConfig.getAepLogsEnabled());
            checkBoxPreferenceR10.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.m2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.b4(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR11 = r0(getString(o6.settings_display_property_bounds_key));
        if (checkBoxPreferenceR11 != null) {
            checkBoxPreferenceR11.J0(this.secretConfig.g());
            checkBoxPreferenceR11.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.n2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.d4(preference, obj);
                }
            });
        }
        final ListPreference listPreferenceR1 = r0(getString(o6.settings_apptentive));
        if (listPreferenceR1 != null) {
            Map<String, List<gs.b>> mapE = this.eventWatcherHelper.e();
            final TreeMap treeMap = new TreeMap();
            mapE.values().forEach(new Consumer() { // from class: com.disney.wdpro.park.fragments.p2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((List) obj).forEach(new Consumer() { // from class: com.disney.wdpro.park.fragments.f4
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj2) {
                            gs.b bVar = (gs.b) obj2;
                            treeMap.put((bVar.a() == null || bVar.a().isEmpty()) ? bVar.b() : bVar.a(), bVar);
                        }
                    });
                }
            });
            this.apptentiveFeedbackHandler.a(requireActivity().getApplication());
            String[] strArr = (String[]) treeMap.keySet().toArray(new String[0]);
            listPreferenceR1.a1(strArr);
            listPreferenceR1.b1(strArr);
            listPreferenceR1.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.q2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.e4(treeMap, listPreferenceR1, preference, obj);
                }
            });
        }
        ListPreference listPreferenceR2 = r0(getString(o6.settings_debug_start_clustering_at_key));
        if (listPreferenceR2 != null) {
            String[] strArr2 = {"14", "15", "16", "17", "18", "19", "20"};
            listPreferenceR2.a1(strArr2);
            listPreferenceR2.b1(strArr2);
            for (int i3 = 0; i3 < 7; i3++) {
                if (strArr2[i3].equals(String.valueOf(this.mapConfiguration.c()))) {
                    listPreferenceR2.d1(i3);
                    break;
                }
            }
        }
        final ListPreference listPreferenceR3 = r0(getString(o6.settings_debug_loglevel_key));
        if (listPreferenceR3 != null) {
            String[] strArr3 = LOG_LEVELS;
            listPreferenceR3.a1(strArr3);
            listPreferenceR3.b1(strArr3);
            listPreferenceR3.d1(this.secretConfig.l());
            listPreferenceR3.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.r2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.f4(listPreferenceR3, preference, obj);
                }
            });
        }
        final ListPreference listPreferenceR4 = r0(getString(o6.settings_location_mock_key));
        if (listPreferenceR4 != null) {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("None", null);
            linkedHashMap.putAll(this.fakeLocationManager.g());
            String[] strArr4 = (String[]) linkedHashMap.keySet().toArray(new String[linkedHashMap.size()]);
            String[] strArr5 = new String[strArr4.length];
            int iIndexOf = com.google.common.collect.u0.k(strArr4).indexOf(this.secretConfig.k());
            Iterator it = linkedHashMap.entrySet().iterator();
            int i4 = 0;
            while (it.hasNext()) {
                FakeLocationManager.b bVar = (FakeLocationManager.b) ((Map.Entry) it.next()).getValue();
                strArr5[i4] = bVar == null ? "None" : bVar.c();
                i4++;
            }
            FakeLocationManager.b bVar2 = (FakeLocationManager.b) linkedHashMap.get(this.secretConfig.k());
            listPreferenceR4.y0(bVar2 != null ? bVar2.c() : "None");
            listPreferenceR4.b1(strArr4);
            listPreferenceR4.a1(strArr5);
            listPreferenceR4.d1(Math.max(iIndexOf, 0));
            listPreferenceR4.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.s2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.g4(linkedHashMap, listPreferenceR4, preference, obj);
                }
            });
        }
        ListPreference listPreferenceR5 = r0(getString(o6.settings_dashboard_reload_key));
        if (listPreferenceR5 != null) {
            listPreferenceR5.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.t2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.h4(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR12 = r0(getString(o6.settings_google_maps_enabled_key));
        if (checkBoxPreferenceR12 != null) {
            checkBoxPreferenceR12.J0(this.mapFeatureToggle.a());
            checkBoxPreferenceR12.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.u2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.i4(preference, obj);
                }
            });
        }
        if (r0(getString(o6.settings_commerce_feature_key)) != null) {
            CheckBoxPreference checkBoxPreferenceR13 = r0(getString(o6.settings_commerce_screenshot_key));
            if (checkBoxPreferenceR13 != null) {
                checkBoxPreferenceR13.o0(true);
                checkBoxPreferenceR13.J0(this.secretConfig.getTicketSalesScreenshotEnabled());
                checkBoxPreferenceR13.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.w2
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.j4(preference, obj);
                    }
                });
            }
            DatePickerPreference datePickerPreferenceR0 = r0(getString(o6.settings_commerce_time_machine_key));
            if (datePickerPreferenceR0 instanceof DatePickerPreference) {
                final DatePickerPreference datePickerPreference = datePickerPreferenceR0;
                Calendar calendarV = this.secretConfig.V();
                final com.disney.wdpro.commons.x xVar = new com.disney.wdpro.commons.x(TimeZone.getTimeZone("Zulu"), Locale.US);
                if (calendarV == null) {
                    string = getString(o6.time_machine_disabled);
                } else {
                    datePickerPreference.V0(calendarV, calendarV.getTimeZone());
                    string = getString(o6.commerce_sellable_on_date, new Object[]{xVar.k().format(calendarV.getTime())});
                }
                datePickerPreference.y0(string);
                datePickerPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.x2
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.k4(xVar, datePickerPreference, preference, obj);
                    }
                });
            }
            CheckBoxPreference checkBoxPreferenceR14 = r0(getString(o6.settings_commerce_new_relic_analytics_key));
            if (checkBoxPreferenceR14 != null) {
                checkBoxPreferenceR14.o0(true);
                checkBoxPreferenceR14.J0(this.secretConfig.getNewRelicAnalyticsTrackerEnabled());
                checkBoxPreferenceR14.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.y2
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.l4(preference, obj);
                    }
                });
            }
        }
        CheckBoxPreference checkBoxPreferenceR15 = r0(getString(o6.settings_profile_screen_recording_key));
        if (checkBoxPreferenceR15 != null) {
            checkBoxPreferenceR15.J0(this.secretConfig.getProfileScreenRecordingEnabled());
            checkBoxPreferenceR15.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.z2
                public final boolean a(Preference preference, Object obj) {
                    return this.a.m4(preference, obj);
                }
            });
        }
        U4(getString(o6.settings_dine_booking_override_key), this.secretConfig.getDineBookingState(), new Preference.c() { // from class: com.disney.wdpro.park.fragments.b3
            public final boolean a(Preference preference, Object obj) {
                return this.a.n4(preference, obj);
            }
        });
        U4(getString(o6.settings_dine_mods_override_key), this.secretConfig.getDineModsState(), new Preference.c() { // from class: com.disney.wdpro.park.fragments.c3
            public final boolean a(Preference preference, Object obj) {
                return this.a.o4(preference, obj);
            }
        });
        Preference preferenceR0 = r0(getString(o6.settings_restart_app_key));
        if (preferenceR0 != null) {
            preferenceR0.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.d3
                public final boolean a(Preference preference) {
                    return this.a.p4(preference);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR16 = r0(getString(o6.settings_enable_custom_headers));
        if (checkBoxPreferenceR16 != null) {
            this.secretConfig.g0(checkBoxPreferenceR16.I0());
            checkBoxPreferenceR16.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.e3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.q4(preference, obj);
                }
            });
        }
        Preference preferenceR1 = r0(getString(o6.settings_custom_headers));
        if (preferenceR1 != null) {
            preferenceR1.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.f3
                public final boolean a(Preference preference) {
                    return this.a.r4(preference);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR17 = r0(getString(o6.settings_enable_debug_remote_configurations));
        if (checkBoxPreferenceR17 != null) {
            this.secretConfig.j0(checkBoxPreferenceR17.I0());
            checkBoxPreferenceR17.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.h3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.s4(preference, obj);
                }
            });
        }
        Preference preferenceR2 = r0(getString(o6.settings_debug_remote_configurations));
        if (preferenceR2 != null) {
            preferenceR2.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.i3
                public final boolean a(Preference preference) {
                    return this.a.t4(preference);
                }
            });
        }
        Preference preferenceR3 = r0(getString(o6.settings_dine_check_in_wul_settings_key));
        if (preferenceR3 != null) {
            preferenceR3.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.j3
                public final boolean a(Preference preference) {
                    return this.a.u4(preference);
                }
            });
        }
        EditTextPreference editTextPreferenceR6 = r0(getString(o6.settings_dine_time_machine_header_key));
        if (editTextPreferenceR6 != null) {
            editTextPreferenceR6.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.k3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.w4(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR18 = r0(getString(o6.settings_proxy_enabled_key));
        final EditTextPreference editTextPreference = (EditTextPreference) r0(getString(o6.settings_proxy_ip_key));
        final EditTextPreference editTextPreference2 = (EditTextPreference) r0(getString(o6.proxy_port));
        if (checkBoxPreferenceR18 != null && editTextPreference != null && editTextPreference2 != null && preferenceR0 != null) {
            editTextPreference.o0(checkBoxPreferenceR18.I0());
            X4(editTextPreference, o6.ip, this.secretConfig.getProxyIp());
            editTextPreference2.o0(checkBoxPreferenceR18.I0());
            X4(editTextPreference2, o6.port, this.secretConfig.getProxyPort());
            editTextPreference.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.l3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.x4(editTextPreference, preference, obj);
                }
            });
            editTextPreference2.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.n3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.y4(editTextPreference2, preference, obj);
                }
            });
            checkBoxPreferenceR18.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.o3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.z4(editTextPreference, editTextPreference2, preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceR19 = r0(getString(o6.settings_local_couchbase_enabled_key));
        final EditTextPreference editTextPreference3 = (EditTextPreference) r0(getString(o6.settings_couchbase_url_key));
        if (checkBoxPreferenceR19 != null && editTextPreference3 != null && preferenceR0 != null) {
            editTextPreference3.n0(this.secretConfig.j());
            editTextPreference3.X0(this.secretConfig.j());
            editTextPreference3.o0(checkBoxPreferenceR19.I0());
            X4(editTextPreference3, o6.couchbase_url, this.secretConfig.j());
            editTextPreference3.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.p3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.A4(editTextPreference3, preference, obj);
                }
            });
            checkBoxPreferenceR19.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.q3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.B4(editTextPreference3, preference, obj);
                }
            });
        }
        Preference preferenceA5 = s2().a(getString(o6.settings_deeplink_launcher_key));
        if (preferenceA5 != null) {
            preferenceA5.w0(new Preference.d() { // from class: com.disney.wdpro.park.fragments.s3
                public final boolean a(Preference preference) {
                    return this.a.C4(preference);
                }
            });
        }
        ListPreference listPreferenceR6 = r0(getString(o6.settings_couchbase_logging_level_key));
        if (listPreferenceR6 != null) {
            Map<String, String> map = COUCHBASE_LOG_LEVELS;
            listPreferenceR6.b1((CharSequence[]) map.keySet().toArray(new String[0]));
            listPreferenceR6.a1((CharSequence[]) map.values().toArray(new String[0]));
            String strL = bp.x.l(requireContext().getApplicationContext(), getString(o6.settings_couchbase_logging_level_key), LogLevel.WARNING.toString());
            listPreferenceR6.c1(strL);
            listPreferenceR6.y0(map.getOrDefault(strL, "W"));
            listPreferenceR6.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.t3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.D4(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceR7 = r0(getString(o6.settings_shuri_dashboard_order_key));
        if (editTextPreferenceR7 != null) {
            editTextPreferenceR7.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.u3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.E4(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceR8 = r0(getString(o6.settings_last_event_sent_key));
        if (editTextPreferenceR8 != null) {
            String strE = bp.x.e(requireContext().getApplicationContext(), "LAST_EVENT_SENT", "");
            editTextPreferenceR8.y0(strE);
            editTextPreferenceR8.X0(strE);
        }
        CheckBoxPreference checkBoxPreferenceR20 = r0(getString(o6.settings_force_interceptor_failure_key));
        if (checkBoxPreferenceR20 != null) {
            checkBoxPreferenceR20.J0(this.secretConfig.h());
            checkBoxPreferenceR20.v0(new Preference.c() { // from class: com.disney.wdpro.park.fragments.v3
                public final boolean a(Preference preference, Object obj) {
                    return this.a.F4(preference, obj);
                }
            });
        }
        Y4();
    }
}
