package com.braze.communication.dust;

import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.managers.a0;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.r0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class i {
    public static final String b = BrazeLogger.getBrazeLogTag((Class<?>) i.class);
    public f2 a;

    public static final String a(i iVar) {
        return "Got call to endStream(). Stream job: " + iVar.a;
    }

    public static final String c(i iVar) {
        return "Not restarting stream since " + iVar.a + " is still active.";
    }

    public static final String d(String str) {
        return "Got call to startStream() for url " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: df.s
            public final Object invoke() {
                return com.braze.communication.dust.i.a(this.a);
            }
        }, 7, (Object) null);
        f2 f2Var = this.a;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.a = null;
    }

    public static final String c(String str) {
        return "Failed to parse data line:\n" + str;
    }

    public static final String d(i iVar) {
        return "Started stream job " + iVar.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, a0 a0Var, boolean z) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(a0Var, "ingestor");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: df.t
            public final Object invoke() {
                return com.braze.communication.dust.i.d(str);
            }
        }, 7, (Object) null);
        if (z && this.a != null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: df.u
                public final Object invoke() {
                    return com.braze.communication.dust.i.c(this.a);
                }
            }, 7, (Object) null);
            return;
        }
        kotlinx.coroutines.i.f((CoroutineContext) null, new f(this, null), 1, (Object) null);
        this.a = kotlinx.coroutines.i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (r0) null, new h(this, a0Var, str, null), 3, (Object) null);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: df.v
            public final Object invoke() {
                return com.braze.communication.dust.i.d(this.a);
            }
        }, 7, (Object) null);
    }

    public static final String b(Ref.ObjectRef objectRef) {
        return "Recorded data type: " + objectRef.element;
    }

    public static final String b(String str) {
        return "Got un-actionable stream line:\n" + str;
    }

    public static final String b(i iVar) {
        return "Got call to endStreamAndJoin(). Stream job: " + iVar.a;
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
    public final java.lang.Object a(kotlinx.coroutines.p0 r21, oo0.x r22, com.braze.managers.a0 r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.communication.dust.i.a(kotlinx.coroutines.p0, oo0.x, com.braze.managers.a0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final String a() {
        return "Waiting to consume new line";
    }

    public static final String a(String str) {
        return "Received new line: '" + str + "'";
    }

    public static final String a(Ref.ObjectRef objectRef) {
        return "Recorded event type: " + objectRef.element;
    }

    public static final String a(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
        return "Handling full event on blank line. lastEventType: '" + objectRef.element + "' \ndata: '" + objectRef2.element + "'";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (kotlinx.coroutines.z0.b(50, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r14) throws kotlin.NoWhenBranchMatchedException {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.braze.communication.dust.c
            if (r0 == 0) goto L13
            r0 = r14
            com.braze.communication.dust.c r0 = (com.braze.communication.dust.c) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            com.braze.communication.dust.c r0 = new com.braze.communication.dust.c
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            com.braze.communication.dust.i r13 = r0.a
            kotlin.ResultKt.throwOnFailure(r14)
            goto L6d
        L2e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L36:
            com.braze.communication.dust.i r13 = r0.a
            kotlin.ResultKt.throwOnFailure(r14)
            goto L60
        L3c:
            kotlin.ResultKt.throwOnFailure(r14)
            com.braze.support.BrazeLogger r5 = com.braze.support.BrazeLogger.INSTANCE
            java.lang.String r6 = com.braze.communication.dust.i.b
            df.w r10 = new df.w
            r10.<init>()
            r11 = 14
            r12 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            com.braze.support.BrazeLogger.brazelog$default(r5, r6, r7, r8, r9, r10, r11, r12)
            kotlinx.coroutines.f2 r14 = r13.a
            if (r14 == 0) goto L6d
            r0.a = r13
            r0.d = r4
            java.lang.Object r14 = kotlinx.coroutines.i2.g(r14, r0)
            if (r14 != r1) goto L60
            goto L6c
        L60:
            r0.a = r13
            r0.d = r3
            r2 = 50
            java.lang.Object r14 = kotlinx.coroutines.z0.b(r2, r0)
            if (r14 != r1) goto L6d
        L6c:
            return r1
        L6d:
            r14 = 0
            r13.a = r14
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.communication.dust.i.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static void a(final String str, final String str2, Function1 function1) throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        String str3 = b;
        BrazeLogger.brazelog$default(brazeLogger, str3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: df.j
            public final Object invoke() {
                return com.braze.communication.dust.i.a(str, str2);
            }
        }, 14, (Object) null);
        if (Intrinsics.areEqual(str, "msg")) {
            try {
                final JSONObject jSONObject = new JSONObject(str2);
                BrazeLogger.brazelog$default(brazeLogger, str3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: df.p
                    public final Object invoke() {
                        return com.braze.communication.dust.i.a(jSONObject);
                    }
                }, 14, (Object) null);
                function1.invoke(com.braze.models.dust.c.a.a(jSONObject));
                return;
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, b, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: df.q
                    public final Object invoke() {
                        return com.braze.communication.dust.i.c(str2);
                    }
                }, 8, (Object) null);
                return;
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, str3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: df.r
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
}
