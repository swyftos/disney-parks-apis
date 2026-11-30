package androidx.browser.browseractions;

import android.app.PendingIntent;
import android.net.Uri;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated
public class BrowserActionItem {
    private final PendingIntent mAction;
    private int mIconId;
    private Uri mIconUri;
    private Runnable mRunnableAction;
    private final String mTitle;

    public BrowserActionItem(String r1, PendingIntent r2, int r3) {
        this.mTitle = r1;
        this.mAction = r2;
        this.mIconId = r3;
    }

    public BrowserActionItem(String r1, PendingIntent r2, Uri r3) {
        this.mTitle = r1;
        this.mAction = r2;
        this.mIconUri = r3;
    }

    BrowserActionItem(String r1, Runnable r2) {
        this.mTitle = r1;
        this.mAction = null;
        this.mRunnableAction = r2;
    }

    public BrowserActionItem(String r2, PendingIntent r3) {
        this(r2, r3, 0);
    }

    public int getIconId() {
        return this.mIconId;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public PendingIntent getAction() {
        PendingIntent r1 = this.mAction;
        if (r1 == null) goto L6;
        return r1;
    L6:
        throw new IllegalStateException("Can't call getAction on BrowserActionItem with null action.");
    }

    public Uri getIconUri() {
        return this.mIconUri;
    }

    Runnable getRunnableAction() {
        return this.mRunnableAction;
    }
}
