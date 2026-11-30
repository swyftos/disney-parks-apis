package com.disney.wdpro.scanner.zxing.client.result;

import android.app.Activity;
import com.google.zxing.Result;
import com.google.zxing.client.android.R;
import com.google.zxing.client.result.ParsedResult;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ResultHandler {
    private static final String TAG = "ResultHandler";
    private final Activity activity;
    private final Result rawResult;
    private final ParsedResult result;

    public boolean areContentsSecure() {
        return false;
    }

    public ResultHandler(Activity activity, ParsedResult parsedResult) {
        this(activity, parsedResult, null);
    }

    public ResultHandler(Activity activity, ParsedResult parsedResult, Result result) {
        this.result = parsedResult;
        this.activity = activity;
        this.rawResult = result;
    }

    public final ParsedResult getResult() {
        return this.result;
    }

    final Activity getActivity() {
        return this.activity;
    }

    public CharSequence getDisplayContents() {
        return this.result.getDisplayResult().replace("\r", "");
    }

    public int getDisplayTitle() {
        return R.string.result_text;
    }

    public final ParsedResultType getType() {
        return this.result.getType();
    }
}
