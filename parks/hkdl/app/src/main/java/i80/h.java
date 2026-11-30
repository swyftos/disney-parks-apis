package i80;

import android.content.Context;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import bp.x;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.facility.feature.permissions.model.FlowModel;
import com.disney.wdpro.facility.feature.permissions.model.SingleModel;
import g80.ActionModel;
import g80.b0;
import g80.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 :2\u00020\u0001:\u0001;B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0015J\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0015J\r\u0010!\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\"\u0010%\u001a\u00020$8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0017078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, d2 = {"Li80/h;", "Lg80/y;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;", "repository", "Lg80/e;", "ftueActionHelper", "Lqm/j;", "analyticsHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facility/feature/permissions/PermissionsRepository;Lg80/e;Lqm/j;)V", "", "isComplete", "", "k0", "(Z)V", "Lg80/a;", "a0", "()Lg80/a;", "g0", "()V", "Landroidx/lifecycle/m0;", "Li80/g;", "b0", "()Landroidx/lifecycle/m0;", "", "lobId", "successUrl", "f0", "(Ljava/lang/String;Ljava/lang/String;)V", "V", "e0", "d0", "onBackPressed", "Landroid/content/Context;", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "ftueLob", "Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "J", "()Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;", "i0", "(Lcom/disney/wdpro/facility/feature/permissions/model/FlowModel;)V", "Ljava/lang/String;", "S", "()Ljava/lang/String;", "j0", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "doc", "Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "c0", "()Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;", "h0", "(Lcom/disney/wdpro/facility/feature/permissions/model/SingleModel;)V", "Landroidx/lifecycle/r0;", "content", "Landroidx/lifecycle/r0;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class h extends y {
    private final Context applicationContext;
    private final r0<SinglePermissionModel> content;
    public SingleModel doc;
    public FlowModel ftueLob;
    private String successUrl;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, PermissionsRepository permissionsRepository, g80.e eVar, j jVar) {
        super(permissionsRepository, eVar, jVar);
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(permissionsRepository, "repository");
        Intrinsics.checkNotNullParameter(eVar, "ftueActionHelper");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        this.applicationContext = context;
        this.content = new r0<>();
    }

    private final ActionModel a0() {
        com.disney.wdpro.facility.feature.permissions.model.ActionModel action = c0().getAction();
        Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
        return b0.a(action);
    }

    private final void g0() {
        x.p(this.applicationContext, "MAP_PERMISSION_LAST_SHOWN_AT", com.disney.wdpro.commons.x.n().getTime());
    }

    private final void k0(boolean isComplete) {
        this.content.setValue(b0.d(c0(), isComplete));
    }

    @Override // g80.y
    public FlowModel J() {
        FlowModel flowModel = this.ftueLob;
        if (flowModel != null) {
            return flowModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueLob");
        return null;
    }

    @Override // g80.y
    /* JADX INFO: renamed from: S, reason: from getter */
    public String getSuccessUrl() {
        return this.successUrl;
    }

    @Override // g80.y
    public void V() {
        k0(T(a0()));
    }

    public final m0<SinglePermissionModel> b0() {
        return this.content;
    }

    public SingleModel c0() {
        SingleModel singleModel = this.doc;
        if (singleModel != null) {
            return singleModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("doc");
        return null;
    }

    public final void d0() {
        if (Intrinsics.areEqual(c0().getAction().getUrl(), "override")) {
            g0();
            H();
        }
    }

    public final void e0() {
        if (Intrinsics.areEqual(c0().getAction().getUrl(), "override")) {
            g0();
            W();
            H();
        }
    }

    public void f0(String lobId, String successUrl) {
        Intrinsics.checkNotNullParameter(lobId, "lobId");
        j0(successUrl);
        FlowModel lob = getRepository().getLOB(lobId);
        if (lob != null) {
            i0(lob);
            h0((SingleModel) lob);
            if (T(a0())) {
                super.W();
                super.H();
            } else {
                k0(false);
                super.Z(c0().getStateAnalytics());
            }
        }
    }

    public void h0(SingleModel singleModel) {
        Intrinsics.checkNotNullParameter(singleModel, "<set-?>");
        this.doc = singleModel;
    }

    public void i0(FlowModel flowModel) {
        Intrinsics.checkNotNullParameter(flowModel, "<set-?>");
        this.ftueLob = flowModel;
    }

    public void j0(String str) {
        this.successUrl = str;
    }

    @Override // g80.y
    public void onBackPressed() {
        super.onBackPressed();
        if (Intrinsics.areEqual(c0().getAction().getUrl(), "override")) {
            g0();
            R().setValue(99);
        }
    }
}
