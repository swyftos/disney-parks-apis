package com.assaabloy.mobilekeys.api;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.internal.MobileKeysFactory;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.api.secureelement.SecureElementConnection;
import java.util.Queue;
import java.util.concurrent.Executor;
import νεββρλνλοϕγώγθθ.ήήςςήςή;
import νεββρλνλοϕγώγθθ.ααααααδ;
import νεββρλνλοϕγώγθθ.ααδααδδ;
import νεββρλνλοϕγώγθθ.αδαδδδδ;
import νεββρλνλοϕγώγθθ.κκϏϏϏκκ;
import νεββρλνλοϕγώγθθ.κϏκϏϏκκ;
import νεββρλνλοϕγώγθθ.όόόόόϕό;
import νεββρλνλοϕγώγθθ.όόϕϕϕόό;
import νεββρλνλοϕγώγθθ.όϕϕϕϕόό;
import νεββρλνλοϕγώγθθ.όϕϕϕϕόϕ;
import νεββρλνλοϕγώγθθ.ϖχχχϖχϖ;
import νεββρλνλοϕγώγθθ.ϖχχϖχχχ;
import νεββρλνλοϕγώγθθ.ϖχχϖχχϖ;
import νεββρλνλοϕγώγθθ.ϖχχϖϖχϖ;
import νεββρλνλοϕγώγθθ.ϖχϖχχχχ;
import νεββρλνλοϕγώγθθ.ϖχϖχχϖχ;
import νεββρλνλοϕγώγθθ.ϖχϖϖχχϖ;
import νεββρλνλοϕγώγθθ.ϖϖχϖχχχ;
import νεββρλνλοϕγώγθθ.ϖϖχϖϖϖχ;
import νεββρλνλοϕγώγθθ.ϖϖϖχχχϖ;
import νεββρλνλοϕγώγθθ.ϖϖϖϖχχχ;
import νεββρλνλοϕγώγθθ.ϖϖϖϖχχϖ;
import νεββρλνλοϕγώγθθ.ϖϖϖϖχϖϖ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class MobileKeysApi implements MobileKeysFactory {
    private ApiConfiguration apiConfiguration;
    private Context context;
    private ϖχϖϖχχϖ deviceHelper;
    private ϖχχϖχχϖ dynamicGuards;
    private boolean initialized;
    private ϖχχϖχχχ migrateTaskFactory;
    private MobileKeys mobileKeys;
    private ϖχχχϖχϖ networkStateChecker;
    private ReaderConnectionController readerConnectionController;
    private ScanConfiguration scanConfiguration;
    private final Executor uiThreadExecutor;

    private static class Holder {
        static final MobileKeysApi instance = new MobileKeysApi();

        private Holder() {
        }
    }

    private MobileKeysApi() {
        this.uiThreadExecutor = new ϖχχϖϖχϖ();
    }

    private void assertInitialized() {
        if (!isInitialized()) {
            throw new IllegalStateException("Mobile Keys SDK not initialized");
        }
    }

    private void assertNotDebugSdkOnReleaseBuild(Context context) {
        if (!ήήςςήςή.ЪЪЪЪ042AЪЪ(context) && ήήςςήςή.Ъ042AЪЪ042AЪЪ()) {
            throw new DebugSdkDetectedError("A non-debuggable build can not be used with a debug build of the SDK");
        }
    }

    private void assertNotInitialized() {
        if (isInitialized()) {
            throw new IllegalStateException("Mobile Keys SDK already initialized");
        }
    }

    public static DeviceEligibility checkEligibility(Context context) throws DeviceEligibilityException {
        return ϖϖϖϖχχϖ.хххх04450445х(context);
    }

    private void clearInvitationCode() {
        try {
            if (this.mobileKeys.isEndpointSetupComplete()) {
                this.deviceHelper.ххх0445044504450445((String) null);
            }
        } catch (MobileKeysException unused) {
        }
    }

    private ϖχχϖχχϖ createDynamicInstrumentationDetection(Context context) {
        return new ϖϖϖχχχϖ(context);
    }

    private MobileKeys createMobileKeys() {
        this.dynamicGuards.ЊЊЊ040AЊЊЊ();
        assertInitialized();
        κϏκϏϏκκ r6 = createEventManager();
        this.migrateTaskFactory = new ϖχχϖχχχ(this.context, r6);
        SecureElementConnection secureElementConnectionCreateSecureElement = createSecureElement(r6);
        όόϕϕϕόό r2 = new όόϕϕϕόό(secureElementConnectionCreateSecureElement, this.dynamicGuards);
        ααααααδ r1 = new ααααααδ(r2, createAsyncTaskRunner(), this.apiConfiguration, createSeosTsmCommunicationQueue(), r6, this.deviceHelper, this.networkStateChecker, this.migrateTaskFactory, new όόόόόϕό(r2), new όϕϕϕϕόό(r2, this.deviceHelper, this.apiConfiguration.environment()), this.uiThreadExecutor, this.apiConfiguration.environment() != null ? new ϖϖϖϖχχχ(this.apiConfiguration.environment()) : new ϖϖϖϖχχχ(), this.dynamicGuards);
        secureElementConnectionCreateSecureElement.registerListener(r1);
        this.deviceHelper.хххх044504450445(r1);
        return r1;
    }

    public static DeviceEligibility defaultEligibility(Context context) {
        return ϖϖϖϖχχϖ.х0445хх04450445х(context);
    }

    public static MobileKeysApi getInstance() {
        return Holder.instance;
    }

    αδαδδδδ createAsyncTaskRunner() {
        return new ϖϖϖϖχϖϖ(this.uiThreadExecutor);
    }

    κϏκϏϏκκ createEventManager() {
        assertInitialized();
        this.apiConfiguration.applicationId();
        return new κκϏϏϏκκ();
    }

    ReaderConnectionController createReaderConnectionController() {
        assertInitialized();
        return new ααδααδδ(this.context, this.scanConfiguration, this.apiConfiguration.nfcParameters(), new ϖχϖχχχχ(this.apiConfiguration.networkParameters(), ϖϖχϖϖϖχ.Њ040AЊЊЊ040AЊ(this.context)));
    }

    SecureElementConnection createSecureElement(κϏκϏϏκκ r2) {
        assertInitialized();
        return new όϕϕϕϕόϕ(this.context).з0437з0437зз0437(r2);
    }

    Queue<ϖϖχϖχχχ> createSeosTsmCommunicationQueue() {
        assertInitialized();
        return new ϖχϖχχϖχ(this.context);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.MobileKeysFactory
    public final synchronized MobileKeys getMobileKeys() {
        assertInitialized();
        try {
            if (this.mobileKeys == null) {
                this.mobileKeys = createMobileKeys();
                this.migrateTaskFactory.ѬѬ046CѬ046CѬѬ().ї04570457їїї0457();
                clearInvitationCode();
            }
        } catch (ApiException e) {
            throw new IllegalStateException("Not initialized", e);
        }
        return this.mobileKeys;
    }

    public synchronized ReaderConnectionController getReaderConnectionController() {
        assertInitialized();
        if (this.readerConnectionController == null) {
            this.readerConnectionController = createReaderConnectionController();
        }
        return this.readerConnectionController;
    }

    public void initialize(Context context, ApiConfiguration apiConfiguration, ScanConfiguration scanConfiguration) {
        this.dynamicGuards = createDynamicInstrumentationDetection(context);
        assertNotDebugSdkOnReleaseBuild(context);
        assertNotInitialized();
        this.deviceHelper = new ϖχϖϖχχϖ(context);
        this.context = context.getApplicationContext();
        this.scanConfiguration = scanConfiguration;
        this.apiConfiguration = apiConfiguration;
        this.networkStateChecker = new ϖχχχϖχϖ(context);
        this.initialized = true;
    }

    public synchronized boolean isInitialized() {
        return this.initialized;
    }
}
