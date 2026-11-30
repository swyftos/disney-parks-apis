package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.facilityui.e2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FilterActivity;", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/wdpro/facilityui/fragments/filters/g$a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "filter", "onApplyFilter", "(Ljava/lang/Object;)V", "onApplyLiveFilter", "onShouldDismissFilter", "onClearFilter", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "filterState", "onFiltersClose", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)V", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FilterActivity extends com.disney.wdpro.commons.d implements com.disney.wdpro.facilityui.fragments.filters.g.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int FILTER_REQUEST_CODE = 9876;

    @NotNull
    private static final String FILTER_STATE = "filter_state";

    @NotNull
    public static final String RESULT_FILTER_STATE = "result_filter_state";

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.FilterActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FilterActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "filterState", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/model/finderfilter/f;)Landroid/content/Intent;", "", "FILTER_STATE", "Ljava/lang/String;", "", "FILTER_REQUEST_CODE", "I", "RESULT_FILTER_STATE", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent a(@NotNull Context context, @NotNull FilterState filterState) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(filterState, "filterState");
            Intent intent = new Intent(context, (Class<?>) FilterActivity.class);
            intent.putExtra(FilterActivity.FILTER_STATE, filterState);
            return intent;
        }

        private Companion() {
        }
    }

    public void onApplyFilter(@NotNull Object filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
    }

    public void onApplyLiveFilter(@NotNull Object filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
    }

    public void onClearFilter() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(l2.activity_base);
        if (savedInstanceState != null || getIntent().getSerializableExtra(FILTER_STATE) == null) {
            return;
        }
        com.disney.wdpro.facilityui.fragments.filters.g.Companion companion = com.disney.wdpro.facilityui.fragments.filters.g.INSTANCE;
        Serializable serializableExtra = getIntent().getSerializableExtra(FILTER_STATE);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.finderfilter.FilterState");
        ((com.disney.wdpro.commons.d) this).navigator.v(com.disney.wdpro.facilityui.fragments.filters.g.Companion.b(companion, (FilterState) serializableExtra, false, false, 4, null)).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facilityui.fragments.filters.g.a
    public void onFiltersClose(@Nullable FilterState filterState) {
        if (filterState != null) {
            Intent intentPutExtra = new Intent().putExtra(RESULT_FILTER_STATE, filterState);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            setResult(-1, intentPutExtra);
        }
        finish();
        overridePendingTransition(e2.do_nothing, e2.pull_down_to_bottom);
    }

    public void onShouldDismissFilter() {
    }
}
