package u8;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;
import io.realm.M;
import java.io.File;
import java.util.ArrayList;
import jp.tokyodisneyresort.portalapp.domain.apis.VideoDownloadService;
import jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject;
import jp.tokyodisneyresort.portalapp.utils.s;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.q;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p065v7.f;
import qb.E;
import retrofit2.Call;
import retrofit2.Response;
import za.G;

/* JADX INFO: compiled from: VideoDownloadLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001+B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\fJ%\u0010\u0019\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001d\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\fJ\r\u0010!\u001a\u00020\n¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\"J'\u0010)\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\b2\b\b\u0002\u0010(\u001a\u00020\b¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lu8/b;", "", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;", "videoDownloadService", "<init>", "(Landroid/content/Context;Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;)V", "", "dateTime", "Lza/G;", "e", "(Ljava/lang/String;)V", "j", "l", "n", "d", "i", "k", "m", "Lretrofit2/Response;", "Lqb/E;", "response", "Lu8/d;", "videoFile", "s", "(Lretrofit2/Response;Lu8/d;)V", "localFileName", "remoteFilePath", "r", "(Lretrofit2/Response;Ljava/lang/String;Ljava/lang/String;)V", "url", "p", "h", "()V", "g", "f", "Lu8/c;", "smartKeyMovieType", "folder", "animationVersion", "o", "(Lu8/c;Ljava/lang/String;Ljava/lang/String;)V", "a", "Landroid/content/Context;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ArrayList<c> d = q.g(new c[]{c.SMART_KEY_MAGIC, c.SMART_KEY_MAGIC_STAND, c.SMART_KEY_UNLOCK_TAP, c.SMART_KEY_STAND_BY_A, c.SMART_KEY_STAND_BY_B_START, c.SMART_KEY_STAND_BY_B, c.SMART_KEY_SUCCESS, c.SMART_KEY_ERROR_A, c.SMART_KEY_ERROR_B, c.SMART_KEY_CANCEL});
    private static final ArrayList<c> e = q.g(new c[]{c.SMART_KEY_MAGIC_VIP, c.SMART_KEY_MAGIC_STAND_VIP, c.SMART_KEY_UNLOCK_TAP_VIP, c.SMART_KEY_STAND_BY_A_VIP, c.SMART_KEY_STAND_BY_B_START_VIP, c.SMART_KEY_STAND_BY_B_VIP, c.SMART_KEY_SUCCESS_VIP, c.SMART_KEY_ERROR_A_VIP, c.SMART_KEY_ERROR_B_VIP, c.SMART_KEY_CANCEL_VIP});

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final VideoDownloadService videoDownloadService;

    /* JADX INFO: renamed from: u8.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VideoDownloadLogic.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R'\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR'\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lu8/b$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lu8/d;", "video", "Landroid/net/Uri;", "d", "(Landroid/content/Context;Lu8/d;)Landroid/net/Uri;", "", "localFileName", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;", "", "f", "(Landroid/content/Context;Ljava/lang/String;)Z", "g", "La8/e;", "dayNight", "e", "(Landroid/content/Context;La8/e;)Z", "Ljava/util/ArrayList;", "Lu8/c;", "Lkotlin/collections/ArrayList;", "SMART_KEY_VIDEO_LIST", "Ljava/util/ArrayList;", "a", "()Ljava/util/ArrayList;", "SMART_KEY_VIP_VIDEO_LIST", "b", "TAG", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final ArrayList<c> a() {
            return b.d;
        }

        public final ArrayList<c> b() {
            return b.e;
        }

        public final Uri c(Context context, String localFileName) {
            t.f(context, "context");
            t.f(localFileName, "localFileName");
            Uri uri = Uri.parse(context.getFilesDir() + File.separator + localFileName);
            t.e(uri, "parse(...)");
            return uri;
        }

        public final Uri d(Context context, d video) {
            t.f(context, "context");
            t.f(video, "video");
            return c(context, video.getLocalFileName());
        }

        public final boolean e(Context context, a8.e dayNight) {
            t.f(context, "context");
            t.f(dayNight, "dayNight");
            return f(context, dayNight.getZoomVideo().getLocalFileName()) && f(context, dayNight.getSelectAreaVideo().getLocalFileName()) && f(context, dayNight.getSelectLandVideo().getLocalFileName()) && f(context, dayNight.getSelectSeaVideo().getLocalFileName());
        }

        public final boolean f(Context context, String localFileName) {
            t.f(context, "context");
            t.f(localFileName, "localFileName");
            return context.getFileStreamPath(localFileName).exists();
        }

        public final boolean g(Context context, String localFileName) {
            t.f(context, "context");
            t.f(localFileName, "localFileName");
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

    /* JADX INFO: renamed from: u8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoDownloadLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0109b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a8.e.values().length];
            try {
                iArr[a8.e.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a8.e.NIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @p042o7.a
    public b(Context context, VideoDownloadService videoDownloadService) {
        t.f(context, "context");
        t.f(videoDownloadService, "videoDownloadService");
        this.context = context;
        this.videoDownloadService = videoDownloadService;
    }

    private final void d(String dateTime) {
        Response<E> responseExecute = this.videoDownloadService.downloadCloudZoomNightVideo(dateTime).execute();
        t.c(responseExecute);
        s(responseExecute, d.CLOUD_ZOOM_NIGHT);
    }

    private final void e(String dateTime) {
        Response<E> responseExecute = this.videoDownloadService.downloadCloudZoomVideo(dateTime).execute();
        t.c(responseExecute);
        s(responseExecute, d.CLOUD_ZOOM);
    }

    private final void i(String dateTime) {
        Response<E> responseExecute = this.videoDownloadService.downloadSelectAreaNightVideo(dateTime).execute();
        t.c(responseExecute);
        s(responseExecute, d.SELECT_AREA_NIGHT);
    }

    private final void j(String dateTime) {
        Response<E> responseExecute = this.videoDownloadService.downloadSelectAreaVideo(dateTime).execute();
        t.c(responseExecute);
        s(responseExecute, d.SELECT_AREA);
    }

    private final void k(String dateTime) {
        Response<E> responseExecute = this.videoDownloadService.downloadSelectLandNightVideo(dateTime).execute();
        t.c(responseExecute);
        s(responseExecute, d.SELECT_LAND_NIGHT);
    }

    private final void l(String dateTime) {
        Response<E> responseExecute = this.videoDownloadService.downloadSelectLandVideo(dateTime).execute();
        t.c(responseExecute);
        s(responseExecute, d.SELECT_LAND);
    }

    private final void m(String dateTime) {
        Response<E> responseExecute = this.videoDownloadService.downloadSelectSeaNightVideo(dateTime).execute();
        t.c(responseExecute);
        s(responseExecute, d.SELECT_SEA_NIGHT);
    }

    private final void n(String dateTime) {
        Response<E> responseExecute = this.videoDownloadService.downloadSelectSeaVideo(dateTime).execute();
        t.c(responseExecute);
        s(responseExecute, d.SELECT_SEA);
    }

    private final void p(final String url) {
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: u8.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    b.q(mC, url, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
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
    public static final void q(M m, String str, M m2) {
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) m.x1(LastModifiedRealmObject.class).t("url", str).x();
        if (lastModifiedRealmObject != null) {
            lastModifiedRealmObject.cn("");
        }
    }

    private final void r(Response<E> response, String localFileName, String remoteFilePath) {
        E e2 = (E) response.body();
        if (response.code() == 200 && e2 != null) {
            try {
                s.g(e2, s.b(this.context, localFileName));
                return;
            } catch (Exception unused) {
                p("https://contents-portal.tokyodisneyresort.jp/" + remoteFilePath);
                return;
            }
        }
        if (response.code() != 304 || INSTANCE.f(this.context, localFileName)) {
            return;
        }
        p("https://contents-portal.tokyodisneyresort.jp/" + remoteFilePath);
    }

    private final void s(Response<E> response, d videoFile) {
        r(response, videoFile.getLocalFileName(), videoFile.getRemoteFilePath());
    }

    public final void f() {
        Response<E> responseExecute = this.videoDownloadService.downloadEntryRequestFailVideo().execute();
        t.c(responseExecute);
        s(responseExecute, d.ENTRY_REQUEST_FAIL);
    }

    public final void g() {
        Response<E> responseExecute = this.videoDownloadService.downloadEntryRequestWinVideo().execute();
        t.c(responseExecute);
        s(responseExecute, d.ENTRY_REQUEST_WIN);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h() throws NoWhenBranchMatchedException {
        v8.b bVar = v8.b.a;
        a8.e eVarG = bVar.g(this.context);
        f.a.s0(eVarG);
        String strP = bVar.p();
        int i = C0109b.a[eVarG.ordinal()];
        if (i == 1) {
            e(strP);
            j(strP);
            l(strP);
            n(strP);
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        d(strP);
        i(strP);
        k(strP);
        m(strP);
    }

    public final void o(c smartKeyMovieType, String folder, String animationVersion) {
        t.f(smartKeyMovieType, "smartKeyMovieType");
        t.f(folder, "folder");
        t.f(animationVersion, "animationVersion");
        Call<E> callG = smartKeyMovieType.g(animationVersion, folder, this.videoDownloadService);
        Response<E> responseExecute = callG.execute();
        t.e(responseExecute, "execute(...)");
        r(responseExecute, smartKeyMovieType.b(folder), callG.request().j().toString());
    }
}
