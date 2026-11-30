package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CTAVerticalSection.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0003\u0017\u0018\u0019B'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0011\u001a\u00020\u000e2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/views/CTAVerticalSection;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ctaListener", "Lcom/disney/wdpro/support/views/CTAVerticalSection$CTAListener;", "inflater", "Landroid/view/LayoutInflater;", "init", "", "setCtaListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setUpCTAs", "ctaProvider", "Lcom/disney/wdpro/support/views/CTAProvider;", "callToActionList", "", "Lcom/disney/wdpro/support/views/CallToAction;", "CTAListener", "Companion", "DebouncedCTAClickListener", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CTAVerticalSection extends LinearLayout {
    public static final long MINIMUM_INTERVAL_BETWEEN_CLICKS = 1000;
    public Map<Integer, View> _$_findViewCache;
    private CTAListener ctaListener;
    private LayoutInflater inflater;

    /* JADX INFO: compiled from: CTAVerticalSection.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/views/CTAVerticalSection$CTAListener;", "", "onCallToActionClicked", "", "callToAction", "Lcom/disney/wdpro/support/views/CallToAction;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface CTAListener {
        void onCallToActionClicked(CallToAction callToAction);
    }

    public CTAVerticalSection(Context context) {
        this(context, null, 0, 6, null);
    }

    public CTAVerticalSection(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CTAVerticalSection(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this._$_findViewCache = new LinkedHashMap();
        init();
    }

    public /* synthetic */ CTAVerticalSection(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void init() {
        Object systemService = getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.inflater = (LayoutInflater) systemService;
        setOrientation(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setUpCTAs(List<? extends CallToAction> callToActionList) {
        removeAllViews();
        Integer numValueOf = callToActionList != null ? Integer.valueOf(callToActionList.size()) : null;
        if (callToActionList != null) {
            int i = 0;
            for (Object obj : callToActionList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CallToAction callToAction = (CallToAction) obj;
                LayoutInflater layoutInflater = this.inflater;
                if (layoutInflater == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inflater");
                    layoutInflater = null;
                }
                Object objInflate = layoutInflater.inflate(R.layout.cta_section_pill_button_layout, (ViewGroup) this, false);
                Intrinsics.checkNotNull(objInflate, "null cannot be cast to non-null type com.disney.wdpro.support.views.HyperionButton");
                HyperionButton hyperionButton = (HyperionButton) objInflate;
                if (i == 0) {
                    hyperionButton.setButtonType(HyperionButton.ButtonType.PRIMARY);
                } else {
                    hyperionButton.setButtonType(HyperionButton.ButtonType.SECONDARY);
                }
                hyperionButton.setText(callToAction.text(getContext()));
                ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
                ContentDescriptionBuilder contentDescriptionBuilderAppendWithSeparator = contentDescriptionBuilder.appendWithSeparator(callToAction.contentDescription(getContext()));
                Intrinsics.checkNotNull(numValueOf);
                contentDescriptionBuilderAppendWithSeparator.appendPosition(i2, numValueOf.intValue()).appendWithSeparator(R.string.accessibility_button_suffix);
                hyperionButton.setContentDescription(contentDescriptionBuilder.toString());
                hyperionButton.setOnClickListener(new DebouncedCTAClickListener(this, this.ctaListener, callToAction));
                addView((View) hyperionButton);
                i = i2;
            }
        }
    }

    public final void setUpCTAs(CTAProvider ctaProvider) {
        Intrinsics.checkNotNullParameter(ctaProvider, "ctaProvider");
        setUpCTAs(ctaProvider.getCTAs());
    }

    public final void setCtaListener(CTAListener listener) {
        this.ctaListener = listener;
    }

    /* JADX INFO: compiled from: CTAVerticalSection.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/views/CTAVerticalSection$DebouncedCTAClickListener;", "Lcom/disney/wdpro/support/views/DebouncedOnClickListener;", "ctaListener", "Lcom/disney/wdpro/support/views/CTAVerticalSection$CTAListener;", "callToAction", "Lcom/disney/wdpro/support/views/CallToAction;", "(Lcom/disney/wdpro/support/views/CTAVerticalSection;Lcom/disney/wdpro/support/views/CTAVerticalSection$CTAListener;Lcom/disney/wdpro/support/views/CallToAction;)V", "onDebouncedClick", "", "v", "Landroid/view/View;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class DebouncedCTAClickListener extends DebouncedOnClickListener {
        private final CallToAction callToAction;
        private final CTAListener ctaListener;
        final /* synthetic */ CTAVerticalSection this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DebouncedCTAClickListener(CTAVerticalSection cTAVerticalSection, CTAListener cTAListener, CallToAction callToAction) {
            super(1000L);
            Intrinsics.checkNotNullParameter(callToAction, "callToAction");
            this.this$0 = cTAVerticalSection;
            this.ctaListener = cTAListener;
            this.callToAction = callToAction;
        }

        @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
        public void onDebouncedClick(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            CTAListener cTAListener = this.ctaListener;
            if (cTAListener != null) {
                cTAListener.onCallToActionClicked(this.callToAction);
            }
        }
    }
}
