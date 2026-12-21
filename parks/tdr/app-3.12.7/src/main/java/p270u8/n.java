package p270u8;

import Ea.a;
import Ea.b;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: VideoDownloadLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u000b\u0010\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lu8/n;", "", "", "localFileName", "remoteFilePath", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "g", "c", "d", "e", "f", "h", "i", "j", "k", "l", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum n {
    CLOUD_ZOOM("splash_cloud_zoom.mp4", "limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_cloud_zoom.mp4"),
    SELECT_AREA("splash_select_area_loop.mp4", "limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_area_loop.mp4"),
    SELECT_LAND("splash_select_land.mp4", "limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_land.mp4"),
    SELECT_SEA("splash_select_sea.mp4", "limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_sea.mp4"),
    CLOUD_ZOOM_NIGHT("splash_cloud_zoom_nighttime.mp4", "limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_cloud_zoom_nighttime.mp4"),
    SELECT_AREA_NIGHT("splash_select_area_loop_nighttime.mp4", "limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_area_loop_nighttime.mp4"),
    SELECT_LAND_NIGHT("splash_select_land_nighttime.mp4", "limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_land_nighttime.mp4"),
    SELECT_SEA_NIGHT("splash_select_sea_nighttime.mp4", "limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_sea_nighttime.mp4"),
    ENTRY_REQUEST_WIN("show_lottery_win.mp4", "limited/static/animation/entry_request/entry_request_win.mp4"),
    ENTRY_REQUEST_FAIL("show_lottery_fail.mp4", "limited/static/animation/entry_request/entry_request_fail.mp4");


    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ a f56622n = b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String localFileName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String remoteFilePath;

    n(String str, String str2) {
        this.localFileName = str;
        this.remoteFilePath = str2;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLocalFileName() {
        return this.localFileName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getRemoteFilePath() {
        return this.remoteFilePath;
    }
}
