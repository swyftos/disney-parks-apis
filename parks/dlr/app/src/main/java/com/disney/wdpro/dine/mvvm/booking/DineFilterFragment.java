package com.disney.wdpro.dine.mvvm.booking;

import android.os.Bundle;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.facilityui.fragments.filters.g;
import com.disney.wdpro.facilityui.model.finderfilter.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/DineFilterFragment;", "Lcom/disney/wdpro/facilityui/fragments/filters/g;", "<init>", "()V", "", "getLayoutResourceId", "()I", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineFilterFragment extends g {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FILTER_STATE = "filterState";

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/DineFilterFragment$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", DineFilterFragment.FILTER_STATE, "Lcom/disney/wdpro/dine/mvvm/booking/DineFilterFragment;", "newInstance", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)Lcom/disney/wdpro/dine/mvvm/booking/DineFilterFragment;", "", "FILTER_STATE", "Ljava/lang/String;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DineFilterFragment newInstance(@NotNull f filterState) {
            Intrinsics.checkNotNullParameter(filterState, DineFilterFragment.FILTER_STATE);
            Bundle bundle = new Bundle();
            bundle.putSerializable(DineFilterFragment.FILTER_STATE, filterState);
            DineFilterFragment dineFilterFragment = new DineFilterFragment();
            dineFilterFragment.setArguments(bundle);
            return dineFilterFragment;
        }

        private Companion() {
        }
    }

    protected int getLayoutResourceId() {
        return R.layout.dine_ui_dine_filter_fragment;
    }
}
