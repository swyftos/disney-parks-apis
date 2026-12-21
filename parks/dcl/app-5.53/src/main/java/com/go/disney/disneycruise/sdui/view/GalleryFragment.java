package com.go.disney.disneycruise.sdui.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template442;
import com.go.disney.disneycruise.widget.GalleryAdapter;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GalleryFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0006\u0010\u0016\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\rH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/sdui/view/GalleryFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "galleryAdapter", "Lcom/go/disney/disneycruise/widget/GalleryAdapter;", "clickIndicatorStatusVisible", "", "imageSlider", "Landroidx/viewpager2/widget/ViewPager2;", "imageIndicator", "Landroid/widget/TextView;", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "setupGallery", "showIndicator", WebConstants.ALERT_DISPLAY, "getFullContent", "", "onNetworkConnectivityLost", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public class GalleryFragment extends DclFragment {
    private boolean clickIndicatorStatusVisible = true;
    private GalleryAdapter galleryAdapter;
    private final TextView imageIndicator;
    private final ViewPager2 imageSlider;
    public static final int $stable = 8;

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onNetworkConnectivityLost() {
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        setupGallery();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_gallery_template, container, false);
    }

    public final void setupGallery() {
        String fullContent = getFullContent();
        if (fullContent.length() > 0) {
            final Template442 template442 = (Template442) GsonInstrumentation.fromJson(new Gson(), fullContent, Template442.class);
            List<Media> sections = template442.getSections();
            Intrinsics.checkNotNull(sections, "null cannot be cast to non-null type kotlin.collections.List<com.go.disney.disneycruise.common.model.sdui.Media>");
            GalleryAdapter galleryAdapter = new GalleryAdapter(sections, new Function2() { // from class: com.go.disney.disneycruise.sdui.view.GalleryFragment$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return GalleryFragment.setupGallery$lambda$0(this.f$0, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
                }
            });
            this.galleryAdapter = galleryAdapter;
            ViewPager2 viewPager2 = this.imageSlider;
            if (viewPager2 != null) {
                viewPager2.setAdapter(galleryAdapter);
            }
            ViewPager2 viewPager3 = this.imageSlider;
            if (viewPager3 != null) {
                viewPager3.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.go.disney.disneycruise.sdui.view.GalleryFragment.setupGallery.2
                    public void onPageSelected(int position) {
                        super.onPageSelected(position);
                        GalleryFragment.this.clickIndicatorStatusVisible = true;
                        GalleryFragment galleryFragment = GalleryFragment.this;
                        galleryFragment.showIndicator(galleryFragment.clickIndicatorStatusVisible);
                        TextView textView = GalleryFragment.this.imageIndicator;
                        if (textView != null) {
                            Context context = GalleryFragment.this.getContext();
                            textView.setText(context != null ? context.getString(R$string.gallery_image_indicator, Integer.valueOf(position + 1), Integer.valueOf(template442.getSections().size())) : null);
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupGallery$lambda$0(GalleryFragment galleryFragment, boolean z, boolean z2) {
        if (z) {
            boolean z3 = !galleryFragment.clickIndicatorStatusVisible;
            galleryFragment.clickIndicatorStatusVisible = z3;
            galleryFragment.showIndicator(z3);
        }
        if (z2) {
            galleryFragment.showIndicator(false);
        } else {
            galleryFragment.showIndicator(galleryFragment.clickIndicatorStatusVisible);
        }
        ViewPager2 viewPager2 = galleryFragment.imageSlider;
        if (viewPager2 != null) {
            viewPager2.setUserInputEnabled(!z2);
        }
        return Unit.INSTANCE;
    }

    public final void showIndicator(boolean display) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        float f = display ? 1.0f : 0.0f;
        TextView textView = this.imageIndicator;
        if (textView != null && (viewPropertyAnimatorAnimate = textView.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(f)) != null) {
            viewPropertyAnimatorAlpha.setDuration(0L);
        }
        GalleryAdapter galleryAdapter = this.galleryAdapter;
        if (galleryAdapter != null) {
            galleryAdapter.setDisplayIndicator(display);
        }
    }

    public final String getFullContent() {
        return SharedPreferenceUtility.getString(requireContext(), "GALLERY_CONTENT", new String());
    }
}
