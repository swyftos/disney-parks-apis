package com.wdpr.ee.ra.rahybrid.contentbundle;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.contentbundle.manager.FileManager;
import com.wdpr.ee.ra.rahybrid.contentbundle.model.ContentManifestModel;
import com.wdpr.ee.ra.rahybrid.model.Bundle;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class ContentBundle {
    private static final String TAG = "ContentBundle";
    private Bundle bundle;
    private String contentID;
    private Context context;
    private FileManager fileManager;
    private boolean isSyncing = false;
    private String localManifestName;

    public ContentBundle(Context context, String str, String str2, Bundle bundle) {
        this.context = context;
        this.contentID = str;
        this.localManifestName = str2;
        this.bundle = bundle;
        this.fileManager = FileManager.getInstance(context);
    }

    public String getContentID() {
        return this.contentID;
    }

    public boolean isSyncing() {
        return this.isSyncing;
    }

    public void setSyncing(boolean z) {
        this.isSyncing = z;
    }

    public void activateContent() throws Exception {
        ContentManifestModel contentManifestModelByCurrentContentID = getContentManifestModelByCurrentContentID();
        if (contentManifestModelByCurrentContentID == null) {
            throw ContentBundleError.getContentManifestInvalidException(this.contentID, this.localManifestName);
        }
        String version = contentManifestModelByCurrentContentID.getVersion();
        this.fileManager.setActiveVersion(this.contentID, version);
        String path = getPath(version);
        if (this.fileManager.directoryExists(path)) {
            this.fileManager.deleteLocalDirectory(new File(path));
        }
        new File(path).mkdirs();
        this.fileManager.copyAssetFolder(this.context.getAssets(), this.contentID, path);
        String str = TAG;
        String str2 = this.contentID;
        RAHybridLog.d(str, String.format("[ContentID %s] Copied bundled content from %s to %s", str2, str2, path));
    }

    public String getActiveVersionPath() {
        String activeVersion = FileManager.getInstance(this.context).getActiveVersion(this.contentID);
        if (TextUtils.isEmpty(activeVersion)) {
            return null;
        }
        return getPath(activeVersion);
    }

    public String getPath(String str) {
        return this.fileManager.getBaseLocation(this.contentID) + str;
    }

    public ContentManifestModel getContentManifestModelByCurrentContentID() throws Exception {
        String str = this.contentID + File.separator + this.localManifestName;
        try {
            return (ContentManifestModel) GsonInstrumentation.fromJson(new Gson(), new BufferedReader(new InputStreamReader(this.context.getAssets().open(str))), ContentManifestModel.class);
        } catch (IOException e) {
            e.printStackTrace();
            throw ContentBundleError.getContentUnavailableException(this.contentID, str);
        }
    }
}
