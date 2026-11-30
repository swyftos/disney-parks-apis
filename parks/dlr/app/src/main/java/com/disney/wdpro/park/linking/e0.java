package com.disney.wdpro.park.linking;

import android.content.Context;
import com.disney.wdpro.park.a7;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/linking/e0;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/park/linking/g0;", "searchEntitlementApi", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/utils/l;Lcom/disney/wdpro/park/linking/g0;)V", "", "confirmationNumber", "Ly70/c;", "linkingHubTabType", "Lcom/disney/wdpro/park/linking/a;", "a", "(Ljava/lang/String;Ly70/c;)Lcom/disney/wdpro/park/linking/a;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/utils/l;", "Lcom/disney/wdpro/park/linking/g0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e0 {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @NotNull
    private final g0 searchEntitlementApi;

    @Inject
    public e0(@NotNull Context context, @NotNull com.disney.wdpro.commons.utils.l lVar, @NotNull g0 g0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        Intrinsics.checkNotNullParameter(g0Var, "searchEntitlementApi");
        this.context = context;
        this.glueTextUtil = lVar;
        this.searchEntitlementApi = g0Var;
    }

    @NotNull
    public final ApiResponse a(@NotNull String confirmationNumber, @NotNull y70.c linkingHubTabType) {
        String strC;
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(linkingHubTabType, "linkingHubTabType");
        try {
            return new ApiResponse(true, ((EntitlementResponse) this.searchEntitlementApi.a(confirmationNumber, null).c()).a(), null, null);
        } catch (Exception e) {
            String strC2 = "";
            if (!(e instanceof com.disney.wdpro.httpclient.j0)) {
                if (linkingHubTabType == y70.c.CAMERA_VIEW) {
                    com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
                    String string = this.context.getString(a7.cb_error_gam_camera_generic_lookup_error);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    strC2 = lVar.c(string);
                } else if (linkingHubTabType == y70.c.MANUAL_ENTRY_VIEW) {
                    com.disney.wdpro.commons.utils.l lVar2 = this.glueTextUtil;
                    String string2 = this.context.getString(a7.cb_error_gam_manual_entry_generic_lookup_error);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    strC2 = lVar2.c(string2);
                }
                return new ApiResponse(false, null, strC2, null);
            }
            int statusCode = e.getStatusCode();
            if (linkingHubTabType != y70.c.CAMERA_VIEW) {
                if (linkingHubTabType == y70.c.MANUAL_ENTRY_VIEW) {
                    if (statusCode == 404) {
                        com.disney.wdpro.commons.utils.l lVar3 = this.glueTextUtil;
                        String string3 = this.context.getString(a7.cb_error_gam_manual_entry_no_match_error);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        strC = lVar3.c(string3);
                    } else if (statusCode != 423) {
                        com.disney.wdpro.commons.utils.l lVar4 = this.glueTextUtil;
                        String string4 = this.context.getString(a7.cb_error_gam_manual_entry_generic_lookup_error);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        strC = lVar4.c(string4);
                    } else {
                        com.disney.wdpro.commons.utils.l lVar5 = this.glueTextUtil;
                        String string5 = this.context.getString(a7.cb_error_gam_manual_entry_exceed_lookups_error);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        strC = lVar5.c(string5);
                    }
                }
                return new ApiResponse(false, null, strC2, Integer.valueOf(statusCode));
            }
            if (statusCode == 404) {
                com.disney.wdpro.commons.utils.l lVar6 = this.glueTextUtil;
                String string6 = this.context.getString(a7.cb_error_gam_camera_no_match_error);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                strC = lVar6.c(string6);
            } else if (statusCode != 423) {
                com.disney.wdpro.commons.utils.l lVar7 = this.glueTextUtil;
                String string7 = this.context.getString(a7.cb_error_gam_camera_generic_lookup_error);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                strC = lVar7.c(string7);
            } else {
                com.disney.wdpro.commons.utils.l lVar8 = this.glueTextUtil;
                String string8 = this.context.getString(a7.cb_error_gam_camera_exceed_lookups_error);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                strC = lVar8.c(string8);
            }
            strC2 = strC;
            return new ApiResponse(false, null, strC2, Integer.valueOf(statusCode));
        }
    }
}
