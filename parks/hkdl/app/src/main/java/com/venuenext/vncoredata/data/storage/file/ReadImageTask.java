package com.venuenext.vncoredata.data.storage.file;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
public class ReadImageTask extends AsyncTask implements TraceFieldInterface {
    public Trace _nr_trace;
    private FileStorage fileStorage;
    private FileStorage.StorageResult storageResult;

    public ReadImageTask(FileStorage fileStorage, FileStorage.StorageResult storageResult) {
        this.fileStorage = fileStorage;
        this.storageResult = storageResult;
    }

    private String getFilenameForUrl(String str) {
        int length = str.length() / 2;
        return String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode());
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ReadImageTask#doInBackground", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ReadImageTask#doInBackground", (ArrayList) null);
        }
        Bitmap bitmapDoInBackground = doInBackground(objArr);
        TraceMachine.exitMethod();
        return bitmapDoInBackground;
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ReadImageTask#onPostExecute", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ReadImageTask#onPostExecute", (ArrayList) null);
        }
        onPostExecute((Bitmap) obj);
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x001a A[EXC_TOP_SPLITTER, PHI: r1 r6
  0x001a: PHI (r1v5 android.graphics.Bitmap) = (r1v0 android.graphics.Bitmap), (r1v9 android.graphics.Bitmap) binds: [B:21:0x0034, B:11:0x0018] A[DONT_GENERATE, DONT_INLINE]
  0x001a: PHI (r6v7 java.io.InputStream) = (r6v6 java.io.InputStream), (r6v10 java.io.InputStream) binds: [B:21:0x0034, B:11:0x0018] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.InputStream] */
    public Bitmap readImage(String str) throws Throwable {
        Throwable th;
        InputStream inputStreamOpenInputStream;
        Bitmap bitmapDecodeStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.fileStorage.openInputStream(getFilenameForUrl(str));
                if (inputStreamOpenInputStream != null) {
                    try {
                        bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream);
                    } catch (Exception e) {
                        e = e;
                        this.fileStorage.notifyListeners("onCaughtException", e);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e2) {
                                this.fileStorage.notifyListeners("onCaughtException", e2);
                                e2.printStackTrace();
                            }
                        }
                    }
                }
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
            } catch (Throwable th2) {
                th = th2;
                if (str != 0) {
                    try {
                        str.close();
                    } catch (IOException e3) {
                        this.fileStorage.notifyListeners("onCaughtException", e3);
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            inputStreamOpenInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            str = 0;
            if (str != 0) {
                str.close();
            }
            throw th;
        }
        return bitmapDecodeStream;
    }

    @Override // android.os.AsyncTask
    protected Bitmap doInBackground(Object... objArr) {
        return readImage((String) objArr[0]);
    }

    protected void onPostExecute(Bitmap bitmap) {
        FileStorage.StorageResult storageResult = this.storageResult;
        if (storageResult != null) {
            storageResult.onBitmapLoaded(bitmap);
        }
    }
}
