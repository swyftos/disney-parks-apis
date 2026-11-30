package com.disney.wdpro.park.fragments;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.os.Bundle;
import android.preference.CheckBoxPreference;
import android.preference.EditTextPreference;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceFragment;
import android.text.TextUtils;
import com.disney.shdr.geo_location.GeoLocationConfiguration;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.database.DisneySqliteOpenHelper;
import com.disney.wdpro.facilityui.maps.MapConfiguration;
import com.disney.wdpro.http.monitor.api.HttpMonitorAgent;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.bridge.BridgeUtil;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.activities.SplashActivity;
import com.disney.wdpro.park.helpers.DatePickerPreference;
import com.disney.wdpro.park.settings.Config;
import com.disney.wdpro.park.settings.ParkConstants;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.util.Utils;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.io.File;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SettingsFragment extends PreferenceFragment {
    private static final String ZULU_TIMEZONE_ID = "Zulu";

    @Inject
    protected ACPUtils acpUtils;

    @Inject
    protected AppConfiguration appConfiguration;

    @Inject
    protected AuthenticationManager authenticationManager;

    @Inject
    protected DisneySqliteOpenHelper disneySqlite;

    @Inject
    protected GeoLocationConfiguration geoLocationConfiguration;

    @Inject
    protected MapConfiguration mapConfiguration;

    @Inject
    protected Map<PaymentType, PaymentTypeRes> paymentTypeResMap;

    @Inject
    protected Settings<?> settings;
    private static final String[] LOG_LEVELS = {"VERBOSE", "DEBUG", "INFO", "WARN", "ERROR", "ASSERT"};
    private static final String[] DDP_PREFIX_ARRAY = {"1", "2", "3", "4", "5", "6", "7", "8", DbParams.GZIP_DATA_ENCRYPT, "10"};

    /* JADX INFO: renamed from: $r8$lambda$04QTfGK77E9uRpfWwwg-4y3uTkg, reason: not valid java name */
    public static /* synthetic */ boolean m2602$r8$lambda$04QTfGK77E9uRpfWwwg4y3uTkg(SettingsFragment settingsFragment, Preference preference, Object obj) {
        settingsFragment.clearDatabase();
        settingsFragment.settings.changeDdpPrefix(settingsFragment.getActivity(), (String) obj);
        settingsFragment.authenticationManager.logout();
        Utils.restartApp(settingsFragment.getActivity(), SplashActivity.class);
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$669QkzHOQGtDhcm637sd1Br1UvE(SettingsFragment settingsFragment, Preference preference, Object obj) {
        String string;
        if (obj == null) {
            string = "";
        } else {
            settingsFragment.getClass();
            string = obj.toString();
        }
        settingsFragment.settings.setChangeTabItemsByTabCategory(settingsFragment.getActivity(), string);
        SharedPreferenceUtility.putString(settingsFragment.getActivity(), "change_tab_items_by_tabCategory", string);
        Utils.restartApp(settingsFragment.getActivity(), SplashActivity.class);
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$8koA9JQ2fpwH6vQywwFpdZ-l_N0, reason: not valid java name */
    public static /* synthetic */ boolean m2603$r8$lambda$8koA9JQ2fpwH6vQywwFpdZl_N0(SettingsFragment settingsFragment, Preference preference, Object obj) {
        settingsFragment.getClass();
        String string = obj.toString();
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        Intent intent = new Intent(settingsFragment.getActivity(), (Class<?>) HybridWebViewActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(HybridConstant.HYBRID_URL_KEY, string);
        bundle.putSerializable(PaymentConstants.KEY_ARG_SUPPORTED_PAYMENT_RES, Maps.newHashMap(settingsFragment.paymentTypeResMap));
        intent.putExtras(bundle);
        settingsFragment.startActivity(intent);
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$EPAMIGvf4fvUf7KogaoN4Ec7ePA(SettingsFragment settingsFragment, String str, Preference preference, Object obj) {
        settingsFragment.getClass();
        if (TextUtils.isEmpty(obj.toString()) || obj.toString().equalsIgnoreCase(str)) {
            return false;
        }
        settingsFragment.settings.setLocalAddress(settingsFragment.getActivity(), obj.toString());
        settingsFragment.authenticationManager.logout();
        Utils.restartApp(settingsFragment.getActivity(), SplashActivity.class);
        return true;
    }

    /* JADX INFO: renamed from: $r8$lambda$MY5j7dhjtJnyVVK2MsVXY-kov-s, reason: not valid java name */
    public static /* synthetic */ boolean m2604$r8$lambda$MY5j7dhjtJnyVVK2MsVXYkovs(SettingsFragment settingsFragment, Preference preference, Object obj) {
        String string;
        if (obj == null) {
            string = "";
        } else {
            settingsFragment.getClass();
            string = obj.toString();
        }
        settingsFragment.settings.setLocalTabRouterForHome(settingsFragment.getActivity(), string);
        SharedPreferenceUtility.putString(settingsFragment.getActivity(), "local_tab_router_for_home", string);
        Utils.restartApp(settingsFragment.getActivity(), SplashActivity.class);
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$R6zxIq_Ac16sUHfg5G6l69lIibA(SettingsFragment settingsFragment, Preference preference, Object obj) {
        settingsFragment.getClass();
        Boolean bool = (Boolean) obj;
        HttpMonitorAgent.Companion.getInstance().setShowNotification(bool.booleanValue());
        settingsFragment.settings.setHttpMonitorToggle(settingsFragment.getActivity(), bool.booleanValue());
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$cOyHo2DdF_39z8I5QLa6cgzpNGo(SettingsFragment settingsFragment, Preference preference, Object obj) {
        settingsFragment.settings.setLaunchAnimation(settingsFragment.getActivity(), !((Boolean) obj).booleanValue());
        Utils.restartApp(settingsFragment.getActivity(), SplashActivity.class);
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$tG5O_z7cHeTSTnDsRmoqPoLdcUQ(SettingsFragment settingsFragment, Preference preference, Object obj) {
        String string;
        if (obj == null) {
            string = "";
        } else {
            settingsFragment.getClass();
            string = obj.toString();
        }
        settingsFragment.settings.setLocalTabRouterForMall(settingsFragment.getActivity(), string);
        SharedPreferenceUtility.putString(settingsFragment.getActivity(), "local_tab_router_for_mall", string);
        Utils.restartApp(settingsFragment.getActivity(), SplashActivity.class);
        return true;
    }

    public static /* synthetic */ boolean $r8$lambda$ySJA3UPpGr3rDcrsVeqS4r_SxtE(SettingsFragment settingsFragment, Preference preference, Object obj) {
        String string;
        if (obj == null) {
            string = "";
        } else {
            settingsFragment.getClass();
            string = obj.toString();
        }
        settingsFragment.settings.setLocalTabRouterForMyCenter(settingsFragment.getActivity(), string);
        SharedPreferenceUtility.putString(settingsFragment.getActivity(), "local_tab_router_for_my_center", string);
        Utils.restartApp(settingsFragment.getActivity(), SplashActivity.class);
        return true;
    }

    private String[] availableEnvironments() {
        Set<String> availableEnvironments = this.settings.getAvailableEnvironments();
        return (String[]) availableEnvironments.toArray(new String[availableEnvironments.size()]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDatabase() {
        SharedPreferenceUtility.getSharedPreferences(getActivity()).edit().clear().commit();
        this.disneySqlite.close();
        getActivity().deleteDatabase(this.disneySqlite.getDatabaseName());
    }

    private String getCurrentMapVersion() {
        File[] fileArrListFiles;
        Activity activity = getActivity();
        String str = activity != null ? activity.getApplicationInfo().nativeLibraryDir : null;
        if (str == null) {
            str = "/data/data/com.disney.shanghaidisneyland_goo/lib";
        }
        File file = new File(str);
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return "";
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                Matcher matcher = Pattern.compile("\\.v.*\\.so").matcher(file2.getName().replace(BridgeUtil.UNDERLINE_STR, "."));
                if (matcher.find()) {
                    String strGroup = matcher.group();
                    return strGroup.substring(2, strGroup.length() - 3);
                }
            }
        }
        return "";
    }

    private void populateRemoteConfigListPreference(String str, Config.FeatureState featureState, Preference.OnPreferenceChangeListener onPreferenceChangeListener) {
        ListPreference listPreference = (ListPreference) findPreference(str);
        if (listPreference != null) {
            String[] strArr = Config.FeatureState.STATES;
            listPreference.setEnabled(true);
            listPreference.setEntries(strArr);
            listPreference.setEntryValues(strArr);
            if (featureState == null) {
                featureState = Config.FeatureState.REMOTE_CONFIG;
            }
            listPreference.setValueIndex(featureState.ordinal());
            listPreference.setOnPreferenceChangeListener(onPreferenceChangeListener);
        }
    }

    private void removePreference(PreferenceCategory preferenceCategory, Preference preference) {
        if (preferenceCategory == null || preference == null) {
            return;
        }
        preferenceCategory.removePreference(preference);
        preference.setEnabled(false);
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.settings);
        ((ParkLibComponentProvider) getActivity().getApplication()).getParkLibComponent().inject(this);
        ListPreference listPreference = (ListPreference) findPreference("target_environment");
        if (listPreference != null) {
            String[] strArrAvailableEnvironments = availableEnvironments();
            listPreference.setEntries(strArrAvailableEnvironments);
            listPreference.setEntryValues(strArrAvailableEnvironments);
            listPreference.setValueIndex(Lists.newArrayList(strArrAvailableEnvironments).indexOf(this.settings.getEnvironmentName()));
            listPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.1
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    SettingsFragment.this.clearDatabase();
                    SettingsFragment settingsFragment = SettingsFragment.this;
                    settingsFragment.settings.changeEnvironment(settingsFragment.getActivity(), (String) obj);
                    SettingsFragment.this.authenticationManager.logout();
                    Utils.restartApp(SettingsFragment.this.getActivity(), SplashActivity.class);
                    return true;
                }
            });
        }
        ListPreference listPreference2 = (ListPreference) findPreference("ddp_prefix");
        if (listPreference2 != null) {
            String[] strArr = DDP_PREFIX_ARRAY;
            listPreference2.setEntries(strArr);
            listPreference2.setEntryValues(strArr);
            listPreference2.setValueIndex(Lists.newArrayList(strArr).indexOf(this.settings.getDdpPrefix()));
            listPreference2.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment$$ExternalSyntheticLambda0
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return SettingsFragment.m2602$r8$lambda$04QTfGK77E9uRpfWwwg4y3uTkg(this.f$0, preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) findPreference("use_softlaunch");
        if (checkBoxPreference != null) {
            checkBoxPreference.setChecked(this.settings.getConfig().getSoftLaunchEnabled());
            checkBoxPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.2
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    SettingsFragment settingsFragment = SettingsFragment.this;
                    settingsFragment.settings.setSoftLaunchEnabled(settingsFragment.getActivity(), ((Boolean) obj).booleanValue());
                    return true;
                }
            });
        }
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) findPreference("ssl_required_key");
        if (checkBoxPreference2 != null) {
            checkBoxPreference2.setChecked(this.settings.getConfig().isSslRequiredEnable());
            checkBoxPreference2.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.3
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    SettingsFragment settingsFragment = SettingsFragment.this;
                    Boolean bool = (Boolean) obj;
                    settingsFragment.settings.setSslRequiredEnabled(settingsFragment.getActivity(), bool.booleanValue());
                    SharedPreferenceUtility.putBoolean(SettingsFragment.this.getActivity(), "ssl_required", bool.booleanValue());
                    return true;
                }
            });
        }
        EditTextPreference editTextPreference = (EditTextPreference) findPreference("target_hybrid_link");
        if (editTextPreference != null) {
            editTextPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment$$ExternalSyntheticLambda1
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return SettingsFragment.m2603$r8$lambda$8koA9JQ2fpwH6vQywwFpdZl_N0(this.f$0, preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) findPreference("debug_web_debuggable");
        if (checkBoxPreference3 != null) {
            checkBoxPreference3.setChecked(this.settings.getConfig().isWebViewDebugEnable());
            checkBoxPreference3.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.4
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    SettingsFragment settingsFragment = SettingsFragment.this;
                    settingsFragment.settings.setWebViewDebuggable(settingsFragment.getActivity(), ((Boolean) obj).booleanValue());
                    return true;
                }
            });
        }
        CheckBoxPreference checkBoxPreference4 = (CheckBoxPreference) findPreference("webview_water_marker");
        if (checkBoxPreference4 != null) {
            checkBoxPreference4.setChecked(this.settings.getConfig().isWebViewWaterMarkEnable());
            checkBoxPreference4.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.5
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    SettingsFragment settingsFragment = SettingsFragment.this;
                    Boolean bool = (Boolean) obj;
                    settingsFragment.settings.setWebViewWaterMarkEnable(settingsFragment.getActivity(), bool.booleanValue());
                    SharedPreferenceUtility.putBoolean(SettingsFragment.this.getActivity(), "webview_water_marker", bool.booleanValue());
                    return true;
                }
            });
        }
        CheckBoxPreference checkBoxPreference5 = (CheckBoxPreference) findPreference("debug_logcat_to_file");
        if (checkBoxPreference5 != null) {
            checkBoxPreference5.setChecked(this.settings.getConfig().isLogcatToFileEnable());
            checkBoxPreference5.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.6
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    SettingsFragment settingsFragment = SettingsFragment.this;
                    settingsFragment.settings.setLogcatToFileEnable(settingsFragment.getActivity(), ((Boolean) obj).booleanValue());
                    SettingsFragment.this.authenticationManager.logout();
                    Utils.restartApp(SettingsFragment.this.getActivity(), SplashActivity.class);
                    return true;
                }
            });
        }
        CheckBoxPreference checkBoxPreference6 = (CheckBoxPreference) findPreference("launch_animation_checkbox");
        if (checkBoxPreference6 != null) {
            checkBoxPreference6.setChecked(!this.settings.isLaunchAnimationEnabled());
            checkBoxPreference6.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment$$ExternalSyntheticLambda2
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return SettingsFragment.$r8$lambda$cOyHo2DdF_39z8I5QLa6cgzpNGo(this.f$0, preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreference7 = (CheckBoxPreference) findPreference("Http_Monitor_toggle");
        if (checkBoxPreference7 != null) {
            if (checkBoxPreference7.getParent() != null) {
                checkBoxPreference7.getParent().removePreference(checkBoxPreference7);
            } else {
                checkBoxPreference7.setChecked(this.settings.isHttpMonitorEnabled());
                checkBoxPreference7.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment$$ExternalSyntheticLambda3
                    @Override // android.preference.Preference.OnPreferenceChangeListener
                    public final boolean onPreferenceChange(Preference preference, Object obj) {
                        return SettingsFragment.$r8$lambda$R6zxIq_Ac16sUHfg5G6l69lIibA(this.f$0, preference, obj);
                    }
                });
            }
        }
        CheckBoxPreference checkBoxPreference8 = (CheckBoxPreference) findPreference("display_property_bounds");
        if (checkBoxPreference8 != null) {
            checkBoxPreference8.setChecked(this.settings.getConfig().isDisplayPropertyBoundsEnabled());
            checkBoxPreference8.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.7
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    SettingsFragment settingsFragment = SettingsFragment.this;
                    settingsFragment.settings.setDisplayPropertyBoundsEnabled(settingsFragment.getActivity(), ((Boolean) obj).booleanValue());
                    return true;
                }
            });
        }
        ListPreference listPreference3 = (ListPreference) findPreference("set_geofencing_interval");
        if (listPreference3 != null) {
            String[] strArr2 = {"30", "60", "180", "300"};
            listPreference3.setEntries(strArr2);
            listPreference3.setEntryValues(strArr2);
            for (int i = 0; i < 4; i++) {
                if (strArr2[i].equals(String.valueOf(this.geoLocationConfiguration.geofencingInterval()))) {
                    listPreference3.setValueIndex(i);
                    break;
                }
            }
        }
        ListPreference listPreference4 = (ListPreference) findPreference("debug_start_clustering_at");
        if (listPreference4 != null) {
            String[] strArr3 = {"14", "15", "16", "17", "18", "19", "20"};
            listPreference4.setEntries(strArr3);
            listPreference4.setEntryValues(strArr3);
            for (int i2 = 0; i2 < 7; i2++) {
                if (strArr3[i2].equals(String.valueOf(this.mapConfiguration.getClusterZoom()))) {
                    listPreference4.setValueIndex(i2);
                    break;
                }
            }
        }
        Preference preferenceFindPreference = findPreference("push_notification_title");
        if (preferenceFindPreference != null) {
            boolean z = SharedPreferenceUtility.getBoolean(getActivity(), SplashActivity.INCOGNITO_MODE_PUSH_SDK_TOGGLE, false);
            StringBuilder sb = new StringBuilder();
            sb.append("Push Notification sdk: ");
            sb.append(z ? "ON" : "OFF");
            preferenceFindPreference.setSummary(sb.toString());
        }
        Preference preferenceFindPreference2 = findPreference("sensor_analytics_title");
        if (preferenceFindPreference2 != null) {
            boolean z2 = SharedPreferenceUtility.getBoolean(getActivity(), SplashActivity.INCOGNITO_MODE_SENSOR_ANALYTICS_SDK_TOGGLE, false);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Sensor Analytics sdk: ");
            sb2.append(z2 ? "ON" : "OFF");
            preferenceFindPreference2.setSummary(sb2.toString());
        }
        Preference preferenceFindPreference3 = findPreference("sensor_focus_title");
        if (preferenceFindPreference3 != null) {
            boolean z3 = SharedPreferenceUtility.getBoolean(getActivity(), SplashActivity.INCOGNITO_MODE_SENSOR_FOCUS_SDK_TOGGLE, false);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Sensor Focus sdk: ");
            sb3.append(z3 ? "ON" : "OFF");
            preferenceFindPreference3.setSummary(sb3.toString());
        }
        Preference preferenceFindPreference4 = findPreference("apm_title");
        if (preferenceFindPreference4 != null) {
            boolean z4 = SharedPreferenceUtility.getBoolean(getActivity(), SplashActivity.INCOGNITO_MODE_APM_SDK_TOGGLE, false);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("APM sdk: ");
            sb4.append(z4 ? "ON" : "OFF");
            preferenceFindPreference4.setSummary(sb4.toString());
        }
        Preference preferenceFindPreference5 = findPreference("aliyun_tiger_tally_title");
        if (preferenceFindPreference5 != null) {
            boolean z5 = SharedPreferenceUtility.getBoolean(getActivity(), SplashActivity.INCOGNITO_MODE_ALIYUN_TIGER_TALLY_SDK_TOGGLE, false);
            StringBuilder sb5 = new StringBuilder();
            sb5.append("AliyunTigerTally sdk: ");
            sb5.append(z5 ? "ON" : "OFF");
            preferenceFindPreference5.setSummary(sb5.toString());
        }
        Preference preferenceFindPreference6 = findPreference("local_accepted_latest_tnc_version");
        if (preferenceFindPreference6 != null) {
            preferenceFindPreference6.setSummary("localAcceptedLatestTncVersion: " + SharedPreferenceUtility.getInt(getActivity(), Utils.PRIVATE_POLICY_ACP_VERSION, 0));
        }
        Preference preferenceFindPreference7 = findPreference("acp_tnc_version");
        if (preferenceFindPreference7 != null) {
            preferenceFindPreference7.setSummary("acpTncVersion: " + TncDialog.getAcpTncVersion(this.acpUtils));
        }
        ListPreference listPreference5 = (ListPreference) findPreference("debug_loglevel");
        if (listPreference5 != null) {
            String[] strArr4 = LOG_LEVELS;
            listPreference5.setEntries(strArr4);
            listPreference5.setEntryValues(strArr4);
            listPreference5.setValueIndex(this.settings.getConfig().getLoggingLevel());
            listPreference5.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.8
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    int iIndexOf = Lists.newArrayList(SettingsFragment.LOG_LEVELS).indexOf(obj);
                    SettingsFragment settingsFragment = SettingsFragment.this;
                    settingsFragment.settings.changeLogLevel(settingsFragment.getActivity(), iIndexOf);
                    return true;
                }
            });
        }
        if (((PreferenceCategory) findPreference("ticket_sales_feature")) != null) {
            CheckBoxPreference checkBoxPreference9 = (CheckBoxPreference) findPreference("ticket_sales_screenshot");
            if (checkBoxPreference9 != null) {
                checkBoxPreference9.setEnabled(true);
                checkBoxPreference9.setChecked(this.settings.getConfig().getTicketSalesScreenshotEnabled());
                checkBoxPreference9.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.9
                    @Override // android.preference.Preference.OnPreferenceChangeListener
                    public boolean onPreferenceChange(Preference preference, Object obj) {
                        SettingsFragment settingsFragment = SettingsFragment.this;
                        settingsFragment.settings.setTicketSalesScreenshotEnabled(settingsFragment.getActivity(), ((Boolean) obj).booleanValue());
                        return true;
                    }
                });
            }
            CheckBoxPreference checkBoxPreference10 = (CheckBoxPreference) findPreference("ticket_sales_hybrid");
            if (checkBoxPreference10 != null) {
                checkBoxPreference10.setEnabled(true);
                checkBoxPreference10.setChecked(this.settings.getConfig().isForceTicketSalesHybrid());
                checkBoxPreference10.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.10
                    @Override // android.preference.Preference.OnPreferenceChangeListener
                    public boolean onPreferenceChange(Preference preference, Object obj) {
                        SettingsFragment settingsFragment = SettingsFragment.this;
                        settingsFragment.settings.setForceTicketSalesHybrid(settingsFragment.getActivity(), ((Boolean) obj).booleanValue());
                        return true;
                    }
                });
            }
            CheckBoxPreference checkBoxPreference11 = (CheckBoxPreference) findPreference("buy_pass_enable");
            if (checkBoxPreference11 != null) {
                checkBoxPreference11.setEnabled(true);
                checkBoxPreference11.setChecked(this.settings.getConfig().isBuyPassEnable());
                checkBoxPreference11.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.11
                    @Override // android.preference.Preference.OnPreferenceChangeListener
                    public boolean onPreferenceChange(Preference preference, Object obj) {
                        SettingsFragment settingsFragment = SettingsFragment.this;
                        settingsFragment.settings.setBuyPassEnable(settingsFragment.getActivity(), ((Boolean) obj).booleanValue());
                        return true;
                    }
                });
            }
            final DatePickerPreference datePickerPreference = (DatePickerPreference) findPreference("ticket_sales_time_machine");
            if (datePickerPreference != null) {
                Calendar ticketSalesSellableOnDate = this.settings.getConfig().getTicketSalesSellableOnDate();
                final Time time = new Time(TimeZone.getTimeZone(ZULU_TIMEZONE_ID), Locale.US);
                if (ticketSalesSellableOnDate == null) {
                    ticketSalesSellableOnDate = time.getNowTrimedCalendar();
                }
                datePickerPreference.setDate(ticketSalesSellableOnDate, ticketSalesSellableOnDate.getTimeZone());
                datePickerPreference.setSummary(getString(R.string.ticket_sales_sellable_on_date, time.getFullLongTimeWithTimezoneFormatter().format(ticketSalesSellableOnDate.getTime())));
                datePickerPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.12
                    @Override // android.preference.Preference.OnPreferenceChangeListener
                    public boolean onPreferenceChange(Preference preference, Object obj) {
                        Calendar calendar = (Calendar) obj;
                        SettingsFragment settingsFragment = SettingsFragment.this;
                        settingsFragment.settings.setTicketSalesSellableOnDate(settingsFragment.getActivity(), calendar);
                        datePickerPreference.setSummary(SettingsFragment.this.getString(R.string.ticket_sales_sellable_on_date, time.getFullLongTimeWithTimezoneFormatter().format(calendar.getTime())));
                        return true;
                    }
                });
            }
        }
        Preference preferenceFindPreference8 = getPreferenceManager().findPreference("force_sync");
        if (preferenceFindPreference8 != null) {
            preferenceFindPreference8.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.13
                @Override // android.preference.Preference.OnPreferenceClickListener
                public boolean onPreferenceClick(Preference preference) {
                    Account[] accountsByType = AccountManager.get(SettingsFragment.this.getActivity().getApplicationContext()).getAccountsByType(SettingsFragment.this.getActivity().getPackageName());
                    if (accountsByType.length <= 0) {
                        throw new RuntimeException("No account found trying to force sync adapter.");
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("force", true);
                    bundle2.putBoolean("expedited", true);
                    ContentResolver.requestSync(accountsByType[0], SettingsFragment.this.appConfiguration.getContentAuthority(), bundle2);
                    return true;
                }
            });
        }
        Preference preferenceFindPreference9 = getPreferenceManager().findPreference("clear_database");
        if (preferenceFindPreference9 != null) {
            preferenceFindPreference9.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.14
                @Override // android.preference.Preference.OnPreferenceClickListener
                public boolean onPreferenceClick(Preference preference) {
                    SharedPreferenceUtility.getSharedPreferences(SettingsFragment.this.getActivity()).edit().clear().commit();
                    SettingsFragment.this.disneySqlite.close();
                    SettingsFragment.this.getActivity().deleteDatabase(SettingsFragment.this.disneySqlite.getDatabaseName());
                    SettingsFragment.this.disneySqlite.getReadableDatabase();
                    return true;
                }
            });
        }
        Preference preferenceFindPreference10 = findPreference("force_crash");
        if (preferenceFindPreference10 != null) {
            preferenceFindPreference10.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment.15
                @Override // android.preference.Preference.OnPreferenceClickListener
                public boolean onPreferenceClick(Preference preference) {
                    throw new RuntimeException("Crash on purpose using the secret settings!!!!!");
                }
            });
        }
        Preference preferenceFindPreference11 = findPreference("map_version");
        if (preferenceFindPreference11 != null) {
            preferenceFindPreference11.setSummary(getCurrentMapVersion());
            findPreference("map_tile_version").setSummary(this.mapConfiguration.getTileMapVersion());
            findPreference("map_tile_local_url").setSummary(ParkConstants.MAP_TILE_LOCAL_DEFAULT_HOST);
            findPreference("map_tile_acp_config_url").setSummary(this.acpUtils.getMapSettingEntity().getAndroidMapTileURL());
            findPreference("map_tile_current_use_url").setSummary(this.mapConfiguration.getMapUrl());
        }
        EditTextPreference editTextPreference2 = (EditTextPreference) findPreference("local_address");
        if (editTextPreference2 != null && !TextUtils.isEmpty(this.settings.getConfig().getLocalAddress())) {
            final String localAddress = this.settings.getConfig().getLocalAddress();
            editTextPreference2.setSummary(localAddress);
            editTextPreference2.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment$$ExternalSyntheticLambda4
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return SettingsFragment.$r8$lambda$EPAMIGvf4fvUf7KogaoN4Ec7ePA(this.f$0, localAddress, preference, obj);
                }
            });
        }
        EditTextPreference editTextPreference3 = (EditTextPreference) findPreference("local_tab_router_for_home");
        if (editTextPreference3 != null) {
            editTextPreference3.setSummary(this.settings.getConfig().getLocalTabRouterForHome());
            editTextPreference3.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment$$ExternalSyntheticLambda5
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return SettingsFragment.m2604$r8$lambda$MY5j7dhjtJnyVVK2MsVXYkovs(this.f$0, preference, obj);
                }
            });
        }
        EditTextPreference editTextPreference4 = (EditTextPreference) findPreference("local_tab_router_for_mall");
        if (editTextPreference4 != null) {
            editTextPreference4.setSummary(this.settings.getConfig().getLocalTabRouterForMall());
            editTextPreference4.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment$$ExternalSyntheticLambda6
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return SettingsFragment.$r8$lambda$tG5O_z7cHeTSTnDsRmoqPoLdcUQ(this.f$0, preference, obj);
                }
            });
        }
        EditTextPreference editTextPreference5 = (EditTextPreference) findPreference("local_tab_router_for_my_center");
        if (editTextPreference5 != null) {
            editTextPreference5.setSummary(this.settings.getConfig().getLocalTabRouterForMyCenter());
            editTextPreference5.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment$$ExternalSyntheticLambda7
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return SettingsFragment.$r8$lambda$ySJA3UPpGr3rDcrsVeqS4r_SxtE(this.f$0, preference, obj);
                }
            });
        }
        EditTextPreference editTextPreference6 = (EditTextPreference) findPreference("change_tab_items_by_tabCategory");
        if (editTextPreference6 != null) {
            editTextPreference6.setSummary(this.settings.getConfig().getChangeTabItemsByTabCategory());
            editTextPreference6.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.disney.wdpro.park.fragments.SettingsFragment$$ExternalSyntheticLambda8
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return SettingsFragment.$r8$lambda$669QkzHOQGtDhcm637sd1Br1UvE(this.f$0, preference, obj);
                }
            });
        }
    }
}
