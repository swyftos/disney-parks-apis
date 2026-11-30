package com.disney.hkdlprofile.domain;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.hkdlprofile.utils.EncryptedSharedPreferenceKt;
import com.disney.hkdlprofile.utils.Encryption;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/hkdlprofile/domain/ProfileDataMigrationHelper;", "", "<init>", "()V", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileDataMigrationHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00050\f¢\u0006\u0002\u0010\rJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J3\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u0002H\u0005H\u0002¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/hkdlprofile/domain/ProfileDataMigrationHelper$Companion;", "", "<init>", "()V", "getDecryptedFromSharedPreference", "T", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "preferenceKey", "", "key", "modelClass", "Ljava/lang/Class;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "defaultEncryption", "Lcom/disney/hkdlprofile/utils/Encryption;", "saveEncryptedToSharedPreference", "", "model", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Encryption defaultEncryption() {
            return Encryption.getDefault("Debug_TAG", "Debug_TAG", new byte[16]);
        }

        private final <T> void saveEncryptedToSharedPreference(Context context, String preferenceKey, String key, T model) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(preferenceKey, 0).edit();
            String json = GsonInstrumentation.toJson(new Gson(), model);
            Encryption encryptionDefaultEncryption = ProfileDataMigrationHelper.INSTANCE.defaultEncryption();
            editorEdit.putString(key, encryptionDefaultEncryption != null ? encryptionDefaultEncryption.encryptOrNull(json) : null);
            editorEdit.apply();
        }

        public final <T> T getDecryptedFromSharedPreference(Context context, String preferenceKey, String key, Class<T> modelClass) {
            String strDecryptOrNull;
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(preferenceKey, "preferenceKey");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            T t = null;
            String string = context.getSharedPreferences(preferenceKey, 0).getString(key, null);
            if (string == null) {
                return null;
            }
            Encryption encryptionDefaultEncryption = defaultEncryption();
            if (encryptionDefaultEncryption != null && (strDecryptOrNull = encryptionDefaultEncryption.decryptOrNull(string)) != null) {
                t = (T) EncryptedSharedPreferenceKt.nullSafeGsonModel(strDecryptOrNull, modelClass);
            }
            if (t != null) {
                return t;
            }
            T t2 = (T) EncryptedSharedPreferenceKt.nullSafeGsonModel(string, modelClass);
            if (t2 != null) {
                saveEncryptedToSharedPreference(context, preferenceKey, key, t2);
            }
            return t2;
        }

        private Companion() {
        }
    }
}
