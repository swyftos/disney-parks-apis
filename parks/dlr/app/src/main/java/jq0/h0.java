package jq0;

import android.content.SharedPreferences;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010\u001fJ\u0017\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b#\u0010\u001fJ+\u0010$\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b&\u0010\u0012J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J%\u0010+\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u001a¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b-\u0010.J\u001d\u0010/\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b/\u0010.J%\u00100\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b4\u00105R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u00108R\u0018\u00109\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010=R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010A\u001a\u0004\bB\u0010C\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006D"}, d2 = {"Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "", "Lkotlinx/coroutines/p0;", "scope", "Lcom/inmobile/sse/core/crypto/ICrypto;", "crypto", "Landroid/content/SharedPreferences;", "sharedPrefs", "", "secureStores", "<init>", "(Lkotlinx/coroutines/p0;Lcom/inmobile/sse/core/crypto/ICrypto;Landroid/content/SharedPreferences;Ljava/util/List;)V", "Lcom/inmobile/sse/core/storage/ColorBoxes;", "colorBox", "", "clear", "(Lcom/inmobile/sse/core/storage/ColorBoxes;)V", "destroy", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "key", "", "exists", "(Lcom/inmobile/sse/core/storage/ColorBoxes;Ljava/lang/String;)Z", "getBox", "(Lcom/inmobile/sse/core/storage/ColorBoxes;)Landroid/content/SharedPreferences;", "", OrionDeepLinkConstants.PAM_DEFAULT, "getBytes", "(Lcom/inmobile/sse/core/storage/ColorBoxes;Ljava/lang/String;[B)[B", "getChecksumKey", "(Ljava/lang/String;)Ljava/lang/String;", "getPlainText", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getShaKey", "getSigfile", "getString", "(Lcom/inmobile/sse/core/storage/ColorBoxes;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "initialize", "Lkotlinx/coroutines/f2;", "launchInitJob", "()Lkotlinx/coroutines/f2;", ServicesConstants.VALUE, "putBytes", "(Lcom/inmobile/sse/core/storage/ColorBoxes;Ljava/lang/String;[B)V", "putPlainText", "(Ljava/lang/String;Ljava/lang/String;)V", "putSigfile", "putString", "(Lcom/inmobile/sse/core/storage/ColorBoxes;Ljava/lang/String;Ljava/lang/String;)V", "remove", "(Lcom/inmobile/sse/core/storage/ColorBoxes;Ljava/lang/String;)V", "removePlainText", "(Ljava/lang/String;)V", "Lcom/inmobile/sse/core/crypto/ICrypto;", "getCrypto", "()Lcom/inmobile/sse/core/crypto/ICrypto;", "initJob", "Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/p0;", "getScope", "()Lkotlinx/coroutines/p0;", "Ljava/util/List;", "getSecureStores", "()Ljava/util/List;", "Landroid/content/SharedPreferences;", "getSharedPrefs", "()Landroid/content/SharedPreferences;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSecurePreferencesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecurePreferencesImpl.kt\ncom/inmobile/sse/core/storage/SecurePreferencesImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,179:1\n1#2:180\n13579#3,2:181\n*S KotlinDebug\n*F\n+ 1 SecurePreferencesImpl.kt\ncom/inmobile/sse/core/storage/SecurePreferencesImpl\n*L\n158#1:181,2\n*E\n"})
public final class h0 {
    public static int f = 80;
    public static int g = 1;
    public static int h = 0;
    public static int i = 2;

    @NotNull
    private final kotlinx.coroutines.p0 a;

    @NotNull
    private final i0 b;

    @NotNull
    private final SharedPreferences c;

    @NotNull
    private final List<SharedPreferences> d;

