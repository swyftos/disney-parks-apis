package apptentive.com.android.feedback.appstorerating;

import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppStoreRatingInteraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B9\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/appstorerating/AppStoreRatingInteraction;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "id", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "storeID", "method", "url", "customStoreURL", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCustomStoreURL", "()Ljava/lang/String;", "setCustomStoreURL", "(Ljava/lang/String;)V", "getMethod", "getStoreID", "getUrl", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-ratings_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AppStoreRatingInteraction extends Interaction {
    private String customStoreURL;
    private final String method;

    /* JADX INFO: renamed from: storeID, reason: from kotlin metadata and from toString */
    private final String store_id;
    private final String url;

    /* JADX INFO: renamed from: getStoreID, reason: from getter */
    public final String getStore_id() {
        return this.store_id;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getCustomStoreURL() {
        return this.customStoreURL;
    }

    public final void setCustomStoreURL(String str) {
        this.customStoreURL = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppStoreRatingInteraction(String str, String str2, String str3, String str4, String str5) {
        super(str, InteractionType.INSTANCE.getAppStoreRating());
        Intrinsics.checkNotNullParameter(str, "id");
        this.store_id = str2;
        this.method = str3;
        this.url = str4;
        this.customStoreURL = str5;
    }

    @Override // apptentive.com.android.feedback.engagement.interactions.Interaction
    public String toString() {
        return AppStoreRatingInteraction.class.getSimpleName() + " (id=" + getId() + ", store_id=\"" + this.store_id + "\", method=\"" + this.method + "\", url=\"" + this.url + "\")";
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppStoreRatingInteraction)) {
            return false;
        }
        AppStoreRatingInteraction appStoreRatingInteraction = (AppStoreRatingInteraction) other;
        return Intrinsics.areEqual(this.store_id, appStoreRatingInteraction.store_id) && Intrinsics.areEqual(this.method, appStoreRatingInteraction.method) && Intrinsics.areEqual(this.url, appStoreRatingInteraction.url);
    }

    public int hashCode() {
        String str = this.store_id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.method;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.url;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
