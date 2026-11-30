package com.disney.wdpro.dlr.settings;

import android.os.Bundle;
import androidx.preference.CheckBoxPreference;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.SwitchPreferenceCompat;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.park.fragments.r4;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class DLRSettingsFragment extends r4 {

    @Inject
    public DLRSecretConfig dlrSecretConfig;

    @Inject
    public OppDataStorageManager oppDataStorageManager;

    @Inject
    @Named("OPP_MOO_APP_SETTINGS")
    protected com.disney.wdpro.commons.settings.b oppMooSettings;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$0(Preference preference, Object obj) {
        this.dlrSecretConfig.setMooPreviewMenuEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$1(Preference preference, Object obj) {
        this.dlrSecretConfig.setMooArrivalWindowTimeRange((String) obj);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$10(Preference preference, Object obj) {
        String str = (String) obj;
        this.dlrSecretConfig.setArPlusUnlockState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$11(Preference preference, Object obj) {
        String str = (String) obj;
        this.dlrSecretConfig.setLensesGroupId(xk.a.from(str));
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$12(Preference preference, Object obj) {
        String str = (String) obj;
        this.dlrSecretConfig.setLocationRegionsFeatureState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$13(Preference preference, Object obj) {
        String str = (String) obj;
        this.dlrSecretConfig.setLocationRegionParentId(str);
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$14(Preference preference, Object obj) {
        this.dlrSecretConfig.setUnifiedCheckoutTicketSalesState(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$15(Preference preference, Object obj) {
        this.dlrSecretConfig.setUnifiedCheckoutSpecialEventsState(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$16(Preference preference, Object obj) {
        this.dlrSecretConfig.setUnifiedCheckoutUseMockEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$17(Preference preference, Object obj) {
        this.dlrSecretConfig.setUnifiedCheckoutBypassPaymentEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$2(Preference preference, Object obj) {
        this.dlrSecretConfig.setHybridMenuMinAppVersionOverride(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$3(Preference preference, Object obj) {
        String str = (String) obj;
        this.dlrSecretConfig.setMagicBleFeatureState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$4(Preference preference, Object obj) {
        String str = (String) obj;
        this.dlrSecretConfig.setMagicBleAdvertiseOutsideGeofenceState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$5(Preference preference, Object obj) {
        String str = (String) obj;
        this.dlrSecretConfig.setDetailViewSecureState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$6(Preference preference, Object obj) {
        this.dlrSecretConfig.setRecommenderGenieVASMockDataState(((Boolean) obj).booleanValue() ? com.disney.wdpro.commons.settings.f.b.ENABLED : com.disney.wdpro.commons.settings.f.b.DISABLED);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$7(Preference preference, Object obj) {
        this.dlrSecretConfig.setVqPartyRacEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$8(Preference preference, Object obj) {
        String str = (String) obj;
        this.dlrSecretConfig.setArPlusState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$9(Preference preference, Object obj) {
        String str = (String) obj;
        this.dlrSecretConfig.setArPlusExploreState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.y0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$populateHawkeyeToggles$18(Preference preference, Object obj) {
        this.dlrSecretConfig.setOverrideHawkeyeEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setMOOSummaryAndListener$19(Preference preference, Object obj) {
        String str = (String) obj;
        preference.y0(str);
        if ("automatic".equals(str)) {
            this.oppMooSettings.b(((r4) this).appSettings.f());
            this.dlrSecretConfig.setMooAutomaticEnvironmentSelected(true);
        } else {
            this.oppMooSettings.b(str);
            this.dlrSecretConfig.setMooAutomaticEnvironmentSelected(false);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setOPPSummaryAndListener$20(String[] strArr, Preference preference, Object obj) {
        int i = Integer.parseInt((String) obj);
        preference.y0(strArr[i]);
        this.dlrSecretConfig.setOppVnSelectedEnvironmentIndex(i);
        return true;
    }

    private void populateHawkeyeToggles() {
        CheckBoxPreference checkBoxPreferenceFindPreference;
        if (findPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_hawkeye_features_category_key)) == null || (checkBoxPreferenceFindPreference = findPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_hawkeye_enabled_key))) == null) {
            return;
        }
        checkBoxPreferenceFindPreference.o0(true);
        checkBoxPreferenceFindPreference.J0(this.dlrSecretConfig.getOverrideHawkeyeEnabled());
        checkBoxPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.m
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$populateHawkeyeToggles$18(preference, obj);
            }
        });
    }

    private void setMOOSummaryAndListener() {
        String[] strArrAvailableEnvironments = availableEnvironments(new String[]{"automatic"});
        ListPreference listPreferenceFindPreference = findPreference("opp_dine_moo_environment");
        if (listPreferenceFindPreference == null) {
            return;
        }
        listPreferenceFindPreference.b1(strArrAvailableEnvironments);
        listPreferenceFindPreference.a1(strArrAvailableEnvironments);
        listPreferenceFindPreference.y0(listPreferenceFindPreference.Y0());
        listPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.l
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$setMOOSummaryAndListener$19(preference, obj);
            }
        });
    }

    private void setOPPSummaryAndListener() {
        final String[] stringArray = getResources().getStringArray(com.disney.wdpro.dlr.p.settings_opp_vn_env_name_keys);
        ListPreference listPreferenceFindPreference = findPreference("opp_dine_venuenext_env");
        if (listPreferenceFindPreference == null) {
            return;
        }
        listPreferenceFindPreference.y0(stringArray[Integer.parseInt(listPreferenceFindPreference.Y0())]);
        listPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.o
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$setOPPSummaryAndListener$20(stringArray, preference, obj);
            }
        });
    }

    public void onCreate(Bundle bundle) {
        super/*androidx.preference.g*/.onCreate(bundle);
        addPreferencesFromResource(com.disney.wdpro.dlr.u.dlr_settings);
        setOPPSummaryAndListener();
        setMOOSummaryAndListener();
        SwitchPreferenceCompat switchPreferenceCompatFindPreference = findPreference(getString(com.disney.wdpro.dlr.t.settings_mobile_order_preview_menu));
        if (switchPreferenceCompatFindPreference != null) {
            switchPreferenceCompatFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.c
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreate$0(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceFindPreference = findPreference(getString(com.disney.wdpro.dlr.t.settings_mobile_order_arrival_window_time_range));
        if (editTextPreferenceFindPreference != null) {
            editTextPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.w
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreate$1(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceFindPreference2 = findPreference(getString(com.disney.wdpro.dlr.t.settings_mobile_order_hybrid_menu_min_app_version_override));
        if (editTextPreferenceFindPreference2 != null) {
            editTextPreferenceFindPreference2.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.d
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreate$2(preference, obj);
                }
            });
        }
        populateRemoteConfigListPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_mble_feature_state_override_key), this.dlrSecretConfig.getMagicBleFeatureState(), new Preference.c() { // from class: com.disney.wdpro.dlr.settings.e
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$onCreate$3(preference, obj);
            }
        });
        populateRemoteConfigListPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_mble_advertise_outside_geofence_key), this.dlrSecretConfig.getMagicBleAdvertiseOutsideGeofenceState(), new Preference.c() { // from class: com.disney.wdpro.dlr.settings.f
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$onCreate$4(preference, obj);
            }
        });
        populateRemoteConfigListPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_photo_pass_secure_detail_view_key), this.dlrSecretConfig.getDetailViewSecureState(), new Preference.c() { // from class: com.disney.wdpro.dlr.settings.g
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$onCreate$5(preference, obj);
            }
        });
        SwitchPreferenceCompat switchPreferenceCompatFindPreference2 = findPreference("recommender_genie_vas_mock_data_toggle_key");
        if (switchPreferenceCompatFindPreference2 != null) {
            switchPreferenceCompatFindPreference2.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.h
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreate$6(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceFindPreference = findPreference("vq_party_rac_toggle_key");
        if (checkBoxPreferenceFindPreference != null) {
            checkBoxPreferenceFindPreference.J0(this.dlrSecretConfig.getVqPartyRacEnabled());
            checkBoxPreferenceFindPreference.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.i
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreate$7(preference, obj);
                }
            });
        }
        populateRemoteConfigListPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_photo_pass_ar_plus_feature_key), this.dlrSecretConfig.getArPlusState(), new Preference.c() { // from class: com.disney.wdpro.dlr.settings.j
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$onCreate$8(preference, obj);
            }
        });
        populateRemoteConfigListPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_photo_pass_ar_plus_explore_feature_key), this.dlrSecretConfig.getArPlusExploreState(), new Preference.c() { // from class: com.disney.wdpro.dlr.settings.k
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$onCreate$9(preference, obj);
            }
        });
        populateRemoteConfigListPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_photo_pass_ar_plus_unlock_feature_key), this.dlrSecretConfig.getArPlusUnlockState(), new Preference.c() { // from class: com.disney.wdpro.dlr.settings.n
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$onCreate$10(preference, obj);
            }
        });
        populateRemoteConfigListPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_photo_pass_ar_plus_lenses_group_key), this.dlrSecretConfig.getLensesGroupId().name(), xk.a.getLensesGroupIds(), new Preference.c() { // from class: com.disney.wdpro.dlr.settings.p
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$onCreate$11(preference, obj);
            }
        });
        populateRemoteConfigListPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_mble_location_region_feature_state_override_key), this.dlrSecretConfig.getLocationRegionsFeatureState(), new Preference.c() { // from class: com.disney.wdpro.dlr.settings.q
            public final boolean a(Preference preference, Object obj) {
                return this.a.lambda$onCreate$12(preference, obj);
            }
        });
        EditTextPreference editTextPreferenceFindPreference3 = findPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_mble_location_region_parent_id_key));
        if (editTextPreferenceFindPreference3 != null) {
            editTextPreferenceFindPreference3.y0(editTextPreferenceFindPreference3.V0());
            editTextPreferenceFindPreference3.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.r
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreate$13(preference, obj);
                }
            });
        }
        if (findPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_unified_checkout_feature_key)) != null) {
            populateRemoteConfigListPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_unified_checkout_ticket_sales_key), this.dlrSecretConfig.getUnifiedCheckoutTicketSalesState(), new Preference.c() { // from class: com.disney.wdpro.dlr.settings.s
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreate$14(preference, obj);
                }
            });
            populateRemoteConfigListPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_unified_checkout_special_events_key), this.dlrSecretConfig.getUnifiedCheckoutSpecialEventsState(), new Preference.c() { // from class: com.disney.wdpro.dlr.settings.t
                public final boolean a(Preference preference, Object obj) {
                    return this.a.lambda$onCreate$15(preference, obj);
                }
            });
            CheckBoxPreference checkBoxPreferenceFindPreference2 = findPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_unified_checkout_use_mock_key));
            if (checkBoxPreferenceFindPreference2 != null) {
                checkBoxPreferenceFindPreference2.o0(true);
                checkBoxPreferenceFindPreference2.J0(this.dlrSecretConfig.getIsUnifiedCheckoutUseMockEnabled());
                checkBoxPreferenceFindPreference2.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.u
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.lambda$onCreate$16(preference, obj);
                    }
                });
            }
            CheckBoxPreference checkBoxPreferenceFindPreference3 = findPreference(getString(com.disney.wdpro.dlr.t.dlr_settings_unified_checkout_bypass_payment_key));
            if (checkBoxPreferenceFindPreference3 != null) {
                checkBoxPreferenceFindPreference3.o0(true);
                checkBoxPreferenceFindPreference3.J0(this.dlrSecretConfig.getIsUnifiedCheckoutBypassPaymentEnabled());
                checkBoxPreferenceFindPreference3.v0(new Preference.c() { // from class: com.disney.wdpro.dlr.settings.v
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.lambda$onCreate$17(preference, obj);
                    }
                });
            }
        }
        populateHawkeyeToggles();
    }

    protected void onEnvironmentChanged() {
        this.oppDataStorageManager.deleteData();
        super.onEnvironmentChanged();
    }
}
