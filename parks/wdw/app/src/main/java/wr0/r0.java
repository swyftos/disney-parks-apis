package wr0;

import android.content.Context;
import com.inmobile.InvalidConfigException;
import com.inmobile.MMEConstants;
import com.inmobile.uba.Uba;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.C0044;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\nJ?\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/inmobile/sse/MMEWrapperCommon;", "", "Landroid/content/Context;", "context", "Lcom/inmobile/sse/MMECommon;", "delegate", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/MMECommon;)V", "", "initiate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;", "loadProperties", "", "transactionId", "", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "sendLogs", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSigLists", "Landroid/content/Context;", "Lcom/inmobile/sse/MMECommon;", "properties", "Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;", "getProperties", "()Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;", "setProperties", "(Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;)V", "InMobileProperties", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class r0 {
    public static int d = 0;
    public static int e = 1;
    public static int f = 2;
    public static int g = 56;

    @NotNull
    private final Context a;

    @NotNull
    private final C0044 b;
    public b c;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEWrapperCommon", f = "MMEWrapperCommon.kt", i = {0}, l = {70}, m = "loadProperties", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public Object o;
        public Object p;
        public /* synthetic */ Object q;
        public int s;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public static int k() {
            return 82;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iK = ((k() + l()) * k()) % m();
            n();
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            r0 r0Var = r0.this;
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return r0.h(r0Var, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;", "", "", "serverKeysMessage", "", "accountGuid", "applicationId", "registerUrl", "logUrl", "<init>", "([BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getAccountGuid", "()Ljava/lang/String;", "getApplicationId", "getLogUrl", "getRegisterUrl", "[B", "getServerKeysMessage", "()[B", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        public static int f = 73;
        public static int g = 0;
        public static int h = 1;
        public static int i = 2;

        @NotNull
        private final byte[] a;

        @NotNull
        private final String b;

        @Nullable
        private final String c;

        @NotNull
        private final String d;

        @NotNull
        private final String e;

        public b(@NotNull byte[] bArr, @NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(bArr, "serverKeysMessage");
            Intrinsics.checkNotNullParameter(str, "accountGuid");
            Intrinsics.checkNotNullParameter(str3, "registerUrl");
            Intrinsics.checkNotNullParameter(str4, "logUrl");
            this.a = bArr;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 62;
        }

        public static int h() {
            return 0;
        }

        @NotNull
        public final String a() {
            if (((g() + h) * g()) % f() != g) {
                int i2 = f;
                if ((i2 * (h + i2)) % i != 0) {
                    f = 66;
                    g = g();
                }
                f = g();
                g = 94;
            }
            return this.e;
        }

        @NotNull
        public final byte[] b() {
            int i2 = f;
            if (((h + i2) * i2) % f() != g) {
                f = 75;
                g = 7;
            }
            return this.a;
        }

        @NotNull
        public final String c() {
            int i2 = f;
            if ((i2 * (h + i2)) % f() != 0) {
                f = 83;
                g = 2;
            }
            int i3 = f;
            if (((h + i3) * i3) % i != g) {
                f = 38;
                g = g();
            }
            return this.b;
        }

        @Nullable
        public final String d() {
            String str = this.c;
            int i2 = f;
            int i3 = h;
            int i4 = i2 + i3;
            if (((i3 + i2) * i2) % f() != h()) {
                f = 12;
                g = g();
            }
            if ((i4 * i2) % i != g) {
                f = g();
                g = 4;
            }
            return str;
        }

        @NotNull
        public final String e() {
            int i2 = f;
            if (((h + i2) * i2) % f() != g) {
                int iG = g();
                if ((iG * (h + iG)) % i != 0) {
                    f = g();
                    g = 53;
                }
                f = 28;
                g = 13;
            }
            return this.d;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEWrapperCommon", f = "MMEWrapperCommon.kt", i = {0}, l = {37, 38}, m = "initiate", n = {"this"}, s = {"L$0"})
    public static final class c extends ContinuationImpl {
        public Object o;
        public /* synthetic */ Object p;
        public int r;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public static int k() {
            return 98;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            Object objF = r0.this.f(this);
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            return objF;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.MMEWrapperCommon$loadProperties$3", f = "MMEWrapperCommon.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMMEWrapperCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMEWrapperCommon.kt\ncom/inmobile/sse/MMEWrapperCommon$loadProperties$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super b>, Object> {
        public int o;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public static int k() {
            return 55;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            d dVar = r0.this.new d(continuation);
            int iK = k();
            if ((iK * (l() + iK)) % m() != 0) {
                int iK2 = k();
                int iL = (iK2 * (l() + iK2)) % m();
            }
            return dVar;
        }

        @Nullable
        public final Object e(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super b> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iK = k();
            if ((iK * (l() + iK)) % m() != 0) {
                int iK2 = k();
                int iL = (iK2 * (l() + iK2)) % m();
            }
            return e((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidConfigException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidConfigException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Properties properties = new Properties();
                properties.load(r0.a(r0.this).getAssets().open("inmobile.properties"));
                String property = properties.getProperty("registerUrl");
                String strReplace$default = property != null ? StringsKt.replace$default(property, "\"", "", false, 4, (Object) null) : null;
                String property2 = properties.getProperty("logUrl");
                String strReplace$default2 = property2 != null ? StringsKt.replace$default(property2, "\"", "", false, 4, (Object) null) : null;
                String property3 = properties.getProperty("accountGuid");
                String strReplace$default3 = property3 != null ? StringsKt.replace$default(property3, "\"", "", false, 4, (Object) null) : null;
                String property4 = properties.getProperty("applicationId");
                String strReplace$default4 = property4 != null ? StringsKt.replace$default(property4, "\"", "", false, 4, (Object) null) : null;
                String property5 = properties.getProperty("serverKeysMessage");
                String strReplace$default5 = property5 != null ? StringsKt.replace$default(property5, "\"", "", false, 4, (Object) null) : null;
                boolean z = true;
                if (strReplace$default == null || StringsKt.isBlank(strReplace$default)) {
                    throw new IllegalArgumentException("registerUrl is null or empty");
                }
                if (strReplace$default2 == null || StringsKt.isBlank(strReplace$default2)) {
                    throw new IllegalArgumentException("logUrl is null or empty");
                }
                if (strReplace$default3 == null || StringsKt.isBlank(strReplace$default3)) {
                    throw new IllegalArgumentException("accountGuid is null or empty");
                }
                if (strReplace$default5 != null && !StringsKt.isBlank(strReplace$default5)) {
                    z = false;
                }
                if (z) {
                    throw new IllegalArgumentException("serverKeysMessage is null or empty");
                }
                InputStream inputStreamOpen = r0.a(r0.this).getAssets().open(strReplace$default5);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "context.assets.open(serverKeysMessageFile)");
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                if (bytes.length == 0) {
                    int iK = k();
                    int iL = (iK * (l() + iK)) % m();
                    throw new Exception("Failed to load serverKeysMessage");
                }
                int iK2 = ((k() + l()) * k()) % m();
                n();
                b bVar = new b(bytes, strReplace$default3, strReplace$default4, strReplace$default, strReplace$default2);
                int iK3 = ((k() + l()) * k()) % m();
                n();
                return bVar;
            } catch (Exception e) {
                throw new InvalidConfigException("MME_WRAPPER_EXCEPTION", "Failed to load inmobile properties, " + e);
            }
        }
    }

    public r0(@NotNull Context context, @NotNull C0044 c0044) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c0044, "delegate");
        this.a = context;
        this.b = c0044;
    }

    public static final /* synthetic */ Context a(r0 r0Var) {
        Context context = r0Var.a;
        int i = g;
        int i2 = e;
        int i3 = f;
        if (((i + i2) * i) % i3 != d) {
            g = 90;
            d = 29;
        }
        if ((i * (i2 + i)) % i3 != 0) {
            g = 62;
            d = j();
        }
        return context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object b(Continuation<? super b> continuation) {
        a aVar;
        r0 r0Var;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.s = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objG = aVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            if (this.c == null) {
                kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
                d dVar = new d(null);
                aVar.o = this;
                aVar.p = this;
                aVar.s = 1;
                objG = kotlinx.coroutines.i.g(l0VarB, dVar, aVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0Var = this;
            }
            return this.d();
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (r0) aVar.p;
        r0Var = (r0) aVar.o;
        ResultKt.throwOnFailure(objG);
        this.c((b) objG);
        int i3 = g;
        if (((e + i3) * i3) % f != d) {
            g = 9;
            d = j();
        }
        this = r0Var;
        return this.d();
    }

    public static final /* synthetic */ Object h(r0 r0Var, Continuation continuation) {
        int i = g;
        if (((e + i) * i) % f != d) {
            if ((i * (k() + i)) % i() != 0) {
                g = j();
                d = j();
            }
            g = j();
            d = 63;
        }
        return r0Var.b(continuation);
    }

    public static int i() {
        return 2;
    }

    public static int j() {
        return 30;
    }

    public static int k() {
        return 1;
    }

    public final void c(@NotNull b bVar) {
        int i = g;
        if (((e + i) * i) % f != d) {
            g = j();
            d = j();
        }
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        int i2 = g;
        if ((i2 * (e + i2)) % f != 0) {
            g = j();
            d = 60;
        }
        this.c = bVar;
    }

    @NotNull
    public final b d() {
        b bVar = this.c;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("properties");
        return null;
    }

    @Nullable
    public final Object e(@NotNull Continuation<? super Map<String, ?>> continuation) {
        C0044 c0044 = this.b;
        int iJ = j();
        if ((iJ * (e + iJ)) % f != 0) {
            g = 81;
            d = j();
        }
        int i = g;
        if ((i * (e + i)) % f != 0) {
            g = 58;
            d = j();
        }
        return c0044.f(CollectionsKt.listOf(new String[]{"MW_SIG", "ROOT_SIG", "LOG_CONFIG"}), null, d().a(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a6, code lost:
    
        if (r10 == r0) goto L27;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof wr0.r0.c
            if (r0 == 0) goto L14
            r0 = r11
            wr0.r0$c r0 = (wr0.r0.c) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.r = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            wr0.r0$c r0 = new wr0.r0$c
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r9.p
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.r
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            kotlin.ResultKt.throwOnFailure(r11)
            goto La9
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            java.lang.Object r10 = r9.o
            wr0.r0 r10 = (wr0.r0) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L4d
        L3f:
            kotlin.ResultKt.throwOnFailure(r11)
            r9.o = r10
            r9.r = r3
            java.lang.Object r11 = r10.b(r9)
            if (r11 != r0) goto L4d
            goto La8
        L4d:
            rrdmyaixwdidvtq.αίαίίίί r1 = r10.b
            wr0.r0$b r11 = r10.d()
            java.lang.String r11 = r11.c()
            int r3 = wr0.r0.g
            int r4 = wr0.r0.e
            int r4 = r4 + r3
            int r3 = r3 * r4
            int r4 = wr0.r0.f
            int r3 = r3 % r4
            if (r3 == 0) goto L6a
            r3 = 59
            wr0.r0.g = r3
            r3 = 25
            wr0.r0.d = r3
        L6a:
            wr0.r0$b r3 = r10.d()
            byte[] r3 = r3.b()
            wr0.r0$b r4 = r10.d()
            java.lang.String r4 = r4.d()
            wr0.r0$b r10 = r10.d()
            java.lang.String r7 = r10.e()
            r10 = 0
            r9.o = r10
            r9.r = r2
            r5 = 0
            r6 = 0
            r8 = 0
            r2 = r11
            java.lang.Object r10 = r1.k(r2, r3, r4, r5, r6, r7, r8, r9)
            int r11 = wr0.r0.g
            int r1 = wr0.r0.e
            int r1 = r1 + r11
            int r11 = r11 * r1
            int r1 = wr0.r0.f
            int r11 = r11 % r1
            if (r11 == 0) goto La6
            int r11 = j()
            wr0.r0.g = r11
            int r11 = j()
            wr0.r0.d = r11
        La6:
            if (r10 != r0) goto La9
        La8:
            return r0
        La9:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: wr0.r0.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object g(@Nullable String str, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> map, @NotNull Continuation<? super Map<String, ?>> continuation) {
        if (rrdmyaixwdidvtq.i0.e() != null) {
            int i = g;
            if ((i * (e + i)) % f != 0) {
                g = j();
                d = j();
            }
            try {
                Uba ubaE = rrdmyaixwdidvtq.i0.e();
                if (ubaE != null) {
                    ubaE.upload();
                    int i2 = g;
                    if (((e + i2) * i2) % f != d) {
                        g = 66;
                        d = j();
                    }
                }
            } catch (Exception unused) {
            }
        }
        return C0044.e(this.b, CollectionsKt.emptyList(), null, str, d().a(), map, null, continuation, 32, null);
    }
}
