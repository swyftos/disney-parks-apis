package com.braze.communication.dust;

import Ka.l;
import Xa.L;
import Xa.w0;
import Xa.y0;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.managers.d0;
import com.braze.managers.e0;
import com.braze.managers.f0;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import com.disney.id.android.Guest;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.t;
import org.json.JSONObject;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f14298d = BrazeLogger.getBrazeLogTag((Class<?>) i.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pa.e f14299e = new Pa.e(200, 299);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pa.e f14300f = new Pa.e(400, 499);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pa.e f14301g = new Pa.e(500, 599);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w0 f14302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f14303b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f14304c = new AtomicLong(DateTimeUtils.nowInMilliseconds());

    public static final String a(i iVar) {
        return "Got call to endStream(). Stream job: " + iVar.f14302a;
    }

    public static final String c(i iVar) {
        return "Not restarting stream since " + iVar.f14302a + " is still active.";
    }

    public static final String d(String str) {
        return "Got call to startStream() for url " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.u
            public final Object invoke() {
                return com.braze.communication.dust.i.a(this.f830a);
            }
        }, 7, (Object) null);
        w0 w0Var = this.f14302a;
        if (w0Var != null) {
            w0.a.a(w0Var, (CancellationException) null, 1, (Object) null);
        }
        this.f14302a = null;
    }

    public static final String c(String str) {
        return "Failed to parse data line:\n" + str;
    }

    public static final String d(i iVar) {
        return "Started stream job " + iVar.f14302a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, d0 d0Var, e0 e0Var, f0 f0Var, boolean z4) throws NoWhenBranchMatchedException {
        w0 w0Var;
        t.f(str, "url");
        t.f(d0Var, "ingestor");
        t.f(e0Var, "onConnectionSuccess");
        t.f(f0Var, "onConnectionFailed");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.v
            public final Object invoke() {
                return com.braze.communication.dust.i.d(str);
            }
        }, 7, (Object) null);
        if (z4 && (w0Var = this.f14302a) != null && w0Var.a()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.w
                public final Object invoke() {
                    return com.braze.communication.dust.i.c(this.f832a);
                }
            }, 7, (Object) null);
            return;
        }
        Xa.g.f((Ca.i) null, new f(this, null), 1, (Object) null);
        this.f14302a = Xa.g.d(BrazeCoroutineScope.INSTANCE, (Ca.i) null, (L) null, new h(this, f0Var, e0Var, d0Var, str, null), 3, (Object) null);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.x
            public final Object invoke() {
                return com.braze.communication.dust.i.d(this.f833a);
            }
        }, 7, (Object) null);
    }

    public static final String b(N n5) {
        return "Recorded data type: " + n5.a;
    }

    public static final String b(String str) {
        return "Got un-actionable stream line:\n" + str;
    }

    public static final String b(i iVar) {
        return "Got call to endStreamAndJoin(). Stream job: " + iVar.f14302a;
    }

    public static final String b(String str, String str2) {
        return "Not handling event: '" + str + "' and data: '" + str2 + "'";
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:27:0x0109  */
    /* JADX WARN: Code duplicated, block: B:29:0x010f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0133  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0097 -> B:21:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(Xa.J r21, Za.u r22, com.braze.managers.d0 r23, kotlin.coroutines.jvm.internal.d r24) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.communication.dust.i.a(Xa.J, Za.u, com.braze.managers.d0, kotlin.coroutines.jvm.internal.d):java.lang.Object");
    }

    public static final String a() {
        return "Waiting to consume new line";
    }

    public static final String a(String str) {
        return "Received new line: '" + str + "'";
    }

    public static final String a(N n5) {
        return "Recorded event type: " + n5.a;
    }

    public static final String a(N n5, N n6) {
        return "Handling full event on blank line. lastEventType: '" + n5.a + "' \ndata: '" + n6.a + "'";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (Xa.U.a(50, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(kotlin.coroutines.jvm.internal.d dVar) throws NoWhenBranchMatchedException {
        c cVar;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i5 = cVar.f14278d;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                cVar.f14278d = i5 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, dVar);
            }
        } else {
            cVar = new c(this, dVar);
        }
        Object obj = cVar.f14276b;
        Object objF = Da.b.f();
        int i6 = cVar.f14278d;
        if (i6 == 0) {
            s.b(obj);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.y
                public final Object invoke() {
                    return com.braze.communication.dust.i.b(this.f834a);
                }
            }, 14, (Object) null);
            w0 w0Var = this.f14302a;
            if (w0Var != null) {
                cVar.f14275a = this;
                cVar.f14278d = 1;
                if (y0.e(w0Var, cVar) != objF) {
                    cVar.f14275a = this;
                    cVar.f14278d = 2;
                }
                return objF;
            }
            this.f14302a = null;
            return G.a;
        }
        if (i6 == 1) {
            this = cVar.f14275a;
            s.b(obj);
            cVar.f14275a = this;
            cVar.f14278d = 2;
        } else {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = cVar.f14275a;
            s.b(obj);
        }
        this.f14302a = null;
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static void a(final String str, final String str2, l lVar) throws NoWhenBranchMatchedException {
        t.f(str, "eventType");
        t.f(str2, Guest.DATA);
        t.f(lVar, "ingestor");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        String str3 = f14298d;
        BrazeLogger.brazelog$default(brazeLogger, str3, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.k
            public final Object invoke() {
                return com.braze.communication.dust.i.a(str, str2);
            }
        }, 14, (Object) null);
        if (t.a(str, "msg")) {
            try {
                final JSONObject jSONObject = new JSONObject(str2);
                BrazeLogger.brazelog$default(brazeLogger, str3, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.r
                    public final Object invoke() {
                        return com.braze.communication.dust.i.a(jSONObject);
                    }
                }, 14, (Object) null);
                lVar.invoke(com.braze.models.dust.e.f14774a.a(jSONObject));
                return;
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f14298d, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: E2.s
                    public final Object invoke() {
                        return com.braze.communication.dust.i.c(str2);
                    }
                }, 8, (Object) null);
                return;
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, str3, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.t
            public final Object invoke() {
                return com.braze.communication.dust.i.b(str, str2);
            }
        }, 14, (Object) null);
    }

    public static final String a(String str, String str2) {
        return "Got event '" + str + "' and data: '" + str2 + "'";
    }

    public static final String a(JSONObject jSONObject) {
        return "Parsed dust message json to:\n" + JsonUtils.getPrettyPrintedString(jSONObject);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final boolean z4) throws NoWhenBranchMatchedException {
        this.f14303b.set(z4);
        this.f14304c.set(z4 ? DateTimeUtils.nowInMilliseconds() : 0L);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f14298d, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: E2.z
            public final Object invoke() {
                return com.braze.communication.dust.i.a(z4, this);
            }
        }, 12, (Object) null);
    }

    public static final String a(boolean z4, i iVar) {
        return "Set stream listening state to " + z4 + " and stream listen started at " + iVar.f14304c;
    }
}
