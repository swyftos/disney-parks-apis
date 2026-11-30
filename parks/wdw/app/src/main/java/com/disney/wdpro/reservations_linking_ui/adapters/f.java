package com.disney.wdpro.reservations_linking_ui.adapters;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.reservations_linking_ui.model.PartyMemberModel;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes26.dex */
public class f implements com.disney.wdpro.commons.adapter.c<c, PartyMemberModel> {
    private final Context context;
    private final b listener;

    class a extends View.AccessibilityDelegate {
        final /* synthetic */ PartyMemberModel val$member;

        a(PartyMemberModel partyMemberModel) {
            this.val$member = partyMemberModel;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 128) {
                String strD = this.val$member.d(f.this.context);
                boolean zE = f.this.listener.E(this.val$member);
                b bVar = f.this.listener;
                PartyMemberModel partyMemberModel = this.val$member;
                int iR = zE ? bVar.r(partyMemberModel) : bVar.H(partyMemberModel);
                b bVar2 = f.this.listener;
                int iJ = zE ? bVar2.j() : bVar2.f();
                com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(f.this.context);
                dVar.i(zE ? s60.h.accessibility_checkbox_checked : s60.h.accessibility_checkbox_not_checked);
                dVar.m(strD);
                dVar.i(s60.h.accessibility_checkbox);
                dVar.j(iR + 1, iJ);
                view.setContentDescription(dVar.toString());
            }
        }
    }

    public interface b<T extends PartyMemberModel> {
        boolean E(T t);

        int H(T t);

        int f();

        int j();

        void l(T t);

        int r(T t);
    }

    public static class c extends com.disney.wdpro.reservations_linking_ui.view.anim.a {
        private final ImageView avatar;
        private final ImageView avatarGuestPass;
        private final CheckBox checkBox;
        private View.OnClickListener clickListener;
        private PartyMemberModel member;
        private final TextView nameView;

        class a implements View.OnClickListener {
            final /* synthetic */ b val$listener;

            a(b bVar) {
                this.val$listener = bVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((RecyclerView.g0) c.this).itemView.setOnClickListener(null);
                this.val$listener.l(c.this.member);
                c.this.setAnimate(true);
            }
        }

        public c(ViewGroup viewGroup, b bVar) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(s60.g.choose_party_member, viewGroup, false));
            CheckBox checkBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(s60.e.choose_party_member_check_box);
            this.checkBox = checkBox;
            this.nameView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.choose_party_member_name);
            this.avatar = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.choose_party_member_avatar);
            this.avatarGuestPass = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(s60.e.choose_party_member_guest_pass_avatar);
            checkBox.setButtonDrawable(s60.d.reservations_checkbox);
            this.clickListener = new a(bVar);
        }
    }

    public f(Context context, b bVar) {
        this.context = context;
        this.listener = bVar;
    }

    private void e(View view, PartyMemberModel partyMemberModel) {
        view.setAccessibilityDelegate(new a(partyMemberModel));
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, PartyMemberModel partyMemberModel) {
        String strD = partyMemberModel.d(this.context);
        boolean zE = this.listener.E(partyMemberModel);
        cVar.member = partyMemberModel;
        cVar.nameView.setText(strD);
        cVar.checkBox.setChecked(zE);
        cVar.checkBox.setContentDescription(strD);
        if (partyMemberModel.k()) {
            cVar.avatarGuestPass.setVisibility(0);
            cVar.avatar.setVisibility(8);
        } else {
            cVar.avatar.setVisibility(0);
            cVar.avatarGuestPass.setVisibility(8);
            if (TextUtils.isEmpty(partyMemberModel.b())) {
                Picasso.get().load(s60.d.default_avatar_square).into(cVar.avatar);
            } else {
                Picasso.get().load(partyMemberModel.b()).placeholder(s60.d.default_avatar_square).into(cVar.avatar);
            }
        }
        ((RecyclerView.g0) cVar).itemView.setOnClickListener(cVar.clickListener);
        cVar.checkBox.setOnClickListener(cVar.clickListener);
        cVar.checkBox.setEnabled(!partyMemberModel.j());
        ((RecyclerView.g0) cVar).itemView.setEnabled(!partyMemberModel.j());
        e(((RecyclerView.g0) cVar).itemView, partyMemberModel);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup viewGroup) {
        return new c(viewGroup, this.listener);
    }
}
