package co.ujet.android.app.chat;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.R;
import co.ujet.android.app.chat.viewholders.MediaClickedCallback;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.ui.util.DesignUtil;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/app/chat/AttachmentsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lco/ujet/android/app/chat/AttachmentsAdapter$ImageViewHolder;", "ImageViewHolder", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class AttachmentsAdapter extends RecyclerView.Adapter<ImageViewHolder> {
    public final Context a;
    public final ArrayList b;
    public final float c;
    public final TextView d;
    public final MediaClickedCallback e;
    public final boolean f;
    public ArrayList g;
    public final int h;
    public final int i;

    public AttachmentsAdapter(Context context, ArrayList arrayList, float f, TextView textView, MediaClickedCallback mediaClickedCallback, boolean z, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "mediaFiles");
        Intrinsics.checkNotNullParameter(textView, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        this.a = context;
        this.b = arrayList;
        this.c = f;
        this.d = textView;
        this.e = mediaClickedCallback;
        this.f = z;
        this.g = null;
        this.h = i;
        this.i = (int) DesignUtil.dpToPx(context, 10);
    }

    public final int getItemCount() {
        return this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ImageViewHolder imageViewHolder = (ImageViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(imageViewHolder, "holder");
        ArrayList arrayList = this.g;
        if (i >= (arrayList != null ? arrayList.size() : 0) || i >= this.b.size()) {
            return;
        }
        Object obj = this.b.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "mediaFiles[position]");
        imageViewHolder.a((MediaFile) obj, i);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ujet_layout_media_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        return new ImageViewHolder(this, viewInflate);
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/AttachmentsAdapter$ImageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nAttachmentsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttachmentsAdapter.kt\nco/ujet/android/app/chat/AttachmentsAdapter$ImageViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,152:1\n315#2:153\n329#2,4:154\n316#2:158\n329#2,4:159\n*S KotlinDebug\n*F\n+ 1 AttachmentsAdapter.kt\nco/ujet/android/app/chat/AttachmentsAdapter$ImageViewHolder\n*L\n119#1:153\n119#1:154,4\n119#1:158\n141#1:159,4\n*E\n"})
    public final class ImageViewHolder extends RecyclerView.ViewHolder {
        public final ImageView a;
        public final ImageButton b;
        public final RelativeLayout c;
        public final TextView d;
        public final boolean e;
        public final /* synthetic */ AttachmentsAdapter f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageViewHolder(AttachmentsAdapter attachmentsAdapter, View view) {
            ViewTreeObserver viewTreeObserver;
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.f = attachmentsAdapter;
            ImageView imageView = (ImageView) view.findViewById(R.id.media_image_view);
            this.a = imageView;
            this.b = (ImageButton) view.findViewById(R.id.media_play_button);
            this.c = (RelativeLayout) view.findViewById(R.id.media_overlay_view);
            this.d = (TextView) view.findViewById(R.id.media_duration);
            this.e = attachmentsAdapter.b.size() > 1;
            if (!attachmentsAdapter.f || imageView == null || (viewTreeObserver = imageView.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.app.chat.AttachmentsAdapter.ImageViewHolder.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2 = ImageViewHolder.this.a.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        viewTreeObserver2.removeOnGlobalLayoutListener(this);
                    }
                    RelativeLayout relativeLayout = ImageViewHolder.this.c;
                    int width = relativeLayout != null ? relativeLayout.getWidth() : 0;
                    int width2 = ImageViewHolder.this.a.getWidth();
                    RelativeLayout relativeLayout2 = ImageViewHolder.this.c;
                    int i = (width2 - width) / 2;
                    int height = (ImageViewHolder.this.a.getHeight() - (relativeLayout2 != null ? relativeLayout2.getHeight() : 0)) / 2;
                    RelativeLayout relativeLayout3 = ImageViewHolder.this.c;
                    if (relativeLayout3 != null) {
                        ViewGroup.LayoutParams layoutParams = relativeLayout3.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMargins(i, height, i, height);
                        relativeLayout3.setLayoutParams(marginLayoutParams);
                    }
                }
            });
        }

        public static final void b(AttachmentsAdapter attachmentsAdapter, ImageViewHolder imageViewHolder, View view) {
            Intrinsics.checkNotNullParameter(attachmentsAdapter, "this$0");
            Intrinsics.checkNotNullParameter(imageViewHolder, "this$1");
            MediaClickedCallback mediaClickedCallback = attachmentsAdapter.e;
            if (mediaClickedCallback != null) {
                mediaClickedCallback.a(imageViewHolder.getAdapterPosition());
            }
        }

        public final void a(MediaFile mediaFile, int i) {
            ImageView imageView;
            Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
            ImageView imageView2 = this.a;
            if (imageView2 != null) {
                imageView2.setScaleType(this.e ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_START);
            }
            if (this.f.f) {
                RelativeLayout relativeLayout = this.c;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                TextView textView = this.d;
                if (textView != null) {
                    textView.setVisibility(this.f.b.size() == 1 ? 0 : 8);
                    textView.setText(mediaFile.getDuration());
                }
                ImageButton imageButton = this.b;
                if (imageButton != null) {
                    final AttachmentsAdapter attachmentsAdapter = this.f;
                    Pair pair = attachmentsAdapter.b.size() >= 2 ? new Pair(Integer.valueOf((int) DesignUtil.dpToPx(attachmentsAdapter.a, 15)), Integer.valueOf(R.drawable.ujet_chat_multi_media_play_button)) : new Pair(-2, Integer.valueOf(R.drawable.ujet_chat_single_media_play_button));
                    int iIntValue = ((Number) pair.component1()).intValue();
                    int iIntValue2 = ((Number) pair.component2()).intValue();
                    ViewGroup.LayoutParams layoutParams = imageButton.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = iIntValue;
                    layoutParams.width = iIntValue;
                    imageButton.setLayoutParams(layoutParams);
                    imageButton.setImageResource(iIntValue2);
                    imageButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.AttachmentsAdapter$ImageViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AttachmentsAdapter.ImageViewHolder.a(attachmentsAdapter, this, view);
                        }
                    });
                }
            } else {
                RelativeLayout relativeLayout2 = this.c;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                }
            }
            ImageView imageView3 = this.a;
            if (imageView3 != null) {
                final AttachmentsAdapter attachmentsAdapter2 = this.f;
                imageView3.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.AttachmentsAdapter$ImageViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AttachmentsAdapter.ImageViewHolder.b(attachmentsAdapter2, this, view);
                    }
                });
            }
            ArrayList arrayList = this.f.g;
            Bitmap bitmap = arrayList != null ? (Bitmap) arrayList.get(i) : null;
            float f = this.f.c;
            int adapterPosition = getAdapterPosition();
            AttachmentsAdapter attachmentsAdapter3 = this.f;
            ChatMediaUtil.a(this, mediaFile, bitmap, f, adapterPosition, attachmentsAdapter3.d, this.e, attachmentsAdapter3.h, attachmentsAdapter3.f);
            if (i < 3 || (imageView = this.a) == null) {
                return;
            }
            AttachmentsAdapter attachmentsAdapter4 = this.f;
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.topMargin = attachmentsAdapter4.i;
            imageView.setLayoutParams(marginLayoutParams);
        }

        public static final void a(AttachmentsAdapter attachmentsAdapter, ImageViewHolder imageViewHolder, View view) {
            Intrinsics.checkNotNullParameter(attachmentsAdapter, "this$0");
            Intrinsics.checkNotNullParameter(imageViewHolder, "this$1");
            MediaClickedCallback mediaClickedCallback = attachmentsAdapter.e;
            if (mediaClickedCallback != null) {
                mediaClickedCallback.a(imageViewHolder.getAdapterPosition());
            }
        }
    }
}
