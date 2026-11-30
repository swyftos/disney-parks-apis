package zd;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0010B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0016"}, d2 = {"Lzd/e;", "", "", "url", NotificationUtils.BODY_DEFAULT, "contentType", "", "timeout", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Lld/d;", "e", "()Lld/d;", "default", "d", "(I)I", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "I", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class e {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String body;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String contentType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int timeout;

    /* JADX INFO: renamed from: zd.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lzd/e$a;", "", "<init>", "()V", "Lld/d;", "dataEntity", "Lzd/e;", "a", "(Lld/d;)Lzd/e;", "", "BODY", "Ljava/lang/String;", "CONTENT_TYPE", "EMPTY_JSON", "TIME_OUT", "URL", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a(@NotNull ld.d dataEntity) {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
            String strA = dataEntity.a();
            if (strA == null) {
                strA = "";
            }
            try {
                jSONObject = new JSONObject(strA);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(URL)");
            String strOptString2 = jSONObject.optString(NotificationUtils.BODY_DEFAULT);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(BODY)");
            String strOptString3 = jSONObject.optString("contentType");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "jsonObject.optString(CONTENT_TYPE)");
            return new e(strOptString, strOptString2, strOptString3, jSONObject.optInt("timeout", 0));
        }

        private Companion() {
        }
    }

    public e(@NotNull String str, @NotNull String str2, @NotNull String str3, int i) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(str2, NotificationUtils.BODY_DEFAULT);
        Intrinsics.checkNotNullParameter(str3, "contentType");
        this.url = str;
        this.body = str2;
        this.contentType = str3;
        this.timeout = i;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final /* synthetic */ int d(int i) {
        int i2 = this.timeout;
        return i2 > 0 ? i2 : i;
    }

    @NotNull
    public final ld.d e() {
        String string;
        try {
            string = JSONObjectInstrumentation.toString(new JSONObject(MapsKt.mapOf(new Pair[]{TuplesKt.to("url", this.url), TuplesKt.to(NotificationUtils.BODY_DEFAULT, this.body), TuplesKt.to("contentType", this.contentType), TuplesKt.to("timeout", Integer.valueOf(this.timeout))})));
        } catch (Exception unused) {
            string = "";
        }
        Intrinsics.checkNotNullExpressionValue(string, "try {\n            JSONOb…     EMPTY_JSON\n        }");
        return new ld.d(string);
    }
}
