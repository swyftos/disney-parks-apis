package com.cyberfend.cyfsecurity;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import hq0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
public class SoLibraryInitProvider extends ContentProvider {
    static String a;
    static String b;
    static String c;

    static {
        b(false);
    }

    private void a() {
        try {
            System.loadLibrary(b);
            SensorDataBuilder.a().b();
        } catch (Exception | UnsatisfiedLinkError e) {
            SensorDataBuilder.b = true;
            LogInstrumentation.e(c, a + e.getMessage(), e);
        }
    }

    public static /* synthetic */ void b(boolean z) {
        if (z) {
            b(false);
        }
        a = s0.b("g|qcPf\u0001WE\tDHOI\fEbDG~e\u0010^ZXKYEG\u0007\u001c");
        b = s0.b("@vybTkCBZ");
        c = s0.b("rrTfWp@QS`FNZ}^DuYJmr");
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
        a();
        return true;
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
