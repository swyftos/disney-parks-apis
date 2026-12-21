package p270u8;

import Z7.e;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;
import io.realm.M;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.VideoDownloadService;
import jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject;
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.C4362b;
import jp.tokyodisneyresort.portalapp.utils.C4391u;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p221qb.E;
import p324ya.g;
import p337za.G;
import p337za.s;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: compiled from: VideoDownloadLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 52\u00020\u0001:\u0001/B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\"\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001eH\u0080@¢\u0006\u0004\b\"\u0010#J \u0010$\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\fH\u0080@¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u001b¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u001b¢\u0006\u0004\b(\u0010'J'\u0010-\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\f2\b\b\u0002\u0010,\u001a\u00020\f¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lu8/l;", "", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;", "videoDownloadService", "LW7/d;", "parallelTaskRunner", "<init>", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;LW7/d;)V", "Lu8/n;", "videoFile", "", "dateTime", "", "o", "(Lu8/n;Ljava/lang/String;)Z", "Lretrofit2/Response;", "Lqb/E;", "response", "D", "(Lretrofit2/Response;Lu8/n;)Z", "localFileName", "remoteFilePath", "C", "(Lretrofit2/Response;Ljava/lang/String;Ljava/lang/String;)Z", "url", "Lza/G;", "A", "(Ljava/lang/String;)V", "LZ7/e;", "z", "()LZ7/e;", "dayNight", "w", "(LZ7/e;LCa/e;)Ljava/lang/Object;", "s", "(LZ7/e;Ljava/lang/String;LCa/e;)Ljava/lang/Object;", "n", "()V", "m", "Lu8/m;", "smartKeyMovieType", "folder", "animationVersion", "t", "(Lu8/m;Ljava/lang/String;Ljava/lang/String;)V", "a", "Landroid/content/Context;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;", "c", "LW7/d;", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ArrayList<m> f56572e = C4423q.g(m.SMART_KEY_MAGIC, m.SMART_KEY_MAGIC_STAND, m.SMART_KEY_UNLOCK_TAP, m.SMART_KEY_STAND_BY_A, m.SMART_KEY_STAND_BY_B_START, m.SMART_KEY_STAND_BY_B, m.SMART_KEY_SUCCESS, m.SMART_KEY_ERROR_A, m.SMART_KEY_ERROR_B, m.SMART_KEY_CANCEL);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ArrayList<m> f56573f = C4423q.g(m.SMART_KEY_MAGIC_VIP, m.SMART_KEY_MAGIC_STAND_VIP, m.SMART_KEY_UNLOCK_TAP_VIP, m.SMART_KEY_STAND_BY_A_VIP, m.SMART_KEY_STAND_BY_B_START_VIP, m.SMART_KEY_STAND_BY_B_VIP, m.SMART_KEY_SUCCESS_VIP, m.SMART_KEY_ERROR_A_VIP, m.SMART_KEY_ERROR_B_VIP, m.SMART_KEY_CANCEL_VIP);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final VideoDownloadService videoDownloadService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final W7.d parallelTaskRunner;

    /* JADX INFO: renamed from: u8.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VideoDownloadLogic.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0011R'\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R'\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lu8/l$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lu8/n;", "video", "Landroid/net/Uri;", "d", "(Landroid/content/Context;Lu8/n;)Landroid/net/Uri;", "", "localFileName", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;", "", "e", "(Landroid/content/Context;Ljava/lang/String;)Z", "f", "Ljava/util/ArrayList;", "Lu8/m;", "Lkotlin/collections/ArrayList;", "SMART_KEY_VIDEO_LIST", "Ljava/util/ArrayList;", "a", "()Ljava/util/ArrayList;", "SMART_KEY_VIP_VIDEO_LIST", "b", "TAG", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final ArrayList<m> a() {
            return l.f56572e;
        }

        public final ArrayList<m> b() {
            return l.f56573f;
        }

        public final Uri c(Context context, String localFileName) {
            C4448t.f(context, "context");
            C4448t.f(localFileName, "localFileName");
            Uri uri = Uri.parse(context.getFilesDir() + File.separator + localFileName);
            C4448t.e(uri, "parse(...)");
            return uri;
        }

        public final Uri d(Context context, n video) {
            C4448t.f(context, "context");
            C4448t.f(video, "video");
            return c(context, video.getLocalFileName());
        }

        public final boolean e(Context context, String localFileName) {
            C4448t.f(context, "context");
            C4448t.f(localFileName, "localFileName");
            return context.getFileStreamPath(localFileName).exists();
        }

        public final boolean f(Context context, String localFileName) {
            C4448t.f(context, "context");
            C4448t.f(localFileName, "localFileName");
            try {
                MediaPlayer.create(context, c(context, localFileName)).release();
                return true;
            } catch (Exception unused) {
                Log.e("VideoDownloadLogic", "MediaPlayer Create Error : " + localFileName);
                return false;
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: VideoDownloadLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56577a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.CLOUD_ZOOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.SELECT_AREA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n.SELECT_LAND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n.SELECT_SEA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[n.CLOUD_ZOOM_NIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[n.SELECT_AREA_NIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[n.SELECT_LAND_NIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[n.SELECT_SEA_NIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f56577a = iArr;
        }
    }

    /* JADX INFO: compiled from: VideoDownloadLogic.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.domain.video.VideoDownloadLogic", f = "VideoDownloadLogic.kt", l = {202}, m = "downloadParkSelectVideos$portalapp_v3_12_7_20261207_prdRelease")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f56578j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f56580l;

        c(Ca.e<? super c> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56578j = obj;
            this.f56580l |= Integer.MIN_VALUE;
            return l.this.s(null, null, this);
        }
    }

    /* JADX INFO: compiled from: VideoDownloadLogic.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.domain.video.VideoDownloadLogic$downloadParkSelectVideos$2$1", f = "VideoDownloadLogic.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super Boolean>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56581j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ n f56583l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f56584m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(n nVar, String str, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.f56583l = nVar;
            this.f56584m = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return l.this.new d(this.f56583l, this.f56584m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super Boolean> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f56581j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return p144kotlin.coroutines.jvm.internal.b.a(l.this.o(this.f56583l, this.f56584m));
        }
    }

    /* JADX INFO: compiled from: VideoDownloadLogic.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.domain.video.VideoDownloadLogic$fetchAndDownloadParkSelectVideos$4", f = "VideoDownloadLogic.kt", l = {185}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    static final class e extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super Boolean>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56585j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Z7.e f56587l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f56588m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Z7.e eVar, String str, Ca.e<? super e> eVar2) {
            super(1, eVar2);
            this.f56587l = eVar;
            this.f56588m = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return l.this.new e(this.f56587l, this.f56588m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super Boolean> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i10 = this.f56585j;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            l lVar = l.this;
            Z7.e eVar = this.f56587l;
            String str = this.f56588m;
            this.f56585j = 1;
            Object objS = lVar.s(eVar, str, this);
            return objS == objF ? objF : objS;
        }
    }

    @a
    public l(Context context, VideoDownloadService videoDownloadService, W7.d parallelTaskRunner) {
        C4448t.f(context, "context");
        C4448t.f(videoDownloadService, "videoDownloadService");
        C4448t.f(parallelTaskRunner, "parallelTaskRunner");
        this.context = context;
        this.videoDownloadService = videoDownloadService;
        this.parallelTaskRunner = parallelTaskRunner;
    }

    private final void A(final String url) throws IOException {
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: u8.g
                @Override // io.realm.M.a
                public final void a(M m10) {
                    l.B(mC, url, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(M m10, String str, M m11) {
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) m10.x1(LastModifiedRealmObject.class).t("url", str).x();
        if (lastModifiedRealmObject != null) {
            lastModifiedRealmObject.In("");
        }
    }

    private final boolean C(Response<E> response, String localFileName, String remoteFilePath) throws IOException {
        final E eBody = response.body();
        if (response.code() != 200) {
            if (response.code() != 304 || INSTANCE.e(this.context, localFileName)) {
                boolean z10 = response.code() == 304;
                if (!z10) {
                    p270u8.b.a(localFileName, response.code(), "unexpectedResponse");
                }
                return z10;
            }
            A("https://contents-portal.tokyodisneyresort.jp/" + remoteFilePath);
            p270u8.b.a(localFileName, response.code(), "missingCachedFile");
            return false;
        }
        if (eBody == null) {
            A("https://contents-portal.tokyodisneyresort.jp/" + remoteFilePath);
            return false;
        }
        File fileC = C4391u.c(this.context, localFileName);
        try {
            C4362b.e(fileC, new Ka.l() { // from class: u8.f
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return l.E(eBody, (File) obj);
                }
            });
            if (fileC.length() != 0) {
                return true;
            }
            fileC.delete();
            A("https://contents-portal.tokyodisneyresort.jp/" + remoteFilePath);
            return false;
        } catch (Exception e10) {
            A("https://contents-portal.tokyodisneyresort.jp/" + remoteFilePath);
            p270u8.b.a(localFileName, response.code(), "write:" + e10.getClass().getSimpleName());
            return false;
        }
    }

    private final boolean D(Response<E> response, n videoFile) {
        return C(response, videoFile.getLocalFileName(), videoFile.getRemoteFilePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(E e10, File temporaryFile) throws IOException {
        C4448t.f(temporaryFile, "temporaryFile");
        C4391u.g(e10, temporaryFile);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(final n videoFile, final String dateTime) {
        return ((Boolean) g.h(g.f60977a, "VideoDownload", "downloadParkSelectVideo(" + videoFile.name() + ")", new Ka.a() { // from class: u8.c
            @Override // Ka.a
            public final Object invoke() {
                return l.p(videoFile);
            }
        }, new Ka.l() { // from class: u8.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return l.q(((Boolean) obj).booleanValue());
            }
        }, null, null, false, new Ka.a() { // from class: u8.e
            @Override // Ka.a
            public final Object invoke() {
                return Boolean.valueOf(l.r(videoFile, this, dateTime));
            }
        }, 112, null)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p(n nVar) {
        return "file=" + nVar.getLocalFileName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q(boolean z10) {
        return "downloadSucceeded=" + z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(n nVar, l lVar, String str) throws IOException {
        Call<E> callDownloadCloudZoomVideo;
        switch (b.f56577a[nVar.ordinal()]) {
            case 1:
                callDownloadCloudZoomVideo = lVar.videoDownloadService.downloadCloudZoomVideo(str);
                break;
            case 2:
                callDownloadCloudZoomVideo = lVar.videoDownloadService.downloadSelectAreaVideo(str);
                break;
            case 3:
                callDownloadCloudZoomVideo = lVar.videoDownloadService.downloadSelectLandVideo(str);
                break;
            case 4:
                callDownloadCloudZoomVideo = lVar.videoDownloadService.downloadSelectSeaVideo(str);
                break;
            case 5:
                callDownloadCloudZoomVideo = lVar.videoDownloadService.downloadCloudZoomNightVideo(str);
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                callDownloadCloudZoomVideo = lVar.videoDownloadService.downloadSelectAreaNightVideo(str);
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                callDownloadCloudZoomVideo = lVar.videoDownloadService.downloadSelectLandNightVideo(str);
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                callDownloadCloudZoomVideo = lVar.videoDownloadService.downloadSelectSeaNightVideo(str);
                break;
            default:
                throw new IllegalStateException((nVar + " is not a park select video.").toString());
        }
        Response<E> responseExecute = callDownloadCloudZoomVideo.execute();
        C4448t.c(responseExecute);
        return lVar.D(responseExecute, nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String u(String str) {
        return "dateTime=" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String v(boolean z10) {
        return "downloadSucceeded=" + z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Z7.e x(l lVar) {
        return p230r7.c.f51053a.c(lVar.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y(Z7.e dayNight) {
        C4448t.f(dayNight, "dayNight");
        p230r7.g.f51057a.s0(dayNight);
        return G.f62060a;
    }

    public final void m() throws IOException {
        Response<E> responseExecute = this.videoDownloadService.downloadEntryRequestFailVideo().execute();
        C4448t.c(responseExecute);
        D(responseExecute, n.ENTRY_REQUEST_FAIL);
    }

    public final void n() throws IOException {
        Response<E> responseExecute = this.videoDownloadService.downloadEntryRequestWinVideo().execute();
        C4448t.c(responseExecute);
        D(responseExecute, n.ENTRY_REQUEST_WIN);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(Z7.e eVar, String str, Ca.e<? super Boolean> eVar2) {
        c cVar;
        if (eVar2 instanceof c) {
            cVar = (c) eVar2;
            int i10 = cVar.f56580l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f56580l = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar2);
            }
        } else {
            cVar = new c(eVar2);
        }
        Object objB = cVar.f56578j;
        Object objF = Da.b.f();
        int i11 = cVar.f56580l;
        boolean z10 = true;
        if (i11 == 0) {
            s.b(objB);
            W7.d dVar = this.parallelTaskRunner;
            List listN = C4423q.n(eVar.getZoomVideo(), eVar.getSelectAreaVideo(), eVar.getSelectLandVideo(), eVar.getSelectSeaVideo());
            ArrayList arrayList = new ArrayList(C4423q.v(listN, 10));
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                arrayList.add(new d((n) it.next(), str, null));
            }
            cVar.f56580l = 1;
            objB = dVar.b(arrayList, cVar);
            if (objB == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objB);
        }
        Iterable iterable = (Iterable) objB;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                if (!((Boolean) it2.next()).booleanValue()) {
                    z10 = false;
                    break;
                }
            }
        }
        return p144kotlin.coroutines.jvm.internal.b.a(z10);
    }

    public final void t(m smartKeyMovieType, String folder, String animationVersion) {
        C4448t.f(smartKeyMovieType, "smartKeyMovieType");
        C4448t.f(folder, "folder");
        C4448t.f(animationVersion, "animationVersion");
        Call<E> callG = smartKeyMovieType.g(animationVersion, folder, this.videoDownloadService);
        Response<E> responseExecute = callG.execute();
        C4448t.e(responseExecute, "execute(...)");
        C(responseExecute, smartKeyMovieType.b(folder), callG.request().getUrl().getUrl());
    }

    public final Object w(Z7.e eVar, Ca.e<? super G> eVar2) {
        final String strL = p230r7.c.f51053a.l();
        if (Ua.s.i0(strL)) {
            return G.f62060a;
        }
        Object objM = g.m(g.f60977a, "VideoDownload", "parkSelectVideoDownload", new Ka.a() { // from class: u8.j
            @Override // Ka.a
            public final Object invoke() {
                return l.u(strL);
            }
        }, new Ka.l() { // from class: u8.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return l.v(((Boolean) obj).booleanValue());
            }
        }, null, null, false, new e(eVar, strL, null), eVar2, 112, null);
        return objM == Da.b.f() ? objM : G.f62060a;
    }

    public final Z7.e z() {
        return Function0.a(new Ka.a() { // from class: u8.h
            @Override // Ka.a
            public final Object invoke() {
                return l.x(this.f56569a);
            }
        }, new Ka.l() { // from class: u8.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return l.y((e) obj);
            }
        });
    }
}
