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
import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
public class WriteImageTask extends AsyncTask implements TraceFieldInterface {
    public Trace _nr_trace;
    private FileStorage fileStorage;

    public WriteImageTask(FileStorage fileStorage) {
        this.fileStorage = fileStorage;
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
    protected /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) throws Throwable {
        try {
            TraceMachine.enterMethod(this._nr_trace, "WriteImageTask#doInBackground", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "WriteImageTask#doInBackground", (ArrayList) null);
        }
        Void voidDoInBackground = doInBackground(objArr);
        TraceMachine.exitMethod();
        return voidDoInBackground;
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

    /* JADX WARN: Code duplicated, block: B:37:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.AsyncTask
    protected Void doInBackground(Object... objArr) throws Throwable {
        OutputStream outputStreamOpenOutputStream;
        String str = (String) objArr[0];
        Bitmap bitmap = (Bitmap) objArr[1];
        Bitmap image = readImage(str);
        OutputStream outputStream = null;
        if (image != null && !image.sameAs(bitmap)) {
            try {
                outputStreamOpenOutputStream = this.fileStorage.openOutputStream(getFilenameForUrl(str));
                if (outputStreamOpenOutputStream != null) {
                    try {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
                        } catch (Exception e) {
                            e = e;
                            this.fileStorage.notifyListeners("onCaughtException", e);
                            if (outputStreamOpenOutputStream != null) {
                            }
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        outputStream = outputStreamOpenOutputStream;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e2) {
                                this.fileStorage.notifyListeners("onCaughtException", e2);
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.close();
                    } catch (IOException e3) {
                        this.fileStorage.notifyListeners("onCaughtException", e3);
                        e3.printStackTrace();
                    }
                }
            } catch (Exception e4) {
                e = e4;
                outputStreamOpenOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (outputStream != null) {
                    outputStream.close();
                }
                throw th;
            }
        }
        return null;
    }
}
