package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.ui.IdentityActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "DSLRequest", "SemanticAction", "InvisibleChallenge", "RecaptchaChallenge", "FlowControl", "DataBag", "ResponseValidation", "DeviceCapabilities", "Telemetry", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class UXProxyConstants {
    public static final int $stable = 0;

    @NotNull
    public static final UXProxyConstants INSTANCE = new UXProxyConstants();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$DSLRequest;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "REFERRER_UNKNOWN", C4Constants.LogDomain.DEFAULT, "INITIAL_DEPTH", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DSLRequest {
        public static final int $stable = 0;
        public static final int INITIAL_DEPTH = 1;

        @NotNull
        public static final DSLRequest INSTANCE = new DSLRequest();

        @NotNull
        public static final String REFERRER_UNKNOWN = "__ERR_REFERRER_UNKNOWN__";

        private DSLRequest() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$DataBag;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "AUTH_HAS_ACCESS_TOKEN", C4Constants.LogDomain.DEFAULT, "AUTH_HAS_COMPLETED_AUTH_FLOW", "AUTH_HAS_REGISTERED_ACCOUNT", "AUTH_HAS_SSO_ID_TOKEN", "AUTH_HAS_AAL2", "AUTH_ERROR", "PASSWORD_UPDATED", "INVISIBLE_CHALLENGE_COMPLETED", "RECAPTCHA_HAS_TOKEN_FAILURE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DataBag {
        public static final int $stable = 0;

        @NotNull
        public static final String AUTH_ERROR = "auth.error";

        @NotNull
        public static final String AUTH_HAS_AAL2 = "auth.hasAAL2";

        @NotNull
        public static final String AUTH_HAS_ACCESS_TOKEN = "auth.hasAccessToken";

        @NotNull
        public static final String AUTH_HAS_COMPLETED_AUTH_FLOW = "auth.hasCompletedAuthFlow";

        @NotNull
        public static final String AUTH_HAS_REGISTERED_ACCOUNT = "auth.hasRegisteredAccount";

        @NotNull
        public static final String AUTH_HAS_SSO_ID_TOKEN = "auth.hasSsoIdToken";

        @NotNull
        public static final DataBag INSTANCE = new DataBag();

        @NotNull
        public static final String INVISIBLE_CHALLENGE_COMPLETED = "invisibleChallenge.completed";

        @NotNull
        public static final String PASSWORD_UPDATED = "ppu.passwordUpdated";

        @NotNull
        public static final String RECAPTCHA_HAS_TOKEN_FAILURE = "recaptcha.hasRecaptchaTokenFailure";

        private DataBag() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$DeviceCapabilities;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "VERSION_CAPABILITIES", C4Constants.LogDomain.DEFAULT, "VERSION_KEY", "PLATFORM_EXPERIENCE_KEY", "CAN_REGISTER_ACCOUNT_KEY", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DeviceCapabilities {
        public static final int $stable = 0;

        @NotNull
        public static final String CAN_REGISTER_ACCOUNT_KEY = "canRegAcc";

        @NotNull
        public static final DeviceCapabilities INSTANCE = new DeviceCapabilities();

        @NotNull
        public static final String PLATFORM_EXPERIENCE_KEY = "exp";

        @NotNull
        public static final String VERSION_CAPABILITIES = "1.0.0";

        @NotNull
        public static final String VERSION_KEY = "v";

        private DeviceCapabilities() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$FlowControl;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TRUE_VALUE", C4Constants.LogDomain.DEFAULT, "FALSE_VALUE", "SUCCESS_DATA_KEY", "GUEST_ID_KEY", "ACCOUNT_CREATED_KEY", "CONTENT_KEY", "SCREEN_TYPE_KEY", "ACTION_KEY", "TYPE_KEY", "VERSION_KEY", "PARAMS_KEY", "VALUE_KEY", "NEXT_KEY", "ERROR_KEY", "CONTINUE_ACTION", "WRAPPER_TYPE_VALUE", "WRAPPER_TYPE_KEY", "CANNOT_GO_BACK", "FAILED_TO_PARSE_ACTION_PREFIX", "FAILED_TO_RETRIEVE_DSL", "FLOW_CLOSED", "FLOW_DEPTH_EXCEEDED", "FLOW_TERMINATED_BY_SERVER", "OPERATION_IN_PROGRESS", "INVALID_SEMANTIC_ACTION", "UNKNOWN_RESPONSE_TYPE_PREFIX", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class FlowControl {
        public static final int $stable = 0;

        @NotNull
        public static final String ACCOUNT_CREATED_KEY = "accountCreated";

        @NotNull
        public static final String ACTION_KEY = "action";

        @NotNull
        public static final String CANNOT_GO_BACK = "Cannot go back";

        @NotNull
        public static final String CONTENT_KEY = "content";

        @NotNull
        public static final String CONTINUE_ACTION = "continue";

        @NotNull
        public static final String ERROR_KEY = "error";

        @NotNull
        public static final String FAILED_TO_PARSE_ACTION_PREFIX = "Failed to parse action: ";

        @NotNull
        public static final String FAILED_TO_RETRIEVE_DSL = "Failed to retrieve DSL";

        @NotNull
        public static final String FALSE_VALUE = "false";

        @NotNull
        public static final String FLOW_CLOSED = "Flow closed";

        @NotNull
        public static final String FLOW_DEPTH_EXCEEDED = "Flow depth exceeded maximum limit";

        @NotNull
        public static final String FLOW_TERMINATED_BY_SERVER = "Flow terminated by server";

        @NotNull
        public static final String GUEST_ID_KEY = "guestId";

        @NotNull
        public static final FlowControl INSTANCE = new FlowControl();

        @NotNull
        public static final String INVALID_SEMANTIC_ACTION = "Invalid semantic action";

        @NotNull
        public static final String NEXT_KEY = "next";

        @NotNull
        public static final String OPERATION_IN_PROGRESS = "Operation in progress";

        @NotNull
        public static final String PARAMS_KEY = "params";

        @NotNull
        public static final String SCREEN_TYPE_KEY = "screenType";

        @NotNull
        public static final String SUCCESS_DATA_KEY = "successData";

        @NotNull
        public static final String TRUE_VALUE = "true";

        @NotNull
        public static final String TYPE_KEY = "type";

        @NotNull
        public static final String UNKNOWN_RESPONSE_TYPE_PREFIX = "Unknown response type: ";

        @NotNull
        public static final String VALUE_KEY = "value";

        @NotNull
        public static final String VERSION_KEY = "version";

        @NotNull
        public static final String WRAPPER_TYPE_KEY = "key";

        @NotNull
        public static final String WRAPPER_TYPE_VALUE = "value";

        private FlowControl() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$InvisibleChallenge;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "CHALLENGE_KEY", C4Constants.LogDomain.DEFAULT, "DETAILS_KEY", "SIGNATURE_KEY", "PROOF_OF_WORK_KEY", "ALGORITHM_KEY", "DIFFICULTY_KEY", "NONCE_KEY", "CHALLENGE_TOKEN_KEY", "CHALLENGE_TYPE_KEY", "SITE_KEY_KEY", "ALGORITHM_SHA256", "ALGORITHM_NONE", "SOLVED_CHALLENGE_RESPONSE_KEY", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class InvisibleChallenge {
        public static final int $stable = 0;

        @NotNull
        public static final String ALGORITHM_KEY = "algorithm";

        @NotNull
        public static final String ALGORITHM_NONE = "NONE";

        @NotNull
        public static final String ALGORITHM_SHA256 = "SHA256";

        @NotNull
        public static final String CHALLENGE_KEY = "challenge";

        @NotNull
        public static final String CHALLENGE_TOKEN_KEY = "challengeToken";

        @NotNull
        public static final String CHALLENGE_TYPE_KEY = "challengeType";

        @NotNull
        public static final String DETAILS_KEY = "details";

        @NotNull
        public static final String DIFFICULTY_KEY = "difficulty";

        @NotNull
        public static final InvisibleChallenge INSTANCE = new InvisibleChallenge();

        @NotNull
        public static final String NONCE_KEY = "nonce";

        @NotNull
        public static final String PROOF_OF_WORK_KEY = "proofOfWork";

        @NotNull
        public static final String SIGNATURE_KEY = "signature";

        @NotNull
        public static final String SITE_KEY_KEY = "siteKey";

        @NotNull
        public static final String SOLVED_CHALLENGE_RESPONSE_KEY = "solvedChallengeResponse";

        private InvisibleChallenge() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$RecaptchaChallenge;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "RECAPTCHA_TOKEN_RESPONSE_KEY", C4Constants.LogDomain.DEFAULT, "RECAPTCHA_TOKEN_FAILURE_RESPONSE_KEY", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class RecaptchaChallenge {
        public static final int $stable = 0;

        @NotNull
        public static final RecaptchaChallenge INSTANCE = new RecaptchaChallenge();

        @NotNull
        public static final String RECAPTCHA_TOKEN_FAILURE_RESPONSE_KEY = "recaptchaTokenFailureResponse";

        @NotNull
        public static final String RECAPTCHA_TOKEN_RESPONSE_KEY = "recaptchaTokenResponse";

        private RecaptchaChallenge() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$ResponseValidation;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "INVALID_TYPE_PREFIX", C4Constants.LogDomain.DEFAULT, "INVALID_VERSION_FORMAT", "MISSING_ACTION_IN_DATA", "UNKNOWN_ACTION_TYPE", "MISSING_DATA", "MISSING_ERRORS_IN_DATA", "MISSING_SUCCESS_DATA_IN_DATA", "MISSING_SUCCESS_IN_ACTION", "MISSING_SUCCESS_IN_DATA", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ResponseValidation {
        public static final int $stable = 0;

        @NotNull
        public static final ResponseValidation INSTANCE = new ResponseValidation();

        @NotNull
        public static final String INVALID_TYPE_PREFIX = "Invalid DSL response type: ";

        @NotNull
        public static final String INVALID_VERSION_FORMAT = "invalid(versionFormat: {{version}})";

        @NotNull
        public static final String MISSING_ACTION_IN_DATA = "missing(actionInData)";

        @NotNull
        public static final String MISSING_DATA = "missing(data)";

        @NotNull
        public static final String MISSING_ERRORS_IN_DATA = "missing(errorsInData)";

        @NotNull
        public static final String MISSING_SUCCESS_DATA_IN_DATA = "missing(successDataInData)";

        @NotNull
        public static final String MISSING_SUCCESS_IN_ACTION = "missing(successInAction)";

        @NotNull
        public static final String MISSING_SUCCESS_IN_DATA = "missing(successInData)";

        @NotNull
        public static final String UNKNOWN_ACTION_TYPE = "unknown(ActionType: {{type}})";

        private ResponseValidation() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$SemanticAction;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "ACTION_REFERRER_PREFIX", C4Constants.LogDomain.DEFAULT, "GENERIC_ERROR_CODE", "EXCHANGE_CREDENTIALS_FOR_TOKEN", "EXECUTE_INVISIBLE_CHALLENGE", "FINISH_AUTHORIZE", "PERFORM_RECAPTCHA_CHALLENGE", "REGISTER", "REDEEM_AUTHENTICATED_OTP", "REDEEM_UNAUTHENTICATED_OTP", "REDEEM_SMS_OTP_FOR_VERIFY_MOBILE", "UPDATE_PASSWORD", "ACCESS_TOKEN_KEY", "REFRESH_TOKEN_KEY", "EXPIRES_IN_KEY", "ID_TOKEN_KEY", "SWID_KEY", "USER_SWID_KEY", "USER_EMAIL_KEY", "STATUS_KEY", "SUCCESS_STATUS", "FAILURE_STATUS", "PLACEHOLDER_PREFIX", "PLACEHOLDER_SUFFIX", "UNKNOWN_ACTION_TYPE_PREFIX", "UNSUPPORTED_VERSION_PREFIX", "MISSING_PARAMETERS_PREFIX", SemanticAction.RECAPTCHA_ERROR, "KNOWN_ACTION_TYPES", C4Constants.LogDomain.DEFAULT, "getKNOWN_ACTION_TYPES", "()Ljava/util/List;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class SemanticAction {

        @NotNull
        public static final String ACCESS_TOKEN_KEY = "accessToken";

        @NotNull
        public static final String ACTION_REFERRER_PREFIX = "action:";

        @NotNull
        public static final String EXPIRES_IN_KEY = "expiresIn";

        @NotNull
        public static final String FAILURE_STATUS = "failure";

        @NotNull
        public static final String GENERIC_ERROR_CODE = "GENERIC_ERROR";

        @NotNull
        public static final String ID_TOKEN_KEY = "id_token";

        @NotNull
        public static final String MISSING_PARAMETERS_PREFIX = "Missing required parameters for: ";

        @NotNull
        public static final String PLACEHOLDER_PREFIX = "{{";

        @NotNull
        public static final String PLACEHOLDER_SUFFIX = "}}";

        @NotNull
        public static final String RECAPTCHA_ERROR = "RECAPTCHA_ERROR";

        @NotNull
        public static final String REFRESH_TOKEN_KEY = "refreshToken";

        @NotNull
        public static final String REGISTER = "register";

        @NotNull
        public static final String STATUS_KEY = "status";

        @NotNull
        public static final String SUCCESS_STATUS = "success";

        @NotNull
        public static final String SWID_KEY = "swid";

        @NotNull
        public static final String UNKNOWN_ACTION_TYPE_PREFIX = "Unknown semantic action type: ";

        @NotNull
        public static final String UNSUPPORTED_VERSION_PREFIX = "Unsupported version for semantic action: ";

        @NotNull
        public static final String USER_EMAIL_KEY = "user_email";

        @NotNull
        public static final String USER_SWID_KEY = "user_swid";

        @NotNull
        public static final SemanticAction INSTANCE = new SemanticAction();

        @NotNull
        public static final String EXCHANGE_CREDENTIALS_FOR_TOKEN = "exchangeCredentialsForToken";

        @NotNull
        public static final String EXECUTE_INVISIBLE_CHALLENGE = "executeInvisibleChallenge";

        @NotNull
        public static final String FINISH_AUTHORIZE = "finishAuthorize";

        @NotNull
        public static final String PERFORM_RECAPTCHA_CHALLENGE = "performRecaptchaChallenge";

        @NotNull
        public static final String REDEEM_AUTHENTICATED_OTP = "redeemAuthenticatedOtp";

        @NotNull
        public static final String REDEEM_UNAUTHENTICATED_OTP = "redeemUnauthenticatedOtp";

        @NotNull
        public static final String REDEEM_SMS_OTP_FOR_VERIFY_MOBILE = "redeemSmsOtpForVerifyMobile";

        @NotNull
        public static final String UPDATE_PASSWORD = "updatePassword";

        @NotNull
        private static final List<String> KNOWN_ACTION_TYPES = CollectionsKt.listOf(new String[]{EXCHANGE_CREDENTIALS_FOR_TOKEN, EXECUTE_INVISIBLE_CHALLENGE, FINISH_AUTHORIZE, PERFORM_RECAPTCHA_CHALLENGE, "register", REDEEM_AUTHENTICATED_OTP, REDEEM_UNAUTHENTICATED_OTP, REDEEM_SMS_OTP_FOR_VERIFY_MOBILE, UPDATE_PASSWORD});
        public static final int $stable = 8;

        private SemanticAction() {
        }

        @NotNull
        public final List<String> getKNOWN_ACTION_TYPES() {
            return KNOWN_ACTION_TYPES;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$Telemetry;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", IdentityActivity.FLOW_KEY, C4Constants.LogDomain.DEFAULT, "DEPTH_KEY", "SCREEN_TYPE_KEY", "DIRECTION_KEY", "ACTION_KEY", "VERSION_KEY", "PARAM_KEY", "RESULT_KEY", "ERROR_CODE_KEY", "REFERRER_KEY", "REASON_KEY", "INTERNAL_CODE_KEY", "SERVER_REQUEST_ID_KEY", "DETAIL_KEY", "LOGGED_IN_KEY", "HAS_GUEST_KEY", "HAS_DEVICE_TOKEN_KEY", "HAS_REGISTERED_DEVICE_KEY", "DIRECTION_FORWARD", "DIRECTION_BACK", "REASON_FLOW_CLOSED", "RESULT_SUCCESS", "RESULT_FAILURE", "CORRELATION_HEADER_CANDIDATES", C4Constants.LogDomain.DEFAULT, "getCORRELATION_HEADER_CANDIDATES", "()Ljava/util/List;", "UNKNOWN_VALUE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Telemetry {

        @NotNull
        public static final String ACTION_KEY = "action";

        @NotNull
        public static final String DEPTH_KEY = "depth";

        @NotNull
        public static final String DETAIL_KEY = "detail";

        @NotNull
        public static final String DIRECTION_BACK = "back";

        @NotNull
        public static final String DIRECTION_FORWARD = "forward";

        @NotNull
        public static final String DIRECTION_KEY = "direction";

        @NotNull
        public static final String ERROR_CODE_KEY = "errorCode";

        @NotNull
        public static final String FLOW_KEY = "flow";

        @NotNull
        public static final String HAS_DEVICE_TOKEN_KEY = "hasDeviceToken";

        @NotNull
        public static final String HAS_GUEST_KEY = "hasGuest";

        @NotNull
        public static final String HAS_REGISTERED_DEVICE_KEY = "hasRegisteredDevice";

        @NotNull
        public static final String INTERNAL_CODE_KEY = "internalCode";

        @NotNull
        public static final String LOGGED_IN_KEY = "loggedIn";

        @NotNull
        public static final String PARAM_KEY = "param";

        @NotNull
        public static final String REASON_FLOW_CLOSED = "flowClosed";

        @NotNull
        public static final String REASON_KEY = "reason";

        @NotNull
        public static final String REFERRER_KEY = "referrer";

        @NotNull
        public static final String RESULT_FAILURE = "failure";

        @NotNull
        public static final String RESULT_KEY = "result";

        @NotNull
        public static final String RESULT_SUCCESS = "success";

        @NotNull
        public static final String SCREEN_TYPE_KEY = "screenType";

        @NotNull
        public static final String SERVER_REQUEST_ID_KEY = "serverRequestId";

        @NotNull
        public static final String UNKNOWN_VALUE = "unknown";

        @NotNull
        public static final String VERSION_KEY = "version";

        @NotNull
        public static final Telemetry INSTANCE = new Telemetry();

        @NotNull
        private static final List<String> CORRELATION_HEADER_CANDIDATES = CollectionsKt.listOf("x-service");
        public static final int $stable = 8;

        private Telemetry() {
        }

        @NotNull
        public final List<String> getCORRELATION_HEADER_CANDIDATES() {
            return CORRELATION_HEADER_CANDIDATES;
        }
    }

    private UXProxyConstants() {
    }
}
