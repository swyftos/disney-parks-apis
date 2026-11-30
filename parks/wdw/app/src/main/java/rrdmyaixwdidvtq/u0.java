package rrdmyaixwdidvtq;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.RootLog;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.pqc.crypto.crystals.dilithium.DilithiumEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import wr0.h1;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\"\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H\u0082Hø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001d\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0082Hø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJA\u0010%\u001a\u00020#2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00172\b\b\u0002\u0010 \u001a\u00020\u001f2\u0014\b\u0004\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!H\u0082Hø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0019\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(*\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070(*\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b,\u0010+R\u0014\u0010-\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010.R\u0017\u00100\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, d2 = {"Lcom/inmobile/sse/utilities/RootDetection;", "", "<init>", "()V", "", "detectHiddenBinaries", "", "", "binaries", "detectRoot", "(ZLjava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isRooted", "detectRootCloak", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "applicationSet", "", "findRootApplications", "(Ljava/util/Set;)Ljava/util/List;", "Lcom/inmobile/RootLog;", "getRootDetectionLog", "loadRootSigFile", "()Ljava/lang/String;", "", "commandWithArgs", "runCommand", "([Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "lines", "runCommandForHead", "([Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "timeout", "Lkotlin/Function1;", "Ljava/io/BufferedReader;", "", "outputHandler", "runCommandWithTimeout", "([Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lorg/json/JSONArray;", "Lkotlin/sequences/Sequence;", "Lorg/json/JSONObject;", "asObjectSequence", "(Lorg/json/JSONArray;)Lkotlin/sequences/Sequence;", "asStringSequence", "ROOT_SDK_VERSION", "Ljava/lang/String;", "rootSDKVersion", "sigFileVersion", "getSigFileVersion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRootDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,402:1\n391#1,2:412\n359#1,7:414\n379#1,2:421\n399#1:423\n383#1,2:426\n359#1,7:428\n379#1,9:435\n383#1,2:444\n359#1,7:446\n379#1,9:453\n359#1,7:462\n379#1,2:469\n359#1,7:471\n379#1,2:478\n1295#2,2:403\n1295#2,2:408\n1295#2:410\n1295#2:411\n1296#2:424\n1296#2:425\n1855#3,2:405\n1#4:407\n*S KotlinDebug\n*F\n+ 1 RootDetection.kt\ncom/inmobile/sse/utilities/RootDetection\n*L\n327#1:412,2\n327#1:414,7\n327#1:421,2\n327#1:423\n339#1:426,2\n339#1:428,7\n339#1:435,9\n347#1:444,2\n347#1:446,7\n347#1:453,9\n384#1:462,7\n384#1:469,2\n392#1:471,7\n392#1:478,2\n116#1:403,2\n298#1:408,2\n310#1:410\n325#1:411\n325#1:424\n310#1:425\n220#1:405,2\n*E\n"})
public final class u0 {

    @NotNull
    public static final u0 a = new u0();

    @NotNull
    private static final String b;
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;
    public static int f = 32;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lkotlin/sequences/Sequence;", "", "it", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<JSONObject, Sequence<? extends String>> {
        public static final a l;

        static {
            a aVar = new a();
            int i = i();
            int iH = (i * (h() + i)) % f();
            l = aVar;
        }

        public a() {
            super(1);
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 0;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 70;
        }

        @NotNull
        public final Sequence<String> a(@NotNull JSONObject jSONObject) {
            if (((i() + h()) * i()) % f() != g()) {
                int i = i();
                int iH = (i * (h() + i)) % f();
            }
            Intrinsics.checkNotNullParameter(jSONObject, "it");
            return u0.h(u0.a, jSONObject.names());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int i = i() + h();
            int i2 = ((i() + h()) * i()) % f();
            g();
            int i3 = (i * i()) % f();
            g();
            return a((JSONObject) obj);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$sigFileVersion$1", f = "RootDetection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super String>, Object> {
        public int o;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 93;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(continuation);
            int iM = ((m() + k()) * m()) % n();
            int iM2 = ((m() + k()) * m()) % n();
            l();
            l();
            return bVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o == 0) {
                ResultKt.throwOnFailure(obj);
                String strN = wr0.h0.n(n0.u.a().q(), "rootSigListVersion", null, 2, null);
                return strN == null ? "" : strN;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM = m();
            if ((iM * (k() + iM)) % n() == 0) {
                throw illegalStateException;
            }
            int iM2 = m();
            int iK = (iM2 * (k() + iM2)) % n();
            throw illegalStateException;
        }

        @Nullable
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super String> continuation) {
            b bVarCreate = create(p0Var, continuation);
            Unit unit = Unit.INSTANCE;
            int iM = m();
            if ((iM * (k() + iM)) % n() != 0) {
                int iM2 = ((m() + k()) * m()) % n();
                l();
            }
            return bVarCreate.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/io/File;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class c extends Lambda implements Function1<String, File> {
        public static final c l = new c();

        public c() {
            super(1);
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 40;
        }

        public static int h() {
            return 0;
        }

        public static int i() {
            return 2;
        }

        @NotNull
        public final File a(@NotNull String str) {
            int iG = ((g() + f()) * g()) % i();
            h();
            Intrinsics.checkNotNullParameter(str, "it");
            return new File(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iG = g() + f();
            int iG2 = g();
            int iF = (iG2 * (f() + iG2)) % i();
            int iG3 = (iG * g()) % i();
            h();
            return a((String) obj);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection", f = "RootDetection.kt", i = {0, 0, 0, 1, 1, 1}, l = {411, 429}, m = "detectRootCloak", n = {"this", "result$iv", "isRooted", "getPropResult", "result$iv", "isRooted"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    public static final class d extends ContinuationImpl {
        public Object o;
        public Object p;
        public boolean q;
        public /* synthetic */ Object r;
        public int t;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 44;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            int iL = ((l() + k()) * l()) % n();
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            m();
            return u0.e(u0.this, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lkotlin/sequences/Sequence;", "", "it", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class e extends Lambda implements Function1<JSONObject, Sequence<? extends String>> {
        public static final e l = new e();

        static {
            int i = ((i() + h()) * i()) % f();
            g();
            int i2 = ((i() + h()) * i()) % f();
            g();
        }

        public e() {
            super(1);
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 0;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 81;
        }

        @NotNull
        public final Sequence<String> a(@NotNull JSONObject jSONObject) {
            int i = ((i() + h()) * i()) % f();
            g();
            Intrinsics.checkNotNullParameter(jSONObject, "it");
            u0 u0Var = u0.a;
            int i2 = i();
            int iH = (i2 * (h() + i2)) % f();
            return u0.h(u0Var, jSONObject.names());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int i = i();
            int iH = (i * (h() + i)) % f();
            int i2 = ((i() + h()) * i()) % f();
            g();
            return a((JSONObject) obj);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/io/File;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class f extends Lambda implements Function1<File, Boolean> {
        public static final f l;

        static {
            int iG = ((g() + h()) * g()) % f();
            i();
            l = new f();
        }

        public f() {
            super(1);
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 59;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 0;
        }

        @NotNull
        public final Boolean a(File file) {
            int iG = g();
            int iH = (iG * (h() + iG)) % f();
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "file.name");
            boolean z = false;
            if (!StringsKt.contains$default(name, "qcamera", false, 2, (Object) null)) {
                String name2 = file.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "file.name");
                if (!StringsKt.contains$default(name2, "qmiproxy", false, 2, (Object) null)) {
                    String name3 = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "file.name");
                    if (!StringsKt.contains$default(name3, "wifitest", false, 2, (Object) null)) {
                        String name4 = file.getName();
                        int iG2 = g();
                        int iH2 = (iG2 * (h() + iG2)) % f();
                        Intrinsics.checkNotNullExpressionValue(name4, "file.name");
                        if (!StringsKt.contains$default(name4, "app_process", false, 2, (Object) null)) {
                            z = true;
                        }
                    }
                }
            }
            return Boolean.valueOf(z);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Boolean boolA = a((File) obj);
            int iG = ((g() + h()) * g()) % f();
            i();
            return boolA;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection", f = "RootDetection.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {165, 166}, m = "getRootDetectionLog", n = {"this", "rootReasonCode", "rootApplicationList", "rootHiderApplicationList", "rootStatus", "rootReasonCode", "rootApplicationList", "rootHiderApplicationList", "rootStatus", "isRooted"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "Z$0"})
    public static final class g extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public Object s;
        public boolean t;
        public /* synthetic */ Object u;
        public int w;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 29;
        }

        public static int m() {
            return 1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.u = obj;
            this.w |= Integer.MIN_VALUE;
            int iL = l();
            int iM = (iL * (m() + iL)) % k();
            int iL2 = l();
            int iM2 = (iL2 * (m() + iL2)) % k();
            return u0.this.i(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/io/File;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class h extends Lambda implements Function1<File, Boolean> {
        public final /* synthetic */ long l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j) {
            super(1);
            this.l = j;
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 86;
        }

        public static int h() {
            return 0;
        }

        public static int i() {
            return 2;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0048  */
        @NotNull
        public final Boolean a(File file) {
            boolean z;
            if (this.l - file.lastModified() != 0) {
                long length = file.length();
                if (((g() + f()) * g()) % i() != h()) {
                    int iG = ((g() + f()) * g()) % i();
                    h();
                }
                if (length > 10000) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iG = ((g() + f()) * g()) % i();
            h();
            int iG2 = ((g() + f()) * g()) % i();
            h();
            return a((File) obj);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/io/File;", "invoke", "(Ljava/io/File;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class i extends Lambda implements Function1<File, Boolean> {
        public static final i l = new i();

        static {
            int iG = g();
            int iH = h();
            int iG2 = g();
            int iH2 = (iG2 * (h() + iG2)) % f();
            int iF = (iG * (iH + iG)) % f();
        }

        public i() {
            super(1);
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 96;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 0;
        }

        @NotNull
        public final Boolean a(@NotNull File file) throws Throwable {
            Intrinsics.checkNotNullParameter(file, "it");
            int iG = g();
            int iH = (iG * (h() + iG)) % f();
            try {
                Boolean bool = (Boolean) Class.forName(C0054.m34104720472047204720472(",\u007f!),\u000bz'`9<U", (char) (C0086.m394041504150415() ^ (-1960808864)), (char) (C0088.m40004150415() ^ (-125442655)))).getMethod(C0054.m3450472047204720472("{\u0007X~\t|{\u000e\n\u000e\u0016", (char) (C0086.m394041504150415() ^ (-1960808769)), (char) (C0087.m398041504150415() ^ 1675860130), (char) (C0086.m394041504150415() ^ (-1960808927))), null).invoke(file, null);
                bool.booleanValue();
                int iG2 = g();
                int iH2 = (iG2 * (h() + iG2)) % f();
                return bool;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
            Boolean boolA = a((File) obj);
            int iG = g();
            int iH = h();
            int iG2 = ((g() + h()) * g()) % f();
            i();
            int iG3 = ((iG + iH) * g()) % f();
            i();
            return boolA;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lkotlin/sequences/Sequence;", "", "it", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class j extends Lambda implements Function1<JSONObject, Sequence<? extends String>> {
        public static final j l;

        static {
            int i = ((i() + h()) * i()) % f();
            g();
            l = new j();
            int i2 = ((i() + h()) * i()) % f();
            g();
        }

        public j() {
            super(1);
        }

        public static int f() {
            return 2;
        }

        public static int g() {
            return 0;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 67;
        }

        @NotNull
        public final Sequence<String> a(@NotNull JSONObject jSONObject) {
            if (((i() + h()) * i()) % f() != g()) {
                int i = i();
                int iH = (i * (h() + i)) % f();
            }
            Intrinsics.checkNotNullParameter(jSONObject, "it");
            return u0.h(u0.a, jSONObject.names());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int i = i() + h();
            int i2 = i();
            int i3 = ((i() + h()) * i()) % f();
            g();
            int iF = (i * i2) % f();
            g();
            return a((JSONObject) obj);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lorg/json/JSONObject;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$asObjectSequence$1", f = "RootDetection.kt", i = {0, 0}, l = {48}, m = "invokeSuspend", n = {"$this$sequence", "i"}, s = {"L$0", "I$0"})
    public static final class k extends RestrictedSuspendLambda implements Function2<SequenceScope<? super JSONObject>, Continuation<? super Unit>, Object> {
        public int o;
        public int p;
        public int q;
        private /* synthetic */ Object r;
        public final /* synthetic */ JSONArray s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(JSONArray jSONArray, Continuation<? super k> continuation) {
            super(2, continuation);
            this.s = jSONArray;
        }

        public static int k() {
            return 6;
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

        @Nullable
        public final Object a(@NotNull SequenceScope<? super JSONObject> sequenceScope, @Nullable Continuation<? super Unit> continuation) {
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            k kVar = new k(this.s, continuation);
            int iK = k();
            int iN = n() + iK;
            int iK2 = k();
            int iN2 = (iK2 * (n() + iK2)) % l();
            int iL = (iK * iN) % l();
            kVar.r = obj;
            return kVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iK = ((k() + n()) * k()) % l();
            m();
            int iK2 = ((k() + n()) * k()) % l();
            m();
            return a((SequenceScope) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0046  */
        /* JADX WARN: Code duplicated, block: B:12:0x005f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x005d -> B:14:0x006f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.q
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                int r1 = r6.p
                int r3 = r6.o
                java.lang.Object r4 = r6.r
                kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6f
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                int r7 = k()
                int r1 = n()
                int r7 = r7 + r1
                int r1 = k()
                int r7 = r7 * r1
                int r1 = l()
                int r7 = r7 % r1
                m()
                java.lang.Object r7 = r6.r
                kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
                org.json.JSONArray r1 = r6.s
                int r1 = r1.length()
                r3 = 0
                r4 = r7
            L44:
                if (r3 >= r1) goto L71
                org.json.JSONArray r7 = r6.s
                org.json.JSONObject r7 = r7.getJSONObject(r3)
                java.lang.String r5 = "jsonArray.getJSONObject(i)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r5)
                r6.r = r4
                r6.o = r3
                r6.p = r1
                r6.q = r2
                java.lang.Object r7 = r4.yield(r7, r6)
                if (r7 != r0) goto L6f
                int r6 = k()
                int r7 = n()
                int r7 = r7 + r6
                int r6 = r6 * r7
                int r7 = l()
                int r6 = r6 % r7
                return r0
            L6f:
                int r3 = r3 + r2
                goto L44
            L71:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.u0.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection", f = "RootDetection.kt", i = {0, 0}, l = {DilithiumEngine.DilithiumPolyT0PackedBytes}, m = "detectRoot", n = {"result$iv", "lsModifiedTime"}, s = {"L$2", "J$0"})
    public static final class l extends ContinuationImpl {
        public long o;
        public Object p;
        public Object q;
        public Object r;
        public /* synthetic */ Object s;
        public int u;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 83;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.s = obj;
            int i = this.u | Integer.MIN_VALUE;
            int iL = ((l() + k()) * l()) % n();
            m();
            this.u = i;
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return u0.k(u0.this, false, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/io/File;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class m extends Lambda implements Function1<File, Boolean> {
        public static final m l;

        static {
            m mVar = new m();
            if (((g() + f()) * g()) % i() != h()) {
                int iG = ((g() + f()) * g()) % i();
                h();
            }
            l = mVar;
        }

        public m() {
            super(1);
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 18;
        }

        public static int h() {
            return 0;
        }

        public static int i() {
            return 2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(File file) {
            int iG = g();
            int iF = (iG * (f() + iG)) % i();
            Boolean boolValueOf = Boolean.valueOf(file.isFile());
            int iG2 = ((g() + f()) * g()) % i();
            h();
            return boolValueOf;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.utilities.RootDetection$asStringSequence$1", f = "RootDetection.kt", i = {0, 0}, l = {58}, m = "invokeSuspend", n = {"$this$sequence", "i"}, s = {"L$0", "I$0"})
    public static final class n extends RestrictedSuspendLambda implements Function2<SequenceScope<? super String>, Continuation<? super Unit>, Object> {
        public int o;
        public int p;
        public int q;
        private /* synthetic */ Object r;
        public final /* synthetic */ JSONArray s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(JSONArray jSONArray, Continuation<? super n> continuation) {
            super(2, continuation);
            this.s = jSONArray;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 66;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Nullable
        public final Object a(@NotNull SequenceScope<? super String> sequenceScope, @Nullable Continuation<? super Unit> continuation) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = ((l() + k()) * l()) % n();
                m();
            }
            return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            n nVar = new n(this.s, continuation);
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            nVar.r = obj;
            return nVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iL = ((l() + k()) * l()) % n();
            m();
            Object objA = a((SequenceScope) obj, (Continuation) obj2);
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return objA;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x005c  */
        /* JADX WARN: Code duplicated, block: B:12:0x0075 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0073 -> B:13:0x0076). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.q
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                int r1 = r6.p
                int r3 = r6.o
                java.lang.Object r4 = r6.r
                kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L76
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.r
                kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
                int r1 = l()
                int r3 = k()
                int r1 = r1 + r3
                int r3 = l()
                int r1 = r1 * r3
                int r3 = n()
                int r1 = r1 % r3
                m()
                int r1 = l()
                int r3 = k()
                int r1 = r1 + r3
                int r3 = l()
                int r1 = r1 * r3
                int r3 = n()
                int r1 = r1 % r3
                m()
                org.json.JSONArray r1 = r6.s
                int r1 = r1.length()
                r3 = 0
                r4 = r7
            L5a:
                if (r3 >= r1) goto L78
                org.json.JSONArray r7 = r6.s
                java.lang.String r7 = r7.getString(r3)
                java.lang.String r5 = "jsonArray.getString(i)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r5)
                r6.r = r4
                r6.o = r3
                r6.p = r1
                r6.q = r2
                java.lang.Object r7 = r4.yield(r7, r6)
                if (r7 != r0) goto L76
                return r0
            L76:
                int r3 = r3 + r2
                goto L5a
            L78:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.u0.n.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        b bVar = new b(null);
        int i2 = f;
        if ((i2 * (d + i2)) % e != 0) {
            f = 64;
            c = a();
        }
        b = (String) kotlinx.coroutines.i.f((CoroutineContext) null, bVar, 1, (Object) null);
    }

    private u0() {
    }

    public static int a() {
        return 81;
    }

    public static int b() {
        return 0;
    }

    public static int c() {
        return 1;
    }

    public static int d() {
        return 2;
    }

    public static final /* synthetic */ Object e(u0 u0Var, boolean z, Continuation continuation) {
        int iA = a();
        if ((iA * (d + iA)) % e != 0) {
            f = a();
            c = 80;
        }
        Object objG = u0Var.g(z, continuation);
        int i2 = f;
        if (((d + i2) * i2) % e != c) {
            f = 33;
            c = 78;
        }
        return objG;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final String f() throws InMobileFailedException {
        n0.d dVar = n0.u;
        int i2 = f;
        if (((d + i2) * i2) % e != c) {
            f = a();
            c = a();
        }
        wr0.h0 h0VarQ = dVar.a().q();
        int i3 = f;
        if ((i3 * (c() + i3)) % e != 0) {
            f = 88;
            c = 5;
        }
        String strS = h0VarQ.s("rootSigList");
        if (strS != null) {
            if (!(strS.length() == 0)) {
                return strS;
            }
        }
        throw new InMobileFailedException("MISSING_ROOT_SIGNATURES", "Root signature file is null or empty");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:57:0x0127  */
    /* JADX WARN: Code duplicated, block: B:70:0x015a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x0166 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    private final Object g(boolean z, Continuation<? super String> continuation) {
        d dVar;
        int i2;
        int i3;
        boolean z2;
        Ref.ObjectRef objectRef;
        String str;
        boolean zExists;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        boolean z3;
        String str2;
        Ref.ObjectRef objectRef4;
        h1 h1Var;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i4 = dVar.t;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dVar.t = i4 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
                i2 = f;
                i3 = d;
                if (((i2 + i3) * i2) % e != c) {
                    if ((i2 * (i3 + i2)) % d() != 0) {
                        f = a();
                        c = 43;
                    }
                    f = 73;
                    c = a();
                }
            }
        } else {
            dVar = new d(continuation);
            i2 = f;
            i3 = d;
            if (((i2 + i3) * i2) % e != c) {
                if ((i2 * (i3 + i2)) % d() != 0) {
                    f = a();
                    c = 43;
                }
                f = 73;
                c = a();
            }
        }
        Object obj = dVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = dVar.t;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr = {"getprop", "supolicy.loaded"};
            Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
            objectRef5.element = "";
            try {
                Result.Companion companion = Result.Companion;
                h1 h1Var2 = new h1(strArr, 50L, null, objectRef5);
                dVar.o = this;
                dVar.p = objectRef5;
                z2 = z;
                try {
                    dVar.q = z2;
                    dVar.t = 1;
                    if (kotlinx.coroutines.q0.g(h1Var2, dVar) != coroutine_suspended) {
                        objectRef = objectRef5;
                        Result.constructor-impl(Unit.INSTANCE);
                        str = (String) objectRef.element;
                        zExists = new File("sbin/supersu/suhide/suhide").exists();
                        if (!zExists) {
                            String[] strArr2 = {"pm", "list", "packages", "-e", "suhide"};
                            objectRef2 = new Ref.ObjectRef();
                            objectRef2.element = "";
                            h1Var = new h1(strArr2, 50L, null, objectRef2);
                            objectRef3 = objectRef2;
                            dVar.o = str;
                            dVar.p = objectRef3;
                            dVar.q = z2;
                            dVar.t = 2;
                            if (kotlinx.coroutines.q0.g(h1Var, dVar) != coroutine_suspended) {
                                z3 = z2;
                                str2 = str;
                                objectRef4 = objectRef3;
                                Result.constructor-impl(Unit.INSTANCE);
                                z2 = z3;
                                zExists = Intrinsics.areEqual(objectRef4.element, "eu.chainfire.suhide");
                                str = str2;
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    objectRef = objectRef5;
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                    str = (String) objectRef.element;
                    zExists = new File("sbin/supersu/suhide/suhide").exists();
                    if (!zExists) {
                        String[] strArr3 = {"pm", "list", "packages", "-e", "suhide"};
                        objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = "";
                        h1Var = new h1(strArr3, 50L, null, objectRef2);
                        objectRef3 = objectRef2;
                        dVar.o = str;
                        dVar.p = objectRef3;
                        dVar.q = z2;
                        dVar.t = 2;
                        if (kotlinx.coroutines.q0.g(h1Var, dVar) != coroutine_suspended) {
                            z3 = z2;
                            str2 = str;
                            objectRef4 = objectRef3;
                            Result.constructor-impl(Unit.INSTANCE);
                            z2 = z3;
                            zExists = Intrinsics.areEqual(objectRef4.element, "eu.chainfire.suhide");
                            str = str2;
                        }
                        return coroutine_suspended;
                    }
                    if (Intrinsics.areEqual(str, "1")) {
                    }
                    if (zExists) {
                        return "DEVICE_ROOTED_WITH_CLOAK";
                    }
                    return "DEVICE_ROOTED";
                }
            } catch (Throwable th2) {
                th = th2;
                z2 = z;
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            boolean z4 = dVar.q;
            objectRef = (Ref.ObjectRef) dVar.p;
            try {
                ResultKt.throwOnFailure(obj);
                z2 = z4;
                try {
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion3 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
                z2 = z4;
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                str = (String) objectRef.element;
                zExists = new File("sbin/supersu/suhide/suhide").exists();
                if (!zExists) {
                    String[] strArr4 = {"pm", "list", "packages", "-e", "suhide"};
                    objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = "";
                    try {
                        try {
                            h1Var = new h1(strArr4, 50L, null, objectRef2);
                            objectRef3 = objectRef2;
                            try {
                                dVar.o = str;
                                dVar.p = objectRef3;
                                dVar.q = z2;
                                dVar.t = 2;
                                if (kotlinx.coroutines.q0.g(h1Var, dVar) != coroutine_suspended) {
                                    z3 = z2;
                                    str2 = str;
                                    objectRef4 = objectRef3;
                                    Result.constructor-impl(Unit.INSTANCE);
                                    z2 = z3;
                                    zExists = Intrinsics.areEqual(objectRef4.element, "eu.chainfire.suhide");
                                    str = str2;
                                }
                                return coroutine_suspended;
                            } catch (Throwable th5) {
                                th = th5;
                                z3 = z2;
                                str2 = str;
                                objectRef4 = objectRef3;
                                Result.Companion companion5 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            objectRef3 = objectRef2;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        objectRef3 = objectRef2;
                    }
                }
                if (Intrinsics.areEqual(str, "1")) {
                }
                if (zExists) {
                    return "DEVICE_ROOTED_WITH_CLOAK";
                }
                return "DEVICE_ROOTED";
            }
            str = (String) objectRef.element;
            zExists = new File("sbin/supersu/suhide/suhide").exists();
            if (!zExists) {
                String[] strArr5 = {"pm", "list", "packages", "-e", "suhide"};
                objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "";
                h1Var = new h1(strArr5, 50L, null, objectRef2);
                objectRef3 = objectRef2;
                dVar.o = str;
                dVar.p = objectRef3;
                dVar.q = z2;
                dVar.t = 2;
                if (kotlinx.coroutines.q0.g(h1Var, dVar) != coroutine_suspended) {
                    z3 = z2;
                    str2 = str;
                    objectRef4 = objectRef3;
                    Result.constructor-impl(Unit.INSTANCE);
                    z2 = z3;
                    zExists = Intrinsics.areEqual(objectRef4.element, "eu.chainfire.suhide");
                    str = str2;
                }
                return coroutine_suspended;
            }
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3 = dVar.q;
            objectRef4 = (Ref.ObjectRef) dVar.p;
            str2 = (String) dVar.o;
            int iA = a();
            if ((iA * (d + iA)) % e != 0) {
                f = 26;
                c = a();
            }
            try {
                ResultKt.throwOnFailure(obj);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th8) {
                th = th8;
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            z2 = z3;
            zExists = Intrinsics.areEqual(objectRef4.element, "eu.chainfire.suhide");
            str = str2;
        }
        if (Intrinsics.areEqual(str, "1") && !z2) {
            return zExists ? "DEVICE_ROOTED_WITH_CLOAK" : "DEVICE_NOT_ROOTED";
        }
        if (zExists) {
            return "DEVICE_ROOTED_WITH_CLOAK";
        }
        return "DEVICE_ROOTED";
    }

    public static final /* synthetic */ Sequence h(u0 u0Var, JSONArray jSONArray) {
        int i2 = f;
        int i3 = d;
        int i4 = e;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = c;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                f = 56;
                c = a();
            }
            f = 66;
            c = a();
        }
        return u0Var.j(jSONArray);
    }

    private final Sequence<String> j(JSONArray jSONArray) {
        if (jSONArray != null) {
            return SequencesKt.sequence(new n(jSONArray, null));
        }
        Sequence<String> sequenceSequenceOf = SequencesKt.sequenceOf(new String[0]);
        int i2 = f;
        if (((d + i2) * i2) % e != b()) {
            f = a();
            c = a();
        }
        int i3 = f;
        if (((d + i3) * i3) % e != c) {
            f = 22;
            c = a();
        }
        return sequenceSequenceOf;
    }

    public static final /* synthetic */ Object k(u0 u0Var, boolean z, Collection collection, Continuation continuation) {
        int i2 = f;
        if (((d + i2) * i2) % d() != c) {
            f = 58;
            c = a();
        }
        int i3 = f;
        if ((i3 * (d + i3)) % e != 0) {
            f = a();
            c = a();
        }
        return u0Var.m(z, collection, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01a1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x0220  */
    /* JADX WARN: Code duplicated, block: B:79:0x0230 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:90:0x0266  */
    /* JADX WARN: Code duplicated, block: B:94:0x0273  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01d4 -> B:67:0x01da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x022e -> B:80:0x0231). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object m(boolean r20, java.util.Collection<java.lang.String> r21, kotlin.coroutines.Continuation<? super java.lang.Boolean> r22) {
        /*
            Method dump skipped, instruction units count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.u0.m(boolean, java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    private final List<String> n(Set<String> set) throws Exception {
        List<ResolveInfo> listQueryIntentActivities;
        try {
            PackageManager packageManager = (PackageManager) Class.forName(C0054.m34104720472047204720472("\u0013M3(\u00075JN*9<\u001a5F^tF\u00070LSAM", (char) (C0086.m394041504150415() ^ (-1960808825)), (char) (C0089.m4010415041504150415() ^ 326586953))).getMethod(C0054.m3450472047204720472("\"!1\u000e #,#*)\u0012'5)0/=", (char) (C0089.m4010415041504150415() ^ 326587033), (char) (C0088.m40004150415() ^ (-125442768)), (char) (C0089.m4010415041504150415() ^ 326586957)), null).invoke(n0.u.a().g(), null);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage((String) it.next());
                if (launchIntentForPackage != null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        PackageManager.ResolveInfoFlags resolveInfoFlagsOf = PackageManager.ResolveInfoFlags.of(65536L);
                        int i2 = f;
                        if ((i2 * (d + i2)) % e != 0) {
                            f = a();
                            c = 19;
                        }
                        listQueryIntentActivities = packageManager.queryIntentActivities(launchIntentForPackage, resolveInfoFlagsOf);
                    } else {
                        listQueryIntentActivities = packageManager.queryIntentActivities(launchIntentForPackage, 65536);
                    }
                    Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "if (Build.VERSION.SDK_IN…T_ONLY)\n                }");
                    if (!listQueryIntentActivities.isEmpty()) {
                        if (((f + c()) * f) % e != b()) {
                            f = 7;
                            c = a();
                        }
                        String str = listQueryIntentActivities.get(0).activityInfo.applicationInfo.packageName;
                        Intrinsics.checkNotNullExpressionValue(str, "packageName");
                        arrayList.add(str);
                    }
                }
            }
            return arrayList;
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        } catch (Exception e3) {
            throw e3;
        }
    }

    private final Sequence<JSONObject> o(JSONArray jSONArray) {
        int i2 = f;
        if (((d + i2) * i2) % e != c) {
            f = a();
            c = a();
        }
        k kVar = new k(jSONArray, null);
        int i3 = f;
        if ((i3 * (d + i3)) % e != 0) {
            f = 30;
            c = a();
        }
        return SequencesKt.sequence(kVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x029b A[Catch: Exception -> 0x02a3, TryCatch #3 {Exception -> 0x02a3, blocks: (B:97:0x0268, B:99:0x0293, B:102:0x029f, B:101:0x029b, B:92:0x0255, B:96:0x0266, B:31:0x00b1, B:32:0x00e4, B:34:0x00eb, B:36:0x00f7, B:38:0x00fd, B:40:0x0105, B:42:0x010d, B:43:0x0111, B:44:0x0115, B:48:0x0141, B:50:0x0173, B:51:0x0188, B:55:0x01aa, B:54:0x01a8, B:52:0x0192), top: B:113:0x00b1, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x022b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x022d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0230  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0232 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:19:0x0078, B:67:0x0202, B:70:0x0208, B:76:0x0228, B:88:0x024c, B:80:0x0232, B:83:0x023d, B:85:0x0241), top: B:107:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x023d A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:19:0x0078, B:67:0x0202, B:70:0x0208, B:76:0x0228, B:88:0x024c, B:80:0x0232, B:83:0x023d, B:85:0x0241), top: B:107:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0241 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:19:0x0078, B:67:0x0202, B:70:0x0208, B:76:0x0228, B:88:0x024c, B:80:0x0232, B:83:0x023d, B:85:0x0241), top: B:107:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0263  */
    /* JADX WARN: Code duplicated, block: B:95:0x0264  */
    /* JADX WARN: Code duplicated, block: B:99:0x0293 A[Catch: Exception -> 0x02a3, TryCatch #3 {Exception -> 0x02a3, blocks: (B:97:0x0268, B:99:0x0293, B:102:0x029f, B:101:0x029b, B:92:0x0255, B:96:0x0266, B:31:0x00b1, B:32:0x00e4, B:34:0x00eb, B:36:0x00f7, B:38:0x00fd, B:40:0x0105, B:42:0x010d, B:43:0x0111, B:44:0x0115, B:48:0x0141, B:50:0x0173, B:51:0x0188, B:55:0x01aa, B:54:0x01a8, B:52:0x0192), top: B:113:0x00b1, inners: #1 }] */
    @Nullable
    public final Object i(boolean z, @NotNull Continuation<? super RootLog> continuation) throws InMobileException {
        g gVar;
        List<String> list;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        boolean z2;
        List<String> list2;
        List list3;
        List listEmptyList;
        Object obj;
        String str;
        u0 u0Var = this;
        String str2 = "TAMPER_DETECTED";
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.w = i2 - Integer.MIN_VALUE;
            } else {
                gVar = u0Var.new g(continuation);
            }
        } else {
            gVar = u0Var.new g(continuation);
        }
        Object obj2 = gVar.u;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.w;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            try {
                JSONArray jSONArray = new JSONObject(u0Var.f()).getJSONArray("entry");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                JSONArray jSONArray2 = jSONArray.getJSONObject(0).getJSONArray("su");
                Intrinsics.checkNotNullExpressionValue(jSONArray2, "jsonArray.getJSONObject(…      .getJSONArray(\"su\")");
                Iterator it = SequencesKt.flatMap(u0Var.o(jSONArray2), a.l).iterator();
                while (true) {
                    list = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    String str3 = (String) it.next();
                    if (!StringsKt.startsWith$default(str3, "/", false, 2, (Object) null)) {
                        linkedHashSet2.add(str3);
                    } else if (!Intrinsics.areEqual(str3, "/") && !StringsKt.startsWith$default(str3, "//", false, 2, (Object) null) && str3.length() < 32) {
                        linkedHashSet.add(str3);
                    }
                }
                JSONArray jSONArray3 = jSONArray.getJSONObject(1).getJSONArray("hiders");
                Intrinsics.checkNotNullExpressionValue(jSONArray3, "jsonArray.getJSONObject(…  .getJSONArray(\"hiders\")");
                Sequence<JSONObject> sequenceO = u0Var.o(jSONArray3);
                int i4 = f;
                if (((d + i4) * i4) % d() != c) {
                    f = a();
                    c = 65;
                }
                Set<String> set = SequencesKt.toSet(SequencesKt.flatMap(sequenceO, e.l));
                JSONArray jSONArray4 = jSONArray.getJSONObject(2).getJSONArray("related_apps");
                Intrinsics.checkNotNullExpressionValue(jSONArray4, "jsonArray.getJSONObject(…JSONArray(\"related_apps\")");
                linkedHashSet2.addAll(SequencesKt.toSet(SequencesKt.flatMap(u0Var.o(jSONArray4), j.l)));
                if (linkedHashSet.isEmpty()) {
                    CollectionsKt.addAll(linkedHashSet, new String[]{"su", "daemonsu", "amphoras", "sugote", "rh007", "suhappy", "supolicy"});
                }
                Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
                try {
                    objectRef7.element = u0Var.n(linkedHashSet2);
                    List<String> listN = u0Var.n(set);
                    ((List) objectRef7.element).addAll(listN);
                    list = listN;
                } catch (Exception unused) {
                    objectRef7.element = null;
                }
                objectRef = new Ref.ObjectRef();
                int i5 = f;
                if (((d + i5) * i5) % e != c) {
                    f = a();
                    c = a();
                }
                try {
                    gVar.o = u0Var;
                    gVar.p = objectRef6;
                    gVar.q = objectRef7;
                    gVar.r = list;
                    gVar.s = objectRef;
                    gVar.w = 1;
                    Object objM = u0Var.m(z, linkedHashSet, gVar);
                    if (objM != coroutine_suspended) {
                        objectRef5 = objectRef6;
                        obj2 = objM;
                        objectRef4 = objectRef7;
                    }
                    return coroutine_suspended;
                } catch (Exception e2) {
                    e = e2;
                    objectRef2 = objectRef6;
                    objectRef3 = objectRef;
                    objectRef4 = objectRef7;
                    objectRef3.element = "COMPROMISED";
                    if (!Intrinsics.areEqual("TAMPER_DETECTED", e.getLocalizedMessage())) {
                        str2 = "INTERNAL_ERROR";
                    }
                    objectRef2.element = str2;
                }
            } catch (Exception e3) {
                throw new InMobileException("SIGFILE_CORRUPT", "Root signature file is corrupt: " + e3.getMessage(), (InMobileException.θθππθθθ) null, 4, (DefaultConstructorMarker) null);
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = gVar.t;
                Object obj3 = gVar.s;
                int i6 = f;
                if (((d + i6) * i6) % d() != c) {
                    int i7 = f;
                    if ((i7 * (d + i7)) % e != 0) {
                        f = a();
                        c = a();
                    }
                    f = 98;
                    c = a();
                }
                objectRef = (Ref.ObjectRef) obj3;
                objectRef3 = (Ref.ObjectRef) gVar.r;
                list2 = (List) gVar.q;
                objectRef4 = (Ref.ObjectRef) gVar.p;
                objectRef2 = (Ref.ObjectRef) gVar.o;
                try {
                    ResultKt.throwOnFailure(obj2);
                    objectRef.element = obj2;
                    if (!z2 && list2 != null && !list2.isEmpty()) {
                        int i8 = f;
                        if ((i8 * (d + i8)) % e != 0) {
                            f = a();
                            c = 69;
                        }
                        str = "DEVICE_ROOTED_WITH_CLOAK";
                    } else if (z2) {
                        str = "DEVICE_ROOTED";
                    } else {
                        if (list2 != null || list2.isEmpty()) {
                            obj = objectRef4.element;
                            if (obj != null && !((Collection) obj).isEmpty()) {
                                str = "ROOT_APPLICATIONS_INSTALLED";
                            }
                            objectRef2.element = "NO_ERROR";
                            RootLog rootLog = new RootLog("5.0.1", "5.0.1", n0.u.a().q().e("rootSigListVersion", ""));
                            rootLog.setRootStatus$sse_stNormalRelease((String) objectRef3.element);
                            rootLog.setRootReasonCode$sse_stNormalRelease((String) objectRef2.element);
                            list3 = (List) objectRef4.element;
                            if (list3 != null || (listEmptyList = CollectionsKt.toList(list3)) == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            rootLog.setRootList$sse_stNormalRelease(listEmptyList);
                            return rootLog;
                        }
                        str = "ROOT_CLOAKER_DETECTED";
                    }
                    objectRef3.element = str;
                    objectRef2.element = "NO_ERROR";
                } catch (Exception e4) {
                    e = e4;
                    objectRef3.element = "COMPROMISED";
                    if (!Intrinsics.areEqual("TAMPER_DETECTED", e.getLocalizedMessage())) {
                        str2 = "INTERNAL_ERROR";
                    }
                    objectRef2.element = str2;
                }
                RootLog rootLog2 = new RootLog("5.0.1", "5.0.1", n0.u.a().q().e("rootSigListVersion", ""));
                rootLog2.setRootStatus$sse_stNormalRelease((String) objectRef3.element);
                rootLog2.setRootReasonCode$sse_stNormalRelease((String) objectRef2.element);
                list3 = (List) objectRef4.element;
                if (list3 != null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                rootLog2.setRootList$sse_stNormalRelease(listEmptyList);
                return rootLog2;
            }
            objectRef = (Ref.ObjectRef) gVar.s;
            List<String> list4 = (List) gVar.r;
            objectRef4 = (Ref.ObjectRef) gVar.q;
            objectRef5 = (Ref.ObjectRef) gVar.p;
            u0 u0Var2 = (u0) gVar.o;
            try {
                ResultKt.throwOnFailure(obj2);
                list = list4;
                u0Var = u0Var2;
            } catch (Exception e5) {
                e = e5;
                objectRef3 = objectRef;
                objectRef2 = objectRef5;
                objectRef3.element = "COMPROMISED";
                if (!Intrinsics.areEqual("TAMPER_DETECTED", e.getLocalizedMessage())) {
                    str2 = "INTERNAL_ERROR";
                }
                objectRef2.element = str2;
            }
        }
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        gVar.o = objectRef5;
        gVar.p = objectRef4;
        gVar.q = list;
        gVar.r = objectRef;
        gVar.s = objectRef;
        gVar.t = zBooleanValue;
        gVar.w = 2;
        Object objG = u0Var.g(zBooleanValue, gVar);
        if (objG != coroutine_suspended) {
            obj2 = objG;
            z2 = zBooleanValue;
            objectRef3 = objectRef;
            objectRef2 = objectRef5;
            list2 = list;
            objectRef.element = obj2;
            if (!z2) {
                if (z2) {
                    str = "DEVICE_ROOTED";
                } else if (list2 != null) {
                    obj = objectRef4.element;
                    if (obj != null) {
                        str = "ROOT_APPLICATIONS_INSTALLED";
                    }
                } else {
                    obj = objectRef4.element;
                    if (obj != null) {
                        str = "ROOT_APPLICATIONS_INSTALLED";
                    }
                }
                objectRef3.element = str;
            } else {
                if (z2) {
                    str = "DEVICE_ROOTED";
                } else if (list2 != null) {
                    obj = objectRef4.element;
                    if (obj != null) {
                        str = "ROOT_APPLICATIONS_INSTALLED";
                    }
                } else {
                    obj = objectRef4.element;
                    if (obj != null) {
                        str = "ROOT_APPLICATIONS_INSTALLED";
                    }
                }
                objectRef3.element = str;
            }
            objectRef2.element = "NO_ERROR";
            RootLog rootLog3 = new RootLog("5.0.1", "5.0.1", n0.u.a().q().e("rootSigListVersion", ""));
            rootLog3.setRootStatus$sse_stNormalRelease((String) objectRef3.element);
            rootLog3.setRootReasonCode$sse_stNormalRelease((String) objectRef2.element);
            list3 = (List) objectRef4.element;
            if (list3 != null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            rootLog3.setRootList$sse_stNormalRelease(listEmptyList);
            return rootLog3;
        }
        return coroutine_suspended;
    }

    @NotNull
    public final String l() {
        String str = b;
        if (((a() + d) * a()) % e != c) {
            int i2 = f;
            if (((d + i2) * i2) % d() != c) {
                f = a();
                c = 2;
            }
            c = a();
        }
        return str;
    }
}
