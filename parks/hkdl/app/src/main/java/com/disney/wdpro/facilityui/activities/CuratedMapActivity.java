package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.facilityui.fragments.f2;
import com.disney.wdpro.support.activities.f;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/CuratedMapActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/Bundle;", "savedInstanceState", "", "P1", "(Landroid/content/Intent;Landroid/os/Bundle;)V", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "(Landroid/content/Intent;)V", "onBackPressed", "Lcom/disney/wdpro/facilityui/fragments/f2;", "genericMapCompositeFragment", "Lcom/disney/wdpro/facilityui/fragments/f2;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CuratedMapActivity extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private f2 genericMapCompositeFragment;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.CuratedMapActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/CuratedMapActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "extendedCategory", "mapType", "Lcom/disney/wdpro/aligator/d;", "screenType", "Landroid/content/Intent;", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/aligator/d;)Landroid/content/Intent;", "EXTENDED_CATEGORY", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent c(Companion companion, Context context, String str, String str2, d dVar, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                dVar = d.FOUNDATION;
            }
            return companion.b(context, str, str2, dVar);
        }

        @JvmStatic
        @JvmOverloads
        public final Intent a(Context context, String str, String str2) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            return c(this, context, str, str2, null, 8, null);
        }

        @JvmStatic
        @JvmOverloads
        public final Intent b(Context context, String extendedCategory, String mapType, d screenType) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intent intent = new Intent(context, (Class<?>) CuratedMapActivity.class);
            intent.putExtra("map_type", mapType);
            intent.putExtra("extended_category", extendedCategory);
            intent.putExtra("aligator_extra_activity_type", screenType);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void P1(Intent intent, Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            f2 f2Var = null;
            f2 f2VarA = f2.INSTANCE.a(intent != null ? intent.getStringExtra("map_type") : null, intent != null ? intent.getStringExtra("extended_category") : null, true);
            this.genericMapCompositeFragment = f2VarA;
            c cVar = this.navigator;
            if (f2VarA == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapCompositeFragment");
                f2VarA = null;
            }
            FragmentNavigationEntry.b bVarV = cVar.v(f2VarA);
            f2 f2Var2 = this.genericMapCompositeFragment;
            if (f2Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapCompositeFragment");
            } else {
                f2Var = f2Var2;
            }
            bVarV.p(f2Var.getAnalyticsPageName()).m().navigate();
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final Intent S1(Context context, String str, String str2) {
        return INSTANCE.a(context, str, str2);
    }

    public void onBackPressed() {
        f2 f2Var = this.genericMapCompositeFragment;
        if (f2Var != null) {
            if (f2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapCompositeFragment");
                f2Var = null;
            }
            if (f2Var.onBackPressed()) {
                return;
            }
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        P1(getIntent(), savedInstanceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        P1(intent, null);
    }
}
