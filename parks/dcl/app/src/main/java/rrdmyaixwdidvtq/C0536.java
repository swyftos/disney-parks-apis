package rrdmyaixwdidvtq;

import android.content.SharedPreferences;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jivesoftware.smackx.message_fastening.element.FasteningElement;
import org.jivesoftware.smackx.muc.packet.Destroy;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλλλπλ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0011\u0010\u0019\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J$\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u0010$\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010&\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001eJ$\u0010'\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001eJ\u0011\u0010(\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\b\u0010)\u001a\u00020\u000eH\u0002J\u001e\u0010*\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020!J\u0016\u0010,\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u001eJ\u0016\u0010-\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u001eJ\u001e\u0010.\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u001eJ\u0016\u0010/\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u00100\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, d2 = {"Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "crypto", "Lcom/inmobile/sse/core/crypto/ICrypto;", "sharedPrefs", "Landroid/content/SharedPreferences;", "secureStores", "", "(Lkotlinx/coroutines/CoroutineScope;Lcom/inmobile/sse/core/crypto/ICrypto;Landroid/content/SharedPreferences;Ljava/util/List;)V", "getCrypto", "()Lcom/inmobile/sse/core/crypto/ICrypto;", "initJob", "Lkotlinx/coroutines/Job;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "getSecureStores", "()Ljava/util/List;", "getSharedPrefs", "()Landroid/content/SharedPreferences;", FasteningElement.ATTR_CLEAR, "", "colorBox", "Lcom/inmobile/sse/core/storage/ColorBoxes;", Destroy.ELEMENT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exists", "", "key", "", "getBox", "getBytes", "", "default", "getChecksumKey", "getPlainText", "getShaKey", "getSigfile", "getString", "initialize", "launchInitJob", "putBytes", "value", "putPlainText", "putSigfile", "putString", "remove", "removePlainText", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSecurePreferencesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecurePreferencesImpl.kt\ncom/inmobile/sse/core/storage/SecurePreferencesImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,179:1\n1#2:180\n13579#3,2:181\n*S KotlinDebug\n*F\n+ 1 SecurePreferencesImpl.kt\ncom/inmobile/sse/core/storage/SecurePreferencesImpl\n*L\n158#1:181,2\n*E\n"})
public final class C0536 {

    /* JADX INFO: renamed from: Ц0426ЦЦЦЦЦ, reason: contains not printable characters */
    public static int f38570426 = 2;

    /* JADX INFO: renamed from: Ѩ04680468Ѩ046804680468, reason: contains not printable characters */
    public static int f385804680468046804680468 = 1;

    /* JADX INFO: renamed from: ѨѨ04680468046804680468, reason: contains not printable characters */
    public static int f385904680468046804680468 = 0;

    /* JADX INFO: renamed from: ѨѨ0468Ѩ046804680468, reason: contains not printable characters */
    public static int f38600468046804680468 = 80;

    /* JADX INFO: renamed from: М041C041C041C041CМ041C, reason: contains not printable characters */
    private final CoroutineScope f3861041C041C041C041C041C;

    /* JADX INFO: renamed from: М041C041CММ041C041C, reason: contains not printable characters */
    private volatile Job f3862041C041C041C041C;

    /* JADX INFO: renamed from: М041CМММ041C041C, reason: contains not printable characters */
    private final SharedPreferences f3863041C041C041C;

    /* JADX INFO: renamed from: ММ041CММ041C041C, reason: contains not printable characters */
    private final List<SharedPreferences> f3864041C041C041C;

    /* JADX INFO: renamed from: МММММ041C041C, reason: contains not printable characters */
    private final InterfaceC0540 f3865041C041C;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλλλπλ$πλλλλπλ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.storage.SecurePreferencesImpl", f = "SecurePreferencesImpl.kt", i = {0}, l = {154}, m = Destroy.ELEMENT, n = {"this"}, s = {"L$0"})
    public static final class C0537 extends ContinuationImpl {

        /* JADX INFO: renamed from: М041C041C041CМ041C041C, reason: contains not printable characters */
        public int f3866041C041C041C041C041C;

        /* JADX INFO: renamed from: М041CМ041CМ041C041C, reason: contains not printable characters */
        public /* synthetic */ Object f3867041C041C041C041C;

        /* JADX INFO: renamed from: МММ041CМ041C041C, reason: contains not printable characters */
        public Object f3869041C041C041C;

