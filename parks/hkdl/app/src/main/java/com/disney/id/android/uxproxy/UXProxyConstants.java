package com.disney.id.android.uxproxy;

import com.disney.id.android.ui.IdentityActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants;", "", "<init>", "()V", "DSLRequest", "SemanticAction", "InvisibleChallenge", "RecaptchaChallenge", "FlowControl", "DataBag", "ResponseValidation", "DeviceCapabilities", "Telemetry", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UXProxyConstants {
    public static final int $stable = 0;
    public static final UXProxyConstants INSTANCE = new UXProxyConstants();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$DSLRequest;", "", "<init>", "()V", "REFERRER_UNKNOWN", "", "INITIAL_DEPTH", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DSLRequest {
        public static final int $stable = 0;
        public static final int INITIAL_DEPTH = 1;
        public static final DSLRequest INSTANCE = new DSLRequest();
        public static final String REFERRER_UNKNOWN = "__ERR_REFERRER_UNKNOWN__";

        private DSLRequest() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$DataBag;", "", "<init>", "()V", "AUTH_HAS_ACCESS_TOKEN", "", "AUTH_HAS_COMPLETED_AUTH_FLOW", "AUTH_HAS_REGISTERED_ACCOUNT", "AUTH_HAS_SSO_ID_TOKEN", "AUTH_HAS_AAL2", "AUTH_ERROR", "PASSWORD_UPDATED", "INVISIBLE_CHALLENGE_COMPLETED", "RECAPTCHA_HAS_TOKEN_FAILURE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DataBag {
        public static final int $stable = 0;
        public static final String AUTH_ERROR = "auth.error";
        public static final String AUTH_HAS_AAL2 = "auth.hasAAL2";
        public static final String AUTH_HAS_ACCESS_TOKEN = "auth.hasAccessToken";
        public static final String AUTH_HAS_COMPLETED_AUTH_FLOW = "auth.hasCompletedAuthFlow";
        public static final String AUTH_HAS_REGISTERED_ACCOUNT = "auth.hasRegisteredAccount";
        public static final String AUTH_HAS_SSO_ID_TOKEN = "auth.hasSsoIdToken";
        public static final DataBag INSTANCE = new DataBag();
        public static final String INVISIBLE_CHALLENGE_COMPLETED = "invisibleChallenge.completed";
        public static final String PASSWORD_UPDATED = "ppu.passwordUpdated";
        public static final String RECAPTCHA_HAS_TOKEN_FAILURE = "recaptcha.hasRecaptchaTokenFailure";

        private DataBag() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$DeviceCapabilities;", "", "<init>", "()V", "VERSION_CAPABILITIES", "", "VERSION_KEY", "PLATFORM_EXPERIENCE_KEY", "CAN_REGISTER_ACCOUNT_KEY", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeviceCapabilities {
        public static final int $stable = 0;
        public static final String CAN_REGISTER_ACCOUNT_KEY = "canRegAcc";
        public static final DeviceCapabilities INSTANCE = new DeviceCapabilities();
        public static final String PLATFORM_EXPERIENCE_KEY = "exp";
        public static final String VERSION_CAPABILITIES = "1.0.0";
        public static final String VERSION_KEY = "v";

        private DeviceCapabilities() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$FlowControl;", "", "<init>", "()V", "TRUE_VALUE", "", "FALSE_VALUE", "SUCCESS_DATA_KEY", "GUEST_ID_KEY", "ACCOUNT_CREATED_KEY", "CONTENT_KEY", "SCREEN_TYPE_KEY", "ACTION_KEY", "TYPE_KEY", "VERSION_KEY", "PARAMS_KEY", "VALUE_KEY", "NEXT_KEY", "ERROR_KEY", "CONTINUE_ACTION", "WRAPPER_TYPE_VALUE", "WRAPPER_TYPE_KEY", "CANNOT_GO_BACK", "FAILED_TO_PARSE_ACTION_PREFIX", "FAILED_TO_RETRIEVE_DSL", "FLOW_DEPTH_EXCEEDED", "FLOW_TERMINATED_BY_SERVER", "OPERATION_IN_PROGRESS", "INVALID_SEMANTIC_ACTION", "UNKNOWN_RESPONSE_TYPE_PREFIX", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FlowControl {
        public static final int $stable = 0;
        public static final String ACCOUNT_CREATED_KEY = "accountCreated";
        public static final String ACTION_KEY = "action";
        public static final String CANNOT_GO_BACK = "Cannot go back";
        public static final String CONTENT_KEY = "content";
        public static final String CONTINUE_ACTION = "continue";
        public static final String ERROR_KEY = "error";
        public static final String FAILED_TO_PARSE_ACTION_PREFIX = "Failed to parse action: ";
        public static final String FAILED_TO_RETRIEVE_DSL = "Failed to retrieve DSL";
        public static final String FALSE_VALUE = "false";
        public static final String FLOW_DEPTH_EXCEEDED = "Flow depth exceeded maximum limit";
        public static final String FLOW_TERMINATED_BY_SERVER = "Flow terminated by server";
        public static final String GUEST_ID_KEY = "guestId";
        public static final FlowControl INSTANCE = new FlowControl();
        public static final String INVALID_SEMANTIC_ACTION = "Invalid semantic action";
        public static final String NEXT_KEY = "next";
        public static final String OPERATION_IN_PROGRESS = "Operation in progress";
        public static final String PARAMS_KEY = "params";
        public static final String SCREEN_TYPE_KEY = "screenType";
        public static final String SUCCESS_DATA_KEY = "successData";
        public static final String TRUE_VALUE = "true";
        public static final String TYPE_KEY = "type";
        public static final String UNKNOWN_RESPONSE_TYPE_PREFIX = "Unknown response type: ";
        public static final String VALUE_KEY = "value";
        public static final String VERSION_KEY = "version";
        public static final String WRAPPER_TYPE_KEY = "key";
        public static final String WRAPPER_TYPE_VALUE = "value";

        private FlowControl() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$InvisibleChallenge;", "", "<init>", "()V", "CHALLENGE_KEY", "", "DETAILS_KEY", "SIGNATURE_KEY", "PROOF_OF_WORK_KEY", "ALGORITHM_KEY", "DIFFICULTY_KEY", "NONCE_KEY", "CHALLENGE_TOKEN_KEY", "CHALLENGE_TYPE_KEY", "SITE_KEY_KEY", "ALGORITHM_SHA256", "ALGORITHM_NONE", "SOLVED_CHALLENGE_RESPONSE_KEY", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InvisibleChallenge {
        public static final int $stable = 0;
        public static final String ALGORITHM_KEY = "algorithm";
        public static final String ALGORITHM_NONE = "NONE";
        public static final String ALGORITHM_SHA256 = "SHA256";
        public static final String CHALLENGE_KEY = "challenge";
        public static final String CHALLENGE_TOKEN_KEY = "challengeToken";
        public static final String CHALLENGE_TYPE_KEY = "challengeType";
        public static final String DETAILS_KEY = "details";
        public static final String DIFFICULTY_KEY = "difficulty";
        public static final InvisibleChallenge INSTANCE = new InvisibleChallenge();
        public static final String NONCE_KEY = "nonce";
        public static final String PROOF_OF_WORK_KEY = "proofOfWork";
        public static final String SIGNATURE_KEY = "signature";
        public static final String SITE_KEY_KEY = "siteKey";
        public static final String SOLVED_CHALLENGE_RESPONSE_KEY = "solvedChallengeResponse";

        private InvisibleChallenge() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$RecaptchaChallenge;", "", "<init>", "()V", "RECAPTCHA_TOKEN_RESPONSE_KEY", "", "RECAPTCHA_TOKEN_FAILURE_RESPONSE_KEY", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RecaptchaChallenge {
        public static final int $stable = 0;
        public static final RecaptchaChallenge INSTANCE = new RecaptchaChallenge();
        public static final String RECAPTCHA_TOKEN_FAILURE_RESPONSE_KEY = "recaptchaTokenFailureResponse";
        public static final String RECAPTCHA_TOKEN_RESPONSE_KEY = "recaptchaTokenResponse";

        private RecaptchaChallenge() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$ResponseValidation;", "", "<init>", "()V", "INVALID_TYPE_PREFIX", "", "INVALID_VERSION_FORMAT", "MISSING_ACTION_IN_DATA", "UNKNOWN_ACTION_TYPE", "MISSING_DATA", "MISSING_ERRORS_IN_DATA", "MISSING_SUCCESS_DATA_IN_DATA", "MISSING_SUCCESS_IN_ACTION", "MISSING_SUCCESS_IN_DATA", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ResponseValidation {
        public static final int $stable = 0;
        public static final ResponseValidation INSTANCE = new ResponseValidation();
        public static final String INVALID_TYPE_PREFIX = "Invalid DSL response type: ";
        public static final String INVALID_VERSION_FORMAT = "invalid(versionFormat: {{version}})";
        public static final String MISSING_ACTION_IN_DATA = "missing(actionInData)";
        public static final String MISSING_DATA = "missing(data)";
        public static final String MISSING_ERRORS_IN_DATA = "missing(errorsInData)";
        public static final String MISSING_SUCCESS_DATA_IN_DATA = "missing(successDataInData)";
        public static final String MISSING_SUCCESS_IN_ACTION = "missing(successInAction)";
        public static final String MISSING_SUCCESS_IN_DATA = "missing(successInData)";
        public static final String UNKNOWN_ACTION_TYPE = "unknown(ActionType: {{type}})";

        private ResponseValidation() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$SemanticAction;", "", "<init>", "()V", "ACTION_REFERRER_PREFIX", "", "GENERIC_ERROR_CODE", "EXCHANGE_CREDENTIALS_FOR_TOKEN", "EXECUTE_INVISIBLE_CHALLENGE", "FINISH_AUTHORIZE", "PERFORM_RECAPTCHA_CHALLENGE", "REGISTER", "REDEEM_AUTHENTICATED_OTP", "REDEEM_UNAUTHENTICATED_OTP", "REDEEM_SMS_OTP_FOR_VERIFY_MOBILE", "UPDATE_PASSWORD", "ACCESS_TOKEN_KEY", "REFRESH_TOKEN_KEY", "EXPIRES_IN_KEY", "ID_TOKEN_KEY", "SWID_KEY", "USER_SWID_KEY", "USER_EMAIL_KEY", "STATUS_KEY", "SUCCESS_STATUS", "FAILURE_STATUS", "PLACEHOLDER_PREFIX", "PLACEHOLDER_SUFFIX", "UNKNOWN_ACTION_TYPE_PREFIX", "UNSUPPORTED_VERSION_PREFIX", "MISSING_PARAMETERS_PREFIX", SemanticAction.RECAPTCHA_ERROR, "KNOWN_ACTION_TYPES", "", "getKNOWN_ACTION_TYPES", "()Ljava/util/List;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SemanticAction {
        public static final String ACCESS_TOKEN_KEY = "accessToken";
        public static final String ACTION_REFERRER_PREFIX = "action:";
        public static final String EXPIRES_IN_KEY = "expiresIn";
        public static final String FAILURE_STATUS = "failure";
        public static final String GENERIC_ERROR_CODE = "GENERIC_ERROR";
        public static final String ID_TOKEN_KEY = "id_token";
        public static final String MISSING_PARAMETERS_PREFIX = "Missing required parameters for: ";
        public static final String PLACEHOLDER_PREFIX = "{{";
        public static final String PLACEHOLDER_SUFFIX = "}}";
        public static final String RECAPTCHA_ERROR = "RECAPTCHA_ERROR";
        public static final String REFRESH_TOKEN_KEY = "refreshToken";
        public static final String REGISTER = "register";
        public static final String STATUS_KEY = "status";
        public static final String SUCCESS_STATUS = "success";
        public static final String SWID_KEY = "swid";
        public static final String UNKNOWN_ACTION_TYPE_PREFIX = "Unknown semantic action type: ";
        public static final String UNSUPPORTED_VERSION_PREFIX = "Unsupported version for semantic action: ";
        public static final String USER_EMAIL_KEY = "user_email";
        public static final String USER_SWID_KEY = "user_swid";
        public static final SemanticAction INSTANCE = new SemanticAction();
        public static final String EXCHANGE_CREDENTIALS_FOR_TOKEN = "exchangeCredentialsForToken";
        public static final String EXECUTE_INVISIBLE_CHALLENGE = "executeInvisibleChallenge";
        public static final String FINISH_AUTHORIZE = "finishAuthorize";
        public static final String PERFORM_RECAPTCHA_CHALLENGE = "performRecaptchaChallenge";
        public static final String REDEEM_AUTHENTICATED_OTP = "redeemAuthenticatedOtp";
        public static final String REDEEM_UNAUTHENTICATED_OTP = "redeemUnauthenticatedOtp";
        public static final String REDEEM_SMS_OTP_FOR_VERIFY_MOBILE = "redeemSmsOtpForVerifyMobile";
        public static final String UPDATE_PASSWORD = "updatePassword";
        private static final List<String> KNOWN_ACTION_TYPES = CollectionsKt.listOf(new String[]{EXCHANGE_CREDENTIALS_FOR_TOKEN, EXECUTE_INVISIBLE_CHALLENGE, FINISH_AUTHORIZE, PERFORM_RECAPTCHA_CHALLENGE, "register", REDEEM_AUTHENTICATED_OTP, REDEEM_UNAUTHENTICATED_OTP, REDEEM_SMS_OTP_FOR_VERIFY_MOBILE, UPDATE_PASSWORD});
        public static final int $stable = 8;

        private SemanticAction() {
        }

        public final List<String> getKNOWN_ACTION_TYPES() {
            return KNOWN_ACTION_TYPES;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxyConstants$Telemetry;", "", "<init>", "()V", IdentityActivity.FLOW_KEY, "", "DEPTH_KEY", "SCREEN_TYPE_KEY", "DIRECTION_KEY", "ACTION_KEY", "VERSION_KEY", "PARAM_KEY", "RESULT_KEY", "ERROR_CODE_KEY", "REFERRER_KEY", "INTERNAL_CODE_KEY", "SERVER_REQUEST_ID_KEY", "DETAIL_KEY", "LOGGED_IN_KEY", "HAS_GUEST_KEY", "HAS_DEVICE_TOKEN_KEY", "HAS_REGISTERED_DEVICE_KEY", "DIRECTION_FORWARD", "DIRECTION_BACK", "RESULT_SUCCESS", "RESULT_FAILURE", "CORRELATION_HEADER_CANDIDATES", "", "getCORRELATION_HEADER_CANDIDATES", "()Ljava/util/List;", "UNKNOWN_VALUE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Telemetry {
        public static final String ACTION_KEY = "action";
        public static final String DEPTH_KEY = "depth";
        public static final String DETAIL_KEY = "detail";
        public static final String DIRECTION_BACK = "back";
        public static final String DIRECTION_FORWARD = "forward";
        public static final String DIRECTION_KEY = "direction";
        public static final String ERROR_CODE_KEY = "errorCode";
        public static final String FLOW_KEY = "flow";
        public static final String HAS_DEVICE_TOKEN_KEY = "hasDeviceToken";
        public static final String HAS_GUEST_KEY = "hasGuest";
        public static final String HAS_REGISTERED_DEVICE_KEY = "hasRegisteredDevice";
        public static final String INTERNAL_CODE_KEY = "internalCode";
        public static final String LOGGED_IN_KEY = "loggedIn";
        public static final String PARAM_KEY = "param";
        public static final String REFERRER_KEY = "referrer";
        public static final String RESULT_FAILURE = "failure";
        public static final String RESULT_KEY = "result";
        public static final String RESULT_SUCCESS = "success";
        public static final String SCREEN_TYPE_KEY = "screenType";
        public static final String SERVER_REQUEST_ID_KEY = "serverRequestId";
        public static final String UNKNOWN_VALUE = "unknown";
        public static final String VERSION_KEY = "version";
        public static final Telemetry INSTANCE = new Telemetry();
        private static final List<String> CORRELATION_HEADER_CANDIDATES = CollectionsKt.listOf("x-service");
        public static final int $stable = 8;

        private Telemetry() {
        }

        public final List<String> getCORRELATION_HEADER_CANDIDATES() {
            return CORRELATION_HEADER_CANDIDATES;
        }
    }

    private UXProxyConstants() {
    }
}
