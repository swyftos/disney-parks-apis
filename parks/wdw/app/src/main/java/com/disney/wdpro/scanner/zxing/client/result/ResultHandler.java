package com.disney.wdpro.scanner.zxing.client.result;

import android.app.Activity;
import com.google.zxing.r;
import ne0.f;
import pe0.a;
import pe0.b;

/* JADX INFO: loaded from: classes27.dex */
public class ResultHandler {
    private static final String TAG = "ResultHandler";
    private final Activity activity;
    private final r rawResult;
    private final a result;

    public ResultHandler(Activity activity, a aVar) {
        this(activity, aVar, null);
    }

    public boolean areContentsSecure() {
        return false;
    }

    final Activity getActivity() {
        return this.activity;
    }

    public CharSequence getDisplayContents() {
        throw null;
    }

    public int getDisplayTitle() {
        return f.result_text;
    }

    public final a getResult() {
        return null;
    }

    public final b getType() {
        throw null;
    }

    public ResultHandler(Activity activity, a aVar, r rVar) {
        this.activity = activity;
        this.rawResult = rVar;
    }
}
