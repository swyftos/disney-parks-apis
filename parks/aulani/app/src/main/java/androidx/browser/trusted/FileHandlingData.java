package androidx.browser.trusted;

import android.net.Uri;
import android.os.Bundle;
import androidx.core.os.BundleCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class FileHandlingData {
    public static final String KEY_URIS = "androidx.browser.trusted.KEY_URIS";
    public final List<Uri> uris;

    public FileHandlingData(List<Uri> r1) {
        this.uris = (List) Objects.requireNonNull(r1);
    }

    public Bundle toBundle() {
        Bundle r0 = new Bundle();
        if (this.uris == null) goto L5;
        r0.putParcelableArrayList(KEY_URIS, new ArrayList(this.uris));
    L5:
        return r0;
    }

    public static FileHandlingData fromBundle(Bundle r3) {
        return new FileHandlingData(BundleCompat.getParcelableArrayList(r3, KEY_URIS, Uri.class));
    }
}
