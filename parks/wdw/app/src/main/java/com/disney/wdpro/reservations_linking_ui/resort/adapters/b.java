package com.disney.wdpro.reservations_linking_ui.resort.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.reservations_linking_ui.model.e;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import s60.g;
import s60.h;

/* JADX INFO: loaded from: classes26.dex */
public class b extends RecyclerView.h<RecyclerView.g0> {
    private static final int TYPE_HEADER_MATCHED_GUESTS = 1;
    private static final int TYPE_HEADER_UNMATCHED_GUESTS = 0;
    private static final int TYPE_MATCHED_GUEST = 3;
    private static final int TYPE_UNMATCHED_GUEST = 2;
    private List<Friend> allGuests;
    private Context context;
    private a listener;
    private List<Friend> matchedGuests;
    private Map<e, Friend> matchedResults;
    private List<e> unmatchedGuests;

    public interface a {
        void T(e eVar);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.resort.adapters.b$b, reason: collision with other inner class name */
    class C0017b extends RecyclerView.g0 {
        private CircleImageView circleImageViewAvatar;
        private View container;
        private View textContainer;
        private TextView textViewMemberAge;
        private TextView textViewMemberAgeGroup;
        private TextView textViewMemberMatchedName;
        private TextView textViewMemberMatchedNameLabel;
        private TextView textViewMemberName;
        private TextView textViewMemberNameLabel;

        /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.resort.adapters.b$b$a */
        class a implements View.OnClickListener {
            final /* synthetic */ b val$this$0;
            final /* synthetic */ int val$viewType;

            a(b bVar, int i) {
                this.val$this$0 = bVar;
                this.val$viewType = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                e eVarI0;
                if (this.val$viewType == 2) {
                    eVarI0 = (e) b.this.allGuests.get(C0017b.this.getAdapterPosition() - 1);
                } else {
                    eVarI0 = b.this.i0((Friend) b.this.allGuests.get(b.this.unmatchedGuests.size() > 0 ? C0017b.this.getAdapterPosition() - 2 : C0017b.this.getAdapterPosition() - 1));
                }
                b.this.listener.T(eVarI0);
            }
        }

        public C0017b(View view, int i) {
            super(view);
            this.container = view.findViewById(s60.e.resort_reservation_match_party_guest_item_container);
            this.textContainer = view.findViewById(s60.e.match_party_guest);
            this.circleImageViewAvatar = view.findViewById(s60.e.match_party_guest_item_avatar);
            this.textViewMemberNameLabel = (TextView) view.findViewById(s60.e.match_party_member_name_label);
            this.textViewMemberName = (TextView) view.findViewById(s60.e.match_party_member_name);
            this.textViewMemberAgeGroup = (TextView) view.findViewById(s60.e.match_party_member_age_group);
            this.textViewMemberMatchedNameLabel = (TextView) view.findViewById(s60.e.match_party_member_matched_name_label);
            this.textViewMemberMatchedName = (TextView) view.findViewById(s60.e.match_party_member_matched_name);
            this.textViewMemberAge = (TextView) view.findViewById(s60.e.match_party_member_age);
            view.setOnClickListener(new a(b.this, i));
            this.textViewMemberNameLabel.setText(m.a(b.this.context.getString(h.resort_reservation_name_on_reservation)));
            this.textViewMemberMatchedNameLabel.setText(m.a(b.this.context.getString(h.resort_reservation_matched_name)));
        }
    }

    class c extends RecyclerView.g0 {
        private TextView textViewSectionHeader;

        public c(View view) {
            super(view);
            this.textViewSectionHeader = (TextView) view.findViewById(s60.e.resort_reservation_match_party_header);
        }
    }

    public b(Context context, Map<e, Friend> map, List<e> list, List<Friend> list2, a aVar) {
        this.context = context;
        this.matchedResults = map;
        this.unmatchedGuests = list;
        this.matchedGuests = list2;
        ArrayList arrayListI = q1.i();
        this.allGuests = arrayListI;
        arrayListI.addAll(list);
        this.allGuests.addAll(list2);
        this.listener = aVar;
    }

    private void g0(C0017b c0017b, int i, int i2) {
        c0017b.container.setContentDescription(com.disney.wdpro.support.util.b.r(this.context, c0017b.textContainer));
        com.disney.wdpro.support.util.b.l(c0017b.container, h.accessible_party_item, i, i2, h.cb_accessibility_button_suffix);
    }

