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
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.cmp.h;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTBannerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTBannerViewModel.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/viewmodel/OTBannerViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,346:1\n1#2:347\n*E\n"})
public final class a extends AndroidViewModel {
    public final OTPublishersHeadlessSDK a;
    public final SharedPreferences b;
    public final MutableLiveData<com.onetrust.otpublishers.headless.cmp.ui.datamodels.a> c;
    public final MutableLiveData d;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a$a, reason: collision with other inner class name */
    public static final class C0070a implements ViewModelProvider.Factory {
        public final Application a;
        public final OTPublishersHeadlessSDK b;

        public C0070a(Application application, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.a = application;
            this.b = oTPublishersHeadlessSDK;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0056  */
        /* JADX WARN: Code duplicated, block: B:13:0x005a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0060  */
        /* JADX WARN: Code duplicated, block: B:17:0x0071  */
        /* JADX WARN: Code duplicated, block: B:18:0x007e  */
        public final <T extends ViewModel> T create(Class<T> cls) {
            e eVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            Application application = this.a;
            boolean z = false;
            SharedPreferences sharedPreferences = application.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = h.a;
            g gVar = null;
            if (z2) {
                if (d.a(Boolean.FALSE, (z2 ? new e(application, ".OT_CMP_DEFAULT_USER", 0) : new e(application, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application, sharedPreferences, string);
                } else {
                    if (h.a) {
                        eVar = new e(application, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(application, "OTT_DEFAULT_USER", 0);
                    }
                    if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new g(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                z = true;
            } else {
                if (h.a) {
                    eVar = new e(application, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(application, "OTT_DEFAULT_USER", 0);
                }
                if (d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new g(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = gVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            Application application2 = this.a;
            if (oTPublishersHeadlessSDK == null) {
                oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(application2);
            }
            return new a(this.a, oTPublishersHeadlessSDK, sharedPreferences);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Application application, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, SharedPreferences sharedPreferences) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(sharedPreferences, "otSharedPreference");
        this.a = oTPublishersHeadlessSDK;
        this.b = sharedPreferences;
        MutableLiveData<com.onetrust.otpublishers.headless.cmp.ui.datamodels.a> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
    }

    public final String a() {
        r rVar;
        C c;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) this.c.getValue();
        String str = (aVar == null || (rVar = aVar.t) == null || (c = rVar.g) == null) ? null : c.c;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) this.c.getValue();
        if (aVar2 != null) {
            return aVar2.h;
        }
        return null;
    }

    public final String b() {
        r rVar;
        C0150c c0150c;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) this.c.getValue();
        String str = (aVar == null || (rVar = aVar.t) == null || (c0150c = rVar.k) == null) ? null : c0150c.c;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) this.c.getValue();
        if (aVar2 != null) {
            return aVar2.g;
        }
        return null;
    }
}
