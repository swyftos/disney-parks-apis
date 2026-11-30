package io.flutter.plugins.videoplayer;

import android.content.Context;
import b7.d0;
import e6.r;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class HttpVideoAsset extends VideoAsset {
    private final Map<String, String> httpHeaders;
    private final VideoAsset.StreamingFormat streamingFormat;
    private final String userAgent;

    /* JADX INFO: renamed from: io.flutter.plugins.videoplayer.HttpVideoAsset$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$videoplayer$VideoAsset$StreamingFormat;

        static {
            int[] iArr = new int[VideoAsset.StreamingFormat.values().length];
            $SwitchMap$io$flutter$plugins$videoplayer$VideoAsset$StreamingFormat = iArr;
            try {
                iArr[VideoAsset.StreamingFormat.SMOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$flutter$plugins$videoplayer$VideoAsset$StreamingFormat[VideoAsset.StreamingFormat.DYNAMIC_ADAPTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$flutter$plugins$videoplayer$VideoAsset$StreamingFormat[VideoAsset.StreamingFormat.HTTP_LIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    HttpVideoAsset(String str, VideoAsset.StreamingFormat streamingFormat, Map<String, String> map, String str2) {
        super(str);
        this.streamingFormat = streamingFormat;
        this.httpHeaders = map;
        this.userAgent = str2;
    }

    private static void unstableUpdateDataSourceFactory(j6.l.b bVar, Map<String, String> map, String str) {
        bVar.f(str).b(true);
        if (map.isEmpty()) {
            return;
        }
        bVar.d(map);
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    public r getMediaItem() {
        String str;
        r.c cVarH = new r.c().h(this.assetUrl);
        int i = AnonymousClass1.$SwitchMap$io$flutter$plugins$videoplayer$VideoAsset$StreamingFormat[this.streamingFormat.ordinal()];
        if (i == 1) {
            str = "application/vnd.ms-sstr+xml";
        } else if (i != 2) {
            str = i != 3 ? null : "application/x-mpegURL";
        } else {
            str = "application/dash+xml";
        }
        if (str != null) {
            cVarH.d(str);
        }
        return cVarH.a();
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    public d0.a getMediaSourceFactory(Context context) {
        return getMediaSourceFactory(context, new j6.l.b());
    }

    d0.a getMediaSourceFactory(Context context, j6.l.b bVar) {
        unstableUpdateDataSourceFactory(bVar, this.httpHeaders, this.userAgent);
        return new b7.r(context).s(new j6.k.a(context, bVar));
    }
}
