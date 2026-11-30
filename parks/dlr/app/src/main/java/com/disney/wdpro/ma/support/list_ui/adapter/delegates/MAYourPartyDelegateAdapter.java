package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.ui.views.MAYourPartyView;
import com.disney.wdpro.ma.ui.views.party.MAPartyMemberAdapter;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0016\u0017\u0015B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewType;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "", "usesAdmissionTypeIcons", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Z)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewType;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Z", "Companion", "MAYourPartyViewHolder", "MAYourPartyViewType", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAYourPartyDelegateAdapter implements com.disney.wdpro.commons.adapter.c<MAYourPartyViewHolder, MAYourPartyViewType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_your_party_view_type;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;
    private final boolean usesAdmissionTypeIcons;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAYourPartyDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewType;", "item", "", "bind", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewType;)V", "Lcom/disney/wdpro/ma/ui/views/MAYourPartyView;", "yourPartyView", "Lcom/disney/wdpro/ma/ui/views/MAYourPartyView;", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MAYourPartyViewHolder extends RecyclerView.g0 {
        final /* synthetic */ MAYourPartyDelegateAdapter this$0;

        @NotNull
        private final MAYourPartyView yourPartyView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAYourPartyViewHolder(@NotNull MAYourPartyDelegateAdapter mAYourPartyDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mAYourPartyDelegateAdapter;
            MAYourPartyView mAYourPartyViewFindViewById = view.findViewById(R.id.yourPartyView);
            Intrinsics.checkNotNullExpressionValue(mAYourPartyViewFindViewById, "findViewById(...)");
            this.yourPartyView = mAYourPartyViewFindViewById;
        }

        public final void bind(@NotNull MAYourPartyViewType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.yourPartyView.setupView(this.this$0.rendererFactory, this.this$0.usesAdmissionTypeIcons, new MAYourPartyView.YourPartySectionViewDataModel(item.getEligiblePartyHeader(), item.getChangePartyCta(), item.getEligiblePartyMembers(), item.getEligiblePartyWarningConfig(), item.getIneligiblePartyHeader(), item.getIneligiblePartyMembers(), item.getIneligiblePartyWarningConfig(), item.getHorizontalLineColor(), item.getEligiblePartyHeaderAccessibilityRole(), item.getIneligiblePartyHeaderAccessibilityRole()), item.getChangePartyCtaListener());
        }
    }

    public MAYourPartyDelegateAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, boolean z) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.usesAdmissionTypeIcons = z;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MAYourPartyViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAYourPartyViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_your_party_item_view, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull MAYourPartyViewHolder holder, @NotNull MAYourPartyViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0001H\u0016J\u0010\u0010+\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0001H\u0016J\b\u0010,\u001a\u00020-H\u0016J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\t\u00105\u001a\u00020\u000eHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\t\u00107\u001a\u00020\u0013HÆ\u0003J\t\u00108\u001a\u00020\u0013HÆ\u0003J\u0089\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001J\u0013\u0010:\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020-HÖ\u0001J\t\u0010=\u001a\u00020>HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "eligiblePartyHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "changePartyCta", "eligiblePartyMembers", "", "Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyGuestModel;", "eligiblePartyWarningConfig", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "ineligiblePartyHeader", "ineligiblePartyMembers", "ineligiblePartyWarningConfig", "horizontalLineColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "changePartyCtaListener", "Lkotlin/Function0;", "", "eligiblePartyHeaderAccessibilityRole", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "ineligiblePartyHeaderAccessibilityRole", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Set;Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Set;Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;)V", "getEligiblePartyHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getChangePartyCta", "getEligiblePartyMembers", "()Ljava/util/Set;", "getEligiblePartyWarningConfig", "()Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "getIneligiblePartyHeader", "getIneligiblePartyMembers", "getIneligiblePartyWarningConfig", "getHorizontalLineColor", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getChangePartyCtaListener", "()Lkotlin/jvm/functions/Function0;", "getEligiblePartyHeaderAccessibilityRole", "()Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "getIneligiblePartyHeaderAccessibilityRole", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAYourPartyViewType implements MADiffUtilAdapterItem {

        @NotNull
        private final TextWithAccessibility changePartyCta;

        @NotNull
        private final Function0<Unit> changePartyCtaListener;

        @NotNull
        private final TextWithAccessibility eligiblePartyHeader;

        @NotNull
        private final MAAccessibleViewType eligiblePartyHeaderAccessibilityRole;

        @NotNull
        private final Set<MAPartyMemberAdapter.MAPartyGuestModel> eligiblePartyMembers;

        @NotNull
        private final MAWarningView.Config eligiblePartyWarningConfig;

        @NotNull
        private final MAColorType horizontalLineColor;

        @NotNull
        private final TextWithAccessibility ineligiblePartyHeader;

        @NotNull
        private final MAAccessibleViewType ineligiblePartyHeaderAccessibilityRole;

        @NotNull
        private final Set<MAPartyMemberAdapter.MAPartyGuestModel> ineligiblePartyMembers;

        @NotNull
        private final MAWarningView.Config ineligiblePartyWarningConfig;

        public MAYourPartyViewType(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> set, @NotNull MAWarningView.Config config, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> set2, @NotNull MAWarningView.Config config2, @NotNull MAColorType mAColorType, @NotNull Function0<Unit> function0, @NotNull MAAccessibleViewType mAAccessibleViewType, @NotNull MAAccessibleViewType mAAccessibleViewType2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "eligiblePartyHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "changePartyCta");
            Intrinsics.checkNotNullParameter(set, "eligiblePartyMembers");
            Intrinsics.checkNotNullParameter(config, "eligiblePartyWarningConfig");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "ineligiblePartyHeader");
            Intrinsics.checkNotNullParameter(set2, "ineligiblePartyMembers");
            Intrinsics.checkNotNullParameter(config2, "ineligiblePartyWarningConfig");
            Intrinsics.checkNotNullParameter(mAColorType, "horizontalLineColor");
            Intrinsics.checkNotNullParameter(function0, "changePartyCtaListener");
            Intrinsics.checkNotNullParameter(mAAccessibleViewType, "eligiblePartyHeaderAccessibilityRole");
            Intrinsics.checkNotNullParameter(mAAccessibleViewType2, "ineligiblePartyHeaderAccessibilityRole");
            this.eligiblePartyHeader = textWithAccessibility;
            this.changePartyCta = textWithAccessibility2;
            this.eligiblePartyMembers = set;
            this.eligiblePartyWarningConfig = config;
            this.ineligiblePartyHeader = textWithAccessibility3;
            this.ineligiblePartyMembers = set2;
            this.ineligiblePartyWarningConfig = config2;
            this.horizontalLineColor = mAColorType;
            this.changePartyCtaListener = function0;
            this.eligiblePartyHeaderAccessibilityRole = mAAccessibleViewType;
            this.ineligiblePartyHeaderAccessibilityRole = mAAccessibleViewType2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MAYourPartyViewType copy$default(MAYourPartyViewType mAYourPartyViewType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Set set, MAWarningView.Config config, TextWithAccessibility textWithAccessibility3, Set set2, MAWarningView.Config config2, MAColorType mAColorType, Function0 function0, MAAccessibleViewType mAAccessibleViewType, MAAccessibleViewType mAAccessibleViewType2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = mAYourPartyViewType.eligiblePartyHeader;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = mAYourPartyViewType.changePartyCta;
            }
            if ((i & 4) != 0) {
                set = mAYourPartyViewType.eligiblePartyMembers;
            }
            if ((i & 8) != 0) {
                config = mAYourPartyViewType.eligiblePartyWarningConfig;
            }
            if ((i & 16) != 0) {
                textWithAccessibility3 = mAYourPartyViewType.ineligiblePartyHeader;
            }
            if ((i & 32) != 0) {
                set2 = mAYourPartyViewType.ineligiblePartyMembers;
            }
            if ((i & 64) != 0) {
                config2 = mAYourPartyViewType.ineligiblePartyWarningConfig;
            }
            if ((i & 128) != 0) {
                mAColorType = mAYourPartyViewType.horizontalLineColor;
            }
            if ((i & 256) != 0) {
                function0 = mAYourPartyViewType.changePartyCtaListener;
            }
            if ((i & 512) != 0) {
                mAAccessibleViewType = mAYourPartyViewType.eligiblePartyHeaderAccessibilityRole;
            }
            if ((i & 1024) != 0) {
                mAAccessibleViewType2 = mAYourPartyViewType.ineligiblePartyHeaderAccessibilityRole;
            }
            MAAccessibleViewType mAAccessibleViewType3 = mAAccessibleViewType;
            MAAccessibleViewType mAAccessibleViewType4 = mAAccessibleViewType2;
            MAColorType mAColorType2 = mAColorType;
            Function0 function1 = function0;
            Set set3 = set2;
            MAWarningView.Config config3 = config2;
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            Set set4 = set;
            return mAYourPartyViewType.copy(textWithAccessibility, textWithAccessibility2, set4, config, textWithAccessibility4, set3, config3, mAColorType2, function1, mAAccessibleViewType3, mAAccessibleViewType4);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getEligiblePartyHeader() {
            return this.eligiblePartyHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final MAAccessibleViewType getEligiblePartyHeaderAccessibilityRole() {
            return this.eligiblePartyHeaderAccessibilityRole;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final MAAccessibleViewType getIneligiblePartyHeaderAccessibilityRole() {
            return this.ineligiblePartyHeaderAccessibilityRole;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getChangePartyCta() {
            return this.changePartyCta;
        }

        @NotNull
        public final Set<MAPartyMemberAdapter.MAPartyGuestModel> component3() {
            return this.eligiblePartyMembers;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAWarningView.Config getEligiblePartyWarningConfig() {
            return this.eligiblePartyWarningConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getIneligiblePartyHeader() {
            return this.ineligiblePartyHeader;
        }

        @NotNull
        public final Set<MAPartyMemberAdapter.MAPartyGuestModel> component6() {
            return this.ineligiblePartyMembers;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final MAWarningView.Config getIneligiblePartyWarningConfig() {
            return this.ineligiblePartyWarningConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final MAColorType getHorizontalLineColor() {
            return this.horizontalLineColor;
        }

        @NotNull
        public final Function0<Unit> component9() {
            return this.changePartyCtaListener;
        }

        @NotNull
        public final MAYourPartyViewType copy(@NotNull TextWithAccessibility eligiblePartyHeader, @NotNull TextWithAccessibility changePartyCta, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> eligiblePartyMembers, @NotNull MAWarningView.Config eligiblePartyWarningConfig, @NotNull TextWithAccessibility ineligiblePartyHeader, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> ineligiblePartyMembers, @NotNull MAWarningView.Config ineligiblePartyWarningConfig, @NotNull MAColorType horizontalLineColor, @NotNull Function0<Unit> changePartyCtaListener, @NotNull MAAccessibleViewType eligiblePartyHeaderAccessibilityRole, @NotNull MAAccessibleViewType ineligiblePartyHeaderAccessibilityRole) {
            Intrinsics.checkNotNullParameter(eligiblePartyHeader, "eligiblePartyHeader");
            Intrinsics.checkNotNullParameter(changePartyCta, "changePartyCta");
            Intrinsics.checkNotNullParameter(eligiblePartyMembers, "eligiblePartyMembers");
            Intrinsics.checkNotNullParameter(eligiblePartyWarningConfig, "eligiblePartyWarningConfig");
            Intrinsics.checkNotNullParameter(ineligiblePartyHeader, "ineligiblePartyHeader");
            Intrinsics.checkNotNullParameter(ineligiblePartyMembers, "ineligiblePartyMembers");
            Intrinsics.checkNotNullParameter(ineligiblePartyWarningConfig, "ineligiblePartyWarningConfig");
            Intrinsics.checkNotNullParameter(horizontalLineColor, "horizontalLineColor");
            Intrinsics.checkNotNullParameter(changePartyCtaListener, "changePartyCtaListener");
            Intrinsics.checkNotNullParameter(eligiblePartyHeaderAccessibilityRole, "eligiblePartyHeaderAccessibilityRole");
            Intrinsics.checkNotNullParameter(ineligiblePartyHeaderAccessibilityRole, "ineligiblePartyHeaderAccessibilityRole");
            return new MAYourPartyViewType(eligiblePartyHeader, changePartyCta, eligiblePartyMembers, eligiblePartyWarningConfig, ineligiblePartyHeader, ineligiblePartyMembers, ineligiblePartyWarningConfig, horizontalLineColor, changePartyCtaListener, eligiblePartyHeaderAccessibilityRole, ineligiblePartyHeaderAccessibilityRole);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAYourPartyViewType)) {
                return false;
            }
            MAYourPartyViewType mAYourPartyViewType = (MAYourPartyViewType) other;
            return Intrinsics.areEqual(this.eligiblePartyHeader, mAYourPartyViewType.eligiblePartyHeader) && Intrinsics.areEqual(this.changePartyCta, mAYourPartyViewType.changePartyCta) && Intrinsics.areEqual(this.eligiblePartyMembers, mAYourPartyViewType.eligiblePartyMembers) && Intrinsics.areEqual(this.eligiblePartyWarningConfig, mAYourPartyViewType.eligiblePartyWarningConfig) && Intrinsics.areEqual(this.ineligiblePartyHeader, mAYourPartyViewType.ineligiblePartyHeader) && Intrinsics.areEqual(this.ineligiblePartyMembers, mAYourPartyViewType.ineligiblePartyMembers) && Intrinsics.areEqual(this.ineligiblePartyWarningConfig, mAYourPartyViewType.ineligiblePartyWarningConfig) && Intrinsics.areEqual(this.horizontalLineColor, mAYourPartyViewType.horizontalLineColor) && Intrinsics.areEqual(this.changePartyCtaListener, mAYourPartyViewType.changePartyCtaListener) && Intrinsics.areEqual(this.eligiblePartyHeaderAccessibilityRole, mAYourPartyViewType.eligiblePartyHeaderAccessibilityRole) && Intrinsics.areEqual(this.ineligiblePartyHeaderAccessibilityRole, mAYourPartyViewType.ineligiblePartyHeaderAccessibilityRole);
        }

        @NotNull
        public final TextWithAccessibility getChangePartyCta() {
            return this.changePartyCta;
        }

        @NotNull
        public final Function0<Unit> getChangePartyCtaListener() {
            return this.changePartyCtaListener;
        }

        @NotNull
        public final TextWithAccessibility getEligiblePartyHeader() {
            return this.eligiblePartyHeader;
        }

        @NotNull
        public final MAAccessibleViewType getEligiblePartyHeaderAccessibilityRole() {
            return this.eligiblePartyHeaderAccessibilityRole;
        }

        @NotNull
        public final Set<MAPartyMemberAdapter.MAPartyGuestModel> getEligiblePartyMembers() {
            return this.eligiblePartyMembers;
        }

        @NotNull
        public final MAWarningView.Config getEligiblePartyWarningConfig() {
            return this.eligiblePartyWarningConfig;
        }

        @NotNull
        public final MAColorType getHorizontalLineColor() {
            return this.horizontalLineColor;
        }

        @NotNull
        public final TextWithAccessibility getIneligiblePartyHeader() {
            return this.ineligiblePartyHeader;
        }

        @NotNull
        public final MAAccessibleViewType getIneligiblePartyHeaderAccessibilityRole() {
            return this.ineligiblePartyHeaderAccessibilityRole;
        }

        @NotNull
        public final Set<MAPartyMemberAdapter.MAPartyGuestModel> getIneligiblePartyMembers() {
            return this.ineligiblePartyMembers;
        }

        @NotNull
        public final MAWarningView.Config getIneligiblePartyWarningConfig() {
            return this.ineligiblePartyWarningConfig;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MAYourPartyDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (((((((((((((((((((this.eligiblePartyHeader.hashCode() * 31) + this.changePartyCta.hashCode()) * 31) + this.eligiblePartyMembers.hashCode()) * 31) + this.eligiblePartyWarningConfig.hashCode()) * 31) + this.ineligiblePartyHeader.hashCode()) * 31) + this.ineligiblePartyMembers.hashCode()) * 31) + this.ineligiblePartyWarningConfig.hashCode()) * 31) + this.horizontalLineColor.hashCode()) * 31) + this.changePartyCtaListener.hashCode()) * 31) + this.eligiblePartyHeaderAccessibilityRole.hashCode()) * 31) + this.ineligiblePartyHeaderAccessibilityRole.hashCode();
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof MAYourPartyViewType)) {
                return false;
            }
            MAYourPartyViewType mAYourPartyViewType = (MAYourPartyViewType) other;
            return Intrinsics.areEqual(this.eligiblePartyMembers, mAYourPartyViewType.eligiblePartyMembers) && Intrinsics.areEqual(this.ineligiblePartyMembers, mAYourPartyViewType.ineligiblePartyMembers);
        }

        @NotNull
        public String toString() {
            return "MAYourPartyViewType(eligiblePartyHeader=" + this.eligiblePartyHeader + ", changePartyCta=" + this.changePartyCta + ", eligiblePartyMembers=" + this.eligiblePartyMembers + ", eligiblePartyWarningConfig=" + this.eligiblePartyWarningConfig + ", ineligiblePartyHeader=" + this.ineligiblePartyHeader + ", ineligiblePartyMembers=" + this.ineligiblePartyMembers + ", ineligiblePartyWarningConfig=" + this.ineligiblePartyWarningConfig + ", horizontalLineColor=" + this.horizontalLineColor + ", changePartyCtaListener=" + this.changePartyCtaListener + ", eligiblePartyHeaderAccessibilityRole=" + this.eligiblePartyHeaderAccessibilityRole + ", ineligiblePartyHeaderAccessibilityRole=" + this.ineligiblePartyHeaderAccessibilityRole + ")";
        }

        public /* synthetic */ MAYourPartyViewType(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Set set, MAWarningView.Config config, TextWithAccessibility textWithAccessibility3, Set set2, MAWarningView.Config config2, MAColorType mAColorType, Function0 function0, MAAccessibleViewType mAAccessibleViewType, MAAccessibleViewType mAAccessibleViewType2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, textWithAccessibility2, set, config, textWithAccessibility3, set2, config2, mAColorType, function0, (i & 512) != 0 ? MAAccessibleViewType.Standard.INSTANCE : mAAccessibleViewType, (i & 1024) != 0 ? MAAccessibleViewType.Standard.INSTANCE : mAAccessibleViewType2);
        }
    }
}
