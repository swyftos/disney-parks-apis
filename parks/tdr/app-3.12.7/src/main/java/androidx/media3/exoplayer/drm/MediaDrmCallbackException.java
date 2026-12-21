package androidx.media3.exoplayer.drm;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class MediaDrmCallbackException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.g f19993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f19994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, List<String>> f19995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19996d;

    public MediaDrmCallbackException(O0.g gVar, Uri uri, Map<String, List<String>> map, long j10, Throwable th) {
        super(th);
        this.f19993a = gVar;
        this.f19994b = uri;
        this.f19995c = map;
        this.f19996d = j10;
    }
}
