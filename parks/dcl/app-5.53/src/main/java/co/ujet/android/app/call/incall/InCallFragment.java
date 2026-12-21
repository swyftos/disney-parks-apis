package co.ujet.android.app.call.incall;

import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.os.BundleKt;
import androidx.core.text.HtmlCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleService;
import co.ujet.android.R;
import co.ujet.android.UjetEventListener;
import co.ujet.android.UjetEventType;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.call.CallListener;
import co.ujet.android.app.call.deflection.CallDeflectionDialogFragment;
import co.ujet.android.app.call.phonenumber.PhoneNumberInputFragment;
import co.ujet.android.app.call.scheduled.timepicker.ScheduleTimePickerFragment;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.common.EmailClient;
import co.ujet.android.app.confirmation.ConfirmationDialogFragment;
import co.ujet.android.app.csat.UjetCsatActivity;
import co.ujet.android.app.error.AlertDialogFragment;
import co.ujet.android.app.error.ConnectivityDialogFragment;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.app.survey.UjetSurveyActivity;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.clean.presentation.email.EmailFragment;
import co.ujet.android.clean.presentation.psa.PsaFragment;
import co.ujet.android.common.ui.CircleImageView;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.common.util.EmailUtil;
import co.ujet.android.common.util.EventNotificationDataHelper;
import co.ujet.android.common.util.RecordingPermissionUtils;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.common.util.TimeUtil;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.call.InCallState;
import co.ujet.android.data.constant.CallCreateType;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.CallDeflection;
import co.ujet.android.data.model.CallDeflectionType;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetEventNotificationManager;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse;
import co.ujet.android.receiver.NetworkConnectionReceiver;
import co.ujet.android.service.UjetBinder;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.service.UjetCommunicationService;
import co.ujet.android.service.call.CallManager;
import co.ujet.android.service.call.CallNotificationManager;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.helper.SmartActionHelper;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.routers.PsaRouter;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.widgets.UjetProgressBar;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.material.button.MaterialButton;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/call/incall/InCallFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/app/call/incall/InCallContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nInCallFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InCallFragment.kt\nco/ujet/android/app/call/incall/InCallFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1410:1\n1#2:1411\n*E\n"})
public class InCallFragment extends BaseFragment implements InCallContract.View {
    public static final /* synthetic */ int Q = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public String D;
    public String E;
    public UjetCallService F;
    public PowerManager.WakeLock G;
    public MaterialButton I;
    public MaterialButton J;
    public boolean K;
    public int M;
    public InCallPresenter e;
    public InCallPresenter f;
    public RelativeLayout g;
    public ConstraintLayout h;
    public Guideline i;
    public UjetProgressBar j;
    public Chronometer k;
    public TextView l;
    public TextView m;
    public TextView n;
    public CircleImageView o;
    public RelativeLayout p;
    public LinearLayout q;
    public Button r;
    public RelativeLayout s;
    public Button t;
    public RelativeLayout u;
    public RelativeLayout v;
    public Button w;
    public ImageButton x;
    public Timer y;
    public boolean z;
    public final CallServiceAdapter H = new CallServiceAdapter();
    public float L = 0.45f;
    public int N = -1;
    public final Lazy O = LazyKt.lazy(new Function0<ConnectivityDialogFragment>() { // from class: co.ujet.android.app.call.incall.InCallFragment$networkDialog$2
        {
            super(0);
        }

        public final Object invoke() {
            int i = ConnectivityDialogFragment.r;
            String string = this.a.getString(R.string.ujet_call_internet_connection_lost);
            Intrinsics.checkNotNullExpressionValue(string, "getString(string.ujet_ca…internet_connection_lost)");
            String string2 = this.a.getString(R.string.ujet_call_end);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(string.ujet_call_end)");
            Intrinsics.checkNotNullParameter(string, "message");
            Intrinsics.checkNotNullParameter(string2, "buttonText");
            ConnectivityDialogFragment connectivityDialogFragment = new ConnectivityDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("dialog_message", string);
            bundle.putString("button_text", string2);
            connectivityDialogFragment.setArguments(bundle);
            final InCallFragment inCallFragment = this.a;
            connectivityDialogFragment.q = new Function0<Unit>() { // from class: co.ujet.android.app.call.incall.InCallFragment$networkDialog$2$1$1
                {
                    super(0);
                }

                public final Object invoke() {
                    InCallPresenter inCallPresenter = inCallFragment.f;
                    if (inCallPresenter != null) {
                        inCallPresenter.f.d();
                        inCallPresenter.f.a("call end button clicked");
                    }
                    return Unit.INSTANCE;
                }
            };
            return connectivityDialogFragment;
        }
    });
    public final InCallFragment$callServiceConnection$1 P = new ServiceConnection() { // from class: co.ujet.android.app.call.incall.InCallFragment$callServiceConnection$1
        /* JADX WARN: Code duplicated, block: B:25:0x0076  */
        /* JADX WARN: Code duplicated, block: B:28:0x008e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0093  */
        /* JADX WARN: Code duplicated, block: B:31:0x0096  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v8, types: [android.content.Context, co.ujet.android.service.UjetCallService] */
        /* JADX WARN: Type inference failed for: r9v10, types: [android.content.Context, co.ujet.android.service.UjetCallService, co.ujet.android.service.UjetCommunicationService, java.lang.Object] */
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            UjetCallService ujetCallService;
            ?? r9;
            CoBrowseUI coBrowseUIE;
            NetworkConnectionReceiver networkConnectionReceiver;
            boolean zA;
            CallNotificationManager callNotificationManager;
            CallListener callListener;
            Call call;
            Intrinsics.checkNotNullParameter(componentName, "name");
            Intrinsics.checkNotNullParameter(iBinder, "binder");
            InCallFragment inCallFragment = this.a;
            inCallFragment.B = true;
            UjetBinder ujetBinder = iBinder instanceof UjetBinder ? (UjetBinder) iBinder : null;
            if (ujetBinder == null || (r9 = (UjetCallService) ((UjetCommunicationService) ujetBinder.a.get())) == 0) {
                ujetCallService = 0;
            } else {
                InCallFragment inCallFragment2 = this.a;
                InCallPresenter inCallPresenter = inCallFragment2.e;
                if (inCallPresenter == null) {
                    return;
                }
                Intrinsics.checkNotNullParameter(inCallPresenter, "callListener");
                r9.u = inCallPresenter;
                InCallState inCallStateH = r9.h.h();
                Intrinsics.checkNotNullExpressionValue(inCallStateH, "inCallState.unmodifiableInCallState()");
                Intrinsics.checkNotNullParameter(inCallStateH, "inCallState");
                Logger.d("CallListener registered", new Object[0]);
                inCallPresenter.l = inCallStateH;
                CallManager callManager = r9.i;
                if (callManager != null && (call = callManager.e) != null) {
                    r9.d(call);
                }
                SmartActionType ongoingSmartAction = r9.e().getOngoingSmartAction();
                if (ongoingSmartAction != null) {
                    Lazy lazy = SmartActionManager.a;
                    FragmentManager fragmentManagerC = r9.c();
                    if (fragmentManagerC != null) {
                        SmartActionManager.a((Context) r9, fragmentManagerC, ongoingSmartAction);
                        coBrowseUIE = SmartActionManager.e();
                        if (coBrowseUIE != null) {
                            CoBrowseHandler coBrowseHandler = (CoBrowseHandler) coBrowseUIE.f.getValue();
                            coBrowseHandler.getClass();
                            coBrowseHandler.a(Cobrowse.INSTANCE.getSessionState());
                        }
                        networkConnectionReceiver = r9.v;
                        if (networkConnectionReceiver != null) {
                            zA = networkConnectionReceiver.a();
                        } else {
                            zA = false;
                        }
                        if (zA) {
                            Logger.f("Network disconnected", new Object[0]);
                            callListener = r9.u;
                            if (callListener != null) {
                                callListener.i();
                            }
                        }
                        callNotificationManager = r9.j;
                        if (callNotificationManager != null) {
                            callNotificationManager.b(100011);
                        }
                    }
                } else {
                    coBrowseUIE = SmartActionManager.e();
                    if (coBrowseUIE != null) {
                        CoBrowseHandler coBrowseHandler2 = (CoBrowseHandler) coBrowseUIE.f.getValue();
                        coBrowseHandler2.getClass();
                        coBrowseHandler2.a(Cobrowse.INSTANCE.getSessionState());
                    }
                    networkConnectionReceiver = r9.v;
                    if (networkConnectionReceiver != null) {
                        zA = networkConnectionReceiver.a();
                    } else {
                        zA = false;
                    }
                    if (zA) {
                        Logger.f("Network disconnected", new Object[0]);
                        callListener = r9.u;
                        if (callListener != null) {
                            callListener.i();
                        }
                    }
                    callNotificationManager = r9.j;
                    if (callNotificationManager != null) {
                        callNotificationManager.b(100011);
                    }
                }
                CallServiceAdapter callServiceAdapter = inCallFragment2.H;
                callServiceAdapter.getClass();
                Intrinsics.checkNotNullParameter((Object) r9, "ujetCallService");
                callServiceAdapter.a = r9;
                ujetCallService = r9;
            }
            inCallFragment.F = ujetCallService;
            Logger.b("%s is connected with UjetCallService", this.a.getClass().getSimpleName());
            InCallFragment inCallFragment3 = this.a;
            int i = inCallFragment3.N;
            if (i > 0) {
                ?? r8 = inCallFragment3.F;
                if (r8 != 0) {
                    String strC = RecordingPermissionUtils.Companion.c(r8);
                    CallManager callManager2 = r8.i;
                    if (callManager2 != null) {
                        callManager2.a(i, (String) null, strC);
                    }
                }
                this.a.N = -1;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            Logger.b("%s is disconnected with UjetCallService", this.a.getClass().getSimpleName());
            this.a.y0();
            InCallPresenter inCallPresenter = this.a.f;
            if (inCallPresenter != null) {
                Logger.f("No call service", new Object[0]);
                inCallPresenter.a();
                inCallPresenter.e();
            }
        }
    };

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004¨\u0006\u0019"}, d2 = {"Lco/ujet/android/app/call/incall/InCallFragment$Companion;", "", "", "CALL_AGENT_AVATAR_VIEW_SIZE", "I", "CALL_BUTTON_MARGIN", "", "CALL_DEFAULT_GUIDE_LINE", CoreConstants.Wrapper.Type.FLUTTER, "CALL_RESIZE_GUIDE_LINE", "DEFAULT_VIEW_HEIGHT", "DEFAULT_VIEW_WIDTH", "", "EXTRA_AFTER_HOUR_MESSAGE_PENDING", "Ljava/lang/String;", "EXTRA_ERROR_MESSAGE", "EXTRA_ERROR_REASON", "EXTRA_ERROR_TYPE", "EXTRA_SCREEN_UNLOCK_CONFIRM", "REQUEST_CODE_CALL_AFTER_HOUR", "REQUEST_CODE_CALL_DEFLECTION", "REQUEST_CODE_CONFIRMATION_DIALOG_RESPONSE", "REQUEST_CODE_UNLOCK_SCREEN", "TAG", "VIEW_TOP_BOTTOM_COUNT", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CallControlAction.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [co.ujet.android.app.call.incall.InCallFragment$callServiceConnection$1] */
    @Keep
    public InCallFragment() {
    }

