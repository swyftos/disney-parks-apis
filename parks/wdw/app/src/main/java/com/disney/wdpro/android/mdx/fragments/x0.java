package com.disney.wdpro.android.mdx.fragments;

import android.os.Bundle;
import android.widget.Toast;
import androidx.preference.CheckBoxPreference;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.SwitchPreferenceCompat;
import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.park.fragments.r4;
import com.squareup.picasso.Picasso;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes33.dex */
public class x0 extends r4 {
    private static final String MIN = " min";
    private static final String SEC = " sec";

    @Inject
    protected c5 mdxSecretConfig;

    @Inject
    protected com.disney.wdpro.android.mdx.application.g mdxSession;

    @Inject
    protected OppDataStorageManager oppDataStorageManager;

    @Inject
    @Named("OPP_MOO_APP_SETTINGS")
    protected com.disney.wdpro.commons.settings.b oppMooSettings;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean A4(Preference preference, Object obj) {
        this.mdxSecretConfig.setMooArrivalWindowTimeRange(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean B4(Preference preference, Object obj) {
        Set set = obj instanceof Set ? (Set) obj : Collections.EMPTY_SET;
        HashMap<CharSequence, Boolean> map = new HashMap<>();
        for (CharSequence charSequence : ((MultiSelectListPreference) preference).X0()) {
            map.put(charSequence, Boolean.valueOf(set.contains(charSequence.toString())));
        }
        G4(map);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean C4(Preference preference, Object obj) {
        this.mdxSecretConfig.setServiceTimeout(Integer.parseInt(obj.toString()));
        preference.A0(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean D4(Preference preference, Object obj) {
        this.mdxSecretConfig.w0(((Boolean) obj).booleanValue());
        return true;
    }

    public static /* synthetic */ boolean E3(String[] strArr, Preference preference, Object obj) {
        preference.A0(strArr[Integer.parseInt((String) obj)]);
        return true;
    }

    private void E4() {
        CheckBoxPreference checkBoxPreferenceY;
        if (y(getString(vk.k.mdx_settings_hawkeye_features_category_key)) == null || (checkBoxPreferenceY = y(getString(vk.k.mdx_settings_hawkeye_enabled_key))) == null) {
            return;
        }
        checkBoxPreferenceY.p0(true);
        checkBoxPreferenceY.L0(this.mdxSecretConfig.d());
        checkBoxPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.q0
            public final boolean a(Preference preference, Object obj) {
                return this.a.D4(preference, obj);
            }
        });
    }

    public static /* synthetic */ boolean G3(Preference preference, Object obj) {
        preference.A0(((String) obj) + MIN);
        return true;
    }

    private void G4(HashMap<CharSequence, Boolean> map) {
        for (Map.Entry<CharSequence, Boolean> entry : map.entrySet()) {
            H4(Integer.parseInt(entry.getKey().toString()), entry.getValue().booleanValue());
        }
    }

    private void H4(int i, boolean z) {
        if (i == 0) {
            this.mdxSecretConfig.setSoftLaunchEnabled(z);
            return;
        }
        if (i == 1) {
            this.mdxSecretConfig.A0(z);
            return;
        }
        if (i == 2) {
            this.mdxSecretConfig.B0(z);
        } else if (i == 3) {
            this.mdxSecretConfig.z0(z);
        } else {
            if (i != 4) {
                return;
            }
            this.mdxSecretConfig.y0(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean T3(String[] strArr, Preference preference, Object obj) {
        int i = Integer.parseInt((String) obj);
        preference.A0(strArr[i]);
        this.mdxSecretConfig.setOppVnSelectedEnvironmentIndex(i);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean U3(Preference preference, Object obj) {
        this.mdxSecretConfig.u0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean V3(Preference preference, Object obj) {
        Boolean bool = (Boolean) obj;
        Picasso.get().setIndicatorsEnabled(bool.booleanValue());
        Picasso.get().setLoggingEnabled(bool.booleanValue());
        this.mdxSecretConfig.t0(bool.booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean W3(Preference preference, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            Toast.makeText(requireContext(), "To enable FragmentManager debug logging, run:\nadb shell setprop log.tag.FragmentManager VERBOSE", 1).show();
        } else {
            Toast.makeText(requireContext(), "To disable FragmentManager debug logging, run:\nadb shell setprop log.tag.FragmentManager INFO", 1).show();
        }
        this.mdxSecretConfig.s0(bool.booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean X3(CheckBoxPreference checkBoxPreference, Preference preference, Object obj) {
        Boolean bool = (Boolean) obj;
        checkBoxPreference.L0(bool.booleanValue());
        this.mdxSecretConfig.x0(bool.booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Y3(ListPreference listPreference, Preference preference, Object obj) {
        listPreference.A0((String) obj);
        Toast.makeText(requireContext(), "Restart app to have analytics config change take effect", 1).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Z3(Preference preference, Object obj) {
        String str = (String) obj;
        preference.A0(str + MIN);
        this.mdxSecretConfig.v0(Integer.parseInt(str));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a4(Preference preference) {
        this.mdxSession.b();
        ((r4) this).authenticationManager.logout();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b4(Preference preference, Object obj) {
        String str = (String) obj;
        preference.A0(str);
        if ("automatic".equals(str)) {
            this.oppMooSettings.b(((r4) this).appSettings.f());
            this.mdxSecretConfig.setMooAutomaticEnvironmentSelected(true);
        } else {
            this.oppMooSettings.b(str);
            this.mdxSecretConfig.setMooAutomaticEnvironmentSelected(false);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c4(Preference preference, Object obj) {
        String str = (String) obj;
        this.mdxSecretConfig.setMagicBleFeatureState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean d4(Preference preference, Object obj) {
        String str = (String) obj;
        this.mdxSecretConfig.setMagicBleAdvertiseOutsideGeofenceState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean e4(Preference preference, Object obj) {
        String str = (String) obj;
        this.mdxSecretConfig.setLocationRegionsFeatureState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean f4(Preference preference, Object obj) {
        String str = (String) obj;
        this.mdxSecretConfig.setVpwFeatureState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean g4(Preference preference, Object obj) {
        String str = (String) obj;
        this.mdxSecretConfig.setDetailViewSecureState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean h4(Preference preference, Object obj) {
        String str = (String) obj;
        this.mdxSecretConfig.setArPlusExploreState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean i4(Preference preference, Object obj) {
        String str = (String) obj;
        this.mdxSecretConfig.setArPlusUnlockState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean j4(Preference preference, Object obj) {
        String str = (String) obj;
        this.mdxSecretConfig.setLensesGroupId(yk.a.from(str));
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean k4(Preference preference, Object obj) {
        String str = (String) obj;
        this.mdxSecretConfig.setArPlusState(com.disney.wdpro.commons.settings.f.b.from(str));
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean l4(Preference preference, Object obj) {
        String str = (String) obj;
        this.mdxSecretConfig.setLocationRegionParentId(str);
        preference.A0(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean m4(Preference preference, Object obj) {
        this.mdxSecretConfig.setMooPreviewMenuEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean n4(Preference preference, Object obj) {
        this.mdxSecretConfig.setUnifiedCheckoutTicketSalesState(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean o4(Preference preference, Object obj) {
        this.mdxSecretConfig.setUnifiedCheckoutTicketModsState(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean p4(Preference preference, Object obj) {
        this.mdxSecretConfig.setUnifiedCheckoutTicketUpgradesState(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean q4(Preference preference, Object obj) {
        this.mdxSecretConfig.setUnifiedCheckoutSpecialEventsState(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean r4(Preference preference, Object obj) {
        this.mdxSecretConfig.setUnifiedCheckoutMemoryMakerState(com.disney.wdpro.commons.settings.f.b.from((String) obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean s4(Preference preference, Object obj) {
        this.mdxSecretConfig.setUnifiedCheckoutUseMockEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean t4(Preference preference, Object obj) {
        this.mdxSecretConfig.setUnifiedCheckoutBypassPaymentEnabled(((Boolean) obj).booleanValue());
        return true;
    }

    public static /* synthetic */ boolean u3(Preference preference, Object obj) {
        preference.A0(((String) obj) + SEC);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean u4(Preference preference, Object obj) {
        this.mdxSecretConfig.setOverrideEligibility(((Boolean) obj).booleanValue());
        return true;
    }

    public static /* synthetic */ boolean v3(Preference preference, Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean v4(Preference preference, Object obj) {
        this.mdxSecretConfig.setOverrideThemeVisibility(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean w4(Preference preference, Object obj) {
        this.mdxSecretConfig.setOverrideMagicMobileIsActive(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean x4(Preference preference, Object obj) {
        this.mdxSecretConfig.setHybridMenuMinAppVersionOverride(obj.toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean y4(Preference preference, Object obj) {
        this.mdxSecretConfig.setRecommenderGenieVASMockDataState(((Boolean) obj).booleanValue() ? com.disney.wdpro.commons.settings.f.b.ENABLED : com.disney.wdpro.commons.settings.f.b.DISABLED);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean z4(Preference preference, Object obj) {
        this.mdxSecretConfig.C0(((Boolean) obj).booleanValue());
        return true;
    }

    protected void F4(String str, yk.a aVar, List<String> list, Preference.c cVar) {
        ListPreference listPreferenceY = y(str);
        if (listPreferenceY != null) {
            String[] strArr = (String[]) list.toArray(new String[0]);
            listPreferenceY.p0(true);
            listPreferenceY.c1(strArr);
            listPreferenceY.d1(strArr);
            if (aVar == null) {
                aVar = yk.a.PRE_PROD_LENS_GROUP;
            }
            listPreferenceY.f1(list.indexOf(aVar.name()));
            listPreferenceY.x0(cVar);
        }
    }

    protected void W2() {
        this.oppDataStorageManager.deleteData();
        super.W2();
    }

    protected void Y2(String str, com.disney.wdpro.commons.settings.f.b bVar, Preference.c cVar) {
        Z2(str, bVar, cVar, false);
    }

    public void onCreate(Bundle bundle) {
        super/*androidx.preference.g*/.onCreate(bundle);
        h0(vk.m.mdx_settings);
        final String[] stringArray = getResources().getStringArray(vk.b.settings_friends_by_plans_url_entries);
        ListPreference listPreferenceA = m0().a("friends_by_plans_url");
        if (listPreferenceA != null) {
            listPreferenceA.A0(stringArray[Integer.parseInt(listPreferenceA.a1())]);
            listPreferenceA.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.i
                public final boolean a(Preference preference, Object obj) {
                    return x0.E3(stringArray, preference, obj);
                }
            });
        }
        final String[] stringArray2 = getResources().getStringArray(vk.b.settings_opp_vn_env_name_keys);
        ListPreference listPreferenceA2 = m0().a("opp_dine_venuenext_env");
        if (listPreferenceA2 != null) {
            listPreferenceA2.A0(stringArray2[Integer.parseInt(listPreferenceA2.a1())]);
            listPreferenceA2.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.k
                public final boolean a(Preference preference, Object obj) {
                    return this.a.T3(stringArray2, preference, obj);
                }
            });
        }
        ListPreference listPreferenceA3 = m0().a("opp_dine_moo_environment");
        String[] strArrR1 = R1(new String[]{"automatic"});
        if (listPreferenceA3 != null) {
            listPreferenceA3.d1(strArrR1);
            listPreferenceA3.c1(strArrR1);
            listPreferenceA3.A0(listPreferenceA3.a1());
            listPreferenceA3.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.w
                public final boolean a(Preference preference, Object obj) {
                    return this.a.b4(preference, obj);
                }
            });
        }
        SwitchPreferenceCompat switchPreferenceCompatY = y(getString(vk.k.settings_mobile_order_preview_menu));
        if (switchPreferenceCompatY != null) {
            switchPreferenceCompatY.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.i0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.m4(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceY = y(getString(vk.k.settings_mobile_order_hybrid_menu_min_app_version_override));
        if (editTextPreferenceY != null) {
            editTextPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.j0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.x4(preference, obj);
                }
            });
        }
        SwitchPreferenceCompat switchPreferenceCompatY2 = y("recommender_genie_vas_mock_data_toggle_key");
        if (switchPreferenceCompatY2 != null) {
            switchPreferenceCompatY2.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.k0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.y4(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY = y("vq_party_rac_toggle_key");
        if (checkBoxPreferenceY != null) {
            checkBoxPreferenceY.L0(this.mdxSecretConfig.getVqPartyRacEnabled());
            checkBoxPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.l0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.z4(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceY2 = y(getString(vk.k.settings_mobile_order_arrival_window_time_range));
        if (editTextPreferenceY2 != null) {
            editTextPreferenceY2.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.m0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.A4(preference, obj);
                }
            });
        }
        MultiSelectListPreference multiSelectListPreferenceY = y("use_soft_launch_config");
        if (multiSelectListPreferenceY != null) {
            multiSelectListPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.n0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.B4(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceY3 = y(getString(vk.k.default_service_timeout_key));
        if (editTextPreferenceY3 != null) {
            editTextPreferenceY3.A0(String.valueOf(this.mdxSecretConfig.getServiceTimeout()));
            editTextPreferenceY3.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.o0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.C4(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY2 = y(getString(vk.k.settings_use_env2_redirect_key));
        if (checkBoxPreferenceY2 != null) {
            checkBoxPreferenceY2.L0(this.mdxSecretConfig.l0());
            checkBoxPreferenceY2.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.t
                public final boolean a(Preference preference, Object obj) {
                    return this.a.U3(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY3 = y(getString(vk.k.settings_debug_picasso_key));
        if (checkBoxPreferenceY3 != null) {
            checkBoxPreferenceY3.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.e0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.V3(preference, obj);
                }
            });
        }
        CheckBoxPreference checkBoxPreferenceY4 = y(getString(vk.k.settings_debug_fragment_key));
        if (checkBoxPreferenceY4 != null) {
            checkBoxPreferenceY4.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.p0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.W3(preference, obj);
                }
            });
        }
        final CheckBoxPreference checkBoxPreferenceY5 = y(getString(vk.k.settings_photopass_ab_testing_key));
        if (checkBoxPreferenceY5 != null) {
            checkBoxPreferenceY5.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.r0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.X3(checkBoxPreferenceY5, preference, obj);
                }
            });
        }
        final ListPreference listPreferenceY = y(getString(vk.k.settings_analytics_config_key));
        if (listPreferenceY != null) {
            listPreferenceY.A0(listPreferenceY.a1());
            listPreferenceY.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.s0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.Y3(listPreferenceY, preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceY4 = y(getString(vk.k.settings_waittimes_ttl_key));
        if (editTextPreferenceY4 != null) {
            editTextPreferenceY4.A0(editTextPreferenceY4.X0() + MIN);
            editTextPreferenceY4.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.t0
                public final boolean a(Preference preference, Object obj) {
                    return x0.G3(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceY5 = y(getString(vk.k.settings_friends_ttl_key));
        if (editTextPreferenceY5 != null) {
            editTextPreferenceY5.A0(editTextPreferenceY5.X0() + MIN);
            editTextPreferenceY5.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.u0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.Z3(preference, obj);
                }
            });
        }
        EditTextPreference editTextPreferenceY6 = y(getString(vk.k.settings_network_monitor_interval_key));
        if (editTextPreferenceY6 != null) {
            editTextPreferenceY6.A0(editTextPreferenceY6.X0() + SEC);
            editTextPreferenceY6.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.v0
                public final boolean a(Preference preference, Object obj) {
                    return x0.u3(preference, obj);
                }
            });
        }
        PreferenceCategory preferenceCategoryY = y(getString(vk.k.settings_gated_key));
        if (preferenceCategoryY != null) {
            for (am.b bVar : am.b.values()) {
                androidx.fragment.app.r activity = getActivity();
                if (activity != null) {
                    CheckBoxPreference checkBoxPreference = new CheckBoxPreference(activity);
                    checkBoxPreference.u0(bVar.getPreferenceKey());
                    checkBoxPreference.L0(bVar.isActive(activity));
                    if (bVar.getSummary() != null) {
                        checkBoxPreference.A0(bVar.getSummary());
                    }
                    checkBoxPreference.D0(bVar.getTitle());
                    checkBoxPreference.p0(!bVar.isDefaultActive());
                    preferenceCategoryY.L0(checkBoxPreference);
                }
            }
        }
        CheckBoxPreference checkBoxPreferenceY6 = y("show_all_gated_features");
        if (checkBoxPreferenceY6 != null) {
            checkBoxPreferenceY6.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.w0
                public final boolean a(Preference preference, Object obj) {
                    return x0.v3(preference, obj);
                }
            });
        }
        Preference preferenceY = y(getString(vk.k.settings_invalidate_auth_button_key));
        if (preferenceY != null) {
            preferenceY.y0(new Preference.d() { // from class: com.disney.wdpro.android.mdx.fragments.j
                public final boolean a(Preference preference) {
                    return this.a.a4(preference);
                }
            });
        }
        Y2(getString(vk.k.mdx_settings_mble_feature_state_override_key), this.mdxSecretConfig.getMagicBleFeatureState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.l
            public final boolean a(Preference preference, Object obj) {
                return this.a.c4(preference, obj);
            }
        });
        Y2(getString(vk.k.mdx_settings_mble_advertise_outside_geofence_key), this.mdxSecretConfig.getMagicBleAdvertiseOutsideGeofenceState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.m
            public final boolean a(Preference preference, Object obj) {
                return this.a.d4(preference, obj);
            }
        });
        Y2(getString(vk.k.mdx_settings_mble_location_region_feature_state_override_key), this.mdxSecretConfig.getLocationRegionsFeatureState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.n
            public final boolean a(Preference preference, Object obj) {
                return this.a.e4(preference, obj);
            }
        });
        Y2(getString(vk.k.mdx_settings_photo_pass_vpw_feature_state_key), this.mdxSecretConfig.getVpwFeatureState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.o
            public final boolean a(Preference preference, Object obj) {
                return this.a.f4(preference, obj);
            }
        });
        Y2(getString(vk.k.mdx_settings_photo_pass_secure_detail_view_key), this.mdxSecretConfig.getDetailViewSecureState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.p
            public final boolean a(Preference preference, Object obj) {
                return this.a.g4(preference, obj);
            }
        });
        Y2(getString(vk.k.mdx_settings_photo_pass_ar_plus_explore_feature_key), this.mdxSecretConfig.getArPlusExploreState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.q
            public final boolean a(Preference preference, Object obj) {
                return this.a.h4(preference, obj);
            }
        });
        Y2(getString(vk.k.mdx_settings_photo_pass_ar_plus_unlock_feature_key), this.mdxSecretConfig.getArPlusUnlockState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.r
            public final boolean a(Preference preference, Object obj) {
                return this.a.i4(preference, obj);
            }
        });
        F4(getString(vk.k.mdx_settings_photo_pass_ar_plus_lenses_group_key), this.mdxSecretConfig.getLensesGroupId(), yk.a.getLensesGroupIds(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.s
            public final boolean a(Preference preference, Object obj) {
                return this.a.j4(preference, obj);
            }
        });
        Y2(getString(vk.k.mdx_settings_photo_pass_ar_plus_feature_key), this.mdxSecretConfig.getArPlusState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.u
            public final boolean a(Preference preference, Object obj) {
                return this.a.k4(preference, obj);
            }
        });
        EditTextPreference editTextPreferenceY7 = y(getString(vk.k.mdx_settings_mble_location_region_parent_id_key));
        if (editTextPreferenceY7 != null) {
            editTextPreferenceY7.A0(editTextPreferenceY7.X0());
            editTextPreferenceY7.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.v
                public final boolean a(Preference preference, Object obj) {
                    return this.a.l4(preference, obj);
                }
            });
        }
        if (y(getString(vk.k.mdx_settings_unified_checkout_feature_key)) != null) {
            Y2(getString(vk.k.mdx_settings_unified_checkout_ticket_sales_key), this.mdxSecretConfig.getUnifiedCheckoutTicketSalesState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.x
                public final boolean a(Preference preference, Object obj) {
                    return this.a.n4(preference, obj);
                }
            });
            Y2(getString(vk.k.mdx_settings_unified_checkout_ticket_mods_key), this.mdxSecretConfig.getUnifiedCheckoutTicketModsState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.y
                public final boolean a(Preference preference, Object obj) {
                    return this.a.o4(preference, obj);
                }
            });
            Y2(getString(vk.k.mdx_settings_unified_checkout_ticket_upgrades_key), this.mdxSecretConfig.getUnifiedCheckoutTicketUpgradesState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.z
                public final boolean a(Preference preference, Object obj) {
                    return this.a.p4(preference, obj);
                }
            });
            Y2(getString(vk.k.mdx_settings_unified_checkout_special_events_key), this.mdxSecretConfig.getUnifiedCheckoutSpecialEventsState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.a0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.q4(preference, obj);
                }
            });
            Y2(getString(vk.k.mdx_settings_unified_checkout_memory_maker_key), this.mdxSecretConfig.getUnifiedCheckoutMemoryMakerState(), new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.b0
                public final boolean a(Preference preference, Object obj) {
                    return this.a.r4(preference, obj);
                }
            });
            CheckBoxPreference checkBoxPreferenceY7 = y(getString(vk.k.mdx_settings_unified_checkout_use_mock_key));
            if (checkBoxPreferenceY7 != null) {
                checkBoxPreferenceY7.p0(true);
                checkBoxPreferenceY7.L0(this.mdxSecretConfig.isUnifiedCheckoutUseMockEnabled());
                checkBoxPreferenceY7.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.c0
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.s4(preference, obj);
                    }
                });
            }
            CheckBoxPreference checkBoxPreferenceY8 = y(getString(vk.k.mdx_settings_unified_checkout_bypass_payment_key));
            if (checkBoxPreferenceY8 != null) {
                checkBoxPreferenceY8.p0(true);
                checkBoxPreferenceY8.L0(this.mdxSecretConfig.isUnifiedCheckoutBypassPaymentEnabled());
                checkBoxPreferenceY8.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.d0
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.t4(preference, obj);
                    }
                });
            }
        }
        if (y(getString(vk.k.mdx_settings_magic_mobile_feature_key)) != null) {
            CheckBoxPreference checkBoxPreferenceY9 = y(getString(vk.k.mdx_settings_magic_mobile_eligibility_key));
            if (checkBoxPreferenceY9 != null) {
                checkBoxPreferenceY9.p0(true);
                checkBoxPreferenceY9.L0(this.mdxSecretConfig.getOverrideEligibility());
                checkBoxPreferenceY9.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.f0
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.u4(preference, obj);
                    }
                });
            }
            CheckBoxPreference checkBoxPreferenceY10 = y(getString(vk.k.mdx_settings_magic_mobile_theme_visibility_key));
            if (checkBoxPreferenceY10 != null) {
                checkBoxPreferenceY10.p0(true);
                checkBoxPreferenceY10.L0(this.mdxSecretConfig.getOverrideThemeVisibility());
                checkBoxPreferenceY10.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.g0
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.v4(preference, obj);
                    }
                });
            }
            CheckBoxPreference checkBoxPreferenceY11 = y(getString(vk.k.mdx_setting_magic_mobile_is_active_override_key));
            if (checkBoxPreferenceY11 != null) {
                checkBoxPreferenceY11.p0(true);
                checkBoxPreferenceY11.L0(this.mdxSecretConfig.getOverrideMagicMobileIsActive());
                checkBoxPreferenceY11.x0(new Preference.c() { // from class: com.disney.wdpro.android.mdx.fragments.h0
                    public final boolean a(Preference preference, Object obj) {
                        return this.a.w4(preference, obj);
                    }
                });
            }
        }
        E4();
    }
}
