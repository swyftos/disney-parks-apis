package pl;

import com.disney.wdpro.android.mdx.business.m;

/* JADX INFO: loaded from: classes32.dex */
public class a extends m {
    private int mLen;

    public a(int i, int i2) {
        super(i2);
        this.mLen = i;
    }

    @Override // com.disney.wdpro.android.mdx.business.m
    public boolean f(CharSequence charSequence) {
        return charSequence.length() <= this.mLen;
    }
}
