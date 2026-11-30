package com.disney.wdpro.photopasslib.activation.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.dto.CBEntitlementDTO;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00041234B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010 \u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R&\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u001b0+j\b\u0012\u0004\u0012\u00020\u001b`,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u00100¨\u00065"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "currentPark", "Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter$MultipleEntitlementActivationAdapterListener;", "listener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter$MultipleEntitlementActivationAdapterListener;)V", "Landroid/view/ViewGroup;", "parent", "", ARPlusLensActivity.VIEW_TYPE, "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "viewHolder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "items", "", "formattedCaptureDate", "thirtyDayMMRange", "setMultipleEntitlementItems", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "getCurrentPark", "()Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter$MultipleEntitlementActivationAdapterListener;", "getListener", "()Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter$MultipleEntitlementActivationAdapterListener;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "multipleEntitlementListItems", "Ljava/util/ArrayList;", "mediaItemUICaptureDate", "Ljava/lang/String;", "Companion", "MultipleEntitlementActivationAdapterListener", "MultipleEntitlementActivationViewHolder", "PurchaseNewMMViewHolder", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MultipleEntitlementActivationAdapter extends RecyclerView.h<RecyclerView.g0> {
    private static final int TYPE_MM_ITEM = 0;
    private static final int TYPE_PURCHASE_NEW_MM_ITEM = 1;

    @NotNull
    private final Context context;

    @NotNull
    private final PhotoPassPark currentPark;

    @NotNull
    private final MultipleEntitlementActivationAdapterListener listener;
    private String mediaItemUICaptureDate;

    @NotNull
    private ArrayList<EntitlementUI> multipleEntitlementListItems;
    private String thirtyDayMMRange;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter$MultipleEntitlementActivationAdapterListener;", "", "onItemClickListener", "", "position", "", "entitlementUI", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "onPurchaseNewMMClickListener", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MultipleEntitlementActivationAdapterListener {
        void onItemClickListener(int position, @NotNull EntitlementUI entitlementUI);

        void onPurchaseNewMMClickListener();
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter$MultipleEntitlementActivationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "<init>", "(Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "entitlementUI", "", "bind", "(Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;)V", "Landroid/widget/FrameLayout;", "multipleEntitlementListContent", "Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "activationTitle", "Landroid/widget/TextView;", "activationSubtitle", "activationCaption", "lineBreak", "Landroid/view/View;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MultipleEntitlementActivationViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView activationCaption;

        @NotNull
        private final TextView activationSubtitle;

        @NotNull
        private final TextView activationTitle;

        @NotNull
        private final View lineBreak;

        @NotNull
        private final FrameLayout multipleEntitlementListContent;
        final /* synthetic */ MultipleEntitlementActivationAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultipleEntitlementActivationViewHolder(@NotNull MultipleEntitlementActivationAdapter multipleEntitlementActivationAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = multipleEntitlementActivationAdapter;
            View viewFindViewById = view.findViewById(R.id.activation_multiple_mm_entitlement_item_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.multipleEntitlementListContent = (FrameLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.activation_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.activationTitle = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.activation_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.activationSubtitle = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.activation_caption);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.activationCaption = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.activation_line_break);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.lineBreak = viewFindViewById5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(MultipleEntitlementActivationAdapter multipleEntitlementActivationAdapter, MultipleEntitlementActivationViewHolder multipleEntitlementActivationViewHolder, EntitlementUI entitlementUI, View view) {
            multipleEntitlementActivationAdapter.getListener().onItemClickListener(multipleEntitlementActivationViewHolder.getBindingAdapterPosition(), entitlementUI);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0047  */
        public final void bind(@NotNull final EntitlementUI entitlementUI) {
            String strReplace;
            Intrinsics.checkNotNullParameter(entitlementUI, "entitlementUI");
            CBEntitlementDTO cbActivationDocument = entitlementUI.getCbActivationDocument();
            String subtitle = cbActivationDocument != null ? cbActivationDocument.getSubtitle() : null;
            if (entitlementUI.getEntitlementType().isMemoryMaker()) {
                if (subtitle != null) {
                    String string = this.this$0.getContext().getResources().getString(R.string.pp_activation_mm_date_placeholder);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = this.this$0.thirtyDayMMRange;
                    if (str == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("thirtyDayMMRange");
                        str = null;
                    }
                    strReplace = StringsKt.replace(subtitle, string, str, false);
                } else {
                    strReplace = null;
                }
            } else if (subtitle != null) {
                String string2 = this.this$0.getContext().getResources().getString(R.string.pp_activation_mm_date_placeholder);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = this.this$0.mediaItemUICaptureDate;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaItemUICaptureDate");
                    str2 = null;
                }
                strReplace = StringsKt.replace(subtitle, string2, str2, false);
            } else {
                strReplace = null;
            }
            this.activationSubtitle.setText(strReplace);
            TextView textView = this.activationTitle;
            CBEntitlementDTO cbActivationDocument2 = entitlementUI.getCbActivationDocument();
            textView.setText(cbActivationDocument2 != null ? cbActivationDocument2.getTitle() : null);
            TextView textView2 = this.activationCaption;
            CBEntitlementDTO cbActivationDocument3 = entitlementUI.getCbActivationDocument();
            textView2.setText(cbActivationDocument3 != null ? cbActivationDocument3.getCaption() : null);
            CharSequence text = this.activationCaption.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                com.disney.wdpro.photopasscommons.ext.r.d(this.activationCaption, false, 0L, 3, (Object) null);
                com.disney.wdpro.photopasscommons.ext.r.d(this.lineBreak, false, 0L, 3, (Object) null);
            }
            FrameLayout frameLayout = this.multipleEntitlementListContent;
            final MultipleEntitlementActivationAdapter multipleEntitlementActivationAdapter = this.this$0;
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.activation.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MultipleEntitlementActivationAdapter.MultipleEntitlementActivationViewHolder.bind$lambda$0(multipleEntitlementActivationAdapter, this, entitlementUI, view);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter$PurchaseNewMMViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "<init>", "(Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationAdapter;Landroid/view/View;)V", "", "bind", "()V", "Landroid/widget/Button;", "btnPurchaseNewMM", "Landroid/widget/Button;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PurchaseNewMMViewHolder extends RecyclerView.g0 {

        @NotNull
        private final Button btnPurchaseNewMM;
        final /* synthetic */ MultipleEntitlementActivationAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PurchaseNewMMViewHolder(@NotNull MultipleEntitlementActivationAdapter multipleEntitlementActivationAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = multipleEntitlementActivationAdapter;
            View viewFindViewById = view.findViewById(R.id.entitlement_btn_buy_new);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.btnPurchaseNewMM = (Button) viewFindViewById;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(MultipleEntitlementActivationAdapter multipleEntitlementActivationAdapter, View view) {
            multipleEntitlementActivationAdapter.getListener().onPurchaseNewMMClickListener();
        }

        public final void bind() {
            int i = this.this$0.getCurrentPark() == PhotoPassPark.WDW ? R.string.memory_make_purchase_new_wdw : R.string.memory_make_purchase_new_dlr;
            this.btnPurchaseNewMM.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.this$0.getContext().getString(i)));
            this.btnPurchaseNewMM.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.this$0.getContext().getString(i)));
            Button button = this.btnPurchaseNewMM;
            final MultipleEntitlementActivationAdapter multipleEntitlementActivationAdapter = this.this$0;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.activation.ui.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MultipleEntitlementActivationAdapter.PurchaseNewMMViewHolder.bind$lambda$0(multipleEntitlementActivationAdapter, view);
                }
            });
        }
    }

    public MultipleEntitlementActivationAdapter(@NotNull Context context, @NotNull PhotoPassPark photoPassPark, @NotNull MultipleEntitlementActivationAdapterListener multipleEntitlementActivationAdapterListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(photoPassPark, "currentPark");
        Intrinsics.checkNotNullParameter(multipleEntitlementActivationAdapterListener, "listener");
        this.context = context;
        this.currentPark = photoPassPark;
        this.listener = multipleEntitlementActivationAdapterListener;
        this.multipleEntitlementListItems = new ArrayList<>();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final PhotoPassPark getCurrentPark() {
        return this.currentPark;
    }

    public int getItemCount() {
        return this.multipleEntitlementListItems.size() + 1;
    }

    public int getItemViewType(int position) {
        return position == this.multipleEntitlementListItems.size() ? 1 : 0;
    }

    @NotNull
    public final MultipleEntitlementActivationAdapterListener getListener() {
        return this.listener;
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof MultipleEntitlementActivationViewHolder) {
            EntitlementUI entitlementUI = this.multipleEntitlementListItems.get(position);
            Intrinsics.checkNotNullExpressionValue(entitlementUI, "get(...)");
            ((MultipleEntitlementActivationViewHolder) viewHolder).bind(entitlementUI);
        }
        if (viewHolder instanceof PurchaseNewMMViewHolder) {
            ((PurchaseNewMMViewHolder) viewHolder).bind();
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.activate_multiple_mm_list_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new MultipleEntitlementActivationViewHolder(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(this.context).inflate(R.layout.mm_purchase_new_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new PurchaseNewMMViewHolder(this, viewInflate2);
    }

    public final void setMultipleEntitlementItems(@NotNull List<EntitlementUI> items, @NotNull String formattedCaptureDate, @NotNull String thirtyDayMMRange) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(formattedCaptureDate, "formattedCaptureDate");
        Intrinsics.checkNotNullParameter(thirtyDayMMRange, "thirtyDayMMRange");
        this.multipleEntitlementListItems = new ArrayList<>(items);
        this.mediaItemUICaptureDate = formattedCaptureDate;
        this.thirtyDayMMRange = thirtyDayMMRange;
    }
}
