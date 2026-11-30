package com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tu.l;
import tu.n;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0019B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/mb/adapter/a;", "Landroidx/recyclerview/widget/r;", "Lix/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/mb/adapter/a$a;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "renderersFactory", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "placeholderDrawable", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/r;", "callback", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/images/MADrawable;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/simple/r;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "e0", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/mb/adapter/a$a;", "holder", "position", "", "d0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/mb/adapter/a$a;I)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends r<ix.a, C0058a> {
    public static final int $stable = 8;

    @NotNull
    private final MADrawable placeholderDrawable;

    @NotNull
    private final MAAssetTypeRendererFactory renderersFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/mb/adapter/a$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/mb/adapter/a;Landroid/view/ViewGroup;)V", "Lix/a;", MMEConstants.ML_MODEL, "", "c", "(Lix/a;)V", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "kotlin.jvm.PlatformType", "simpleMediaAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHawkeyeManageMagicBandAssetAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageMagicBandAssetAdapter.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/mb/adapter/HawkeyeManageMagicBandAssetAdapter$MagicBandViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
    public final class C0058a extends RecyclerView.g0 {
        private final MAAssetView simpleMediaAssetView;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0058a(@NotNull a aVar, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, n.hawkeye_item_simple_media, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = aVar;
            MAAssetView mAAssetViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(l.simpleMediaAssetView);
            this.simpleMediaAssetView = mAAssetViewFindViewById;
            mAAssetViewFindViewById.configure(new MAAssetView.MAAssetViewConfig(aVar.renderersFactory, aVar.placeholderDrawable, (MADrawableFactoryProvider) null, 4, (DefaultConstructorMarker) null));
        }

        public final void c(@NotNull ix.a model) {
            Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
            MAAssetType image = model.getImage();
            if (image != null) {
                this.simpleMediaAssetView.drawAsset(image);
            }
            ((RecyclerView.g0) this).itemView.setAlpha(model instanceof ix.a.HawkeyeSimpleMediaActive ? 1.0f : 0.5f);
            ((RecyclerView.g0) this).itemView.setContentDescription(model.getMediaTabAccessibility());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADrawable mADrawable, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.r rVar) {
        super(rVar);
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "renderersFactory");
        Intrinsics.checkNotNullParameter(mADrawable, "placeholderDrawable");
        Intrinsics.checkNotNullParameter(rVar, "callback");
        this.renderersFactory = mAAssetTypeRendererFactory;
        this.placeholderDrawable = mADrawable;
    }

    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull C0058a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.c((ix.a) item);
    }

    @NotNull
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public C0058a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0058a(this, parent);
    }
}
