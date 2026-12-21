package disney.com.stickies.lib.util;

import android.content.Context;
import android.os.Handler;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class ZipHelper implements Runnable {
    private static ZipHelper zipHelperIntance;
    private Context context;
    private Handler handler;
    private InputStream inputStream;

    private ZipHelper(Context context, InputStream inputStream, Handler handler) {
        this.context = context;
        this.inputStream = inputStream;
        this.handler = handler;
    }

    public static ZipHelper getZipHelperInstance(Context context, InputStream inputStream, Handler handler) {
        if (zipHelperIntance == null) {
            zipHelperIntance = new ZipHelper(context, inputStream, handler);
        }
        return zipHelperIntance;
    }

    private void unzipToInternalStorage() throws IOException {
        if (zipHelperIntance != null) {
            ZipInputStream zipInputStream = new ZipInputStream(this.inputStream);
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    FileOutputStream fileOutputStreamOpenFileOutput = null;
                    try {
                        try {
                            if (nextEntry.isDirectory()) {
                                dirChecker("/disney/zip", nextEntry.getName());
                            } else {
                                fileOutputStreamOpenFileOutput = this.context.openFileOutput(nextEntry.getName().substring(nextEntry.getName().lastIndexOf("/") + 1, nextEntry.getName().length()), 0);
                                while (true) {
                                    int i = zipInputStream.read();
                                    if (i == -1) {
                                        break;
                                    } else {
                                        fileOutputStreamOpenFileOutput.write(i);
                                    }
                                }
                            }
                            zipInputStream.closeEntry();
                            if (fileOutputStreamOpenFileOutput != null) {
                                fileOutputStreamOpenFileOutput.close();
                            }
                        } catch (IOException e) {
                            LogInstrumentation.d("ZIP HELPER", "Error unzipping file. Trying with the next.", e);
                            zipInputStream.closeEntry();
                            if (0 != 0) {
                            }
                        }
                    } catch (Throwable th) {
                        zipInputStream.closeEntry();
                        if (0 != 0) {
                            fileOutputStreamOpenFileOutput.close();
                        }
                        throw th;
                    }
                } else {
                    this.handler.sendEmptyMessage(0);
                    zipInputStream.close();
                    return;
                }
            }
        } else {
            LogInstrumentation.e("ZIP HELPER", "ZipHelper not initialized");
        }
    }

    private void dirChecker(String str, String str2) throws IOException {
        File file = new File(str, str2);
        if (!file.getCanonicalPath().startsWith(str)) {
            throw new SecurityException("Zip Path Traversal Vulnerability");
        }
        if (file.isDirectory()) {
            return;
        }
        file.mkdirs();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            unzipToInternalStorage();
        } catch (IOException e) {
            LogInstrumentation.e("ZIP HELPER", "Error when unzipping", e);
            this.handler.sendEmptyMessage(1);
        }
    }
}
