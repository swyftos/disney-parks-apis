package com.go.disney.disneycruise.athome.profile.usecase;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Profile;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.ewcs.EwcsFetchTrigger;
import com.go.disney.disneycruise.athome.ewcs.EwcsIntegrationCoordinator;
import com.go.disney.disneycruise.athome.profile.ProfileEventHandler;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.OneTrustHelper;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: compiled from: ReinitOneTrustWithCountryUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0012H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase;", "", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "profileEventHandlerProvider", "Ljavax/inject/Provider;", "Lcom/go/disney/disneycruise/athome/profile/ProfileEventHandler;", "oneTrustHelper", "Lcom/go/disney/disneycruise/util/OneTrustHelper;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "ewcsIntegrationCoordinator", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Ljavax/inject/Provider;Lcom/go/disney/disneycruise/util/OneTrustHelper;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/athome/ewcs/EwcsIntegrationCoordinator;)V", "execute", "", AnalyticsConstants.KEY_SWID, "", "trigger", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchTrigger;", "(Ljava/lang/String;Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchTrigger;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCountryCode", "countryCode", "resolveCountryCode", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nReinitOneTrustWithCountryUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReinitOneTrustWithCountryUseCase.kt\ncom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n295#3,2:93\n*S KotlinDebug\n*F\n+ 1 ReinitOneTrustWithCountryUseCase.kt\ncom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase\n*L\n82#1:93,2\n*E\n"})
public final class ReinitOneTrustWithCountryUseCase {
    public static final int $stable = 8;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AuthenticationManager authenticationManager;
    private final EwcsIntegrationCoordinator ewcsIntegrationCoordinator;
    private final OneTrustHelper oneTrustHelper;
    private final Provider<ProfileEventHandler> profileEventHandlerProvider;

    @Inject
    public ReinitOneTrustWithCountryUseCase(AuthenticationManager authenticationManager, Provider<ProfileEventHandler> provider, OneTrustHelper oneTrustHelper, AtHomeConfigPreference atHomeConfigPreference, EwcsIntegrationCoordinator ewcsIntegrationCoordinator) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(provider, "profileEventHandlerProvider");
        Intrinsics.checkNotNullParameter(oneTrustHelper, "oneTrustHelper");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(ewcsIntegrationCoordinator, "ewcsIntegrationCoordinator");
        this.authenticationManager = authenticationManager;
        this.profileEventHandlerProvider = provider;
        this.oneTrustHelper = oneTrustHelper;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.ewcsIntegrationCoordinator = ewcsIntegrationCoordinator;
    }

    public static /* synthetic */ Object execute$default(ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase, String str, EwcsFetchTrigger ewcsFetchTrigger, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            ewcsFetchTrigger = EwcsFetchTrigger.LOGIN;
        }
        return reinitOneTrustWithCountryUseCase.execute(str, ewcsFetchTrigger, continuation);
    }

    public final Object execute(String str, EwcsFetchTrigger ewcsFetchTrigger, Continuation<? super Unit> continuation) throws JSONException {
        if (!this.atHomeConfigPreference.isSellOrShareMyPersonalInformationEnabled()) {
            return Unit.INSTANCE;
        }
        if (StringsKt.isBlank(str) && (str = this.authenticationManager.getUserSwid()) == null) {
            str = "";
        }
        String str2 = str;
        if (StringsKt.isBlank(str2)) {
            return Unit.INSTANCE;
        }
        if (ewcsFetchTrigger == EwcsFetchTrigger.LOGIN) {
            this.oneTrustHelper.clearData();
        }
        this.oneTrustHelper.markReinitInProgress();
        String strResolveCountryCode = resolveCountryCode(str2);
        if (strResolveCountryCode != null) {
            saveCountryCode(strResolveCountryCode);
            if (!Intrinsics.areEqual(strResolveCountryCode, "US")) {
                OneTrustHelper.startSdkWithCountryCode$default(this.oneTrustHelper, strResolveCountryCode, null, false, 6, null);
                this.ewcsIntegrationCoordinator.clearAuthenticatedInitFailure();
                return Unit.INSTANCE;
            }
        }
        Object objHandleUsAuthenticatedFlow$default = EwcsIntegrationCoordinator.handleUsAuthenticatedFlow$default(this.ewcsIntegrationCoordinator, str2, this.authenticationManager.getAuthToken("com.disney.android.guest", str2, false), ewcsFetchTrigger, false, continuation, 8, null);
        return objHandleUsAuthenticatedFlow$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleUsAuthenticatedFlow$default : Unit.INSTANCE;
    }

    private final void saveCountryCode(String countryCode) {
        this.atHomeConfigPreference.saveCountryCode(countryCode);
    }

    private final String resolveCountryCode(String swid) {
        List addresses;
        Object next;
        String country;
        String country2;
        try {
            Profile profile = ((ProfileEventHandler) this.profileEventHandlerProvider.get()).getProfile(swid);
            if (profile != null && (addresses = profile.getAddresses()) != null) {
                Iterator it = addresses.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    country2 = ((Address) next).getCountry();
                } while (country2 == null || StringsKt.isBlank(country2));
                Address address = (Address) next;
                if (address != null && (country = address.getCountry()) != null && !StringsKt.isBlank(country)) {
                    return country;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
