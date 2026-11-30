package am;

import android.content.Context;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UUID;

/* JADX INFO: loaded from: classes33.dex */
public class a {
    private static final String APP_INSTANCE_ID_FILE_NAME = "APP_INSTANCE_ID";
    private static String sAppInstanceId;

    public static synchronized String a(Context context, String str) {
        try {
            if (sAppInstanceId == null) {
                File file = new File(context.getFilesDir(), APP_INSTANCE_ID_FILE_NAME);
                try {
                    if (!file.exists()) {
                        c(file, str);
                    }
                    sAppInstanceId = b(file);
                } catch (Exception e) {
                    file.getAbsolutePath();
                    throw new RuntimeException(e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return sAppInstanceId;
    }

    private static String b(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        byte[] bArr = new byte[(int) randomAccessFile.length()];
        randomAccessFile.readFully(bArr);
        randomAccessFile.close();
        return new String(bArr, "UTF-8");
    }

    private static void c(File file, String str) throws IOException {
        String str2 = str + APCommerceConstants.DATE_SEPARATOR + UUID.randomUUID().toString();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(str2.getBytes("UTF-8"));
        fileOutputStream.close();
    }
}
