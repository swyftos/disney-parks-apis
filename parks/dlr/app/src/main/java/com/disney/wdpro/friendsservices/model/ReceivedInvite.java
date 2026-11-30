package com.disney.wdpro.friendsservices.model;

import com.disney.wdpro.commons.x;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/ReceivedInvite;", "Lcom/disney/wdpro/friendsservices/model/Invite;", "Lorg/json/JSONObject;", "json", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lorg/json/JSONObject;Lcom/disney/wdpro/commons/x;)V", "Companion", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReceivedInvite extends Invite {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/ReceivedInvite$Companion;", StringUtils.EMPTY, "<init>", "()V", "Lorg/json/JSONArray;", "invites", "Lcom/disney/wdpro/commons/x;", "time", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/Invite;", "invitesFromJson", "(Lorg/json/JSONArray;Lcom/disney/wdpro/commons/x;)Ljava/util/List;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final List<Invite> invitesFromJson(@NotNull JSONArray invites, @NotNull x time) {
            Intrinsics.checkNotNullParameter(invites, "invites");
            Intrinsics.checkNotNullParameter(time, "time");
            ArrayList arrayList = new ArrayList();
            int length = invites.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(new ReceivedInvite(invites.optJSONObject(i), time));
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReceivedInvite(@Nullable JSONObject jSONObject, @NotNull x xVar) {
        super(jSONObject, xVar);
        Intrinsics.checkNotNullParameter(xVar, "time");
    }

    @JvmStatic
    @NotNull
    public static final List<Invite> invitesFromJson(@NotNull JSONArray jSONArray, @NotNull x xVar) {
        return INSTANCE.invitesFromJson(jSONArray, xVar);
    }
}
