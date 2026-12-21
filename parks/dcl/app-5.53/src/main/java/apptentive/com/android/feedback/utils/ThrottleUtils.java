package apptentive.com.android.feedback.utils;

import android.annotation.SuppressLint;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThrottleUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/utils/ThrottleUtils;", "", "()V", "CONVERSATION_TYPE", "", "ROSTER_TYPE", "defaultThrottleLength", "", "ratingThrottleLength", "getRatingThrottleLength$apptentive_feedback_release", "()Ljava/lang/Long;", "setRatingThrottleLength$apptentive_feedback_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "logThrottle", "", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "throttleLength", "interactionLastThrottledLength", "shouldThrottleInteraction", "", "shouldThrottleReset", "fileType", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ThrottleUtils {
    public static final String CONVERSATION_TYPE = "Conversation";
    public static final String ROSTER_TYPE = "Roster";
    private static Long ratingThrottleLength;
    public static final ThrottleUtils INSTANCE = new ThrottleUtils();
    private static final long defaultThrottleLength = TimeUnit.SECONDS.toMillis(1);

    private ThrottleUtils() {
    }

    public final Long getRatingThrottleLength$apptentive_feedback_release() {
        return ratingThrottleLength;
    }

    public final void setRatingThrottleLength$apptentive_feedback_release(Long l) {
        ratingThrottleLength = l;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @SuppressLint({"ApplySharedPref"})
    public final boolean shouldThrottleInteraction(Interaction interaction) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        String name = interaction.getType().getName();
        InteractionType.Companion companion = InteractionType.INSTANCE;
        boolean zContains = CollectionsKt.listOf(new InteractionType[]{companion.getGoogleInAppReview(), companion.getRatingDialog()}).contains(interaction.getType());
        long jCurrentTimeMillis = System.currentTimeMillis();
        DependencyProvider dependencyProvider = DependencyProvider.INSTANCE;
        Provider provider = (Provider) dependencyProvider.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        long j = jCurrentTimeMillis - ((AndroidSharedPrefDataStore) obj).getLong("com.apptentive.sdk.throttle", name, 0L);
        Long l = ratingThrottleLength;
        if (l == null) {
            return false;
        }
        long jLongValue = l.longValue();
        if (zContains && j < jLongValue) {
            INSTANCE.logThrottle(interaction, jLongValue, j);
            return true;
        }
        if (!zContains) {
            long j2 = defaultThrottleLength;
            if (j < j2) {
                INSTANCE.logThrottle(interaction, j2, j);
                return true;
            }
        }
        Provider provider2 = (Provider) dependencyProvider.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider2 == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj2 = provider2.get();
        if (obj2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        ((AndroidSharedPrefDataStore) obj2).putLong("com.apptentive.sdk.throttle", name, jCurrentTimeMillis);
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final boolean shouldThrottleReset(String fileType) throws MissingProviderException {
        String string$default;
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        AndroidSharedPrefDataStore androidSharedPrefDataStore = (AndroidSharedPrefDataStore) obj;
        if (Intrinsics.areEqual(fileType, CONVERSATION_TYPE)) {
            string$default = AndroidSharedPrefDataStore.DefaultImpls.getString$default(androidSharedPrefDataStore, "com.apptentive.sdk.throttle", "conversation_reset_throttle", null, 4, null);
        } else {
            string$default = AndroidSharedPrefDataStore.DefaultImpls.getString$default(androidSharedPrefDataStore, "com.apptentive.sdk.throttle", "roster_reset_throttle", null, 4, null);
        }
        if (string$default.length() == 0 || !Intrinsics.areEqual(string$default, Constants.SDK_VERSION)) {
            Log.d(LogTags.INSTANCE.getCONVERSATION(), fileType + " reset NOT throttled");
            androidSharedPrefDataStore.putString("com.apptentive.sdk.throttle", "conversation_reset_throttle", Constants.SDK_VERSION);
            return false;
        }
        Log.d(LogTags.INSTANCE.getCONVERSATION(), fileType + " reset throttled");
        return true;
    }

    private final void logThrottle(Interaction interaction, long throttleLength, long interactionLastThrottledLength) {
        String name = interaction.getType().getName();
        String id = interaction.getId();
        Log.w(LogTags.INSTANCE.getINTERACTIONS(), name + " with id " + id + " throttled. Throttle length is " + throttleLength + "ms. Can be shown again in " + (throttleLength - interactionLastThrottledLength) + "ms.");
    }
}
