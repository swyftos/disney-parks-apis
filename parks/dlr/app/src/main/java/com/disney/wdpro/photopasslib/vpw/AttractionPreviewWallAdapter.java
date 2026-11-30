package com.disney.wdpro.photopasslib.vpw;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002()B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010#R&\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00160$j\b\u0012\u0004\u0012\u00020\u0016`%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallViewHolder;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallAdapterListener;", "listener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallAdapterListener;)V", "Landroid/view/ViewGroup;", "parent", "", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallViewHolder;", "getItemCount", "()I", "viewHolderAttraction", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallViewHolder;I)V", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "updatedAttraction", "updateSelectedAttraction", "(ILcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;)V", "", "items", "setAttractionPreviewWallItems", "(Ljava/util/List;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallAdapterListener;", "getListener", "()Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallAdapterListener;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "attractionPreviewWallItems", "Ljava/util/ArrayList;", "AttractionPreviewWallAdapterListener", "AttractionPreviewWallViewHolder", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttractionPreviewWallAdapter extends RecyclerView.h<AttractionPreviewWallViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private ArrayList<AttractionPreviewWall> attractionPreviewWallItems;

    @NotNull
    private final Context context;

    @NotNull
    private final AttractionPreviewWallAdapterListener listener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallAdapterListener;", "", "onItemClickListener", "", "position", "", "attractionPreviewWall", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "showEmptyVPWAttractionScreen", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AttractionPreviewWallAdapterListener {
        void onItemClickListener(int position, @NotNull AttractionPreviewWall attractionPreviewWall);

        void showEmptyVPWAttractionScreen();
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\nR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "<init>", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "attractionPreviewWall", "", "playAttractionSelectionAccessibility", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;)V", "revealConformationView", "setAttractionSelectionConformationViewText", "attractionToRemove", "removeAttraction", "", "focusable", "", "mode", "configAccessibilityMetadata", "(ZI)V", "bind", "", "removeAttractionDelayMillis", "J", "showEmptyAttractionListDelayMillis", "Landroid/widget/FrameLayout;", "attractionPreviewWallContent", "Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "textAttraction", "Landroid/widget/TextView;", "textCaptureDate", "textAttractionConfirmation", "Landroid/widget/ImageView;", "stockImage", "Landroid/widget/ImageView;", "checkMarkConfirmationImage", "Landroid/widget/RelativeLayout;", "attractionPreviewWallConfirmationView", "Landroid/widget/RelativeLayout;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAttractionPreviewWallAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttractionPreviewWallAdapter.kt\ncom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,177:1\n1869#2,2:178\n*S KotlinDebug\n*F\n+ 1 AttractionPreviewWallAdapter.kt\ncom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallAdapter$AttractionPreviewWallViewHolder\n*L\n126#1:178,2\n*E\n"})
    public final class AttractionPreviewWallViewHolder extends RecyclerView.g0 {

        @NotNull
        private final RelativeLayout attractionPreviewWallConfirmationView;

        @NotNull
        private final FrameLayout attractionPreviewWallContent;

        @NotNull
        private final ImageView checkMarkConfirmationImage;
        private final long removeAttractionDelayMillis;
        private final long showEmptyAttractionListDelayMillis;

        @NotNull
        private final ImageView stockImage;

        @NotNull
        private final TextView textAttraction;

        @NotNull
        private final TextView textAttractionConfirmation;

        @NotNull
        private final TextView textCaptureDate;
        final /* synthetic */ AttractionPreviewWallAdapter this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AttractionPreviewWallStatus.values().length];
                try {
                    iArr[AttractionPreviewWallStatus.ATTRACTION_PHOTOS_TO_BE_SELECTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AttractionPreviewWallStatus.ATTRACTION_PHOTO_SELECTIONS_SENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttractionPreviewWallViewHolder(@NotNull AttractionPreviewWallAdapter attractionPreviewWallAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = attractionPreviewWallAdapter;
            this.removeAttractionDelayMillis = 2500L;
            this.showEmptyAttractionListDelayMillis = 250L;
            View viewFindViewById = view.findViewById(R.id.attraction_preview_wall_item_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.attractionPreviewWallContent = (FrameLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.text_attraction_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.textAttraction = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.text_capture_date);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.textCaptureDate = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.text_attraction_confirmation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.textAttractionConfirmation = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.attraction_preview_wall_stock_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.stockImage = (ImageView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.attraction_preview_wall_check_mark_confirmation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.checkMarkConfirmationImage = (ImageView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.attraction_preview_wall_confirmation_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.attractionPreviewWallConfirmationView = (RelativeLayout) viewFindViewById7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(AttractionPreviewWallAdapter attractionPreviewWallAdapter, AttractionPreviewWallViewHolder attractionPreviewWallViewHolder, AttractionPreviewWall attractionPreviewWall, View view) {
            attractionPreviewWallAdapter.getListener().onItemClickListener(attractionPreviewWallViewHolder.getBindingAdapterPosition(), attractionPreviewWall);
        }

        private final void configAccessibilityMetadata(boolean focusable, int mode) {
            FrameLayout frameLayout = this.attractionPreviewWallContent;
            frameLayout.setFocusable(focusable);
            frameLayout.setImportantForAccessibility(mode);
        }

        private final void playAttractionSelectionAccessibility(final AttractionPreviewWall attractionPreviewWall) {
            configAccessibilityMetadata(false, 2);
            long jIntResToLong = PhotoPassExtensionsUtils.intResToLong(this.this$0.getContext(), R.integer.vpwAccessibilitySelectionDelay);
            final long jIntResToLong2 = PhotoPassExtensionsUtils.intResToLong(this.this$0.getContext(), R.integer.vpwAccessibilityRemoveAttractionDelay);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.vpw.a
                @Override // java.lang.Runnable
                public final void run() {
                    AttractionPreviewWallAdapter.AttractionPreviewWallViewHolder.playAttractionSelectionAccessibility$lambda$0(this.a, jIntResToLong2, attractionPreviewWall);
                }
            }, jIntResToLong);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void playAttractionSelectionAccessibility$lambda$0(final AttractionPreviewWallViewHolder attractionPreviewWallViewHolder, long j, final AttractionPreviewWall attractionPreviewWall) {
            TextView textView = attractionPreviewWallViewHolder.textAttractionConfirmation;
            textView.setContentDescription(textView.getText());
            attractionPreviewWallViewHolder.textAttractionConfirmation.requestFocus();
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.vpw.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.removeAttraction(attractionPreviewWall);
                }
            }, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void removeAttraction(AttractionPreviewWall attractionToRemove) {
            if (getBindingAdapterPosition() != -1) {
                this.this$0.attractionPreviewWallItems.remove(attractionToRemove);
                this.this$0.notifyItemRemoved(getBindingAdapterPosition());
            }
            if (this.this$0.attractionPreviewWallItems.isEmpty()) {
                Handler handler = new Handler(Looper.getMainLooper());
                final AttractionPreviewWallAdapter attractionPreviewWallAdapter = this.this$0;
                handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.vpw.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        AttractionPreviewWallAdapter.AttractionPreviewWallViewHolder.removeAttraction$lambda$0(attractionPreviewWallAdapter);
                    }
                }, this.showEmptyAttractionListDelayMillis);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void removeAttraction$lambda$0(AttractionPreviewWallAdapter attractionPreviewWallAdapter) {
            attractionPreviewWallAdapter.getListener().showEmptyVPWAttractionScreen();
        }

        private final void revealConformationView(AttractionPreviewWall attractionPreviewWall) {
            this.attractionPreviewWallConfirmationView.setVisibility(0);
            setAttractionSelectionConformationViewText(attractionPreviewWall);
            this.checkMarkConfirmationImage.startAnimation(AnimationUtils.loadAnimation(this.this$0.getContext(), R.anim.scale_up_scale_down_by_20_persent));
        }

        private final void setAttractionSelectionConformationViewText(AttractionPreviewWall attractionPreviewWall) {
            Iterator<T> it = attractionPreviewWall.getAttractionPreviewWallMedia().iterator();
            int i = 0;
            while (it.hasNext()) {
                if (((AttractionPreviewWallMedia) it.next()).isSelected()) {
                    i++;
                }
            }
            if (attractionPreviewWall.getHasVideo()) {
                if (i > 0) {
                    this.textAttractionConfirmation.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(this.this$0.getContext().getResources().getQuantityString(R.plurals.apw_photos_and_videos_confirmation_plurals, i), attractionPreviewWall.getAttraction()));
                    return;
                } else {
                    this.textAttractionConfirmation.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(this.this$0.getContext().getString(R.string.apw_photos_and_videos_confirmation_zero), attractionPreviewWall.getAttraction()));
                    return;
                }
            }
            if (i > 0) {
                this.textAttractionConfirmation.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(this.this$0.getContext().getResources().getQuantityString(R.plurals.apw_photos_only_confirmation_plurals, i), attractionPreviewWall.getAttraction()));
            } else {
                this.textAttractionConfirmation.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(this.this$0.getContext().getString(R.string.apw_photos_only_confirmation_zero), attractionPreviewWall.getAttraction()));
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull final AttractionPreviewWall attractionPreviewWall) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(attractionPreviewWall, "attractionPreviewWall");
            this.textAttraction.setText(attractionPreviewWall.getAttraction());
            ImageView imageView = this.stockImage;
            String stockImageUri = attractionPreviewWall.getStockImageUri();
            int i = R.drawable.mickey_placeholder;
            PhotoPassExtensionsUtils.loadImageMediaExtended(imageView, stockImageUri, i, i);
            this.textCaptureDate.setText(attractionPreviewWall.getAttractionPreviewWallMedia().get(0).getDisplayCaptureDate());
            TextView textView = this.textCaptureDate;
            String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.this$0.getContext().getString(R.string.generic_button_message_for_accessibility)), Arrays.copyOf(new Object[]{this.textCaptureDate.getText()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setContentDescription(str);
            configAccessibilityMetadata(true, 1);
            int i2 = WhenMappings.$EnumSwitchMapping$0[attractionPreviewWall.getStatus().ordinal()];
            if (i2 == 1) {
                FrameLayout frameLayout = this.attractionPreviewWallContent;
                final AttractionPreviewWallAdapter attractionPreviewWallAdapter = this.this$0;
                frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.vpw.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AttractionPreviewWallAdapter.AttractionPreviewWallViewHolder.bind$lambda$0(attractionPreviewWallAdapter, this, attractionPreviewWall, view);
                    }
                });
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                this.attractionPreviewWallContent.setOnClickListener(null);
                revealConformationView(attractionPreviewWall);
                if (com.disney.wdpro.support.util.b.r(this.this$0.getContext()).t()) {
                    playAttractionSelectionAccessibility(attractionPreviewWall);
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.vpw.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.removeAttraction(attractionPreviewWall);
                        }
                    }, this.removeAttractionDelayMillis);
                }
            }
        }
    }

    public AttractionPreviewWallAdapter(@NotNull Context context, @NotNull AttractionPreviewWallAdapterListener attractionPreviewWallAdapterListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attractionPreviewWallAdapterListener, "listener");
        this.context = context;
        this.listener = attractionPreviewWallAdapterListener;
        this.attractionPreviewWallItems = new ArrayList<>();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public int getItemCount() {
        return this.attractionPreviewWallItems.size();
    }

    @NotNull
    public final AttractionPreviewWallAdapterListener getListener() {
        return this.listener;
    }

    public final void setAttractionPreviewWallItems(@NotNull List<AttractionPreviewWall> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.attractionPreviewWallItems = new ArrayList<>(items);
        notifyDataSetChanged();
    }

    public final void updateSelectedAttraction(int position, @NotNull AttractionPreviewWall updatedAttraction) {
        Intrinsics.checkNotNullParameter(updatedAttraction, "updatedAttraction");
        if (position != -1 && position < this.attractionPreviewWallItems.size()) {
            this.attractionPreviewWallItems.set(position, updatedAttraction);
            notifyItemChanged(position, updatedAttraction);
        } else if (position >= this.attractionPreviewWallItems.size()) {
            int i = position - 1;
            this.attractionPreviewWallItems.set(i, updatedAttraction);
            notifyItemChanged(i, updatedAttraction);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull AttractionPreviewWallViewHolder viewHolderAttraction, int position) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(viewHolderAttraction, "viewHolderAttraction");
        AttractionPreviewWall attractionPreviewWall = this.attractionPreviewWallItems.get(position);
        Intrinsics.checkNotNullExpressionValue(attractionPreviewWall, "get(...)");
        viewHolderAttraction.bind(attractionPreviewWall);
    }

    @NotNull
    public AttractionPreviewWallViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int p1) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.attraction_preview_wall_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new AttractionPreviewWallViewHolder(this, viewInflate);
    }
}
