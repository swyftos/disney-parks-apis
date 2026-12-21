package com.onetrust.otpublishers.headless.gcm.firebase;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.gcm.consent.OTGCMConsentStatus;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTFirebaseAnalyticsConsentHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTFirebaseAnalyticsConsentHandler.kt\ncom/onetrust/otpublishers/headless/gcm/firebase/OTFirebaseAnalyticsConsentHandler\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,161:1\n215#2,2:162\n*S KotlinDebug\n*F\n+ 1 OTFirebaseAnalyticsConsentHandler.kt\ncom/onetrust/otpublishers/headless/gcm/firebase/OTFirebaseAnalyticsConsentHandler\n*L\n134#1:162,2\n*E\n"})
public final class a {
    public Class<?> a;
    public Object b;
    public Class<?> c;
    public Class<?> d;

    public static boolean a() {
        return true;
    }

    public final AbstractC0077a b(Map<String, ? extends OTGCMConsentStatus> map) {
        Intrinsics.checkNotNullParameter(map, "consentMap");
        if (this.a == null || this.b == null) {
            OTLogger.a("Firebase Analytics not initialized");
            return new AbstractC0077a.C0078a("Firebase Analytics not initialized");
        }
        try {
            HashMap mapA = a(map);
            Class<?> cls = this.a;
            Method declaredMethod = cls != null ? cls.getDeclaredMethod("setConsent", Map.class) : null;
            if (declaredMethod != null) {
                declaredMethod.invoke(this.b, mapA);
            }
            OTLogger.a("OneTrust", "Set consent values: " + mapA.entrySet());
            OTLogger.d("OneTrust", "Set consent values to Firebase successfully");
            return AbstractC0077a.b.a;
        } catch (IllegalAccessException e) {
            OTLogger.a("Unable to invoke Firebase Analytics setConsent method: " + e);
            return new AbstractC0077a.C0078a("Unable to invoke Firebase Analytics setConsent method", e);
        } catch (NoSuchFieldException e2) {
            OTLogger.a("Firebase Analytics SDK consent fields not found: " + e2);
            return new AbstractC0077a.C0078a("Firebase Analytics SDK consent fields not found", e2);
        } catch (NoSuchMethodException e3) {
            OTLogger.a("Firebase Analytics SDK does not support setConsent API: " + e3);
            return new AbstractC0077a.C0078a("Firebase Analytics SDK does not support setConsent API", e3);
        } catch (InvocationTargetException e4) {
            OTLogger.a("Error invoking Firebase Analytics setConsent method: " + e4);
            return new AbstractC0077a.C0078a("Error invoking Firebase Analytics setConsent method", e4);
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.gcm.firebase.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0077a {

        /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.gcm.firebase.a$a$b */
        public static final class b extends AbstractC0077a {
            public static final b a = new b();
        }

        /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.gcm.firebase.a$a$a, reason: collision with other inner class name */
        public static final class C0078a extends AbstractC0077a {
            public final String a;
            public final Exception b;

            public C0078a(String str) {
                Intrinsics.checkNotNullParameter(str, "reason");
                this.a = str;
                this.b = null;
            }

            public final String a() {
                return this.a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0078a)) {
                    return false;
                }
                C0078a c0078a = (C0078a) obj;
                return Intrinsics.areEqual(this.a, c0078a.a) && Intrinsics.areEqual(this.b, c0078a.b);
            }

            public final int hashCode() {
                int iHashCode = this.a.hashCode() * 31;
                Exception exc = this.b;
                return iHashCode + (exc == null ? 0 : exc.hashCode());
            }

            public final String toString() {
                return "Failure(reason=" + this.a + ", exception=" + this.b + ")";
            }

            public C0078a(String str, Exception exc) {
                Intrinsics.checkNotNullParameter(str, "reason");
                this.a = str;
                this.b = exc;
            }
        }
    }

    public final AbstractC0077a a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            this.a = FirebaseAnalytics.class;
            Method declaredMethod = FirebaseAnalytics.class.getDeclaredMethod("getInstance", Context.class);
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, context.getApplicationContext()) : null;
            this.b = objInvoke;
            if (objInvoke == null) {
                OTLogger.a("Firebase Analytics instance is null");
                return new AbstractC0077a.C0078a("Firebase Analytics instance is null");
            }
            this.c = Class.forName("com.google.firebase.analytics.FirebaseAnalytics$ConsentType");
            this.d = Class.forName("com.google.firebase.analytics.FirebaseAnalytics$ConsentStatus");
            OTLogger.a("OneTrust", "Firebase Analytics initialized successfully");
            return AbstractC0077a.b.a;
        } catch (ClassNotFoundException e) {
            OTLogger.a("FirebaseAnalytics SDK is not linked: " + e);
            return new AbstractC0077a.C0078a("FirebaseAnalytics SDK is not linked", e);
        } catch (IllegalAccessException e2) {
            OTLogger.a("Unable to access Firebase Analytics getInstance method: " + e2);
            return new AbstractC0077a.C0078a("Unable to access Firebase Analytics getInstance method", e2);
        } catch (NoSuchMethodException e3) {
            OTLogger.a("Unable to find Firebase Analytics getInstance method: " + e3);
            return new AbstractC0077a.C0078a("Unable to find Firebase Analytics getInstance method", e3);
        } catch (InvocationTargetException e4) {
            OTLogger.a("Error invoking Firebase Analytics getInstance method: " + e4);
            return new AbstractC0077a.C0078a("Error invoking Firebase Analytics getInstance method", e4);
        }
    }

    public final HashMap a(Map map) {
        Field declaredField;
        Field declaredField2;
        Field declaredField3;
        HashMap map2 = new HashMap();
        Class<?> cls = this.d;
        Object obj = (cls == null || (declaredField3 = cls.getDeclaredField("GRANTED")) == null) ? null : declaredField3.get(null);
        Class<?> cls2 = this.d;
        Object obj2 = (cls2 == null || (declaredField2 = cls2.getDeclaredField("DENIED")) == null) ? null : declaredField2.get(null);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            OTGCMConsentStatus oTGCMConsentStatus = (OTGCMConsentStatus) entry.getValue();
            Class<?> cls3 = this.c;
            map2.put((cls3 == null || (declaredField = cls3.getDeclaredField(str)) == null) ? null : declaredField.get(null), oTGCMConsentStatus == OTGCMConsentStatus.GRANTED ? obj : obj2);
        }
        return map2;
    }
}
