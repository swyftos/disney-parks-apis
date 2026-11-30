package com.disney.wdpro.recommender.core.fragments;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment$setUpLayouts$5$1", "Lcom/squareup/picasso/e;", "", "onSuccess", "()V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "onError", "(Ljava/lang/Exception;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetGeniePlusFragment$setUpLayouts$5$1 implements com.squareup.picasso.e {
    final /* synthetic */ GetGeniePlusFragment this$0;

    GetGeniePlusFragment$setUpLayouts$5$1(GetGeniePlusFragment getGeniePlusFragment) {
        this.this$0 = getGeniePlusFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onError$lambda$1(GetGeniePlusFragment getGeniePlusFragment) {
        getGeniePlusFragment.getBinding().screenHeaderImage.setVisibility(4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onSuccess$lambda$0(GetGeniePlusFragment getGeniePlusFragment) {
        getGeniePlusFragment.getBinding().screenHeaderImage.setVisibility(getGeniePlusFragment.getBinding().geniePlusGroup.getVisibility());
        return Unit.INSTANCE;
    }

    public void onError(Exception e) {
        final GetGeniePlusFragment getGeniePlusFragment = this.this$0;
        getGeniePlusFragment.executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.b1
            public final Object invoke() {
                return GetGeniePlusFragment$setUpLayouts$5$1.onError$lambda$1(getGeniePlusFragment);
            }
        });
    }

    public void onSuccess() {
        final GetGeniePlusFragment getGeniePlusFragment = this.this$0;
        getGeniePlusFragment.executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.a1
            public final Object invoke() {
                return GetGeniePlusFragment$setUpLayouts$5$1.onSuccess$lambda$0(getGeniePlusFragment);
            }
        });
    }
}
