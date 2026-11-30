package apptentive.com.android.feedback.appstorerating;

import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter;
import apptentive.com.android.util.MapExtensionsKt;
import com.newrelic.agent.android.hybrid.data.HexAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppStoreRatingInteractionTypeConverter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/appstorerating/AppStoreRatingInteractionTypeConverter;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionTypeConverter;", "Lapptentive/com/android/feedback/appstorerating/AppStoreRatingInteraction;", "()V", "convert", "data", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "apptentive-ratings_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AppStoreRatingInteractionTypeConverter implements InteractionTypeConverter<AppStoreRatingInteraction> {
    @Override // apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter
    public AppStoreRatingInteraction convert(InteractionData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new AppStoreRatingInteraction(data.getId(), MapExtensionsKt.optString$default(data.getConfiguration(), "store_id", null, 2, null), MapExtensionsKt.optString$default(data.getConfiguration(), HexAttribute.HEX_ATTR_JSERROR_METHOD, null, 2, null), MapExtensionsKt.optString$default(data.getConfiguration(), "url", null, 2, null), null);
    }
}
