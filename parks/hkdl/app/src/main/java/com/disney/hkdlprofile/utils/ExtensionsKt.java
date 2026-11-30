package com.disney.hkdlprofile.utils;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import com.disney.hkdlprofile.network.apiModels.BaseResponse;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.support.widget.Loader;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.Status;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.moshi.JsonAdapter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\u000e\u001a\u00020\b*\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\"\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0016\u0018\u0001*\u00020\u0000*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00190\u000b¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010 \u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00190\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u001e¢\u0006\u0004\b \u0010!\u001a\u0019\u0010%\u001a\u00020\u0001*\u00020\"2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&\u001a!\u0010)\u001a\u00020#*\u00020\"2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190'¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010,*\u00020+¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"Landroid/view/View;", "", "focusAndShowKeyboard", "(Landroid/view/View;)V", "hideKeyboard", "Landroid/widget/TextView;", "setAutoBold", "(Landroid/widget/TextView;)V", "Landroid/text/Spannable;", "", "text", "", "", "spans", "modify", "(Landroid/text/Spannable;Ljava/lang/String;Ljava/util/List;)Landroid/text/Spannable;", "Landroid/app/Activity;", "Lcom/disney/wdpro/support/widget/Loader;", "findLoader", "(Landroid/app/Activity;)Lcom/disney/wdpro/support/widget/Loader;", "allViews", "(Landroid/view/View;)Ljava/util/List;", "T", "firstChildOrNull", "(Landroid/view/View;)Landroid/view/View;", "Landroid/widget/EditText;", "clearInput", "(Ljava/util/List;)V", "Landroidx/fragment/app/r;", "activity", "Lkotlin/Function1;", "onEnterSixPins", "applyPinsHandling", "(Ljava/util/List;Landroidx/fragment/app/r;Lkotlin/jvm/functions/Function1;)V", "Landroidx/fragment/app/Fragment;", "Landroid/content/BroadcastReceiver;", "receiver", "registerSMSReceiver", "(Landroidx/fragment/app/Fragment;Landroid/content/BroadcastReceiver;)V", "Lkotlin/Function0;", "editText", "createSMSReceiverOnStart", "(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function0;)Landroid/content/BroadcastReceiver;", "Lokhttp3/ResponseBody;", "Lcom/disney/hkdlprofile/network/apiModels/BaseResponse;", "getErrorResponse", "(Lokhttp3/ResponseBody;)Lcom/disney/hkdlprofile/network/apiModels/BaseResponse;", "hkdlprofile_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\ncom/disney/hkdlprofile/utils/ExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,259:1\n127#1:263\n1#2:260\n1869#3,2:261\n808#3,11:264\n1563#3:275\n1634#3,3:276\n808#3,11:279\n1869#3,2:290\n48#4,19:292\n84#4,3:311\n39#4:314\n55#4,12:315\n84#4,3:327\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\ncom/disney/hkdlprofile/utils/ExtensionsKt\n*L\n114#1:263\n103#1:261,2\n114#1:264,11\n119#1:275\n119#1:276,3\n127#1:279,11\n130#1:290,2\n144#1:292,19\n144#1:311,3\n188#1:314\n188#1:315,12\n188#1:327,3\n*E\n"})
public final class ExtensionsKt {

    /* JADX INFO: renamed from: com.disney.hkdlprofile.utils.ExtensionsKt$createSMSReceiverOnStart$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/disney/hkdlprofile/utils/ExtensionsKt$createSMSReceiverOnStart$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 extends BroadcastReceiver {
        final /* synthetic */ g.b<Intent> $launcher;
        final /* synthetic */ Fragment $this_createSMSReceiverOnStart;

