package com.disney.wdpro.service.authentication;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.httpclient.authentication.h;
import com.disney.wdpro.httpclient.authentication.model.DisneyUser;
import com.disney.wdpro.httpclient.authentication.n;
import com.disney.wdpro.httpclient.authentication.o;
import com.disney.wdpro.httpclient.g;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import com.disney.wdpro.service.business.APIConstants;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010$\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001a2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u00020'2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0011H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00102R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00103R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00104R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00105¨\u00067"}, d2 = {"Lcom/disney/wdpro/service/authentication/UserMinimumProfileProvider;", "Lcom/disney/wdpro/httpclient/authentication/n;", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "Lcom/disney/wdpro/httpclient/authentication/h;", "accountManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/o;", "userDataStorage", "<init>", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/httpclient/authentication/h;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/httpclient/authentication/o;)V", "", "swid", "authToken", "", "jwtTokenNames", "Lcom/disney/wdpro/service/model/CompactProfile;", "fetchCompactProfile", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/service/model/CompactProfile;", "characterVal", "Lcom/disney/wdpro/service/model/Avatar;", "fetchAvatar", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/service/model/Avatar;", "Lcom/disney/wdpro/httpclient/authentication/model/h;", "baseProfile", "xid", "avatar", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "compactAffiliationSummary", "getUserMinimumProfile", "(Lcom/disney/wdpro/httpclient/authentication/model/h;Ljava/lang/String;Lcom/disney/wdpro/service/model/Avatar;Ljava/util/EnumSet;)Lcom/disney/wdpro/service/model/UserMinimumProfile;", "affiliations", "", "postAffiliationsAnalytic", "(Ljava/util/EnumSet;)V", "provideUserData", "(Lcom/disney/wdpro/httpclient/authentication/model/h;Ljava/lang/String;)Lcom/disney/wdpro/service/model/UserMinimumProfile;", "accessToken", "jwtTokenName", "refreshJwtToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/httpclient/l;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/commons/i18n/a;", "Lcom/disney/wdpro/httpclient/authentication/h;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/httpclient/authentication/o;", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserMinimumProfileProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserMinimumProfileProvider.kt\ncom/disney/wdpro/service/authentication/UserMinimumProfileProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
public final class UserMinimumProfileProvider implements n<UserMinimumProfile> {

    @NotNull
    public static final String BEARER = "BEARER ";

    @NotNull
    public static final String DUMMY_XID = "DUMMYXID-0000-0000-0000-000000000000";

    @NotNull
    private final h accountManager;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final a disneyLocale;

    @NotNull
    private final l httpApiClient;

    @NotNull
    private final ProfileEnvironment profileEnvironment;

    @NotNull
    private final o userDataStorage;

