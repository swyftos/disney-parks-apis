package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail;

import android.content.Context;
import android.content.DialogInterface;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import com.coroutines.MMEConstants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.databinding.ActivitySelfEncodeBinding;
import com.disney.wdpro.eservices_ui.databinding.ActivitySelfEncodeErrorBinding;
import com.disney.wdpro.eservices_ui.databinding.ActivitySelfEncodeStartBinding;
import com.disney.wdpro.eservices_ui.databinding.ActivitySelfEncodeSuccessBinding;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.Component;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.EncodeModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.InLineModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.NetworkErrorModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.PhoneNumber;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncode;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.ServerErrorModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.State;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base.SelfEncodeBaseActivity;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.receiver.LinkBandReceiver;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.ButtonAction;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.HeaderExtensionKt;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeStates;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ~2\u00020\u00012\u00020\u0002:\u0001~B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010'J-\u0010,\u001a\u00020\u00072\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020)\u0018\u00010(2\u0006\u0010+\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u0010\rJ\u0017\u00101\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u0010/J#\u00104\u001a\u00020\u00072\b\b\u0002\u00102\u001a\u00020\u00142\b\b\u0002\u00103\u001a\u00020\u001aH\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00106\u001a\u00020\u001aH\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\u0004J\u0017\u0010:\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b:\u0010\rJ\u0019\u0010<\u001a\u00020\u00072\b\u0010;\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b<\u0010%J\u000f\u0010=\u001a\u00020\u0007H\u0002¢\u0006\u0004\b=\u0010\u0004J\u0017\u0010>\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b>\u0010\rJ\u0017\u0010?\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b?\u0010\rJ\u0017\u0010A\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u000fH\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010\rJ\u000f\u0010D\u001a\u00020\u0007H\u0002¢\u0006\u0004\bD\u0010\u0004J\u0017\u0010E\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bE\u0010\rJ\u000f\u0010F\u001a\u00020\u001aH\u0002¢\u0006\u0004\bF\u0010'J\u0017\u0010G\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bG\u0010\rJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\bH\u0010\tJ\u0017\u0010I\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\bI\u0010\tJ\u000f\u0010J\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010\u0004J\u0017\u0010M\u001a\u00020\u00072\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020OH\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0007H\u0002¢\u0006\u0004\bR\u0010\u0004J\u000f\u0010S\u001a\u00020\u0007H\u0002¢\u0006\u0004\bS\u0010\u0004J\u0017\u0010U\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u0014H\u0002¢\u0006\u0004\bU\u0010%J\u0017\u0010X\u001a\u00020\u00072\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YJ\u001f\u0010[\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020\u0014H\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0007H\u0002¢\u0006\u0004\b]\u0010\u0004J\u0017\u0010`\u001a\u00020\u00072\u0006\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\b`\u0010aJ\u0019\u0010d\u001a\u00020\u00072\b\u0010c\u001a\u0004\u0018\u00010bH\u0014¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0007H\u0014¢\u0006\u0004\bf\u0010\u0004J\u000f\u0010g\u001a\u00020\u0007H\u0014¢\u0006\u0004\bg\u0010\u0004J\u000f\u0010h\u001a\u00020\u0007H\u0014¢\u0006\u0004\bh\u0010\u0004J\u000f\u0010i\u001a\u00020\u0007H\u0017¢\u0006\u0004\bi\u0010\u0004J\u001d\u0010j\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\bj\u00105J\u0019\u0010m\u001a\u00020\u00072\b\u0010l\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010y\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010{\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010}\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010|¨\u0006\u007f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeActivity;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/base/SelfEncodeBaseActivity;", "Landroid/nfc/NfcAdapter$ReaderCallback;", "<init>", "()V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Unlinked;", "state", "", "showLinkHalfStack", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Unlinked;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", MMEConstants.ML_MODEL, "showLoading", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;)V", "hideLoading", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;", "errorEncode", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Loaded;", "bindErrorEncodeScreenInfo", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Loaded;)V", "", "text", "facilityId", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/PhoneNumber;", "phones", "", "onError", "Landroid/text/SpannableString;", "createSpannableText", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)Landroid/text/SpannableString;", "", "visibility", "setLinearVisibility", "(I)V", "inlineText", "showInline", "(Ljava/lang/String;)V", "hasInternetConnection", "()Z", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/Component;", "tapToScanAnimationUrl", "hasError", "tapToScanAnimation", "(Ljava/util/Map;Z)V", "showErrorState", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Loaded;)V", "bindSuccessEncodeHeader", "loadInitialData", "title", "withButton", "configHeader", "(Ljava/lang/String;Z)V", "eligible", "setInitialButtons", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;Z)V", "showStart", "onOpenScanner", CallDialogFragment.PHONE_NUMBER_ARGS, "callPhoneNumberClicked", "starScanner", "reloadStart", "showScannerReadyDialog", "readyToEncode", "showScannerSuccessDialog", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodeModel;)V", "showSuccessScanning", "removeButtons", "showError", "checkNFC", "onSuccessScanner", "onUnlinkedBand", "showUnlinkedErrorDialog", "loadObservers", "Lcom/disney/wdpro/self_encode_core/encode/f;", "it", "handleEncodeState", "(Lcom/disney/wdpro/self_encode_core/encode/f;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", "handleState", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;)V", "onDismissLinked", "navigateToUri", "uri", "navigateToLinkMagicBand", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Error;", ResortConfigurationModel.ERROR_KEY, "handleError", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Error;)V", "msg", "showNetworkError", "(Ljava/lang/String;Ljava/lang/String;)V", "showErrorDialogForPhoneNumberFeature", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event;", MMEConstants.CUSTOM_INFO_LOG, "handleEvent", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "onBackPressed", "onPhoneNumberClicked", "Landroid/nfc/Tag;", "tag", "onTagDiscovered", "(Landroid/nfc/Tag;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/receiver/LinkBandReceiver;", "receiver", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/receiver/LinkBandReceiver;", "Lcom/disney/wdpro/eservices_ui/databinding/ActivitySelfEncodeBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/databinding/ActivitySelfEncodeBinding;", "Landroid/nfc/NfcAdapter;", "nfcAdapter", "Landroid/nfc/NfcAdapter;", "Landroidx/appcompat/app/c;", "scannerDialog", "Landroidx/appcompat/app/c;", "isBack", "Z", "unlinkedShowed", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelfEncodeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfEncodeActivity.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,784:1\n1#2:785\n295#3,2:786\n*S KotlinDebug\n*F\n+ 1 SelfEncodeActivity.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeActivity\n*L\n188#1:786,2\n*E\n"})
public final class SelfEncodeActivity extends SelfEncodeBaseActivity implements NfcAdapter.ReaderCallback {

