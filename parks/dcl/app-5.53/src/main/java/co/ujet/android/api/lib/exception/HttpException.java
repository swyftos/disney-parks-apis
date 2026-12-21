package co.ujet.android.api.lib.exception;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/api/lib/exception/HttpException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public class HttpException extends RuntimeException {
    public HttpException() {
        this(null, 3);
    }

    public HttpException(String str, int i) {
        super((i & 1) != 0 ? null : str, null);
    }
}
