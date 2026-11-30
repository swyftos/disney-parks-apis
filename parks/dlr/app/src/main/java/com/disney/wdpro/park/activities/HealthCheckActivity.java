package com.disney.wdpro.park.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.park.fragments.l0;
import com.disney.wdpro.park.fragments.n0;
import com.disney.wdpro.park.fragments.q0;
import com.disney.wdpro.park.w6;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/activities/HealthCheckActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Companion", "a", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HealthCheckActivity extends com.disney.wdpro.support.activities.f {

    @NotNull
    private static final String HEALTH_SCREEN_ARGUMENT = "HealthScreenArgument";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = com.disney.wdpro.support.activities.f.$stable;

    /* JADX INFO: renamed from: com.disney.wdpro.park.activities.HealthCheckActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/park/activities/HealthCheckActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/activities/HealthCheckActivity$b;", "healthScreen", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/park/activities/HealthCheckActivity$b;)Landroid/content/Intent;", "", "HEALTH_SCREEN_ARGUMENT", "Ljava/lang/String;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final synchronized Intent a(@NotNull Context context, @NotNull b healthScreen) {
            Intent intent;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(healthScreen, "healthScreen");
            intent = new Intent(context, (Class<?>) HealthCheckActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.putExtra(HealthCheckActivity.HEALTH_SCREEN_ARGUMENT, healthScreen);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/park/activities/HealthCheckActivity$b;", "", "<init>", "(Ljava/lang/String;I)V", "GUIDELINES", "ADVISORY", "THANK_YOU", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        GUIDELINES,
        ADVISORY,
        THANK_YOU;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    public void onBackPressed() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Fragment q0Var;
        super.onCreate(savedInstanceState);
        synchronized (this) {
            if (savedInstanceState == null) {
                try {
                    Serializable serializableExtra = getIntent().getSerializableExtra(HEALTH_SCREEN_ARGUMENT);
                    if (serializableExtra == b.GUIDELINES) {
                        q0Var = new n0();
                    } else if (serializableExtra == b.ADVISORY) {
                        q0Var = l0.INSTANCE.a();
                    } else {
                        q0Var = serializableExtra == b.THANK_YOU ? new q0() : new n0();
                    }
                    ((com.disney.wdpro.commons.d) this).navigator.v(q0Var).o(w6.fragment_container).navigate();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
