package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common;

import android.view.View;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pager.HawkeyePageTransformerConfiguration;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HawkeyeScaledPageTransformerFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/HawkeyeScaledPageTransformerFactory;", "", "<init>", "()V", "getPageTransformer", "Landroidx/viewpager2/widget/CompositePageTransformer;", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pager/HawkeyePageTransformerConfiguration;", "getScaleTransformer", "Landroidx/viewpager2/widget/ViewPager2$PageTransformer;", "secondaryItemScale", "", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeScaledPageTransformerFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeScaledPageTransformerFactory.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/HawkeyeScaledPageTransformerFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1863#2,2:49\n*S KotlinDebug\n*F\n+ 1 HawkeyeScaledPageTransformerFactory.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/HawkeyeScaledPageTransformerFactory\n*L\n30#1:49,2\n*E\n"})
public final class HawkeyeScaledPageTransformerFactory {
    public final CompositePageTransformer getPageTransformer(HawkeyePageTransformerConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        compositePageTransformer.addTransformer(new MarginPageTransformer(config.getItemMargin()));
        compositePageTransformer.addTransformer(getScaleTransformer(config.getSecondaryItemScale()));
        Iterator<T> it = config.getAdditionalTransformers().iterator();
        while (it.hasNext()) {
            compositePageTransformer.addTransformer((ViewPager2.PageTransformer) it.next());
        }
        return compositePageTransformer;
    }

    private final ViewPager2.PageTransformer getScaleTransformer(final float secondaryItemScale) {
        return new ViewPager2.PageTransformer() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.HawkeyeScaledPageTransformerFactory$$ExternalSyntheticLambda0
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View view, float f) {
                HawkeyeScaledPageTransformerFactory.getScaleTransformer$lambda$0(secondaryItemScale, view, f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getScaleTransformer$lambda$0(float f, View view, float f2) {
        Intrinsics.checkNotNullParameter(view, "view");
        float f3 = 1;
        float fAbs = f + ((f3 - Math.abs(f2)) * (f3 - f));
        view.setScaleX(fAbs);
        view.setScaleY(fAbs);
    }
}
