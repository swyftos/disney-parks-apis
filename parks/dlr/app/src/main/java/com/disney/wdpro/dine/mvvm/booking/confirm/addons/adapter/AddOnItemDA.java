package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.PriceView;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiAddOnItemBinding;
import com.disney.wdpro.service.utils.Currency;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0013\u0014\u0015\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ActionsListener;", "Companion", "ViewHolder", "Model", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnItemDA implements c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 801;

    @NotNull
    private final ActionsListener actionsListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ActionsListener;", "", "onAddOnClicked", "", "item", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onAddOnClicked(@NotNull Model item);
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiAddOnItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA;Landroid/view/ViewGroup;)V", "card", "Landroidx/cardview/widget/CardView;", f0.NAME_PROPERTY, "Landroid/widget/TextView;", "description", "minPrice", "Lcom/disney/wdpro/dine/mvvm/common/view/PriceView;", "maxPrice", "priceRangeSeparator", "image", "Landroid/widget/ImageView;", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddOnItemDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnItemDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,114:1\n20#2:115\n*S KotlinDebug\n*F\n+ 1 AddOnItemDA.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$ViewHolder\n*L\n31#1:115\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiAddOnItemBinding> {

        @NotNull
        private final CardView card;

        @NotNull
        private final TextView description;

        @NotNull
        private final ImageView image;

        @NotNull
        private final PriceView maxPrice;

        @NotNull
        private final PriceView minPrice;

        @NotNull
        private final TextView name;

        @NotNull
        private final TextView priceRangeSeparator;
        final /* synthetic */ AddOnItemDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull AddOnItemDA addOnItemDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = addOnItemDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiAddOnItemBinding dineUiAddOnItemBindingInflate = DineUiAddOnItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiAddOnItemBindingInflate, "create(...)");
            super(dineUiAddOnItemBindingInflate);
            CardView cardView = getBinding().addOnCard;
            Intrinsics.checkNotNullExpressionValue(cardView, "addOnCard");
            this.card = cardView;
            TextView textView = getBinding().addOnName;
            Intrinsics.checkNotNullExpressionValue(textView, "addOnName");
            this.name = textView;
            TextView textView2 = getBinding().addOnDescription;
            Intrinsics.checkNotNullExpressionValue(textView2, "addOnDescription");
            this.description = textView2;
            PriceView priceView = getBinding().minAddOnPriceView;
            Intrinsics.checkNotNullExpressionValue(priceView, "minAddOnPriceView");
            this.minPrice = priceView;
            PriceView priceView2 = getBinding().maxAddOnPriceView;
            Intrinsics.checkNotNullExpressionValue(priceView2, "maxAddOnPriceView");
            this.maxPrice = priceView2;
            TextView textView3 = getBinding().priceRangeSeparator;
            Intrinsics.checkNotNullExpressionValue(textView3, "priceRangeSeparator");
            this.priceRangeSeparator = textView3;
            ImageView imageView = getBinding().addOnImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "addOnImage");
            this.image = imageView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(AddOnItemDA addOnItemDA, Model model, View view) {
            addOnItemDA.actionsListener.onAddOnClicked(model);
        }

        public final void bind(@NotNull final Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.name.setText(item.getName());
            this.description.setText(item.getDescription());
            ViewExtensionsKt.loadImageInto(this.image, item.getImageUrl(), R.drawable.fork_knife);
            CardView cardView = this.card;
            final AddOnItemDA addOnItemDA = this.this$0;
            cardView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddOnItemDA.ViewHolder.bind$lambda$0(addOnItemDA, item, view);
                }
            });
            this.minPrice.setPriceTexts(item.getMinPrice());
            this.maxPrice.setPriceTexts(item.getMaxPrice());
            if (item.hasPriceRange()) {
                ViewExtensionsKt.setAsVisible(this.priceRangeSeparator);
                ViewExtensionsKt.setAsVisible(this.maxPrice);
            } else {
                ViewExtensionsKt.setAsGone(this.priceRangeSeparator);
                ViewExtensionsKt.setAsGone(this.maxPrice);
            }
        }
    }

    @Inject
    public AddOnItemDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*BK\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b%\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b&\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010\u0018R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b)\u0010\u0018¨\u0006+"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "", "groupId", f0.NAME_PROPERTY, "description", "Lcom/disney/wdpro/service/utils/Currency;", "minPrice", "maxPrice", "imageUrl", "", "accessibilityPosition", "accessibilityTotalItems", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/utils/Currency;Lcom/disney/wdpro/service/utils/Currency;Ljava/lang/String;II)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "getViewType", "()I", "describeContents", "", "hasPriceRange", "()Z", "Ljava/lang/String;", "getGroupId", "()Ljava/lang/String;", "getName", "getDescription", "Lcom/disney/wdpro/service/utils/Currency;", "getMinPrice", "()Lcom/disney/wdpro/service/utils/Currency;", "getMaxPrice", "getImageUrl", "I", "getAccessibilityPosition", "getAccessibilityTotalItems", "CREATOR", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements g, KParcelable {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final int accessibilityPosition;
        private final int accessibilityTotalItems;

        @NotNull
        private final String description;

        @NotNull
        private final String groupId;

        @Nullable
        private final String imageUrl;

        @NotNull
        private final Currency maxPrice;

        @NotNull
        private final Currency minPrice;

        @NotNull
        private final String name;

        /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemDA$Model$CREATOR, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion implements Parcelable.Creator<Model> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public Model createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Model(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public Model[] newArray(int size) {
                return new Model[size];
            }
        }

        public Model(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Currency currency, @NotNull Currency currency2, @Nullable String str4, int i, int i2) {
            Intrinsics.checkNotNullParameter(str, "groupId");
            Intrinsics.checkNotNullParameter(str2, f0.NAME_PROPERTY);
            Intrinsics.checkNotNullParameter(str3, "description");
            Intrinsics.checkNotNullParameter(currency, "minPrice");
            Intrinsics.checkNotNullParameter(currency2, "maxPrice");
            this.groupId = str;
            this.name = str2;
            this.description = str3;
            this.minPrice = currency;
            this.maxPrice = currency2;
            this.imageUrl = str4;
            this.accessibilityPosition = i;
            this.accessibilityTotalItems = i2;
        }

        @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final int getAccessibilityPosition() {
            return this.accessibilityPosition;
        }

        public final int getAccessibilityTotalItems() {
            return this.accessibilityTotalItems;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getGroupId() {
            return this.groupId;
        }

        @Nullable
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @NotNull
        public final Currency getMaxPrice() {
            return this.maxPrice;
        }

        @NotNull
        public final Currency getMinPrice() {
            return this.minPrice;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 801;
        }

        public final boolean hasPriceRange() {
            return this.minPrice.getCents() != this.maxPrice.getCents();
        }

        @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(this.groupId);
            parcel.writeString(this.name);
            parcel.writeString(this.description);
            parcel.writeDouble(this.minPrice.getDollarAmount());
            parcel.writeDouble(this.maxPrice.getDollarAmount());
            parcel.writeString(this.imageUrl);
            parcel.writeInt(this.accessibilityPosition);
            parcel.writeInt(this.accessibilityTotalItems);
        }

        public /* synthetic */ Model(String str, String str2, String str3, Currency currency, Currency currency2, String str4, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, currency, currency2, (i3 & 32) != 0 ? null : str4, i, i2);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Model(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String str = string == null ? "" : string;
            String string2 = parcel.readString();
            String str2 = string2 == null ? "" : string2;
            String string3 = parcel.readString();
            this(str, str2, string3 == null ? "" : string3, new Currency(parcel.readDouble()), new Currency(parcel.readDouble()), parcel.readString(), parcel.readInt(), parcel.readInt());
        }
    }
}
