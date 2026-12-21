package bo.app;

import android.content.Context;
import com.braze.enums.inappmessage.MessageType;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class f3 extends t6 {
    public static final c l = new c(null);
    private final IInAppMessage i;
    private final JSONObject j;
    private final z1 k;

    static final class a extends Lambda implements Function0 {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(JSONObject jSONObject) {
            super(0);
            this.b = jSONObject;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Attempting to parse in-app message triggered action with JSON: " + JsonUtils.getPrettyPrintedString(this.b);
        }
    }

    static final class b extends Lambda implements Function0 {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to parse in-app message triggered action.";
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MessageType.values().length];
            try {
                iArr[MessageType.HTML_FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MessageType.FULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MessageType.MODAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MessageType.SLIDEUP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MessageType.HTML.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    static final class e extends Lambda implements Function0 {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Attempting to publish in-app message after delay of " + f3.this.n().o() + " seconds.";
        }
    }

    static final class f extends Lambda implements Function0 {
        final /* synthetic */ u2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(u2 u2Var) {
            super(0);
            this.b = u2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Cannot perform triggered action for " + this.b + " due to in-app message json being null";
        }
    }

    static final class g extends Lambda implements Function0 {
        final /* synthetic */ u2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(u2 u2Var) {
            super(0);
            this.b = u2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Cannot perform triggered action for " + this.b + " due to deserialized in-app message being null";
        }
    }

    static final class h extends Lambda implements Function0 {
        public static final h b = new h();

        h() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Caught exception while performing triggered action.";
        }
    }

    static final class i extends Lambda implements Function0 {
        public static final i b = new i();

        i() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "In-app message has no remote assets for prefetch. Returning empty list.";
        }
    }

    static final class j extends Lambda implements Function0 {
        j() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to return remote paths to assets for type: ");
            IInAppMessage iInAppMessage = f3.this.i;
            sb.append(iInAppMessage != null ? iInAppMessage.getMessageType() : null);
            return sb.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(JSONObject jSONObject, z1 z1Var) throws JSONException {
        super(jSONObject);
        Intrinsics.checkNotNullParameter(jSONObject, "json");
        Intrinsics.checkNotNullParameter(z1Var, "brazeManager");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, this, BrazeLogger.Priority.V, (Throwable) null, new a(jSONObject), 2, (Object) null);
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        this.k = z1Var;
        this.j = jSONObject2;
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "inAppMessageObject");
        IInAppMessage iInAppMessageA = com.braze.support.h.a(jSONObject2, z1Var);
        this.i = iInAppMessageA;
        if (iInAppMessageA != null) {
            return;
        }
        BrazeLogger.brazelog$default(brazeLogger, this, BrazeLogger.Priority.W, (Throwable) null, b.b, 2, (Object) null);
        throw new IllegalArgumentException("Failed to parse in-app message triggered action with JSON: " + JsonUtils.getPrettyPrintedString(jSONObject));
    }

    @Override // bo.app.z2
    public List l() {
        ArrayList arrayList = new ArrayList();
        IInAppMessage iInAppMessage = this.i;
        List remoteAssetPathsForPrefetch = iInAppMessage != null ? iInAppMessage.getRemoteAssetPathsForPrefetch() : null;
        if (remoteAssetPathsForPrefetch == null || remoteAssetPathsForPrefetch.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, i.b, 3, (Object) null);
            return arrayList;
        }
        IInAppMessage iInAppMessage2 = this.i;
        MessageType messageType = iInAppMessage2 != null ? iInAppMessage2.getMessageType() : null;
        int i2 = messageType == null ? -1 : d.a[messageType.ordinal()];
        if (i2 == 1) {
            arrayList.add(new s4(t4.ZIP, (String) remoteAssetPathsForPrefetch.get(0)));
            return arrayList;
        }
        if (i2 == 2 || i2 == 3 || i2 == 4) {
            arrayList.add(new s4(t4.IMAGE, (String) remoteAssetPathsForPrefetch.get(0)));
            return arrayList;
        }
        if (i2 != 5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, new j(), 2, (Object) null);
            return arrayList;
        }
        Iterator it = remoteAssetPathsForPrefetch.iterator();
        while (it.hasNext()) {
            arrayList.add(new s4(t4.FILE, (String) it.next()));
        }
        return arrayList;
    }

    @Override // bo.app.r6
    /* JADX INFO: renamed from: u */
    public JSONObject forJsonPut() {
        try {
            JSONObject jSONObjectForJsonPut = super.forJsonPut();
            if (jSONObjectForJsonPut != null) {
                IInAppMessage iInAppMessage = this.i;
                jSONObjectForJsonPut.put("data", iInAppMessage != null ? (JSONObject) iInAppMessage.forJsonPut() : null);
                jSONObjectForJsonPut.put("type", "inapp");
                return jSONObjectForJsonPut;
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    @Override // bo.app.z2
    public void a(Context context, i2 i2Var, u2 u2Var, long j2) {
        f3 f3Var;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(i2Var, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(u2Var, "triggerEvent");
        try {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            f3Var = this;
            try {
                BrazeLogger.brazelog$default(brazeLogger, f3Var, (BrazeLogger.Priority) null, (Throwable) null, new e(), 3, (Object) null);
                JSONObject jSONObject = f3Var.j;
                if (jSONObject == null) {
                    BrazeLogger.brazelog$default(brazeLogger, f3Var, BrazeLogger.Priority.W, (Throwable) null, new f(u2Var), 2, (Object) null);
                    return;
                }
                IInAppMessage iInAppMessageA = com.braze.support.h.a(jSONObject, f3Var.k);
                if (iInAppMessageA == null) {
                    BrazeLogger.brazelog$default(brazeLogger, f3Var, BrazeLogger.Priority.W, (Throwable) null, new g(u2Var), 2, (Object) null);
                    return;
                }
                iInAppMessageA.setLocalPrefetchedAssetPaths(f3Var.y());
                iInAppMessageA.setExpirationTimestamp(j2);
                i2Var.a(new d3(u2Var, f3Var, iInAppMessageA, f3Var.k.a()), d3.class);
            } catch (Exception e2) {
                e = e2;
                BrazeLogger.INSTANCE.brazelog(f3Var, BrazeLogger.Priority.W, e, h.b);
            }
        } catch (Exception e3) {
            e = e3;
            f3Var = this;
        }
    }
}