    @Nullable
    private volatile f2 e;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.storage.SecurePreferencesImpl", f = "SecurePreferencesImpl.kt", i = {0}, l = {154}, m = "destroy", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public Object o;
        public /* synthetic */ Object p;
        public int r;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public static int k() {
            return 2;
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
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            h0 h0Var = h0.this;
            if (((n() + m()) * n()) % k() != l()) {
                int iN = ((n() + m()) * n()) % k();
                l();
                int iN2 = n();
                int iM = (iN2 * (m() + iN2)) % k();
            }
            return h0Var.d(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.storage.SecurePreferencesImpl$launchInitJob$1", f = "SecurePreferencesImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 94;
        }

        public static int n() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            b bVar = h0.this.new b(continuation);
            int iM = m();
            int iN = n();
            int iM2 = m();
            int iN2 = (iM2 * (n() + iM2)) % l();
            int iM3 = (iM + iN) * m();
            int iM4 = ((m() + n()) * m()) % l();
            k();
            int iL = iM3 % l();
            k();
            return bVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM = ((m() + n()) * m()) % l();
            k();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM2 = m();
                int iN = (iM2 * (n() + iM2)) % l();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            d0[] d0VarArrValues = d0.values();
            int length = d0VarArrValues.length;
            int i = 0;
            while (i < length) {
                h0.this.i().g(d0VarArrValues[i].m131104670467());
                i++;
                while (true) {
                    try {
                        int[] iArr = new int[-1];
                    } catch (Exception unused) {
                    }
                }
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            b bVarCreate = create(p0Var, continuation);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = m();
                if ((iM * (n() + iM)) % l() != 0) {
                    int iM2 = m();
                    int iN = (iM2 * (n() + iM2)) % l();
                }
            }
            return bVarCreate.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h0(@NotNull kotlinx.coroutines.p0 p0Var, @NotNull i0 i0Var, @NotNull SharedPreferences sharedPreferences, @NotNull List<? extends SharedPreferences> list) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(i0Var, "crypto");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPrefs");
        Intrinsics.checkNotNullParameter(list, "secureStores");
        this.a = p0Var;
        this.b = i0Var;
        this.c = sharedPreferences;
        this.d = list;
        this.e = w();
    }

    public static int a() {
        return 1;
    }

    public static int b() {
        return 0;
    }

