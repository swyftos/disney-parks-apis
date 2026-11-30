package com.disney.wdpro.ap_commerce_checkout.fragments;

import android.content.Context;
import cn.f;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.support.permissions.s;
import com.disney.wdpro.support.permissions.z;

/* JADX INFO: loaded from: classes33.dex */
public abstract class SalesLegalCopyBaseFragment extends SalesBaseFragment implements s {
    private LegalCopyNavigationListener legalCopyNavigationListener;

    public interface LegalCopyNavigationListener {
        void inLegalScreen(boolean z);
    }

    public void denied(f fVar) {
    }

    public void deniedPermanently(f fVar) {
    }

    public boolean externalDocWritePermission() {
        return z.i(this, 808, this, new f[]{f.STORAGE});
    }

    public void granted(f fVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super/*com.disney.wdpro.commons.f*/.onAttach(context);
        try {
            this.legalCopyNavigationListener = (LegalCopyNavigationListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement LegalCopyNavigationListener");
        }
    }

    public void onPause() {
        super.onPause();
        this.legalCopyNavigationListener.inLegalScreen(false);
    }

    public void onResume() {
        super.onResume();
        this.legalCopyNavigationListener.inLegalScreen(true);
    }
}
