package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.family_and_friends_ui.di.DeepLinkFamilyAndFriends;
import com.google.common.base.t;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/GuestIdentifier;", "Ljava/io/Serializable;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getValue", "setValue", "GuestIdentifierPredicate", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestIdentifier implements Serializable {

    @NotNull
    public static final String ID_TYPE_CHILD_SWID = "child-swid";

    @NotNull
    public static final String ID_TYPE_GUID = "guid";

    @NotNull
    public static final String ID_TYPE_GXP_LINK = "gxp-link-id";

    @NotNull
    public static final String ID_TYPE_PERNR = "pernr";

    @NotNull
    public static final String ID_TYPE_SWID = "swid";

    @NotNull
    public static final String ID_TYPE_XID = "xid";

    @Nullable
    private String type;

    @Nullable
    private String value;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/GuestIdentifier$GuestIdentifierPredicate;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/friendsservices/model/GuestIdentifier;", "", DeepLinkFamilyAndFriends.GUEST_ID_TYPE, "<init>", "(Ljava/lang/String;)V", "guestIdentifier", "", "apply", "(Lcom/disney/wdpro/friendsservices/model/GuestIdentifier;)Z", "Ljava/lang/String;", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GuestIdentifierPredicate implements t<GuestIdentifier> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String guestIdType;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/GuestIdentifier$GuestIdentifierPredicate$Companion;", "", "<init>", "()V", "getPernrPredicate", "Lcom/disney/wdpro/friendsservices/model/GuestIdentifier$GuestIdentifierPredicate;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            public final GuestIdentifierPredicate getPernrPredicate() {
                return new GuestIdentifierPredicate(GuestIdentifier.ID_TYPE_PERNR);
            }

            private Companion() {
            }
        }

        public GuestIdentifierPredicate(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, DeepLinkFamilyAndFriends.GUEST_ID_TYPE);
            this.guestIdType = str;
        }

        @JvmStatic
        @NotNull
        public static final GuestIdentifierPredicate getPernrPredicate() {
            return INSTANCE.getPernrPredicate();
        }

        public boolean apply(@Nullable GuestIdentifier guestIdentifier) {
            Intrinsics.checkNotNull(guestIdentifier);
            return StringsKt.equals(guestIdentifier.getType(), this.guestIdType, true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GuestIdentifier() {
        String str = null;
        this(str, str, 3, str);
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    public final void setValue(@Nullable String str) {
        this.value = str;
    }

    public GuestIdentifier(@Nullable String str, @Nullable String str2) {
        this.type = str;
        this.value = str2;
    }

    public /* synthetic */ GuestIdentifier(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
