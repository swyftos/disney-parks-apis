package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import com.disney.wdpro.ma.support.hyperion.group.MAHyperionRadioGroup;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$Model;)V", "Companion", "ViewHolder", "Model", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MARadioButtonGroupDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_radio_btn_guest_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MARadioButtonGroupDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$Model;", "item", "", "bind", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup;", "radioGroup", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup;", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMARadioButtonGroupDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MARadioButtonGroupDelegateAdapter.kt\ncom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$ViewHolder\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,60:1\n477#2:61\n*S KotlinDebug\n*F\n+ 1 MARadioButtonGroupDelegateAdapter.kt\ncom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$ViewHolder\n*L\n30#1:61\n*E\n"})
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAHyperionRadioGroup radioGroup;
        final /* synthetic */ MARadioButtonGroupDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MARadioButtonGroupDelegateAdapter mARadioButtonGroupDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mARadioButtonGroupDelegateAdapter;
            MAHyperionRadioGroup mAHyperionRadioGroupFindViewById = view.findViewById(R.id.maHyperionRadioGroup);
            Intrinsics.checkNotNullExpressionValue(mAHyperionRadioGroupFindViewById, "findViewById(...)");
            this.radioGroup = mAHyperionRadioGroupFindViewById;
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Sequence sequenceFilter = SequencesKt.filter(x0.a(this.radioGroup), new Function1<Object, Boolean>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.delegates.MARadioButtonGroupDelegateAdapter$ViewHolder$bind$$inlined$filterIsInstance$1
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m8invoke(Object obj) {
                    return Boolean.valueOf(obj instanceof MAHyperionRadioIconButton);
                }
            });
            Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            if (!SequencesKt.toList(sequenceFilter).isEmpty()) {
                MAHyperionRadioGroup.setRadioGroupConfig$default(this.radioGroup, item.getRadioGroupConfig(), false, 2, (Object) null);
                return;
            }
            this.radioGroup.setRadioGroupConfig(item.getRadioGroupConfig(), item.getCustomPositionalText());
            MAHyperionRadioGroup.MAOnCheckedChangeListener onCheckChangedListener = item.getOnCheckChangedListener();
            if (onCheckChangedListener != null) {
                this.radioGroup.setOnCheckedChangeListener(onCheckChangedListener);
            }
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_hyperion_radio_group, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0001H\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MARadioButtonGroupDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "radioGroupConfig", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioGroupConfig;", "onCheckChangedListener", "Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "customPositionalText", "", "<init>", "(Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioGroupConfig;Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;Z)V", "getRadioGroupConfig", "()Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAHyperionRadioGroupConfig;", "getOnCheckChangedListener", "()Lcom/disney/wdpro/ma/support/hyperion/group/MAHyperionRadioGroup$MAOnCheckedChangeListener;", "getCustomPositionalText", "()Z", "compareContentTo", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        private final boolean customPositionalText;

        @Nullable
        private final MAHyperionRadioGroup.MAOnCheckedChangeListener onCheckChangedListener;

        @NotNull
        private final MAHyperionRadioGroup.MAHyperionRadioGroupConfig radioGroupConfig;

        public Model(@NotNull MAHyperionRadioGroup.MAHyperionRadioGroupConfig mAHyperionRadioGroupConfig, @Nullable MAHyperionRadioGroup.MAOnCheckedChangeListener mAOnCheckedChangeListener, boolean z) {
            Intrinsics.checkNotNullParameter(mAHyperionRadioGroupConfig, "radioGroupConfig");
            this.radioGroupConfig = mAHyperionRadioGroupConfig;
            this.onCheckChangedListener = mAOnCheckedChangeListener;
            this.customPositionalText = z;
        }

        public static /* synthetic */ Model copy$default(Model model, MAHyperionRadioGroup.MAHyperionRadioGroupConfig mAHyperionRadioGroupConfig, MAHyperionRadioGroup.MAOnCheckedChangeListener mAOnCheckedChangeListener, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                mAHyperionRadioGroupConfig = model.radioGroupConfig;
            }
            if ((i & 2) != 0) {
                mAOnCheckedChangeListener = model.onCheckChangedListener;
            }
            if ((i & 4) != 0) {
                z = model.customPositionalText;
            }
            return model.copy(mAHyperionRadioGroupConfig, mAOnCheckedChangeListener, z);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAHyperionRadioGroup.MAHyperionRadioGroupConfig getRadioGroupConfig() {
            return this.radioGroupConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAHyperionRadioGroup.MAOnCheckedChangeListener getOnCheckChangedListener() {
            return this.onCheckChangedListener;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getCustomPositionalText() {
            return this.customPositionalText;
        }

        @NotNull
        public final Model copy(@NotNull MAHyperionRadioGroup.MAHyperionRadioGroupConfig radioGroupConfig, @Nullable MAHyperionRadioGroup.MAOnCheckedChangeListener onCheckChangedListener, boolean customPositionalText) {
            Intrinsics.checkNotNullParameter(radioGroupConfig, "radioGroupConfig");
            return new Model(radioGroupConfig, onCheckChangedListener, customPositionalText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.radioGroupConfig, model.radioGroupConfig) && Intrinsics.areEqual(this.onCheckChangedListener, model.onCheckChangedListener) && this.customPositionalText == model.customPositionalText;
        }

        public final boolean getCustomPositionalText() {
            return this.customPositionalText;
        }

        @Nullable
        public final MAHyperionRadioGroup.MAOnCheckedChangeListener getOnCheckChangedListener() {
            return this.onCheckChangedListener;
        }

        @NotNull
        public final MAHyperionRadioGroup.MAHyperionRadioGroupConfig getRadioGroupConfig() {
            return this.radioGroupConfig;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MARadioButtonGroupDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = this.radioGroupConfig.hashCode() * 31;
            MAHyperionRadioGroup.MAOnCheckedChangeListener mAOnCheckedChangeListener = this.onCheckChangedListener;
            return ((iHashCode + (mAOnCheckedChangeListener == null ? 0 : mAOnCheckedChangeListener.hashCode())) * 31) + Boolean.hashCode(this.customPositionalText);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.radioGroupConfig, ((Model) other).radioGroupConfig);
        }

        @NotNull
        public String toString() {
            return "Model(radioGroupConfig=" + this.radioGroupConfig + ", onCheckChangedListener=" + this.onCheckChangedListener + ", customPositionalText=" + this.customPositionalText + ")";
        }

        public /* synthetic */ Model(MAHyperionRadioGroup.MAHyperionRadioGroupConfig mAHyperionRadioGroupConfig, MAHyperionRadioGroup.MAOnCheckedChangeListener mAOnCheckedChangeListener, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAHyperionRadioGroupConfig, mAOnCheckedChangeListener, (i & 4) != 0 ? false : z);
        }
    }
}
