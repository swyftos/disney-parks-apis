package nf0;

import java.net.URI;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class c {
    public static URI a(URI uri, String str) {
        HttpUrl httpUrlBuild = HttpUrl.get(uri).newBuilder().addPathSegments(str).build();
        List listPathSegments = httpUrlBuild.pathSegments();
        HttpUrl.Builder builderNewBuilder = httpUrlBuild.newBuilder();
        for (int size = listPathSegments.size() - 1; size >= 0; size--) {
            if (((String) listPathSegments.get(size)).isEmpty()) {
                builderNewBuilder.removePathSegment(size);
            }
        }
        return builderNewBuilder.build().uri();
    }
}
