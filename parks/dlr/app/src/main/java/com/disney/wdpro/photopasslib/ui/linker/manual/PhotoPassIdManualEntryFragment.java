package com.disney.wdpro.photopasslib.ui.linker.manual;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.model.Association;
import com.disney.wdpro.photopasscommons.ext.i;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.databinding.PhotoPassIdManualEntryViewBinding;
import com.disney.wdpro.photopasslib.di.PhotoPassComponent;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.accessibility.AccessibilityDelegateManager;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkingHubActions;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.views.GlueTextView;
import com.google.common.base.y;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 q2\u00020\u0001:\u0001qB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\bJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u001b\u0010&\u001a\u00020\u0004*\u00020#2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J+\u00102\u001a\u00020#2\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020#2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0003J\u0017\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010\fJ\u000f\u0010:\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020I8\u0002X\u0082D¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020I8\u0002X\u0082D¢\u0006\u0006\n\u0004\bL\u0010KR\u0016\u0010M\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010l\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006r"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdManualEntryFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "errorMessage", "", "showErrorView", "(Ljava/lang/String;)V", "", "show", "showLoader", "(Z)V", "Lcom/disney/wdpro/photopass/services/model/Association;", "association", "navigateToGallery", "(Lcom/disney/wdpro/photopass/services/model/Association;)V", "hideKeyboard", "showKeyboard", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "floatLabelTextField", "initializeEditText", "(Landroid/content/Context;Lcom/disney/wdpro/support/input/FloatLabelTextField;)V", "input", "isValidDLRCode", "(Ljava/lang/String;)Z", "postKeyBoard", "setUpAccessibility", "updateSubmitButtonContentDescription", "photoPassId", "makeAssociateIdRequest", "navigateToGalleryWithLoader", "observableAssociationIdLiveData", "Landroid/view/View;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "park", "getCustomParkCopy", "(Landroid/view/View;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;)Ljava/lang/String;", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "isVisibleToUser", "setUserVisibleHint", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/databinding/PhotoPassIdManualEntryViewBinding;", "binding$delegate", "Lcom/disney/wdpro/photopasscommons/ext/i;", "getBinding", "()Lcom/disney/wdpro/photopasslib/databinding/PhotoPassIdManualEntryViewBinding;", "binding", "", "photoPassCodeMaxLength", "I", "photoPassRideMaxLength", "photoPassCode", "Ljava/lang/String;", "viewVisible", "Z", "Lcom/disney/wdpro/photopasslib/di/PhotoPassComponent;", "photoPassComponent", "Lcom/disney/wdpro/photopasslib/di/PhotoPassComponent;", "currentPark", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkViewModel;", "linkViewModel", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkViewModel;", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubActions;", "linkingHubListener", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubActions;", "Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassCodeFormatValidator;", "codeFormatValidator", "Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassCodeFormatValidator;", "Landroid/widget/EditText;", "editText", "Landroid/widget/EditText;", "Lcom/disney/wdpro/photopasslib/ui/accessibility/AccessibilityDelegateManager;", "accessibilityDelegateManager", "Lcom/disney/wdpro/photopasslib/ui/accessibility/AccessibilityDelegateManager;", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "Landroid/widget/TextView$OnEditorActionListener;", "editorActionListener", "Landroid/widget/TextView$OnEditorActionListener;", "Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdInputTextWatcher$PhotoPassIDTextInputListener;", "photoPassIDTextInputListener", "Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdInputTextWatcher$PhotoPassIDTextInputListener;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassIdManualEntryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassIdManualEntryFragment.kt\ncom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdManualEntryFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,395:1\n1#2:396\n*E\n"})
public final class PhotoPassIdManualEntryFragment extends com.disney.wdpro.commons.f {
    private AccessibilityDelegateManager accessibilityDelegateManager;
    private PhotoPassBannerHelper bannerHelper;
    private PhotoPassCodeFormatValidator codeFormatValidator;
    private PhotoPassPark currentPark;
    private EditText editText;
    private PhotoPassLinkViewModel linkViewModel;
    private PhotoPassLinkingHubActions linkingHubListener;
    private PhotoPassComponent photoPassComponent;
    private PhotoPassConfig photoPassConfig;

