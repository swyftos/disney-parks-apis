package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class SearchView extends LinearLayoutCompat implements androidx.appcompat.view.c {

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    static final o f16143H0 = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Rect f16144A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f16145A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int[] f16146B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final View.OnClickListener f16147B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int[] f16148C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    View.OnKeyListener f16149C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ImageView f16150D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private final TextView.OnEditorActionListener f16151D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Drawable f16152E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f16153E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final int f16154F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f16155F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final int f16156G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private TextWatcher f16157G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Intent f16158H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Intent f16159I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final CharSequence f16160J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private m f16161V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    View.OnFocusChangeListener f16162W;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View.OnClickListener f16163i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f16164j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f16165k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    p210q0.a f16166l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f16167m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private CharSequence f16168n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f16169o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final SearchAutoComplete f16170p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f16171p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f16172q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f16173q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final View f16174r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f16175r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final View f16176s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private CharSequence f16177s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final ImageView f16178t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private CharSequence f16179t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final ImageView f16180u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f16181u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final ImageView f16182v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f16183v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final ImageView f16184w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    SearchableInfo f16185w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View f16186x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private Bundle f16187x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private q f16188y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final Runnable f16189y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Rect f16190z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private Runnable f16191z0;

    public static class SearchAutoComplete extends C2250d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16192e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SearchView f16193f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f16194g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Runnable f16195h;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R$attr.autoCompleteTextViewStyle);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        void b() {
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f16194g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f16194g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f16192e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.C2250d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f16194g) {
                removeCallbacks(this.f16195h);
                post(this.f16195h);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f16193f.Z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f16193f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f16193f.hasFocus() && getVisibility() == 0) {
                this.f16194g = true;
                if (SearchView.M(getContext())) {
                    b();
                }
            }
        }

        void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f16194g = false;
                removeCallbacks(this.f16195h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f16194g = true;
                    return;
                }
                this.f16194g = false;
                removeCallbacks(this.f16195h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f16193f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f16192e = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f16195h = new a();
            this.f16192e = getThreshold();
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.f0();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p210q0.a aVar = SearchView.this.f16166l0;
            if (aVar instanceof S) {
                aVar.a(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f16162W;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.B();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f16178t) {
                searchView.V();
                return;
            }
            if (view == searchView.f16182v) {
                searchView.R();
                return;
            }
            if (view == searchView.f16180u) {
                searchView.W();
            } else if (view == searchView.f16184w) {
                searchView.a0();
            } else if (view == searchView.f16170p) {
                searchView.H();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f16185w0 == null) {
                return false;
            }
            if (searchView.f16170p.isPopupShowing() && SearchView.this.f16170p.getListSelection() != -1) {
                return SearchView.this.X(view, i10, keyEvent);
            }
            if (SearchView.this.f16170p.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.P(0, null, searchView2.f16170p.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.W();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.S(i10, 0, null);
        }
    }

    static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    public interface l {
    }

    public interface m {
        boolean F(String str);

        boolean w(String str);
    }

    public interface n {
    }

    private static class o {
    }

    static class p extends p236s0.a {
        public static final Parcelable.Creator<p> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f16207c;

        class a implements Parcelable.ClassLoaderCreator<p> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel) {
                return new p(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new p(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public p[] newArray(int i10) {
                return new p[i10];
            }
        }

        p(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f16207c + "}";
        }

        @Override // p236s0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f16207c));
        }

        public p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f16207c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    private static class q extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f16208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f16209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rect f16210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f16211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f16212e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16213f;

        public q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f16212e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f16209b = new Rect();
            this.f16211d = new Rect();
            this.f16210c = new Rect();
            a(rect, rect2);
            this.f16208a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f16209b.set(rect);
            this.f16211d.set(rect);
            Rect rect3 = this.f16211d;
            int i10 = this.f16212e;
            rect3.inset(-i10, -i10);
            this.f16210c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f16213f;
                    if (z11 && !this.f16211d.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else if (action != 3) {
                    z10 = true;
                    z12 = false;
                } else {
                    z11 = this.f16213f;
                    this.f16213f = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f16209b.contains(x10, y10)) {
                this.f16213f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            if (!z10 || this.f16210c.contains(x10, y10)) {
                Rect rect = this.f16210c;
                motionEvent.setLocation(x10 - rect.left, y10 - rect.top);
            } else {
                motionEvent.setLocation(this.f16208a.getWidth() / 2, this.f16208a.getHeight() / 2);
            }
            return this.f16208a.dispatchTouchEvent(motionEvent);
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private Intent C(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f16179t0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f16187x0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f16185w0.getSearchActivity());
        return intent;
    }

    private Intent D(Cursor cursor, int i10, String str) {
        int position;
        String strO;
        try {
            String strO2 = S.o(cursor, "suggest_intent_action");
            if (strO2 == null) {
                strO2 = this.f16185w0.getSuggestIntentAction();
            }
            if (strO2 == null) {
                strO2 = "android.intent.action.SEARCH";
            }
            String str2 = strO2;
            String strO3 = S.o(cursor, "suggest_intent_data");
            if (strO3 == null) {
                strO3 = this.f16185w0.getSuggestIntentData();
            }
            if (strO3 != null && (strO = S.o(cursor, "suggest_intent_data_id")) != null) {
                strO3 = strO3 + "/" + Uri.encode(strO);
            }
            return C(str2, strO3 == null ? null : Uri.parse(strO3), S.o(cursor, "suggest_intent_extra_data"), S.o(cursor, "suggest_intent_query"), i10, str);
        } catch (RuntimeException e10) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e10);
            return null;
        }
    }

    private Intent E(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f16187x0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent F(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void G() {
        this.f16170p.dismissDropDown();
    }

    private void I(View view, Rect rect) {
        view.getLocationInWindow(this.f16146B);
        getLocationInWindow(this.f16148C);
        int[] iArr = this.f16146B;
        int i10 = iArr[1];
        int[] iArr2 = this.f16148C;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    private CharSequence J(CharSequence charSequence) {
        if (!this.f16164j0 || this.f16152E == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f16170p.getTextSize()) * 1.25d);
        this.f16152E.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f16152E), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean K() {
        Intent intent;
        SearchableInfo searchableInfo = this.f16185w0;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.f16185w0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f16158H;
            } else {
                intent = this.f16185w0.getVoiceSearchLaunchRecognizer() ? this.f16159I : null;
            }
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    static boolean M(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean N() {
        return (this.f16167m0 || this.f16175r0) && !L();
    }

    private void O(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e10) {
            Log.e("SearchView", "Failed launch activity: " + intent, e10);
        }
    }

    private boolean Q(int i10, int i11, String str) {
        Cursor cursorD = this.f16166l0.d();
        if (cursorD == null || !cursorD.moveToPosition(i10)) {
            return false;
        }
        O(D(cursorD, i11, str));
        return true;
    }

    private void b0() {
        post(this.f16189y0);
    }

    private void c0(int i10) {
        Editable text = this.f16170p.getText();
        Cursor cursorD = this.f16166l0.d();
        if (cursorD == null) {
            return;
        }
        if (!cursorD.moveToPosition(i10)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceB = this.f16166l0.b(cursorD);
        if (charSequenceB != null) {
            setQuery(charSequenceB);
        } else {
            setQuery(text);
        }
    }

    private void e0() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f16170p.getText());
        this.f16182v.setVisibility(!zIsEmpty || (this.f16164j0 && !this.f16181u0) ? 0 : 8);
        Drawable drawable = this.f16182v.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void g0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f16170p;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(J(queryHint));
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R$dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R$dimen.abc_search_view_preferred_width);
    }

    private void h0() {
        this.f16170p.setThreshold(this.f16185w0.getSuggestThreshold());
        this.f16170p.setImeOptions(this.f16185w0.getImeOptions());
        int inputType = this.f16185w0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f16185w0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f16170p.setInputType(inputType);
        p210q0.a aVar = this.f16166l0;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.f16185w0.getSuggestAuthority() != null) {
            S s10 = new S(getContext(), this, this.f16185w0, this.f16145A0);
            this.f16166l0 = s10;
            this.f16170p.setAdapter(s10);
            ((S) this.f16166l0).x(this.f16169o0 ? 2 : 1);
        }
    }

    private void i0() {
        this.f16176s.setVisibility((N() && (this.f16180u.getVisibility() == 0 || this.f16184w.getVisibility() == 0)) ? 0 : 8);
    }

    private void j0(boolean z10) {
        this.f16180u.setVisibility((this.f16167m0 && N() && hasFocus() && (z10 || !this.f16175r0)) ? 0 : 8);
    }

    private void k0(boolean z10) {
        this.f16165k0 = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f16170p.getText());
        this.f16178t.setVisibility(i11);
        j0(!zIsEmpty);
        this.f16172q.setVisibility(z10 ? 8 : 0);
        if (this.f16150D.getDrawable() != null && !this.f16164j0) {
            i10 = 0;
        }
        this.f16150D.setVisibility(i10);
        e0();
        l0(zIsEmpty);
        i0();
    }

    private void l0(boolean z10) {
        int i10 = 8;
        if (this.f16175r0 && !L() && z10) {
            this.f16180u.setVisibility(8);
            i10 = 0;
        }
        this.f16184w.setVisibility(i10);
    }

    private void setQuery(CharSequence charSequence) {
        this.f16170p.setText(charSequence);
        this.f16170p.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void B() {
        if (this.f16186x.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f16174r.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = f0.b(this);
            int dimensionPixelSize = this.f16164j0 ? resources.getDimensionPixelSize(R$dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R$dimen.abc_dropdownitem_text_padding_left) : 0;
            this.f16170p.getDropDownBackground().getPadding(rect);
            this.f16170p.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f16170p.setDropDownWidth((((this.f16186x.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    void H() {
        k.a(this.f16170p);
    }

    public boolean L() {
        return this.f16165k0;
    }

    void P(int i10, String str, String str2) {
        getContext().startActivity(C("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    void R() {
        if (!TextUtils.isEmpty(this.f16170p.getText())) {
            this.f16170p.setText("");
            this.f16170p.requestFocus();
            this.f16170p.setImeVisibility(true);
        } else if (this.f16164j0) {
            clearFocus();
            k0(true);
        }
    }

    boolean S(int i10, int i11, String str) {
        Q(i10, 0, null);
        this.f16170p.setImeVisibility(false);
        G();
        return true;
    }

    boolean T(int i10) {
        c0(i10);
        return true;
    }

    protected void U(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void V() {
        k0(false);
        this.f16170p.requestFocus();
        this.f16170p.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f16163i0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void W() {
        Editable text = this.f16170p.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.f16161V;
        if (mVar == null || !mVar.F(text.toString())) {
            if (this.f16185w0 != null) {
                P(0, null, text.toString());
            }
            this.f16170p.setImeVisibility(false);
            G();
        }
    }

    boolean X(View view, int i10, KeyEvent keyEvent) {
        if (this.f16185w0 != null && this.f16166l0 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return S(this.f16170p.getListSelection(), 0, null);
            }
            if (i10 == 21 || i10 == 22) {
                this.f16170p.setSelection(i10 == 21 ? 0 : this.f16170p.length());
                this.f16170p.setListSelection(0);
                this.f16170p.clearListSelection();
                this.f16170p.b();
                return true;
            }
            if (i10 == 19) {
                this.f16170p.getListSelection();
                return false;
            }
        }
        return false;
    }

    void Y(CharSequence charSequence) {
        Editable text = this.f16170p.getText();
        this.f16179t0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        j0(!zIsEmpty);
        l0(zIsEmpty);
        e0();
        i0();
        if (this.f16161V != null && !TextUtils.equals(charSequence, this.f16177s0)) {
            this.f16161V.w(charSequence.toString());
        }
        this.f16177s0 = charSequence.toString();
    }

    void Z() {
        k0(L());
        b0();
        if (this.f16170p.hasFocus()) {
            H();
        }
    }

    void a0() {
        SearchableInfo searchableInfo = this.f16185w0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(F(this.f16158H, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(E(this.f16159I, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    @Override // androidx.appcompat.view.c
    public void b() {
        if (this.f16181u0) {
            return;
        }
        this.f16181u0 = true;
        int imeOptions = this.f16170p.getImeOptions();
        this.f16183v0 = imeOptions;
        this.f16170p.setImeOptions(imeOptions | 33554432);
        this.f16170p.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f16171p0 = true;
        super.clearFocus();
        this.f16170p.clearFocus();
        this.f16170p.setImeVisibility(false);
        this.f16171p0 = false;
    }

    public void d0(CharSequence charSequence, boolean z10) {
        this.f16170p.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f16170p;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f16179t0 = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        W();
    }

    @Override // androidx.appcompat.view.c
    public void f() {
        d0("", false);
        clearFocus();
        k0(true);
        this.f16170p.setImeOptions(this.f16183v0);
        this.f16181u0 = false;
    }

    void f0() {
        int[] iArr = this.f16170p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f16174r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f16176s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f16170p.getImeOptions();
    }

    public int getInputType() {
        return this.f16170p.getInputType();
    }

    public int getMaxWidth() {
        return this.f16173q0;
    }

    public CharSequence getQuery() {
        return this.f16170p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f16168n0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f16185w0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f16160J : getContext().getText(this.f16185w0.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f16156G;
    }

    int getSuggestionRowLayout() {
        return this.f16154F;
    }

    public p210q0.a getSuggestionsAdapter() {
        return this.f16166l0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f16189y0);
        post(this.f16191z0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            I(this.f16170p, this.f16190z);
            Rect rect = this.f16144A;
            Rect rect2 = this.f16190z;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            q qVar = this.f16188y;
            if (qVar != null) {
                qVar.a(this.f16144A, this.f16190z);
                return;
            }
            q qVar2 = new q(this.f16144A, this.f16190z, this.f16170p);
            this.f16188y = qVar2;
            setTouchDelegate(qVar2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        if (L()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.f16173q0;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f16173q0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.f16173q0) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p pVar = (p) parcelable;
        super.onRestoreInstanceState(pVar.a());
        k0(pVar.f16207c);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        p pVar = new p(super.onSaveInstanceState());
        pVar.f16207c = L();
        return pVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.f16171p0 || !isFocusable()) {
            return false;
        }
        if (L()) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.f16170p.requestFocus(i10, rect);
        if (zRequestFocus) {
            k0(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f16187x0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            R();
        } else {
            V();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f16164j0 == z10) {
            return;
        }
        this.f16164j0 = z10;
        k0(z10);
        g0();
    }

    public void setImeOptions(int i10) {
        this.f16170p.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f16170p.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f16173q0 = i10;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f16162W = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.f16161V = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f16163i0 = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f16168n0 = charSequence;
        g0();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f16169o0 = z10;
        p210q0.a aVar = this.f16166l0;
        if (aVar instanceof S) {
            ((S) aVar).x(z10 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f16185w0 = searchableInfo;
        if (searchableInfo != null) {
            h0();
            g0();
        }
        boolean zK = K();
        this.f16175r0 = zK;
        if (zK) {
            this.f16170p.setPrivateImeOptions("nm");
        }
        k0(L());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.f16167m0 = z10;
        k0(L());
    }

    public void setSuggestionsAdapter(p210q0.a aVar) {
        this.f16166l0 = aVar;
        this.f16170p.setAdapter(aVar);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f16190z = new Rect();
        this.f16144A = new Rect();
        this.f16146B = new int[2];
        this.f16148C = new int[2];
        this.f16189y0 = new b();
        this.f16191z0 = new c();
        this.f16145A0 = new WeakHashMap<>();
        f fVar = new f();
        this.f16147B0 = fVar;
        this.f16149C0 = new g();
        h hVar = new h();
        this.f16151D0 = hVar;
        i iVar = new i();
        this.f16153E0 = iVar;
        j jVar = new j();
        this.f16155F0 = jVar;
        this.f16157G0 = new a();
        Y yV = Y.v(context, attributeSet, R$styleable.SearchView, i10, 0);
        p159m0.Q.i0(this, context, R$styleable.SearchView, attributeSet, yV.r(), i10, 0);
        LayoutInflater.from(context).inflate(yV.n(R$styleable.SearchView_layout, R$layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R$id.search_src_text);
        this.f16170p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f16172q = findViewById(R$id.search_edit_frame);
        View viewFindViewById = findViewById(R$id.search_plate);
        this.f16174r = viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.submit_area);
        this.f16176s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R$id.search_button);
        this.f16178t = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.search_go_btn);
        this.f16180u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R$id.search_close_btn);
        this.f16182v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R$id.search_voice_btn);
        this.f16184w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R$id.search_mag_icon);
        this.f16150D = imageView5;
        p159m0.Q.o0(viewFindViewById, yV.g(R$styleable.SearchView_queryBackground));
        p159m0.Q.o0(viewFindViewById2, yV.g(R$styleable.SearchView_submitBackground));
        imageView.setImageDrawable(yV.g(R$styleable.SearchView_searchIcon));
        imageView2.setImageDrawable(yV.g(R$styleable.SearchView_goIcon));
        imageView3.setImageDrawable(yV.g(R$styleable.SearchView_closeIcon));
        imageView4.setImageDrawable(yV.g(R$styleable.SearchView_voiceIcon));
        imageView5.setImageDrawable(yV.g(R$styleable.SearchView_searchIcon));
        this.f16152E = yV.g(R$styleable.SearchView_searchHintIcon);
        d0.a(imageView, getResources().getString(R$string.abc_searchview_description_search));
        this.f16154F = yV.n(R$styleable.SearchView_suggestionRowLayout, R$layout.abc_search_dropdown_item_icons_2line);
        this.f16156G = yV.n(R$styleable.SearchView_commitIcon, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f16157G0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f16149C0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(yV.a(R$styleable.SearchView_iconifiedByDefault, true));
        int iF = yV.f(R$styleable.SearchView_android_maxWidth, -1);
        if (iF != -1) {
            setMaxWidth(iF);
        }
        this.f16160J = yV.p(R$styleable.SearchView_defaultQueryHint);
        this.f16168n0 = yV.p(R$styleable.SearchView_queryHint);
        int iK = yV.k(R$styleable.SearchView_android_imeOptions, -1);
        if (iK != -1) {
            setImeOptions(iK);
        }
        int iK2 = yV.k(R$styleable.SearchView_android_inputType, -1);
        if (iK2 != -1) {
            setInputType(iK2);
        }
        setFocusable(yV.a(R$styleable.SearchView_android_focusable, true));
        yV.w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f16158H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f16159I = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f16186x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        k0(this.f16164j0);
        g0();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.Y(charSequence);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.T(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public void setOnCloseListener(l lVar) {
    }

    public void setOnSuggestionListener(n nVar) {
    }
}
