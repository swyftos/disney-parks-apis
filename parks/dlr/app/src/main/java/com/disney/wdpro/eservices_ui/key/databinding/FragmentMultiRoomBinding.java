package com.disney.wdpro.eservices_ui.key.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentMultiRoomBinding implements a {
    public final TextView multiRoomDisclaimer;
    public final RecyclerView multiRoomRecycler;
    private final LinearLayout rootView;

    private FragmentMultiRoomBinding(LinearLayout linearLayout, TextView textView, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.multiRoomDisclaimer = textView;
        this.multiRoomRecycler = recyclerView;
    }

    public static FragmentMultiRoomBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.multi_room_disclaimer;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (recyclerViewA = b.a(view, (i = R.id.multi_room_recycler))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentMultiRoomBinding((LinearLayout) view, textView, recyclerViewA);
    }

    public static FragmentMultiRoomBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMultiRoomBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_multi_room, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
