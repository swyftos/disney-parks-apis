package com.disney.wdpro.service.business;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.httpclient.authentication.model.ServiceError;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.AffiliationSummaryCompactResponse;
import com.disney.wdpro.service.model.AffiliationSummaryCompactResponseDeserializer;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.AvatarEntries;
import com.disney.wdpro.service.model.CompactProfile;
import com.disney.wdpro.service.model.GuestAffiliations;
import com.disney.wdpro.service.model.GuestBody;
import com.disney.wdpro.service.model.GuestError;
import com.disney.wdpro.service.model.JWTResponse;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.NameParts;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.service.model.ProfileGuestBody;
import com.disney.wdpro.service.model.ProfileResponse;
import com.disney.wdpro.service.model.UserIdentification;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.model.avatar.CategorizedAvatarServiceResponse;
import com.disney.wdpro.service.util.StringUtils;
import com.disney.wdpro.service.util.URLUtils;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.w2;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0084\u00012\u00020\u0001:\u0004\u0085\u0001\u0084\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u0019\u001a\n\u0012\u0002\b\u00030\u0018R\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\"\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u001dH\u0002¢\u0006\u0004\b&\u0010'J-\u0010+\u001a\f\u0012\u0004\u0012\u00020*0\u0018R\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b+\u0010,J%\u00100\u001a\b\u0012\u0004\u0012\u00020.0-2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-H\u0002¢\u0006\u0004\b0\u00101J\u001b\u00103\u001a\u0004\u0018\u00010\u001d2\b\u00102\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\u00020\u001a2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001d0-H\u0002¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020\u001a2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001d0-H\u0002¢\u0006\u0004\b8\u00107J\u001d\u0010<\u001a\u00020\u001a2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:09H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0001H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0001H\u0016¢\u0006\u0004\b@\u0010?J\u0017\u0010B\u001a\u00020A2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010E\u001a\u00020D2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bE\u0010FJ#\u0010E\u001a\u00020D2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010G\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bE\u0010HJ#\u0010K\u001a\u00020J2\b\u0010I\u001a\u0004\u0018\u00010\u001d2\b\u0010G\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bK\u0010LJ)\u0010N\u001a\b\u0012\u0004\u0012\u00020M0-2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010G\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bN\u0010OJ\u0019\u0010Q\u001a\u00020P2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bQ\u0010RJ\u0019\u0010S\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bS\u0010TJ)\u0010S\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001fH\u0016¢\u0006\u0004\bS\u0010#J\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020:092\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bU\u0010VJ\u0015\u0010W\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bW\u0010XJ#\u0010[\u001a\u00020*2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b[\u0010\\J\u0015\u0010a\u001a\b\u0012\u0004\u0012\u00020^0]H\u0000¢\u0006\u0004\b_\u0010`J\u0015\u0010c\u001a\b\u0012\u0004\u0012\u00020.0]H\u0000¢\u0006\u0004\bb\u0010`J\u000f\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\be\u0010fJ\u0015\u0010g\u001a\b\u0012\u0004\u0012\u00020%0-H\u0016¢\u0006\u0004\bg\u0010hJ\u001f\u0010g\u001a\b\u0012\u0004\u0012\u00020%0-2\b\u0010i\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bg\u0010jJ\u001f\u0010k\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001dH\u0016¢\u0006\u0004\bk\u0010lJ'\u0010o\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020m0\u001fH\u0017¢\u0006\u0004\bo\u0010pJ\u000f\u0010r\u001a\u00020qH\u0016¢\u0006\u0004\br\u0010sR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010uR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010vR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010wR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010xR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010yR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010zR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010{R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010|R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010}R\u0015\u0010\u007f\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0017\u0010\u0083\u0001\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/disney/wdpro/service/business/UserApiClientImpl;", "Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/httpclient/x;", "httpApiClient", "Lcom/disney/wdpro/httpclient/l;", "httpClient", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "environment", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "authConfig", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "userDataStorage", "Lcom/disney/wdpro/service/business/AgeBandManager;", "ageBandManager", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthConfig;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;Lcom/disney/wdpro/service/business/AgeBandManager;)V", "Lcom/disney/wdpro/httpclient/l$d;", "requestBuilder", "", "addOneViewEnvHeaderToRequest", "(Lcom/disney/wdpro/httpclient/l$d;)V", "", "swid", "", "jwt", "Lcom/disney/wdpro/service/model/CompactProfile;", "fetchCompactProfile", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/service/model/CompactProfile;", APIConstants.JsonKeys.AVATAR_ID, "Lcom/disney/wdpro/service/model/Avatar;", "getAvatarFromFacility", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Avatar;", "Lcom/disney/wdpro/service/model/GuestBody;", "guestBody", "Lcom/disney/wdpro/service/model/ProfileResponse;", "getUpdateProfileBuilder", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/GuestBody;)Lcom/disney/wdpro/httpclient/l$d;", "", "Lcom/disney/wdpro/service/model/Address;", APIConstants.JsonKeys.ADDRESSES, "getAddressesForUnitedKingdomCountryCodeFixed", "(Ljava/util/List;)Ljava/util/List;", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "getProfileUnitedKingdomCountryCodeFixed", "(Ljava/lang/String;)Ljava/lang/String;", "inputNames", "checkIncrementalRegistrationUpdateKidException", "(Ljava/util/List;)V", "checkInvalidAddressException", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "affiliations", "postAffiliationsAnalytic", "(Ljava/util/EnumSet;)V", "noCache", "()Lcom/disney/wdpro/service/business/UserApiClient;", "preload", "Lcom/disney/wdpro/service/model/UserIdentification;", "getUserIds", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/UserIdentification;", "Lcom/disney/wdpro/service/model/Affiliations;", "getAffiliations", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Affiliations;", APIConstants.UrlParams.SITE, "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/service/model/Affiliations;", "xid", "Lcom/disney/wdpro/service/model/GuestAffiliations;", "getGuestAffiliations", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/service/model/GuestAffiliations;", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "getManagedGuestsAffiliations", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Profile;", "getCompactProfile", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/CompactProfile;", "getAffiliationsSummaryCompact", "(Ljava/lang/String;)Ljava/util/EnumSet;", "getCompleteProfile", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/ProfileResponse;", "Lcom/disney/wdpro/service/model/ProfileGuestBody;", "profileGuestBody", "updateProfile", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/ProfileGuestBody;)Lcom/disney/wdpro/service/model/ProfileResponse;", "Lcom/google/gson/JsonSerializer;", "Lcom/disney/wdpro/service/model/Phone;", "createPhoneJsonSerializer$profile_services_release", "()Lcom/google/gson/JsonSerializer;", "createPhoneJsonSerializer", "createAddressJsonSerializer$profile_services_release", "createAddressJsonSerializer", "Lcom/disney/wdpro/service/model/NameParts;", "getNameParts", "()Lcom/disney/wdpro/service/model/NameParts;", "getAllAvatars", "()Ljava/util/List;", "destination", "(Ljava/lang/String;)Ljava/util/List;", "updateAvatar", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;", APIConstants.UrlParams.JWT_CLAIMS, "getJWT", "(Ljava/lang/String;[Lcom/disney/wdpro/service/business/UserApiClient$JwtClaim;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/avatar/CategorizedAvatarServiceResponse;", "getAvatarTaxonomies", "()Lcom/disney/wdpro/service/model/avatar/CategorizedAvatarServiceResponse;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/httpclient/l;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "Lcom/disney/wdpro/commons/i18n/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/httpclient/authentication/UserDataStorage;", "Lcom/disney/wdpro/service/business/AgeBandManager;", "Lcom/disney/wdpro/httpclient/h$a;", "affiliationSummaryCompactResponseDecoder", "Lcom/disney/wdpro/httpclient/h$a;", "getFormattedLanguagePref", "()Ljava/lang/String;", "formattedLanguagePref", "Companion", "ManagedGuestAffiliations", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nUserApiClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserApiClientImpl.kt\ncom/disney/wdpro/service/business/UserApiClientImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,668:1\n1#2:669\n1563#3:670\n1634#3,3:671\n1869#3,2:674\n*S KotlinDebug\n*F\n+ 1 UserApiClientImpl.kt\ncom/disney/wdpro/service/business/UserApiClientImpl\n*L\n363#1:670\n363#1:671,3\n367#1:674,2\n*E\n"})
public final class UserApiClientImpl implements UserApiClient {

