package bo.app;

import apptentive.com.android.feedback.utils.FileStorageUtil;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r6 implements z2 {
    public static final a g = new a(null);
    private final String b;
    private final q2 c;
    private final boolean d;
    private o6 e;
    private final List f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements Function0 {
        final /* synthetic */ u2 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(u2 u2Var) {
            super(0);
            this.c = u2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Triggered action " + r6.this.getId() + " not eligible to be triggered by " + this.c.d() + " event. Current device time outside triggered action time window.";
        }
    }

    protected r6(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        String string = json.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "json.getString(ID)");
        this.b = string;
        this.c = new c5(json);
        JSONArray triggers = json.getJSONArray("trigger_condition");
        if (triggers.length() > 0) {
            p6 p6Var = p6.a;
            Intrinsics.checkNotNullExpressionValue(triggers, "triggers");
            arrayList.addAll(p6Var.a(triggers));
        }
        this.d = json.optBoolean(FileStorageUtil.PREFETCH_DIR, true);
    }

    private final boolean v() {
        return this.c.p() == -1 || DateTimeUtils.nowInSeconds() < this.c.p();
    }

    private final boolean w() {
        return this.c.b() == -1 || DateTimeUtils.nowInSeconds() > this.c.b();
    }

    private final boolean x() {
        return w() && v();
    }

    @Override // bo.app.z2
    public void a(o6 o6Var) {
        this.e = o6Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
    @Override // bo.app.z2
    public boolean b(u2 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!x()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new b(event), 3, (Object) null);
            return false;
        }
        Iterator it = this.f.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((t2) it.next()).a(event)) {
                if (i != -1) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i != -1) {
            return true;
        }
        return false;
    }

    @Override // bo.app.z2
    public o6 c() {
        return this.e;
    }

    @Override // bo.app.z2
    public final boolean d() {
        return this.d;
    }

    @Override // bo.app.z2
    public final String getId() {
        return this.b;
    }

    @Override // bo.app.z2
    public final q2 n() {
        return this.c;
    }

    public JSONObject u() {
        try {
            JSONObject jSONObject = (JSONObject) this.c.getValue();
            if (jSONObject == null) {
                return null;
            }
            jSONObject.put("id", this.b);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                jSONArray.put(((t2) it.next()).getValue());
            }
            jSONObject.put("trigger_condition", jSONArray);
            jSONObject.put(FileStorageUtil.PREFETCH_DIR, this.d);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
