package com.disney.wdpro.hawkeye.ui.common;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/common/c;", "", "<init>", "()V", "", "secondaryItemScale", "Landroidx/viewpager2/widget/ViewPager2$k;", "c", "(F)Landroidx/viewpager2/widget/ViewPager2$k;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/a;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Landroidx/viewpager2/widget/c;", "b", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/a;)Landroidx/viewpager2/widget/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeScaledPageTransformerFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeScaledPageTransformerFactory.kt\ncom/disney/wdpro/hawkeye/ui/common/HawkeyeScaledPageTransformerFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1869#2,2:53\n*S KotlinDebug\n*F\n+ 1 HawkeyeScaledPageTransformerFactory.kt\ncom/disney/wdpro/hawkeye/ui/common/HawkeyeScaledPageTransformerFactory\n*L\n34#1:53,2\n*E\n"})
public final class c {
    public static final int $stable = 0;

    private final ViewPager2.k c(final float secondaryItemScale) {
        return new ViewPager2.k() { // from class: com.disney.wdpro.hawkeye.ui.common.b
            public final void transformPage(View view, float f) {
                c.d(secondaryItemScale, view, f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(float f, View view, float f2) {
        Intrinsics.checkNotNullParameter(view, "view");
        float f3 = 1;
        float fAbs = f + ((f3 - Math.abs(f2)) * (f3 - f));
        view.setScaleX(fAbs);
        view.setScaleY(fAbs);
    }

    @NotNull
    public final androidx.viewpager2.widget.c b(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.a config) {
        Intrinsics.checkNotNullParameter(config, EnchantingExtrasConstants.CONFIG_DETAIL_FLOW);
        androidx.viewpager2.widget.c cVar = new androidx.viewpager2.widget.c();
        cVar.a(new androidx.viewpager2.widget.e(config.b()));
        cVar.a(c(config.c()));
        Iterator it = config.a().iterator();
        while (it.hasNext()) {
            cVar.a((ViewPager2.k) it.next());
        }
        return cVar;
    }
}
