package com.disney.messaging.mobile.android.lib.ui.util;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.messaging.mobile.android.lib.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class InflaterUtils {
    public static View inflateInboxRow(Context context, ViewGroup viewGroup) {
        return getInflater(context).inflate(R$layout.row_inbox_header, viewGroup, false);
    }

    public static View inflateProgressBarFooter(Context context, ViewGroup viewGroup) {
        return getInflater(context).inflate(R$layout.progressbar_footer, viewGroup, false);
    }

    private static LayoutInflater getInflater(Context context) {
        return (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
