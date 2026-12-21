package com.wdpr.ee.ra.rahybrid.contentbundle;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.wdpr.ee.ra.rahybrid.contentbundle.interfaces.ContentBundleSyncListener;
import com.wdpr.ee.ra.rahybrid.contentbundle.manager.FileManager;
import com.wdpr.ee.ra.rahybrid.contentbundle.model.ContentManifestModel;
import com.wdpr.ee.ra.rahybrid.model.HybridWebContentSyncConfig;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.JWTUtil;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class ContentBundleCoordinator {
    private static final String TAG = "ContentBundleCoordinator";
    public static int httpConnectionTimeoutMS = 20000;
    public static int httpReadTimeoutMS = 20000;
    private ContentBundle contentBundle;
    private Context context;
    private String customUserAgentValue;
    private FileManager fileManager;
    private HybridWebContentSyncConfig webContentSyncConfig;

    public void sync(ContentBundleSyncListener contentBundleSyncListener) throws Exception {
        if (this.contentBundle.isSyncing()) {
            throw ContentBundleError.getSyncAlreadyInProgressException(this.contentBundle.getContentID());
        }
        this.contentBundle.setSyncing(true);
        if (this.fileManager.getActiveVersion(this.contentBundle.getContentID()) == null) {
            this.contentBundle.activateContent();
        }
        String activeVersion = this.fileManager.getActiveVersion(this.contentBundle.getContentID());
        if (TextUtils.isEmpty(activeVersion)) {
            throw ContentBundleError.getContentVersionUnavailableException(this.contentBundle.getContentID(), activeVersion);
        }
        ContentManifestModel localManifest = getLocalManifest(activeVersion);
        if (localManifest == null) {
            throw ContentBundleError.getContentManifestInvalidException(this.contentBundle.getContentID(), activeVersion);
        }
        if (TextUtils.isEmpty(this.customUserAgentValue)) {
            this.customUserAgentValue = localManifest.getUserAgent();
        }
        ContentManifestModel remoteManifest = getRemoteManifest(this.customUserAgentValue, this.webContentSyncConfig);
        if (remoteManifest == null) {
            throw ContentBundleError.getManifestNotAvailableException(this.contentBundle.getContentID(), activeVersion);
        }
        int iCheckManifestVersion = checkManifestVersion(localManifest.getVersion(), remoteManifest.getVersion());
        if (iCheckManifestVersion == 101) {
            RAHybridLog.i(TAG, "Already up-to-date");
            contentBundleSyncListener.onNoChange(localManifest.getVersion());
        } else if (iCheckManifestVersion == 102) {
            String str = TAG;
            RAHybridLog.i(str, "Update available");
            byte[] byteArray = JWTUtil.getByteArray(this.context, this.contentBundle.getContentID(), this.webContentSyncConfig);
            if (byteArray == null) {
                RAHybridLog.i(str, "No Public Key provided to validate JWT");
                contentBundleSyncListener.onFailure(Collections.singletonList(ContentBundleError.getPublicKeyNotFoundException(this.contentBundle.getContentID(), this.webContentSyncConfig.getRemoteContentUrl()).getMessage()));
            } else if (!JWTUtil.validateToken(remoteManifest, byteArray)) {
                RAHybridLog.i(str, "JWT failed verification or claims failed validation");
                contentBundleSyncListener.onFailure(Collections.singletonList(ContentBundleError.getJWTInvalidException(this.contentBundle.getContentID(), this.webContentSyncConfig.getRemoteContentUrl()).getMessage()));
            } else {
                File file = new File(this.fileManager.getBaseLocation(this.contentBundle.getContentID()), remoteManifest.getVersion());
                String path = file.getPath();
                String str2 = path + ".bak";
                File file2 = new File(str2);
                if (file.exists()) {
                    RAHybridLog.i(str, "Backing up " + path + " to " + str2);
                    file.renameTo(file2);
                }
                List<String> listUpdateWebContent = updateWebContent(path, localManifest, remoteManifest);
                if (listUpdateWebContent.size() > 0) {
                    if (file2.exists()) {
                        file.delete();
                        file2.renameTo(file);
                    }
                    contentBundleSyncListener.onFailure(listUpdateWebContent);
                } else {
                    this.fileManager.setDownloadedVersion(this.contentBundle.getContentID(), remoteManifest.getVersion());
                    contentBundleSyncListener.onSuccess(remoteManifest.getVersion(), localManifest.getVersion());
                }
            }
        }
        this.contentBundle.setSyncing(false);
    }

    public int checkManifestVersion(String str, String str2) {
        if (str2.equalsIgnoreCase(str)) {
            return C4Constants.HttpError.SWITCH_PROTOCOL;
        }
        return 102;
    }

    public ContentManifestModel getLocalManifest(String str) throws Exception {
        String contentID = this.contentBundle.getContentID();
        return this.fileManager.getLocalManifest(contentID, this.fileManager.getLocalServerLocationWithVersion(contentID, str), this.webContentSyncConfig);
    }

    public ContentManifestModel getRemoteManifest(String str, HybridWebContentSyncConfig hybridWebContentSyncConfig) {
        try {
            URL url = new URL(hybridWebContentSyncConfig.getRemoteContentUrl());
            URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
            uRLConnectionOpenConnection.setConnectTimeout(httpConnectionTimeoutMS);
            uRLConnectionOpenConnection.setReadTimeout(httpReadTimeoutMS);
            uRLConnectionOpenConnection.setRequestProperty(AbstractCBLWebSocket.HEADER_USER_AGENT, str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnectionOpenConnection.getInputStream()));
                try {
                    try {
                        ContentManifestModel contentManifestModel = (ContentManifestModel) GsonInstrumentation.fromJson(new Gson(), bufferedReader, ContentManifestModel.class);
                        bufferedReader.close();
                        return contentManifestModel;
                    } catch (JsonSyntaxException | JsonIOException e) {
                        RAHybridLog.e(TAG, e.getLocalizedMessage(), e);
                        throw ContentBundleError.getContentManifestInvalidException(this.contentBundle.getContentID(), url.toString());
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e2) {
                RAHybridLog.e(TAG, e2.getLocalizedMessage(), e2);
                return null;
            }
        } catch (IOException e3) {
            RAHybridLog.e(TAG, e3.getLocalizedMessage(), e3);
            return null;
        }
    }

    public void downloadContent(String str, String str2, String str3) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
        httpURLConnection.setConnectTimeout(httpConnectionTimeoutMS);
        httpURLConnection.setReadTimeout(httpReadTimeoutMS);
        httpURLConnection.setRequestMethod(HybridContentServer.WebRequestMethodType.GET);
        httpURLConnection.setRequestProperty(AbstractCBLWebSocket.HEADER_USER_AGENT, this.customUserAgentValue);
        httpURLConnection.setDoInput(true);
        httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
        try {
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            File fileCreateTempFile = File.createTempFile(new File(str2).getName(), null, this.context.getCacheDir());
            RAHybridLog.i(TAG, String.format("Downloading %s to %s", str, fileCreateTempFile.getPath()));
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileCreateTempFile));
            IOUtils.copy(inputStream, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            inputStream.close();
            this.fileManager.copyResource(fileCreateTempFile.getPath(), str2, str3);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public List<String> updateWebContent(String str, ContentManifestModel contentManifestModel, ContentManifestModel contentManifestModel2) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            RAHybridLog.e(TAG, "Required parameters not set correctly for downloading resources");
            arrayList.add("destPath can not be null");
            return arrayList;
        }
        for (ContentManifestModel.Resource resource : contentManifestModel2.getResourceList()) {
            String path = new File(str, resource.getPath()).getPath();
            if (contentManifestModel.containsResource(resource)) {
                String path2 = new File(this.fileManager.getLocalServerLocationWithVersion(this.contentBundle.getContentID(), null), resource.getPath()).getPath();
                RAHybridLog.d(TAG, "Source Path: " + path2);
                try {
                    this.fileManager.copyResource(path2, path, resource.getMd5());
                } catch (Exception e) {
                    RAHybridLog.e(TAG, "Error copying file" + path2, e);
                    arrayList.add(e.getMessage());
                }
            } else {
                Uri uriWithAppendedPath = Uri.withAppendedPath(Uri.parse(contentManifestModel2.getContentUrl()), resource.getPath());
                try {
                    downloadContent(uriWithAppendedPath.toString(), path, resource.getMd5());
                } catch (Exception e2) {
                    RAHybridLog.e(TAG, "Error downloading file " + uriWithAppendedPath, e2);
                    arrayList.add(e2.getMessage());
                }
            }
        }
        try {
            downloadContent(this.webContentSyncConfig.getRemoteContentUrl(), new File(str, this.webContentSyncConfig.getLocalManifestName()).getPath(), null);
        } catch (Exception e3) {
            RAHybridLog.e(TAG, "Error downloading file " + this.webContentSyncConfig.getRemoteContentUrl(), e3);
            arrayList.add(e3.getMessage());
        }
        return arrayList;
    }
}
