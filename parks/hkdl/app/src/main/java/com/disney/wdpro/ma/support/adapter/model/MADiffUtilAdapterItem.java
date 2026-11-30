package com.disney.wdpro.ma.support.adapter.model;

import com.disney.wdpro.commons.adapter.g;
import com.google.ar.core.ImageMetadata;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Deprecated(message = "Moved to ma-list-ui", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem", imports = {}))
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H&¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/commons/adapter/g;", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "ma-support-lib_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public interface MADiffUtilAdapterItem extends g {
    boolean compareContentTo(MADiffUtilAdapterItem other);

    /* synthetic */ int getViewType();

    boolean isTheSameAs(MADiffUtilAdapterItem other);
}
