package ep0;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import okhttp3.internal.url._UrlKt;
import okio.a0;
import okio.g0;
import okio.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0010\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0014\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\r\u001a)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aH\u0010\u001e\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010 \u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lokio/k;", "Lokio/g0;", "path", "Lokio/j;", "g", "(Lokio/k;Lokio/g0;)Lokio/j;", _UrlKt.FRAGMENT_ENCODE_SET, "e", "(Lokio/k;Lokio/g0;)Z", "dir", "mustCreate", _UrlKt.FRAGMENT_ENCODE_SET, "c", "(Lokio/k;Lokio/g0;Z)V", "source", "target", "b", "(Lokio/k;Lokio/g0;Lokio/g0;)V", "fileOrDirectory", "mustExist", "d", "followSymlinks", "Lkotlin/sequences/Sequence;", "f", "(Lokio/k;Lokio/g0;Z)Lkotlin/sequences/Sequence;", "Lkotlin/sequences/SequenceScope;", "fileSystem", "Lkotlin/collections/ArrayDeque;", "stack", "postorder", "a", "(Lkotlin/sequences/SequenceScope;Lokio/k;Lkotlin/collections/ArrayDeque;Lokio/g0;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Lokio/k;Lokio/g0;)Lokio/g0;", "okio"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "-FileSystem")
@SourceDebugExtension({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,155:1\n58#2,4:156\n58#2,22:160\n66#2,10:182\n62#2,3:192\n77#2,3:195\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n*L\n65#1:156,4\n66#1:160,22\n65#1:182,10\n65#1:192,3\n65#1:195,3\n*E\n"})
public final class d {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "okio.internal.-FileSystem", f = "FileSystem.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {116, 135, 145}, m = "collectRecursively", n = {"$this$collectRecursively", "fileSystem", "stack", "path", "followSymlinks", "postorder", "$this$collectRecursively", "fileSystem", "stack", "path", "children", "symlinkPath", "child", "followSymlinks", "postorder", "symlinkCount", "$this$collectRecursively", "fileSystem", "stack", "path", "children", "followSymlinks", "postorder"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1"}, v = 1)
    static final class a extends ContinuationImpl {
        int A;
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        boolean w;
        boolean x;
        int y;
        /* synthetic */ Object z;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.z = obj;
            this.A |= Integer.MIN_VALUE;
            return d.a(null, null, null, null, false, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/SequenceScope;", "Lokio/g0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlin/sequences/SequenceScope;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "okio.internal.-FileSystem$commonDeleteRecursively$sequence$1", f = "FileSystem.kt", i = {0}, l = {75}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"}, v = 1)
    static final class b extends RestrictedSuspendLambda implements Function2<SequenceScope<? super g0>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ okio.k q;
        final /* synthetic */ g0 r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(okio.k kVar, g0 g0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = kVar;
            this.r = g0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.q, this.r, continuation);
            bVar.p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            SequenceScope sequenceScope = (SequenceScope) this.p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                okio.k kVar = this.q;
                ArrayDeque arrayDeque = new ArrayDeque();
                g0 g0Var = this.r;
                this.p = SpillingKt.nullOutSpilledVariable(sequenceScope);
                this.o = 1;
                if (d.a(sequenceScope, kVar, arrayDeque, g0Var, false, true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(SequenceScope<? super g0> sequenceScope, Continuation<? super Unit> continuation) {
            return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/SequenceScope;", "Lokio/g0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlin/sequences/SequenceScope;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "okio.internal.-FileSystem$commonListRecursively$1", f = "FileSystem.kt", i = {0, 0, 0}, l = {96}, m = "invokeSuspend", n = {"$this$sequence", "stack", "child"}, s = {"L$0", "L$1", "L$3"}, v = 1)
    static final class c extends RestrictedSuspendLambda implements Function2<SequenceScope<? super g0>, Continuation<? super Unit>, Object> {
        Object o;
        Object p;
        Object q;
        int r;
        private /* synthetic */ Object s;
        final /* synthetic */ g0 t;
        final /* synthetic */ okio.k u;
        final /* synthetic */ boolean v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g0 g0Var, okio.k kVar, boolean z, Continuation<? super c> continuation) {
            super(2, continuation);
            this.t = g0Var;
            this.u = kVar;
            this.v = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.t, this.u, this.v, continuation);
            cVar.s = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x004b  */
        /* JADX WARN: Code duplicated, block: B:13:0x006c A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x006a -> B:14:0x006d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.s
                r1 = r0
                kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r9.r
                r8 = 1
                if (r2 == 0) goto L2a
                if (r2 != r8) goto L22
                java.lang.Object r2 = r9.q
                okio.g0 r2 = (okio.g0) r2
                java.lang.Object r2 = r9.p
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r9.o
                kotlin.collections.ArrayDeque r3 = (kotlin.collections.ArrayDeque) r3
                kotlin.ResultKt.throwOnFailure(r10)
                r7 = r9
                r10 = r2
                goto L6d
            L22:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L2a:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlin.collections.ArrayDeque r10 = new kotlin.collections.ArrayDeque
                r10.<init>()
                okio.g0 r2 = r9.t
                r10.addLast(r2)
                okio.k r2 = r9.u
                okio.g0 r3 = r9.t
                java.util.List r2 = r2.list(r3)
                java.util.Iterator r2 = r2.iterator()
                r3 = r10
                r10 = r2
            L45:
                boolean r2 = r10.hasNext()
                if (r2 == 0) goto L6f
                java.lang.Object r2 = r10.next()
                r4 = r2
                okio.g0 r4 = (okio.g0) r4
                okio.k r2 = r9.u
                boolean r5 = r9.v
                r9.s = r1
                r9.o = r3
                r9.p = r10
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r9.q = r6
                r9.r = r8
                r6 = 0
                r7 = r9
                java.lang.Object r9 = ep0.d.a(r1, r2, r3, r4, r5, r6, r7)
                if (r9 != r0) goto L6d
                return r0
            L6d:
                r9 = r7
                goto L45
            L6f:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: ep0.d.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(SequenceScope<? super g0> sequenceScope, Continuation<? super Unit> continuation) {
            return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0127 A[Catch: all -> 0x017e, TRY_LEAVE, TryCatch #2 {all -> 0x017e, blocks: (B:49:0x0121, B:51:0x0127), top: B:81:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0173  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0173 -> B:19:0x0086). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.sequences.SequenceScope<? super okio.g0> r17, @org.jetbrains.annotations.NotNull okio.k r18, @org.jetbrains.annotations.NotNull kotlin.collections.ArrayDeque<okio.g0> r19, @org.jetbrains.annotations.NotNull okio.g0 r20, boolean r21, boolean r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ep0.d.a(kotlin.sequences.SequenceScope, okio.k, kotlin.collections.ArrayDeque, okio.g0, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void b(@NotNull okio.k kVar, @NotNull g0 g0Var, @NotNull g0 g0Var2) throws IOException {
        Throwable th;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(g0Var, "source");
        Intrinsics.checkNotNullParameter(g0Var2, "target");
        q0 q0VarSource = kVar.source(g0Var);
        Throwable th2 = null;
        try {
            okio.f fVarB = a0.b(okio.k.sink$default(kVar, g0Var2, false, 2, null));
            try {
                lValueOf = Long.valueOf(fVarB.f1(q0VarSource));
                if (fVarB != null) {
                    try {
                        fVarB.close();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                th = null;
            } catch (Throwable th4) {
                if (fVarB != null) {
                    try {
                        fVarB.close();
                    } catch (Throwable th5) {
                        ExceptionsKt.addSuppressed(th4, th5);
                    }
                }
                th = th4;
                lValueOf = null;
            }
            if (th != null) {
                throw th;
            }
            lValueOf.longValue();
            if (q0VarSource != null) {
                try {
                    q0VarSource.close();
                } catch (Throwable th6) {
                    th2 = th6;
                }
            }
            if (th2 != null) {
                throw th2;
            }
        } catch (Throwable th7) {
            if (q0VarSource != null) {
                try {
                    q0VarSource.close();
                } catch (Throwable th8) {
                    ExceptionsKt.addSuppressed(th7, th8);
                }
            }
            th2 = th7;
        }
    }

    public static final void c(@NotNull okio.k kVar, @NotNull g0 g0Var, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(g0Var, "dir");
        ArrayDeque arrayDeque = new ArrayDeque();
        for (g0 g0VarI = g0Var; g0VarI != null && !kVar.exists(g0VarI); g0VarI = g0VarI.i()) {
            arrayDeque.addFirst(g0VarI);
        }
        if (z && arrayDeque.isEmpty()) {
            throw new IOException(g0Var + " already exists.");
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            okio.k.createDirectory$default(kVar, (g0) it.next(), false, 2, null);
        }
    }

    public static final void d(@NotNull okio.k kVar, @NotNull g0 g0Var, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(g0Var, "fileOrDirectory");
        Iterator it = SequencesKt.sequence(new b(kVar, g0Var, null)).iterator();
        while (it.hasNext()) {
            kVar.delete((g0) it.next(), z && !it.hasNext());
        }
    }

    public static final boolean e(@NotNull okio.k kVar, @NotNull g0 g0Var) throws IOException {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(g0Var, "path");
        return kVar.metadataOrNull(g0Var) != null;
    }

    @NotNull
    public static final Sequence<g0> f(@NotNull okio.k kVar, @NotNull g0 g0Var, boolean z) throws IOException {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(g0Var, "dir");
        return SequencesKt.sequence(new c(g0Var, kVar, z, null));
    }

    @NotNull
    public static final okio.j g(@NotNull okio.k kVar, @NotNull g0 g0Var) throws IOException {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(g0Var, "path");
        okio.j jVarMetadataOrNull = kVar.metadataOrNull(g0Var);
        if (jVarMetadataOrNull != null) {
            return jVarMetadataOrNull;
        }
        throw new FileNotFoundException("no such file: " + g0Var);
    }

    @Nullable
    public static final g0 h(@NotNull okio.k kVar, @NotNull g0 g0Var) throws IOException {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(g0Var, "path");
        g0 symlinkTarget = kVar.metadata(g0Var).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        g0 g0VarI = g0Var.i();
        Intrinsics.checkNotNull(g0VarI);
        return g0VarI.n(symlinkTarget);
    }
}
