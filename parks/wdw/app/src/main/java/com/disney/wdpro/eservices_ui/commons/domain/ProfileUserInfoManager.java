package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyAccommodation;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0017\u0018\u0000 <2\u00020\u0001:\u0001<B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ<\u0010\u0012\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u000b2#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u00000\fH\u0012¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010-\u001a\u0004\u0018\u00010\u001c2\b\u0010,\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0006\u00100R\u0014\u0010\b\u001a\u00020\u00078\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\b\u00101R\u0014\u00102\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010$R\u0016\u00106\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010$R\u0016\u00108\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010$R\u0016\u0010:\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010$R\u0014\u0010;\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00103¨\u0006="}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lim0/a;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lim0/a;Lcom/disney/wdpro/analytics/o;)V", "T", "Lkotlin/Function1;", "Lcom/disney/wdpro/service/model/Profile;", "Lkotlin/ParameterName;", "name", ProfileUserInfoManager.PROFILE, "getVal", "getProfile", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "field", "errorMsg", "exceptionMsg", "", "trackProfileError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileUserInfoManager.PROFILE_FIELD_XID, "", "isCurrentUser", "(Ljava/lang/String;)Z", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getAffiliations", "()Ljava/util/EnumSet;", "getAuthToken", "()Ljava/lang/String;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "isGuestManaged", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Z", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "isGuestManagedForDisneyResortItem", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;)Z", "disneyResortItem", "isGuestPartOfParty", "(Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;)Ljava/lang/Boolean;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lim0/a;", "Lcom/disney/wdpro/analytics/o;", "isLoggedInUserAdult", "()Z", "getXid", "getJwt", "jwt", "getEmail", ProfileUserInfoManager.PROFILE_FIELD_EMAIL, "getSwid", "swid", "isUserAuthenticated", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileUserInfoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileUserInfoManager.kt\ncom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,265:1\n1374#2:266\n1460#2,5:267\n1669#2,8:272\n1740#2,3:280\n1374#2:283\n1460#2,5:284\n1669#2,8:289\n1740#2,3:297\n*S KotlinDebug\n*F\n+ 1 ProfileUserInfoManager.kt\ncom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager\n*L\n217#1:266\n217#1:267,5\n217#1:272,8\n218#1:280,3\n225#1:283\n225#1:284,5\n225#1:289,8\n226#1:297,3\n*E\n"})
public class ProfileUserInfoManager {

    @NotNull
    private static final String BOOLEAN_PARSE = "Boolean";

    @NotNull
    private static final String ERROR_PROFILE = "Unable to get %s from profile";

    @NotNull
    private static final String ERROR_PROFILE_CAST = "The field %s is not a valid %v";

    @NotNull
    private static final String GUEST_TYPE_MANAGED = "managed";

    @NotNull
    private static final String PROFILE = "profile";

    @NotNull
    private static final String PROFILE_AFFILIATIONS = "affiliations";

    @NotNull
    private static final String PROFILE_FIELD = "profileField";

    @NotNull
    private static final String PROFILE_FIELD_EMAIL = "email";

    @NotNull
    private static final String PROFILE_FIELD_IS_ADULT = "isAdult";

    @NotNull
    private static final String PROFILE_FIELD_XID = "xid";

    @NotNull
    private static final String STRING_PARSE = "String";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final im0.a<ProfileManager> profileManager;

