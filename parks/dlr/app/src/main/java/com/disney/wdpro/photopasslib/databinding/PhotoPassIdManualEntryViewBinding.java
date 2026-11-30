package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassIdManualEntryViewBinding implements a {
    public final AddingPhotoPassCardManualViewBinding addingPhotoPassCardManualView;
    public final TextView codeText;
    public final TextView ppCodeTitleTextView;
    public final FloatLabelTextField ppCodeValidatorFloatingView;
    public final GlueTextView ppManualSubmitButton;
    private final NestedScrollView rootView;

    private PhotoPassIdManualEntryViewBinding(NestedScrollView nestedScrollView, AddingPhotoPassCardManualViewBinding addingPhotoPassCardManualViewBinding, TextView textView, TextView textView2, FloatLabelTextField floatLabelTextField, GlueTextView glueTextView) {
        this.rootView = nestedScrollView;
        this.addingPhotoPassCardManualView = addingPhotoPassCardManualViewBinding;
        this.codeText = textView;
        this.ppCodeTitleTextView = textView2;
        this.ppCodeValidatorFloatingView = floatLabelTextField;
        this.ppManualSubmitButton = glueTextView;
    }

    public static PhotoPassIdManualEntryViewBinding bind(View view) {
        FloatLabelTextField floatLabelTextFieldA;
        GlueTextView glueTextViewA;
        int i = R.id.adding_photo_pass_card_manual_view;
        View viewA = b.a(view, i);
        if (viewA != null) {
            AddingPhotoPassCardManualViewBinding addingPhotoPassCardManualViewBindingBind = AddingPhotoPassCardManualViewBinding.bind(viewA);
            i = R.id.codeText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.ppCodeTitleTextView;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (floatLabelTextFieldA = b.a(view, (i = R.id.ppCodeValidatorFloatingView))) != null && (glueTextViewA = b.a(view, (i = R.id.ppManualSubmitButton))) != null) {
                    return new PhotoPassIdManualEntryViewBinding((NestedScrollView) view, addingPhotoPassCardManualViewBindingBind, textView, textView2, floatLabelTextFieldA, glueTextViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PhotoPassIdManualEntryViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PhotoPassIdManualEntryViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.photo_pass_id_manual_entry_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
