package co.ujet.android.clean.presentation.psa;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.app.channel.ChannelRouter;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.app.confirmation.ConfirmationDialogFragment;
import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetMenuPath;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenu;
import co.ujet.android.common.util.PsaUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.extensions.FragmentExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.smartaction.PreSessionSmartAction;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.factory.SmartActionsFactory;
import co.ujet.android.smartaction.helper.SmartActionHelper;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.presession.PhotoPreSessionSmartAction;
import co.ujet.android.smartaction.presession.TextPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VerificationPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VideoPreSessionSmartAction;
import co.ujet.android.smartaction.routers.SmartActionRouter;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/presentation/psa/PsaFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/clean/presentation/psa/PsaContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPsaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PsaFragment.kt\nco/ujet/android/clean/presentation/psa/PsaFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,542:1\n1557#2:543\n1628#2,3:544\n1872#2,2:561\n1874#2:567\n329#3,4:547\n329#3,4:551\n315#3:555\n329#3,4:556\n316#3:560\n329#3,4:563\n*S KotlinDebug\n*F\n+ 1 PsaFragment.kt\nco/ujet/android/clean/presentation/psa/PsaFragment\n*L\n92#1:543\n92#1:544,3\n298#1:561,2\n298#1:567\n142#1:547,4\n167#1:551,4\n197#1:555\n197#1:556,4\n197#1:560\n343#1:563,4\n*E\n"})
public final class PsaFragment extends BaseFragment implements PsaContract.View {
    public static final /* synthetic */ int r = 0;
    public PsaPresenter e;
    public ChannelType f;
    public String h;
    public String i;
    public String j;
    public boolean k;
    public View m;
    public TextView n;
    public TextView o;
    public FancyButton p;
    public LinearLayout q;
    public int g = Integer.MIN_VALUE;
    public ArrayList l = new ArrayList();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u000f"}, d2 = {"Lco/ujet/android/clean/presentation/psa/PsaFragment$Companion;", "", "", "ARGS_CHANNEL_TYPE", "Ljava/lang/String;", "ARGS_DEFLECTION_TYPE", "ARGS_EMAIL", "ARGS_EMAIL_TITLE", "ARGS_MENU_ID", "ARGS_VOICE_MAIL_REASON", "", "BACK_CONFIRMATION_REQUEST_CODE", "I", "EXIT_CONFIRMATION_REQUEST_CODE", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static PsaFragment a(ChannelType channelType, int i) {
            Intrinsics.checkNotNullParameter(channelType, "channelType");
            PsaFragment psaFragment = new PsaFragment();
            Bundle bundle = new Bundle();
            bundle.putString("psa_channel_type", channelType.name());
            bundle.putInt("psa_menu_id", i);
            bundle.putString("psa_voice_mail_reason", null);
            psaFragment.setArguments(bundle);
            return psaFragment;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[SmartActionType.values().length];
            try {
                iArr[9] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[7] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Keep
    public PsaFragment() {
    }

    public final void O(boolean z) {
        if (SmartActionManager.m.size() <= 0) {
            u(z);
            return;
        }
        int i = z ? 1 : 2;
        String string = getString(R.string.ujet_psa_end_dialog_title);
        String string2 = getString(R.string.ujet_psa_end_dialog_message);
        String string3 = getString(R.string.ujet_common_yes);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.ujet_common_yes)");
        String string4 = getString(R.string.ujet_common_no);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.ujet_common_no)");
        ConfirmationDialogFragment.Companion.a("PSA Fragment", i, string, string2, string3, string4).show(getParentFragmentManager(), "Confirmation Dialog Fragment");
    }

    @Override // co.ujet.android.clean.presentation.psa.PsaContract.View
    public final void a(String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual("PSA Fragment", str)) {
            int i = bundle.getInt("request_code");
            int i2 = bundle.getInt("result_code");
            if ((i == 1 || i == 2) && i2 == -1 && bundle.getBoolean("extras_first_button_clicked", false)) {
                u(i == 1);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // co.ujet.android.clean.presentation.psa.PsaContract.View
    public final void b(List list) {
        View view;
        LinearLayout linearLayout;
        Triple triple;
        StateListDrawable stateListDrawable;
        Drawable drawable;
        Drawable.ConstantState constantState;
        Intrinsics.checkNotNullParameter(list, "smartActionTypes");
        Context context = getContext();
        if (context == null || (view = getView()) == null || (linearLayout = (LinearLayout) view.findViewById(R.id.smart_actions_container)) == null) {
            return;
        }
        this.q = linearLayout;
        linearLayout.removeAllViews();
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            PsaPresenter psaPresenter = null;
            if (!it.hasNext()) {
                View view2 = getView();
                final RelativeLayout relativeLayout = view2 != null ? (RelativeLayout) view2.findViewById(R.id.main_container) : null;
                if (relativeLayout != null) {
                    relativeLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment$handleLargeDisplayAndText$1$1$1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            relativeLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            RelativeLayout relativeLayout2 = relativeLayout;
                            PsaFragment psaFragment = this;
                            ViewGroup.LayoutParams layoutParams = relativeLayout2.getLayoutParams();
                            if (layoutParams == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                            LinearLayout linearLayout2 = (LinearLayout) relativeLayout2.findViewById(R.id.smart_actions_container);
                            int i2 = co.ujet.android.ui.R.dimen.ujet_psa_top_padding;
                            int i3 = PsaFragment.r;
                            int dimensionPixelSize = psaFragment.getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_psa_bottom_margin) + psaFragment.getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_psa_bottom_padding) + psaFragment.getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_psa_toolbar_height) + psaFragment.getResources().getDimensionPixelSize(i2);
                            int i4 = relativeLayout2.getContext().getResources().getDisplayMetrics().heightPixels - (dimensionPixelSize / 2);
                            TextView textView = psaFragment.n;
                            int height = textView != null ? textView.getHeight() : 0;
                            TextView textView2 = psaFragment.o;
                            int height2 = textView2 != null ? textView2.getHeight() : 0;
                            FancyButton fancyButton = psaFragment.p;
                            int height3 = linearLayout2.getHeight() + height + height2 + (fancyButton != null ? fancyButton.getHeight() : 0) + dimensionPixelSize;
                            if (height3 >= i4) {
                                layoutParams.height = (height3 - i4) + i4;
                            }
                            relativeLayout2.setLayoutParams(layoutParams);
                        }
                    });
                    return;
                }
                return;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final SmartActionType smartActionType = (SmartActionType) next;
            if (i > 0) {
                LayoutInflater.from(context).inflate(R.layout.ujet_psa_list_divider, (ViewGroup) this.q, true);
            }
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.ujet_psa_list_item, (ViewGroup) null);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.smart_action_icon);
            TextView textView = (TextView) viewInflate.findViewById(R.id.smart_action_name);
            textView.setTextColor(DesignUtil.getColorStateList(p0().getColorPrimary(), DesignUtil.getColor(context, co.ujet.android.ui.R.color.ujet_white)));
            int iOrdinal = smartActionType.ordinal();
            if (iOrdinal == 0) {
                triple = new Triple(Integer.valueOf(R.id.ujet_psa_photo_layout), Integer.valueOf(R.drawable.ujet_psa_photo_request_icon), "Send Photo(s)");
            } else if (iOrdinal == 9) {
                triple = new Triple(Integer.valueOf(R.id.ujet_psa_verification_layout), Integer.valueOf(R.drawable.ujet_psa_verification_request_icon), "Verification");
            } else if (iOrdinal == 5) {
                triple = new Triple(Integer.valueOf(R.id.ujet_psa_screenshot_layout), Integer.valueOf(R.drawable.ujet_psa_screenshot_request_icon), "Send Screenshot");
            } else if (iOrdinal == 6) {
                triple = new Triple(Integer.valueOf(R.id.ujet_psa_text_layout), Integer.valueOf(R.drawable.ujet_psa_text_request_icon), "Send Text Input");
            } else {
                if (iOrdinal != 7) {
                    throw new IllegalArgumentException("Invalid smart action type: " + smartActionType);
                }
                triple = new Triple(Integer.valueOf(R.id.ujet_psa_video_layout), Integer.valueOf(R.drawable.ujet_psa_video_request_icon), "Send Video(s)");
            }
            int iIntValue = ((Number) triple.component1()).intValue();
            int iIntValue2 = ((Number) triple.component2()).intValue();
            CharSequence charSequence = (String) triple.component3();
            Context context2 = getContext();
            if (context2 == null || (drawable = ContextCompat.getDrawable(context2, iIntValue2)) == null || (constantState = drawable.getConstantState()) == null) {
                stateListDrawable = null;
            } else {
                Drawable drawableNewDrawable = constantState.newDrawable();
                Intrinsics.checkNotNullExpressionValue(drawableNewDrawable, "originConstantState.newDrawable()");
                Drawable drawableNewDrawable2 = constantState.newDrawable();
                Intrinsics.checkNotNullExpressionValue(drawableNewDrawable2, "originConstantState.newDrawable()");
                drawableNewDrawable2.setColorFilter(new PorterDuffColorFilter(p0().getChannelIconColor(), PorterDuff.Mode.SRC_ATOP));
                stateListDrawable = DesignUtil.getStateListDrawable(drawableNewDrawable, drawableNewDrawable2);
            }
            imageView.setImageDrawable(stateListDrawable);
            DrawableCompat.setTint(imageView.getDrawable(), p0().getImageTintColor());
            PsaPresenter psaPresenter2 = this.e;
            if (psaPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                psaPresenter = psaPresenter2;
            }
            psaPresenter.getClass();
            CharSequence charSequenceA = PsaPresenter.a(smartActionType);
            if (charSequenceA != null) {
                charSequence = charSequenceA;
            }
            textView.setText(charSequence);
            UjetStyle ujetStyleP0 = p0();
            Intrinsics.checkNotNullExpressionValue(textView, "smartActionName");
            UjetViewStyler.overrideTypeface(ujetStyleP0, textView);
            AccessibilityUtil.INSTANCE.addButtonRole(textView);
            viewInflate.setId(iIntValue);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    PsaFragment.a(this.f$0, smartActionType, view3);
                }
            });
            if (!this.k) {
                CharSequence text = textView.getText();
                textView.setContentDescription(((Object) text) + ". " + getString(R.string.ujet_survey_required_text));
            }
            ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
            imageView.setVisibility(resizeTextAccessibilityUtil.getFontAndDisplaySize(context) >= 2.75f ? 8 : 0);
            if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context)) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginEnd(getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_psa_scroll_view_container_end_margin));
                marginLayoutParams.setMarginStart(getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_psa_scroll_view_container_start_margin));
                textView.setLayoutParams(marginLayoutParams);
            }
            LinearLayout linearLayout2 = this.q;
            if (linearLayout2 != null) {
                linearLayout2.addView(viewInflate);
            }
            i = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        Unit unit;
        ChannelType channelTypeValueOf;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        Context applicationContext = activity != null ? activity.getApplicationContext() : null;
        if (applicationContext == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("psa_channel_type");
            if (string != null) {
                Intrinsics.checkNotNullExpressionValue(string, "it");
                channelTypeValueOf = ChannelType.valueOf(string);
                if (channelTypeValueOf == null) {
                    channelTypeValueOf = ChannelType.ChannelNone;
                }
            } else {
                channelTypeValueOf = ChannelType.ChannelNone;
            }
            this.f = channelTypeValueOf;
            this.g = arguments.getInt("psa_menu_id", Integer.MIN_VALUE);
            this.h = arguments.getString("psa_voice_mail_reason");
            this.i = arguments.getString("psa_deflection_type");
            String string2 = arguments.getString("psa_email_title");
            if (string2 == null) {
                string2 = "";
            }
            String str = string2;
            Intrinsics.checkNotNullExpressionValue(str, "getString(ARGS_EMAIL_TITLE) ?: \"\"");
            this.j = arguments.getString("psa_email");
            this.k = SmartActionManager.o;
            this.l = SmartActionManager.l;
            ChannelType channelType = this.f;
            if (channelType == null) {
                Intrinsics.throwUninitializedPropertyAccessException("channelType");
                channelType = null;
            }
            String strName = channelType.name();
            int i = this.g;
            String str2 = this.h;
            String str3 = this.i;
            String str4 = this.j;
            boolean z = this.k;
            ArrayList arrayList = this.l;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((SmartActionType) it.next()).name());
            }
            PsaUtil.Companion.a(applicationContext, strName, i, str2, str3, str4, str, z, CollectionsKt.toSet(arrayList2));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            Intrinsics.checkNotNullParameter(applicationContext, "context");
            String string3 = PsaUtil.Companion.b(applicationContext).getString("channel_selected", "ChannelNone");
            this.f = ChannelType.valueOf(string3 != null ? string3 : "ChannelNone");
            Intrinsics.checkNotNullParameter(applicationContext, "context");
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
            this.g = sharedPreferences.getInt("menu_id", Integer.MIN_VALUE);
            Intrinsics.checkNotNullParameter(applicationContext, "context");
            SharedPreferences sharedPreferences2 = applicationContext.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
            this.h = sharedPreferences2.getString("voice_mail_reason", null);
            Intrinsics.checkNotNullParameter(applicationContext, "context");
            SharedPreferences sharedPreferences3 = applicationContext.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences3, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
            this.i = sharedPreferences3.getString("deflection_type", null);
            Intrinsics.checkNotNullParameter(applicationContext, "context");
            SharedPreferences sharedPreferences4 = applicationContext.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences4, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
            this.j = sharedPreferences4.getString("email", null);
            Intrinsics.checkNotNullParameter(applicationContext, "context");
            SharedPreferences sharedPreferences5 = applicationContext.getSharedPreferences("co.ujet.android.preferences.psa.config", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences5, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
            this.k = sharedPreferences5.getBoolean("skip_enabled", false);
            this.l = PsaUtil.Companion.f(applicationContext);
        }
        FragmentActivity activity2 = getActivity();
        Configuration configurationA = Configuration.Companion.a();
        UjetContext ujetContextM0 = m0();
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        LocalRepository localRepository = LocalRepository.getInstance(applicationContext, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UploadRepository uploadRepositoryP = Injection.p(applicationContext);
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetCompany getCompany = new GetCompany(Injection.d(applicationContext));
        ApiManager apiManagerL0 = l0();
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetMenus getMenus = new GetMenus(Injection.k(applicationContext), Injection.i(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetMenuPath getMenuPath = new GetMenuPath(Injection.k(applicationContext), Injection.i(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        GetSelectedMenu getSelectedMenu = new GetSelectedMenu(Injection.k(applicationContext), Injection.i(applicationContext));
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        Context context = applicationContext;
        ChannelRouter channelRouter = new ChannelRouter(this, activity2, configurationA, ujetContextM0, localRepository, uploadRepositoryP, getCompany, apiManagerL0, useCaseHandlerD, getMenus, getMenuPath, getSelectedMenu, new ChooseLanguage(Injection.i(applicationContext)), Injection.e(applicationContext));
        Context activity3 = getActivity();
        if (activity3 == null) {
            activity3 = context;
        }
        Intrinsics.checkNotNullParameter(activity3, "context");
        Intrinsics.checkNotNullParameter(this, "fragment");
        BiometricsVerification biometricsVerification = new BiometricsVerification(activity3, this);
        UseCaseHandler useCaseHandlerD2 = Injection.d();
        Intrinsics.checkNotNullParameter(context, "context");
        GetAudibleMessages getAudibleMessages = new GetAudibleMessages(Injection.b(context), Injection.i(context));
        Intrinsics.checkNotNullParameter(context, "context");
        LocalRepository localRepository2 = LocalRepository.getInstance(context, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository2, "getInstance(context, provideConfiguration())");
        PsaPresenter psaPresenter = new PsaPresenter(this, biometricsVerification, useCaseHandlerD2, getAudibleMessages, localRepository2, Injection.p(context), this.l, this.k, channelRouter);
        this.e = psaPresenter;
        SmartActionManager.f = psaPresenter;
        psaPresenter.i.a(psaPresenter);
        AccessibilityUtil.INSTANCE.setBackButtonClicked(false);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_psa, viewGroup, false);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        UjetViewStyler.styleFragmentBackground(ujetStyleP0, viewInflate);
        FancyButton fancyButton = (FancyButton) viewInflate.findViewById(R.id.next_button);
        Intrinsics.checkNotNullExpressionValue(fancyButton, "onCreateView$lambda$7");
        ViewGroup.LayoutParams layoutParams = fancyButton.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_psa_next_button_bottom_margin);
        marginLayoutParams.setMarginEnd(getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_psa_next_button_end_margin));
        marginLayoutParams.setMarginStart(getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_psa_next_button_start_margin));
        fancyButton.setLayoutParams(marginLayoutParams);
        UjetViewStyler.stylePrimaryButton(p0(), fancyButton);
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PsaFragment.a(this.f$0, view);
            }
        });
        this.p = fancyButton;
        if (!this.k) {
            fancyButton.setEnabled(false);
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.title_view);
        UjetStyle ujetStyleP1 = p0();
        Intrinsics.checkNotNullExpressionValue(textView, "this");
        UjetViewStyler.overrideTypeface(ujetStyleP1, textView);
        UjetViewStyler.stylePrimaryText(p0(), textView);
        this.n = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.description);
        UjetStyle ujetStyleP2 = p0();
        Intrinsics.checkNotNullExpressionValue(textView2, "this");
        UjetViewStyler.overrideTypeface(ujetStyleP2, textView2);
        UjetViewStyler.styleSecondaryText(p0(), textView2);
        this.o = textView2;
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        Context context = viewInflate.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context)) {
            ScrollView scrollView = (ScrollView) viewInflate.findViewById(R.id.action_list_view);
            Intrinsics.checkNotNullExpressionValue(scrollView, "onCreateView$lambda$11");
            ViewGroup.LayoutParams layoutParams2 = scrollView.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.bottomMargin = getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_psa_scroll_view_bottom_margin);
            marginLayoutParams2.topMargin = getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_psa_scroll_view_top_margin);
            scrollView.setLayoutParams(marginLayoutParams2);
        }
        if (Degrees.a(Degrees.a(getContext()))) {
            RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.main_container);
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "handleLandscapeOrientation$lambda$13");
            ViewGroup.LayoutParams layoutParams3 = relativeLayout.getLayoutParams();
            if (layoutParams3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            int size = this.l.size() + (-2) >= 0 ? this.l.size() - 2 : 0;
            Context context2 = relativeLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            layoutParams3.height = relativeLayout.getResources().getDisplayMetrics().heightPixels + ((int) DesignUtil.dpToPx(context2, (size * 64) + 40));
            relativeLayout.setLayoutParams(layoutParams3);
            int paddingRight = viewInflate.getPaddingRight();
            Context context3 = relativeLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            int iDpToPx = paddingRight + ((int) DesignUtil.dpToPx(context3, 50));
            int paddingLeft = viewInflate.getPaddingLeft();
            Context context4 = relativeLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "context");
            relativeLayout.setPadding(paddingLeft + ((int) DesignUtil.dpToPx(context4, 50)), relativeLayout.getPaddingTop(), iDpToPx, relativeLayout.getPaddingBottom());
        }
        FragmentExtensionsKt.a(this, R.menu.ujet_menu_exit, new Function1<MenuItem, Unit>() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment.onCreateView.5
            public final Object invoke(Object obj) {
                MenuItem menuItem = (MenuItem) obj;
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                PsaFragment psaFragment = PsaFragment.this;
                String strValueOf = String.valueOf(menuItem.getTitle());
                int i = PsaFragment.r;
                psaFragment.K(strValueOf);
                return Unit.INSTANCE;
            }
        }, new Function1<Integer, Boolean>() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment.onCreateView.6
            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                int i = R.id.ujet_menu_item_exit;
                boolean z = false;
                if (iIntValue == i || iIntValue == 16908332) {
                    PsaFragment psaFragment = PsaFragment.this;
                    z = iIntValue == i;
                    int i2 = PsaFragment.r;
                    psaFragment.O(z);
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroy() {
        SmartActionManager.f = null;
        PsaPresenter psaPresenter = this.e;
        if (psaPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            psaPresenter = null;
        }
        psaPresenter.i.D.removeCallbacksAndMessages(null);
        this.m = null;
        AccessibilityUtil.INSTANCE.setPsaActionClicked(false);
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        super.onDestroy();
    }

    public final void onPause() {
        super.onPause();
        PsaPresenter psaPresenter = this.e;
        if (psaPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            psaPresenter = null;
        }
        ChannelRouter channelRouter = psaPresenter.i;
        Activity activity = channelRouter.b;
        if (activity != null) {
            channelRouter.s.b(activity);
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        String string = getString(R.string.ujet_common_support);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_common_support)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        L(upperCase);
        PsaPresenter psaPresenter = this.e;
        if (psaPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            psaPresenter = null;
        }
        psaPresenter.i.b();
        if (AccessibilityUtil.INSTANCE.isPsaActionClicked()) {
            View view = this.m;
            if (view != null) {
                view.requestFocus();
            }
            View view2 = this.m;
            if (view2 != null) {
                view2.sendAccessibilityEvent(8);
            }
        }
        q0();
    }

    public final void q0() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PsaFragment.a(this.f$0);
                }
            });
        }
    }

    @Override // co.ujet.android.clean.presentation.psa.PsaContract.View
    public final void s(boolean z) {
        View view = getView();
        FancyButton fancyButton = view != null ? (FancyButton) view.findViewById(R.id.next_button) : null;
        if (fancyButton == null) {
            return;
        }
        fancyButton.setEnabled(z);
    }

    public final void u(boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            PsaUtil.Companion.a(applicationContext);
            PsaPresenter psaPresenter = this.e;
            if (psaPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                psaPresenter = null;
            }
            psaPresenter.e.setOngoingPsa(false);
            psaPresenter.f.b(MediaFile.Status.Selected);
            psaPresenter.f.b(MediaFile.Status.Pending);
            SmartActionManager.b();
            if (z) {
                activity.finish();
            } else {
                AccessibilityUtil.INSTANCE.setBackButtonClicked(true);
                getParentFragmentManager().popBackStack();
            }
        }
    }

    public static final void a(final PsaFragment psaFragment) {
        Intrinsics.checkNotNullParameter(psaFragment, "this$0");
        FragmentActivity activity = psaFragment.getActivity();
        Toolbar toolbar = activity != null ? (Toolbar) activity.findViewById(R.id.toolbar) : null;
        if (toolbar == null) {
            return;
        }
        ActionMenuItemView actionMenuItemViewA = BaseFragment.a(toolbar, R.id.ujet_menu_item_exit);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, actionMenuItemViewA, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                View childAt;
                Intrinsics.checkNotNullParameter((View) obj, "it");
                LinearLayout linearLayout = this.a.q;
                if (linearLayout != null && (childAt = linearLayout.getChildAt(0)) != null) {
                    childAt.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment$handleKeyboardAccessibility$1$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                PsaFragment psaFragment2 = this.a;
                int i = PsaFragment.r;
                psaFragment2.O(true);
                return Boolean.TRUE;
            }
        }, null, null, 214, null);
        LinearLayout linearLayout = psaFragment.q;
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, linearLayout != null ? linearLayout.getChildAt(0) : null, null, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment$handleKeyboardAccessibility$1$3
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                View view = this.a.a;
                if (view != null) {
                    view.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, 238, null);
        AccessibilityUtil.setupKeyboardAccessibility$default(accessibilityUtil, psaFragment.a, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment$handleKeyboardAccessibility$1$4
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                View childAt;
                Intrinsics.checkNotNullParameter((View) obj, "it");
                LinearLayout linearLayout2 = this.a.q;
                if (linearLayout2 != null && (childAt = linearLayout2.getChildAt(0)) != null) {
                    childAt.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.psa.PsaFragment$handleKeyboardAccessibility$1$5
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                PsaFragment psaFragment2 = this.a;
                int i = PsaFragment.r;
                psaFragment2.O(false);
                return Boolean.TRUE;
            }
        }, null, null, 220, null);
    }

    public static final void a(PsaFragment psaFragment, View view) {
        Intrinsics.checkNotNullParameter(psaFragment, "this$0");
        PsaPresenter psaPresenter = psaFragment.e;
        if (psaPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            psaPresenter = null;
        }
        psaPresenter.e.setOngoingPsa(false);
        Lazy lazy = SmartActionManager.a;
        if (psaPresenter.h) {
            SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(VerificationPreSessionSmartAction.class, "clazz");
            HashMap map = SmartActionsFactory.b;
            Object obj = map.get(VerificationPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            if (!((VerificationPreSessionSmartAction) ((PreSessionSmartAction) obj)).getCompleted()) {
                SmartActionHelper.a("verification");
            }
            Intrinsics.checkNotNullParameter(PhotoPreSessionSmartAction.class, "clazz");
            Object obj2 = map.get(PhotoPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            if (!((PhotoPreSessionSmartAction) ((PreSessionSmartAction) obj2)).getCompleted()) {
                SmartActionHelper.a("photo");
            }
            Intrinsics.checkNotNullParameter(VideoPreSessionSmartAction.class, "clazz");
            Object obj3 = map.get(VideoPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            if (!((VideoPreSessionSmartAction) ((PreSessionSmartAction) obj3)).getCompleted()) {
                SmartActionHelper.a("video");
            }
            Intrinsics.checkNotNullParameter(TextPreSessionSmartAction.class, "clazz");
            Object obj4 = map.get(TextPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            if (!((TextPreSessionSmartAction) ((PreSessionSmartAction) obj4)).getCompleted()) {
                SmartActionHelper.a(MessagingConstants.ContentCard.UIKeys.TEXT);
            }
        }
        psaPresenter.i.g();
    }

    public static final void a(PsaFragment psaFragment, SmartActionType smartActionType, View view) {
        Intrinsics.checkNotNullParameter(psaFragment, "this$0");
        Intrinsics.checkNotNullParameter(smartActionType, "$smartActionType");
        psaFragment.m = view;
        PsaPresenter psaPresenter = psaFragment.e;
        ChannelType channelType = null;
        if (psaPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            psaPresenter = null;
        }
        ChannelType channelType2 = psaFragment.f;
        if (channelType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelType");
        } else {
            channelType = channelType2;
        }
        psaPresenter.getClass();
        Intrinsics.checkNotNullParameter(smartActionType, "selectedSmartActionType");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        SmartActionType smartActionType2 = SmartActionType.VERIFY;
        if (smartActionType == smartActionType2) {
            Lazy lazy = SmartActionManager.a;
            Intrinsics.checkNotNullParameter(smartActionType2, "smartActionType");
            if (((PreSessionSmartAction) CollectionsKt.first(SmartActionManager.a(CollectionsKt.listOf(smartActionType2)))).getCompleted()) {
                return;
            }
        }
        psaPresenter.a.a(psaPresenter.b, smartActionType, channelType == ChannelType.ChannelChat);
    }

    @Override // co.ujet.android.clean.presentation.psa.PsaContract.View
    public final void a(SmartActionType smartActionType, boolean z) {
        int i;
        String string;
        String str;
        CharSequence text;
        String string2;
        Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
        View view = getView();
        PsaPresenter psaPresenter = null;
        View viewFindViewById = view != null ? view.findViewById(R.id.smart_actions_container) : null;
        int iOrdinal = smartActionType.ordinal();
        if (iOrdinal == 0) {
            i = R.id.ujet_psa_photo_layout;
        } else if (iOrdinal == 9) {
            i = R.id.ujet_psa_verification_layout;
        } else if (iOrdinal == 5) {
            i = R.id.ujet_psa_screenshot_layout;
        } else if (iOrdinal == 6) {
            i = R.id.ujet_psa_text_layout;
        } else {
            if (iOrdinal != 7) {
                throw new IllegalArgumentException("Invalid smart action type: " + smartActionType);
            }
            i = R.id.ujet_psa_video_layout;
        }
        View viewFindViewById2 = viewFindViewById != null ? viewFindViewById.findViewById(i) : null;
        View viewFindViewById3 = viewFindViewById2 != null ? viewFindViewById2.findViewById(R.id.smart_action_completed) : null;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(z ? 0 : 4);
        }
        TextView textView = viewFindViewById2 != null ? (TextView) viewFindViewById2.findViewById(R.id.smart_action_name) : null;
        if (z) {
            if (textView == null || (text = textView.getText()) == null || (string2 = text.toString()) == null) {
                str = null;
            } else {
                str = string2 + getString(R.string.ujet_common_done);
            }
            if (textView != null) {
                textView.setContentDescription(str);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setFocusable(true);
            }
            if (viewFindViewById2 != null) {
                AccessibilityUtil.INSTANCE.updateAccessibilityAction(viewFindViewById2, true, null);
            }
        } else {
            if (this.k) {
                if (textView != null) {
                    CharSequence text2 = textView.getText();
                    string = text2 != null ? text2.toString() : null;
                    textView.setContentDescription(string);
                }
            } else if (textView != null) {
                CharSequence text3 = textView.getText();
                string = ((Object) text3) + ". " + getString(R.string.ujet_survey_required_text);
                textView.setContentDescription(string);
            }
            if (viewFindViewById2 != null) {
                AccessibilityUtil.INSTANCE.updateAccessibilityAction(viewFindViewById2, false, null);
            }
        }
        PsaPresenter psaPresenter2 = this.e;
        if (psaPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            psaPresenter = psaPresenter2;
        }
        psaPresenter.b(smartActionType, z);
    }

    @Override // co.ujet.android.clean.presentation.psa.PsaContract.View
    public final void a(BiometricsVerification biometricsVerification, SmartActionType smartActionType, boolean z) {
        Intrinsics.checkNotNullParameter(biometricsVerification, "biometricsVerification");
        Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
        if (isAdded()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
            SmartActionRouter.a(biometricsVerification, parentFragmentManager, smartActionType, z);
        }
    }

    @Override // co.ujet.android.clean.presentation.psa.PsaContract.View
    public final void a(String str, String str2) {
        View view = getView();
        TextView textView = view != null ? (TextView) view.findViewById(R.id.title_view) : null;
        if (textView != null) {
            if (str == null) {
                str = "Presession Smart Actions";
            }
            textView.setText(str);
        }
        View view2 = getView();
        TextView textView2 = view2 != null ? (TextView) view2.findViewById(R.id.description) : null;
        if (textView2 == null) {
            return;
        }
        if (str2 == null) {
            str2 = "Verify and send us necessary documents in advance while waiting.";
        }
        textView2.setText(str2);
    }
}
