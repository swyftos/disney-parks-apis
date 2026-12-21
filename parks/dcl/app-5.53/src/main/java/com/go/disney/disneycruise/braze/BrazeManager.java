package com.go.disney.disneycruise.braze;

import com.braze.BrazeUser;
import com.braze.IBraze;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrazeManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/braze/BrazeManager;", "", "iBrazeInstance", "Lcom/braze/IBraze;", "brazeNewRelicAnalytics", "Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;", "<init>", "(Lcom/braze/IBraze;Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;)V", "changeUser", "", "userId", "", "setUserAttribute", "attribute", "Lcom/go/disney/disneycruise/braze/BrazeUserAttribute;", "value", "", "setBooleanBrazeUserAttribute", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class BrazeManager {
    private final BrazeNewRelicAnalytics brazeNewRelicAnalytics;
    private final IBraze iBrazeInstance;
    public static final int $stable = 8;

    @Inject
    public BrazeManager(IBraze iBraze, BrazeNewRelicAnalytics brazeNewRelicAnalytics) {
        Intrinsics.checkNotNullParameter(iBraze, "iBrazeInstance");
        Intrinsics.checkNotNullParameter(brazeNewRelicAnalytics, "brazeNewRelicAnalytics");
        this.iBrazeInstance = iBraze;
        this.brazeNewRelicAnalytics = brazeNewRelicAnalytics;
    }

    public final void changeUser(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        BrazeUser currentUser = this.iBrazeInstance.getCurrentUser();
        if (!Intrinsics.areEqual(currentUser != null ? currentUser.getUserId() : null, userId)) {
            this.iBrazeInstance.changeUser(userId);
            BrazeUser currentUser2 = this.iBrazeInstance.getCurrentUser();
            this.brazeNewRelicAnalytics.trackChangeUserEvent(userId);
            StringBuilder sb = new StringBuilder();
            sb.append("Braze user is now: ");
            sb.append(currentUser2 != null ? currentUser2.getUserId() : null);
            sb.append(')');
            LogInstrumentation.d("BrazeManager", sb.toString());
        }
        setBooleanBrazeUserAttribute(BrazeUserAttribute.LOGGED_IN, true);
        this.iBrazeInstance.requestImmediateDataFlush();
    }

    public final void setUserAttribute(BrazeUserAttribute attribute, boolean value) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        setBooleanBrazeUserAttribute(attribute, value);
        this.iBrazeInstance.requestImmediateDataFlush();
    }

    private final void setBooleanBrazeUserAttribute(BrazeUserAttribute attribute, boolean value) {
        String key = attribute.getKey();
        BrazeUser currentUser = this.iBrazeInstance.getCurrentUser();
        boolean customUserAttribute = currentUser != null ? currentUser.setCustomUserAttribute(key, value) : false;
        BrazeUser currentUser2 = this.iBrazeInstance.getCurrentUser();
        this.brazeNewRelicAnalytics.trackSetUserAttributeEnabled(key, value, currentUser2 != null ? currentUser2.getUserId() : null, customUserAttribute);
    }
}
