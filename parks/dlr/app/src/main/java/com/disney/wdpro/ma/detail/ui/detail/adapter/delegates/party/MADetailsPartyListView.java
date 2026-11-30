package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.party;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.databinding.PassDetailPartyMemberListBinding;
import com.disney.wdpro.ma.detail.ui.detail.models.MAPassDetailsPartyMemberUIModel;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ4\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\b\u0010\u001c\u001a\u00020\u000fH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/detail/ui/databinding/PassDetailPartyMemberListBinding;", "setupView", "", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "headerText", "", "party", "", "Lcom/disney/wdpro/ma/detail/ui/detail/models/MAPassDetailsPartyMemberUIModel;", "isParty", "", "avatarConfig", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/party/MADetailsPartyMemberAdapter$DetailPartyAvatarConfig;", "handleAccessibilityForParty", "handleAccessibilityForExperience", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsPartyListView extends ConstraintLayout {

    @NotNull
    private final PassDetailPartyMemberListBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MADetailsPartyListView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void handleAccessibilityForExperience() {
        this.binding.partyContainer.setImportantForAccessibility(2);
        this.binding.partyHeaderTextView.setImportantForAccessibility(1);
        this.binding.partyListRecyclerView.setImportantForAccessibility(1);
    }

    private final void handleAccessibilityForParty(List<MAPassDetailsPartyMemberUIModel> party) {
        this.binding.partyContainer.setImportantForAccessibility(1);
        this.binding.partyHeaderTextView.setImportantForAccessibility(2);
        this.binding.partyListRecyclerView.setImportantForAccessibility(2);
        this.binding.partyContainer.setContentDescription("Experience party of " + party.size() + " " + CollectionsKt.joinToString$default(party, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.party.a
            public final Object invoke(Object obj) {
                return MADetailsPartyListView.handleAccessibilityForParty$lambda$0((MAPassDetailsPartyMemberUIModel) obj);
            }
        }, 31, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence handleAccessibilityForParty$lambda$0(MAPassDetailsPartyMemberUIModel mAPassDetailsPartyMemberUIModel) {
        Intrinsics.checkNotNullParameter(mAPassDetailsPartyMemberUIModel, "it");
        return mAPassDetailsPartyMemberUIModel.getName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setupView(@NotNull MAAssetTypeRendererFactory rendererFactory, @NotNull String headerText, @NotNull List<MAPassDetailsPartyMemberUIModel> party, boolean isParty, @NotNull MADetailsPartyMemberAdapter.DetailPartyAvatarConfig avatarConfig) {
        Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(party, "party");
        Intrinsics.checkNotNullParameter(avatarConfig, "avatarConfig");
        this.binding.partyHeaderTextView.setText(headerText);
        if (isParty) {
            handleAccessibilityForParty(party);
        } else {
            handleAccessibilityForExperience();
        }
        MADetailsPartyMemberAdapter mADetailsPartyMemberAdapter = new MADetailsPartyMemberAdapter(party, rendererFactory, avatarConfig);
        this.binding.partyListRecyclerView.setHasFixedSize(true);
        this.binding.partyListRecyclerView.setAdapter(mADetailsPartyMemberAdapter);
        this.binding.partyListRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        mADetailsPartyMemberAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MADetailsPartyListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MADetailsPartyListView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PassDetailPartyMemberListBinding passDetailPartyMemberListBindingInflate = PassDetailPartyMemberListBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(passDetailPartyMemberListBindingInflate, "inflate(...)");
        this.binding = passDetailPartyMemberListBindingInflate;
        LayoutInflater.from(context).inflate(R.layout.pass_detail_party_member_list, (ViewGroup) this, true);
    }
}
