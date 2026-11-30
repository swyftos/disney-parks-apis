package com.disney.wdpro.ma.das.ui.booking.jam;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamScreenConfig;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.jam.MAJamSectionDelegateAdapter;
import com.disney.wdpro.ma.support.jam.MAJamSectionDelegateAdapterListener;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001eR(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u001d¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamSectionDelegateAdapter;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapter;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "Landroidx/recyclerview/widget/RecyclerView$w;", "viewPool", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;", "listener", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", "screenConfig", "<init>", "(Landroidx/recyclerview/widget/RecyclerView$w;Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;)V", _UrlKt.FRAGMENT_ENCODE_SET, "getLayout", "()I", "getConfig", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", "position", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "getAvatarConfig", "(I)Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", _UrlKt.FRAGMENT_ENCODE_SET, "getDisplayedText", "(I)Ljava/lang/String;", _UrlKt.FRAGMENT_ENCODE_SET, "guests", _UrlKt.FRAGMENT_ENCODE_SET, "setPartyMembers", "(Ljava/util/List;)V", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", "Ljava/util/List;", "getGuests", "()Ljava/util/List;", "setGuests", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasJamSectionDelegateAdapter extends MAJamSectionDelegateAdapter<DasJamGuestModel> {
    public List<DasJamGuestModel> guests;

    @NotNull
    private final DasJamScreenConfig screenConfig;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int VIEW_TYPE = DasJamAdapterViewTypeConstants.JAM_SECTION_VIEW_TYPE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamSectionDelegateAdapter$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "VIEW_TYPE", _UrlKt.FRAGMENT_ENCODE_SET, "getVIEW_TYPE", "()I", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return DasJamSectionDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DasJamSectionDelegateAdapter(@NotNull RecyclerView.w wVar, @NotNull MAJamSectionDelegateAdapterListener<DasJamGuestModel> mAJamSectionDelegateAdapterListener, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull DasJamScreenConfig dasJamScreenConfig) {
        super(wVar, mAAssetTypeRendererFactory, mAJamSectionDelegateAdapterListener);
        Intrinsics.checkNotNullParameter(wVar, "viewPool");
        Intrinsics.checkNotNullParameter(mAJamSectionDelegateAdapterListener, "listener");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(dasJamScreenConfig, "screenConfig");
        this.screenConfig = dasJamScreenConfig;
    }

    @NotNull
    protected MAImageConfig getAvatarConfig(int position) {
        return MAImageConfigKt.getMAImageConfig(getGuests().get(position).getGuestImage(), this.screenConfig.getUsesAdmissionTypeIcons());
    }

    @NotNull
    protected String getDisplayedText(int position) {
        return getGuests().get(position).getDisplayedText();
    }

    @NotNull
    public final List<DasJamGuestModel> getGuests() {
        List<DasJamGuestModel> list = this.guests;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guests");
        return null;
    }

    protected int getLayout() {
        return R.layout.ma_jam_section;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setGuests(@NotNull List<DasJamGuestModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.guests = list;
    }

    protected void setPartyMembers(@NotNull List<DasJamGuestModel> guests) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        setGuests(guests);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* JADX INFO: renamed from: getConfig, reason: from getter and merged with bridge method [inline-methods] */
    public DasJamScreenConfig m26getConfig() {
        return this.screenConfig;
    }
}
