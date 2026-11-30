package com.disney.wdpro.android.mdx.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.friendsservices.model.Friend;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import vk.e;
import vk.g;
import vk.i;
import vk.k;

/* JADX INFO: loaded from: classes32.dex */
public class a extends BaseAdapter implements am.c.a {
    private static final int BODY_TYPE = 1;
    private static final int HEADER_TYPE = 0;
    private static final int MORE_THAN_18 = 18;
    private static final int NO_AGE = -1;
    private static final int TYPE_COUNTER = 2;
    private final Context context;
    private Friend currentlySelectedFriend;
    private final List<Object> elements;
    private final String friendListHeader;
    private final List<Friend> friends;
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.adapters.a$a, reason: collision with other inner class name */
    static class C0022a {
        final TextView ageGroup;
        final ImageView avatarImage;
        final TextView firstName;
        final TextView lastName;
        final RadioButton radioButton;

        public C0022a(View view) {
            this.firstName = (TextView) view.findViewById(g.txt_first_name);
            this.radioButton = (RadioButton) view.findViewById(g.radioButton1);
            this.lastName = (TextView) view.findViewById(g.txt_last_name);
            ImageView imageView = (ImageView) view.findViewById(g.avatar_image);
            this.avatarImage = imageView;
            imageView.setContentDescription(m.a(view.getContext().getString(k.guest_avatar)));
            this.ageGroup = (TextView) view.findViewById(g.txt_age_group);
        }
    }

    public a(Context context, List<Friend> list) {
        this.context = context;
        this.friendListHeader = m.a(context.getString(k.assign_pass_to_title));
        list = list == null ? Collections.EMPTY_LIST : list;
        this.friends = list;
        ArrayList arrayListI = q1.i();
        this.elements = arrayListI;
        arrayListI.addAll(list);
        this.layoutInflater = LayoutInflater.from(context);
    }

    private void a(C0022a c0022a, Friend friend) {
        c0022a.firstName.setText(friend.getFirstName());
        c0022a.lastName.setText(friend.getLastName());
        if (friend.getAge() == 18) {
            c0022a.ageGroup.setText(this.context.getString(k.mep_age_plus_18));
        } else if (friend.getAge() != -1) {
            c0022a.ageGroup.setText(this.context.getString(k.mep_age_label, Integer.toString(friend.getAge())));
        } else {
            c0022a.ageGroup.setVisibility(8);
        }
        if (friend.getAvatar() == null || y.b(friend.getAvatar().getImageAvatar())) {
            Picasso.get().load(e.mdx_default_avatar).into(c0022a.avatarImage);
        } else {
            Picasso.get().load(friend.getAvatar().getImageAvatar()).placeholder(e.mdx_default_avatar).into(c0022a.avatarImage);
        }
    }

    private View e(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return this.layoutInflater.inflate(i.cag_friend_user_selection_list_header, viewGroup, false);
        }
        if (i != 1) {
            return null;
        }
        View viewInflate = this.layoutInflater.inflate(i.cag_friend_user_selection_list_item, viewGroup, false);
        viewInflate.setTag(new C0022a(viewInflate));
        return viewInflate;
    }

    public void b() {
        this.currentlySelectedFriend = null;
        notifyDataSetChanged();
    }

    public Friend c() {
        return this.currentlySelectedFriend;
    }

    public int d(Friend friend) {
        return this.friends.indexOf(friend);
    }

    public void f(int i) {
        Object obj = this.elements.get(i);
        if (obj != this.friendListHeader) {
            this.currentlySelectedFriend = (Friend) obj;
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.elements.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.elements.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return !this.friendListHeader.equals(this.elements.get(i)) ? 1 : 0;
    }

    public int getSectionType() {
        return 1;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        int itemViewType = getItemViewType(i);
        if (view == null) {
            view = e(viewGroup, itemViewType);
        }
        if (itemViewType == 1) {
            C0022a c0022a = (C0022a) view.getTag();
            c0022a.radioButton.setTag(Integer.valueOf(i));
            Friend friend = (Friend) this.elements.get(i);
            c0022a.radioButton.setChecked(friend != null && friend.equals(this.currentlySelectedFriend));
            if (friend != null) {
                a(c0022a, friend);
            } else {
                c0022a.ageGroup.setVisibility(8);
                Picasso.get().load(e.mdx_default_avatar).into(c0022a.avatarImage);
            }
        } else if (view != null) {
            ((TextView) view).setText((String) this.elements.get(i));
        }
        if (view != null) {
            view.setBackgroundResource(am.c.a(i, this));
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return this.elements.get(i) != this.friendListHeader;
    }
}
