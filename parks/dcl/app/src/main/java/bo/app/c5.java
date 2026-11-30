package bo.app;

import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jivesoftware.smackx.delay.packet.DelayInformation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c5 implements q2 {
    public static final a i = new a(null);
    private final long b;
    private final long c;
    private final int d;
    private final int e;
    private final int f;
    private final m2 g;
    private final int h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements Function0 {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not convert ScheduleConfig to JSON";
        }
    }

    public c5(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.b = json.optLong("start_time", -1L);
        this.c = json.optLong("end_time", -1L);
        this.d = json.optInt("priority", 0);
        this.h = json.optInt("min_seconds_since_last_trigger", -1);
        this.e = json.optInt(DelayInformation.ELEMENT, 0);
        this.f = json.optInt("timeout", -1);
        this.g = new r4(json);
    }

    @Override // bo.app.q2
    public long b() {
        return this.b;
    }

    @Override // bo.app.q2
    public m2 i() {
        return this.g;
    }

    @Override // bo.app.q2
    public int j() {
        return this.d;
    }

    @Override // bo.app.q2
    public int k() {
        return this.f;
    }

    @Override // bo.app.q2
    public int o() {
        return this.e;
    }

    @Override // bo.app.q2
    public long p() {
        return this.c;
    }

    @Override // bo.app.q2
    public int r() {
        return this.h;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JSONObject getJsonObject() {
        try {
            JSONObject jSONObject = (JSONObject) i().getJsonObject();
            if (jSONObject == null) {
                return null;
            }
            jSONObject.put("start_time", b());
            jSONObject.put("end_time", p());
            jSONObject.put("priority", j());
            jSONObject.put("min_seconds_since_last_trigger", r());
            jSONObject.put("timeout", k());
            jSONObject.put(DelayInformation.ELEMENT, o());
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e, b.b);
            return null;
        }
    }
}
