package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0012\u001a\u00020\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/ClientSettingsHelper;", "", "<init>", "()V", "allIssuers", "", "", "clientSettings", "", "getClientSettings", "()Ljava/util/Map;", "setClientSettings", "(Ljava/util/Map;)V", "getAcceptedIssuers", "isIssuerRestricted", "", "isIssuerAllowed", "issuer", "howManyIssuersAllowed", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClientSettingsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClientSettingsHelper.kt\ncom/disney/wdpro/paymentsui/utils/ClientSettingsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
public final class ClientSettingsHelper {

    @NotNull
    private List<String> allIssuers;

    @NotNull
    private Map<String, ? extends Object> clientSettings;

    public ClientSettingsHelper() {
        String string = IssuerNameEnum.VIS.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = IssuerNameEnum.AMX.toString().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        String lowerCase3 = IssuerNameEnum.MAS.toString().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        String lowerCase4 = IssuerNameEnum.DNN.toString().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        String lowerCase5 = IssuerNameEnum.JCB.toString().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
        String lowerCase6 = IssuerNameEnum.DIN.toString().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
        String lowerCase7 = IssuerNameEnum.CUP.toString().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
        this.allIssuers = CollectionsKt.mutableListOf(new String[]{PaymentsConstants.DVIS, lowerCase, lowerCase2, lowerCase3, lowerCase4, lowerCase5, lowerCase6, lowerCase7});
        this.clientSettings = MapsKt.emptyMap();
    }

    @NotNull
    public final List<String> getAcceptedIssuers() {
        Object obj = this.clientSettings.get(ClientSettingsHelperKt.ACCEPTED_ISSUERS);
        List<String> list = TypeIntrinsics.isMutableList(obj) ? (List) obj : null;
        return list == null ? this.allIssuers : list;
    }

    @NotNull
    public final Map<String, Object> getClientSettings() {
        return this.clientSettings;
    }

    public final int howManyIssuersAllowed() {
        return getAcceptedIssuers().size();
    }

    public final boolean isIssuerAllowed(@Nullable String issuer) {
        if (issuer == null) {
            return true;
        }
        List<String> acceptedIssuers = getAcceptedIssuers();
        String lowerCase = issuer.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return acceptedIssuers.contains(lowerCase);
    }

    public final boolean isIssuerRestricted() {
        Object obj = this.clientSettings.get(ClientSettingsHelperKt.ACCEPTED_ISSUERS);
        List list = TypeIntrinsics.isMutableList(obj) ? (List) obj : null;
        return !(list == null || list.isEmpty());
    }

    public final void setClientSettings(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.clientSettings = map;
    }
}
