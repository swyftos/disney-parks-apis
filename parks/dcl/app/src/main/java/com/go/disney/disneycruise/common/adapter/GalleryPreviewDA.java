package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.view.GalleryPreviewView;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: GalleryPreviewDA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/GalleryPreviewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/GalleryPreviewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/GalleryPreviewRM;", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GalleryPreviewDA implements DelegateAdapter<ViewHolder, GalleryPreviewRM> {
    private final DelegateClickEventListener delegateClickEventListener;

    public GalleryPreviewDA(DelegateClickEventListener delegateClickEventListener) {
        Intrinsics.checkNotNullParameter(delegateClickEventListener, "delegateClickEventListener");
        this.delegateClickEventListener = delegateClickEventListener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, GalleryPreviewRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: GalleryPreviewDA.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\u0012R\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0018\u0010\u000b\u001a\n \t*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0018\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/GalleryPreviewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/GalleryPreviewRM;", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/GalleryPreviewDA;Landroid/view/ViewGroup;)V", "gallery", "Lcom/go/disney/disneycruise/common/view/GalleryPreviewView;", "kotlin.jvm.PlatformType", "Lcom/go/disney/disneycruise/common/view/GalleryPreviewView;", "galleryContainer", "Landroidx/cardview/widget/CardView;", "Landroidx/cardview/widget/CardView;", "label", Bind.ELEMENT, "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends LayoutViewHolder<GalleryPreviewRM> {
        private final GalleryPreviewView gallery;
        private final CardView galleryContainer;
        private final CardView label;
        final /* synthetic */ GalleryPreviewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(GalleryPreviewDA galleryPreviewDA, ViewGroup parent) {
            super(parent, R$layout.layout_gallery_preview_view);
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = galleryPreviewDA;
            GalleryPreviewView galleryPreviewView = (GalleryPreviewView) this.itemView.findViewById(R$id.gallery);
            this.gallery = galleryPreviewView;
            this.galleryContainer = (CardView) galleryPreviewView.findViewById(R$id.galleryContainer);
            this.label = (CardView) galleryPreviewView.findViewById(R$id.label);
        }

        public void bind$dcl_commons_release(final GalleryPreviewRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            GalleryPreviewView galleryPreviewView = this.gallery;
            final GalleryPreviewDA galleryPreviewDA = this.this$0;
            galleryPreviewView.render(item);
            final ActionEvent action = item.getAction();
            if (action != null) {
                this.galleryContainer.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.GalleryPreviewDA$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GalleryPreviewDA.ViewHolder.bind$lambda$3$lambda$2$lambda$0(action, item, galleryPreviewDA, view);
                    }
                });
                this.label.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.GalleryPreviewDA$ViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GalleryPreviewDA.ViewHolder.bind$lambda$3$lambda$2$lambda$1(action, item, galleryPreviewDA, view);
                    }
                });
            }
            View view = this.itemView;
            view.setContentDescription(view.getContext().getString(R$string.accessibility_button_double_tap, item.getLabelAccessibility()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3$lambda$2$lambda$0(ActionEvent actionEvent, GalleryPreviewRM galleryPreviewRM, GalleryPreviewDA galleryPreviewDA, View view) {
            actionEvent.setParams(galleryPreviewRM.getGallery());
            galleryPreviewDA.delegateClickEventListener.onClickEvent(1113, actionEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3$lambda$2$lambda$1(ActionEvent actionEvent, GalleryPreviewRM galleryPreviewRM, GalleryPreviewDA galleryPreviewDA, View view) {
            actionEvent.setParams(galleryPreviewRM.getGallery());
            galleryPreviewDA.delegateClickEventListener.onClickEvent(1113, actionEvent);
        }
    }
}
