package com.onetrust.otpublishers.headless.UI.viewmodel;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nOTSDKListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTSDKListViewModel.kt\ncom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,519:1\n26#2:520\n1#3:521\n766#4:522\n857#4,2:523\n1747#4,3:525\n1855#4,2:528\n1855#4,2:601\n107#5:530\n79#5,22:531\n107#5:555\n79#5,22:556\n107#5:578\n79#5,22:579\n37#6,2:553\n*S KotlinDebug\n*F\n+ 1 OTSDKListViewModel.kt\ncom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel\n*L\n108#1:520\n286#1:522\n286#1:523,2\n329#1:525,3\n343#1:528,2\n450#1:601,2\n407#1:530\n407#1:531,22\n412#1:555\n412#1:556,22\n413#1:578\n413#1:579,22\n408#1:553,2\n*E\n"})
public final class b extends androidx.lifecycle.a {

    @NotNull
    public final g b;

    @Nullable
    public OTPublishersHeadlessSDK c;
    public boolean d;

    @Nullable
    public String e;

    @Nullable
    public String f;

    @Nullable
    public String g;
    public boolean h;

    @Nullable
    public String i;

    @NotNull
    public String j;

    @NotNull
    public final l k;

    @NotNull
    public final r0 l;

    @NotNull
    public final ArrayList m;

    @NotNull
    public final LinkedHashMap n;

    @NotNull
    public String[] o;

    @NotNull
    public final androidx.lifecycle.r0<List<String>> p;

    @NotNull
    public final androidx.lifecycle.r0<List<f>> q;

    @NotNull
    public final androidx.lifecycle.r0<h> r;

    @NotNull
    public final androidx.lifecycle.r0<Boolean> s;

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
            return new b(this.b, new g(this.b));
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0022b extends FunctionReferenceImpl implements Function1<String, Integer> {
        public C0022b(b bVar) {
            super(1, bVar, b.class, "getConsentStatus", "getConsentStatus(Ljava/lang/String;)I", 0);
        }

        public final Object invoke(Object obj) {
            String str = (String) obj;
            Intrinsics.checkNotNullParameter(str, "p0");
            b bVar = (b) ((CallableReference) this).receiver;
            bVar.getClass();
            Intrinsics.checkNotNullParameter(str, "sdkId");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVar.c;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
            return Integer.valueOf(oTPublishersHeadlessSDK.getConsentStatusForSDKId(str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Application application, @NotNull g gVar) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(gVar, "otSharedPreferenceUtils");
        this.b = gVar;
        this.d = true;
        this.j = "";
        this.k = new l(getApplication());
        this.l = new r0(getApplication());
        this.m = new ArrayList();
        this.n = new LinkedHashMap();
        this.o = new String[0];
        this.p = new androidx.lifecycle.r0<>(CollectionsKt.emptyList());
        this.q = new androidx.lifecycle.r0<>(CollectionsKt.emptyList());
        this.r = new androidx.lifecycle.r0<>();
        this.s = new androidx.lifecycle.r0<>();
    }

    public final String r() {
        String str = this.i;
        if (str == null) {
            return str;
        }
        try {
            this.l.a(str);
            return "";
        } catch (Exception e) {
            OTLogger.g("OTSDKListFragment", "Error on getting parent child JSON. Error message = " + e);
            return "";
        }
    }

    public final void s(@Nullable Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.f = bundle.getString("ALWAYS_ACTIVE_TEXT", "Always Active");
        this.g = bundle.getString("ALWAYS_ACTIVE_TEXT_COLOR");
        this.e = bundle.getString("sdkLevelOptOutShow");
        String string = bundle.getString("OT_GROUP_ID_LIST");
        if (string == null || string.length() == 0) {
            return;
        }
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(string, EADetailsManagerImpl.OPENING_TOKEN, "", false, 4, (Object) null), EADetailsManagerImpl.CLOSING_TOKEN, "", false, 4, (Object) null);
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
        this.o = (String[]) StringsKt.split$default(strReplace$default.subSequence(i, length + 1).toString(), new String[]{MyPlansAnalytics.COMMA_SEPARATOR}, false, 0, 6, (Object) null).toArray(new String[0]);
        ArrayList arrayList = new ArrayList();
        for (String str : this.o) {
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
            this.i = str.subSequence(i3, length3 + 1).toString();
        }
        this.p.setValue(arrayList);
    }

    public final boolean t(@Nullable String str) {
        if (str == null) {
            return false;
        }
        return this.b.l(str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0083  */
    /* JADX WARN: Code duplicated, block: B:14:0x0087  */
    /* JADX WARN: Code duplicated, block: B:15:0x008d  */
    /* JADX WARN: Code duplicated, block: B:18:0x009f  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ab  */
    public final void u() {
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
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.c;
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
        JSONArray jSONArrayA = f0.a((List) j.a(this.p), jSONArray);
        C0022b c0022b = new C0022b(this);
        Intrinsics.checkNotNullParameter(c0022b, "getSdkConsentStatus");
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayA.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArrayA.getJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            String strA2 = i.a(jSONObject, "SdkId", "-1");
            int iIntValue = ((Number) c0022b.invoke(strA2)).intValue();
            String strA3 = i.a(jSONObject, "Name", "");
            String strC = i.c("Description", jSONObject);
            com.onetrust.otpublishers.headless.UI.DataModels.g.a.getClass();
            arrayList.add(new f(strA2, strA3, strC, iIntValue != 0 ? iIntValue != 1 ? com.onetrust.otpublishers.headless.UI.DataModels.g.NoToggle : com.onetrust.otpublishers.headless.UI.DataModels.g.Grant : com.onetrust.otpublishers.headless.UI.DataModels.g.Deny));
        }
        androidx.lifecycle.r0<List<f>> r0Var = this.q;
        if (this.j.length() > 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (StringsKt.contains(((f) obj).b, this.j, true)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        r0Var.setValue(arrayList);
        y();
    }

    @NotNull
    public final androidx.lifecycle.r0 v() {
        return this.r;
    }

    public final boolean w() {
        List list;
        Collection collection = (Collection) this.p.getValue();
        if (collection == null || collection.isEmpty()) {
            list = ArraysKt.toList(this.o);
        } else {
            Object value = this.p.getValue();
            Intrinsics.checkNotNull(value);
            Intrinsics.checkNotNull(value);
            list = (List) value;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!this.b.l((String) list.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean x() {
        return this.d;
    }

    public final void y() {
        boolean z;
        androidx.lifecycle.r0<Boolean> r0Var = this.s;
        Object objA = j.a(this.q);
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
