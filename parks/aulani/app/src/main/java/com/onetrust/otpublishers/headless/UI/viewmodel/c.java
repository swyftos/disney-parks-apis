package com.onetrust.otpublishers.headless.UI.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.UI.DataModels.j;
import com.onetrust.otpublishers.headless.UI.DataModels.k;
import com.onetrust.otpublishers.headless.UI.DataModels.l;
import com.onetrust.otpublishers.headless.UI.DataModels.m;
import com.onetrust.otpublishers.headless.UI.DataModels.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.A;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import com.onetrust.otpublishers.headless.UI.extensions.i;
import com.onetrust.otpublishers.headless.UI.mobiledatautils.e;
import com.onetrust.otpublishers.headless.UI.mobiledatautils.h;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c extends AndroidViewModel {
    public static final /* synthetic */ int o = 0;
    public final g a;
    public int b;
    public String c;
    public OTPublishersHeadlessSDK d;
    public OTVendorUtils e;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a f;
    public final MutableLiveData<m> g;
    public final MutableLiveData<String> h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Map<String, String>> j;
    public final MutableLiveData<Map<String, String>> k;
    public final MutableLiveData<List<j>> l;
    public final MutableLiveData<List<j>> m;
    public final MutableLiveData<List<j>> n;

    public static final class a implements ViewModelProvider.Factory {
        public final Application a;

        public a(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.a = application;
        }

        public final <T extends ViewModel> T create(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            return new c(this.a, new g(this.a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Application application, g gVar) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(gVar, "otSharedPreferenceUtils");
        this.a = gVar;
        this.c = "";
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>(OTVendorListMode.IAB);
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>(new LinkedHashMap());
        this.k = new MutableLiveData<>(new LinkedHashMap());
        this.l = new MutableLiveData<>();
        this.m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
    }

    public static final void a(c cVar, String str, boolean z) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "vendorMode");
        if (Intrinsics.areEqual(i.a(cVar.h), str)) {
            cVar.i.setValue(Boolean.valueOf(z));
        }
    }

    public final MutableLiveData b() {
        return this.j;
    }

    public final MutableLiveData c() {
        return this.g;
    }

    public final boolean d() {
        return StringsKt.equals(OTVendorListMode.GENERAL, (String) i.a(this.h), true);
    }

    public final boolean e() {
        return StringsKt.equals(OTVendorListMode.IAB, (String) i.a(this.h), true);
    }

    public final boolean f() {
        Object objA = i.a(this.k);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        return !((Map) objA).isEmpty();
    }

    public final boolean g() {
        Object objA = i.a(this.j);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        return !((Map) objA).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:113:0x019e  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3  */
    public final void h() {
        JSONObject jSONObject;
        Boolean boolValueOf;
        JSONObject vendorListUI;
        JSONObject vendorListUI2;
        String str = (String) this.h.getValue();
        boolean z = false;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1240244679) {
                if (iHashCode != -80148248) {
                    if (iHashCode == 104010 && str.equals(OTVendorListMode.IAB)) {
                        if (g()) {
                            OTVendorUtils oTVendorUtils = this.e;
                            if (oTVendorUtils != null) {
                                Map<String, String> map = (Map) i.a(this.j);
                                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.d;
                                vendorListUI2 = oTVendorUtils.getVendorsByPurpose(map, oTPublishersHeadlessSDK != null ? oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB) : null);
                            } else {
                                vendorListUI2 = null;
                            }
                        } else {
                            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.d;
                            if (oTPublishersHeadlessSDK2 != null) {
                                vendorListUI2 = oTPublishersHeadlessSDK2.getVendorListUI(OTVendorListMode.IAB);
                            } else {
                                vendorListUI2 = null;
                            }
                        }
                        jSONObject = vendorListUI2 != null ? k.a(false, this.c, vendorListUI2, vendorListUI2) : new JSONObject();
                        this.l.setValue(k.a(jSONObject, false, com.onetrust.otpublishers.headless.cmp.g.a ? "consentStatus" : OTVendorUtils.CONSENT_TYPE, 1));
                    } else {
                        jSONObject = new JSONObject();
                    }
                } else if (str.equals(OTVendorListMode.GENERAL)) {
                    if (f()) {
                        Map map2 = (Map) i.a(this.k);
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.d;
                        vendorListUI = com.onetrust.otpublishers.headless.Internal.Preferences.c.a((Map<String, String>) map2, oTPublishersHeadlessSDK3 != null ? oTPublishersHeadlessSDK3.getVendorListUI(OTVendorListMode.GENERAL) : null);
                    } else {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.d;
                        vendorListUI = oTPublishersHeadlessSDK4 != null ? oTPublishersHeadlessSDK4.getVendorListUI(OTVendorListMode.GENERAL) : null;
                    }
                    jSONObject = vendorListUI != null ? k.a(true, this.c, vendorListUI, vendorListUI) : new JSONObject();
                    this.n.setValue(k.a(jSONObject, true, (String) null, 2));
                } else {
                    jSONObject = new JSONObject();
                }
            } else if (str.equals(OTVendorListMode.GOOGLE)) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = this.d;
                JSONObject vendorListUI3 = oTPublishersHeadlessSDK5 != null ? oTPublishersHeadlessSDK5.getVendorListUI(OTVendorListMode.GOOGLE) : null;
                jSONObject = vendorListUI3 != null ? k.a(false, this.c, vendorListUI3, vendorListUI3) : new JSONObject();
                this.m.setValue(k.a(jSONObject, false, com.onetrust.otpublishers.headless.cmp.g.a ? "consentStatus" : OTVendorUtils.CONSENT_TYPE, 1));
            } else {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        String str2 = (String) this.h.getValue();
        if (str2 != null) {
            OTVendorUtils oTVendorUtils2 = this.e;
            if (oTVendorUtils2 != null) {
                oTVendorUtils2.setFilteredList(str2, jSONObject, true);
            }
            MutableLiveData<Boolean> mutableLiveData = this.i;
            if (Intrinsics.areEqual(str2, OTVendorListMode.GOOGLE)) {
                List list = (List) this.m.getValue();
                if (list != null) {
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((j) it.next()).c == l.Deny) {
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
                List list2 = (List) this.n.getValue();
                if (list2 != null) {
                    if (!list2.isEmpty()) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (((j) it2.next()).c == l.Deny) {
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
                List list3 = (List) this.l.getValue();
                if (list3 != null) {
                    if (!list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            if (((j) it3.next()).c == l.Deny) {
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

    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    public final boolean a(int i) {
        u uVarA;
        u uVar;
        this.b = i;
        h hVar = new h();
        e eVar = new e();
        u uVar2 = null;
        if (com.onetrust.otpublishers.headless.cmp.g.a.c()) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.d;
            if (oTPublishersHeadlessSDK != null) {
                String string = new com.onetrust.otpublishers.headless.Internal.Preferences.e(getApplication(), ".OT_CMP_DEFAULT_USER").b().getString("OT_CMP_PC_DATA", "");
                if (d.d(string)) {
                    return false;
                }
                com.onetrust.otpublishers.headless.cmp.constants.a.a(string, "pcDataStr");
                JSONObject jSONObject = string != null ? new JSONObject(string) : new JSONObject();
                y yVar = new y(getApplication());
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = yVar.a(this.b, getApplication(), jSONObject);
                Intrinsics.checkNotNullExpressionValue(aVarA, "getOTPCProperty(...)");
                this.f = aVarA;
                uVarA = aVarA.b();
                String string2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(getApplication(), ".OT_CMP_DEFAULT_USER").b().getString("OT_CMP_VENDOR_DATA", "");
                if (d.d(string)) {
                    return false;
                }
                com.onetrust.otpublishers.headless.cmp.constants.a.a(string2, "vlDataString");
                A a2 = yVar.a(this.b, jSONObject, string2 != null ? new JSONObject(string2) : new JSONObject());
                if (uVarA == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcUIProperty");
                    uVar = null;
                } else {
                    uVar = uVarA;
                }
                hVar.a(oTPublishersHeadlessSDK, uVar, a2, jSONObject, getApplication(), this.b);
            } else {
                uVarA = null;
            }
        } else {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.d;
            if (oTPublishersHeadlessSDK2 != null) {
                hVar.a(oTPublishersHeadlessSDK2, null, null, null, getApplication(), this.b);
                if (!eVar.a(this.b, getApplication(), oTPublishersHeadlessSDK2)) {
                    return false;
                }
                uVarA = eVar.a();
                Intrinsics.checkNotNullExpressionValue(uVarA, "getOtpcuiProperty(...)");
            } else {
                uVarA = null;
            }
        }
        OTLogger.a("VendorsList", "themeMode = " + this.b);
        JSONObject jSONObjectA = hVar.a();
        g gVar = this.a;
        if (uVarA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcUIProperty");
        } else {
            uVar2 = uVarA;
        }
        this.g.setValue(new n(hVar, jSONObjectA, gVar, uVar2).a());
        OTVendorUtils oTVendorUtils = this.e;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener(new OTVendorUtils.ItemListener() { // from class: com.onetrust.otpublishers.headless.UI.viewmodel.c$$ExternalSyntheticLambda0
                @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
                public final void onItemClick(String str, boolean z) {
                    c.a(this.f$0, str, z);
                }
            });
        }
        h();
        return true;
    }

    public final void a(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "selectedMap");
        if (e()) {
            this.j.setValue(map);
        } else {
            this.k.setValue(map);
        }
        h();
    }

    public final String a() {
        String str = ((m) i.a(this.g)).a;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str == null) {
            return this.b == 11 ? "#2F2F2F" : "#FFFFFF";
        }
        return str;
    }
}
