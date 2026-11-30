package com.wdpr.ee.ra.rahybrid.plugin.capabilities;

import android.net.Uri;
import android.webkit.ValueCallback;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface FileChooserDelegable {
    boolean onShowFileChooser(ValueCallback<Uri[]> valueCallback);
}
