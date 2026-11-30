package com.disney.wdpro.facilityui.fragments.maplist;

import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import co.FinderMapListItem;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.fragments.maplist.adapters.o;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.dashboard.ActionHandler;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJI\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR#\u0010#\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/c;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/e$a;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/commons/utils/l;Lcom/disney/wdpro/support/dashboard/ActionHandler;)V", "Lco/d;", "item", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "downloadImages", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;", "imageDownloadListener", "", "totalItems", "currentItemIndex", "", "h", "(Lco/d;Ljava/util/HashSet;Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/o$a;II)V", "", "isExpanding", "animate", "t", "(ZZ)V", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "diamond$delegate", "Lkotlin/Lazy;", "s", "()Landroid/widget/ImageView;", "diamond", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a {

    /* JADX INFO: renamed from: diamond$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy diamond;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull final View view, @NotNull final l lVar, @Nullable ActionHandler actionHandler) {
        super(view, lVar, actionHandler, true, null, 16, null);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        this.diamond = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.maplist.b
            public final Object invoke() {
                return c.r(view, lVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView r(View view, l lVar) {
        ImageView imageView = (ImageView) view.findViewById(j2.diamond);
        String string = imageView.getContext().getString(n2.character_list_item_collapsed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        imageView.setContentDescription(lVar.c(string));
        return imageView;
    }

    private final ImageView s() {
        return (ImageView) this.diamond.getValue();
    }

    @Override // com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a
    public void h(@NotNull FinderMapListItem item, @NotNull HashSet<String> downloadImages, @Nullable o.a imageDownloadListener, int totalItems, int currentItemIndex) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(downloadImages, "downloadImages");
        super.h(item, downloadImages, imageDownloadListener, totalItems, currentItemIndex);
        if (!item.getIsInMultipleParks()) {
            s().clearAnimation();
            s().setVisibility(8);
            return;
        }
        s().setVisibility(0);
        FinderMapListItem listItem = getListItem();
        if (listItem != null) {
            listItem.x(null);
        }
    }

    public final void t(boolean isExpanding, boolean animate) {
        RotateAnimation rotateAnimation = isExpanding ? new RotateAnimation(0.0f, 180.0f, 1, 0.5f, 1, 0.5f) : new RotateAnimation(0.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        if (animate) {
            rotateAnimation.setDuration(500L);
        } else {
            rotateAnimation.setDuration(0L);
        }
        rotateAnimation.setFillAfter(true);
        s().startAnimation(rotateAnimation);
    }
}
