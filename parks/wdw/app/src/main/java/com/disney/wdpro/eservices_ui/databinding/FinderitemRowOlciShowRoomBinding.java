package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class FinderitemRowOlciShowRoomBinding implements a {
    public final Button finderDetailModifyShowRoomNumberButton;
    public final FrameLayout finderDetailOlciShowRoom;
    public final VistaRadialLoader loaderRooms;
    private final FrameLayout rootView;

    private FinderitemRowOlciShowRoomBinding(FrameLayout frameLayout, Button button, FrameLayout frameLayout2, VistaRadialLoader vistaRadialLoader) {
        this.rootView = frameLayout;
        this.finderDetailModifyShowRoomNumberButton = button;
        this.finderDetailOlciShowRoom = frameLayout2;
        this.loaderRooms = vistaRadialLoader;
    }

    public static FinderitemRowOlciShowRoomBinding bind(View view) {
        int i = R.id.finder_detail_modify_show_room_number_button;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            int i2 = R.id.loader_rooms;
            VistaRadialLoader vistaRadialLoaderA = b.a(view, i2);
            if (vistaRadialLoaderA != null) {
                return new FinderitemRowOlciShowRoomBinding(frameLayout, button, frameLayout, vistaRadialLoaderA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderitemRowOlciShowRoomBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowOlciShowRoomBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_olci_show_room, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
