package com.disney.wdpro.reservations_linking_ui.resort.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.reservations_linking_ui.util.f;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.common.base.y;
import com.squareup.picasso.Picasso;
import java.util.List;
import s60.g;
import s60.h;

/* JADX INFO: loaded from: classes26.dex */
public class a extends RecyclerView.h<RecyclerView.g0> {
    private static final int TYPE_ADD_GUEST = 1;
    private static final int TYPE_FRIEND_ITEM = 0;
    private Context context;
    private List<Friend> friendsAndFamilyList;
    private com.disney.wdpro.reservations_linking_ui.model.e guestToMatch;
    private RadioButton lastCheckedRadioButton = null;
    private d listener;
    private boolean[] selectedFriend;

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.resort.adapters.a$a, reason: collision with other inner class name */
    class C0015a implements CompoundButton.OnCheckedChangeListener {
        final /* synthetic */ e val$friendViewHolder;
        final /* synthetic */ int val$position;

        C0015a(e eVar, int i) {
            this.val$friendViewHolder = eVar;
            this.val$position = i;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            a.this.f0(this.val$friendViewHolder, this.val$position, z);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ e val$friendViewHolder;

        b(e eVar) {
            this.val$friendViewHolder = eVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$friendViewHolder.radioButton.setChecked(true);
        }
    }

    class c extends RecyclerView.g0 {

        /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.resort.adapters.a$c$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0016a implements View.OnClickListener {
            final /* synthetic */ a val$this$0;

            ViewOnClickListenerC0016a(a aVar) {
                this.val$this$0 = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.listener.c0();
            }
        }

        public c(View view) {
            super(view);
            com.disney.wdpro.support.util.b.h(view, m.a(view.getContext().getString(h.add_guest)));
            view.setOnClickListener(new ViewOnClickListenerC0016a(a.this));
        }
    }

    public interface d {
        void D();

        void I();

        void c0();

        void i(Friend friend);
    }

    class e extends RecyclerView.g0 {
        private CircleImageView circleImageViewAvatar;
        private View container;
        private RadioButton radioButton;
        private TextView textViewMemberAge;
        private TextView textViewMemberName;

        public e(View view) {
            super(view);
            this.container = view.findViewById(s60.e.match_party_member_item);
            this.radioButton = (RadioButton) view.findViewById(s60.e.friends_and_family_radiobutton);
            this.circleImageViewAvatar = view.findViewById(s60.e.match_party_guest_item_avatar);
            this.textViewMemberName = (TextView) view.findViewById(s60.e.match_party_member_name);
            this.textViewMemberAge = (TextView) view.findViewById(s60.e.match_party_member_age);
        }
    }

    public a(Context context, d dVar, List<Friend> list, com.disney.wdpro.reservations_linking_ui.model.e eVar) {
        this.context = context;
        this.listener = dVar;
        this.friendsAndFamilyList = list;
        this.guestToMatch = eVar;
        this.selectedFriend = new boolean[list.size()];
    }

    private void d0(View view, int i, int i2, boolean z) {
        String strR = com.disney.wdpro.support.util.b.r(this.context, view);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        if (z) {
            dVar.i(h.accessibility_radio_checked);
        } else {
            dVar.i(h.accessibility_radio_unchecked);
        }
        dVar.m(strR).i(h.cb_accessibility_radiobutton).f(String.valueOf(i)).g(h.cb_accessibility_of_suffix).f(String.valueOf(i2));
        view.setContentDescription(dVar.toString());
    }

    private void e0(View view) {
        String strR = com.disney.wdpro.support.util.b.r(this.context, view);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        dVar.f(strR).g(h.accessibility_radio_checked);
        view.announceForAccessibility(dVar.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(e eVar, int i, boolean z) {
        if (!f.a(this.guestToMatch, this.friendsAndFamilyList.get(i))) {
            if (z) {
                eVar.radioButton.setChecked(false);
                this.listener.I();
                return;
            }
            return;
        }
        this.selectedFriend[i] = z;
        if (z) {
            e0(eVar.container);
            this.listener.i(this.friendsAndFamilyList.get(i));
            RadioButton radioButton = this.lastCheckedRadioButton;
            if (radioButton != null && !radioButton.equals(eVar.radioButton)) {
                this.lastCheckedRadioButton.setChecked(false);
            }
            this.lastCheckedRadioButton = eVar.radioButton;
            this.listener.D();
        }
        d0(eVar.container, i + 1, this.friendsAndFamilyList.size(), z);
    }

    public int getItemCount() {
        return this.friendsAndFamilyList.size() + 1;
    }

    public int getItemViewType(int i) {
        return i == this.friendsAndFamilyList.size() ? 1 : 0;
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        if (getItemViewType(i) == 0) {
            Friend friend = this.friendsAndFamilyList.get(i);
            e eVar = (e) g0Var;
            if (friend.getAvatar() == null || y.b(friend.getAvatar().getImageAvatar())) {
                Picasso.get().load(s60.d.default_avatar_square).into(eVar.circleImageViewAvatar);
            } else {
                Picasso.get().load(friend.getAvatar().getImageAvatar()).placeholder(s60.d.default_avatar_square).into(eVar.circleImageViewAvatar);
            }
            eVar.textViewMemberName.setText(friend.getName());
            eVar.textViewMemberAge.setText(String.format(FriendUtils.getAgeText(this.context, friend.getAge()), new Object[0]));
            eVar.radioButton.setChecked(this.selectedFriend[i]);
            d0(eVar.container, i + 1, this.friendsAndFamilyList.size(), false);
            eVar.radioButton.setOnCheckedChangeListener(new C0015a(eVar, i));
            g0Var.itemView.setOnClickListener(new b(eVar));
        }
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        return i == 0 ? new e(layoutInflaterFrom.inflate(g.reservations_find_a_match_friend_and_family, viewGroup, false)) : new c(layoutInflaterFrom.inflate(g.reservations_linking_add_guest_item, viewGroup, false));
    }
}
