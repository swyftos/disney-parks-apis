package com.onetrust.otpublishers.headless.UI.viewmodel;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.f0;
import com.onetrust.otpublishers.headless.Internal.Helper.l;
import com.onetrust.otpublishers.headless.Internal.Helper.r0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.DataModels.f;
import com.onetrust.otpublishers.headless.UI.DataModels.h;
import com.onetrust.otpublishers.headless.UI.extensions.i;
import com.onetrust.otpublishers.headless.UI.extensions.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@SourceDebugExtension({"SMAP\nOTSDKListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTSDKListViewModel.kt\ncom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,519:1\n26#2:520\n1#3:521\n766#4:522\n857#4,2:523\n1747#4,3:525\n1855#4,2:528\n1855#4,2:601\n107#5:530\n79#5,22:531\n107#5:555\n79#5,22:556\n107#5:578\n79#5,22:579\n37#6,2:553\n*S KotlinDebug\n*F\n+ 1 OTSDKListViewModel.kt\ncom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel\n*L\n108#1:520\n286#1:522\n286#1:523,2\n329#1:525,3\n343#1:528,2\n450#1:601,2\n407#1:530\n407#1:531,22\n412#1:555\n412#1:556,22\n413#1:578\n413#1:579,22\n408#1:553,2\n*E\n"})
public final class b extends androidx.lifecycle.a {
    public final g a;
    public OTPublishersHeadlessSDK b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public boolean g;
    public String h;
    public String i;
    public final l j;
    public final r0 k;
    public final ArrayList l;
    public final LinkedHashMap m;
    public String[] n;
    public final androidx.lifecycle.r0<List<String>> o;
    public final androidx.lifecycle.r0<List<f>> p;
    public final androidx.lifecycle.r0<h> q;
    public final androidx.lifecycle.r0<Boolean> r;

    public static final class a implements u1.c {
        public final Application b;

        public a(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.b = application;
        }

        public final <T extends r1> T create(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            return new b(this.b, new g(this.b));
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0003b extends FunctionReferenceImpl implements Function1<String, Integer> {
        public C0003b(b bVar) {
            super(1, bVar, b.class, "getConsentStatus", "getConsentStatus(Ljava/lang/String;)I", 0);
        }

        public final Object invoke(Object obj) {
            String str = (String) obj;
            Intrinsics.checkNotNullParameter(str, "p0");
            b bVar = (b) ((CallableReference) this).receiver;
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
        this.j = new l(getApplication());
        this.k = new r0(getApplication());
        this.l = new ArrayList();
        this.m = new LinkedHashMap();
        this.n = new String[0];
        this.o = new androidx.lifecycle.r0<>(CollectionsKt.emptyList());
        this.p = new androidx.lifecycle.r0<>(CollectionsKt.emptyList());
        this.q = new androidx.lifecycle.r0<>();
        this.r = new androidx.lifecycle.r0<>();
    }

    public final String E() {
        String str = this.h;
        if (str == null) {
            return str;
        }
        try {
            this.k.a(str);
            return "";
        } catch (Exception e) {
            OTLogger.g("OTSDKListFragment", "Error on getting parent child JSON. Error message = " + e);
            return "";
        }
    }

    public final void F(Bundle bundle) {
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

    public final boolean G(String str) {
        if (str == null) {
            return false;
        }
        return this.a.l(str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0083  */
    /* JADX WARN: Code duplicated, block: B:14:0x0087  */
    /* JADX WARN: Code duplicated, block: B:15:0x008d  */
    /* JADX WARN: Code duplicated, block: B:18:0x009f  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ab  */
    public final void H() {
        JSONObject legacyPreferenceCenterData;
        JSONArray jSONArray;
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Application application = getApplication();
        new e(application, "OTT_DEFAULT_USER");
        new g(application);
        new com.onetrust.otpublishers.headless.Internal.Models.d(application);
        new JSONArray();
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            Application application2 = getApplication();
            Intrinsics.checkNotNullParameter(application2, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(application2);
            SharedPreferences sharedPreferences = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (!z2) {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new e(application2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(application2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            } else if (a0.a(Boolean.FALSE, (z2 ? new e(application2, ".OT_CMP_DEFAULT_USER", 0) : new e(application2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application2, sharedPreferences, string);
                z = true;
                aVar = aVar2;
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new e(application2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(application2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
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
            Intrinsics.checkNotNullParameter(jSONArray2, ComposeSessionReplayConstants.Defaults.DEFAULT_FONT_NAME);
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
        JSONArray jSONArrayA = f0.a((List) j.a(this.o), jSONArray);
        C0003b c0003b = new C0003b(this);
        Intrinsics.checkNotNullParameter(c0003b, "getSdkConsentStatus");
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayA.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArrayA.getJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            String strA2 = i.a(jSONObject, "SdkId", "-1");
            int iIntValue = ((Number) c0003b.invoke(strA2)).intValue();
            String strA3 = i.a(jSONObject, "Name", "");
            String strC = i.c("Description", jSONObject);
            com.onetrust.otpublishers.headless.UI.DataModels.g.a.getClass();
            arrayList.add(new f(strA2, strA3, strC, iIntValue != 0 ? iIntValue != 1 ? com.onetrust.otpublishers.headless.UI.DataModels.g.NoToggle : com.onetrust.otpublishers.headless.UI.DataModels.g.Grant : com.onetrust.otpublishers.headless.UI.DataModels.g.Deny));
        }
        androidx.lifecycle.r0<List<f>> r0Var = this.p;
        if (this.i.length() > 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (StringsKt.contains(((f) obj).b, this.i, true)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        r0Var.setValue(arrayList);
        L();
    }

    public final androidx.lifecycle.r0 I() {
        return this.q;
    }

    public final boolean J() {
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
            if (!this.a.l((String) list.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean K() {
        return this.c;
    }

    public final void L() {
        boolean z;
        androidx.lifecycle.r0<Boolean> r0Var = this.r;
        Object objA = j.a(this.p);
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
        r0Var.setValue(Boolean.valueOf(!z));
    }
}
