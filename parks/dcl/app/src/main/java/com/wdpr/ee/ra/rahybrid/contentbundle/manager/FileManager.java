package com.wdpr.ee.ra.rahybrid.contentbundle.manager;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.R$string;
import com.wdpr.ee.ra.rahybrid.contentbundle.ContentBundleError;
import com.wdpr.ee.ra.rahybrid.contentbundle.model.ContentManifestModel;
import com.wdpr.ee.ra.rahybrid.contentbundle.model.ContentVersionModel;
import com.wdpr.ee.ra.rahybrid.model.HybridWebContentSyncConfig;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.lang.ref.WeakReference;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
@Instrumented
public class FileManager {
    private static final String TAG = "FileManager";
    private static FileManager fileManager;
    private WeakReference<Context> contextWeakReference;

    private FileManager() {
    }

    public static FileManager getInstance(Context context) {
        if (fileManager == null) {
            synchronized (FileManager.class) {
                try {
                    if (fileManager == null) {
                        fileManager = new FileManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        fileManager.contextWeakReference = new WeakReference<>(context);
        return fileManager;
    }

    public InputStream createInputStreamFromFile(String str) throws IOException {
        return new FileInputStream(new File(str));
    }

    public boolean copyResource(String str, String str2, String str3) throws Exception {
        File parentFile = new File(str2).getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        RAHybridLog.i(TAG, String.format("Copying %s to %s", str, str2));
        FileInputStream fileInputStream = new FileInputStream(str);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2));
        int iCopy = IOUtils.copy(fileInputStream, bufferedOutputStream);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
        fileInputStream.close();
        if (str3 == null || checkSum(str2, str3)) {
            return iCopy != 0;
        }
        throw ContentBundleError.getChecksumMismatchException(str, str2, str3);
    }

    public boolean copyAssetFolder(AssetManager assetManager, String str, String str2) {
        try {
            String[] list = assetManager.list(str);
            new File(str2).mkdirs();
            for (String str3 : list) {
                if (str3.contains(".")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    String str4 = File.separator;
                    sb.append(str4);
                    sb.append(str3);
                    copyAsset(assetManager, sb.toString(), str2 + str4 + str3);
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    String str5 = File.separator;
                    sb2.append(str5);
                    sb2.append(str3);
                    copyAssetFolder(assetManager, sb2.toString(), str2 + str5 + str3);
                }
            }
            return false;
        } catch (Exception e) {
            RAHybridLog.e(TAG, e.getLocalizedMessage(), e);
            return false;
        }
    }

    public String computeMD5(String str) throws IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            DigestInputStream digestInputStream = new DigestInputStream(new FileInputStream(str), messageDigest);
            try {
                do {
                } while (digestInputStream.read(new byte[8192]) != -1);
                digestInputStream.close();
                StringBuilder sb = new StringBuilder();
                for (byte b : messageDigest.digest()) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                return sb.toString();
            } catch (Throwable th) {
                try {
                    digestInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (NoSuchAlgorithmException e) {
            RAHybridLog.e(TAG, "Error initializing MD5 checker", e);
            return null;
        }
    }

    public boolean deleteLocalDirectory(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (!deleteLocalDirectory(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public boolean directoryExists(String str) {
        File file = new File(str);
        return file.isDirectory() && file.exists();
    }

    public void setActiveVersion(String str, String str2) {
        ContentVersionModel contentVersionModel;
        Map<String, ContentVersionModel> contentVersionModelMap = getContentVersionModelMap(str);
        if (contentVersionModelMap != null) {
            contentVersionModel = contentVersionModelMap.get(str);
            contentVersionModel.setActive(str2);
        } else {
            contentVersionModelMap = new HashMap<>();
            contentVersionModel = new ContentVersionModel(str2, null);
        }
        contentVersionModelMap.put(str, contentVersionModel);
        saveContentVersionModelMap(str, contentVersionModelMap);
    }

    public String getActiveVersion(String str) {
        ContentVersionModel contentVersionModel;
        Map<String, ContentVersionModel> contentVersionModelMap = getContentVersionModelMap(str);
        if (contentVersionModelMap == null || (contentVersionModel = contentVersionModelMap.get(str)) == null) {
            return null;
        }
        return contentVersionModel.getActive();
    }

    public void setDownloadedVersion(String str, String str2) {
        ContentVersionModel contentVersionModel;
        Map<String, ContentVersionModel> contentVersionModelMap = getContentVersionModelMap(str);
        if (contentVersionModelMap != null) {
            contentVersionModel = contentVersionModelMap.get(str);
            contentVersionModel.setDownloaded(str2);
        } else {
            contentVersionModelMap = new HashMap<>();
            contentVersionModel = new ContentVersionModel(null, str2);
        }
        contentVersionModelMap.put(str, contentVersionModel);
        saveContentVersionModelMap(str, contentVersionModelMap);
    }

    private void saveContentVersionModelMap(String str, Map<String, ContentVersionModel> map) {
        String json = GsonInstrumentation.toJson(new Gson(), map);
        SharedPreferences.Editor editorEdit = this.contextWeakReference.get().getSharedPreferences(this.contextWeakReference.get().getString(R$string.web_content_bundle_versions_key), 0).edit();
        editorEdit.putString(str, json);
        editorEdit.apply();
    }

    private Map<String, ContentVersionModel> getContentVersionModelMap(String str) {
        String string = this.contextWeakReference.get().getSharedPreferences(this.contextWeakReference.get().getString(R$string.web_content_bundle_versions_key), 0).getString(str, null);
        if (string == null) {
            return null;
        }
        try {
            return (Map) GsonInstrumentation.fromJson(new Gson(), string, new TypeToken<HashMap<String, ContentVersionModel>>() { // from class: com.wdpr.ee.ra.rahybrid.contentbundle.manager.FileManager.1
            }.getType());
        } catch (JsonSyntaxException e) {
            e.printStackTrace();
            RAHybridLog.e(TAG, "getContentVersionModel() JsonSyntaxException " + e.getMessage(), e);
            return null;
        }
    }

    public ContentManifestModel getLocalManifest(String str, String str2, HybridWebContentSyncConfig hybridWebContentSyncConfig) throws Exception {
        try {
            File file = new File(str2, hybridWebContentSyncConfig.getLocalManifestName());
            if (!file.exists()) {
                throw ContentBundleError.getManifestNotAvailableException(str, file.getPath());
            }
            return getLocalManifest(new FileInputStream(file.getPath()));
        } catch (IOException e) {
            RAHybridLog.e(TAG, "getLocalManifest() IOException" + e.getLocalizedMessage(), e);
            return null;
        }
    }

    public ContentManifestModel getLocalManifest(InputStream inputStream) throws JsonSyntaxException, JsonIOException {
        try {
            return (ContentManifestModel) GsonInstrumentation.fromJson(new Gson(), (Reader) new BufferedReader(new InputStreamReader(inputStream)), ContentManifestModel.class);
        } catch (JsonIOException | JsonSyntaxException e) {
            RAHybridLog.e(TAG, "getLocalManifest() IOException" + e.getLocalizedMessage(), e);
            return null;
        }
    }

    public String getLocalServerLocationWithVersion(String str, String str2) {
        if (str2 == null) {
            str2 = getActiveVersion(str);
        }
        if (str2 == null) {
            return null;
        }
        return getLocalServerLocation(str) + str2;
    }

    public String getLocalServerLocation(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(getDataDir());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public String getDataDir() {
        try {
            return this.contextWeakReference.get().getPackageManager().getPackageInfo(this.contextWeakReference.get().getPackageName(), 0).applicationInfo.dataDir;
        } catch (PackageManager.NameNotFoundException e) {
            RAHybridLog.e(TAG, "Couldn't read the package information to get data dir", e);
            return null;
        }
    }

    public String getBaseLocation(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(getDataDir());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public boolean copyAsset(AssetManager assetManager, String str, String str2) {
        try {
            InputStream inputStreamOpen = assetManager.open(str);
            new File(str2).createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            copyFile(inputStreamOpen, fileOutputStream);
            inputStreamOpen.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception e) {
            RAHybridLog.e(TAG, e.getLocalizedMessage(), e);
            return false;
        }
    }

    public void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[Defaults.RESPONSE_BODY_LIMIT];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public boolean checkSum(String str, String str2) {
        String strComputeMD5;
        try {
            strComputeMD5 = computeMD5(str);
            try {
                RAHybridLog.i(TAG, String.format("Computed: %s; given: %s", strComputeMD5, str2));
            } catch (IOException e) {
                e = e;
                RAHybridLog.e(TAG, "Error computing MD5", e);
            }
        } catch (IOException e2) {
            e = e2;
            strComputeMD5 = null;
        }
        return TextUtils.equals(strComputeMD5, str2);
    }
}
