package com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.onetrust.otpublishers.headless.Internal.Helper.d;
import com.onetrust.otpublishers.headless.Internal.Helper.g;
import com.onetrust.otpublishers.headless.Internal.Helper.l;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.h;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.j;
import com.onetrust.otpublishers.headless.cmp.ui.extensions.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.LazyKt;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTSDKListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTSDKListViewModel.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/viewmodel/OTSDKListViewModel\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,452:1\n26#2:453\n1#3:454\n766#4:455\n857#4,2:456\n1747#4,3:458\n1855#4,2:461\n1855#4,2:534\n107#5:463\n79#5,22:464\n107#5:488\n79#5,22:489\n107#5:511\n79#5,22:512\n37#6,2:486\n*S KotlinDebug\n*F\n+ 1 OTSDKListViewModel.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/viewmodel/OTSDKListViewModel\n*L\n106#1:453\n219#1:455\n219#1:456,2\n262#1:458,3\n276#1:461,2\n383#1:534,2\n340#1:463\n340#1:464,22\n345#1:488\n345#1:489,22\n346#1:511\n346#1:512,22\n341#1:486,2\n*E\n"})
public final class b extends AndroidViewModel {
    public final f a;
    public OTPublishersHeadlessSDK b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public boolean g;
    public String h;
    public String i;
    public final l j;
    public final g k;
    public final ArrayList l;
    public final LinkedHashMap m;
    public String[] n;
    public final MutableLiveData<List<String>> o;
    public final MutableLiveData<List<h>> p;
    public final MutableLiveData<j> q;
    public final MutableLiveData<Boolean> r;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.f s;

    public static final class a implements ViewModelProvider.Factory {
        public final Application a;

        public a(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.a = application;
        }

        public final <T extends ViewModel> T create(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            return new b(this.a, new f(this.a));
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0071b extends FunctionReferenceImpl implements Function1<String, Integer> {
        public C0071b(b bVar) {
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
    public b(Application application, f fVar) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(fVar, "otSharedPreferenceUtils");
        this.a = fVar;
        this.c = true;
        this.i = "";
        this.j = new l(getApplication());
        this.k = new g(getApplication());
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

    /* JADX WARN: Code duplicated, block: B:10:0x0076  */
    /* JADX WARN: Code duplicated, block: B:12:0x007a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0080  */
    /* JADX WARN: Code duplicated, block: B:16:0x0091  */
    /* JADX WARN: Code duplicated, block: B:17:0x009d  */
    public final void b() {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        int i;
        new JSONArray();
        Application application = getApplication();
        Intrinsics.checkNotNullParameter(application, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(application));
        Intrinsics.checkNotNull(application);
        SharedPreferences sharedPreferences = application.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (!z2) {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new e(application, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(application, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        } else if (d.a(Boolean.FALSE, (z2 ? new e(application, ".OT_CMP_DEFAULT_USER", 0) : new e(application, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
            OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application, sharedPreferences, string);
            z = true;
            gVar = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new e(application, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(application, "OTT_DEFAULT_USER", 0);
            }
            if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        JSONArray jSONArray = new JSONArray();
        String string3 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
        if (string3 != null && string3.length() != 0) {
            jSONArray = new JSONArray(string3);
        }
        Object objA = i.a(this.o);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        JSONArray jSONArrayA = com.onetrust.otpublishers.headless.cmp.b.a((List) objA, jSONArray);
        C0071b c0071b = new C0071b(this);
        Intrinsics.checkNotNullParameter(c0071b, "getSdkConsentStatus");
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayA.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = jSONArrayA.getJSONObject(i2);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            String strA2 = com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(jSONObject, "SdkId", "-1");
            int iIntValue = ((Number) c0071b.invoke(strA2)).intValue();
            Intrinsics.checkNotNullParameter(jSONObject, "<this>");
            Intrinsics.checkNotNullParameter("toggleStatus", "key");
            try {
                i = jSONObject.getInt("toggleStatus");
            } catch (Exception unused) {
                i = -1;
            }
            String strA3 = com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(jSONObject, "Name", "");
            String strB = com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("Description", jSONObject);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.i.a.getClass();
            arrayList.add(new h(strA2, strA3, strB, iIntValue != 0 ? iIntValue != 1 ? com.onetrust.otpublishers.headless.cmp.ui.datamodels.i.NoToggle : com.onetrust.otpublishers.headless.cmp.ui.datamodels.i.Grant : com.onetrust.otpublishers.headless.cmp.ui.datamodels.i.Deny, i != 0 ? i != 1 ? com.onetrust.otpublishers.headless.cmp.ui.datamodels.i.NoToggle : com.onetrust.otpublishers.headless.cmp.ui.datamodels.i.Grant : com.onetrust.otpublishers.headless.cmp.ui.datamodels.i.Deny));
        }
        MutableLiveData<List<h>> mutableLiveData = this.p;
        if (this.i.length() > 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (StringsKt.contains(((h) obj).b, this.i, true)) {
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
            if (!this.a.a((String) list.get(i))) {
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
                if (((h) it.next()).d == com.onetrust.otpublishers.headless.cmp.ui.datamodels.i.Deny) {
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
        return this.a.a(str);
    }

    public final String a() {
        String str = this.h;
        if (str == null) {
            return str;
        }
        try {
            this.k.b(str);
            return "";
        } catch (Exception e) {
            OTLogger.c("OTSDKListFragment", "Error on getting parent child JSON. Error message = " + e);
            return "";
        }
    }
}
