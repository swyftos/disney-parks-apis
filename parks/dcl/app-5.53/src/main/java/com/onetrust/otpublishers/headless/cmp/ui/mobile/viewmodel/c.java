package com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.onetrust.otpublishers.headless.Internal.Helper.d;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.cmp.h;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.l;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.m;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.n;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.o;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.p;
import com.onetrust.otpublishers.headless.cmp.ui.extensions.i;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTVendorListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTVendorListViewModel.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/viewmodel/OTVendorListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,533:1\n1747#2,3:534\n1747#2,3:537\n1747#2,3:540\n288#2,2:543\n1#3:545\n37#4,2:546\n37#4,2:548\n107#5:550\n79#5,29:551\n*S KotlinDebug\n*F\n+ 1 OTVendorListViewModel.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/viewmodel/OTVendorListViewModel\n*L\n319#1:534,3\n320#1:537,3\n321#1:540,3\n413#1:543,2\n500#1:546,2\n503#1:548,2\n504#1:550\n504#1:551,29\n*E\n"})
public final class c extends AndroidViewModel {
    public final f a;
    public final com.onetrust.otpublishers.headless.cmp.preference.a b;
    public int c;
    public String d;
    public OTPublishersHeadlessSDK e;
    public OTVendorUtils f;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.f g;
    public final MutableLiveData<o> h;
    public final MutableLiveData<String> i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Map<String, String>> k;
    public final MutableLiveData<Map<String, String>> l;
    public final MutableLiveData<List<l>> m;
    public final MutableLiveData<List<l>> n;
    public final MutableLiveData<List<l>> o;

    public static final class a implements ViewModelProvider.Factory {
        public final Application a;

        public a(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.a = application;
        }

        public final <T extends ViewModel> T create(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            return new c(this.a, new f(this.a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Application application, f fVar) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(fVar, "otSharedPreferenceUtils");
        this.a = fVar;
        this.b = new com.onetrust.otpublishers.headless.cmp.preference.a(application);
        this.d = "";
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>(OTVendorListMode.IAB);
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>(new LinkedHashMap());
        this.l = new MutableLiveData<>(new LinkedHashMap());
        this.m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
    }

    public static final void a(c cVar, String str, boolean z) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "vendorMode");
        if (Intrinsics.areEqual(i.a(cVar.i), str)) {
            cVar.j.setValue(Boolean.valueOf(z));
        }
    }

    public final MutableLiveData b() {
        return this.k;
    }

    public final MutableLiveData c() {
        return this.h;
    }

    public final boolean d() {
        return StringsKt.equals(OTVendorListMode.GENERAL, (String) i.a(this.i), true);
    }

    public final boolean e() {
        return StringsKt.equals(OTVendorListMode.IAB, (String) i.a(this.i), true);
    }

    public final boolean f() {
        Object objA = i.a(this.l);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        return !((Map) objA).isEmpty();
    }

