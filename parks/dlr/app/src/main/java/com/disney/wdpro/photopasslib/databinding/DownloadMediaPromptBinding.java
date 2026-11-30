package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class DownloadMediaPromptBinding implements a {
    public final LinearLayout downloadPrompt;
    public final HyperionButton downloadPromptCancelButton;
    public final ConstraintLayout downloadPromptContainer;
    public final View downloadPromptDivider;
    public final GlueTextView downloadPromptHeader;
    public final HyperionButton downloadPromptHighButton;
    public final HyperionButton downloadPromptMediumButton;
    private final ConstraintLayout rootView;

    private DownloadMediaPromptBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, HyperionButton hyperionButton, ConstraintLayout constraintLayout2, View view, GlueTextView glueTextView, HyperionButton hyperionButton2, HyperionButton hyperionButton3) {
        this.rootView = constraintLayout;
        this.downloadPrompt = linearLayout;
        this.downloadPromptCancelButton = hyperionButton;
        this.downloadPromptContainer = constraintLayout2;
        this.downloadPromptDivider = view;
        this.downloadPromptHeader = glueTextView;
        this.downloadPromptHighButton = hyperionButton2;
        this.downloadPromptMediumButton = hyperionButton3;
    }

    public static DownloadMediaPromptBinding bind(View view) {
        HyperionButton hyperionButtonA;
        GlueTextView glueTextViewA;
        HyperionButton hyperionButtonA2;
        HyperionButton hyperionButtonA3;
        int i = R.id.download_prompt;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null && (hyperionButtonA = b.a(view, (i = R.id.download_prompt_cancel_button))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.download_prompt_divider;
            View viewA = b.a(view, i);
            if (viewA != null && (glueTextViewA = b.a(view, (i = R.id.download_prompt_header))) != null && (hyperionButtonA2 = b.a(view, (i = R.id.download_prompt_high_button))) != null && (hyperionButtonA3 = b.a(view, (i = R.id.download_prompt_medium_button))) != null) {
                return new DownloadMediaPromptBinding(constraintLayout, linearLayout, hyperionButtonA, constraintLayout, viewA, glueTextViewA, hyperionButtonA2, hyperionButtonA3);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DownloadMediaPromptBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DownloadMediaPromptBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.download_media_prompt, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
