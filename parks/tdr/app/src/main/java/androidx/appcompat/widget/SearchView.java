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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class SearchView extends LinearLayoutCompat implements androidx.appcompat.view.c {

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    static final o f6791H0 = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Rect f6792A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f6793A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int[] f6794B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final View.OnClickListener f6795B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int[] f6796C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    View.OnKeyListener f6797C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ImageView f6798D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private final TextView.OnEditorActionListener f6799D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Drawable f6800E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f6801E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final int f6802F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f6803F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final int f6804G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private TextWatcher f6805G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Intent f6806H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Intent f6807I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final CharSequence f6808J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private m f6809V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    View.OnFocusChangeListener f6810W;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View.OnClickListener f6811i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f6812j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f6813k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    p085r0.a f6814l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f6815m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private CharSequence f6816n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f6817o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final SearchAutoComplete f6818p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f6819p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f6820q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f6821q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final View f6822r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f6823r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final View f6824s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private CharSequence f6825s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final ImageView f6826t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private CharSequence f6827t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final ImageView f6828u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f6829u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final ImageView f6830v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f6831v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final ImageView f6832w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    SearchableInfo f6833w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View f6834x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private Bundle f6835x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private q f6836y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final Runnable f6837y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Rect f6838z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private Runnable f6839z0;

    public static class SearchAutoComplete extends C0777d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6840e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SearchView f6841f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f6842g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Runnable f6843h;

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
            int i5 = configuration.screenWidthDp;
            int i6 = configuration.screenHeightDp;
            if (i5 >= 960 && i6 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i5 < 600) {
                return (i5 < 640 || i6 < 480) ? 160 : 192;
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
            if (this.f6842g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f6842g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f6840e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.C0777d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f6842g) {
                removeCallbacks(this.f6843h);
                post(this.f6843h);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z4, int i5, Rect rect) {
            super.onFocusChanged(z4, i5, rect);
            this.f6841f.Z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i5, KeyEvent keyEvent) {
            if (i5 == 4) {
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
                        this.f6841f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i5, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z4) {
            super.onWindowFocusChanged(z4);
            if (z4 && this.f6841f.hasFocus() && getVisibility() == 0) {
                this.f6842g = true;
                if (SearchView.M(getContext())) {
                    b();
                }
            }
        }

        void setImeVisibility(boolean z4) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z4) {
                this.f6842g = false;
                removeCallbacks(this.f6843h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f6842g = true;
                    return;
                }
                this.f6842g = false;
                removeCallbacks(this.f6843h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f6841f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i5) {
            super.setThreshold(i5);
            this.f6840e = i5;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i5) {
            super(context, attributeSet, i5);
            this.f6843h = new a();
            this.f6840e = getThreshold();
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
            p085r0.a aVar = SearchView.this.f6814l0;
            if (aVar instanceof S) {
                aVar.a(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z4) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f6810W;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z4);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
            SearchView.this.B();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f6826t) {
                searchView.V();
                return;
            }
            if (view == searchView.f6830v) {
                searchView.R();
                return;
            }
            if (view == searchView.f6828u) {
                searchView.W();
            } else if (view == searchView.f6832w) {
                searchView.a0();
            } else if (view == searchView.f6818p) {
                searchView.H();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i5, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f6833w0 == null) {
                return false;
            }
            if (searchView.f6818p.isPopupShowing() && SearchView.this.f6818p.getListSelection() != -1) {
                return SearchView.this.X(view, i5, keyEvent);
            }
            if (SearchView.this.f6818p.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i5 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.P(0, null, searchView2.f6818p.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
            SearchView.this.W();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i5, long j5) {
            SearchView.this.S(i5, 0, null);
        }
    }

    static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i5) {
            searchAutoComplete.setInputMethodMode(i5);
        }
    }

    public interface l {
    }

    public interface m {
        boolean D(String str);

        boolean v(String str);
    }

    public interface n {
    }

    private static class o {
    }

    static class p extends p095t0.a {
        public static final Parcelable.Creator<p> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f6855c;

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
            public p[] newArray(int i5) {
                return new p[i5];
            }
        }

        p(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f6855c + "}";
        }

        @Override // p095t0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeValue(Boolean.valueOf(this.f6855c));
        }

        public p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f6855c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    private static class q extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f6856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f6857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rect f6858c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f6859d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f6860e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f6861f;

        public q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f6860e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f6857b = new Rect();
            this.f6859d = new Rect();
            this.f6858c = new Rect();
            a(rect, rect2);
            this.f6856a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f6857b.set(rect);
            this.f6859d.set(rect);
            Rect rect3 = this.f6859d;
            int i5 = this.f6860e;
            rect3.inset(-i5, -i5);
            this.f6858c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z4;
            boolean z5;
            int x4 = (int) motionEvent.getX();
            int y4 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z6 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z5 = this.f6861f;
                    if (z5 && !this.f6859d.contains(x4, y4)) {
                        z6 = z5;
                        z4 = false;
                    }
                } else if (action != 3) {
                    z4 = true;
                    z6 = false;
                } else {
                    z5 = this.f6861f;
                    this.f6861f = false;
                }
                z6 = z5;
                z4 = true;
            } else if (this.f6857b.contains(x4, y4)) {
                this.f6861f = true;
                z4 = true;
            } else {
                z4 = true;
                z6 = false;
            }
            if (!z6) {
                return false;
            }
            if (!z4 || this.f6858c.contains(x4, y4)) {
                Rect rect = this.f6858c;
                motionEvent.setLocation(x4 - rect.left, y4 - rect.top);
            } else {
                motionEvent.setLocation(this.f6856a.getWidth() / 2, this.f6856a.getHeight() / 2);
            }
            return this.f6856a.dispatchTouchEvent(motionEvent);
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private Intent C(String str, Uri uri, String str2, String str3, int i5, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f6827t0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f6835x0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i5 != 0) {
            intent.putExtra("action_key", i5);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f6833w0.getSearchActivity());
        return intent;
    }

    private Intent D(Cursor cursor, int i5, String str) {
        int position;
        String strO;
        try {
            String strO2 = S.o(cursor, "suggest_intent_action");
            if (strO2 == null) {
                strO2 = this.f6833w0.getSuggestIntentAction();
            }
            if (strO2 == null) {
                strO2 = "android.intent.action.SEARCH";
            }
            String str2 = strO2;
            String strO3 = S.o(cursor, "suggest_intent_data");
            if (strO3 == null) {
                strO3 = this.f6833w0.getSuggestIntentData();
            }
            if (strO3 != null && (strO = S.o(cursor, "suggest_intent_data_id")) != null) {
                strO3 = strO3 + "/" + Uri.encode(strO);
            }
            return C(str2, strO3 == null ? null : Uri.parse(strO3), S.o(cursor, "suggest_intent_extra_data"), S.o(cursor, "suggest_intent_query"), i5, str);
        } catch (RuntimeException e5) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e5);
            return null;
        }
    }

    private Intent E(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f6835x0;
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
        this.f6818p.dismissDropDown();
    }

    private void I(View view, Rect rect) {
        view.getLocationInWindow(this.f6794B);
        getLocationInWindow(this.f6796C);
        int[] iArr = this.f6794B;
        int i5 = iArr[1];
        int[] iArr2 = this.f6796C;
        int i6 = i5 - iArr2[1];
        int i7 = iArr[0] - iArr2[0];
        rect.set(i7, i6, view.getWidth() + i7, view.getHeight() + i6);
    }

    private CharSequence J(CharSequence charSequence) {
        if (!this.f6812j0 || this.f6800E == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f6818p.getTextSize()) * 1.25d);
        this.f6800E.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f6800E), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean K() {
        Intent intent;
        SearchableInfo searchableInfo = this.f6833w0;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.f6833w0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f6806H;
            } else {
                intent = this.f6833w0.getVoiceSearchLaunchRecognizer() ? this.f6807I : null;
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
        return (this.f6815m0 || this.f6823r0) && !L();
    }

    private void O(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e5) {
            Log.e("SearchView", "Failed launch activity: " + intent, e5);
        }
    }

    private boolean Q(int i5, int i6, String str) {
        Cursor cursorD = this.f6814l0.d();
        if (cursorD == null || !cursorD.moveToPosition(i5)) {
            return false;
        }
        O(D(cursorD, i6, str));
        return true;
    }

    private void b0() {
        post(this.f6837y0);
    }

    private void c0(int i5) {
        Editable text = this.f6818p.getText();
        Cursor cursorD = this.f6814l0.d();
        if (cursorD == null) {
            return;
        }
        if (!cursorD.moveToPosition(i5)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceB = this.f6814l0.b(cursorD);
        if (charSequenceB != null) {
            setQuery(charSequenceB);
        } else {
            setQuery(text);
        }
    }

    private void e0() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f6818p.getText());
        this.f6830v.setVisibility(!zIsEmpty || (this.f6812j0 && !this.f6829u0) ? 0 : 8);
        Drawable drawable = this.f6830v.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void g0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f6818p;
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
        this.f6818p.setThreshold(this.f6833w0.getSuggestThreshold());
        this.f6818p.setImeOptions(this.f6833w0.getImeOptions());
        int inputType = this.f6833w0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f6833w0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f6818p.setInputType(inputType);
        p085r0.a aVar = this.f6814l0;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.f6833w0.getSuggestAuthority() != null) {
            S s5 = new S(getContext(), this, this.f6833w0, this.f6793A0);
            this.f6814l0 = s5;
            this.f6818p.setAdapter(s5);
            ((S) this.f6814l0).x(this.f6817o0 ? 2 : 1);
        }
    }

    private void i0() {
        this.f6824s.setVisibility((N() && (this.f6828u.getVisibility() == 0 || this.f6832w.getVisibility() == 0)) ? 0 : 8);
    }

    private void j0(boolean z4) {
        this.f6828u.setVisibility((this.f6815m0 && N() && hasFocus() && (z4 || !this.f6823r0)) ? 0 : 8);
    }

    private void k0(boolean z4) {
        this.f6813k0 = z4;
        int i5 = 8;
        int i6 = z4 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f6818p.getText());
        this.f6826t.setVisibility(i6);
        j0(!zIsEmpty);
        this.f6820q.setVisibility(z4 ? 8 : 0);
        if (this.f6798D.getDrawable() != null && !this.f6812j0) {
            i5 = 0;
        }
        this.f6798D.setVisibility(i5);
        e0();
        l0(zIsEmpty);
        i0();
    }

    private void l0(boolean z4) {
        int i5 = 8;
        if (this.f6823r0 && !L() && z4) {
            this.f6828u.setVisibility(8);
            i5 = 0;
        }
        this.f6832w.setVisibility(i5);
    }

    private void setQuery(CharSequence charSequence) {
        this.f6818p.setText(charSequence);
        this.f6818p.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void B() {
        if (this.f6834x.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f6822r.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = f0.b(this);
            int dimensionPixelSize = this.f6812j0 ? resources.getDimensionPixelSize(R$dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R$dimen.abc_dropdownitem_text_padding_left) : 0;
            this.f6818p.getDropDownBackground().getPadding(rect);
            this.f6818p.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f6818p.setDropDownWidth((((this.f6834x.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    void H() {
        k.a(this.f6818p);
    }

    public boolean L() {
        return this.f6813k0;
    }

    void P(int i5, String str, String str2) {
        getContext().startActivity(C("android.intent.action.SEARCH", null, null, str2, i5, str));
    }

    void R() {
        if (!TextUtils.isEmpty(this.f6818p.getText())) {
            this.f6818p.setText("");
            this.f6818p.requestFocus();
            this.f6818p.setImeVisibility(true);
        } else if (this.f6812j0) {
            clearFocus();
            k0(true);
        }
    }

    boolean S(int i5, int i6, String str) {
        Q(i5, 0, null);
        this.f6818p.setImeVisibility(false);
        G();
        return true;
    }

    boolean T(int i5) {
        c0(i5);
        return true;
    }

    protected void U(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void V() {
        k0(false);
        this.f6818p.requestFocus();
        this.f6818p.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f6811i0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void W() {
        Editable text = this.f6818p.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.f6809V;
        if (mVar == null || !mVar.D(text.toString())) {
            if (this.f6833w0 != null) {
                P(0, null, text.toString());
            }
            this.f6818p.setImeVisibility(false);
            G();
        }
    }

    boolean X(View view, int i5, KeyEvent keyEvent) {
        if (this.f6833w0 != null && this.f6814l0 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i5 == 66 || i5 == 84 || i5 == 61) {
                return S(this.f6818p.getListSelection(), 0, null);
            }
            if (i5 == 21 || i5 == 22) {
                this.f6818p.setSelection(i5 == 21 ? 0 : this.f6818p.length());
                this.f6818p.setListSelection(0);
                this.f6818p.clearListSelection();
                this.f6818p.b();
                return true;
            }
            if (i5 == 19) {
                this.f6818p.getListSelection();
                return false;
            }
        }
        return false;
    }

    void Y(CharSequence charSequence) {
        Editable text = this.f6818p.getText();
        this.f6827t0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        j0(!zIsEmpty);
        l0(zIsEmpty);
        e0();
        i0();
        if (this.f6809V != null && !TextUtils.equals(charSequence, this.f6825s0)) {
            this.f6809V.v(charSequence.toString());
        }
        this.f6825s0 = charSequence.toString();
    }

    void Z() {
        k0(L());
        b0();
        if (this.f6818p.hasFocus()) {
            H();
        }
    }

    void a0() {
        SearchableInfo searchableInfo = this.f6833w0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(F(this.f6806H, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(E(this.f6807I, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    @Override // androidx.appcompat.view.c
    public void b() {
        if (this.f6829u0) {
            return;
        }
        this.f6829u0 = true;
        int imeOptions = this.f6818p.getImeOptions();
        this.f6831v0 = imeOptions;
        this.f6818p.setImeOptions(imeOptions | 33554432);
        this.f6818p.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f6819p0 = true;
        super.clearFocus();
        this.f6818p.clearFocus();
        this.f6818p.setImeVisibility(false);
        this.f6819p0 = false;
    }

    public void d0(CharSequence charSequence, boolean z4) {
        this.f6818p.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f6818p;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f6827t0 = charSequence;
        }
        if (!z4 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        W();
    }

    @Override // androidx.appcompat.view.c
    public void f() {
        d0("", false);
        clearFocus();
        k0(true);
        this.f6818p.setImeOptions(this.f6831v0);
        this.f6829u0 = false;
    }

    void f0() {
        int[] iArr = this.f6818p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f6822r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f6824s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f6818p.getImeOptions();
    }

    public int getInputType() {
        return this.f6818p.getInputType();
    }

    public int getMaxWidth() {
        return this.f6821q0;
    }

    public CharSequence getQuery() {
        return this.f6818p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f6816n0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f6833w0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f6808J : getContext().getText(this.f6833w0.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f6804G;
    }

    int getSuggestionRowLayout() {
        return this.f6802F;
    }

    public p085r0.a getSuggestionsAdapter() {
        return this.f6814l0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f6837y0);
        post(this.f6839z0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        super.onLayout(z4, i5, i6, i7, i8);
        if (z4) {
            I(this.f6818p, this.f6838z);
            Rect rect = this.f6792A;
            Rect rect2 = this.f6838z;
            rect.set(rect2.left, 0, rect2.right, i8 - i6);
            q qVar = this.f6836y;
            if (qVar != null) {
                qVar.a(this.f6792A, this.f6838z);
                return;
            }
            q qVar2 = new q(this.f6792A, this.f6838z, this.f6818p);
            this.f6836y = qVar2;
            setTouchDelegate(qVar2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i5, int i6) {
        int i7;
        if (L()) {
            super.onMeasure(i5, i6);
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        if (mode == Integer.MIN_VALUE) {
            int i8 = this.f6821q0;
            size = i8 > 0 ? Math.min(i8, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f6821q0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i7 = this.f6821q0) > 0) {
            size = Math.min(i7, size);
        }
        int mode2 = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i6);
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
        k0(pVar.f6855c);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        p pVar = new p(super.onSaveInstanceState());
        pVar.f6855c = L();
        return pVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        b0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i5, Rect rect) {
        if (this.f6819p0 || !isFocusable()) {
            return false;
        }
        if (L()) {
            return super.requestFocus(i5, rect);
        }
        boolean zRequestFocus = this.f6818p.requestFocus(i5, rect);
        if (zRequestFocus) {
            k0(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f6835x0 = bundle;
    }

    public void setIconified(boolean z4) {
        if (z4) {
            R();
        } else {
            V();
        }
    }

    public void setIconifiedByDefault(boolean z4) {
        if (this.f6812j0 == z4) {
            return;
        }
        this.f6812j0 = z4;
        k0(z4);
        g0();
    }

    public void setImeOptions(int i5) {
        this.f6818p.setImeOptions(i5);
    }

    public void setInputType(int i5) {
        this.f6818p.setInputType(i5);
    }

    public void setMaxWidth(int i5) {
        this.f6821q0 = i5;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f6810W = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.f6809V = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f6811i0 = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f6816n0 = charSequence;
        g0();
    }

    public void setQueryRefinementEnabled(boolean z4) {
        this.f6817o0 = z4;
        p085r0.a aVar = this.f6814l0;
        if (aVar instanceof S) {
            ((S) aVar).x(z4 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f6833w0 = searchableInfo;
        if (searchableInfo != null) {
            h0();
            g0();
        }
        boolean zK = K();
        this.f6823r0 = zK;
        if (zK) {
            this.f6818p.setPrivateImeOptions("nm");
        }
        k0(L());
    }

    public void setSubmitButtonEnabled(boolean z4) {
        this.f6815m0 = z4;
        k0(L());
    }

    public void setSuggestionsAdapter(p085r0.a aVar) {
        this.f6814l0 = aVar;
        this.f6818p.setAdapter(aVar);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f6838z = new Rect();
        this.f6792A = new Rect();
        this.f6794B = new int[2];
        this.f6796C = new int[2];
        this.f6837y0 = new b();
        this.f6839z0 = new c();
        this.f6793A0 = new WeakHashMap<>();
        f fVar = new f();
        this.f6795B0 = fVar;
        this.f6797C0 = new g();
        h hVar = new h();
        this.f6799D0 = hVar;
        i iVar = new i();
        this.f6801E0 = iVar;
        j jVar = new j();
        this.f6803F0 = jVar;
        this.f6805G0 = new a();
        Y yV = Y.v(context, attributeSet, R$styleable.SearchView, i5, 0);
        Ta.Q.i0(this, context, R$styleable.SearchView, attributeSet, yV.r(), i5, 0);
        LayoutInflater.from(context).inflate(yV.n(R$styleable.SearchView_layout, R$layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R$id.search_src_text);
        this.f6818p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f6820q = findViewById(R$id.search_edit_frame);
        View viewFindViewById = findViewById(R$id.search_plate);
        this.f6822r = viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.submit_area);
        this.f6824s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R$id.search_button);
        this.f6826t = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.search_go_btn);
        this.f6828u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R$id.search_close_btn);
        this.f6830v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R$id.search_voice_btn);
        this.f6832w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R$id.search_mag_icon);
        this.f6798D = imageView5;
        Ta.Q.o0(viewFindViewById, yV.g(R$styleable.SearchView_queryBackground));
        Ta.Q.o0(viewFindViewById2, yV.g(R$styleable.SearchView_submitBackground));
        imageView.setImageDrawable(yV.g(R$styleable.SearchView_searchIcon));
        imageView2.setImageDrawable(yV.g(R$styleable.SearchView_goIcon));
        imageView3.setImageDrawable(yV.g(R$styleable.SearchView_closeIcon));
        imageView4.setImageDrawable(yV.g(R$styleable.SearchView_voiceIcon));
        imageView5.setImageDrawable(yV.g(R$styleable.SearchView_searchIcon));
        this.f6800E = yV.g(R$styleable.SearchView_searchHintIcon);
        d0.a(imageView, getResources().getString(R$string.abc_searchview_description_search));
        this.f6802F = yV.n(R$styleable.SearchView_suggestionRowLayout, R$layout.abc_search_dropdown_item_icons_2line);
        this.f6804G = yV.n(R$styleable.SearchView_commitIcon, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f6805G0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f6797C0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(yV.a(R$styleable.SearchView_iconifiedByDefault, true));
        int iF = yV.f(R$styleable.SearchView_android_maxWidth, -1);
        if (iF != -1) {
            setMaxWidth(iF);
        }
        this.f6808J = yV.p(R$styleable.SearchView_defaultQueryHint);
        this.f6816n0 = yV.p(R$styleable.SearchView_queryHint);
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
        this.f6806H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f6807I = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f6834x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        k0(this.f6812j0);
        g0();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
            SearchView.this.Y(charSequence);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i5, long j5) {
            SearchView.this.T(i5);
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
