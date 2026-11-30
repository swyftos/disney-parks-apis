package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentAddGuestBinding implements a {
    public final GlueTextHyperionButton addGuestBtn;
    public final RelativeLayout buttonContainer;
    public final RecyclerView recyclerViewAddAGuest;
    private final RelativeLayout rootView;
    public final GlueTextHyperionButton useCameraBtn;

    private FragmentAddGuestBinding(RelativeLayout relativeLayout, GlueTextHyperionButton glueTextHyperionButton, RelativeLayout relativeLayout2, RecyclerView recyclerView, GlueTextHyperionButton glueTextHyperionButton2) {
        this.rootView = relativeLayout;
        this.addGuestBtn = glueTextHyperionButton;
        this.buttonContainer = relativeLayout2;
        this.recyclerViewAddAGuest = recyclerView;
        this.useCameraBtn = glueTextHyperionButton2;
    }

    public static FragmentAddGuestBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.add_guest_btn;
        GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
        if (glueTextHyperionButton != null) {
            i = R.id.button_container;
            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
            if (relativeLayout != null && (recyclerViewA = b.a(view, (i = R.id.recycler_view_add_a_guest))) != null) {
                i = R.id.use_camera_btn;
                GlueTextHyperionButton glueTextHyperionButton2 = (GlueTextHyperionButton) b.a(view, i);
                if (glueTextHyperionButton2 != null) {
                    return new FragmentAddGuestBinding((RelativeLayout) view, glueTextHyperionButton, relativeLayout, recyclerViewA, glueTextHyperionButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentAddGuestBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAddGuestBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_add_guest, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
