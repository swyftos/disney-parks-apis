package com.wdpr.ee.ra.rahybrid.plugin.capabilities;

import android.net.Uri;
import android.webkit.ValueCallback;

/* JADX INFO: loaded from: classes31.dex */
public interface FileChooserDelegable {
    boolean onShowFileChooser(ValueCallback<Uri[]> valueCallback);
}