        public C0537(Continuation<? super C0537> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ц04260426Ц04260426Ц, reason: contains not printable characters */
        public static int m104100426042604260426() {
            return 2;
        }

        /* JADX INFO: renamed from: Ц0426ЦЦ04260426Ц, reason: contains not printable characters */
        public static int m10411042604260426() {
            return 0;
        }

        /* JADX INFO: renamed from: ЦЦ0426Ц04260426Ц, reason: contains not printable characters */
        public static int m10412042604260426() {
            return 1;
        }

        /* JADX INFO: renamed from: ЦЦЦЦ04260426Ц, reason: contains not printable characters */
        public static int m1041304260426() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f3867041C041C041C041C = obj;
            this.f3866041C041C041C041C041C |= Integer.MIN_VALUE;
            C0536 c0536 = C0536.this;
            if (((m1041304260426() + m10412042604260426()) * m1041304260426()) % m104100426042604260426() != m10411042604260426()) {
                int iM1041304260426 = ((m1041304260426() + m10412042604260426()) * m1041304260426()) % m104100426042604260426();
                m10411042604260426();
                int iM1041304260427 = m1041304260426();
                int iM10412042604260426 = (iM1041304260427 * (m10412042604260426() + iM1041304260427)) % m104100426042604260426();
            }
            return c0536.m103970467046704670467(this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλλλπλ$πππππλλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.storage.SecurePreferencesImpl$launchInitJob$1", f = "SecurePreferencesImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0538 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ММММ041C041C041C, reason: contains not printable characters */
        public int f3871041C041C041C;

        public C0538(Continuation<? super C0538> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: Ц04260426042604260426Ц, reason: contains not printable characters */
        public static int m1041404260426042604260426() {
            return 0;
        }

        /* JADX INFO: renamed from: Ц0426ЦЦЦЦ0426, reason: contains not printable characters */
        public static int m1041504260426() {
            return 2;
        }

        /* JADX INFO: renamed from: ЦЦ0426042604260426Ц, reason: contains not printable characters */
        public static int m104160426042604260426() {
            return 94;
        }

        /* JADX INFO: renamed from: ЦЦЦЦЦЦ0426, reason: contains not printable characters */
        public static int m104170426() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0538 c0538 = C0536.this.new C0538(continuation);
            int iM104160426042604260426 = m104160426042604260426();
            int iM104170426 = m104170426();
            int iM104160426042604260427 = m104160426042604260426();
            int iM104170427 = (iM104160426042604260427 * (m104170426() + iM104160426042604260427)) % m1041504260426();
            int iM104160426042604260428 = (iM104160426042604260426 + iM104170426) * m104160426042604260426();
            int iM104160426042604260429 = ((m104160426042604260426() + m104170426()) * m104160426042604260426()) % m1041504260426();
            m1041404260426042604260426();
            int iM1041504260426 = iM104160426042604260428 % m1041504260426();
            m1041404260426042604260426();
            return c0538;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int iM104160426042604260426 = m104160426042604260426();
            int iM104170426 = (iM104160426042604260426 * (m104170426() + iM104160426042604260426)) % m1041504260426();
            return m10418046704670467(coroutineScope, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iM104160426042604260426 = ((m104160426042604260426() + m104170426()) * m104160426042604260426()) % m1041504260426();
            m1041404260426042604260426();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f3871041C041C041C != 0) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM104160426042604260427 = m104160426042604260426();
                int iM104170426 = (iM104160426042604260427 * (m104170426() + iM104160426042604260427)) % m1041504260426();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            EnumC0512[] enumC0512ArrValues = EnumC0512.values();
            int length = enumC0512ArrValues.length;
            int i = 0;
            while (i < length) {
                C0536.this.m10401046704670467().mo10425046B046B046B046B(enumC0512ArrValues[i].m1027304670467());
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

        /* JADX INFO: renamed from: ѧ0467ѧ04670467ѧѧ, reason: contains not printable characters */
        public final Object m10418046704670467(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            C0538 c0538 = (C0538) create(coroutineScope, continuation);
            if (((m104160426042604260426() + m104170426()) * m104160426042604260426()) % m1041504260426() != m1041404260426042604260426()) {
                int iM104160426042604260426 = m104160426042604260426();
                if ((iM104160426042604260426 * (m104170426() + iM104160426042604260426)) % m1041504260426() != 0) {
                    int iM104160426042604260427 = m104160426042604260426();
                    int iM104170426 = (iM104160426042604260427 * (m104170426() + iM104160426042604260427)) % m1041504260426();
                }
            }
            return c0538.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0536(CoroutineScope scope, InterfaceC0540 crypto, SharedPreferences sharedPrefs, List<? extends SharedPreferences> secureStores) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(crypto, "crypto");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(secureStores, "secureStores");
        this.f3861041C041C041C041C041C = scope;
        this.f3865041C041C = crypto;
        this.f3863041C041C041C = sharedPrefs;
        this.f3864041C041C041C = secureStores;
        this.f3862041C041C041C041C = m103930467();
    }

    /* JADX INFO: renamed from: Ц0426Ц0426ЦЦЦ, reason: contains not printable characters */
    public static int m1038504260426() {
        return 1;
    }

    /* JADX INFO: renamed from: ЦЦ0426ЦЦЦЦ, reason: contains not printable characters */
    public static int m103860426() {
        return 0;
    }

    /* JADX INFO: renamed from: ѧ0467ѧ046704670467ѧ, reason: contains not printable characters */
    public static /* synthetic */ String m103870467046704670467(C0536 c0536, EnumC0512 enumC0512, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            int i2 = f38600468046804680468;
            if ((i2 * (f385804680468046804680468 + i2)) % m103950468046804680468() != 0) {
                f38600468046804680468 = 4;
                f385904680468046804680468 = m1039404680468046804680468();
            }
            str2 = null;
        }
        return c0536.m104040467046704670467(enumC0512, str, str2);
    }

    /* JADX INFO: renamed from: ѧ0467ѧѧѧ0467ѧ, reason: contains not printable characters */
    private final SharedPreferences m1038804670467(EnumC0512 enumC0512) {
        int i = f38600468046804680468;
        if (((f385804680468046804680468 + i) * i) % f38570426 != f385904680468046804680468) {
            int iM1039404680468046804680468 = m1039404680468046804680468();
            f38600468046804680468 = iM1039404680468046804680468;
            if ((iM1039404680468046804680468 * (f385804680468046804680468 + iM1039404680468046804680468)) % f38570426 != 0) {
                f38600468046804680468 = 2;
                f385904680468046804680468 = m1039404680468046804680468();
            }
            f385904680468046804680468 = m1039404680468046804680468();
        }
        return this.f3864041C041C041C.get(enumC0512.ordinal());
    }

    /* JADX INFO: renamed from: ѧѧ04670467ѧ0467ѧ, reason: contains not printable characters */
    public static /* synthetic */ String m10389046704670467(C0536 c0536, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            int iM1039404680468046804680468 = m1039404680468046804680468();
            if ((iM1039404680468046804680468 * (f385804680468046804680468 + iM1039404680468046804680468)) % f38570426 != 0) {
                f38600468046804680468 = 37;
                f385904680468046804680468 = 66;
            }
            str2 = null;
        }
        int iM1038504260426 = f38600468046804680468 + m1038504260426();
        int i2 = f38600468046804680468;
        int i3 = f38570426;
        int i4 = (iM1038504260426 * i2) % i3;
        int i5 = f385904680468046804680468;
        if ((i2 * (f385804680468046804680468 + i2)) % i3 != 0) {
            f38600468046804680468 = 76;
            f385904680468046804680468 = 57;
        }
        if (i4 != i5) {
            f38600468046804680468 = 51;
            f385904680468046804680468 = 65;
        }
        return c0536.m103980467046704670467(str, str2);
    }

    /* JADX INFO: renamed from: ѧѧ0467ѧ04670467ѧ, reason: contains not printable characters */
    private final String m10390046704670467(String str) {
        try {
            throw null;
        } catch (Exception unused) {
            f38600468046804680468 = m1039404680468046804680468();
            String str2 = "fa3ec31b-1426-4a83-b452-60df3ccb83cd" + str;
            int i = f38600468046804680468;
            if (((f385804680468046804680468 + i) * i) % f38570426 != f385904680468046804680468) {
                f38600468046804680468 = 45;
                f385904680468046804680468 = m1039404680468046804680468();
                if (((m1039404680468046804680468() + f385804680468046804680468) * m1039404680468046804680468()) % m103950468046804680468() != f385904680468046804680468) {
                    f38600468046804680468 = 75;
                    f385904680468046804680468 = 43;
                }
            }
            return C0709.m11268047F047F047F(str2);
        }
    }

    /* JADX INFO: renamed from: ѧѧ0467ѧѧ0467ѧ, reason: contains not printable characters */
    public static /* synthetic */ byte[] m1039104670467(C0536 c0536, EnumC0512 enumC0512, String str, byte[] bArr, int i, Object obj) {
        if ((i & 4) != 0) {
            bArr = null;
        }
        int iM1039404680468046804680468 = m1039404680468046804680468();
        int i2 = f385804680468046804680468;
        if ((iM1039404680468046804680468 * (iM1039404680468046804680468 + i2)) % f38570426 != 0) {
            int i3 = f38600468046804680468;
            if (((i2 + i3) * i3) % m103950468046804680468() != f385904680468046804680468) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = 69;
            }
            f38600468046804680468 = 98;
            f385904680468046804680468 = m1039404680468046804680468();
        }
        return c0536.m10399046704670467(enumC0512, str, bArr);
    }

    /* JADX INFO: renamed from: ѧѧѧ0467ѧ0467ѧ, reason: contains not printable characters */
    private final String m1039204670467(String str) {
        int i = f38600468046804680468;
        if (((f385804680468046804680468 + i) * i) % f38570426 != f385904680468046804680468) {
            f38600468046804680468 = m1039404680468046804680468();
            f385904680468046804680468 = 15;
        }
        int i2 = f38600468046804680468;
        if (((f385804680468046804680468 + i2) * i2) % f38570426 != f385904680468046804680468) {
            f38600468046804680468 = m1039404680468046804680468();
            f385904680468046804680468 = 89;
        }
        String strM11266047F047F047F = C0709.m11266047F047F047F("68d8cd61-9609-4ec6-b8f7-9cfded8b47df" + str);
        int i3 = f38600468046804680468;
        if ((i3 * (m1038504260426() + i3)) % f38570426 != 0) {
            f38600468046804680468 = 27;
            f385904680468046804680468 = m1039404680468046804680468();
        }
        return strM11266047F047F047F;
    }

    /* JADX INFO: renamed from: ѧѧѧѧѧѧ0467, reason: contains not printable characters */
    private final Job m103930467() {
        CoroutineScope coroutineScope = this.f3861041C041C041C041C041C;
        MainCoroutineDispatcher main = Dispatchers.getMain();
        C0538 c0538 = new C0538(null);
        int iM1038504260426 = f38600468046804680468 + m1038504260426();
        int i = f38600468046804680468;
        int i2 = iM1038504260426 * i;
        if ((i * (f385804680468046804680468 + i)) % m103950468046804680468() != 0) {
            f38600468046804680468 = m1039404680468046804680468();
            f385904680468046804680468 = m1039404680468046804680468();
        }
        if (i2 % f38570426 != m103860426()) {
            f38600468046804680468 = 80;
            f385904680468046804680468 = 99;
        }
        int i3 = f38600468046804680468;
        if (((f385804680468046804680468 + i3) * i3) % m103950468046804680468() != f385904680468046804680468) {
            f38600468046804680468 = 94;
            f385904680468046804680468 = 50;
        }
        return BuildersKt__Builders_commonKt.launch$default(coroutineScope, main, null, c0538, 2, null);
    }

    /* JADX INFO: renamed from: Ѩ0468Ѩ0468046804680468, reason: contains not printable characters */
    public static int m1039404680468046804680468() {
        return 28;
    }

    /* JADX INFO: renamed from: ѨѨѨ0468046804680468, reason: contains not printable characters */
    public static int m103950468046804680468() {
        return 2;
    }

    /* JADX INFO: renamed from: ѧ04670467046704670467ѧ, reason: contains not printable characters */
    public final Object m1039604670467046704670467(Continuation<? super Unit> continuation) {
        Job job = this.f3862041C041C041C041C;
        if (job != null) {
            Object objJoin = job.join(continuation);
            return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
        }
        Job jobM103930467 = m103930467();
        if (((m1039404680468046804680468() + f385804680468046804680468) * m1039404680468046804680468()) % f38570426 != m103860426()) {
            f38600468046804680468 = m1039404680468046804680468();
            f385904680468046804680468 = m1039404680468046804680468();
        }
        this.f3862041C041C041C041C = jobM103930467;
        int i = f38600468046804680468;
        if ((i * (f385804680468046804680468 + i)) % f38570426 != 0) {
            f38600468046804680468 = 25;
            int iM1039404680468046804680468 = m1039404680468046804680468();
            f385904680468046804680468 = iM1039404680468046804680468;
            int i2 = f38600468046804680468;
            if (((f385804680468046804680468 + i2) * i2) % f38570426 != iM1039404680468046804680468) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = 80;
            }
        }
        Object objJoin2 = jobM103930467.join(continuation);
        return objJoin2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin2 : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ѧ0467046704670467ѧѧ, reason: contains not printable characters */
    public final Object m103970467046704670467(Continuation<? super Unit> continuation) {
        C0537 c0537;
        Object objM7411constructorimpl;
        Iterator<SharedPreferences> it;
        int i;
        int i2;
        int i3;
        if (continuation instanceof C0537) {
            c0537 = (C0537) continuation;
            int i4 = c0537.f3866041C041C041C041C041C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0537.f3866041C041C041C041C041C = i4 - Integer.MIN_VALUE;
            } else {
                c0537 = new C0537(continuation);
            }
        } else {
            c0537 = new C0537(continuation);
        }
        Object obj = c0537.f3867041C041C041C041C;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c0537.f3866041C041C041C041C041C;
        try {
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                Job job = this.f3862041C041C041C041C;
                if (job != null) {
                    int iM1039404680468046804680468 = m1039404680468046804680468();
                    if ((iM1039404680468046804680468 * (f385804680468046804680468 + iM1039404680468046804680468)) % f38570426 != 0) {
                        f38600468046804680468 = 37;
                        f385904680468046804680468 = 1;
                    }
                    Result.Companion companion = Result.INSTANCE;
                    c0537.f3869041C041C041C = this;
                    c0537.f3866041C041C041C041C041C = 1;
                    if (JobKt.cancelAndJoin(job, c0537) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                it = this.f3864041C041C041C.iterator();
                while (it.hasNext()) {
                    it.next().edit().clear().apply();
                    i3 = f38600468046804680468;
                    if (((f385804680468046804680468 + i3) * i3) % f38570426 != f385904680468046804680468) {
                        f38600468046804680468 = m1039404680468046804680468();
                        f385904680468046804680468 = m1039404680468046804680468();
                    }
                }
                for (EnumC0512 enumC0512 : EnumC0512.values()) {
                    this.f3865041C041C.mo10420046B046B046B046B046B(enumC0512.m1027304670467());
                    i2 = f38600468046804680468;
                    if ((i2 * (f385804680468046804680468 + i2)) % f38570426 != 0) {
                        f38600468046804680468 = 97;
                        f385904680468046804680468 = m1039404680468046804680468();
                    }
                }
                this.f3863041C041C041C.edit().clear().apply();
                this.f3862041C041C041C041C = null;
                return Unit.INSTANCE;
            }
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0536) c0537.f3869041C041C041C;
            ResultKt.throwOnFailure(obj);
            objM7411constructorimpl = Result.m7411constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
        if (thM7414exceptionOrNullimpl != null) {
            C0715.m11312047F047F(thM7414exceptionOrNullimpl);
        }
        Result.m7410boximpl(objM7411constructorimpl);
        it = this.f3864041C041C041C.iterator();
        while (it.hasNext()) {
            it.next().edit().clear().apply();
            i3 = f38600468046804680468;
            if (((f385804680468046804680468 + i3) * i3) % f38570426 != f385904680468046804680468) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = m1039404680468046804680468();
            }
        }
        while (i < r0) {
            this.f3865041C041C.mo10420046B046B046B046B046B(enumC0512.m1027304670467());
            i2 = f38600468046804680468;
            if ((i2 * (f385804680468046804680468 + i2)) % f38570426 != 0) {
                f38600468046804680468 = 97;
                f385904680468046804680468 = m1039404680468046804680468();
            }
        }
        this.f3863041C041C041C.edit().clear().apply();
        this.f3862041C041C041C041C = null;
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ѧ046704670467ѧ0467ѧ, reason: contains not printable characters */
    public final String m103980467046704670467(String key, String str) {
        if (((f38600468046804680468 + m1038504260426()) * f38600468046804680468) % f38570426 != f385904680468046804680468) {
            int iM1039404680468046804680468 = m1039404680468046804680468();
            f38600468046804680468 = iM1039404680468046804680468;
            f385904680468046804680468 = 85;
            if (((f385804680468046804680468 + iM1039404680468046804680468) * iM1039404680468046804680468) % m103950468046804680468() != f385904680468046804680468) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = m1039404680468046804680468();
            }
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f3863041C041C041C.getString(key, str);
    }

    /* JADX INFO: renamed from: ѧ04670467ѧѧ0467ѧ, reason: contains not printable characters */
    public final byte[] m10399046704670467(EnumC0512 colorBox, String key, byte[] bArr) {
        Intrinsics.checkNotNullParameter(colorBox, "colorBox");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            SharedPreferences sharedPreferencesM1038804670467 = m1038804670467(colorBox);
            if (((m1039404680468046804680468() + f385804680468046804680468) * m1039404680468046804680468()) % f38570426 != f385904680468046804680468) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = 5;
            }
            String string = sharedPreferencesM1038804670467.getString(C0709.m11268047F047F047F(key), null);
            if (string != null) {
                byte[] bArrMo10422046B046B046B046B = this.f3865041C041C.mo10422046B046B046B046B(colorBox.m1027304670467(), C0709.m11267047F047F047F(string));
                int i = f38600468046804680468;
                if ((i * (f385804680468046804680468 + i)) % f38570426 != 0) {
                    f38600468046804680468 = m1039404680468046804680468();
                    f385904680468046804680468 = 57;
                }
                if (bArrMo10422046B046B046B046B != null) {
                    return bArrMo10422046B046B046B046B;
                }
            }
            return bArr;
        } catch (Exception e) {
            C0691.m11147047F047F047F(e);
            return bArr;
        }
    }

