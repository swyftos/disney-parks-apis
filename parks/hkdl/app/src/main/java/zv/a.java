package zv;

import android.content.Context;
import com.braze.Braze;
import com.braze.models.FeatureFlag;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import dp.g;
import javax.inject.Inject;
import js.j;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u0001:\u0001\rB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lzv/a;", "Lqo/a;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "authenticationDataProvider", "Ljs/j;", "experienceRepository", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;Ljs/j;)V", "", "featureId", "", "a", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "getAuthenticationDataProvider", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "Ljs/j;", "getExperienceRepository", "()Ljs/j;", "Lcom/disney/wdpro/facility/model/ExperienceInfo;", "experienceInfo", "Lcom/disney/wdpro/facility/model/ExperienceInfo;", "Companion", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements qo.a {
    private static final String STR_TRUE = "true";
    private final AuthenticationDataProvider authenticationDataProvider;
    private final Context context;
    private ExperienceInfo experienceInfo;
    private final j experienceRepository;

    @Inject
    public a(Context context, AuthenticationDataProvider authenticationDataProvider, j jVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(authenticationDataProvider, "authenticationDataProvider");
        Intrinsics.checkNotNullParameter(jVar, "experienceRepository");
        this.context = context;
        this.authenticationDataProvider = authenticationDataProvider;
        this.experienceRepository = jVar;
    }

    @Override // qo.a
    public boolean a(String featureId) {
        ExperienceInfo.Config configSection;
        ExperienceInfo.TogglableFeatures togglableFeatures;
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        if (!this.authenticationDataProvider.isUserLoggedIn()) {
            return false;
        }
        g<ExperienceInfo> gVarD = this.experienceRepository.d();
        ExperienceInfo experienceInfo = gVarD != null ? (ExperienceInfo) CollectionsKt.firstOrNull(gVarD) : null;
        this.experienceInfo = experienceInfo;
        ExperienceInfo.BrazeNotifications braze_Notifications = (experienceInfo == null || (configSection = experienceInfo.getConfigSection()) == null || (togglableFeatures = configSection.getTogglableFeatures()) == null) ? null : togglableFeatures.getBraze_Notifications();
        String skipFlagCheck = braze_Notifications != null ? braze_Notifications.getSkipFlagCheck() : null;
        String shouldForceDisable = braze_Notifications != null ? braze_Notifications.getShouldForceDisable() : null;
        FeatureFlag featureFlag = Braze.Companion.getInstance(this.context).getFeatureFlag(featureId);
        boolean z = featureFlag != null && featureFlag.getEnabled();
        if (skipFlagCheck != null) {
            z = Intrinsics.areEqual(skipFlagCheck, STR_TRUE) ? true : z;
        }
        if (shouldForceDisable == null || !Intrinsics.areEqual(shouldForceDisable, STR_TRUE)) {
            return z;
        }
        return false;
    }
}
