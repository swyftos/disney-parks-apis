package com.disney.wdpro.service.authentication;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.i18n.DisneyLocale;
import com.disney.wdpro.httpclient.Constants;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.UserDataProvider;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.CompactProfile;
import com.disney.wdpro.service.model.GuestError;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.util.URLUtils;
import java.io.IOException;
import java.util.EnumSet;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UserMinimumProfileProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J&\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019H\u0002J2\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u0016\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u0018\u0010%\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J \u0010&\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/disney/wdpro/service/authentication/UserMinimumProfileProvider;", "Lcom/disney/wdpro/httpclient/authentication/UserDataProvider;", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "httpApiClient", "Lcom/disney/wdpro/httpclient/HttpApiClient;", "profileEnvironment", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "disneyLocale", "Lcom/disney/wdpro/commons/i18n/DisneyLocale;", "accountManager", "Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "userDataStorage", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "(Lcom/disney/wdpro/httpclient/HttpApiClient;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/commons/i18n/DisneyLocale;Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;)V", "fetchAvatar", "Lcom/disney/wdpro/service/model/Avatar;", "characterVal", "", "authToken", "fetchCompactProfile", "Lcom/disney/wdpro/service/model/CompactProfile;", "swid", "jwtTokenNames", "", "getUserMinimumProfile", "baseProfile", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "xid", "avatar", "compactAffiliationSummary", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "postAffiliationsAnalytic", "", "affiliations", "provideUserData", "refreshJwtToken", "accessToken", "jwtTokenName", "Companion", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nUserMinimumProfileProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserMinimumProfileProvider.kt\ncom/disney/wdpro/service/authentication/UserMinimumProfileProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
public final class UserMinimumProfileProvider implements UserDataProvider<UserMinimumProfile> {
    private final DisneyAccountManager accountManager;
    private final AnalyticsHelper analyticsHelper;
    private final DisneyLocale disneyLocale;
    private final HttpApiClient httpApiClient;
    private final ProfileEnvironment profileEnvironment;
    private final UserDataStorage userDataStorage;

