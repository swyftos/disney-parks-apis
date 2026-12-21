package com.go.disney.disneycruise.identity;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.edge.identity.AuthenticatedState;
import com.adobe.marketing.mobile.edge.identity.Identity;
import com.adobe.marketing.mobile.edge.identity.IdentityItem;
import com.adobe.marketing.mobile.edge.identity.IdentityMap;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdobeIdentityHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\u00052\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00050\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0010\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "", "<init>", "()V", "sendIdentityMapEvent", "", "authenticatedState", "Lcom/adobe/marketing/mobile/edge/identity/AuthenticatedState;", "authId", "", "authType", "Lcom/go/disney/disneycruise/identity/AuthType;", "getExperienceCloudId", "onComplete", "Lkotlin/Function1;", "updateIdentity", "resetIdentities", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AdobeIdentityHelper {
    @Inject
    public AdobeIdentityHelper() {
    }

    public final void sendIdentityMapEvent(final AuthenticatedState authenticatedState, String authId, AuthType authType) {
        Intrinsics.checkNotNullParameter(authenticatedState, "authenticatedState");
        Intrinsics.checkNotNullParameter(authId, "authId");
        Intrinsics.checkNotNullParameter(authType, "authType");
        getExperienceCloudId(new Function1() { // from class: com.go.disney.disneycruise.identity.AdobeIdentityHelper$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return AdobeIdentityHelper.sendIdentityMapEvent$lambda$1(authenticatedState, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendIdentityMapEvent$lambda$1(AuthenticatedState authenticatedState, String str) {
        if (str != null) {
            IdentityItem identityItem = new IdentityItem(str, authenticatedState, false);
            IdentityMap identityMap = new IdentityMap();
            identityMap.addItem(identityItem, "ECID");
            Identity.updateIdentities(identityMap);
        }
        return Unit.INSTANCE;
    }

    private final void getExperienceCloudId(final Function1<? super String, Unit> onComplete) {
        synchronized (this) {
            Identity.getExperienceCloudId(new AdobeCallback() { // from class: com.go.disney.disneycruise.identity.AdobeIdentityHelper$$ExternalSyntheticLambda3
                public final void call(Object obj) {
                    onComplete.invoke((String) obj);
                }
            });
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void updateIdentity(String authId, AuthType authType) {
        Intrinsics.checkNotNullParameter(authType, "authType");
        Task instanceId = FirebaseInstanceId.getInstance().getInstanceId();
        final Function1 function1 = new Function1() { // from class: com.go.disney.disneycruise.identity.AdobeIdentityHelper$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return AdobeIdentityHelper.updateIdentity$lambda$4((InstanceIdResult) obj);
            }
        };
        instanceId.addOnSuccessListener(new OnSuccessListener() { // from class: com.go.disney.disneycruise.identity.AdobeIdentityHelper$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        });
        AuthenticatedState authenticatedState = AuthenticatedState.AUTHENTICATED;
        if (authId == null) {
            authId = "";
        }
        sendIdentityMapEvent(authenticatedState, authId, authType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateIdentity$lambda$4(InstanceIdResult instanceIdResult) {
        MobileCore.setPushIdentifier(instanceIdResult.getToken());
        return Unit.INSTANCE;
    }

    public final void resetIdentities(String authId, AuthType authType) {
        Intrinsics.checkNotNullParameter(authType, "authType");
        MobileCore.resetIdentities();
        updateIdentity(authId, authType);
    }
}
