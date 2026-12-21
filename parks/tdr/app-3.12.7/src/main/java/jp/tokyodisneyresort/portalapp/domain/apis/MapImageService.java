package jp.tokyodisneyresort.portalapp.domain.apis;

import p144kotlin.Metadata;
import p221qb.E;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* JADX INFO: compiled from: MapImageService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u0002H'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/MapImageService;", "", "", "time", "", "x", "y", "zoom", "dayNight", "Lretrofit2/Call;", "Lqb/E;", "requestMapImage", "(Ljava/lang/String;IIILjava/lang/String;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MapImageService {
    @GET("limited/map-image/{dateTime}/{dayNight}/z{zoom}/{x}_{y}.jpg")
    Call<E> requestMapImage(@Path("dateTime") String time, @Path("x") int x10, @Path("y") int y10, @Path("zoom") int zoom, @Path("dayNight") String dayNight);
}
