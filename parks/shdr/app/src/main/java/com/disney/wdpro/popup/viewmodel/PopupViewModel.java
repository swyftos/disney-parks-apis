package com.disney.wdpro.popup.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.popup.model.SecondTemplateBean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PopupViewModel extends ViewModel {
    private final MutableLiveData _cardVisible;
    private final MutableState _popupData;
    private int bindPos;

    public PopupViewModel(SecondTemplateBean secondTemplateBean) {
        Intrinsics.checkNotNullParameter(secondTemplateBean, "secondTemplateBean");
        this._popupData = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(secondTemplateBean, null, 2, null);
        this._cardVisible = new MutableLiveData(Boolean.TRUE);
        this.bindPos = -1;
    }

    public final LiveData getCardVisible() {
        return this._cardVisible;
    }

    public final State getPopupData() {
        return this._popupData;
    }

    public final void updateCardVisible(int i, int i2) {
        if (i != i2) {
            Object value = this._cardVisible.getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                this._cardVisible.setValue(Boolean.FALSE);
                this.bindPos = i;
            } else if (i2 == this.bindPos) {
                this._cardVisible.setValue(bool);
            }
        }
    }
}
