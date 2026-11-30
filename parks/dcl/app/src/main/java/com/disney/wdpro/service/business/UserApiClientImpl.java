package com.disney.wdpro.service.business;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.i18n.DisneyLocale;
import com.disney.wdpro.httpclient.Constants$SessionEvent;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.service.model.AffiliationSummaryCompactResponse;
import com.disney.wdpro.service.model.AffiliationSummaryCompactResponseDeserializer;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.AvatarEntries;
import com.disney.wdpro.service.model.CompactProfile;
import com.disney.wdpro.service.model.GuestError;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.util.StringUtils;
import com.disney.wdpro.service.util.URLUtils;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.common.collect.Sets;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.twilio.voice.EventKeys;
import java.io.IOException;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jivesoftware.smackx.hints.element.NoStoreHint;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserApiClientImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 H2\u00020\u0001:\u0002HIBQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u0017\u001a\n\u0012\u0002\b\u00030\u0016R\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010 \u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\u00182\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0001H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020)2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b*\u0010+J#\u0010*\u001a\u00020)2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010,\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b*\u0010-J)\u00100\u001a\b\u0012\u0004\u0012\u00020/0.2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010,\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b0\u00101J)\u00102\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001dH\u0016¢\u0006\u0004\b2\u0010!J\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\b\u0012\u0004\u0012\u0002060.2\b\u00105\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u001bH\u0016¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010AR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010BR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010CR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lcom/disney/wdpro/service/business/UserApiClientImpl;", "Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "httpApiClient", "Lcom/disney/wdpro/httpclient/HttpApiClient;", "httpClient", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "Lcom/disney/wdpro/commons/Time;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "authConfig", "Lcom/disney/wdpro/commons/i18n/DisneyLocale;", "disneyLocale", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "userDataStorage", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/httpclient/HttpApiClient;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/httpclient/authentication/AuthConfig;Lcom/disney/wdpro/commons/i18n/DisneyLocale;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;)V", "Lcom/disney/wdpro/httpclient/HttpApiClient$RequestBuilder;", "requestBuilder", "", "addOneViewEnvHeaderToRequest", "(Lcom/disney/wdpro/httpclient/HttpApiClient$RequestBuilder;)V", "", "swid", "", "jwt", "Lcom/disney/wdpro/service/model/CompactProfile;", "fetchCompactProfile", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/service/model/CompactProfile;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", AnalyticsConstants.AFFILIATIONS, "postAffiliationsAnalytic", "(Ljava/util/EnumSet;)V", "noCache", "()Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/service/model/Affiliations;", "getAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Affiliations;", "site", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/service/model/Affiliations;", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "getManagedGuestsAffiliations", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "getCompactProfile", "getAffiliationsSummaryCompact", "(Ljava/lang/String;)Ljava/util/EnumSet;", "destination", "Lcom/disney/wdpro/service/model/Avatar;", "getAllAvatars", "(Ljava/lang/String;)Ljava/util/List;", "avatarId", "updateAvatar", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "Lcom/disney/wdpro/httpclient/HttpApiClient;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/commons/Time;", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "Lcom/disney/wdpro/commons/i18n/DisneyLocale;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "Lcom/disney/wdpro/httpclient/Decoder$GsonDecoder;", "affiliationSummaryCompactResponseDecoder", "Lcom/disney/wdpro/httpclient/Decoder$GsonDecoder;", "Companion", "ManagedGuestAffiliations", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nUserApiClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserApiClientImpl.kt\ncom/disney/wdpro/service/business/UserApiClientImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,651:1\n1#2:652\n1549#3:653\n1620#3,3:654\n1855#3,2:657\n*S KotlinDebug\n*F\n+ 1 UserApiClientImpl.kt\ncom/disney/wdpro/service/business/UserApiClientImpl\n*L\n360#1:653\n360#1:654,3\n364#1:657,2\n*E\n"})
public final class UserApiClientImpl implements UserApiClient {
    private final Decoder.GsonDecoder affiliationSummaryCompactResponseDecoder;
    private final AnalyticsHelper analyticsHelper;
    private final AuthConfig authConfig;
    private final AuthenticationManager authenticationManager;
    private final DisneyLocale disneyLocale;
    private final ProfileEnvironment environment;
    private final OAuthApiClient httpApiClient;
    private final HttpApiClient httpClient;
    private final Time time;
    private final UserDataStorage userDataStorage;

