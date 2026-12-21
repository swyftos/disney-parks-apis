package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.PackageManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππππππζ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\b\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/inmobile/uba/UbaProvider;", "", "()V", "instance", "Lcom/inmobile/uba/Uba;", "getInstance$annotations", "getInstance", "()Lcom/inmobile/uba/Uba;", "init", "", "context", "Landroid/content/Context;", "init$sse_stNormalRelease", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0323 {

    /* JADX INFO: renamed from: П041FП041F041F041FП, reason: contains not printable characters */
    public static final C0323 f1280041F041F041F041F = new C0323();

    /* JADX INFO: renamed from: Ѧ04660466ѦѦ0466Ѧ, reason: contains not printable characters */
    public static int f1281046604660466 = 90;

    /* JADX INFO: renamed from: Ѧ0466Ѧ0466Ѧ0466Ѧ, reason: contains not printable characters */
    public static int f1282046604660466 = 1;

    /* JADX INFO: renamed from: ѦѦ04660466Ѧ0466Ѧ, reason: contains not printable characters */
    public static int f1283046604660466 = 2;

    /* JADX INFO: renamed from: ѦѦѦ0466Ѧ0466Ѧ, reason: contains not printable characters */
    public static int f128404660466;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ππππππζ$πζππππζ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.uba.UbaProvider$init$hasUba$1", f = "UbaProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0324 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: ПП041F041F041F041FП, reason: contains not printable characters */
        public int f1285041F041F041F041F;

        public C0324(Continuation<? super C0324> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: Ѧ04660466Ѧ04660466Ѧ, reason: contains not printable characters */
        public static int m31580466046604660466() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѧ0466Ѧ046604660466Ѧ, reason: contains not printable characters */
        public static int m31590466046604660466() {
            return 2;
        }

        /* JADX INFO: renamed from: ѦѦ0466Ѧ04660466Ѧ, reason: contains not printable characters */
        public static int m3160046604660466() {
            return 92;
        }

        /* JADX INFO: renamed from: ѦѦѦ046604660466Ѧ, reason: contains not printable characters */
        public static int m3161046604660466() {
            return 1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM3160046604660466 = ((m3160046604660466() + m3161046604660466()) * m3160046604660466()) % m31590466046604660466();
            m31580466046604660466();
            C0324 c0324 = new C0324(continuation);
            int iM3160046604660467 = ((m3160046604660466() + m3161046604660466()) * m3160046604660466()) % m31590466046604660466();
            m31580466046604660466();
            return c0324;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM3160046604660466 = ((m3160046604660466() + m3161046604660466()) * m3160046604660466()) % m31590466046604660466();
            m31580466046604660466();
            int iM3160046604660467 = ((m3160046604660466() + m3161046604660466()) * m3160046604660466()) % m31590466046604660466();
            m31580466046604660466();
            return m3162047204720472((CoroutineScope) obj, (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1285041F041F041F041F != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M328704070407040704070407 = C0351.f1424044A044A044A044A.m3309040704070407().m328704070407040704070407();
            if (((m3160046604660466() + m3161046604660466()) * m3160046604660466()) % m31590466046604660466() != m31580466046604660466()) {
                int iM3160046604660466 = ((m3160046604660466() + m3161046604660466()) * m3160046604660466()) % m31590466046604660466();
                m31580466046604660466();
            }
            return Boxing.boxBoolean(c0356M328704070407040704070407.m33470429042904290429(EnumC0311.f1222042B, false));
        }

        /* JADX INFO: renamed from: ѲѲ0472Ѳ0472Ѳ0472, reason: contains not printable characters */
        public final Object m3162047204720472(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            int iM3160046604660466 = m3160046604660466();
            int iM3161046604660466 = (iM3160046604660466 * (m3161046604660466() + iM3160046604660466)) % m31590466046604660466();
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        int i = f1281046604660466;
        if ((i * (f1282046604660466 + i)) % m3154046604660466() != 0) {
            f1281046604660466 = m31530466046604660466();
            f128404660466 = m31530466046604660466();
        }
    }

    private C0323() {
    }

    /* JADX INFO: renamed from: Ѧ046604660466Ѧ0466Ѧ, reason: contains not printable characters */
    public static int m31530466046604660466() {
        return 84;
    }

    /* JADX INFO: renamed from: Ѧ0466ѦѦ04660466Ѧ, reason: contains not printable characters */
    public static int m3154046604660466() {
        return 2;
    }

    /* JADX INFO: renamed from: ѦѦѦѦ04660466Ѧ, reason: contains not printable characters */
    public static int m315504660466() {
        return 0;
    }

    /* JADX INFO: renamed from: ѲѲѲ04720472Ѳ0472, reason: contains not printable characters */
    public static final Uba m3156047204720472() {
        int i = f1281046604660466;
        int i2 = f1282046604660466;
        int i3 = i + i2;
        if (((i2 + i) * i) % f1283046604660466 != m315504660466()) {
            f1281046604660466 = 46;
            f128404660466 = 26;
        }
        if ((i3 * f1281046604660466) % f1283046604660466 != f128404660466) {
            f1281046604660466 = m31530466046604660466();
            f128404660466 = 41;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.SDKLicenseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.SdkNotRegisteredException */
    /* JADX INFO: renamed from: Ѳ0472Ѳ04720472Ѳ0472, reason: contains not printable characters */
    public final void m31570472047204720472(Context context) throws SDKLicenseException, SdkNotRegisteredException, PackageManager.NameNotFoundException, UbaUrlNotSetException {
        C0351.C0353 c0353 = C0351.f1424044A044A044A044A;
        int i = f1281046604660466;
        if (((f1282046604660466 + i) * i) % f1283046604660466 != f128404660466) {
            f1281046604660466 = 55;
            f128404660466 = 22;
        }
        if (!c0353.m3309040704070407().m3290042904290429().m31820407040704070407()) {
            throw new SdkNotRegisteredException("INMOBILE_SDK_NOT_REGISTERED", "Device is not registered. Please ensure InMobile is registered before using Uba.");
        }
        if (((Boolean) BuildersKt.runBlocking$default((CoroutineContext) null, new C0324(null), 1, (Object) null)).booleanValue()) {
            return;
        }
        SDKLicenseException sDKLicenseException = new SDKLicenseException("SDK_LICENSE: UBA_NOT_PROVISIONED", "Uba is not provisioned for the SDK");
        int i2 = f1281046604660466;
        if ((i2 * (f1282046604660466 + i2)) % m3154046604660466() == 0) {
            throw sDKLicenseException;
        }
        f1281046604660466 = m31530466046604660466();
        f128404660466 = 99;
        throw sDKLicenseException;
    }
}
