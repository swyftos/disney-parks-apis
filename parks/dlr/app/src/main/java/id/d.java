package id;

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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u001aB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001a\u0010\u0017\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\n\u0082\u0001\u0002\u001b\u001c¨\u0006\u001d"}, d2 = {"Lid/d;", "Lid/a;", "Ljd/b;", "data", "<init>", "(Ljd/b;)V", "", "A", "Ljava/lang/String;", "getCarouselMode$notificationbuilder_phoneRelease", "()Ljava/lang/String;", "carouselMode", "", "Lid/d$a;", "B", "Ljava/util/List;", "z", "()Ljava/util/List;", "carouselItems", "C", "carouselLayout", "D", "getRawCarouselItems$notificationbuilder_phoneRelease", "rawCarouselItems", "E", "a", "b", "Lid/b;", "Lid/f;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class d extends a {

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final String carouselMode;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private final List<CarouselItem> carouselItems;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private final String carouselLayout;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private final String rawCarouselItems;

    /* JADX INFO: renamed from: id.d$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lid/d$a;", "", "", "imageUri", "captionText", "interactionUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CarouselItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String imageUri;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        private final String captionText;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        private final String interactionUri;

        public CarouselItem(@NotNull String str, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(str, "imageUri");
            this.imageUri = str;
            this.captionText = str2;
            this.interactionUri = str3;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCaptionText() {
            return this.captionText;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getImageUri() {
            return this.imageUri;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getInteractionUri() {
            return this.interactionUri;
        }

        public boolean equals(@Nullable Object other) {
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

        @NotNull
        public String toString() {
            return "CarouselItem(imageUri=" + this.imageUri + ", captionText=" + this.captionText + ", interactionUri=" + this.interactionUri + ')';
        }
    }

    /* JADX INFO: renamed from: id.d$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lid/d$b;", "", "<init>", "()V", "", "carouselItemsString", "", "Lid/d$a;", "c", "(Ljava/lang/String;)Ljava/util/List;", "Ljd/b;", "data", "Lid/d;", "b", "(Ljd/b;)Lid/d;", "SELF_TAG", "Ljava/lang/String;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<CarouselItem> c(String carouselItemsString) {
            ArrayList arrayList = new ArrayList();
            if (carouselItemsString == null || carouselItemsString.length() == 0) {
                t.a("PushTemplates", "CarouselPushTemplate", "No carousel items found in the push template.", new Object[0]);
                return arrayList;
            }
            try {
                JSONArray jSONArray = new JSONArray(carouselItemsString);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString("img");
                    String strOptString = jSONObject.optString("txt", "");
                    String strOptString2 = jSONObject.optString("uri", "");
                    Intrinsics.checkNotNullExpressionValue(string, "imageUri");
                    arrayList.add(new CarouselItem(string, strOptString, strOptString2));
                }
                return arrayList;
            } catch (JSONException e) {
                t.a("PushTemplates", "CarouselPushTemplate", "Failed to parse carousel items from the push template: " + e.getLocalizedMessage(), new Object[0]);
                return arrayList;
            }
        }

        @NotNull
        public final d b(@NotNull jd.b data) {
            Intrinsics.checkNotNullParameter(data, "data");
            String string = data.getString("adb_car_mode");
            if (string == null) {
                string = "auto";
            }
            return Intrinsics.areEqual(string, "auto") ? new b(data) : new f(data);
        }

        private Companion() {
        }
    }

    public /* synthetic */ d(jd.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @NotNull
    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getCarouselLayout() {
        return this.carouselLayout;
    }

    @NotNull
    public final List<CarouselItem> z() {
        return this.carouselItems;
    }

    private d(jd.b bVar) {
        super(bVar, null);
        this.carouselLayout = bVar.a("adb_car_layout");
        String strA = bVar.a("adb_items");
        this.rawCarouselItems = strA;
        String string = bVar.getString("adb_car_mode");
        this.carouselMode = string == null ? "auto" : string;
        this.carouselItems = INSTANCE.c(strA);
    }
}
