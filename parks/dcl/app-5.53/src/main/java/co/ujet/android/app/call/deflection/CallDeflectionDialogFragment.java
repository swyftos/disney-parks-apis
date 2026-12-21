package co.ujet.android.app.call.deflection;

import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilder;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.data.model.CallDeflection;
import co.ujet.android.data.model.CallDeflectionType;
import co.ujet.android.extensions.BaseDialogeBuilderExtensionsKt;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/call/deflection/CallDeflectionDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/app/call/deflection/CallDeflectionContract$View;", "<init>", "()V", "ChannelItemViewHolder", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCallDeflectionDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallDeflectionDialogFragment.kt\nco/ujet/android/app/call/deflection/CallDeflectionDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n1#2:247\n*E\n"})
public final class CallDeflectionDialogFragment extends BaseDialogFragment implements CallDeflectionContract.View {
    public static final /* synthetic */ int q = 0;
    public CallDeflectionPresenter o;
    public final SparseArray p = new SparseArray();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/app/call/deflection/CallDeflectionDialogFragment$ChannelItemViewHolder;", "", "<init>", "()V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class ChannelItemViewHolder {
        public RelativeLayout a;
        public TextView b;
        public TextView c;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/call/deflection/CallDeflectionDialogFragment$Companion;", "", "", "ARGS_DEFLECT_MENU_ID", "Ljava/lang/String;", "ARGS_ENABLED_CALL_DEFLECTIONS", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public CallDeflectionDialogFragment() {
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        CallDeflectionPresenter callDeflectionPresenter = this.o;
        if (callDeflectionPresenter != null) {
            Injection.e(callDeflectionPresenter.a).a("over_capacity", "keep_waiting");
            if (callDeflectionPresenter.d.isActive()) {
                callDeflectionPresenter.d.a();
                callDeflectionPresenter.d.a(callDeflectionPresenter.b, CallDeflectionType.NONE, null);
            }
        }
    }

