package com.allegion.accesssdk.managers;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.assemblies.AuthenticationManagerDependenciesAssembly;
import com.allegion.accesssdk.delegates.AuthenticateDelegate;
import com.allegion.accesssdk.delegates.CreateConnectedAccountDelegate;
import com.allegion.accesssdk.enums.MobileAccessBLEState;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.AccountManagement;
import com.allegion.accesssdk.interfaces.AuthenticationManagement;
import com.allegion.accesssdk.interfaces.BaseAuthenticateRequest;
import com.allegion.accesssdk.interfaces.EnrollDeviceDelegate;
import com.allegion.accesssdk.interfaces.EnrollmentManagement;
import com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement;
import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.models.AuthenticationContext;
import com.allegion.accesssdk.models.AuthenticationElements;
import com.allegion.accesssdk.models.ConnectedAccount;
import com.allegion.accesssdk.models.EnrollmentResult;
import com.allegion.accesssdk.models.JWTClaim;
import com.allegion.accesssdk.models.requests.CreateConnectedAccountRequest;
import com.allegion.accesssdk.models.requests.EnrollmentRequest;
import com.allegion.accesssdk.models.requests.ExtendedAuthenticateRequest;
import com.allegion.accesssdk.models.responses.CreateConnectedAccountResponse;
import com.allegion.accesssdk.models.responses.EnrollmentResponse;
import com.allegion.accesssdk.models.state.AuthenticationState;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import com.allegion.accesssdk.utilities.JWTUtility;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.accesssdk.utilities.UUIDUtility;
import com.allegion.accesssdk.utilities.UUIDUtilityKt;
import com.allegion.analytics.appcenter.tracker.IAlEventTracker;
import com.allegion.logging.AlLog;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 72\u00020\u0001:\u0003789B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u001a\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u001a2\u0006\u0010&\u001a\u00020'H\u0002J\u001a\u0010(\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u001a2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0018H\u0002J\b\u0010.\u001a\u00020\u0015H\u0002J\b\u0010/\u001a\u00020\u0015H\u0002J\u0010\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020\u0015H\u0002J\u0010\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020#H\u0002J\u0010\u00106\u001a\u00020\u00152\u0006\u00105\u001a\u00020#H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/allegion/accesssdk/managers/AuthenticationManager;", "Lcom/allegion/accesssdk/interfaces/AuthenticationManagement;", "dependencies", "Lcom/allegion/accesssdk/assemblies/AuthenticationManagerDependenciesAssembly;", "(Lcom/allegion/accesssdk/assemblies/AuthenticationManagerDependenciesAssembly;)V", "accountManager", "Lcom/allegion/accesssdk/interfaces/AccountManagement;", "analyticsProvider", "Lcom/allegion/analytics/appcenter/tracker/IAlEventTracker;", "authenticationContext", "Lcom/allegion/accesssdk/models/AuthenticationContext;", "getDependencies$AccessSdk_prodRelease", "()Lcom/allegion/accesssdk/assemblies/AuthenticationManagerDependenciesAssembly;", "enrollmentManager", "Lcom/allegion/accesssdk/interfaces/EnrollmentManagement;", "isAuthenticated", "", "()Z", "stateManager", "Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "attemptRecovery", "", "authenticate", "request", "Lcom/allegion/accesssdk/interfaces/BaseAuthenticateRequest;", "completion", "Lcom/allegion/accesssdk/delegates/AuthenticateDelegate;", "createConnectedAccount", "createConnectedAccountRequest", "Lcom/allegion/accesssdk/models/requests/CreateConnectedAccountRequest;", "Lcom/allegion/accesssdk/delegates/CreateConnectedAccountDelegate;", "findAndSelectConnectedAccount", "integrationId", "Ljava/util/UUID;", "assignmentIdentity", "", "notifyDelegateOfError", "authenticationDelegate", "error", "Lcom/allegion/accesssdk/exceptions/MobileAccessException;", "notifyDelegateOfStateChange", "newState", "Lcom/allegion/accesssdk/models/state/AuthenticationState;", "processAuthenticateRequest", "Lcom/allegion/accesssdk/models/AuthenticationElements;", "authenticateRequest", "transitionToAuthenticatingIfValid", "transitionToIdle", "transitionToState", "state", "Lcom/allegion/accesssdk/enums/MobileAccessBLEState;", "transitionToUpdatingAccessTokenIfValid", "updateAccessToken", "accessToken", "updateConnectedAccountAccessToken", "Companion", "CreateConnectedAccountDelegateImpl", "EnrollDeviceDelegateImpl", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AuthenticationManager implements AuthenticationManagement {

    @NotNull
    public static final String ANALYTIC_TAG = "AuthenticationManager";

    @NotNull
    private AccountManagement accountManager;

    @NotNull
    private IAlEventTracker analyticsProvider;
    private AuthenticationContext authenticationContext;

    @NotNull
    private final AuthenticationManagerDependenciesAssembly dependencies;

    @NotNull
    private EnrollmentManagement enrollmentManager;

    @NotNull
    private MobileAccessBLEStateManagement stateManager;

    public AuthenticationManager(@NotNull AuthenticationManagerDependenciesAssembly authenticationManagerDependenciesAssembly) {
        Intrinsics.checkNotNullParameter(authenticationManagerDependenciesAssembly, "dependencies");
        this.dependencies = authenticationManagerDependenciesAssembly;
        this.stateManager = authenticationManagerDependenciesAssembly.getStateManager();
        this.accountManager = authenticationManagerDependenciesAssembly.getAccountManager();
        this.enrollmentManager = authenticationManagerDependenciesAssembly.getEnrollmentManager();
        this.analyticsProvider = authenticationManagerDependenciesAssembly.getAnalyticsProvider().track();
    }

    @NotNull
    /* JADX INFO: renamed from: getDependencies$AccessSdk_prodRelease, reason: from getter */
    public final AuthenticationManagerDependenciesAssembly getDependencies() {
        return this.dependencies;
    }

    @Override // com.allegion.accesssdk.interfaces.AuthenticationManagement
    public boolean isAuthenticated() {
        return this.stateManager.getLocalIsAuthenticated();
    }

    @Override // com.allegion.accesssdk.interfaces.AuthenticationManagement
    public void authenticate(@NotNull BaseAuthenticateRequest request, @NotNull AuthenticateDelegate completion) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(completion, "completion");
        LoggingUtility.INSTANCE.logMethodEntry("authenticate", MapsKt.mapOf(new Pair[]{TuplesKt.to("request", request.toString()), TuplesKt.to("completion", completion.toString())}));
        transitionToAuthenticatingIfValid();
        this.stateManager.authenticationCleared();
        this.accountManager.clearSelectedAccount();
        try {
            AuthenticationElements authenticationElementsProcessAuthenticateRequest = processAuthenticateRequest(request);
            AuthenticationContext authenticationContext = null;
            if (this.accountManager.isEnrolled() || this.accountManager.confirmEnrollment()) {
                notifyDelegateOfStateChange(completion, AuthenticationState.SELECTING_CONNECTED_ACCOUNT);
                try {
                    if (!findAndSelectConnectedAccount(authenticationElementsProcessAuthenticateRequest.getIntegrationId(), authenticationElementsProcessAuthenticateRequest.getAssignmentIdentity())) {
                        try {
                            Account accountRetrieveAccount = this.accountManager.retrieveAccount();
                            if (accountRetrieveAccount.isEmpty()) {
                                Exception exc = new Exception();
                                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_RETRIEVE_MODEL;
                                StringHelper.Companion companion = StringHelper.INSTANCE;
                                MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.authenticate_failed_error_description), companion.getString(R.string.authenticate_failed_account_credentials_not_found_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
                                AlLog.e(mobileAccessException, "An unexpected Exception occurred while attempting to Authenticate: [" + mobileAccessException + "]", new Object[0]);
                                this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.ACCOUNT_RETRIEVAL_ACTION, new android.util.Pair("Description", companion.getString(R.string.retrieve_account_failed_error_description)));
                                attemptRecovery();
                                throw mobileAccessException;
                            }
                            this.authenticationContext = new AuthenticationContext(authenticationElementsProcessAuthenticateRequest, new WeakReference(completion));
                            notifyDelegateOfStateChange(completion, AuthenticationState.CREATING_CONNECTED_ACCOUNT);
                            try {
                                AuthenticationContext authenticationContext2 = this.authenticationContext;
                                if (authenticationContext2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("authenticationContext");
                                    authenticationContext2 = null;
                                }
                                UUID integrationId = authenticationContext2.getAuthenticationElements().getIntegrationId();
                                AuthenticationContext authenticationContext3 = this.authenticationContext;
                                if (authenticationContext3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("authenticationContext");
                                    authenticationContext3 = null;
                                }
                                CreateConnectedAccountRequest createConnectedAccountRequest = new CreateConnectedAccountRequest(accountRetrieveAccount, integrationId, authenticationContext3.getAuthenticationElements().getIdToken());
                                AuthenticationContext authenticationContext4 = this.authenticationContext;
                                if (authenticationContext4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("authenticationContext");
                                } else {
                                    authenticationContext = authenticationContext4;
                                }
                                createConnectedAccount(createConnectedAccountRequest, new CreateConnectedAccountDelegateImpl(this, authenticationContext));
                                return;
                            } catch (MobileAccessException e) {
                                AlLog.e(e, "An unexpected Exception occurred while attempting to Authenticate: " + e.getLocalizedMessage(), new Object[0]);
                                this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.CONNECTED_ACCOUNT_CREATION_ACTION, new android.util.Pair("Description", "The SDK encountered an error while attempting to retrieve an account."));
                                attemptRecovery();
                                throw new MobileAccessException(e, e.getMobileAccessExceptionType(), StringHelper.INSTANCE.getString(R.string.authenticate_failed_create_connected_account_error_description), e.getFailureReason(), e.getRecoverySuggestion(), null, 32, null);
                            }
                        } catch (MobileAccessException e2) {
                            AlLog.e(e2, "An unexpected Exception occurred while attempting to Authenticate: [" + e2 + "]", new Object[0]);
                            IAlEventTracker iAlEventTracker = this.analyticsProvider;
                            StringHelper.Companion companion2 = StringHelper.INSTANCE;
                            iAlEventTracker.failureEvent(ANALYTIC_TAG, AnalyticsConstants.AUTH_FAILURE_ACTION, new android.util.Pair("Description", companion2.getString(R.string.retrieve_account_failed_error_description)));
                            attemptRecovery();
                            throw new MobileAccessException(e2, e2.getMobileAccessExceptionType(), companion2.getString(R.string.authenticate_failed_retrieve_account_error_description), e2.getFailureReason(), e2.getRecoverySuggestion(), null, 32, null);
                        }
                    }
                    try {
                        updateAccessToken(authenticationElementsProcessAuthenticateRequest.getAccessToken());
                        this.stateManager.authenticationCompleted();
                        notifyDelegateOfStateChange(completion, AuthenticationState.COMPLETED);
                        transitionToIdle();
                        return;
                    } catch (MobileAccessException e3) {
                        AlLog.e(e3, "An unexpected Exception occurred while updating access token during Authenticate: [" + e3 + "]", new Object[0]);
                        this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.AUTH_FAILURE_ACTION, new android.util.Pair("Description", "The SDK encountered an error while attempting to update access token."));
                        attemptRecovery();
                        throw new MobileAccessException(e3, e3.getMobileAccessExceptionType(), StringHelper.INSTANCE.getString(R.string.authenticate_failed_update_access_token_error_description), e3.getFailureReason(), e3.getRecoverySuggestion(), null, 32, null);
                    }
                } catch (MobileAccessException e4) {
                    AlLog.e(e4, "An unexpected Exception occurred while attempting to Authenticate: " + e4.getLocalizedMessage(), new Object[0]);
                    this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.AUTH_FAILURE_ACTION, new android.util.Pair("Description", "The SDK encountered an error while finding and selecting a connected account."));
                    attemptRecovery();
                    throw new MobileAccessException(e4, e4.getMobileAccessExceptionType(), StringHelper.INSTANCE.getString(R.string.authenticate_failed_select_connected_account_error_description), e4.getFailureReason(), e4.getRecoverySuggestion(), null, 32, null);
                }
            }
            AlLog.d("SDK is not enrolled - attempting to enroll", new Object[0]);
            notifyDelegateOfStateChange(completion, AuthenticationState.ENROLLING);
            this.authenticationContext = new AuthenticationContext(authenticationElementsProcessAuthenticateRequest, new WeakReference(completion));
            EnrollmentRequest enrollmentRequest = new EnrollmentRequest(authenticationElementsProcessAuthenticateRequest.getIntegrationId(), authenticationElementsProcessAuthenticateRequest.getIdToken());
            EnrollmentManagement enrollmentManagement = this.enrollmentManager;
            AuthenticationContext authenticationContext5 = this.authenticationContext;
            if (authenticationContext5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authenticationContext");
            } else {
                authenticationContext = authenticationContext5;
            }
            enrollmentManagement.enrollDevice(enrollmentRequest, new EnrollDeviceDelegateImpl(this, authenticationContext));
        } catch (MobileAccessException e5) {
            AlLog.e("Cannot process authenticate request - error states:[" + e5 + "]", new Object[0]);
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.AUTH_FAILURE_ACTION, new android.util.Pair("Description", "The SDK encountered an exception while attempting to prepare authentication data"));
            attemptRecovery();
            throw e5;
        }
    }

    @Override // com.allegion.accesssdk.interfaces.AuthenticationManagement
    public void updateConnectedAccountAccessToken(@NotNull String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        transitionToUpdatingAccessTokenIfValid();
        try {
            updateAccessToken(accessToken);
            this.analyticsProvider.successEvent(ANALYTIC_TAG, AnalyticsConstants.UPDATE_ACCESS_TOKEN_SUCCEEDED_ACTION, new android.util.Pair("Description", "The access token was successfully updated."));
            transitionToIdle();
        } catch (MobileAccessException e) {
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.UPDATE_ACCESS_TOKEN_FAILURE_ACTION, new android.util.Pair("Description", "The SDK failed to update access token"));
            attemptRecovery();
            throw e;
        }
    }

    private final AuthenticationElements processAuthenticateRequest(BaseAuthenticateRequest authenticateRequest) {
        JWTClaim jWTClaim = JWTClaim.subjectClaim;
        short value = jWTClaim.getValue();
        JWTClaim jWTClaim2 = JWTClaim.emailClaim;
        short s = UShort.constructor-impl((short) (value | jWTClaim2.getValue()));
        UUID uuidEmpty = UUIDUtility.INSTANCE.empty();
        if (authenticateRequest instanceof ExtendedAuthenticateRequest) {
            ExtendedAuthenticateRequest extendedAuthenticateRequest = (ExtendedAuthenticateRequest) authenticateRequest;
            if (UUIDUtilityKt.isEmpty(extendedAuthenticateRequest.getIntegrationID())) {
                AlLog.e("Authenticate request contains invalid integration id", new Object[0]);
                Exception exc = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.INVALID_INTEGRATION_ID;
                StringHelper.Companion companion = StringHelper.INSTANCE;
                throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.invalid_integration_id_error_description), companion.getString(R.string.invalid_integration_id_failure_reason), companion.getString(R.string.retry_with_valid_integration_id_recovery_suggestion), null, 32, null);
            }
            uuidEmpty = extendedAuthenticateRequest.getIntegrationID();
        } else {
            s = UShort.constructor-impl((short) (s | JWTClaim.integrationIdClaim.getValue()));
        }
        Map<UShort, String> claims = JWTUtility.INSTANCE.m124parseClaimsi8woANY(authenticateRequest.getIdToken(), s).getClaims();
        String str = claims.get(UShort.box-impl(jWTClaim2.getValue()));
        if (str == null && (str = claims.get(UShort.box-impl(jWTClaim.getValue()))) == null) {
            AlLog.e("No assignmentIdentity could be found from provided JWT tokens", new Object[0]);
            Exception exc2 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.TOKEN_MISSING_REQUIRED_CLAIM;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.select_connected_account_failed_error_description), companion2.getString(R.string.id_token_missing_claim_failure_reason), companion2.getString(R.string.retry_with_valid_id_token_recovery_suggestion), null, 32, null);
        }
        if (UUIDUtilityKt.isEmpty(uuidEmpty)) {
            String str2 = claims.get(UShort.box-impl(JWTClaim.integrationIdClaim.getValue()));
            if (str2 == null) {
                AlLog.e("Unable to parse integrationId claim from id token - claim is missing", new Object[0]);
                Exception exc3 = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType3 = MobileAccessExceptionType.INVALID_INTEGRATION_ID;
                StringHelper.Companion companion3 = StringHelper.INSTANCE;
                throw new MobileAccessException(exc3, mobileAccessExceptionType3, companion3.getString(R.string.integration_id_missing_error_description), companion3.getString(R.string.id_token_missing_claim_failure_reason), companion3.getString(R.string.retry_with_valid_id_token_recovery_suggestion), null, 32, null);
            }
            try {
                uuidEmpty = UUID.fromString(str2);
                Intrinsics.checkNotNullExpressionValue(uuidEmpty, "fromString(...)");
            } catch (Exception e) {
                AlLog.e("Request idToken contains invalid integration id", new Object[0]);
                MobileAccessExceptionType mobileAccessExceptionType4 = MobileAccessExceptionType.INVALID_INTEGRATION_ID;
                StringHelper.Companion companion4 = StringHelper.INSTANCE;
                throw new MobileAccessException(e, mobileAccessExceptionType4, companion4.getString(R.string.invalid_integration_id_error_description), companion4.getString(R.string.id_token_missing_claim_failure_reason), companion4.getString(R.string.retry_with_valid_id_token_recovery_suggestion), null, 32, null);
            }
        }
        return new AuthenticationElements(str, uuidEmpty, authenticateRequest.getIdToken(), authenticateRequest.getAccessToken());
    }

    private final void createConnectedAccount(CreateConnectedAccountRequest createConnectedAccountRequest, CreateConnectedAccountDelegate completion) {
        AlLog.i("Processing create connected account request...", new Object[0]);
        try {
            this.enrollmentManager.createConnectedAccount(createConnectedAccountRequest, completion);
        } catch (MobileAccessException e) {
            AlLog.e(e, "Cannot process request to connect account account. error:[" + e + "]", new Object[0]);
            attemptRecovery();
            throw new MobileAccessException(e, e.getMobileAccessExceptionType(), StringHelper.INSTANCE.getString(R.string.retrieve_account_failed_error_description), e.getFailureReason(), e.getRecoverySuggestion(), null, 32, null);
        } catch (Exception e2) {
            AlLog.e(e2, "Cannot process request to create a connected account. error:[" + e2 + "]", new Object[0]);
            attemptRecovery();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.GENERAL_ERROR;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(e2, mobileAccessExceptionType, companion.getString(R.string.retrieve_account_failed_error_description), companion.getString(R.string.retrieve_account_failed_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    private final boolean findAndSelectConnectedAccount(UUID integrationId, String assignmentIdentity) {
        ConnectedAccount connectedAccountFindConnectedAccount = this.accountManager.findConnectedAccount(integrationId, assignmentIdentity);
        if (connectedAccountFindConnectedAccount.isEmpty()) {
            AlLog.d("No match was found for assignmentIdentity:[" + assignmentIdentity + "] and integrationId:[" + integrationId + "]", new Object[0]);
            return false;
        }
        try {
            this.accountManager.selectConnectedAccount(connectedAccountFindConnectedAccount.getID());
            return true;
        } catch (MobileAccessException unused) {
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.select_connected_account_failed_error_description), companion.getString(R.string.select_connected_account_failed_failure_reason), companion.getString(R.string.reinitialize_recovery_suggestion), null, 32, null);
            AlLog.e("an Exception occurred while selecting the requested connected account - error states:[" + mobileAccessException + "]", new Object[0]);
            throw mobileAccessException;
        }
    }

    private final void updateAccessToken(String accessToken) {
        try {
            this.accountManager.updateAccessToken(accessToken);
        } catch (MobileAccessException e) {
            AlLog.e(e, "Cannot process request to select connected account - error:[" + e + "]", new Object[0]);
            throw new MobileAccessException(e, e.getMobileAccessExceptionType(), StringHelper.INSTANCE.getString(R.string.update_access_token_failed_error_description), e.getFailureReason(), e.getRecoverySuggestion(), null, 32, null);
        } catch (Exception e2) {
            AlLog.e(e2, "The SDK encountered an unknown Exception while attempting to update the Access Token via the AccountManager: [" + e2.getLocalizedMessage() + "]", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.UNABLE_TO_UPDATE_ACCESS_TOKEN;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(e2, mobileAccessExceptionType, companion.getString(R.string.update_access_token_failed_error_description), companion.getString(R.string.update_access_token_failed_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    private final void transitionToAuthenticatingIfValid() {
        transitionToState(MobileAccessBLEState.AUTHENTICATING);
        if (this.stateManager.getLocalIsInitialized()) {
            return;
        }
        AlLog.e("An attempt was made to authenticate the SDK prior to initialization", new Object[0]);
        Exception exc = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion = StringHelper.INSTANCE;
        MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_authenticate_error_description), companion.getString(R.string.not_initialized_failure_reason), companion.getString(R.string.initialize_the_sdk_recovery_suggestion), null, 32, null);
        this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.AUTH_FAILURE_ACTION, new android.util.Pair("Description", "The SDK was not initialized prior to a request to authenticate"));
        attemptRecovery();
        throw mobileAccessException;
    }

    private final void transitionToUpdatingAccessTokenIfValid() {
        transitionToState(MobileAccessBLEState.UPDATING_CONNECTED_ACCOUNT_ACCESS_TOKEN);
        if (!this.stateManager.getLocalIsInitialized()) {
            AlLog.e("An attempt was made to update access token prior to initialization", new Object[0]);
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.update_access_token_failed_error_description), companion.getString(R.string.not_initialized_failure_reason), companion.getString(R.string.initialize_the_sdk_recovery_suggestion), null, 32, null);
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.UPDATE_ACCESS_TOKEN_FAILURE_ACTION, new android.util.Pair("Description", "The SDK was not initialized prior to a request to update access token"));
            attemptRecovery();
            throw mobileAccessException;
        }
        if (this.stateManager.getLocalIsAuthenticated()) {
            return;
        }
        AlLog.e("An attempt was made to update access token prior to authentication", new Object[0]);
        Exception exc2 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        MobileAccessException mobileAccessException2 = new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.update_access_token_failed_error_description), companion2.getString(R.string.not_authenticated_failure_reason), companion2.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
        this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.UPDATE_ACCESS_TOKEN_FAILURE_ACTION, new android.util.Pair("Description", "The SDK was not authenticated prior to a request to update access token"));
        attemptRecovery();
        throw mobileAccessException2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void transitionToIdle() {
        MobileAccessBLEStateManagement mobileAccessBLEStateManagement = this.stateManager;
        MobileAccessBLEState mobileAccessBLEState = MobileAccessBLEState.IDLE;
        StateManager.TransitionResult transitionResultTransitionToState = mobileAccessBLEStateManagement.transitionToState(mobileAccessBLEState);
        if (!transitionResultTransitionToState.getTransitionResult() || transitionResultTransitionToState.getPreTransitionState() == mobileAccessBLEState) {
            AlLog.e("Failed to transition to idle state.", new Object[0]);
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.ILLEGAL_STATE;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_transition_to_idle_error_description), companion.getString(R.string.unable_to_transition_to_idle_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    private final void transitionToState(MobileAccessBLEState state) {
        StateManager.TransitionResult transitionResultTransitionToState = this.stateManager.transitionToState(state);
        if (transitionResultTransitionToState.getPreTransitionState() == state) {
            AlLog.e("Already in the " + state.name() + " state.", new Object[0]);
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, state.name(), new android.util.Pair("Description", "Already in the " + state.name() + " state."));
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.ILLEGAL_STATE;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_transition_states_error_description), companion.getString(R.string.already_in_selected_state_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        if (transitionResultTransitionToState.getTransitionResult()) {
            return;
        }
        AlLog.e("Failed to transition to " + state.name() + " state.", new Object[0]);
        this.analyticsProvider.failureEvent(ANALYTIC_TAG, state.name(), new android.util.Pair("Description", "Failed to transition to the " + state.name() + " state."));
        Exception exc2 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.ILLEGAL_STATE;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        throw new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.transition_to_specific_state_failed_error_description, state.name()), companion2.getString(R.string.transition_to_specific_state_failed_failure_reason, state.name()), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
    }

    private final void attemptRecovery() {
        AlLog.d("Attempting to recover from error state", new Object[0]);
        try {
            transitionToIdle();
        } catch (MobileAccessException unused) {
            AlLog.e("Unable to transition to '" + MobileAccessBLEState.IDLE + "' state - SDK instance may be an in unknown / incorrect state", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.AuthenticationManager$notifyDelegateOfStateChange$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.AuthenticationManager$notifyDelegateOfStateChange$1", f = "AuthenticationManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthenticateDelegate $authenticationDelegate;
        final /* synthetic */ AuthenticationState $newState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00621(AuthenticateDelegate authenticateDelegate, AuthenticationState authenticationState, Continuation<? super C00621> continuation) {
            super(2, continuation);
            this.$authenticationDelegate = authenticateDelegate;
            this.$newState = authenticationState;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C00621 c00621 = new C00621(this.$authenticationDelegate, this.$newState, continuation);
            c00621.L$0 = obj;
            return c00621;
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Unit unit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthenticateDelegate authenticateDelegate = this.$authenticationDelegate;
            if (authenticateDelegate != null) {
                authenticateDelegate.authenticate(this.$newState);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                AlLog.w("An Authenticate Delegate in AuthenticationManager was unexpectedly nullified - the SDK is unable to report a state change:[" + this.$newState + "].", new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDelegateOfStateChange(AuthenticateDelegate authenticationDelegate, AuthenticationState newState) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00621(authenticationDelegate, newState, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.AuthenticationManager$notifyDelegateOfError$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.AuthenticationManager$notifyDelegateOfError$1", f = "AuthenticationManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthenticateDelegate $authenticationDelegate;
        final /* synthetic */ MobileAccessException $error;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AuthenticateDelegate authenticateDelegate, MobileAccessException mobileAccessException, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$authenticationDelegate = authenticateDelegate;
            this.$error = mobileAccessException;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$authenticationDelegate, this.$error, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Unit unit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthenticateDelegate authenticateDelegate = this.$authenticationDelegate;
            if (authenticateDelegate != null) {
                authenticateDelegate.authenticate(this.$error);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                AlLog.w("An Authenticate Delegate in AuthenticationManager was unexpectedly nullified - the SDK is unable to report an exception:[" + this.$error + "].", new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDelegateOfError(AuthenticateDelegate authenticationDelegate, MobileAccessException error) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(authenticationDelegate, error, null), 2, (Object) null);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/allegion/accesssdk/managers/AuthenticationManager$EnrollDeviceDelegateImpl;", "Lcom/allegion/accesssdk/interfaces/EnrollDeviceDelegate;", "authenticationContext", "Lcom/allegion/accesssdk/models/AuthenticationContext;", "(Lcom/allegion/accesssdk/managers/AuthenticationManager;Lcom/allegion/accesssdk/models/AuthenticationContext;)V", "getAuthenticationContext", "()Lcom/allegion/accesssdk/models/AuthenticationContext;", "enrollDevice", "", "failed", "Lcom/allegion/accesssdk/exceptions/MobileAccessException;", "succeeded", "Lcom/allegion/accesssdk/models/responses/EnrollmentResponse;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class EnrollDeviceDelegateImpl implements EnrollDeviceDelegate {

        @NotNull
        private final AuthenticationContext authenticationContext;
        final /* synthetic */ AuthenticationManager this$0;

        public EnrollDeviceDelegateImpl(@NotNull AuthenticationManager authenticationManager, AuthenticationContext authenticationContext) {
            Intrinsics.checkNotNullParameter(authenticationContext, "authenticationContext");
            this.this$0 = authenticationManager;
            this.authenticationContext = authenticationContext;
        }

        @NotNull
        public final AuthenticationContext getAuthenticationContext() {
            return this.authenticationContext;
        }

        @Override // com.allegion.accesssdk.interfaces.EnrollDeviceDelegate
        public void enrollDevice(@NotNull EnrollmentResponse succeeded) {
            Intrinsics.checkNotNullParameter(succeeded, "succeeded");
            AlLog.d("Received success response while attempting enrollment - enrollmentResponse:[" + succeeded + "]", new Object[0]);
            if (this.authenticationContext.getAuthenticateDelegate().get() == null) {
                AlLog.e("there is no AuthenticationDelegate available during enrollment success, and therefore nothing to report results to", new Object[0]);
            }
            try {
                this.this$0.accountManager.storeEnrollmentResult(new EnrollmentResult(succeeded.getAccount(), new ConnectedAccount(succeeded.getConnectedAccountCore(), this.authenticationContext.getAuthenticationElements().getAccessToken())));
                this.this$0.analyticsProvider.successEvent(AuthenticationManager.ANALYTIC_TAG, AnalyticsConstants.ENROLLMENT_STORAGE_SUCCESS_ACTION, new android.util.Pair("Description", "The enroll device result was successfully stored."));
                this.this$0.notifyDelegateOfStateChange(this.authenticationContext.getAuthenticateDelegate().get(), AuthenticationState.SELECTING_CONNECTED_ACCOUNT);
                try {
                    this.this$0.accountManager.selectConnectedAccount(succeeded.getConnectedAccountCore().getID());
                    this.this$0.analyticsProvider.successEvent(AuthenticationManager.ANALYTIC_TAG, AnalyticsConstants.ENROLLMENT_CONNECTED_ACCOUNT_SELECT_SUCCESS_ACTION, new android.util.Pair("Description", "A connected account was successfully selected post-enrollment."));
                    this.this$0.stateManager.authenticationCompleted();
                    this.this$0.notifyDelegateOfStateChange(this.authenticationContext.getAuthenticateDelegate().get(), AuthenticationState.COMPLETED);
                    try {
                        this.this$0.transitionToIdle();
                        this.this$0.analyticsProvider.successEvent(AuthenticationManager.ANALYTIC_TAG, AnalyticsConstants.AUTH_SUCCEEDED_ACTION, new android.util.Pair("Description", "Authentication enrollment flow completed successfully"));
                    } catch (MobileAccessException unused) {
                        AlLog.e("Encountered an error while attempting to select a connected account post-enrollment", new Object[0]);
                        Exception exc = new Exception();
                        MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                        StringHelper.Companion companion = StringHelper.INSTANCE;
                        this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_transition_to_idle_error_description), companion.getString(R.string.unable_to_transition_to_idle_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null));
                    }
                } catch (MobileAccessException e) {
                    AlLog.e("Encountered an error while attempting to select a connected account post-enrollment - error states:[" + e + "]", new Object[0]);
                    MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
                    StringHelper.Companion companion2 = StringHelper.INSTANCE;
                    this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), new MobileAccessException(e, mobileAccessExceptionType2, companion2.getString(R.string.select_connected_account_failed_error_description), companion2.getString(R.string.select_connected_account_failed_failure_reason), companion2.getString(R.string.reattempt_authentication_recovery_suggestion), null, 32, null));
                    try {
                        this.this$0.transitionToIdle();
                    } catch (MobileAccessException e2) {
                        AlLog.e(e2, "Unable to reset state to idle after successful Device Enrollment - error:[" + e2 + "]", new Object[0]);
                        this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), e2);
                    }
                }
            } catch (MobileAccessException e3) {
                AlLog.e(e3, "Encountered an error while attempting to store enrollment result", new Object[0]);
                MobileAccessExceptionType mobileAccessExceptionType3 = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
                StringHelper.Companion companion3 = StringHelper.INSTANCE;
                this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), new MobileAccessException(e3, mobileAccessExceptionType3, companion3.getString(R.string.unable_to_complete_enrollment_error_description), companion3.getString(R.string.store_enrollment_result_failed_failure_reason), companion3.getString(R.string.reattempt_authentication_recovery_suggestion), null, 32, null));
                try {
                    this.this$0.transitionToIdle();
                } catch (MobileAccessException e4) {
                    AlLog.e(e4, "Unable to reset state to idle after successful Device Enrollment - error:[" + e4 + "]", new Object[0]);
                    this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), e4);
                }
            }
        }

        @Override // com.allegion.accesssdk.interfaces.EnrollDeviceDelegate
        public void enrollDevice(@NotNull MobileAccessException failed) {
            Intrinsics.checkNotNullParameter(failed, "failed");
            AlLog.e("Received an error while attempting enrollment - error states:[" + failed + "]", new Object[0]);
            this.this$0.analyticsProvider.failureEvent(AuthenticationManager.ANALYTIC_TAG, AnalyticsConstants.AUTH_FAILURE_ACTION, new android.util.Pair("Description", "The SDK encountered an error while attempting to enroll"));
            if (this.authenticationContext.getAuthenticateDelegate().get() == null) {
                AlLog.w("there is no AuthenticationDelegate available during enrollment failure, and therefore nothing to report results to", new Object[0]);
            }
            this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), failed);
            try {
                this.this$0.transitionToIdle();
            } catch (MobileAccessException e) {
                AlLog.e(e, "Unable to reset state to idle after failure of Device Enrollment - error:[" + e + "]", new Object[0]);
                this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), e);
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/allegion/accesssdk/managers/AuthenticationManager$CreateConnectedAccountDelegateImpl;", "Lcom/allegion/accesssdk/delegates/CreateConnectedAccountDelegate;", "authenticationContext", "Lcom/allegion/accesssdk/models/AuthenticationContext;", "(Lcom/allegion/accesssdk/managers/AuthenticationManager;Lcom/allegion/accesssdk/models/AuthenticationContext;)V", "getAuthenticationContext", "()Lcom/allegion/accesssdk/models/AuthenticationContext;", "createConnectedAccount", "", "failed", "Lcom/allegion/accesssdk/exceptions/MobileAccessException;", "succeeded", "Lcom/allegion/accesssdk/models/responses/CreateConnectedAccountResponse;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class CreateConnectedAccountDelegateImpl implements CreateConnectedAccountDelegate {

        @NotNull
        private final AuthenticationContext authenticationContext;
        final /* synthetic */ AuthenticationManager this$0;

        public CreateConnectedAccountDelegateImpl(@NotNull AuthenticationManager authenticationManager, AuthenticationContext authenticationContext) {
            Intrinsics.checkNotNullParameter(authenticationContext, "authenticationContext");
            this.this$0 = authenticationManager;
            this.authenticationContext = authenticationContext;
        }

        @NotNull
        public final AuthenticationContext getAuthenticationContext() {
            return this.authenticationContext;
        }

        @Override // com.allegion.accesssdk.delegates.CreateConnectedAccountDelegate
        public void createConnectedAccount(@NotNull CreateConnectedAccountResponse succeeded) {
            Intrinsics.checkNotNullParameter(succeeded, "succeeded");
            AlLog.d("Received a success response while creating the connected account - connectAccountResponse:[" + succeeded + "]", new Object[0]);
            try {
                this.this$0.accountManager.storeConnectedAccount(new ConnectedAccount(succeeded.getConnectedAccountCore(), this.authenticationContext.getAuthenticationElements().getAccessToken()));
                this.this$0.notifyDelegateOfStateChange(this.authenticationContext.getAuthenticateDelegate().get(), AuthenticationState.SELECTING_CONNECTED_ACCOUNT);
                try {
                    this.this$0.accountManager.selectConnectedAccount(succeeded.getConnectedAccountCore().getID());
                    this.this$0.stateManager.authenticationCompleted();
                    this.this$0.notifyDelegateOfStateChange(this.authenticationContext.getAuthenticateDelegate().get(), AuthenticationState.COMPLETED);
                    AlLog.d("Enroll device completion listener has completed successfully", new Object[0]);
                    try {
                        this.this$0.transitionToIdle();
                    } catch (MobileAccessException e) {
                        AlLog.e(e, "Unable to reset state to idle after successful Connected Account creation - error:[" + e + "]", new Object[0]);
                        this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), e);
                    }
                } catch (MobileAccessException e2) {
                    AlLog.e(e2, "Unable to Select a Connected Account after successfully creating a Connected Account - error:[" + e2 + "]", new Object[0]);
                    this.this$0.analyticsProvider.failureEvent(AuthenticationManager.ANALYTIC_TAG, AnalyticsConstants.SELECT_CONNECTED_ACCOUNT_ACTION, new android.util.Pair("Description", StringHelper.INSTANCE.getString(R.string.select_connected_account_failed_error_description)));
                    try {
                        this.this$0.transitionToIdle();
                    } catch (MobileAccessException e3) {
                        AlLog.e(e3, "Unable to reset state to idle after successful Connected Account creation - error:[" + e3 + "]", new Object[0]);
                        this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), e3);
                    }
                    this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), e2);
                }
            } catch (Exception e4) {
                AlLog.e(e4, "Unable to store createConnectedAccount result - error:[" + e4 + "]", new Object[0]);
                this.this$0.analyticsProvider.failureEvent(AuthenticationManager.ANALYTIC_TAG, AnalyticsConstants.CONNECTED_ACCOUNT_STORAGE_ACTION, new android.util.Pair("Description", "The SDK encountered an error while attempting to store a connected account."));
                try {
                    this.this$0.transitionToIdle();
                } catch (MobileAccessException e5) {
                    AlLog.e(e5, "Unable to reset state to idle after successful Connected Account creation - error:[" + e5 + "]", new Object[0]);
                    this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), e5);
                }
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.FAILED_TO_STORE_MODEL;
                StringHelper.Companion companion = StringHelper.INSTANCE;
                this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), new MobileAccessException(e4, mobileAccessExceptionType, companion.getString(R.string.store_connected_account_failed_error_description), companion.getString(R.string.store_connected_account_failed_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null));
            }
        }

        @Override // com.allegion.accesssdk.delegates.CreateConnectedAccountDelegate
        public void createConnectedAccount(@NotNull MobileAccessException failed) {
            Intrinsics.checkNotNullParameter(failed, "failed");
            AlLog.e(failed, "Received failure response while creating a Connected Account - error:[" + failed + "]", new Object[0]);
            this.this$0.analyticsProvider.failureEvent(AuthenticationManager.ANALYTIC_TAG, AnalyticsConstants.AUTH_FAILURE_ACTION, new android.util.Pair("Description", "The SDK encountered an error while attempting to create a connected account"));
            this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), failed);
            try {
                this.this$0.transitionToIdle();
            } catch (MobileAccessException e) {
                AlLog.e(e, "Unable to reset state to idle after failed Connected Account creation - error:[" + e + "]", new Object[0]);
                this.this$0.notifyDelegateOfError(this.authenticationContext.getAuthenticateDelegate().get(), e);
            }
        }
    }
}
