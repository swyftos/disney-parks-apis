package S3;

import Ka.p;
import U3.C1869d;
import Ua.C1878d;
import Xa.C2042c0;
import Xa.C2055j;
import Xa.C2057k;
import Xa.InterfaceC2085y0;
import Xa.L;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import com.disney.id.android.C2535d;
import com.disney.id.android.C2552p;
import com.disney.id.android.Guest;
import com.disney.id.android.InterfaceC2537f;
import com.disney.id.android.InterfaceC2542k;
import com.disney.id.android.Profile;
import com.disney.id.android.Z;
import com.disney.id.android.bundler.BundlerCallbackData;
import com.disney.id.android.services.BundlerService;
import com.disney.id.android.tracker.TrackerEventKey;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p005a4.k;
import p005a4.n;
import p144kotlin.Metadata;
import p144kotlin.UninitializedPropertyAccessException;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p221qb.E;
import p314y0.e;
import p337za.G;
import p337za.s;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: OneIDBundler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 K2\u00020\u0001:\u0002\u0019\u001eB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ'\u0010$\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010-R\u0016\u00100\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010&R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010O\u001a\u00020H8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010V\u001a\u00020P8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000b\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010]\u001a\u00020W8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\r\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010d\u001a\u00020^8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0013\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010l\u001a\u00020e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010r\u001a\u00020m8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b`\u0010n\u001a\u0004\bf\u0010o\"\u0004\bp\u0010q¨\u0006s"}, d2 = {"LS3/c;", "LS3/a;", "<init>", "()V", "", "clientId", "useVersion", "env", "lang", "Ljava/net/URL;", "cssOverideUrl", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)Ljava/lang/String;", "m", "()Ljava/lang/String;", "conversationId", "LS3/a$b;", "listener", "Lza/G;", "n", "(Ljava/lang/String;LS3/a$b;)V", "", "s", "()Ljava/util/Map;", "baseBundlerURL", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LS3/a$b;)V", "", "c", "()Z", "b", "Lcom/disney/id/android/tracker/TrackerEventKey;", "conversationEventKey", "LS3/b;", "Lcom/disney/id/android/bundler/BundlerCallbackData;", "callback", "d", "(Lcom/disney/id/android/tracker/TrackerEventKey;LS3/b;)V", "Ljava/lang/String;", "baseURL", "version", "Ljava/io/File;", "Ljava/io/File;", "bundleFile", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "sharedPreferences", "e", "storedETagKey", "Ljava/util/concurrent/Semaphore;", "f", "Ljava/util/concurrent/Semaphore;", "bundleGuardian", "", "g", "J", "timeoutInSeconds", "LS3/c$a;", "h", "LS3/c$a;", "bundleState", "i", "Z", "isBundleLoaded", "LX3/a;", "j", "LX3/a;", "t", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "Lcom/disney/id/android/f;", "k", "Lcom/disney/id/android/f;", "q", "()Lcom/disney/id/android/f;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/f;)V", "configHandler", "Lcom/disney/id/android/Z;", "Lcom/disney/id/android/Z;", "u", "()Lcom/disney/id/android/Z;", "setSwid$OneID_release", "(Lcom/disney/id/android/Z;)V", "swid", "La4/n;", "La4/n;", "v", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "Lcom/disney/id/android/services/BundlerService;", "Lcom/disney/id/android/services/BundlerService;", "p", "()Lcom/disney/id/android/services/BundlerService;", "setBundlerService$OneID_release", "(Lcom/disney/id/android/services/BundlerService;)V", "bundlerService", "Lcom/disney/id/android/k;", "o", "Lcom/disney/id/android/k;", "r", "()Lcom/disney/id/android/k;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/k;)V", "guestHandler", "Landroid/content/Context;", "Landroid/content/Context;", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "appContext", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class c implements S3.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f11069r = c.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String baseURL;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String version;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private File bundleFile;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private SharedPreferences sharedPreferences;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String storedETagKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Semaphore bundleGuardian = new Semaphore(1, true);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final long timeoutInSeconds = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private a bundleState = a.Uninitialized;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isBundleLoaded;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2537f configHandler;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Z swid;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public n tracker;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public BundlerService bundlerService;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public InterfaceC2542k guestHandler;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Context appContext;

    /* JADX INFO: compiled from: OneIDBundler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"LS3/c$a;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public enum a {
        Uninitialized,
        Initializing,
        Downloading,
        FailedDownload,
        ReadyNew,
        ReadyCached
    }

    /* JADX INFO: renamed from: S3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OneIDBundler.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"S3/c$c", "Lretrofit2/Callback;", "Lqb/E;", "Lretrofit2/Call;", "call", "Lretrofit2/Response;", "response", "Lza/G;", "onResponse", "(Lretrofit2/Call;Lretrofit2/Response;)V", "", "t", "onFailure", "(Lretrofit2/Call;Ljava/lang/Throwable;)V", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class C0119c implements Callback<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TrackerEventKey f11094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f11095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ S3.a.b f11096d;

        /* JADX INFO: renamed from: S3.c$c$a */
        /* JADX INFO: compiled from: OneIDBundler.kt */
        @f(c = "com.disney.id.android.bundler.OneIDBundler$downloadBundle$1$onResponse$1$1", f = "OneIDBundler.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "LXa/y0;", "<anonymous>", "(LXa/L;)LXa/y0;"}, k = 3, mv = {1, e.DOUBLE_FIELD_NUMBER, 1})
        static final class a extends l implements p<L, Ca.e<? super InterfaceC2085y0>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f11097j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f11098k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ File f11099l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ InputStream f11100m;

            /* JADX INFO: renamed from: S3.c$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OneIDBundler.kt */
            @f(c = "com.disney.id.android.bundler.OneIDBundler$downloadBundle$1$onResponse$1$1$1", f = "OneIDBundler.kt", l = {}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, e.DOUBLE_FIELD_NUMBER, 1})
            static final class C0120a extends l implements p<L, Ca.e<? super G>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f11101j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ File f11102k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ InputStream f11103l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0120a(File file, InputStream inputStream, Ca.e<? super C0120a> eVar) {
                    super(2, eVar);
                    this.f11102k = file;
                    this.f11103l = inputStream;
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                    return new C0120a(this.f11102k, this.f11103l, eVar);
                }

                @Override // Ka.p
                public final Object invoke(L l10, Ca.e<? super G> eVar) {
                    return ((C0120a) create(l10, eVar)).invokeSuspend(G.f62060a);
                }

                @Override // p144kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) throws IOException {
                    Da.b.f();
                    if (this.f11101j != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f11102k);
                    try {
                        Ia.a.b(this.f11103l, fileOutputStream, 0, 2, null);
                        G g10 = G.f62060a;
                        Ia.b.a(fileOutputStream, null);
                        return G.f62060a;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Ia.b.a(fileOutputStream, th);
                            throw th2;
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(File file, InputStream inputStream, Ca.e<? super a> eVar) {
                super(2, eVar);
                this.f11099l = file;
                this.f11100m = inputStream;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
                a aVar = new a(this.f11099l, this.f11100m, eVar);
                aVar.f11098k = obj;
                return aVar;
            }

            @Override // Ka.p
            public final Object invoke(L l10, Ca.e<? super InterfaceC2085y0> eVar) {
                return ((a) create(l10, eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f11097j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return C2057k.d((L) this.f11098k, C2042c0.a(), null, new C0120a(this.f11099l, this.f11100m, null), 2, null);
            }
        }

        C0119c(TrackerEventKey trackerEventKey, String str, S3.a.b bVar) {
            this.f11094b = trackerEventKey;
            this.f11095c = str;
            this.f11096d = bVar;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<E> call, Throwable t10) {
            C4448t.f(call, "call");
            C4448t.f(t10, "t");
            k kVarH = c.this.v().h(this.f11094b);
            if (kVarH != null) {
                kVarH.a(null, null, "throwable(" + t10.getMessage() + ")");
            }
            X3.a aVarT = c.this.t();
            String TAG = c.f11069r;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.b(aVarT, TAG, "This is throwable message: " + t10.getLocalizedMessage(), null, 4, null);
            if (t10 instanceof IOException) {
                c.this.bundleState = a.FailedDownload;
                X3.a aVarT2 = c.this.t();
                String TAG2 = c.f11069r;
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.b(aVarT2, TAG2, "A connection error occurred", null, 4, null);
            } else {
                c.this.bundleState = a.FailedDownload;
                X3.a aVarT3 = c.this.t();
                String TAG3 = c.f11069r;
                C4448t.e(TAG3, "TAG");
                X3.a.C0149a.b(aVarT3, TAG3, "Call Failed", null, 4, null);
            }
            this.f11096d.b(this.f11094b);
            c.this.bundleGuardian.release();
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<E> call, Response<E> response) {
            S3.a.b bVar;
            C4448t.f(call, "call");
            C4448t.f(response, "response");
            boolean z10 = false;
            try {
                try {
                    k kVarH = c.this.v().h(this.f11094b);
                    if (kVarH != null) {
                        k.b(kVarH, null, null, "httpstatus(" + response.code() + ")", 3, null);
                    }
                    int iCode = response.code();
                    if (response.isSuccessful()) {
                        n.a.a(c.this.v(), this.f11094b, false, null, null, null, false, 62, null);
                        try {
                            E eBody = response.body();
                            String str = null;
                            InputStream inputStreamByteStream = eBody != null ? eBody.byteStream() : null;
                            if (inputStreamByteStream != null) {
                                File file = c.this.bundleFile;
                                if (file == null || ((InterfaceC2085y0) C2055j.b(null, new a(file, inputStreamByteStream, null), 1, null)) == null) {
                                    throw new IOException("The bundle file was not initialized");
                                }
                                X3.a aVarT = c.this.t();
                                String TAG = c.f11069r;
                                C4448t.e(TAG, "TAG");
                                X3.a.C0149a.a(aVarT, TAG, "The Bundle was just written to file", null, 4, null);
                                SharedPreferences.Editor editorEdit = c.this.sharedPreferences.edit();
                                String str2 = c.this.storedETagKey;
                                if (str2 == null) {
                                    C4448t.w("storedETagKey");
                                } else {
                                    str = str2;
                                }
                                editorEdit.putString(str, response.headers().a("ETag")).apply();
                                c.this.bundleState = a.ReadyNew;
                            } else {
                                X3.a aVarT2 = c.this.t();
                                String TAG2 = c.f11069r;
                                C4448t.e(TAG2, "TAG");
                                X3.a.C0149a.b(aVarT2, TAG2, "responseStream was null for some reason", null, 4, null);
                            }
                        } catch (IOException e10) {
                            X3.a aVarT3 = c.this.t();
                            String TAG3 = c.f11069r;
                            C4448t.e(TAG3, "TAG");
                            aVarT3.c(TAG3, "An IOException occurred writing out the Bundle", e10);
                        }
                    } else if (iCode == 304) {
                        n.a.a(c.this.v(), this.f11094b, false, null, null, null, false, 62, null);
                        X3.a aVarT4 = c.this.t();
                        String TAG4 = c.f11069r;
                        C4448t.e(TAG4, "TAG");
                        X3.a.C0149a.a(aVarT4, TAG4, "The Bundle is current (304 code)", null, 4, null);
                        c.this.bundleState = a.ReadyCached;
                    } else if (iCode == 400) {
                        n.a.a(c.this.v(), this.f11094b, false, "UNEXPECTED_RESPONSE", "SERVICE_INTERACTION_ERROR", "url(" + this.f11095c + ")", false, 34, null);
                        c.this.bundleState = a.FailedDownload;
                        X3.a aVarT5 = c.this.t();
                        String TAG5 = c.f11069r;
                        C4448t.e(TAG5, "TAG");
                        X3.a.C0149a.b(aVarT5, TAG5, "Something was not configured properly in the bundle request. URL: " + this.f11095c, null, 4, null);
                    } else {
                        c.this.v().g(this.f11094b, false, "UNEXPECTED_RESPONSE", "SERVICE_INTERACTION_ERROR", "url(" + this.f11095c + ")", true);
                        c.this.bundleState = a.FailedDownload;
                        X3.a aVarT6 = c.this.t();
                        String TAG6 = c.f11069r;
                        C4448t.e(TAG6, "TAG");
                        X3.a.C0149a.b(aVarT6, TAG6, "Service returned error " + response.code() + ". URL: " + this.f11095c, null, 4, null);
                    }
                    c.this.bundleGuardian.release();
                    a aVar = c.this.bundleState;
                    a aVar2 = a.ReadyNew;
                    if (aVar == aVar2 || c.this.bundleState == a.ReadyCached) {
                        bVar = this.f11096d;
                        if (c.this.bundleState == aVar2) {
                            z10 = true;
                        }
                        bVar.a(z10);
                    }
                } catch (Exception e11) {
                    n.a.a(c.this.v(), this.f11094b, true, "INVALID_RESPONSE", "CLIENT_FAILURE", "throwable(" + e11.getMessage() + ")", false, 32, null);
                    X3.a aVarT7 = c.this.t();
                    String TAG7 = c.f11069r;
                    C4448t.e(TAG7, "TAG");
                    aVarT7.c(TAG7, "An unknown Exception occurred in the download bundle response", e11);
                    c.this.bundleGuardian.release();
                    a aVar3 = c.this.bundleState;
                    a aVar4 = a.ReadyNew;
                    if (aVar3 != aVar4 && c.this.bundleState != a.ReadyCached) {
                        return;
                    }
                    bVar = this.f11096d;
                    if (c.this.bundleState == aVar4) {
                    }
                }
            } catch (Throwable th) {
                c.this.bundleGuardian.release();
                a aVar5 = c.this.bundleState;
                a aVar6 = a.ReadyNew;
                if (aVar5 == aVar6 || c.this.bundleState == a.ReadyCached) {
                    this.f11096d.a(c.this.bundleState == aVar6);
                }
                throw th;
            }
        }
    }

    public c() {
        C1869d.a().q(this);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(o());
        C4448t.e(defaultSharedPreferences, "getDefaultSharedPreferences(appContext)");
        this.sharedPreferences = defaultSharedPreferences;
    }

    private final String l(String clientId, String useVersion, String env, String lang, URL cssOverideUrl) {
        String path;
        String str = o().getFilesDir().getPath() + "/Bundle." + env + "." + clientId + "." + useVersion + "." + lang;
        if (cssOverideUrl == null || (path = cssOverideUrl.getPath()) == null) {
            return str;
        }
        return ((Object) str) + "." + path.hashCode();
    }

    private final String m() {
        String str;
        Profile profile;
        C2535d c2535d = q().get();
        String string = c2535d.getEnvironment().toString();
        if (C2552p.c.STG == c2535d.getEnvironment()) {
            str = "STAGE";
        } else {
            str = C2552p.c.EDNA == c2535d.getEnvironment() ? "QA" : string;
        }
        String str2 = this.baseURL;
        String str3 = null;
        if (str2 == null) {
            C4448t.w("baseURL");
            str2 = null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
        C4448t.e(builderBuildUpon, "parse(baseURL).buildUpon()");
        builderBuildUpon.appendPath(c2535d.getClientId() + "-" + str).appendPath(c2535d.getLanguage());
        String str4 = this.version;
        if (str4 == null) {
            C4448t.w("version");
        } else {
            str3 = str4;
        }
        if (C4448t.a(str3, "v2")) {
            builderBuildUpon.appendQueryParameter("client", "android").appendQueryParameter("include", "l10n,config,html,js").appendQueryParameter("config", string).appendQueryParameter("content", string).appendQueryParameter("l10n", string).appendQueryParameter("ui", "mobile");
        }
        builderBuildUpon.appendQueryParameter("version", "4.10.3");
        URL cssOverrideUrl = c2535d.getCssOverrideUrl();
        if (cssOverrideUrl != null) {
            builderBuildUpon.appendQueryParameter("cssOverride", cssOverrideUrl.toString());
        }
        Guest guest = r().get();
        if (guest != null && (profile = guest.getProfile()) != null) {
            builderBuildUpon.appendQueryParameter("ageBand", profile.getAgeBand());
            String countryCodeDetected = profile.getCountryCodeDetected();
            if (countryCodeDetected != null) {
                builderBuildUpon.appendQueryParameter("countryCode", countryCodeDetected);
            }
        }
        String string2 = builderBuildUpon.toString();
        C4448t.e(string2, "bundlerURI.toString()");
        return string2;
    }

    private final void n(String conversationId, S3.a.b listener) {
        try {
            if (!this.bundleGuardian.tryAcquire(this.timeoutInSeconds, TimeUnit.SECONDS)) {
                throw new TimeoutException();
            }
            String strM = m();
            Call<E> callRequestBundle = p().requestBundle(strM, s());
            n nVarV = v();
            p005a4.c cVar = p005a4.c.f14686x0;
            String str = u().get();
            String str2 = this.version;
            if (str2 == null) {
                C4448t.w("version");
                str2 = null;
            }
            TrackerEventKey trackerEventKeyC = n.a.c(nVarV, conversationId, cVar, str, "bundle(" + str2 + ")", null, 16, null);
            this.bundleState = a.Downloading;
            callRequestBundle.enqueue(new C0119c(trackerEventKeyC, strM, listener));
        } catch (Exception e10) {
            if (e10 instanceof TimeoutException) {
                X3.a aVarT = t();
                String TAG = f11069r;
                C4448t.e(TAG, "TAG");
                X3.a.C0149a.b(aVarT, TAG, "A timeout occurred while waiting to get access to the cached Bundle", null, 4, null);
                return;
            }
            X3.a aVarT2 = t();
            String TAG2 = f11069r;
            C4448t.e(TAG2, "TAG");
            X3.a.C0149a.b(aVarT2, TAG2, "An unknown Exception occurred trying to download the bundle", null, 4, null);
            this.bundleGuardian.release();
        }
    }

    private final Map<String, String> s() {
        HashMap map = new HashMap();
        SharedPreferences sharedPreferences = this.sharedPreferences;
        String str = this.storedETagKey;
        if (str == null) {
            C4448t.w("storedETagKey");
            str = null;
        }
        String string = sharedPreferences.getString(str, null);
        boolean zC = c();
        if (string != null && zC) {
            map.put("If-None-Match", string);
            return map;
        }
        if (!zC) {
            map.put("If-None-Match", "0xDEADBEEF");
        }
        return map;
    }

    @Override // S3.a
    public void a(String conversationId, String useVersion, String baseBundlerURL, S3.a.b listener) {
        C4448t.f(useVersion, "useVersion");
        C4448t.f(baseBundlerURL, "baseBundlerURL");
        C2535d c2535d = q().get();
        this.version = useVersion;
        this.baseURL = baseBundlerURL;
        this.bundleFile = new File(l(c2535d.getClientId(), useVersion, c2535d.getEnvironment().name(), c2535d.getLanguage(), c2535d.getCssOverrideUrl()));
        this.storedETagKey = "storedETagKey" + useVersion;
        this.bundleState = a.Initializing;
        if (listener != null) {
            n(conversationId, listener);
        } else {
            this.bundleState = c() ? a.ReadyCached : a.FailedDownload;
        }
    }

    @Override // S3.a
    public String b() {
        String str = this.version;
        if (str != null) {
            return str;
        }
        C4448t.w("version");
        return null;
    }

    @Override // S3.a
    public boolean c() {
        File file = this.bundleFile;
        if (file != null) {
            return file.exists();
        }
        return false;
    }

    @Override // S3.a
    public void d(TrackerEventKey conversationEventKey, b<BundlerCallbackData> callback) {
        File file;
        File file2;
        C4448t.f(callback, "callback");
        try {
            try {
                if (!this.bundleGuardian.tryAcquire(this.timeoutInSeconds, TimeUnit.SECONDS)) {
                    throw new TimeoutException();
                }
                a aVar = this.bundleState;
                if (aVar != a.ReadyNew && aVar != a.ReadyCached) {
                    X3.a aVarT = t();
                    String TAG = f11069r;
                    C4448t.e(TAG, "TAG");
                    X3.a.C0149a.b(aVarT, TAG, "getBundle was called but the bundlerState was not set to a ready state", null, 4, null);
                    if (conversationEventKey != null) {
                        n.a.a(v(), conversationEventKey, true, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "bundlestate(" + this.bundleState + ")", false, 32, null);
                    }
                    callback.a(new BundlerCallbackData(null, null, BundlerCallbackData.a.RuntimeError, false, null, 19, null));
                    this.bundleGuardian.release();
                    return;
                }
                try {
                    File file3 = this.bundleFile;
                    if (file3 == null) {
                        File file4 = this.bundleFile;
                        throw new IOException("Bundle file not read or empty // " + (file4 != null ? file4.getName() : null));
                    }
                    FileInputStream fileInputStream = new FileInputStream(file3);
                    try {
                        String str = new String(Ia.a.c(fileInputStream), C1878d.UTF_8);
                        Ia.b.a(fileInputStream, null);
                        this.isBundleLoaded = true;
                        X3.a aVarT2 = t();
                        String TAG2 = f11069r;
                        C4448t.e(TAG2, "TAG");
                        X3.a.C0149a.c(aVarT2, TAG2, "About to return a cached version of the Bundle", null, 4, null);
                        try {
                            callback.onSuccess(new BundlerCallbackData(str, m(), null, true, null, 20, null));
                        } catch (UninitializedPropertyAccessException e10) {
                            if (c() && (file2 = this.bundleFile) != null) {
                                file2.delete();
                            }
                            X3.a aVarT3 = t();
                            String TAG3 = f11069r;
                            C4448t.e(TAG3, "TAG");
                            aVarT3.c(TAG3, "OneIDBundler not properly initialized.  Bundle cache deleted.", e10);
                            if (conversationEventKey != null) {
                                n.a.a(v(), conversationEventKey, false, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "ioexception(" + e10.getMessage() + ")", false, 32, null);
                            }
                            callback.a(new BundlerCallbackData(null, null, BundlerCallbackData.a.ReadError, false, e10, 3, null));
                        }
                        this.bundleGuardian.release();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Ia.b.a(fileInputStream, th);
                            throw th2;
                        }
                    }
                } catch (IOException e11) {
                    if (c() && (file = this.bundleFile) != null) {
                        file.delete();
                    }
                    X3.a aVarT4 = t();
                    String TAG4 = f11069r;
                    C4448t.e(TAG4, "TAG");
                    aVarT4.c(TAG4, "An IOException occurred while trying to read the cached bundle", e11);
                    if (conversationEventKey != null) {
                        n.a.a(v(), conversationEventKey, false, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "ioexception(" + e11.getMessage() + ")", false, 32, null);
                    }
                    callback.a(new BundlerCallbackData(null, null, BundlerCallbackData.a.ReadError, false, e11, 3, null));
                }
            } catch (Throwable th3) {
                this.bundleGuardian.release();
                throw th3;
            }
        } catch (Exception e12) {
            if (e12 instanceof TimeoutException) {
                X3.a aVarT5 = t();
                String TAG5 = f11069r;
                C4448t.e(TAG5, "TAG");
                X3.a.C0149a.b(aVarT5, TAG5, "A timeout occurred while waiting to get access to the cached Bundle", null, 4, null);
                if (conversationEventKey != null) {
                    n.a.a(v(), conversationEventKey, false, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "timeoutexception(" + e12.getMessage() + ")", false, 32, null);
                }
                callback.a(new BundlerCallbackData(null, null, BundlerCallbackData.a.RuntimeError, false, e12, 3, null));
            } else {
                X3.a aVarT6 = t();
                String TAG6 = f11069r;
                C4448t.e(TAG6, "TAG");
                X3.a.C0149a.b(aVarT6, TAG6, "A non-timeout error occurred before trying to read the cached Bundle", null, 4, null);
                if (conversationEventKey != null) {
                    n.a.a(v(), conversationEventKey, true, "BUNDLE_READ_ERROR", "CLIENT_FAILURE", "exception(" + e12.getMessage() + ")", false, 32, null);
                }
                callback.a(new BundlerCallbackData(null, null, BundlerCallbackData.a.RuntimeError, false, e12, 3, null));
            }
        }
    }

    public final Context o() {
        Context context = this.appContext;
        if (context != null) {
            return context;
        }
        C4448t.w("appContext");
        return null;
    }

    public final BundlerService p() {
        BundlerService bundlerService = this.bundlerService;
        if (bundlerService != null) {
            return bundlerService;
        }
        C4448t.w("bundlerService");
        return null;
    }

    public final InterfaceC2537f q() {
        InterfaceC2537f interfaceC2537f = this.configHandler;
        if (interfaceC2537f != null) {
            return interfaceC2537f;
        }
        C4448t.w("configHandler");
        return null;
    }

    public final InterfaceC2542k r() {
        InterfaceC2542k interfaceC2542k = this.guestHandler;
        if (interfaceC2542k != null) {
            return interfaceC2542k;
        }
        C4448t.w("guestHandler");
        return null;
    }

    public final X3.a t() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final Z u() {
        Z z10 = this.swid;
        if (z10 != null) {
            return z10;
        }
        C4448t.w("swid");
        return null;
    }

    public final n v() {
        n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }
}
