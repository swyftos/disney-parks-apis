package com.disney.wdpro.ma.das.ui.errors;

import com.disney.wdpro.ma.das.ui.errors.BannerActionAdapterKt;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0000¨\u0006\u0005"}, d2 = {"toBannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "Lcom/disney/wdpro/ma/support/banner/MABannerAction;", "ma-das-ui_release"}, k = BERTags.INTEGER, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class BannerActionAdapterKt {
    @Nullable
    public static final Function1<BannerAction, Unit> toBannerActionListener(@Nullable final Function1<? super MABannerAction, Unit> function1) {
        if (function1 != null) {
            return new Function1() { // from class: az.a
                public final Object invoke(Object obj) {
                    return BannerActionAdapterKt.toBannerActionListener$lambda$0$0(function1, (BannerAction) obj);
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit toBannerActionListener$lambda$0$0(Function1 function1, BannerAction bannerAction) throws NoWhenBranchMatchedException {
        MABannerAction.Retry dismiss;
        Intrinsics.checkNotNullParameter(bannerAction, "bannerAction");
        if (bannerAction instanceof BannerAction.Retry) {
            dismiss = new MABannerAction.Retry(bannerAction.getBannerTag());
        } else {
            if (!(bannerAction instanceof BannerAction.Dismiss)) {
                throw new NoWhenBranchMatchedException();
            }
            dismiss = new MABannerAction.Dismiss(bannerAction.getBannerTag());
        }
        function1.invoke(dismiss);
        return Unit.INSTANCE;
    }
}
