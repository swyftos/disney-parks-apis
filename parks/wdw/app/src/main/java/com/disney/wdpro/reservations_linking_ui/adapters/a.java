package com.disney.wdpro.reservations_linking_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes26.dex */
public class a implements com.disney.wdpro.commons.adapter.c<b, com.disney.wdpro.commons.adapter.g> {
    private final InterfaceC0005a listener;

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.adapters.a$a, reason: collision with other inner class name */
    public interface InterfaceC0005a {
        void b();
    }

    public static class b extends com.disney.wdpro.reservations_linking_ui.view.anim.a {

        /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.adapters.a$b$a, reason: collision with other inner class name */
        class C0006a extends com.disney.wdpro.support.views.n {
            final /* synthetic */ InterfaceC0005a val$listener;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0006a(long j, InterfaceC0005a interfaceC0005a) {
                super(j);
                this.val$listener = interfaceC0005a;
            }

            public void onDebouncedClick(View view) {
                this.val$listener.b();
            }
        }

        public b(ViewGroup viewGroup, InterfaceC0005a interfaceC0005a) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(s60.g.reservations_linking_add_guest_link, viewGroup, false));
            ((TextView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.choose_party_add_guest)).setContentDescription(com.disney.wdpro.commons.utils.m.a(viewGroup.getContext().getString(s60.h.accessibility_choose_add_a_guest_button)));
            ((RecyclerView.g0) this).itemView.findViewById(s60.e.reservations_party_add_guest_button).setOnClickListener(new C0006a(1000L, interfaceC0005a));
        }
    }

    public a(InterfaceC0005a interfaceC0005a) {
        this.listener = interfaceC0005a;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, com.disney.wdpro.commons.adapter.g gVar) {
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup, this.listener);
    }
}
