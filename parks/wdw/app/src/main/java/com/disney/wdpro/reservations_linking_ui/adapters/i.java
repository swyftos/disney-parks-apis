package com.disney.wdpro.reservations_linking_ui.adapters;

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

/* JADX INFO: loaded from: classes26.dex */
public class i extends ArrayAdapter<SuggestedFriend> implements Filterable {
    private Context mContext;
    private int mDisableManageStyle;
    private int mDisableNameStyle;
    private int mEnableManageStyle;
    private int mEnableNameStyle;
    private List<SuggestedFriend> mFilteredFriends;
    private List<SuggestedFriend> mOriginalFriends;
    private int mResource;
    private String mUserFullName;
    private String mUserSwid;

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

    static class b {
        ImageView avatar;
        TextView line1;
        TextView line2;
        LinearLayout linearLayout;
        TextView name;

        b() {
        }
    }

    public class c extends Filter {
        public boolean flag;

        public c(boolean z) {
            this.flag = z;
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (TextUtils.isEmpty(charSequence)) {
                filterResults.values = i.this.mOriginalFriends;
                filterResults.count = i.this.mOriginalFriends.size();
                return filterResults;
            }
            ArrayList arrayListI = q1.i();
            for (SuggestedFriend suggestedFriend : i.this.mOriginalFriends) {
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
                i.this.notifyDataSetInvalidated();
                return;
            }
            i.this.mFilteredFriends = (ArrayList) filterResults.values;
            i.this.notifyDataSetChanged();
        }
    }

    public i(Context context, int i, List<SuggestedFriend> list) {
        super(context, i, list);
        this.mOriginalFriends = q1.i();
        this.mFilteredFriends = q1.i();
        this.mContext = context;
        this.mResource = i;
        this.mOriginalFriends.addAll(list);
        this.mFilteredFriends.addAll(list);
        this.mEnableNameStyle = s60.i.Text_Large_Dark;
        this.mEnableManageStyle = s60.i.Text_Small_Light;
        this.mDisableNameStyle = s60.i.Text_Large_Light;
        this.mDisableManageStyle = s60.i.Text_Small_Gray;
    }

    private void d(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(s60.d.default_avatar_square);
        } else {
            Picasso.get().load(str).placeholder(s60.d.default_avatar_square).into(imageView);
        }
    }

    private String e(String str) {
        String strA = com.disney.wdpro.commons.utils.m.a(getContext().getResources().getString(s60.h.friend_and_family_not_valid_status));
        if (!TextUtils.isEmpty(str)) {
            int i = a.$SwitchMap$com$disney$wdpro$friendsservices$model$FriendConnectionStatus[FriendConnectionStatus.valueOf(str).ordinal()];
            if (i == 1) {
                return com.disney.wdpro.commons.utils.m.a(getContext().getResources().getString(s60.h.friend_and_family_already_connected));
            }
            if (i == 2) {
                return com.disney.wdpro.commons.utils.m.a(getContext().getResources().getString(s60.h.friend_and_family_invitation_pending));
            }
            if (i == 3) {
                return com.disney.wdpro.commons.utils.m.a(getContext().getResources().getString(s60.h.friend_and_family_not_connected));
            }
        }
        return strA;
    }

    private String f(SuggestedFriend suggestedFriend) {
        String managedByName = suggestedFriend.getManagedByName();
        if (TextUtils.isEmpty(managedByName)) {
            return null;
        }
        return (TextUtils.isEmpty(this.mUserSwid) || !this.mUserSwid.equals(suggestedFriend.getManagedBySwid()) || TextUtils.isEmpty(this.mUserFullName)) ? managedByName : this.mUserFullName;
    }

    private void h(b bVar, int i) {
        if (isEnabled(i)) {
            bVar.name.setTextAppearance(this.mContext, this.mEnableNameStyle);
            bVar.line1.setTextAppearance(this.mContext, this.mEnableManageStyle);
            bVar.line2.setTextAppearance(this.mContext, this.mEnableManageStyle);
        } else {
            bVar.name.setTextAppearance(this.mContext, this.mDisableNameStyle);
            bVar.line1.setTextAppearance(this.mContext, this.mDisableManageStyle);
            bVar.line2.setTextAppearance(this.mContext, this.mDisableManageStyle);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SuggestedFriend getItem(int i) {
        return this.mFilteredFriends.get(i);
    }

    public void g(String str, String str2) {
        this.mUserSwid = str;
        this.mUserFullName = str2;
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
        b bVar;
        if (view == null) {
            view = ((Activity) this.mContext).getLayoutInflater().inflate(this.mResource, viewGroup, false);
            bVar = new b();
            LinearLayout linearLayout = (LinearLayout) view.findViewById(s60.e.text_layout);
            bVar.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            bVar.avatar = (ImageView) view.findViewById(s60.e.img_avatar);
            bVar.name = (TextView) view.findViewById(s60.e.txt_name);
            bVar.line1 = (TextView) view.findViewById(s60.e.txt_line1);
            bVar.line2 = (TextView) view.findViewById(s60.e.txt_line2);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        SuggestedFriend suggestedFriend = this.mFilteredFriends.get(i);
        bVar.name.setText(suggestedFriend.getFullName().trim());
        bVar.line1.setText(e(suggestedFriend.getStatus().toString()));
        String strF = f(suggestedFriend);
        if (TextUtils.isEmpty(strF)) {
            bVar.line2.setVisibility(8);
        } else {
            bVar.line2.setVisibility(0);
            bVar.line2.setText(String.format(com.disney.wdpro.commons.utils.m.a(this.mContext.getResources().getString(s60.h.family_and_friends_managed_by)), strF.trim()));
        }
        d(bVar.avatar, suggestedFriend.getAvatarUrl());
        h(bVar, i);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        SuggestedFriend suggestedFriend = this.mFilteredFriends.get(i);
        return (suggestedFriend.getStatus().equals(FriendConnectionStatus.ALREADY_CONNECTED) || suggestedFriend.getStatus().equals(FriendConnectionStatus.INVITATION_PENDING)) ? false : true;
    }

    public i(Context context, int i, List<SuggestedFriend> list, int i2, int i3, int i4, int i5) {
        this(context, i, list);
        this.mEnableNameStyle = i2;
        this.mEnableManageStyle = i4;
        this.mDisableNameStyle = i3;
        this.mDisableManageStyle = i5;
    }
}
