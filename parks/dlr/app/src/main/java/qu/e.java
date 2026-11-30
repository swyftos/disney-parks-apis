package qu;

import androidx.lifecycle.e0;
import com.disney.wdpro.hawkeye.ui.common.permissions.HawkeyeFTUEPermissionsModalInput;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\b\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R0\u0010\b\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lqu/e;", "Lqu/c;", "Lqu/e$a;", "invokerInput", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "permissionsHandler", "<init>", "(Lqu/e$a;Lkotlin/jvm/functions/Function1;)V", "Landroidx/lifecycle/e0;", "owner", "onCreate", "(Landroidx/lifecycle/e0;)V", "n", "()V", "Lqu/e$a;", "Lkotlin/jvm/functions/Function1;", "Lg/c;", "Lcom/disney/wdpro/hawkeye/ui/common/permissions/HawkeyeFTUEPermissionsModalInput;", "launcher", "Lg/c;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements c {
    public static final int $stable = 8;

    @NotNull
    private final a invokerInput;
    private g.c<HawkeyeFTUEPermissionsModalInput> launcher;

    @NotNull
    private final Function1<Result<Unit>, Unit> permissionsHandler;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lqu/e$a;", "", "Lg/b;", "activityResultCaller", "Lqu/b;", "contract", "Lcom/disney/wdpro/hawkeye/ui/common/permissions/HawkeyeFTUEPermissionsModalInput;", "input", "<init>", "(Lg/b;Lqu/b;Lcom/disney/wdpro/hawkeye/ui/common/permissions/HawkeyeFTUEPermissionsModalInput;)V", "Lg/b;", "a", "()Lg/b;", "Lqu/b;", "b", "()Lqu/b;", "Lcom/disney/wdpro/hawkeye/ui/common/permissions/HawkeyeFTUEPermissionsModalInput;", "c", "()Lcom/disney/wdpro/hawkeye/ui/common/permissions/HawkeyeFTUEPermissionsModalInput;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        public static final int $stable = 8;

        @NotNull
        private final g.b activityResultCaller;

        @NotNull
        private final b contract;

        @NotNull
        private final HawkeyeFTUEPermissionsModalInput input;

        public a(@NotNull g.b bVar, @NotNull b bVar2, @NotNull HawkeyeFTUEPermissionsModalInput hawkeyeFTUEPermissionsModalInput) {
            Intrinsics.checkNotNullParameter(bVar, "activityResultCaller");
            Intrinsics.checkNotNullParameter(bVar2, "contract");
            Intrinsics.checkNotNullParameter(hawkeyeFTUEPermissionsModalInput, "input");
            this.activityResultCaller = bVar;
            this.contract = bVar2;
            this.input = hawkeyeFTUEPermissionsModalInput;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final g.b getActivityResultCaller() {
            return this.activityResultCaller;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final b getContract() {
            return this.contract;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeFTUEPermissionsModalInput getInput() {
            return this.input;
        }
    }

    public e(@NotNull a aVar, @NotNull Function1<? super Result<Unit>, Unit> function1) {
        Intrinsics.checkNotNullParameter(aVar, "invokerInput");
        Intrinsics.checkNotNullParameter(function1, "permissionsHandler");
        this.invokerInput = aVar;
        this.permissionsHandler = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(e eVar, Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        eVar.permissionsHandler.invoke(result);
    }

    @Override // qu.c
    public void n() {
        g.c<HawkeyeFTUEPermissionsModalInput> cVar = this.launcher;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launcher");
            cVar = null;
        }
        cVar.a(this.invokerInput.getInput());
    }

    public void onCreate(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.launcher = this.invokerInput.getActivityResultCaller().registerForActivityResult(this.invokerInput.getContract(), new g.a() { // from class: qu.d
            public final void a(Object obj) {
                e.b(this.a, (Result) obj);
            }
        });
    }
}
