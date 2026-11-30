package m40;

import android.content.Context;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ts.i;
import ts.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lm40/e;", "Lm40/d;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lm40/g;", "callback", "", "a", "(Lm40/g;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lts/i;", "_mapDetailContract", "Lts/i;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e implements d {
    private i _mapDetailContract;
    private final Context context;

    @Inject
    public e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this._mapDetailContract = new i((List) null, (j) null, (ts.h) null, (ts.a) null, 8, (DefaultConstructorMarker) null);
    }

    @Override // m40.d
    public void a(g callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.a(this._mapDetailContract);
    }
}
