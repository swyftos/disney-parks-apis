package n1;

import androidx.compose.ui.platform.g1;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z0;
import l2.g;
import l2.k;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x1.h;
import x1.z;
import x3.t;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001aE\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022$\b\u0002\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\u0000*\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0012\u001a\u00020\t*\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016²\u0006\u000e\u0010\u0014\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0015\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcl0/i1;", "state", "", "rate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "onDelay", "", "f", "(Lcl0/i1;JLkotlin/jvm/functions/Function2;Ln1/m;II)Ljava/lang/String;", "Lok0/a$b;", "d", "(Lok0/a$b;Ln1/m;I)Lcl0/i1;", "", "start", "end", "k", "(Ljava/lang/String;II)Ljava/lang/String;", "latestText", "subString", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStreamingTextAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingTextAnimation.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/StreamingTextAnimationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,199:1\n1282#2,6:200\n1282#2,6:206\n1282#2,6:213\n1282#2,6:219\n1282#2,6:226\n75#3:212\n1#4:225\n85#5:232\n117#5,2:233\n85#5:235\n117#5,2:236\n*S KotlinDebug\n*F\n+ 1 StreamingTextAnimation.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/StreamingTextAnimationKt\n*L\n33#1:200,6\n35#1:206,6\n41#1:213,6\n50#1:219,6\n181#1:226,6\n37#1:212\n35#1:232\n35#1:233,2\n41#1:235\n41#1:236,2\n*E\n"})
public final class k1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[t.values().length];
            try {
                iArr[t.Rtl.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.Ltr.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.StreamingTextAnimationKt$streamingTextAnimation$1$1", f = "StreamingTextAnimation.kt", i = {}, l = {BERTags.DATE_TIME}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ long p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, continuation);
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return create(Long.valueOf(j), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.p;
                this.o = 1;
                if (z0.b(j, this) == coroutine_suspended) {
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

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).longValue(), (Continuation<? super Unit>) obj2);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.StreamingTextAnimationKt$streamingTextAnimation$2$1$1", f = "StreamingTextAnimation.kt", i = {0}, l = {54}, m = "invokeSuspend", n = {"index"}, s = {"I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nStreamingTextAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingTextAnimation.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/StreamingTextAnimationKt$streamingTextAnimation$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n1#2:200\n*E\n"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        int p;
        final /* synthetic */ int q;
        final /* synthetic */ int r;
        final /* synthetic */ String s;
        final /* synthetic */ i1 t;
        final /* synthetic */ Function2<Long, Continuation<? super Unit>, Object> u;
        final /* synthetic */ long v;
        final /* synthetic */ b2<String> w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(int i, int i2, String str, i1 i1Var, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function2, long j, b2<String> b2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.q = i;
            this.r = i2;
            this.s = str;
            this.t = i1Var;
            this.u = function2;
            this.v = j;
            this.w = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.q, this.r, this.s, this.t, this.u, this.v, this.w, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0023  */
        /* JADX WARN: Code duplicated, block: B:14:0x0044  */
        /* JADX WARN: Code duplicated, block: B:16:0x0047  */
        /* JADX WARN: Code duplicated, block: B:17:0x004c  */
        /* JADX WARN: Code duplicated, block: B:20:0x0063 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0061 -> B:21:0x0064). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0023
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.p
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                int r1 = r5.o
                kotlin.ResultKt.throwOnFailure(r6)
                goto L64
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                int r6 = r5.q
                r1 = r6
            L1f:
                int r6 = r5.r
                if (r1 >= r6) goto L66
                n1.b2<java.lang.String> r6 = r5.w
                java.lang.String r3 = r5.s
                r4 = 0
                java.lang.String r3 = n1.k1.c(r3, r4, r1)
                n1.k1.b(r6, r3)
                cl0.i1 r6 = r5.t
                java.text.BreakIterator r3 = r6.getBreakIterator()
                int r3 = r3.next()
                java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
                int r4 = r3.intValue()
                if (r4 < 0) goto L44
                goto L45
            L44:
                r3 = 0
            L45:
                if (r3 == 0) goto L4c
                int r3 = r3.intValue()
                goto L4e
            L4c:
                int r3 = r5.r
            L4e:
                r6.p(r3)
                kotlin.jvm.functions.Function2<java.lang.Long, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r6 = r5.u
                long r3 = r5.v
                java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)
                r5.o = r1
                r5.p = r2
                java.lang.Object r6 = r6.invoke(r3, r5)
                if (r6 != r0) goto L64
                return r0
            L64:
                int r1 = r1 + r2
                goto L1f
            L66:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: cl0.k1.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public static final i1 d(@NotNull ok0.a.b bVar, @Nullable m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        if (w.P()) {
            w.Y(742591997, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.rememberStreamingState (StreamingTextAnimation.kt:177)");
        }
        i1 i1VarV = null;
        if (bVar.b()) {
            mVar.s(-818232960);
            mVar.q();
        } else if ((bVar.getPayload() instanceof EntryPayload.StreamingTokenPayload) || (g.f(bVar) instanceof StaticContentFormat.TextFormat)) {
            mVar.s(666349742);
            String identifier = bVar.getIdentifier();
            z<i1, ?> zVarA = i1.INSTANCE.a();
            Object[] objArr = new Object[0];
            Object objN = mVar.N();
            if (objN == m.a.a()) {
                objN = new Function0() { // from class: cl0.j1
                    public final Object invoke() {
                        return k1.e();
                    }
                };
                mVar.G(objN);
            }
            i1VarV = ((i1) h.h(objArr, zVarA, identifier, (Function0) objN, mVar, 3072, 0)).v(bVar);
            mVar.q();
        } else {
            mVar.s(-817961152);
            mVar.q();
        }
        if (w.P()) {
            w.X();
        }
        return i1VarV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i1 e() {
        return new i1(0, 1, null);
    }

    @NotNull
    public static final String f(@NotNull i1 i1Var, long j, @Nullable Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable m mVar, int i, int i2) {
        Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function3;
        String str;
        b2 b2Var;
        String str2;
        Intrinsics.checkNotNullParameter(i1Var, "state");
        mVar.s(696953183);
        String strG = null;
        if ((i2 & 4) != 0) {
            boolean z = (((i & 112) ^ 48) > 32 && mVar.x(j)) || (i & 48) == 32;
            Object objN = mVar.N();
            if (z || objN == m.a.a()) {
                objN = new b(j, null);
                mVar.G(objN);
            }
            function3 = (Function2) objN;
        } else {
            function3 = function2;
        }
        if (w.P()) {
            w.Y(696953183, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.streamingTextAnimation (StreamingTextAnimation.kt:33)");
        }
        Object objN2 = mVar.N();
        m.a aVar = m.a;
        if (objN2 == aVar.a()) {
            objN2 = j4.i(k.a(StringCompanionObject.INSTANCE), (i4) null, 2, (Object) null);
            mVar.G(objN2);
        }
        b2 b2Var2 = (b2) objN2;
        String strA = e3.h.a(nk0.h.smi_streaming_text_cursor, mVar, 0);
        t tVar = (t) mVar.l(g1.l());
        String strJ = i1Var.j();
        if (strJ == null) {
            mVar.s(1060751871);
        } else {
            mVar.s(1060751872);
            int iG = i1Var.g();
            boolean zW = mVar.w(iG);
            Object objN3 = mVar.N();
            if (zW || objN3 == aVar.a()) {
                objN3 = j4.i(k(strJ, 0, iG), (i4) null, 2, (Object) null);
                mVar.G(objN3);
            }
            b2 b2Var3 = (b2) objN3;
            int iH = i1Var.h();
            if (i1Var.m()) {
                mVar.q();
                if (w.P()) {
                    w.X();
                }
                mVar.q();
                return strJ;
            }
            boolean zW2 = ((((i & 112) ^ 48) > 32 && mVar.x(j)) || (i & 48) == 32) | mVar.w(iG) | mVar.w(iH) | mVar.changed(b2Var3) | mVar.changed(strJ) | mVar.P(i1Var) | mVar.P(function3);
            Object objN4 = mVar.N();
            if (zW2 || objN4 == aVar.a()) {
                str = strJ;
                b2Var = b2Var3;
                c cVar = new c(iG, iH, str, i1Var, function3, j, b2Var, null);
                mVar.G(cVar);
                objN4 = cVar;
            } else {
                str = strJ;
                b2Var = b2Var3;
            }
            z0.g(str, (Function2) objN4, mVar, 0);
            int i3 = a.a[tVar.ordinal()];
            if (i3 == 1) {
                str2 = strA + i(b2Var);
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str2 = i(b2Var) + strA;
            }
            strG = str2;
            h(b2Var2, strG);
        }
        mVar.q();
        if (strG != null) {
            h(b2Var2, strG);
        } else {
            strG = g(b2Var2);
        }
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return strG;
    }

    private static final String g(b2<String> b2Var) {
        return (String) b2Var.getValue();
    }

    private static final void h(b2<String> b2Var, String str) {
        b2Var.setValue(str);
    }

    private static final String i(b2<String> b2Var) {
        return (String) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(b2<String> b2Var, String str) {
        b2Var.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k(String str, int i, int i2) {
        try {
            return str.subSequence(RangesKt.coerceIn(i, 0, str.length()), RangesKt.coerceIn(i2, 0, str.length())).toString();
        } catch (Exception unused) {
            return str;
        }
    }
}
