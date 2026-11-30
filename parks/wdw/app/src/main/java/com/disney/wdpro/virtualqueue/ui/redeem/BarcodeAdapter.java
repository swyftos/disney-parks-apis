package com.disney.wdpro.virtualqueue.ui.redeem;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueDestinationProvider;
import com.disney.wdpro.virtualqueue.core.fragments.FragmentConstants;
import com.disney.wdpro.virtualqueue.databinding.VqRedeemItemBinding;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Position;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueGuestIdMode;
import com.disney.wdpro.virtualqueue.themer.VQColorType;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQImageUrlType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import l80.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0017\u0018\u0000 02\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00041203B?\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00064"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter$BarcodeViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter$BarcodeViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProvider;", "virtualQueueDestinationProvider", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/redeem/QRCodeHelper;", "qrCodeHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProvider;Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Lcom/disney/wdpro/virtualqueue/ui/redeem/QRCodeHelper;)V", "", "setup", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter$BarcodeViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter$BarcodeViewHolder;Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter$BarcodeViewType;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProvider;", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "Lcom/disney/wdpro/virtualqueue/ui/redeem/QRCodeHelper;", "Ll80/a;", "barcodeImageGenerator", "Ll80/a;", "getBarcodeImageGenerator", "()Ll80/a;", "setBarcodeImageGenerator", "(Ll80/a;)V", "", "imageLoadCount", "I", "Companion", "BarcodeViewType", "BarcodeViewHolder", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class BarcodeAdapter implements c<BarcodeViewHolder, BarcodeViewType> {
    public static final int VIEW_TYPE = 12000;
    public a barcodeImageGenerator;

    @NotNull
    private final Context context;

    @NotNull
    private final FacilityUtils facilityUtils;
    private int imageLoadCount;

    @NotNull
    private final LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private final PicassoUtils picassoUtils;

    @NotNull
    private final QRCodeHelper qrCodeHelper;

    @NotNull
    private final VirtualQueueDestinationProvider virtualQueueDestinationProvider;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter$BarcodeViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqRedeemItemBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqRedeemItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqRedeemItemBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BarcodeViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqRedeemItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public BarcodeViewHolder(@NotNull VqRedeemItemBinding vqRedeemItemBinding) {
            Intrinsics.checkNotNullParameter(vqRedeemItemBinding, "binding");
            ConstraintLayout root = vqRedeemItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqRedeemItemBinding;
        }

        @NotNull
        public final VqRedeemItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter$BarcodeViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "guest", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "position", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "Landroid/content/Context;", "context", "", "numberOfItems", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;Lcom/disney/wdpro/virtualqueue/service/model/Position;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Landroid/content/Context;I)V", "getViewType", "()I", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "getGuest", "()Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "getPosition", "()Lcom/disney/wdpro/virtualqueue/service/model/Position;", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "getQueue", "()Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "I", "getNumberOfItems", "Landroid/graphics/Point;", "screenSizePx", "Landroid/graphics/Point;", "getScreenSizePx", "()Landroid/graphics/Point;", "setScreenSizePx", "(Landroid/graphics/Point;)V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BarcodeViewType implements g {
        public static final int $stable = 8;

        @NotNull
        private final Context context;

        @NotNull
        private final LinkedGuest guest;
        private final int numberOfItems;

        @NotNull
        private final Position position;

        @NotNull
        private final Queue queue;

        @NotNull
        private Point screenSizePx;

        public BarcodeViewType(@NotNull LinkedGuest linkedGuest, @NotNull Position position, @NotNull Queue queue, @NotNull Context context, int i) {
            Intrinsics.checkNotNullParameter(linkedGuest, "guest");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
            Intrinsics.checkNotNullParameter(context, "context");
            this.guest = linkedGuest;
            this.position = position;
            this.queue = queue;
            this.context = context;
            this.numberOfItems = i;
            this.screenSizePx = new Point();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            Point point = this.screenSizePx;
            float f = displayMetrics.heightPixels;
            float f2 = displayMetrics.density;
            point.y = (int) (f / f2);
            point.x = (int) (displayMetrics.widthPixels / f2);
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final LinkedGuest getGuest() {
            return this.guest;
        }

        public final int getNumberOfItems() {
            return this.numberOfItems;
        }

        @NotNull
        public final Position getPosition() {
            return this.position;
        }

        @NotNull
        public final Queue getQueue() {
            return this.queue;
        }

        @NotNull
        public final Point getScreenSizePx() {
            return this.screenSizePx;
        }

        public int getViewType() {
            return 12000;
        }

        public final void setScreenSizePx(@NotNull Point point) {
            Intrinsics.checkNotNullParameter(point, "<set-?>");
            this.screenSizePx = point;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter$Factory;", "", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "qrCodeHelper", "Lcom/disney/wdpro/virtualqueue/ui/redeem/QRCodeHelper;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Lcom/disney/wdpro/virtualqueue/ui/redeem/QRCodeHelper;)V", "create", "Lcom/disney/wdpro/virtualqueue/ui/redeem/BarcodeAdapter;", "context", "Landroid/content/Context;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "virtualQueueDestinationProvider", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProvider;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;

        @NotNull
        private final FacilityUtils facilityUtils;

        @NotNull
        private final LinkedGuestUtils linkedGuestUtils;

        @NotNull
        private final PicassoUtils picassoUtils;

        @NotNull
        private final QRCodeHelper qrCodeHelper;

        @Inject
        public Factory(@NotNull PicassoUtils picassoUtils, @NotNull LinkedGuestUtils linkedGuestUtils, @NotNull FacilityUtils facilityUtils, @NotNull QRCodeHelper qRCodeHelper) {
            Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
            Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
            Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
            Intrinsics.checkNotNullParameter(qRCodeHelper, "qrCodeHelper");
            this.picassoUtils = picassoUtils;
            this.linkedGuestUtils = linkedGuestUtils;
            this.facilityUtils = facilityUtils;
            this.qrCodeHelper = qRCodeHelper;
        }

        @NotNull
        public final BarcodeAdapter create(@NotNull Context context, @NotNull VirtualQueueThemer vqThemer, @NotNull VirtualQueueDestinationProvider virtualQueueDestinationProvider) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            Intrinsics.checkNotNullParameter(virtualQueueDestinationProvider, "virtualQueueDestinationProvider");
            return new BarcodeAdapter(context, vqThemer, virtualQueueDestinationProvider, this.picassoUtils, this.linkedGuestUtils, this.facilityUtils, this.qrCodeHelper);
        }
    }

    public BarcodeAdapter(@NotNull Context context, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull VirtualQueueDestinationProvider virtualQueueDestinationProvider, @NotNull PicassoUtils picassoUtils, @NotNull LinkedGuestUtils linkedGuestUtils, @NotNull FacilityUtils facilityUtils, @NotNull QRCodeHelper qRCodeHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(virtualQueueDestinationProvider, "virtualQueueDestinationProvider");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(qRCodeHelper, "qrCodeHelper");
        this.context = context;
        this.vqThemer = virtualQueueThemer;
        this.virtualQueueDestinationProvider = virtualQueueDestinationProvider;
        this.picassoUtils = picassoUtils;
        this.linkedGuestUtils = linkedGuestUtils;
        this.facilityUtils = facilityUtils;
        this.qrCodeHelper = qRCodeHelper;
        setup(context);
    }

    @NotNull
    public final a getBarcodeImageGenerator() {
        a aVar = this.barcodeImageGenerator;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("barcodeImageGenerator");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setBarcodeImageGenerator(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.barcodeImageGenerator = aVar;
    }

    public void setup(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        setBarcodeImageGenerator(new a(context));
    }

    @NotNull
    public BarcodeViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqRedeemItemBinding vqRedeemItemBindingInflate = VqRedeemItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqRedeemItemBindingInflate, "inflate(...)");
        return new BarcodeViewHolder(vqRedeemItemBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull BarcodeViewHolder holder, @NotNull BarcodeViewType item) throws NoWhenBranchMatchedException {
        int dimensionPixelOffset;
        int dimensionPixelOffset2;
        String string$default;
        String strGuestIdLast4;
        String string$default2;
        Facility facility;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        RecyclerView.r layoutParams = ((RecyclerView.g0) holder).itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.r rVar = layoutParams;
        VqRedeemItemBinding binding = holder.getBinding();
        binding.ticketImage.setVisibility(8);
        binding.ticketHeader.setVisibility(8);
        binding.ticketImagePlaceholder.setVisibility(0);
        binding.ticketHeaderPlaceholder.setVisibility(0);
        this.imageLoadCount = 0;
        String imageUrl = this.vqThemer.getImageUrl(VQImageUrlType.RedeemHeaderImageUrl, item.getQueue().getContentId());
        PicassoUtils picassoUtils = this.picassoUtils;
        ImageView imageView = holder.getBinding().ticketHeader;
        Intrinsics.checkNotNullExpressionValue(imageView, "ticketHeader");
        PicassoUtils.loadImage$default(picassoUtils, imageUrl, imageView, null, holder.getBinding().ticketHeaderPlaceholder, null, 20, null);
        holder.getBinding().ticketImagePlaceholder.setBackgroundColor(this.vqThemer.getColor(VQColorType.RedeemPlaceholderBgColor, item.getQueue().getContentId()));
        holder.getBinding().ticketImagePlaceholder.setTextColor(this.vqThemer.getColor(VQColorType.RedeemPlaceholderIconColor, item.getQueue().getContentId()));
        String imageUrl2 = this.vqThemer.getImageUrl(VQImageUrlType.RedeemImageUrl, item.getQueue().getContentId());
        String str = (imageUrl2.length() == 0 && ((facility = this.facilityUtils.getFacility(item.getQueue().getExternalDefinitionId())) == null || (imageUrl2 = facility.getDetailImageUrl()) == null)) ? "" : imageUrl2;
        if (!StringsKt.isBlank(str)) {
            PicassoUtils picassoUtils2 = this.picassoUtils;
            ImageView imageView2 = holder.getBinding().ticketImage;
            Intrinsics.checkNotNullExpressionValue(imageView2, "ticketImage");
            PicassoUtils.loadImage$default(picassoUtils2, str, imageView2, null, holder.getBinding().ticketImagePlaceholder, null, 20, null);
        }
        int i = item.getScreenSizePx().x;
        int i2 = VirtualQueueConstants.REDEEM_CARD_MAX_WIDTH_DP;
        if (i <= 420) {
            i2 = item.getScreenSizePx().x;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, i2, item.getContext().getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, item.getScreenSizePx().x, item.getContext().getResources().getDisplayMetrics());
        if (holder.getBindingAdapterPosition() == 0) {
            dimensionPixelOffset = item.getContext().getResources().getDimensionPixelOffset(R.dimen.vq_redeem_item_margin) + ((iApplyDimension2 - iApplyDimension) / 2);
        } else {
            dimensionPixelOffset = item.getContext().getResources().getDimensionPixelOffset(R.dimen.vq_redeem_item_margin_normal);
        }
        ((ViewGroup.MarginLayoutParams) rVar).leftMargin = dimensionPixelOffset;
        if (holder.getBindingAdapterPosition() == item.getNumberOfItems() - 1) {
            dimensionPixelOffset2 = item.getContext().getResources().getDimensionPixelOffset(R.dimen.vq_redeem_item_margin) + ((iApplyDimension2 - iApplyDimension) / 2);
        } else {
            dimensionPixelOffset2 = item.getContext().getResources().getDimensionPixelOffset(R.dimen.vq_redeem_item_margin_normal);
        }
        ((ViewGroup.MarginLayoutParams) rVar).rightMargin = dimensionPixelOffset2;
        ((ViewGroup.MarginLayoutParams) rVar).width = iApplyDimension - item.getContext().getResources().getDimensionPixelOffset(R.dimen.vq_redeem_item_size_change);
        ((RecyclerView.g0) holder).itemView.setLayoutParams(rVar);
        TextView textView = holder.getBinding().ticketName;
        QueueGuestIdMode guestIdMode = item.getQueue().getGuestIdMode();
        QueueGuestIdMode queueGuestIdMode = QueueGuestIdMode.IDENTIFIED;
        if (guestIdMode == queueGuestIdMode) {
            string$default = this.linkedGuestUtils.displayName(item.getGuest(), this.vqThemer);
        } else {
            string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.RedeemAnonymousPartyName, MapsKt.mapOf(TuplesKt.to("name", this.linkedGuestUtils.displayName(item.getGuest(), this.vqThemer))), item.getQueue().getContentId(), false, 8, null);
        }
        textView.setText(string$default);
        TextView textView2 = holder.getBinding().ticketIdOrPartySize;
        QueueGuestIdMode guestIdMode2 = item.getQueue().getGuestIdMode();
        QueueGuestIdMode queueGuestIdMode2 = QueueGuestIdMode.ANONYMOUS;
        if (guestIdMode2 == queueGuestIdMode2) {
            strGuestIdLast4 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.RedeemAnonymousPartySize, MapsKt.mapOf(TuplesKt.to(AnonymousPartySizeAdapter.PARTY_SIZE, Integer.valueOf(item.getPosition().getAnonymousPartySize()))), item.getQueue().getContentId(), false, 8, null);
        } else {
            strGuestIdLast4 = Intrinsics.areEqual(this.virtualQueueDestinationProvider.getDestination().name(), VirtualQueueConstants.DLR) ? item.getGuest().guestIdLast4() : "";
        }
        textView2.setText(strGuestIdLast4);
        holder.getBinding().ticketIdOrPartySize.setVisibility((Intrinsics.areEqual(this.virtualQueueDestinationProvider.getDestination().name(), VirtualQueueConstants.DLR) || item.getQueue().getGuestIdMode() == queueGuestIdMode2) ? 0 : 8);
        TextView textView3 = holder.getBinding().returnLabel;
        if (!StringsKt.isBlank(item.getPosition().getExpiresAt())) {
            string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.RedeemReturnBy, MapsKt.mapOf(TuplesKt.to("time", this.facilityUtils.formatDisplayableTime(item.getPosition().getExpiresAt()))), item.getQueue().getContentId(), false, 8, null);
        } else {
            string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.RedeemReturnAnytime, item.getQueue().getContentId(), false, 4, null);
        }
        textView3.setText(string$default2);
        holder.getBinding().queueTitle.setText(item.getQueue().getName());
        String string$default3 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NonAttractionSubpark, item.getQueue().getContentId(), false, 4, null);
        if (string$default3 != null && !StringsKt.isBlank(string$default3)) {
            holder.getBinding().subparkTextView.setText(string$default3);
            holder.getBinding().subparkTextView.setVisibility(0);
        } else {
            holder.getBinding().subparkTextView.setVisibility(8);
        }
        if (item.getPosition().getBoardingGroup() != 0 && !StringsKt.isBlank(item.getPosition().getExpiresAt())) {
            holder.getBinding().group.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.RedeemGroup, MapsKt.mapOf(TuplesKt.to("groupNumber", item.getPosition().getBoardingGroupDisplayName())), item.getQueue().getContentId(), false, 8, null));
        } else {
            holder.getBinding().group.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.RedeemGroupAllDay, item.getQueue().getContentId(), false, 4, null));
        }
        holder.getBinding().ticketImagePlaceholder.setText(this.vqThemer.getPeptasiaIcon(VQIconType.CommonVQIcon, item.getQueue().getContentId()));
        holder.getBinding().redeemTicketContainer.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.RedeemHeaderAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("fullName", this.linkedGuestUtils.accessibilityName(item.getGuest(), this.vqThemer)), TuplesKt.to("groupNumber", String.valueOf(item.getPosition().getBoardingGroup())), TuplesKt.to("queueName", item.getQueue().getName()), TuplesKt.to("returnBy", holder.getBinding().returnLabel.getText()), TuplesKt.to("index", item.getQueue().getGuestIdMode() == queueGuestIdMode ? VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.RedeemTicketIndicator, MapsKt.mapOf(new Pair[]{TuplesKt.to("current", String.valueOf(holder.getBindingAdapterPosition() + 1)), TuplesKt.to("total", Integer.valueOf(item.getNumberOfItems()))}), null, false, 12, null) : "")}), item.getQueue().getContentId(), false, 8, null));
        Resources resources = ((RecyclerView.g0) holder).itemView.getResources();
        ViewGroup.LayoutParams layoutParams2 = holder.getBinding().barcode.getLayoutParams();
        ViewGroup.LayoutParams layoutParams3 = holder.getBinding().barcodeContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
        ViewGroup.LayoutParams layoutParams4 = holder.getBinding().ticketHeaderTextContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
        String swid = item.getGuest().getIdentifiers().getSwid();
        if (!Intrinsics.areEqual(item.getPosition().getDisplayIdentifier(), FragmentConstants.SWID_COPY) || swid.length() <= 0) {
            swid = item.getGuest().getGuestId();
        }
        if (item.getQueue().getGuestIdMode() != queueGuestIdMode2 && !Intrinsics.areEqual(this.virtualQueueDestinationProvider.getDestination().name(), VirtualQueueConstants.WDW)) {
            layoutParams2.width = resources.getDimensionPixelSize(R.dimen.vq_redeem_barcode_width);
            layoutParams2.height = resources.getDimensionPixelSize(R.dimen.vq_redeem_barcode_height);
            marginLayoutParams.topMargin = resources.getDimensionPixelSize(R.dimen.vq_margin_30);
            marginLayoutParams2.topMargin = resources.getDimensionPixelSize(R.dimen.vq_margin_12);
            getBarcodeImageGenerator().a(swid).into(holder.getBinding().barcode);
            return;
        }
        layoutParams2.width = resources.getDimensionPixelSize(R.dimen.vq_redeem_qrcode_width);
        layoutParams2.height = resources.getDimensionPixelSize(R.dimen.vq_redeem_qrcode_height);
        marginLayoutParams.topMargin = resources.getDimensionPixelSize(R.dimen.vq_margin_18);
        marginLayoutParams2.topMargin = 0;
        Bitmap bitmapCreateQRImage = new QRCodeHelper().createQRImage(swid, (int) resources.getDimension(R.dimen.vq_redeem_qrcode_width), (int) resources.getDimension(R.dimen.vq_redeem_qrcode_height));
        if (bitmapCreateQRImage != null) {
            holder.getBinding().barcode.setImageBitmap(bitmapCreateQRImage);
        }
    }
}
