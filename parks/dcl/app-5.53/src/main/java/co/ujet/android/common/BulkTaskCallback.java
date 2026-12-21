package co.ujet.android.common;

import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.data.model.Call;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class BulkTaskCallback<T> implements TaskCallback<T[]> {
    public final int a;
    public final Class b = Call.class;
    public int c;
    public int d;
    public final ArrayList e;

    /* JADX INFO: renamed from: co.ujet.android.common.BulkTaskCallback$1, reason: invalid class name */
    class AnonymousClass1 implements ApiCallback<Object> {
        @Override // co.ujet.android.api.lib.ApiCallback
        public final void a(HttpRequest httpRequest, Throwable th) {
            throw null;
        }

        @Override // co.ujet.android.api.lib.ApiCallback
        public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
            apiResponse.c.getClass();
            throw null;
        }
    }

    public BulkTaskCallback(int i) {
        this.a = i;
        this.e = new ArrayList(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        int i = this.c;
        int i2 = this.a;
        if (i == i2) {
            onTaskSuccess(this.e.toArray((Object[]) Array.newInstance((Class<?>) this.b, i2)));
        } else if (i + this.d == i2) {
            onTaskFailure();
        }
    }

    public final TaskCallback b() {
        return new TaskCallback<Object>() { // from class: co.ujet.android.common.BulkTaskCallback.2
            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskFailure() {
                BulkTaskCallback bulkTaskCallback = BulkTaskCallback.this;
                bulkTaskCallback.d++;
                bulkTaskCallback.a();
            }

            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskSuccess(Object obj) {
                BulkTaskCallback.this.e.add(obj);
                BulkTaskCallback bulkTaskCallback = BulkTaskCallback.this;
                bulkTaskCallback.c++;
                bulkTaskCallback.a();
            }
        };
    }
}
