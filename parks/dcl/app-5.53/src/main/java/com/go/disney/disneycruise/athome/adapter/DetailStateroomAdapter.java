package com.go.disney.disneycruise.athome.adapter;

import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.athome.adapter.delegate.DetailGuestDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DynamicSpaceDelegate;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DetailStateroomAdapter extends MultiViewTypeAdapter {
    public DetailStateroomAdapter(List<ResProfile> profileArray) {
        putDelegate(4, new DetailGuestDelegate(profileArray));
        putDelegate(5, new DynamicSpaceDelegate());
        putDelegate(6, new DynamicSpaceDelegate());
    }

    public void setItems(int size) {
        for (int i = 0; i < size; i++) {
            if (i == 0) {
                addItem(6, new DynamicSpaceDelegate.Dimension(Constants.WIDTH, R$dimen.width16, 0));
                addItem(4, Integer.valueOf(i));
                addItem(5, new DynamicSpaceDelegate.Dimension(Constants.WIDTH, R$dimen.width12, 0));
            } else if (i == size - 1) {
                addItem(4, Integer.valueOf(i));
                addItem(6, new DynamicSpaceDelegate.Dimension(Constants.WIDTH, R$dimen.width16, 0));
            } else {
                addItem(4, Integer.valueOf(i));
                addItem(5, new DynamicSpaceDelegate.Dimension(Constants.WIDTH, R$dimen.width12, 0));
            }
        }
    }
}
