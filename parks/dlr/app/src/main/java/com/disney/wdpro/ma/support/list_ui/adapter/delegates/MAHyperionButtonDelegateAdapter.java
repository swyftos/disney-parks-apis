package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.list_ui.databinding.MaItemHyperionButtonBinding;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$Model;)V", "Companion", "ViewHolder", "Model", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAHyperionButtonDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_hyperion_button_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAHyperionButtonDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/support/list_ui/databinding/MaItemHyperionButtonBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter;Lcom/disney/wdpro/ma/support/list_ui/databinding/MaItemHyperionButtonBinding;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$Model;", "item", "", "bind", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$Model;)V", "Lcom/disney/wdpro/support/views/HyperionButton;", "buttonView", "Lcom/disney/wdpro/support/views/HyperionButton;", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final HyperionButton buttonView;
        final /* synthetic */ MAHyperionButtonDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MAHyperionButtonDelegateAdapter mAHyperionButtonDelegateAdapter, MaItemHyperionButtonBinding maItemHyperionButtonBinding) {
            super(maItemHyperionButtonBinding.getRoot());
            Intrinsics.checkNotNullParameter(maItemHyperionButtonBinding, "binding");
            this.this$0 = mAHyperionButtonDelegateAdapter;
            HyperionButton hyperionButton = maItemHyperionButtonBinding.maHyperionButton;
            Intrinsics.checkNotNullExpressionValue(hyperionButton, "maHyperionButton");
            this.buttonView = hyperionButton;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$1(Model model) {
            model.getClickListener().invoke();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            Resources resources = this.buttonView.getResources();
            Intrinsics.checkNotNull(resources);
            marginLayoutParams.height = ResourcesExtensionsKt.px(resources, item.getButtonHeightInDp());
            ViewMargins viewMargins = item.getViewMargins();
            if (viewMargins != null) {
                marginLayoutParams.setMargins(ResourcesExtensionsKt.px(resources, viewMargins.getLeftMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getTopMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getRightMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getBottomMargin()));
            }
            this.buttonView.setEnabled(item.getEnabled());
            this.buttonView.setLayoutParams(marginLayoutParams);
            this.buttonView.setText(item.getButtonText().getText());
            this.buttonView.setContentDescription(item.getButtonText().getAccessibilityText());
            this.buttonView.setButtonType(item.getButtonType());
            ViewExtensionsKt.setOnDebouncedClickListener$default(this.buttonView, 0, new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.delegates.b
                public final Object invoke() {
                    return MAHyperionButtonDelegateAdapter.ViewHolder.bind$lambda$1(item);
                }
            }, 1, (Object) null);
        }
    }

    @Inject
    public MAHyperionButtonDelegateAdapter() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MaItemHyperionButtonBinding maItemHyperionButtonBindingInflate = MaItemHyperionButtonBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(maItemHyperionButtonBindingInflate, "inflate(...)");
        return new ViewHolder(this, maItemHyperionButtonBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\rHÆ\u0003¢\u0006\u0004\b \u0010!JT\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010\u0016J\u001a\u0010)\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0016R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b6\u0010!¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "buttonText", "", "buttonHeightInDp", "Lkotlin/Function0;", "", "clickListener", "Lcom/disney/wdpro/support/views/HyperionButton$b;", "buttonType", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "viewMargins", "", "enabled", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ILkotlin/jvm/functions/Function0;Lcom/disney/wdpro/support/views/HyperionButton$b;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;Z)V", "other", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "getViewType", "()I", "component1", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component2", "component3", "()Lkotlin/jvm/functions/Function0;", "component4", "()Lcom/disney/wdpro/support/views/HyperionButton$b;", "component5", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "component6", "()Z", "copy", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ILkotlin/jvm/functions/Function0;Lcom/disney/wdpro/support/views/HyperionButton$b;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;Z)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHyperionButtonDelegateAdapter$Model;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getButtonText", "I", "getButtonHeightInDp", "Lkotlin/jvm/functions/Function0;", "getClickListener", "Lcom/disney/wdpro/support/views/HyperionButton$b;", "getButtonType", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getViewMargins", "Z", "getEnabled", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        private final int buttonHeightInDp;

        @NotNull
        private final TextWithAccessibility buttonText;

        @NotNull
        private final HyperionButton.b buttonType;

        @NotNull
        private final Function0<Unit> clickListener;
        private final boolean enabled;

        @Nullable
        private final ViewMargins viewMargins;

        public Model(@NotNull TextWithAccessibility textWithAccessibility, int i, @NotNull Function0<Unit> function0, @NotNull HyperionButton.b bVar, @Nullable ViewMargins viewMargins, boolean z) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "buttonText");
            Intrinsics.checkNotNullParameter(function0, "clickListener");
            Intrinsics.checkNotNullParameter(bVar, "buttonType");
            this.buttonText = textWithAccessibility;
            this.buttonHeightInDp = i;
            this.clickListener = function0;
            this.buttonType = bVar;
            this.viewMargins = viewMargins;
            this.enabled = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, TextWithAccessibility textWithAccessibility, int i, Function0 function0, HyperionButton.b bVar, ViewMargins viewMargins, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                textWithAccessibility = model.buttonText;
            }
            if ((i2 & 2) != 0) {
                i = model.buttonHeightInDp;
            }
            if ((i2 & 4) != 0) {
                function0 = model.clickListener;
            }
            if ((i2 & 8) != 0) {
                bVar = model.buttonType;
            }
            if ((i2 & 16) != 0) {
                viewMargins = model.viewMargins;
            }
            if ((i2 & 32) != 0) {
                z = model.enabled;
            }
            ViewMargins viewMargins2 = viewMargins;
            boolean z2 = z;
            return model.copy(textWithAccessibility, i, function0, bVar, viewMargins2, z2);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.buttonText, model.buttonText) && this.buttonHeightInDp == model.buttonHeightInDp && Intrinsics.areEqual(this.viewMargins, model.viewMargins) && this.enabled == model.enabled;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getButtonText() {
            return this.buttonText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getButtonHeightInDp() {
            return this.buttonHeightInDp;
        }

        @NotNull
        public final Function0<Unit> component3() {
            return this.clickListener;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final HyperionButton.b getButtonType() {
            return this.buttonType;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        public final Model copy(@NotNull TextWithAccessibility buttonText, int buttonHeightInDp, @NotNull Function0<Unit> clickListener, @NotNull HyperionButton.b buttonType, @Nullable ViewMargins viewMargins, boolean enabled) {
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            Intrinsics.checkNotNullParameter(buttonType, "buttonType");
            return new Model(buttonText, buttonHeightInDp, clickListener, buttonType, viewMargins, enabled);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.buttonText, model.buttonText) && this.buttonHeightInDp == model.buttonHeightInDp && Intrinsics.areEqual(this.clickListener, model.clickListener) && this.buttonType == model.buttonType && Intrinsics.areEqual(this.viewMargins, model.viewMargins) && this.enabled == model.enabled;
        }

        public final int getButtonHeightInDp() {
            return this.buttonHeightInDp;
        }

        @NotNull
        public final TextWithAccessibility getButtonText() {
            return this.buttonText;
        }

        @NotNull
        public final HyperionButton.b getButtonType() {
            return this.buttonType;
        }

        @NotNull
        public final Function0<Unit> getClickListener() {
            return this.clickListener;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MAHyperionButtonDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((((((this.buttonText.hashCode() * 31) + Integer.hashCode(this.buttonHeightInDp)) * 31) + this.clickListener.hashCode()) * 31) + this.buttonType.hashCode()) * 31;
            ViewMargins viewMargins = this.viewMargins;
            return ((iHashCode + (viewMargins == null ? 0 : viewMargins.hashCode())) * 31) + Boolean.hashCode(this.enabled);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.buttonText, ((Model) other).buttonText);
        }

        @NotNull
        public String toString() {
            return "Model(buttonText=" + this.buttonText + ", buttonHeightInDp=" + this.buttonHeightInDp + ", clickListener=" + this.clickListener + ", buttonType=" + this.buttonType + ", viewMargins=" + this.viewMargins + ", enabled=" + this.enabled + ")";
        }

        public /* synthetic */ Model(TextWithAccessibility textWithAccessibility, int i, Function0 function0, HyperionButton.b bVar, ViewMargins viewMargins, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, i, function0, (i2 & 8) != 0 ? HyperionButton.b.PRIMARY : bVar, (i2 & 16) != 0 ? null : viewMargins, (i2 & 32) != 0 ? true : z);
        }
    }
}
