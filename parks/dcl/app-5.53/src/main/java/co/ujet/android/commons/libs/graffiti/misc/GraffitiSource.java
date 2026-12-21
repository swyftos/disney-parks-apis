package co.ujet.android.commons.libs.graffiti.misc;

import android.net.Uri;
import kotlin.Metadata;

/* JADX INFO: compiled from: GraffitiSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/misc/GraffitiSource;", "", "from", "Lco/ujet/android/commons/libs/graffiti/misc/GraffitiChaining;", "uri", "Landroid/net/Uri;", "path", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface GraffitiSource {
    GraffitiChaining from(Uri uri);

    GraffitiChaining from(String path);
}
