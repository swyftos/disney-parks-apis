package com.looksery.sdk.io;

import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
public interface HierarchicalResourceResolver extends ResourceResolver {

    public enum NodeType {
        RegularFile,
        Directory
    }

    String[] childNamesForNode(Uri uri);

    NodeType nodeType(Uri uri);
}
