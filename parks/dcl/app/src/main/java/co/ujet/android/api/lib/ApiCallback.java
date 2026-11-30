package co.ujet.android.api.lib;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/api/lib/ApiCallback;", "T", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public interface ApiCallback<T> {
    void a(HttpRequest httpRequest, ApiResponse apiResponse);

    void a(HttpRequest httpRequest, Throwable th);
}
