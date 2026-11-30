package com.looksery.sdk.io;

import android.net.Uri;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface HierarchicalResourceResolver extends ResourceResolver {

    public enum NodeType {
        RegularFile,
        Directory
    }

    String[] childNamesForNode(Uri uri);

    NodeType nodeType(Uri uri);
}
