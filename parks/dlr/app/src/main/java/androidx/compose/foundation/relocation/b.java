package androidx.compose.foundation.relocation;

import h2.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/relocation/b;", "Lm0/a;", "<init>", "()V", "Lh2/g;", "rect", "", "b", "(Lh2/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp1/c;", "Landroidx/compose/foundation/relocation/e;", "a", "Lp1/c;", "e", "()Lp1/c;", "nodes", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBringIntoViewRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,161:1\n1107#2:162\n1085#2,2:163\n424#3,8:165\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterImpl\n*L\n99#1:162\n99#1:163,2\n102#1:165,8\n*E\n"})
final class b implements m0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<e> nodes = new p1.c<>(new e[16], 0);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", f = "BringIntoViewRequester.kt", i = {0, 0, 0, 0}, l = {102}, m = "bringIntoView", n = {"rect", "content$iv", "i$iv", "size$iv"}, s = {"L$0", "L$1", "I$0", "I$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f4266o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f4267p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f4268q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f4269r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f4270s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4272u;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f4270s = obj;
            this.f4272u |= androidx.customview.widget.a.INVALID_ID;
            return b.this.b(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g d(g gVar) {
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:18:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0067 -> B:19:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // m0.a
    @org.jetbrains.annotations.Nullable
    public java.lang.Object b(@org.jetbrains.annotations.Nullable h2.g r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.relocation.b.a
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.relocation.b$a r0 = (androidx.compose.foundation.relocation.b.a) r0
            int r1 = r0.f4272u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4272u = r1
            goto L18
        L13:
            androidx.compose.foundation.relocation.b$a r0 = new androidx.compose.foundation.relocation.b$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f4270s
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f4272u
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r7 = r0.f4269r
            int r8 = r0.f4268q
            java.lang.Object r2 = r0.f4267p
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.Object r4 = r0.f4266o
            h2.g r4 = (h2.g) r4
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r4
            goto L6a
        L36:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            p1.c<androidx.compose.foundation.relocation.e> r7 = r7.nodes
            T[] r9 = r7.content
            int r7 = r7.getSize()
            r2 = 0
            r6 = r9
            r9 = r8
            r8 = r2
            r2 = r6
        L4e:
            if (r8 >= r7) goto L6c
            r4 = r2[r8]
            androidx.compose.foundation.relocation.e r4 = (androidx.compose.foundation.relocation.e) r4
            androidx.compose.foundation.relocation.a r5 = new androidx.compose.foundation.relocation.a
            r5.<init>()
            r0.f4266o = r9
            r0.f4267p = r2
            r0.f4268q = r8
            r0.f4269r = r7
            r0.f4272u = r3
            java.lang.Object r4 = d3.b.a(r4, r5, r0)
            if (r4 != r1) goto L6a
            return r1
        L6a:
            int r8 = r8 + r3
            goto L4e
        L6c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.b.b(h2.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final p1.c<e> e() {
        return this.nodes;
    }
}