    @Inject
    public UserMinimumProfileProvider(@NotNull l lVar, @NotNull ProfileEnvironment profileEnvironment, @NotNull a aVar, @NotNull h hVar, @NotNull k kVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(hVar, "accountManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "userDataStorage");
        this.httpApiClient = lVar;
        this.profileEnvironment = profileEnvironment;
        this.disneyLocale = aVar;
        this.accountManager = hVar;
        this.analyticsHelper = kVar;
        this.userDataStorage = oVar;
    }

    private final Avatar fetchAvatar(String characterVal, String authToken) throws IOException {
        Object objC = this.httpApiClient.g(this.profileEnvironment.getServiceBaseUrl(), Avatar.class).t("Authorization", BEARER + authToken).f("facility-service/avatars").f(characterVal).u(APIConstants.UrlParams.REGION, this.disneyLocale.c()).d().y(new com.disney.wdpro.httpclient.h.a()).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (Avatar) objC;
    }

    private final CompactProfile fetchCompactProfile(String swid, String authToken, List<String> jwtTokenNames) throws IOException {
        l.d dVarY = this.httpApiClient.g(this.profileEnvironment.getProfileServiceBaseUrl(), CompactProfile.class).t("Authorization", BEARER + authToken).f("v4/guests").g(swid).f("profile-aggregated").u(APIConstants.UrlParams.SITE, URLUtils.getSiteParamValue(this.profileEnvironment.getSite())).u("generateJwt", CollectionsKt.joinToString$default(jwtTokenNames, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).r(GuestError.class).d().y(new com.disney.wdpro.httpclient.h.a());
        Enum enumI = this.userDataStorage.i();
        Enum r12 = g.GENERIC;
        if (enumI == r12) {
            enumI = null;
        }
        if (enumI != null) {
            dVarY.u("sessionEvent", enumI.name());
            this.userDataStorage.d(r12);
        }
        Object objC = dVarY.i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (CompactProfile) objC;
    }

    private final UserMinimumProfile getUserMinimumProfile(com.disney.wdpro.httpclient.authentication.model.h baseProfile, String xid, Avatar avatar, EnumSet<Affiliations.Affiliation.AffiliationType> compactAffiliationSummary) {
        return ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) ((UserMinimumProfile.Builder) new UserMinimumProfile.Builder().swid(baseProfile.getSwid())).xid(xid).title(baseProfile.getTitle())).firstName(baseProfile.getFirstName())).middleName(baseProfile.getMiddleName())).lastName(baseProfile.getLastName())).suffix(baseProfile.getSuffix())).adult(baseProfile.isAdult())).characterVal(baseProfile.getCharacterVal())).avatar(avatar).compactAffiliationsSubtypes(compactAffiliationSummary).build();
    }

    private final void postAffiliationsAnalytic(EnumSet<Affiliations.Affiliation.AffiliationType> affiliations) {
        this.analyticsHelper.b("Affiliations", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", APIConstants.Analytics.LINK_CATEGORY_GLOBAL), TuplesKt.to("affiliations", CollectionsKt.joinToString$default(affiliations, ",", "[", "]", 0, (CharSequence) null, new Function1() { // from class: d70.b
            public final Object invoke(Object obj) {
                return UserMinimumProfileProvider.postAffiliationsAnalytic$lambda$0((Affiliations.Affiliation.AffiliationType) obj);
            }
        }, 24, (Object) null))}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence postAffiliationsAnalytic$lambda$0(Affiliations.Affiliation.AffiliationType affiliationType) {
        return affiliationType.getValue() + "[" + CollectionsKt.joinToString$default(affiliationType.getSubtypes(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: d70.a
            public final Object invoke(Object obj) {
                return UserMinimumProfileProvider.postAffiliationsAnalytic$lambda$0$0((Affiliations.Affiliation.AffiliationSubtype) obj);
            }
        }, 30, (Object) null) + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence postAffiliationsAnalytic$lambda$0$0(Affiliations.Affiliation.AffiliationSubtype affiliationSubtype) {
        Intrinsics.checkNotNullParameter(affiliationSubtype, "it");
        return affiliationSubtype.getValue();
    }

    @NotNull
    public String refreshJwtToken(@NotNull String swid, @NotNull String accessToken, @NotNull String jwtTokenName) throws IOException {
        String value;
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(jwtTokenName, "jwtTokenName");
        this.userDataStorage.d(g.REFRESH);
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

    @NotNull
    /* JADX INFO: renamed from: provideUserData, reason: merged with bridge method [inline-methods] */
    public UserMinimumProfile m46provideUserData(@NotNull com.disney.wdpro.httpclient.authentication.model.h baseProfile, @NotNull String authToken) throws IOException {
        Object objA;
        String characterVal;
        Intrinsics.checkNotNullParameter(baseProfile, "baseProfile");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        CompactProfile compactProfileFetchCompactProfile = fetchCompactProfile(baseProfile.getSwid(), authToken, CollectionsKt.listOf("async-messaging"));
        this.userDataStorage.g(compactProfileFetchCompactProfile);
        postAffiliationsAnalytic(compactProfileFetchCompactProfile.getCompactAffiliationSummary());
        List<CompactProfile.Jwt> jwtEntries = compactProfileFetchCompactProfile.getJwtEntries();
        Intrinsics.checkNotNull(jwtEntries);
        for (CompactProfile.Jwt jwt : jwtEntries) {
            this.accountManager.n(jwt.getKey(), jwt.getValue());
        }
        String xid = compactProfileFetchCompactProfile.getXid();
        if (xid == null || Intrinsics.areEqual(xid, DUMMY_XID)) {
            DisneyUser disneyUserF = this.accountManager.f();
            xid = (disneyUserF == null || (objA = disneyUserF.a()) == null) ? null : ((UserMinimumProfile) objA).getXid();
        }
        Avatar avatar = compactProfileFetchCompactProfile.getAvatar();
        if (avatar == null && (characterVal = baseProfile.getCharacterVal()) != null && characterVal.length() != 0) {
            String characterVal2 = baseProfile.getCharacterVal();
            Intrinsics.checkNotNull(characterVal2);
            avatar = fetchAvatar(characterVal2, authToken);
        }
        return getUserMinimumProfile(baseProfile, xid, avatar, compactProfileFetchCompactProfile.getCompactAffiliationSummary());
    }
}
