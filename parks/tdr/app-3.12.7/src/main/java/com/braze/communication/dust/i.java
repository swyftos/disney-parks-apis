package com.braze.communication.dust;

import Ka.l;
import Xa.A0;
import Xa.C2055j;
import Xa.C2057k;
import Xa.InterfaceC2085y0;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.managers.d0;
import com.braze.managers.e0;
import com.braze.managers.f0;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;
import p337za.G;
import p337za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f23776d = BrazeLogger.getBrazeLogTag((Class<?>) i.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pa.e f23777e = new Pa.e(200, 299);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pa.e f23778f = new Pa.e(400, 499);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pa.e f23779g = new Pa.e(500, 599);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC2085y0 f23780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f23781b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f23782c = new AtomicLong(DateTimeUtils.nowInMilliseconds());

    public static final String a(i iVar) {
        return "Got call to endStream(). Stream job: " + iVar.f23780a;
    }

    public static final String c(i iVar) {
        return "Not restarting stream since " + iVar.f23780a + " is still active.";
    }

    public static final String d(String str) {
        return "Got call to startStream() for url " + str;
    }

    public final void b() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.u
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.communication.dust.i.a(this.f1466a);
            }
        }, 7, (Object) null);
        InterfaceC2085y0 interfaceC2085y0 = this.f23780a;
        if (interfaceC2085y0 != null) {
            InterfaceC2085y0.a.a(interfaceC2085y0, null, 1, null);
        }
        this.f23780a = null;
    }

    public static final String c(String str) {
        return "Failed to parse data line:\n" + str;
    }

    public static final String d(i iVar) {
        return "Started stream job " + iVar.f23780a;
    }

    public final void a(final String url, d0 ingestor, e0 onConnectionSuccess, f0 onConnectionFailed, boolean z10) throws InterruptedException {
        InterfaceC2085y0 interfaceC2085y0;
        C4448t.f(url, "url");
        C4448t.f(ingestor, "ingestor");
        C4448t.f(onConnectionSuccess, "onConnectionSuccess");
        C4448t.f(onConnectionFailed, "onConnectionFailed");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.v
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.communication.dust.i.d(url);
            }
        }, 7, (Object) null);
        if (z10 && (interfaceC2085y0 = this.f23780a) != null && interfaceC2085y0.a()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.w
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.communication.dust.i.c(this.f1468a);
                }
            }, 7, (Object) null);
            return;
        }
        C2055j.b(null, new f(this, null), 1, null);
        this.f23780a = C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new h(this, onConnectionFailed, onConnectionSuccess, ingestor, url, null), 3, null);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.x
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.communication.dust.i.d(this.f1469a);
            }
        }, 7, (Object) null);
    }

    public static final String b(N n10) {
        return "Recorded data type: " + n10.f47257a;
    }

    public static final String b(String str) {
        return "Got un-actionable stream line:\n" + str;
    }

    public static final String b(i iVar) {
        return "Got call to endStreamAndJoin(). Stream job: " + iVar.f23780a;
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
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0097 -> B:21:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(Xa.L r21, Za.u r22, com.braze.managers.d0 r23, p144kotlin.coroutines.jvm.internal.d r24) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.communication.dust.i.a(Xa.L, Za.u, com.braze.managers.d0, kotlin.coroutines.jvm.internal.d):java.lang.Object");
    }

    public static final String a() {
        return "Waiting to consume new line";
    }

    public static final String a(String str) {
        return "Received new line: '" + str + "'";
    }

    public static final String a(N n10) {
        return "Recorded event type: " + n10.f47257a;
    }

    public static final String a(N n10, N n11) {
        return "Handling full event on blank line. lastEventType: '" + n10.f47257a + "' \ndata: '" + n11.f47257a + "'";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (Xa.W.a(50, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(p144kotlin.coroutines.jvm.internal.d dVar) {
        c cVar;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f23756d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f23756d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, dVar);
            }
        } else {
            cVar = new c(this, dVar);
        }
        Object obj = cVar.f23754b;
        Object objF = Da.b.f();
        int i11 = cVar.f23756d;
        if (i11 == 0) {
            s.b(obj);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f23776d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.y
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.communication.dust.i.b(this.f1470a);
                }
            }, 14, (Object) null);
            InterfaceC2085y0 interfaceC2085y0 = this.f23780a;
            if (interfaceC2085y0 != null) {
                cVar.f23753a = this;
                cVar.f23756d = 1;
                if (A0.e(interfaceC2085y0, cVar) != objF) {
                    cVar.f23753a = this;
                    cVar.f23756d = 2;
                }
                return objF;
            }
            this.f23780a = null;
            return G.f62060a;
        }
        if (i11 == 1) {
            this = cVar.f23753a;
            s.b(obj);
            cVar.f23753a = this;
            cVar.f23756d = 2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = cVar.f23753a;
            s.b(obj);
        }
        this.f23780a = null;
        return G.f62060a;
    }

    public static void a(final String eventType, final String data, l ingestor) {
        C4448t.f(eventType, "eventType");
        C4448t.f(data, "data");
        C4448t.f(ingestor, "ingestor");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        String str = f23776d;
        BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.k
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.communication.dust.i.a(eventType, data);
            }
        }, 14, (Object) null);
        if (C4448t.a(eventType, "msg")) {
            try {
                final JSONObject jSONObject = new JSONObject(data);
                BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.r
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.communication.dust.i.a(jSONObject);
                    }
                }, 14, (Object) null);
                ingestor.invoke(com.braze.models.dust.e.f24252a.a(jSONObject));
                return;
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f23776d, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: D2.s
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.communication.dust.i.c(data);
                    }
                }, 8, (Object) null);
                return;
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.t
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.communication.dust.i.b(eventType, data);
            }
        }, 14, (Object) null);
    }

    public static final String a(String str, String str2) {
        return "Got event '" + str + "' and data: '" + str2 + "'";
    }

    public static final String a(JSONObject jSONObject) {
        return "Parsed dust message json to:\n" + JsonUtils.getPrettyPrintedString(jSONObject);
    }

    public final void a(final boolean z10) {
        this.f23781b.set(z10);
        this.f23782c.set(z10 ? DateTimeUtils.nowInMilliseconds() : 0L);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f23776d, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: D2.z
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.communication.dust.i.a(z10, this);
            }
        }, 12, (Object) null);
    }

    public static final String a(boolean z10, i iVar) {
        return "Set stream listening state to " + z10 + " and stream listen started at " + iVar.f23782c;
    }
}
