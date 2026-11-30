package androidx.browser.trusted;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.ContextCompat;
import androidx.core.content.IntentCompat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class TrustedWebActivityIntent {
    private final List<Uri> mFileHandlingUris;
    private final Intent mIntent;
    private final List<Uri> mSharedFileUris;

    TrustedWebActivityIntent(Intent r1, List<Uri> r2, List<Uri> r3) {
        this.mIntent = r1;
        this.mSharedFileUris = r2;
        this.mFileHandlingUris = r3;
    }

    public Uri getOriginalLaunchUrl() {
        return (Uri) IntentCompat.getParcelableExtra(getIntent(), TrustedWebActivityIntentBuilder.EXTRA_ORIGINAL_LAUNCH_URL, Uri.class);
    }

    public FileHandlingData getFileHandlingData() {
        return FileHandlingData.fromBundle(getIntent().getBundleExtra(TrustedWebActivityIntentBuilder.EXTRA_FILE_HANDLING_DATA));
    }

    public int getLaunchHandlerClientMode() {
        return getIntent().getIntExtra(TrustedWebActivityIntentBuilder.EXTRA_LAUNCH_HANDLER_CLIENT_MODE, 0);
    }

    public void launchTrustedWebActivity(Context r2) {
        grantUriPermissionToProvider(r2);
        ContextCompat.startActivity(r2, this.mIntent, null);
    }

    private void grantUriPermissionToProvider(Context r5) {
        Iterator<Uri> r0 = this.mSharedFileUris.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Uri r1 = r0.next();
        r5.grantUriPermission(this.mIntent.getPackage(), r1, 1);
        goto L4
    L6:
        Iterator<Uri> r2 = this.mFileHandlingUris.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        Uri r3 = r2.next();
        r5.grantUriPermission(this.mIntent.getPackage(), r3, 3);
        goto L8
    }

    public Intent getIntent() {
        return this.mIntent;
    }
}
