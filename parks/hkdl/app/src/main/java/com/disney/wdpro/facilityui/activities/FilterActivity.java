package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import ht.g;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ls.e2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FilterActivity;", "Lcom/disney/wdpro/commons/d;", "Lht/g$a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "filter", "R0", "(Ljava/lang/Object;)V", "I0", "J", "d0", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "filterState", "g1", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)V", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FilterActivity extends d implements g.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.FilterActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FilterActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "filterState", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/model/finderfilter/f;)Landroid/content/Intent;", "", "FILTER_STATE", "Ljava/lang/String;", "", "FILTER_REQUEST_CODE", "I", "RESULT_FILTER_STATE", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final Intent a(Context context, FilterState filterState) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(filterState, "filterState");
            Intent intent = new Intent(context, (Class<?>) FilterActivity.class);
            intent.putExtra("filter_state", filterState);
            return intent;
        }

        private Companion() {
        }
    }

    public void I0(Object filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
    }

    public void J() {
    }

    public void R0(Object filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
    }

    public void d0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ht.g.a
    public void g1(FilterState filterState) {
        if (filterState != null) {
            Intent intentPutExtra = new Intent().putExtra("result_filter_state", filterState);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            setResult(-1, intentPutExtra);
        }
        finish();
        overridePendingTransition(e2.do_nothing, e2.pull_down_to_bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.d
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(l2.activity_base);
        if (savedInstanceState != null || getIntent().getSerializableExtra("filter_state") == null) {
            return;
        }
        g.Companion companion = g.INSTANCE;
        Serializable serializableExtra = getIntent().getSerializableExtra("filter_state");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.finderfilter.FilterState");
        this.navigator.v(g.Companion.b(companion, (FilterState) serializableExtra, false, false, 4, null)).m().navigate();
    }
}
