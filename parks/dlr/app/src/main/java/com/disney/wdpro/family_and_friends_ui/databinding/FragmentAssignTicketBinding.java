package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentAssignTicketBinding implements a {
    public final VistaRadialLoader assignTicketLoader;
    public final FrameLayout buttonWrapper;
    public final GlueTextHyperionButton confirmFriendsAndFamilyButton;
    public final VistaRadialLoader confirmLoader;
    public final RelativeLayout confirmTransparency;
    public final RecyclerView recyclerViewAssignTicket;
    private final RelativeLayout rootView;

    private FragmentAssignTicketBinding(RelativeLayout relativeLayout, VistaRadialLoader vistaRadialLoader, FrameLayout frameLayout, GlueTextHyperionButton glueTextHyperionButton, VistaRadialLoader vistaRadialLoader2, RelativeLayout relativeLayout2, RecyclerView recyclerView) {
        this.rootView = relativeLayout;
        this.assignTicketLoader = vistaRadialLoader;
        this.buttonWrapper = frameLayout;
        this.confirmFriendsAndFamilyButton = glueTextHyperionButton;
        this.confirmLoader = vistaRadialLoader2;
        this.confirmTransparency = relativeLayout2;
        this.recyclerViewAssignTicket = recyclerView;
    }

    public static FragmentAssignTicketBinding bind(View view) {
        VistaRadialLoader vistaRadialLoaderA;
        RecyclerView recyclerViewA;
        int i = R.id.assign_ticket_loader;
        VistaRadialLoader vistaRadialLoaderA2 = b.a(view, i);
        if (vistaRadialLoaderA2 != null) {
            i = R.id.button_wrapper;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                i = R.id.confirm_friends_and_family_button;
                GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
                if (glueTextHyperionButton != null && (vistaRadialLoaderA = b.a(view, (i = R.id.confirm_loader))) != null) {
                    i = R.id.confirm_transparency;
                    RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                    if (relativeLayout != null && (recyclerViewA = b.a(view, (i = R.id.recycler_view_assign_ticket))) != null) {
                        return new FragmentAssignTicketBinding((RelativeLayout) view, vistaRadialLoaderA2, frameLayout, glueTextHyperionButton, vistaRadialLoaderA, relativeLayout, recyclerViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentAssignTicketBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAssignTicketBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_assign_ticket, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
