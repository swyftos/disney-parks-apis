package com.ReactNativeBlobUtil;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Base64;
import com.amplitude.android.migration.DatabaseConstants;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class ReactNativeBlobUtilStream {
    private static final HashMap fileStreams = new HashMap();
    private final DeviceEventManagerModule.RCTDeviceEventEmitter emitter;
    private String encoding = ReactNativeBlobUtilConst.RNFB_RESPONSE_BASE64;
    private OutputStream writeStreamInstance = null;

    ReactNativeBlobUtilStream(ReactApplicationContext reactApplicationContext) {
        this.emitter = reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
    }

    void readStream(String str, String str2, int i, int i2, String str3, ReactApplicationContext reactApplicationContext) {
        InputStream fileInputStream;
        String strNormalizePath = ReactNativeBlobUtilUtils.normalizePath(str);
        String str4 = strNormalizePath != null ? strNormalizePath : str;
        try {
            int i3 = str2.equalsIgnoreCase(ReactNativeBlobUtilConst.RNFB_RESPONSE_BASE64) ? 4095 : 4096;
            if (i > 0) {
                i3 = i;
            }
            if (strNormalizePath != null && str4.startsWith(ReactNativeBlobUtilConst.FILE_PREFIX_BUNDLE_ASSET)) {
                fileInputStream = ReactNativeBlobUtilImpl.RCTContext.getAssets().open(str4.replace(ReactNativeBlobUtilConst.FILE_PREFIX_BUNDLE_ASSET, ""));
            } else if (strNormalizePath == null) {
                fileInputStream = ReactNativeBlobUtilImpl.RCTContext.getContentResolver().openInputStream(Uri.parse(str4));
            } else {
                fileInputStream = new FileInputStream(new File(str4));
            }
            int i4 = -1;
            int i5 = 0;
            if (str2.equalsIgnoreCase(ReactNativeBlobUtilConst.RNFB_RESPONSE_UTF8)) {
                InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, Charset.forName("UTF-8"));
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader, i3);
                char[] cArr = new char[i3];
                while (true) {
                    int i6 = bufferedReader.read(cArr, i5, i3);
                    if (i6 == i4) {
                        break;
                    }
                    emitStreamEvent(str3, "data", new String(cArr, i5, i6));
                    if (i2 > 0) {
                        SystemClock.sleep(i2);
                    }
                    cArr = cArr;
                    i4 = -1;
                    i5 = 0;
                }
                bufferedReader.close();
                inputStreamReader.close();
            } else if (str2.equalsIgnoreCase("ascii")) {
                byte[] bArr = new byte[i3];
                while (true) {
                    int i7 = fileInputStream.read(bArr);
                    if (i7 == -1) {
                        break;
                    }
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    for (int i8 = 0; i8 < i7; i8++) {
                        writableArrayCreateArray.pushInt(bArr[i8]);
                    }
                    emitStreamEvent(str3, "data", writableArrayCreateArray);
                    if (i2 > 0) {
                        SystemClock.sleep(i2);
                    }
                }
            } else {
                if (str2.equalsIgnoreCase(ReactNativeBlobUtilConst.RNFB_RESPONSE_BASE64)) {
                    byte[] bArr2 = new byte[i3];
                    while (true) {
                        int i9 = fileInputStream.read(bArr2);
                        if (i9 == -1) {
                            break;
                        }
                        if (i9 < i3) {
                            byte[] bArr3 = new byte[i9];
                            System.arraycopy(bArr2, 0, bArr3, 0, i9);
                            emitStreamEvent(str3, "data", Base64.encodeToString(bArr3, 2));
                        } else {
                            emitStreamEvent(str3, "data", Base64.encodeToString(bArr2, 2));
                        }
                        if (i2 > 0) {
                            SystemClock.sleep(i2);
                        }
                    }
                } else {
                    emitStreamEvent(str3, "error", "EINVAL", "Unrecognized encoding `" + str2 + "`, should be one of `base64`, `utf8`, `ascii`");
                }
                fileInputStream.close();
            }
            emitStreamEvent(str3, "end", "");
            fileInputStream.close();
        } catch (FileNotFoundException unused) {
            emitStreamEvent(str3, "error", "ENOENT", "No such file '" + str4 + "'");
        } catch (Exception e) {
            emitStreamEvent(str3, "error", "EUNSPECIFIED", "Failed to convert data to " + str2 + " encoded string. This might be because this encoding cannot be used for this data.");
            e.printStackTrace();
        }
    }

    void writeStream(String str, String str2, boolean z, Callback callback) {
        OutputStream fileOutputStream;
        String strNormalizePath = ReactNativeBlobUtilUtils.normalizePath(str);
        if (strNormalizePath != null) {
            str = strNormalizePath;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (strNormalizePath != null && !file.exists()) {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    callback.invoke(new Object[]{"ENOTDIR", "Failed to create parent directory of '" + str + "'"});
                    return;
                }
                if (!file.createNewFile()) {
                    callback.invoke(new Object[]{"ENOENT", "File '" + str + "' does not exist and could not be created"});
                    return;
                }
            } else if (file.isDirectory()) {
                callback.invoke(new Object[]{"EISDIR", "Expecting a file but '" + str + "' is a directory"});
                return;
            }
            if (strNormalizePath != null && str.startsWith(ReactNativeBlobUtilConst.FILE_PREFIX_BUNDLE_ASSET)) {
                fileOutputStream = ReactNativeBlobUtilImpl.RCTContext.getAssets().openFd(str.replace(ReactNativeBlobUtilConst.FILE_PREFIX_BUNDLE_ASSET, "")).createOutputStream();
            } else if (strNormalizePath == null) {
                fileOutputStream = ReactNativeBlobUtilImpl.RCTContext.getContentResolver().openOutputStream(Uri.parse(str));
            } else {
                fileOutputStream = new FileOutputStream(str, z);
            }
            this.encoding = str2;
            String string = UUID.randomUUID().toString();
            fileStreams.put(string, this);
            this.writeStreamInstance = fileOutputStream;
            callback.invoke(new Object[]{null, null, string});
        } catch (Exception e) {
            callback.invoke(new Object[]{"EUNSPECIFIED", "Failed to create write stream at path `" + str + "`; " + e.getLocalizedMessage()});
        }
    }

    static void writeChunk(String str, String str2, Callback callback) {
        ReactNativeBlobUtilStream reactNativeBlobUtilStream = (ReactNativeBlobUtilStream) fileStreams.get(str);
        try {
            reactNativeBlobUtilStream.writeStreamInstance.write(ReactNativeBlobUtilUtils.stringToBytes(str2, reactNativeBlobUtilStream.encoding));
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(new Object[]{e.getLocalizedMessage()});
        }
    }

    static void writeArrayChunk(String str, ReadableArray readableArray, Callback callback) {
        try {
            OutputStream outputStream = ((ReactNativeBlobUtilStream) fileStreams.get(str)).writeStreamInstance;
            byte[] bArr = new byte[readableArray.size()];
            for (int i = 0; i < readableArray.size(); i++) {
                bArr[i] = (byte) readableArray.getInt(i);
            }
            outputStream.write(bArr);
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(new Object[]{e.getLocalizedMessage()});
        }
    }

    static void closeStream(String str, Callback callback) {
        try {
            HashMap map = fileStreams;
            OutputStream outputStream = ((ReactNativeBlobUtilStream) map.get(str)).writeStreamInstance;
            map.remove(str);
            outputStream.close();
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(new Object[]{e.getLocalizedMessage()});
        }
    }

    private void emitStreamEvent(String str, String str2, String str3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(DatabaseConstants.EVENT_FIELD, str2);
        writableMapCreateMap.putString("detail", str3);
        writableMapCreateMap.putString("streamId", str);
        this.emitter.emit(ReactNativeBlobUtilConst.EVENT_FILESYSTEM, writableMapCreateMap);
    }

    private void emitStreamEvent(String str, String str2, WritableArray writableArray) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(DatabaseConstants.EVENT_FIELD, str2);
        writableMapCreateMap.putArray("detail", writableArray);
        writableMapCreateMap.putString("streamId", str);
        this.emitter.emit(ReactNativeBlobUtilConst.EVENT_FILESYSTEM, writableMapCreateMap);
    }

    private void emitStreamEvent(String str, String str2, String str3, String str4) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(DatabaseConstants.EVENT_FIELD, str2);
        writableMapCreateMap.putString("code", str3);
        writableMapCreateMap.putString("detail", str4);
        writableMapCreateMap.putString("streamId", str);
        this.emitter.emit(ReactNativeBlobUtilConst.EVENT_FILESYSTEM, writableMapCreateMap);
    }
}
