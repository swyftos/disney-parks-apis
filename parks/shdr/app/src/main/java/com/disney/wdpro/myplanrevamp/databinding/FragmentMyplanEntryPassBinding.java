package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentMyplanEntryPassBinding implements ViewBinding {
    public final MaterialTextView hasTicketBindTicketBtn;
    public final LinearLayout hasTicketLayout;
    public final MaterialTextView hasTicketMyPartyBtn;
    public final AppCompatImageView imgClose;
    public final Button noTicketBindTicketBtn;
    public final ImageView noTicketDefaultIv;
    public final LinearLayout noTicketLayout;
    public final MaterialTextView noTicketMyPartyBtn;
    public final MaterialTextView noTicketTipTv;
    public final View outsideView;
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final MaterialTextView titleTv;

    private FragmentMyplanEntryPassBinding(LinearLayout linearLayout, MaterialTextView materialTextView, LinearLayout linearLayout2, MaterialTextView materialTextView2, AppCompatImageView appCompatImageView, Button button, ImageView imageView, LinearLayout linearLayout3, MaterialTextView materialTextView3, MaterialTextView materialTextView4, View view, RecyclerView recyclerView, MaterialTextView materialTextView5) {
        this.rootView = linearLayout;
        this.hasTicketBindTicketBtn = materialTextView;
        this.hasTicketLayout = linearLayout2;
        this.hasTicketMyPartyBtn = materialTextView2;
        this.imgClose = appCompatImageView;
        this.noTicketBindTicketBtn = button;
        this.noTicketDefaultIv = imageView;
        this.noTicketLayout = linearLayout3;
        this.noTicketMyPartyBtn = materialTextView3;
        this.noTicketTipTv = materialTextView4;
        this.outsideView = view;
        this.recyclerView = recyclerView;
        this.titleTv = materialTextView5;
    }

    public static FragmentMyplanEntryPassBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.has_ticket_bind_ticket_btn;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.has_ticket_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.has_ticket_my_party_btn;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    i = R.id.img_close;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView != null) {
                        i = R.id.no_ticket_bind_ticket_btn;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null) {
                            i = R.id.no_ticket_default_iv;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.no_ticket_layout;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout2 != null) {
                                    i = R.id.no_ticket_my_party_btn;
                                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView3 != null) {
                                        i = R.id.no_ticket_tip_tv;
                                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                        if (materialTextView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.outside_view))) != null) {
                                            i = R.id.recyclerView;
                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                            if (recyclerView != null) {
                                                i = R.id.title_tv;
                                                MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                if (materialTextView5 != null) {
                                                    return new FragmentMyplanEntryPassBinding((LinearLayout) view, materialTextView, linearLayout, materialTextView2, appCompatImageView, button, imageView, linearLayout2, materialTextView3, materialTextView4, viewFindChildViewById, recyclerView, materialTextView5);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentMyplanEntryPassBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMyplanEntryPassBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_myplan_entry_pass, viewGroup, false);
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
