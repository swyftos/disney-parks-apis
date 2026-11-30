package com.disney.wdpro.reservations_linking_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes26.dex */
public class g implements com.disney.wdpro.commons.adapter.c<b, c> {
    private final a listener;
    private final boolean selectAllCheckedInit;

    public interface a {
        boolean a();

        void d(boolean z);
    }

    public static class b extends com.disney.wdpro.reservations_linking_ui.view.anim.a {
        private c item;
        private final CheckBox selectAllCheckBox;

        class a implements View.OnClickListener {
            final /* synthetic */ a val$listener;

            a(a aVar) {
                this.val$listener = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (this.val$listener.a()) {
                    this.val$listener.d(!b.this.item.a());
                } else if (view instanceof CheckBox) {
                    b.this.selectAllCheckBox.setChecked(!b.this.selectAllCheckBox.isChecked());
                }
            }
        }

        public b(ViewGroup viewGroup, boolean z, a aVar) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(s60.g.sb_select_all, viewGroup, false));
            CheckBox checkBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(s60.e.fp_select_all_check_box);
            this.selectAllCheckBox = checkBox;
            f(z);
            checkBox.setButtonDrawable(s60.d.reservations_checkbox);
            checkBox.setText(com.disney.wdpro.commons.utils.m.a(((RecyclerView.g0) this).itemView.getContext().getString(s60.h.choose_party_select_all)));
            a aVar2 = new a(aVar);
            ((RecyclerView.g0) this).itemView.setOnClickListener(aVar2);
            checkBox.setOnClickListener(aVar2);
        }

        public void f(boolean z) {
            this.selectAllCheckBox.setChecked(z);
        }
    }

    public static class c implements com.disney.wdpro.commons.adapter.g {
        private boolean selectAllChecked;

        public boolean a() {
            return this.selectAllChecked;
        }

        public void b(boolean z) {
            this.selectAllChecked = z;
        }

        public int getViewType() {
            return 3;
        }
    }

    public g(boolean z, a aVar) {
        this.selectAllCheckedInit = z;
        this.listener = aVar;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, c cVar) {
        bVar.item = cVar;
        bVar.f(cVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup, this.selectAllCheckedInit, this.listener);
    }
}
