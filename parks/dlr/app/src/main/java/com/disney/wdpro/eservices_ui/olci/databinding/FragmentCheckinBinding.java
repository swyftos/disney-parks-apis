package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentCheckinBinding implements a {
    public final Button btnCta;
    public final ViewStub olciCheckedInError;
    public final CommonErrorEntryBinding olciEntryError;
    public final RecyclerView recyclerCheckIn;
    private final ConstraintLayout rootView;

    private FragmentCheckinBinding(ConstraintLayout constraintLayout, Button button, ViewStub viewStub, CommonErrorEntryBinding commonErrorEntryBinding, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.btnCta = button;
        this.olciCheckedInError = viewStub;
        this.olciEntryError = commonErrorEntryBinding;
        this.recyclerCheckIn = recyclerView;
    }

    public static FragmentCheckinBinding bind(View view) {
        View viewA;
        int i = R.id.btn_cta;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.olci_checked_in_error;
            ViewStub viewStub = (ViewStub) b.a(view, i);
            if (viewStub != null && (viewA = b.a(view, (i = R.id.olci_entry_error))) != null) {
                CommonErrorEntryBinding commonErrorEntryBindingBind = CommonErrorEntryBinding.bind(viewA);
                i = R.id.recycler_check_in;
                RecyclerView recyclerViewA = b.a(view, i);
                if (recyclerViewA != null) {
                    return new FragmentCheckinBinding((ConstraintLayout) view, button, viewStub, commonErrorEntryBindingBind, recyclerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentCheckinBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentCheckinBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_checkin, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
