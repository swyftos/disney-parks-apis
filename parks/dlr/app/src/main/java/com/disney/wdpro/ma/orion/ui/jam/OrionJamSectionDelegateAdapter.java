package com.disney.wdpro.ma.orion.ui.jam;

import android.content.res.Resources;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.extensions.MAAssetTypeExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.jam.MAJamSectionDelegateAdapter;
import com.disney.wdpro.ma.support.jam.MAJamSectionDelegateAdapterListener;
import com.disney.wdpro.ma.support.jam.MAJamSectionResolutionsViewBuilder;
import com.disney.wdpro.ma.support.jam.MAJamSectionResolutionsViewBuilderConfig;
import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\b\u0001\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00112\u0010\u0010\u0017\u001a\f\u0012\u0004\u0012\u00020\u00020\u0015j\u0002`\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001bH\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010 \u001a\u00020\u001bH\u0014¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\u00020\u00182\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020'H\u0014¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R\u0016\u0010.\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020'8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b(\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010*¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamSectionDelegateAdapter;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Landroidx/recyclerview/widget/RecyclerView$w;", "viewPool", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;", "listener", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder;", "resolutionsViewBuilder", "<init>", "(Landroidx/recyclerview/widget/RecyclerView$w;Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder;)V", "Landroid/view/ViewGroup;", "parent", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$SectionViewHolder;", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$SectionViewHolder;", "holder", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamSection;", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter$SectionViewHolder;Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;)V", "", "getLayout", "()I", "getConfig", "()Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "position", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "getAvatarConfig", "(I)Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "", "getDisplayedText", "(I)Ljava/lang/String;", "", MooPath.PATH_GUESTS, "setPartyMembers", "(Ljava/util/List;)V", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder;", "resolveButtonPadding", "I", "Ljava/util/List;", "getGuests", "()Ljava/util/List;", "setGuests", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionJamSectionDelegateAdapter extends MAJamSectionDelegateAdapter<OrionGuestModel> {
    public static final int VIEW_TYPE = 20011;
    public List<OrionGuestModel> guests;

    @NotNull
    private final MAJamSectionDelegateAdapterListener<OrionGuestModel> listener;

    @NotNull
    private final MAJamSectionResolutionsViewBuilder resolutionsViewBuilder;
    private int resolveButtonPadding;

    @NotNull
    private final OrionJamScreenConfig screenConfig;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionJamSectionDelegateAdapter(@NotNull RecyclerView.w wVar, @NotNull MAJamSectionDelegateAdapterListener<OrionGuestModel> mAJamSectionDelegateAdapterListener, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull OrionJamScreenConfig orionJamScreenConfig, @NotNull MAJamSectionResolutionsViewBuilder mAJamSectionResolutionsViewBuilder) {
        super(wVar, mAAssetTypeRendererFactory, mAJamSectionDelegateAdapterListener);
        Intrinsics.checkNotNullParameter(wVar, "viewPool");
        Intrinsics.checkNotNullParameter(mAJamSectionDelegateAdapterListener, "listener");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(orionJamScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(mAJamSectionResolutionsViewBuilder, "resolutionsViewBuilder");
        this.listener = mAJamSectionDelegateAdapterListener;
        this.screenConfig = orionJamScreenConfig;
        this.resolutionsViewBuilder = mAJamSectionResolutionsViewBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0(OrionJamSectionDelegateAdapter orionJamSectionDelegateAdapter, MAJamSection mAJamSection, MAJamConflictResolution mAJamConflictResolution) {
        Intrinsics.checkNotNullParameter(mAJamConflictResolution, "it");
        orionJamSectionDelegateAdapter.listener.onResolveButtonClicked(mAJamSection, mAJamConflictResolution);
        return Unit.INSTANCE;
    }

    @NotNull
    protected MAImageConfig getAvatarConfig(int position) {
        return MAAssetTypeExtensionsKt.getAvatarConfig(getGuests().get(position).getGuestImage(), this.screenConfig.getUsesAdmissionTypeIcons());
    }

    @NotNull
    protected String getDisplayedText(int position) {
        return getGuests().get(position).getDisplayedText();
    }

    @NotNull
    public final List<OrionGuestModel> getGuests() {
        List<OrionGuestModel> list = this.guests;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MooPath.PATH_GUESTS);
        return null;
    }

    protected int getLayout() {
        return R.layout.ma_jam_section;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setGuests(@NotNull List<OrionGuestModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.guests = list;
    }

    protected void setPartyMembers(@NotNull List<OrionGuestModel> guests) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        setGuests(guests);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* JADX INFO: renamed from: getConfig, reason: from getter and merged with bridge method [inline-methods] */
    public OrionJamScreenConfig m448getConfig() {
        return this.screenConfig;
    }

    @NotNull
    public MAJamSectionDelegateAdapter.SectionViewHolder onCreateViewHolder(@Nullable ViewGroup parent) {
        Resources resources;
        this.resolveButtonPadding = (parent == null || (resources = parent.getResources()) == null) ? 10 : (int) resources.getDimension(R.dimen.dimen_10);
        return super.onCreateViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull MAJamSectionDelegateAdapter.SectionViewHolder holder, @NotNull final MAJamSection<OrionGuestModel> item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBindViewHolder(holder, item);
        this.resolutionsViewBuilder.insertResolutionButtons(new MAJamSectionResolutionsViewBuilderConfig((int) holder.getResolutionButtonsContainer().getResources().getDimension(R.dimen.padding_10), (int) holder.getResolutionButtonsContainer().getResources().getDimension(R.dimen.padding_10)), holder.getResolutionButtonsContainer(), item.getResolutions(), item.getConflictType().hasNoConflict(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.jam.f
            public final Object invoke(Object obj) {
                return OrionJamSectionDelegateAdapter.onBindViewHolder$lambda$0(this.a, item, (MAJamConflictResolution) obj);
            }
        });
    }
}