    /* JADX INFO: renamed from: ѧ04670467ѧѧѧ0467, reason: contains not printable characters */
    public final void m10400046704670467(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = f38600468046804680468;
        if ((i * (f385804680468046804680468 + i)) % f38570426 != 0) {
            f38600468046804680468 = 96;
            f385904680468046804680468 = 66;
        }
        Intrinsics.checkNotNullParameter(value, "value");
        String strM11263047F047F047F047F = C0709.m11263047F047F047F047F(value);
        m1040804670467(EnumC0512.f3745041C041C, m1039204670467(key), C0709.m11266047F047F047F(strM11263047F047F047F047F));
        m1040604670467(m10390046704670467(key), strM11263047F047F047F047F);
    }

    /* JADX INFO: renamed from: ѧ0467ѧ0467ѧ0467ѧ, reason: contains not printable characters */
    public final InterfaceC0540 m10401046704670467() {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f38600468046804680468 = m1039404680468046804680468();
                while (true) {
                    try {
                        int[] iArr2 = new int[-1];
                    } catch (Exception unused2) {
                        f38600468046804680468 = m1039404680468046804680468();
                        if (((f38600468046804680468 + f385804680468046804680468) * f38600468046804680468) % f38570426 != m103860426()) {
                            f38600468046804680468 = m1039404680468046804680468();
                            f385904680468046804680468 = 18;
                        }
                        InterfaceC0540 interfaceC0540 = this.f3865041C041C;
                        int i = f38600468046804680468;
                        if (((f385804680468046804680468 + i) * i) % f38570426 != f385904680468046804680468) {
                            f38600468046804680468 = 66;
                            f385904680468046804680468 = m1039404680468046804680468();
                        }
                        return interfaceC0540;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ѧ0467ѧ0467ѧѧ0467, reason: contains not printable characters */
    public final void m10402046704670467(EnumC0512 colorBox, String key) {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f38600468046804680468 = m1039404680468046804680468();
                int i = 3;
                while (true) {
                    try {
                        i /= 0;
                    } catch (Exception unused2) {
                        f38600468046804680468 = 81;
                        while (true) {
                            try {
                                i /= 0;
                            } catch (Exception unused3) {
                                f38600468046804680468 = m1039404680468046804680468();
                                Intrinsics.checkNotNullParameter(colorBox, "colorBox");
                                Intrinsics.checkNotNullParameter(key, "key");
                                SharedPreferences sharedPreferencesM1038804670467 = m1038804670467(colorBox);
                                if (((f38600468046804680468 + f385804680468046804680468) * f38600468046804680468) % f38570426 != f385904680468046804680468) {
                                    int iM1039404680468046804680468 = m1039404680468046804680468();
                                    if (((f38600468046804680468 + m1038504260426()) * f38600468046804680468) % m103950468046804680468() != f385904680468046804680468) {
                                        f38600468046804680468 = m1039404680468046804680468();
                                        f385904680468046804680468 = m1039404680468046804680468();
                                    }
                                    f38600468046804680468 = iM1039404680468046804680468;
                                    f385904680468046804680468 = m1039404680468046804680468();
                                }
                                sharedPreferencesM1038804670467.edit().remove(C0709.m11268047F047F047F(key)).apply();
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ѧ0467ѧѧѧѧ0467, reason: contains not printable characters */
    public final void m1040304670467(EnumC0512 colorBox, String key, byte[] value) {
        Intrinsics.checkNotNullParameter(colorBox, "colorBox");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            m1038804670467(colorBox).edit().putString(C0709.m11268047F047F047F(key), C0685.m11118043B043B043B(this.f3865041C041C.mo10427046B046B046B(colorBox.m1027304670467(), value))).apply();
            if (((f38600468046804680468 + m1038504260426()) * f38600468046804680468) % f38570426 != f385904680468046804680468) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = 56;
            }
            int i = f38600468046804680468;
            if ((i * (m1038504260426() + i)) % f38570426 != 0) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = m1039404680468046804680468();
            }
        } catch (Exception e) {
            C0691.m11147047F047F047F(e);
            int i2 = f38600468046804680468;
            if (((f385804680468046804680468 + i2) * i2) % m103950468046804680468() != f385904680468046804680468) {
                f38600468046804680468 = 98;
                f385904680468046804680468 = 32;
            }
        }
    }

    /* JADX INFO: renamed from: ѧѧ0467046704670467ѧ, reason: contains not printable characters */
    public final String m104040467046704670467(EnumC0512 colorBox, String key, String str) {
        Intrinsics.checkNotNullParameter(colorBox, "colorBox");
        Intrinsics.checkNotNullParameter(key, "key");
        int i = f38600468046804680468;
        if (((f385804680468046804680468 + i) * i) % f38570426 != f385904680468046804680468) {
            f38600468046804680468 = m1039404680468046804680468();
            f385904680468046804680468 = 51;
        }
        try {
            String string = m1038804670467(colorBox).getString(C0709.m11268047F047F047F(key), null);
            if (string == null) {
                return str;
            }
            int i2 = f38600468046804680468;
            if ((i2 * (f385804680468046804680468 + i2)) % f38570426 != 0) {
                f38600468046804680468 = 99;
                f385904680468046804680468 = m1039404680468046804680468();
            }
            String str2 = new String(this.f3865041C041C.mo10422046B046B046B046B(colorBox.m1027304670467(), C0709.m11267047F047F047F(string)), Charsets.UTF_8);
            int i3 = f38600468046804680468;
            if (((f385804680468046804680468 + i3) * i3) % f38570426 != f385904680468046804680468) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = 14;
            }
            return str2;
        } catch (Exception e) {
            C0691.m11147047F047F047F(e);
            return str;
        }
    }

    /* JADX INFO: renamed from: ѧѧ04670467ѧѧ0467, reason: contains not printable characters */
    public final void m10405046704670467(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorRemove = this.f3863041C041C041C.edit().remove(key);
        int i = f38600468046804680468;
        if (((f385804680468046804680468 + i) * i) % f38570426 != f385904680468046804680468) {
            f38600468046804680468 = m1039404680468046804680468();
            f385904680468046804680468 = m1039404680468046804680468();
        }
        editorRemove.apply();
        int i2 = f38600468046804680468;
        if ((i2 * (f385804680468046804680468 + i2)) % m103950468046804680468() != 0) {
            f38600468046804680468 = 69;
            if (((f385804680468046804680468 + 69) * 69) % f38570426 != f385904680468046804680468) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = m1039404680468046804680468();
            }
            f385904680468046804680468 = 99;
        }
    }

    /* JADX INFO: renamed from: ѧѧ0467ѧѧѧ0467, reason: contains not printable characters */
    public final void m1040604670467(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            throw null;
        } catch (Exception unused) {
            f38600468046804680468 = 8;
            this.f3863041C041C041C.edit().putString(key, value).apply();
            try {
                throw null;
            } catch (Exception unused2) {
                f38600468046804680468 = 99;
                if ((99 * (f385804680468046804680468 + 99)) % f38570426 != 0) {
                    f38600468046804680468 = 82;
                    f385904680468046804680468 = m1039404680468046804680468();
                }
                try {
                    throw null;
                } catch (Exception unused3) {
                    f38600468046804680468 = 80;
                    while (true) {
                        try {
                            int[] iArr = new int[-1];
                        } catch (Exception unused4) {
                            f38600468046804680468 = m1039404680468046804680468();
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ѧѧѧ046704670467ѧ, reason: contains not printable characters */
    public final String m10407046704670467(String key) {
        int i = f38600468046804680468;
        if (((f385804680468046804680468 + i) * i) % f38570426 != f385904680468046804680468) {
            f38600468046804680468 = 82;
            f385904680468046804680468 = 38;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        String strM103870467046704670467 = m103870467046704670467(this, EnumC0512.f3745041C041C, m1039204670467(key), null, 4, null);
        String strM10389046704670467 = m10389046704670467(this, m10390046704670467(key), null, 2, null);
        if (strM103870467046704670467 != null) {
            int iM1039404680468046804680468 = m1039404680468046804680468();
            if ((iM1039404680468046804680468 * (f385804680468046804680468 + iM1039404680468046804680468)) % f38570426 != 0) {
                f38600468046804680468 = 13;
                f385904680468046804680468 = m1039404680468046804680468();
            }
            if (strM10389046704670467 != null) {
                boolean zAreEqual = Intrinsics.areEqual(strM103870467046704670467, C0709.m11266047F047F047F(strM10389046704670467));
                int i2 = f38600468046804680468;
                if ((i2 * (f385804680468046804680468 + i2)) % m103950468046804680468() != 0) {
                    f38600468046804680468 = 44;
                    f385904680468046804680468 = 29;
                }
                if (zAreEqual) {
                    return new String(C0709.m11267047F047F047F(strM10389046704670467), Charsets.UTF_8);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ѧѧѧ0467ѧѧ0467, reason: contains not printable characters */
    public final void m1040804670467(EnumC0512 colorBox, String key, String value) {
        Intrinsics.checkNotNullParameter(colorBox, "colorBox");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        try {
            InterfaceC0540 interfaceC0540 = this.f3865041C041C;
            int i = f38600468046804680468;
            int i2 = f385804680468046804680468;
            int i3 = (i + i2) * i;
            int i4 = i * (i2 + i);
            int i5 = f38570426;
            if (i4 % i5 != 0) {
                f38600468046804680468 = 6;
                f385904680468046804680468 = 20;
            }
            if (i3 % i5 != f385904680468046804680468) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = m1039404680468046804680468();
            }
            m1038804670467(colorBox).edit().putString(C0709.m11268047F047F047F(key), C0685.m11118043B043B043B(interfaceC0540.mo10427046B046B046B(colorBox.m1027304670467(), bytes))).apply();
            int i6 = f38600468046804680468;
            if (((f385804680468046804680468 + i6) * i6) % m103950468046804680468() != f385904680468046804680468) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = m1039404680468046804680468();
            }
        } catch (Exception e) {
            C0691.m11147047F047F047F(e);
        }
    }

    /* JADX INFO: renamed from: ѧѧѧѧѧ0467ѧ, reason: contains not printable characters */
    public final boolean m104090467(EnumC0512 colorBox, String key) {
        int i = f38600468046804680468;
        if ((i * (f385804680468046804680468 + i)) % f38570426 != 0) {
            f38600468046804680468 = m1039404680468046804680468();
            f385904680468046804680468 = 24;
            int iM1039404680468046804680468 = m1039404680468046804680468();
            if ((iM1039404680468046804680468 * (m1038504260426() + iM1039404680468046804680468)) % f38570426 != 0) {
                f38600468046804680468 = m1039404680468046804680468();
                f385904680468046804680468 = 9;
            }
        }
        Intrinsics.checkNotNullParameter(colorBox, "colorBox");
        Intrinsics.checkNotNullParameter(key, "key");
        return m1038804670467(colorBox).contains(C0709.m11268047F047F047F(key));
    }
}
