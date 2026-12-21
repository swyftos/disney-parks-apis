package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.crypto.CryptoHelper;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TroubleshootQrViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u0002H\u001b\"\b\b\u0000\u0010\u001b*\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001eH\u0016¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/TroubleshootQrViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "globalEagleRepository", "Lcom/go/disney/disneycruise/onboard/data/globaleagle/GlobalEagleRepository;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "smackConfigValues", "Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "networkPreferences", "Lcom/go/disney/disneycruise/network/NetworkPreferences;", "chatConnectionStatus", "Lcom/go/disney/disneycruise/chat/utils/ChatConnectionStatus;", "fcmTokenData", "Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "voyageShipData", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "voyageState", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "cryptoHelper", "Lcom/disney/cruise/disneycruise/crypto/CryptoHelper;", "<init>", "(Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/data/globaleagle/GlobalEagleRepository;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;Lcom/go/disney/disneycruise/network/NetworkPreferences;Lcom/go/disney/disneycruise/chat/utils/ChatConnectionStatus;Lcom/go/disney/disneycruise/fcm/FcmTokenData;Lcom/go/disney/disneycruise/cache/VoyageShipData;Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;Lcom/disney/cruise/disneycruise/crypto/CryptoHelper;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TroubleshootQrViewModelFactory implements ViewModelProvider.Factory {
    private final ChatConnectionStatus chatConnectionStatus;
    private final CryptoHelper cryptoHelper;
    private final FcmTokenData fcmTokenData;
    private final GlobalEagleRepository globalEagleRepository;
    private final GuestData guestData;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final NetworkPreferences networkPreferences;
    private final ParkAppConfiguration parkAppConfiguration;
    private final SmackConfigValues smackConfigValues;
    private final VoyageShipData voyageShipData;
    private final VoyageStateManager voyageState;

    public TroubleshootQrViewModelFactory(GuestData guestData, GlobalEagleRepository globalEagleRepository, NetworkConnectionHelper networkConnectionHelper, ParkAppConfiguration parkAppConfiguration, SmackConfigValues smackConfigValues, NetworkPreferences networkPreferences, ChatConnectionStatus chatConnectionStatus, FcmTokenData fcmTokenData, VoyageShipData voyageShipData, VoyageStateManager voyageStateManager, CryptoHelper cryptoHelper) {
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(globalEagleRepository, "globalEagleRepository");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(smackConfigValues, "smackConfigValues");
        Intrinsics.checkNotNullParameter(networkPreferences, "networkPreferences");
        Intrinsics.checkNotNullParameter(chatConnectionStatus, "chatConnectionStatus");
        Intrinsics.checkNotNullParameter(fcmTokenData, "fcmTokenData");
        Intrinsics.checkNotNullParameter(voyageShipData, "voyageShipData");
        Intrinsics.checkNotNullParameter(voyageStateManager, "voyageState");
        Intrinsics.checkNotNullParameter(cryptoHelper, "cryptoHelper");
        this.guestData = guestData;
        this.globalEagleRepository = globalEagleRepository;
        this.networkConnectionHelper = networkConnectionHelper;
        this.parkAppConfiguration = parkAppConfiguration;
        this.smackConfigValues = smackConfigValues;
        this.networkPreferences = networkPreferences;
        this.chatConnectionStatus = chatConnectionStatus;
        this.fcmTokenData = fcmTokenData;
        this.voyageShipData = voyageShipData;
        this.voyageState = voyageStateManager;
        this.cryptoHelper = cryptoHelper;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(TroubleshootQrViewModel.class)) {
            return new TroubleshootQrViewModel(this.guestData, this.globalEagleRepository, this.networkConnectionHelper, this.parkAppConfiguration, this.smackConfigValues, this.networkPreferences, this.chatConnectionStatus, this.fcmTokenData, this.voyageShipData, this.voyageState, this.cryptoHelper, null, 2048, null);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
