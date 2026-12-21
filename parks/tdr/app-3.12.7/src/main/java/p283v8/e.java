package p283v8;

import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;

/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aJ\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0080@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "Lv8/b;", "actions", "Lkotlin/Function2;", "Lv8/a;", "LCa/e;", "Lza/G;", "", "emitAction", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "(Ljava/util/List;LKa/p;LCa/e;)Ljava/lang/Object;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.CoroutineDispatcherKt", f = "CoroutineDispatcher.kt", l = {103, 103}, m = "executeCoroutineActions")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f57398j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f57399k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f57400l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f57401m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f57402n;

        a(Ca.e<? super a> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f57401m = obj;
            this.f57402n |= Integer.MIN_VALUE;
            return e.a(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005a A[Catch: Exception -> 0x0085, CancellationException -> 0x0087, TryCatch #2 {CancellationException -> 0x0087, Exception -> 0x0085, blocks: (B:13:0x0031, B:22:0x0054, B:24:0x005a, B:28:0x0072, B:18:0x0049, B:21:0x0050), top: B:37:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0081 -> B:22:0x0054). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(java.util.List<p283v8.ActionCreate> r6, Ka.p<? super p283v8.a, ? super Ca.e<? super p337za.G>, ? extends java.lang.Object> r7, Ca.e<? super java.lang.Exception> r8) {
        /*
            boolean r0 = r8 instanceof v8.e.a
            if (r0 == 0) goto L13
            r0 = r8
            v8.e$a r0 = (v8.e.a) r0
            int r1 = r0.f57402n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57402n = r1
            goto L18
        L13:
            v8.e$a r0 = new v8.e$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f57401m
            java.lang.Object r1 = Da.b.f()
            int r2 = r0.f57402n
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L35
            java.lang.Object r6 = r0.f57399k
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.f57398j
            Ka.p r7 = (Ka.p) r7
            p337za.s.b(r8)     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            goto L54
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            java.lang.Object r6 = r0.f57400l
            Ka.p r6 = (Ka.p) r6
            java.lang.Object r7 = r0.f57399k
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r2 = r0.f57398j
            Ka.p r2 = (Ka.p) r2
            p337za.s.b(r8)     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            goto L72
        L4d:
            p337za.s.b(r8)
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
        L54:
            boolean r8 = r6.hasNext()     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            if (r8 == 0) goto L84
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            v8.b r8 = (p283v8.ActionCreate) r8     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            r0.f57398j = r7     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            r0.f57399k = r6     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            r0.f57400l = r7     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            r0.f57402n = r5     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            java.lang.Object r8 = r8.a(r0)     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            if (r8 != r1) goto L6f
            goto L80
        L6f:
            r2 = r7
            r7 = r6
            r6 = r2
        L72:
            r0.f57398j = r2     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            r0.f57399k = r7     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            r0.f57400l = r3     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            r0.f57402n = r4     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            java.lang.Object r6 = r6.invoke(r8, r0)     // Catch: java.lang.Exception -> L85 java.util.concurrent.CancellationException -> L87
            if (r6 != r1) goto L81
        L80:
            return r1
        L81:
            r6 = r7
            r7 = r2
            goto L54
        L84:
            return r3
        L85:
            r6 = move-exception
            return r6
        L87:
            r6 = move-exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p283v8.e.a(java.util.List, Ka.p, Ca.e):java.lang.Object");
    }
}
