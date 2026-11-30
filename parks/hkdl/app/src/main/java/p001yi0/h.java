package p001yi0;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import xh0.a;
import xh0.c;
import xh0.e;
import xh0.f;
import yh0.v1;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0015\u001a\u00020\u00132:\u0010\u0014\u001a6\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0017\u0012\u00150\u0010j\u0002`\u0011¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001a\u001a\n \u0017*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001a\u0010#\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\u0018\u0010\"¨\u0006$"}, d2 = {"Lyi0/h;", "Lxh0/f;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "organizationId", "developerName", "Lxh0/c;", "d", "(Ljava/lang/String;Ljava/lang/String;)Lxh0/c;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "block", "a", "(Lkotlin/jvm/functions/Function2;)V", "kotlin.jvm.PlatformType", "b", "Landroid/content/Context;", "appContext", "Lxh0/a;", "c", "Lxh0/a;", "()Lxh0/a;", "authorizationStore", "Lxh0/e;", "Lxh0/e;", "()Lxh0/e;", "deviceRegistrationStore", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h implements f {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final a authorizationStore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final e deviceRegistrationStore;

    public h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        b.Companion companion = b.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext");
        this.authorizationStore = companion.a(applicationContext);
        g.Companion companion2 = g.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext");
        aj0.a.Companion companion3 = aj0.a.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext");
        this.deviceRegistrationStore = companion2.a(applicationContext, companion3.h(applicationContext));
    }

    @Override // xh0.f
    public void a(Function2<? super String, ? super Exception, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        v1.INSTANCE.l(block);
    }

    @Override // xh0.f
    /* JADX INFO: renamed from: b, reason: from getter */
    public e getDeviceRegistrationStore() {
        return this.deviceRegistrationStore;
    }

    @Override // xh0.f
    /* JADX INFO: renamed from: c, reason: from getter */
    public a getAuthorizationStore() {
        return this.authorizationStore;
    }

    @Override // xh0.f
    public c d(String organizationId, String developerName) {
        Intrinsics.checkNotNullParameter(organizationId, "organizationId");
        Intrinsics.checkNotNullParameter(developerName, "developerName");
        Context context = this.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "appContext");
        return new e(context, organizationId, developerName);
    }
}