    @Override // co.ujet.android.app.call.deflection.CallDeflectionContract.View
    public final void a(int i, String str, String str2, final CallDeflectionType callDeflectionType) {
        TextView textView;
        RelativeLayout relativeLayout;
        Intrinsics.checkNotNullParameter(callDeflectionType, "deflectionType");
        ChannelItemViewHolder channelItemViewHolder = (ChannelItemViewHolder) this.p.get(i);
        if (channelItemViewHolder != null && (relativeLayout = channelItemViewHolder.a) != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.deflection.CallDeflectionDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CallDeflectionDialogFragment.a(this.f$0, callDeflectionType, view);
                }
            });
        }
        RelativeLayout relativeLayout2 = channelItemViewHolder != null ? channelItemViewHolder.a : null;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(0);
        }
        if (str == null || str.length() == 0) {
            TextView textView2 = channelItemViewHolder != null ? channelItemViewHolder.b : null;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            TextView textView3 = channelItemViewHolder != null ? channelItemViewHolder.b : null;
            if (textView3 != null) {
                textView3.setText(str);
            }
            TextView textView4 = channelItemViewHolder != null ? channelItemViewHolder.b : null;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        }
        if (str2 == null || str2.length() == 0) {
            textView = channelItemViewHolder != null ? channelItemViewHolder.c : null;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView5 = channelItemViewHolder != null ? channelItemViewHolder.c : null;
        if (textView5 != null) {
            textView5.setText(str2);
        }
        textView = channelItemViewHolder != null ? channelItemViewHolder.c : null;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        Parcelable parcelable;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        Unit unit = null;
        Context applicationContext = activity != null ? activity.getApplicationContext() : null;
        if (applicationContext == null) {
            return;
        }
        Bundle arguments = getArguments();
        int i = Integer.MIN_VALUE;
        if (arguments != null) {
            i = arguments.getInt("args_menu_id", Integer.MIN_VALUE);
            parcelable = arguments.getParcelable("args_deflections");
            unit = Unit.INSTANCE;
        } else {
            parcelable = null;
        }
        if (unit != null) {
            this.o = new CallDeflectionPresenter(applicationContext, i, (CallDeflection) parcelable, this);
        } else {
            Logger.f("CallDeflectionDialogFragment must have an argument", new Object[0]);
            dismiss();
        }
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_call_deflection;
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_call_delay_deflection_title);
        dialogBuilderImpl.g = 17;
        DialogBuilder dialogBuilderA = dialogBuilderImpl.a(false);
        dialogBuilderA.h = false;
        Dialog dialogA = BaseDialogeBuilderExtensionsKt.a(dialogBuilderA, getContext()).a();
        TextView textView = (TextView) dialogA.findViewById(R.id.description);
        UjetStyle ujetStyleO = O();
        Intrinsics.checkNotNullExpressionValue(textView, "this");
        UjetViewStyler.overrideTypeface(ujetStyleO, textView);
        UjetViewStyler.styleSecondaryText(O(), textView);
        a(dialogA, R.id.channel_email, R.drawable.ujet_ic_email);
        a(dialogA, R.id.channel_scheduled_call, R.drawable.ujet_ic_scheduled);
        a(dialogA, R.id.channel_phone, R.drawable.ujet_ic_call_now);
        a(dialogA, R.id.channel_voicemail, R.drawable.ujet_ic_voicemail);
        a(dialogA);
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p.clear();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        CallDeflectionPresenter callDeflectionPresenter = this.o;
        if (callDeflectionPresenter != null) {
            callDeflectionPresenter.a();
        }
    }

    public static final void a(CallDeflectionDialogFragment callDeflectionDialogFragment, CallDeflectionType callDeflectionType, View view) {
        Intrinsics.checkNotNullParameter(callDeflectionDialogFragment, "this$0");
        Intrinsics.checkNotNullParameter(callDeflectionType, "$deflectionType");
        CallDeflectionPresenter callDeflectionPresenter = callDeflectionDialogFragment.o;
        if (callDeflectionPresenter != null) {
            Intrinsics.checkNotNullParameter(callDeflectionType, "callDeflectionType");
            String phoneNumber = null;
            if (callDeflectionType == CallDeflectionType.PHONE) {
                CallDeflection callDeflection = callDeflectionPresenter.c;
                if (callDeflection != null) {
                    phoneNumber = callDeflection.getPhoneNumber();
                }
            } else if (callDeflectionType == CallDeflectionType.VOICEMAIL) {
                phoneNumber = "over_capacity_deflection";
            }
            if (callDeflectionPresenter.d.isActive()) {
                callDeflectionPresenter.d.a();
                callDeflectionPresenter.d.a(callDeflectionPresenter.b, callDeflectionType, phoneNumber);
            }
        }
    }

    @Override // co.ujet.android.app.call.deflection.CallDeflectionContract.View
    public final void a(int i, CallDeflectionType callDeflectionType, String str) {
        Intrinsics.checkNotNullParameter(callDeflectionType, "type");
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("args_request_key", null) : null;
        Bundle arguments2 = getArguments();
        Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to("deflection_menu", Integer.valueOf(i)), TuplesKt.to("deflection_type", callDeflectionType.name()), TuplesKt.to("deflection_data", str), TuplesKt.to("request_code", Integer.valueOf(arguments2 != null ? arguments2.getInt("args_request_code", Integer.MIN_VALUE) : Integer.MIN_VALUE)), TuplesKt.to("result_code", -1)});
        if (string != null) {
            getParentFragmentManager().setFragmentResult(string, bundleBundleOf);
        }
    }

    public final void a(Dialog dialog, int i, int i2) {
        FragmentActivity activity;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && isAdded()) {
            RelativeLayout relativeLayout = (RelativeLayout) dialog.findViewById(i);
            relativeLayout.setVisibility(8);
            int primaryBackgroundColor = O().getPrimaryBackgroundColor();
            int colorPrimary = O().getColorPrimary();
            int dimensionPixelSize = getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_channel_button_stroke);
            FragmentActivity activity3 = getActivity();
            float fDpToPx = activity3 != null ? (int) DesignUtil.dpToPx((Context) activity3, O().getButtonRadius()) : 0;
            relativeLayout.setBackground(DesignUtil.getStateListDrawable(DesignUtil.createRoundedRectangleDrawable(primaryBackgroundColor, colorPrimary, dimensionPixelSize, fDpToPx), DesignUtil.createRoundedRectangleDrawable(colorPrimary, colorPrimary, dimensionPixelSize, fDpToPx)));
            Context context = getContext();
            if (context == null) {
                return;
            }
            Drawable drawable = ContextCompat.getDrawable(context, i2);
            ImageView imageView = (ImageView) relativeLayout.findViewById(R.id.channel_icon);
            Drawable drawable2 = null;
            drawable2 = null;
            drawable2 = null;
            if (drawable != null && (activity = getActivity()) != null && isAdded()) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                Drawable drawableNewDrawable = constantState != null ? constantState.newDrawable() : null;
                Drawable.ConstantState constantState2 = drawable.getConstantState();
                Drawable drawableNewDrawable2 = constantState2 != null ? constantState2.newDrawable() : null;
                if (drawableNewDrawable2 != null) {
                    drawableNewDrawable2.setColorFilter(new PorterDuffColorFilter(DesignUtil.getColor(activity, co.ujet.android.ui.R.color.ujet_white), PorterDuff.Mode.SRC_ATOP));
                }
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, drawableNewDrawable2);
                stateListDrawable.addState(new int[]{android.R.attr.state_focused}, drawableNewDrawable2);
                stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, drawableNewDrawable);
                drawable2 = stateListDrawable;
            }
            imageView.setImageDrawable(drawable2);
            ChannelItemViewHolder channelItemViewHolder = new ChannelItemViewHolder();
            channelItemViewHolder.a = relativeLayout;
            TextView textView = (TextView) relativeLayout.findViewById(R.id.channel_name);
            channelItemViewHolder.b = textView;
            if (textView != null) {
                int colorPrimary2 = O().getColorPrimary();
                Context applicationContext = activity2.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
                textView.setTextColor(DesignUtil.getColorStateList(colorPrimary2, DesignUtil.getColor(applicationContext, co.ujet.android.ui.R.color.ujet_white)));
            }
            TextView textView2 = (TextView) relativeLayout.findViewById(R.id.channel_description);
            channelItemViewHolder.c = textView2;
            if (textView2 != null) {
                int textTertiaryColor = O().getTextTertiaryColor();
                Context applicationContext2 = activity2.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "activity.applicationContext");
                textView2.setTextColor(DesignUtil.getColorStateList(textTertiaryColor, DesignUtil.getColor(applicationContext2, co.ujet.android.ui.R.color.ujet_white)));
            }
            this.p.put(i, channelItemViewHolder);
        }
    }

    public final void a(Dialog dialog) {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            FrameLayout frameLayout = (FrameLayout) dialog.findViewById(R.id.stay_on_hold);
            int primaryBackgroundColor = O().getPrimaryBackgroundColor();
            int colorPrimary = O().getColorPrimary();
            int dimensionPixelSize = getResources().getDimensionPixelSize(co.ujet.android.ui.R.dimen.ujet_channel_button_stroke);
            FragmentActivity activity2 = getActivity();
            float fDpToPx = activity2 != null ? (int) DesignUtil.dpToPx((Context) activity2, O().getButtonRadius()) : 0;
            frameLayout.setBackground(DesignUtil.getStateListDrawable(DesignUtil.createRoundedRectangleDrawable(primaryBackgroundColor, colorPrimary, dimensionPixelSize, fDpToPx), DesignUtil.createRoundedRectangleDrawable(colorPrimary, colorPrimary, dimensionPixelSize, fDpToPx)));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.call.deflection.CallDeflectionDialogFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CallDeflectionDialogFragment.a(this.f$0, view);
                }
            });
            TextView textView = (TextView) frameLayout.findViewById(R.id.channel_name);
            int colorPrimary2 = O().getColorPrimary();
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
            textView.setTextColor(DesignUtil.getColorStateList(colorPrimary2, DesignUtil.getColor(applicationContext, co.ujet.android.ui.R.color.ujet_white)));
        }
    }

    public static final void a(CallDeflectionDialogFragment callDeflectionDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(callDeflectionDialogFragment, "this$0");
        CallDeflectionPresenter callDeflectionPresenter = callDeflectionDialogFragment.o;
        if (callDeflectionPresenter != null) {
            Injection.e(callDeflectionPresenter.a).a("over_capacity", "keep_waiting");
            if (callDeflectionPresenter.d.isActive()) {
                callDeflectionPresenter.d.a();
                callDeflectionPresenter.d.a(callDeflectionPresenter.b, CallDeflectionType.NONE, null);
            }
        }
    }
}
