package com.disney.hkdlcore.views.bases.route;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/hkdlcore/views/bases/route/ErrorRoute;", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", "error", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "activity", "Landroid/app/Activity;", "fragment", "Landroidx/fragment/app/Fragment;", "isCustomErrorRoute", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/hkdlcore/data/datasource/entity/CustomError;Landroid/app/Activity;Landroidx/fragment/app/Fragment;Z)V", "getError", "()Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "getActivity", "()Landroid/app/Activity;", "getFragment", "()Landroidx/fragment/app/Fragment;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ErrorRoute implements IRoute {
    public static final int $stable = 8;
    private final Activity activity;
    private final CustomError error;
    private final Fragment fragment;
    private final boolean isCustomErrorRoute;

    public ErrorRoute(CustomError customError, Activity activity, Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(customError, "error");
        this.error = customError;
        this.activity = activity;
        this.fragment = fragment;
        this.isCustomErrorRoute = z;
    }

    public static /* synthetic */ ErrorRoute copy$default(ErrorRoute errorRoute, CustomError customError, Activity activity, Fragment fragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            customError = errorRoute.error;
        }
        if ((i & 2) != 0) {
            activity = errorRoute.activity;
        }
        if ((i & 4) != 0) {
            fragment = errorRoute.fragment;
        }
        if ((i & 8) != 0) {
            z = errorRoute.isCustomErrorRoute;
        }
        return errorRoute.copy(customError, activity, fragment, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CustomError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Activity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Fragment getFragment() {
        return this.fragment;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCustomErrorRoute() {
        return this.isCustomErrorRoute;
    }

    public final ErrorRoute copy(CustomError error, Activity activity, Fragment fragment, boolean isCustomErrorRoute) {
        Intrinsics.checkNotNullParameter(error, "error");
        return new ErrorRoute(error, activity, fragment, isCustomErrorRoute);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorRoute)) {
            return false;
        }
        ErrorRoute errorRoute = (ErrorRoute) other;
        return Intrinsics.areEqual(this.error, errorRoute.error) && Intrinsics.areEqual(this.activity, errorRoute.activity) && Intrinsics.areEqual(this.fragment, errorRoute.fragment) && this.isCustomErrorRoute == errorRoute.isCustomErrorRoute;
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final CustomError getError() {
        return this.error;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public int hashCode() {
        int iHashCode = this.error.hashCode() * 31;
        Activity activity = this.activity;
        int iHashCode2 = (iHashCode + (activity == null ? 0 : activity.hashCode())) * 31;
        Fragment fragment = this.fragment;
        return ((iHashCode2 + (fragment != null ? fragment.hashCode() : 0)) * 31) + Boolean.hashCode(this.isCustomErrorRoute);
    }

    public final boolean isCustomErrorRoute() {
        return this.isCustomErrorRoute;
    }

    public String toString() {
        return "ErrorRoute(error=" + this.error + ", activity=" + this.activity + ", fragment=" + this.fragment + ", isCustomErrorRoute=" + this.isCustomErrorRoute + ")";
    }

    public /* synthetic */ ErrorRoute(CustomError customError, Activity activity, Fragment fragment, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(customError, activity, fragment, (i & 8) != 0 ? false : z);
    }
}
