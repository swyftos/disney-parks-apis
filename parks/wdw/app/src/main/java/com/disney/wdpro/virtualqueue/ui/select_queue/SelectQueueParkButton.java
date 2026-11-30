package com.disney.wdpro.virtualqueue.ui.select_queue;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.FilterData;
import com.disney.wdpro.virtualqueue.databinding.VqSelectQueueParkItemBinding;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.squareup.picasso.Callback;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u000e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "data", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton$Data;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton$Data;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;)V", "getData", "()Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton$Data;", "parkSelectedColor", "", "parkUnselectedColor", "underlineSelectedColor", "underlineUnselectedColor", "useImages", "", "park", "", "isActive", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueParkItemBinding;", "initView", "", "setParkSelected", "selected", "Data", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectQueueParkButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectQueueParkButton.kt\ncom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Html.kt\nandroidx/core/text/HtmlKt\n*L\n1#1,172:1\n1#2:173\n38#3,5:174\n*S KotlinDebug\n*F\n+ 1 SelectQueueParkButton.kt\ncom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton\n*L\n109#1:174,5\n*E\n"})
public final class SelectQueueParkButton extends FrameLayout {
    private VqSelectQueueParkItemBinding binding;

    @NotNull
    private final Data data;
    private boolean isActive;

    @NotNull
    private String park;
    private int parkSelectedColor;
    private int parkUnselectedColor;

    @NotNull
    private PicassoUtils picassoUtils;
    private int underlineSelectedColor;
    private int underlineUnselectedColor;
    private boolean useImages;

