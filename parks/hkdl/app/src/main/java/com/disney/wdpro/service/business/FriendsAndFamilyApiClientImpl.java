package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.fnf.Friend;
import com.disney.wdpro.service.model.fnf.FriendCreationReqBody;
import com.disney.wdpro.service.model.fnf.Friends;
import com.disney.wdpro.service.util.URLUtils;
import com.disney.wdpro.virtualqueue.service.VirtualQueueConstants;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/service/business/FriendsAndFamilyApiClientImpl;", "Lcom/disney/wdpro/service/business/FriendsAndFamilyApiClient;", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "environment", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/service/model/ProfileEnvironment;)V", "", "swid", "Lcom/disney/wdpro/service/model/fnf/Friend;", "newFriend", "", "createManagedGuest", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/fnf/Friend;)Z", "guestIdType", "guestId", "", "retrieveManagedGuests", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "groupClassificationType", "retrieveGuests", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FriendsAndFamilyApiClientImpl implements FriendsAndFamilyApiClient {
    public static final String FRIENDS_EXPAND_PARAM = "friends(.invite),friends(.(self,parentGuestProfile,wdproAvatar))";
    public static final String FRIENDS_FIELDS_PARAM = "friends(.(errors,title,firstName,middleName,lastName,suffix,dateOfBirth,age,ageGroup,gender,guestType,guestIdentifiers,links(wdproAvatar,self)))";
    private static final String PARAM_GROUP_CLASSIFICATION = "group-classification-code";
    private static final String PARAM_GUEST_ID_TYPE = "guest-id-type";
    private static final String PARAM_GUEST_ID_VALUE = "guest-id-value";
    private static final String PARAM_GUEST_LOCATORS = "guest-locators";
    private static final String PARAM_ITEM_LIMIT = "item-limit";
    public static final String SEG_FRIENDS = "friends";
    public static final String SEG_GUEST = "guest";
    private final ProfileEnvironment environment;
    private final y httpApiClient;

    @Inject
    public FriendsAndFamilyApiClientImpl(y yVar, ProfileEnvironment profileEnvironment) {
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(profileEnvironment, "environment");
        this.httpApiClient = yVar;
        this.environment = profileEnvironment;
    }

    @Override // com.disney.wdpro.service.business.FriendsAndFamilyApiClient
    public boolean createManagedGuest(String swid, Friend newFriend) throws IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(newFriend, "newFriend");
        l.d dVarF = y.a.d(this.httpApiClient.d(this.environment.getGamAssemblyServiceUrl(), Void.class), (List) null, 1, (Object) null).f(SEG_GUEST);
        String strUrlEncode = URLUtils.urlEncode(swid);
        StringBuilder sb = new StringBuilder();
        sb.append(PaymentApiClientImpl.PARAMETER_SWID);
        sb.append(strUrlEncode);
        return dVarF.f(sb.toString()).f("managed-guests").t(VirtualQueueConstants.Header.CACHE_CONTROL_KEY, VirtualQueueConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).p(new FriendCreationReqBody(newFriend)).d().m().i().d() == 201;
    }

    @Override // com.disney.wdpro.service.business.FriendsAndFamilyApiClient
    public List<Friend> retrieveGuests(String guestIdType, String guestId, String groupClassificationType) throws IOException {
        Intrinsics.checkNotNullParameter(guestIdType, "guestIdType");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        j0.c cVarB = j0.p(this.environment.getGamAssemblyServiceUrl()).b();
        cVarB.b(SEG_FRIENDS);
        cVarB.c("guest-id-type", guestIdType);
        cVarB.c("guest-id-value", guestId);
        cVarB.c("item-limit", "99999");
        if (groupClassificationType != null) {
            cVarB.c(PARAM_GROUP_CLASSIFICATION, groupClassificationType);
        }
        String string = cVarB.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return ((Friends) y.a.d(this.httpApiClient.c(this.environment.getApimExpandServiceUrl(), Friends.class), (List) null, 1, (Object) null).f(APIConstants.UrlParams.EXPAND).u("url", string).u(APIConstants.UrlParams.EXPAND, FRIENDS_EXPAND_PARAM).u(APIConstants.UrlParams.FIELDS, FRIENDS_FIELDS_PARAM).u(APIConstants.UrlParams.IGNORE_MISSING_LINKS, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE).t(VirtualQueueConstants.Header.CACHE_CONTROL_KEY, VirtualQueueConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).x(new com.disney.wdpro.httpclient.h.a()).d().m().i().c()).getFriends();
    }

    @Override // com.disney.wdpro.service.business.FriendsAndFamilyApiClient
    public List<Friend> retrieveManagedGuests(String guestIdType, String guestId) throws IOException {
        Intrinsics.checkNotNullParameter(guestIdType, "guestIdType");
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        return retrieveGuests(guestIdType, guestId, null);
    }
}
