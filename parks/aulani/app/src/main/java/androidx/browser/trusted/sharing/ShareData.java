package androidx.browser.trusted.sharing;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class ShareData {
    public static final String KEY_TEXT = "androidx.browser.trusted.sharing.KEY_TEXT";
    public static final String KEY_TITLE = "androidx.browser.trusted.sharing.KEY_TITLE";
    public static final String KEY_URIS = "androidx.browser.trusted.sharing.KEY_URIS";
    public final String text;
    public final String title;
    public final List<Uri> uris;

    public ShareData(String r1, String r2, List<Uri> r3) {
        this.title = r1;
        this.text = r2;
        this.uris = r3;
    }

    public Bundle toBundle() {
        Bundle r0 = new Bundle();
        r0.putString("androidx.browser.trusted.sharing.KEY_TITLE", this.title);
        r0.putString("androidx.browser.trusted.sharing.KEY_TEXT", this.text);
        if (this.uris == null) goto L5;
        r0.putParcelableArrayList(KEY_URIS, new ArrayList(this.uris));
    L5:
        return r0;
    }

    public static ShareData fromBundle(Bundle r4) {
        return new ShareData(r4.getString("androidx.browser.trusted.sharing.KEY_TITLE"), r4.getString("androidx.browser.trusted.sharing.KEY_TEXT"), r4.getParcelableArrayList(KEY_URIS));
    }
}
