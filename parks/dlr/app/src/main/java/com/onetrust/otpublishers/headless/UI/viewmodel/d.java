package com.onetrust.otpublishers.headless.UI.viewmodel;

import android.app.Application;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.UI.DataModels.j;
import com.onetrust.otpublishers.headless.UI.DataModels.k;
import com.onetrust.otpublishers.headless.UI.DataModels.l;
import com.onetrust.otpublishers.headless.UI.DataModels.m;
import com.onetrust.otpublishers.headless.UI.DataModels.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.d0;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import com.onetrust.otpublishers.headless.UI.mobiledatautils.e;
import com.onetrust.otpublishers.headless.cmp.h;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nOTVendorListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTVendorListViewModel.kt\ncom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,533:1\n1#2:534\n1747#3,3:535\n1747#3,3:538\n1747#3,3:541\n288#3,2:544\n37#4,2:546\n37#4,2:548\n107#5:550\n79#5,29:551\n*S KotlinDebug\n*F\n+ 1 OTVendorListViewModel.kt\ncom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel\n*L\n320#1:535,3\n321#1:538,3\n322#1:541,3\n414#1:544,2\n501#1:546,2\n504#1:548,2\n505#1:550\n505#1:551,29\n*E\n"})
public final class d extends androidx.lifecycle.a {

    @NotNull
    public final g b;
    public int c;

    @NotNull
    public String d;

    @Nullable
    public OTPublishersHeadlessSDK e;

    @Nullable
    public OTVendorUtils f;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a g;

    @NotNull
    public final r0<m> h;

    @NotNull
    public final r0<String> i;

    @NotNull
    public final r0<Boolean> j;

    @NotNull
    public final r0<Map<String, String>> k;

    @NotNull
    public final r0<Map<String, String>> l;

    @NotNull
    public final r0<List<j>> m;

    @NotNull
    public final r0<List<j>> n;

    @NotNull
    public final r0<List<j>> o;

    public static final class a implements u1.c {

        @NotNull
        public final Application b;

        public a(@NotNull Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.b = application;
        }

        @NotNull
        public final <T extends r1> T create(@NotNull Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            return new d(this.b, new g(this.b));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull Application application, @NotNull g gVar) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(gVar, "otSharedPreferenceUtils");
        this.b = gVar;
        this.d = "";
        this.h = new r0<>();
        this.i = new r0<>(OTVendorListMode.IAB);
        this.j = new r0<>();
        this.k = new r0<>(new LinkedHashMap());
        this.l = new r0<>(new LinkedHashMap());
        this.m = new r0<>();
        this.n = new r0<>();
        this.o = new r0<>();
    }

