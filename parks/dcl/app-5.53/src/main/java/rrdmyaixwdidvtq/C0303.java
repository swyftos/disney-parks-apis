package rrdmyaixwdidvtq;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.analytics.ecommerce.ProductAction;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλλλπλ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0011\u0010\u0019\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J$\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u0010$\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010&\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001eJ$\u0010'\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001eJ\u0011\u0010(\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\b\u0010)\u001a\u00020\u000eH\u0002J\u001e\u0010*\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020!J\u0016\u0010,\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u001eJ\u0016\u0010-\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u001eJ\u001e\u0010.\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u001eJ\u0016\u0010/\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u00100\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, d2 = {"Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "crypto", "Lcom/inmobile/sse/core/crypto/ICrypto;", "sharedPrefs", "Landroid/content/SharedPreferences;", "secureStores", "", "(Lkotlinx/coroutines/CoroutineScope;Lcom/inmobile/sse/core/crypto/ICrypto;Landroid/content/SharedPreferences;Ljava/util/List;)V", "getCrypto", "()Lcom/inmobile/sse/core/crypto/ICrypto;", "initJob", "Lkotlinx/coroutines/Job;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "getSecureStores", "()Ljava/util/List;", "getSharedPrefs", "()Landroid/content/SharedPreferences;", "clear", "", "colorBox", "Lcom/inmobile/sse/core/storage/ColorBoxes;", "destroy", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exists", "", "key", "", "getBox", "getBytes", "", "default", "getChecksumKey", "getPlainText", "getShaKey", "getSigfile", "getString", "initialize", "launchInitJob", "putBytes", "value", "putPlainText", "putSigfile", "putString", ProductAction.ACTION_REMOVE, "removePlainText", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nSecurePreferencesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecurePreferencesImpl.kt\ncom/inmobile/sse/core/storage/SecurePreferencesImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,179:1\n1#2:180\n13579#3,2:181\n*S KotlinDebug\n*F\n+ 1 SecurePreferencesImpl.kt\ncom/inmobile/sse/core/storage/SecurePreferencesImpl\n*L\n158#1:181,2\n*E\n"})
public final class C0303 {

    /* JADX INFO: renamed from: Ц0426ЦЦЦЦЦ, reason: contains not printable characters */
    public static int f11940426 = 2;

    /* JADX INFO: renamed from: Ѩ04680468Ѩ046804680468, reason: contains not printable characters */
    public static int f119504680468046804680468 = 1;

    /* JADX INFO: renamed from: ѨѨ04680468046804680468, reason: contains not printable characters */
    public static int f119604680468046804680468 = 0;

    /* JADX INFO: renamed from: ѨѨ0468Ѩ046804680468, reason: contains not printable characters */
    public static int f11970468046804680468 = 80;

    /* JADX INFO: renamed from: М041C041C041C041CМ041C, reason: contains not printable characters */
    private final CoroutineScope f1198041C041C041C041C041C;

    /* JADX INFO: renamed from: М041C041CММ041C041C, reason: contains not printable characters */
    private volatile Job f1199041C041C041C041C;

    /* JADX INFO: renamed from: М041CМММ041C041C, reason: contains not printable characters */
    private final SharedPreferences f1200041C041C041C;

    /* JADX INFO: renamed from: ММ041CММ041C041C, reason: contains not printable characters */
    private final List<SharedPreferences> f1201041C041C041C;

    /* JADX INFO: renamed from: МММММ041C041C, reason: contains not printable characters */
    private final InterfaceC0307 f1202041C041C;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλλλπλ$πλλλλπλ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.storage.SecurePreferencesImpl", f = "SecurePreferencesImpl.kt", i = {0}, l = {154}, m = "destroy", n = {"this"}, s = {"L$0"})
    public static final class C0304 extends ContinuationImpl {

        /* JADX INFO: renamed from: М041C041C041CМ041C041C, reason: contains not printable characters */
        public int f1203041C041C041C041C041C;

        /* JADX INFO: renamed from: М041CМ041CМ041C041C, reason: contains not printable characters */
        public /* synthetic */ Object f1204041C041C041C041C;

        /* JADX INFO: renamed from: МММ041CМ041C041C, reason: contains not printable characters */
        public Object f1206041C041C041C;