        AnonymousClass1(Fragment fragment, g.b<Intent> bVar) {
            this.$this_createSMSReceiverOnStart = fragment;
            this.$launcher = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle extras;
            final Intent intent2;
            androidx.fragment.app.r activity;
            if (intent == null || (extras = intent.getExtras()) == null) {
                return;
            }
            Object obj = extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
            Status status = obj instanceof Status ? (Status) obj : null;
            if (status == null || status.getStatusCode() != 0 || (intent2 = (Intent) extras.getParcelable("com.google.android.gms.auth.api.phone.EXTRA_CONSENT_INTENT")) == null || (activity = this.$this_createSMSReceiverOnStart.getActivity()) == null) {
                return;
            }
            final g.b<Intent> bVar = this.$launcher;
            activity.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.r
                @Override // java.lang.Runnable
                public final void run() {
                    bVar.a(intent2);
                }
            });
        }
    }

    public static final List<View> allViews(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        List<View> listMutableListOf = CollectionsKt.mutableListOf(new View[]{view});
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            IntRange intRangeUntil = RangesKt.until(0, viewGroup.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            IntIterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                View childAt = viewGroup.getChildAt(it.nextInt());
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                arrayList.add(Boolean.valueOf(listMutableListOf.addAll(allViews(childAt))));
            }
        }
        return listMutableListOf;
    }

    public static final void applyPinsHandling(final List<? extends EditText> list, androidx.fragment.app.r rVar, final Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(function1, "onEnterSixPins");
        int size = list.size();
        for (final int i = 0; i < size; i++) {
            list.get(i).addTextChangedListener(new TextWatcher() { // from class: com.disney.hkdlprofile.utils.ExtensionsKt$applyPinsHandling$$inlined$doAfterTextChanged$1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    if (s == null || s.length() <= 0 || i >= list.size() - 1) {
                        return;
                    }
                    ((EditText) list.get(i + 1)).requestFocus();
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }
            });
            list.get(i).setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.hkdlprofile.utils.o
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    return ExtensionsKt.applyPinsHandling$lambda$1(i, list, view, i2, keyEvent);
                }
            });
            list.get(i).addTextChangedListener(new TextWatcher() { // from class: com.disney.hkdlprofile.utils.ExtensionsKt.applyPinsHandling.3
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (p0.length() >= 2) {
                        String string = p0.toString();
                        int i2 = 0;
                        for (Object obj : list) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            EditText editText = (EditText) obj;
                            editText.getText().clear();
                            editText.append(StringsKt.take(StringsKt.drop(string, i2), 1));
                            i2 = i3;
                        }
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                }
            });
        }
        final EditText editText = (EditText) CollectionsKt.lastOrNull(list);
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.hkdlprofile.utils.ExtensionsKt$applyPinsHandling$lambda$2$$inlined$doOnTextChanged$1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                    String strJoinToString$default = CollectionsKt.joinToString$default(list, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<EditText, CharSequence>() { // from class: com.disney.hkdlprofile.utils.ExtensionsKt$applyPinsHandling$4$1$otp$1
                        public final CharSequence invoke(EditText editText2) {
                            Intrinsics.checkNotNullParameter(editText2, "it");
                            return editText2.getText().toString();
                        }
                    }, 30, (Object) null);
                    if (strJoinToString$default.length() == 6) {
                        LogInstrumentation.d("OTP", "OTP is -> " + strJoinToString$default);
                        ExtensionsKt.hideKeyboard(editText);
                        function1.invoke(strJoinToString$default);
                    }
                }
            });
        }
        SmsRetriever.getClient(rVar).startSmsUserConsent((String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean applyPinsHandling$lambda$1(int i, List list, View view, int i2, KeyEvent keyEvent) {
        if (i2 != 67) {
            return false;
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.EditText");
        EditText editText = (EditText) view;
        Editable text = editText.getText();
        if (text == null || text.length() != 0) {
            Editable text2 = editText.getText();
            if (text2 != null) {
                text2.clear();
            }
        } else if (i > 0) {
            ((EditText) list.get(i - 1)).requestFocus();
        }
        return true;
    }

    public static final void clearInput(List<? extends EditText> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((EditText) it.next()).setText("");
        }
        EditText editText = (EditText) CollectionsKt.firstOrNull(list);
        if (editText != null) {
            editText.requestFocus();
            hideKeyboard(editText);
        }
    }

    public static final BroadcastReceiver createSMSReceiverOnStart(final Fragment fragment, final Function0<? extends EditText> function0) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(function0, "editText");
        g.b bVarRegisterForActivityResult = fragment.registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.hkdlprofile.utils.p
            public final void a(Object obj) {
                ExtensionsKt.createSMSReceiverOnStart$lambda$0(fragment, function0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarRegisterForActivityResult, "registerForActivityResult(...)");
        return new AnonymousClass1(fragment, bVarRegisterForActivityResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createSMSReceiverOnStart$lambda$0(Fragment fragment, final Function0 function0, ActivityResult activityResult) {
        Intent intentA;
        String stringExtra;
        MatchResult matchResultFind$default;
        final String value;
        androidx.fragment.app.r activity;
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (activityResult.b() != -1 || (intentA = activityResult.a()) == null || (stringExtra = intentA.getStringExtra("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE")) == null || (matchResultFind$default = Regex.find$default(new Regex("[0-9]{6}"), stringExtra, 0, 2, (Object) null)) == null || (value = matchResultFind$default.getValue()) == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.disney.hkdlprofile.utils.n
            @Override // java.lang.Runnable
            public final void run() {
                ExtensionsKt.createSMSReceiverOnStart$lambda$0$0(function0, value);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createSMSReceiverOnStart$lambda$0$0(Function0 function0, String str) {
        EditText editText = (EditText) function0.invoke();
        if (editText != null) {
            editText.setText(str);
        }
    }

    public static final Loader findLoader(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        List<View> listAllViews = allViews(decorView);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listAllViews) {
            if (obj instanceof Loader) {
                arrayList.add(obj);
            }
        }
        return (View) CollectionsKt.firstOrNull(arrayList);
    }

    public static final /* synthetic */ <T extends View> T firstChildOrNull(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        List<View> listAllViews = allViews(view);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listAllViews) {
            Intrinsics.reifiedOperationMarker(3, "T");
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return (T) CollectionsKt.firstOrNull(arrayList);
    }

    public static final void focusAndShowKeyboard(final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.requestFocus();
        if (view.hasWindowFocus()) {
            focusAndShowKeyboard$showTheKeyboardNow(view);
        } else {
            view.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.disney.hkdlprofile.utils.ExtensionsKt.focusAndShowKeyboard.1
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public void onWindowFocusChanged(boolean hasFocus) {
                    if (hasFocus) {
                        ExtensionsKt.focusAndShowKeyboard$showTheKeyboardNow(view);
                        view.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void focusAndShowKeyboard$showTheKeyboardNow(final View view) {
        if (view.isFocused()) {
            view.post(new Runnable() { // from class: com.disney.hkdlprofile.utils.q
                @Override // java.lang.Runnable
                public final void run() {
                    ExtensionsKt.focusAndShowKeyboard$showTheKeyboardNow$lambda$0(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void focusAndShowKeyboard$showTheKeyboardNow$lambda$0(View view) {
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(view, 1);
    }

    public static final BaseResponse<Object> getErrorResponse(ResponseBody responseBody) {
        Intrinsics.checkNotNullParameter(responseBody, "<this>");
        BufferedSource bufferedSourceSource = responseBody.source();
        JsonAdapter jsonAdapterD = new com.squareup.moshi.q.b().a(new com.squareup.moshi.kotlin.reflect.a()).e().d(com.squareup.moshi.s.j(BaseResponse.class, new Type[]{Object.class}));
        Intrinsics.checkNotNullExpressionValue(jsonAdapterD, "adapter(...)");
        return (BaseResponse) jsonAdapterD.fromJson(bufferedSourceSource);
    }

    public static final void hideKeyboard(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static final Spannable modify(Spannable spannable, String str, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(spannable, "<this>");
        Intrinsics.checkNotNullParameter(list, "spans");
        if (str == null) {
            return spannable;
        }
        SpannableString spannableString = new SpannableString(spannable);
        int length = 0;
        while (true) {
            String str2 = str;
            int iIndexOf$default = StringsKt.indexOf$default(spannable.toString(), str2, length, false, 4, (Object) null);
            if (iIndexOf$default < 0) {
                return spannableString;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                spannableString.setSpan(it.next(), iIndexOf$default, str2.length() + iIndexOf$default, 33);
            }
            length = iIndexOf$default + str2.length();
            str = str2;
        }
    }

    public static final void registerSMSReceiver(Fragment fragment, BroadcastReceiver broadcastReceiver) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(broadcastReceiver, "receiver");
        androidx.fragment.app.r activity = fragment.getActivity();
        if (activity != null) {
            activity.registerReceiver(broadcastReceiver, new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"), "com.google.android.gms.auth.api.phone.permission.SEND", null);
        }
    }

    public static final void setAutoBold(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        String locale = HKDLProfileUtils.getLocale();
        Intrinsics.checkNotNullExpressionValue(locale, "getLocale(...)");
        if (locale.length() == 0) {
            textView.setTypeface(textView.getTypeface(), 0);
        } else {
            textView.setTypeface(textView.getTypeface(), 1);
        }
    }
}
