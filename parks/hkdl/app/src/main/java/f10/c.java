package f10;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import ep.w;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lf10/c;", "", "<init>", "()V", "", "sampleId", "Lep/w;", "publicDB", "Lep/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/b;", "dashSecureConfig", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lkp/d;", "cbAuthStorage", "Lf10/a;", "a", "(Ljava/lang/String;Lep/w;Lep/m;Lcom/disney/wdpro/dash/dash_secure/b;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lkp/d;)Lf10/a;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class c {
    public final a a(String sampleId, w publicDB, ep.m dbManager, com.disney.wdpro.dash.dash_secure.b dashSecureConfig, AuthenticationManager authenticationManager, kp.d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(sampleId, "sampleId");
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        ep.i iVarF = publicDB.F(ep.i.a.CHECKLIST);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s-items-lookup", Arrays.copyOf(new Object[]{sampleId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Intrinsics.checkNotNull(iVarF);
        hp.i iVar = new hp.i(publicDB, str, iVarF, ItemsDto.class, (Function2) null, 16, (DefaultConstructorMarker) null);
        String str2 = String.format("%s-checklist-ui", Arrays.copyOf(new Object[]{sampleId}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        hp.i iVar2 = new hp.i(publicDB, str2, iVarF, UiDto.class, (Function2) null, 16, (DefaultConstructorMarker) null);
        String str3 = String.format("%s-explore-list", Arrays.copyOf(new Object[]{sampleId}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        hp.i iVar3 = new hp.i(publicDB, str3, iVarF, ExploreListDto.class, (Function2) null, 16, (DefaultConstructorMarker) null);
        ep.i iVarF2 = publicDB.F(ep.i.a.USERDATA);
        String str4 = String.format("%s-cci", Arrays.copyOf(new Object[]{sampleId}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        Intrinsics.checkNotNull(iVarF2);
        return new a(sampleId, iVar, iVar2, iVar3, new r10.d(str4, iVarF2, CompletedItemsDto.class, dbManager, dashSecureConfig, authenticationManager, cbAuthStorage));
    }
}