    @NotNull
    private static final String AVATARS_FIELD_PARAM = "entries(.(id,name,media(avatarMobileSquare(url),characterTransparent(url),characterBannerMobile(url),characterExtraSmall(url),characterCircle(url),avatarPopCircle(url))))";

    @NotNull
    public static final String CONVERSATION_ID_HEADER_KEY = "X-Conversation-ID";

    @NotNull
    public static final String CONVERSATION_ID_HEADER_VALUE = "TemporalConversationId";
    private static final int ERROR_BAD_REQUEST = 400;

    @NotNull
    private static final String INFORMATION_IS_ERROR = "INFORMATION_IS_ERROR";

    @NotNull
    private static final String INPUT_EMAIL_TYPE = "email";

    @NotNull
    private static final String INPUT_MOBILE_TYPE = "mobile";

    @NotNull
    public static final String INPUT_NAME_LOOKUP_VALUE = "lookupValue";

    @NotNull
    private static final String INVALID_VALUE_CODE = "INVALID_VALUE";

    @NotNull
    private static final String INVALID_VALUE_FILTHY_ERROR = "INVALID_VALUE_FILTHY";
    public static final int JWT_MAX_CLAIM = 3;
    public static final int JWT_MIN_CLAIM = 1;

    @NotNull
    public static final String LANG_PREF_FORMAT = "%s-%s";

    @NotNull
    public static final String PARAM_COUNTRY_CODE_KEY = "countryCode";

