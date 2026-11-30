package com.go.disney.disneycruise.onboard.pin.ui.adapter;

import androidx.fragment.app.Fragment;
import com.go.disney.disneycruise.onboard.pin.ui.adapter.delegate.PinCreationFormDelegate;
import com.go.disney.disneycruise.onboard.pin.ui.adapter.delegate.PinDescriptionTextDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;

/* JADX INFO: loaded from: classes5.dex */
public class PinCreationAdapter extends MultiViewTypeAdapter {

    private enum ViewType {
        PIN_CREATION_FORM,
        PIN_DESCRIPTION
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PinCreationAdapter(Fragment fragment) {
        putDelegate(ViewType.PIN_CREATION_FORM.ordinal(), new PinCreationFormDelegate((PinCreationFormDelegate.OnPinFieldInteractionListener) fragment));
        putDelegate(ViewType.PIN_DESCRIPTION.ordinal(), new PinDescriptionTextDelegate());
    }

    public void showElements() {
        addItem(ViewType.PIN_DESCRIPTION.ordinal(), null);
        addItem(ViewType.PIN_CREATION_FORM.ordinal(), null);
    }
}
