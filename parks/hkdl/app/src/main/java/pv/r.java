package pv;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.FeatureMenuHeader;
import com.disney.wdpro.facility.model.FeatureMenuItem;
import com.disney.wdpro.facility.model.FeatureMenuSignOut;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.das.api.DasApi;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u0094@¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00102¨\u00063"}, d2 = {"Lpv/r;", "Lp20/c;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lbp/a;", "appVersionUtils", "Ljs/o;", "moreFeatureMenuRepository", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lq70/t;", "badgeCounterViewModel", "Lcom/disney/wdpro/ma/das/api/DasApi;", "dasApi", "Lbl0/a;", "Lmw/t;", "itineraryCacheApiClient", "Ljs/j;", "experienceRepository", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lqm/n;", "crashHelper", "<init>", "(Landroid/content/Context;Lbp/a;Ljs/o;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lq70/t;Lcom/disney/wdpro/ma/das/api/DasApi;Lbl0/a;Ljs/j;Lkotlinx/coroutines/l0;Lqm/n;)V", "", "N", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", NotificationCenterActivity.NOTIFICATION_ID, "url", "Landroid/content/Intent;", "H", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "Lcom/disney/wdpro/facility/model/FeatureMenuHeader;", "header", "b", "(Lcom/disney/wdpro/facility/model/FeatureMenuHeader;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/FeatureMenuSignOut;", "signOut", "c", "(Lcom/disney/wdpro/facility/model/FeatureMenuSignOut;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/FeatureMenuItem;", "featureMenuItem", "", "R", "(Lcom/disney/wdpro/facility/model/FeatureMenuItem;)Z", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/ma/das/api/DasApi;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r extends p20.c {
    private final Context context;
    private final DasApi dasApi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public r(Context context, bp.a aVar, js.o oVar, AuthenticationManager authenticationManager, q70.t tVar, DasApi dasApi, bl0.a<mw.t> aVar2, js.j jVar, @Named("ioDispatcher") l0 l0Var, qm.n nVar) {
        super(context, aVar, oVar, nVar, dasApi, aVar2, jVar, l0Var);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(oVar, "moreFeatureMenuRepository");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(tVar, "badgeCounterViewModel");
        Intrinsics.checkNotNullParameter(dasApi, "dasApi");
        Intrinsics.checkNotNullParameter(aVar2, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(jVar, "experienceRepository");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.context = context;
        this.dasApi = dasApi;
        P(authenticationManager);
        Q(tVar);
    }

    public Intent H(String id, String url) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        return new Intent("android.intent.action.VIEW", Uri.parse(url));
    }

    protected Object N(Continuation<? super Unit> continuation) {
        this.dasApi.invalidateEligibilityCache();
        return Unit.INSTANCE;
    }

    public boolean R(FeatureMenuItem featureMenuItem) {
        Intrinsics.checkNotNullParameter(featureMenuItem, "featureMenuItem");
        return false;
    }

    public String b(FeatureMenuHeader header) {
        String title;
        if (header != null && (title = header.getTitle()) != null) {
            return title;
        }
        String string = this.context.getString(j0.hkdl_profile_welcome);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public String c(FeatureMenuSignOut signOut) {
        String title;
        if (signOut != null && (title = signOut.getTitle()) != null) {
            return title;
        }
        String string = this.context.getString(j0.more_sign_out);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