    @NotNull
    public static final String PARAM_COUNTRY_CODE_VAL = "US";

    @NotNull
    public static final String PARAM_EPC_ANDROID_DEFAULT_KEY = "epcAndroidDefault";

    @NotNull
    public static final String PARAM_EPC_ANDROID_DEFAULT_VALUE = "true";

    @NotNull
    public static final String PARAM_EPC_FEATURE_KEY = "feature";

    @NotNull
    public static final String PARAM_EPC_FEATURE_VAL = "epc-enabled";

    @NotNull
    public static final String PARAM_LANG_PREF_KEY = "langPref";

    @NotNull
    public static final String PARAM_LANG_PREF_VAL = "en-US";

    @NotNull
    private static final String SAME_ANSWER_ERROR_CODE = "SAME_ANSWER_FOR_MULTIPLE_QUES";

    @NotNull
    private static final String SAME_AS_OTHER_FIELDS = "SAME_AS_OTHER_FIELDS";

    @NotNull
    private static final String SHDR_FORMAT_ERROR_CODE = "FORMAT_ERROR";

    @NotNull
    public static final String USER_EXIST_ERROR_CODE = "INUSE_VALUE";

    @NotNull
    private static final String VALIDATE_ADDRESS_KEY = "validateAddress";

    @NotNull
    private static final String VALIDATE_ADDRESS_VALUE = "true";

    @NotNull
    private final com.disney.wdpro.httpclient.h.a affiliationSummaryCompactResponseDecoder;

    @NotNull
    private final AgeBandManager ageBandManager;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AuthConfig authConfig;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final com.disney.wdpro.commons.i18n.a disneyLocale;

    @NotNull
    private final ProfileEnvironment environment;

    @NotNull
    private final x httpApiClient;

    @NotNull
    private final l httpClient;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @NotNull
    private final UserDataStorage userDataStorage;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/business/UserApiClientImpl$ManagedGuestAffiliations;", "", "<init>", "(Lcom/disney/wdpro/service/business/UserApiClientImpl;)V", APIConstants.JsonKeys.ENTRIES, "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "getEntries", "()Ljava/util/List;", "setEntries", "(Ljava/util/List;)V", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ManagedGuestAffiliations {

        @Nullable
        private List<ManagedGuestAffiliation> entries;

        public ManagedGuestAffiliations() {
        }

        @Nullable
        public final List<ManagedGuestAffiliation> getEntries() {
            return this.entries;
        }

        public final void setEntries(@Nullable List<ManagedGuestAffiliation> list) {
            this.entries = list;
        }
    }

