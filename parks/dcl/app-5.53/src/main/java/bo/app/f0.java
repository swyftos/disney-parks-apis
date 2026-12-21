package bo.app;

import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class f0 extends BrazeConfigurationProvider {
    public static final a a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final long a() {
        return ((long) getIntValue(BrazeConfigurationProvider.b.P.b(), 60)) * 1000;
    }

    public final long b() {
        return ((long) getIntValue(BrazeConfigurationProvider.b.Q.b(), 30)) * 1000;
    }

    public final long c() {
        return ((long) getIntValue(BrazeConfigurationProvider.b.R.b(), 10)) * 1000;
    }
}
