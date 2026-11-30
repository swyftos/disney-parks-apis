package com.disney.wdpro.eservices_ui.resort.mvp.view;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/mvp/view/ResortCheckInCheckOutView;", "", "setCheckInTime", "", "text", "", "setCheckOutTime", "hideCheckInCheckOutParentView", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortCheckInCheckOutView {
    void hideCheckInCheckOutParentView();

    void setCheckInTime(@Nullable String text);

    void setCheckOutTime(@Nullable String text);
}