    @Inject
    public UserApiClientImpl(@NotNull x xVar, @NotNull l lVar, @NotNull ProfileEnvironment profileEnvironment, @NotNull com.disney.wdpro.commons.x xVar2, @NotNull AuthConfig authConfig, @NotNull com.disney.wdpro.commons.i18n.a aVar, @NotNull AuthenticationManager authenticationManager, @NotNull k kVar, @NotNull UserDataStorage userDataStorage, @NotNull AgeBandManager ageBandManager) {
        Intrinsics.checkNotNullParameter(xVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(lVar, "httpClient");
        Intrinsics.checkNotNullParameter(profileEnvironment, "environment");
        Intrinsics.checkNotNullParameter(xVar2, "time");
        Intrinsics.checkNotNullParameter(authConfig, "authConfig");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(userDataStorage, "userDataStorage");
        Intrinsics.checkNotNullParameter(ageBandManager, "ageBandManager");
        this.httpApiClient = xVar;
        this.httpClient = lVar;
        this.environment = profileEnvironment;
        this.time = xVar2;
        this.authConfig = authConfig;
        this.disneyLocale = aVar;
        this.authenticationManager = authenticationManager;
        this.analyticsHelper = kVar;
        this.userDataStorage = userDataStorage;
        this.ageBandManager = ageBandManager;
        com.disney.wdpro.httpclient.h.a aVar2 = new com.disney.wdpro.httpclient.h.a();
        this.affiliationSummaryCompactResponseDecoder = aVar2;
        aVar2.a().registerTypeAdapter(AffiliationSummaryCompactResponse.class, new AffiliationSummaryCompactResponseDeserializer());
    }

    private final void addOneViewEnvHeaderToRequest(l.d<?> requestBuilder) {
        String oneViewEnv = this.environment.getOneViewEnv();
        if (oneViewEnv != null) {
            requestBuilder.t(APIConstants.Header.ONE_VIEW_ENV, oneViewEnv);
        }
    }

    private final void checkIncrementalRegistrationUpdateKidException(List<String> inputNames) throws UserErrorHandler.IncrementalRegistrationKidException {
        UserErrorHandler.IncrementalRegistrationKidException incrementalRegistrationKidException = new UserErrorHandler.IncrementalRegistrationKidException(inputNames);
        if (incrementalRegistrationKidException.isIncrementalRegistrationUpdateKidError()) {
            throw incrementalRegistrationKidException;
        }
    }

    private final void checkInvalidAddressException(List<String> inputNames) throws UserErrorHandler.InvalidAddressException {
        UserErrorHandler.InvalidAddressException invalidAddressException = new UserErrorHandler.InvalidAddressException(inputNames);
        if (invalidAddressException.isBillingAddressError() || invalidAddressException.isShippingAddressError()) {
            throw invalidAddressException;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonElement createAddressJsonSerializer$lambda$0(Address address, Type type, JsonSerializationContext jsonSerializationContext) {
        return address.getId() == null ? new GsonBuilder().create().toJsonTree(address) : new GsonBuilder().serializeNulls().create().toJsonTree(address);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonElement createPhoneJsonSerializer$lambda$0(Phone phone, Type type, JsonSerializationContext jsonSerializationContext) {
        if (phone.getNumber() == null) {
            return new GsonBuilder().create().toJsonTree(phone);
        }
        JsonObject jsonObject = new JsonObject();
        String id = null;
        if (!y.b(phone.getId()) && !Intrinsics.areEqual(phone.getId(), phone.getPhoneGuid())) {
            id = phone.getId();
        }
        jsonObject.addProperty("Id", id);
        jsonObject.addProperty("internationalPrefix", phone.getCountryCode());
        jsonObject.addProperty("number", phone.getNumber());
        jsonObject.addProperty("phoneGuid", phone.getPhoneGuid());
        jsonObject.addProperty("preferred", phone.getIsPreferred());
        jsonObject.addProperty("type", phone.getType());
        return jsonObject;
    }

    private final CompactProfile fetchCompactProfile(String swid, String[] jwt) throws IOException {
        l.d dVarY = x.a.d(this.httpApiClient.c(this.environment.getProfileServiceBaseUrl(), CompactProfile.class), (List) null, 1, (Object) null).t("Cache-Control", "no-store").f("v4/guests").g(swid).f("profile-aggregated").u(APIConstants.UrlParams.SITE, URLUtils.getSiteParamValue(this.environment.getSite())).r(GuestError.class).d().y(new com.disney.wdpro.httpclient.h.a());
        String strArrayToCSV = StringUtils.arrayToCSV(jwt);
        if (strArrayToCSV != null) {
            dVarY.u("generateJwt", strArrayToCSV);
        }
        Enum sessionEvent = this.userDataStorage.getSessionEvent();
        if (sessionEvent == com.disney.wdpro.httpclient.g.GENERIC) {
            sessionEvent = null;
        }
        if (sessionEvent != null) {
            dVarY.u("sessionEvent", sessionEvent.name());
        }
        CompactProfile compactProfile = (CompactProfile) dVarY.i().c();
        HashSet<Affiliations.Affiliation.AffiliationWithSubtypes> compactAffiliationsSubtypes = compactProfile.getCompactAffiliationsSubtypes();
        Intrinsics.checkNotNull(compactAffiliationsSubtypes);
        compactAffiliationsSubtypes.remove(null);
        compactProfile.getCompactAffiliationsSubtypes().forEach(new Consumer() { // from class: com.disney.wdpro.service.business.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                UserApiClientImpl.fetchCompactProfile$lambda$2((Affiliations.Affiliation.AffiliationWithSubtypes) obj);
            }
        });
        List<CompactProfile.Jwt> jwtEntries = compactProfile.getJwtEntries();
        Intrinsics.checkNotNull(jwtEntries);
        for (CompactProfile.Jwt jwt2 : jwtEntries) {
            this.authenticationManager.setJwtToken(jwt2.getKey(), jwt2.getValue());
        }
        postAffiliationsAnalytic(compactProfile.getCompactAffiliationSummary());
        Intrinsics.checkNotNull(compactProfile);
        return compactProfile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchCompactProfile$lambda$2(Affiliations.Affiliation.AffiliationWithSubtypes affiliationWithSubtypes) {
        List<Affiliations.Affiliation.AffiliationSubtype> subtypes = affiliationWithSubtypes != null ? affiliationWithSubtypes.getSubtypes() : null;
        Intrinsics.checkNotNull(subtypes);
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.service.business.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Objects.isNull((Affiliations.Affiliation.AffiliationSubtype) obj));
            }
        };
        subtypes.removeIf(new Predicate() { // from class: com.disney.wdpro.service.business.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return UserApiClientImpl.fetchCompactProfile$lambda$2$1(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fetchCompactProfile$lambda$2$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final List<Address> getAddressesForUnitedKingdomCountryCodeFixed(List<Address> addresses) {
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        if (addresses != null) {
            for (Address address : addresses) {
                Address.AddressBuilder addressBuilder = new Address.AddressBuilder(address);
                String country = address.getCountry();
                Intrinsics.checkNotNull(country);
                addressBuilder.setCountry(getProfileUnitedKingdomCountryCodeFixed(country));
                arrayListI.add(addressBuilder.build());
            }
        }
        return arrayListI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getAffiliationsSummaryCompact$lambda$0(Affiliations.Affiliation.AffiliationType affiliationType) {
        return affiliationType == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getAffiliationsSummaryCompact$lambda$1$0(Affiliations.Affiliation.AffiliationWithSubtypes affiliationWithSubtypes) {
        return affiliationWithSubtypes == null;
    }

    private final Avatar getAvatarFromFacility(String avatarId) throws IOException {
        Object objC = x.a.g(this.httpApiClient.c(this.environment.getServiceBaseUrl(), Avatar.class), (List) null, 1, (Object) null).f("facility-service/avatars").f(avatarId).u(APIConstants.UrlParams.REGION, this.disneyLocale.c()).d().y(new com.disney.wdpro.httpclient.h.a()).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (Avatar) objC;
    }

    private final String getFormattedLanguagePref() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, LANG_PREF_FORMAT, Arrays.copyOf(new Object[]{this.disneyLocale.a(), this.disneyLocale.c()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String getProfileUnitedKingdomCountryCodeFixed(String countryCode) {
        return Intrinsics.areEqual(StringUtils.UNITED_KINGDOM_CODE, countryCode) ? StringUtils.GREAT_BRITAIN_CODE : countryCode;
    }

    private final l.d<ProfileResponse> getUpdateProfileBuilder(String swid, GuestBody guestBody) {
        String countryCode;
        if (guestBody instanceof ProfileGuestBody) {
            ProfileGuestBody profileGuestBody = (ProfileGuestBody) guestBody;
            countryCode = profileGuestBody.getCountryCode() != null ? profileGuestBody.getCountryCode() : PARAM_COUNTRY_CODE_VAL;
        } else {
            countryCode = "";
        }
        l.d<ProfileResponse> dVarY = x.a.d(this.httpApiClient.d(this.environment.getProfileServiceBaseUrl(), ProfileResponse.class), (List) null, 1, (Object) null).t("Cache-Control", "no-store").f("v4/clients").g(this.environment.getAuthzClientId()).f("guests").g(swid).f("profile").r(GuestError.class).d().u(PARAM_LANG_PREF_KEY, getFormattedLanguagePref()).u(PARAM_EPC_FEATURE_KEY, PARAM_EPC_FEATURE_VAL).u(PARAM_COUNTRY_CODE_KEY, countryCode).t(CONVERSATION_ID_HEADER_KEY, CONVERSATION_ID_HEADER_VALUE).e().p(new Gson().toJsonTree(guestBody)).y(new com.disney.wdpro.httpclient.h.a());
        Intrinsics.checkNotNullExpressionValue(dVarY, "withResponseDecoder(...)");
        return dVarY;
    }

    private final void postAffiliationsAnalytic(EnumSet<Affiliations.Affiliation.AffiliationType> affiliations) {
        this.analyticsHelper.b("Affiliations", MapsKt.toMap(MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", APIConstants.Analytics.LINK_CATEGORY_GLOBAL), TuplesKt.to("affiliations", CollectionsKt.joinToString$default(affiliations, ",", "[", "]", 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.service.business.h
            public final Object invoke(Object obj) {
                return UserApiClientImpl.postAffiliationsAnalytic$lambda$0((Affiliations.Affiliation.AffiliationType) obj);
            }
        }, 24, (Object) null))})));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence postAffiliationsAnalytic$lambda$0(Affiliations.Affiliation.AffiliationType affiliationType) {
        return affiliationType.getValue() + "[" + CollectionsKt.joinToString$default(affiliationType.getSubtypes(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.service.business.i
            public final Object invoke(Object obj) {
                return UserApiClientImpl.postAffiliationsAnalytic$lambda$0$0((Affiliations.Affiliation.AffiliationSubtype) obj);
            }
        }, 30, (Object) null) + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence postAffiliationsAnalytic$lambda$0$0(Affiliations.Affiliation.AffiliationSubtype affiliationSubtype) {
        Intrinsics.checkNotNullParameter(affiliationSubtype, "it");
        return affiliationSubtype.getValue();
    }

    @NotNull
    public final JsonSerializer<Address> createAddressJsonSerializer$profile_services_release() {
        return new JsonSerializer() { // from class: com.disney.wdpro.service.business.c
            public final JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
                return UserApiClientImpl.createAddressJsonSerializer$lambda$0((Address) obj, type, jsonSerializationContext);
            }
        };
    }

    @NotNull
    public final JsonSerializer<Phone> createPhoneJsonSerializer$profile_services_release() {
        return new JsonSerializer() { // from class: com.disney.wdpro.service.business.f
            public final JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
                return UserApiClientImpl.createPhoneJsonSerializer$lambda$0((Phone) obj, type, jsonSerializationContext);
            }
        };
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public Affiliations getAffiliations(@Nullable String swid) throws IOException {
        return getAffiliations(swid, APIConstants.UrlParams.ALL);
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public EnumSet<Affiliations.Affiliation.AffiliationType> getAffiliationsSummaryCompact(@NotNull String swid) throws IOException {
        EnumSet<Affiliations.Affiliation.AffiliationType> enumSetCopyOf;
        String str;
        Intrinsics.checkNotNullParameter(swid, "swid");
        AffiliationSummaryCompactResponse affiliationSummaryCompactResponse = (AffiliationSummaryCompactResponse) x.a.d(this.httpApiClient.c(this.environment.getProfileServiceBaseUrl(), AffiliationSummaryCompactResponse.class), (List) null, 1, (Object) null).f("v4/guests").g(swid).f("affiliation-summary").y(this.affiliationSummaryCompactResponseDecoder).u("compact", "true").u(APIConstants.UrlParams.SITE, URLUtils.getSiteParamValue(this.environment.getSite())).i().c();
        Set<Affiliations.Affiliation.AffiliationType> setComponent1 = affiliationSummaryCompactResponse.component1();
        Set<Affiliations.Affiliation.AffiliationWithSubtypes> setComponent2 = affiliationSummaryCompactResponse.component2();
        Set setG = w2.g();
        Intrinsics.checkNotNullExpressionValue(setG, "newHashSet(...)");
        if (setComponent2 == null || setComponent2.isEmpty()) {
            Intrinsics.checkNotNull(setComponent1);
            setG = CollectionsKt.toMutableSet(setComponent1);
            CollectionsKt.removeAll(setG, new Function1() { // from class: com.disney.wdpro.service.business.d
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(UserApiClientImpl.getAffiliationsSummaryCompact$lambda$0((Affiliations.Affiliation.AffiliationType) obj));
                }
            });
        } else {
            Set<Affiliations.Affiliation.AffiliationWithSubtypes> mutableSet = CollectionsKt.toMutableSet(setComponent2);
            CollectionsKt.removeAll(mutableSet, new Function1() { // from class: com.disney.wdpro.service.business.e
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(UserApiClientImpl.getAffiliationsSummaryCompact$lambda$1$0((Affiliations.Affiliation.AffiliationWithSubtypes) obj));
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
                    setG.add(affiliationWithSubtypes.getType());
                }
            }
        }
        if (setG.isEmpty()) {
            enumSetCopyOf = EnumSet.noneOf(Affiliations.Affiliation.AffiliationType.class);
            str = "noneOf(...)";
        } else {
            enumSetCopyOf = EnumSet.copyOf((Collection) setG);
            str = "copyOf(...)";
        }
        Intrinsics.checkNotNullExpressionValue(enumSetCopyOf, str);
        return enumSetCopyOf;
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public List<Avatar> getAllAvatars() throws IOException {
        String lowerCase;
        String site = this.environment.getSite();
        if (site != null) {
            lowerCase = site.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        Locale locale = Locale.ROOT;
        String lowerCase2 = APIConstants.UrlParams.WDW.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        boolean zAreEqual = Intrinsics.areEqual(lowerCase, lowerCase2);
        String str = APIConstants.Parks.DESTINATION_ID_WDW;
        if (!zAreEqual) {
            String lowerCase3 = APIConstants.UrlParams.DLR.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase3)) {
                str = APIConstants.Parks.DESTINATION_ID_DLR;
            }
        }
        return getAllAvatars(str);
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public CategorizedAvatarServiceResponse getAvatarTaxonomies() {
        CategorizedAvatarServiceResponse categorizedAvatarServiceResponse = (CategorizedAvatarServiceResponse) x.a.d(this.httpApiClient.c(this.environment.getProfileServicesGamUrl(), CategorizedAvatarServiceResponse.class), (List) null, 1, (Object) null).t("Cache-Control", "no-store").f("profile-view-assembly-service").f("v1/guest").f("avatars-taxonomies").d().m().i().c();
        Intrinsics.checkNotNull(categorizedAvatarServiceResponse);
        return categorizedAvatarServiceResponse;
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public CompactProfile getCompactProfile(@Nullable String swid) throws IOException {
        return getCompactProfile(swid, null);
    }

    @NotNull
    public final ProfileResponse getCompleteProfile(@NotNull String swid) throws IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        ProfileResponse profileResponse = (ProfileResponse) x.a.d(this.httpApiClient.c(this.environment.getProfileServiceBaseUrl(), ProfileResponse.class), (List) null, 1, (Object) null).t("Cache-Control", "no-store").f("v4/clients").g(this.environment.getAuthzClientId()).f("guests").g(swid).f("profile").r(GuestError.class).d().y(new com.disney.wdpro.httpclient.h.a()).i().c();
        List<Phone> phones = profileResponse.getPhones();
        Intrinsics.checkNotNull(phones);
        for (Phone phone : phones) {
            String internationalPrefix = phone.getInternationalPrefix();
            if (internationalPrefix == null || internationalPrefix.length() == 0) {
                internationalPrefix = profileResponse.getCountryCode();
                phone.setInternationalPrefix(internationalPrefix);
            }
            phone.setCountryCode(internationalPrefix);
        }
        Intrinsics.checkNotNull(profileResponse);
        return profileResponse;
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public GuestAffiliations getGuestAffiliations(@Nullable String xid, @Nullable String site) throws IOException {
        l.d<?> dVarU = x.a.d(this.httpApiClient.c(this.environment.getGamAssemblyServiceUrl(), GuestAffiliations.class), (List) null, 1, (Object) null).g("guestAffiliations").u(APIConstants.UrlParams.GUEST_ID_TYPE, "xid").u(APIConstants.UrlParams.GUEST_ID_VALUE, xid).u(APIConstants.UrlParams.SITE, URLUtils.getSiteParamValue(site));
        Intrinsics.checkNotNull(dVarU);
        addOneViewEnvHeaderToRequest(dVarU);
        Object objC = dVarU.d().m().i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (GuestAffiliations) objC;
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @Deprecated(message = "request compact profile instead, using JWT name(s) as a String[] param.")
    @Nullable
    public String getJWT(@NotNull String swid, @NotNull UserApiClient.JwtClaim[] jwtClaims) throws IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(jwtClaims, APIConstants.UrlParams.JWT_CLAIMS);
        int length = jwtClaims.length;
        s.p(1 <= length && length < 4, "The jwtClaims size should be 1<X<4", new Object[0]);
        String str = "";
        for (UserApiClient.JwtClaim jwtClaim : jwtClaims) {
            Intrinsics.checkNotNull(jwtClaim);
            str = str + jwtClaim.getValue() + ",";
        }
        l.d dVarF = x.a.d(this.httpApiClient.c(this.environment.getProfileServiceBaseUrl(), JWTResponse.class), (List) null, 1, (Object) null).f("v4/clients").g(this.environment.getAuthzClientId()).f("guests").g(swid).f("profile");
        String strSubstring = str.substring(0, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return ((JWTResponse) dVarF.u(APIConstants.UrlParams.JWT_CLAIMS, strSubstring).r(GuestError.class).d().y(new com.disney.wdpro.httpclient.h.a()).i().c()).getValue();
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public List<ManagedGuestAffiliation> getManagedGuestsAffiliations(@Nullable String swid, @Nullable String site) throws IOException {
        l.d<?> dVarM = x.a.d(this.httpApiClient.c(this.environment.getProfileServiceBaseUrl(), ManagedGuestAffiliations.class), (List) null, 1, (Object) null).f("v4/guests").y(new com.disney.wdpro.httpclient.h.a()).g(swid).f("managed-guests/affiliations").u(APIConstants.UrlParams.SITE, URLUtils.getSiteParamValue(site)).d().m();
        Intrinsics.checkNotNull(dVarM);
        addOneViewEnvHeaderToRequest(dVarM);
        List<ManagedGuestAffiliation> entries = ((ManagedGuestAffiliations) dVarM.i().c()).getEntries();
        return entries == null ? CollectionsKt.emptyList() : entries;
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public NameParts getNameParts() throws IOException {
        Object objC = x.a.g(this.httpApiClient.c(this.environment.getProfileServiceBaseUrl(), NameParts.class), (List) null, 1, (Object) null).f("lists-service/name-parts").d().m().i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (NameParts) objC;
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public Profile getProfile(@Nullable String swid) throws IOException {
        Avatar avatar;
        String xid;
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
        if (userMinimumProfile == null) {
            CompactProfile compactProfile = getCompactProfile(swid);
            Intrinsics.checkNotNull(compactProfile);
            avatar = compactProfile.getAvatar();
            xid = compactProfile.getXid();
        } else {
            avatar = userMinimumProfile.getAvatar();
            xid = userMinimumProfile.getXid();
        }
        String str = xid;
        Intrinsics.checkNotNull(swid);
        ProfileResponse completeProfile = getCompleteProfile(swid);
        if (avatar == null && !y.b(completeProfile.getCharacterVal())) {
            String characterVal = completeProfile.getCharacterVal();
            Intrinsics.checkNotNull(characterVal);
            avatar = getAvatarFromFacility(characterVal);
        }
        return new Profile(completeProfile.getEtag(), completeProfile.getUserName(), completeProfile.getDateOfBirth(), completeProfile.getGender(), completeProfile.getEmail(), completeProfile.getLanguagePreference(), completeProfile.getStatus(), getProfileUnitedKingdomCountryCodeFixed(completeProfile.getCountryCode()), completeProfile.getName(), getAddressesForUnitedKingdomCountryCodeFixed(completeProfile.getAddresses()), completeProfile.getPhones(), completeProfile.getRegistrationDate(), avatar, str, this.ageBandManager.validate(completeProfile.getAgeBand()), completeProfile.getSubscriptions(), completeProfile.getLoginType(), completeProfile.getCommunicationPreference(), null, null, 786432, null);
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public UserIdentification getUserIds(@NotNull String swid) throws IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Object objC = x.a.d(this.httpApiClient.c(this.environment.getGamAssemblyServiceUrl(), UserIdentification.class), (List) null, 1, (Object) null).f("guest/id;swid=" + URLUtils.urlEncode(swid) + "/profile").i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (UserIdentification) objC;
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    public void updateAvatar(@NotNull String swid, @NotNull String avatarId) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(avatarId, APIConstants.JsonKeys.AVATAR_ID);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(APIConstants.JsonKeys.AVATAR_ID, avatarId);
        jSONObject.put(APIConstants.JsonKeys.FAVORITE_CHARACTER_ID, avatarId);
        x.a.d(this.httpApiClient.d(this.environment.getProfileServiceBaseUrl(), Void.class), (List) null, 1, (Object) null).f("v4/guests").g(swid).f("preference").p(JSONObjectInstrumentation.toString(jSONObject)).d().m().i();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.i0 */
    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public ProfileResponse updateProfile(@Nullable String swid, @Nullable ProfileGuestBody profileGuestBody) throws i0, UserErrorHandler.InvalidValueFilthyException, UserErrorHandler.UserAlreadyExistException, UserErrorHandler.IncrementalRegistrationKidException, IOException, UserErrorHandler.InvalidAddressException {
        ServiceError errorData;
        ArrayList arrayList;
        try {
            l.d<ProfileResponse> updateProfileBuilder = getUpdateProfileBuilder(swid, profileGuestBody);
            updateProfileBuilder.w(new j.b(new GsonBuilder().registerTypeAdapter(Phone.class, createPhoneJsonSerializer$profile_services_release()).registerTypeAdapter(Address.class, createAddressJsonSerializer$profile_services_release()).serializeNulls()));
            Intrinsics.checkNotNull(profileGuestBody);
            List<Address> addresses = profileGuestBody.getAddresses();
            if (addresses != null && !addresses.isEmpty()) {
                updateProfileBuilder.u(VALIDATE_ADDRESS_KEY, "true");
            }
            Object objC = updateProfileBuilder.i().c();
            Intrinsics.checkNotNull(objC);
            return (ProfileResponse) objC;
        } catch (i0 e) {
            GuestError guestError = (GuestError) e.getServiceError();
            if (guestError != null && (errorData = guestError.getErrorData()) != null) {
                List errors = errorData.getErrors();
                if (errors != null) {
                    List list = errors;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ServiceError.ErrorEntry) it.next()).getInputName());
                    }
                } else {
                    arrayList = new ArrayList();
                }
                checkIncrementalRegistrationUpdateKidException(arrayList);
                Iterator it2 = errorData.getErrors().iterator();
                while (it2.hasNext()) {
                    String code = ((ServiceError.ErrorEntry) it2.next()).getCode();
                    if (Intrinsics.areEqual(code, INVALID_VALUE_FILTHY_ERROR)) {
                        throw new UserErrorHandler.InvalidValueFilthyException();
                    }
                    if (Intrinsics.areEqual(code, USER_EXIST_ERROR_CODE)) {
                        throw new UserErrorHandler.UserAlreadyExistException();
                    }
                }
                checkInvalidAddressException(arrayList);
            }
            throw e;
        }
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public Affiliations getAffiliations(@Nullable String swid, @Nullable String site) throws IOException {
        l.d<?> dVarU = x.a.d(this.httpApiClient.c(this.environment.getProfileServiceBaseUrl(), Affiliations.class), (List) null, 1, (Object) null).f("v4/guests").g(swid).f("affiliations").u("includeDisneyStreaming", "true").u(APIConstants.UrlParams.SITE, URLUtils.getSiteParamValue(site));
        Intrinsics.checkNotNull(dVarU);
        addOneViewEnvHeaderToRequest(dVarU);
        Object objC = dVarU.y(new com.disney.wdpro.httpclient.h.a()).d().m().i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (Affiliations) objC;
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public CompactProfile getCompactProfile(@Nullable String swid, @Nullable String[] jwt) throws IOException {
        return fetchCompactProfile(swid, jwt);
    }

    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public UserApiClient m288noCache() {
        throw new UnsupportedOperationException("Illegal use of method!");
    }

    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public UserApiClient m289preload() {
        throw new UnsupportedOperationException("Illegal use of method!");
    }

    @Override // com.disney.wdpro.service.business.UserApiClient
    @NotNull
    public List<Avatar> getAllAvatars(@Nullable String destination) throws IOException {
        return new AvatarEntries(((AvatarEntries) x.a.g(this.httpApiClient.c(this.environment.getServiceBaseUrl(), AvatarEntries.class), (List) null, 1, (Object) null).f("explorer-service/public/finder/list/ancestor").f(destination).y(new com.disney.wdpro.httpclient.h.a()).u(APIConstants.UrlParams.REGION, this.disneyLocale.c()).u(APIConstants.UrlParams.FILTERS, APIConstants.UrlParams.AVATAR).u("mobile", "true").u(APIConstants.UrlParams.ATTRIBUTES, URLUtils.urlEncode("Avatar(media,descriptions)")).m().d().i().c()).filterDefaultEmptyAvatars()).getEntries();
    }
}
