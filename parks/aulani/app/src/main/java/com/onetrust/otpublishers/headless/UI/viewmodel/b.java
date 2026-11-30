package com.onetrust.otpublishers.headless.UI.viewmodel;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0163m;
import com.onetrust.otpublishers.headless.Internal.Helper.K;
import com.onetrust.otpublishers.headless.Internal.Helper.x;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Models.d;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.DataModels.f;
import com.onetrust.otpublishers.headless.UI.DataModels.h;
import com.onetrust.otpublishers.headless.UI.extensions.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b extends AndroidViewModel {
    public static final /* synthetic */ int s = 0;
    public final g a;
    public OTPublishersHeadlessSDK b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public boolean g;
    public String h;
    public String i;
    public final K j;
    public final x k;
    public final ArrayList l;
    public final LinkedHashMap m;
    public String[] n;
    public final MutableLiveData<List<String>> o;
    public final MutableLiveData<List<f>> p;
    public final MutableLiveData<h> q;
    public final MutableLiveData<Boolean> r;

    public static final class a implements ViewModelProvider.Factory {
        public final Application a;

        public a(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.a = application;
        }

        public final <T extends ViewModel> T create(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            return new b(this.a, new g(this.a));
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0028b extends FunctionReferenceImpl implements Function1<String, Integer> {
        public C0028b(b bVar) {
            super(1, bVar, b.class, "getConsentStatus", "getConsentStatus(Ljava/lang/String;)I", 0);
        }

        public final Object invoke(Object obj) {
            String str = (String) obj;
            Intrinsics.checkNotNullParameter(str, "p0");
            b bVar = (b) ((FunctionReferenceImpl) this).receiver;
            bVar.getClass();
            Intrinsics.checkNotNullParameter(str, "sdkId");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVar.b;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
            return Integer.valueOf(oTPublishersHeadlessSDK.getConsentStatusForSDKId(str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Application application, g gVar) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(gVar, "otSharedPreferenceUtils");
        this.a = gVar;
        this.c = true;
        this.i = "";
        this.j = new K(getApplication());
        this.k = new x(getApplication());
        this.l = new ArrayList();
        this.m = new LinkedHashMap();
        this.n = new String[0];
        this.o = new MutableLiveData<>(CollectionsKt.emptyList());
        this.p = new MutableLiveData<>(CollectionsKt.emptyList());
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
    }

    public final void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.e = bundle.getString("ALWAYS_ACTIVE_TEXT", "Always Active");
        this.f = bundle.getString("ALWAYS_ACTIVE_TEXT_COLOR");
        this.d = bundle.getString("sdkLevelOptOutShow");
        String string = bundle.getString("OT_GROUP_ID_LIST");
        if (string == null || string.length() == 0) {
            return;
        }
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(string, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null);
        int length = strReplace$default.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(strReplace$default.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        this.n = (String[]) StringsKt.split$default(strReplace$default.subSequence(i, length + 1).toString(), new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
        ArrayList arrayList = new ArrayList();
        for (String str : this.n) {
            int length2 = str.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length2) {
                boolean z4 = Intrinsics.compare(str.charAt(!z3 ? i2 : length2), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z4) {
                    i2++;
                } else {
                    z3 = true;
                }
            }
            arrayList.add(str.subSequence(i2, length2 + 1).toString());
            int length3 = str.length() - 1;
            int i3 = 0;
            boolean z5 = false;
            while (i3 <= length3) {
                boolean z6 = Intrinsics.compare(str.charAt(!z5 ? i3 : length3), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    } else {
                        length3--;
                    }
                } else if (z6) {
                    i3++;
                } else {
                    z5 = true;
                }
            }
            this.h = str.subSequence(i3, length3 + 1).toString();
        }
        this.o.setValue(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0084  */
    /* JADX WARN: Code duplicated, block: B:14:0x0088  */
    /* JADX WARN: Code duplicated, block: B:15:0x008e  */
    /* JADX WARN: Code duplicated, block: B:18:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ac  */
    public final void b() {
        JSONObject legacyPreferenceCenterData;
        JSONArray jSONArray;
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Application application = getApplication();
        new e(application, "OTT_DEFAULT_USER");
        new g(application);
        new d(application);
        new JSONArray();
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            Application application2 = getApplication();
            Intrinsics.checkNotNullParameter(application2, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(application2);
            SharedPreferences sharedPreferences = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (!z2) {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new e(application2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(application2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            } else if (C0158h.a(Boolean.FALSE, (z2 ? new e(application2, ".OT_CMP_DEFAULT_USER", 0) : new e(application2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application2, sharedPreferences, string);
                z = true;
                aVar = aVar2;
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new e(application2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(application2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA != null && strA.length() != 0) {
                new JSONObject(strA);
            }
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            jSONArray = new JSONArray();
            String string3 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
            if (string3 != null && string3.length() != 0) {
                jSONArray = new JSONArray(string3);
            }
        } else {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            if (oTPublishersHeadlessSDK == null || (legacyPreferenceCenterData = oTPublishersHeadlessSDK.getLegacyPreferenceCenterData()) == null) {
                return;
            }
            JSONArray jSONArray2 = new JSONArray();
            Intrinsics.checkNotNullParameter(legacyPreferenceCenterData, "<this>");
            Intrinsics.checkNotNullParameter("Groups", "key");
            Intrinsics.checkNotNullParameter(jSONArray2, "default");
            try {
                jSONArray = legacyPreferenceCenterData.getJSONArray("Groups");
                Intrinsics.checkNotNull(jSONArray);
            } catch (Exception unused) {
                jSONArray = jSONArray2;
            }
            if (jSONArray == null) {
                return;
            }
        }
        JSONArray jSONArrayA = C0163m.a((List) i.a(this.o), jSONArray);
        C0028b c0028b = new C0028b(this);
        Intrinsics.checkNotNullParameter(c0028b, "getSdkConsentStatus");
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayA.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArrayA.getJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            String strA2 = com.onetrust.otpublishers.headless.UI.extensions.h.a(jSONObject, "SdkId", "-1");
            int iIntValue = ((Number) c0028b.invoke(strA2)).intValue();
            String strA3 = com.onetrust.otpublishers.headless.UI.extensions.h.a(jSONObject, "Name", "");
            String strB = com.onetrust.otpublishers.headless.UI.extensions.h.b("Description", jSONObject);
            com.onetrust.otpublishers.headless.UI.DataModels.g.a.getClass();
            arrayList.add(new f(strA2, strA3, strB, iIntValue != 0 ? iIntValue != 1 ? com.onetrust.otpublishers.headless.UI.DataModels.g.NoToggle : com.onetrust.otpublishers.headless.UI.DataModels.g.Grant : com.onetrust.otpublishers.headless.UI.DataModels.g.Deny));
        }
        MutableLiveData<List<f>> mutableLiveData = this.p;
        if (this.i.length() > 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (StringsKt.contains(((f) obj).b, this.i, true)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        mutableLiveData.setValue(arrayList);
        f();
    }

    public final MutableLiveData c() {
        return this.q;
    }

    public final boolean d() {
        List list;
        Collection collection = (Collection) this.o.getValue();
        if (collection == null || collection.isEmpty()) {
            list = ArraysKt.toList(this.n);
        } else {
            Object value = this.o.getValue();
            Intrinsics.checkNotNull(value);
            Intrinsics.checkNotNull(value);
            list = (List) value;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!this.a.b((String) list.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        return this.c;
    }

    public final void f() {
        boolean z;
        MutableLiveData<Boolean> mutableLiveData = this.r;
        Object objA = i.a(this.p);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        Iterable iterable = (Iterable) objA;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((f) it.next()).d == com.onetrust.otpublishers.headless.UI.DataModels.g.Deny) {
                    z = true;
                }
            }
            z = false;
        }
        mutableLiveData.setValue(Boolean.valueOf(!z));
    }

    public final boolean a(String str) {
        if (str == null) {
            return false;
        }
        return this.a.b(str);
    }

    public final String a() {
        String str = this.h;
        if (str == null) {
            return str;
        }
        try {
            this.k.a(str);
            return "";
        } catch (Exception e) {
            OTLogger.c("OTSDKListFragment", "Error on getting parent child JSON. Error message = " + e);
            return "";
        }
    }
}
