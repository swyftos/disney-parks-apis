package com.disney.wdpro.support.permission.source;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ContextSource extends Source {
    private Context mContext;

    public ContextSource(Context context) {
        this.mContext = context;
    }

    @Override // com.disney.wdpro.support.permission.source.Source
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.disney.wdpro.support.permission.source.Source
    public void startActivity(Intent intent) {
        this.mContext.startActivity(intent);
    }

    @Override // com.disney.wdpro.support.permission.source.Source
    public void startActivityForResult(Intent intent, int i) {
        this.mContext.startActivity(intent);
    }
}
