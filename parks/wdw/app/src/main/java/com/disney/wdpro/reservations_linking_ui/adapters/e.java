package com.disney.wdpro.reservations_linking_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes26.dex */
public class e implements com.disney.wdpro.commons.adapter.c<d, com.disney.wdpro.commons.adapter.g> {
    private final InterfaceC0009e listener;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.listener.p();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.listener.a0();
        }
    }

    class c implements com.disney.wdpro.commons.adapter.g {
        c() {
        }

        public int getViewType() {
            return 3;
        }
    }

    public static class d extends RecyclerView.g0 {
        private final Button addGuestAnyway;
        private final Button doNotAddGuest;

        public d(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            this.doNotAddGuest = (Button) ((RecyclerView.g0) this).itemView.findViewById(s60.e.do_not_add_guest_button);
            this.addGuestAnyway = (Button) ((RecyclerView.g0) this).itemView.findViewById(s60.e.add_guest_anyway_button);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.adapters.e$e, reason: collision with other inner class name */
    public interface InterfaceC0009e {
        void a0();

        void p();
    }

    public e(InterfaceC0009e interfaceC0009e) {
        this.listener = interfaceC0009e;
    }

    public static com.disney.wdpro.commons.adapter.g b() {
        return new c();
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, com.disney.wdpro.commons.adapter.g gVar) {
        dVar.doNotAddGuest.setText(com.disney.wdpro.commons.utils.m.a(dVar.doNotAddGuest.getContext().getString(s60.h.do_not_add_this_guest)));
        dVar.addGuestAnyway.setText(com.disney.wdpro.commons.utils.m.a(dVar.addGuestAnyway.getContext().getString(s60.h.add_guest_anyway)));
        dVar.doNotAddGuest.setOnClickListener(new a());
        dVar.addGuestAnyway.setOnClickListener(new b());
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(ViewGroup viewGroup) {
        return new d(viewGroup, s60.g.guest_duplicated_buttons);
    }
}
