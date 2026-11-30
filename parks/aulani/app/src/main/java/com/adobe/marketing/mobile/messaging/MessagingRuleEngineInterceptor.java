package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.RuleReevaluationInterceptor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessagingRuleEngineInterceptor.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/MessagingRuleEngineInterceptor;", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleReevaluationInterceptor;", "()V", "onReevaluationTriggered", "", "event", "Lcom/adobe/marketing/mobile/Event;", "revaluableRules", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "callback", "Lcom/adobe/marketing/mobile/AdobeCallback;", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MessagingRuleEngineInterceptor implements RuleReevaluationInterceptor {
    public static final int $stable = 0;

    @Override // com.adobe.marketing.mobile.launch.rulesengine.RuleReevaluationInterceptor
    public void onReevaluationTriggered(Event event, List<LaunchRule> revaluableRules, AdobeCallback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(revaluableRules, "revaluableRules");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IamRefreshHandler.INSTANCE.refreshInAppMessages(callback);
    }
}