    @Inject
    public UserApiClientImpl(OAuthApiClient httpApiClient, HttpApiClient httpClient, ProfileEnvironment environment, Time time, AuthConfig authConfig, DisneyLocale disneyLocale, AuthenticationManager authenticationManager, AnalyticsHelper analyticsHelper, UserDataStorage userDataStorage) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(authConfig, "authConfig");
        Intrinsics.checkNotNullParameter(disneyLocale, "disneyLocale");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        this.httpApiClient = httpApiClient;
        this.httpClient = httpClient;
        this.environment = environment;
        this.time = time;
        this.authConfig = authConfig;
        this.disneyLocale = disneyLocale;
        this.authenticationManager = authenticationManager;
        this.analyticsHelper = analyticsHelper;
        this.userDataStorage = userDataStorage;
        Decoder.GsonDecoder gsonDecoder = new Decoder.GsonDecoder();
        this.affiliationSummaryCompactResponseDecoder = gsonDecoder;
        gsonDecoder.getBuilder().registerTypeAdapter(AffiliationSummaryCompactResponse.class, new AffiliationSummaryCompactResponseDeserializer());
    }

    /* JADX INFO: compiled from: UserApiClientImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0004\u0018\u00002\u00020\u0001R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/service/business/UserApiClientImpl$ManagedGuestAffiliations;", "", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "entries", "Ljava/util/List;", "getEntries", "()Ljava/util/List;", "setEntries", "(Ljava/util/List;)V", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ManagedGuestAffiliations {
        private List<ManagedGuestAffiliation> entries;

        public final List<ManagedGuestAffiliation> getEntries() {
            return this.entries;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public UserApiClient noCache() {
        throw new UnsupportedOperationException("Illegal use of method!");
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    public Affiliations getAffiliations(String swid) throws IOException {
        return getAffiliations(swid, "ALL");
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    public Affiliations getAffiliations(String swid, String site) throws IOException {
        HttpApiClient.RequestBuilder<?> it = this.httpApiClient.get(this.environment.getProfileServiceBaseUrl(), Affiliations.class).withGuestAuthentication().appendEncodedPath("v4/guests").appendPath(swid).appendEncodedPath(AnalyticsConstants.AFFILIATIONS).withParam("includeDisneyStreaming", "true").withParam("site", URLUtils.getSiteParamValue(site));
        Intrinsics.checkNotNullExpressionValue(it, "it");
        addOneViewEnvHeaderToRequest(it);
        Object payload = it.withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "httpApiClient.get(enviro…       .execute().payload");
        return (Affiliations) payload;
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    public List<ManagedGuestAffiliation> getManagedGuestsAffiliations(String swid, String site) throws IOException {
        HttpApiClient.RequestBuilder<?> it = this.httpApiClient.get(this.environment.getProfileServiceBaseUrl(), ManagedGuestAffiliations.class).withGuestAuthentication().appendEncodedPath("v4/guests").withResponseDecoder(new Decoder.GsonDecoder()).appendPath(swid).appendEncodedPath("managed-guests/affiliations").withParam("site", URLUtils.getSiteParamValue(site)).acceptsJson().setJsonContentType();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        addOneViewEnvHeaderToRequest(it);
        List<ManagedGuestAffiliation> entries = ((ManagedGuestAffiliations) it.execute().getPayload()).getEntries();
        return entries == null ? CollectionsKt.emptyList() : entries;
    }

    private final void addOneViewEnvHeaderToRequest(HttpApiClient.RequestBuilder<?> requestBuilder) {
        String oneViewEnv = this.environment.getOneViewEnv();
        if (oneViewEnv != null) {
            requestBuilder.withHeader("X-Disney-Internal-Oneview-Env", oneViewEnv);
        }
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    public CompactProfile getCompactProfile(String swid, String[] jwt) throws IOException {
        return fetchCompactProfile(swid, jwt);
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    public EnumSet<Affiliations.Affiliation.AffiliationType> getAffiliationsSummaryCompact(String swid) throws IOException {
        EnumSet<Affiliations.Affiliation.AffiliationType> enumSetCopyOf;
        String str;
        Intrinsics.checkNotNullParameter(swid, "swid");
        AffiliationSummaryCompactResponse affiliationSummaryCompactResponse = (AffiliationSummaryCompactResponse) this.httpApiClient.get(this.environment.getProfileServiceBaseUrl(), AffiliationSummaryCompactResponse.class).withGuestAuthentication().appendEncodedPath("v4/guests").appendPath(swid).appendEncodedPath("affiliation-summary").withResponseDecoder(this.affiliationSummaryCompactResponseDecoder).withParam("compact", "true").withParam("site", URLUtils.getSiteParamValue(this.environment.getSite())).execute().getPayload();
        Set<Affiliations.Affiliation.AffiliationType> setComponent1 = affiliationSummaryCompactResponse.component1();
        Set<Affiliations.Affiliation.AffiliationWithSubtypes> setComponent2 = affiliationSummaryCompactResponse.component2();
        Set setNewHashSet = Sets.newHashSet();
        Intrinsics.checkNotNullExpressionValue(setNewHashSet, "newHashSet()");
        if (setComponent2 == null || setComponent2.isEmpty()) {
            Intrinsics.checkNotNull(setComponent1);
            setNewHashSet = CollectionsKt.toMutableSet(setComponent1);
            CollectionsKt.removeAll(setNewHashSet, new Function1<Affiliations.Affiliation.AffiliationType, Boolean>() { // from class: com.disney.wdpro.service.business.UserApiClientImpl.getAffiliationsSummaryCompact.1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Affiliations.Affiliation.AffiliationType affiliationType) {
                    return Boolean.valueOf(affiliationType == null);
                }
            });
        } else {
            Set<Affiliations.Affiliation.AffiliationWithSubtypes> mutableSet = CollectionsKt.toMutableSet(setComponent2);
            CollectionsKt.removeAll(mutableSet, new Function1<Affiliations.Affiliation.AffiliationWithSubtypes, Boolean>() { // from class: com.disney.wdpro.service.business.UserApiClientImpl$getAffiliationsSummaryCompact$2$1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Affiliations.Affiliation.AffiliationWithSubtypes affiliationWithSubtypes) {
                    return Boolean.valueOf(affiliationWithSubtypes == null);
                }
            });
            for (Affiliations.Affiliation.AffiliationWithSubtypes affiliationWithSubtypes : mutableSet) {
                Intrinsics.checkNotNull(affiliationWithSubtypes);
                if (affiliationWithSubtypes.getType() != null) {
                    Affiliations.Affiliation.AffiliationType type = affiliationWithSubtypes.getType();
                    Intrinsics.checkNotNull(type);
                    List<Affiliations.Affiliation.AffiliationSubtype> subtypes = affiliationWithSubtypes.getSubtypes();
                    Intrinsics.checkNotNull(subtypes);
                    type.setSubtypes(subtypes);
                    setNewHashSet.add(affiliationWithSubtypes.getType());
                }
            }
        }
        if (setNewHashSet.isEmpty()) {
            enumSetCopyOf = EnumSet.noneOf(Affiliations.Affiliation.AffiliationType.class);
            str = "noneOf(AffiliationType::class.java)";
        } else {
            enumSetCopyOf = EnumSet.copyOf((Collection) setNewHashSet);
            str = "copyOf(\n            affiliationTypes\n        )";
        }
        Intrinsics.checkNotNullExpressionValue(enumSetCopyOf, str);
        return enumSetCopyOf;
    }

    private final CompactProfile fetchCompactProfile(String swid, String[] jwt) throws IOException {
        HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder = this.httpApiClient.get(this.environment.getProfileServiceBaseUrl(), CompactProfile.class).withGuestAuthentication().withHeader("Cache-Control", NoStoreHint.ELEMENT).appendEncodedPath("v4/guests").appendPath(swid).appendEncodedPath("profile-aggregated").withParam("site", URLUtils.getSiteParamValue(this.environment.getSite())).withErrorPayload(GuestError.class).acceptsJson().withResponseDecoder(new Decoder.GsonDecoder());
        String strArrayToCSV = StringUtils.arrayToCSV(jwt);
        if (strArrayToCSV != null) {
            requestBuilderWithResponseDecoder.withParam("generateJwt", strArrayToCSV);
        }
        Constants$SessionEvent sessionEvent = this.userDataStorage.getSessionEvent();
        if (sessionEvent == Constants$SessionEvent.GENERIC) {
            sessionEvent = null;
        }
        if (sessionEvent != null) {
            requestBuilderWithResponseDecoder.withParam("sessionEvent", sessionEvent.name());
        }
        CompactProfile compactProfile = (CompactProfile) requestBuilderWithResponseDecoder.execute().getPayload();
        HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes = compactProfile.getCompactAffiliationsSubtypes();
        Intrinsics.checkNotNull(compactAffiliationsSubtypes);
        compactAffiliationsSubtypes.remove(null);
        compactProfile.getCompactAffiliationsSubtypes().forEach(new Consumer() { // from class: com.disney.wdpro.service.business.UserApiClientImpl$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                UserApiClientImpl.fetchCompactProfile$lambda$7((Affiliations.Affiliation.AffiliationWithSubtypes) obj);
            }
        });
        List<CompactProfile.Jwt> jwtEntries = compactProfile.getJwtEntries();
        Intrinsics.checkNotNull(jwtEntries);
        for (CompactProfile.Jwt jwt2 : jwtEntries) {
            this.authenticationManager.setJwtToken(jwt2.getKey(), jwt2.getValue());
        }
        postAffiliationsAnalytic(compactProfile.getCompactAffiliationSummary());
        Intrinsics.checkNotNullExpressionValue(compactProfile, "compactProfile");
        return compactProfile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchCompactProfile$lambda$7(Affiliations.Affiliation.AffiliationWithSubtypes affiliationWithSubtypes) {
        List<Affiliations.Affiliation.AffiliationSubtype> subtypes = affiliationWithSubtypes != null ? affiliationWithSubtypes.getSubtypes() : null;
        Intrinsics.checkNotNull(subtypes);
        final UserApiClientImpl$fetchCompactProfile$3$1 userApiClientImpl$fetchCompactProfile$3$1 = new Function1<Affiliations.Affiliation.AffiliationSubtype, Boolean>() { // from class: com.disney.wdpro.service.business.UserApiClientImpl$fetchCompactProfile$3$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Affiliations.Affiliation.AffiliationSubtype affiliationSubtype) {
                return Boolean.valueOf(Objects.isNull(affiliationSubtype));
            }
        };
        subtypes.removeIf(new Predicate() { // from class: com.disney.wdpro.service.business.UserApiClientImpl$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return UserApiClientImpl.fetchCompactProfile$lambda$7$lambda$6(userApiClientImpl$fetchCompactProfile$3$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fetchCompactProfile$lambda$7$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    public List<Avatar> getAllAvatars(String destination) throws IOException {
        return new AvatarEntries(((AvatarEntries) this.httpApiClient.get(this.environment.getServiceBaseUrl(), AvatarEntries.class).withPublicAuthentication().appendEncodedPath("explorer-service/public/finder/list/ancestor").appendEncodedPath(destination).withResponseDecoder(new Decoder.GsonDecoder()).withParam(EventKeys.REGION, this.disneyLocale.getRegion()).withParam(OnBoardMetricsAnalyticsConstants.FILTERS, "Avatar").withParam(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, "true").withParam("attributes", URLUtils.urlEncode("Avatar(media,descriptions)")).setJsonContentType().acceptsJson().execute().getPayload()).filterDefaultEmptyAvatars()).getEntries();
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    public void updateAvatar(String swid, String avatarId) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(avatarId, "avatarId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("avatarId", avatarId);
        jSONObject.put("favoriteCharacterId", avatarId);
        this.httpApiClient.post(this.environment.getProfileServiceBaseUrl(), Void.class).withGuestAuthentication().appendEncodedPath("v4/guests").appendPath(swid).appendEncodedPath("preference").withBody(JSONObjectInstrumentation.toString(jSONObject)).acceptsJson().setJsonContentType().execute();
    }

    private final void postAffiliationsAnalytic(EnumSet<Affiliations.Affiliation.AffiliationType> affiliations) {
        this.analyticsHelper.trackAction("Affiliations", MapsKt.toMap(MapsKt.mapOf(TuplesKt.to(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.LINK_CATEGORY_KEY, "Global"), TuplesKt.to(AnalyticsConstants.AFFILIATIONS, CollectionsKt.joinToString$default(affiliations, AnalyticsConstants.ANALYTICS_DELIMITER, "[", "]", 0, null, new Function1<Affiliations.Affiliation.AffiliationType, CharSequence>() { // from class: com.disney.wdpro.service.business.UserApiClientImpl$postAffiliationsAnalytic$context$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(Affiliations.Affiliation.AffiliationType affiliationType) {
                return affiliationType.getValue() + "[" + CollectionsKt.joinToString$default(affiliationType.getSubtypes(), AnalyticsConstants.ANALYTICS_DELIMITER, null, null, 0, null, new Function1<Affiliations.Affiliation.AffiliationSubtype, CharSequence>() { // from class: com.disney.wdpro.service.business.UserApiClientImpl$postAffiliationsAnalytic$context$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public final CharSequence invoke(Affiliations.Affiliation.AffiliationSubtype it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return it.getValue();
                    }
                }, 30, null) + "]";
            }
        }, 24, null)))));
    }
}
