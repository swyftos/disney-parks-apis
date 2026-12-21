package Z3;

import U3.C1869d;
import com.disney.id.android.tracker.TrackerEventKey;
import java.io.IOException;
import p005a4.n;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p221qb.B;
import p221qb.D;
import p221qb.w;

/* JADX INFO: compiled from: HTTPInterceptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u00108\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LZ3/i;", "Lqb/w;", "<init>", "()V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "LX3/a;", "LX3/a;", "b", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "La4/n;", "La4/n;", "c", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class i implements w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f14114d = i.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public n tracker;

    public i() {
        C1869d.a().C(this);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    @Override // p221qb.w
    public D a(w.a chain) throws IOException {
        String reportBase64;
        String strM;
        B.a aVarH;
        C4448t.f(chain, "chain");
        B bRequest = chain.request();
        C4448t.e(bRequest, "chain.request()");
        String strA = bRequest.getHeaders().a("replaceWithConversationId");
        String str = null;
        if (strA != null) {
            String actionName = bRequest.getHeaders().a("deleteMe");
            if (actionName != null) {
                n nVarC = c();
                C4448t.e(actionName, "actionName");
                p005a4.k kVarH = nVarC.h(new TrackerEventKey(strA, actionName));
                String strC = kVarH != null ? kVarH.c() : null;
                strM = kVarH != null ? kVarH.m() : null;
                reportBase64 = kVarH != null ? kVarH.getReportBase64() : null;
                str = strC;
            } else {
                reportBase64 = null;
            }
            if (strA == null) {
                X3.a aVarB = b();
                String TAG = f14114d;
                C4448t.e(TAG, "TAG");
                X3.a.C0149a.e(aVarB, TAG, "A service call was made without adding the CONVERSATION-ID", null, 4, null);
            }
            aVarH = bRequest.h();
            aVarH.f("replaceWithConversationId");
            aVarH.f("deleteMe");
            if (str != null) {
                aVarH.a("CONVERSATION-ID", str);
            }
            if (strM != null) {
                aVarH.a("CORRELATION-ID", strM);
            }
            if (reportBase64 != null) {
                aVarH.a("OneID-Reporting", reportBase64);
            }
            B b10 = aVarH.b();
            C4448t.e(b10, "with(request.newBuilder(…        build()\n        }");
            D dB = chain.b(b10);
            C4448t.e(dB, "chain.proceed(request)");
            return dB;
        }
        strA = null;
        reportBase64 = null;
        strM = reportBase64;
        if (strA == null) {
            X3.a aVarB2 = b();
            String TAG2 = f14114d;
            C4448t.e(TAG2, "TAG");
            X3.a.C0149a.e(aVarB2, TAG2, "A service call was made without adding the CONVERSATION-ID", null, 4, null);
        }
        aVarH = bRequest.h();
        aVarH.f("replaceWithConversationId");
        aVarH.f("deleteMe");
        if (str != null) {
            aVarH.a("CONVERSATION-ID", str);
        }
        if (strM != null) {
            aVarH.a("CORRELATION-ID", strM);
        }
        if (reportBase64 != null) {
            aVarH.a("OneID-Reporting", reportBase64);
        }
        B b11 = aVarH.b();
        C4448t.e(b11, "with(request.newBuilder(…        build()\n        }");
        D dB2 = chain.b(b11);
        C4448t.e(dB2, "chain.proceed(request)");
        return dB2;
    }

    public final X3.a b() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final n c() {
        n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }
}
