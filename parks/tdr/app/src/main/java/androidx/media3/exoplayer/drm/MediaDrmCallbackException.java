package androidx.media3.exoplayer.drm;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class MediaDrmCallbackException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P0.g f10641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f10642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, List<String>> f10643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10644d;

    public MediaDrmCallbackException(P0.g gVar, Uri uri, Map<String, List<String>> map, long j5, Throwable th) {
        super(th);
        this.f10641a = gVar;
        this.f10642b = uri;
        this.f10643c = map;
        this.f10644d = j5;
    }
}
