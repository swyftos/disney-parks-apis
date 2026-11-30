package com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.views.n;
import vk.i;

/* JADX INFO: loaded from: classes32.dex */
public class c implements com.disney.wdpro.commons.adapter.c<a, g> {
    private final b listener;

    public class a extends com.disney.wdpro.android.mdx.views.anim.a {

        /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest.c$a$a, reason: collision with other inner class name */
        class C0032a extends n {
            final /* synthetic */ c val$this$0;

            C0032a(c cVar) {
                this.val$this$0 = cVar;
            }

            public void onDebouncedClick(View view) {
                c.this.listener.b();
            }
        }

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i.reservations_linking_add_guest_link, viewGroup, false));
            ((RecyclerView.g0) this).itemView.findViewById(vk.g.reservations_party_add_guest_button).setOnClickListener(new C0032a(c.this));
        }
    }

    public interface b {
        void b();
    }

    public c(b bVar) {
        this.listener = bVar;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, g gVar) {
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
