package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.model.FriendComparator;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.Invite;
import com.disney.wdpro.friendsservices.model.MyRelativeFriends;
import com.disney.wdpro.friendsservices.model.ProfileType;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.collect.n1;
import com.squareup.picasso.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003?@>B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J#\u0010\u001f\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\"J)\u0010(\u001a\u00020$2\u0006\u0010#\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\"J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u00020\u00122\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000200¢\u0006\u0004\b2\u00103R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00104R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00105R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020<008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00105¨\u0006A"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/FamilyAndFriendsAdapter;", "Landroid/widget/ArrayAdapter;", "Lcom/disney/wdpro/friendsservices/model/Friend;", "Landroid/content/Context;", "context", "", "resource", "", "friends", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FamilyAndFriendsAdapter$ViewMode;", "viewMode", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Landroid/content/Context;ILjava/util/List;Lcom/disney/wdpro/family_and_friends_ui/adapter/FamilyAndFriendsAdapter$ViewMode;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FamilyAndFriendsAdapter$FamilyAndFriendsHolder;", "holder", "friend", "", "myFriendsViewMode", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/FamilyAndFriendsAdapter$FamilyAndFriendsHolder;Lcom/disney/wdpro/friendsservices/model/Friend;)V", "checkFriendsViewMode", "browsePeopleViewMode", "mutualRegisteredViewMode", "mutualManagedViewMode", "inviteAllViewMode", "renderPermissions", "Landroid/widget/ImageView;", "imageView", "", ImagesContract.URL, "renderImage", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "getCount", "()I", "position", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "", "isEnabled", "(I)Z", "getViewTypeCount", "getItemViewType", "(I)I", "", "friendList", "addAll", "(Ljava/util/List;)V", "I", "Ljava/util/List;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/FamilyAndFriendsAdapter$ViewMode;", "Lcom/disney/wdpro/friendsservices/model/MyRelativeFriends;", "myRelativeFriends", "Lcom/disney/wdpro/friendsservices/model/MyRelativeFriends;", "swid", "Ljava/lang/String;", "Lcom/disney/wdpro/friendsservices/model/Invite;", "inviteList", "Companion", "FamilyAndFriendsHolder", "ViewMode", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FamilyAndFriendsAdapter extends ArrayAdapter<Friend> {
    private static final int TYPES_COUNT = 2;
    private static final int TYPE_ITEM = 0;

    @NotNull
    private final List<Friend> friends;

    @NotNull
    private final List<Invite> inviteList;

    @NotNull
    private final MyRelativeFriends myRelativeFriends;
    private final int resource;

    @Nullable
    private final String swid;

    @NotNull
    private final ViewMode viewMode;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\u001c\u0010!\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/FamilyAndFriendsAdapter$FamilyAndFriendsHolder;", "", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "checkbox", "Landroid/widget/CheckBox;", "getCheckbox", "()Landroid/widget/CheckBox;", "setCheckbox", "(Landroid/widget/CheckBox;)V", "avatar", "Landroid/widget/ImageView;", "getAvatar", "()Landroid/widget/ImageView;", "setAvatar", "(Landroid/widget/ImageView;)V", "name", "Landroid/widget/TextView;", "getName", "()Landroid/widget/TextView;", "setName", "(Landroid/widget/TextView;)V", "line1", "getLine1", "setLine1", "line2", "getLine2", "setLine2", "line3", "getLine3", "setLine3", "sharePhotoPassLine", "getSharePhotoPassLine", "setSharePhotoPassLine", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FamilyAndFriendsHolder {

        @NotNull
        private ImageView avatar;

        @Nullable
        private CheckBox checkbox;

        @NotNull
        private TextView line1;

        @NotNull
        private TextView line2;

        @Nullable
        private TextView line3;

        @NotNull
        private TextView name;

        @Nullable
        private TextView sharePhotoPassLine;

        public FamilyAndFriendsHolder(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.checkbox = (CheckBox) view.findViewById(R.id.chk_selected);
            View viewFindViewById = view.findViewById(R.id.img_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.avatar = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.txt_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.name = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.txt_line1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.line1 = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.txt_line2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.line2 = (TextView) viewFindViewById4;
            this.line3 = (TextView) view.findViewById(R.id.txtFriendsNumber);
            this.sharePhotoPassLine = (TextView) view.findViewById(R.id.txt_share_photo);
        }

        @NotNull
        public final ImageView getAvatar() {
            return this.avatar;
        }

        @Nullable
        public final CheckBox getCheckbox() {
            return this.checkbox;
        }

        @NotNull
        public final TextView getLine1() {
            return this.line1;
        }

        @NotNull
        public final TextView getLine2() {
            return this.line2;
        }

        @Nullable
        public final TextView getLine3() {
            return this.line3;
        }

        @NotNull
        public final TextView getName() {
            return this.name;
        }

        @Nullable
        public final TextView getSharePhotoPassLine() {
            return this.sharePhotoPassLine;
        }

        public final void setAvatar(@NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.avatar = imageView;
        }

        public final void setCheckbox(@Nullable CheckBox checkBox) {
            this.checkbox = checkBox;
        }

        public final void setLine1(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.line1 = textView;
        }

        public final void setLine2(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.line2 = textView;
        }

        public final void setLine3(@Nullable TextView textView) {
            this.line3 = textView;
        }

        public final void setName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.name = textView;
        }

        public final void setSharePhotoPassLine(@Nullable TextView textView) {
            this.sharePhotoPassLine = textView;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/FamilyAndFriendsAdapter$ViewMode;", "", "<init>", "(Ljava/lang/String;I)V", "BROWSE_PEOPLE", "MY_FRIENDS", "MUTUAL_REGISTERED", "MUTUAL_MANAGED", "INVITE_ALL", "DUPLICATE_CHECK_FRIENDS", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ViewMode {
        BROWSE_PEOPLE,
        MY_FRIENDS,
        MUTUAL_REGISTERED,
        MUTUAL_MANAGED,
        INVITE_ALL,
        DUPLICATE_CHECK_FRIENDS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ViewMode> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewMode.values().length];
            try {
                iArr[ViewMode.MY_FRIENDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewMode.DUPLICATE_CHECK_FRIENDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewMode.BROWSE_PEOPLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ViewMode.MUTUAL_REGISTERED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ViewMode.MUTUAL_MANAGED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ViewMode.INVITE_ALL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamilyAndFriendsAdapter(@NotNull Context context, int i, @NotNull List<Friend> list, @NotNull ViewMode viewMode, @NotNull com.disney.wdpro.httpclient.authentication.f fVar) {
        super(context, i, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "friends");
        Intrinsics.checkNotNullParameter(viewMode, "viewMode");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.resource = i;
        this.friends = list;
        this.viewMode = viewMode;
        this.myRelativeFriends = new MyRelativeFriends((Map) null, (List) null, (List) null, 7, (DefaultConstructorMarker) null);
        this.swid = fVar.getUserSwid();
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.inviteList = arrayListI;
        CollectionsKt.sortWith(list, new FriendComparator(context));
    }

    private final void browsePeopleViewMode(FamilyAndFriendsHolder holder, Friend friend) {
        TextView line3;
        if (this.myRelativeFriends.containsKey(friend)) {
            com.google.common.base.l lVarL = com.google.common.base.l.k(Constants.WHITE_SPACE_STRING).l();
            if (lVarL != null) {
                holder.getName().setText(lVarL.g(friend.getFirstName(), friend.getMiddleName(), new Object[0]));
                holder.getLine1().setText(lVarL.g(friend.getLastName(), friend.getSuffix(), new Object[0]));
            }
            FriendEntries friendEntries = this.myRelativeFriends.get(friend);
            if (friendEntries != null && (line3 = holder.getLine3()) != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%d friends", Arrays.copyOf(new Object[]{Integer.valueOf(friendEntries.size())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                line3.setText(str);
            }
            ImageView avatar = holder.getAvatar();
            Avatar avatar2 = friend.getAvatar();
            renderImage(avatar, avatar2 != null ? avatar2.getImageAvatar() : null);
        }
    }

    private final void checkFriendsViewMode(FamilyAndFriendsHolder holder, Friend friend) {
        holder.getName().setText(com.google.common.base.l.k(Constants.WHITE_SPACE_STRING).l().g(friend.getFirstName(), friend.getMiddleName(), new Object[]{friend.getLastName(), friend.getSuffix()}));
        renderPermissions(holder, friend);
        ImageView avatar = holder.getAvatar();
        Avatar avatar2 = friend.getAvatar();
        renderImage(avatar, avatar2 != null ? avatar2.getImageAvatar() : null);
        CheckBox checkbox = holder.getCheckbox();
        Intrinsics.checkNotNull(checkbox);
        checkbox.setChecked(friend.isSelected());
    }

    private final void inviteAllViewMode(FamilyAndFriendsHolder holder, Friend friend) {
        com.google.common.base.l lVarL = com.google.common.base.l.k(Constants.WHITE_SPACE_STRING).l();
        if (lVarL != null) {
            holder.getName().setText(lVarL.g(friend.getFirstName(), friend.getMiddleName(), new Object[0]));
            holder.getLine1().setText(lVarL.g(friend.getLastName(), friend.getSuffix(), new Object[0]));
        }
        if (!Friend.Companion.isPendingInvite(friend, this.inviteList)) {
            holder.getLine2().setText("");
            TextView line3 = holder.getLine3();
            if (line3 != null) {
                line3.setText("");
            }
            CheckBox checkbox = holder.getCheckbox();
            if (checkbox != null) {
                checkbox.setChecked(friend.isSelected());
            }
        }
        ImageView avatar = holder.getAvatar();
        Avatar avatar2 = friend.getAvatar();
        renderImage(avatar, avatar2 != null ? avatar2.getImageAvatar() : null);
    }

    private final void mutualManagedViewMode(FamilyAndFriendsHolder holder, Friend friend) {
        holder.getName().setText(com.google.common.base.l.k(Constants.WHITE_SPACE_STRING).l().g(friend.getFirstName(), friend.getMiddleName(), new Object[]{friend.getLastName(), friend.getSuffix()}));
        holder.getLine1().setText((CharSequence) null);
        holder.getLine2().setText((CharSequence) null);
        TextView line3 = holder.getLine3();
        if (line3 != null) {
            line3.setText((CharSequence) null);
        }
        ImageView avatar = holder.getAvatar();
        Avatar avatar2 = friend.getAvatar();
        renderImage(avatar, avatar2 != null ? avatar2.getImageAvatar() : null);
        CheckBox checkbox = holder.getCheckbox();
        if (checkbox != null) {
            checkbox.setChecked(friend.isSelected());
        }
    }

    private final void mutualRegisteredViewMode(FamilyAndFriendsHolder holder, Friend friend) {
        holder.getName().setText(com.google.common.base.l.k(Constants.WHITE_SPACE_STRING).l().g(friend.getFirstName(), friend.getMiddleName(), new Object[]{friend.getLastName(), friend.getSuffix()}));
        ImageView avatar = holder.getAvatar();
        Avatar avatar2 = friend.getAvatar();
        renderImage(avatar, avatar2 != null ? avatar2.getImageAvatar() : null);
        holder.getLine1().setText((CharSequence) null);
        holder.getLine2().setText((CharSequence) null);
    }

    private final void myFriendsViewMode(FamilyAndFriendsHolder holder, Friend friend) {
        holder.getName().setText(com.google.common.base.l.k(Constants.WHITE_SPACE_STRING).l().g(friend.getFirstName(), friend.getMiddleName(), new Object[]{friend.getLastName(), friend.getSuffix()}));
        renderPermissions(holder, friend);
        ImageView avatar = holder.getAvatar();
        Avatar avatar2 = friend.getAvatar();
        renderImage(avatar, avatar2 != null ? avatar2.getImageAvatar() : null);
        if (friend.isRegistered()) {
            TextView sharePhotoPassLine = holder.getSharePhotoPassLine();
            if (sharePhotoPassLine != null) {
                sharePhotoPassLine.setVisibility(0);
            }
            TextView sharePhotoPassLine2 = holder.getSharePhotoPassLine();
            if (sharePhotoPassLine2 != null) {
                sharePhotoPassLine2.setText(friend.isPhotoPassPhotosShared() ? R.string.share_photo_pass_msg : R.string.cannot_share_photo_pass_msg);
            }
        }
    }

    private final void renderImage(ImageView imageView, String url) {
        if (url != null && url.length() != 0) {
            v.h().l(url).j(imageView);
        } else {
            Intrinsics.checkNotNull(imageView);
            imageView.setImageResource(R.drawable.default_avatar);
        }
    }

    private final void renderPermissions(FamilyAndFriendsHolder holder, Friend friend) {
        if (Friend.Companion.isPendingInvite(friend, this.inviteList)) {
            holder.getLine1().setText(R.string.family_and_friends_invitation);
            holder.getLine2().setText(R.string.family_and_friends_pending);
            return;
        }
        if (Intrinsics.areEqual(friend.getGuestType(), ProfileType.MANAGED.getType())) {
            holder.getLine1().setText(R.string.family_and_friends_managed_by);
            if (Intrinsics.areEqual(this.swid, friend.getParentSwid())) {
                holder.getLine2().setText(R.string.family_and_friends_you);
                return;
            } else {
                holder.getLine2().setText(friend.getParentFirstName());
                return;
            }
        }
        holder.getLine1().setText(R.string.family_and_friends_can_add_view);
        if (friend.hasViewAll()) {
            holder.getLine2().setText(R.string.family_and_friends_all_my_plans);
            return;
        }
        if (friend.hasViewShared()) {
            holder.getLine2().setText(R.string.family_and_friends_shared_plans);
            return;
        }
        TextView line2 = holder.getLine2();
        AccessClassificationType accessClassification = friend.getAccessClassification();
        Intrinsics.checkNotNull(accessClassification);
        line2.setText(accessClassification.name());
    }

    public final void addAll(@NotNull List<? extends Friend> friendList) {
        Intrinsics.checkNotNullParameter(friendList, "friendList");
        this.friends.addAll(friendList);
        notifyDataSetChanged();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.friends.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @NotNull
    public View getView(int position, @Nullable View convertView, @NotNull ViewGroup parent) throws NoWhenBranchMatchedException {
        FamilyAndFriendsHolder familyAndFriendsHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (convertView != null) {
            Object tag = convertView.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.adapter.FamilyAndFriendsAdapter.FamilyAndFriendsHolder");
            familyAndFriendsHolder = (FamilyAndFriendsHolder) tag;
        } else {
            convertView = LayoutInflater.from(getContext()).inflate(this.resource, parent, false);
            Intrinsics.checkNotNull(convertView);
            familyAndFriendsHolder = new FamilyAndFriendsHolder(convertView);
            convertView.setTag(familyAndFriendsHolder);
        }
        Friend friend = this.friends.get(position);
        switch (WhenMappings.$EnumSwitchMapping$0[this.viewMode.ordinal()]) {
            case 1:
                myFriendsViewMode(familyAndFriendsHolder, friend);
                break;
            case 2:
                checkFriendsViewMode(familyAndFriendsHolder, friend);
                break;
            case 3:
                browsePeopleViewMode(familyAndFriendsHolder, friend);
                break;
            case 4:
                mutualRegisteredViewMode(familyAndFriendsHolder, friend);
                break;
            case 5:
                mutualManagedViewMode(familyAndFriendsHolder, friend);
                break;
            case 6:
                inviteAllViewMode(familyAndFriendsHolder, friend);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNull(convertView);
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return (this.viewMode == ViewMode.INVITE_ALL && Friend.Companion.isPendingInvite(this.friends.get(position), this.inviteList)) ? false : true;
    }
}