    private void h0(RecyclerView.g0 g0Var, int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 0) {
            c cVar = (c) g0Var;
            cVar.textViewSectionHeader.setText(k0());
            d dVar = new d(this.context);
            dVar.m(m.a(this.context.getString(h.resort_reservation_help_us_find_a_match))).m(String.format(m.a(this.context.getString(this.unmatchedGuests.size() == 1 ? h.party_num_guest_label : h.party_num_guests_label)), Integer.valueOf(this.unmatchedGuests.size())));
            cVar.textViewSectionHeader.setContentDescription(dVar.toString());
            return;
        }
        if (itemViewType == 1) {
            c cVar2 = (c) g0Var;
            cVar2.textViewSectionHeader.setText(j0());
            d dVar2 = new d(this.context);
            dVar2.m(m.a(this.context.getString(h.resort_reservation_matched_guests))).m(String.format(m.a(this.context.getString(this.matchedGuests.size() == 1 ? h.party_num_guest_label : h.party_num_guests_label)), Integer.valueOf(this.matchedGuests.size())));
            cVar2.textViewSectionHeader.setContentDescription(dVar2.toString());
            return;
        }
        if (itemViewType == 2) {
            e eVar = (e) this.allGuests.get(i - 1);
            C0017b c0017b = (C0017b) g0Var;
            if (eVar.getAvatar() == null || y.b(eVar.getAvatar().getImageAvatar())) {
                Picasso.get().load(s60.d.default_avatar_square).into(c0017b.circleImageViewAvatar);
            } else {
                Picasso.get().load(eVar.getAvatar().getImageAvatar()).placeholder(s60.d.default_avatar_square).into(c0017b.circleImageViewAvatar);
            }
            c0017b.textViewMemberNameLabel.setVisibility(0);
            c0017b.textViewMemberName.setVisibility(0);
            c0017b.textViewMemberName.setText(eVar.getName());
            c0017b.textViewMemberAgeGroup.setVisibility(0);
            c0017b.textViewMemberAgeGroup.setText(w60.b.b(eVar, this.context));
            c0017b.textViewMemberMatchedNameLabel.setVisibility(8);
            c0017b.textViewMemberMatchedName.setVisibility(8);
            c0017b.textViewMemberAge.setVisibility(8);
            g0(c0017b, i, this.unmatchedGuests.size());
            return;
        }
        if (itemViewType != TYPE_MATCHED_GUEST) {
            return;
        }
        int i2 = this.unmatchedGuests.size() > 0 ? i - 2 : i - 1;
        Friend friend = this.allGuests.get(i2);
        e eVarI0 = i0(friend);
        C0017b c0017b2 = (C0017b) g0Var;
        if (friend.getAvatar() == null || y.b(friend.getAvatar().getImageAvatar())) {
            Picasso.get().load(s60.d.default_avatar_square).into(c0017b2.circleImageViewAvatar);
        } else {
            Picasso.get().load(friend.getAvatar().getImageAvatar()).placeholder(s60.d.default_avatar_square).into(c0017b2.circleImageViewAvatar);
        }
        c0017b2.textViewMemberNameLabel.setVisibility(0);
        c0017b2.textViewMemberName.setVisibility(0);
        c0017b2.textViewMemberName.setText(eVarI0.getName());
        c0017b2.textViewMemberAgeGroup.setVisibility(0);
        c0017b2.textViewMemberAgeGroup.setText(w60.b.b(eVarI0, this.context));
        c0017b2.textViewMemberMatchedNameLabel.setVisibility(0);
        c0017b2.textViewMemberMatchedName.setVisibility(0);
        c0017b2.textViewMemberMatchedName.setText(friend.getName());
        c0017b2.textViewMemberAge.setVisibility(0);
        c0017b2.textViewMemberAge.setText(FriendUtils.getAgeText(this.context, friend.getAge()));
        if (this.unmatchedGuests.isEmpty()) {
            i2++;
        }
        g0(c0017b2, i2, this.matchedGuests.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e i0(Friend friend) {
        for (Map.Entry<e, Friend> entry : this.matchedResults.entrySet()) {
            if (entry.getKey() != null && friend.equals(entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    private String j0() {
        return m.a(this.context.getString(h.resort_reservation_matched_guests)) + this.context.getString(h.word_plus_white_space) + String.format(this.context.getString(h.detail_party_size), Integer.valueOf(this.matchedGuests.size()));
    }

    private String k0() {
        return m.a(this.context.getString(h.resort_reservation_help_us_find_a_match)) + this.context.getString(h.word_plus_white_space) + String.format(this.context.getString(h.detail_party_size), Integer.valueOf(this.unmatchedGuests.size()));
    }

    public int getItemCount() {
        int size = this.unmatchedGuests.size();
        int size2 = this.allGuests.size();
        return size > 0 ? size2 + 2 : size2 + 1;
    }

    public int getItemViewType(int i) {
        if (this.unmatchedGuests.isEmpty()) {
            if (i == 0) {
                return 1;
            }
            return TYPE_MATCHED_GUEST;
        }
        if (i == 0) {
            return 0;
        }
        if (i > 0 && i <= this.unmatchedGuests.size()) {
            return 2;
        }
        if (i == this.unmatchedGuests.size() + 1) {
            return 1;
        }
        return TYPE_MATCHED_GUEST;
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        h0(g0Var, i);
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0 || i == 1) {
            return new c(layoutInflaterFrom.inflate(g.resort_reservation_match_party_header, viewGroup, false));
        }
        if (i == 2 || i == TYPE_MATCHED_GUEST) {
            return new C0017b(layoutInflaterFrom.inflate(g.resort_reservation_match_party_guest, viewGroup, false), i);
        }
        throw new IllegalArgumentException("Wrong viewType to create a ViewHolder");
    }
}
