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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\f\u0010\u0015R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u001c\u0010\"\u001a\u0004\u0018\u00010\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u000f\u0010!¨\u0006$"}, d2 = {"Lid/c;", "Lid/a;", "Ljd/b;", "data", "<init>", "(Ljd/b;)V", "", "actionButtons", "", "Lid/c$a;", "z", "(Ljava/lang/String;)Ljava/util/List;", "A", "Ljava/lang/String;", "SELF_TAG", "B", "getActionButtonsString$notificationbuilder_phoneRelease", "()Ljava/lang/String;", "actionButtonsString", "C", "Ljava/util/List;", "()Ljava/util/List;", "actionButtonsList", "D", "remindLaterText", "", "E", "Ljava/lang/Long;", "()Ljava/lang/Long;", "remindLaterTimestamp", "", "F", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "remindLaterDuration", "a", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c extends id.a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final String SELF_TAG;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @Nullable
    private final String actionButtonsString;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @Nullable
    private final List<a> actionButtonsList;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @Nullable
    private final String remindLaterText;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @Nullable
    private final Long remindLaterTimestamp;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @Nullable
    private final Integer remindLaterDuration;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\bB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\t\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"Lid/c$a;", "", "", "label", "link", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Led/e;", "c", "Led/e;", "()Led/e;", "d", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String label;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private final String link;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final ed.e type;

        /* JADX INFO: renamed from: id.c$a$a, reason: collision with other inner class name and from kotlin metadata */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lid/c$a$a;", "", "<init>", "()V", "Lorg/json/JSONObject;", "jsonObject", "Lid/c$a;", "a", "(Lorg/json/JSONObject;)Lid/c$a;", "", "SELF_TAG", "Ljava/lang/String;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Nullable
            public final a a(@NotNull JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String string = jsonObject.getString("label");
                    Intrinsics.checkNotNullExpressionValue(string, "label");
                    if (string.length() == 0) {
                        t.a("PushTemplates", "ActionButton", "Label is empty", new Object[0]);
                        return null;
                    }
                    String string2 = jsonObject.getString("type");
                    String strOptString = (Intrinsics.areEqual(string2, "WEBURL") || Intrinsics.areEqual(string2, "DEEPLINK")) ? jsonObject.optString("uri") : null;
                    t.e("PushTemplates", "ActionButton", "Creating an ActionButton with label (" + string + "), uri (" + strOptString + "), and type (" + string2 + ").", new Object[0]);
                    return new a(string, strOptString, string2);
                } catch (JSONException e) {
                    t.f("PushTemplates", "ActionButton", "Exception in converting actionButtons json string to json object, Error : " + e.getLocalizedMessage() + '.', new Object[0]);
                    return null;
                }
            }

            private Companion() {
            }
        }

        public a(@NotNull String str, @Nullable String str2, @Nullable String str3) {
            ed.e eVarValueOf;
            Intrinsics.checkNotNullParameter(str, "label");
            this.label = str;
            this.link = str2;
            try {
                eVarValueOf = ed.e.valueOf(str3 == null ? "NONE" : str3);
            } catch (IllegalArgumentException e) {
                t.f("PushTemplates", "ActionButton", "Invalid action button type provided, defaulting to NONE. Error : " + e.getLocalizedMessage(), new Object[0]);
                eVarValueOf = ed.e.NONE;
            }
            this.type = eVarValueOf;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ed.e getType() {
            return this.type;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull jd.b bVar) {
        super(bVar, null);
        Intrinsics.checkNotNullParameter(bVar, "data");
        this.SELF_TAG = "BasicPushTemplate";
        String string = bVar.getString("adb_act");
        this.actionButtonsString = string;
        this.actionButtonsList = z(string);
        this.remindLaterText = bVar.getString("adb_rem_txt");
        this.remindLaterTimestamp = bVar.getLong("adb_rem_ts");
        this.remindLaterDuration = bVar.b("adb_rem_sec");
    }

    @Nullable
    public final List<a> A() {
        return this.actionButtonsList;
    }

    @Nullable
    /* JADX INFO: renamed from: B, reason: from getter */
    public final Integer getRemindLaterDuration() {
        return this.remindLaterDuration;
    }

    @Nullable
    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getRemindLaterText() {
        return this.remindLaterText;
    }

    @Nullable
    /* JADX INFO: renamed from: D, reason: from getter */
    public final Long getRemindLaterTimestamp() {
        return this.remindLaterTimestamp;
    }

    @Nullable
    public final List<a> z(@Nullable String actionButtons) {
        if (actionButtons == null) {
            t.a("PushTemplates", this.SELF_TAG, "Exception in converting actionButtons json string to json object, Error : actionButtons is null", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(actionButtons);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                a.Companion companion = a.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject");
                a aVarA = companion.a(jSONObject);
                if (aVarA != null) {
                    arrayList.add(aVarA);
                }
            }
            return arrayList;
        } catch (JSONException e) {
            t.f("PushTemplates", this.SELF_TAG, "Exception in converting actionButtons json string to json object, Error : " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }
}
