package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.databinding.ServiceYourWayConditionsDescriptionSectionBinding;
import com.disney.wdpro.eservices_ui.olci.databinding.ServiceYourWayRequiredSectionBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.ServiceYourWayListener;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAccessibilityUtils;
import com.disney.wdpro.support.widget.ExpandableView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001b\u001cB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u00132\u0006\u0010\u0014\u001a\u0002H\u00122\u0006\u0010\u0015\u001a\u0002H\u0013H\u0016¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredServiceYourWayAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredServiceYourWayAdapter$AddRequiredServiceYourWayViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "context", "Landroid/content/Context;", "olciAccessibilityUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAccessibilityUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAccessibilityUtils;)V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredServiceYourWayAdapter$RequiredServiceYourWayListener;", BuildConfig.FLAVOR, "", "getKey", "()I", "onBindViewHolder", "", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "setListener", "RequiredServiceYourWayListener", "AddRequiredServiceYourWayViewHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequiredServiceYourWayAdapter implements RequiredDelegateAdapter<AddRequiredServiceYourWayViewHolder, RequiredViewModel> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Nullable
    private RequiredServiceYourWayListener listener;

    @NotNull
    private final OlciAccessibilityUtils olciAccessibilityUtils;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0014\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredServiceYourWayAdapter$AddRequiredServiceYourWayViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayRequiredSectionBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredServiceYourWayAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayRequiredSectionBinding;)V", "Landroid/widget/TextView;", "sywHeader", "Landroid/widget/TextView;", "getSywHeader", "()Landroid/widget/TextView;", "sywDescription", "getSywDescription", "Landroid/widget/RadioButton;", "buttonStandardServices", "Landroid/widget/RadioButton;", "getButtonStandardServices", "()Landroid/widget/RadioButton;", "txtStandardServicesDescription", "getTxtStandardServicesDescription", "buttonNoHouseKeeping", "getButtonNoHouseKeeping", "txtNoHouseKeepingDescription", "getTxtNoHouseKeepingDescription", "Lcom/disney/wdpro/support/widget/ExpandableView;", "additionalDetailsHeader", "Lcom/disney/wdpro/support/widget/ExpandableView;", "getAdditionalDetailsHeader", "()Lcom/disney/wdpro/support/widget/ExpandableView;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayConditionsDescriptionSectionBinding;", "additionalDetailsView", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayConditionsDescriptionSectionBinding;", "getAdditionalDetailsView", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayConditionsDescriptionSectionBinding;", "setAdditionalDetailsView", "(Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayConditionsDescriptionSectionBinding;)V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AddRequiredServiceYourWayViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ExpandableView additionalDetailsHeader;
        public ServiceYourWayConditionsDescriptionSectionBinding additionalDetailsView;

        @NotNull
        private final RadioButton buttonNoHouseKeeping;

        @NotNull
        private final RadioButton buttonStandardServices;

        @NotNull
        private final TextView sywDescription;

        @NotNull
        private final TextView sywHeader;
        final /* synthetic */ RequiredServiceYourWayAdapter this$0;

        @NotNull
        private final TextView txtNoHouseKeepingDescription;

        @NotNull
        private final TextView txtStandardServicesDescription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddRequiredServiceYourWayViewHolder(@NotNull final RequiredServiceYourWayAdapter requiredServiceYourWayAdapter, ServiceYourWayRequiredSectionBinding serviceYourWayRequiredSectionBinding) {
            super(serviceYourWayRequiredSectionBinding.getRoot());
            Intrinsics.checkNotNullParameter(serviceYourWayRequiredSectionBinding, "binding");
            this.this$0 = requiredServiceYourWayAdapter;
            TextView textView = serviceYourWayRequiredSectionBinding.txtServiceYourWayHeader;
            Intrinsics.checkNotNullExpressionValue(textView, "txtServiceYourWayHeader");
            this.sywHeader = textView;
            TextView textView2 = serviceYourWayRequiredSectionBinding.txtServiceYourWayDescription;
            Intrinsics.checkNotNullExpressionValue(textView2, "txtServiceYourWayDescription");
            this.sywDescription = textView2;
            RadioButton radioButton = serviceYourWayRequiredSectionBinding.buttonStandardServices;
            Intrinsics.checkNotNullExpressionValue(radioButton, "buttonStandardServices");
            this.buttonStandardServices = radioButton;
            TextView textView3 = serviceYourWayRequiredSectionBinding.txtStandardServicesDescription;
            Intrinsics.checkNotNullExpressionValue(textView3, "txtStandardServicesDescription");
            this.txtStandardServicesDescription = textView3;
            RadioButton radioButton2 = serviceYourWayRequiredSectionBinding.buttonNoHouseKeeping;
            Intrinsics.checkNotNullExpressionValue(radioButton2, "buttonNoHouseKeeping");
            this.buttonNoHouseKeeping = radioButton2;
            TextView textView4 = serviceYourWayRequiredSectionBinding.txtNoHouseKeepingDescription;
            Intrinsics.checkNotNullExpressionValue(textView4, "txtNoHouseKeepingDescription");
            this.txtNoHouseKeepingDescription = textView4;
            ExpandableView expandableView = serviceYourWayRequiredSectionBinding.additionalDetailsHeader;
            Intrinsics.checkNotNullExpressionValue(expandableView, "additionalDetailsHeader");
            this.additionalDetailsHeader = expandableView;
            Context context = serviceYourWayRequiredSectionBinding.getRoot().getContext();
            if (context != null) {
                ServiceYourWayConditionsDescriptionSectionBinding serviceYourWayConditionsDescriptionSectionBindingInflate = ServiceYourWayConditionsDescriptionSectionBinding.inflate(LayoutInflater.from(context), serviceYourWayRequiredSectionBinding.getRoot(), false);
                Intrinsics.checkNotNullExpressionValue(serviceYourWayConditionsDescriptionSectionBindingInflate, "inflate(...)");
                setAdditionalDetailsView(serviceYourWayConditionsDescriptionSectionBindingInflate);
                expandableView.e();
            }
            radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RequiredServiceYourWayAdapter.AddRequiredServiceYourWayViewHolder._init_$lambda$1(requiredServiceYourWayAdapter, view);
                }
            });
            radioButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RequiredServiceYourWayAdapter.AddRequiredServiceYourWayViewHolder._init_$lambda$2(requiredServiceYourWayAdapter, view);
                }
            });
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RequiredServiceYourWayAdapter.AddRequiredServiceYourWayViewHolder._init_$lambda$3(this.a, requiredServiceYourWayAdapter, view);
                }
            });
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RequiredServiceYourWayAdapter.AddRequiredServiceYourWayViewHolder._init_$lambda$4(this.a, requiredServiceYourWayAdapter, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(RequiredServiceYourWayAdapter requiredServiceYourWayAdapter, View view) {
            RequiredServiceYourWayListener requiredServiceYourWayListener = requiredServiceYourWayAdapter.listener;
            if (requiredServiceYourWayListener != null) {
                requiredServiceYourWayListener.onServiceYourWayOptInChanged(false);
            }
            RequiredServiceYourWayListener requiredServiceYourWayListener2 = requiredServiceYourWayAdapter.listener;
            if (requiredServiceYourWayListener2 != null) {
                requiredServiceYourWayListener2.onStandardServiceTap();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$2(RequiredServiceYourWayAdapter requiredServiceYourWayAdapter, View view) {
            RequiredServiceYourWayListener requiredServiceYourWayListener = requiredServiceYourWayAdapter.listener;
            if (requiredServiceYourWayListener != null) {
                requiredServiceYourWayListener.onServiceYourWayOptInChanged(true);
            }
            RequiredServiceYourWayListener requiredServiceYourWayListener2 = requiredServiceYourWayAdapter.listener;
            if (requiredServiceYourWayListener2 != null) {
                requiredServiceYourWayListener2.onNoHouseKeepingTap();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$3(AddRequiredServiceYourWayViewHolder addRequiredServiceYourWayViewHolder, RequiredServiceYourWayAdapter requiredServiceYourWayAdapter, View view) {
            addRequiredServiceYourWayViewHolder.buttonStandardServices.setChecked(true);
            RequiredServiceYourWayListener requiredServiceYourWayListener = requiredServiceYourWayAdapter.listener;
            if (requiredServiceYourWayListener != null) {
                requiredServiceYourWayListener.onServiceYourWayOptInChanged(false);
            }
            RequiredServiceYourWayListener requiredServiceYourWayListener2 = requiredServiceYourWayAdapter.listener;
            if (requiredServiceYourWayListener2 != null) {
                requiredServiceYourWayListener2.onStandardServiceTap();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$4(AddRequiredServiceYourWayViewHolder addRequiredServiceYourWayViewHolder, RequiredServiceYourWayAdapter requiredServiceYourWayAdapter, View view) {
            addRequiredServiceYourWayViewHolder.buttonNoHouseKeeping.setChecked(true);
            RequiredServiceYourWayListener requiredServiceYourWayListener = requiredServiceYourWayAdapter.listener;
            if (requiredServiceYourWayListener != null) {
                requiredServiceYourWayListener.onServiceYourWayOptInChanged(true);
            }
            RequiredServiceYourWayListener requiredServiceYourWayListener2 = requiredServiceYourWayAdapter.listener;
            if (requiredServiceYourWayListener2 != null) {
                requiredServiceYourWayListener2.onNoHouseKeepingTap();
            }
        }

        @NotNull
        public final ExpandableView getAdditionalDetailsHeader() {
            return this.additionalDetailsHeader;
        }

        @NotNull
        public final ServiceYourWayConditionsDescriptionSectionBinding getAdditionalDetailsView() {
            ServiceYourWayConditionsDescriptionSectionBinding serviceYourWayConditionsDescriptionSectionBinding = this.additionalDetailsView;
            if (serviceYourWayConditionsDescriptionSectionBinding != null) {
                return serviceYourWayConditionsDescriptionSectionBinding;
            }
            Intrinsics.throwUninitializedPropertyAccessException("additionalDetailsView");
            return null;
        }

        @NotNull
        public final RadioButton getButtonNoHouseKeeping() {
            return this.buttonNoHouseKeeping;
        }

        @NotNull
        public final RadioButton getButtonStandardServices() {
            return this.buttonStandardServices;
        }

        @NotNull
        public final TextView getSywDescription() {
            return this.sywDescription;
        }

        @NotNull
        public final TextView getSywHeader() {
            return this.sywHeader;
        }

        @NotNull
        public final TextView getTxtNoHouseKeepingDescription() {
            return this.txtNoHouseKeepingDescription;
        }

        @NotNull
        public final TextView getTxtStandardServicesDescription() {
            return this.txtStandardServicesDescription;
        }

        public final void setAdditionalDetailsView(@NotNull ServiceYourWayConditionsDescriptionSectionBinding serviceYourWayConditionsDescriptionSectionBinding) {
            Intrinsics.checkNotNullParameter(serviceYourWayConditionsDescriptionSectionBinding, "<set-?>");
            this.additionalDetailsView = serviceYourWayConditionsDescriptionSectionBinding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredServiceYourWayAdapter$RequiredServiceYourWayListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/ServiceYourWayListener;", "onStandardServiceTap", "", "onNoHouseKeepingTap", "onServiceYourWayVisible", "onServiceYourWayOptInChanged", "optIn", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface RequiredServiceYourWayListener extends ServiceYourWayListener {
        void onNoHouseKeepingTap();

        void onServiceYourWayOptInChanged(boolean optIn);

        void onServiceYourWayVisible();

        void onStandardServiceTap();
    }

    @Inject
    public RequiredServiceYourWayAdapter(@NotNull Context context, @NotNull OlciAccessibilityUtils olciAccessibilityUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(olciAccessibilityUtils, "olciAccessibilityUtils");
        this.context = context;
        this.olciAccessibilityUtils = olciAccessibilityUtils;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public int getKey() {
        return 7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        RequiredServiceYourWayListener requiredServiceYourWayListener = this.listener;
        if (requiredServiceYourWayListener != null) {
            requiredServiceYourWayListener.onServiceYourWayVisible();
        }
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredServiceYourWayAdapter.AddRequiredServiceYourWayViewHolder");
        AddRequiredServiceYourWayViewHolder addRequiredServiceYourWayViewHolder = (AddRequiredServiceYourWayViewHolder) holder;
        addRequiredServiceYourWayViewHolder.getButtonNoHouseKeeping().setChecked(false);
        addRequiredServiceYourWayViewHolder.getButtonStandardServices().setChecked(true);
    }

    public final void setListener(@Nullable RequiredServiceYourWayListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    @NotNull
    public AddRequiredServiceYourWayViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ServiceYourWayRequiredSectionBinding serviceYourWayRequiredSectionBindingInflate = ServiceYourWayRequiredSectionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(serviceYourWayRequiredSectionBindingInflate, "inflate(...)");
        return new AddRequiredServiceYourWayViewHolder(this, serviceYourWayRequiredSectionBindingInflate);
    }
}
