package com.disney.wdpro.guestphotolib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.guestphotolib.R;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestPhotoViewPhotoBinding implements ViewBinding {
    public final Button fpBtnViewPhotoSave;
    private final RelativeLayout rootView;
    public final RecyclerView scrollableMain;
    public final Loader ticketsAndPassesManualLinkLoader;
    public final RelativeLayout viewPhotoLayout;

    private GuestPhotoViewPhotoBinding(RelativeLayout relativeLayout, Button button, RecyclerView recyclerView, Loader loader, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.fpBtnViewPhotoSave = button;
        this.scrollableMain = recyclerView;
        this.ticketsAndPassesManualLinkLoader = loader;
        this.viewPhotoLayout = relativeLayout2;
    }

    public static GuestPhotoViewPhotoBinding bind(View view) {
        int i = R.id.fp_btn_view_photo_save;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.scrollable_main;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.tickets_and_passes_manual_link_loader;
                Loader loader = (Loader) ViewBindings.findChildViewById(view, i);
                if (loader != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) view;
                    return new GuestPhotoViewPhotoBinding(relativeLayout, button, recyclerView, loader, relativeLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GuestPhotoViewPhotoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GuestPhotoViewPhotoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.guest_photo_view_photo, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
