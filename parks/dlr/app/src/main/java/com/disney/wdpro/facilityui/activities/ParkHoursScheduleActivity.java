package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/ParkHoursScheduleActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/facilityui/fragments/parkhours/n$b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "title", "j", "(Ljava/lang/String;)V", "", "useThirdLevelAnimation", "()Z", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkHoursScheduleActivity extends com.disney.wdpro.support.activities.f implements com.disney.wdpro.facilityui.fragments.parkhours.n.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.ParkHoursScheduleActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/ParkHoursScheduleActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "schedule", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Context context, @NotNull String schedule) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(schedule, "schedule");
            Intent intent = new Intent(context, (Class<?>) ParkHoursScheduleActivity.class);
            intent.putExtra(com.disney.wdpro.facilityui.fragments.parkhours.n.SCHEDULE_TYPE, schedule);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent X(@NotNull Context context, @NotNull String str) {
        return INSTANCE.a(context, str);
    }

    @Override // com.disney.wdpro.facilityui.fragments.parkhours.n.b
    public void j(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getStackComponent().setTitleAndContentDescription(title, title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra(com.disney.wdpro.facilityui.fragments.parkhours.n.SCHEDULE_TYPE);
        if (savedInstanceState == null && stringExtra != null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(com.disney.wdpro.facilityui.fragments.parkhours.n.INSTANCE.a(stringExtra)).m().navigate();
        }
        getStackComponent().showDismissNavigation();
    }

    public boolean useThirdLevelAnimation() {
        return false;
    }
}
