package com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;

/* JADX INFO: loaded from: classes32.dex */
public class g implements com.disney.wdpro.commons.adapter.c<b, c> {
    private final boolean displayHorizontalLineAbove;
    private final a listener;
    private final boolean selectAllCheckedInit;

    public interface a {
        boolean a();

        void d(boolean z);
    }

    public class b extends com.disney.wdpro.android.mdx.views.anim.a {
        private final CompoundButton.OnCheckedChangeListener checkedChangelistener;
        private final DisneyCheckBox selectAllCheckBox;

        class a implements CompoundButton.OnCheckedChangeListener {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b(boolean z) {
                if (g.this.listener.a()) {
                    g.this.listener.d(z);
                } else {
                    b.this.c(!z);
                }
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
                new Handler().post(new Runnable() { // from class: com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.b(z);
                    }
                });
            }
        }

        public b(ViewGroup viewGroup, boolean z, boolean z2) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(vk.i.sb_select_all, viewGroup, false));
            this.checkedChangelistener = new a();
            DisneyCheckBox disneyCheckBoxFindViewById = ((RecyclerView.g0) this).itemView.findViewById(vk.g.fp_select_all_check_box);
            this.selectAllCheckBox = disneyCheckBoxFindViewById;
            disneyCheckBoxFindViewById.setText(m.b(viewGroup.getContext().getString(vk.k.choose_party_select_all), com.disney.wdpro.commons.repository.b.Companion.e()));
            ((RecyclerView.g0) this).itemView.findViewById(vk.g.horizontal_separator).setVisibility(z2 ? 0 : 8);
            c(z);
        }

        public void c(boolean z) {
            this.selectAllCheckBox.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            this.selectAllCheckBox.setChecked(z);
            this.selectAllCheckBox.setOnCheckedChangeListener(this.checkedChangelistener);
        }
    }

    public static class c implements com.disney.wdpro.commons.adapter.g {
        private boolean selectAllChecked;

        public boolean a() {
            return this.selectAllChecked;
        }

        public boolean b(boolean z) {
            boolean z2 = this.selectAllChecked != z;
            this.selectAllChecked = z;
            return z2;
        }

        public int getViewType() {
            return 10044;
        }
    }

    public g(boolean z, a aVar, boolean z2) {
        this.selectAllCheckedInit = z;
        this.listener = aVar;
        this.displayHorizontalLineAbove = z2;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, c cVar) {
        bVar.c(cVar.a());
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup, this.selectAllCheckedInit, this.displayHorizontalLineAbove);
    }
}
