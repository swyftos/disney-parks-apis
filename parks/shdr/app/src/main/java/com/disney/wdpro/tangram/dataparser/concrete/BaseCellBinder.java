package com.disney.wdpro.tangram.dataparser.concrete;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.tangram.MVHelper;
import com.disney.wdpro.tangram.R;
import com.disney.wdpro.tangram.core.protocol.ControlBinder;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.ViewCreator;
import com.disney.wdpro.tangram.structure.viewcreator.ViewHolderCreator;
import com.disney.wdpro.tangram.structure.viewcreator.ViewHolderCreator.ViewHolder;
import com.disney.wdpro.tangram.util.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class BaseCellBinder<VH extends ViewHolderCreator.ViewHolder, V extends View> implements ControlBinder<BaseCell, V> {
    private static final String TAG = "BaseCellBinder";
    private final MVHelper mMvHelper;
    private ViewCreator<V> mViewCreator;
    private ViewHolderCreator<VH, V> viewHolderCreator;

    public BaseCellBinder(ViewHolderCreator<VH, V> viewHolderCreator, MVHelper mVHelper) {
        this.mMvHelper = (MVHelper) Preconditions.checkNotNull(mVHelper, "mvHelper should not be null");
        this.viewHolderCreator = viewHolderCreator;
    }

    public BaseCellBinder(Class<V> cls, MVHelper mVHelper) {
        this.mMvHelper = (MVHelper) Preconditions.checkNotNull(mVHelper, "mvHelper should not be null");
        this.mViewCreator = new ViewCreator<>(cls);
    }

    @Override // com.disney.wdpro.tangram.core.protocol.ViewCreator
    @SuppressLint({"ResourceType"})
    public V createView(Context context, ViewGroup viewGroup) {
        ViewHolderCreator<VH, V> viewHolderCreator = this.viewHolderCreator;
        V v = viewHolderCreator != null ? (V) viewHolderCreator.create(context, viewGroup) : (V) this.mViewCreator.create(context, viewGroup);
        if (v != null && v.getId() <= 0) {
            v.setId(R.id.TANGRAM_VIEW_CONTAINER_ID);
        }
        return v;
    }

    @Override // com.disney.wdpro.tangram.core.protocol.ViewMounter
    public void mountView(BaseCell baseCell, V v) {
        this.mMvHelper.mountView(baseCell, v);
    }

    @Override // com.disney.wdpro.tangram.core.protocol.ViewMounter
    public void unmountView(BaseCell baseCell, V v) {
        this.mMvHelper.unMountView(baseCell, v);
    }

    @Override // com.disney.wdpro.tangram.core.protocol.ViewMounter
    public void viewAttachedFromWindow(BaseCell baseCell, V v) {
        this.mMvHelper.viewAttachedFromWindow(baseCell, v);
    }

    @Override // com.disney.wdpro.tangram.core.protocol.ViewMounter
    public void viewDetachedFromWindow(BaseCell baseCell, V v) {
        this.mMvHelper.viewDetachedFromWindow(baseCell, v);
    }
}
