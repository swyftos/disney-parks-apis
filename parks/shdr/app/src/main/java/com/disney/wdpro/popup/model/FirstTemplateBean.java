package com.disney.wdpro.popup.model;

import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FirstTemplateBean extends UiBean {
    private boolean closeAfterClick;
    private boolean closeAnimation;
    private String closeButtonPosition = UIProperty.bottom;
    private List<ItemBean> items;

    public final boolean getCloseAfterClick() {
        return this.closeAfterClick;
    }

    public final boolean getCloseAnimation() {
        return this.closeAnimation;
    }

    public final String getCloseButtonPosition() {
        return this.closeButtonPosition;
    }

    public final List getItems() {
        return this.items;
    }

    public final void setCloseAfterClick(boolean z) {
        this.closeAfterClick = z;
    }

    public final void setCloseAnimation(boolean z) {
        this.closeAnimation = z;
    }

    public final void setCloseButtonPosition(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.closeButtonPosition = str;
    }

    public final void setItems(List list) {
        this.items = list;
    }
}
