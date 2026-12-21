package bo.app;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class j3 implements j2 {
    private final j2 a;

    static final class a extends Lambda implements Function0 {
        final /* synthetic */ Lazy b;
        final /* synthetic */ b5 c;
        final /* synthetic */ j3 d;
        final /* synthetic */ Map e;
        final /* synthetic */ JSONObject f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Lazy lazy, b5 b5Var, j3 j3Var, Map map, JSONObject jSONObject) {
            super(0);
            this.b = lazy;
            this.c = b5Var;
            this.d = j3Var;
            this.e = map;
            this.f = jSONObject;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("\n                |Making request with id => \"");
            sb.append((String) this.b.getValue());
            sb.append("\"\n                |to url: ");
            sb.append(this.c);
            sb.append("\n                \n                |with headers:\n                ");
            sb.append(this.d.a(this.e));
            sb.append("\n                |\n                |");
            if (this.f == null) {
                str = "";
            } else {
                str = "and JSON :\n" + JsonUtils.getPrettyPrintedString(this.f);
            }
            sb.append(str);
            sb.append("\n                ");
            return StringsKt.trimMargin$default(sb.toString(), (String) null, 1, (Object) null);
        }
    }

    static final class b extends Lambda implements Function0 {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Exception while logging request: ";
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ Lazy b;
        final /* synthetic */ b5 c;
        final /* synthetic */ long d;
        final /* synthetic */ j3 e;
        final /* synthetic */ Map f;
        final /* synthetic */ JSONObject g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Lazy lazy, b5 b5Var, long j, j3 j3Var, Map map, JSONObject jSONObject) {
            super(0);
            this.b = lazy;
            this.c = b5Var;
            this.d = j;
            this.e = j3Var;
            this.f = map;
            this.g = jSONObject;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return StringsKt.trimMargin$default("\n                |Made request with id => \"" + ((String) this.b.getValue()) + "\"\n                |to url: " + this.c + "\n                |took: " + this.d + "ms\n                \n                |with response headers:\n                " + this.e.a(this.f) + "\n                |\n                |and response JSON:\n                |" + JsonUtils.getPrettyPrintedString(this.g) + "\n                ", (String) null, 1, (Object) null);
        }
    }

    static final class d extends Lambda implements Function0 {
        public static final d b = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Exception while logging result: ";
        }
    }

    static final class e extends Lambda implements Function0 {
        final /* synthetic */ b5 b;
        final /* synthetic */ Map c;
        final /* synthetic */ JSONObject d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b5 b5Var, Map map, JSONObject jSONObject) {
            super(0);
            this.b = b5Var;
            this.c = map;
            this.d = jSONObject;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return com.braze.support.g.a(new Object[]{this.b, this.c, this.d});
        }
    }

    public j3(j2 j2Var) {
        Intrinsics.checkNotNullParameter(j2Var, "httpConnector");
        this.a = j2Var;
    }

    @Override // bo.app.j2
    public Pair a(b5 b5Var, Map map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(b5Var, "requestTarget");
        Intrinsics.checkNotNullParameter(map, "requestHeaders");
        Intrinsics.checkNotNullParameter(jSONObject, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
        Lazy lazy = LazyKt.lazy(new e(b5Var, map, jSONObject));
        a(b5Var, map, lazy, jSONObject);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Pair pairA = this.a.a(b5Var, map, jSONObject);
        a(lazy, b5Var, (Map) pairA.getSecond(), (JSONObject) pairA.getFirst(), System.currentTimeMillis() - jCurrentTimeMillis);
        return pairA;
    }

    private final void a(b5 b5Var, Map map, Lazy lazy, JSONObject jSONObject) {
        j3 j3Var;
        try {
            try {
                j3Var = this;
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, j3Var, (BrazeLogger.Priority) null, (Throwable) null, new a(lazy, b5Var, this, map, jSONObject), 3, (Object) null);
                } catch (Exception e2) {
                    e = e2;
                    BrazeLogger.INSTANCE.brazelog(j3Var, BrazeLogger.Priority.E, e, b.b);
                }
            } catch (Exception e3) {
                e = e3;
                j3Var = this;
            }
        } catch (Exception e4) {
            e = e4;
            j3Var = this;
        }
    }

    private final void a(Lazy lazy, b5 b5Var, Map map, JSONObject jSONObject, long j) {
        j3 j3Var = this;
        try {
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, j3Var, (BrazeLogger.Priority) null, (Throwable) null, new c(lazy, b5Var, j, j3Var, map, jSONObject), 3, (Object) null);
            } catch (Exception e2) {
                e = e2;
                j3Var = j3Var;
                BrazeLogger.INSTANCE.brazelog(j3Var, BrazeLogger.Priority.E, e, d.b);
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add("|\"" + ((String) entry.getKey()) + "\" => \"" + ((String) entry.getValue()) + '\"');
        }
        return CollectionsKt.joinToString$default(arrayList, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
