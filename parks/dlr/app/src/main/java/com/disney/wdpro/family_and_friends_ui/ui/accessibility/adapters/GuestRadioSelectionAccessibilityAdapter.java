package com.disney.wdpro.family_and_friends_ui.ui.accessibility.adapters;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.GuestRadioViewHolder;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.accessibility.d;
import com.disney.wdpro.support.accessibility.e;
import com.disney.wdpro.support.accessibility.f;
import com.disney.wdpro.support.util.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B+\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/accessibility/adapters/GuestRadioSelectionAccessibilityAdapter;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestRadioViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "Lcom/disney/wdpro/support/accessibility/e;", "accessibilityProvider", "", "displayAge", "displayDescription", "<init>", "(Lcom/disney/wdpro/support/accessibility/e;ZZ)V", "Landroid/content/Context;", "context", "item", "", "getNameText", "(Landroid/content/Context;Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)Ljava/lang/String;", "getAgeText", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "managedFriend", "getManagedByMessage", "(Landroid/content/Context;Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)Ljava/lang/String;", "holder", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/GuestRadioViewHolder;Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "Lcom/disney/wdpro/support/accessibility/e;", "Z", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestRadioSelectionAccessibilityAdapter implements a<GuestRadioViewHolder, UIFriend> {

    @NotNull
    private final e<UIFriend> accessibilityProvider;
    private final boolean displayAge;
    private final boolean displayDescription;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GuestRadioSelectionAccessibilityAdapter(@NotNull e<UIFriend> eVar) {
        this(eVar, false, false, 6, null);
        Intrinsics.checkNotNullParameter(eVar, "accessibilityProvider");
    }

    private final String getAgeText(Context context, UIFriend item) {
        if (this.displayAge) {
            return FriendUtils.getAgeText(context, item.getAge());
        }
        return item.getAge() >= 10 ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_age_generic_adult, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_age_generic_child, new String[0]);
    }

    private final String getManagedByMessage(Context context, UIManagedFriend managedFriend) {
        if (managedFriend.isInvitationPending()) {
            return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_pending_invite, new String[0]);
        }
        return managedFriend.getIsManagedByMe() ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_managed_by_me, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_friend_item_managed_by, String.valueOf(managedFriend.getManagedBy()));
    }

    private final String getNameText(Context context, UIFriend item) {
        return item.getIsLoggedUser() ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.fnf_fullname_with_me_label, item.getFullName()) : item.getFullName();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GuestRadioSelectionAccessibilityAdapter(@NotNull e<UIFriend> eVar, boolean z) {
        this(eVar, z, false, 4, null);
        Intrinsics.checkNotNullParameter(eVar, "accessibilityProvider");
    }

    public void onBindViewHolderAccessibility(@NotNull GuestRadioViewHolder holder, @NotNull UIFriend item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        d dVar = new d(context);
        dVar.m(getNameText(context, item));
        dVar.m(getAgeText(context, item));
        if (this.displayDescription && (item instanceof UIManagedFriend)) {
            dVar.m(getManagedByMessage(context, (UIManagedFriend) item));
        }
        dVar.k(R.string.fnf_accessibility_radiobutton);
        dVar.a(item.getIsSelected() ? R.string.accessibility_selected : R.string.accessibility_unselected);
        ((RecyclerView.g0) holder).itemView.setContentDescription(dVar.toString());
        b.r(context).j(((RecyclerView.g0) holder).itemView, new f(this.accessibilityProvider, item));
    }

    @JvmOverloads
    public GuestRadioSelectionAccessibilityAdapter(@NotNull e<UIFriend> eVar, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(eVar, "accessibilityProvider");
        this.accessibilityProvider = eVar;
        this.displayAge = z;
        this.displayDescription = z2;
    }

    public /* synthetic */ GuestRadioSelectionAccessibilityAdapter(e eVar, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, (i & 2) != 0 ? false : z, (i & 4) != 0 ? true : z2);
    }
}
