package id;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0002$%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\r\u0010\nR\u001a\u0010\u0010\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u000f\u0010\nR\u001a\u0010\u0013\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001a\u0010\u0015\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0014\u0010\nR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0011\u0010 \"\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lid/h;", "Lid/a;", "Ljd/b;", "data", "<init>", "(Ljd/b;)V", "", "A", "Ljava/lang/String;", "B", "()Ljava/lang/String;", "ctaButtonText", "ctaButtonColor", "C", "ctaButtonTextColor", "D", "ctaButtonUri", "E", "F", "displayLayout", "getRawCatalogItems$notificationbuilder_phoneRelease", "rawCatalogItems", "", "Lid/h$a;", "G", "Ljava/util/List;", "z", "()Ljava/util/List;", "catalogItems", "", "H", "I", "()I", "setCurrentIndex$notificationbuilder_phoneRelease", "(I)V", "currentIndex", "a", "b", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class h extends a {

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final String ctaButtonText;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private final String ctaButtonColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private final String ctaButtonTextColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private final String ctaButtonUri;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private final String displayLayout;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private final String rawCatalogItems;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private final List<CatalogItem> catalogItems;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private int currentIndex;

    /* JADX INFO: renamed from: id.h$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lid/h$a;", "", "", NotificationUtils.TITLE_DEFAULT, NotificationUtils.BODY_DEFAULT, "img", "price", "uri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "c", "e", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CatalogItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final String body;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final String img;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        private final String price;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        private final String uri;

        public CatalogItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, NotificationUtils.TITLE_DEFAULT);
            Intrinsics.checkNotNullParameter(str2, NotificationUtils.BODY_DEFAULT);
            Intrinsics.checkNotNullParameter(str3, "img");
            Intrinsics.checkNotNullParameter(str4, "price");
            Intrinsics.checkNotNullParameter(str5, "uri");
            this.title = str;
            this.body = str2;
            this.img = str3;
            this.price = str4;
            this.uri = str5;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getImg() {
            return this.img;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        public boolean equals(@Nullable Object other) {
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

        @NotNull
        public String toString() {
            return "CatalogItem(title=" + this.title + ", body=" + this.body + ", img=" + this.img + ", price=" + this.price + ", uri=" + this.uri + ')';
        }
    }

    /* JADX INFO: renamed from: id.h$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lid/h$b;", "", "<init>", "()V", "", "catalogItemsString", "", "Lid/h$a;", "b", "(Ljava/lang/String;)Ljava/util/List;", "SELF_TAG", "Ljava/lang/String;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<CatalogItem> b(String catalogItemsString) {
            String str = NotificationUtils.BODY_DEFAULT;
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
                        String string = jSONObject.getString(NotificationUtils.TITLE_DEFAULT);
                        String string2 = jSONObject.getString(str);
                        String string3 = jSONObject.getString("img");
                        String string4 = jSONObject.getString("price");
                        String string5 = jSONObject.getString("uri");
                        Intrinsics.checkNotNullExpressionValue(string, NotificationUtils.TITLE_DEFAULT);
                        Intrinsics.checkNotNullExpressionValue(string2, str);
                        String str2 = str;
                        Intrinsics.checkNotNullExpressionValue(string3, "image");
                        Intrinsics.checkNotNullExpressionValue(string4, "price");
                        Intrinsics.checkNotNullExpressionValue(string5, "uri");
                        arrayList.add(new CatalogItem(string, string2, string3, string4, string5));
                        i++;
                        str = str2;
                    } catch (JSONException e) {
                        t.b("PushTemplates", "ProductCatalogPushTemplate", "Failed to parse catalog item at index " + i + ": " + e.getLocalizedMessage(), new Object[0]);
                        throw new IllegalArgumentException("3 catalog items are required for a Product Catalog notification.");
                    }
                }
                return arrayList;
            } catch (JSONException e2) {
                t.b("PushTemplates", "ProductCatalogPushTemplate", "Exception occurred when creating json array from the catalog items string: " + e2.getLocalizedMessage(), new Object[0]);
                throw new IllegalArgumentException("Catalog items string containing a valid json array was not found.");
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull jd.b bVar) {
        super(bVar, null);
        Intrinsics.checkNotNullParameter(bVar, "data");
        this.ctaButtonText = bVar.a("adb_cta_txt");
        this.ctaButtonColor = bVar.a("adb_cta_clr");
        this.ctaButtonTextColor = bVar.a("adb_cta_txt_clr");
        this.ctaButtonUri = bVar.a("adb_cta_uri");
        this.displayLayout = bVar.a("adb_display");
        String strA = bVar.a("adb_items");
        this.rawCatalogItems = strA;
        this.catalogItems = INSTANCE.b(strA);
        Integer numB = bVar.b("catalogItemIndex");
        this.currentIndex = numB != null ? numB.intValue() : 0;
    }

    @NotNull
    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getCtaButtonColor() {
        return this.ctaButtonColor;
    }

    @NotNull
    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getCtaButtonText() {
        return this.ctaButtonText;
    }

    @NotNull
    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getCtaButtonTextColor() {
        return this.ctaButtonTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getCtaButtonUri() {
        return this.ctaButtonUri;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: F, reason: from getter */
    public final String getDisplayLayout() {
        return this.displayLayout;
    }

    @NotNull
    public final List<CatalogItem> z() {
        return this.catalogItems;
    }
}