    @NotNull
    private VirtualQueueThemer vqThemer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton$Companion;", "", "<init>", "()V", "adjustParkButtonsHeight", "", "buttons", "", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSelectQueueParkButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectQueueParkButton.kt\ncom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1#2:173\n1869#3,2:174\n*S KotlinDebug\n*F\n+ 1 SelectQueueParkButton.kt\ncom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton$Companion\n*L\n162#1:174,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void adjustParkButtonsHeight(@NotNull List<SelectQueueParkButton> buttons) {
            Integer num;
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            List<SelectQueueParkButton> list = buttons;
            Iterator<T> it = list.iterator();
            if (it.hasNext()) {
                Integer numValueOf = Integer.valueOf(((SelectQueueParkButton) it.next()).getHeight());
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((SelectQueueParkButton) it.next()).getHeight());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                num = numValueOf;
            } else {
                num = null;
            }
            if (num != null) {
                int iIntValue = num.intValue();
                for (SelectQueueParkButton selectQueueParkButton : list) {
                    ViewGroup.LayoutParams layoutParams = selectQueueParkButton.getLayoutParams();
                    layoutParams.height = iIntValue;
                    selectQueueParkButton.setLayoutParams(layoutParams);
                }
            }
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton$Data;", "", "filter", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData;", "width", "", "instance", "", "total", "<init>", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData;ILjava/lang/String;Ljava/lang/String;)V", "getFilter", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData;", "getWidth", "()I", "getInstance", "()Ljava/lang/String;", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Data {
        public static final int $stable = 8;

        @NotNull
        private final FilterData filter;

        @NotNull
        private final String instance;

        @NotNull
        private final String total;
        private final int width;

        public Data(@NotNull FilterData filterData, int i, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(filterData, "filter");
            Intrinsics.checkNotNullParameter(str, "instance");
            Intrinsics.checkNotNullParameter(str2, "total");
            this.filter = filterData;
            this.width = i;
            this.instance = str;
            this.total = str2;
        }

        public static /* synthetic */ Data copy$default(Data data, FilterData filterData, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                filterData = data.filter;
            }
            if ((i2 & 2) != 0) {
                i = data.width;
            }
            if ((i2 & 4) != 0) {
                str = data.instance;
            }
            if ((i2 & 8) != 0) {
                str2 = data.total;
            }
            return data.copy(filterData, i, str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FilterData getFilter() {
            return this.filter;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInstance() {
            return this.instance;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTotal() {
            return this.total;
        }

        @NotNull
        public final Data copy(@NotNull FilterData filter, int width, @NotNull String instance, @NotNull String total) {
            Intrinsics.checkNotNullParameter(filter, "filter");
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(total, "total");
            return new Data(filter, width, instance, total);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.areEqual(this.filter, data.filter) && this.width == data.width && Intrinsics.areEqual(this.instance, data.instance) && Intrinsics.areEqual(this.total, data.total);
        }

        @NotNull
        public final FilterData getFilter() {
            return this.filter;
        }

        @NotNull
        public final String getInstance() {
            return this.instance;
        }

        @NotNull
        public final String getTotal() {
            return this.total;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            return (((((this.filter.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + this.instance.hashCode()) * 31) + this.total.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(filter=" + this.filter + ", width=" + this.width + ", instance=" + this.instance + ", total=" + this.total + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectQueueParkButton(@NotNull Context context, @NotNull Data data, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull PicassoUtils picassoUtils) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        this.data = data;
        this.vqThemer = virtualQueueThemer;
        this.picassoUtils = picassoUtils;
        this.park = "";
        this.parkSelectedColor = androidx.core.content.a.getColor(context, R.color.vq_hyperion_blue_700);
        this.parkUnselectedColor = androidx.core.content.a.getColor(context, R.color.vq_hyperion_blue_300);
        this.underlineSelectedColor = androidx.core.content.a.getColor(context, R.color.vq_hyperion_blue_700);
        this.underlineUnselectedColor = androidx.core.content.a.getColor(context, R.color.vq_hyperion_cool_gray_100);
        VqSelectQueueParkItemBinding vqSelectQueueParkItemBindingInflate = VqSelectQueueParkItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(vqSelectQueueParkItemBindingInflate, "inflate(...)");
        this.binding = vqSelectQueueParkItemBindingInflate;
        initView(data);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x011d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0123  */
    /* JADX WARN: Code duplicated, block: B:47:0x0130  */
    /* JADX WARN: Code duplicated, block: B:50:0x0144  */
    /* JADX WARN: Code duplicated, block: B:51:0x0149  */
    /* JADX WARN: Code duplicated, block: B:54:0x0151  */
    /* JADX WARN: Code duplicated, block: B:55:0x0155  */
    private final void initView(Data data) {
        String imageUrl;
        VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding;
        VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding2;
        String filterIcon;
        Spanned spannedB;
        VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding3;
        VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding4 = this.binding;
        VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding5 = null;
        if (vqSelectQueueParkItemBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vqSelectQueueParkItemBinding4 = null;
        }
        vqSelectQueueParkItemBinding4.parkName.setText(data.getFilter().getTitle());
        this.park = String.valueOf(data.getFilter().getTitle());
        String activeImageUrl = data.getFilter().getActiveImageUrl();
        if (activeImageUrl == null) {
            activeImageUrl = "";
        }
        String imageUrl2 = data.getFilter().getImageUrl();
        String str = imageUrl2 != null ? imageUrl2 : "";
        if (StringsKt.isBlank(activeImageUrl) || StringsKt.isBlank(str)) {
            imageUrl = this.vqThemer.getImageUrl(data.getFilter().getActiveImageUrlData());
            String imageUrl3 = this.vqThemer.getImageUrl(data.getFilter().getImageUrlData());
            if (!StringsKt.isBlank(imageUrl) || StringsKt.isBlank(imageUrl3)) {
                this.useImages = false;
                vqSelectQueueParkItemBinding = this.binding;
                if (vqSelectQueueParkItemBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vqSelectQueueParkItemBinding = null;
                }
                vqSelectQueueParkItemBinding.parkIcon.setVisibility(0);
                vqSelectQueueParkItemBinding2 = this.binding;
                if (vqSelectQueueParkItemBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vqSelectQueueParkItemBinding2 = null;
                }
                TextView textView = vqSelectQueueParkItemBinding2.parkIcon;
                filterIcon = data.getFilter().getIcons().getFilterIcon();
                if (filterIcon != null) {
                    spannedB = v4.b.b(filterIcon, 0, (Html.ImageGetter) null, (Html.TagHandler) null);
                } else {
                    spannedB = null;
                }
                textView.setText(spannedB);
                vqSelectQueueParkItemBinding3 = this.binding;
                if (vqSelectQueueParkItemBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    vqSelectQueueParkItemBinding5 = vqSelectQueueParkItemBinding3;
                }
                vqSelectQueueParkItemBinding5.parkIcon.setTextColor(this.parkUnselectedColor);
            } else {
                this.useImages = true;
                PicassoUtils picassoUtils = this.picassoUtils;
                VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding6 = this.binding;
                if (vqSelectQueueParkItemBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vqSelectQueueParkItemBinding6 = null;
                }
                ImageView imageView = vqSelectQueueParkItemBinding6.parkImageActive;
                Intrinsics.checkNotNullExpressionValue(imageView, "parkImageActive");
                PicassoUtils.loadImage$default(picassoUtils, imageUrl, imageView, null, null, new Callback() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueParkButton.initView.1
                    public void onError(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    public void onSuccess() {
                        SelectQueueParkButton selectQueueParkButton = SelectQueueParkButton.this;
                        selectQueueParkButton.setParkSelected(selectQueueParkButton.isActive);
                    }
                }, 12, null);
                PicassoUtils picassoUtils2 = this.picassoUtils;
                VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding7 = this.binding;
                if (vqSelectQueueParkItemBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    vqSelectQueueParkItemBinding5 = vqSelectQueueParkItemBinding7;
                }
                ImageView imageView2 = vqSelectQueueParkItemBinding5.parkImageInactive;
                Intrinsics.checkNotNullExpressionValue(imageView2, "parkImageInactive");
                PicassoUtils.loadImage$default(picassoUtils2, imageUrl3, imageView2, null, null, new Callback() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueParkButton.initView.2
                    public void onError(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    public void onSuccess() {
                        SelectQueueParkButton selectQueueParkButton = SelectQueueParkButton.this;
                        selectQueueParkButton.setParkSelected(selectQueueParkButton.isActive);
                    }
                }, 12, null);
            }
        } else {
            int identifier = getResources().getIdentifier(StringsKt.substringBeforeLast$default(activeImageUrl, ".", (String) null, 2, (Object) null), "drawable", getContext().getPackageName());
            int identifier2 = getResources().getIdentifier(StringsKt.substringBeforeLast$default(str, ".", (String) null, 2, (Object) null), "drawable", getContext().getPackageName());
            if (identifier == 0 || identifier2 == 0) {
                imageUrl = this.vqThemer.getImageUrl(data.getFilter().getActiveImageUrlData());
                String imageUrl4 = this.vqThemer.getImageUrl(data.getFilter().getImageUrlData());
                if (StringsKt.isBlank(imageUrl)) {
                    this.useImages = false;
                    vqSelectQueueParkItemBinding = this.binding;
                    if (vqSelectQueueParkItemBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vqSelectQueueParkItemBinding = null;
                    }
                    vqSelectQueueParkItemBinding.parkIcon.setVisibility(0);
                    vqSelectQueueParkItemBinding2 = this.binding;
                    if (vqSelectQueueParkItemBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vqSelectQueueParkItemBinding2 = null;
                    }
                    TextView textView2 = vqSelectQueueParkItemBinding2.parkIcon;
                    filterIcon = data.getFilter().getIcons().getFilterIcon();
                    if (filterIcon != null) {
                        spannedB = v4.b.b(filterIcon, 0, (Html.ImageGetter) null, (Html.TagHandler) null);
                    } else {
                        spannedB = null;
                    }
                    textView2.setText(spannedB);
                    vqSelectQueueParkItemBinding3 = this.binding;
                    if (vqSelectQueueParkItemBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        vqSelectQueueParkItemBinding5 = vqSelectQueueParkItemBinding3;
                    }
                    vqSelectQueueParkItemBinding5.parkIcon.setTextColor(this.parkUnselectedColor);
                } else {
                    this.useImages = false;
                    vqSelectQueueParkItemBinding = this.binding;
                    if (vqSelectQueueParkItemBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vqSelectQueueParkItemBinding = null;
                    }
                    vqSelectQueueParkItemBinding.parkIcon.setVisibility(0);
                    vqSelectQueueParkItemBinding2 = this.binding;
                    if (vqSelectQueueParkItemBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vqSelectQueueParkItemBinding2 = null;
                    }
                    TextView textView3 = vqSelectQueueParkItemBinding2.parkIcon;
                    filterIcon = data.getFilter().getIcons().getFilterIcon();
                    if (filterIcon != null) {
                        spannedB = v4.b.b(filterIcon, 0, (Html.ImageGetter) null, (Html.TagHandler) null);
                    } else {
                        spannedB = null;
                    }
                    textView3.setText(spannedB);
                    vqSelectQueueParkItemBinding3 = this.binding;
                    if (vqSelectQueueParkItemBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        vqSelectQueueParkItemBinding5 = vqSelectQueueParkItemBinding3;
                    }
                    vqSelectQueueParkItemBinding5.parkIcon.setTextColor(this.parkUnselectedColor);
                }
            } else {
                Drawable drawable = androidx.core.content.a.getDrawable(getContext(), identifier);
                Drawable drawable2 = androidx.core.content.a.getDrawable(getContext(), identifier2);
                if (drawable == null || drawable2 == null) {
                    imageUrl = this.vqThemer.getImageUrl(data.getFilter().getActiveImageUrlData());
                    String imageUrl5 = this.vqThemer.getImageUrl(data.getFilter().getImageUrlData());
                    if (StringsKt.isBlank(imageUrl)) {
                        this.useImages = false;
                        vqSelectQueueParkItemBinding = this.binding;
                        if (vqSelectQueueParkItemBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            vqSelectQueueParkItemBinding = null;
                        }
                        vqSelectQueueParkItemBinding.parkIcon.setVisibility(0);
                        vqSelectQueueParkItemBinding2 = this.binding;
                        if (vqSelectQueueParkItemBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            vqSelectQueueParkItemBinding2 = null;
                        }
                        TextView textView4 = vqSelectQueueParkItemBinding2.parkIcon;
                        filterIcon = data.getFilter().getIcons().getFilterIcon();
                        if (filterIcon != null) {
                            spannedB = v4.b.b(filterIcon, 0, (Html.ImageGetter) null, (Html.TagHandler) null);
                        } else {
                            spannedB = null;
                        }
                        textView4.setText(spannedB);
                        vqSelectQueueParkItemBinding3 = this.binding;
                        if (vqSelectQueueParkItemBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            vqSelectQueueParkItemBinding5 = vqSelectQueueParkItemBinding3;
                        }
                        vqSelectQueueParkItemBinding5.parkIcon.setTextColor(this.parkUnselectedColor);
                    } else {
                        this.useImages = false;
                        vqSelectQueueParkItemBinding = this.binding;
                        if (vqSelectQueueParkItemBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            vqSelectQueueParkItemBinding = null;
                        }
                        vqSelectQueueParkItemBinding.parkIcon.setVisibility(0);
                        vqSelectQueueParkItemBinding2 = this.binding;
                        if (vqSelectQueueParkItemBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            vqSelectQueueParkItemBinding2 = null;
                        }
                        TextView textView5 = vqSelectQueueParkItemBinding2.parkIcon;
                        filterIcon = data.getFilter().getIcons().getFilterIcon();
                        if (filterIcon != null) {
                            spannedB = v4.b.b(filterIcon, 0, (Html.ImageGetter) null, (Html.TagHandler) null);
                        } else {
                            spannedB = null;
                        }
                        textView5.setText(spannedB);
                        vqSelectQueueParkItemBinding3 = this.binding;
                        if (vqSelectQueueParkItemBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            vqSelectQueueParkItemBinding5 = vqSelectQueueParkItemBinding3;
                        }
                        vqSelectQueueParkItemBinding5.parkIcon.setTextColor(this.parkUnselectedColor);
                    }
                } else {
                    VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding8 = this.binding;
                    if (vqSelectQueueParkItemBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vqSelectQueueParkItemBinding8 = null;
                    }
                    vqSelectQueueParkItemBinding8.parkImageActive.setImageDrawable(drawable);
                    VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding9 = this.binding;
                    if (vqSelectQueueParkItemBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        vqSelectQueueParkItemBinding5 = vqSelectQueueParkItemBinding9;
                    }
                    vqSelectQueueParkItemBinding5.parkImageInactive.setImageDrawable(drawable2);
                    this.useImages = true;
                }
            }
        }
        setParkSelected(false);
        setLayoutParams(new LinearLayout.LayoutParams(data.getWidth(), -2));
    }

    @NotNull
    public final Data getData() {
        return this.data;
    }

    public final void setParkSelected(boolean selected) {
        this.isActive = selected;
        VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding = null;
        if (selected) {
            if (this.useImages) {
                VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding2 = this.binding;
                if (vqSelectQueueParkItemBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vqSelectQueueParkItemBinding2 = null;
                }
                vqSelectQueueParkItemBinding2.parkImageActive.setVisibility(0);
                VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding3 = this.binding;
                if (vqSelectQueueParkItemBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vqSelectQueueParkItemBinding3 = null;
                }
                vqSelectQueueParkItemBinding3.parkImageInactive.setVisibility(4);
            } else {
                VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding4 = this.binding;
                if (vqSelectQueueParkItemBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vqSelectQueueParkItemBinding4 = null;
                }
                vqSelectQueueParkItemBinding4.parkIcon.setTextColor(this.parkSelectedColor);
            }
            VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding5 = this.binding;
            if (vqSelectQueueParkItemBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vqSelectQueueParkItemBinding5 = null;
            }
            vqSelectQueueParkItemBinding5.parkUnderline.setBackgroundColor(this.underlineSelectedColor);
            VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding6 = this.binding;
            if (vqSelectQueueParkItemBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                vqSelectQueueParkItemBinding = vqSelectQueueParkItemBinding6;
            }
            vqSelectQueueParkItemBinding.parkName.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueParkTabSelectedAccessibilityAndroid, MapsKt.mapOf(new Pair[]{TuplesKt.to("parkName", this.park), TuplesKt.to("instance", this.data.getInstance()), TuplesKt.to("total", this.data.getTotal())}), null, false, 12, null));
            return;
        }
        if (this.useImages) {
            VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding7 = this.binding;
            if (vqSelectQueueParkItemBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vqSelectQueueParkItemBinding7 = null;
            }
            vqSelectQueueParkItemBinding7.parkImageActive.setVisibility(4);
            VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding8 = this.binding;
            if (vqSelectQueueParkItemBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vqSelectQueueParkItemBinding8 = null;
            }
            vqSelectQueueParkItemBinding8.parkImageInactive.setVisibility(0);
        } else {
            VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding9 = this.binding;
            if (vqSelectQueueParkItemBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vqSelectQueueParkItemBinding9 = null;
            }
            vqSelectQueueParkItemBinding9.parkIcon.setTextColor(this.parkUnselectedColor);
        }
        VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding10 = this.binding;
        if (vqSelectQueueParkItemBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vqSelectQueueParkItemBinding10 = null;
        }
        vqSelectQueueParkItemBinding10.parkUnderline.setBackgroundColor(this.underlineUnselectedColor);
        VqSelectQueueParkItemBinding vqSelectQueueParkItemBinding11 = this.binding;
        if (vqSelectQueueParkItemBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vqSelectQueueParkItemBinding = vqSelectQueueParkItemBinding11;
        }
        vqSelectQueueParkItemBinding.parkName.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueParkTabAccessibilityAndroid, MapsKt.mapOf(new Pair[]{TuplesKt.to("parkName", this.park), TuplesKt.to("instance", this.data.getInstance()), TuplesKt.to("total", this.data.getTotal())}), null, false, 12, null));
    }
}