        public C0304(Continuation<? super C0304> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Ц04260426Ц04260426Ц, reason: contains not printable characters */
        public static int m30800426042604260426() {
            return 2;
        }

        /* JADX INFO: renamed from: Ц0426ЦЦ04260426Ц, reason: contains not printable characters */
        public static int m3081042604260426() {
            return 0;
        }

        /* JADX INFO: renamed from: ЦЦ0426Ц04260426Ц, reason: contains not printable characters */
        public static int m3082042604260426() {
            return 1;
        }

        /* JADX INFO: renamed from: ЦЦЦЦ04260426Ц, reason: contains not printable characters */
        public static int m308304260426() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            this.f1204041C041C041C041C = obj;
            this.f1203041C041C041C041C041C |= Integer.MIN_VALUE;
            C0303 c0303 = C0303.this;
            if (((m308304260426() + m3082042604260426()) * m308304260426()) % m30800426042604260426() != m3081042604260426()) {
                int iM308304260426 = ((m308304260426() + m3082042604260426()) * m308304260426()) % m30800426042604260426();
                m3081042604260426();
                int iM308304260427 = m308304260426();
                int iM3082042604260426 = (iM308304260427 * (m3082042604260426() + iM308304260427)) % m30800426042604260426();
            }
            return c0303.m30670467046704670467(this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ππλλλπλ$πππππλλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.storage.SecurePreferencesImpl$launchInitJob$1", f = "SecurePreferencesImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0305 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ММММ041C041C041C, reason: contains not printable characters */
        public int f1208041C041C041C;

        public C0305(Continuation<? super C0305> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: Ц04260426042604260426Ц, reason: contains not printable characters */
        public static int m308404260426042604260426() {
            return 0;
        }

        /* JADX INFO: renamed from: Ц0426ЦЦЦЦ0426, reason: contains not printable characters */
        public static int m308504260426() {
            return 2;
        }

        /* JADX INFO: renamed from: ЦЦ0426042604260426Ц, reason: contains not printable characters */
        public static int m30860426042604260426() {
            return 94;
        }

        /* JADX INFO: renamed from: ЦЦЦЦЦЦ0426, reason: contains not printable characters */
        public static int m30870426() {
            return 1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0305 c0305 = C0303.this.new C0305(continuation);
            int iM30860426042604260426 = m30860426042604260426();
            int iM30870426 = m30870426();
            int iM30860426042604260427 = m30860426042604260426();
            int iM30870427 = (iM30860426042604260427 * (m30870426() + iM30860426042604260427)) % m308504260426();
            int iM30860426042604260428 = (iM30860426042604260426 + iM30870426) * m30860426042604260426();
            int iM30860426042604260429 = ((m30860426042604260426() + m30870426()) * m30860426042604260426()) % m308504260426();
            m308404260426042604260426();
            int iM308504260426 = iM30860426042604260428 % m308504260426();
            m308404260426042604260426();
            return c0305;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM30860426042604260426 = m30860426042604260426();
            int iM30870426 = (iM30860426042604260426 * (m30870426() + iM30860426042604260426)) % m308504260426();
            return m3088046704670467((CoroutineScope) obj, (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            int iM30860426042604260426 = ((m30860426042604260426() + m30870426()) * m30860426042604260426()) % m308504260426();
            m308404260426042604260426();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1208041C041C041C != 0) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM30860426042604260427 = m30860426042604260426();
                int iM30870426 = (iM30860426042604260427 * (m30870426() + iM30860426042604260427)) % m308504260426();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            EnumC0279[] enumC0279ArrValues = EnumC0279.values();
            int length = enumC0279ArrValues.length;
            int i = 0;
            while (i < length) {
                C0303.this.m3071046704670467().mo3095046B046B046B046B(enumC0279ArrValues[i].m294304670467());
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
        public final Object m3088046704670467(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            C0305 c0305Create = create(coroutineScope, continuation);
            if (((m30860426042604260426() + m30870426()) * m30860426042604260426()) % m308504260426() != m308404260426042604260426()) {
                int iM30860426042604260426 = m30860426042604260426();
                if ((iM30860426042604260426 * (m30870426() + iM30860426042604260426)) % m308504260426() != 0) {
                    int iM30860426042604260427 = m30860426042604260426();
                    int iM30870426 = (iM30860426042604260427 * (m30870426() + iM30860426042604260427)) % m308504260426();
                }
            }
            return c0305Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0303(CoroutineScope coroutineScope, InterfaceC0307 interfaceC0307, SharedPreferences sharedPreferences, List<? extends SharedPreferences> list) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(interfaceC0307, "crypto");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPrefs");
        Intrinsics.checkNotNullParameter(list, "secureStores");
        this.f1198041C041C041C041C041C = coroutineScope;
        this.f1202041C041C = interfaceC0307;
        this.f1200041C041C041C = sharedPreferences;
        this.f1201041C041C041C = list;
        this.f1199041C041C041C041C = m30630467();
    }

    /* JADX INFO: renamed from: Ц0426Ц0426ЦЦЦ, reason: contains not printable characters */
    public static int m305504260426() {
        return 1;
    }

    /* JADX INFO: renamed from: ЦЦ0426ЦЦЦЦ, reason: contains not printable characters */
    public static int m30560426() {
        return 0;
    }

    /* JADX INFO: renamed from: ѧ0467ѧ046704670467ѧ, reason: contains not printable characters */
    public static /* synthetic */ String m30570467046704670467(C0303 c0303, EnumC0279 enumC0279, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            int i2 = f11970468046804680468;
            if ((i2 * (f119504680468046804680468 + i2)) % m30650468046804680468() != 0) {
                f11970468046804680468 = 4;
                f119604680468046804680468 = m306404680468046804680468();
            }
            str2 = null;
        }
        return c0303.m30740467046704670467(enumC0279, str, str2);
    }

    /* JADX INFO: renamed from: ѧ0467ѧѧѧ0467ѧ, reason: contains not printable characters */
    private final SharedPreferences m305804670467(EnumC0279 enumC0279) {
        int i = f11970468046804680468;
        if (((f119504680468046804680468 + i) * i) % f11940426 != f119604680468046804680468) {
            int iM306404680468046804680468 = m306404680468046804680468();
            f11970468046804680468 = iM306404680468046804680468;
            if ((iM306404680468046804680468 * (f119504680468046804680468 + iM306404680468046804680468)) % f11940426 != 0) {
                f11970468046804680468 = 2;
                f119604680468046804680468 = m306404680468046804680468();
            }
            f119604680468046804680468 = m306404680468046804680468();
        }
        return this.f1201041C041C041C.get(enumC0279.ordinal());
    }

    /* JADX INFO: renamed from: ѧѧ04670467ѧ0467ѧ, reason: contains not printable characters */
    public static /* synthetic */ String m3059046704670467(C0303 c0303, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            int iM306404680468046804680468 = m306404680468046804680468();
            if ((iM306404680468046804680468 * (f119504680468046804680468 + iM306404680468046804680468)) % f11940426 != 0) {
                f11970468046804680468 = 37;
                f119604680468046804680468 = 66;
            }
            str2 = null;
        }
        int iM305504260426 = f11970468046804680468 + m305504260426();
        int i2 = f11970468046804680468;
        int i3 = f11940426;
        int i4 = (iM305504260426 * i2) % i3;
        int i5 = f119604680468046804680468;
        if ((i2 * (f119504680468046804680468 + i2)) % i3 != 0) {
            f11970468046804680468 = 76;
            f119604680468046804680468 = 57;
        }
        if (i4 != i5) {
            f11970468046804680468 = 51;
            f119604680468046804680468 = 65;
        }
        return c0303.m30680467046704670467(str, str2);
    }

    /* JADX INFO: renamed from: ѧѧ0467ѧ04670467ѧ, reason: contains not printable characters */
    private final String m3060046704670467(String str) {
        try {
            throw null;
        } catch (Exception unused) {
            f11970468046804680468 = m306404680468046804680468();
            String str2 = "fa3ec31b-1426-4a83-b452-60df3ccb83cd" + str;
            int i = f11970468046804680468;
            if (((f119504680468046804680468 + i) * i) % f11940426 != f119604680468046804680468) {
                f11970468046804680468 = 45;
                f119604680468046804680468 = m306404680468046804680468();
                if (((m306404680468046804680468() + f119504680468046804680468) * m306404680468046804680468()) % m30650468046804680468() != f119604680468046804680468) {
                    f11970468046804680468 = 75;
                    f119604680468046804680468 = 43;
                }
            }
            return C0476.m3938047F047F047F(str2);
        }
    }

    /* JADX INFO: renamed from: ѧѧ0467ѧѧ0467ѧ, reason: contains not printable characters */
    public static /* synthetic */ byte[] m306104670467(C0303 c0303, EnumC0279 enumC0279, String str, byte[] bArr, int i, Object obj) {
        if ((i & 4) != 0) {
            bArr = null;
        }
        int iM306404680468046804680468 = m306404680468046804680468();
        int i2 = f119504680468046804680468;
        if ((iM306404680468046804680468 * (iM306404680468046804680468 + i2)) % f11940426 != 0) {
            int i3 = f11970468046804680468;
            if (((i2 + i3) * i3) % m30650468046804680468() != f119604680468046804680468) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = 69;
            }
            f11970468046804680468 = 98;
            f119604680468046804680468 = m306404680468046804680468();
        }
        return c0303.m3069046704670467(enumC0279, str, bArr);
    }

    /* JADX INFO: renamed from: ѧѧѧ0467ѧ0467ѧ, reason: contains not printable characters */
    private final String m306204670467(String str) {
        int i = f11970468046804680468;
        if (((f119504680468046804680468 + i) * i) % f11940426 != f119604680468046804680468) {
            f11970468046804680468 = m306404680468046804680468();
            f119604680468046804680468 = 15;
        }
        int i2 = f11970468046804680468;
        if (((f119504680468046804680468 + i2) * i2) % f11940426 != f119604680468046804680468) {
            f11970468046804680468 = m306404680468046804680468();
            f119604680468046804680468 = 89;
        }
        String strM3936047F047F047F = C0476.m3936047F047F047F("68d8cd61-9609-4ec6-b8f7-9cfded8b47df" + str);
        int i3 = f11970468046804680468;
        if ((i3 * (m305504260426() + i3)) % f11940426 != 0) {
            f11970468046804680468 = 27;
            f119604680468046804680468 = m306404680468046804680468();
        }
        return strM3936047F047F047F;
    }

    /* JADX INFO: renamed from: ѧѧѧѧѧѧ0467, reason: contains not printable characters */
    private final Job m30630467() {
        CoroutineScope coroutineScope = this.f1198041C041C041C041C041C;
        MainCoroutineDispatcher main = Dispatchers.getMain();
        C0305 c0305 = new C0305(null);
        int iM305504260426 = f11970468046804680468 + m305504260426();
        int i = f11970468046804680468;
        int i2 = iM305504260426 * i;
        if ((i * (f119504680468046804680468 + i)) % m30650468046804680468() != 0) {
            f11970468046804680468 = m306404680468046804680468();
            f119604680468046804680468 = m306404680468046804680468();
        }
        if (i2 % f11940426 != m30560426()) {
            f11970468046804680468 = 80;
            f119604680468046804680468 = 99;
        }
        int i3 = f11970468046804680468;
        if (((f119504680468046804680468 + i3) * i3) % m30650468046804680468() != f119604680468046804680468) {
            f11970468046804680468 = 94;
            f119604680468046804680468 = 50;
        }
        return BuildersKt.launch$default(coroutineScope, main, (CoroutineStart) null, c0305, 2, (Object) null);
    }

    /* JADX INFO: renamed from: Ѩ0468Ѩ0468046804680468, reason: contains not printable characters */
    public static int m306404680468046804680468() {
        return 28;
    }

    /* JADX INFO: renamed from: ѨѨѨ0468046804680468, reason: contains not printable characters */
    public static int m30650468046804680468() {
        return 2;
    }

    /* JADX INFO: renamed from: ѧ04670467046704670467ѧ, reason: contains not printable characters */
    public final Object m306604670467046704670467(Continuation<? super Unit> continuation) {
        Job job = this.f1199041C041C041C041C;
        if (job != null) {
            Object objJoin = job.join(continuation);
            return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
        }
        Job jobM30630467 = m30630467();
        if (((m306404680468046804680468() + f119504680468046804680468) * m306404680468046804680468()) % f11940426 != m30560426()) {
            f11970468046804680468 = m306404680468046804680468();
            f119604680468046804680468 = m306404680468046804680468();
        }
        this.f1199041C041C041C041C = jobM30630467;
        int i = f11970468046804680468;
        if ((i * (f119504680468046804680468 + i)) % f11940426 != 0) {
            f11970468046804680468 = 25;
            int iM306404680468046804680468 = m306404680468046804680468();
            f119604680468046804680468 = iM306404680468046804680468;
            int i2 = f11970468046804680468;
            if (((f119504680468046804680468 + i2) * i2) % f11940426 != iM306404680468046804680468) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = 80;
            }
        }
        Object objJoin2 = jobM30630467.join(continuation);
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
    public final Object m30670467046704670467(Continuation<? super Unit> continuation) {
        C0304 c0304;
        Object obj;
        Iterator<SharedPreferences> it;
        int i;
        int i2;
        int i3;
        if (continuation instanceof C0304) {
            c0304 = (C0304) continuation;
            int i4 = c0304.f1203041C041C041C041C041C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0304.f1203041C041C041C041C041C = i4 - Integer.MIN_VALUE;
            } else {
                c0304 = new C0304(continuation);
            }
        } else {
            c0304 = new C0304(continuation);
        }
        Object obj2 = c0304.f1204041C041C041C041C;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c0304.f1203041C041C041C041C041C;
        try {
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj2);
                Job job = this.f1199041C041C041C041C;
                if (job != null) {
                    int iM306404680468046804680468 = m306404680468046804680468();
                    if ((iM306404680468046804680468 * (f119504680468046804680468 + iM306404680468046804680468)) % f11940426 != 0) {
                        f11970468046804680468 = 37;
                        f119604680468046804680468 = 1;
                    }
                    Result.Companion companion = Result.Companion;
                    c0304.f1206041C041C041C = this;
                    c0304.f1203041C041C041C041C041C = 1;
                    if (JobKt.cancelAndJoin(job, c0304) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                it = this.f1201041C041C041C.iterator();
                while (it.hasNext()) {
                    it.next().edit().clear().apply();
                    i3 = f11970468046804680468;
                    if (((f119504680468046804680468 + i3) * i3) % f11940426 != f119604680468046804680468) {
                        f11970468046804680468 = m306404680468046804680468();
                        f119604680468046804680468 = m306404680468046804680468();
                    }
                }
                for (EnumC0279 enumC0279 : EnumC0279.values()) {
                    this.f1202041C041C.mo3090046B046B046B046B046B(enumC0279.m294304670467());
                    i2 = f11970468046804680468;
                    if ((i2 * (f119504680468046804680468 + i2)) % f11940426 != 0) {
                        f11970468046804680468 = 97;
                        f119604680468046804680468 = m306404680468046804680468();
                    }
                }
                this.f1200041C041C041C.edit().clear().apply();
                this.f1199041C041C041C041C = null;
                return Unit.INSTANCE;
            }
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0303) c0304.f1206041C041C041C;
            ResultKt.throwOnFailure(obj2);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            C0482.m3982047F047F(th2);
        }
        Result.box-impl(obj);
        it = this.f1201041C041C041C.iterator();
        while (it.hasNext()) {
            it.next().edit().clear().apply();
            i3 = f11970468046804680468;
            if (((f119504680468046804680468 + i3) * i3) % f11940426 != f119604680468046804680468) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = m306404680468046804680468();
            }
        }
        while (i < r0) {
            this.f1202041C041C.mo3090046B046B046B046B046B(enumC0279.m294304670467());
            i2 = f11970468046804680468;
            if ((i2 * (f119504680468046804680468 + i2)) % f11940426 != 0) {
                f11970468046804680468 = 97;
                f119604680468046804680468 = m306404680468046804680468();
            }
        }
        this.f1200041C041C041C.edit().clear().apply();
        this.f1199041C041C041C041C = null;
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ѧ046704670467ѧ0467ѧ, reason: contains not printable characters */
    public final String m30680467046704670467(String str, String str2) {
        if (((f11970468046804680468 + m305504260426()) * f11970468046804680468) % f11940426 != f119604680468046804680468) {
            int iM306404680468046804680468 = m306404680468046804680468();
            f11970468046804680468 = iM306404680468046804680468;
            f119604680468046804680468 = 85;
            if (((f119504680468046804680468 + iM306404680468046804680468) * iM306404680468046804680468) % m30650468046804680468() != f119604680468046804680468) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = m306404680468046804680468();
            }
        }
        Intrinsics.checkNotNullParameter(str, "key");
        return this.f1200041C041C041C.getString(str, str2);
    }

