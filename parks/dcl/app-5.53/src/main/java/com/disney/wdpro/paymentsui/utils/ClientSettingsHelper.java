package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: ClientSettingsHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R.\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/ClientSettingsHelper;", "", "<init>", "()V", "", "", "getAcceptedIssuers", "()Ljava/util/List;", "", "isIssuerRestricted", "()Z", "issuer", "isIssuerAllowed", "(Ljava/lang/String;)Z", "", "howManyIssuersAllowed", "()I", "allIssuers", "Ljava/util/List;", "", "clientSettings", "Ljava/util/Map;", "getClientSettings", "()Ljava/util/Map;", "setClientSettings", "(Ljava/util/Map;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ClientSettingsHelper {
    private List<String> allIssuers;
    private Map<String, ? extends Object> clientSettings;

    public ClientSettingsHelper() {
        String lowerCase = IssuerNameEnum.VIS.toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        String lowerCase2 = IssuerNameEnum.AMX.toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase()");
        String lowerCase3 = IssuerNameEnum.MAS.toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase()");
        String lowerCase4 = IssuerNameEnum.DNN.toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "this as java.lang.String).toLowerCase()");
        String lowerCase5 = IssuerNameEnum.JCB.toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase5, "this as java.lang.String).toLowerCase()");
        String lowerCase6 = IssuerNameEnum.DIN.toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase6, "this as java.lang.String).toLowerCase()");
        String lowerCase7 = IssuerNameEnum.CUP.toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase7, "this as java.lang.String).toLowerCase()");
        this.allIssuers = CollectionsKt.mutableListOf("dvis", lowerCase, lowerCase2, lowerCase3, lowerCase4, lowerCase5, lowerCase6, lowerCase7);
        this.clientSettings = MapsKt.emptyMap();
    }

    public final void setClientSettings(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.clientSettings = map;
    }

    public final List<String> getAcceptedIssuers() {
        Object obj = this.clientSettings.get("ACCEPTED_ISSUERS");
        List<String> list = TypeIntrinsics.isMutableList(obj) ? (List) obj : null;
        return list == null ? this.allIssuers : list;
    }

    public final boolean isIssuerRestricted() {
        Object obj = this.clientSettings.get("ACCEPTED_ISSUERS");
        List list = TypeIntrinsics.isMutableList(obj) ? (List) obj : null;
        return !(list == null || list.isEmpty());
    }

    public final boolean isIssuerAllowed(String issuer) {
        if (issuer == null) {
            return true;
        }
        List<String> acceptedIssuers = getAcceptedIssuers();
        String lowerCase = issuer.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        return acceptedIssuers.contains(lowerCase);
    }

    public final int howManyIssuersAllowed() {
        return getAcceptedIssuers().size();
    }
}
