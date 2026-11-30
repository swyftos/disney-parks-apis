package t70;

import android.content.Context;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import com.disney.wdpro.support.ftue.ActionModel;
import com.disney.wdpro.support.ftue.b0;
import com.disney.wdpro.support.ftue.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 :2\u00020\u0001:\u0001;B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0015J\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0015J\r\u0010!\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\"\u0010%\u001a\u00020$8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0017078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, d2 = {"Lt70/h;", "Lcom/disney/wdpro/support/ftue/y;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lcom/disney/wdpro/support/ftue/e;", "ftueActionHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lcom/disney/wdpro/support/ftue/e;Lcom/disney/wdpro/analytics/k;)V", "", "isComplete", "", "V", "(Z)V", "Lcom/disney/wdpro/support/ftue/a;", "K", "()Lcom/disney/wdpro/support/ftue/a;", "R", "()V", "Landroidx/lifecycle/m0;", "Lt70/g;", "L", "()Landroidx/lifecycle/m0;", "", "lobId", "successUrl", "Q", "(Ljava/lang/String;Ljava/lang/String;)V", "onResume", "P", "N", "onBackPressed", "Landroid/content/Context;", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "v", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "T", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "E", "()Ljava/lang/String;", "U", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "M", "()Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "S", "(Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;)V", "Landroidx/lifecycle/r0;", "content", "Landroidx/lifecycle/r0;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class h extends y {
    public static final long INVALID_TIME = -1;

    @NotNull
    public static final String KEY_MAP_PERMISSION_LAST_SHOWN_AT = "MAP_PERMISSION_LAST_SHOWN_AT";

    @NotNull
    private final Context applicationContext;

    @NotNull
    private final r0<SinglePermissionModel> content;
    public SingleModel doc;
    public FlowModel ftueLob;

    @Nullable
    private String successUrl;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Context context, @NotNull PermissionsRepository permissionsRepository, @NotNull com.disney.wdpro.support.ftue.e eVar, @NotNull k kVar) {
        super(permissionsRepository, eVar, kVar);
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(eVar, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.applicationContext = context;
        this.content = new r0<>();
    }

    private final ActionModel K() {
        com.disney.wdpro.facility.feature.permissions.model.ActionModel action = M().getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        return b0.a(action);
    }

    private final void R() {
        x.p(this.applicationContext, KEY_MAP_PERMISSION_LAST_SHOWN_AT, com.disney.wdpro.commons.x.v().getTime());
    }

    private final void V(boolean isComplete) {
        this.content.setValue(b0.e(M(), isComplete));
    }

    @Override // com.disney.wdpro.support.ftue.y
    @Nullable
    /* JADX INFO: renamed from: E, reason: from getter */
    public String getSuccessUrl() {
        return this.successUrl;
    }

    @NotNull
    public final m0<SinglePermissionModel> L() {
        return this.content;
    }

    @NotNull
    public SingleModel M() {
        SingleModel singleModel = this.doc;
        if (singleModel != null) {
            return singleModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("doc");
        return null;
    }

    public final void N() {
        if (Intrinsics.areEqual(M().getAction().getUrl(), com.disney.wdpro.support.ftue.e.OVERRIDE_REGEX)) {
            R();
            t();
        }
    }

    public final void P() {
        if (Intrinsics.areEqual(M().getAction().getUrl(), com.disney.wdpro.support.ftue.e.OVERRIDE_REGEX)) {
            R();
            onSuccess();
            t();
        }
    }

    public void Q(@NotNull String lobId, @Nullable String successUrl) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        U(successUrl);
        FlowModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            T(lob);
            S((SingleModel) lob);
            if (F(K())) {
                super.onSuccess();
                super.t();
            } else {
                V(false);
                super.J(M().getStateAnalytics());
            }
        }
    }

    public void S(@NotNull SingleModel singleModel) {
        Intrinsics.checkNotNullParameter(singleModel, "<set-?>");
        this.doc = singleModel;
    }

    public void T(@NotNull FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    public void U(@Nullable String str) {
        this.successUrl = str;
    }

    @Override // com.disney.wdpro.support.ftue.y
    public void onBackPressed() {
        super.onBackPressed();
        if (Intrinsics.areEqual(M().getAction().getUrl(), com.disney.wdpro.support.ftue.e.OVERRIDE_REGEX)) {
            R();
            D().setValue(99);
        }
    }

    @Override // com.disney.wdpro.support.ftue.y
    public void onResume() {
        V(F(K()));
    }

    @Override // com.disney.wdpro.support.ftue.y
    @NotNull
    public FlowModel v() {
        FlowModel flowModel = this.ftueLob;
        if (flowModel != null) {
            return flowModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueLob");
        return null;
    }
}
