package com.adobe.marketing.mobile.notificationbuilder.internal.templates;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData;
import com.adobe.marketing.mobile.services.Log;
import com.disney.id.android.Guest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CarouselPushTemplate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00132\u00020\u0001:\u0002\u0012\u0013B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", Guest.DATA, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)V", "carouselItems", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate$CarouselItem;", "getCarouselItems$notificationbuilder_phoneRelease", "()Ljava/util/List;", "carouselLayout", "", "getCarouselLayout$notificationbuilder_phoneRelease", "()Ljava/lang/String;", "carouselMode", "getCarouselMode$notificationbuilder_phoneRelease", "rawCarouselItems", "getRawCarouselItems$notificationbuilder_phoneRelease", "CarouselItem", "Companion", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AutoCarouselPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ManualCarouselPushTemplate;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class CarouselPushTemplate extends AEPPushTemplate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String SELF_TAG = "CarouselPushTemplate";
    private final List<CarouselItem> carouselItems;
    private final String carouselLayout;
    private final String carouselMode;
    private final String rawCarouselItems;

    public /* synthetic */ CarouselPushTemplate(NotificationData notificationData, DefaultConstructorMarker defaultConstructorMarker) {
        this(notificationData);
    }

    private CarouselPushTemplate(NotificationData notificationData) {
        super(notificationData, null);
        this.carouselLayout = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.CAROUSEL_LAYOUT);
        String requiredString = notificationData.getRequiredString("adb_items");
        this.rawCarouselItems = requiredString;
        String string = notificationData.getString(PushTemplateConstants.PushPayloadKeys.CAROUSEL_OPERATION_MODE);
        this.carouselMode = string == null ? PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE : string;
        this.carouselItems = INSTANCE.parseCarouselItemsFromString(requiredString);
    }

    /* JADX INFO: renamed from: getCarouselMode$notificationbuilder_phoneRelease, reason: from getter */
    public final String getCarouselMode() {
        return this.carouselMode;
    }

    public final List<CarouselItem> getCarouselItems$notificationbuilder_phoneRelease() {
        return this.carouselItems;
    }

    /* JADX INFO: renamed from: getCarouselLayout$notificationbuilder_phoneRelease, reason: from getter */
    public final String getCarouselLayout() {
        return this.carouselLayout;
    }

    /* JADX INFO: renamed from: getRawCarouselItems$notificationbuilder_phoneRelease, reason: from getter */
    public final String getRawCarouselItems() {
        return this.rawCarouselItems;
    }

    /* JADX INFO: compiled from: CarouselPushTemplate.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate$CarouselItem;", "", "imageUri", "", "captionText", "interactionUri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCaptionText", "()Ljava/lang/String;", "getImageUri", "getInteractionUri", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class CarouselItem {
        private final String captionText;
        private final String imageUri;
        private final String interactionUri;

        public static /* synthetic */ CarouselItem copy$default(CarouselItem carouselItem, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = carouselItem.imageUri;
            }
            if ((i & 2) != 0) {
                str2 = carouselItem.captionText;
            }
            if ((i & 4) != 0) {
                str3 = carouselItem.interactionUri;
            }
            return carouselItem.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImageUri() {
            return this.imageUri;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCaptionText() {
            return this.captionText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInteractionUri() {
            return this.interactionUri;
        }

        public final CarouselItem copy(String imageUri, String captionText, String interactionUri) {
            Intrinsics.checkNotNullParameter(imageUri, "imageUri");
            return new CarouselItem(imageUri, captionText, interactionUri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarouselItem)) {
                return false;
            }
            CarouselItem carouselItem = (CarouselItem) other;
            return Intrinsics.areEqual(this.imageUri, carouselItem.imageUri) && Intrinsics.areEqual(this.captionText, carouselItem.captionText) && Intrinsics.areEqual(this.interactionUri, carouselItem.interactionUri);
        }

        public int hashCode() {
            int iHashCode = this.imageUri.hashCode() * 31;
            String str = this.captionText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.interactionUri;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "CarouselItem(imageUri=" + this.imageUri + ", captionText=" + this.captionText + ", interactionUri=" + this.interactionUri + ')';
        }

        public CarouselItem(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "imageUri");
            this.imageUri = str;
            this.captionText = str2;
            this.interactionUri = str3;
        }

        public final String getImageUri() {
            return this.imageUri;
        }

        public final String getCaptionText() {
            return this.captionText;
        }

        public final String getInteractionUri() {
            return this.interactionUri;
        }
    }

    /* JADX INFO: compiled from: CarouselPushTemplate.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate$Companion;", "", "()V", "SELF_TAG", "", "invoke", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate;", Guest.DATA, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "parseCarouselItemsFromString", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate$CarouselItem;", "carouselItemsString", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CarouselPushTemplate invoke(NotificationData data) {
            Intrinsics.checkNotNullParameter(data, Guest.DATA);
            String string = data.getString(PushTemplateConstants.PushPayloadKeys.CAROUSEL_OPERATION_MODE);
            if (string == null) {
                string = PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE;
            }
            if (Intrinsics.areEqual(string, PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE)) {
                return new AutoCarouselPushTemplate(data);
            }
            return new ManualCarouselPushTemplate(data);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<CarouselItem> parseCarouselItemsFromString(String carouselItemsString) {
            ArrayList arrayList = new ArrayList();
            String str = carouselItemsString;
            if (str == null || str.length() == 0) {
                Log.debug(PushTemplateConstants.LOG_TAG, CarouselPushTemplate.SELF_TAG, "No carousel items found in the push template.", new Object[0]);
                return arrayList;
            }
            try {
                JSONArray jSONArray = new JSONArray(carouselItemsString);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString("img");
                    String strOptString = jSONObject.optString(PushTemplateConstants.CarouselItemKeys.TEXT, "");
                    String strOptString2 = jSONObject.optString("uri", "");
                    Intrinsics.checkNotNullExpressionValue(string, "imageUri");
                    arrayList.add(new CarouselItem(string, strOptString, strOptString2));
                }
                return arrayList;
            } catch (JSONException e) {
                Log.debug(PushTemplateConstants.LOG_TAG, CarouselPushTemplate.SELF_TAG, "Failed to parse carousel items from the push template: " + e.getLocalizedMessage(), new Object[0]);
                return arrayList;
            }
        }
    }
}
