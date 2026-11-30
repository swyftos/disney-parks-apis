package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MapMarkerLayoutBinding implements ViewBinding {
    public final MapItemPinBinding defaultMarkerView;
    public final MapItemPinDesBinding desMarkerView;
    public final MapEntranceExitPinBinding entryExitView;
    private final LinearLayout rootView;
    public final MapWaittimePinBinding waitTimeMarkerView;

    private MapMarkerLayoutBinding(LinearLayout linearLayout, MapItemPinBinding mapItemPinBinding, MapItemPinDesBinding mapItemPinDesBinding, MapEntranceExitPinBinding mapEntranceExitPinBinding, MapWaittimePinBinding mapWaittimePinBinding) {
        this.rootView = linearLayout;
        this.defaultMarkerView = mapItemPinBinding;
        this.desMarkerView = mapItemPinDesBinding;
        this.entryExitView = mapEntranceExitPinBinding;
        this.waitTimeMarkerView = mapWaittimePinBinding;
    }

    public static MapMarkerLayoutBinding bind(View view) {
        int i = R.id.defaultMarkerView;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            MapItemPinBinding mapItemPinBindingBind = MapItemPinBinding.bind(viewFindChildViewById);
            i = R.id.desMarkerView;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (viewFindChildViewById2 != null) {
                MapItemPinDesBinding mapItemPinDesBindingBind = MapItemPinDesBinding.bind(viewFindChildViewById2);
                i = R.id.entryExitView;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (viewFindChildViewById3 != null) {
                    MapEntranceExitPinBinding mapEntranceExitPinBindingBind = MapEntranceExitPinBinding.bind(viewFindChildViewById3);
                    i = R.id.waitTimeMarkerView;
                    View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i);
                    if (viewFindChildViewById4 != null) {
                        return new MapMarkerLayoutBinding((LinearLayout) view, mapItemPinBindingBind, mapItemPinDesBindingBind, mapEntranceExitPinBindingBind, MapWaittimePinBinding.bind(viewFindChildViewById4));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MapMarkerLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MapMarkerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.map_marker_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
