package at;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.views.AnimatedImageView;
import ft.ImageItem;
import javax.inject.Inject;
import ls.f2;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class o0 implements com.disney.wdpro.commons.adapter.c<b, ImageItem> {
    private final Context context;
    private final com.disney.wdpro.facilityui.fragments.y0 facilityConfig;
    private final bp.l glueTextUtil;

    class a implements com.squareup.picasso.e {
        final /* synthetic */ au.x val$finderItem;
        final /* synthetic */ b val$holder;
        final /* synthetic */ ImageItem val$imageItem;
        final /* synthetic */ String val$noImageAvailable;

        a(b bVar, au.x xVar, ImageItem imageItem, String str) {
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
            if (!o0.this.i(this.val$holder, this.val$finderItem) || (strB = ((au.v) this.val$finderItem).b()) == null) {
                return;
            }
            if (this.val$imageItem.getIsPauseCalled()) {
                this.val$holder.facilityAnimatedImageView.H();
            } else {
                this.val$holder.facilityAnimatedImageView.v(strB, new AnimatedImageView.f());
            }
        }
    }

    public class b extends RecyclerView.f0 {
        public final TextView detailResortHeaderTextView;
        public final AnimatedImageView facilityAnimatedImageView;
        public final TextView placeHolderIconTextView;
        public final TextView placeHolderTextView;

        public b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_image, viewGroup, false));
            this.placeHolderIconTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_image_placeholder_icon);
            TextView textView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_image_placeholder_text);
            this.placeHolderTextView = textView;
            textView.setText(o0.this.glueTextUtil.c(o0.this.context.getString(n2.finder_hang_on_while_we_load)));
            this.facilityAnimatedImageView = ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_image);
            this.detailResortHeaderTextView = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_resort_header);
        }
    }

    @Inject
    public o0(Context context, com.disney.wdpro.facilityui.fragments.y0 y0Var, bp.l lVar) {
        this.context = context;
        this.facilityConfig = y0Var;
        this.glueTextUtil = lVar;
    }

    private boolean f(Context context) {
        androidx.appcompat.app.d dVarG = v80.b0.g(context);
        return (dVarG.isFinishing() || dVarG.isDestroyed()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i(b bVar, au.x xVar) {
        return (xVar instanceof au.v) && f(bVar.facilityAnimatedImageView.getContext());
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, ImageItem imageItem) {
        au.x finderItem = imageItem.getFinderItem();
        bVar.placeHolderIconTextView.setText(finderItem.M1(this.context));
        bVar.placeHolderIconTextView.setTextColor(androidx.core.content.a.getColor(this.context, f2.finder_icon_default));
        String strC = this.glueTextUtil.c(this.context.getResources().getString(n2.cb_finder_no_image_available));
        if (com.google.common.base.v.b(finderItem.w0())) {
            bVar.placeHolderTextView.setText(strC);
        } else {
            com.squareup.picasso.v.h().l(finderItem.w0()).j(bVar.facilityAnimatedImageView.getStaticImageView(), new a(bVar, finderItem, imageItem, strC));
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup);
    }
}
