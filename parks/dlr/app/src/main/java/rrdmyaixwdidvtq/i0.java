package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.PackageManager;
import com.inmobile.SDKLicenseException;
import com.inmobile.SdkNotRegisteredException;
import com.inmobile.uba.Uba;
import com.inmobile.uba.UbaUrlNotSetException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/inmobile/uba/UbaProvider;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "init$sse_stNormalRelease", "(Landroid/content/Context;)V", "init", "Lcom/inmobile/uba/Uba;", "getInstance", "()Lcom/inmobile/uba/Uba;", "getInstance$annotations", "instance", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class i0 {

    @NotNull
    public static final i0 a = new i0();
    public static int b = 90;
    public static int c = 0;
    public static int d = 1;
    public static int e = 2;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.uba.UbaProvider$init$hasUba$1", f = "UbaProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Boolean>, Object> {
        public int o;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 92;
        }

        public static int n() {
            return 1;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            a aVar = new a(continuation);
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0068 c0068B = n0.u.a().b();
            if (((m() + n()) * m()) % l() != k()) {
                int iM = ((m() + n()) * m()) % l();
                k();
            }
            return Boxing.boxBoolean(c0068B.k(jq0.k0.f16042B, false));
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Boolean> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        int i = b;
        if ((i * (d + i)) % b() != 0) {
            b = a();
            c = a();
        }
    }

    private i0() {
    }

    public static int a() {
        return 84;
    }

    public static int b() {
        return 2;
    }

    public static int c() {
        return 0;
    }

    @Nullable
    public static final Uba e() {
        int i = b;
        int i2 = d;
        int i3 = i + i2;
        if (((i2 + i) * i) % e != c()) {
            b = 46;
            c = 26;
        }
        if ((i3 * b) % e != c) {
            b = a();
            c = 41;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.SDKLicenseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.SdkNotRegisteredException */
    public final void d(@Nullable Context context) throws SDKLicenseException, SdkNotRegisteredException, PackageManager.NameNotFoundException, UbaUrlNotSetException {
        n0.d dVar = n0.u;
        int i = b;
        if (((d + i) * i) % e != c) {
            b = 55;
            c = 22;
        }
        if (!dVar.a().i().b()) {
            throw new SdkNotRegisteredException("INMOBILE_SDK_NOT_REGISTERED", "Device is not registered. Please ensure InMobile is registered before using Uba.");
        }
        if (((Boolean) kotlinx.coroutines.i.f((CoroutineContext) null, new a(null), 1, (Object) null)).booleanValue()) {
            return;
        }
        SDKLicenseException sDKLicenseException = new SDKLicenseException("SDK_LICENSE: UBA_NOT_PROVISIONED", "Uba is not provisioned for the SDK");
        int i2 = b;
        if ((i2 * (d + i2)) % b() == 0) {
            throw sDKLicenseException;
        }
        b = a();
        c = 99;
        throw sDKLicenseException;
    }
}
