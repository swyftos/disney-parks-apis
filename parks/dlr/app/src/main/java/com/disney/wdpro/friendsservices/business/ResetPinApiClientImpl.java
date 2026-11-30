package com.disney.wdpro.friendsservices.business;

import com.disney.wdpro.friendsservices.FriendEnvironment;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.GuestIdentifier;
import com.disney.wdpro.friendsservices.model.dto.ResetPinDTO;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.friendsservices.utils.TimeUtility;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.gson.JsonArray;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import fp.Breadcrumb;
import java.io.IOException;
import java.text.FieldPosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 02\u00020\u0001:\u000210B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0001H\u0016¢\u0006\u0004\b!\u0010 J\u001f\u0010$\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010(J\u001f\u0010,\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010%R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010/¨\u00062"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/ResetPinApiClientImpl;", "Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "friendEnvironment", "Lcom/disney/wdpro/httpclient/y;", "client", "<init>", "(Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/friendsservices/FriendEnvironment;Lcom/disney/wdpro/httpclient/y;)V", StringUtils.EMPTY, "paramId", "guestId", "Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus;", "getChargeAccountPinStatus", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus;", "pin", "Lorg/json/JSONObject;", "createJsonObjectForPin", "(Ljava/lang/String;)Lorg/json/JSONObject;", "firstName", "lastName", "idReference", "id", "createJsonForPinWithNewChargeAccount", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", StringUtils.EMPTY, "statusCode", StringUtils.EMPTY, "isSuccessStatusCode", "(I)Z", "noCache", "()Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient;", "preload", "Lcom/disney/wdpro/friendsservices/model/Friend;", Constants.GUEST, "createChargeAccountIdWithPin", "(Lcom/disney/wdpro/friendsservices/model/Friend;Ljava/lang/String;)Z", GuestIdentifier.ID_TYPE_GUID, "getChargeAccountPinStatusByGuid", "(Ljava/lang/String;)Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient$ChargeAccountPinStatus;", "swid", "getChargeAccountPinStatusBySwid", Constants.FRIEND, "updatePin", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/friendsservices/FriendEnvironment;", "Lcom/disney/wdpro/httpclient/y;", "Companion", "ServiceDateFormat", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class ResetPinApiClientImpl implements ResetPinApiClient {

    @NotNull
    private y client;

    @NotNull
    private FriendEnvironment friendEnvironment;

    @NotNull
    private ProfileEnvironment profileEnvironment;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String PARAM_GUEST_EXTERNAL_REF_NAME = "guest-external-reference-name";

    @NotNull
    private static final String PARAM_GUEST_EXTERNAL_REF_VALUE = "guest-external-reference-value";

    @NotNull
    private static final String PATH_PIN = "pin";

    @NotNull
    private static final String TAG_CHARGE_ACCOUNT_ID = "chargeAccountId";

    @NotNull
    private static final String TAG_PIN_NUMBER = "pinNumber";

    @NotNull
    private static final String TAG_REFERENCE_NAME = "referenceName";

    @NotNull
    private static final String TAG_REFERENCE_VALUE = "referenceValue";

    @NotNull
    private static final String TAG_FIRST_NAME = "firstName";

    @NotNull
    private static final String TAG_LAST_NAME = "lastName";

    @NotNull
    private static final String TAG_EXTERNAL_REFERENCE = "externalReference";

    @NotNull
    private static final String TAG_GUEST_INFO_TO = "guestInfoTO";

    @NotNull
    private static final String TAG_DESCRIPTION = Breadcrumb.ERROR_DESCRIPTION_KEY;

    @NotNull
    private static final String TAG_ACTIVE = "active";

    @NotNull
    private static final String TAG_START_DATE = "startDate";

    @NotNull
    private static final String TAG_PERIOD = "period";

    @NotNull
    private static final String TAG_CHARGE_ACCOUNT_IDENTIFIERS = "chargeAccountIdentifiers";

    @NotNull
    private static final String TAG_CHARGE_ACCOUNT_REQUEST = "chargeAccountRequests";

    @NotNull
    private static final String TAG_CHARGE_ACCOUNT_COMMON_REQUEST = "chargeAccountCommonRequest";

    @NotNull
    private static final String TAG_CHARGE_ACCOUNT_TYPE = "chargeAccountType";

    @NotNull
    private static final String TAG_ROOT_CHARGE_ACCOUNT_REQUEST = "rootChargeAccountRequest";

    @NotNull
    private static final String DATE_FORMAT = TimeUtility.CHANGE_FP_TIME_FORMATTER;

    @NotNull
    private static final String GUEST_CHARGE_ACCOUNT = "GUEST_ACCOUNT";

    @NotNull
    private static final String EST_TIME_ZONE = "EST";

    @NotNull
    private static final String DESCRIPTION_FROM_BOOKING = "From Booking";

    @NotNull
    private static final String REFERENCE_SWID = "SWID";

    @NotNull
    private static final String REFERENCE_GUID = "GUID";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020\u0005X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0007R\u0014\u0010#\u001a\u00020\u0005X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0007¨\u0006%"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/ResetPinApiClientImpl$Companion;", StringUtils.EMPTY, "<init>", "()V", "PARAM_GUEST_EXTERNAL_REF_NAME", StringUtils.EMPTY, "getPARAM_GUEST_EXTERNAL_REF_NAME$friends_services_release", "()Ljava/lang/String;", "PARAM_GUEST_EXTERNAL_REF_VALUE", "getPARAM_GUEST_EXTERNAL_REF_VALUE$friends_services_release", "PATH_PIN", "getPATH_PIN$friends_services_release", "TAG_CHARGE_ACCOUNT_ID", "TAG_PIN_NUMBER", "TAG_REFERENCE_NAME", "TAG_REFERENCE_VALUE", "TAG_FIRST_NAME", "TAG_LAST_NAME", "TAG_EXTERNAL_REFERENCE", "TAG_GUEST_INFO_TO", "TAG_DESCRIPTION", "TAG_ACTIVE", "TAG_START_DATE", "TAG_PERIOD", "TAG_CHARGE_ACCOUNT_IDENTIFIERS", "TAG_CHARGE_ACCOUNT_REQUEST", "TAG_CHARGE_ACCOUNT_COMMON_REQUEST", "TAG_CHARGE_ACCOUNT_TYPE", "TAG_ROOT_CHARGE_ACCOUNT_REQUEST", "DATE_FORMAT", "GUEST_CHARGE_ACCOUNT", "EST_TIME_ZONE", "DESCRIPTION_FROM_BOOKING", "REFERENCE_SWID", "getREFERENCE_SWID$friends_services_release", "REFERENCE_GUID", "getREFERENCE_GUID$friends_services_release", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getPARAM_GUEST_EXTERNAL_REF_NAME$friends_services_release() {
            return ResetPinApiClientImpl.PARAM_GUEST_EXTERNAL_REF_NAME;
        }

        @NotNull
        public final String getPARAM_GUEST_EXTERNAL_REF_VALUE$friends_services_release() {
            return ResetPinApiClientImpl.PARAM_GUEST_EXTERNAL_REF_VALUE;
        }

        @NotNull
        public final String getPATH_PIN$friends_services_release() {
            return ResetPinApiClientImpl.PATH_PIN;
        }

        @NotNull
        public final String getREFERENCE_GUID$friends_services_release() {
            return ResetPinApiClientImpl.REFERENCE_GUID;
        }

        @NotNull
        public final String getREFERENCE_SWID$friends_services_release() {
            return ResetPinApiClientImpl.REFERENCE_SWID;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/ResetPinApiClientImpl$ServiceDateFormat;", "Ljava/text/SimpleDateFormat;", "<init>", "()V", "serialVersionUID", StringUtils.EMPTY, "format", "Ljava/lang/StringBuffer;", "date", "Ljava/util/Date;", "toAppendTo", "pos", "Ljava/text/FieldPosition;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ServiceDateFormat extends SimpleDateFormat {
        private final long serialVersionUID;

        public ServiceDateFormat() {
            super(ResetPinApiClientImpl.DATE_FORMAT, Locale.getDefault());
            this.serialVersionUID = 1L;
            setTimeZone(TimeZone.getTimeZone(ResetPinApiClientImpl.EST_TIME_ZONE));
        }

        @Override // java.text.SimpleDateFormat, java.text.DateFormat
        @NotNull
        public StringBuffer format(@NotNull Date date, @NotNull StringBuffer toAppendTo, @NotNull FieldPosition pos) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(toAppendTo, "toAppendTo");
            Intrinsics.checkNotNullParameter(pos, "pos");
            StringBuffer stringBuffer = super.format(date, toAppendTo, pos);
            StringBuffer stringBufferInsert = stringBuffer.insert(stringBuffer.length() - 2, ':');
            Intrinsics.checkNotNullExpressionValue(stringBufferInsert, "insert(...)");
            return stringBufferInsert;
        }
    }

    @Inject
    public ResetPinApiClientImpl(@NotNull ProfileEnvironment profileEnvironment, @NotNull FriendEnvironment friendEnvironment, @NotNull y yVar) {
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(friendEnvironment, "friendEnvironment");
        Intrinsics.checkNotNullParameter(yVar, "client");
        this.profileEnvironment = profileEnvironment;
        this.friendEnvironment = friendEnvironment;
        this.client = yVar;
    }

    private final JSONObject createJsonForPinWithNewChargeAccount(String firstName, String lastName, String idReference, String id, String pin) {
        try {
            JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put(TAG_FIRST_NAME, firstName).put(TAG_LAST_NAME, lastName).put(TAG_EXTERNAL_REFERENCE, new JSONArray().put(new JSONObject().put(TAG_REFERENCE_NAME, idReference).put(TAG_REFERENCE_VALUE, id))));
            JSONObject jSONObjectPut = new JSONObject().put(TAG_CHARGE_ACCOUNT_REQUEST, new JSONArray().put(new JSONObject().put(TAG_CHARGE_ACCOUNT_TYPE, GUEST_CHARGE_ACCOUNT).put(TAG_ROOT_CHARGE_ACCOUNT_REQUEST, new JSONObject().put(TAG_CHARGE_ACCOUNT_COMMON_REQUEST, new JSONObject().put(TAG_GUEST_INFO_TO, jSONArrayPut).put(TAG_DESCRIPTION, DESCRIPTION_FROM_BOOKING).put(TAG_ACTIVE, true).put(TAG_PIN_NUMBER, pin).put(TAG_PERIOD, new JSONObject().put(TAG_START_DATE, new ServiceDateFormat().format(new Date())))))));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    private final JSONObject createJsonObjectForPin(String pin) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TAG_PIN_NUMBER, pin);
            return jSONObject;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    private final ResetPinApiClient.ChargeAccountPinStatus getChargeAccountPinStatus(String paramId, String guestId) throws IOException {
        Object objC = y.a.d(this.client.c(this.friendEnvironment.getProfileServicesUrl(), ResetPinApiClient.ChargeAccountPinStatus.class), (List) null, 1, (Object) null).g("profile-b2c").g("v1").g("guests").g(paramId).g(guestId).g("charge-account").m().d().i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (ResetPinApiClient.ChargeAccountPinStatus) objC;
    }

    private final boolean isSuccessStatusCode(int statusCode) {
        switch (statusCode) {
            case 200:
            case 201:
            case 202:
            case 204:
                return true;
            case 203:
            default:
                return false;
        }
    }

    @Override // com.disney.wdpro.friendsservices.business.ResetPinApiClient
    public boolean createChargeAccountIdWithPin(@NotNull Friend guest, @NotNull String pin) {
        Intrinsics.checkNotNullParameter(guest, Constants.GUEST);
        Intrinsics.checkNotNullParameter(pin, "pin");
        String swid = guest.getSwid();
        String str = REFERENCE_SWID;
        if (swid == null || swid.length() == 0) {
            swid = guest.getGuid();
            str = REFERENCE_GUID;
        }
        String str2 = swid;
        String str3 = str;
        String firstName = guest.getFirstName();
        String lastName = guest.getLastName();
        Intrinsics.checkNotNull(str2);
        JSONObject jSONObjectCreateJsonForPinWithNewChargeAccount = createJsonForPinWithNewChargeAccount(firstName, lastName, str3, str2, pin);
        return isSuccessStatusCode(y.a.d(this.client.d(this.profileEnvironment.getChargeAccountWebvanUrl(), JsonArray.class), (List) null, 1, (Object) null).t("X-Origin-System-ID", this.profileEnvironment.getAuthzClientId()).p(jSONObjectCreateJsonForPinWithNewChargeAccount == null ? jSONObjectCreateJsonForPinWithNewChargeAccount.toString() : JSONObjectInstrumentation.toString(jSONObjectCreateJsonForPinWithNewChargeAccount)).m().d().i().d());
    }

    @Override // com.disney.wdpro.friendsservices.business.ResetPinApiClient
    @NotNull
    public ResetPinApiClient.ChargeAccountPinStatus getChargeAccountPinStatusByGuid(@NotNull String guid) throws IOException {
        Intrinsics.checkNotNullParameter(guid, GuestIdentifier.ID_TYPE_GUID);
        return getChargeAccountPinStatus(REFERENCE_GUID, guid);
    }

    @Override // com.disney.wdpro.friendsservices.business.ResetPinApiClient
    @NotNull
    public ResetPinApiClient.ChargeAccountPinStatus getChargeAccountPinStatusBySwid(@NotNull String swid) throws IOException {
        Intrinsics.checkNotNullParameter(swid, "swid");
        return getChargeAccountPinStatus(REFERENCE_SWID, swid);
    }

    @Override // com.disney.wdpro.friendsservices.business.ResetPinApiClient
    public boolean updatePin(@NotNull Friend friend, @NotNull String pin) {
        Intrinsics.checkNotNullParameter(friend, Constants.FRIEND);
        Intrinsics.checkNotNullParameter(pin, "pin");
        JSONObject jSONObjectCreateJsonObjectForPin = createJsonObjectForPin(pin);
        l.d dVarG = y.a.d(this.client.e(this.friendEnvironment.getProfileServicesUrl(), ResetPinDTO.class), (List) null, 1, (Object) null).g("profile-b2c").g("v1").g("guests");
        String swid = friend.getSwid();
        if (swid == null || swid.length() == 0) {
            dVarG.g(REFERENCE_GUID).g(friend.getGuid());
        } else {
            dVarG.g(REFERENCE_SWID).g(friend.getSwid());
        }
        return ((ResetPinDTO) dVarG.g("reset-pin").p(jSONObjectCreateJsonObjectForPin == null ? jSONObjectCreateJsonObjectForPin.toString() : JSONObjectInstrumentation.toString(jSONObjectCreateJsonObjectForPin)).m().d().i().c()).getResetPin();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public ResetPinApiClient m11noCache() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public ResetPinApiClient m12preload() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }
}
