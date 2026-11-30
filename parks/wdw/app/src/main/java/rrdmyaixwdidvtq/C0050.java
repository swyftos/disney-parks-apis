package rrdmyaixwdidvtq;

import com.google.gson.reflect.TypeToken;
import com.inmobile.InMobileException;
import com.inmobile.WhiteboxPolicy;
import com.inmobile.sse.models.WhiteBoxPolicyLog;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wr0.i1;
import wr0.p1;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζζπζπ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J9\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\f\"\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0002J1\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/utilities/WhiteBoxUtil;", "", "()V", "ACCESS_STATUS_ALLOWED", "", "ACCESS_STATUS_DISALLOWED", "ACCESS_STATUS_REMOVED", "ACCESS_STATUS_UNREAD", "handlePolicies", "name", "accessStatus", "policies", "", "Lcom/inmobile/WhiteboxPolicy;", "(Ljava/lang/String;Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWhiteBoxPolicyLog", "", "", "validatePolicy", "policy", "policyNameList", "", "(Lcom/inmobile/WhiteboxPolicy;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWhiteBoxUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WhiteBoxUtil.kt\ncom/inmobile/sse/utilities/WhiteBoxUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n13579#2,2:180\n1855#3,2:182\n*S KotlinDebug\n*F\n+ 1 WhiteBoxUtil.kt\ncom/inmobile/sse/utilities/WhiteBoxUtil\n*L\n39#1:180,2\n156#1:182,2\n*E\n"})
public final class C0050 {

