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
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\fR\u001a\u0010\u0011\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0014\u0010\u0010R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u000e\u0010\u001e¨\u0006!"}, d2 = {"Lid/i;", "Lid/a;", "Ljd/b;", "data", "<init>", "(Ljd/b;)V", "", "ratingActionJsonString", "", "Lid/i$a;", "A", "(Ljava/lang/String;)Ljava/util/List;", "Ljava/lang/String;", "SELF_TAG", "B", "D", "()Ljava/lang/String;", "ratingUnselectedIcon", "C", "ratingSelectedIcon", "getRatingActionString$notificationbuilder_phoneRelease", "ratingActionString", "E", "Ljava/util/List;", "z", "()Ljava/util/List;", "ratingActionList", "", "F", "I", "()I", "ratingSelected", "a", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class i extends id.a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final String SELF_TAG;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private final String ratingUnselectedIcon;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private final String ratingSelectedIcon;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private final String ratingActionString;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private final List<a> ratingActionList;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final int ratingSelected;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Lid/i$a;", "", "Led/e;", "type", "", "link", "<init>", "(Led/e;Ljava/lang/String;)V", "a", "Led/e;", "b", "()Led/e;", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final ed.e type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private final String link;

        /* JADX INFO: renamed from: id.i$a$a, reason: collision with other inner class name and from kotlin metadata */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lid/i$a$a;", "", "<init>", "()V", "Lorg/json/JSONObject;", "jsonObject", "Lid/i$a;", "a", "(Lorg/json/JSONObject;)Lid/i$a;", "", "SELF_TAG", "Ljava/lang/String;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Nullable
            public final a a(@NotNull JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String string = jsonObject.getString("type");
                    Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(Pus…stants.RatingAction.TYPE)");
                    ed.e eVarValueOf = ed.e.valueOf(string);
                    String string2 = (eVarValueOf == ed.e.WEBURL || eVarValueOf == ed.e.DEEPLINK) ? jsonObject.getString("uri") : null;
                    t.e("PushTemplates", "RatingAction", "Creating a rating action with uri (" + string2 + "), and type (" + eVarValueOf + ").", new Object[0]);
                    return new a(eVarValueOf, string2);
                } catch (Exception e) {
                    t.f("PushTemplates", "RatingAction", "Exception in converting rating action json string to json object, Error : " + e.getLocalizedMessage() + '.', new Object[0]);
                    return null;
                }
            }

            private Companion() {
            }
        }

        public a(@NotNull ed.e eVar, @Nullable String str) {
            Intrinsics.checkNotNullParameter(eVar, "type");
            this.type = eVar;
            this.link = str;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final ed.e getType() {
            return this.type;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull jd.b bVar) {
        super(bVar, null);
        Intrinsics.checkNotNullParameter(bVar, "data");
        this.SELF_TAG = "ProductRatingPushTemplate";
        this.ratingUnselectedIcon = bVar.a("adb_rate_unselected_icon");
        this.ratingSelectedIcon = bVar.a("adb_rate_selected_icon");
        String strA = bVar.a("adb_rate_act");
        this.ratingActionString = strA;
        List<a> listA = A(strA);
        if (listA == null) {
            throw new IllegalArgumentException("Required field \"adb_rate_act\" is invalid.");
        }
        this.ratingActionList = listA;
        if (listA.size() < 3 || listA.size() > 5) {
            throw new IllegalArgumentException("\"adb_rate_act\" field must have 3 to 5 rating actions");
        }
        Integer numB = bVar.b("ratingSelected");
        this.ratingSelected = numB != null ? numB.intValue() : -1;
    }

    private final List<a> A(String ratingActionJsonString) {
        if (ratingActionJsonString == null || ratingActionJsonString.length() == 0) {
            t.a("PushTemplates", this.SELF_TAG, "Exception in converting rating uri json string to json array, Error : rating uris is null", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(ratingActionJsonString);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                a.Companion companion = a.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject");
                a aVarA = companion.a(jSONObject);
                if (aVarA == null) {
                    return null;
                }
                arrayList.add(aVarA);
            }
            return arrayList;
        } catch (Exception e) {
            t.a("PushTemplates", this.SELF_TAG, "Exception in converting rating uri json string to json array, Error : " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final int getRatingSelected() {
        return this.ratingSelected;
    }

    @NotNull
    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getRatingSelectedIcon() {
        return this.ratingSelectedIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getRatingUnselectedIcon() {
        return this.ratingUnselectedIcon;
    }

    @NotNull
    public final List<a> z() {
        return this.ratingActionList;
    }
}