    @Inject
    public ProfileUserInfoManager(@NotNull AuthenticationManager authenticationManager, @NotNull im0.a<ProfileManager> aVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar, "profileManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.authenticationManager = authenticationManager;
        this.profileManager = aVar;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_email_$lambda$0(Profile profile) {
        Intrinsics.checkNotNullParameter(profile, "it");
        return profile.getEmail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean _get_isLoggedInUserAdult_$lambda$0(Profile profile) {
        Intrinsics.checkNotNullParameter(profile, "it");
        return Boolean.valueOf(profile.isAdult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_xid_$lambda$0(Profile profile) {
        Intrinsics.checkNotNullParameter(profile, "it");
        return profile.getXid();
    }

    private <T> Object getProfile(Function1<? super Profile, ? extends T> getVal) {
        if (getSwid() == null || !this.authenticationManager.isUserAuthenticated()) {
            return null;
        }
        return i.f((CoroutineContext) null, new ProfileUserInfoManager$getProfile$1$1(this, getVal, null), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String isCurrentUser$lambda$0(Profile profile) {
        Intrinsics.checkNotNullParameter(profile, "it");
        return profile.getXid();
    }

    private void trackProfileError(String field, String errorMsg, String exceptionMsg) {
        HashMap map = new HashMap();
        map.put(PROFILE_FIELD, field);
        map.put("swid", CommonNewRelicUtils.INSTANCE.isAValidAttribute(getSwid()));
        if (errorMsg == null) {
            errorMsg = "";
        }
        map.put("errorMessage", errorMsg);
        if (exceptionMsg == null) {
            exceptionMsg = "";
        }
        map.put(CommonNewRelicUtils.EXCEPTION_MSG, exceptionMsg);
        this.crashHelper.recordCustomEvent(CommonNewRelicUtils.CUSTOM_EVENT_TYPE, CommonNewRelicUtils.ERROR_EVENT_PROFILE, map);
    }

    static /* synthetic */ void trackProfileError$default(ProfileUserInfoManager profileUserInfoManager, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackProfileError");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        profileUserInfoManager.trackProfileError(str, str2, str3);
    }

    @Nullable
    public EnumSet<Affiliations.Affiliation.AffiliationType> getAffiliations() {
        String swid = getSwid();
        if (swid != null) {
            return (EnumSet) i.f((CoroutineContext) null, new ProfileUserInfoManager$getAffiliations$1$1(this, swid, null), 1, (Object) null);
        }
        return null;
    }

    @NotNull
    public String getAuthToken() {
        String authToken = this.authenticationManager.getAuthToken("com.disney.android.guest", getSwid(), false);
        return authToken == null ? "" : authToken;
    }

    @Nullable
    public String getEmail() {
        try {
            Object profile = getProfile(new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.domain.f
                public final Object invoke(Object obj) {
                    return ProfileUserInfoManager._get_email_$lambda$0((Profile) obj);
                }
            });
            if (!(profile == null ? true : profile instanceof String)) {
                trackProfileError$default(this, PROFILE_FIELD_EMAIL, StringsKt.replace$default(StringsKt.replace$default(ERROR_PROFILE_CAST, "%s", PROFILE_FIELD_EMAIL, false, 4, (Object) null), "%v", STRING_PARSE, false, 4, (Object) null), null, 4, null);
                return null;
            }
            if (profile == null) {
                trackProfileError$default(this, PROFILE_FIELD_EMAIL, StringsKt.replace$default(ERROR_PROFILE, "%s", PROFILE_FIELD_EMAIL, false, 4, (Object) null), null, 4, null);
            }
            return (String) profile;
        } catch (Exception e) {
            trackProfileError$default(this, PROFILE, null, e.getMessage(), 2, null);
            return null;
        }
    }

    @Nullable
    public String getJwt() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        String jwtToken = authenticationManager.getJwtToken("async-messaging");
        return jwtToken == null ? authenticationManager.refreshJwtToken("async-messaging") : jwtToken;
    }

    @Nullable
    public String getSwid() {
        return this.authenticationManager.getUserSwid();
    }

    @Nullable
    public String getXid() {
        try {
            Object profile = getProfile(new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.domain.h
                public final Object invoke(Object obj) {
                    return ProfileUserInfoManager._get_xid_$lambda$0((Profile) obj);
                }
            });
            if (!(profile == null ? true : profile instanceof String)) {
                trackProfileError$default(this, PROFILE_FIELD_XID, StringsKt.replace$default(StringsKt.replace$default(ERROR_PROFILE_CAST, "%s", PROFILE_FIELD_XID, false, 4, (Object) null), "%v", STRING_PARSE, false, 4, (Object) null), null, 4, null);
                return null;
            }
            if (profile == null) {
                trackProfileError$default(this, PROFILE_FIELD_XID, StringsKt.replace$default(ERROR_PROFILE, "%s", PROFILE_FIELD_XID, false, 4, (Object) null), null, 4, null);
            }
            return (String) profile;
        } catch (Exception e) {
            trackProfileError$default(this, PROFILE, null, e.getMessage(), 2, null);
            return null;
        }
    }

    public boolean isCurrentUser(@NotNull String xid) {
        Intrinsics.checkNotNullParameter(xid, PROFILE_FIELD_XID);
        try {
            Object profile = getProfile(new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.domain.e
                public final Object invoke(Object obj) {
                    return ProfileUserInfoManager.isCurrentUser$lambda$0((Profile) obj);
                }
            });
            if (!(profile == null ? true : profile instanceof String)) {
                trackProfileError$default(this, PROFILE_FIELD_XID, StringsKt.replace$default(StringsKt.replace$default(ERROR_PROFILE_CAST, "%s", PROFILE_FIELD_XID, false, 4, (Object) null), "%v", BOOLEAN_PARSE, false, 4, (Object) null), null, 4, null);
                return false;
            }
            if (profile != null) {
                return Intrinsics.areEqual(profile, xid);
            }
            trackProfileError$default(this, PROFILE_FIELD_XID, StringsKt.replace$default(ERROR_PROFILE, "%s", PROFILE_FIELD_XID, false, 4, (Object) null), null, 4, null);
            return false;
        } catch (Exception e) {
            trackProfileError$default(this, PROFILE, null, e.getMessage(), 2, null);
        }
    }

    public boolean isGuestManaged(@Nullable ResortItem resortItem) {
        List accommodations;
        if (resortItem == null || (accommodations = resortItem.getAccommodations()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = accommodations.iterator();
        while (it.hasNext()) {
            List list = ((Accommodation) it.next()).guests;
            Intrinsics.checkNotNullExpressionValue(list, CheckInServiceConstantsKt.PATH_GUESTS);
            CollectionsKt.addAll(arrayList, list);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((Guest) obj).getXid())) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.areEqual(((Guest) it2.next()).getGuestType(), GUEST_TYPE_MANAGED)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isGuestManagedForDisneyResortItem(@Nullable DisneyResortItem resortItem) {
        List<DisneyAccommodation> accommodations;
        if (resortItem == null || (accommodations = resortItem.getAccommodations()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = accommodations.iterator();
        while (it.hasNext()) {
            List<Guest> guests = ((DisneyAccommodation) it.next()).getGuests();
            if (guests == null) {
                guests = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList, guests);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((Guest) obj).getXid())) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.areEqual(((Guest) it2.next()).getGuestType(), GUEST_TYPE_MANAGED)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Nullable
    public Boolean isGuestPartOfParty(@Nullable DisneyResortItem disneyResortItem) {
        if (disneyResortItem != null) {
            return Boolean.valueOf(disneyResortItem.isGuestInParty(getXid()));
        }
        return null;
    }

    public boolean isLoggedInUserAdult() {
        try {
            Object profile = getProfile(new Function1() { // from class: com.disney.wdpro.eservices_ui.commons.domain.g
                public final Object invoke(Object obj) {
                    return ProfileUserInfoManager._get_isLoggedInUserAdult_$lambda$0((Profile) obj);
                }
            });
            if (profile instanceof Boolean) {
                return ((Boolean) profile).booleanValue();
            }
            if (profile == null) {
                trackProfileError$default(this, PROFILE_FIELD_IS_ADULT, StringsKt.replace$default(ERROR_PROFILE, "%s", PROFILE_FIELD_IS_ADULT, false, 4, (Object) null), null, 4, null);
                return false;
            }
            trackProfileError$default(this, PROFILE_FIELD_IS_ADULT, StringsKt.replace$default(StringsKt.replace$default(ERROR_PROFILE_CAST, "%s", PROFILE_FIELD_IS_ADULT, false, 4, (Object) null), "%v", BOOLEAN_PARSE, false, 4, (Object) null), null, 4, null);
            return false;
        } catch (Exception e) {
            trackProfileError$default(this, PROFILE, null, e.getMessage(), 2, null);
            return false;
        }
    }

    public boolean isUserAuthenticated() {
        return this.authenticationManager.isUserAuthenticated();
    }
}