    @NotNull
    public static final String ANDROID_MAP_KEY = "android";

    @NotNull
    public static final String COMES_FROM_DEEPLINK = "comes_from_deeplink";
    private static final long DIALOG_DELAY = 1000;

    @NotNull
    public static final String FACILITY_ID = "facility_id";

    @NotNull
    private static final String FILTER_LINK = "com.disney.wdpro.LINK_MB";

    @NotNull
    private static final String LOADER_TITLE = "Let's Unlock Your Resort Hotel Room Door with MagicBand";

    @NotNull
    private static final String PHONE_NUMBER = "{phoneNumber}";

    @NotNull
    public static final String RESERVATION_PARAM = "reservation_id";

    @JvmField
    @NotNull
    public static final String SELF_ENCODE_ACTIVITY;

    @NotNull
    private static final String TITLE = "MagicBand Resort Hotel Room Entry";
    private static final long UNLINKED_DELAY = 1000;
    private ActivitySelfEncodeBinding binding;
    private boolean isBack = true;

    @Nullable
    private NfcAdapter nfcAdapter;
    private LinkBandReceiver receiver;

    @Nullable
    private androidx.appcompat.app.c scannerDialog;
    private boolean unlinkedShowed;

    static {
        String simpleName = SelfEncodeActivity.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        SELF_ENCODE_ACTIVITY = simpleName;
    }

    private final void bindErrorEncodeScreenInfo(EncodeModel errorEncode, SelfEncodeViewModel.State.Loaded state) {
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        ActivitySelfEncodeErrorBinding activitySelfEncodeErrorBinding = activitySelfEncodeBinding.includeSeError;
        activitySelfEncodeErrorBinding.seErrorTitle.setText(errorEncode.getTitle());
        InLineModel nfcPermission = errorEncode.getNfcPermission();
        String inLineMessage = nfcPermission != null ? nfcPermission.getInLineMessage() : null;
        AppCompatTextView appCompatTextView = activitySelfEncodeErrorBinding.seErrorInline;
        appCompatTextView.setText(inLineMessage);
        appCompatTextView.setVisibility((inLineMessage == null || StringsKt.isBlank(inLineMessage)) ? 4 : 0);
        AppCompatTextView appCompatTextView2 = activitySelfEncodeErrorBinding.seErrorAdditionalInfo;
        String helpMessage = errorEncode.getHelpMessage();
        if (helpMessage == null) {
            helpMessage = "";
        }
        appCompatTextView2.setText(createSpannableText(helpMessage, state.getFacilityId(), state.getModel().getPhones(), true));
        appCompatTextView2.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final void bindSuccessEncodeHeader(SelfEncode model) {
        EncodeModel successEncode = model.getSuccessEncode();
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        ActivitySelfEncodeSuccessBinding activitySelfEncodeSuccessBinding = activitySelfEncodeBinding.includeSeOk;
        AppCompatTextView appCompatTextView = activitySelfEncodeSuccessBinding.seOkTitle;
        String title = successEncode.getTitle();
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        AppCompatTextView appCompatTextView2 = activitySelfEncodeSuccessBinding.seOkDescription;
        String description = successEncode.getDescription();
        appCompatTextView2.setText(description != null ? description : "");
    }

    private final void callPhoneNumberClicked(String phoneNumber) {
        ((com.disney.wdpro.commons.d) this).navigator.u(new CallDialogFragment.Builder().withMessage(phoneNumber).withPhoneNumber(phoneNumber).build()).navigate();
    }

    private final boolean checkNFC() {
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter != null) {
            return nfcAdapter.isEnabled();
        }
        return false;
    }

