package co.ujet.android.api.lib;

import co.ujet.android.common.TaskCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/api/lib/TaskCallbackWrapper;", "T", "Lco/ujet/android/api/lib/ApiCallback;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class TaskCallbackWrapper<T> implements ApiCallback<T> {
    public final TaskCallback a;

    public TaskCallbackWrapper(TaskCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
    }

    @Override // co.ujet.android.api.lib.ApiCallback
    public final void a(HttpRequest httpRequest, Throwable throwable) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.a.onTaskFailure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.api.lib.ApiCallback
    public final void a(HttpRequest httpRequest, ApiResponse response) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(response, "response");
        int i = response.a;
        if (i == 200 || i == 201) {
            this.a.onTaskSuccess(response.c);
        } else {
            this.a.onTaskFailure();
        }
    }
}
