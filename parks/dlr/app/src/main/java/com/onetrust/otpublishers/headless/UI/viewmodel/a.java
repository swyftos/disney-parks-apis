package com.onetrust.otpublishers.headless.UI.viewmodel;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.w;
import com.onetrust.otpublishers.headless.cmp.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nOTBannerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTBannerViewModel.kt\ncom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,378:1\n1#2:379\n*E\n"})
public final class a extends androidx.lifecycle.a {

    @NotNull
    public final OTPublishersHeadlessSDK b;

    @NotNull
    public final SharedPreferences c;

    @NotNull
    public final r0<com.onetrust.otpublishers.headless.UI.DataModels.a> d;

    @NotNull
    public final r0 e;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.a$a, reason: collision with other inner class name */
    public static final class C0021a implements u1.c {

        @NotNull
        public final Application b;

        @Nullable
        public final OTPublishersHeadlessSDK c;

        public C0021a(@NotNull Application application, @Nullable OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.b = application;
            this.c = oTPublishersHeadlessSDK;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0056  */
        /* JADX WARN: Code duplicated, block: B:13:0x005a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0060  */
        /* JADX WARN: Code duplicated, block: B:17:0x0071  */
        /* JADX WARN: Code duplicated, block: B:18:0x007e  */
        @NotNull
        public final <T extends r1> T create(@NotNull Class<T> cls) {
            e eVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            Application application = this.b;
            boolean z = false;
            SharedPreferences sharedPreferences = application.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z2) {
                if (a0.a(Boolean.FALSE, (z2 ? new e(application, ".OT_CMP_DEFAULT_USER", 0) : new e(application, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application, sharedPreferences, string);
                } else {
                    if (h.a) {
                        eVar = new e(application, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(application, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.c;
            Application application2 = this.b;
            if (oTPublishersHeadlessSDK == null) {
                oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(application2);
            }
            return new a(this.b, oTPublishersHeadlessSDK, sharedPreferences);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Application application, @NotNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NotNull SharedPreferences sharedPreferences) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(sharedPreferences, "otSharedPreference");
        this.b = oTPublishersHeadlessSDK;
        this.c = sharedPreferences;
        r0<com.onetrust.otpublishers.headless.UI.DataModels.a> r0Var = new r0<>();
        this.d = r0Var;
        this.e = r0Var;
    }

    @Nullable
    public final String r() {
        w wVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar = (com.onetrust.otpublishers.headless.UI.DataModels.a) this.d.getValue();
        String str = (aVar == null || (wVar = aVar.t) == null || (cVar = wVar.g) == null) ? null : cVar.c;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.a) this.d.getValue();
        if (aVar2 != null) {
            return aVar2.h;
        }
        return null;
    }

    @Nullable
    public final String s() {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar = (com.onetrust.otpublishers.headless.UI.DataModels.a) this.d.getValue();
        String strF = (aVar == null || (hVar = aVar.t.k) == null) ? null : hVar.f();
        if (strF == null || strF.length() == 0) {
            strF = null;
        }
        if (strF != null) {
            return strF;
        }
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.a) this.d.getValue();
        if (aVar2 != null) {
            return aVar2.g;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    /* JADX WARN: Code duplicated, block: B:41:0x010c  */
    public final boolean t() {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        e eVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        Application application = getApplication();
        SharedPreferences sharedPreferences = application.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new e(application, ".OT_CMP_DEFAULT_USER", 0) : new e(application, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application, sharedPreferences, string);
                z = true;
                aVar = aVar3;
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(application, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(application, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(application, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(application, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        if (!sharedPreferences.getBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", true)) {
            Application application2 = getApplication();
            Intrinsics.checkNotNullParameter(application2, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(application2);
            SharedPreferences sharedPreferences2 = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z4 = h.a;
            if (z4) {
                if (a0.a(Boolean.FALSE, (z4 ? new e(application2, ".OT_CMP_DEFAULT_USER", 0) : new e(application2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application2, sharedPreferences2, string2);
                    z2 = true;
                    hVar2 = null;
                } else {
                    if (h.a) {
                        eVar2 = new e(application2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(application2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z2 = true;
                        aVar2 = null;
                    } else {
                        z2 = false;
                        aVar2 = null;
                        hVar2 = null;
                    }
                }
            } else {
                if (h.a) {
                    eVar2 = new e(application2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(application2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar2 = null;
                } else {
                    z2 = false;
                    aVar2 = null;
                    hVar2 = null;
                }
            }
            if (h.a && z2) {
                sharedPreferences2 = aVar2;
            } else if (z2) {
                sharedPreferences2 = hVar2;
            }
            String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences2, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences2);
            String string3 = sharedPreferences2.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA != null && strA.length() != 0) {
                new JSONObject(strA);
            }
            if (string3 != null && string3.length() != 0) {
                new JSONObject(string3);
            }
            Intrinsics.checkNotNull(sharedPreferences2);
            String string4 = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.a.d((string4 == null || string4.length() == 0) ? new JSONObject() : new JSONObject(string4))) {
                return false;
            }
        }
        return true;
    }
}
