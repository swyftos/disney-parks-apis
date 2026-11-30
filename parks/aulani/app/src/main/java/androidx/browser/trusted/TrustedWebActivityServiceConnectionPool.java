package androidx.browser.trusted;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class TrustedWebActivityServiceConnectionPool {
    private static final String TAG = "TWAConnectionPool";
    private final Map<Uri, ConnectionHolder> mConnections;
    private final Context mContext;

    static class BindToServiceAsyncTask extends AsyncTask<Void, Void, Exception> {
        private final Context mAppContext;
        private final ConnectionHolder mConnection;
        private final Intent mIntent;

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Exception doInBackground(Void[] r1) {
            return doInBackground2(r1);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(Exception r1) {
            onPostExecute2(r1);
        }

        BindToServiceAsyncTask(Context r1, Intent r2, ConnectionHolder r3) {
            this.mAppContext = r1.getApplicationContext();
            this.mIntent = r2;
            this.mConnection = r3;
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Exception doInBackground2(Void... r4) {
        L8:
            e = move-exception;
            Log.w(TrustedWebActivityServiceConnectionPool.TAG, "SecurityException while binding.", e);
            return e;
        L3:
            if (this.mAppContext.bindService(this.mIntent, this.mConnection, 4097) == false) goto L6;
            return null;
        L6:
            this.mAppContext.unbindService(this.mConnection);     // Catch: SecurityException -> L8
            return new IllegalStateException("Could not bind to the service");
        }

        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        protected void onPostExecute2(Exception r1) {
            if (r1 == null) goto L5;
            this.mConnection.cancel(r1);
            return;
        }
    }

    private TrustedWebActivityServiceConnectionPool(Context r2) {
        this.mConnections = new HashMap();
        this.mContext = r2.getApplicationContext();
    }

    public static TrustedWebActivityServiceConnectionPool create(Context r1) {
        return new TrustedWebActivityServiceConnectionPool(r1);
    }

    public ListenableFuture<TrustedWebActivityServiceConnection> connect(final Uri r3, Set<Token> r4, Executor r5) {
        ConnectionHolder r0 = this.mConnections.get(r3);
        if (r0 != null) goto L5;
        Intent r6 = createServiceIntent(this.mContext, r3, r4, true);
        if (r6 == null) goto L9;
        ConnectionHolder r1 = new ConnectionHolder(new TrustedWebActivityServiceConnectionPool$$ExternalSyntheticLambda0(this, r3));
        this.mConnections.put(r3, r1);
        new BindToServiceAsyncTask(this.mContext, r6, r1).executeOnExecutor(r5, new Void[0]);
        return r1.getServiceWrapper();
    L9:
        return FutureUtils.immediateFailedFuture(new IllegalArgumentException("No service exists for scope"));
    L5:
        return r0.getServiceWrapper();
    }

    /* JADX INFO: renamed from: lambda$connect$0$androidx-browser-trusted-TrustedWebActivityServiceConnectionPool, reason: not valid java name */
    /* synthetic */ void m66x9cdfbfef(Uri r1) {
        this.mConnections.remove(r1);
    }

    public boolean serviceExistsForScope(Uri r4, Set<Token> r5) {
        if (this.mConnections.get(r4) == null) goto L6;
        return true;
    L6:
        if (createServiceIntent(this.mContext, r4, r5, false) == null) goto L8;
        return true;
    L8:
        return false;
    }

    void unbindAllConnections() {
        Iterator<ConnectionHolder> r0 = this.mConnections.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ConnectionHolder r1 = r0.next();
        this.mContext.unbindService(r1);
        goto L4
    L6:
        this.mConnections.clear();
    }

    private Intent createServiceIntent(Context r7, Uri r8, Set<Token> r9, boolean r10) {
        if (r9 != null) goto L5;
        return null;
    L5:
        if (r9.size() == 0) goto L37;
        Intent r0 = new Intent();
        r0.setData(r8);
        r0.setAction("android.intent.action.VIEW");
        Iterator<ResolveInfo> r1 = r7.getPackageManager().queryIntentActivities(r0, 65536).iterator();
        String r2 = null;
    L9:
        if (r1.hasNext() == false) goto L17;
        String r3 = r1.next().activityInfo.packageName;
        Iterator<Token> r4 = r9.iterator();
    L12:
        if (r4.hasNext() == false) goto L9;
        if (r4.next().matches(r3, r7.getPackageManager()) == false) goto L12;
        r2 = r3;
        goto L9
    L17:
        if (r2 != null) goto L21;
        if (r10 == false) goto L20;
        Log.w(TAG, "No TWA candidates for " + r8 + " have been registered.");
    L20:
        return null;
    L21:
        Intent r5 = new Intent();
        r5.setPackage(r2);
        r5.setAction(TrustedWebActivityService.ACTION_TRUSTED_WEB_ACTIVITY_SERVICE);
        ResolveInfo r11 = r7.getPackageManager().resolveService(r5, 131072);
        if (r11 != null) goto L26;
        if (r10 == false) goto L25;
        Log.w(TAG, "Could not find TWAService for " + r2);
    L25:
        return null;
    L26:
        if (r10 == false) goto L28;
        Log.i(TAG, "Found " + r11.serviceInfo.name + " to handle request for " + r8);
    L28:
        Intent r6 = new Intent();
        r6.setComponent(new ComponentName(r2, r11.serviceInfo.name));
        return r6;
    L37:
        return null;
    }
}
