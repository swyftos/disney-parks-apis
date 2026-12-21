package co.ujet.android.app.call.deflection;

import android.content.Context;
import co.ujet.android.R;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.data.model.CallDeflection;
import co.ujet.android.data.model.CallDeflectionType;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/deflection/CallDeflectionPresenter;", "Lco/ujet/android/app/call/deflection/CallDeflectionContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallDeflectionPresenter implements CallDeflectionContract.Presenter {
    public final Context a;
    public final int b;
    public final CallDeflection c;
    public final CallDeflectionContract.View d;

    public CallDeflectionPresenter(Context context, int i, CallDeflection callDeflection, CallDeflectionContract.View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = context;
        this.b = i;
        this.c = callDeflection;
        this.d = view;
    }

    public final void a() {
        if (this.b == 0 && this.d.isActive()) {
            this.d.a();
        }
        if (this.d.isActive()) {
            CallDeflection callDeflection = this.c;
            if (callDeflection != null && callDeflection.isEmailEnabled()) {
                CallDeflectionContract.View view = this.d;
                int i = R.id.channel_email;
                String string = this.a.getString(R.string.ujet_channel_menu_email);
                Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri….ujet_channel_menu_email)");
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String upperCase = string.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                view.a(i, upperCase, null, CallDeflectionType.EMAIL);
            }
            CallDeflection callDeflection2 = this.c;
            if (callDeflection2 != null && callDeflection2.isPhoneEnabled()) {
                CallDeflectionContract.View view2 = this.d;
                int i2 = R.id.channel_phone;
                String string2 = this.a.getString(R.string.ujet_channel_menu_instant_call);
                Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…hannel_menu_instant_call)");
                Locale locale2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
                String upperCase2 = string2.toUpperCase(locale2);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                view2.a(i2, upperCase2, null, CallDeflectionType.PHONE);
            }
            CallDeflection callDeflection3 = this.c;
            if (callDeflection3 != null && callDeflection3.isVoicemailEnabled()) {
                CallDeflectionContract.View view3 = this.d;
                int i3 = R.id.channel_voicemail;
                String string3 = this.a.getString(R.string.ujet_channel_menu_voicemail);
                Intrinsics.checkNotNullExpressionValue(string3, "context.getString(R.stri…t_channel_menu_voicemail)");
                Locale locale3 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale3, "ROOT");
                String upperCase3 = string3.toUpperCase(locale3);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                view3.a(i3, upperCase3, null, CallDeflectionType.VOICEMAIL);
            }
            CallDeflection callDeflection4 = this.c;
            if (callDeflection4 != null && callDeflection4.isScheduledCallEnabled()) {
                CallDeflectionContract.View view4 = this.d;
                int i4 = R.id.channel_scheduled_call;
                String string4 = this.a.getString(R.string.ujet_channel_menu_scheduled_call);
                Intrinsics.checkNotNullExpressionValue(string4, "context.getString(R.stri…nnel_menu_scheduled_call)");
                Locale locale4 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale4, "ROOT");
                String upperCase4 = string4.toUpperCase(locale4);
                Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                view4.a(i4, upperCase4, this.a.getString(R.string.ujet_channel_menu_scheduled_call_subtitle), CallDeflectionType.SCHEDULED_CALL);
            }
        }
        ApplicationUtil.f(this.a);
    }
}
