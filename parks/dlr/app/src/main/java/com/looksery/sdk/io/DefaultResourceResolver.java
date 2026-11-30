package com.looksery.sdk.io;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class DefaultResourceResolver implements HierarchicalResourceResolver {
    private final AssetManager assetManager;
    private final Resources resources;

    public DefaultResourceResolver(AssetManager assetManager, Resources resources) {
        this.assetManager = assetManager;
        this.resources = resources;
    }

    @Override // com.looksery.sdk.io.HierarchicalResourceResolver
    public String[] childNamesForNode(Uri uri) throws IOException {
        String path = uri.getPath() != null ? uri.getPath() : uri.getSchemeSpecificPart();
        String str = uri.getScheme() + ":";
        str.getClass();
        switch (str) {
            case "asset:":
                return this.assetManager.list(normalizeAndroidAssetPath(path));
            case "res:":
                return null;
            case "file:":
                return new File(path).list();
            default:
                throw new IOException("Unsupported URI: " + uri);
        }
    }

    @Override // com.looksery.sdk.io.HierarchicalResourceResolver
    public HierarchicalResourceResolver.NodeType nodeType(Uri uri) throws IOException {
        String path = uri.getPath() != null ? uri.getPath() : uri.getSchemeSpecificPart();
        String str = uri.getScheme() + ":";
        str.getClass();
        switch (str) {
            case "asset:":
                String[] list = this.assetManager.list(normalizeAndroidAssetPath(path));
                return (list == null || list.length == 0) ? HierarchicalResourceResolver.NodeType.RegularFile : HierarchicalResourceResolver.NodeType.Directory;
            case "res:":
                return HierarchicalResourceResolver.NodeType.RegularFile;
            case "file:":
                File file = new File(path);
                if (file.exists()) {
                    return file.isDirectory() ? HierarchicalResourceResolver.NodeType.Directory : HierarchicalResourceResolver.NodeType.RegularFile;
                }
                return null;
            default:
                throw new IOException("Unsupported URI: " + uri);
        }
    }

    public String normalizeAndroidAssetPath(String str) {
        StringBuilder sb = new StringBuilder();
        char c = '/';
        for (char c2 : str.toCharArray()) {
            if (c != '/' || c2 != '/') {
                sb.append(c2);
                c = c2;
            }
        }
        if (c == '/' && sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    @Override // com.looksery.sdk.io.ResourceResolver
    public InputStream openResource(Uri uri) throws IOException {
        String path = uri.getPath() != null ? uri.getPath() : uri.getSchemeSpecificPart();
        String str = uri.getScheme() + ":";
        str.getClass();
        switch (str) {
            case "asset:":
                return this.assetManager.open(normalizeAndroidAssetPath(path));
            case "res:":
                try {
                    return this.resources.openRawResource(Integer.parseInt(path));
                } catch (Resources.NotFoundException e) {
                    throw new IOException(e);
                }
            case "file:":
                return new FileInputStream(path);
            default:
                throw new IOException("Don't know how to open " + uri);
        }
    }

    @Override // com.looksery.sdk.io.ResourceResolver
    public AssetFileDescriptor openResourceFd(Uri uri) throws IOException {
        String path = uri.getPath() != null ? uri.getPath() : uri.getSchemeSpecificPart();
        String str = uri.getScheme() + ":";
        str.getClass();
        switch (str) {
            case "asset:":
                return this.assetManager.openFd(normalizeAndroidAssetPath(path));
            case "res:":
                try {
                    return this.resources.openRawResourceFd(Integer.parseInt(path));
                } catch (Resources.NotFoundException e) {
                    throw new IOException(e);
                }
            case "file:":
                return new AssetFileDescriptor(ParcelFileDescriptor.open(new File(path), 268435456), 0L, -1L);
            default:
                throw new IOException("Don't know how to open fd for " + uri);
        }
    }
}
