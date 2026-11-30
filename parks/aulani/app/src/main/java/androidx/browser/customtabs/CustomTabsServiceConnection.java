package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsService;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public abstract class CustomTabsServiceConnection implements ServiceConnection {
    private Context mApplicationContext;

    public abstract void onCustomTabsServiceConnected(ComponentName r1, CustomTabsClient r2);

    public CustomTabsServiceConnection() {
    }

    void setApplicationContext(Context r1) {
        this.mApplicationContext = r1;
    }

    Context getApplicationContext() {
        return this.mApplicationContext;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(final ComponentName r3, IBinder r4) {
        if (this.mApplicationContext == null) goto L7;
        final ICustomTabsService r5 = ICustomTabsService.Stub.asInterface(r4);
        final Context r1 = this.mApplicationContext;
        onCustomTabsServiceConnected(r3, new AnonymousClass1(this, r5, r3, r1));
        return;
    L7:
        throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
    }
}
