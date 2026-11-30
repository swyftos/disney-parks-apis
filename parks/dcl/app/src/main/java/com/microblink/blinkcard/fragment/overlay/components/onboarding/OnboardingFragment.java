package com.microblink.blinkcard.fragment.overlay.components.onboarding;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.resources.Layouts;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class OnboardingFragment extends Fragment implements TraceFieldInterface {
    public static final String ARG_BACKGROUND_COLOR = "ARG_BACKGROUND_COLOR";
    public static final String ARG_IMAGE = "ARG_IMAGE";
    public static final String ARG_IMAGE_LIST = "ARG_IMAGE_LIST";
    public static final String ARG_MESSAGE = "ARG_MESSAGE";
    public static final String ARG_MESSAGE_TEXT_APPEARANCE = "ARG_MESSAGE_TEXT_APPEARANCE";
    public static final String ARG_TITLE = "ARG_TITLE";
    public static final String ARG_TITLE_TEXT_APPEARANCE = "ARG_TITLE_TEXT_APPEARANCE";
    public Trace _nr_trace;

    public static OnboardingFragment newInstance(int i, String str, int i2, String str2, int i3, int i4) {
        OnboardingFragment onboardingFragment = new OnboardingFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(ARG_IMAGE, i);
        bundle.putString(ARG_TITLE, str);
        bundle.putString(ARG_MESSAGE, str2);
        bundle.putInt(ARG_TITLE_TEXT_APPEARANCE, i2);
        bundle.putInt(ARG_MESSAGE_TEXT_APPEARANCE, i3);
        bundle.putInt(ARG_BACKGROUND_COLOR, i4);
        onboardingFragment.setArguments(bundle);
        return onboardingFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OnboardingFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "OnboardingFragment#onCreateView", null);
        }
        Bundle bundleRequireArguments = requireArguments();
        View viewInflate = layoutInflater.inflate(Layouts.lIIIIIllll, viewGroup, false);
        viewInflate.setBackgroundColor(bundleRequireArguments.getInt(ARG_BACKGROUND_COLOR));
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.instructionsImage);
        int i = bundleRequireArguments.getInt(ARG_IMAGE);
        if (i != 0) {
            imageView.setImageResource(i);
        }
        int[] intArray = bundleRequireArguments.getIntArray(ARG_IMAGE_LIST);
        if (intArray.length > 0) {
            Drawable[] drawableArr = new Drawable[intArray.length];
            for (int i2 = 0; i2 < intArray.length; i2++) {
                drawableArr[i2] = AppCompatResources.getDrawable(layoutInflater.getContext(), intArray[i2]);
            }
            imageView.setImageDrawable(new LayerDrawable(drawableArr));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.instructionsTitle);
        textView.setTextAppearance(viewGroup.getContext(), bundleRequireArguments.getInt(ARG_TITLE_TEXT_APPEARANCE));
        textView.setText(bundleRequireArguments.getString(ARG_TITLE));
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.instructionsMessage);
        textView2.setTextAppearance(viewGroup.getContext(), bundleRequireArguments.getInt(ARG_MESSAGE_TEXT_APPEARANCE));
        textView2.setText(bundleRequireArguments.getString(ARG_MESSAGE));
        TraceMachine.exitMethod();
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public static OnboardingFragment newInstance(int[] iArr, String str, int i, String str2, int i2, int i3) {
        OnboardingFragment onboardingFragment = new OnboardingFragment();
        Bundle bundle = new Bundle();
        bundle.putIntArray(ARG_IMAGE_LIST, iArr);
        bundle.putString(ARG_TITLE, str);
        bundle.putString(ARG_MESSAGE, str2);
        bundle.putInt(ARG_TITLE_TEXT_APPEARANCE, i);
        bundle.putInt(ARG_MESSAGE_TEXT_APPEARANCE, i2);
        bundle.putInt(ARG_BACKGROUND_COLOR, i3);
        onboardingFragment.setArguments(bundle);
        return onboardingFragment;
    }
}
