package com.baidu.mapsdkplatform.comapi.commonutils;

import android.content.Context;
import android.graphics.Bitmap;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a {
    private static final boolean a = true;

    public static Bitmap a(String str, Context context) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            if (inputStreamOpen != null) {
                return BitmapFactoryInstrumentation.decodeStream(inputStreamOpen);
            }
            return null;
        } catch (Exception unused) {
            return BitmapFactoryInstrumentation.decodeFile(a("assets/" + str, str, context));
        }
    }

    private static String a(String str, String str2, Context context) throws Throwable {
        String packageCodePath;
        File file;
        File file2;
        StringBuilder sb = new StringBuilder(context.getFilesDir().getAbsolutePath());
        if (a) {
            packageCodePath = context.getPackageCodePath();
        } else {
            packageCodePath = "";
        }
        ZipFile zipFile = null;
        try {
            try {
                try {
                    ZipFile zipFile2 = new ZipFile(packageCodePath);
                    try {
                        int iLastIndexOf = str2.lastIndexOf("/");
                        if (iLastIndexOf > 0) {
                            file = new File(context.getFilesDir().getAbsolutePath());
                            String strSubstring = str2.substring(0, iLastIndexOf);
                            file2 = new File(file.getAbsolutePath() + "/" + strSubstring, str2.substring(iLastIndexOf + 1, str2.length()));
                        } else {
                            file = new File(context.getFilesDir(), "assets");
                            file2 = new File(file.getAbsolutePath(), str2);
                        }
                        file.mkdirs();
                        ZipEntry entry = zipFile2.getEntry(str);
                        if (entry == null) {
                            try {
                                zipFile2.close();
                            } catch (IOException unused) {
                            }
                            return null;
                        }
                        a(zipFile2.getInputStream(entry), new FileOutputStream(file2));
                        sb.append("/");
                        sb.append(str);
                        zipFile2.close();
                    } catch (Exception e) {
                        e = e;
                        zipFile = zipFile2;
                        LogInstrumentation.e(a.class.getSimpleName(), "copyAssetsError", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return sb.toString();
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                return sb.toString();
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused3) {
        }
    }

    private static void a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th2) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                try {
                    fileOutputStream.close();
                    throw th2;
                } catch (IOException unused2) {
                    throw th2;
                }
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException unused3) {
        }
        try {
            fileOutputStream.close();
        } catch (IOException unused4) {
        }
    }
}
