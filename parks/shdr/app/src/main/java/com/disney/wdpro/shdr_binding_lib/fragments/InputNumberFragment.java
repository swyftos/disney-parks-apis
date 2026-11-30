package com.disney.wdpro.shdr_binding_lib.fragments;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.shdr_binding_lib.R;
import com.disney.wdpro.shdr_binding_lib.activities.InputNumberActivity;
import com.disney.wdpro.shdr_binding_lib.di.BindingUIComponentProvider;
import com.disney.wdpro.shdr_binding_lib.util.EditTextUtils;
import com.disney.wdpro.shdr_binding_lib.util.ScanUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FeatureValue;
import com.disney.wdpro.support.acp.model.FormattingPattern;
import com.disney.wdpro.support.acp.model.PatternValue;
import com.disney.wdpro.support.acp.model.ScanHintVideo;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Timer;
import java.util.TimerTask;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J&\u0010+\u001a\u0004\u0018\u00010\u00052\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u00100\u001a\u00020(H\u0016J\b\u00101\u001a\u00020\u001eH\u0016J\b\u00102\u001a\u00020(H\u0016J\b\u00103\u001a\u00020(H\u0002J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u001eJ\b\u00107\u001a\u00020(H\u0002J\b\u00108\u001a\u00020(H\u0002J\b\u00109\u001a\u00020(H\u0002J\b\u0010:\u001a\u00020(H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006<"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/fragments/InputNumberFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "rootView", "Landroid/view/View;", "closeImageView", "Landroid/widget/ImageView;", "titleTextView", "Landroid/widget/TextView;", "surfaceView", "Landroid/view/SurfaceView;", "mediaPlayer", "Landroid/media/MediaPlayer;", "surfaceHolder", "Landroid/view/SurfaceHolder;", "inputLinerLayout", "Landroid/widget/LinearLayout;", "inputTipTextView", "inputNumberEditText", "Landroid/widget/EditText;", "clearImageView", "submitTextView", "inputErrorTipTextView", "timer", "Ljava/util/Timer;", "videoPlayCount", "", "formattingValue", "", "", "matchPattern", "textMaxLength", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "getAnalyticsPageName", "onDestroy", "setListeners", "isLengthMatchPattern", "", "input", "doSubmitAction", "initSurfaceViewStateListener", "playVideo", "closeSoftInputKeyboard", "Companion", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputNumberFragment extends BaseFragment {
    public static final long SOFT_INPUT_DELAY_TIME = 300;
    public static final int VIDEO_PLAY_COUNT = 2;

    @Inject
    public ACPUtils acpUtils;
    private ImageView clearImageView;
    private ImageView closeImageView;
    private TextView inputErrorTipTextView;
    private LinearLayout inputLinerLayout;
    private EditText inputNumberEditText;
    private TextView inputTipTextView;
    private MediaPlayer mediaPlayer;
    private View rootView;
    private TextView submitTextView;
    private SurfaceHolder surfaceHolder;
    private SurfaceView surfaceView;
    private TextView titleTextView;
    private int videoPlayCount;
    private final Timer timer = new Timer();
    private List<String> formattingValue = CollectionsKt.emptyList();
    private String matchPattern = "";
    private int textMaxLength = 22;

    private final void closeSoftInputKeyboard() {
        EditText editText = this.inputNumberEditText;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
            editText = null;
        }
        Object systemService = editText.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        EditText editText3 = this.inputNumberEditText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
        } else {
            editText2 = editText3;
        }
        inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    private final void doSubmitAction() {
        String string;
        EditText editText = this.inputNumberEditText;
        View view = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
            editText = null;
        }
        String strReplace$default = StringsKt.replace$default(editText.getText().toString(), " ", "", false, 4, (Object) null);
        if (isLengthMatchPattern(strReplace$default)) {
            TextView textView = this.inputErrorTipTextView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputErrorTipTextView");
                textView = null;
            }
            textView.setVisibility(8);
            LinearLayout linearLayout = this.inputLinerLayout;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputLinerLayout");
            } else {
                view = linearLayout;
            }
            view.setBackgroundResource(R.drawable.round_corner_edittext_background);
            Intent intent = new Intent();
            intent.putExtra(ScanFragment.KEY_INPUT_NUMBER, strReplace$default);
            ComponentActivity componentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.shdr_binding_lib.activities.InputNumberActivity");
            ((InputNumberActivity) componentActivityRequireActivity).setResult(-1, intent);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.shdr_binding_lib.activities.InputNumberActivity");
            ((InputNumberActivity) fragmentActivityRequireActivity).finish();
            return;
        }
        LinearLayout linearLayout2 = this.inputLinerLayout;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputLinerLayout");
            linearLayout2 = null;
        }
        linearLayout2.setBackgroundResource(R.drawable.round_corner_edittext_error_background);
        TextView textView2 = this.inputErrorTipTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputErrorTipTextView");
            textView2 = null;
        }
        FeatureValue shareFeatureValue = ScanUtil.INSTANCE.getShareFeatureValue();
        if (shareFeatureValue == null || (string = shareFeatureValue.getManualInputErrorHint()) == null) {
            string = requireContext().getString(R.string.input_number_error_hint);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string == null) {
                string = requireContext().getString(R.string.input_number_error_hint);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        textView2.setText(string);
        TextView textView3 = this.inputErrorTipTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputErrorTipTextView");
        } else {
            view = textView3;
        }
        view.setVisibility(0);
    }

    private final void initSurfaceViewStateListener() {
        SurfaceView surfaceView = this.surfaceView;
        SurfaceHolder surfaceHolder = null;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        this.surfaceHolder = surfaceView.getHolder();
        try {
            if (getAcpUtils().getHintAnimateVideo().getVideoUrl() != null) {
                MediaPlayer mediaPlayer = this.mediaPlayer;
                if (mediaPlayer == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
                    mediaPlayer = null;
                }
                mediaPlayer.setDataSource(getAcpUtils().getHintAnimateVideo().getVideoUrl());
            }
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
        SurfaceHolder surfaceHolder2 = this.surfaceHolder;
        if (surfaceHolder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceHolder");
        } else {
            surfaceHolder = surfaceHolder2;
        }
        surfaceHolder.addCallback(new SurfaceHolder.Callback() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment.initSurfaceViewStateListener.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                InputNumberFragment.this.playVideo();
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                MediaPlayer mediaPlayer2 = InputNumberFragment.this.mediaPlayer;
                MediaPlayer mediaPlayer3 = null;
                if (mediaPlayer2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
                    mediaPlayer2 = null;
                }
                if (mediaPlayer2.isPlaying()) {
                    MediaPlayer mediaPlayer4 = InputNumberFragment.this.mediaPlayer;
                    if (mediaPlayer4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
                    } else {
                        mediaPlayer3 = mediaPlayer4;
                    }
                    mediaPlayer3.stop();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playVideo() {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            MediaPlayer mediaPlayer2 = null;
            if (mediaPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
                mediaPlayer = null;
            }
            SurfaceHolder surfaceHolder = this.surfaceHolder;
            if (surfaceHolder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surfaceHolder");
                surfaceHolder = null;
            }
            mediaPlayer.setDisplay(surfaceHolder);
            MediaPlayer mediaPlayer3 = this.mediaPlayer;
            if (mediaPlayer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
                mediaPlayer3 = null;
            }
            mediaPlayer3.setLooping(false);
            MediaPlayer mediaPlayer4 = this.mediaPlayer;
            if (mediaPlayer4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
                mediaPlayer4 = null;
            }
            mediaPlayer4.prepareAsync();
            MediaPlayer mediaPlayer5 = this.mediaPlayer;
            if (mediaPlayer5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
                mediaPlayer5 = null;
            }
            mediaPlayer5.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment$$ExternalSyntheticLambda4
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer6) {
                    InputNumberFragment.playVideo$lambda$15(this.f$0, mediaPlayer6);
                }
            });
            MediaPlayer mediaPlayer6 = this.mediaPlayer;
            if (mediaPlayer6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
            } else {
                mediaPlayer2 = mediaPlayer6;
            }
            mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment$$ExternalSyntheticLambda5
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer7) {
                    InputNumberFragment.playVideo$lambda$16(this.f$0, mediaPlayer7);
                }
            });
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playVideo$lambda$15(InputNumberFragment inputNumberFragment, MediaPlayer mediaPlayer) {
        SurfaceView surfaceView = inputNumberFragment.surfaceView;
        MediaPlayer mediaPlayer2 = null;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        surfaceView.setBackground(inputNumberFragment.requireActivity().getDrawable(com.disney.wdpro.support.R.color.transparent));
        MediaPlayer mediaPlayer3 = inputNumberFragment.mediaPlayer;
        if (mediaPlayer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
            mediaPlayer3 = null;
        }
        mediaPlayer3.setVideoScalingMode(2);
        int i = inputNumberFragment.videoPlayCount;
        ScanHintVideo hintAnimateVideo = inputNumberFragment.getAcpUtils().getHintAnimateVideo();
        if (i < (hintAnimateVideo != null ? hintAnimateVideo.getNumberOfCycles() : 2)) {
            MediaPlayer mediaPlayer4 = inputNumberFragment.mediaPlayer;
            if (mediaPlayer4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
            } else {
                mediaPlayer2 = mediaPlayer4;
            }
            mediaPlayer2.start();
            return;
        }
        MediaPlayer mediaPlayer5 = inputNumberFragment.mediaPlayer;
        if (mediaPlayer5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
        } else {
            mediaPlayer2 = mediaPlayer5;
        }
        mediaPlayer2.stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playVideo$lambda$16(InputNumberFragment inputNumberFragment, MediaPlayer mediaPlayer) {
        int i = inputNumberFragment.videoPlayCount + 1;
        inputNumberFragment.videoPlayCount = i;
        ScanHintVideo hintAnimateVideo = inputNumberFragment.getAcpUtils().getHintAnimateVideo();
        MediaPlayer mediaPlayer2 = null;
        if (i == (hintAnimateVideo != null ? hintAnimateVideo.getNumberOfCycles() : 2)) {
            MediaPlayer mediaPlayer3 = inputNumberFragment.mediaPlayer;
            if (mediaPlayer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
            } else {
                mediaPlayer2 = mediaPlayer3;
            }
            mediaPlayer2.stop();
            return;
        }
        MediaPlayer mediaPlayer4 = inputNumberFragment.mediaPlayer;
        if (mediaPlayer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
        } else {
            mediaPlayer2 = mediaPlayer4;
        }
        mediaPlayer2.start();
    }

    private final void setListeners() {
        ImageView imageView = this.closeImageView;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeImageView");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputNumberFragment.setListeners$lambda$8(this.f$0, view);
            }
        });
        EditText editText = this.inputNumberEditText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
            editText = null;
        }
        editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(((String) CollectionsKt.last((List) this.formattingValue)).length())});
        EditText editText2 = this.inputNumberEditText;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
            editText2 = null;
        }
        editText2.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment.setListeners.2
            private String lastString;
            private int selectPosition;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                ImageView imageView2 = InputNumberFragment.this.clearImageView;
                EditText editText3 = null;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clearImageView");
                    imageView2 = null;
                }
                EditText editText4 = InputNumberFragment.this.inputNumberEditText;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
                    editText4 = null;
                }
                Editable text = editText4.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                imageView2.setVisibility(text.length() > 0 ? 0 : 4);
                TextView textView2 = InputNumberFragment.this.inputErrorTipTextView;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputErrorTipTextView");
                    textView2 = null;
                }
                textView2.setVisibility(8);
                LinearLayout linearLayout = InputNumberFragment.this.inputLinerLayout;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputLinerLayout");
                    linearLayout = null;
                }
                linearLayout.setBackgroundResource(R.drawable.round_corner_edittext_background);
                String strValueOf = String.valueOf(s);
                if (TextUtils.isEmpty(strValueOf)) {
                    return;
                }
                if (StringsKt.replace$default(strValueOf, " ", "", false, 4, (Object) null).length() > InputNumberFragment.this.textMaxLength) {
                    EditText editText5 = InputNumberFragment.this.inputNumberEditText;
                    if (editText5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
                        editText5 = null;
                    }
                    editText5.setText(this.lastString);
                    EditText editText6 = InputNumberFragment.this.inputNumberEditText;
                    if (editText6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
                    } else {
                        editText3 = editText6;
                    }
                    editText3.setSelection(this.selectPosition);
                    return;
                }
                InputNumberFragment inputNumberFragment = InputNumberFragment.this;
                EditTextUtils editTextUtils = EditTextUtils.INSTANCE;
                inputNumberFragment.matchPattern = editTextUtils.matchPattern(strValueOf, inputNumberFragment.formattingValue);
                String strAddSpaceByInputNumber = editTextUtils.addSpaceByInputNumber(strValueOf, InputNumberFragment.this.matchPattern);
                this.lastString = strAddSpaceByInputNumber;
                if (Intrinsics.areEqual(strAddSpaceByInputNumber, strValueOf)) {
                    return;
                }
                EditText editText7 = InputNumberFragment.this.inputNumberEditText;
                if (editText7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
                    editText7 = null;
                }
                editText7.setText(strAddSpaceByInputNumber);
                EditText editText8 = InputNumberFragment.this.inputNumberEditText;
                if (editText8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
                } else {
                    editText3 = editText8;
                }
                editText3.setSelection(this.selectPosition > strAddSpaceByInputNumber.length() ? strAddSpaceByInputNumber.length() : this.selectPosition);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                int digitalNumberIndex;
                if (start == 0 && count > 1) {
                    EditText editText3 = InputNumberFragment.this.inputNumberEditText;
                    if (editText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
                        editText3 = null;
                    }
                    if (editText3.getSelectionStart() == 0) {
                        return;
                    }
                }
                String strReplace$default = StringsKt.replace$default(String.valueOf(s), " ", "", false, 4, (Object) null);
                if (TextUtils.isEmpty(strReplace$default) || strReplace$default.length() > InputNumberFragment.this.textMaxLength) {
                    String str = this.lastString;
                    this.selectPosition = Math.min(start, str != null ? str.length() : 0);
                    return;
                }
                EditTextUtils editTextUtils = EditTextUtils.INSTANCE;
                String strMatchPattern = editTextUtils.matchPattern(strReplace$default, InputNumberFragment.this.formattingValue);
                if (strMatchPattern.length() == 0) {
                    return;
                }
                if (before > 0 && count == 0) {
                    if (InputNumberFragment.this.matchPattern.length() <= 0 || Intrinsics.areEqual(strMatchPattern, InputNumberFragment.this.matchPattern)) {
                        this.selectPosition = start;
                        return;
                    }
                    String strSubstring = String.valueOf(s).substring(0, start);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    this.selectPosition = editTextUtils.getDigitalNumberIndex(strMatchPattern, editTextUtils.getDigitalNumberCount(strSubstring)) + 1;
                    return;
                }
                if (count != 1) {
                    String strAddSpaceByInputNumber = editTextUtils.addSpaceByInputNumber(strReplace$default, strMatchPattern);
                    if (strAddSpaceByInputNumber.length() == 0) {
                        return;
                    }
                    if (start == 0 && before == 0) {
                        this.selectPosition = strAddSpaceByInputNumber.length();
                        return;
                    } else {
                        this.selectPosition += editTextUtils.spaceCount(strAddSpaceByInputNumber) + editTextUtils.getDigitalNumberCount(strAddSpaceByInputNumber);
                        return;
                    }
                }
                if (InputNumberFragment.this.matchPattern.length() <= 0 || Intrinsics.areEqual(strMatchPattern, InputNumberFragment.this.matchPattern)) {
                    int i = start + count;
                    digitalNumberIndex = (InputNumberFragment.this.matchPattern.length() < i || InputNumberFragment.this.matchPattern.charAt(i + (-1)) != ' ') ? i : i + 1;
                } else {
                    int i2 = start + 1;
                    if (i2 <= InputNumberFragment.this.matchPattern.length()) {
                        strReplace$default = String.valueOf(s).substring(0, i2);
                        Intrinsics.checkNotNullExpressionValue(strReplace$default, "substring(...)");
                    }
                    digitalNumberIndex = editTextUtils.getDigitalNumberIndex(strMatchPattern, editTextUtils.getDigitalNumberCount(strReplace$default)) + 1;
                }
                this.selectPosition = digitalNumberIndex;
            }
        });
        EditText editText3 = this.inputNumberEditText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
            editText3 = null;
        }
        editText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment$$ExternalSyntheticLambda1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                return InputNumberFragment.setListeners$lambda$9(this.f$0, textView2, i, keyEvent);
            }
        });
        ImageView imageView2 = this.clearImageView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearImageView");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputNumberFragment.setListeners$lambda$10(this.f$0, view);
            }
        });
        TextView textView2 = this.submitTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitTextView");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputNumberFragment.setListeners$lambda$11(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setListeners$lambda$10(InputNumberFragment inputNumberFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        TextView textView = inputNumberFragment.inputErrorTipTextView;
        EditText editText = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputErrorTipTextView");
            textView = null;
        }
        textView.setVisibility(8);
        LinearLayout linearLayout = inputNumberFragment.inputLinerLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputLinerLayout");
            linearLayout = null;
        }
        linearLayout.setBackgroundResource(R.drawable.round_corner_edittext_background);
        EditText editText2 = inputNumberFragment.inputNumberEditText;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
        } else {
            editText = editText2;
        }
        editText.setText("");
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setListeners$lambda$11(InputNumberFragment inputNumberFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        inputNumberFragment.doSubmitAction();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setListeners$lambda$8(InputNumberFragment inputNumberFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        inputNumberFragment.closeSoftInputKeyboard();
        FragmentActivity fragmentActivityRequireActivity = inputNumberFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.shdr_binding_lib.activities.InputNumberActivity");
        ((InputNumberActivity) fragmentActivityRequireActivity).finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setListeners$lambda$9(InputNumberFragment inputNumberFragment, TextView textView, int i, KeyEvent keyEvent) {
        if (4 != i && 6 != i && (keyEvent == null || 66 != keyEvent.getKeyCode() || keyEvent.getAction() != 0)) {
            return true;
        }
        inputNumberFragment.doSubmitAction();
        return true;
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    public final boolean isLengthMatchPattern(String input) {
        String separator;
        FormattingPattern formattingPattern;
        Intrinsics.checkNotNullParameter(input, "input");
        FeatureValue shareFeatureValue = ScanUtil.INSTANCE.getShareFeatureValue();
        if (shareFeatureValue == null || (formattingPattern = shareFeatureValue.getFormattingPattern()) == null || (separator = formattingPattern.getSeparator()) == null) {
            separator = " ";
        } else {
            if (StringsKt.isBlank(separator)) {
                separator = null;
            }
            if (separator == null) {
                separator = " ";
            }
        }
        String str = separator;
        List<String> list = this.formattingValue;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.replace$default((String) it.next(), str, "", false, 4, (Object) null).length() == input.length()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0065  */
    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        List<String> listListOf;
        FormattingPattern formattingPattern;
        List<PatternValue> pattern;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.shdr_binding_lib.di.BindingUIComponentProvider");
        ((BindingUIComponentProvider) application).getBindingUIComponent().inject(this);
        this.mediaPlayer = new MediaPlayer();
        FeatureValue shareFeatureValue = ScanUtil.INSTANCE.getShareFeatureValue();
        if (shareFeatureValue == null || (formattingPattern = shareFeatureValue.getFormattingPattern()) == null || (pattern = formattingPattern.getPattern()) == null) {
            listListOf = CollectionsKt.listOf((Object[]) new String[]{"##### ##### ##### ####", "##### ##### ##### #####", "##### ##### ##### ##### ##"});
        } else {
            List<PatternValue> list = pattern;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PatternValue) it.next()).getValue());
            }
            listListOf = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment$onCreate$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((String) t).length()), Integer.valueOf(((String) t2).length()));
                }
            });
            if (listListOf == null) {
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"##### ##### ##### ####", "##### ##### ##### #####", "##### ##### ##### ##### ##"});
            }
        }
        this.formattingValue = listListOf;
        Iterator<T> it2 = listListOf.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int length = ((String) it2.next()).length();
        while (it2.hasNext()) {
            int length2 = ((String) it2.next()).length();
            if (length < length2) {
                length = length2;
            }
        }
        this.textMaxLength = length;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:87:0x016e  */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        String string2;
        String manualInputPlaceholder;
        String string3;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_input_number, container, false);
        this.rootView = viewInflate;
        View view = null;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewInflate = null;
        }
        this.closeImageView = (ImageView) viewInflate.findViewById(R.id.img_close);
        View view2 = this.rootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        TextView textView = (TextView) view2.findViewById(R.id.title_tv);
        this.titleTextView = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            textView = null;
        }
        ScanUtil scanUtil = ScanUtil.INSTANCE;
        FeatureValue shareFeatureValue = scanUtil.getShareFeatureValue();
        if (shareFeatureValue == null || (string = shareFeatureValue.getManualInputTitle()) == null) {
            string = requireContext().getString(R.string.input_number_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string == null) {
                string = requireContext().getString(R.string.input_number_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        textView.setText(string);
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        this.surfaceView = (SurfaceView) view3.findViewById(R.id.sv_video);
        initSurfaceViewStateListener();
        View view4 = this.rootView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view4 = null;
        }
        this.inputLinerLayout = (LinearLayout) view4.findViewById(R.id.ll_bg);
        View view5 = this.rootView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view5 = null;
        }
        TextView textView2 = (TextView) view5.findViewById(R.id.tv_input_tip);
        this.inputTipTextView = textView2;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputTipTextView");
            textView2 = null;
        }
        FeatureValue shareFeatureValue2 = scanUtil.getShareFeatureValue();
        if (shareFeatureValue2 == null || (string2 = shareFeatureValue2.getManualInputSubtitle()) == null) {
            string2 = requireContext().getString(R.string.input_number_tip);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        } else {
            if (StringsKt.isBlank(string2)) {
                string2 = null;
            }
            if (string2 == null) {
                string2 = requireContext().getString(R.string.input_number_tip);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
        }
        textView2.setText(string2);
        View view6 = this.rootView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view6 = null;
        }
        EditText editText = (EditText) view6.findViewById(R.id.et_input_number);
        this.inputNumberEditText = editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
            editText = null;
        }
        FeatureValue shareFeatureValue3 = scanUtil.getShareFeatureValue();
        if (shareFeatureValue3 == null || (manualInputPlaceholder = shareFeatureValue3.getManualInputPlaceholder()) == null || StringsKt.isBlank(manualInputPlaceholder)) {
            manualInputPlaceholder = null;
        }
        editText.setHint(manualInputPlaceholder);
        EditText editText2 = this.inputNumberEditText;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
            editText2 = null;
        }
        editText2.setFocusable(true);
        EditText editText3 = this.inputNumberEditText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
            editText3 = null;
        }
        editText3.setFocusableInTouchMode(true);
        EditText editText4 = this.inputNumberEditText;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
            editText4 = null;
        }
        editText4.requestFocus();
        View view7 = this.rootView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view7 = null;
        }
        this.clearImageView = (ImageView) view7.findViewById(R.id.iv_clear);
        View view8 = this.rootView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view8 = null;
        }
        TextView textView3 = (TextView) view8.findViewById(R.id.tv_submit);
        this.submitTextView = textView3;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitTextView");
            textView3 = null;
        }
        FeatureValue shareFeatureValue4 = scanUtil.getShareFeatureValue();
        if (shareFeatureValue4 == null || (string3 = shareFeatureValue4.getManualInputSendButtonTitle()) == null) {
            string3 = requireContext().getString(R.string.submit);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        } else {
            if (StringsKt.isBlank(string3)) {
                string3 = null;
            }
            if (string3 == null) {
                string3 = requireContext().getString(R.string.submit);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            }
        }
        textView3.setText(string3);
        View view9 = this.rootView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view9 = null;
        }
        this.inputErrorTipTextView = (TextView) view9.findViewById(R.id.tv_input_error_tip);
        setListeners();
        View view10 = this.rootView;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view10;
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
            mediaPlayer = null;
        }
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
        }
        mediaPlayer.release();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.timer.schedule(new TimerTask() { // from class: com.disney.wdpro.shdr_binding_lib.fragments.InputNumberFragment.onResume.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                EditText editText = InputNumberFragment.this.inputNumberEditText;
                EditText editText2 = null;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
                    editText = null;
                }
                Object systemService = editText.getContext().getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                EditText editText3 = InputNumberFragment.this.inputNumberEditText;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputNumberEditText");
                } else {
                    editText2 = editText3;
                }
                inputMethodManager.showSoftInput(editText2, 0);
            }
        }, 300L);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }
}