    public static final void s(d dVar, String str, boolean z) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "vendorMode");
        if (Intrinsics.areEqual(com.onetrust.otpublishers.headless.UI.extensions.j.a(dVar.i), str)) {
            dVar.j.setValue(Boolean.valueOf(z));
        }
    }

    public final boolean A() {
        Object objA = com.onetrust.otpublishers.headless.UI.extensions.j.a(this.k);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        return !((Map) objA).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:113:0x019e  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3  */
    public final void B() {
        JSONObject jSONObject;
        Boolean boolValueOf;
        JSONObject vendorListUI;
        JSONObject vendorListUI2;
        String str = (String) this.i.getValue();
        boolean z = false;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1240244679) {
                if (iHashCode != -80148248) {
                    if (iHashCode == 104010 && str.equals(OTVendorListMode.IAB)) {
                        if (A()) {
                            OTVendorUtils oTVendorUtils = this.f;
                            if (oTVendorUtils != null) {
                                Map<String, String> map = (Map) com.onetrust.otpublishers.headless.UI.extensions.j.a(this.k);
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
                        jSONObject = vendorListUI2 != null ? k.b(false, this.d, vendorListUI2, vendorListUI2) : new JSONObject();
                        this.m.setValue(k.a(jSONObject, false, h.a ? "consentStatus" : OTVendorUtils.CONSENT_TYPE, 1));
                    } else {
                        jSONObject = new JSONObject();
                    }
                } else if (str.equals(OTVendorListMode.GENERAL)) {
                    if (z()) {
                        Map map2 = (Map) com.onetrust.otpublishers.headless.UI.extensions.j.a(this.l);
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.e;
                        vendorListUI = com.onetrust.otpublishers.headless.Internal.Preferences.c.c(map2, oTPublishersHeadlessSDK3 != null ? oTPublishersHeadlessSDK3.getVendorListUI(OTVendorListMode.GENERAL) : null);
                    } else {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.e;
                        vendorListUI = oTPublishersHeadlessSDK4 != null ? oTPublishersHeadlessSDK4.getVendorListUI(OTVendorListMode.GENERAL) : null;
                    }
                    jSONObject = vendorListUI != null ? k.b(true, this.d, vendorListUI, vendorListUI) : new JSONObject();
                    this.o.setValue(k.a(jSONObject, true, null, 2));
                } else {
                    jSONObject = new JSONObject();
                }
            } else if (str.equals(OTVendorListMode.GOOGLE)) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = this.e;
                JSONObject vendorListUI3 = oTPublishersHeadlessSDK5 != null ? oTPublishersHeadlessSDK5.getVendorListUI(OTVendorListMode.GOOGLE) : null;
                jSONObject = vendorListUI3 != null ? k.b(false, this.d, vendorListUI3, vendorListUI3) : new JSONObject();
                this.n.setValue(k.a(jSONObject, false, h.a ? "consentStatus" : OTVendorUtils.CONSENT_TYPE, 1));
            } else {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        String str2 = (String) this.i.getValue();
        if (str2 != null) {
            OTVendorUtils oTVendorUtils2 = this.f;
            if (oTVendorUtils2 != null) {
                oTVendorUtils2.setFilteredList(str2, jSONObject, true);
            }
            r0<Boolean> r0Var = this.j;
            if (Intrinsics.areEqual(str2, OTVendorListMode.GOOGLE)) {
                List list = (List) this.n.getValue();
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
                List list2 = (List) this.o.getValue();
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
                List list3 = (List) this.m.getValue();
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
            r0Var.setValue(boolValueOf != null ? Boolean.valueOf(!boolValueOf.booleanValue()) : null);
        }
    }

    @NotNull
    public final String r() {
        String str = ((m) com.onetrust.otpublishers.headless.UI.extensions.j.a(this.h)).a;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str == null) {
            return this.c == 11 ? "#2F2F2F" : "#FFFFFF";
        }
        return str;
    }

    public final void t(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "selectedMap");
        if (y()) {
            this.k.setValue(map);
        } else {
            this.l.setValue(map);
        }
        B();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d5  */
    public final boolean u(int i) {
        z zVarA;
        z zVar;
        this.c = i;
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar = new com.onetrust.otpublishers.headless.UI.mobiledatautils.h();
        e eVar = new e();
        z zVar2 = null;
        if (h.a.d()) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.e;
            if (oTPublishersHeadlessSDK != null) {
                String string = new com.onetrust.otpublishers.headless.Internal.Preferences.e(getApplication(), ".OT_CMP_DEFAULT_USER").b().getString("OT_CMP_PC_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    return false;
                }
                com.onetrust.otpublishers.headless.cmp.constants.a.a(string, "pcDataStr");
                JSONObject jSONObject = string != null ? new JSONObject(string) : new JSONObject();
                d0 d0Var = new d0(getApplication());
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarE = d0Var.e(this.c, getApplication(), jSONObject);
                Intrinsics.checkNotNullExpressionValue(aVarE, "getOTPCProperty(...)");
                this.g = aVarE;
                zVarA = aVarE.b();
                String string2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(getApplication(), ".OT_CMP_DEFAULT_USER").b().getString("OT_CMP_VENDOR_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    return false;
                }
                com.onetrust.otpublishers.headless.cmp.constants.a.a(string2, "vlDataString");
                com.onetrust.otpublishers.headless.UI.UIProperty.a aVarA = d0Var.a(this.c, jSONObject, string2 != null ? new JSONObject(string2) : new JSONObject());
                if (zVarA == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcUIProperty");
                    zVar = null;
                } else {
                    zVar = zVarA;
                }
                hVar.f(oTPublishersHeadlessSDK, zVar, aVarA, jSONObject, getApplication(), this.c);
            } else {
                zVarA = null;
            }
        } else {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.e;
            if (oTPublishersHeadlessSDK2 != null) {
                hVar.f(oTPublishersHeadlessSDK2, null, null, null, getApplication(), this.c);
                if (!eVar.k(this.c, getApplication(), oTPublishersHeadlessSDK2)) {
                    return false;
                }
                zVarA = eVar.a();
                Intrinsics.checkNotNullExpressionValue(zVarA, "getOtpcuiProperty(...)");
            } else {
                zVarA = null;
            }
        }
        OTLogger.c("VendorsList", "themeMode = " + this.c);
        JSONObject jSONObjectE = hVar.e();
        g gVar = this.b;
        if (zVarA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcUIProperty");
        } else {
            zVar2 = zVarA;
        }
        this.h.setValue(new n(hVar, jSONObjectE, gVar, zVar2).a());
        OTVendorUtils oTVendorUtils = this.f;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener(new OTVendorUtils.ItemListener() { // from class: com.onetrust.otpublishers.headless.UI.viewmodel.c
                @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
                public final void onItemClick(String str, boolean z) {
                    d.s(this.a, str, z);
                }
            });
        }
        B();
        return true;
    }

    @NotNull
    public final r0 v() {
        return this.k;
    }

    @NotNull
    public final r0 w() {
        return this.h;
    }

    public final boolean x() {
        return StringsKt.equals(OTVendorListMode.GENERAL, (String) com.onetrust.otpublishers.headless.UI.extensions.j.a(this.i), true);
    }

    public final boolean y() {
        return StringsKt.equals(OTVendorListMode.IAB, (String) com.onetrust.otpublishers.headless.UI.extensions.j.a(this.i), true);
    }

    public final boolean z() {
        Object objA = com.onetrust.otpublishers.headless.UI.extensions.j.a(this.l);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        return !((Map) objA).isEmpty();
    }
}
