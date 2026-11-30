package rrdmyaixwdidvtq;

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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψξψψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001aB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\r\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ=\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/inmobile/sse/MMEWrapperCommon;", "", "context", "Landroid/content/Context;", "delegate", "Lcom/inmobile/sse/MMECommon;", "(Landroid/content/Context;Lcom/inmobile/sse/MMECommon;)V", "properties", "Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;", "getProperties", "()Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;", "setProperties", "(Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;)V", "initiate", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadProperties", "sendLogs", "", "", "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSigLists", "InMobileProperties", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0579 {

    /* JADX INFO: renamed from: Ћ040B040B040BЋЋЋ, reason: contains not printable characters */
    public static int f4053040B040B040B = 1;

    /* JADX INFO: renamed from: Ћ040BЋЋ040BЋЋ, reason: contains not printable characters */
    public static int f4054040B040B = 56;

    /* JADX INFO: renamed from: ЋЋ040B040BЋЋЋ, reason: contains not printable characters */
    public static int f4055040B040B = 0;

    /* JADX INFO: renamed from: ЋЋЋЋ040BЋЋ, reason: contains not printable characters */
    public static int f4056040B = 2;

    /* JADX INFO: renamed from: ц044604460446ц0446ц, reason: contains not printable characters */
    public C0581 f40570446044604460446;

    /* JADX INFO: renamed from: ц0446ц0446ц0446ц, reason: contains not printable characters */
    private final Context f4058044604460446;

    /* JADX INFO: renamed from: цц04460446ц0446ц, reason: contains not printable characters */
    private final C0354 f4059044604460446;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψξψψψ$ψξξξψψψ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEWrapperCommon", f = "MMEWrapperCommon.kt", i = {0}, l = {70}, m = "loadProperties", n = {"this"}, s = {"L$0"})
    public static final class C0580 extends ContinuationImpl {

        /* JADX INFO: renamed from: ц04460446ццц0446, reason: contains not printable characters */
        public /* synthetic */ Object f4060044604460446;

        /* JADX INFO: renamed from: ц0446ц0446цц0446, reason: contains not printable characters */
        public int f4061044604460446;

        /* JADX INFO: renamed from: ц0446цццц0446, reason: contains not printable characters */
        public Object f406204460446;

        /* JADX INFO: renamed from: цц0446ццц0446, reason: contains not printable characters */
        public Object f406304460446;

        public C0580(Continuation<? super C0580> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ћ040B040B040BЋ040BЋ, reason: contains not printable characters */
        public static int m10586040B040B040B040B() {
            return 82;
        }

        /* JADX INFO: renamed from: Ћ040BЋЋ040B040BЋ, reason: contains not printable characters */
        public static int m10587040B040B040B() {
            return 1;
        }

        /* JADX INFO: renamed from: ЋЋ040BЋ040B040BЋ, reason: contains not printable characters */
        public static int m10588040B040B040B() {
            return 2;
        }

        /* JADX INFO: renamed from: ЋЋЋЋ040B040BЋ, reason: contains not printable characters */
        public static int m10589040B040B() {
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iM10586040B040B040B040B = ((m10586040B040B040B040B() + m10587040B040B040B()) * m10586040B040B040B040B()) % m10588040B040B040B();
            m10589040B040B();
            this.f4060044604460446 = obj;
            this.f4061044604460446 |= Integer.MIN_VALUE;
            C0579 c0579 = C0579.this;
            int iM10586040B040B040B040B2 = ((m10586040B040B040B040B() + m10587040B040B040B()) * m10586040B040B040B040B()) % m10588040B040B040B();
            m10589040B040B();
            return C0579.m105770407(c0579, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψξψψψ$ψξψξψψψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;", "", "serverKeysMessage", "", "accountGuid", "", "applicationId", "registerUrl", "logUrl", "([BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccountGuid", "()Ljava/lang/String;", "getApplicationId", "getLogUrl", "getRegisterUrl", "getServerKeysMessage", "()[B", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0581 {

        /* JADX INFO: renamed from: Ћ040BЋ040B040BЋЋ, reason: contains not printable characters */
        public static int f4065040B040B040B = 0;

        /* JADX INFO: renamed from: ЋЋ040B040B040BЋЋ, reason: contains not printable characters */
        public static int f4066040B040B040B = 1;

        /* JADX INFO: renamed from: ЋЋЋ040B040BЋЋ, reason: contains not printable characters */
        public static int f4067040B040B = 73;

        /* JADX INFO: renamed from: ЋЋЋЋЋ040BЋ, reason: contains not printable characters */
        public static int f4068040B = 2;

        /* JADX INFO: renamed from: ц04460446ц04460446ц, reason: contains not printable characters */
        private final String f40690446044604460446;

        /* JADX INFO: renamed from: ц0446цц04460446ц, reason: contains not printable characters */
        private final String f4070044604460446;

        /* JADX INFO: renamed from: цц0446ц04460446ц, reason: contains not printable characters */
        private final String f4071044604460446;

        /* JADX INFO: renamed from: ццц044604460446ц, reason: contains not printable characters */
        private final String f4072044604460446;

        /* JADX INFO: renamed from: цццц04460446ц, reason: contains not printable characters */
        private final byte[] f407304460446;

        public C0581(byte[] serverKeysMessage, String accountGuid, String str, String registerUrl, String logUrl) {
            Intrinsics.checkNotNullParameter(serverKeysMessage, "serverKeysMessage");
            Intrinsics.checkNotNullParameter(accountGuid, "accountGuid");
            Intrinsics.checkNotNullParameter(registerUrl, "registerUrl");
            Intrinsics.checkNotNullParameter(logUrl, "logUrl");
            this.f407304460446 = serverKeysMessage;
            this.f4070044604460446 = accountGuid;
            this.f4071044604460446 = str;
            this.f40690446044604460446 = registerUrl;
            this.f4072044604460446 = logUrl;
        }

        /* JADX INFO: renamed from: Ћ040B040B040B040BЋЋ, reason: contains not printable characters */
        public static int m10590040B040B040B040B() {
            return 2;
        }

        /* JADX INFO: renamed from: Ћ040BЋЋЋ040BЋ, reason: contains not printable characters */
        public static int m10591040B040B() {
            return 62;
        }

        /* JADX INFO: renamed from: ЋЋ040BЋЋ040BЋ, reason: contains not printable characters */
        public static int m10592040B040B() {
            return 0;
        }

        /* JADX INFO: renamed from: Ї04070407ЇЇЇЇ, reason: contains not printable characters */
        public final String m1059304070407() {
            if (((m10591040B040B() + f4066040B040B040B) * m10591040B040B()) % m10590040B040B040B040B() != f4065040B040B040B) {
                int i = f4067040B040B;
                if ((i * (f4066040B040B040B + i)) % f4068040B != 0) {
                    f4067040B040B = 66;
                    f4065040B040B040B = m10591040B040B();
                }
                f4067040B040B = m10591040B040B();
                f4065040B040B040B = 94;
            }
            return this.f4072044604460446;
        }

        /* JADX INFO: renamed from: Ї0407Ї0407ЇЇЇ, reason: contains not printable characters */
        public final byte[] m1059404070407() {
            int i = f4067040B040B;
            if (((f4066040B040B040B + i) * i) % m10590040B040B040B040B() != f4065040B040B040B) {
                f4067040B040B = 75;
                f4065040B040B040B = 7;
            }
            return this.f407304460446;
        }

        /* JADX INFO: renamed from: Ї0407ЇЇЇЇЇ, reason: contains not printable characters */
        public final String m105950407() {
            int i = f4067040B040B;
            if ((i * (f4066040B040B040B + i)) % m10590040B040B040B040B() != 0) {
                f4067040B040B = 83;
                f4065040B040B040B = 2;
            }
            int i2 = f4067040B040B;
            if (((f4066040B040B040B + i2) * i2) % f4068040B != f4065040B040B040B) {
                f4067040B040B = 38;
                f4065040B040B040B = m10591040B040B();
            }
            return this.f4070044604460446;
        }

        /* JADX INFO: renamed from: ЇЇ0407ЇЇЇЇ, reason: contains not printable characters */
        public final String m105960407() {
            String str = this.f4071044604460446;
            int i = f4067040B040B;
            int i2 = f4066040B040B040B;
            int i3 = i + i2;
            if (((i2 + i) * i) % m10590040B040B040B040B() != m10592040B040B()) {
                f4067040B040B = 12;
                f4065040B040B040B = m10591040B040B();
            }
            if ((i3 * i) % f4068040B != f4065040B040B040B) {
                f4067040B040B = m10591040B040B();
                f4065040B040B040B = 4;
            }
            return str;
        }

        /* JADX INFO: renamed from: ЇЇЇ0407ЇЇЇ, reason: contains not printable characters */
        public final String m105970407() {
            int i = f4067040B040B;
            if (((f4066040B040B040B + i) * i) % m10590040B040B040B040B() != f4065040B040B040B) {
                int iM10591040B040B = m10591040B040B();
                if ((iM10591040B040B * (f4066040B040B040B + iM10591040B040B)) % f4068040B != 0) {
                    f4067040B040B = m10591040B040B();
                    f4065040B040B040B = 53;
                }
                f4067040B040B = 28;
                f4065040B040B040B = 13;
            }
            return this.f40690446044604460446;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψξψψψ$ψψξξψψψ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEWrapperCommon", f = "MMEWrapperCommon.kt", i = {0}, l = {37, 38}, m = "initiate", n = {"this"}, s = {"L$0"})
    public static final class C0582 extends ContinuationImpl {

        /* JADX INFO: renamed from: ц0446ц044604460446ц, reason: contains not printable characters */
        public Object f40750446044604460446;

        /* JADX INFO: renamed from: цц0446044604460446ц, reason: contains not printable characters */
        public /* synthetic */ Object f40760446044604460446;

        /* JADX INFO: renamed from: цццццц0446, reason: contains not printable characters */
        public int f40770446;

        public C0582(Continuation<? super C0582> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ћ040B040BЋЋ040BЋ, reason: contains not printable characters */
        public static int m10598040B040B040B() {
            return 98;
        }

        /* JADX INFO: renamed from: Ћ040BЋ040BЋ040BЋ, reason: contains not printable characters */
        public static int m10599040B040B040B() {
            return 1;
        }

        /* JADX INFO: renamed from: ЋЋ040B040BЋ040BЋ, reason: contains not printable characters */
        public static int m10600040B040B040B() {
            return 2;
        }

        /* JADX INFO: renamed from: ЋЋЋ040BЋ040BЋ, reason: contains not printable characters */
        public static int m10601040B040B() {
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f40760446044604460446 = obj;
            this.f40770446 |= Integer.MIN_VALUE;
            Object objM1058404070407 = C0579.this.m1058404070407(this);
            if (((m10598040B040B040B() + m10599040B040B040B()) * m10598040B040B040B()) % m10600040B040B040B() != m10601040B040B()) {
                int iM10598040B040B040B = ((m10598040B040B040B() + m10599040B040B040B()) * m10598040B040B040B()) % m10600040B040B040B();
                m10601040B040B();
            }
            return objM1058404070407;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψξψψψ$ψψψψξψψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/MMEWrapperCommon$InMobileProperties;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEWrapperCommon$loadProperties$3", f = "MMEWrapperCommon.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMMEWrapperCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMEWrapperCommon.kt\ncom/inmobile/sse/MMEWrapperCommon$loadProperties$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
    public static final class C0583 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0581>, Object> {

        /* JADX INFO: renamed from: цц04460446цц0446, reason: contains not printable characters */
        public int f4079044604460446;

        public C0583(Continuation<? super C0583> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: Ћ040B040BЋ040B040BЋ, reason: contains not printable characters */
        public static int m10602040B040B040B040B() {
            return 55;
        }

        /* JADX INFO: renamed from: Ћ040BЋ040B040B040BЋ, reason: contains not printable characters */
        public static int m10603040B040B040B040B() {
            return 1;
        }

        /* JADX INFO: renamed from: ЋЋ040B040B040B040BЋ, reason: contains not printable characters */
        public static int m10604040B040B040B040B() {
            return 2;
        }

        /* JADX INFO: renamed from: ЋЋЋ040B040B040BЋ, reason: contains not printable characters */
        public static int m10605040B040B040B() {
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0583 c0583 = C0579.this.new C0583(continuation);
            int iM10602040B040B040B040B = m10602040B040B040B040B();
            if ((iM10602040B040B040B040B * (m10603040B040B040B040B() + iM10602040B040B040B040B)) % m10604040B040B040B040B() != 0) {
                int iM10602040B040B040B040B2 = m10602040B040B040B040B();
                int iM10603040B040B040B040B = (iM10602040B040B040B040B2 * (m10603040B040B040B040B() + iM10602040B040B040B040B2)) % m10604040B040B040B040B();
            }
            return c0583;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super C0581> continuation) {
            int iM10602040B040B040B040B = m10602040B040B040B040B();
            if ((iM10602040B040B040B040B * (m10603040B040B040B040B() + iM10602040B040B040B040B)) % m10604040B040B040B040B() != 0) {
                int iM10602040B040B040B040B2 = m10602040B040B040B040B();
                int iM10603040B040B040B040B = (iM10602040B040B040B040B2 * (m10603040B040B040B040B() + iM10602040B040B040B040B2)) % m10604040B040B040B040B();
            }
            return m1060604070407(coroutineScope, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidConfigException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f4079044604460446 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Properties properties = new Properties();
                properties.load(C0579.m10575040704070407(C0579.this).getAssets().open("inmobile.properties"));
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
                InputStream inputStreamOpen = C0579.m10575040704070407(C0579.this).getAssets().open(strReplace$default5);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "context.assets.open(serverKeysMessageFile)");
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                if (bytes.length == 0) {
                    int iM10602040B040B040B040B = m10602040B040B040B040B();
                    int iM10603040B040B040B040B = (iM10602040B040B040B040B * (m10603040B040B040B040B() + iM10602040B040B040B040B)) % m10604040B040B040B040B();
                    throw new Exception("Failed to load serverKeysMessage");
                }
                int iM10602040B040B040B040B2 = ((m10602040B040B040B040B() + m10603040B040B040B040B()) * m10602040B040B040B040B()) % m10604040B040B040B040B();
                m10605040B040B040B();
                C0581 c0581 = new C0581(bytes, strReplace$default3, strReplace$default4, strReplace$default, strReplace$default2);
                int iM10602040B040B040B040B3 = ((m10602040B040B040B040B() + m10603040B040B040B040B()) * m10602040B040B040B040B()) % m10604040B040B040B040B();
                m10605040B040B040B();
                return c0581;
            } catch (Exception e) {
                throw new InvalidConfigException(MMEConstants.MME_WRAPPER_EXCEPTION, "Failed to load inmobile properties, " + e);
            }
        }

        /* JADX INFO: renamed from: ЇЇ04070407ЇЇЇ, reason: contains not printable characters */
        public final Object m1060604070407(CoroutineScope coroutineScope, Continuation<? super C0581> continuation) {
            int iM10602040B040B040B040B = m10602040B040B040B040B();
            int iM10603040B040B040B040B = (iM10602040B040B040B040B * (m10603040B040B040B040B() + iM10602040B040B040B040B)) % m10604040B040B040B040B();
            return ((C0583) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public C0579(Context context, C0354 delegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f4058044604460446 = context;
        this.f4059044604460446 = delegate;
    }

    /* JADX INFO: renamed from: Ї040704070407ЇЇЇ, reason: contains not printable characters */
    public static final /* synthetic */ Context m10575040704070407(C0579 c0579) {
        Context context = c0579.f4058044604460446;
        int i = f4054040B040B;
        int i2 = f4053040B040B040B;
        int i3 = f4056040B;
        if (((i + i2) * i) % i3 != f4055040B040B) {
            f4054040B040B = 90;
            f4055040B040B = 29;
        }
        if ((i * (i2 + i)) % i3 != 0) {
            f4054040B040B = 62;
            f4055040B040B = m10579040B040B();
        }
        return context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Ї04070407Ї0407ЇЇ, reason: contains not printable characters */
    private final Object m10576040704070407(Continuation<? super C0581> continuation) {
        C0580 c0580;
        C0579 c0579;
        if (continuation instanceof C0580) {
            c0580 = (C0580) continuation;
            int i = c0580.f4061044604460446;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0580.f4061044604460446 = i - Integer.MIN_VALUE;
            } else {
                c0580 = new C0580(continuation);
            }
        } else {
            c0580 = new C0580(continuation);
        }
        Object objWithContext = c0580.f4060044604460446;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0580.f4061044604460446;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (this.f40570446044604460446 == null) {
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C0583 c0583 = new C0583(null);
                c0580.f406204460446 = this;
                c0580.f406304460446 = this;
                c0580.f4061044604460446 = 1;
                objWithContext = BuildersKt.withContext(io2, c0583, c0580);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c0579 = this;
            }
            return this.m1058204070407();
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (C0579) c0580.f406304460446;
        c0579 = (C0579) c0580.f406204460446;
        ResultKt.throwOnFailure(objWithContext);
        this.m10581040704070407((C0581) objWithContext);
        int i3 = f4054040B040B;
        if (((f4053040B040B040B + i3) * i3) % f4056040B != f4055040B040B) {
            f4054040B040B = 9;
            f4055040B040B = m10579040B040B();
        }
        this = c0579;
        return this.m1058204070407();
    }

    /* JADX INFO: renamed from: ЇЇЇЇ0407ЇЇ, reason: contains not printable characters */
    public static final /* synthetic */ Object m105770407(C0579 c0579, Continuation continuation) {
        int i = f4054040B040B;
        if (((f4053040B040B040B + i) * i) % f4056040B != f4055040B040B) {
            if ((i * (m10580040B040B() + i)) % m10578040B040B040B() != 0) {
                f4054040B040B = m10579040B040B();
                f4055040B040B = m10579040B040B();
            }
            f4054040B040B = m10579040B040B();
            f4055040B040B = 63;
        }
        return c0579.m10576040704070407(continuation);
    }

    /* JADX INFO: renamed from: Ћ040B040BЋ040BЋЋ, reason: contains not printable characters */
    public static int m10578040B040B040B() {
        return 2;
    }

    /* JADX INFO: renamed from: Ћ040BЋ040BЋЋЋ, reason: contains not printable characters */
    public static int m10579040B040B() {
        return 30;
    }

    /* JADX INFO: renamed from: ЋЋ040BЋ040BЋЋ, reason: contains not printable characters */
    public static int m10580040B040B() {
        return 1;
    }

    /* JADX INFO: renamed from: Ї0407Ї04070407ЇЇ, reason: contains not printable characters */
    public final void m10581040704070407(C0581 c0581) {
        int i = f4054040B040B;
        if (((f4053040B040B040B + i) * i) % f4056040B != f4055040B040B) {
            f4054040B040B = m10579040B040B();
            f4055040B040B = m10579040B040B();
        }
        Intrinsics.checkNotNullParameter(c0581, "<set-?>");
        int i2 = f4054040B040B;
        if ((i2 * (f4053040B040B040B + i2)) % f4056040B != 0) {
            f4054040B040B = m10579040B040B();
            f4055040B040B = 60;
        }
        this.f40570446044604460446 = c0581;
    }

    /* JADX INFO: renamed from: Ї0407ЇЇ0407ЇЇ, reason: contains not printable characters */
    public final C0581 m1058204070407() {
        C0581 c0581 = this.f40570446044604460446;
        if (c0581 != null) {
            return c0581;
        }
        Intrinsics.throwUninitializedPropertyAccessException("properties");
        return null;
    }

    /* JADX INFO: renamed from: ЇЇ040704070407ЇЇ, reason: contains not printable characters */
    public final Object m10583040704070407(Continuation<? super Map<String, ?>> continuation) {
        C0354 c0354 = this.f4059044604460446;
        int iM10579040B040B = m10579040B040B();
        if ((iM10579040B040B * (f4053040B040B040B + iM10579040B040B)) % f4056040B != 0) {
            f4054040B040B = 81;
            f4055040B040B = m10579040B040B();
        }
        int i = f4054040B040B;
        if ((i * (f4053040B040B040B + i)) % f4056040B != 0) {
            f4054040B040B = 58;
            f4055040B040B = m10579040B040B();
        }
        return c0354.m9557045C045C(CollectionsKt.listOf((Object[]) new String[]{MMEConstants.MW_SIG, MMEConstants.ROOT_SIG, MMEConstants.LOG_CONFIG}), null, m1058204070407().m1059304070407(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a6, code lost:
    
        if (r10 == r0) goto L27;
     */
    /* JADX INFO: renamed from: ЇЇ0407Ї0407ЇЇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1058404070407(Continuation<? super Unit> continuation) {
        C0582 c0582;
        if (continuation instanceof C0582) {
            c0582 = (C0582) continuation;
            int i = c0582.f40770446;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0582.f40770446 = i - Integer.MIN_VALUE;
            } else {
                c0582 = new C0582(continuation);
            }
        } else {
            c0582 = new C0582(continuation);
        }
        C0582 c0583 = c0582;
        Object obj = c0583.f40760446044604460446;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0583.f40770446;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c0583.f40750446044604460446 = this;
            c0583.f40770446 = 1;
            if (m10576040704070407(c0583) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (C0579) c0583.f40750446044604460446;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        C0354 c0354 = this.f4059044604460446;
        String strM105950407 = this.m1058204070407().m105950407();
        int i3 = f4054040B040B;
        if ((i3 * (f4053040B040B040B + i3)) % f4056040B != 0) {
            f4054040B040B = 59;
            f4055040B040B = 25;
        }
        byte[] bArrM1059404070407 = this.m1058204070407().m1059404070407();
        String strM105960407 = this.m1058204070407().m105960407();
        String strM105970407 = this.m1058204070407().m105970407();
        c0583.f40750446044604460446 = null;
        c0583.f40770446 = 2;
        Object objM9562045C = c0354.m9562045C(strM105950407, bArrM1059404070407, strM105960407, null, null, strM105970407, null, c0583);
        int i4 = f4054040B040B;
        if ((i4 * (f4053040B040B040B + i4)) % f4056040B != 0) {
            f4054040B040B = m10579040B040B();
            f4055040B040B = m10579040B040B();
        }
    }

    /* JADX INFO: renamed from: ЇЇЇ04070407ЇЇ, reason: contains not printable characters */
    public final Object m1058504070407(String str, Map<MMEConstants.DISCLOSURES, Boolean> map, Continuation<? super Map<String, ?>> continuation) {
        if (C0556.m10486047204720472() != null) {
            int i = f4054040B040B;
            if ((i * (f4053040B040B040B + i)) % f4056040B != 0) {
                f4054040B040B = m10579040B040B();
                f4055040B040B = m10579040B040B();
            }
            try {
                Uba ubaM10486047204720472 = C0556.m10486047204720472();
                if (ubaM10486047204720472 != null) {
                    ubaM10486047204720472.upload();
                    int i2 = f4054040B040B;
                    if (((f4053040B040B040B + i2) * i2) % f4056040B != f4055040B040B) {
                        f4054040B040B = 66;
                        f4055040B040B = m10579040B040B();
                    }
                }
            } catch (Exception unused) {
            }
        }
        return C0354.m9548045C045C045C(this.f4059044604460446, CollectionsKt.emptyList(), null, str, m1058204070407().m1059304070407(), map, null, continuation, 32, null);
    }
}
