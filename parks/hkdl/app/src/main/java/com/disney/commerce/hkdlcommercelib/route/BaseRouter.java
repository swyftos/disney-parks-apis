package com.disney.commerce.hkdlcommercelib.route;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.r;
import androidx.navigation.n0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.networks.HKDLCoreApiErrorHelper;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.bases.route.ErrorRoute;
import com.disney.hkdlcore.views.bases.route.IRoute;
import com.disney.hkdlcore.views.bases.route.IRouter;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.login.views.SignInActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0005\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/route/BaseRouter;", "Lcom/disney/hkdlcore/views/bases/route/IRouter;", "<init>", "()V", "Lcom/disney/hkdlcore/views/bases/route/ErrorRoute;", "route", C4Constants.LogDomain.DEFAULT, "handleErrorRoute", "(Lcom/disney/hkdlcore/views/bases/route/ErrorRoute;)Z", "Landroidx/navigation/n0;", "navController", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", "(Landroidx/navigation/n0;Lcom/disney/hkdlcore/views/bases/route/IRoute;)Z", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class BaseRouter implements IRouter {
    public static final int $stable = 0;
    public static final int REQUEST_SIGN_IN = 100001;

    private final boolean handleErrorRoute(ErrorRoute route) {
        CustomError error = route.getError();
        if (error instanceof GenericError) {
            Activity activity = route.getActivity();
            r rVar = activity instanceof r ? (r) activity : null;
            if (rVar == null) {
                return false;
            }
            GenericError genericError = (GenericError) error;
            String errorMessage = genericError.getErrorMessage();
            if (errorMessage != null && (!StringsKt.isBlank(errorMessage))) {
                HKDLCoreApiErrorHelper hKDLCoreApiErrorHelper = HKDLCoreApiErrorHelper.INSTANCE;
                String errorMessage2 = genericError.getErrorMessage();
                Intrinsics.checkNotNull(errorMessage2);
                hKDLCoreApiErrorHelper.showErrorDialog(rVar, errorMessage2);
            }
            return true;
        }
        if (!(error instanceof SessionExpiredError) && !(error instanceof A2SAccessTokenNotFoundError)) {
            return false;
        }
        HKDLBaseFragment fragment = route.getFragment();
        HKDLBaseFragment hKDLBaseFragment = fragment instanceof HKDLBaseFragment ? fragment : null;
        if (hKDLBaseFragment == null) {
            return false;
        }
        Intent intent = (Intent) SignInActivity.Companion.createNavigationEntry(hKDLBaseFragment.requireContext(), (LightBoxNavigationEntry) null).getTarget();
        intent.putExtra("KEY_LOGIN_CHANNEL", CommerceConstants.CHANNEL_CODE_HYBRID_DPA);
        intent.putExtra(MaintenanceActivity.KEY_MAINTENANCE_DOMAIN, MaintenanceDomain.COMMERCE);
        Intrinsics.checkNotNull(intent);
        hKDLBaseFragment.launchForResult(intent, 100001);
        return true;
    }

    @Override // com.disney.hkdlcore.views.bases.route.IRouter
    public boolean route(n0 navController, IRoute route) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(route, "route");
        if (!(route instanceof ErrorRoute)) {
            return false;
        }
        ErrorRoute errorRoute = (ErrorRoute) route;
        if (errorRoute.isCustomErrorRoute()) {
            return false;
        }
        return handleErrorRoute(errorRoute);
    }
}
