package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInQuestionnaireStepperViewBinding implements a {
    public final QuestionnaireStepperNumberPicker checkInPartySizeStepper;
    private final QuestionnaireStepperNumberPicker rootView;

    private DineCheckInQuestionnaireStepperViewBinding(QuestionnaireStepperNumberPicker questionnaireStepperNumberPicker, QuestionnaireStepperNumberPicker questionnaireStepperNumberPicker2) {
        this.rootView = questionnaireStepperNumberPicker;
        this.checkInPartySizeStepper = questionnaireStepperNumberPicker2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DineCheckInQuestionnaireStepperViewBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        QuestionnaireStepperNumberPicker questionnaireStepperNumberPicker = (QuestionnaireStepperNumberPicker) view;
        return new DineCheckInQuestionnaireStepperViewBinding(questionnaireStepperNumberPicker, questionnaireStepperNumberPicker);
    }

    public static DineCheckInQuestionnaireStepperViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInQuestionnaireStepperViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_questionnaire_stepper_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public QuestionnaireStepperNumberPicker getRoot() {
        return this.rootView;
    }
}
