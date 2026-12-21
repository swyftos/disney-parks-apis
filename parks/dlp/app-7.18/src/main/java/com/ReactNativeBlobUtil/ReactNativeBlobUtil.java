package com.ReactNativeBlobUtil;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.facebook.fbreact.specs.NativeBlobUtilsSpec;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class ReactNativeBlobUtil extends NativeBlobUtilsSpec {
    private final ReactNativeBlobUtilImpl delegate;

    @ReactMethod
    public void addListener(String str) {
    }

    public void emitExpiredEvent(Callback callback) {
    }

    public void excludeFromBackupKey(String str, Promise promise) {
    }

    public void getEnvironmentDirs(Callback callback) {
    }

    public void pathForAppGroup(String str, Promise promise) {
    }

    public void presentOpenInMenu(String str, String str2, Promise promise) {
    }

    public void presentOptionsMenu(String str, String str2, Promise promise) {
    }

    public void presentPreview(String str, String str2, Promise promise) {
    }

    @ReactMethod
    public void removeListeners(double d) {
    }

    public String syncPathAppGroup(String str) {
        return null;
    }

    public ReactNativeBlobUtil(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new ReactNativeBlobUtilImpl(reactApplicationContext);
    }

    protected Map<String, Object> getTypedExportedConstants() {
        HashMap map = new HashMap();
        map.putAll(ReactNativeBlobUtilFS.getSystemfolders(getReactApplicationContext()));
        map.putAll(ReactNativeBlobUtilFS.getLegacySystemfolders(getReactApplicationContext()));
        return map;
    }

    @NonNull
    public String getName() {
        return "ReactNativeBlobUtil";
    }

    public void fetchBlobForm(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, ReadableArray readableArray, Callback callback) {
        this.delegate.fetchBlobForm(readableMap, str, str2, str3, readableMap2, readableArray, callback);
    }

    public void fetchBlob(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, String str4, Callback callback) {
        this.delegate.fetchBlob(readableMap, str, str2, str3, readableMap2, str4, callback);
    }

    public void createFile(String str, String str2, String str3, Promise promise) {
        this.delegate.createFile(str, str2, str3, promise);
    }

    public void createFileASCII(String str, ReadableArray readableArray, Promise promise) {
        this.delegate.createFileASCII(str, readableArray, promise);
    }

    public void exists(String str, Callback callback) {
        this.delegate.exists(str, callback);
    }

    public void writeFile(String str, String str2, String str3, boolean z, boolean z2, Promise promise) {
        this.delegate.writeFile(str, str2, str3, z, z2, promise);
    }

    public void writeFileArray(String str, ReadableArray readableArray, boolean z, Promise promise) {
        this.delegate.writeFileArray(str, readableArray, z, promise);
    }

    public void writeStream(String str, String str2, boolean z, Callback callback) {
        this.delegate.writeStream(str, str2, z, callback);
    }

    public void writeArrayChunk(String str, ReadableArray readableArray, Callback callback) {
        this.delegate.writeArrayChunk(str, readableArray, callback);
    }

    public void writeChunk(String str, String str2, Callback callback) {
        this.delegate.writeChunk(str, str2, callback);
    }

    public void closeStream(String str, Callback callback) {
        this.delegate.closeStream(str, callback);
    }

    public void unlink(String str, Callback callback) {
        this.delegate.unlink(str, callback);
    }

    public void removeSession(ReadableArray readableArray, Callback callback) {
        this.delegate.removeSession(readableArray, callback);
    }

    public void ls(String str, Promise promise) {
        this.delegate.ls(str, promise);
    }

    public void stat(String str, Callback callback) {
        this.delegate.stat(str, callback);
    }

    public void lstat(String str, Callback callback) {
        this.delegate.lstat(str, callback);
    }

    public void cp(String str, String str2, Callback callback) {
        this.delegate.cp(str, str2, callback);
    }

    public void mv(String str, String str2, Callback callback) {
        this.delegate.mv(str, str2, callback);
    }

    public void mkdir(String str, Promise promise) {
        this.delegate.mkdir(str, promise);
    }

    public void readFile(String str, String str2, boolean z, Promise promise) {
        this.delegate.readFile(str, str2, z, promise);
    }

    public void hash(String str, String str2, Promise promise) {
        this.delegate.hash(str, str2, promise);
    }

    public void readStream(String str, String str2, double d, double d2, String str3) {
        this.delegate.readStream(str, str2, (int) d, (int) d2, str3);
    }

    public void cancelRequest(String str, Callback callback) {
        this.delegate.cancelRequest(str, callback);
    }

    public void enableProgressReport(String str, double d, double d2) {
        this.delegate.enableProgressReport(str, (int) d, (int) d2);
    }

    public void enableUploadProgressReport(String str, double d, double d2) {
        this.delegate.enableUploadProgressReport(str, (int) d, (int) d2);
    }

    public void slice(String str, String str2, double d, double d2, Promise promise) {
        this.delegate.slice(str, str2, (long) d, (long) d2, promise);
    }

    public void df(Callback callback) {
        this.delegate.df(callback);
    }

    public void actionViewIntent(String str, String str2, String str3, Promise promise) {
        this.delegate.actionViewIntent(str, str2, str3, promise);
    }

    public void addCompleteDownload(ReadableMap readableMap, Promise promise) {
        this.delegate.addCompleteDownload(readableMap, promise);
    }

    @RequiresApi(api = 29)
    public void copyToInternal(String str, String str2, Promise promise) {
        this.delegate.copyToInternal(str, str2, promise);
    }

    public void copyToMediaStore(ReadableMap readableMap, String str, String str2, Promise promise) {
        this.delegate.copyToMediaStore(readableMap, str, str2, promise);
    }

    public void createMediaFile(ReadableMap readableMap, String str, Promise promise) {
        this.delegate.createMediaFile(readableMap, str, promise);
    }

    @RequiresApi(api = 29)
    public void getBlob(String str, String str2, Promise promise) {
        this.delegate.getBlob(str, str2, promise);
    }

    public void getContentIntent(String str, Promise promise) {
        this.delegate.getContentIntent(str, promise);
    }

    public void getSDCardDir(Promise promise) {
        this.delegate.getSDCardDir(promise);
    }

    public void getSDCardApplicationDir(Promise promise) {
        this.delegate.getSDCardApplicationDir(promise);
    }

    public void scanFile(ReadableArray readableArray, Callback callback) {
        this.delegate.scanFile(readableArray, callback);
    }

    public void writeToMediaFile(String str, String str2, boolean z, Promise promise) {
        this.delegate.writeToMediaFile(str, str2, z, promise);
    }
}
