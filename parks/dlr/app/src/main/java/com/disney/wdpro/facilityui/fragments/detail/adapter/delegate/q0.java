package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.views.AnimatedImageView;
import javax.inject.Inject;
import jo.ImageItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class q0 implements com.disney.wdpro.commons.adapter.c<b, ImageItem> {
    private final Context context;
    private final com.disney.wdpro.facilityui.fragments.y0 facilityConfig;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    class a implements com.squareup.picasso.e {
        final /* synthetic */ ro.x val$finderItem;
        final /* synthetic */ b val$holder;
        final /* synthetic */ ImageItem val$imageItem;
        final /* synthetic */ String val$noImageAvailable;

        a(b bVar, ro.x xVar, ImageItem imageItem, String str) {
            this.val$holder = bVar;
            this.val$finderItem = xVar;
            this.val$imageItem = imageItem;
            this.val$noImageAvailable = str;
        }

        public void onError(Exception exc) {
            this.val$holder.placeHolderTextView.setText(this.val$noImageAvailable);
        }

        public void onSuccess() {
            String strB;
            if (!q0.this.h(this.val$holder, this.val$finderItem) || (strB = ((ro.v) this.val$finderItem).b()) == null) {
                return;
            }
            if (this.val$imageItem.getIsPauseCalled()) {
                this.val$holder.facilityAnimatedImageView.H();
            } else {
                this.val$holder.facilityAnimatedImageView.v(strB, new AnimatedImageView.f());
            }
        }
    }

    public class b extends RecyclerView.g0 {
        public final TextView detailResortHeaderTextView;
        public final AnimatedImageView facilityAnimatedImageView;
        public final TextView placeHolderIconTextView;
        public final TextView placeHolderTextView;

        public b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_image, viewGroup, false));
            this.placeHolderIconTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_image_placeholder_icon);
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_image_placeholder_text);
            this.placeHolderTextView = textView;
            textView.setText(q0.this.glueTextUtil.c(q0.this.context.getString(n2.finder_hang_on_while_we_load)));
            this.facilityAnimatedImageView = ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_image);
            this.detailResortHeaderTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finder_detail_resort_header);
        }
    }

    @Inject
    public q0(Context context, com.disney.wdpro.facilityui.fragments.y0 y0Var, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.facilityConfig = y0Var;
        this.glueTextUtil = lVar;
    }

    private boolean e(Context context) {
        androidx.appcompat.app.d dVarG = com.disney.wdpro.support.util.e0.g(context);
        return (dVarG.isFinishing() || dVarG.isDestroyed()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(b bVar, ro.x xVar) {
        return (xVar instanceof ro.v) && e(bVar.facilityAnimatedImageView.getContext());
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, ImageItem imageItem) {
        ro.x finderItem = imageItem.getFinderItem();
        bVar.placeHolderIconTextView.setText(finderItem.E1(this.context));
        bVar.placeHolderIconTextView.setTextColor(androidx.core.content.a.getColor(this.context, f2.finder_icon_default));
        String strC = this.glueTextUtil.c(this.context.getResources().getString(n2.cb_finder_no_image_available));
        if (com.google.common.base.y.b(finderItem.Y())) {
            bVar.placeHolderTextView.setText(strC);
        } else {
            com.squareup.picasso.v.h().l(finderItem.Y()).k(bVar.facilityAnimatedImageView.getStaticImageView(), new a(bVar, finderItem, imageItem, strC));
        }
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup);
    }
}