    public static final void b(InCallFragment inCallFragment, View view) {
        Intrinsics.checkNotNullParameter(inCallFragment, "this$0");
        InCallPresenter inCallPresenter = inCallFragment.f;
        if (inCallPresenter != null) {
            inCallPresenter.f.d();
            inCallPresenter.f.a("call end button clicked");
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void A1() {
        ImageButton imageButton = this.x;
        if (imageButton == null) {
            return;
        }
        imageButton.setVisibility(0);
    }

    public final void D0() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        RelativeLayout relativeLayout = this.v;
        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
            if (resizeTextAccessibilityUtil.getMaxFontSize(context) >= 2.0f || resizeTextAccessibilityUtil.isFontSizeExceededLimit(context)) {
                layoutParams2.addRule(13);
                RelativeLayout relativeLayout2 = this.u;
                if (relativeLayout2 != null) {
                    layoutParams2.addRule(3, relativeLayout2.getId());
                }
                layoutParams2.topMargin = getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_call_views_top_margin);
            } else {
                RelativeLayout relativeLayout3 = this.u;
                if (relativeLayout3 != null) {
                    layoutParams2.addRule(17, relativeLayout3.getId());
                }
                layoutParams2.setMarginStart((int) DesignUtil.dpToPx(context, 30));
            }
            RelativeLayout relativeLayout4 = this.v;
            if (relativeLayout4 == null) {
                return;
            }
            relativeLayout4.setLayoutParams(layoutParams2);
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void E(boolean z) {
        TextView textView = this.l;
        if (textView == null) {
            return;
        }
        textView.setVisibility(z ? 0 : 8);
    }

    public final void E0() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        RelativeLayout relativeLayout = this.s;
        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
            if (resizeTextAccessibilityUtil.getMaxFontSize(context) >= 2.0f || resizeTextAccessibilityUtil.isFontSizeExceededLimit(context)) {
                RelativeLayout relativeLayout2 = this.u;
                ViewGroup.LayoutParams layoutParams3 = relativeLayout2 != null ? relativeLayout2.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.removeRule(14);
                    RelativeLayout relativeLayout3 = this.s;
                    if (relativeLayout3 != null) {
                        layoutParams4.addRule(17, relativeLayout3.getId());
                    }
                    RelativeLayout relativeLayout4 = this.u;
                    if (relativeLayout4 != null) {
                        relativeLayout4.setLayoutParams(layoutParams4);
                    }
                }
            } else {
                RelativeLayout relativeLayout5 = this.u;
                if (relativeLayout5 != null) {
                    layoutParams2.addRule(16, relativeLayout5.getId());
                }
            }
            layoutParams2.setMarginEnd((int) DesignUtil.dpToPx(context, 30));
            RelativeLayout relativeLayout6 = this.s;
            if (relativeLayout6 == null) {
                return;
            }
            relativeLayout6.setLayoutParams(layoutParams2);
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void G(String str) {
        Intrinsics.checkNotNullParameter(CallCreateType.InAppIvrCall, "callCreateType");
        Intrinsics.checkNotNullParameter(str, "phoneNumber");
        y0();
        g("phone", str);
        PhoneNumberInputFragment phoneNumberInputFragmentA = PhoneNumberInputFragment.Companion.a(str, false, "over_capacity");
        FragmentManager fragmentManager = getFragmentManager();
        if (!isAdded() || fragmentManager == null) {
            return;
        }
        fragmentManager.popBackStack();
        fragmentManager.beginTransaction().replace(R.id.fragment_container, phoneNumberInputFragmentA, "PhoneNumberInputFragment").addToBackStack(getTag()).setTransition(4097).commitAllowingStateLoss();
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void K(boolean z) {
        Button button = this.t;
        boolean zIsSelected = button != null ? button.isSelected() : false;
        Button button2 = this.t;
        if (button2 != null) {
            button2.setSelected(z);
        }
        CallControlAction callControlAction = CallControlAction.SPEAKER;
        a(callControlAction);
        a(callControlAction, zIsSelected, z);
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void R0() {
        int i;
        ViewTreeObserver viewTreeObserver;
        if (isAdded()) {
            Chronometer chronometer = this.k;
            a(this.p, (chronometer == null || chronometer.getVisibility() != 0) ? R.id.description : R.id.ujet_chronometer);
            RelativeLayout relativeLayout = this.u;
            ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.addRule(14);
                RelativeLayout relativeLayout2 = this.u;
                if (relativeLayout2 != null) {
                    relativeLayout2.setLayoutParams(layoutParams2);
                }
            }
            E0();
            D0();
            a((View) this.I, R.id.ujet_call_buttons_container);
            a((View) this.J, R.id.ujet_call_buttons_container);
            MaterialButton materialButton = this.I;
            if (materialButton == null || materialButton.getVisibility() != 0) {
                MaterialButton materialButton2 = this.J;
                i = (materialButton2 == null || materialButton2.getVisibility() != 0) ? R.id.ujet_call_buttons_container : R.id.ujet_cobrowse_button;
            } else {
                i = R.id.ujet_escalate_button;
            }
            a(this.x, i);
            RelativeLayout relativeLayout3 = this.p;
            if (relativeLayout3 == null || (viewTreeObserver = relativeLayout3.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.app.call.incall.InCallFragment$registerGlobalLayoutListener$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    InCallFragment inCallFragment;
                    int i2;
                    AppCompatImageView appCompatImageView;
                    int iDpToPx;
                    ViewTreeObserver viewTreeObserver2;
                    RelativeLayout relativeLayout4 = this.a.p;
                    if (relativeLayout4 != null && (viewTreeObserver2 = relativeLayout4.getViewTreeObserver()) != null) {
                        viewTreeObserver2.removeOnGlobalLayoutListener(this);
                    }
                    Context context = this.a.getContext();
                    if (context == null) {
                        return;
                    }
                    InCallFragment inCallFragment2 = this.a;
                    inCallFragment2.M = 1;
                    AppCompatImageView appCompatImageView2 = inCallFragment2.o;
                    int height = appCompatImageView2 != null ? appCompatImageView2.getHeight() : 0;
                    InCallFragment inCallFragment3 = this.a;
                    int iA = inCallFragment3.a((View) inCallFragment3.l, true);
                    InCallFragment inCallFragment4 = this.a;
                    int iA2 = inCallFragment4.a((View) inCallFragment4.n, true);
                    InCallFragment inCallFragment5 = this.a;
                    int iA3 = inCallFragment5.a((View) inCallFragment5.m, true);
                    InCallFragment inCallFragment6 = this.a;
                    int iA4 = inCallFragment6.a((View) inCallFragment6.k, true);
                    InCallFragment inCallFragment7 = this.a;
                    int iA5 = inCallFragment7.a(inCallFragment7.p, Degrees.b(Degrees.a(context)));
                    InCallFragment inCallFragment8 = this.a;
                    int iA6 = inCallFragment8.a((View) inCallFragment8.I, true);
                    InCallFragment inCallFragment9 = this.a;
                    int iA7 = inCallFragment9.a((View) inCallFragment9.J, true);
                    InCallFragment inCallFragment10 = this.a;
                    int iA8 = inCallFragment10.a(inCallFragment10.x, Degrees.b(Degrees.a(context)));
                    InCallFragment inCallFragment11 = this.a;
                    int dimensionPixelSize = inCallFragment11.getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_call_views_top_margin) * (inCallFragment11.M - 1);
                    if (Degrees.a(Degrees.a(context))) {
                        dimensionPixelSize += this.a.getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_call_views_top_margin) * 2;
                    }
                    int i3 = height + iA + iA2 + iA3 + iA4;
                    int iCoerceAtLeast = (Degrees.b(Degrees.a(context)) ? i3 + iA5 + iA6 + iA7 + iA8 : RangesKt.coerceAtLeast(i3, iA5 + iA6 + iA7 + iA8)) + dimensionPixelSize;
                    if (Degrees.b(Degrees.a(context))) {
                        inCallFragment = this.a;
                        i2 = co.ujet.android.ui.R.dimen.ujet_call_white_background_top_margin;
                    } else {
                        inCallFragment = this.a;
                        i2 = co.ujet.android.ui.R.dimen.ujet_call_white_background_top_margin_landscape;
                    }
                    int dimensionPixelSize2 = inCallFragment.getResources().getDimensionPixelSize(i2);
                    int dimensionPixelSize3 = context.getResources().getDisplayMetrics().heightPixels - this.a.getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_call_toolbar_top_margin);
                    int dimensionPixelSize4 = this.a.getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_call_extra_scrollable_margin) + dimensionPixelSize2;
                    boolean z = dimensionPixelSize3 < iCoerceAtLeast;
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, z ? (dimensionPixelSize4 * 2) + iCoerceAtLeast : -1);
                    RelativeLayout relativeLayout5 = this.a.g;
                    if (relativeLayout5 != null) {
                        relativeLayout5.setLayoutParams(layoutParams3);
                    }
                    ConstraintLayout constraintLayout = this.a.h;
                    if (constraintLayout != null) {
                        constraintLayout.setLayoutParams(layoutParams3);
                    }
                    int i4 = (dimensionPixelSize3 - iCoerceAtLeast) / 2;
                    if (i4 >= 0) {
                        dimensionPixelSize4 = i4 + dimensionPixelSize2;
                    }
                    if ((Degrees.b(Degrees.a(context)) || z) && (appCompatImageView = this.a.o) != null) {
                        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) DesignUtil.dpToPx(context, 100), (int) DesignUtil.dpToPx(context, 100));
                        layoutParams4.topMargin = dimensionPixelSize4;
                        layoutParams4.addRule(14);
                        appCompatImageView.setLayoutParams(layoutParams4);
                    }
                    this.a.getClass();
                    ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
                    if (resizeTextAccessibilityUtil.getMaxFontSize(context) >= 2.0f || resizeTextAccessibilityUtil.isFontSizeExceededLimit(context)) {
                        View view = this.a.getView();
                        int width = view != null ? view.getWidth() - (dimensionPixelSize2 * 2) : 0;
                        RelativeLayout relativeLayout6 = this.a.s;
                        int width2 = relativeLayout6 != null ? relativeLayout6.getWidth() : 0;
                        RelativeLayout relativeLayout7 = this.a.u;
                        int width3 = relativeLayout7 != null ? relativeLayout7.getWidth() : 0;
                        if (Degrees.b(Degrees.a(context))) {
                            this.a.E0();
                            this.a.D0();
                            iDpToPx = (int) DesignUtil.dpToPx(context, 30);
                        } else {
                            iDpToPx = ((int) (width * this.a.L)) + dimensionPixelSize2;
                        }
                        int i5 = (width - ((width2 + width3) + iDpToPx)) / 2;
                        RelativeLayout relativeLayout8 = this.a.s;
                        ViewGroup.LayoutParams layoutParams5 = relativeLayout8 != null ? relativeLayout8.getLayoutParams() : null;
                        RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
                        if (layoutParams6 != null) {
                            InCallFragment inCallFragment12 = this.a;
                            layoutParams6.setMarginStart(i5);
                            RelativeLayout relativeLayout9 = inCallFragment12.s;
                            if (relativeLayout9 == null) {
                                return;
                            }
                            relativeLayout9.setLayoutParams(layoutParams6);
                        }
                    }
                }
            });
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void T() {
        y0();
        g("scheduled_call", null);
        Bundle bundle = new Bundle();
        bundle.putString("schedule_call_deflection_type", "over_capacity");
        ScheduleTimePickerFragment scheduleTimePickerFragment = new ScheduleTimePickerFragment();
        scheduleTimePickerFragment.setArguments(bundle);
        FragmentManager fragmentManager = getFragmentManager();
        if (!isAdded() || fragmentManager == null) {
            return;
        }
        fragmentManager.popBackStack();
        fragmentManager.beginTransaction().replace(R.id.fragment_container, scheduleTimePickerFragment, "ScheduleTimePickerFragment").addToBackStack(getTag()).setTransition(4097).commitAllowingStateLoss();
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void U() {
        CallDeflectionDialogFragment callDeflectionDialogFragmentFindFragmentByTag = getParentFragmentManager().findFragmentByTag("CallDeflectionDialogFragment");
        CallDeflectionDialogFragment callDeflectionDialogFragment = callDeflectionDialogFragmentFindFragmentByTag instanceof CallDeflectionDialogFragment ? callDeflectionDialogFragmentFindFragmentByTag : null;
        if (callDeflectionDialogFragment != null) {
            callDeflectionDialogFragment.dismiss();
        }
    }

    public final void a(CallControlAction callControlAction, boolean z, boolean z2) {
        Button button;
        int i;
        int iOrdinal = callControlAction.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1 || z2 || !z || (button = this.t) == null) {
                return;
            } else {
                i = R.string.ujet_call_speaker_disabled;
            }
        } else if (z2 || !z || (button = this.r) == null) {
            return;
        } else {
            i = R.string.ujet_call_mute_disabled;
        }
        button.announceForAccessibility(getString(i));
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    /* JADX INFO: renamed from: a1, reason: from getter */
    public final boolean getA() {
        return this.A;
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final FragmentManager c() {
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        return parentFragmentManager;
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void c1() {
        g("email", null);
        EmailFragment emailFragment = new EmailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("customer_email", null);
        bundle.putString("email_deflection_type", "over_capacity");
        bundle.putBoolean("deflected_from_call", true);
        emailFragment.setArguments(bundle);
        FragmentHelper.a(this, emailFragment, "EmailFragment");
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final CoBrowseUI d() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(this, "fragment");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        LocalRepository localRepositoryJ = Injection.j(applicationContext);
        Context applicationContext2 = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "activity.applicationContext");
        return new CoBrowseUI(activity, localRepositoryJ, Injection.a(applicationContext2), this);
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "agentName");
        TextView textView = this.m;
        CharSequence text = textView != null ? textView.getText() : null;
        TextView textView2 = this.m;
        if (textView2 != null) {
            textView2.setText(str);
        }
        TextView textView3 = this.m;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.n;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = this.m;
        if (StringsKt.equals$default(text != null ? text.toString() : null, str, false, 2, (Object) null)) {
            return;
        }
        TextView textView6 = this.m;
        if (textView6 != null) {
            textView6.setContentDescription(getString(R.string.ujet_call_agent_name_annoucement, new Object[]{str}));
        }
        if (textView5 != null) {
            textView5.announceForAccessibility(getString(R.string.ujet_call_agent_name_annoucement, new Object[]{str}));
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.content.Context, co.ujet.android.service.UjetCallService] */
    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void e1() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            int i = RecordingPermissionUtils.Companion.b(applicationContext).getInt("menu_id", 0);
            if (i <= 0) {
                finish();
                return;
            }
            ?? r1 = this.F;
            if (r1 == 0) {
                this.N = i;
                return;
            }
            String strC = RecordingPermissionUtils.Companion.c(r1);
            CallManager callManager = r1.i;
            if (callManager != null) {
                callManager.a(i, (String) null, strC);
            }
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final View f() {
        return this.J;
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void finish() {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            } else {
                ActivityHelper.a(activity);
            }
        }
        y0();
    }

    public final void g(String str, String str2) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            if (TextUtils.isEmpty(str2)) {
                Injection.e(activity).a("over_capacity", str);
            } else {
                Injection.e(activity).a("over_capacity", str, str2);
            }
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void i(boolean z) {
        Button button = this.r;
        boolean zIsSelected = button != null ? button.isSelected() : false;
        Button button2 = this.r;
        if (button2 != null) {
            button2.setSelected(z);
        }
        CallControlAction callControlAction = CallControlAction.MUTE;
        a(callControlAction);
        a(callControlAction, zIsSelected, z);
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void k0() {
        TextView textView = this.m;
        if (textView != null) {
            textView.setText(R.string.ujet_call_in_transfer);
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void l() {
        if (isAdded() && !isStateSaved() && ((ConnectivityDialogFragment) this.O.getValue()).getShowsDialog()) {
            ConnectivityDialogFragment connectivityDialogFragment = (ConnectivityDialogFragment) this.O.getValue();
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
            connectivityDialogFragment.getClass();
            Intrinsics.checkNotNullParameter(parentFragmentManager, "fragmentManager");
            connectivityDialogFragment.a(parentFragmentManager);
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void m() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            String string = HtmlCompat.fromHtml(activity.getString(R.string.ujet_ask_to_record_description, ApplicationUtil.c(activity)), 0).toString();
            String string2 = activity.getString(R.string.ujet_channel_title);
            String string3 = activity.getString(R.string.ujet_common_yes);
            Intrinsics.checkNotNullExpressionValue(string3, "activity.getString(string.ujet_common_yes)");
            String string4 = activity.getString(R.string.ujet_common_no);
            Intrinsics.checkNotNullExpressionValue(string4, "activity.getString(string.ujet_common_no)");
            ConfirmationDialogFragment.Companion.a("InCallFragment", 10011, string2, string, string3, string4).show(getParentFragmentManager(), "Confirmation Dialog Fragment");
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void n(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        if (isAdded()) {
            this.A = true;
            AlertDialogFragment.Companion.a("InCallFragment", 3, str, false).show(getParentFragmentManager(), "AlertDialogFragment");
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final String o0() {
        FragmentActivity activity = getActivity();
        if (activity == null || !isAdded()) {
            return "recording_permission_not_asked";
        }
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        return RecordingPermissionUtils.Companion.c(applicationContext);
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.D = arguments.getString("error_reason", "");
            this.E = arguments.getString("error_message", "");
            this.C = arguments.getBoolean("error_type", false);
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        UjetContext ujetContextM = Injection.m(activity);
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(this, "fragment");
        BiometricsVerification biometricsVerification = new BiometricsVerification(activity, this);
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        ApiManager apiManagerA = Injection.a(activity);
        CallServiceAdapter callServiceAdapter = this.H;
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        GetCompany getCompany = new GetCompany(Injection.d(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenuPath getMenuPath = new GetMenuPath(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        GetMenus getMenus = new GetMenus(Injection.k(activity), Injection.i(activity));
        Intrinsics.checkNotNullParameter(activity, "context");
        InCallPresenter inCallPresenter = new InCallPresenter(ujetContextM, biometricsVerification, localRepository, this, apiManagerA, callServiceAdapter, useCaseHandlerD, getCompany, getMenuPath, getMenus, new GetSelectedMenu(Injection.k(activity), Injection.i(activity)));
        this.f = inCallPresenter;
        this.e = inCallPresenter;
        this.z = bundle != null ? bundle.getBoolean("screen_unlock_confirm") : false;
        this.A = bundle != null ? bundle.getBoolean("after_hour_message_pending") : false;
        PowerManager powerManager = (PowerManager) ContextCompat.getSystemService(requireContext(), PowerManager.class);
        this.G = powerManager != null ? powerManager.newWakeLock(32, "ujet:proximityWakeLock") : null;
        v0();
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [android.view.View, co.ujet.android.common.ui.CircleImageView] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RelativeLayout relativeLayout;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_in_call, viewGroup, false);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        UjetViewStyler.styleFragmentBackground(ujetStyleP0, viewInflate);
        final Context context = getContext();
        if (context == null) {
            return viewInflate;
        }
        UjetProgressBar ujetProgressBar = null;
        if (Degrees.b(Degrees.a(context))) {
            this.g = (RelativeLayout) viewInflate.findViewById(R.id.main_container);
        } else {
            this.h = viewInflate.findViewById(R.id.main_container);
            Guideline guidelineFindViewById = viewInflate.findViewById(R.id.guideline);
            Guideline guideline = guidelineFindViewById instanceof Guideline ? guidelineFindViewById : null;
            this.i = guideline;
            ViewGroup.LayoutParams layoutParams = guideline != null ? guideline.getLayoutParams() : null;
            ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
            float f = ResizeTextAccessibilityUtil.INSTANCE.isFontAndDisplaySizeMaxedOut(context) ? 0.37f : 0.45f;
            this.L = f;
            if (layoutParams2 != null) {
                layoutParams2.guidePercent = f;
            }
            Guideline guideline2 = this.i;
            if (guideline2 != null) {
                guideline2.setLayoutParams(layoutParams2);
            }
        }
        UjetProgressBar ujetProgressBar2 = (UjetProgressBar) viewInflate.findViewById(R.id.empty_view_progress_bar);
        if (ujetProgressBar2 != null) {
            ujetProgressBar2.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(context, co.ujet.android.ui.R.color.ujet_gray_lighter), BlendModeCompat.SRC_IN));
            ujetProgressBar2.setVisibility(0);
            ujetProgressBar = ujetProgressBar2;
        }
        this.j = ujetProgressBar;
        Chronometer chronometer = (Chronometer) viewInflate.findViewById(R.id.ujet_chronometer);
        chronometer.setTypeface(p0().getTypeFace());
        chronometer.setTextColor(p0().getTextSecondaryColor());
        chronometer.setVisibility(8);
        this.k = chronometer;
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        UjetStyle ujetStyleP1 = p0();
        Intrinsics.checkNotNullExpressionValue(textView, "this");
        UjetViewStyler.overrideTypeface(ujetStyleP1, textView);
        UjetViewStyler.stylePrimaryText(p0(), textView);
        this.l = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.agent_name);
        UjetStyle ujetStyleP2 = p0();
        Intrinsics.checkNotNullExpressionValue(textView2, "this");
        UjetViewStyler.overrideTypeface(ujetStyleP2, textView2);
        UjetViewStyler.styleSecondaryText(p0(), textView2);
        this.m = textView2;
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.description);
        UjetStyle ujetStyleP3 = p0();
        Intrinsics.checkNotNullExpressionValue(textView3, "this");
        UjetViewStyler.overrideTypeface(ujetStyleP3, textView3);
        UjetViewStyler.styleSecondaryText(p0(), textView3);
        this.n = textView3;
        ?? r0 = (CircleImageView) viewInflate.findViewById(R.id.agent_avatar);
        r0.setVisibility(8);
        this.o = r0;
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.ujet_cancel_call_button);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.incall.InCallFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InCallFragment.b(this.f$0, view);
            }
        });
        imageButton.setVisibility(8);
        this.x = imageButton;
        a(CallControlAction.END_CALL);
        this.z = bundle != null ? bundle.getBoolean("screen_unlock_confirm") : false;
        this.A = bundle != null ? bundle.getBoolean("after_hour_message_pending") : false;
        MaterialButton materialButtonFindViewById = viewInflate.findViewById(R.id.ujet_escalate_button);
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        UjetStyle ujetStyleP4 = p0();
        Intrinsics.checkNotNullExpressionValue(materialButtonFindViewById, "this");
        ujetViewStyler.styleSecondaryButton(ujetStyleP4, materialButtonFindViewById);
        materialButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.incall.InCallFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InCallFragment.a(this.f$0, view);
            }
        });
        this.I = materialButtonFindViewById;
        MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.ujet_cobrowse_button);
        UjetStyle ujetStyleP5 = p0();
        Intrinsics.checkNotNullExpressionValue(materialButton, "this");
        ujetViewStyler.styleSecondaryButton(ujetStyleP5, materialButton);
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.incall.InCallFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InCallFragment.a(context, view);
            }
        });
        this.J = materialButton;
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(R.id.ujet_call_buttons_container);
        if (relativeLayout2 != null) {
            this.p = relativeLayout2;
            if (!Degrees.b(Degrees.a(getContext()))) {
                relativeLayout = this.p;
                if (relativeLayout != null) {
                }
                viewGroup2 = relativeLayout;
                b(CallControlAction.MUTE);
                b(CallControlAction.SPEAKER);
                b(CallControlAction.MINIMIZE);
                R0();
                return viewInflate;
            }
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.ujet_call_buttons_layout);
            if (linearLayout != null) {
                this.q = linearLayout;
                viewGroup2 = linearLayout;
            }
            viewGroup2 = relativeLayout;
            viewGroup2.removeAllViews();
            viewGroup2 = relativeLayout;
            b(CallControlAction.MUTE);
            b(CallControlAction.SPEAKER);
            b(CallControlAction.MINIMIZE);
            R0();
            return viewInflate;
        }
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroy() {
        y0();
        Logger.b("Unbind UjetCallService to %s", getClass().getSimpleName());
        getParentFragmentManager().clearFragmentResultListener("InCallFragment");
        InCallPresenter inCallPresenter = this.f;
        if (inCallPresenter != null) {
            inCallPresenter.a();
        }
        super.onDestroy();
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroyView() {
        this.g = null;
        this.h = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.I = null;
        this.J = null;
        this.j = null;
        super.onDestroyView();
    }

    public final void onPause() {
        PowerManager.WakeLock wakeLock;
        UjetEventListener ujetEventListener;
        ActionBar supportActionBar;
        UjetBaseActivity activity = getActivity();
        UjetBaseActivity ujetBaseActivity = activity instanceof UjetBaseActivity ? activity : null;
        if (ujetBaseActivity != null && (supportActionBar = ujetBaseActivity.getSupportActionBar()) != null) {
            supportActionBar.show();
        }
        Timer timer = this.y;
        if (timer != null) {
            timer.cancel();
        }
        this.y = null;
        y0();
        Logger.b("Unbind UjetCallService to %s", getClass().getSimpleName());
        if (this.f != null) {
            UjetEventNotificationManager ujetEventNotificationManagerC = Injection.c();
            Intrinsics.checkNotNullParameter("call", "type");
            ujetEventNotificationManagerC.b = false;
            ujetEventNotificationManagerC.d = "call";
            if (ujetEventNotificationManagerC.a && (ujetEventListener = UjetInternal.INSTANCE.getUjetEventListener()) != null) {
                UjetEventType ujetEventType = UjetEventType.SessionPaused;
                ujetEventListener.onEvent(ujetEventType, EventNotificationDataHelper.b(ujetEventType, "call"));
            }
        }
        PowerManager.WakeLock wakeLock2 = this.G;
        if (wakeLock2 != null && wakeLock2.isHeld() && (wakeLock = this.G) != null) {
            wakeLock.release(1);
        }
        super.onPause();
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        PowerManager.WakeLock wakeLock;
        ActionBar supportActionBar;
        String str;
        super.onResume();
        if (this.C) {
            InCallPresenter inCallPresenter = this.f;
            if (inCallPresenter != null && (str = this.E) != null && str.length() != 0 && inCallPresenter.d.isActive()) {
                inCallPresenter.d.n(str);
            }
        } else {
            InCallPresenter inCallPresenter2 = this.f;
            if (inCallPresenter2 != null) {
                String str2 = this.E;
                String str3 = this.D;
                if (str2 != null && str2.length() != 0 && inCallPresenter2.d.isActive()) {
                    Logger.f("Call error message received. Message: %s", str2);
                    inCallPresenter2.d.g(str2);
                    if (!TextUtils.isEmpty(str3)) {
                        inCallPresenter2.f.a(str3);
                    }
                }
            }
        }
        UjetBaseActivity activity = getActivity();
        UjetBaseActivity ujetBaseActivity = activity instanceof UjetBaseActivity ? activity : null;
        if (ujetBaseActivity != null && (supportActionBar = ujetBaseActivity.getSupportActionBar()) != null) {
            supportActionBar.hide();
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && isAdded() && ServiceUtil.a(activity2, UjetCallService.class)) {
            activity2.bindService(new Intent((Context) activity2, (Class<?>) UjetCallService.class), this.P, 0);
            this.B = true;
            Logger.b("Bind UjetCallService to %s", getClass().getSimpleName());
            InCallPresenter inCallPresenter3 = this.f;
            if (inCallPresenter3 != null) {
                inCallPresenter3.l();
            }
        } else {
            InCallPresenter inCallPresenter4 = this.f;
            if (inCallPresenter4 != null) {
                Logger.f("No call service", new Object[0]);
                inCallPresenter4.a();
                inCallPresenter4.e();
            }
        }
        PowerManager.WakeLock wakeLock2 = this.G;
        if (wakeLock2 != null && wakeLock2.isHeld() && (wakeLock = this.G) != null) {
            wakeLock.release(1);
        }
        PowerManager.WakeLock wakeLock3 = this.G;
        if (wakeLock3 != null) {
            wakeLock3.acquire();
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("screen_unlock_confirm", this.z);
        bundle.putBoolean("after_hour_message_pending", this.A);
    }

    public final void onViewStateRestored(Bundle bundle) {
        this.z = bundle != null ? bundle.getBoolean("screen_unlock_confirm") : false;
        this.A = bundle != null ? bundle.getBoolean("after_hour_message_pending") : false;
        super.onViewStateRestored(bundle);
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void p(boolean z) {
        int i;
        RelativeLayout relativeLayout;
        E(z);
        if (z) {
            AppCompatImageView appCompatImageView = this.o;
            i = 0;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(0);
            }
            TextView textView = this.n;
            if (textView != null) {
                textView.setVisibility(0);
            }
            RelativeLayout relativeLayout2 = this.s;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
            RelativeLayout relativeLayout3 = this.u;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(0);
            }
            relativeLayout = this.v;
            if (relativeLayout == null) {
                return;
            }
        } else {
            AppCompatImageView appCompatImageView2 = this.o;
            i = 8;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(8);
            }
            TextView textView2 = this.n;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            RelativeLayout relativeLayout4 = this.s;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(8);
            }
            RelativeLayout relativeLayout5 = this.u;
            if (relativeLayout5 != null) {
                relativeLayout5.setVisibility(8);
            }
            relativeLayout = this.v;
            if (relativeLayout == null) {
                return;
            }
        }
        relativeLayout.setVisibility(i);
    }

    public final boolean q0() {
        FragmentActivity activity = getActivity();
        Object systemService = activity != null ? activity.getSystemService("keyguard") : null;
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        return keyguardManager != null && keyguardManager.isKeyguardLocked() && keyguardManager.isKeyguardSecure();
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void r() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void s1() {
        Chronometer chronometer = this.k;
        if (chronometer == null) {
            return;
        }
        chronometer.setVisibility(8);
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void u0() {
        E(true);
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(R.string.ujet_incall_voicemail);
        }
        TextView textView2 = this.m;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    public final void v0() {
        getParentFragmentManager().setFragmentResultListener("InCallFragment", this, new FragmentResultListener() { // from class: co.ujet.android.app.call.incall.InCallFragment$$ExternalSyntheticLambda0
            public final void onFragmentResult(String str, Bundle bundle) {
                InCallFragment.a(this.f$0, str, bundle);
            }
        });
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void v1() {
        Chronometer chronometer = this.k;
        if (chronometer != null) {
            chronometer.stop();
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void w(boolean z) {
        MaterialButton materialButton = this.I;
        if (materialButton != null) {
            materialButton.setEnabled(z);
        }
        if (z) {
            MaterialButton materialButton2 = this.I;
            if (materialButton2 == null) {
                return;
            }
            materialButton2.setImportantForAccessibility(1);
            return;
        }
        MaterialButton materialButton3 = this.I;
        if (materialButton3 != null) {
            materialButton3.setImportantForAccessibility(2);
        }
        TextView textView = this.l;
        if (textView != null) {
            textView.sendAccessibilityEvent(8);
        }
    }

    public final void x0() {
        new AlertDialog.Builder(getActivity()).setMessage(R.string.ujet_escalation_dialog).setPositiveButton(R.string.ujet_common_yes, new DialogInterface.OnClickListener() { // from class: co.ujet.android.app.call.incall.InCallFragment$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InCallFragment.a(this.f$0, dialogInterface, i);
            }
        }).setNegativeButton(R.string.ujet_common_no, (DialogInterface.OnClickListener) null).create().show();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca A[PHI: r10
  0x00ca: PHI (r10v3 android.widget.TextView) = (r10v2 android.widget.TextView), (r10v7 android.widget.TextView) binds: [B:49:0x00c7, B:42:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void y(boolean z) {
        TextView textView;
        TextView textView2;
        FragmentActivity activity;
        boolean z2;
        FragmentActivity activity2;
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && isAdded()) {
            if (isAdded() && (activity = getActivity()) != null) {
                Intrinsics.checkNotNullParameter(activity, "context");
                Intrinsics.checkNotNullParameter(activity, "context");
                SharedPreferences sharedPreferences = activity.getSharedPreferences("co.ujet.android.preferences.app.internal_data", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
                if (sharedPreferences.getString("voice_mail_reason", null) != null) {
                    textView = this.l;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    textView2 = this.n;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                } else {
                    if (isAdded() && (activity2 = getActivity()) != null) {
                        Intrinsics.checkNotNullParameter(activity2, "context");
                        Intrinsics.checkNotNullParameter(activity2, "context");
                        SharedPreferences sharedPreferences2 = activity2.getSharedPreferences("co.ujet.android.preferences.app.internal_data", 0);
                        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
                        z2 = sharedPreferences2.getBoolean("recording_message_status", false);
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        textView = this.l;
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        textView2 = this.n;
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                        }
                    } else {
                        Intrinsics.checkNotNullParameter(activity3, "context");
                        LocalRepository localRepository = LocalRepository.getInstance(activity3, Configuration.Companion.a());
                        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
                        String string = HtmlCompat.fromHtml(getString(R.string.ujet_call_waiting_content, new Object[]{TimeUtil.a(activity3, localRepository.getCallRepository().a())}), 0).toString();
                        TextView textView3 = this.l;
                        if (textView3 != null) {
                            textView3.setText(string);
                        }
                        TextView textView4 = this.l;
                        if (textView4 != null) {
                            textView4.setVisibility(0);
                        }
                        f(false);
                        if (z) {
                            TextView textView5 = this.n;
                            if (textView5 != null) {
                                textView5.setText(R.string.ujet_call_waiting_description);
                            }
                            TextView textView6 = this.n;
                            if (textView6 != null) {
                                textView6.setVisibility(0);
                            }
                        } else {
                            textView2 = this.n;
                            if (textView2 != null) {
                                textView2.setVisibility(8);
                            }
                        }
                    }
                }
            } else {
                textView = this.l;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                textView2 = this.n;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
            TextView textView7 = this.m;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            Drawable defaultAvatar = p0().getDefaultAvatar();
            if (defaultAvatar != null) {
                AppCompatImageView appCompatImageView = this.o;
                if (appCompatImageView != null) {
                    appCompatImageView.setBackground(null);
                }
                CircleImageView circleImageView = this.o;
                if (circleImageView != null) {
                    circleImageView.setImageResource(android.R.color.transparent);
                }
                CircleImageView circleImageView2 = this.o;
                if (circleImageView2 != null) {
                    circleImageView2.setImageDrawable(defaultAvatar);
                }
            }
        }
    }

    public final void y0() {
        if (this.B) {
            try {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.unbindService(this.P);
                }
            } catch (RuntimeException e) {
                Logger.b(e, "Failed to unbind UjetCallService", new Object[0]);
            }
            this.H.a = null;
            UjetCallService ujetCallService = this.F;
            if (ujetCallService != null) {
                InCallPresenter inCallPresenter = this.e;
                if (inCallPresenter == null) {
                    return;
                }
                Intrinsics.checkNotNullParameter(inCallPresenter, "callListener");
                if (ujetCallService.u == inCallPresenter) {
                    ujetCallService.u = null;
                }
            }
            this.F = null;
            this.B = false;
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void y1() {
        Unit unit;
        TextView textView = this.m;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setText(R.string.ujet_chat_notification_va_escalation);
        }
        Drawable defaultAvatar = p0().getDefaultAvatar();
        if (defaultAvatar != null) {
            CircleImageView circleImageView = this.o;
            if (circleImageView != null) {
                circleImageView.setImageDrawable(defaultAvatar);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        CircleImageView circleImageView2 = this.o;
        if (circleImageView2 != null) {
            circleImageView2.setImageResource(R.drawable.ujet_agent_sample);
            Unit unit2 = Unit.INSTANCE;
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void z(boolean z) {
        MaterialButton materialButton = this.I;
        if (materialButton == null) {
            return;
        }
        materialButton.setVisibility(z ? 0 : 8);
    }

    public static void a(View view, int i) {
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.addRule(3, i);
            view.setLayoutParams(layoutParams2);
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "recordingPermission");
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            RecordingPermissionUtils.Companion.a(str, applicationContext);
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void c(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "voicemailReason");
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            ActivityHelper.a(activity);
            LifecycleService lifecycleService = this.H.a;
            if (lifecycleService != null) {
                Logger.b("Call service is stopped", new Object[0]);
                lifecycleService.stopSelf();
            }
            y0();
            if (!TextUtils.isEmpty(str)) {
                Injection.e(activity).a(str, "voicemail");
            }
            int i2 = UjetCallService.K;
            UjetCallService.Companion.a(activity, i, str, true);
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void d(boolean z) {
        Lazy lazy = SmartActionManager.a;
        SmartActionManager.a(CommunicationType.IncomingCall, (View) this.J, z);
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "menuPath");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        new EmailClient();
        if (str == null || str.length() == 0) {
            finish();
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("message/rfc822");
        if (activity.getPackageManager().queryIntentActivities(intent, 0).size() <= 0) {
            Toast.makeText((Context) getActivity(), R.string.ujet_error_no_email_client, 1).show();
            return;
        }
        EmailUtil.a(activity, str, activity.getString(R.string.ujet_email_subject, "[" + str2 + "]"));
        finish();
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void f(boolean z) {
        UjetProgressBar ujetProgressBar = this.j;
        if (ujetProgressBar == null) {
            return;
        }
        ujetProgressBar.setVisibility(z ? 0 : 8);
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void i() {
        String string = getString(R.string.ujet_error_call_connect_fail_android);
        Intrinsics.checkNotNullExpressionValue(string, "getString(string.ujet_er…all_connect_fail_android)");
        g(string);
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void z() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            ActivityHelper.a(activity);
            y0();
            int i = UjetCsatActivity.i;
            UjetCsatActivity.Companion.a(activity);
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void g() {
        if (!isAdded() || isStateSaved()) {
            return;
        }
        ConnectivityDialogFragment connectivityDialogFragment = (ConnectivityDialogFragment) this.O.getValue();
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        connectivityDialogFragment.show(parentFragmentManager, "Connectivity Dialog Fragment");
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void n() {
        if (isAdded()) {
            int i = UjetActivity.p;
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            UjetActivity.Companion.a(activity);
        }
    }

    public final void a(CallControlAction callControlAction) {
        View view;
        String string;
        String str;
        int iOrdinal = callControlAction.ordinal();
        if (iOrdinal == 0) {
            view = this.r;
            if (view == null) {
                return;
            }
            string = getString(view.isSelected() ? R.string.ujet_call_unmute : R.string.ujet_call_mute);
            str = "if (it.isSelected) {\n   …te)\n                    }";
        } else if (iOrdinal == 1) {
            view = this.t;
            if (view == null) {
                return;
            }
            string = getString(view.isSelected() ? R.string.ujet_call_disable_speaker : R.string.ujet_call_enable_speaker);
            str = "if (it.isSelected) {\n   …er)\n                    }";
        } else if (iOrdinal == 2) {
            view = this.w;
            if (view == null) {
                return;
            }
            string = getString(R.string.ujet_incall_minimize);
            str = "getString(R.string.ujet_incall_minimize)";
        } else {
            if (iOrdinal != 3 || (view = this.x) == null) {
                return;
            }
            string = getString(R.string.ujet_call_end);
            str = "getString(R.string.ujet_call_end)";
        }
        Intrinsics.checkNotNullExpressionValue(string, str);
        AccessibilityUtil.INSTANCE.changeAccessibilityClickDescription(view, string);
    }

    public final void b(final CallControlAction callControlAction) {
        Pair pair;
        ViewGroup viewGroup;
        CallControlAction callControlAction2 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ujet_call_buttons_list_item, (ViewGroup) null);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.ujet_call_button_layout_container);
        Button button = (Button) relativeLayout.findViewById(R.id.ujet_call_button);
        TextView textView = (TextView) relativeLayout.findViewById(R.id.ujet_call_button_text);
        int iOrdinal = callControlAction.ordinal();
        if (iOrdinal == 0) {
            pair = new Pair(Integer.valueOf(R.drawable.ujet_button_mute), getString(R.string.ujet_incall_mute));
        } else if (iOrdinal == 1) {
            pair = new Pair(Integer.valueOf(R.drawable.ujet_button_speaker), getString(R.string.ujet_incall_speaker));
        } else if (iOrdinal != 2) {
            return;
        } else {
            pair = new Pair(Integer.valueOf(R.drawable.ujet_button_minimize), getString(R.string.ujet_incall_minimize));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        String str = (String) pair.component2();
        button.setBackgroundResource(iIntValue);
        button.setContentDescription(str);
        button.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.incall.InCallFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InCallFragment.a(this.f$0, callControlAction, view);
            }
        });
        textView.setText(str);
        UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(textView, "buttonTextView");
        ujetViewStyler.styleTertiaryText(ujetStyleP0, textView);
        UjetViewStyler.overrideTypeface(p0(), textView);
        relativeLayout.setVisibility(8);
        Intrinsics.checkNotNullParameter(callControlAction, "callControlAction");
        for (CallControlAction callControlAction3 : CallControlAction.values()) {
            if (callControlAction3 == callControlAction) {
                callControlAction2 = callControlAction3;
                break;
            }
        }
        relativeLayout.setId(relativeLayout.getId() + (callControlAction2 != null ? callControlAction2.ordinal() : 0));
        int iOrdinal2 = callControlAction.ordinal();
        if (iOrdinal2 == 0) {
            this.s = relativeLayout;
            this.r = button;
        } else if (iOrdinal2 == 1) {
            this.u = relativeLayout;
            this.t = button;
        } else {
            if (iOrdinal2 != 2) {
                return;
            }
            this.v = relativeLayout;
            this.w = button;
        }
        if (Degrees.b(Degrees.a(getContext()))) {
            viewInflate.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
            viewGroup = this.q;
            if (viewGroup == null) {
                return;
            }
        } else {
            viewGroup = this.p;
            if (viewGroup == null) {
                return;
            }
        }
        viewGroup.addView(viewInflate);
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void a(BiometricsVerification biometricsVerification) {
        Intrinsics.checkNotNullParameter(biometricsVerification, "biometricsVerification");
        if (isAdded()) {
            Lazy lazy = SmartActionManager.a;
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
            SmartActionManager.a(biometricsVerification, parentFragmentManager, false);
        }
    }

    public final int a(View view, boolean z) {
        if (view == null || view.getVisibility() != 0) {
            return 0;
        }
        if (z) {
            this.M++;
        }
        return view.getHeight();
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void g(String str) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(str, "message");
        if (isAdded() && (activity = getActivity()) != null) {
            Toast.makeText((Context) activity, (CharSequence) str, 1).show();
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void a(SmartActionType smartActionType) {
        Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
        FragmentActivity activity = getActivity();
        Context applicationContext = activity != null ? activity.getApplicationContext() : null;
        if (applicationContext != null && isAdded()) {
            Lazy lazy = SmartActionManager.a;
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
            SmartActionManager.a(applicationContext, parentFragmentManager, smartActionType);
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void b(long j) {
        Chronometer chronometer = this.k;
        if (chronometer != null) {
            chronometer.setBase(j);
        }
        Chronometer chronometer2 = this.k;
        if (chronometer2 != null) {
            chronometer2.setVisibility(0);
        }
        Chronometer chronometer3 = this.k;
        if (chronometer3 != null) {
            chronometer3.start();
        }
        Chronometer chronometer4 = this.k;
        if (chronometer4 == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(chronometer4, new AccessibilityDelegateCompat() { // from class: co.ujet.android.app.call.incall.InCallFragment$handleAccessibility$1
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                InCallFragment inCallFragment;
                boolean z;
                Intrinsics.checkNotNullParameter(view, "host");
                Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                if (view.isAccessibilityFocused()) {
                    InCallFragment inCallFragment2 = this.a;
                    if (inCallFragment2.K) {
                        return;
                    }
                    String string = inCallFragment2.getString(R.string.ujet_call_duration_timer_annoucement);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(string.ujet_ca…ration_timer_annoucement)");
                    accessibilityNodeInfoCompat.setStateDescription(string);
                    inCallFragment = this.a;
                    z = true;
                } else {
                    inCallFragment = this.a;
                    z = false;
                }
                inCallFragment.K = z;
            }
        });
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void b() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            ActivityHelper.a(activity);
            y0();
            int i = UjetSurveyActivity.i;
            UjetSurveyActivity.Companion.a(activity);
        }
    }

    public static final void a(InCallFragment inCallFragment, View view) {
        Intrinsics.checkNotNullParameter(inCallFragment, "this$0");
        inCallFragment.x0();
    }

    public static final void a(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Lazy lazy = SmartActionManager.a;
        SmartActionManager.a(context, SmartActionType.COBROWSE, CommunicationType.IncomingCall);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final InCallFragment inCallFragment, String str, Bundle bundle) {
        InCallPresenter inCallPresenter;
        String str2;
        Intrinsics.checkNotNullParameter(inCallFragment, "this$0");
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual("InCallFragment", str)) {
            int i = bundle.getInt("request_code");
            int i2 = bundle.getInt("result_code");
            CallDeflectionType callDeflectionTypeValueOf = null;
            if (i == 1) {
                int i3 = bundle.getInt("deflection_menu", 0);
                try {
                    callDeflectionTypeValueOf = CallDeflectionType.valueOf(bundle.getString("deflection_type"));
                } catch (Exception unused) {
                }
                String string = bundle.getString("deflection_data");
                if (callDeflectionTypeValueOf != null) {
                    if (callDeflectionTypeValueOf != CallDeflectionType.NONE) {
                        InCallPresenter inCallPresenter2 = inCallFragment.f;
                        if (inCallPresenter2 != null) {
                            inCallPresenter2.a(i3, callDeflectionTypeValueOf, string);
                            return;
                        }
                        return;
                    }
                    InCallPresenter inCallPresenter3 = inCallFragment.f;
                    if (inCallPresenter3 != null) {
                        InCallState inCallState = inCallPresenter3.l;
                        if (inCallState != null) {
                            inCallState.a(false);
                        }
                        Call call = inCallPresenter3.c.getCall();
                        if (call != null) {
                            inCallPresenter3.m(call);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != 2) {
                if (i == 3 && i2 == -1) {
                    inCallFragment.A = false;
                    InCallPresenter inCallPresenter4 = inCallFragment.f;
                    if (inCallPresenter4 == null || !inCallPresenter4.d.isActive()) {
                        return;
                    }
                    inCallPresenter4.d.finish();
                    if (inCallPresenter4.q && inCallPresenter4.s) {
                        return;
                    }
                    inCallPresenter4.d.n();
                    return;
                }
                if (i == 10011) {
                    if (i2 == -1) {
                        if (bundle.getBoolean("extras_first_button_clicked", false)) {
                            inCallPresenter = inCallFragment.f;
                            if (inCallPresenter == null || !inCallPresenter.d.isActive()) {
                                return;
                            } else {
                                str2 = "recording_permission_granted";
                            }
                        } else if (!bundle.getBoolean("extras_second_button_clicked", false) || (inCallPresenter = inCallFragment.f) == null || !inCallPresenter.d.isActive()) {
                            return;
                        } else {
                            str2 = "recording_permission_denied";
                        }
                        inCallPresenter.d.b(str2);
                        inCallPresenter.d.e1();
                        return;
                    }
                    inCallFragment.finish();
                    return;
                }
                return;
            }
            inCallFragment.z = false;
            if (i2 != -1) {
                InCallPresenter inCallPresenter5 = inCallFragment.f;
                if (inCallPresenter5 != null) {
                    SmartActionHelper.a(inCallPresenter5.e, inCallPresenter5.c, (String) null, "canceled");
                    inCallPresenter5.c.clearOngoingSmartAction();
                    return;
                }
                return;
            }
            if (inCallFragment.q0()) {
                FragmentActivity activity = inCallFragment.getActivity();
                if (activity == null) {
                    return;
                }
                Object systemService = activity.getSystemService("keyguard");
                KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                if (keyguardManager == null) {
                    return;
                }
                if (keyguardManager.isKeyguardLocked()) {
                    keyguardManager.requestDismissKeyguard(activity, new KeyguardManager.KeyguardDismissCallback() { // from class: co.ujet.android.app.call.incall.InCallFragment$requestUnlockScreen$1
                        @Override // android.app.KeyguardManager.KeyguardDismissCallback
                        public final void onDismissCancelled() {
                            Logger.b("Dismissing the keyguard was cancelled", new Object[0]);
                            InCallPresenter inCallPresenter6 = this.a.f;
                            if (inCallPresenter6 != null) {
                                SmartActionHelper.a(inCallPresenter6.e, inCallPresenter6.c, (String) null, "canceled");
                                inCallPresenter6.c.clearOngoingSmartAction();
                            }
                        }

                        @Override // android.app.KeyguardManager.KeyguardDismissCallback
                        public final void onDismissError() {
                            Logger.b("Error on dismissing the keyguard", new Object[0]);
                            InCallPresenter inCallPresenter6 = this.a.f;
                            if (inCallPresenter6 != null) {
                                SmartActionHelper.a(inCallPresenter6.e, inCallPresenter6.c, (String) null, "canceled");
                                inCallPresenter6.c.clearOngoingSmartAction();
                            }
                        }

                        @Override // android.app.KeyguardManager.KeyguardDismissCallback
                        public final void onDismissSucceeded() {
                            Logger.b("Dismissing the keyguard was succeeded", new Object[0]);
                            InCallPresenter inCallPresenter6 = this.a.f;
                            if (inCallPresenter6 != null) {
                                InCallContract.View view = inCallPresenter6.d;
                                SmartActionType ongoingSmartAction = inCallPresenter6.c.getOngoingSmartAction();
                                if (ongoingSmartAction == null) {
                                    return;
                                }
                                view.a(ongoingSmartAction);
                            }
                        }
                    });
                    return;
                }
                InCallPresenter inCallPresenter6 = inCallFragment.f;
                if (inCallPresenter6 != null) {
                    InCallContract.View view = inCallPresenter6.d;
                    SmartActionType ongoingSmartAction = inCallPresenter6.c.getOngoingSmartAction();
                    if (ongoingSmartAction == null) {
                        return;
                    }
                    view.a(ongoingSmartAction);
                    return;
                }
                return;
            }
            InCallPresenter inCallPresenter7 = inCallFragment.f;
            if (inCallPresenter7 != null) {
                InCallContract.View view2 = inCallPresenter7.d;
                SmartActionType ongoingSmartAction2 = inCallPresenter7.c.getOngoingSmartAction();
                if (ongoingSmartAction2 == null) {
                    return;
                }
                view2.a(ongoingSmartAction2);
            }
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void a(int i, String str) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            RecordingPermissionUtils.Companion.a(i, null, applicationContext);
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "avatarUrl");
        Context activity = getActivity();
        if (activity != null && isAdded()) {
            GraffitiChaining graffitiChainingFallback = Graffiti.INSTANCE.with(activity).from(str).fallback(R.drawable.ujet_agent_sample);
            AppCompatImageView appCompatImageView = this.o;
            if (appCompatImageView == null) {
                return;
            }
            graffitiChainingFallback.into(appCompatImageView);
        }
    }

    public static final void a(InCallFragment inCallFragment, CallControlAction callControlAction, View view) {
        InCallPresenter inCallPresenter;
        Intrinsics.checkNotNullParameter(inCallFragment, "this$0");
        Intrinsics.checkNotNullParameter(callControlAction, "$callControlAction");
        inCallFragment.getClass();
        int iOrdinal = callControlAction.ordinal();
        if (iOrdinal == 0) {
            InCallPresenter inCallPresenter2 = inCallFragment.f;
            if (inCallPresenter2 == null || inCallPresenter2.f.a()) {
                return;
            }
            inCallPresenter2.e();
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2 && (inCallPresenter = inCallFragment.f) != null && inCallPresenter.d.isActive()) {
                inCallPresenter.d.r();
                return;
            }
            return;
        }
        InCallPresenter inCallPresenter3 = inCallFragment.f;
        if (inCallPresenter3 == null || inCallPresenter3.f.b()) {
            return;
        }
        inCallPresenter3.e();
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void a(int i, CallDeflection callDeflection) {
        Intrinsics.checkNotNullParameter(callDeflection, "callDeflection");
        if (isStateSaved()) {
            return;
        }
        Intrinsics.checkNotNullParameter("InCallFragment", "requestKey");
        Intrinsics.checkNotNullParameter(callDeflection, "callDeflection");
        CallDeflectionDialogFragment callDeflectionDialogFragment = new CallDeflectionDialogFragment();
        callDeflectionDialogFragment.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("args_menu_id", Integer.valueOf(i)), TuplesKt.to("args_deflections", callDeflection), TuplesKt.to("args_request_key", "InCallFragment"), TuplesKt.to("args_request_code", 1)}));
        callDeflectionDialogFragment.show(getParentFragmentManager(), "CallDeflectionDialogFragment");
    }

    public static final void a(InCallFragment inCallFragment, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(inCallFragment, "this$0");
        InCallPresenter inCallPresenter = inCallFragment.f;
        if (inCallPresenter != null) {
            inCallPresenter.f.c();
        }
    }

    @Override // co.ujet.android.app.call.incall.InCallContract.View
    public final void a(int i) {
        ChannelType channelType = ChannelType.ChannelCall;
        Intrinsics.checkNotNullParameter(this, "baseFragment");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        PsaRouter.a(this, PsaFragment.Companion.a(channelType, i));
    }
}
