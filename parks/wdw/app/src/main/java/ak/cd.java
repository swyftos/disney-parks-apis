package ak;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class cd extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ ab l;
    public final /* synthetic */ View p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd(ab abVar, View view) {
        super(1);
        this.l = abVar;
        this.p = view;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o4 o4Var = this.l.a;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        o4Var.b.h(dj.c.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL, zBooleanValue);
        if (!zBooleanValue) {
            o4Var.b.j(dj.c.DEVELOPER_SESSION_REPLAY_FPS_VALUE, com.contentsquare.android.core.features.config.model.a.INSTANCE.b(o4Var.b()).getFPS());
        }
        if (!zBooleanValue) {
            o4Var.b.j(dj.c.DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE, com.contentsquare.android.core.features.config.model.a.INSTANCE.b(o4Var.b()).ordinal());
        }
        this.l.h0(this.p);
        this.l.j0(this.p);
        return Unit.INSTANCE;
    }
}
