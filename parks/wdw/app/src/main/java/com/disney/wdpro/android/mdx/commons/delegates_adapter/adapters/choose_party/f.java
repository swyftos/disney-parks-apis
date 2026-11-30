package com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.PartyMemberModel;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes32.dex */
public class f implements com.disney.wdpro.commons.adapter.c<c, PartyMemberModel> {
    private final RecyclerView.n animator;
    private final Context context;
    private final b listener;

    class a extends View.AccessibilityDelegate {
        final /* synthetic */ PartyMemberModel val$member;

        a(PartyMemberModel partyMemberModel) {
            this.val$member = partyMemberModel;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            f.this.g(view, this.val$member);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            f.this.g(view, this.val$member);
        }
    }

    public interface b<T extends PartyMemberModel> {
        int C(T t);

        void U(T t);

        int Y(T t);

        boolean Z(T t);

        int f();

        int j();
    }

    public class c extends com.disney.wdpro.android.mdx.views.anim.a {
        private final ImageView avatar;
        private final ImageView avatarGuestPass;
        private final CheckBox checkBox;
        private final TextView nameView;

        public c(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(vk.i.choose_party_member, viewGroup, false));
            CheckBox checkBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(vk.g.choose_party_member_check_box);
            this.checkBox = checkBox;
            this.nameView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(vk.g.choose_party_member_name);
            this.avatar = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(vk.g.choose_party_member_avatar);
            this.avatarGuestPass = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(vk.g.choose_party_member_guest_pass_avatar);
            checkBox.setButtonDrawable(vk.e.green_checkbox);
        }
    }

    public f(Context context, b bVar, RecyclerView.n nVar) {
        this.context = context;
        this.listener = bVar;
        this.animator = nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(c cVar, boolean z, PartyMemberModel partyMemberModel, View view) {
        if (this.animator.isRunning()) {
            cVar.checkBox.setChecked(z);
            return;
        }
        ((RecyclerView.g0) cVar).itemView.setOnClickListener(null);
        this.listener.U(partyMemberModel);
        cVar.setAnimate(false);
    }

    private void f(View view, PartyMemberModel partyMemberModel) {
        view.setAccessibilityDelegate(new a(partyMemberModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(View view, PartyMemberModel partyMemberModel) {
        String strF = partyMemberModel.f(this.context);
        boolean Z = this.listener.Z(partyMemberModel);
        b bVar = this.listener;
        int iC = Z ? bVar.C(partyMemberModel) : bVar.Y(partyMemberModel);
        b bVar2 = this.listener;
        int iJ = Z ? bVar2.j() : bVar2.f();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        dVar.m(this.context.getResources().getString(Z ? vk.k.accessibility_checkbox_checked : vk.k.accessibility_checkbox_unchecked));
        dVar.m(strF);
        dVar.k(vk.k.accessibility_checkbox);
        dVar.j(iC + 1, iJ);
        view.setContentDescription(dVar.toString());
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final c cVar, final PartyMemberModel partyMemberModel) {
        String strF = partyMemberModel.f(this.context);
        final boolean Z = this.listener.Z(partyMemberModel);
        cVar.nameView.setText(strF);
        cVar.checkBox.setChecked(Z);
        if (partyMemberModel.m()) {
            cVar.avatarGuestPass.setVisibility(0);
            cVar.avatar.setVisibility(8);
        } else {
            cVar.avatar.setVisibility(0);
            cVar.avatarGuestPass.setVisibility(8);
            if (TextUtils.isEmpty(partyMemberModel.d())) {
                Picasso.get().load(vk.e.mdx_default_avatar).into(cVar.avatar);
            } else {
                Picasso.get().load(partyMemberModel.d()).placeholder(vk.e.mdx_default_avatar).into(cVar.avatar);
            }
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.c(cVar, Z, partyMemberModel, view);
            }
        };
        cVar.checkBox.setOnClickListener(onClickListener);
        cVar.checkBox.setEnabled(!partyMemberModel.l());
        ((RecyclerView.g0) cVar).itemView.setOnClickListener(onClickListener);
        ((RecyclerView.g0) cVar).itemView.setEnabled(!partyMemberModel.l());
        f(((RecyclerView.g0) cVar).itemView, partyMemberModel);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(ViewGroup viewGroup) {
        return new c(viewGroup);
    }
}