    private final void configHeader(String title, boolean withButton) {
        HeaderExtensionKt.getHeader(this).hide();
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        SnowballHeader snowballHeader = activitySelfEncodeBinding.seToolbar;
        if (withButton) {
            snowballHeader.setNavigationIcon(R.drawable.ic_close);
        }
        Toolbar toolbar = snowballHeader.getToolbar();
        int dimension = (int) toolbar.getContext().getResources().getDimension(R.dimen.margin_5);
        toolbar.setPadding(0, dimension, 0, dimension);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfEncodeActivity.configHeader$lambda$0$0$0(this.a, view);
            }
        });
        snowballHeader.setHeaderTitle(title);
    }

    static /* synthetic */ void configHeader$default(SelfEncodeActivity selfEncodeActivity, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = TITLE;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        selfEncodeActivity.configHeader(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configHeader$lambda$0$0$0(SelfEncodeActivity selfEncodeActivity, View view) {
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).onClose(ButtonAction.CLOSE);
    }

    private final SpannableString createSpannableText(String text, String facilityId, List<? extends PhoneNumber> phones, final boolean onError) {
        Object next;
        Iterator<T> it = phones.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((PhoneNumber) next).getResortId(), facilityId));
        PhoneNumber phoneNumber = (PhoneNumber) next;
        final String phone = phoneNumber != null ? phoneNumber.getPhone() : null;
        String strReplace$default = StringsKt.replace$default(text, PHONE_NUMBER, phone == null ? PHONE_NUMBER : phone, false, 4, (Object) null);
        SpannableString spannableString = new SpannableString(strReplace$default);
        if (!StringsKt.contains$default(strReplace$default, PHONE_NUMBER, false, 2, (Object) null) && phone != null) {
            int iIndexOf$default = StringsKt.indexOf$default(strReplace$default, phone, 0, false, 6, (Object) null);
            int length = phone.length() + iIndexOf$default;
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeActivity$createSpannableText$clickableSpan$1
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    this.this$0.onPhoneNumberClicked(phone, onError);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(androidx.core.content.a.getColor(this.this$0, R.color.snowball_active_blue));
                }
            };
            if (iIndexOf$default != -1) {
                spannableString.setSpan(new StyleSpan(1), iIndexOf$default, length, 33);
                spannableString.setSpan(clickableSpan, iIndexOf$default, length, 33);
            }
        }
        return spannableString;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleEncodeState(com.disney.wdpro.self_encode_core.encode.f it) throws NoWhenBranchMatchedException {
        if (it instanceof com.disney.wdpro.self_encode_core.encode.f.c) {
            ((SelfEncodeViewModel) getViewModel()).onSuccessScanner();
            return;
        }
        if (!(it instanceof com.disney.wdpro.self_encode_core.encode.f.a)) {
            if (!(it instanceof com.disney.wdpro.self_encode_core.encode.f.b)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            com.disney.wdpro.self_encode_core.encode.f.a aVar = (com.disney.wdpro.self_encode_core.encode.f.a) it;
            ((SelfEncodeViewModel) getViewModel()).trackNewRelicError(aVar.a());
            ((SelfEncodeViewModel) getViewModel()).onErrorScanner(aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleError(SelfEncodeViewModel.State.Error error) {
        EncodeModel errorEncode;
        EncodeModel errorEncode2;
        ServerErrorModel serverError;
        SelfEncode model;
        int type = error.getType();
        if (type == 0) {
            SelfEncode model2 = error.getModel();
            NetworkErrorModel networkError = (model2 == null || (errorEncode = model2.getErrorEncode()) == null) ? null : errorEncode.getNetworkError();
            String title = networkError != null ? networkError.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String description = networkError != null ? networkError.getDescription() : null;
            showNetworkError(title, description != null ? description : "");
            ((SelfEncodeViewModel) getViewModel()).onDisabledScanner(this);
            androidx.appcompat.app.c cVar = this.scannerDialog;
            if (cVar != null) {
                cVar.dismiss();
                return;
            }
            return;
        }
        if (type == 2) {
            SelfEncode model3 = error.getModel();
            if (model3 != null) {
                showError(model3);
                return;
            }
            return;
        }
        if (type == 3) {
            SelfEncode model4 = error.getModel();
            if (model4 == null || (errorEncode2 = model4.getErrorEncode()) == null || (serverError = errorEncode2.getServerError()) == null) {
                return;
            }
            ((SelfEncodeViewModel) getViewModel()).trackState(SelfEncodeStates.UNSUCCESSFUL_SCAN);
            showError(error.getModel());
            String title2 = serverError.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String description2 = serverError.getDescription();
            showNetworkError(title2, description2 != null ? description2 : "");
            return;
        }
        if (type == 4 && (model = error.getModel()) != null && ((SelfEncodeViewModel) getViewModel()).maxScanAttempts()) {
            if (hasInternetConnection()) {
                ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
                if (activitySelfEncodeBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySelfEncodeBinding = null;
                }
                AppCompatTextView appCompatTextView = activitySelfEncodeBinding.includeSeError.seErrorInline;
                appCompatTextView.setVisibility(0);
                InLineModel nfcError = model.getErrorEncode().getNfcError();
                appCompatTextView.setText(nfcError != null ? nfcError.getInLineMessage() : null);
            }
            showError(model);
        }
    }

    private final void handleEvent(SelfEncodeViewModel.Event event) {
        this.isBack = true;
        if (event instanceof SelfEncodeViewModel.Event.OnOpenScanner) {
            onOpenScanner(((SelfEncodeViewModel.Event.OnOpenScanner) event).getModel());
            return;
        }
        if (event instanceof SelfEncodeViewModel.Event.OnClose) {
            this.isBack = false;
            onBackPressed();
        } else if (event instanceof SelfEncodeViewModel.Event.OnPhoneNumberClicked) {
            SelfEncodeViewModel.Event.OnPhoneNumberClicked onPhoneNumberClicked = (SelfEncodeViewModel.Event.OnPhoneNumberClicked) event;
            if (onPhoneNumberClicked.getHasTelephony()) {
                callPhoneNumberClicked(onPhoneNumberClicked.getPhoneNumber());
            } else {
                showErrorDialogForPhoneNumberFeature();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleState(SelfEncodeViewModel.State state) throws NoWhenBranchMatchedException {
        if (state instanceof SelfEncodeViewModel.State.NavigateToUri) {
            navigateToUri();
            return;
        }
        if (state instanceof SelfEncodeViewModel.State.Loading) {
            showLoading(((SelfEncodeViewModel.State.Loading) state).getModel());
            return;
        }
        if (state instanceof SelfEncodeViewModel.State.Loaded) {
            loadInitialData((SelfEncodeViewModel.State.Loaded) state);
            return;
        }
        if (state instanceof SelfEncodeViewModel.State.Success) {
            onSuccessScanner(((SelfEncodeViewModel.State.Success) state).getModel());
            return;
        }
        if (state instanceof SelfEncodeViewModel.State.Error) {
            handleError((SelfEncodeViewModel.State.Error) state);
        } else if (state instanceof SelfEncodeViewModel.State.Unlinked) {
            onUnlinkedBand((SelfEncodeViewModel.State.Unlinked) state);
        } else if (state instanceof SelfEncodeViewModel.State.DismissLinked) {
            onDismissLinked();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean hasInternetConnection() {
        Object systemService = getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasCapability(12);
    }

    private final void hideLoading() {
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        activitySelfEncodeBinding.loaderGroup.setVisibility(8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    private final void loadInitialData(SelfEncodeViewModel.State.Loaded state) throws NoWhenBranchMatchedException {
        boolean z;
        Map<String, String> stepTwo;
        String str;
        String helpMessage;
        bindSuccessEncodeHeader(state.getModel());
        if (checkNFC()) {
            EncodeModel readyToEncode = state.getModel().getReadyToEncode();
            ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
            if (activitySelfEncodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activitySelfEncodeBinding = null;
            }
            ActivitySelfEncodeStartBinding activitySelfEncodeStartBinding = activitySelfEncodeBinding.includeSeStart;
            if (state.getEligible()) {
                setLinearVisibility(8);
                if (checkNFC()) {
                    z = false;
                } else {
                    InLineModel nfcPermission = state.getModel().getErrorEncode().getNfcPermission();
                    showInline(nfcPermission != null ? nfcPermission.getInLineMessage() : null);
                }
                tapToScanAnimation(state.getModel().getReadyToEncode().getTapToScanAnimationUrl(), z);
                activitySelfEncodeStartBinding.startTitle.setText(readyToEncode.getTitle());
                activitySelfEncodeStartBinding.startDescription.setText(readyToEncode.getDescription());
                activitySelfEncodeStartBinding.stepOneText.setText(readyToEncode.getStepOne());
                TextView textView = activitySelfEncodeStartBinding.stepTwoText;
                stepTwo = readyToEncode.getStepTwo();
                if (stepTwo != null) {
                    str = stepTwo.get(ANDROID_MAP_KEY);
                } else {
                    str = null;
                }
                textView.setText(str);
                AppCompatTextView appCompatTextView = activitySelfEncodeStartBinding.startAdditionalInfo;
                helpMessage = readyToEncode.getHelpMessage();
                if (helpMessage == null) {
                    helpMessage = "";
                }
                appCompatTextView.setText(createSpannableText(helpMessage, state.getFacilityId(), state.getModel().getPhones(), z));
                appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
                bindErrorEncodeScreenInfo(state.getModel().getErrorEncode(), state);
            } else {
                InLineModel eligibleError = state.getModel().getErrorEncode().getEligibleError();
                showInline(eligibleError != null ? eligibleError.getInLineMessage() : null);
            }
            z = true;
            tapToScanAnimation(state.getModel().getReadyToEncode().getTapToScanAnimationUrl(), z);
            activitySelfEncodeStartBinding.startTitle.setText(readyToEncode.getTitle());
            activitySelfEncodeStartBinding.startDescription.setText(readyToEncode.getDescription());
            activitySelfEncodeStartBinding.stepOneText.setText(readyToEncode.getStepOne());
            TextView textView2 = activitySelfEncodeStartBinding.stepTwoText;
            stepTwo = readyToEncode.getStepTwo();
            if (stepTwo != null) {
                str = stepTwo.get(ANDROID_MAP_KEY);
            } else {
                str = null;
            }
            textView2.setText(str);
            AppCompatTextView appCompatTextView2 = activitySelfEncodeStartBinding.startAdditionalInfo;
            helpMessage = readyToEncode.getHelpMessage();
            if (helpMessage == null) {
                helpMessage = "";
            }
            appCompatTextView2.setText(createSpannableText(helpMessage, state.getFacilityId(), state.getModel().getPhones(), z));
            appCompatTextView2.setMovementMethod(LinkMovementMethod.getInstance());
            bindErrorEncodeScreenInfo(state.getModel().getErrorEncode(), state);
        } else {
            showErrorState(state);
        }
        HeaderExtensionKt.getHeader(this).hide();
        ActivitySelfEncodeBinding activitySelfEncodeBinding2 = this.binding;
        if (activitySelfEncodeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding2 = null;
        }
        SnowballHeader snowballHeader = activitySelfEncodeBinding2.seToolbar;
        snowballHeader.setNavigationIcon(l4.h.f(snowballHeader.getResources(), R.drawable.ic_close, (Resources.Theme) null));
        snowballHeader.setHeaderTitle(state.getModel().getTitle());
        snowballHeader.setTextAlignment(4);
        snowballHeader.getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfEncodeActivity.loadInitialData$lambda$1$0(this.a, view);
            }
        });
        setInitialButtons(state.getModel(), state.getEligible());
        if (!checkNFC()) {
            ActivitySelfEncodeBinding activitySelfEncodeBinding3 = this.binding;
            if (activitySelfEncodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activitySelfEncodeBinding3 = null;
            }
            activitySelfEncodeBinding3.includeSeStart.getRoot().setVisibility(8);
            activitySelfEncodeBinding3.includeSeOk.getRoot().setVisibility(8);
            activitySelfEncodeBinding3.includeSeError.getRoot().setVisibility(0);
        }
        hideLoading();
        this.scannerDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadInitialData$lambda$1$0(SelfEncodeActivity selfEncodeActivity, View view) {
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).onClose(ButtonAction.CLOSE);
    }

    private final void loadObservers() {
        ((SelfEncodeViewModel) getViewModel()).getSelfEncodeStatesLiveData().removeObservers(this);
        ((SelfEncodeViewModel) getViewModel()).getSelfEncodeStatesLiveData().observe(this, new SelfEncodeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.b
            public final Object invoke(Object obj) {
                return SelfEncodeActivity.loadObservers$lambda$0(this.a, (SelfEncodeViewModel.State) obj);
            }
        }));
        ((SelfEncodeViewModel) getViewModel()).getSelfEncodeEventsLiveData().removeObservers(this);
        ((SelfEncodeViewModel) getViewModel()).getSelfEncodeEventsLiveData().observe(this, new SelfEncodeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.c
            public final Object invoke(Object obj) {
                return SelfEncodeActivity.loadObservers$lambda$1(this.a, (SelfEncodeViewModel.Event) obj);
            }
        }));
        ((SelfEncodeViewModel) getViewModel()).getEncodeStateLiveData().removeObservers(this);
        ((SelfEncodeViewModel) getViewModel()).getEncodeStateLiveData().observe(this, new SelfEncodeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.d
            public final Object invoke(Object obj) {
                return SelfEncodeActivity.loadObservers$lambda$2(this.a, (com.disney.wdpro.self_encode_core.encode.f) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$0(SelfEncodeActivity selfEncodeActivity, SelfEncodeViewModel.State state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(state);
        selfEncodeActivity.handleState(state);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$1(SelfEncodeActivity selfEncodeActivity, SelfEncodeViewModel.Event event) {
        Intrinsics.checkNotNull(event);
        selfEncodeActivity.handleEvent(event);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadObservers$lambda$2(SelfEncodeActivity selfEncodeActivity, com.disney.wdpro.self_encode_core.encode.f fVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(fVar);
        selfEncodeActivity.handleEncodeState(fVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToLinkMagicBand(String uri) {
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        q0.e(cVar, applicationContext, uri);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToUri() {
        String string = new Uri.Builder().appendEncodedPath(com.disney.wdpro.commons.deeplink.r.LINK_TO_ACCOUNT.getLink()).appendQueryParameter("tab", "manual_entry").toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        cVar.o(new IntentNavigationEntry.b(q0.c(q0.a(applicationContext, string))).m());
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onDismissLinked() {
        getSupportFragmentManager().i1();
        ((SelfEncodeViewModel) getViewModel()).onDisabledScanner(this);
        androidx.appcompat.app.c cVar = this.scannerDialog;
        if (cVar == null || !cVar.isShowing()) {
            return;
        }
        cVar.dismiss();
    }

    private final void onOpenScanner(SelfEncode model) {
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        activitySelfEncodeBinding.includeSeError.seErrorInline.setVisibility(4);
        showScannerReadyDialog(model);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onSuccessScanner(SelfEncode model) {
        showScannerSuccessDialog(model.getReadyToEncode());
        showSuccessScanning(model);
        ((SelfEncodeViewModel) getViewModel()).onDisabledScanner(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onUnlinkedBand(final SelfEncodeViewModel.State.Unlinked state) {
        ((SelfEncodeViewModel) getViewModel()).onDisabledScanner(this);
        ((SelfEncodeViewModel) getViewModel()).trackState(SelfEncodeStates.UNSUCCESSFUL_SCAN);
        ((SelfEncodeViewModel) getViewModel()).trackState(SelfEncodeStates.MB_UNSUCCESS_UNLINKED);
        showUnlinkedErrorDialog(state);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.x
            @Override // java.lang.Runnable
            public final void run() {
                SelfEncodeActivity.onUnlinkedBand$lambda$0(this.a, state);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onUnlinkedBand$lambda$0(SelfEncodeActivity selfEncodeActivity, SelfEncodeViewModel.State.Unlinked unlinked) {
        if (selfEncodeActivity.unlinkedShowed) {
            return;
        }
        selfEncodeActivity.showLinkHalfStack(unlinked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void reloadStart(SelfEncode model) throws NoWhenBranchMatchedException {
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        activitySelfEncodeBinding.includeSeOk.getRoot().setVisibility(8);
        activitySelfEncodeBinding.seButtonGroup.setVisibility(8);
        removeButtons();
        activitySelfEncodeBinding.seButtonGroup.addView(activitySelfEncodeBinding.sePrimaryBtn);
        activitySelfEncodeBinding.seButtonGroup.addView(activitySelfEncodeBinding.seSecondaryBtn);
        showStart();
        setInitialButtons(model, true);
        if (checkNFC()) {
            return;
        }
        InLineModel nfcPermission = model.getErrorEncode().getNfcPermission();
        showInline(nfcPermission != null ? nfcPermission.getInLineMessage() : null);
    }

    private final void removeButtons() {
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        activitySelfEncodeBinding.seButtonGroup.removeView(activitySelfEncodeBinding.sePrimaryBtn);
        activitySelfEncodeBinding.seButtonGroup.removeView(activitySelfEncodeBinding.seSecondaryBtn);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setInitialButtons(SelfEncode model, boolean eligible) throws NoWhenBranchMatchedException {
        String secondaryButtonTitle;
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        Button button = activitySelfEncodeBinding.sePrimaryBtn;
        button.setText(model.getReadyToEncode().getPrimaryButtonTitle());
        button.setEnabled(eligible && checkNFC());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.starScanner();
            }
        });
        Button button2 = activitySelfEncodeBinding.seSecondaryBtn;
        if (eligible) {
            secondaryButtonTitle = model.getErrorEncode().getSecondaryButtonTitle();
        } else {
            if (eligible) {
                throw new NoWhenBranchMatchedException();
            }
            secondaryButtonTitle = model.getReadyToEncode().getSecondaryButtonTitle();
        }
        button2.setText(secondaryButtonTitle);
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfEncodeActivity.setInitialButtons$lambda$0$1$0(this.a, view);
            }
        });
        activitySelfEncodeBinding.includeSeStart.getRoot().setVisibility(0);
        activitySelfEncodeBinding.seButtonGroup.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setInitialButtons$lambda$0$1$0(SelfEncodeActivity selfEncodeActivity, View view) {
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).onClose(ButtonAction.GO_BACK);
    }

    private final void setLinearVisibility(int visibility) {
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        ActivitySelfEncodeStartBinding activitySelfEncodeStartBinding = activitySelfEncodeBinding.includeSeStart;
        activitySelfEncodeStartBinding.seLinearEligible.setVisibility(visibility);
        activitySelfEncodeStartBinding.errorInline.setVisibility(visibility);
        activitySelfEncodeStartBinding.seAlertImage.setVisibility(visibility);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showError(SelfEncode model) {
        ((SelfEncodeViewModel) getViewModel()).onDisabledScanner(this);
        androidx.appcompat.app.c cVar = this.scannerDialog;
        if (cVar != null && cVar.isShowing()) {
            cVar.dismiss();
        }
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        activitySelfEncodeBinding.includeSeStart.getRoot().setVisibility(8);
        activitySelfEncodeBinding.includeSeOk.getRoot().setVisibility(8);
        removeButtons();
        activitySelfEncodeBinding.seButtonGroup.addView(activitySelfEncodeBinding.sePrimaryBtn);
        activitySelfEncodeBinding.seButtonGroup.addView(activitySelfEncodeBinding.seSecondaryBtn);
        EncodeModel errorEncode = model.getErrorEncode();
        Button button = activitySelfEncodeBinding.sePrimaryBtn;
        button.setText(errorEncode.getPrimaryButtonTitle());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.starScanner();
            }
        });
        Button button2 = activitySelfEncodeBinding.seSecondaryBtn;
        button2.setText(errorEncode.getSecondaryButtonTitle());
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfEncodeActivity.showError$lambda$1$0$1$0(this.a, view);
            }
        });
        activitySelfEncodeBinding.includeSeError.getRoot().setVisibility(0);
        activitySelfEncodeBinding.seButtonGroup.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showError$lambda$1$0$1$0(SelfEncodeActivity selfEncodeActivity, View view) {
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).onClose(ButtonAction.GO_BACK);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showErrorDialogForPhoneNumberFeature() {
        ((com.disney.wdpro.commons.d) this).navigator.u(Banner.from(GlueTextUtilKt.asEServicesGlueText(getString(R.string.common_not_supported)), GlueTextUtilKt.asEServicesGlueText(getString(R.string.no_telephony_message))).g().f()).navigate();
    }

    private final void showErrorState(SelfEncodeViewModel.State.Loaded state) {
        state.getModel().getReadyToEncode();
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        ActivitySelfEncodeBinding activitySelfEncodeBinding2 = null;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        activitySelfEncodeBinding.includeSeStart.stepsGroup.setVisibility(8);
        setLinearVisibility(8);
        bindErrorEncodeScreenInfo(state.getModel().getErrorEncode(), state);
        ActivitySelfEncodeBinding activitySelfEncodeBinding3 = this.binding;
        if (activitySelfEncodeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySelfEncodeBinding2 = activitySelfEncodeBinding3;
        }
        activitySelfEncodeBinding2.includeSeStart.getRoot().setVisibility(8);
        activitySelfEncodeBinding2.includeSeOk.getRoot().setVisibility(8);
        activitySelfEncodeBinding2.includeSeError.getRoot().setVisibility(0);
    }

    private final void showInline(String inlineText) {
        setLinearVisibility(0);
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        activitySelfEncodeBinding.includeSeStart.errorInline.setText(inlineText);
        SelfEncodeViewModel.trackAlertAction$default((SelfEncodeViewModel) getViewModel(), null, inlineText, 1, null);
    }

    private final void showLinkHalfStack(final SelfEncodeViewModel.State.Unlinked state) {
        this.unlinkedShowed = true;
        androidx.appcompat.app.c cVar = this.scannerDialog;
        if (cVar != null && cVar.isShowing()) {
            cVar.dismiss();
        }
        androidx.fragment.app.n0 n0VarR = getSupportFragmentManager().r();
        n0VarR.w(h80.g.container, new SelfEncodeHalfStackFragment(state.getModel().getInterstitial(), state.getMediaImageUrl(), state.getType(), new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.l
            public final Object invoke() {
                return SelfEncodeActivity.showLinkHalfStack$lambda$1$0(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.q
            public final Object invoke() {
                return SelfEncodeActivity.showLinkHalfStack$lambda$1$1(this.a, state);
            }
        }, new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.r
            public final Object invoke() {
                return SelfEncodeActivity.showLinkHalfStack$lambda$1$2(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.s
            public final Object invoke() {
                return SelfEncodeActivity.showLinkHalfStack$lambda$1$3(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.t
            public final Object invoke() {
                return SelfEncodeActivity.showLinkHalfStack$lambda$1$4(this.a);
            }
        }, new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.u
            public final Object invoke() {
                return SelfEncodeActivity.showLinkHalfStack$lambda$1$5(this.a);
            }
        }), Reflection.getOrCreateKotlinClass(SelfEncodeHalfStackFragment.class).getSimpleName());
        n0VarR.i((String) null);
        n0VarR.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLinkHalfStack$lambda$1$0(SelfEncodeActivity selfEncodeActivity) {
        selfEncodeActivity.unlinkedShowed = false;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLinkHalfStack$lambda$1$1(SelfEncodeActivity selfEncodeActivity, SelfEncodeViewModel.State.Unlinked unlinked) {
        selfEncodeActivity.navigateToLinkMagicBand(unlinked.getDeepLinkUri());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showLinkHalfStack$lambda$1$2(SelfEncodeActivity selfEncodeActivity) {
        selfEncodeActivity.unlinkedShowed = false;
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).onOpenScanner();
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).onStarScanner(selfEncodeActivity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showLinkHalfStack$lambda$1$3(SelfEncodeActivity selfEncodeActivity) {
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).onClose(ButtonAction.CLOSE);
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).onDisabledScanner(selfEncodeActivity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLinkHalfStack$lambda$1$4(SelfEncodeActivity selfEncodeActivity) {
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).trackButtonAction(ButtonAction.ASSIGN_MAGIC_BAND_TO_A_GUEST);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLinkHalfStack$lambda$1$5(SelfEncodeActivity selfEncodeActivity) {
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).trackButtonAction(ButtonAction.SCAN_MAGIC_BAND_TO_UNLOCK_DOOR);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showLoading(SelfEncode model) {
        ActivitySelfEncodeBinding activitySelfEncodeBinding = null;
        configHeader$default(this, null, false, 3, null);
        ActivitySelfEncodeBinding activitySelfEncodeBinding2 = this.binding;
        if (activitySelfEncodeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding2 = null;
        }
        AppCompatTextView appCompatTextView = activitySelfEncodeBinding2.loaderTitle;
        String loaderTitle = model != null ? model.getLoaderTitle() : null;
        if (loaderTitle == null) {
            loaderTitle = "";
        }
        appCompatTextView.setText(loaderTitle);
        ActivitySelfEncodeBinding activitySelfEncodeBinding3 = this.binding;
        if (activitySelfEncodeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySelfEncodeBinding = activitySelfEncodeBinding3;
        }
        activitySelfEncodeBinding.loaderGroup.setVisibility(0);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            ((SelfEncodeViewModel) getViewModel()).validateReservationList(extras.getString("reservation_id"), extras.getBoolean(COMES_FROM_DEEPLINK));
        }
    }

    private final void showNetworkError(String title, String msg) {
        Banner.b bVarG = new Banner.b(msg, SelfEncodeActivity.class.getSimpleName(), this).C(title).g();
        bVarG.w(Banner.a.ERROR);
        bVarG.y();
        ((SelfEncodeViewModel) getViewModel()).trackAlertAction(title, msg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showScannerReadyDialog(SelfEncode model) {
        State state;
        ((SelfEncodeViewModel) getViewModel()).trackState(SelfEncodeStates.SCANNER);
        this.unlinkedShowed = false;
        EncodeModel readyToEncode = model.getReadyToEncode();
        androidx.appcompat.app.c.a title = new androidx.appcompat.app.c.a(this).b(false).setTitle(readyToEncode.getBottomSheetTitle());
        Map<String, State> bottomSheetDescriptionStates = readyToEncode.getBottomSheetDescriptionStates();
        final androidx.appcompat.app.c cVarCreate = title.h((bottomSheetDescriptionStates == null || (state = bottomSheetDescriptionStates.get(ANDROID_MAP_KEY)) == null) ? null : state.getInitial()).j(GlueTextUtilKt.asEServicesGlueText(getString(R.string.se_dialog_cancel)), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SelfEncodeActivity.showScannerReadyDialog$lambda$0$0(this.a, dialogInterface, i);
            }
        }).create();
        cVarCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.j
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                SelfEncodeActivity.showScannerReadyDialog$lambda$0$1$0(cVarCreate, dialogInterface);
            }
        });
        cVarCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.k
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SelfEncodeActivity.showScannerReadyDialog$lambda$0$1$1(this.a, dialogInterface);
            }
        });
        this.scannerDialog = cVarCreate;
        cVarCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showScannerReadyDialog$lambda$0$0(SelfEncodeActivity selfEncodeActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).trackButtonAction(ButtonAction.CANCEL_SCANNER);
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).onDisabledScanner(selfEncodeActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showScannerReadyDialog$lambda$0$1$0(androidx.appcompat.app.c cVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        cVar.getButton(-2).setTextAppearance(R.style.TWDCFont_Heavy_500);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showScannerReadyDialog$lambda$0$1$1(SelfEncodeActivity selfEncodeActivity, DialogInterface dialogInterface) {
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).checkNetworkConnection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showScannerSuccessDialog(EncodeModel readyToEncode) {
        androidx.appcompat.app.c cVar = this.scannerDialog;
        if (cVar != null && cVar.isShowing()) {
            cVar.dismiss();
        }
        ((SelfEncodeViewModel) getViewModel()).trackState(SelfEncodeStates.SUCCESS_SCAN);
        final androidx.appcompat.app.c cVarCreate = new androidx.appcompat.app.c.a(this).b(false).setTitle(readyToEncode.getBottomSheetSuccess()).h("").create();
        this.scannerDialog = cVarCreate;
        if (cVarCreate != null) {
            cVarCreate.show();
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.n
                @Override // java.lang.Runnable
                public final void run() {
                    SelfEncodeActivity.showScannerSuccessDialog$lambda$2$0(cVarCreate);
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showScannerSuccessDialog$lambda$2$0(androidx.appcompat.app.c cVar) {
        if (cVar.isShowing()) {
            cVar.dismiss();
        }
    }

    private final void showStart() {
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        activitySelfEncodeBinding.includeSeOk.getRoot().setVisibility(8);
        activitySelfEncodeBinding.includeSeError.getRoot().setVisibility(8);
        activitySelfEncodeBinding.includeSeError.seErrorInline.setVisibility(4);
        activitySelfEncodeBinding.includeSeStart.getRoot().setVisibility(0);
        activitySelfEncodeBinding.seButtonGroup.setVisibility(0);
    }

    private final void showSuccessScanning(final SelfEncode model) {
        bindSuccessEncodeHeader(model);
        ActivitySelfEncodeBinding activitySelfEncodeBinding = this.binding;
        if (activitySelfEncodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySelfEncodeBinding = null;
        }
        activitySelfEncodeBinding.includeSeOk.getRoot().setVisibility(0);
        activitySelfEncodeBinding.includeSeError.getRoot().setVisibility(8);
        activitySelfEncodeBinding.includeSeError.seErrorInline.setVisibility(4);
        activitySelfEncodeBinding.includeSeStart.getRoot().setVisibility(8);
        activitySelfEncodeBinding.seButtonGroup.setVisibility(0);
        removeButtons();
        activitySelfEncodeBinding.seButtonGroup.addView(activitySelfEncodeBinding.seSecondaryBtn);
        activitySelfEncodeBinding.seButtonGroup.addView(activitySelfEncodeBinding.sePrimaryBtn);
        EncodeModel successEncode = model.getSuccessEncode();
        Button button = activitySelfEncodeBinding.sePrimaryBtn;
        button.setText(successEncode.getPrimaryButtonTitle());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onBackPressed();
            }
        });
        Button button2 = activitySelfEncodeBinding.seSecondaryBtn;
        button2.setText(successEncode.getSecondaryButtonTitle());
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.f
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                this.a.reloadStart(model);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showUnlinkedErrorDialog(final SelfEncodeViewModel.State.Unlinked state) {
        androidx.appcompat.app.c cVar = this.scannerDialog;
        if (cVar != null && cVar.isShowing()) {
            cVar.dismiss();
        }
        EncodeModel errorEncode = state.getModel().getErrorEncode();
        androidx.appcompat.app.c.a title = new androidx.appcompat.app.c.a(this).b(false).setTitle(errorEncode.getDescription());
        InLineModel nfcUnlinkedBandError = errorEncode.getNfcUnlinkedBandError();
        final androidx.appcompat.app.c cVarCreate = title.h(nfcUnlinkedBandError != null ? nfcUnlinkedBandError.getInLineMessage() : null).j(GlueTextUtilKt.asEServicesGlueText(getString(R.string.se_dialog_cancel)), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SelfEncodeActivity.showUnlinkedErrorDialog$lambda$1$0(this.a, state, dialogInterface, i);
            }
        }).create();
        cVarCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.h
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                SelfEncodeActivity.showUnlinkedErrorDialog$lambda$1$1$0(cVarCreate, dialogInterface);
            }
        });
        this.scannerDialog = cVarCreate;
        cVarCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showUnlinkedErrorDialog$lambda$1$0(SelfEncodeActivity selfEncodeActivity, SelfEncodeViewModel.State.Unlinked unlinked, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        if (!selfEncodeActivity.unlinkedShowed) {
            selfEncodeActivity.showLinkHalfStack(unlinked);
        }
        ((SelfEncodeViewModel) selfEncodeActivity.getViewModel()).trackButtonAction(ButtonAction.CLOSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showUnlinkedErrorDialog$lambda$1$1$0(androidx.appcompat.app.c cVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        cVar.getButton(-2).setTextAppearance(R.style.TWDCFont_Heavy_500);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void starScanner() {
        if (checkNFC()) {
            ((SelfEncodeViewModel) getViewModel()).onOpenScanner();
            ((SelfEncodeViewModel) getViewModel()).onStarScanner(this);
        }
    }

    private final void tapToScanAnimation(Map<String, ? extends Component> tapToScanAnimationUrl, boolean hasError) {
        Component component;
        ActivitySelfEncodeBinding activitySelfEncodeBinding = null;
        String src = (tapToScanAnimationUrl == null || (component = tapToScanAnimationUrl.get(ANDROID_MAP_KEY)) == null) ? null : component.getSrc();
        ActivitySelfEncodeBinding activitySelfEncodeBinding2 = this.binding;
        if (activitySelfEncodeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySelfEncodeBinding = activitySelfEncodeBinding2;
        }
        ActivitySelfEncodeStartBinding activitySelfEncodeStartBinding = activitySelfEncodeBinding.includeSeStart;
        if (src == null || !hasInternetConnection() || hasError) {
            activitySelfEncodeStartBinding.seScanImage.setVisibility(0);
            activitySelfEncodeStartBinding.seLottieScanAnimation.setVisibility(8);
        } else {
            activitySelfEncodeStartBinding.seLottieScanAnimation.setAnimationFromUrl(src);
            activitySelfEncodeStartBinding.seScanImage.setVisibility(8);
        }
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        if (this.isBack) {
            ((SelfEncodeViewModel) getViewModel()).trackButtonAction(ButtonAction.CLOSE);
        }
        super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.receiver = new LinkBandReceiver((SelfEncodeViewModel) getViewModel());
        d6.a aVarB = d6.a.b(this);
        LinkBandReceiver linkBandReceiver = this.receiver;
        ActivitySelfEncodeBinding activitySelfEncodeBinding = null;
        if (linkBandReceiver == null) {
            Intrinsics.throwUninitializedPropertyAccessException("receiver");
            linkBandReceiver = null;
        }
        aVarB.c(linkBandReceiver, new IntentFilter("com.disney.wdpro.LINK_MB"));
        this.nfcAdapter = NfcAdapter.getDefaultAdapter(this);
        loadObservers();
        ActivitySelfEncodeBinding activitySelfEncodeBindingInflate = ActivitySelfEncodeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activitySelfEncodeBindingInflate, "inflate(...)");
        this.binding = activitySelfEncodeBindingInflate;
        if (activitySelfEncodeBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySelfEncodeBinding = activitySelfEncodeBindingInflate;
        }
        setContentView(activitySelfEncodeBinding.getRoot());
        if (savedInstanceState == null) {
            ((SelfEncodeViewModel) getViewModel()).onLoad();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        d6.a aVarB = d6.a.b(this);
        LinkBandReceiver linkBandReceiver = this.receiver;
        if (linkBandReceiver == null) {
            Intrinsics.throwUninitializedPropertyAccessException("receiver");
            linkBandReceiver = null;
        }
        aVarB.e(linkBandReceiver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        ((SelfEncodeViewModel) getViewModel()).onDisabledScanner(this);
        androidx.appcompat.app.c cVar = this.scannerDialog;
        if (cVar != null) {
            cVar.dismiss();
        }
        ((SelfEncodeViewModel) getViewModel()).onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onPhoneNumberClicked(@NotNull String phoneNumber, boolean onError) {
        Intrinsics.checkNotNullParameter(phoneNumber, CallDialogFragment.PHONE_NUMBER_ARGS);
        ((SelfEncodeViewModel) getViewModel()).onPhoneNumberClicked(phoneNumber, getPackageManager().hasSystemFeature("android.hardware.telephony"), onError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        ((SelfEncodeViewModel) getViewModel()).onDisabledScanner(this);
        ((SelfEncodeViewModel) getViewModel()).onResume();
    }

    @Override // android.nfc.NfcAdapter.ReaderCallback
    public void onTagDiscovered(@Nullable Tag tag) {
        Ndef.get(tag);
    }
}
