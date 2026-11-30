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

/* JADX INFO: compiled from: ProductCatalogPushTemplate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\r¨\u0006 "}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductCatalogPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", Guest.DATA, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)V", "catalogItems", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductCatalogPushTemplate$CatalogItem;", "getCatalogItems$notificationbuilder_phoneRelease", "()Ljava/util/List;", "ctaButtonColor", "", "getCtaButtonColor$notificationbuilder_phoneRelease", "()Ljava/lang/String;", "ctaButtonText", "getCtaButtonText$notificationbuilder_phoneRelease", "ctaButtonTextColor", "getCtaButtonTextColor$notificationbuilder_phoneRelease", "ctaButtonUri", "getCtaButtonUri$notificationbuilder_phoneRelease", "currentIndex", "", "getCurrentIndex$notificationbuilder_phoneRelease", "()I", "setCurrentIndex$notificationbuilder_phoneRelease", "(I)V", "displayLayout", "getDisplayLayout$notificationbuilder_phoneRelease", "rawCatalogItems", "getRawCatalogItems$notificationbuilder_phoneRelease", "CatalogItem", "Companion", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ProductCatalogPushTemplate extends AEPPushTemplate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String SELF_TAG = "ProductCatalogPushTemplate";
    private final List<CatalogItem> catalogItems;
    private final String ctaButtonColor;
    private final String ctaButtonText;
    private final String ctaButtonTextColor;
    private final String ctaButtonUri;
    private int currentIndex;
    private final String displayLayout;
    private final String rawCatalogItems;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCatalogPushTemplate(NotificationData notificationData) {
        super(notificationData, null);
        Intrinsics.checkNotNullParameter(notificationData, Guest.DATA);
        this.ctaButtonText = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.CATALOG_CTA_BUTTON_TEXT);
        this.ctaButtonColor = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.CATALOG_CTA_BUTTON_COLOR);
        this.ctaButtonTextColor = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.CATALOG_CTA_BUTTON_TEXT_COLOR);
        this.ctaButtonUri = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.CATALOG_CTA_BUTTON_URI);
        this.displayLayout = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.CATALOG_LAYOUT);
        String requiredString = notificationData.getRequiredString("adb_items");
        this.rawCatalogItems = requiredString;
        this.catalogItems = INSTANCE.parseCatalogItemsFromString(requiredString);
        Integer integer = notificationData.getInteger(PushTemplateConstants.IntentKeys.CATALOG_ITEM_INDEX);
        this.currentIndex = integer != null ? integer.intValue() : 0;
    }

    /* JADX INFO: renamed from: getCtaButtonText$notificationbuilder_phoneRelease, reason: from getter */
    public final String getCtaButtonText() {
        return this.ctaButtonText;
    }

    /* JADX INFO: renamed from: getCtaButtonColor$notificationbuilder_phoneRelease, reason: from getter */
    public final String getCtaButtonColor() {
        return this.ctaButtonColor;
    }

    /* JADX INFO: renamed from: getCtaButtonTextColor$notificationbuilder_phoneRelease, reason: from getter */
    public final String getCtaButtonTextColor() {
        return this.ctaButtonTextColor;
    }

    /* JADX INFO: renamed from: getCtaButtonUri$notificationbuilder_phoneRelease, reason: from getter */
    public final String getCtaButtonUri() {
        return this.ctaButtonUri;
    }

    /* JADX INFO: renamed from: getDisplayLayout$notificationbuilder_phoneRelease, reason: from getter */
    public final String getDisplayLayout() {
        return this.displayLayout;
    }

    /* JADX INFO: renamed from: getRawCatalogItems$notificationbuilder_phoneRelease, reason: from getter */
    public final String getRawCatalogItems() {
        return this.rawCatalogItems;
    }

    public final List<CatalogItem> getCatalogItems$notificationbuilder_phoneRelease() {
        return this.catalogItems;
    }

    /* JADX INFO: renamed from: getCurrentIndex$notificationbuilder_phoneRelease, reason: from getter */
    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final void setCurrentIndex$notificationbuilder_phoneRelease(int i) {
        this.currentIndex = i;
    }

    /* JADX INFO: compiled from: ProductCatalogPushTemplate.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductCatalogPushTemplate$CatalogItem;", "", "title", "", "body", "img", PushTemplateConstants.CatalogItemKeys.PRICE, "uri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getImg", "getPrice", "getTitle", "getUri", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class CatalogItem {
        private final String body;
        private final String img;
        private final String price;
        private final String title;
        private final String uri;

        public static /* synthetic */ CatalogItem copy$default(CatalogItem catalogItem, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = catalogItem.title;
            }
            if ((i & 2) != 0) {
                str2 = catalogItem.body;
            }
            if ((i & 4) != 0) {
                str3 = catalogItem.img;
            }
            if ((i & 8) != 0) {
                str4 = catalogItem.price;
            }
            if ((i & 16) != 0) {
                str5 = catalogItem.uri;
            }
            String str6 = str5;
            String str7 = str3;
            return catalogItem.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getImg() {
            return this.img;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        public final CatalogItem copy(String title, String body, String img, String price, String uri) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(img, "img");
            Intrinsics.checkNotNullParameter(price, PushTemplateConstants.CatalogItemKeys.PRICE);
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new CatalogItem(title, body, img, price, uri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CatalogItem)) {
                return false;
            }
            CatalogItem catalogItem = (CatalogItem) other;
            return Intrinsics.areEqual(this.title, catalogItem.title) && Intrinsics.areEqual(this.body, catalogItem.body) && Intrinsics.areEqual(this.img, catalogItem.img) && Intrinsics.areEqual(this.price, catalogItem.price) && Intrinsics.areEqual(this.uri, catalogItem.uri);
        }

        public int hashCode() {
            return (((((((this.title.hashCode() * 31) + this.body.hashCode()) * 31) + this.img.hashCode()) * 31) + this.price.hashCode()) * 31) + this.uri.hashCode();
        }

        public String toString() {
            return "CatalogItem(title=" + this.title + ", body=" + this.body + ", img=" + this.img + ", price=" + this.price + ", uri=" + this.uri + ')';
        }

        public CatalogItem(String str, String str2, String str3, String str4, String str5) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "body");
            Intrinsics.checkNotNullParameter(str3, "img");
            Intrinsics.checkNotNullParameter(str4, PushTemplateConstants.CatalogItemKeys.PRICE);
            Intrinsics.checkNotNullParameter(str5, "uri");
            this.title = str;
            this.body = str2;
            this.img = str3;
            this.price = str4;
            this.uri = str5;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getImg() {
            return this.img;
        }

        public final String getPrice() {
            return this.price;
        }

        public final String getUri() {
            return this.uri;
        }
    }

    /* JADX INFO: compiled from: ProductCatalogPushTemplate.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductCatalogPushTemplate$Companion;", "", "()V", "SELF_TAG", "", "parseCatalogItemsFromString", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductCatalogPushTemplate$CatalogItem;", "catalogItemsString", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<CatalogItem> parseCatalogItemsFromString(String catalogItemsString) {
            String str = "body";
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(catalogItemsString);
                if (jSONArray.length() != 3) {
                    throw new IllegalArgumentException("3 catalog items are required for a Product Catalog notification.");
                }
                int length = jSONArray.length();
                int i = 0;
                while (i < length) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String string = jSONObject.getString("title");
                        String string2 = jSONObject.getString(str);
                        String string3 = jSONObject.getString("img");
                        String string4 = jSONObject.getString(PushTemplateConstants.CatalogItemKeys.PRICE);
                        String string5 = jSONObject.getString("uri");
                        Intrinsics.checkNotNullExpressionValue(string, "title");
                        Intrinsics.checkNotNullExpressionValue(string2, str);
                        String str2 = str;
                        Intrinsics.checkNotNullExpressionValue(string3, "image");
                        Intrinsics.checkNotNullExpressionValue(string4, PushTemplateConstants.CatalogItemKeys.PRICE);
                        Intrinsics.checkNotNullExpressionValue(string5, "uri");
                        arrayList.add(new CatalogItem(string, string2, string3, string4, string5));
                        i++;
                        str = str2;
                    } catch (JSONException e) {
                        Log.error(PushTemplateConstants.LOG_TAG, ProductCatalogPushTemplate.SELF_TAG, "Failed to parse catalog item at index " + i + ": " + e.getLocalizedMessage(), new Object[0]);
                        throw new IllegalArgumentException("3 catalog items are required for a Product Catalog notification.");
                    }
                }
                return arrayList;
            } catch (JSONException e2) {
                Log.error(PushTemplateConstants.LOG_TAG, ProductCatalogPushTemplate.SELF_TAG, "Exception occurred when creating json array from the catalog items string: " + e2.getLocalizedMessage(), new Object[0]);
                throw new IllegalArgumentException("Catalog items string containing a valid json array was not found.");
            }
        }
    }
}
