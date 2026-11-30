package com.disney.wdpro.ma.orion.ui.terms_and_condition.navigation;

import android.app.Activity;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsNavigator;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionTermsAndConditionsOutput;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsBindingHelper;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.OrionTermsAndConditionsBottomSheetActivity;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.config.OrionTermsAndConditionsNavData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/navigation/OrionTermsAndConditionsNavigatorImpl;", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsNavigator;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBindingHelper;", "termsAndConditionsBindingHelper", "<init>", "(Lcom/disney/wdpro/aligator/c;Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBindingHelper;)V", "Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsOutput;", "output", "", "detailType", "", "navigate", "(Lcom/disney/wdpro/ma/orion/payments/ui/navigation/OrionTermsAndConditionsOutput;Ljava/lang/String;)V", "Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/OrionTermsAndConditionsBindingHelper;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTermsAndConditionsNavigatorImpl implements OrionTermsAndConditionsNavigator {
    public static final int $stable = 8;

    @NotNull
    private final c navigator;

    @NotNull
    private final OrionTermsAndConditionsBindingHelper termsAndConditionsBindingHelper;

    public OrionTermsAndConditionsNavigatorImpl(@NotNull c cVar, @NotNull OrionTermsAndConditionsBindingHelper orionTermsAndConditionsBindingHelper) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(orionTermsAndConditionsBindingHelper, "termsAndConditionsBindingHelper");
        this.navigator = cVar;
        this.termsAndConditionsBindingHelper = orionTermsAndConditionsBindingHelper;
    }

    public void navigate(@NotNull OrionTermsAndConditionsOutput output, @NotNull String detailType) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(detailType, "detailType");
        OrionTermsAndConditionsNavData termsAndConditionsNavData = this.termsAndConditionsBindingHelper.getTermsAndConditionsNavData(output, detailType);
        c cVar = this.navigator;
        OrionTermsAndConditionsBottomSheetActivity.Companion companion = OrionTermsAndConditionsBottomSheetActivity.INSTANCE;
        Activity activityH = cVar.h();
        Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
        cVar.o(companion.createNavigationEntry(activityH, termsAndConditionsNavData));
    }
}