    @Inject
    public UserMinimumProfileProvider(HttpApiClient httpApiClient, ProfileEnvironment profileEnvironment, DisneyLocale disneyLocale, DisneyAccountManager disneyAccountManager, AnalyticsHelper analyticsHelper, UserDataStorage userDataStorage) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(disneyLocale, "disneyLocale");
        Intrinsics.checkNotNullParameter(disneyAccountManager, "accountManager");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        this.httpApiClient = httpApiClient;
        this.profileEnvironment = profileEnvironment;
        this.disneyLocale = disneyLocale;
        this.accountManager = disneyAccountManager;
        this.analyticsHelper = analyticsHelper;
        this.userDataStorage = userDataStorage;
    }

    /* JADX INFO: renamed from: provideUserData, reason: merged with bridge method [inline-methods] */
    public UserMinimumProfile m1160provideUserData(UserBaseProfile baseProfile, String authToken) throws IOException {
        Object data;
        String characterVal;
        Intrinsics.checkNotNullParameter(baseProfile, "baseProfile");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        String swid = baseProfile.getSwid();
        Intrinsics.checkNotNullExpressionValue(swid, "baseProfile.swid");
        CompactProfile compactProfileFetchCompactProfile = fetchCompactProfile(swid, authToken, CollectionsKt.listOf("async-messaging"));
        this.userDataStorage.storeCompactProfile(compactProfileFetchCompactProfile);
        postAffiliationsAnalytic(compactProfileFetchCompactProfile.getCompactAffiliationSummary());
        List<CompactProfile.Jwt> jwtEntries = compactProfileFetchCompactProfile.getJwtEntries();
        Intrinsics.checkNotNull(jwtEntries);
        for (CompactProfile.Jwt jwt : jwtEntries) {
            this.accountManager.setJwtToken(jwt.getKey(), jwt.getValue());
        }
        String xid = compactProfileFetchCompactProfile.getXid();
        if (xid == null || Intrinsics.areEqual(xid, "DUMMYXID-0000-0000-0000-000000000000")) {
            DisneyUser userData = this.accountManager.getUserData();
            xid = (userData == null || (data = userData.getData()) == null) ? null : ((UserMinimumProfile) data).getXid();
        }
        Avatar avatar = compactProfileFetchCompactProfile.getAvatar();
        if (avatar == null && (characterVal = baseProfile.getCharacterVal()) != null && characterVal.length() != 0) {
            String characterVal2 = baseProfile.getCharacterVal();
            Intrinsics.checkNotNullExpressionValue(characterVal2, "baseProfile.characterVal");
            avatar = fetchAvatar(characterVal2, authToken);
        }
        return getUserMinimumProfile(baseProfile, xid, avatar, compactProfileFetchCompactProfile.getCompactAffiliationSummary());
    }

    public String refreshJwtToken(String swid, String accessToken, String jwtTokenName) throws IOException {
        String value;
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(jwtTokenName, "jwtTokenName");
        this.userDataStorage.setSessionEvent(Constants.SessionEvent.REFRESH);
        List<CompactProfile.Jwt> jwtEntries = fetchCompactProfile(swid, accessToken, CollectionsKt.listOf(jwtTokenName)).getJwtEntries();
        Intrinsics.checkNotNull(jwtEntries);
        for (CompactProfile.Jwt jwt : jwtEntries) {
            if (Intrinsics.areEqual(jwt.getKey(), jwtTokenName)) {
                value = jwt.getValue();
                Intrinsics.checkNotNull(value);
                return value;
            }
        }
        value = null;
        Intrinsics.checkNotNull(value);
        return value;
    }

    private final CompactProfile fetchCompactProfile(String swid, String authToken, List<String> jwtTokenNames) throws IOException {
        HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder = this.httpApiClient.get(this.profileEnvironment.getProfileServiceBaseUrl(), CompactProfile.class).withHeader(AbstractCBLWebSocket.HEADER_AUTH, "BEARER " + authToken).appendEncodedPath("v4/guests").appendPath(swid).appendEncodedPath("profile-aggregated").withParam("site", URLUtils.getSiteParamValue(this.profileEnvironment.getSite())).withParam("generateJwt", CollectionsKt.joinToString$default(jwtTokenNames, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).withErrorPayload(GuestError.class).acceptsJson().withResponseDecoder(new Decoder.GsonDecoder());
        Enum sessionEvent = this.userDataStorage.getSessionEvent();
        Enum r12 = Constants.SessionEvent.GENERIC;
        if (sessionEvent == r12) {
            sessionEvent = null;
        }
        if (sessionEvent != null) {
            requestBuilderWithResponseDecoder.withParam("sessionEvent", sessionEvent.name());
            this.userDataStorage.setSessionEvent(r12);
        }
        Object payload = requestBuilderWithResponseDecoder.execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "request.execute().payload");
        return (CompactProfile) payload;
    }

    private final Avatar fetchAvatar(String characterVal, String authToken) throws IOException {
        Object payload = this.httpApiClient.get(this.profileEnvironment.getServiceBaseUrl(), Avatar.class).withHeader(AbstractCBLWebSocket.HEADER_AUTH, "BEARER " + authToken).appendEncodedPath("facility-service/avatars").appendEncodedPath(characterVal).withParam("region", this.disneyLocale.getRegion()).acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "httpApiClient.get(profil…te()\n            .payload");
        return (Avatar) payload;
    }

    private final UserMinimumProfile getUserMinimumProfile(UserBaseProfile baseProfile, String xid, Avatar avatar, EnumSet<Affiliations.Affiliation.AffiliationType> compactAffiliationSummary) {
        return ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) new UserMinimumProfile.Builder().swid(baseProfile.getSwid())).xid(xid).title(baseProfile.getTitle())).firstName(baseProfile.getFirstName())).middleName(baseProfile.getMiddleName())).lastName(baseProfile.getLastName())).suffix(baseProfile.getSuffix())).adult(baseProfile.isAdult())).characterVal(baseProfile.getCharacterVal())).avatar(avatar).compactAffiliationsSubtypes(compactAffiliationSummary).build();
    }

    private final void postAffiliationsAnalytic(EnumSet<Affiliations.Affiliation.AffiliationType> affiliations) {
        this.analyticsHelper.trackAction("Affiliations", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "Global"), TuplesKt.to("affiliations", CollectionsKt.joinToString$default(affiliations, ",", "[", "]", 0, (CharSequence) null, new Function1<Affiliations.Affiliation.AffiliationType, CharSequence>() { // from class: com.disney.wdpro.service.authentication.UserMinimumProfileProvider$postAffiliationsAnalytic$context$1
            public final CharSequence invoke(Affiliations.Affiliation.AffiliationType affiliationType) {
                return affiliationType.getValue() + "[" + CollectionsKt.joinToString$default(affiliationType.getSubtypes(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Affiliations.Affiliation.AffiliationSubtype, CharSequence>() { // from class: com.disney.wdpro.service.authentication.UserMinimumProfileProvider$postAffiliationsAnalytic$context$1.1
                    public final CharSequence invoke(Affiliations.Affiliation.AffiliationSubtype affiliationSubtype) {
                        Intrinsics.checkNotNullParameter(affiliationSubtype, "it");
                        return affiliationSubtype.getValue();
                    }
                }, 30, (Object) null) + "]";
            }
        }, 24, (Object) null))}));
    }
}
