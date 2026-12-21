package com.disney.cruise.disneycruise.adapters.delegates;

import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.LinkStateroomHeaderRM;
import com.disney.cruise.disneycruise.utils.DateInputMask;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LinkStateroomHeaderDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b+\u0018\u0000 92\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003:;9B7\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u0007\u0010\u001f\"\u0004\b \u0010!R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00101\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001e\u001a\u0004\b1\u0010\u001f\"\u0004\b2\u0010!R\"\u00103\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001e\u001a\u0004\b3\u0010\u001f\"\u0004\b4\u0010!R\"\u00105\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u001e\u001a\u0004\b5\u0010\u001f\"\u0004\b6\u0010!R\"\u00107\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001e\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u0010!¨\u0006<"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder;", "Lcom/disney/cruise/disneycruise/adapters/LinkStateroomHeaderRM;", "Ljava/util/Calendar;", "defaultDate", "", "isShipSpecificWiFiEnabled", "", "voyageStatusShipName", "Lkotlin/Function0;", "", "onChangeNetworkCallback", "Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$OnInteractionListener;", "listener", "<init>", "(Ljava/util/Calendar;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$OnInteractionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder;", "holder", "linkStateroomHeaderRM", "onBindViewHolder", "(Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder;Lcom/disney/cruise/disneycruise/adapters/LinkStateroomHeaderRM;)V", "Ljava/util/Calendar;", "getDefaultDate", "()Ljava/util/Calendar;", "setDefaultDate", "(Ljava/util/Calendar;)V", "Z", "()Z", "setShipSpecificWiFiEnabled", "(Z)V", "Ljava/lang/String;", "getVoyageStatusShipName", "()Ljava/lang/String;", "setVoyageStatusShipName", "(Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function0;", "getOnChangeNetworkCallback", "()Lkotlin/jvm/functions/Function0;", "setOnChangeNetworkCallback", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$OnInteractionListener;", "getListener", "()Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$OnInteractionListener;", "setListener", "(Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$OnInteractionListener;)V", "isFirstNameValidated", "setFirstNameValidated", "isLastNameValidated", "setLastNameValidated", "isBirthdateValidated", "setBirthdateValidated", "isStateroomNumberValidated", "setStateroomNumberValidated", "Companion", "OnInteractionListener", "ViewHolder", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LinkStateroomHeaderDelegate implements DelegateAdapter<ViewHolder, LinkStateroomHeaderRM> {
    private Calendar defaultDate;
    private boolean isBirthdateValidated;
    private boolean isFirstNameValidated;
    private boolean isLastNameValidated;
    private boolean isShipSpecificWiFiEnabled;
    private boolean isStateroomNumberValidated;
    private OnInteractionListener listener;
    private Function0<Unit> onChangeNetworkCallback;
    private String voyageStatusShipName;

    /* JADX INFO: compiled from: LinkStateroomHeaderDelegate.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J(\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0014\u0010\u000f\u001a\u00020\u00032\n\u0010\u0010\u001a\u00060\u0011j\u0002`\u0012H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$OnInteractionListener;", "", "onBirthDateSet", "", "birthDate", "Ljava/util/Calendar;", "onFormFieldSelected", "onFormStateChanged", "firstName", "", "lastName", "stateroom", "", "completed", "", "onHandledException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnInteractionListener {
        void onBirthDateSet(Calendar birthDate);

        void onFormFieldSelected();

        void onFormStateChanged(String firstName, String lastName, long stateroom, boolean completed);

        void onHandledException(Exception e);
    }

    public LinkStateroomHeaderDelegate(Calendar calendar, boolean z, String str, Function0<Unit> function0, OnInteractionListener onInteractionListener) {
        Intrinsics.checkNotNullParameter(str, "voyageStatusShipName");
        Intrinsics.checkNotNullParameter(function0, "onChangeNetworkCallback");
        Intrinsics.checkNotNullParameter(onInteractionListener, "listener");
        this.defaultDate = calendar;
        this.isShipSpecificWiFiEnabled = z;
        this.voyageStatusShipName = str;
        this.onChangeNetworkCallback = function0;
        this.listener = onInteractionListener;
    }

    /* JADX INFO: renamed from: isShipSpecificWiFiEnabled, reason: from getter */
    public final boolean getIsShipSpecificWiFiEnabled() {
        return this.isShipSpecificWiFiEnabled;
    }

    public final String getVoyageStatusShipName() {
        return this.voyageStatusShipName;
    }

    public final Function0<Unit> getOnChangeNetworkCallback() {
        return this.onChangeNetworkCallback;
    }

    public final OnInteractionListener getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: isFirstNameValidated, reason: from getter */
    public final boolean getIsFirstNameValidated() {
        return this.isFirstNameValidated;
    }

    public final void setFirstNameValidated(boolean z) {
        this.isFirstNameValidated = z;
    }

    /* JADX INFO: renamed from: isLastNameValidated, reason: from getter */
    public final boolean getIsLastNameValidated() {
        return this.isLastNameValidated;
    }

    public final void setLastNameValidated(boolean z) {
        this.isLastNameValidated = z;
    }

    /* JADX INFO: renamed from: isBirthdateValidated, reason: from getter */
    public final boolean getIsBirthdateValidated() {
        return this.isBirthdateValidated;
    }

    public final void setBirthdateValidated(boolean z) {
        this.isBirthdateValidated = z;
    }

    /* JADX INFO: renamed from: isStateroomNumberValidated, reason: from getter */
    public final boolean getIsStateroomNumberValidated() {
        return this.isStateroomNumberValidated;
    }

    public final void setStateroomNumberValidated(boolean z) {
        this.isStateroomNumberValidated = z;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, LinkStateroomHeaderRM linkStateroomHeaderRM) {
        if (holder != null) {
            holder.bind(linkStateroomHeaderRM != null ? linkStateroomHeaderRM.getBirthDate() : null, linkStateroomHeaderRM != null ? linkStateroomHeaderRM.getAtHomeToOnboardLoginData() : null);
        }
    }

    /* JADX INFO: compiled from: LinkStateroomHeaderDelegate.kt */
    @Metadata(d1 = {"\u0000\u0095\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0003.14\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!J\u0018\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u0007H\u0002J\u0018\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u0018H\u0002J\u0018\u0010(\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u0018H\u0002J\u001a\u00106\u001a\u0014\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020907H\u0002J\u0014\u0010:\u001a\u00020;*\u00020\u000e2\u0006\u0010'\u001a\u00020\u0018H\u0002J\u0014\u0010<\u001a\u00020;*\u00020\u000e2\u0006\u0010'\u001a\u00020\u0018H\u0002J\u0018\u0010=\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u000208H\u0002J\u0010\u0010@\u001a\u0002082\u0006\u0010A\u001a\u000208H\u0002J8\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u0002082\u0006\u0010E\u001a\u0002082\u0006\u0010?\u001a\u0002082\b\b\u0001\u0010F\u001a\u00020\u00072\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001d0HH\u0002J\b\u0010I\u001a\u00020\u001dH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/R\u0010\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0004\n\u0002\u00102R\u0010\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0004\n\u0002\u00105¨\u0006J"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate;Landroid/view/ViewGroup;)V", "STATEROOM_MIN_LENGTH", "", "STATEROOM_MAX_LENGTH", "shipSpecificNetworkLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "shipSpecificNetworkText", "Landroid/widget/TextView;", "firstNameInputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "lastNameInputLayout", "stateroomNumberInputLayout", "birthDateInputLayout", "firstNameEditText", "Lcom/google/android/material/textfield/TextInputEditText;", "lastNameEditText", "stateroomNumberEditText", "birthDateEditText", "firstNameErrorLayout", "Landroid/widget/LinearLayout;", "lastNameErrorLayout", "stateroomNumberErrorLayout", "dateOfBirthErrorLayout", "bind", "", "birthDate", "Ljava/util/Calendar;", "atHomeToOnboardLoginData", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "setDefaultHintTextColor", "inputLayout", "color", "setErrorState", "textInputLayout", "errorLayout", "setValidState", "onTouchListener", "Landroid/view/View$OnTouchListener;", "onFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "firstNameTextWatcher", "com/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder$firstNameTextWatcher$1", "Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder$firstNameTextWatcher$1;", "lastNameTextWatcher", "com/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder$lastNameTextWatcher$1", "Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder$lastNameTextWatcher$1;", "stateroomNumberTextWatcher", "com/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder$stateroomNumberTextWatcher$1", "Lcom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder$stateroomNumberTextWatcher$1;", "extractInputs", "Lkotlin/Triple;", "", "", "emptyValidator", "", "minMaxValidator", "bindShipSpecificWifi", "isShipSpecificWiFiEnabled", "voyageStatusShipName", "buildShipNetworkDescription", "shipName", "buildShipNetworkSpannable", "Landroid/text/SpannableString;", "fullText", "clickableText", "linkColorRes", "onClick", "Lkotlin/Function0;", "onChangeNetworkClicked", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nLinkStateroomHeaderDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkStateroomHeaderDelegate.kt\ncom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,502:1\n55#2,12:503\n84#2,3:515\n55#2,12:518\n84#2,3:530\n55#2,12:533\n84#2,3:545\n55#2,12:548\n84#2,3:560\n*S KotlinDebug\n*F\n+ 1 LinkStateroomHeaderDelegate.kt\ncom/disney/cruise/disneycruise/adapters/delegates/LinkStateroomHeaderDelegate$ViewHolder\n*L\n135#1:503,12\n135#1:515,3\n172#1:518,12\n172#1:530,3\n189#1:533,12\n189#1:545,3\n216#1:548,12\n216#1:560,3\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final int STATEROOM_MAX_LENGTH;
        private final int STATEROOM_MIN_LENGTH;
        private final TextInputEditText birthDateEditText;
        private final TextInputLayout birthDateInputLayout;
        private final LinearLayout dateOfBirthErrorLayout;
        private final TextInputEditText firstNameEditText;
        private final LinearLayout firstNameErrorLayout;
        private final TextInputLayout firstNameInputLayout;
        private final LinkStateroomHeaderDelegate$ViewHolder$firstNameTextWatcher$1 firstNameTextWatcher;
        private final TextInputEditText lastNameEditText;
        private final LinearLayout lastNameErrorLayout;
        private final TextInputLayout lastNameInputLayout;
        private final LinkStateroomHeaderDelegate$ViewHolder$lastNameTextWatcher$1 lastNameTextWatcher;
        private final View.OnFocusChangeListener onFocusChangeListener;
        private final View.OnTouchListener onTouchListener;
        private final ConstraintLayout shipSpecificNetworkLayout;
        private final TextView shipSpecificNetworkText;
        private final TextInputEditText stateroomNumberEditText;
        private final LinearLayout stateroomNumberErrorLayout;
        private final TextInputLayout stateroomNumberInputLayout;
        private final LinkStateroomHeaderDelegate$ViewHolder$stateroomNumberTextWatcher$1 stateroomNumberTextWatcher;
        final /* synthetic */ LinkStateroomHeaderDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r7v10, types: [com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$stateroomNumberTextWatcher$1] */
        /* JADX WARN: Type inference failed for: r7v8, types: [com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$firstNameTextWatcher$1] */
        /* JADX WARN: Type inference failed for: r7v9, types: [com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$lastNameTextWatcher$1] */
        public ViewHolder(final LinkStateroomHeaderDelegate linkStateroomHeaderDelegate, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.link_stateroom_header, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = linkStateroomHeaderDelegate;
            this.STATEROOM_MIN_LENGTH = 4;
            this.STATEROOM_MAX_LENGTH = 5;
            ConstraintLayout constraintLayoutFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.link_stateroom_ship_network_layout);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.shipSpecificNetworkLayout = constraintLayoutFindViewById;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.link_stateroom_ship_network_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.shipSpecificNetworkText = (TextView) viewFindViewById;
            TextInputLayout textInputLayoutFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.first_name_text_input_layout);
            Intrinsics.checkNotNullExpressionValue(textInputLayoutFindViewById, "findViewById(...)");
            this.firstNameInputLayout = textInputLayoutFindViewById;
            TextInputLayout textInputLayoutFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.last_name_text_input_layout);
            Intrinsics.checkNotNullExpressionValue(textInputLayoutFindViewById2, "findViewById(...)");
            this.lastNameInputLayout = textInputLayoutFindViewById2;
            TextInputLayout textInputLayoutFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.stateroom_number_text_input_layout);
            Intrinsics.checkNotNullExpressionValue(textInputLayoutFindViewById3, "findViewById(...)");
            TextInputLayout textInputLayout = textInputLayoutFindViewById3;
            this.stateroomNumberInputLayout = textInputLayout;
            TextInputLayout textInputLayoutFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.birthdate_text_input_layout);
            Intrinsics.checkNotNullExpressionValue(textInputLayoutFindViewById4, "findViewById(...)");
            this.birthDateInputLayout = textInputLayoutFindViewById4;
            TextInputEditText textInputEditTextFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.first_name_edit_text);
            Intrinsics.checkNotNullExpressionValue(textInputEditTextFindViewById, "findViewById(...)");
            this.firstNameEditText = textInputEditTextFindViewById;
            TextInputEditText textInputEditTextFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.last_name_edit_text);
            Intrinsics.checkNotNullExpressionValue(textInputEditTextFindViewById2, "findViewById(...)");
            this.lastNameEditText = textInputEditTextFindViewById2;
            TextInputEditText textInputEditTextFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.stateroom_number_edit_text);
            Intrinsics.checkNotNullExpressionValue(textInputEditTextFindViewById3, "findViewById(...)");
            this.stateroomNumberEditText = textInputEditTextFindViewById3;
            TextInputEditText textInputEditTextFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.birthdate_edit_text);
            Intrinsics.checkNotNullExpressionValue(textInputEditTextFindViewById4, "findViewById(...)");
            this.birthDateEditText = textInputEditTextFindViewById4;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.first_name_text_error_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.firstNameErrorLayout = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.last_name_text_error_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.lastNameErrorLayout = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.stateroom_number_text_error_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.stateroomNumberErrorLayout = (LinearLayout) viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.birthdate_text_error_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.dateOfBirthErrorLayout = (LinearLayout) viewFindViewById5;
            InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(5)};
            EditText editText = textInputLayout.getEditText();
            if (editText != null) {
                editText.setFilters(inputFilterArr);
            }
            this.onTouchListener = new View.OnTouchListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return LinkStateroomHeaderDelegate.ViewHolder.onTouchListener$lambda$13(linkStateroomHeaderDelegate, view, motionEvent);
                }
            };
            this.onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    LinkStateroomHeaderDelegate.ViewHolder.onFocusChangeListener$lambda$14(this.f$0, linkStateroomHeaderDelegate, view, z);
                }
            };
            this.firstNameTextWatcher = new TextWatcher() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$firstNameTextWatcher$1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    Triple tripleExtractInputs = this.this$0.extractInputs();
                    LinkStateroomHeaderDelegate linkStateroomHeaderDelegate2 = linkStateroomHeaderDelegate;
                    LinkStateroomHeaderDelegate.ViewHolder viewHolder = this.this$0;
                    linkStateroomHeaderDelegate2.setFirstNameValidated(viewHolder.emptyValidator(viewHolder.firstNameInputLayout, this.this$0.firstNameErrorLayout));
                    linkStateroomHeaderDelegate.getListener().onFormStateChanged((String) tripleExtractInputs.getFirst(), (String) tripleExtractInputs.getSecond(), ((Number) tripleExtractInputs.getThird()).longValue(), linkStateroomHeaderDelegate.getIsFirstNameValidated() && linkStateroomHeaderDelegate.getIsLastNameValidated() && linkStateroomHeaderDelegate.getIsStateroomNumberValidated() && linkStateroomHeaderDelegate.getIsBirthdateValidated());
                }
            };
            this.lastNameTextWatcher = new TextWatcher() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$lastNameTextWatcher$1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    Triple tripleExtractInputs = this.this$0.extractInputs();
                    LinkStateroomHeaderDelegate linkStateroomHeaderDelegate2 = linkStateroomHeaderDelegate;
                    LinkStateroomHeaderDelegate.ViewHolder viewHolder = this.this$0;
                    linkStateroomHeaderDelegate2.setLastNameValidated(viewHolder.emptyValidator(viewHolder.lastNameInputLayout, this.this$0.lastNameErrorLayout));
                    linkStateroomHeaderDelegate.getListener().onFormStateChanged((String) tripleExtractInputs.getFirst(), (String) tripleExtractInputs.getSecond(), ((Number) tripleExtractInputs.getThird()).longValue(), linkStateroomHeaderDelegate.getIsFirstNameValidated() && linkStateroomHeaderDelegate.getIsLastNameValidated() && linkStateroomHeaderDelegate.getIsStateroomNumberValidated() && linkStateroomHeaderDelegate.getIsBirthdateValidated());
                }
            };
            this.stateroomNumberTextWatcher = new TextWatcher() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$stateroomNumberTextWatcher$1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    Triple tripleExtractInputs = this.this$0.extractInputs();
                    LinkStateroomHeaderDelegate linkStateroomHeaderDelegate2 = linkStateroomHeaderDelegate;
                    LinkStateroomHeaderDelegate.ViewHolder viewHolder = this.this$0;
                    linkStateroomHeaderDelegate2.setStateroomNumberValidated(viewHolder.minMaxValidator(viewHolder.stateroomNumberInputLayout, this.this$0.stateroomNumberErrorLayout));
                    linkStateroomHeaderDelegate.getListener().onFormStateChanged((String) tripleExtractInputs.getFirst(), (String) tripleExtractInputs.getSecond(), ((Number) tripleExtractInputs.getThird()).longValue(), linkStateroomHeaderDelegate.getIsFirstNameValidated() && linkStateroomHeaderDelegate.getIsLastNameValidated() && linkStateroomHeaderDelegate.getIsStateroomNumberValidated() && linkStateroomHeaderDelegate.getIsBirthdateValidated());
                }
            };
        }

        public final void bind(Calendar birthDate, AtHomeToOnboardLoginData atHomeToOnboardLoginData) {
            bindShipSpecificWifi(this.this$0.getIsShipSpecificWiFiEnabled(), this.this$0.getVoyageStatusShipName());
            this.birthDateInputLayout.setEndIconVisible(false);
            EditText editText = this.birthDateInputLayout.getEditText();
            if (editText != null) {
                editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$bind$$inlined$addTextChangedListener$default$1
                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence text, int start, int before, int count) {
                    }

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s) {
                        EditText editText2 = this.this$0.birthDateInputLayout.getEditText();
                        boolean z = false;
                        if (editText2 == null || !editText2.hasFocus()) {
                            this.this$0.birthDateInputLayout.setEndIconVisible(false);
                            return;
                        }
                        TextInputLayout textInputLayout = this.this$0.birthDateInputLayout;
                        if (s != null && StringsKt.isBlank(s)) {
                            z = true;
                        }
                        textInputLayout.setEndIconVisible(!z);
                    }
                });
            }
            if (birthDate != null) {
                LinkStateroomHeaderDelegate linkStateroomHeaderDelegate = this.this$0;
                this.birthDateEditText.setText(new SimpleDateFormat("yyyy/MM/dd").format(birthDate.getTime()));
                if (atHomeToOnboardLoginData != null) {
                    this.birthDateInputLayout.setEndIconVisible(true);
                    linkStateroomHeaderDelegate.setBirthdateValidated(true);
                }
            }
            EditText editText2 = this.birthDateInputLayout.getEditText();
            if (editText2 != null) {
                editText2.setOnTouchListener(this.onTouchListener);
            }
            this.birthDateEditText.setOnFocusChangeListener(this.onFocusChangeListener);
            TextInputLayout textInputLayout = this.birthDateInputLayout;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s %s", Arrays.copyOf(new Object[]{((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.clear_text_cta), this.birthDateInputLayout.getContext().getResources().getString(R$string.link_stateroom_birthday_label_accessibility)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textInputLayout.setEndIconContentDescription(str);
            TextInputLayout textInputLayout2 = this.birthDateInputLayout;
            final LinkStateroomHeaderDelegate linkStateroomHeaderDelegate2 = this.this$0;
            textInputLayout2.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LinkStateroomHeaderDelegate.ViewHolder.bind$lambda$2(this.f$0, linkStateroomHeaderDelegate2, view);
                }
            });
            LinearLayout linearLayout = this.dateOfBirthErrorLayout;
            linearLayout.setContentDescription(linearLayout.getContext().getResources().getString(R$string.link_stateroom_birthday_validation_label));
            EditText editText3 = this.firstNameInputLayout.getEditText();
            if (editText3 != null) {
                editText3.setOnTouchListener(this.onTouchListener);
            }
            EditText editText4 = this.firstNameInputLayout.getEditText();
            if (editText4 != null) {
                editText4.addTextChangedListener(this.firstNameTextWatcher);
            }
            this.firstNameInputLayout.setEndIconVisible(false);
            TextInputLayout textInputLayout3 = this.firstNameInputLayout;
            String str2 = String.format("%s %s", Arrays.copyOf(new Object[]{((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.clear_text_cta), this.firstNameInputLayout.getContext().getResources().getString(R$string.link_stateroom_first_name_label)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textInputLayout3.setEndIconContentDescription(str2);
            this.firstNameInputLayout.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LinkStateroomHeaderDelegate.ViewHolder.bind$lambda$3(this.f$0, view);
                }
            });
            EditText editText5 = this.firstNameInputLayout.getEditText();
            if (editText5 != null) {
                editText5.addTextChangedListener(new TextWatcher() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$bind$$inlined$addTextChangedListener$default$2
                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence text, int start, int before, int count) {
                    }

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s) {
                        TextInputLayout textInputLayout4 = this.this$0.firstNameInputLayout;
                        boolean z = false;
                        if (s != null && StringsKt.isBlank(s)) {
                            z = true;
                        }
                        textInputLayout4.setEndIconVisible(!z);
                    }
                });
            }
            this.firstNameEditText.setOnFocusChangeListener(this.onFocusChangeListener);
            LinearLayout linearLayout2 = this.firstNameErrorLayout;
            linearLayout2.setContentDescription(linearLayout2.getContext().getResources().getString(R$string.link_stateroom_first_name_validation_label));
            EditText editText6 = this.lastNameInputLayout.getEditText();
            if (editText6 != null) {
                editText6.setOnTouchListener(this.onTouchListener);
            }
            EditText editText7 = this.lastNameInputLayout.getEditText();
            if (editText7 != null) {
                editText7.addTextChangedListener(this.lastNameTextWatcher);
            }
            this.lastNameInputLayout.setEndIconVisible(false);
            TextInputLayout textInputLayout4 = this.lastNameInputLayout;
            String str3 = String.format("%s %s", Arrays.copyOf(new Object[]{((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.clear_text_cta), this.lastNameInputLayout.getContext().getResources().getString(R$string.link_stateroom_last_name_label)}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textInputLayout4.setEndIconContentDescription(str3);
            this.lastNameInputLayout.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LinkStateroomHeaderDelegate.ViewHolder.bind$lambda$5(this.f$0, view);
                }
            });
            EditText editText8 = this.lastNameInputLayout.getEditText();
            if (editText8 != null) {
                editText8.addTextChangedListener(new TextWatcher() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$bind$$inlined$addTextChangedListener$default$3
                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence text, int start, int before, int count) {
                    }

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s) {
                        TextInputLayout textInputLayout5 = this.this$0.lastNameInputLayout;
                        boolean z = false;
                        if (s != null && StringsKt.isBlank(s)) {
                            z = true;
                        }
                        textInputLayout5.setEndIconVisible(!z);
                    }
                });
            }
            this.lastNameEditText.setOnFocusChangeListener(this.onFocusChangeListener);
            LinearLayout linearLayout3 = this.lastNameErrorLayout;
            linearLayout3.setContentDescription(linearLayout3.getContext().getResources().getString(R$string.link_stateroom_last_name_validation_label));
            EditText editText9 = this.stateroomNumberInputLayout.getEditText();
            if (editText9 != null) {
                editText9.setOnTouchListener(this.onTouchListener);
            }
            EditText editText10 = this.stateroomNumberInputLayout.getEditText();
            if (editText10 != null) {
                editText10.addTextChangedListener(this.stateroomNumberTextWatcher);
            }
            this.stateroomNumberEditText.setOnFocusChangeListener(this.onFocusChangeListener);
            this.stateroomNumberEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$$ExternalSyntheticLambda5
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return LinkStateroomHeaderDelegate.ViewHolder.bind$lambda$7(textView, i, keyEvent);
                }
            });
            this.stateroomNumberInputLayout.setEndIconVisible(false);
            TextInputLayout textInputLayout5 = this.stateroomNumberInputLayout;
            String str4 = String.format("%s %s", Arrays.copyOf(new Object[]{((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.clear_text_cta), this.stateroomNumberInputLayout.getContext().getResources().getString(R$string.link_stateroom_number_label)}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            textInputLayout5.setEndIconContentDescription(str4);
            this.stateroomNumberInputLayout.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LinkStateroomHeaderDelegate.ViewHolder.bind$lambda$8(this.f$0, view);
                }
            });
            EditText editText11 = this.stateroomNumberInputLayout.getEditText();
            if (editText11 != null) {
                editText11.addTextChangedListener(new TextWatcher() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$bind$$inlined$addTextChangedListener$default$4
                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence text, int start, int before, int count) {
                    }

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s) {
                        TextInputLayout textInputLayout6 = this.this$0.stateroomNumberInputLayout;
                        boolean z = false;
                        if (s != null && StringsKt.isBlank(s)) {
                            z = true;
                        }
                        textInputLayout6.setEndIconVisible(!z);
                    }
                });
            }
            LinearLayout linearLayout4 = this.stateroomNumberErrorLayout;
            linearLayout4.setContentDescription(linearLayout4.getContext().getResources().getString(R$string.link_stateroom_number_validation_label));
            if (atHomeToOnboardLoginData != null) {
                this.firstNameEditText.setText(atHomeToOnboardLoginData.getFirstName());
                this.lastNameEditText.setText(atHomeToOnboardLoginData.getLastName());
                this.stateroomNumberEditText.setText(atHomeToOnboardLoginData.getStateroom());
            }
            TextInputLayout textInputLayout6 = this.birthDateInputLayout;
            final LinkStateroomHeaderDelegate linkStateroomHeaderDelegate3 = this.this$0;
            new DateInputMask(textInputLayout6, new Function2() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return LinkStateroomHeaderDelegate.ViewHolder.bind$lambda$12(this.f$0, linkStateroomHeaderDelegate3, (DateInputMask.DateStates) obj, (Calendar) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2(ViewHolder viewHolder, LinkStateroomHeaderDelegate linkStateroomHeaderDelegate, View view) {
            EditText editText = viewHolder.birthDateInputLayout.getEditText();
            if (editText != null) {
                editText.setText("");
            }
            Triple<String, String, Long> tripleExtractInputs = viewHolder.extractInputs();
            linkStateroomHeaderDelegate.getListener().onFormStateChanged(tripleExtractInputs.getFirst(), tripleExtractInputs.getSecond(), tripleExtractInputs.getThird().longValue(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3(ViewHolder viewHolder, View view) {
            EditText editText = viewHolder.firstNameInputLayout.getEditText();
            if (editText != null) {
                editText.setText("");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$5(ViewHolder viewHolder, View view) {
            EditText editText = viewHolder.lastNameInputLayout.getEditText();
            if (editText != null) {
                editText.setText("");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean bind$lambda$7(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 6) {
                return false;
            }
            textView.clearFocus();
            Object systemService = textView.getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(textView.getWindowToken(), 0);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$8(ViewHolder viewHolder, View view) {
            EditText editText = viewHolder.stateroomNumberInputLayout.getEditText();
            if (editText != null) {
                editText.setText("");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$12(ViewHolder viewHolder, LinkStateroomHeaderDelegate linkStateroomHeaderDelegate, DateInputMask.DateStates dateStates, Calendar calendar) {
            Intrinsics.checkNotNullParameter(dateStates, "dateState");
            if (Intrinsics.areEqual(dateStates, DateInputMask.DateStates.DateFormatError.INSTANCE)) {
                viewHolder.setErrorState(viewHolder.birthDateInputLayout, viewHolder.dateOfBirthErrorLayout);
                linkStateroomHeaderDelegate.setBirthdateValidated(false);
            } else if (Intrinsics.areEqual(dateStates, DateInputMask.DateStates.DateLengthError.INSTANCE)) {
                linkStateroomHeaderDelegate.setBirthdateValidated(false);
            } else {
                if (!Intrinsics.areEqual(dateStates, DateInputMask.DateStates.DateValidated.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (calendar != null) {
                    viewHolder.setValidState(viewHolder.birthDateInputLayout, viewHolder.dateOfBirthErrorLayout);
                    linkStateroomHeaderDelegate.getListener().onBirthDateSet(calendar);
                    linkStateroomHeaderDelegate.setBirthdateValidated(true);
                }
            }
            Triple<String, String, Long> tripleExtractInputs = viewHolder.extractInputs();
            linkStateroomHeaderDelegate.getListener().onFormStateChanged(tripleExtractInputs.getFirst(), tripleExtractInputs.getSecond(), tripleExtractInputs.getThird().longValue(), linkStateroomHeaderDelegate.getIsFirstNameValidated() && linkStateroomHeaderDelegate.getIsLastNameValidated() && linkStateroomHeaderDelegate.getIsStateroomNumberValidated() && linkStateroomHeaderDelegate.getIsBirthdateValidated());
            return Unit.INSTANCE;
        }

        private final void setDefaultHintTextColor(TextInputLayout inputLayout, int color) {
            inputLayout.setDefaultHintTextColor(inputLayout.getContext().getColorStateList(color));
        }

        private final void setErrorState(TextInputLayout textInputLayout, LinearLayout errorLayout) {
            setDefaultHintTextColor(textInputLayout, R.color.polaris_polymer_red);
            textInputLayout.setBoxStrokeColorStateList(textInputLayout.getContext().getColorStateList(R.color.link_stateroom_box_stroke_color_error));
            textInputLayout.setBoxStrokeWidth(textInputLayout.getContext().getResources().getDimensionPixelSize(R.dimen.height2));
            errorLayout.setVisibility(0);
        }

        private final void setValidState(TextInputLayout textInputLayout, LinearLayout errorLayout) {
            setDefaultHintTextColor(textInputLayout, R.color.purchase_pin_text_color);
            textInputLayout.setBoxStrokeColorStateList(textInputLayout.getContext().getColorStateList(R.color.link_stateroom_box_stroke_color));
            textInputLayout.setBoxStrokeWidth(textInputLayout.getContext().getResources().getDimensionPixelSize(R.dimen.height0));
            errorLayout.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onTouchListener$lambda$13(LinkStateroomHeaderDelegate linkStateroomHeaderDelegate, View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 1) {
                return false;
            }
            if (view != null) {
                view.performClick();
            }
            linkStateroomHeaderDelegate.getListener().onFormFieldSelected();
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:15:0x002e A[PHI: r8 r9
  0x002e: PHI (r8v11 com.google.android.material.textfield.TextInputLayout) = 
  (r8v3 com.google.android.material.textfield.TextInputLayout)
  (r8v3 com.google.android.material.textfield.TextInputLayout)
  (r8v3 com.google.android.material.textfield.TextInputLayout)
  (r8v3 com.google.android.material.textfield.TextInputLayout)
  (r8v3 com.google.android.material.textfield.TextInputLayout)
  (r8v4 com.google.android.material.textfield.TextInputLayout)
  (r8v12 com.google.android.material.textfield.TextInputLayout)
 binds: [B:36:0x0070, B:38:0x0076, B:40:0x007c, B:49:0x00a3, B:51:0x00ad, B:27:0x0055, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x002e: PHI (r9v9 android.widget.LinearLayout) = 
  (r9v5 android.widget.LinearLayout)
  (r9v5 android.widget.LinearLayout)
  (r9v5 android.widget.LinearLayout)
  (r9v5 android.widget.LinearLayout)
  (r9v5 android.widget.LinearLayout)
  (r9v6 android.widget.LinearLayout)
  (r9v10 android.widget.LinearLayout)
 binds: [B:36:0x0070, B:38:0x0076, B:40:0x007c, B:49:0x00a3, B:51:0x00ad, B:27:0x0055, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
        public static final void onFocusChangeListener$lambda$14(ViewHolder viewHolder, LinkStateroomHeaderDelegate linkStateroomHeaderDelegate, View view, boolean z) {
            TextInputLayout textInputLayout;
            LinearLayout linearLayout;
            TextInputLayout textInputLayout2;
            Editable text;
            EditText editText;
            Editable text2;
            String string;
            TextInputLayout textInputLayout3;
            Editable text3;
            Editable text4;
            String string2;
            TextInputLayout textInputLayout4;
            Editable text5;
            TextInputLayout textInputLayout5;
            Editable text6;
            boolean z2 = true;
            LinearLayout linearLayout2 = null;
            boolean z3 = false;
            if (Intrinsics.areEqual(view, viewHolder.firstNameEditText)) {
                textInputLayout = viewHolder.firstNameInputLayout;
                linearLayout = viewHolder.firstNameErrorLayout;
                if (textInputLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textInputLayout");
                    textInputLayout5 = null;
                } else {
                    textInputLayout5 = textInputLayout;
                }
                EditText editText2 = textInputLayout5.getEditText();
                if (editText2 != null && (text6 = editText2.getText()) != null) {
                    if (text6.length() <= 0) {
                        z2 = false;
                    }
                    z3 = z2;
                }
            } else if (Intrinsics.areEqual(view, viewHolder.lastNameEditText)) {
                textInputLayout = viewHolder.lastNameInputLayout;
                linearLayout = viewHolder.lastNameErrorLayout;
                if (textInputLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textInputLayout");
                    textInputLayout4 = null;
                } else {
                    textInputLayout4 = textInputLayout;
                }
                EditText editText3 = textInputLayout4.getEditText();
                if (editText3 != null && (text5 = editText3.getText()) != null) {
                    if (text5.length() <= 0) {
                        z2 = false;
                    }
                    z3 = z2;
                }
            } else {
                if (Intrinsics.areEqual(view, viewHolder.stateroomNumberEditText)) {
                    textInputLayout = viewHolder.stateroomNumberInputLayout;
                    linearLayout = viewHolder.stateroomNumberErrorLayout;
                    if (textInputLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textInputLayout");
                        textInputLayout3 = null;
                    } else {
                        textInputLayout3 = textInputLayout;
                    }
                    EditText editText4 = textInputLayout3.getEditText();
                    if (editText4 == null || (text3 = editText4.getText()) == null || text3.length() <= 0) {
                        z2 = false;
                    } else {
                        IntRange intRange = new IntRange(viewHolder.STATEROOM_MIN_LENGTH, viewHolder.STATEROOM_MAX_LENGTH);
                        EditText editText5 = textInputLayout.getEditText();
                        Integer numValueOf = (editText5 == null || (text4 = editText5.getText()) == null || (string2 = text4.toString()) == null) ? null : Integer.valueOf(string2.length());
                        if (numValueOf == null || !intRange.contains(numValueOf.intValue())) {
                            z2 = false;
                        }
                    }
                } else if (Intrinsics.areEqual(view, viewHolder.birthDateEditText)) {
                    TextInputLayout textInputLayout6 = viewHolder.birthDateInputLayout;
                    LinearLayout linearLayout3 = viewHolder.dateOfBirthErrorLayout;
                    if (textInputLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textInputLayout");
                        textInputLayout2 = null;
                    } else {
                        textInputLayout2 = textInputLayout6;
                    }
                    EditText editText6 = textInputLayout2.getEditText();
                    z2 = (editText6 == null || (text = editText6.getText()) == null || text.length() <= 0 || (editText = textInputLayout6.getEditText()) == null || (text2 = editText.getText()) == null || (string = text2.toString()) == null || Intrinsics.compare(string.length(), 10) != 0 || !linkStateroomHeaderDelegate.getIsBirthdateValidated()) ? false : true;
                    if (!z2) {
                        linkStateroomHeaderDelegate.setBirthdateValidated(false);
                    }
                    textInputLayout = textInputLayout6;
                    linearLayout = linearLayout3;
                } else {
                    textInputLayout = null;
                    linearLayout = null;
                }
                z3 = z2;
            }
            if (z) {
                return;
            }
            if (z3) {
                if (textInputLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textInputLayout");
                    textInputLayout = null;
                }
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
                } else {
                    linearLayout2 = linearLayout;
                }
                viewHolder.setValidState(textInputLayout, linearLayout2);
                return;
            }
            if (textInputLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textInputLayout");
                textInputLayout = null;
            }
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
            } else {
                linearLayout2 = linearLayout;
            }
            viewHolder.setErrorState(textInputLayout, linearLayout2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Triple<String, String, Long> extractInputs() {
            String str;
            String str2;
            String strValueOf;
            String strValueOf2;
            long j;
            String str3 = null;
            try {
                EditText editText = this.firstNameInputLayout.getEditText();
                strValueOf = String.valueOf(editText != null ? editText.getText() : null);
                try {
                    EditText editText2 = this.lastNameInputLayout.getEditText();
                    strValueOf2 = String.valueOf(editText2 != null ? editText2.getText() : null);
                    try {
                        EditText editText3 = this.stateroomNumberInputLayout.getEditText();
                        j = Long.parseLong(String.valueOf(editText3 != null ? editText3.getText() : null));
                    } catch (NumberFormatException e) {
                        str = strValueOf;
                        e = e;
                        str2 = strValueOf2;
                        this.this$0.getListener().onHandledException(e);
                        strValueOf = str;
                        strValueOf2 = str2;
                        j = 0;
                    }
                } catch (NumberFormatException e2) {
                    str = strValueOf;
                    e = e2;
                    str2 = null;
                }
            } catch (NumberFormatException e3) {
                e = e3;
                str = null;
                str2 = null;
            }
            if (strValueOf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstName");
                strValueOf = null;
            }
            if (strValueOf2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastName");
            } else {
                str3 = strValueOf2;
            }
            return new Triple<>(strValueOf, str3, Long.valueOf(j));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean emptyValidator(TextInputLayout textInputLayout, LinearLayout linearLayout) {
            EditText editText = textInputLayout.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            if (text == null || text.length() == 0) {
                return false;
            }
            setValidState(textInputLayout, linearLayout);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean minMaxValidator(TextInputLayout textInputLayout, LinearLayout linearLayout) {
            Editable text;
            EditText editText = textInputLayout.getEditText();
            Integer numValueOf = null;
            Editable text2 = editText != null ? editText.getText() : null;
            if (text2 == null || text2.length() == 0) {
                return false;
            }
            IntRange intRange = new IntRange(this.STATEROOM_MIN_LENGTH, this.STATEROOM_MAX_LENGTH);
            EditText editText2 = textInputLayout.getEditText();
            if (editText2 != null && (text = editText2.getText()) != null) {
                numValueOf = Integer.valueOf(text.length());
            }
            if (numValueOf == null || !intRange.contains(numValueOf.intValue())) {
                return false;
            }
            setValidState(textInputLayout, linearLayout);
            return true;
        }

        private final void bindShipSpecificWifi(boolean isShipSpecificWiFiEnabled, String voyageStatusShipName) {
            if (isShipSpecificWiFiEnabled) {
                String strBuildShipNetworkDescription = buildShipNetworkDescription(voyageStatusShipName);
                TextView textView = this.shipSpecificNetworkText;
                textView.setText(buildShipNetworkSpannable(strBuildShipNetworkDescription, "Change network", voyageStatusShipName, R.color.accent, new Function0() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$$ExternalSyntheticLambda8
                    public final Object invoke() {
                        return LinkStateroomHeaderDelegate.ViewHolder.bindShipSpecificWifi$lambda$16$lambda$15(this.f$0);
                    }
                }));
                textView.setContentDescription(strBuildShipNetworkDescription);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setHighlightColor(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bindShipSpecificWifi$lambda$16$lambda$15(ViewHolder viewHolder) {
            viewHolder.onChangeNetworkClicked();
            return Unit.INSTANCE;
        }

        private final String buildShipNetworkDescription(String shipName) {
            String string = ((RecyclerView.ViewHolder) this).itemView.getResources().getString(R$string.ship_specific_wifi_link_stateroom_desc, shipName);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        private final SpannableString buildShipNetworkSpannable(String fullText, String clickableText, String voyageStatusShipName, int linkColorRes, final Function0<Unit> onClick) {
            SpannableString spannableString = new SpannableString(fullText);
            int iIndexOf$default = StringsKt.indexOf$default(fullText, clickableText, 0, false, 6, (Object) null);
            if (iIndexOf$default != -1) {
                int length = clickableText.length() + iIndexOf$default;
                final int color = ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), linkColorRes);
                spannableString.setSpan(new ClickableSpan() { // from class: com.disney.cruise.disneycruise.adapters.delegates.LinkStateroomHeaderDelegate$ViewHolder$buildShipNetworkSpannable$1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        onClick.invoke();
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setColor(color);
                        ds.setUnderlineText(false);
                    }
                }, iIndexOf$default, length, 33);
            }
            int iIndexOf$default2 = StringsKt.indexOf$default(fullText, voyageStatusShipName, 0, false, 6, (Object) null);
            if (iIndexOf$default2 != -1) {
                spannableString.setSpan(new StyleSpan(1), iIndexOf$default2, voyageStatusShipName.length() + iIndexOf$default2, 33);
            }
            return spannableString;
        }

        private final void onChangeNetworkClicked() {
            DclApplication.getInstance().clearAppDataGracefully();
            this.this$0.getOnChangeNetworkCallback().invoke();
        }
    }
}
