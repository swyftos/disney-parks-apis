package com.twilio.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKeys;
import com.twilio.voice.EventKeys;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: Preferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\b\u0010\u0002\u001a\u00020\u0001H\u0002\u001a\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007²\u0006\u0012\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00010\u0001X\u008a\u0084\u0002"}, d2 = {"sharedPreferences", "Landroid/content/SharedPreferences;", "sharedPreferencesFactory", "stringPreference", "Lkotlin/properties/ReadWriteProperty;", "", "", "shared-internal_release", "regularPreferences", "kotlin.jvm.PlatformType"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class PreferencesKt {
    private static final SharedPreferences sharedPreferences = sharedPreferencesFactory();

    private static final SharedPreferences sharedPreferencesFactory() {
        final Context applicationContext = ApplicationContextHolder.getApplicationContext();
        Lazy lazy = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.twilio.util.PreferencesKt$sharedPreferencesFactory$regularPreferences$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final SharedPreferences m2366invoke() {
                return applicationContext.getSharedPreferences("TwilioPreferencesPre23", 0);
            }
        });
        try {
            SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create("TwilioPreferences", MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC), applicationContext, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesCreate, "create(...)");
            return sharedPreferencesCreate;
        } catch (Throwable th) {
            TwilioLogger.INSTANCE.getLogger("sharedPreferencesFactory").w("Error creating EncryptedSharedPreferences, falling back to regular SharedPreferences", th);
            SharedPreferences sharedPreferencesSharedPreferencesFactory$lambda$0 = sharedPreferencesFactory$lambda$0(lazy);
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesSharedPreferencesFactory$lambda$0, "sharedPreferencesFactory$lambda$0(...)");
            return sharedPreferencesSharedPreferencesFactory$lambda$0;
        }
    }

    private static final SharedPreferences sharedPreferencesFactory$lambda$0(Lazy<? extends SharedPreferences> lazy) {
        return (SharedPreferences) lazy.getValue();
    }

    public static final ReadWriteProperty<Object, String> stringPreference() {
        return new ReadWriteProperty<Object, String>() { // from class: com.twilio.util.PreferencesKt.stringPreference.1
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return m2367getValue(obj, (KProperty<?>) kProperty);
            }

            public /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, Object obj2) {
                setValue(obj, (KProperty<?>) kProperty, (String) obj2);
            }

            /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
            public String m2367getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(property, "property");
                String string = PreferencesKt.sharedPreferences.getString(property.getName(), "");
                Intrinsics.checkNotNull(string);
                return string;
            }

            public void setValue(Object thisRef, KProperty<?> property, String value) {
                Intrinsics.checkNotNullParameter(property, "property");
                Intrinsics.checkNotNullParameter(value, EventKeys.VALUE_KEY);
                PreferencesKt.sharedPreferences.edit().putString(property.getName(), value).apply();
            }
        };
    }
}
