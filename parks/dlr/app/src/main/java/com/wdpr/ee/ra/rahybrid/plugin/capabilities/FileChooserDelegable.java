package com.wdpr.ee.ra.rahybrid.plugin.capabilities;

import android.net.Uri;
import android.webkit.ValueCallback;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface FileChooserDelegable {
    boolean onShowFileChooser(ValueCallback<Uri[]> valueCallback);
}
