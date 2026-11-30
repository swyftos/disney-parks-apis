package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AuthCodeFetcher;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.gson.Gson;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\f\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetThirdAuthCodeAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "<init>", "()V", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "ThirdCodeData", "ThirdCodeResponse", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetThirdAuthCodeAction implements HybridAction {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetThirdAuthCodeAction$ThirdCodeData;", "", "thirdType", "", "<init>", "(Ljava/lang/String;)V", "getThirdType", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ThirdCodeData {
        private final String thirdType;

        /* JADX WARN: Multi-variable type inference failed */
        public ThirdCodeData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public ThirdCodeData(String str) {
            this.thirdType = str;
        }

        public /* synthetic */ ThirdCodeData(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public static /* synthetic */ ThirdCodeData copy$default(ThirdCodeData thirdCodeData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = thirdCodeData.thirdType;
            }
            return thirdCodeData.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getThirdType() {
            return this.thirdType;
        }

        public final ThirdCodeData copy(String thirdType) {
            return new ThirdCodeData(thirdType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThirdCodeData) && Intrinsics.areEqual(this.thirdType, ((ThirdCodeData) other).thirdType);
        }

        public final String getThirdType() {
            return this.thirdType;
        }

        public int hashCode() {
            String str = this.thirdType;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ThirdCodeData(thirdType=" + this.thirdType + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetThirdAuthCodeAction$ThirdCodeResponse;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "code", "", "thirdType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getThirdType", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ThirdCodeResponse extends HybridResponse {
        private String code;
        private final String thirdType;

        public ThirdCodeResponse(String str, String str2) {
            this.code = str;
            this.thirdType = str2;
        }

        public static /* synthetic */ ThirdCodeResponse copy$default(ThirdCodeResponse thirdCodeResponse, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = thirdCodeResponse.code;
            }
            if ((i & 2) != 0) {
                str2 = thirdCodeResponse.thirdType;
            }
            return thirdCodeResponse.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getThirdType() {
            return this.thirdType;
        }

        public final ThirdCodeResponse copy(String code, String thirdType) {
            return new ThirdCodeResponse(code, thirdType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThirdCodeResponse)) {
                return false;
            }
            ThirdCodeResponse thirdCodeResponse = (ThirdCodeResponse) other;
            return Intrinsics.areEqual(this.code, thirdCodeResponse.code) && Intrinsics.areEqual(this.thirdType, thirdCodeResponse.thirdType);
        }

        public final String getCode() {
            return this.code;
        }

        public final String getThirdType() {
            return this.thirdType;
        }

        public int hashCode() {
            String str = this.code;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.thirdType;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setCode(String str) {
            this.code = str;
        }

        public String toString() {
            return "ThirdCodeResponse(code=" + this.code + ", thirdType=" + this.thirdType + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAction$lambda$2$lambda$1(ThirdCodeData thirdCodeData, CallBackFunction callBackFunction, int i, String str) {
        ThirdCodeResponse thirdCodeResponse = new ThirdCodeResponse("", thirdCodeData != null ? thirdCodeData.getThirdType() : null);
        if (i == 0) {
            thirdCodeResponse.setCode(str);
        }
        thirdCodeResponse.setResultCode(i);
        if (callBackFunction != null) {
            callBackFunction.onCallBack(new Gson().toJson(thirdCodeResponse));
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, final CallBackFunction function) {
        AuthCodeFetcher authCodeFetcher;
        String thirdType;
        final ThirdCodeData thirdCodeData = (ThirdCodeData) new Gson().fromJson(data, ThirdCodeData.class);
        if (thirdCodeData == null || (thirdType = thirdCodeData.getThirdType()) == null) {
            authCodeFetcher = null;
        } else {
            authCodeFetcher = AuthCodeFetcher.INSTANCE.get(thirdType);
            Intrinsics.checkNotNull(authCodeFetcher);
        }
        if (authCodeFetcher != null) {
            FragmentActivity hybridActivity = listener != null ? listener.getHybridActivity() : null;
            Intrinsics.checkNotNull(hybridActivity);
            authCodeFetcher.fetchCode(hybridActivity, new Function2() { // from class: com.disney.wdpro.hybrid_framework.hybridactions.profile.GetThirdAuthCodeAction$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GetThirdAuthCodeAction.onAction$lambda$2$lambda$1(thirdCodeData, function, ((Integer) obj).intValue(), (String) obj2);
                }
            });
        }
    }
}
