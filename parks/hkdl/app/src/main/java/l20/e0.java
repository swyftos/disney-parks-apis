package l20;

import android.content.Context;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Ll20/e0;", "", "Landroid/content/Context;", "context", "Lbp/l;", "glueTextUtil", "Ll20/g0;", "searchEntitlementApi", "<init>", "(Landroid/content/Context;Lbp/l;Ll20/g0;)V", "", "confirmationNumber", "Ln80/c;", "linkingHubTabType", "Ll20/a;", "a", "(Ljava/lang/String;Ln80/c;)Ll20/a;", "Landroid/content/Context;", "Lbp/l;", "Ll20/g0;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class e0 {
    private final Context context;
    private final bp.l glueTextUtil;
    private final g0 searchEntitlementApi;

    @Inject
    public e0(Context context, bp.l lVar, g0 g0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        Intrinsics.checkNotNullParameter(g0Var, "searchEntitlementApi");
        this.context = context;
        this.glueTextUtil = lVar;
        this.searchEntitlementApi = g0Var;
    }

    public final ApiResponse a(String confirmationNumber, n80.c linkingHubTabType) {
        String strC;
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(linkingHubTabType, "linkingHubTabType");
        try {
            return new ApiResponse(true, ((EntitlementResponse) this.searchEntitlementApi.a(confirmationNumber, null).c()).a(), null, null);
        } catch (Exception e) {
            String strC2 = "";
            if (!(e instanceof com.disney.wdpro.httpclient.i0)) {
                if (linkingHubTabType == n80.c.CAMERA_VIEW) {
                    bp.l lVar = this.glueTextUtil;
                    String string = this.context.getString(o6.cb_error_gam_camera_generic_lookup_error);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    strC2 = lVar.c(string);
                } else if (linkingHubTabType == n80.c.MANUAL_ENTRY_VIEW) {
                    bp.l lVar2 = this.glueTextUtil;
                    String string2 = this.context.getString(o6.cb_error_gam_manual_entry_generic_lookup_error);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    strC2 = lVar2.c(string2);
                }
                return new ApiResponse(false, null, strC2, null);
            }
            int iC = e.c();
            if (linkingHubTabType != n80.c.CAMERA_VIEW) {
                if (linkingHubTabType == n80.c.MANUAL_ENTRY_VIEW) {
                    if (iC == 404) {
                        bp.l lVar3 = this.glueTextUtil;
                        String string3 = this.context.getString(o6.cb_error_gam_manual_entry_no_match_error);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        strC = lVar3.c(string3);
                    } else if (iC != 423) {
                        bp.l lVar4 = this.glueTextUtil;
                        String string4 = this.context.getString(o6.cb_error_gam_manual_entry_generic_lookup_error);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        strC = lVar4.c(string4);
                    } else {
                        bp.l lVar5 = this.glueTextUtil;
                        String string5 = this.context.getString(o6.cb_error_gam_manual_entry_exceed_lookups_error);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        strC = lVar5.c(string5);
                    }
                }
                return new ApiResponse(false, null, strC2, Integer.valueOf(iC));
            }
            if (iC == 404) {
                bp.l lVar6 = this.glueTextUtil;
                String string6 = this.context.getString(o6.cb_error_gam_camera_no_match_error);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                strC = lVar6.c(string6);
            } else if (iC != 423) {
                bp.l lVar7 = this.glueTextUtil;
                String string7 = this.context.getString(o6.cb_error_gam_camera_generic_lookup_error);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                strC = lVar7.c(string7);
            } else {
                bp.l lVar8 = this.glueTextUtil;
                String string8 = this.context.getString(o6.cb_error_gam_camera_exceed_lookups_error);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                strC = lVar8.c(string8);
            }
            strC2 = strC;
            return new ApiResponse(false, null, strC2, Integer.valueOf(iC));
        }
    }
}
