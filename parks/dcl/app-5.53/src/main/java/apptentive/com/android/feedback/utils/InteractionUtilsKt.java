package apptentive.com.android.feedback.utils;

import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.serialization.json.JsonConverter;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InteractionUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\u0002\u001a\u001d\u0010\u0003\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"getInteractionBackup", "T", "()Ljava/lang/Object;", "saveInteractionBackup", "", "", "interactionModel", "(Ljava/lang/Object;)V", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class InteractionUtilsKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public static final <T> void saveInteractionBackup(T t) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(t, "interactionModel");
        Log.d(LogTags.INSTANCE.getINTERACTIONS(), "Saving interaction model backup");
        try {
            String json = JsonConverter.INSTANCE.toJson(t);
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj != null) {
                ((AndroidSharedPrefDataStore) obj).putString("APPTENTIVE", "interaction_backup", json);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Error converting interaction model for backup", e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public static final /* synthetic */ <T> T getInteractionBackup() throws Exception {
        Log.w(LogTags.INSTANCE.getINTERACTIONS(), "Error creating ViewModel. Attempting backup.");
        try {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
            }
            String string = ((AndroidSharedPrefDataStore) obj).getString("APPTENTIVE", "interaction_backup", "");
            JsonConverter jsonConverter = JsonConverter.INSTANCE;
            Intrinsics.reifiedOperationMarker(4, "T");
            T t = (T) jsonConverter.fromJson(string, Object.class);
            Intrinsics.reifiedOperationMarker(1, "T");
            return t;
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Error creating ViewModel. Backup failed.", e);
            throw e;
        }
    }
}
