package com.disney.wdpro.facialpass.Utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.ImageView;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.Utils;
import com.google.common.base.Preconditions;
import com.google.common.primitives.UnsignedBytes;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class ImageUtils {
    private static final int BUFFER_SIZE = 4096;
    private static final byte[] JPEG_SIGNATURE = {-1, -40, -1};
    private static final String PICTURE_PATH = "frpicture";

    private static int[] computeFileSize(File file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        try {
            NBSBitmapFactoryInstrumentation.decodeStream(new FileInputStream(file), null, options);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return new int[]{options.outWidth, options.outHeight};
    }

    private static byte[] convertInputStreamToByteArray(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                try {
                    int i = inputStream.read(bArr, 0, 4096);
                    if (i == -1) {
                        Utils.close(inputStream);
                        Utils.close(byteArrayOutputStream);
                        return byteArrayOutputStream.toByteArray();
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Exception unused) {
                    byte[] bArr2 = new byte[0];
                    Utils.close(inputStream);
                    Utils.close(byteArrayOutputStream);
                    return bArr2;
                }
            } catch (Throwable th) {
                Utils.close(inputStream);
                Utils.close(byteArrayOutputStream);
                throw th;
            }
            Utils.close(inputStream);
            Utils.close(byteArrayOutputStream);
            throw th;
        }
    }

    public static File createFile(String str, String str2) {
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return null;
        }
        return new File(str, str2);
    }

    public static File getImageFile(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str);
            if (file.exists()) {
                return new File(file, str2);
            }
        }
        return null;
    }

    public static String getImageFileSize(File file) {
        int[] iArrComputeFileSize = computeFileSize(file);
        return String.format(Locale.CHINA, "compressed image：%d*%d, %dk", Integer.valueOf(iArrComputeFileSize[0]), Integer.valueOf(iArrComputeFileSize[1]), Long.valueOf(file.length() >> 10));
    }

    public static int getOrientation(InputStream inputStream) {
        return getOrientation(convertInputStreamToByteArray(inputStream));
    }

    public static int getOrientation(byte[] bArr) {
        int i;
        int iPack;
        if (bArr == null) {
            return 0;
        }
        int i2 = 0;
        while (true) {
            if (i2 + 3 >= bArr.length) {
                i = 0;
                break;
            }
            int i3 = i2 + 1;
            if ((bArr[i2] & UnsignedBytes.MAX_VALUE) == 255) {
                int i4 = bArr[i3] & UnsignedBytes.MAX_VALUE;
                if (i4 != 255) {
                    i3 = i2 + 2;
                    if (i4 != 216 && i4 != 1) {
                        if (i4 != 217 && i4 != 218) {
                            int iPack2 = pack(bArr, i3, 2, false);
                            if (iPack2 >= 2 && (i3 = i3 + iPack2) <= bArr.length) {
                                if (i4 == 225 && iPack2 >= 8 && pack(bArr, i2 + 4, 4, false) == 1165519206 && pack(bArr, i2 + 8, 2, false) == 0) {
                                    i2 += 10;
                                    i = iPack2 - 8;
                                    break;
                                }
                            } else {
                                return 0;
                            }
                        }
                    }
                }
                i2 = i3;
            }
            i = 0;
            i2 = i3;
            break;
        }
        if (i <= 8 || !((iPack = pack(bArr, i2, 4, false)) == 1229531648 || iPack == 1296891946)) {
            return 0;
        }
        boolean z = iPack == 1229531648;
        int iPack3 = pack(bArr, i2 + 4, 4, z) + 2;
        if (iPack3 >= 10 && iPack3 <= i) {
            int i5 = i2 + iPack3;
            int i6 = i - iPack3;
            int iPack4 = pack(bArr, i5 - 2, 2, z);
            while (true) {
                int i7 = iPack4 - 1;
                if (iPack4 <= 0 || i6 < 12) {
                    break;
                }
                if (pack(bArr, i5, 2, z) == 274) {
                    int iPack5 = pack(bArr, i5 + 8, 2, z);
                    if (iPack5 == 3) {
                        return 180;
                    }
                    if (iPack5 != 6) {
                        return iPack5 != 8 ? 0 : 270;
                    }
                    return 90;
                }
                i5 += 12;
                i6 -= 12;
                iPack4 = i7;
            }
        }
        return 0;
    }

    public static byte[] getPhotoFileBytes(String str, String str2) {
        Preconditions.checkNotNull(str, "filePath cannot be null.");
        Preconditions.checkNotNull(str2, "fileName cannot be null.");
        try {
            FileInputStream fileInputStream = new FileInputStream(createFile(str, str2));
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                try {
                    byte[] bArrConvertInputStreamToByteArray = convertInputStreamToByteArray(bufferedInputStream);
                    bufferedInputStream.close();
                    fileInputStream.close();
                    return bArrConvertInputStreamToByteArray;
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileInputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e) {
            ExceptionHandler.normal(e);
            return null;
        }
    }

    public static boolean isJPGFormat(InputStream inputStream) {
        return isJPGFormat(convertInputStreamToByteArray(inputStream));
    }

    public static boolean isJPGFormat(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
    }

    private static int pack(byte[] bArr, int i, int i2, boolean z) {
        int i3;
        if (z) {
            i += i2 - 1;
            i3 = -1;
        } else {
            i3 = 1;
        }
        int i4 = 0;
        while (true) {
            int i5 = i2 - 1;
            if (i2 <= 0) {
                return i4;
            }
            i4 = (bArr[i] & UnsignedBytes.MAX_VALUE) | (i4 << 8);
            i += i3;
            i2 = i5;
        }
    }

    public static String saveBitmap(Context context, Bitmap bitmap, String str, int i) {
        File dir = context.getDir(PICTURE_PATH, 0);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(dir, str));
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, i, bufferedOutputStream);
                    bufferedOutputStream.close();
                    fileOutputStream.close();
                    return dir.getAbsolutePath();
                } catch (Throwable th) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e) {
            ExceptionHandler.normal(e);
            return null;
        }
    }

    public static void showImage(ImageView imageView, String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        imageView.setImageBitmap(NBSBitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length));
    }

    public static void showImage(ImageView imageView, String str, String str2) {
        Bitmap bitmapDecodeStream;
        Preconditions.checkNotNull(imageView, "imageView cannot be null.");
        Preconditions.checkNotNull(str, "filePath cannot be null.");
        Preconditions.checkNotNull(str2, "fileName cannot be null.");
        try {
            bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(new FileInputStream(createFile(str, str2)));
        } catch (FileNotFoundException e) {
            ExceptionHandler.normal(e);
            bitmapDecodeStream = null;
        }
        imageView.setImageBitmap(bitmapDecodeStream);
        imageView.setLayerType(1, null);
    }
}
