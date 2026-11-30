package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.coroutines.MAKotlinCoroutinesDispatchers;
import com.disney.wdpro.ma.das.ui.detail.DasDetailActivity;
import com.disney.wdpro.ma.support.core.common.DefaultMANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0006J\b\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/di/DasDetailActivityModule;", "", "<init>", "()V", "provideMADispatchers", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "provideMADispatchers$ma_das_ui_release", "provideMANavigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "provideMAHeaderHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "activity", "Lcom/disney/wdpro/ma/das/ui/detail/DasDetailActivity;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasDetailActivityModule {
    public static final int $stable = 0;

    @NotNull
    public final MADispatchers provideMADispatchers$ma_das_ui_release() {
        return new MAKotlinCoroutinesDispatchers();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final MAHeaderHelper provideMAHeaderHelper(@NotNull DasDetailActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new MASnowballHeaderHelper(activity);
    }

    @NotNull
    public final MANavigationIconFactory provideMANavigationIconFactory() {
        return new DefaultMANavigationIconFactory();
    }
}