    /* JADX INFO: renamed from: ѧ04670467ѧѧ0467ѧ, reason: contains not printable characters */
    public final byte[] m3069046704670467(EnumC0279 enumC0279, String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(enumC0279, "colorBox");
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            SharedPreferences sharedPreferencesM305804670467 = m305804670467(enumC0279);
            if (((m306404680468046804680468() + f119504680468046804680468) * m306404680468046804680468()) % f11940426 != f119604680468046804680468) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = 5;
            }
            String string = sharedPreferencesM305804670467.getString(C0476.m3938047F047F047F(str), null);
            if (string != null) {
                byte[] bArrMo3092046B046B046B046B = this.f1202041C041C.mo3092046B046B046B046B(enumC0279.m294304670467(), C0476.m3937047F047F047F(string));
                int i = f11970468046804680468;
                if ((i * (f119504680468046804680468 + i)) % f11940426 != 0) {
                    f11970468046804680468 = m306404680468046804680468();
                    f119604680468046804680468 = 57;
                }
                if (bArrMo3092046B046B046B046B != null) {
                    return bArrMo3092046B046B046B046B;
                }
            }
            return bArr;
        } catch (Exception e) {
            C0458.m3817047F047F047F(e);
            return bArr;
        }
    }

    /* JADX INFO: renamed from: ѧ04670467ѧѧѧ0467, reason: contains not printable characters */
    public final void m3070046704670467(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        int i = f11970468046804680468;
        if ((i * (f119504680468046804680468 + i)) % f11940426 != 0) {
            f11970468046804680468 = 96;
            f119604680468046804680468 = 66;
        }
        Intrinsics.checkNotNullParameter(str2, "value");
        String strM3933047F047F047F047F = C0476.m3933047F047F047F047F(str2);
        m307804670467(EnumC0279.f1082041C041C, m306204670467(str), C0476.m3936047F047F047F(strM3933047F047F047F047F));
        m307604670467(m3060046704670467(str), strM3933047F047F047F047F);
    }

    /* JADX INFO: renamed from: ѧ0467ѧ0467ѧ0467ѧ, reason: contains not printable characters */
    public final InterfaceC0307 m3071046704670467() {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f11970468046804680468 = m306404680468046804680468();
                while (true) {
                    try {
                        int[] iArr2 = new int[-1];
                    } catch (Exception unused2) {
                        f11970468046804680468 = m306404680468046804680468();
                        if (((f11970468046804680468 + f119504680468046804680468) * f11970468046804680468) % f11940426 != m30560426()) {
                            f11970468046804680468 = m306404680468046804680468();
                            f119604680468046804680468 = 18;
                        }
                        InterfaceC0307 interfaceC0307 = this.f1202041C041C;
                        int i = f11970468046804680468;
                        if (((f119504680468046804680468 + i) * i) % f11940426 != f119604680468046804680468) {
                            f11970468046804680468 = 66;
                            f119604680468046804680468 = m306404680468046804680468();
                        }
                        return interfaceC0307;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ѧ0467ѧ0467ѧѧ0467, reason: contains not printable characters */
    public final void m3072046704670467(EnumC0279 enumC0279, String str) {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f11970468046804680468 = m306404680468046804680468();
                int i = 3;
                while (true) {
                    try {
                        i /= 0;
                    } catch (Exception unused2) {
                        f11970468046804680468 = 81;
                        while (true) {
                            try {
                                i /= 0;
                            } catch (Exception unused3) {
                                f11970468046804680468 = m306404680468046804680468();
                                Intrinsics.checkNotNullParameter(enumC0279, "colorBox");
                                Intrinsics.checkNotNullParameter(str, "key");
                                SharedPreferences sharedPreferencesM305804670467 = m305804670467(enumC0279);
                                if (((f11970468046804680468 + f119504680468046804680468) * f11970468046804680468) % f11940426 != f119604680468046804680468) {
                                    int iM306404680468046804680468 = m306404680468046804680468();
                                    if (((f11970468046804680468 + m305504260426()) * f11970468046804680468) % m30650468046804680468() != f119604680468046804680468) {
                                        f11970468046804680468 = m306404680468046804680468();
                                        f119604680468046804680468 = m306404680468046804680468();
                                    }
                                    f11970468046804680468 = iM306404680468046804680468;
                                    f119604680468046804680468 = m306404680468046804680468();
                                }
                                sharedPreferencesM305804670467.edit().remove(C0476.m3938047F047F047F(str)).apply();
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ѧ0467ѧѧѧѧ0467, reason: contains not printable characters */
    public final void m307304670467(EnumC0279 enumC0279, String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(enumC0279, "colorBox");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(bArr, "value");
        try {
            m305804670467(enumC0279).edit().putString(C0476.m3938047F047F047F(str), C0452.m3788043B043B043B(this.f1202041C041C.mo3097046B046B046B(enumC0279.m294304670467(), bArr))).apply();
            if (((f11970468046804680468 + m305504260426()) * f11970468046804680468) % f11940426 != f119604680468046804680468) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = 56;
            }
            int i = f11970468046804680468;
            if ((i * (m305504260426() + i)) % f11940426 != 0) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = m306404680468046804680468();
            }
        } catch (Exception e) {
            C0458.m3817047F047F047F(e);
            int i2 = f11970468046804680468;
            if (((f119504680468046804680468 + i2) * i2) % m30650468046804680468() != f119604680468046804680468) {
                f11970468046804680468 = 98;
                f119604680468046804680468 = 32;
            }
        }
    }

    /* JADX INFO: renamed from: ѧѧ0467046704670467ѧ, reason: contains not printable characters */
    public final String m30740467046704670467(EnumC0279 enumC0279, String str, String str2) {
        Intrinsics.checkNotNullParameter(enumC0279, "colorBox");
        Intrinsics.checkNotNullParameter(str, "key");
        int i = f11970468046804680468;
        if (((f119504680468046804680468 + i) * i) % f11940426 != f119604680468046804680468) {
            f11970468046804680468 = m306404680468046804680468();
            f119604680468046804680468 = 51;
        }
        try {
            String string = m305804670467(enumC0279).getString(C0476.m3938047F047F047F(str), null);
            if (string == null) {
                return str2;
            }
            int i2 = f11970468046804680468;
            if ((i2 * (f119504680468046804680468 + i2)) % f11940426 != 0) {
                f11970468046804680468 = 99;
                f119604680468046804680468 = m306404680468046804680468();
            }
            String str3 = new String(this.f1202041C041C.mo3092046B046B046B046B(enumC0279.m294304670467(), C0476.m3937047F047F047F(string)), Charsets.UTF_8);
            int i3 = f11970468046804680468;
            if (((f119504680468046804680468 + i3) * i3) % f11940426 != f119604680468046804680468) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = 14;
            }
            return str3;
        } catch (Exception e) {
            C0458.m3817047F047F047F(e);
            return str2;
        }
    }

    /* JADX INFO: renamed from: ѧѧ04670467ѧѧ0467, reason: contains not printable characters */
    public final void m3075046704670467(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        SharedPreferences.Editor editorRemove = this.f1200041C041C041C.edit().remove(str);
        int i = f11970468046804680468;
        if (((f119504680468046804680468 + i) * i) % f11940426 != f119604680468046804680468) {
            f11970468046804680468 = m306404680468046804680468();
            f119604680468046804680468 = m306404680468046804680468();
        }
        editorRemove.apply();
        int i2 = f11970468046804680468;
        if ((i2 * (f119504680468046804680468 + i2)) % m30650468046804680468() != 0) {
            f11970468046804680468 = 69;
            if (((f119504680468046804680468 + 69) * 69) % f11940426 != f119604680468046804680468) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = m306404680468046804680468();
            }
            f119604680468046804680468 = 99;
        }
    }

    /* JADX INFO: renamed from: ѧѧ0467ѧѧѧ0467, reason: contains not printable characters */
    public final void m307604670467(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        try {
            throw null;
        } catch (Exception unused) {
            f11970468046804680468 = 8;
            this.f1200041C041C041C.edit().putString(str, str2).apply();
            try {
                throw null;
            } catch (Exception unused2) {
                f11970468046804680468 = 99;
                if ((99 * (f119504680468046804680468 + 99)) % f11940426 != 0) {
                    f11970468046804680468 = 82;
                    f119604680468046804680468 = m306404680468046804680468();
                }
                try {
                    throw null;
                } catch (Exception unused3) {
                    f11970468046804680468 = 80;
                    while (true) {
                        try {
                            int[] iArr = new int[-1];
                        } catch (Exception unused4) {
                            f11970468046804680468 = m306404680468046804680468();
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ѧѧѧ046704670467ѧ, reason: contains not printable characters */
    public final String m3077046704670467(String str) {
        int i = f11970468046804680468;
        if (((f119504680468046804680468 + i) * i) % f11940426 != f119604680468046804680468) {
            f11970468046804680468 = 82;
            f119604680468046804680468 = 38;
        }
        Intrinsics.checkNotNullParameter(str, "key");
        String strM30570467046704670467 = m30570467046704670467(this, EnumC0279.f1082041C041C, m306204670467(str), null, 4, null);
        String strM3059046704670467 = m3059046704670467(this, m3060046704670467(str), null, 2, null);
        if (strM30570467046704670467 != null) {
            int iM306404680468046804680468 = m306404680468046804680468();
            if ((iM306404680468046804680468 * (f119504680468046804680468 + iM306404680468046804680468)) % f11940426 != 0) {
                f11970468046804680468 = 13;
                f119604680468046804680468 = m306404680468046804680468();
            }
            if (strM3059046704670467 != null) {
                boolean zAreEqual = Intrinsics.areEqual(strM30570467046704670467, C0476.m3936047F047F047F(strM3059046704670467));
                int i2 = f11970468046804680468;
                if ((i2 * (f119504680468046804680468 + i2)) % m30650468046804680468() != 0) {
                    f11970468046804680468 = 44;
                    f119604680468046804680468 = 29;
                }
                if (zAreEqual) {
                    return new String(C0476.m3937047F047F047F(strM3059046704670467), Charsets.UTF_8);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ѧѧѧ0467ѧѧ0467, reason: contains not printable characters */
    public final void m307804670467(EnumC0279 enumC0279, String str, String str2) {
        Intrinsics.checkNotNullParameter(enumC0279, "colorBox");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        try {
            InterfaceC0307 interfaceC0307 = this.f1202041C041C;
            int i = f11970468046804680468;
            int i2 = f119504680468046804680468;
            int i3 = (i + i2) * i;
            int i4 = i * (i2 + i);
            int i5 = f11940426;
            if (i4 % i5 != 0) {
                f11970468046804680468 = 6;
                f119604680468046804680468 = 20;
            }
            if (i3 % i5 != f119604680468046804680468) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = m306404680468046804680468();
            }
            m305804670467(enumC0279).edit().putString(C0476.m3938047F047F047F(str), C0452.m3788043B043B043B(interfaceC0307.mo3097046B046B046B(enumC0279.m294304670467(), bytes))).apply();
            int i6 = f11970468046804680468;
            if (((f119504680468046804680468 + i6) * i6) % m30650468046804680468() != f119604680468046804680468) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = m306404680468046804680468();
            }
        } catch (Exception e) {
            C0458.m3817047F047F047F(e);
        }
    }

    /* JADX INFO: renamed from: ѧѧѧѧѧ0467ѧ, reason: contains not printable characters */
    public final boolean m30790467(EnumC0279 enumC0279, String str) {
        int i = f11970468046804680468;
        if ((i * (f119504680468046804680468 + i)) % f11940426 != 0) {
            f11970468046804680468 = m306404680468046804680468();
            f119604680468046804680468 = 24;
            int iM306404680468046804680468 = m306404680468046804680468();
            if ((iM306404680468046804680468 * (m305504260426() + iM306404680468046804680468)) % f11940426 != 0) {
                f11970468046804680468 = m306404680468046804680468();
                f119604680468046804680468 = 9;
            }
        }
        Intrinsics.checkNotNullParameter(enumC0279, "colorBox");
        Intrinsics.checkNotNullParameter(str, "key");
        return m305804670467(enumC0279).contains(C0476.m3938047F047F047F(str));
    }
}
