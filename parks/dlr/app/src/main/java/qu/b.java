package qu;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.hawkeye.ui.common.permissions.HawkeyeFTUEPermissionsModalInput;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.support.ftue.FtueActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00050\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lqu/b;", "Lh/a;", "Lcom/disney/wdpro/hawkeye/ui/common/permissions/HawkeyeFTUEPermissionsModalInput;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<init>", "()V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/common/permissions/HawkeyeFTUEPermissionsModalInput;)Landroid/content/Intent;", "", "resultCode", "intent", "parseResult", "(ILandroid/content/Intent;)Lcom/disney/wdpro/ma/support/core/result/Result;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends h.a<HawkeyeFTUEPermissionsModalInput, Result<? extends Unit>> {
    public static final int $stable = 8;

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Intent createIntent(@NotNull Context context, @NotNull HawkeyeFTUEPermissionsModalInput input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intent = new Intent(context, (Class<?>) FtueActivity.class);
        intent.setAction(input.getAction());
        intent.putExtra("feature", input.getLobId());
        return intent;
    }

    @NotNull
    /* JADX INFO: renamed from: parseResult, reason: merged with bridge method [inline-methods] */
    public Result<Unit> m47parseResult(int resultCode, @Nullable Intent intent) {
        return resultCode == -1 ? new Result.Success(Unit.INSTANCE) : new Result.Failure(new a());
    }
}
