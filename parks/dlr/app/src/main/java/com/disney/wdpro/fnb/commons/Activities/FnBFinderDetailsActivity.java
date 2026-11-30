package com.disney.wdpro.fnb.commons.Activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/Activities/FnBFinderDetailsActivity;", "Lcom/disney/wdpro/facilityui/activities/FinderDetailsActivity;", "<init>", "()V", StringUtils.EMPTY, "overlapToolbar", "()Z", "Landroid/os/Bundle;", "savedInstanceState", StringUtils.EMPTY, "onCreate", "(Landroid/os/Bundle;)V", "Companion", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnBFinderDetailsActivity extends FinderDetailsActivity {

    @NotNull
    private static final String FACILITY_ID_PARAM = "facility_id";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.Activities.FnBFinderDetailsActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/fnb/commons/Activities/FnBFinderDetailsActivity$a;", StringUtils.EMPTY, "<init>", "()V", "Landroid/content/Context;", "context", StringUtils.EMPTY, "facilityId", StringUtils.EMPTY, "isDeepLink", "isQrCode", "Lcom/disney/wdpro/aligator/d;", "screenType", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;ZZLcom/disney/wdpro/aligator/d;)Landroid/content/Intent;", "FACILITY_ID_PARAM", "Ljava/lang/String;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, boolean z, boolean z2, d dVar, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                z2 = false;
            }
            if ((i & 16) != 0) {
                dVar = d.STACK;
            }
            return companion.a(context, str, z, z2, dVar);
        }

        @NotNull
        public final Intent a(@NotNull Context context, @Nullable String facilityId, boolean isDeepLink, boolean isQrCode, @NotNull d screenType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intent intent = new Intent(context, (Class<?>) FnBFinderDetailsActivity.class);
            intent.putExtra(FnBFinderDetailsActivity.FACILITY_ID_PARAM, facilityId);
            intent.putExtra(FinderDetailsActivity.DETAILS_CONTEXT_PARAM, (Serializable) FinderDetailsActivity.b.DEFAULT);
            intent.putExtra("aligator_extra_activity_type", (Serializable) screenType);
            return intent;
        }

        private Companion() {
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SnowballHeader header = getHeader();
        if (header != null) {
            ViewExtKt.i(header);
        }
    }

    public boolean overlapToolbar() {
        return true;
    }
}
