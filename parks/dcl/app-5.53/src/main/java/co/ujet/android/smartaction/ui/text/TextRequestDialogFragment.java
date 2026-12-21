package co.ujet.android.smartaction.ui.text;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.a;
import co.ujet.android.api.request.SendTextRequest;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.clean.presentation.psa.PsaPresenter;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Communication;
import co.ujet.android.extensions.BaseDialogeBuilderExtensionsKt;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.helper.SmartActionResultCallback;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.routers.SmartActionRouter;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/smartaction/ui/text/TextRequestDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/smartaction/ui/text/TextRequestContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nTextRequestDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextRequestDialogFragment.kt\nco/ujet/android/smartaction/ui/text/TextRequestDialogFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,162:1\n315#2:163\n329#2,4:164\n316#2:168\n*S KotlinDebug\n*F\n+ 1 TextRequestDialogFragment.kt\nco/ujet/android/smartaction/ui/text/TextRequestDialogFragment\n*L\n85#1:163\n85#1:164,4\n85#1:168\n*E\n"})
public final class TextRequestDialogFragment extends BaseDialogFragment implements TextRequestContract.View {
    public EditText o;
    public TextView p;
    public FancyButton q;
    public TextRequestPresenter r;
    public final TextRequestDialogFragment$onTextChanged$1 s = new TextWatcher() { // from class: co.ujet.android.smartaction.ui.text.TextRequestDialogFragment$onTextChanged$1
        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "editable");
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            String string;
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            TextRequestPresenter textRequestPresenter = this.a.r;
            if (textRequestPresenter != null) {
                String string2 = charSequence.toString();
                if (textRequestPresenter.a.isActive()) {
                    if (string2 != null) {
                        int length = string2.length() - 1;
                        int i4 = 0;
                        boolean z = false;
                        while (i4 <= length) {
                            boolean z2 = Intrinsics.compare(string2.charAt(!z ? i4 : length), 32) <= 0;
                            if (z) {
                                if (!z2) {
                                    break;
                                } else {
                                    length--;
                                }
                            } else if (z2) {
                                i4++;
                            } else {
                                z = true;
                            }
                        }
                        string = string2.subSequence(i4, length + 1).toString();
                    } else {
                        string = null;
                    }
                    textRequestPresenter.c = string;
                    Integer numValueOf = string != null ? Integer.valueOf(string.length()) : null;
                    IntRange intRange = new IntRange(1, 255);
                    if (numValueOf == null || !intRange.contains(numValueOf.intValue())) {
                        textRequestPresenter.a.b(false);
                    } else {
                        textRequestPresenter.a.b(true);
                    }
                    if (numValueOf == null || numValueOf.intValue() <= 223.125f) {
                        textRequestPresenter.a.A();
                        return;
                    }
                    TextRequestContract.View view = textRequestPresenter.a;
                    String str = textRequestPresenter.c;
                    if (str != null) {
                        view.b(str.length());
                    }
                }
            }
        }
    };

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/smartaction/ui/text/TextRequestDialogFragment$Companion;", "", "", "KEY", "Ljava/lang/String;", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [co.ujet.android.smartaction.ui.text.TextRequestDialogFragment$onTextChanged$1] */
    @Keep
    public TextRequestDialogFragment() {
    }

    @Override // co.ujet.android.smartaction.ui.text.TextRequestContract.View
    public final void A() {
        TextView textView = this.p;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // co.ujet.android.smartaction.ui.text.TextRequestContract.View
    public final void E(String str) {
        EditText editText = this.o;
        if (editText != null) {
            editText.setText(str);
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        TextRequestPresenter textRequestPresenter = this.r;
        if (textRequestPresenter != null) {
            SmartActionManager.b(MessagingConstants.ContentCard.UIKeys.TEXT);
            if (textRequestPresenter.a.isActive()) {
                textRequestPresenter.a.a();
            }
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a() {
        dismiss();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SmartActionRouter.a(activity);
    }

    @Override // co.ujet.android.smartaction.ui.text.TextRequestContract.View
    public final void b(boolean z) {
        FancyButton fancyButton = this.q;
        if (fancyButton == null) {
            return;
        }
        fancyButton.setEnabled(z);
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null && arguments.getBoolean("TextRequestDialogFragmentKey", false)) {
            z = true;
        }
        this.r = new TextRequestPresenter(this, z);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        String string;
        String strA;
        FancyButton fancyButton = null;
        if (this.r != null) {
            Lazy lazy = SmartActionManager.a;
            string = SmartActionManager.b(SmartActionType.TEXT);
        } else {
            string = null;
        }
        if (string == null || string.length() == 0) {
            Context context = getContext();
            string = context != null ? context.getString(R.string.ujet_text_title) : null;
        }
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_request_text;
        dialogBuilderImpl.e = string;
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        Dialog dialogA = BaseDialogeBuilderExtensionsKt.a(dialogBuilderImpl.a(false), getContext()).a();
        FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.cancel_button);
        if (fancyButton2 != null) {
            fancyButton2.setCustomTypeFace(O().getTypeFace());
        } else {
            fancyButton2 = null;
        }
        UjetStyle ujetStyleO = O();
        if (fancyButton2 != null) {
            UjetViewStyler.styleInvertedButton(ujetStyleO, fancyButton2);
        }
        if (fancyButton2 != null) {
            fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.text.TextRequestDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TextRequestDialogFragment.a(this.f$0, view);
                }
            });
        }
        TextView textView = (TextView) dialogA.findViewById(R.id.description);
        if (this.r != null) {
            Lazy lazy2 = SmartActionManager.a;
            strA = SmartActionManager.a(SmartActionType.TEXT);
        } else {
            strA = null;
        }
        if (strA == null || strA.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            UjetStyle ujetStyleO2 = O();
            Intrinsics.checkNotNullExpressionValue(textView, "descriptionTextView");
            UjetViewStyler.overrideTypeface(ujetStyleO2, textView);
            UjetViewStyler.styleSecondaryText(O(), textView);
            textView.setText(strA);
        }
        EditText editText = (EditText) dialogA.findViewById(R.id.text_request);
        if (editText != null) {
            UjetViewStyler.styleSecondaryEditText(O(), editText);
            UjetViewStyler.overrideTypeface(O(), editText);
            editText.addTextChangedListener(this.s);
        } else {
            editText = null;
        }
        this.o = editText;
        TextView textView2 = (TextView) dialogA.findViewById(R.id.max_length_warning);
        if (textView2 != null) {
            textView2.setTextColor(O().getColorText());
            UjetViewStyler.overrideTypeface(O(), textView2);
            textView2.setVisibility(8);
        } else {
            textView2 = null;
        }
        this.p = textView2;
        FancyButton fancyButton3 = (FancyButton) dialogA.findViewById(R.id.send);
        if (fancyButton3 != null) {
            UjetViewStyler.stylePrimaryButton(O(), fancyButton3);
            fancyButton3.setEnabled(false);
            fancyButton3.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.text.TextRequestDialogFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TextRequestDialogFragment.b(this.f$0, view);
                }
            });
            fancyButton = fancyButton3;
        }
        this.q = fancyButton;
        if (Degrees.a(Degrees.a(getContext()))) {
            RelativeLayout relativeLayout = (RelativeLayout) dialogA.findViewById(R.id.layout);
            if (relativeLayout != null) {
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = -1;
                relativeLayout.setGravity(16);
                relativeLayout.setLayoutParams(layoutParams);
            }
            EditText editText2 = this.o;
            if (editText2 != null) {
                editText2.setImeOptions(6);
            }
        }
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        TextRequestPresenter textRequestPresenter = this.r;
        if (textRequestPresenter != null) {
            textRequestPresenter.a();
        }
    }

    public static final void a(TextRequestDialogFragment textRequestDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(textRequestDialogFragment, "this$0");
        TextRequestPresenter textRequestPresenter = textRequestDialogFragment.r;
        if (textRequestPresenter != null) {
            SmartActionManager.b(MessagingConstants.ContentCard.UIKeys.TEXT);
            if (textRequestPresenter.a.isActive()) {
                textRequestPresenter.a.a();
            }
        }
    }

    public static final void b(TextRequestDialogFragment textRequestDialogFragment, View view) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(textRequestDialogFragment, "this$0");
        TextRequestPresenter textRequestPresenter = textRequestDialogFragment.r;
        if (textRequestPresenter != null) {
            String str = textRequestPresenter.c;
            if (str != null) {
                Lazy lazy = SmartActionManager.a;
                boolean z = textRequestPresenter.b;
                Intrinsics.checkNotNullParameter(str, "inputText");
                SmartActionResultCallback smartActionResultCallback = SmartActionManager.f;
                Intrinsics.checkNotNullParameter(str, "inputText");
                LocalRepository localRepository = SmartActionResultsDelegate.a;
                ApiManager apiManager = null;
                if (localRepository == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                    localRepository = null;
                }
                Communication ongoingCommunication = localRepository.getOngoingCommunication();
                if (ongoingCommunication == null) {
                    if (str.length() > 0) {
                        if (z) {
                            SmartActionManager.a(str);
                        } else {
                            SmartActionResultsDelegate.a(str);
                        }
                        SmartActionResultsDelegate.a(SmartActionType.TEXT, str, (PsaPresenter) smartActionResultCallback);
                    }
                } else if (!z) {
                    LocalRepository localRepository2 = SmartActionResultsDelegate.a;
                    if (localRepository2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                        localRepository2 = null;
                    }
                    if (localRepository2.getOngoingSmartActionId() > 0) {
                        LocalRepository localRepository3 = SmartActionResultsDelegate.a;
                        if (localRepository3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                            localRepository3 = null;
                        }
                        numValueOf = Integer.valueOf(localRepository3.getOngoingSmartActionId());
                    } else {
                        numValueOf = null;
                    }
                    ApiManager apiManager2 = SmartActionResultsDelegate.b;
                    if (apiManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("apiManager");
                    } else {
                        apiManager = apiManager2;
                    }
                    apiManager.a(ongoingCommunication.getA(), ongoingCommunication.getId(), new SendTextRequest(str, numValueOf), new ApiCallback<Map<?, ?>>() { // from class: co.ujet.android.smartaction.helper.SmartActionResultsDelegate$sendTextActionResults$1
                        @Override // co.ujet.android.api.lib.ApiCallback
                        public final void a(HttpRequest httpRequest, Throwable th) {
                            Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                            Intrinsics.checkNotNullParameter(th, "throwable");
                            Logger.b(th, "Send text failed", new Object[0]);
                            SmartActionResultsDelegate.b(MessagingConstants.ContentCard.UIKeys.TEXT, "failed");
                        }

                        @Override // co.ujet.android.api.lib.ApiCallback
                        public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                            Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                            Intrinsics.checkNotNullParameter(apiResponse, "response");
                            int i = apiResponse.a;
                            if (i == 200) {
                                Logger.d("Send text", new Object[0]);
                            } else {
                                Logger.f("Send text failed with code : %d", Integer.valueOf(i));
                                SmartActionResultsDelegate.b(MessagingConstants.ContentCard.UIKeys.TEXT, "failed");
                            }
                        }
                    });
                }
            }
            if (textRequestPresenter.a.isActive()) {
                textRequestPresenter.a.a();
            }
        }
    }

    @Override // co.ujet.android.smartaction.ui.text.TextRequestContract.View
    public final void b(int i) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(R.string.ujet_text_limit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_text_limit)");
        String strA = a.a(new Object[]{String.valueOf(i), String.valueOf(255)}, 2, string, "format(...)");
        TextView textView = this.p;
        if (textView != null) {
            textView.setText(strA);
        }
        TextView textView2 = this.p;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }
}
