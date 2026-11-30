package com.disney.wdpro.family_and_friends_ui.model;

import android.content.Context;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.GuestIdentifier;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Comparator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002`\u0003:\u0001\u0010B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/FriendComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/friendsservices/model/Friend;", "Lkotlin/Comparator;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "suffixItems", "", "", "[Ljava/lang/String;", "compare", "", "left", ComposeSessionReplayConstants.CSS.RIGHT, "FriendComparatorWithFixedFirst", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FriendComparator implements Comparator<Friend> {

    @NotNull
    private final String[] suffixItems;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/FriendComparator$FriendComparatorWithFixedFirst;", "Lcom/disney/wdpro/family_and_friends_ui/model/FriendComparator;", "context", "Landroid/content/Context;", GuestIdentifier.ID_TYPE_XID, "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "compare", "", "left", "Lcom/disney/wdpro/friendsservices/model/Friend;", ComposeSessionReplayConstants.CSS.RIGHT, "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FriendComparatorWithFixedFirst extends FriendComparator {

        @NotNull
        private final String xid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FriendComparatorWithFixedFirst(@NotNull Context context, @NotNull String str) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, GuestIdentifier.ID_TYPE_XID);
            this.xid = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.disney.wdpro.family_and_friends_ui.model.FriendComparator, java.util.Comparator
        public int compare(@Nullable Friend left, @Nullable Friend right) {
            String str = this.xid;
            Intrinsics.checkNotNull(left);
            if (Intrinsics.areEqual(str, left.getXid())) {
                return -1;
            }
            Intrinsics.checkNotNull(right);
            if (Intrinsics.areEqual(str, right.getXid())) {
                return 1;
            }
            return super.compare(left, right);
        }
    }

    public FriendComparator(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] stringArray = context.getResources().getStringArray(R.array.suffix);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        this.suffixItems = stringArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable compare$lambda$0(Friend friend) {
        Intrinsics.checkNotNull(friend);
        String lowerCase = friend.getLastName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable compare$lambda$1(Friend friend) {
        Intrinsics.checkNotNull(friend);
        String lowerCase = friend.getFirstName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable compare$lambda$2(Friend friend) {
        Intrinsics.checkNotNull(friend);
        String middleName = friend.getMiddleName();
        if (middleName == null) {
            return null;
        }
        String lowerCase = middleName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable compare$lambda$3(FriendComparator friendComparator, Friend friend) {
        String[] strArr = friendComparator.suffixItems;
        Intrinsics.checkNotNull(friend);
        return Integer.valueOf(ArraysKt.indexOf(strArr, friend.getSuffix()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable compare$lambda$4(Friend friend) {
        Intrinsics.checkNotNull(friend);
        return friend.getXid();
    }

    @Override // java.util.Comparator
    public int compare(@Nullable Friend left, @Nullable Friend right) {
        if (left == null && right == null) {
            return 0;
        }
        if (left != null && right == null) {
            return 1;
        }
        if (right == null || left != null) {
            return ComparisonsKt.compareValuesBy(left, right, new Function1[]{new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.model.a
                public final Object invoke(Object obj) {
                    return FriendComparator.compare$lambda$0((Friend) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.model.b
                public final Object invoke(Object obj) {
                    return FriendComparator.compare$lambda$1((Friend) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.model.c
                public final Object invoke(Object obj) {
                    return FriendComparator.compare$lambda$2((Friend) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.model.d
                public final Object invoke(Object obj) {
                    return FriendComparator.compare$lambda$3(this.a, (Friend) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.model.e
                public final Object invoke(Object obj) {
                    return FriendComparator.compare$lambda$4((Friend) obj);
                }
            }});
        }
        return -1;
    }
}
