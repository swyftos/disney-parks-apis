package bo.app;

import com.braze.Braze;
import com.braze.enums.BrazeSdkMetadata;
import com.braze.enums.SdkFlavor;
import com.braze.events.BrazeSdkAuthenticationErrorEvent;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.twilio.voice.EventKeys;
import com.twilio.voice.PublisherMetadata;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends u4 implements a2 {
    public static final a s = new a(null);
    private String b;
    private final l5 c;
    private Long d;
    private String e;
    private String f;
    private String g;
    private i0 h;
    private String i;
    private String j;
    private SdkFlavor k;
    private z3 l;
    private y3 m;
    private bo.app.k n;
    private String o;
    private EnumSet p;
    private final w1 q;
    private final boolean r;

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
            return "Trigger dispatch completed. Alerting subscribers.";
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(0);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Error occurred while executing Braze request: " + this.b;
        }
    }

    static final class d extends Lambda implements Function0 {
        public static final d b = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "******************************************************************";
        }
    }

    static final class e extends Lambda implements Function0 {
        public static final e b = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "**                        !! WARNING !!                         **";
        }
    }

    static final class f extends Lambda implements Function0 {
        public static final f b = new f();

        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "**  The current API key/endpoint combination is invalid. This   **";
        }
    }

    static final class g extends Lambda implements Function0 {
        public static final g b = new g();

        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "** is potentially an integration error. Please ensure that your **";
        }
    }

    static final class h extends Lambda implements Function0 {
        public static final h b = new h();

        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "**     API key AND custom endpoint information are correct.     **";
        }
    }

    static final class i extends Lambda implements Function0 {
        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ">> API key    : " + r.this.n();
        }
    }

    static final class j extends Lambda implements Function0 {
        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ">> Request Uri: " + r.this.i();
        }
    }

    static final class k extends Lambda implements Function0 {
        public static final k b = new k();

        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "******************************************************************";
        }
    }

    static final class l extends Lambda implements Function0 {
        public static final l b = new l();

        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Experienced JSONException while retrieving parameters. Returning null.";
        }
    }

    public /* synthetic */ r(b5 b5Var, String str, l5 l5Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(b5Var, (i2 & 2) != 0 ? null : str, l5Var);
    }

    @Override // bo.app.n2
    public boolean a(p2 responseError) {
        Intrinsics.checkNotNullParameter(responseError, "responseError");
        return false;
    }

    @Override // bo.app.a2
    public void b(String str) {
        this.g = str;
    }

    @Override // bo.app.a2
    public void c(String str) {
        this.e = str;
    }

    @Override // bo.app.a2
    public void d(String str) {
        this.i = str;
    }

    @Override // bo.app.a2
    public void e(String str) {
        this.o = str;
    }

    @Override // bo.app.a2
    public void f(String str) {
        this.j = str;
    }

    @Override // bo.app.a2
    public void g(String str) {
        this.f = str;
    }

    public boolean h() {
        return this.r;
    }

    @Override // bo.app.n2
    public b5 i() {
        return new b5(Braze.INSTANCE.getApiEndpoint(this.a.a()));
    }

    @Override // bo.app.a2
    public EnumSet j() {
        return this.p;
    }

    @Override // bo.app.a2
    public Long k() {
        return this.d;
    }

    @Override // bo.app.a2
    public String l() {
        return this.o;
    }

    @Override // bo.app.n2
    public w1 m() {
        return this.q;
    }

    public String n() {
        return this.f;
    }

    public String o() {
        return this.e;
    }

    public String p() {
        return this.j;
    }

    public String q() {
        return this.i;
    }

    public SdkFlavor r() {
        return this.k;
    }

    public String s() {
        return this.g;
    }

    public String toString() {
        return JsonUtils.getPrettyPrintedString(e()) + "\nto target: " + i();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected r(b5 requestTarget, String str, l5 serverConfigStorageProvider) {
        super(requestTarget);
        Intrinsics.checkNotNullParameter(requestTarget, "requestTarget");
        Intrinsics.checkNotNullParameter(serverConfigStorageProvider, "serverConfigStorageProvider");
        this.b = str;
        this.c = serverConfigStorageProvider;
        int i2 = 0;
        this.q = new i1(serverConfigStorageProvider.j(), i2, serverConfigStorageProvider.k(), serverConfigStorageProvider.l(), 2, null);
    }

    @Override // bo.app.a2
    public String a() {
        return this.b;
    }

    @Override // bo.app.a2
    public i0 b() {
        return this.h;
    }

    public boolean c() {
        ArrayList<h2> arrayList = new ArrayList();
        arrayList.add(b());
        arrayList.add(d());
        arrayList.add(g());
        for (h2 h2Var : arrayList) {
            if (h2Var != null && !h2Var.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // bo.app.a2
    public z3 d() {
        return this.l;
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (o() != null) {
                jSONObject.put("device_id", o());
            }
            if (k() != null) {
                jSONObject.put("time", k());
            }
            if (n() != null) {
                jSONObject.put("api_key", n());
            }
            if (s() != null) {
                jSONObject.put(EventKeys.SDK_VERSION_KEY, s());
            }
            if (q() != null) {
                jSONObject.put(PublisherMetadata.APP_VERSION, q());
            }
            String strP = p();
            if (strP != null && !StringsKt.isBlank(strP)) {
                jSONObject.put("app_version_code", p());
            }
            i0 i0VarB = b();
            if (i0VarB != null && !i0VarB.isEmpty()) {
                jSONObject.put("device", i0VarB.getJsonKey());
            }
            z3 z3VarD = d();
            if (z3VarD != null && !z3VarD.isEmpty()) {
                jSONObject.put("attributes", z3VarD.getJsonKey());
            }
            bo.app.k kVarG = g();
            if (kVarG != null && !kVarG.isEmpty()) {
                jSONObject.put("events", JsonUtils.constructJsonArray(kVarG.b()));
            }
            SdkFlavor sdkFlavorR = r();
            if (sdkFlavorR != null) {
                jSONObject.put("sdk_flavor", sdkFlavorR.getJsonKey());
            }
            EnumSet enumSetJ = j();
            if (enumSetJ != null) {
                jSONObject.put("sdk_metadata", BrazeSdkMetadata.INSTANCE.a(enumSetJ));
            }
            return jSONObject;
        } catch (JSONException e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.W, e2, l.b);
            return null;
        }
    }

    public y3 f() {
        return this.m;
    }

    @Override // bo.app.a2
    public bo.app.k g() {
        return this.n;
    }

    @Override // bo.app.a2
    public void a(String str) {
        this.b = str;
    }

    @Override // bo.app.n2
    public void b(i2 internalPublisher) {
        r rVar;
        Intrinsics.checkNotNullParameter(internalPublisher, "internalPublisher");
        y3 y3VarF = f();
        if (y3VarF == null || !y3VarF.x()) {
            rVar = this;
        } else {
            rVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, rVar, (BrazeLogger.Priority) null, (Throwable) null, b.b, 3, (Object) null);
            internalPublisher.a(new h6(rVar), h6.class);
        }
        internalPublisher.a(new v4(rVar), v4.class);
    }

    @Override // bo.app.a2
    public void a(Long l2) {
        this.d = l2;
    }

    @Override // bo.app.a2
    public void a(i0 i0Var) {
        this.h = i0Var;
    }

    @Override // bo.app.a2
    public void a(SdkFlavor sdkFlavor) {
        this.k = sdkFlavor;
    }

    @Override // bo.app.a2
    public void a(z3 z3Var) {
        this.l = z3Var;
    }

    @Override // bo.app.a2
    public void a(bo.app.k kVar) {
        this.n = kVar;
    }

    @Override // bo.app.a2
    public void a(EnumSet enumSet) {
        this.p = enumSet;
    }

    @Override // bo.app.n2
    public void a(i2 internalPublisher, i2 externalPublisher, p2 responseError) {
        Intrinsics.checkNotNullParameter(internalPublisher, "internalPublisher");
        Intrinsics.checkNotNullParameter(externalPublisher, "externalPublisher");
        Intrinsics.checkNotNullParameter(responseError, "responseError");
        String strA = responseError.a();
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.W;
        BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, new c(strA), 2, (Object) null);
        if (responseError instanceof h3) {
            internalPublisher.a(responseError, h3.class);
            BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, d.b, 2, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, e.b, 2, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, f.b, 2, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, g.b, 2, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, h.b, 2, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, new i(), 2, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, new j(), 2, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, this, priority, (Throwable) null, k.b, 2, (Object) null);
        }
        if (responseError instanceof e5) {
            externalPublisher.a(new BrazeSdkAuthenticationErrorEvent((e5) responseError), BrazeSdkAuthenticationErrorEvent.class);
        }
    }

    @Override // bo.app.n2
    public void a(i2 internalPublisher) {
        Intrinsics.checkNotNullParameter(internalPublisher, "internalPublisher");
        y3 y3VarF = f();
        if (y3VarF != null && y3VarF.x()) {
            internalPublisher.a(new i6(this), i6.class);
        }
        internalPublisher.a(new w4(this), w4.class);
    }

    public void a(Map existingHeaders) {
        Intrinsics.checkNotNullParameter(existingHeaders, "existingHeaders");
        existingHeaders.put("X-Braze-Api-Key", n());
        String strL = l();
        if (strL == null || strL.length() == 0) {
            return;
        }
        existingHeaders.put("X-Braze-Auth-Signature", l());
    }
}