    public static /* synthetic */ String h(h0 h0Var, d0 d0Var, String str, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            int i3 = f;
            if ((i3 * (g + i3)) % y() != 0) {
                f = 4;
                h = x();
            }
            str2 = null;
        }
        return h0Var.m(d0Var, str, str2);
    }

    private final SharedPreferences k(d0 d0Var) {
        int i2 = f;
        if (((g + i2) * i2) % i != h) {
            int iX = x();
            f = iX;
            if ((iX * (g + iX)) % i != 0) {
                f = 2;
                h = x();
            }
            h = x();
        }
        return this.d.get(d0Var.ordinal());
    }

    public static /* synthetic */ String n(h0 h0Var, String str, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            int iX = x();
            if ((iX * (g + iX)) % i != 0) {
                f = 37;
                h = 66;
            }
            str2 = null;
        }
        int iA = f + a();
        int i3 = f;
        int i4 = i;
        int i5 = (iA * i3) % i4;
        int i6 = h;
        if ((i3 * (g + i3)) % i4 != 0) {
            f = 76;
            h = 57;
        }
        if (i5 != i6) {
            f = 51;
            h = 65;
        }
        return h0Var.e(str, str2);
    }

    private final String p(String str) {
        try {
            throw null;
        } catch (Exception unused) {
            f = x();
            String str2 = "fa3ec31b-1426-4a83-b452-60df3ccb83cd" + str;
            int i2 = f;
            if (((g + i2) * i2) % i != h) {
                f = 45;
                h = x();
                if (((x() + g) * x()) % y() != h) {
                    f = 75;
                    h = 43;
                }
            }
            return i1.j(str2);
        }
    }

    public static /* synthetic */ byte[] q(h0 h0Var, d0 d0Var, String str, byte[] bArr, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            bArr = null;
        }
        int iX = x();
        int i3 = g;
        if ((iX * (iX + i3)) % i != 0) {
            int i4 = f;
            if (((i3 + i4) * i4) % y() != h) {
                f = x();
                h = 69;
            }
            f = 98;
            h = x();
        }
        return h0Var.f(d0Var, str, bArr);
    }

    private final String t(String str) {
        int i2 = f;
        if (((g + i2) * i2) % i != h) {
            f = x();
            h = 15;
        }
        int i3 = f;
        if (((g + i3) * i3) % i != h) {
            f = x();
            h = 89;
        }
        String strH = i1.h("68d8cd61-9609-4ec6-b8f7-9cfded8b47df" + str);
        int i4 = f;
        if ((i4 * (a() + i4)) % i != 0) {
            f = 27;
            h = x();
        }
        return strH;
    }

    private final f2 w() {
        kotlinx.coroutines.p0 p0Var = this.a;
        p2 p2VarC = kotlinx.coroutines.g1.c();
        b bVar = new b(null);
        int iA = f + a();
        int i2 = f;
        int i3 = iA * i2;
        if ((i2 * (g + i2)) % y() != 0) {
            f = x();
            h = x();
        }
        if (i3 % i != b()) {
            f = 80;
            h = 99;
        }
        int i4 = f;
        if (((g + i4) * i4) % y() != h) {
            f = 94;
            h = 50;
        }
        return kotlinx.coroutines.i.d(p0Var, p2VarC, (kotlinx.coroutines.r0) null, bVar, 2, (Object) null);
    }

    public static int x() {
        return 28;
    }

    public static int y() {
        return 2;
    }

    @Nullable
    public final Object c(@NotNull Continuation<? super Unit> continuation) {
        f2 f2Var = this.e;
        if (f2Var != null) {
            Object objJoin = f2Var.join(continuation);
            return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
        }
        f2 f2VarW = w();
        if (((x() + g) * x()) % i != b()) {
            f = x();
            h = x();
        }
        this.e = f2VarW;
        int i2 = f;
        if ((i2 * (g + i2)) % i != 0) {
            f = 25;
            int iX = x();
            h = iX;
            int i3 = f;
            if (((g + i3) * i3) % i != iX) {
                f = x();
                h = 80;
            }
        }
        Object objJoin2 = f2VarW.join(continuation);
        return objJoin2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin2 : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object d(@NotNull Continuation<? super Unit> continuation) {
        a aVar;
        Object obj;
        Iterator<SharedPreferences> it;
        int i2;
        int i3;
        int i4;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i5 = aVar.r;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                aVar.r = i5 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = aVar.r;
        try {
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj2);
                f2 f2Var = this.e;
                if (f2Var != null) {
                    int iX = x();
                    if ((iX * (g + iX)) % i != 0) {
                        f = 37;
                        h = 1;
                    }
                    Result.Companion companion = Result.Companion;
                    aVar.o = this;
                    aVar.r = 1;
                    if (i2.g(f2Var, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                it = this.d.iterator();
                while (it.hasNext()) {
                    it.next().edit().clear().apply();
                    i4 = f;
                    if (((g + i4) * i4) % i != h) {
                        f = x();
                        h = x();
                    }
                }
                for (d0 d0Var : d0.values()) {
                    this.b.i(d0Var.m131104670467());
                    i3 = f;
                    if ((i3 * (g + i3)) % i != 0) {
                        f = 97;
                        h = x();
                    }
                }
                this.c.edit().clear().apply();
                this.e = null;
                return Unit.INSTANCE;
            }
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (h0) aVar.o;
            ResultKt.throwOnFailure(obj2);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            rrdmyaixwdidvtq.v0.b(th2);
        }
        Result.box-impl(obj);
        it = this.d.iterator();
        while (it.hasNext()) {
            it.next().edit().clear().apply();
            i4 = f;
            if (((g + i4) * i4) % i != h) {
                f = x();
                h = x();
            }
        }
        while (i2 < r0) {
            this.b.i(d0Var.m131104670467());
            i3 = f;
            if ((i3 * (g + i3)) % i != 0) {
                f = 97;
                h = x();
            }
        }
        this.c.edit().clear().apply();
        this.e = null;
        return Unit.INSTANCE;
    }

    @Nullable
    public final String e(@NotNull String str, @Nullable String str2) {
        if (((f + a()) * f) % i != h) {
            int iX = x();
            f = iX;
            h = 85;
            if (((g + iX) * iX) % y() != h) {
                f = x();
                h = x();
            }
        }
        Intrinsics.checkNotNullParameter(str, "key");
        return this.c.getString(str, str2);
    }

    @Nullable
    public final byte[] f(@NotNull d0 d0Var, @NotNull String str, @Nullable byte[] bArr) {
        Intrinsics.checkNotNullParameter(d0Var, "colorBox");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            SharedPreferences sharedPreferencesK = k(d0Var);
            if (((x() + g) * x()) % i != h) {
                f = x();
                h = 5;
            }
            String string = sharedPreferencesK.getString(i1.j(str), null);
            if (string != null) {
                byte[] bArrA = this.b.a(d0Var.m131104670467(), i1.i(string));
                int i2 = f;
                if ((i2 * (g + i2)) % i != 0) {
                    f = x();
                    h = 57;
                }
                if (bArrA != null) {
                    return bArrA;
                }
            }
            return bArr;
        } catch (Exception e) {
            rrdmyaixwdidvtq.t0.c(e);
            return bArr;
        }
    }

    public final void g(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        int i2 = f;
        if ((i2 * (g + i2)) % i != 0) {
            f = 96;
            h = 66;
        }
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.VALUE);
        String strE = i1.e(str2);
        u(d0.f10041C041C, t(str), i1.h(strE));
        r(p(str), strE);
    }

    @NotNull
    public final i0 i() {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f = x();
                while (true) {
                    try {
                        int[] iArr2 = new int[-1];
                    } catch (Exception unused2) {
                        f = x();
                        if (((f + g) * f) % i != b()) {
                            f = x();
                            h = 18;
                        }
                        i0 i0Var = this.b;
                        int i2 = f;
                        if (((g + i2) * i2) % i != h) {
                            f = 66;
                            h = x();
                        }
                        return i0Var;
                    }
                }
            }
        }
    }

    public final void j(@NotNull d0 d0Var, @NotNull String str) {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f = x();
                int i2 = 3;
                while (true) {
                    try {
                        i2 /= 0;
                    } catch (Exception unused2) {
                        f = 81;
                        while (true) {
                            try {
                                i2 /= 0;
                            } catch (Exception unused3) {
                                f = x();
                                Intrinsics.checkNotNullParameter(d0Var, "colorBox");
                                Intrinsics.checkNotNullParameter(str, "key");
                                SharedPreferences sharedPreferencesK = k(d0Var);
                                if (((f + g) * f) % i != h) {
                                    int iX = x();
                                    if (((f + a()) * f) % y() != h) {
                                        f = x();
                                        h = x();
                                    }
                                    f = iX;
                                    h = x();
                                }
                                sharedPreferencesK.edit().remove(i1.j(str)).apply();
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void l(@NotNull d0 d0Var, @NotNull String str, @NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(d0Var, "colorBox");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(bArr, ServicesConstants.VALUE);
        try {
            k(d0Var).edit().putString(i1.j(str), f1.e(this.b.f(d0Var.m131104670467(), bArr))).apply();
            if (((f + a()) * f) % i != h) {
                f = x();
                h = 56;
            }
            int i2 = f;
            if ((i2 * (a() + i2)) % i != 0) {
                f = x();
                h = x();
            }
        } catch (Exception e) {
            rrdmyaixwdidvtq.t0.c(e);
            int i3 = f;
            if (((g + i3) * i3) % y() != h) {
                f = 98;
                h = 32;
            }
        }
    }

    @Nullable
    public final String m(@NotNull d0 d0Var, @NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(d0Var, "colorBox");
        Intrinsics.checkNotNullParameter(str, "key");
        int i2 = f;
        if (((g + i2) * i2) % i != h) {
            f = x();
            h = 51;
        }
        try {
            String string = k(d0Var).getString(i1.j(str), null);
            if (string == null) {
                return str2;
            }
            int i3 = f;
            if ((i3 * (g + i3)) % i != 0) {
                f = 99;
                h = x();
            }
            String str3 = new String(this.b.a(d0Var.m131104670467(), i1.i(string)), Charsets.UTF_8);
            int i4 = f;
            if (((g + i4) * i4) % i != h) {
                f = x();
                h = 14;
            }
            return str3;
        } catch (Exception e) {
            rrdmyaixwdidvtq.t0.c(e);
            return str2;
        }
    }

    public final void o(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        SharedPreferences.Editor editorRemove = this.c.edit().remove(str);
        int i2 = f;
        if (((g + i2) * i2) % i != h) {
            f = x();
            h = x();
        }
        editorRemove.apply();
        int i3 = f;
        if ((i3 * (g + i3)) % y() != 0) {
            f = 69;
            if (((g + 69) * 69) % i != h) {
                f = x();
                h = x();
            }
            h = 99;
        }
    }

    public final void r(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.VALUE);
        try {
            throw null;
        } catch (Exception unused) {
            f = 8;
            this.c.edit().putString(str, str2).apply();
            try {
                throw null;
            } catch (Exception unused2) {
                f = 99;
                if ((99 * (g + 99)) % i != 0) {
                    f = 82;
                    h = x();
                }
                try {
                    throw null;
                } catch (Exception unused3) {
                    f = 80;
                    while (true) {
                        try {
                            int[] iArr = new int[-1];
                        } catch (Exception unused4) {
                            f = x();
                            return;
                        }
                    }
                }
            }
        }
    }

    @Nullable
    public final String s(@NotNull String str) {
        int i2 = f;
        if (((g + i2) * i2) % i != h) {
            f = 82;
            h = 38;
        }
        Intrinsics.checkNotNullParameter(str, "key");
        String strH = h(this, d0.f10041C041C, t(str), null, 4, null);
        String strN = n(this, p(str), null, 2, null);
        if (strH != null) {
            int iX = x();
            if ((iX * (g + iX)) % i != 0) {
                f = 13;
                h = x();
            }
            if (strN != null) {
                boolean zAreEqual = Intrinsics.areEqual(strH, i1.h(strN));
                int i3 = f;
                if ((i3 * (g + i3)) % y() != 0) {
                    f = 44;
                    h = 29;
                }
                if (zAreEqual) {
                    return new String(i1.i(strN), Charsets.UTF_8);
                }
                return null;
            }
        }
        return null;
    }

    public final void u(@NotNull d0 d0Var, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(d0Var, "colorBox");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.VALUE);
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        try {
            i0 i0Var = this.b;
            int i2 = f;
            int i3 = g;
            int i4 = (i2 + i3) * i2;
            int i5 = i2 * (i3 + i2);
            int i6 = i;
            if (i5 % i6 != 0) {
                f = 6;
                h = 20;
            }
            if (i4 % i6 != h) {
                f = x();
                h = x();
            }
            k(d0Var).edit().putString(i1.j(str), f1.e(i0Var.f(d0Var.m131104670467(), bytes))).apply();
            int i7 = f;
            if (((g + i7) * i7) % y() != h) {
                f = x();
                h = x();
            }
        } catch (Exception e) {
            rrdmyaixwdidvtq.t0.c(e);
        }
    }

    public final boolean v(@NotNull d0 d0Var, @NotNull String str) {
        int i2 = f;
        if ((i2 * (g + i2)) % i != 0) {
            f = x();
            h = 24;
            int iX = x();
            if ((iX * (a() + iX)) % i != 0) {
                f = x();
                h = 9;
            }
        }
        Intrinsics.checkNotNullParameter(d0Var, "colorBox");
        Intrinsics.checkNotNullParameter(str, "key");
        return k(d0Var).contains(i1.j(str));
    }
}
