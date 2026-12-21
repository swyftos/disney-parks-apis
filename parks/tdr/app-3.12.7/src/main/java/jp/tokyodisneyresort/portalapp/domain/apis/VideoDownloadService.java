package jp.tokyodisneyresort.portalapp.domain.apis;

import p144kotlin.Metadata;
import p221qb.E;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Streaming;

/* JADX INFO: compiled from: VideoDownloadService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0007J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\u0007J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\u0007J\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u0007J\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000e\u0010\u0007J\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\u0011\u0010\u0010J)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0015J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u0017\u0010\u0015J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0015J)\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u0019\u0010\u0015J)\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u001a\u0010\u0015J)\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u001b\u0010\u0015J)\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u001c\u0010\u0015J)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u001d\u0010\u0015J)\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u001e\u0010\u0015J)\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\u001f\u0010\u0015J)\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b \u0010\u0015J)\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b!\u0010\u0015J)\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b\"\u0010\u0015J)\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b#\u0010\u0015J)\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b$\u0010\u0015J)\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b%\u0010\u0015J)\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b&\u0010\u0015J)\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b'\u0010\u0015J)\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H'¢\u0006\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/VideoDownloadService;", "", "", "dateTime", "Lretrofit2/Call;", "Lqb/E;", "downloadCloudZoomVideo", "(Ljava/lang/String;)Lretrofit2/Call;", "downloadSelectAreaVideo", "downloadSelectLandVideo", "downloadSelectSeaVideo", "downloadCloudZoomNightVideo", "downloadSelectAreaNightVideo", "downloadSelectLandNightVideo", "downloadSelectSeaNightVideo", "downloadEntryRequestWinVideo", "()Lretrofit2/Call;", "downloadEntryRequestFailVideo", "animationVersion", "folder", "downloadSmartKeyMagicVideo", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "downloadSmartKeyMagicStandVideo", "downloadSmartKeyUnlockTapVideo", "downloadSmartKeyStandbyAVideo", "downloadSmartKeyStandbyBStartVideo", "downloadSmartKeyStandbyBVideo", "downloadSmartKeySuccessVideo", "downloadSmartKeyErrorAVideo", "downloadSmartKeyErrorBVideo", "downloadSmartKeyCancelVideo", "downloadSmartKeyMagicVipVideo", "downloadSmartKeyMagicStandVipVideo", "downloadSmartKeyUnlockTapVipVideo", "downloadSmartKeyStandbyAVipVideo", "downloadSmartKeyStandbyBStartVipVideo", "downloadSmartKeyStandbyBVipVideo", "downloadSmartKeySuccessVipVideo", "downloadSmartKeyErrorAVipVideo", "downloadSmartKeyErrorBVipVideo", "downloadSmartKeyCancelVipVideo", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VideoDownloadService {
    @Streaming
    @GET("limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_cloud_zoom_nighttime.mp4")
    Call<E> downloadCloudZoomNightVideo(@Path("dateTime") String dateTime);

    @Streaming
    @GET("limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_cloud_zoom.mp4")
    Call<E> downloadCloudZoomVideo(@Path("dateTime") String dateTime);

    @Streaming
    @GET("limited/static/animation/entry_request/entry_request_fail.mp4")
    Call<E> downloadEntryRequestFailVideo();

    @Streaming
    @GET("limited/static/animation/entry_request/entry_request_win.mp4")
    Call<E> downloadEntryRequestWinVideo();

    @Streaming
    @GET("limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_area_loop_nighttime.mp4")
    Call<E> downloadSelectAreaNightVideo(@Path("dateTime") String dateTime);

    @Streaming
    @GET("limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_area_loop.mp4")
    Call<E> downloadSelectAreaVideo(@Path("dateTime") String dateTime);

    @Streaming
    @GET("limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_land_nighttime.mp4")
    Call<E> downloadSelectLandNightVideo(@Path("dateTime") String dateTime);

    @Streaming
    @GET("limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_land.mp4")
    Call<E> downloadSelectLandVideo(@Path("dateTime") String dateTime);

    @Streaming
    @GET("limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_sea_nighttime.mp4")
    Call<E> downloadSelectSeaNightVideo(@Path("dateTime") String dateTime);

    @Streaming
    @GET("limited/static/animation/splash/{dateTime}/Android_xxhdpi/splash_select_sea.mp4")
    Call<E> downloadSelectSeaVideo(@Path("dateTime") String dateTime);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_cancel.mp4")
    Call<E> downloadSmartKeyCancelVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_cancel_vip.mp4")
    Call<E> downloadSmartKeyCancelVipVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_a.mp4")
    Call<E> downloadSmartKeyErrorAVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_a_vip.mp4")
    Call<E> downloadSmartKeyErrorAVipVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_b.mp4")
    Call<E> downloadSmartKeyErrorBVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_error_b_vip.mp4")
    Call<E> downloadSmartKeyErrorBVipVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic_stand_by.mp4")
    Call<E> downloadSmartKeyMagicStandVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic_stand_by_vip.mp4")
    Call<E> downloadSmartKeyMagicStandVipVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic.mp4")
    Call<E> downloadSmartKeyMagicVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_magic_vip.mp4")
    Call<E> downloadSmartKeyMagicVipVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_a.mp4")
    Call<E> downloadSmartKeyStandbyAVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_a_vip.mp4")
    Call<E> downloadSmartKeyStandbyAVipVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b_start.mp4")
    Call<E> downloadSmartKeyStandbyBStartVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b_start_vip.mp4")
    Call<E> downloadSmartKeyStandbyBStartVipVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b.mp4")
    Call<E> downloadSmartKeyStandbyBVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_stand_by_b_vip.mp4")
    Call<E> downloadSmartKeyStandbyBVipVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_success.mp4")
    Call<E> downloadSmartKeySuccessVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_success_vip.mp4")
    Call<E> downloadSmartKeySuccessVipVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_tap.mp4")
    Call<E> downloadSmartKeyUnlockTapVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);

    @Streaming
    @GET("limited/static/animation/key/android/{animationVersion}/{folder}/oc_unlock_tap_vip.mp4")
    Call<E> downloadSmartKeyUnlockTapVipVideo(@Path("animationVersion") String animationVersion, @Path("folder") String folder);
}
