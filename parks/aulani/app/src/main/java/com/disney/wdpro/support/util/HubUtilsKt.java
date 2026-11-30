package com.disney.wdpro.support.util;

import android.view.View;
import android.widget.ImageView;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HubUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b\u001a\u001e\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"loadImage", "", "imageUrl", "", "imgvw", "Landroid/widget/ImageView;", "placeholder", "", "(Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;)V", "setupAction", "vw", "Landroid/view/View;", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "disney-support-lib_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class HubUtilsKt {
    public static final void setupAction(View view, final CTA cta, final ActionHandler actionHandler) {
        Intrinsics.checkNotNullParameter(view, "vw");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        view.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.util.HubUtilsKt.setupAction.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                actionHandler.handleAction(cta.getAction(), cta.getAnalytics());
            }
        });
    }

    public static /* synthetic */ void loadImage$default(String str, ImageView imageView, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        loadImage(str, imageView, num);
    }

    public static final void loadImage(String str, ImageView imageView, Integer num) {
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(imageView, "imgvw");
        if (StringsKt.isBlank(str)) {
            return;
        }
        RequestCreator requestCreatorLoad = Picasso.get().load(str);
        if (num != null) {
            requestCreatorLoad.placeholder(num.intValue());
        }
        requestCreatorLoad.into(imageView);
    }
}
