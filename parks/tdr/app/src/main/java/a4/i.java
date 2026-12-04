package a4;

import V3.C0717d;
import b4.n;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import qb.B;
import qb.D;
import qb.w;

/* JADX INFO: compiled from: HTTPInterceptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u00108\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"La4/i;", "Lqb/w;", "<init>", "()V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "LY3/a;", "LY3/a;", "b", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "Lb4/n;", "Lb4/n;", "c", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class i implements w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5653d = i.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public n tracker;

    public i() {
        C0717d.a().d(this);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    public D a(w.a chain) {
        String reportBase64;
        String strM;
        B.a aVarH;
        t.f(chain, "chain");
        B bRequest = chain.request();
        t.e(bRequest, "chain.request()");
        String strA = bRequest.e().a("replaceWithConversationId");
        String str = null;
        if (strA != null) {
            String strA2 = bRequest.e().a("deleteMe");
            if (strA2 != null) {
                n nVarC = c();
                t.e(strA2, "actionName");
                b4.k kVarH = nVarC.h(new TrackerEventKey(strA, strA2));
                String strC = kVarH != null ? kVarH.c() : null;
                strM = kVarH != null ? kVarH.m() : null;
                reportBase64 = kVarH != null ? kVarH.getReportBase64() : null;
                str = strC;
            } else {
                reportBase64 = null;
            }
            if (strA == null) {
                Y3.a aVarB = b();
                String str2 = f5653d;
                t.e(str2, "TAG");
                Y3.a.C0062a.e(aVarB, str2, "A service call was made without adding the CONVERSATION-ID", null, 4, null);
            }
            aVarH = bRequest.h();
            aVarH.h("replaceWithConversationId");
            aVarH.h("deleteMe");
            if (str != null) {
                aVarH.a("CONVERSATION-ID", str);
            }
            if (strM != null) {
                aVarH.a("CORRELATION-ID", strM);
            }
            if (reportBase64 != null) {
                aVarH.a("OneID-Reporting", reportBase64);
            }
            B b5 = aVarH.b();
            t.e(b5, "with(request.newBuilder(…        build()\n        }");
            D dB = chain.b(b5);
            t.e(dB, "chain.proceed(request)");
            return dB;
        }
        strA = null;
        reportBase64 = null;
        strM = reportBase64;
        if (strA == null) {
            Y3.a aVarB2 = b();
            String str3 = f5653d;
            t.e(str3, "TAG");
            Y3.a.C0062a.e(aVarB2, str3, "A service call was made without adding the CONVERSATION-ID", null, 4, null);
        }
        aVarH = bRequest.h();
        aVarH.h("replaceWithConversationId");
        aVarH.h("deleteMe");
        if (str != null) {
            aVarH.a("CONVERSATION-ID", str);
        }
        if (strM != null) {
            aVarH.a("CORRELATION-ID", strM);
        }
        if (reportBase64 != null) {
            aVarH.a("OneID-Reporting", reportBase64);
        }
        B b6 = aVarH.b();
        t.e(b6, "with(request.newBuilder(…        build()\n        }");
        D dB2 = chain.b(b6);
        t.e(dB2, "chain.proceed(request)");
        return dB2;
    }

    public final Y3.a b() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        t.w("logger");
        return null;
    }

    public final n c() {
        n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        t.w("tracker");
        return null;
    }
}
