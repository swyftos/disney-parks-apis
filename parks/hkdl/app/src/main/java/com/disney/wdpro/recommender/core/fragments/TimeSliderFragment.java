package com.disney.wdpro.recommender.core.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import b40.h;
import b50.j0;
import com.disney.wdpro.recommender.ui.common.AdjustableTimeSlider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import s9.C0145e;
import s9.d;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010!\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment;", "Li40/b;", "<init>", "()V", "", "setupUI", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onViewStateRestored", "(Landroid/os/Bundle;)V", "Lb50/j0;", "binding$delegate", "Ly40/d;", "A2", "()Lb50/j0;", "binding", "Lcom/disney/wdpro/recommender/ui/common/AdjustableTimeSlider;", "B2", "()Lcom/disney/wdpro/recommender/ui/common/AdjustableTimeSlider;", "timeSlider", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TimeSliderFragment extends i40.b {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final d binding = C0145e.a(this, b.INSTANCE);
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(TimeSliderFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/TimeSliderFragmentBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, j0> {
        public static final b INSTANCE = new b();

        b() {
            super(1, j0.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/TimeSliderFragmentBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j0 invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return j0.a(view);
        }
    }

    private final j0 A2() {
        return (j0) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    private final void setupUI() {
        TextView textView = A2().timeSliderComponentTitle;
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    public final AdjustableTimeSlider B2() {
        AdjustableTimeSlider adjustableTimeSlider = A2().adjustableTimeSlider;
        Intrinsics.checkNotNullExpressionValue(adjustableTimeSlider, "adjustableTimeSlider");
        return adjustableTimeSlider;
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(h.time_slider_fragment, container, false);
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupUI();
    }

    public void onViewStateRestored(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onViewStateRestored(savedInstanceState);
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