    public final boolean g() {
        Object objA = i.a(this.k);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        return !((Map) objA).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0190  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e5  */
    public final void h() {
        JSONObject jSONObject;
        Boolean boolValueOf;
        JSONObject vendorListUI;
        JSONObject vendorListUI2;
        String str = (String) this.i.getValue();
        boolean z = false;
        if (str == null) {
            jSONObject = new JSONObject();
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != -1240244679) {
                if (iHashCode != -80148248) {
                    if (iHashCode == 104010 && str.equals(OTVendorListMode.IAB)) {
                        if (g()) {
                            OTVendorUtils oTVendorUtils = this.f;
                            if (oTVendorUtils != null) {
                                Map<String, String> map = (Map) i.a(this.k);
                                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
                                vendorListUI2 = oTVendorUtils.getVendorsByPurpose(map, oTPublishersHeadlessSDK != null ? oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB) : null);
                            } else {
                                vendorListUI2 = null;
                            }
                        } else {
                            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.e;
                            if (oTPublishersHeadlessSDK2 != null) {
                                vendorListUI2 = oTPublishersHeadlessSDK2.getVendorListUI(OTVendorListMode.IAB);
                            } else {
                                vendorListUI2 = null;
                            }
                        }
                        jSONObject = vendorListUI2 != null ? m.a(false, this.d, vendorListUI2, vendorListUI2) : new JSONObject();
                        this.m.setValue(m.a(jSONObject, false, "consentStatus", 1));
                    } else {
                        jSONObject = new JSONObject();
                    }
                } else if (str.equals(OTVendorListMode.GENERAL)) {
                    if (f()) {
                        Map map2 = (Map) i.a(this.l);
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.e;
                        vendorListUI = com.onetrust.otpublishers.headless.Internal.Preferences.c.a((Map<String, String>) map2, oTPublishersHeadlessSDK3 != null ? oTPublishersHeadlessSDK3.getVendorListUI(OTVendorListMode.GENERAL) : null);
                    } else {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.e;
                        vendorListUI = oTPublishersHeadlessSDK4 != null ? oTPublishersHeadlessSDK4.getVendorListUI(OTVendorListMode.GENERAL) : null;
                    }
                    jSONObject = vendorListUI != null ? m.a(true, this.d, vendorListUI, vendorListUI) : new JSONObject();
                    this.o.setValue(m.a(jSONObject, true, (String) null, 2));
                } else {
                    jSONObject = new JSONObject();
                }
            } else if (str.equals(OTVendorListMode.GOOGLE)) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = this.e;
                JSONObject vendorListUI3 = oTPublishersHeadlessSDK5 != null ? oTPublishersHeadlessSDK5.getVendorListUI(OTVendorListMode.GOOGLE) : null;
                jSONObject = vendorListUI3 != null ? m.a(false, this.d, vendorListUI3, vendorListUI3) : new JSONObject();
                this.n.setValue(m.a(jSONObject, false, "consentStatus", 1));
            } else {
                jSONObject = new JSONObject();
            }
        }
        String str2 = (String) this.i.getValue();
        if (str2 != null) {
            OTVendorUtils oTVendorUtils2 = this.f;
            if (oTVendorUtils2 != null) {
                oTVendorUtils2.setFilteredList(str2, jSONObject, true);
            }
            MutableLiveData<Boolean> mutableLiveData = this.j;
            if (Intrinsics.areEqual(str2, OTVendorListMode.GOOGLE)) {
                List list = (List) this.n.getValue();
                if (list != null) {
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((l) it.next()).c == n.Deny) {
                                z = true;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    boolValueOf = null;
                }
            } else if (Intrinsics.areEqual(str2, OTVendorListMode.GENERAL)) {
                List list2 = (List) this.o.getValue();
                if (list2 != null) {
                    if (!list2.isEmpty()) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (((l) it2.next()).c == n.Deny) {
                                z = true;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    boolValueOf = null;
                }
            } else {
                List list3 = (List) this.m.getValue();
                if (list3 != null) {
                    if (!list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            if (((l) it3.next()).c == n.Deny) {
                                z = true;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    boolValueOf = null;
                }
            }
            mutableLiveData.setValue(boolValueOf != null ? Boolean.valueOf(!boolValueOf.booleanValue()) : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0062  */
    /* JADX WARN: Code duplicated, block: B:15:0x0066  */
    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:19:0x007d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0089  */
    public final boolean a(int i) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        g gVar;
        boolean z;
        e eVar2;
        this.c = i;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e eVar3 = new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = null;
        if (this.e != null) {
            Application application = getApplication();
            SharedPreferences sharedPreferences = application.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = h.a;
            if (z2) {
                if (z2) {
                    eVar2 = new e(application, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(application, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application, sharedPreferences, string);
                    z = true;
                    gVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(application, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(application, "OTT_DEFAULT_USER", 0);
                    }
                    if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new g(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        aVar = null;
                        gVar = null;
                        z = false;
                    }
                }
            } else {
                if (h.a) {
                    eVar = new e(application, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(application, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                    z = false;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = gVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            JSONObject jSONObjectA = a(sharedPreferences.getString("OT_CMP_PC_DATA", ""), "PC data");
            if (jSONObjectA != null) {
                y yVar = new y(getApplication());
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVarA = yVar.a(this.c, getApplication(), jSONObjectA);
                Intrinsics.checkNotNullExpressionValue(fVarA, "getOTPCProperty(...)");
                this.g = fVarA;
                JSONObject jSONObjectA2 = a(sharedPreferences.getString("OT_CMP_VENDOR_DATA", ""), "Vendor data");
                if (jSONObjectA2 != null) {
                    A a2 = yVar.a(this.c, jSONObjectA, jSONObjectA2);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar2 = this.g;
                    if (fVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
                        fVar2 = null;
                    }
                    eVar3.a(fVar2.k, a2, jSONObjectA, getApplication(), this.c);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar3 = this.g;
                    if (fVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
                    } else {
                        fVar = fVar3;
                    }
                }
            }
        }
        if (fVar == null) {
            return false;
        }
        OTLogger.a("VendorsList", "themeMode = " + this.c);
        this.h.setValue(new p(eVar3, eVar3.a(), this.a, fVar.b(), fVar.d()).a());
        OTVendorUtils oTVendorUtils = this.f;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener(new OTVendorUtils.ItemListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c$$ExternalSyntheticLambda0
                @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
                public final void onItemClick(String str, boolean z3) {
                    c.a(this.f$0, str, z3);
                }
            });
        }
        h();
        return true;
    }

    public static JSONObject a(String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            OTLogger.c("VendorsList", str2 + " is empty. Data should have been fetched by isPCFetchRequired() check.");
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            OTLogger.c("VendorsList", "Failed to parse " + str2 + " JSON: " + e.getMessage());
            return null;
        }
    }

    public final void a(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "selectedMap");
        if (e()) {
            this.k.setValue(map);
        } else {
            this.l.setValue(map);
        }
        h();
    }

    public final String a() {
        String str = ((o) i.a(this.h)).a;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str == null) {
            return this.c == 11 ? "#2F2F2F" : "#FFFFFF";
        }
        return str;
    }
}
