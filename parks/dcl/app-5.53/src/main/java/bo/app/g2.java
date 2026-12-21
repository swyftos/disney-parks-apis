package bo.app;

import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public interface g2 {
    public static final a a = a.a;

    public static final class a {
        static final /* synthetic */ a a = new a();

        /* JADX INFO: renamed from: bo.app.g2$a$a, reason: collision with other inner class name */
        static final class C0018a extends Lambda implements Function0 {
            final /* synthetic */ JSONObject b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0018a(JSONObject jSONObject) {
                super(0);
                this.b = jSONObject;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Failed to parse json. Returning unknown.\n" + this.b;
            }
        }

        private a() {
        }

        public final g2 a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "json");
            if (Intrinsics.areEqual(jSONObject.getString("type"), b.CONTENT_CARD_REFRESH.b())) {
                return new s0();
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new C0018a(jSONObject), 3, (Object) null);
            return new w0();
        }
    }

    public enum b {
        UNKNOWN(""),
        CONTENT_CARD_REFRESH("ccr");

        private final String b;

        b(String str) {
            this.b = str;
        }

        public final String b() {
            return this.b;
        }
    }

    b a();
}
