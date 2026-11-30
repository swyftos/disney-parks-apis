package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import android.content.Context;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsScreenContent;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MADefaultViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MADisabilityAccessServiceViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MAFDSViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MANonStandardInventoryViewTypesProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewTypeFactory;", "", "context", "Landroid/content/Context;", "dasViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MADisabilityAccessServiceViewTypesProvider;", "fdsViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MAFDSViewTypesProvider;", "nonStandardInventoryViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MANonStandardInventoryViewTypesProvider;", "defaultViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MADefaultViewTypesProvider;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MADisabilityAccessServiceViewTypesProvider;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MAFDSViewTypesProvider;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MANonStandardInventoryViewTypesProvider;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MADefaultViewTypesProvider;)V", "getContext", "()Landroid/content/Context;", "getViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "nonStandardPassVariant", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants;", "screenContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MANonStandardPassDetailsViewTypeFactory {

    @NotNull
    private final Context context;

    @NotNull
    private final MADisabilityAccessServiceViewTypesProvider dasViewTypesProvider;

    @NotNull
    private final MADefaultViewTypesProvider defaultViewTypesProvider;

    @NotNull
    private final MAFDSViewTypesProvider fdsViewTypesProvider;

    @NotNull
    private final MANonStandardInventoryViewTypesProvider nonStandardInventoryViewTypesProvider;

    @Inject
    public MANonStandardPassDetailsViewTypeFactory(@NotNull Context context, @NotNull MADisabilityAccessServiceViewTypesProvider mADisabilityAccessServiceViewTypesProvider, @NotNull MAFDSViewTypesProvider mAFDSViewTypesProvider, @NotNull MANonStandardInventoryViewTypesProvider mANonStandardInventoryViewTypesProvider, @NotNull MADefaultViewTypesProvider mADefaultViewTypesProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mADisabilityAccessServiceViewTypesProvider, "dasViewTypesProvider");
        Intrinsics.checkNotNullParameter(mAFDSViewTypesProvider, "fdsViewTypesProvider");
        Intrinsics.checkNotNullParameter(mANonStandardInventoryViewTypesProvider, "nonStandardInventoryViewTypesProvider");
        Intrinsics.checkNotNullParameter(mADefaultViewTypesProvider, "defaultViewTypesProvider");
        this.context = context;
        this.dasViewTypesProvider = mADisabilityAccessServiceViewTypesProvider;
        this.fdsViewTypesProvider = mAFDSViewTypesProvider;
        this.nonStandardInventoryViewTypesProvider = mANonStandardInventoryViewTypesProvider;
        this.defaultViewTypesProvider = mADefaultViewTypesProvider;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final List<MADiffUtilAdapterItem> getViewTypes(@NotNull MANonStandardDetailVariants nonStandardPassVariant, @NotNull PassDetailsScreenContent screenContent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(nonStandardPassVariant, "nonStandardPassVariant");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        if (nonStandardPassVariant instanceof MANonStandardDetailVariants.DisabilityAccessService) {
            return this.dasViewTypesProvider.getViewTypes((MANonStandardDetailVariants.DisabilityAccessService) nonStandardPassVariant, screenContent);
        }
        if (nonStandardPassVariant instanceof MANonStandardDetailVariants.FDSVariant) {
            return this.fdsViewTypesProvider.getViewTypes((MANonStandardDetailVariants.FDSVariant) nonStandardPassVariant, screenContent);
        }
        if (nonStandardPassVariant instanceof MANonStandardDetailVariants.NonStandardInventoryVariant) {
            return this.nonStandardInventoryViewTypesProvider.getViewTypes((MANonStandardDetailVariants.NonStandardInventoryVariant) nonStandardPassVariant, screenContent);
        }
        if (nonStandardPassVariant instanceof MANonStandardDetailVariants.DefaultVariant) {
            return this.defaultViewTypesProvider.getViewTypes((MANonStandardDetailVariants.DefaultVariant) nonStandardPassVariant, screenContent);
        }
        throw new NoWhenBranchMatchedException();
    }
}
