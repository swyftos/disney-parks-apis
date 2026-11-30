package up;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import com.disney.id.android.OneIDSCALPController;
import com.disney.wdpro.commons.f;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import q80.p;
import q80.r;
import q80.s;
import q80.z;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\u0004J-\u0010\u0010\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0004J)\u0010\u0018\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lup/d;", "Lcom/disney/wdpro/commons/f;", "Lq80/s;", "<init>", "()V", "", "w2", "s2", "x2", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "C2", "([Ljava/lang/String;[I)V", "t2", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lwo/f;", "permission", "granted", "(Lwo/f;)V", "B2", OneIDSCALPController.USE_VERSION_2, "u2", "getAnalyticsPageName", "()Ljava/lang/String;", "Lqm/j;", "analyticsHelper", "Lqm/j;", "Companion", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class d extends f implements s {

    @Inject
    @JvmField
    public j analyticsHelper;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[gv.b.values().length];
            try {
                iArr[gv.b.PreciseLocationEnabled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[gv.b.Dismiss.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(DialogInterface dialogInterface, int i) {
    }

    private final void w2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y2(Context context, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        v80.c.a(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z2(Function2 function2, DialogInterface dialogInterface, int i) {
        function2.invoke(dialogInterface, Integer.valueOf(i));
    }

    public void B2() {
    }

    public final void C2(String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        j jVar = this.analyticsHelper;
        if (jVar != null) {
            r rVar = new r((Map) null, (Map) null, false, 7, (DefaultConstructorMarker) null);
            rVar.a(wo.f.LOCATION, new p((String) null, ""));
            z.l(this, permissions, grantResults, rVar, jVar, this);
        }
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void granted(wo.f permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        super.granted(permission);
        if (permission == wo.f.LOCATION) {
            v2();
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        int intExtra = data != null ? data.getIntExtra("LOCATION_VALIDATION_RESULT", -1) : -1;
        if (requestCode == 2022 && resultCode == -1 && intExtra != -1) {
            int i = b.$EnumSwitchMapping$0[gv.b.values()[intExtra].ordinal()];
            if (i == 1) {
                v2();
            } else {
                if (i != 2) {
                    return;
                }
                u2();
            }
        }
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 2023) {
            if (Build.VERSION.SDK_INT < 31) {
                C2(permissions, grantResults);
                return;
            }
            if (gq.b.b(getContext())) {
                x2();
            } else if (gq.d.b(grantResults)) {
                v2();
            } else {
                w2();
            }
        }
    }

    public final void s2() {
        z.i(this, 2023, this, new wo.f[]{wo.f.LOCATION});
    }

    public final void t2() {
        if (Build.VERSION.SDK_INT < 31) {
            B2();
        } else if (gq.b.b(getContext())) {
            B2();
        } else {
            w2();
        }
    }

    public void u2() {
    }

    public void v2() {
    }

    public final void x2() {
        final Context context = getContext();
        if (context != null) {
            final Function2 function2 = new Function2() { // from class: up.a
                public final Object invoke(Object obj, Object obj2) {
                    return d.y2(context, (DialogInterface) obj, ((Integer) obj2).intValue());
                }
            };
            androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(context);
            aVar.setTitle((CharSequence) null);
            aVar.b(true);
            aVar.i((CharSequence) null);
            aVar.p((CharSequence) null, new DialogInterface.OnClickListener() { // from class: up.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    d.z2(function2, dialogInterface, i);
                }
            });
            aVar.k((CharSequence) null, new DialogInterface.OnClickListener() { // from class: up.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    d.A2(dialogInterface, i);
                }
            });
            aVar.s();
        }
    }
}
