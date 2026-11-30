package com.baidu.xclient.gdid.b;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.xclient.gdid.e;
import com.baidu.xclient.gdid.k.d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public static String a;

    public static String a(Context context) {
        try {
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
            String strB = b(context);
            a = strB;
            if (TextUtils.isEmpty(strB)) {
                String strC = c(context);
                a = strC;
                if (TextUtils.isEmpty(strC)) {
                    a = e.e().q();
                }
            }
            if (TextUtils.isEmpty(a)) {
                String strA = com.baidu.mshield.b.f.e.a(UUID.randomUUID().toString());
                a = strA;
                String str = new String(Base64.encode(com.baidu.xclient.gdid.a.a(strA.getBytes("UTF-8"), com.baidu.mshield.b.f.a.a(16)), 10), "UTF-8");
                e.e().c(str);
                a(context, str);
                b(context, str);
            } else {
                a = new String(com.baidu.xclient.gdid.a.b(Base64.decode(a, 10), com.baidu.mshield.b.f.a.a(16)), "UTF-8");
            }
            return a;
        } catch (Throwable th2) {
            d.a(th2);
            a = "";
        }
    }

    public static String b(Context context) {
        try {
            return com.baidu.mshield.b.e.a.a(context, "setting_gdidv", false);
        } catch (Throwable th2) {
            d.a(th2);
            return null;
        }
    }

    public static String c(Context context) {
        try {
            if (context.checkPermission("android.permission.READ_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == -1) {
                return "";
            }
            File fileA = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
            if (fileA == null) {
                return null;
            }
            FileReader fileReader = new FileReader(fileA);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    fileReader.close();
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (Throwable th2) {
            d.a(th2);
            return null;
        }
    }

    public static void a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context.checkPermission("android.permission.WRITE_SETTINGS", Process.myPid(), Process.myUid()) == 0) {
                com.baidu.mshield.b.e.a.a(context, "setting_gdidv", str);
            }
        } catch (Throwable th2) {
            d.a(th2);
        }
    }

    public static void b(Context context, String str) {
        Throwable th2;
        FileChannel channel;
        FileOutputStream fileOutputStream;
        try {
            if (TextUtils.isEmpty(str) || context.checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == -1) {
                return;
            }
            FileLock fileLockTryLock = null;
            try {
                try {
                    File fileA = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
                    if (fileA != null) {
                        File parentFile = fileA.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdir();
                        }
                        if (!fileA.exists()) {
                            fileA.createNewFile();
                        }
                        byte[] bytes = str.getBytes();
                        fileOutputStream = new FileOutputStream(fileA);
                        try {
                            channel = fileOutputStream.getChannel();
                            try {
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null && fileLockTryLock.isValid()) {
                                    fileOutputStream.write(bytes);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    d.a(th2);
                                    if (fileLockTryLock != null) {
                                        fileLockTryLock.release();
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    if (fileLockTryLock != null) {
                                        try {
                                            fileLockTryLock.release();
                                        } catch (Throwable th5) {
                                            d.a(th5);
                                            throw th4;
                                        }
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    throw th4;
                                }
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            channel = null;
                        }
                    } else {
                        channel = null;
                        fileOutputStream = null;
                    }
                    if (fileLockTryLock != null) {
                        fileLockTryLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th7) {
                    d.a(th7);
                }
            } catch (Throwable th8) {
                th2 = th8;
                channel = null;
                fileOutputStream = null;
            }
        } catch (Throwable th9) {
            d.a(th9);
        }
    }
}