    @NotNull
    public static final C0050 a = new C0050();
    public static int b = 1;
    public static int c = 89;
    public static int d = 2;
    public static int e;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζζπζπ$a */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.WhiteBoxUtil", f = "WhiteBoxUtil.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {95, 104, 113, 122}, m = "validatePolicy", n = {"this", "name", "policyNameList", "this", "name", "policyNameList", "this", "name", "policyNameList", "this", "name", "policyNameList"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class a extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public /* synthetic */ Object r;
        public int t;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public static int k() {
            return 77;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            int iK = k();
            int iM = (iK * (m() + iK)) % l();
            this.t |= Integer.MIN_VALUE;
            return C0050.g(C0050.this, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζζπζπ$b */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.WhiteBoxUtil", f = "WhiteBoxUtil.kt", i = {0, 0, 0, 0, 0}, l = {48}, m = "handlePolicies", n = {"this", "name", "accessStatus", "nameWithPolicies", "policyNameList"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class b extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public Object s;
        public /* synthetic */ Object t;
        public int v;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public static int k() {
            return 68;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            if (((k() + m()) * k()) % n() != l()) {
                int iK = k();
                int iM = (iK * (m() + iK)) % n();
            }
            return C0050.this.e(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζζπζπ$c */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.WhiteBoxUtil$handlePolicies$3", f = "WhiteBoxUtil.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWhiteBoxUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WhiteBoxUtil.kt\ncom/inmobile/sse/utilities/WhiteBoxUtil$handlePolicies$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1549#2:180\n1620#2,3:181\n*S KotlinDebug\n*F\n+ 1 WhiteBoxUtil.kt\ncom/inmobile/sse/utilities/WhiteBoxUtil$handlePolicies$3\n*L\n49#1:180\n49#1:181,3\n*E\n"})
    public static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super List<? extends Unit>>, Object> {
        public int o;
        private /* synthetic */ Object p;
        public final /* synthetic */ WhiteboxPolicy[] q;
        public final /* synthetic */ String r;
        public final /* synthetic */ List<String> s;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζζπζπ$c$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.utilities.WhiteBoxUtil$handlePolicies$3$1$1", f = "WhiteBoxUtil.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            public int o;
            public final /* synthetic */ WhiteboxPolicy p;
            public final /* synthetic */ String q;
            public final /* synthetic */ List<String> r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(WhiteboxPolicy whiteboxPolicy, String str, List<String> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = whiteboxPolicy;
                this.q = str;
                this.r = list;
            }

            public static int k() {
                return 31;
            }

            public static int l() {
                return 2;
            }

            public static int m() {
                return 0;
            }

            public static int n() {
                return 1;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.p, this.q, this.r, continuation);
                int iK = ((k() + n()) * k()) % l();
                m();
                return aVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iK = k();
                int iN = (iK * (n() + iK)) % l();
                return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                int iK = k();
                int iN = (iK * (n() + iK)) % l();
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int iK2 = ((k() + n()) * k()) % l();
                    m();
                    C0050 c0050 = C0050.a;
                    WhiteboxPolicy whiteboxPolicy = this.p;
                    String str = this.q;
                    List<String> list = this.r;
                    this.o = 1;
                    if (C0050.g(c0050, whiteboxPolicy, str, list, this) == coroutine_suspended) {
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

            @Nullable
            public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
                if (((k() + n()) * k()) % l() != m()) {
                    int iK = k();
                    int iN = (iK * (n() + iK)) % l();
                }
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(WhiteboxPolicy[] whiteboxPolicyArr, String str, List<String> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.q = whiteboxPolicyArr;
            this.r = str;
            this.s = list;
        }

        public static int k() {
            return 73;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.q, this.r, this.s, continuation);
            int iK = k() + n();
            int iK2 = k();
            int iK3 = k();
            int iN = (iK3 * (n() + iK3)) % l();
            int iL = (iK * iK2) % l();
            m();
            cVar.p = obj;
            return cVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iK = k();
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            int iN2 = ((iK + n()) * k()) % l();
            m();
            return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.p;
                List listDistinct = ArraysKt.distinct(this.q);
                String str = this.r;
                List<String> list = this.s;
                int iK = ((k() + n()) * k()) % l();
                m();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDistinct, 10));
                Iterator it = listDistinct.iterator();
                while (it.hasNext()) {
                    arrayList.add(kotlinx.coroutines.i.b(p0Var, g1.b(), (kotlinx.coroutines.r0) null, new a((WhiteboxPolicy) it.next(), str, list, null), 2, (Object) null));
                }
                this.o = 1;
                obj = kotlinx.coroutines.f.a(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super List<Unit>> continuation) {
            c cVarCreate = create(p0Var, continuation);
            int iK = k();
            int iK2 = ((k() + n()) * k()) % l();
            m();
            int iN = ((iK + n()) * k()) % l();
            m();
            return cVarCreate.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζζπζπ$d */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;
        public static int b = 91;
        public static int c = 0;
        public static int d = 1;
        public static int e = 2;

        static {
            int[] iArr = new int[WhiteboxPolicy.values().length];
            try {
                try {
                    try {
                        iArr[WhiteboxPolicy.GPS.ordinal()] = 1;
                    } catch (Exception e2) {
                        throw e2;
                    }
                } catch (Exception e3) {
                    throw e3;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WhiteboxPolicy.WIFI.ordinal()] = 2;
                int i = b;
                if (((d + i) * i) % e != c) {
                    b = 21;
                    c = a();
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WhiteboxPolicy.ROOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WhiteboxPolicy.ROOT_HIDDEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WhiteboxPolicy.ROOTCLOAK.ordinal()] = 5;
                int i2 = b;
                if (((d + i2) * i2) % e != c) {
                    b = 58;
                    c = 73;
                }
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WhiteboxPolicy.MALWARE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }

        public static int a() {
            return 16;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζζζπζπ$πππζζζπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/utilities/WhiteBoxUtil$updateWhiteBoxPolicyLog$storageType$1", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/inmobile/sse/models/WhiteBoxPolicyLog;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0051 extends TypeToken<List<WhiteBoxPolicyLog>> {
    }

    static {
        int i = c;
        if (((b + i) * i) % d != e) {
            int iD = d();
            c = iD;
            e = 16;
            if (((b + iD) * iD) % d != c()) {
                c = d();
                e = 47;
            }
        }
    }

    private C0050() {
    }

    public static int a() {
        return 1;
    }

    public static int b() {
        return 2;
    }

    public static int c() {
        return 0;
    }

    public static int d() {
        return 22;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e1, code lost:
    
        if (r15 == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0116, code lost:
    
        if (r15 == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0150, code lost:
    
        if (r15 == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0186, code lost:
    
        if (r15 == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0188, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(com.inmobile.WhiteboxPolicy r12, java.lang.String r13, java.util.List<java.lang.String> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws com.inmobile.InMobileException, com.inmobile.InMobileFailedException {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0050.f(com.inmobile.WhiteboxPolicy, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final /* synthetic */ Object g(C0050 c0050, WhiteboxPolicy whiteboxPolicy, String str, List list, Continuation continuation) {
        int i = c;
        if (((b + i) * i) % d != 0) {
            if ((i * (a() + i)) % d != 0) {
                c = d();
                e = d();
            }
            c = 54;
            e = 39;
        }
        return c0050.f(whiteboxPolicy, str, list, continuation);
    }

    private final void h(String str, String str2, List<String> list) {
        WhiteBoxPolicyLog whiteBoxPolicyLog = new WhiteBoxPolicyLog(str, str2, list);
        Type type = new C0051().getType();
        n0 n0VarA = n0.u.a();
        wr0.h0 h0VarQ = n0VarA.q();
        wr0.d0 d0Var = wr0.d0.f202041C041C041C;
        if (!h0VarQ.v(d0Var, "WHITE_BOX_POLICY")) {
            p1 g = n0VarA.getG();
            int i = c;
            if (((b + i) * i) % d != e) {
                c = 37;
                e = d();
            }
            n0VarA.q().u(d0Var, "WHITE_BOX_POLICY", g.e(CollectionsKt.mutableListOf(new WhiteBoxPolicyLog[]{whiteBoxPolicyLog})));
            return;
        }
        wr0.h0 h0VarQ2 = n0VarA.q();
        int iD = d();
        if ((iD * (b + iD)) % d != 0) {
            c = d();
            e = d();
        }
        String strH = wr0.h0.h(h0VarQ2, d0Var, "WHITE_BOX_POLICY", null, 4, null);
        p1 g2 = n0VarA.getG();
        Intrinsics.checkNotNull(strH);
        Intrinsics.checkNotNullExpressionValue(type, "storageType");
        List<WhiteBoxPolicyLog> list2 = (List) g2.f(strH, type);
        List mutableList = CollectionsKt.toMutableList(list2);
        boolean z = false;
        for (WhiteBoxPolicyLog whiteBoxPolicyLog2 : list2) {
            if (Intrinsics.areEqual(whiteBoxPolicyLog2.getFilename(), str) && Intrinsics.areEqual(whiteBoxPolicyLog2.getPolicies(), list)) {
                if (Intrinsics.areEqual("removed", whiteBoxPolicyLog2.getAccessStatus())) {
                    mutableList.remove(whiteBoxPolicyLog2);
                } else {
                    whiteBoxPolicyLog2.setAccessStatus(str2);
                }
                z = true;
            }
        }
        if (!z) {
            mutableList.add(whiteBoxPolicyLog);
        }
        n0VarA.q().u(wr0.d0.f202041C041C041C, "WHITE_BOX_POLICY", n0VarA.getG().e(mutableList));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object e(@NotNull String str, @NotNull String str2, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super String> continuation) throws InMobileException {
        b bVar;
        String str3;
        C0050 c0050;
        List<String> list;
        String value;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.v;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.v = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.v;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (whiteboxPolicyArr == null || whiteboxPolicyArr.length == 0) {
                return str;
            }
            ArrayList arrayList = new ArrayList();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            int iD = d();
            if ((iD * (b + iD)) % b() != 0) {
                b = 67;
            }
            for (WhiteboxPolicy whiteboxPolicy : whiteboxPolicyArr) {
                if (whiteboxPolicy == null || (value = whiteboxPolicy.getValue()) == null) {
                    value = "";
                }
                objectRef.element = objectRef.element + value;
                arrayList.add(value);
            }
            str3 = str + i1.j((String) objectRef.element);
            c cVar = new c(whiteboxPolicyArr, str, arrayList, null);
            bVar.o = this;
            bVar.p = str;
            int i3 = c;
            if (((b + i3) * i3) % d != c()) {
                c = d();
                b = 28;
            }
            bVar.q = str2;
            bVar.r = str3;
            bVar.s = arrayList;
            bVar.v = 1;
            if (kotlinx.coroutines.q0.g(cVar, bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            c0050 = this;
            list = arrayList;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) bVar.s;
            String str4 = (String) bVar.r;
            str2 = (String) bVar.q;
            String str5 = (String) bVar.p;
            c0050 = (C0050) bVar.o;
            ResultKt.throwOnFailure(obj);
            str3 = str4;
            str = str5;
        }
        if (!list.isEmpty()) {
            c0050.h(str, str2, list);
        }
        return str3;
    }
}