    @Inject
    public u1.c viewModelFactory;
    private boolean viewVisible;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PhotoPassIdManualEntryFragment.class, "binding", "getBinding()Lcom/disney/wdpro/photopasslib/databinding/PhotoPassIdManualEntryViewBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final i binding = com.disney.wdpro.photopasscommons.ext.g.b(this, PhotoPassIdManualEntryFragment$binding$2.INSTANCE);
    private final int photoPassCodeMaxLength = 19;
    private final int photoPassRideMaxLength = 9;

    @NotNull
    private String photoPassCode = "";

    @NotNull
    private final TextView.OnEditorActionListener editorActionListener = new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.photopasslib.ui.linker.manual.f
        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            return PhotoPassIdManualEntryFragment.editorActionListener$lambda$0(this.a, textView, i, keyEvent);
        }
    };

    @NotNull
    private final PhotoPassIdInputTextWatcher.PhotoPassIDTextInputListener photoPassIDTextInputListener = new PhotoPassIdInputTextWatcher.PhotoPassIDTextInputListener() { // from class: com.disney.wdpro.photopasslib.ui.linker.manual.g
        @Override // com.disney.wdpro.photopasslib.ui.linker.manual.PhotoPassIdInputTextWatcher.PhotoPassIDTextInputListener
        public final void onCodeChange(boolean z, String str) {
            PhotoPassIdManualEntryFragment.photoPassIDTextInputListener$lambda$0(this.a, z, str);
        }
    };

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdManualEntryFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdManualEntryFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhotoPassIdManualEntryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassIdManualEntryFragment.kt\ncom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdManualEntryFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,395:1\n1#2:396\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PhotoPassIdManualEntryFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            PhotoPassIdManualEntryFragment photoPassIdManualEntryFragment = new PhotoPassIdManualEntryFragment();
            photoPassIdManualEntryFragment.setArguments(params);
            return photoPassIdManualEntryFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoPassPark.values().length];
            try {
                iArr[PhotoPassPark.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPassPark.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:26:0x00bb  */
    public static final boolean editorActionListener$lambda$0(PhotoPassIdManualEntryFragment photoPassIdManualEntryFragment, TextView textView, int i, KeyEvent keyEvent) throws NoWhenBranchMatchedException {
        if (keyEvent != null || i != 2) {
            return false;
        }
        photoPassIdManualEntryFragment.hideKeyboard();
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() <= 0) {
            return false;
        }
        PhotoPassCodeFormatValidator photoPassCodeFormatValidator = photoPassIdManualEntryFragment.codeFormatValidator;
        Enum r0 = null;
        if (photoPassCodeFormatValidator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("codeFormatValidator");
            photoPassCodeFormatValidator = null;
        }
        photoPassCodeFormatValidator.userStoppedEditing();
        photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.getEditText().requestFocus();
        Enum r3 = photoPassIdManualEntryFragment.currentPark;
        if (r3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPark");
        } else {
            r0 = r3;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[r0.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.getText().length() < photoPassIdManualEntryFragment.photoPassCodeMaxLength) {
                photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.setErrorMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(photoPassIdManualEntryFragment.getString(R.string.photo_id_invalid)));
                photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.showNotValid(true);
                photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.announceForAccessibility(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(photoPassIdManualEntryFragment.getString(R.string.photo_id_invalid)));
                photoPassIdManualEntryFragment.photoPassCode = "";
            }
        } else if (photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.getText().length() >= photoPassIdManualEntryFragment.photoPassRideMaxLength) {
            String text2 = photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            if (!photoPassIdManualEntryFragment.isValidDLRCode(text2)) {
                photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.setErrorMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(photoPassIdManualEntryFragment.getString(R.string.photo_id_invalid)));
                photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.showNotValid(true);
                photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.announceForAccessibility(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(photoPassIdManualEntryFragment.getString(R.string.photo_id_invalid)));
                photoPassIdManualEntryFragment.photoPassCode = "";
            }
        } else {
            photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.setErrorMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(photoPassIdManualEntryFragment.getString(R.string.photo_id_invalid)));
            photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.showNotValid(true);
            photoPassIdManualEntryFragment.getBinding().ppCodeValidatorFloatingView.announceForAccessibility(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(photoPassIdManualEntryFragment.getString(R.string.photo_id_invalid)));
            photoPassIdManualEntryFragment.photoPassCode = "";
        }
        if (StringsKt.isBlank(photoPassIdManualEntryFragment.photoPassCode)) {
            return false;
        }
        photoPassIdManualEntryFragment.makeAssociateIdRequest(photoPassIdManualEntryFragment.photoPassCode);
        return false;
    }

    private final PhotoPassIdManualEntryViewBinding getBinding() {
        return (PhotoPassIdManualEntryViewBinding) this.binding.c(this, $$delegatedProperties[0]);
    }

    private final String getCustomParkCopy(View view, PhotoPassPark photoPassPark) {
        if (Intrinsics.areEqual(view, getBinding().ppCodeTitleTextView)) {
            int i = WhenMappings.$EnumSwitchMapping$0[photoPassPark.ordinal()];
            if (i != 1) {
                return i != 2 ? "" : PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(view.getContext().getString(R.string.enter_photo_id_wdw));
            }
            return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(view.getContext().getString(R.string.enter_ride_id_dlr));
        }
        if (Intrinsics.areEqual(view, getBinding().codeText)) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[photoPassPark.ordinal()];
            if (i2 != 1) {
                return i2 != 2 ? "" : PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(view.getContext().getString(R.string.mobile_linking_manual_entry_content_wdw));
            }
            return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(view.getContext().getString(R.string.mobile_linking_manual_entry_content_dlr));
        }
        if (!Intrinsics.areEqual(view, getBinding().ppCodeValidatorFloatingView)) {
            return "";
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[photoPassPark.ordinal()];
        if (i3 != 1) {
            return i3 != 2 ? "" : PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(view.getContext().getString(R.string.photo_id_hint_wdw));
        }
        return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(view.getContext().getString(R.string.photo_id_hint_dlr));
    }

    private final void hideKeyboard() {
        r activity = getActivity();
        EditText editText = null;
        InputMethodManager inputMethodManager = (InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
        if (inputMethodManager != null) {
            EditText editText2 = this.editText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
            } else {
                editText = editText2;
            }
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    private final void initializeEditText(Context context, FloatLabelTextField floatLabelTextField) {
        PhotoPassIdFormatter photoPassIdFormatter = new PhotoPassIdFormatter(4, 4);
        floatLabelTextField.setIsNotValidShownOnFocus(true);
        PhotoPassConfig photoPassConfig = this.photoPassConfig;
        com.disney.wdpro.support.input.validation.e eVar = null;
        if (photoPassConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPassConfig");
            photoPassConfig = null;
        }
        this.codeFormatValidator = new PhotoPassCodeFormatValidator(photoPassConfig, floatLabelTextField, 19);
        EditText editText = floatLabelTextField.getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
        this.editText = editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.setImeOptions(2);
        editText.setInputType(528385);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.photoPassCodeMaxLength)});
        editText.setImportantForAccessibility(1);
        editText.setOnEditorActionListener(this.editorActionListener);
        EditText editText2 = this.editText;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText2 = null;
        }
        PhotoPassCodeFormatValidator photoPassCodeFormatValidator = this.codeFormatValidator;
        if (photoPassCodeFormatValidator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("codeFormatValidator");
            photoPassCodeFormatValidator = null;
        }
        editText.addTextChangedListener(new PhotoPassIdInputTextWatcher(editText2, photoPassIdFormatter, photoPassCodeFormatValidator, this.photoPassIDTextInputListener));
        editText.setTextAppearance(R.style.Text_Body_DarkBlue);
        com.disney.wdpro.support.input.validation.e eVar2 = this.codeFormatValidator;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("codeFormatValidator");
        } else {
            eVar = eVar2;
        }
        floatLabelTextField.addValidator(eVar);
    }

    private final boolean isValidDLRCode(String input) {
        PhotoPassPark photoPassPark = this.currentPark;
        if (photoPassPark == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPark");
            photoPassPark = null;
        }
        if (photoPassPark == PhotoPassPark.DLR) {
            PhotoPassCodeFormatValidator.Companion companion = PhotoPassCodeFormatValidator.INSTANCE;
            if (!companion.getRIDE_ID_MATCHER().matcher(input).matches() && !companion.getPHOTOPASS_ID_CODE_MATCHER().matcher(input).matches()) {
                return false;
            }
        }
        return true;
    }

    private final void makeAssociateIdRequest(String photoPassId) {
        showLoader(true);
        PhotoPassLinkViewModel photoPassLinkViewModel = this.linkViewModel;
        if (photoPassLinkViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkViewModel");
            photoPassLinkViewModel = null;
        }
        photoPassLinkViewModel.associateId(photoPassId);
    }

    private final void navigateToGallery(Association association) {
        PhotoPassLinkingHubActions photoPassLinkingHubActions = this.linkingHubListener;
        if (photoPassLinkingHubActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingHubListener");
            photoPassLinkingHubActions = null;
        }
        photoPassLinkingHubActions.navigateToGallery(association);
    }

    private final void navigateToGalleryWithLoader(Association association) {
        showLoader(false);
        navigateToGallery(association);
    }

    @JvmStatic
    @NotNull
    public static final PhotoPassIdManualEntryFragment newInstance(@NotNull Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    private final void observableAssociationIdLiveData() {
        PhotoPassLinkViewModel photoPassLinkViewModel = this.linkViewModel;
        PhotoPassLinkViewModel photoPassLinkViewModel2 = null;
        if (photoPassLinkViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkViewModel");
            photoPassLinkViewModel = null;
        }
        com.disney.wdpro.photopasscommons.ext.d.b(this, photoPassLinkViewModel.getAssociationSuccessLiveData(), new Function1() { // from class: com.disney.wdpro.photopasslib.ui.linker.manual.d
            public final Object invoke(Object obj) {
                return PhotoPassIdManualEntryFragment.observableAssociationIdLiveData$lambda$0(this.a, (Pair) obj);
            }
        });
        PhotoPassLinkViewModel photoPassLinkViewModel3 = this.linkViewModel;
        if (photoPassLinkViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkViewModel");
        } else {
            photoPassLinkViewModel2 = photoPassLinkViewModel3;
        }
        com.disney.wdpro.photopasscommons.ext.d.b(this, photoPassLinkViewModel2.getAssociationErrorLiveData(), new Function1() { // from class: com.disney.wdpro.photopasslib.ui.linker.manual.e
            public final Object invoke(Object obj) {
                return PhotoPassIdManualEntryFragment.observableAssociationIdLiveData$lambda$1(this.a, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableAssociationIdLiveData$lambda$0(final PhotoPassIdManualEntryFragment photoPassIdManualEntryFragment, final Pair pair) {
        photoPassIdManualEntryFragment.getBinding().addingPhotoPassCardManualView.photoCardManualMessageTextView.sendAccessibilityEvent(16384);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.linker.manual.c
            @Override // java.lang.Runnable
            public final void run() {
                PhotoPassIdManualEntryFragment.observableAssociationIdLiveData$lambda$0$0(this.a, pair);
            }
        }, PhotoPassExtensionsUtils.LINKING_DELAY);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observableAssociationIdLiveData$lambda$0$0(PhotoPassIdManualEntryFragment photoPassIdManualEntryFragment, Pair pair) {
        photoPassIdManualEntryFragment.navigateToGalleryWithLoader((Association) pair.getFirst());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableAssociationIdLiveData$lambda$1(PhotoPassIdManualEntryFragment photoPassIdManualEntryFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        photoPassIdManualEntryFragment.showLoader(false);
        photoPassIdManualEntryFragment.showErrorView(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(PhotoPassIdManualEntryFragment photoPassIdManualEntryFragment, View view) {
        if (StringsKt.isBlank(photoPassIdManualEntryFragment.photoPassCode)) {
            return;
        }
        photoPassIdManualEntryFragment.hideKeyboard();
        photoPassIdManualEntryFragment.makeAssociateIdRequest(photoPassIdManualEntryFragment.photoPassCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void photoPassIDTextInputListener$lambda$0(PhotoPassIdManualEntryFragment photoPassIdManualEntryFragment, boolean z, String str) {
        photoPassIdManualEntryFragment.getBinding().ppManualSubmitButton.setEnabled(z);
        if (z && str != null) {
            photoPassIdManualEntryFragment.photoPassCode = str;
        }
        String strSeparateIdByCommasForAccessibility = PhotoPassIdFormatter.INSTANCE.separateIdByCommasForAccessibility(str);
        AccessibilityDelegateManager accessibilityDelegateManager = photoPassIdManualEntryFragment.accessibilityDelegateManager;
        AccessibilityDelegateManager accessibilityDelegateManager2 = null;
        if (accessibilityDelegateManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityDelegateManager");
            accessibilityDelegateManager = null;
        }
        accessibilityDelegateManager.setOnInitializeNodeInfoText(strSeparateIdByCommasForAccessibility);
        EditText editText = photoPassIdManualEntryFragment.editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        AccessibilityDelegateManager accessibilityDelegateManager3 = photoPassIdManualEntryFragment.accessibilityDelegateManager;
        if (accessibilityDelegateManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityDelegateManager");
        } else {
            accessibilityDelegateManager2 = accessibilityDelegateManager3;
        }
        r0.n0(editText, accessibilityDelegateManager2);
        photoPassIdManualEntryFragment.updateSubmitButtonContentDescription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postKeyBoard() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (com.disney.wdpro.photopasscommons.ext.b.b(contextRequireContext)) {
            return;
        }
        EditText editText = this.editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.postDelayed(new Runnable() { // from class: com.disney.wdpro.photopasslib.ui.linker.manual.a
            @Override // java.lang.Runnable
            public final void run() {
                PhotoPassIdManualEntryFragment.postKeyBoard$lambda$0(this.a);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postKeyBoard$lambda$0(PhotoPassIdManualEntryFragment photoPassIdManualEntryFragment) {
        EditText editText = photoPassIdManualEntryFragment.editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            editText = null;
        }
        editText.requestFocus();
        photoPassIdManualEntryFragment.showKeyboard();
    }

    private final void setUpAccessibility() {
        getBinding().ppManualSubmitButton.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_pass_submit_button_enter_id_accessibility)));
        AccessibilityDelegateManager accessibilityDelegateManager = this.accessibilityDelegateManager;
        AccessibilityDelegateManager accessibilityDelegateManager2 = null;
        if (accessibilityDelegateManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityDelegateManager");
            accessibilityDelegateManager = null;
        }
        accessibilityDelegateManager.setIsEnable(true);
        GlueTextView glueTextView = getBinding().ppManualSubmitButton;
        AccessibilityDelegateManager accessibilityDelegateManager3 = this.accessibilityDelegateManager;
        if (accessibilityDelegateManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityDelegateManager");
        } else {
            accessibilityDelegateManager2 = accessibilityDelegateManager3;
        }
        r0.n0(glueTextView, accessibilityDelegateManager2);
        getBinding().ppCodeValidatorFloatingView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.photopasslib.ui.linker.manual.PhotoPassIdManualEntryFragment.setUpAccessibility.1
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                int eventType = event.getEventType();
                if (eventType == 1) {
                    PhotoPassIdManualEntryFragment.this.postKeyBoard();
                } else {
                    if (eventType != 32768) {
                        return;
                    }
                    PhotoPassIdManualEntryFragment.this.updateSubmitButtonContentDescription();
                }
            }
        });
    }

    private final void showErrorView(String errorMessage) {
        String strA = y.a(errorMessage);
        if (strA == null) {
            strA = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_id_link_failed_message));
        }
        String str = strA;
        r activity = getActivity();
        if (activity != null) {
            PhotoPassBannerHelper photoPassBannerHelper = this.bannerHelper;
            if (photoPassBannerHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
                photoPassBannerHelper = null;
            }
            PhotoPassBannerHelper.showErrorBanner$default(photoPassBannerHelper, str, activity, null, 4, null);
        }
    }

    private final void showKeyboard() {
        r activity = getActivity();
        EditText editText = null;
        InputMethodManager inputMethodManager = (InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
        if (inputMethodManager != null) {
            EditText editText2 = this.editText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
            } else {
                editText = editText2;
            }
            inputMethodManager.showSoftInput(editText, 1);
        }
    }

    private final void showLoader(boolean show) {
        if (getView() != null) {
            if (show) {
                getBinding().addingPhotoPassCardManualView.photoCardManualLoader.u();
            } else {
                getBinding().addingPhotoPassCardManualView.photoCardManualLoader.stop();
            }
            getBinding().addingPhotoPassCardManualView.addPhotoCardManualMessageContainer.setVisibility(show ? 0 : 8);
            if (show) {
                getBinding().addingPhotoPassCardManualView.photoCardManualMessageTextView.sendAccessibilityEvent(16384);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSubmitButtonContentDescription() {
        if (getBinding().ppManualSubmitButton.isEnabled()) {
            getBinding().ppManualSubmitButton.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_pass_code_submit_accessibility)));
            return;
        }
        String label = getBinding().ppCodeValidatorFloatingView.isValid() ? getBinding().ppCodeValidatorFloatingView.getLabel() : getBinding().ppCodeValidatorFloatingView.getErrorMessage();
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_pass_submit_button_invalid_sid_accessibility));
        getBinding().ppManualSubmitButton.setContentDescription(strAsPhotoPassGlueText + label);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsTrackActions.LINKING;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) application).getPhotoPassComponent().inject(this);
        super.onAttach(context);
        this.linkingHubListener = (PhotoPassLinkingHubActions) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        r activity = getActivity();
        PhotoPassComponent photoPassComponent = null;
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) application).getPhotoPassComponent().inject(this);
        r activity2 = getActivity();
        Object applicationContext = activity2 != null ? activity2.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        PhotoPassComponent photoPassComponent2 = ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent();
        Intrinsics.checkNotNullExpressionValue(photoPassComponent2, "getPhotoPassComponent(...)");
        this.photoPassComponent = photoPassComponent2;
        if (photoPassComponent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPassComponent");
            photoPassComponent2 = null;
        }
        PhotoPassConfig photoPassConfig = photoPassComponent2.getPhotoPassConfig();
        Intrinsics.checkNotNullExpressionValue(photoPassConfig, "getPhotoPassConfig(...)");
        this.photoPassConfig = photoPassConfig;
        if (photoPassConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPassConfig");
            photoPassConfig = null;
        }
        this.currentPark = photoPassConfig.getParkAffiliation();
        PhotoPassComponent photoPassComponent3 = this.photoPassComponent;
        if (photoPassComponent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoPassComponent");
        } else {
            photoPassComponent = photoPassComponent3;
        }
        PhotoPassBannerHelper photoPassBannerHelper = photoPassComponent.getPhotoPassBannerHelper();
        Intrinsics.checkNotNullExpressionValue(photoPassBannerHelper, "getPhotoPassBannerHelper(...)");
        this.bannerHelper = photoPassBannerHelper;
        this.accessibilityDelegateManager = new AccessibilityDelegateManager();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.photo_pass_id_manual_entry_view, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        HashMap map = new HashMap();
        map.put(AnalyticsTrackActions.ENTRY_METHOD, AnalyticsTrackActions.LINKING_ENTRY_METHOD_MANUAL);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(AnalyticsTrackActions.LINKING, PhotoPassIdManualEntryFragment.class.getSimpleName(), map);
        if (this.viewVisible) {
            postKeyBoard();
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        TextView textView = getBinding().ppCodeTitleTextView;
        TextView textView2 = getBinding().ppCodeTitleTextView;
        Intrinsics.checkNotNullExpressionValue(textView2, "ppCodeTitleTextView");
        PhotoPassPark photoPassPark = this.currentPark;
        PhotoPassPark photoPassPark2 = null;
        if (photoPassPark == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPark");
            photoPassPark = null;
        }
        textView.setText(getCustomParkCopy(textView2, photoPassPark));
        TextView textView3 = getBinding().codeText;
        TextView textView4 = getBinding().codeText;
        Intrinsics.checkNotNullExpressionValue(textView4, "codeText");
        PhotoPassPark photoPassPark3 = this.currentPark;
        if (photoPassPark3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPark");
            photoPassPark3 = null;
        }
        textView3.setText(getCustomParkCopy(textView4, photoPassPark3));
        FloatLabelTextField floatLabelTextField = getBinding().ppCodeValidatorFloatingView;
        FloatLabelTextField floatLabelTextField2 = getBinding().ppCodeValidatorFloatingView;
        Intrinsics.checkNotNullExpressionValue(floatLabelTextField2, "ppCodeValidatorFloatingView");
        PhotoPassPark photoPassPark4 = this.currentPark;
        if (photoPassPark4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentPark");
        } else {
            photoPassPark2 = photoPassPark4;
        }
        floatLabelTextField.setLabel(getCustomParkCopy(floatLabelTextField2, photoPassPark2));
        getBinding().ppCodeValidatorFloatingView.setErrorMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_id_invalid)));
        setUpAccessibility();
        getBinding().addingPhotoPassCardManualView.photoCardManualLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, (com.disney.wdpro.support.radial_spinner.i) null, h.MEDIUM, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, ProfilePreference.UPDATE_PROFILE_REQUEST_CODE, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("Loader", PhotoPassIdManualEntryFragment.class.getSimpleName(), t.c.PHOTOPASS, (t.b) null, (Map) null, 24, (DefaultConstructorMarker) null));
        r activity = getActivity();
        if (activity != null) {
            FloatLabelTextField floatLabelTextField3 = getBinding().ppCodeValidatorFloatingView;
            Intrinsics.checkNotNullExpressionValue(floatLabelTextField3, "ppCodeValidatorFloatingView");
            initializeEditText(activity, floatLabelTextField3);
        }
        getBinding().ppManualSubmitButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ui.linker.manual.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PhotoPassIdManualEntryFragment.onViewCreated$lambda$1(this.a, view2);
            }
        });
        if (this.viewVisible) {
            postKeyBoard();
        }
        this.linkViewModel = (PhotoPassLinkViewModel) v1.d(this, getViewModelFactory()).a(PhotoPassLinkViewModel.class);
        observableAssociationIdLiveData();
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(isVisibleToUser);
        this.viewVisible = isVisibleToUser;
        if (getView() != null) {
            if (isVisibleToUser) {
                postKeyBoard();
            } else {
                hideKeyboard();
            }
        }
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
