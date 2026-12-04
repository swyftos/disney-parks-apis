package Y8;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: FastPassEntitlementUpdateEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"LY8/l;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "fastPassEntitlementResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FastPassEntitlementResponseV6 fastPassEntitlementResponse;

    public l(FastPassEntitlementResponseV6 fastPassEntitlementResponse) {
        C1346t.f(fastPassEntitlementResponse, "fastPassEntitlementResponse");
        this.fastPassEntitlementResponse = fastPassEntitlementResponse;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FastPassEntitlementResponseV6 getFastPassEntitlementResponse() {
        return this.fastPassEntitlementResponse;
    }
}
