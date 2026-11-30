package org.chromium.net;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import internal.org.jni_zero.CalledByNative;
import java.io.IOException;
import org.chromium.base.ApplicationStatus;
import org.chromium.base.ThreadUtils;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class HttpNegotiateAuthenticator {
    private Bundle a;
    private final String b;

    class a implements AccountManagerCallback<Account[]> {
        private final d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Account[]> accountManagerFuture) {
            try {
                Account[] result = accountManagerFuture.getResult();
                if (result.length == 0) {
                    org.chromium.base.n.o("net_auth", "ERR_MISSING_AUTH_CREDENTIALS: No account provided for the kerberos authentication. Please verify the configuration policies and that the CONTACTS runtime permission is granted. ");
                    l.b().a(this.a.a, -341, null);
                    return;
                }
                if (result.length > 1) {
                    org.chromium.base.n.p("net_auth", "ERR_MISSING_AUTH_CREDENTIALS: Found %d accounts eligible for the kerberos authentication. Please fix the configuration by providing a single account.", Integer.valueOf(result.length));
                    l.b().a(this.a.a, -341, null);
                } else if (HttpNegotiateAuthenticator.this.b(org.chromium.base.g.d(), "android.permission.USE_CREDENTIALS", true)) {
                    org.chromium.base.n.b("net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: USE_CREDENTIALS permission not granted. Aborting authentication.");
                    l.b().a(this.a.a, -343, null);
                } else {
                    d dVar = this.a;
                    Account account = result[0];
                    dVar.e = account;
                    dVar.b.getAuthToken(account, dVar.d, dVar.c, true, (AccountManagerCallback<Bundle>) HttpNegotiateAuthenticator.this.new b(dVar), new Handler(ThreadUtils.e()));
                }
            } catch (AuthenticatorException | OperationCanceledException | IOException e) {
                org.chromium.base.n.s("net_auth", "ERR_UNEXPECTED: Error while attempting to retrieve accounts.", e);
                l.b().a(this.a.a, -9, null);
            }
        }
    }

    class b implements AccountManagerCallback<Bundle> {
        private final d a;

        class a extends BroadcastReceiver {
            final /* synthetic */ Context a;
            final /* synthetic */ b b;

            a(b bVar, Context context) {
                this.a = context;
                this.b = bVar;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                this.a.unregisterReceiver(this);
                AccountManager accountManager = this.b.a.b;
                Account account = this.b.a.e;
                String str = this.b.a.d;
                Bundle bundle = this.b.a.c;
                b bVar = this.b;
                accountManager.getAuthToken(account, str, bundle, true, (AccountManagerCallback<Bundle>) HttpNegotiateAuthenticator.this.new b(bVar.a), (Handler) null);
            }
        }

        public b(d dVar) {
            this.a = dVar;
        }

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
            try {
                Bundle result = accountManagerFuture.getResult();
                if (!result.containsKey("intent")) {
                    HttpNegotiateAuthenticator.this.c(result, this.a);
                } else {
                    Context contextD = org.chromium.base.g.d();
                    org.chromium.base.g.j(contextD, new a(this, contextD), new IntentFilter("android.accounts.LOGIN_ACCOUNTS_CHANGED"));
                }
            } catch (AuthenticatorException | OperationCanceledException | IOException e) {
                org.chromium.base.n.s("net_auth", "ERR_UNEXPECTED: Error while attempting to obtain a token.", e);
                l.b().a(this.a.a, -9, null);
            }
        }
    }

    interface c {
        void a(long j, int i, String str);
    }

    static class d {
        public final long a;
        public final AccountManager b;
        public final Bundle c;
        public final String d;
        public Account e;

        d(long j, AccountManager accountManager, Bundle bundle, String str) {
            this.a = j;
            this.b = accountManager;
            this.c = bundle;
            this.d = str;
        }
    }

    protected HttpNegotiateAuthenticator(String str) {
        this.b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Bundle bundle, d dVar) {
        this.a = bundle.getBundle("spnegoContext");
        int i = -9;
        switch (bundle.getInt("spnegoResult", 1)) {
            case 0:
                i = 0;
                break;
            case 2:
                i = -3;
                break;
            case 3:
                i = -342;
                break;
            case 4:
                i = -320;
                break;
            case 5:
                i = -338;
                break;
            case 6:
                i = -339;
                break;
            case 7:
                i = -341;
                break;
            case 8:
                i = -344;
                break;
            case 9:
                i = -329;
                break;
        }
        l.b().a(dVar.a, i, bundle.getString("authtoken"));
    }

    @CalledByNative
    static HttpNegotiateAuthenticator create(String str) {
        return new HttpNegotiateAuthenticator(str);
    }

    private void d(Context context, Activity activity, d dVar, String[] strArr) {
        if (!b(context, "android.permission.GET_ACCOUNTS", false)) {
            dVar.b.getAuthTokenByFeatures(this.b, dVar.d, strArr, activity, null, dVar.c, new b(dVar), new Handler(ThreadUtils.e()));
        } else {
            org.chromium.base.n.c("net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: %s permission not granted. Aborting authentication", "android.permission.GET_ACCOUNTS");
            l.b().a(dVar.a, -343, null);
        }
    }

    private void e(Context context, d dVar, String[] strArr) {
        if (!b(context, "android.permission.GET_ACCOUNTS", true)) {
            dVar.b.getAccountsByTypeAndFeatures(this.b, strArr, new a(dVar), new Handler(ThreadUtils.e()));
        } else {
            org.chromium.base.n.b("net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: GET_ACCOUNTS permission not granted. Aborting authentication.");
            l.b().a(dVar.a, -343, null);
        }
    }

    boolean b(Context context, String str, boolean z) {
        return (z || context.checkPermission(str, Process.myPid(), Process.myUid()) == 0) ? false : true;
    }

    @CalledByNative
    void getNextAuthToken(long j, String str, String str2, boolean z) {
        Context contextD = org.chromium.base.g.d();
        String[] strArr = {"SPNEGO"};
        Bundle bundle = new Bundle();
        if (str2 != null) {
            bundle.putString("incomingAuthToken", str2);
        }
        Bundle bundle2 = this.a;
        if (bundle2 != null) {
            bundle.putBundle("spnegoContext", bundle2);
        }
        bundle.putBoolean("canDelegate", z);
        d dVar = new d(j, AccountManager.get(contextD), bundle, "SPNEGO:HOSTBASED:" + str);
        Activity activityC = ApplicationStatus.c();
        if (activityC == null) {
            e(contextD, dVar, strArr);
        } else {
            d(contextD, activityC, dVar, strArr);
        }
    }
}
