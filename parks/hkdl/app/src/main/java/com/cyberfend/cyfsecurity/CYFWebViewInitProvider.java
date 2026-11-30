package com.cyberfend.cyfsecurity;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.webkit.WebView;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import hq0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class CYFWebViewInitProvider extends ContentProvider {
    static String a;
    static String b;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String c;
    static String d;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z) {
        if (z) {
            a(false);
        }
        a = s0.b("bD^XP`wJO^aIGY|YlFGleB");
        b = s0.b("g|qcPf\u0001WE\tDHOI\fEbDG~e\u0010^ZXKYEG\u0007\u001c");
        c = s0.b("@vybTkCBZ");
        d = s0.b("de{jEvHLD\tAI\u000eZIIuYK\u007f Y\\ZN\u0019");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            System.loadLibrary(c);
            SensorDataBuilder.a().b();
        } catch (Exception | UnsatisfiedLinkError e) {
            SensorDataBuilder.b = true;
            LogInstrumentation.e(a, b + e.getMessage(), e);
        }
        try {
            Context context = getContext();
            if (context != null) {
                String processName = Application.getProcessName();
                if (!context.getPackageName().equals(processName)) {
                    WebView.setDataDirectorySuffix(processName);
                }
            }
        } catch (Exception e2) {
            a.a.d(a, d + e2.getLocalizedMessage(), new Throwable[0]);
        }
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
