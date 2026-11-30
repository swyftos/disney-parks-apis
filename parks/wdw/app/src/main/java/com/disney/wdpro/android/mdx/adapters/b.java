package com.disney.wdpro.android.mdx.adapters;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.friendsservices.model.FriendConnectionStatus;
import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import com.google.common.collect.q1;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;
import vk.e;
import vk.g;
import vk.k;
import vk.l;

/* JADX INFO: loaded from: classes32.dex */
public class b extends ArrayAdapter<SuggestedFriend> implements Filterable {
    private Context mContext;
    private int mDisableManageStyle;
    private int mDisableNameStyle;
    private int mEnableManageStyle;
    private int mEnableNameStyle;
    private List<SuggestedFriend> mFilteredFriends;
    private List<SuggestedFriend> mOriginalFriends;
    private int mResource;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$friendsservices$model$FriendConnectionStatus;

        static {
            int[] iArr = new int[FriendConnectionStatus.values().length];
            $SwitchMap$com$disney$wdpro$friendsservices$model$FriendConnectionStatus = iArr;
            try {
                iArr[FriendConnectionStatus.ALREADY_CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$friendsservices$model$FriendConnectionStatus[FriendConnectionStatus.INVITATION_PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$friendsservices$model$FriendConnectionStatus[FriendConnectionStatus.NOT_CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.adapters.b$b, reason: collision with other inner class name */
    static class C0023b {
        private ImageView avatar;
        private TextView line1;
        private TextView line2;
        private LinearLayout linearLayout;
        private TextView name;

        C0023b() {
        }
    }

    public class c extends Filter {
        private boolean flag;

        public c(boolean z) {
            this.flag = z;
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (TextUtils.isEmpty(charSequence)) {
                filterResults.values = b.this.mOriginalFriends;
                filterResults.count = b.this.mOriginalFriends.size();
                return filterResults;
            }
            ArrayList arrayListI = q1.i();
            for (SuggestedFriend suggestedFriend : b.this.mOriginalFriends) {
                String lowerCase = charSequence.toString().toLowerCase();
                String lowerCase2 = this.flag ? suggestedFriend.getPersonName().getFirstName().toLowerCase() : suggestedFriend.getPersonName().getLastName().toLowerCase();
                if (!TextUtils.isEmpty(lowerCase2) && lowerCase2.startsWith(lowerCase)) {
                    arrayListI.add(suggestedFriend);
                }
            }
            filterResults.values = arrayListI;
            filterResults.count = arrayListI.size();
            return filterResults;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            if (filterResults == null || filterResults.count <= 0) {
                b.this.notifyDataSetInvalidated();
                return;
            }
            b.this.mFilteredFriends = (ArrayList) filterResults.values;
            b.this.notifyDataSetChanged();
        }
    }

    public b(Context context, int i, List<SuggestedFriend> list) {
        super(context, i, list);
        this.mOriginalFriends = q1.i();
        this.mFilteredFriends = q1.i();
        this.mContext = context;
        this.mResource = i;
        this.mOriginalFriends.addAll(list);
        this.mFilteredFriends.addAll(list);
        this.mEnableNameStyle = l.Text_Large_Dark;
        this.mEnableManageStyle = l.Text_Small_Light;
        this.mDisableNameStyle = l.Text_Large_Light;
        this.mDisableManageStyle = l.Text_Small_Gray;
    }

    private void d(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(e.mdx_default_avatar);
        } else {
            Picasso.get().load(str).placeholder(e.mdx_default_avatar).into(imageView);
        }
    }

    private String e(String str) {
        String string = getContext().getResources().getString(k.friend_and_family_not_valid_status);
        if (TextUtils.isEmpty(str)) {
            return string;
        }
        int i = a.$SwitchMap$com$disney$wdpro$friendsservices$model$FriendConnectionStatus[FriendConnectionStatus.valueOf(str).ordinal()];
        if (i == 1) {
            return getContext().getResources().getString(k.friend_and_family_already_connected);
        }
        if (i != 2) {
            return i != 3 ? getContext().getResources().getString(k.friend_and_family_not_valid_status) : getContext().getResources().getString(k.friend_and_family_not_connected);
        }
        return getContext().getResources().getString(k.friend_and_family_invitation_pending);
    }

    private void f(C0023b c0023b, int i) {
        if (isEnabled(i)) {
            c0023b.name.setTextAppearance(this.mContext, this.mEnableNameStyle);
            c0023b.line1.setTextAppearance(this.mContext, this.mEnableManageStyle);
            c0023b.line2.setTextAppearance(this.mContext, this.mEnableManageStyle);
        } else {
            c0023b.name.setTextAppearance(this.mContext, this.mDisableNameStyle);
            c0023b.line1.setTextAppearance(this.mContext, this.mDisableManageStyle);
            c0023b.line2.setTextAppearance(this.mContext, this.mDisableManageStyle);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SuggestedFriend getItem(int i) {
        return this.mFilteredFriends.get(i);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        List<SuggestedFriend> list = this.mFilteredFriends;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C0023b c0023b;
        if (view == null) {
            view = ((Activity) this.mContext).getLayoutInflater().inflate(this.mResource, viewGroup, false);
            c0023b = new C0023b();
            c0023b.linearLayout = (LinearLayout) view.findViewById(g.text_layout);
            c0023b.linearLayout.setOrientation(1);
            c0023b.avatar = (ImageView) view.findViewById(g.img_avatar);
            c0023b.name = (TextView) view.findViewById(g.txt_name);
            c0023b.line1 = (TextView) view.findViewById(g.txt_line1);
            c0023b.line2 = (TextView) view.findViewById(g.txt_line2);
            view.setTag(c0023b);
        } else {
            c0023b = (C0023b) view.getTag();
        }
        SuggestedFriend suggestedFriend = this.mFilteredFriends.get(i);
        c0023b.name.setText(suggestedFriend.getFullName().trim());
        c0023b.line1.setText(e(suggestedFriend.getStatus().toString()));
        if (TextUtils.isEmpty(suggestedFriend.getManagedByName())) {
            c0023b.line2.setVisibility(8);
        } else {
            c0023b.line2.setVisibility(0);
            c0023b.line2.setText(this.mContext.getResources().getString(k.family_and_friends_managed_by) + suggestedFriend.getManagedByName().trim());
        }
        d(c0023b.avatar, suggestedFriend.getAvatarUrl());
        f(c0023b, i);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        SuggestedFriend suggestedFriend = this.mFilteredFriends.get(i);
        return (suggestedFriend.getStatus().equals(FriendConnectionStatus.ALREADY_CONNECTED) || suggestedFriend.getStatus().equals(FriendConnectionStatus.INVITATION_PENDING)) ? false : true;
    }

    public b(Context context, int i, List<SuggestedFriend> list, int i2, int i3, int i4, int i5) {
        this(context, i, list);
        this.mEnableNameStyle = i2;
        this.mEnableManageStyle = i4;
        this.mDisableNameStyle = i3;
        this.mDisableManageStyle = i5;
    }
}
